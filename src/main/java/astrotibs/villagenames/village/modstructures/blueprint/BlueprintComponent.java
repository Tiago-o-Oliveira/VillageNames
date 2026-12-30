package astrotibs.villagenames.village.modstructures.blueprint;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.modstructures.blueprint.Blueprint.Token;
import net.minecraft.block.Block;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Direction;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraftforge.common.ChestGenHooks;

/**
 * A village building that is placed from a {@link Blueprint}.
 *
 * Directions in tokens are seen from the road: back (away from the road), front (toward the road), left and right.
 * Vanilla blocks go through the village's biome substitution, so one blueprint suits every wood type of its village type.
 * COLOR is a dye number, or townN:FALLBACK for the village's Nth color.
 *
 *   air, path                     path is a village path in the ground
 *   planks, cobble, stonebrick[:META], sandstone[:META], brick, stone, dirt, grass, sand, gravel, hay, glass, pane,
 *   bookshelf, table, wall, fence, gate:DIR, bars, web, cauldron, water, leaves,
 *   snow, snowlayer, packedice, glowstone
 *   ladder:DIR                    faces DIR
 *   vine:DIR                      grows on the block in DIR
 *   log[:u|:w]                    upright, or lying along the road (u) or away from it (w)
 *   stairs:MATERIAL:DIR[:top]     rises toward DIR. MATERIAL: wood, cobble, stonebrick, brick, sandstone
 *   slab:MATERIAL[:top]           same materials
 *   door:DIR[:right]              sits at the DIR edge of its cell, and also fills the cell above. right: hinge side
 *   trapdoor:DIR[:top][:open]     hinged on the block in DIR
 *   torch[:DIR]                   points to DIR, or stands on the floor
 *   furnace:DIR, anvil:DIR, lantern[:hang], pot:PLANT, carpet:COLOR, wool:COLOR, clay:COLOR, stainedglass:COLOR, stainedpane:COLOR
 *   rail:u|w                      track along the road (u) or away from it (w)
 *   flower, cactus                flower is a random one and needs grass or dirt below. cactus needs sand
 *   chest:DIR:POOL                filled from the ChestGenHooks pool
 *   villager                      air where the building's villager may appear (one of these cells is picked)
 *   painting:DIR, frame:DIR       hang on the block behind them and face DIR
 *   mod:NAME:META[:FALLBACK]      another mod's block. NAME uses a dot in place of the colon. FALLBACK is a vanilla token kind
 *   modfacing:NAME:META:DIR       the same for a block that keeps its facing in the "Direction" tag of its tile entity
 *   special:NAME[:ARGS]           left to the building's own placeSpecial
 */
public abstract class BlueprintComponent extends StructureVillageVN.VNComponent
{
	private static final byte MEDIAN_BORDERS = 1; // Only the side by the road counts toward the ground level
	private static final int NO_FILLER_META = 5169201; // What vanilla biomes hold when their filler block has no metadata
	private static final String KEY_GROUND = "VNGround";
	
	public BlueprintComponent() {}
	
	protected abstract String blueprintName();
	/** The villager's profession, or -1 for no villager */
	protected int villagerProfession() {return -1;}
	protected int villagerCareer() {return 0;}
	/** What an item frame shows. Null leaves it empty. */
	protected ItemStack framedItem(World world, Random random) {return null;}
	/** Places a "special" token. token.args[0] is its name. */
	protected void placeSpecial(World world, Token token, int x, int y, int z) {throw new IllegalArgumentException(this.blueprintName() + ": unknown special block " + token.args[0]);}
	/** Whether to place this token, for parts that can be turned off in the config */
	protected Token adjustToken(Token token) {return token;}
	
	public Blueprint blueprint() {return Blueprint.load(this.blueprintName());}
	
	/** Called once, when the village is laid out */
	void init(StartVN start, StructureBoundingBox boundingBox, int coordBaseMode)
	{
		this.coordBaseMode = coordBaseMode;
		this.boundingBox = boundingBox;
		this.ascertainVillageStatsFromStartPiece(start);
	}
	
	/** Whether the box keeps clear of the bottom of the world */
	static boolean fits(StructureBoundingBox box) {return canVillageGoDeeper(box);}
	
	// Keeping the ground level stops a building that is half done at a restart from shifting
	@Override
	protected void func_143012_a(NBTTagCompound tag)
	{
		super.func_143012_a(tag);
		tag.setInteger(KEY_GROUND, this.averageGroundLevel);
	}
	
	@Override
	protected void func_143011_b(NBTTagCompound tag)
	{
		super.func_143011_b(tag);
		if (tag.hasKey(KEY_GROUND)) {this.averageGroundLevel = tag.getInteger(KEY_GROUND);}
	}
	
	@Override
	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
	{
		Blueprint blueprint = this.blueprint();
		
		if (this.averageGroundLevel < 0)
		{
			this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
					new StructureBoundingBox(this.boundingBox.minX, this.boundingBox.minZ, this.boundingBox.maxX, this.boundingBox.maxZ),
					true, MEDIAN_BORDERS, this.coordBaseMode);
			if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
			this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - blueprint.groundLevel, 0);
		}
		
		this.populateVillageFields(world);
		this.layFoundation(world, structureBB, blueprint);
		
		// Whole blocks first, so that what hangs on them has something to hang on
		for (int pass=0; pass<2; pass++) {
			for (int v=0; v<blueprint.height; v++) {for (int w=0; w<blueprint.depth; w++) {for (int u=0; u<blueprint.width; u++) {
				Token token = blueprint.get(u, v, w);
				if (token == null) {continue;}
				token = this.adjustToken(token);
				if (isAttached(token) != (pass==1)) {continue;}
				if (pass==1) {this.placeSupport(world, structureBB, token, u, v, w);}
				this.place(world, structureBB, token, u, v, w);
			}}}
		}
		
		this.spawnVillager(world, structureBB, blueprint);
		
		this.mossify(world, this.mossFraction(), structureBB);
		
		if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
		return true;
	}
	
	private void layFoundation(World world, StructureBoundingBox structureBB, Blueprint blueprint)
	{
		Object[] dirt = this.substitute(Blocks.dirt, 0);
		Object[] grass = this.substitute(Blocks.grass, 0);
		Block fillerBlock = (Block)dirt[0]; int fillerMeta = (Integer)dirt[1];
		Block topBlock = (Block)grass[0]; int topMeta = (Integer)grass[1];
		if (this.biome != null && this.biome.topBlock != null) {topBlock = this.biome.topBlock; topMeta = this.biome.field_150604_aj;}
		if (this.biome != null && this.biome.fillerBlock != null) {fillerBlock = this.biome.fillerBlock; fillerMeta = this.biome.field_76754_C==NO_FILLER_META ? 0 : this.biome.field_76754_C;}
		
		BiomeGenBase groundBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
		if (FunctionsVN.shouldUseCobblestoneFoundation(groundBiome))
		{
			Object[] cobblestone = this.substitute(Blocks.cobblestone, 0);
			topBlock = fillerBlock = (Block)cobblestone[0];
			topMeta = fillerMeta = (Integer)cobblestone[1];
		}
		
		this.clearSpaceAbove(world, structureBB, blueprint.width, blueprint.height, blueprint.depth, blueprint.groundLevel);
		this.establishFoundation(world, structureBB, blueprint.foundationPattern(), blueprint.groundLevel,
				this.materialType, this.disallowModSubs, this.biome, topBlock, topMeta, fillerBlock, fillerMeta);
	}
	
	/** The same shares as VNComponent.mossify_low, which can't be limited to the chunk being generated */
	private double mossFraction()
	{
		if (this.villageType == VillageType.PLAINS || this.villageType == VillageType.TAIGA || this.villageType == VillageType.GROVE) {return 0.1;}
		return this.villageType == VillageType.SWAMP ? 0.3 : this.villageType == VillageType.JUNGLE ? 0.5 : 0;
	}
	
	private static boolean isAttached(Token token)
	{
		switch (token.kind)
		{
			case "torch": case "ladder": case "vine": case "door": case "trapdoor": case "lantern": case "pot": case "carpet":
			case "painting": case "frame": case "chest": case "modfacing":
			case "rail": case "flower": case "cactus": case "special":
				return true;
			default:
				return false;
		}
	}
	
	/**
	 * Torches drop, and frames and paintings can, when the wall behind them stands in a chunk that has yet to be built.
	 * Puts that wall block down early. Generation boxes lie half a chunk inside the loaded chunks, so one block past them is safe.
	 */
	private void placeSupport(World world, StructureBoundingBox structureBB, Token token, int u, int v, int w)
	{
		if (!token.kind.equals("torch") && !token.kind.equals("frame") && !token.kind.equals("painting")) {return;}
		if (token.args.length==0 || !structureBB.isVecInside(this.getXWithOffset(u, w), this.getYWithOffset(v), this.getZWithOffset(u, w))) {return;}
		
		int wallU = u + (token.args[0].equals("left") ? 1 : token.args[0].equals("right") ? -1 : 0);
		int wallW = w + (token.args[0].equals("front") ? 1 : token.args[0].equals("back") ? -1 : 0);
		int x = this.getXWithOffset(wallU, wallW), y = this.getYWithOffset(v), z = this.getZWithOffset(wallU, wallW);
		if (structureBB.isVecInside(x, y, z)) {return;}
		
		Token wall = this.blueprint().get(wallU, v, wallW);
		if (wall == null) {return;}
		wall = this.adjustToken(wall);
		if (!isAttached(wall)) {this.place(world, new StructureBoundingBox(x, y, z, x, y, z), wall, wallU, v, wallW);}
	}
	
	private void place(World world, StructureBoundingBox structureBB, Token token, int u, int v, int w)
	{
		int x = this.getXWithOffset(u, w), y = this.getYWithOffset(v), z = this.getZWithOffset(u, w);
		if (!structureBB.isVecInside(x, y, z)) {return;}
		
		switch (token.kind)
		{
			case "path": return; // Laid with the foundation
			case "air":
			case "villager":   world.setBlock(x, y, z, Blocks.air, 0, 2); return;
			case "planks":     this.setBiomeBlock(world, Blocks.planks, 0, x, y, z); return;
			case "cobble":     this.setBiomeBlock(world, Blocks.cobblestone, 0, x, y, z); this.markMossy(world, u, v, w, x, y, z); return;
			case "stonebrick": this.setBiomeBlock(world, Blocks.stonebrick, token.intArg(0, 0), x, y, z); if (token.args.length==0) {this.markMossy(world, u, v, w, x, y, z);} return;
			case "sandstone":  this.setBiomeBlock(world, Blocks.sandstone, token.intArg(0, 0), x, y, z); return;
			case "brick":      this.setBiomeBlock(world, Blocks.brick_block, 0, x, y, z); return;
			case "stone":      this.setBiomeBlock(world, Blocks.stone, 0, x, y, z); return;
			case "dirt":       this.setBiomeBlock(world, Blocks.dirt, 0, x, y, z); return;
			case "grass":      this.setBiomeBlock(world, Blocks.grass, 0, x, y, z); return;
			case "sand":       this.setBiomeBlock(world, Blocks.sand, 0, x, y, z); return;
			case "gravel":     this.setBiomeBlock(world, Blocks.gravel, 0, x, y, z); return;
			case "leaves":     Object[] leaves = this.substitute(Blocks.leaves, 0); world.setBlock(x, y, z, (Block)leaves[0], (Integer)leaves[1] | 4, 2); return; // 4: never decays
			case "snow":       world.setBlock(x, y, z, Blocks.snow, 0, 2); return;
			case "snowlayer":  world.setBlock(x, y, z, Blocks.snow_layer, 0, 2); return;
			case "packedice":  world.setBlock(x, y, z, Blocks.packed_ice, 0, 2); return;
			case "hay":        world.setBlock(x, y, z, Blocks.hay_block, 0, 2); return;
			case "glass":      world.setBlock(x, y, z, Blocks.glass, 0, 2); return;
			case "pane":       world.setBlock(x, y, z, Blocks.glass_pane, 0, 2); return;
			case "bars":       world.setBlock(x, y, z, Blocks.iron_bars, 0, 2); return;
			case "web":        world.setBlock(x, y, z, Blocks.web, 0, 2); return;
			case "glowstone":  world.setBlock(x, y, z, Blocks.glowstone, 0, 2); return;
			case "cauldron":   world.setBlock(x, y, z, Blocks.cauldron, token.intArg(0, 0), 2); return;
			case "water":      world.setBlock(x, y, z, Blocks.water, 0, 2); return;
			case "bookshelf":  this.setBiomeBlock(world, Blocks.bookshelf, 0, x, y, z); return;
			case "table":      this.setBiomeBlock(world, Blocks.crafting_table, 0, x, y, z); return;
			case "wall":       this.setBiomeBlock(world, Blocks.cobblestone_wall, 0, x, y, z); return;
			case "fence":      this.setBiomeBlock(world, Blocks.fence, 0, x, y, z); return;
			case "log":        this.setBiomeBlock(world, Blocks.log, this.logMeta(token.arg(0, "")), x, y, z); return;
			case "wool":       world.setBlock(x, y, z, Blocks.wool, this.color(token), 2); return;
			case "carpet":     world.setBlock(x, y, z, Blocks.carpet, this.color(token), 2); return;
			case "clay":       world.setBlock(x, y, z, Blocks.stained_hardened_clay, this.color(token), 2); return;
			case "stainedglass": world.setBlock(x, y, z, Blocks.stained_glass, this.color(token), 2); return;
			case "stainedpane":  world.setBlock(x, y, z, Blocks.stained_glass_pane, this.color(token), 2); return;
			case "stairs":     world.setBlock(x, y, z, (Block)this.substitute(stairsBlock(token.args[0]), 0)[0], stairsMeta(this.side(token.args[1])) + (token.hasArg("top") ? 4 : 0), 2); return;
			case "slab":       this.placeSlab(world, token, x, y, z); return;
			case "gate":       world.setBlock(x, y, z, (Block)this.substitute(Blocks.fence_gate, 0)[0], Direction.facingToDirection[this.side(token.args[0])], 2); return;
			case "ladder":     world.setBlock(x, y, z, (Block)this.substitute(Blocks.ladder, 0)[0], this.side(token.args[0]), 2); return;
			case "furnace":    world.setBlock(x, y, z, Blocks.furnace, 0, 2); world.setBlockMetadataWithNotify(x, y, z, this.side(token.args[0]), 2); return;
			case "anvil":      world.setBlock(x, y, z, Blocks.anvil, this.side(token.args[0]) < 4 ? 1 : 0, 2); return;
			case "vine":       world.setBlock(x, y, z, Blocks.vine, 1 << Direction.facingToDirection[this.side(token.args[0])], 2); return;
			case "torch":      world.setBlock(x, y, z, Blocks.torch, token.args.length==0 ? 5 : torchMeta(this.side(token.args[0])), 2); return;
			case "trapdoor":   world.setBlock(x, y, z, (Block)this.substitute(Blocks.trapdoor, 0)[0], trapdoorMeta(this.side(token.args[0])) + (token.hasArg("open") ? 4 : 0) + (token.hasArg("top") ? 8 : 0), 2); return;
			case "door":       this.placeDoor(world, token, x, y, z); return;
			case "lantern":    this.placeLantern(world, token.hasArg("hang"), x, y, z); return;
			case "pot":        this.placePot(world, structureBB, token.args[0], x, y, z); return;
			case "chest":      this.placeChest(world, token, x, y, z); return;
			case "painting":
			case "frame":      this.hang(world, token, x, y, z); return;
			case "rail":       world.setBlock(x, y, z, Blocks.rail, this.side(token.args[0].equals("u") ? "right" : "back") < 4 ? 0 : 1, 2); return;
			case "flower":     this.placeFlower(world, x, y, z); return;
			case "cactus":     world.setBlock(x, y, z, Blocks.cactus, 0, 2); return;
			case "special":    this.placeSpecial(world, token, x, y, z); return;
			case "mod":
			case "modfacing":  this.placeModBlock(world, token, x, y, z); return;
			default: throw new IllegalArgumentException(this.blueprintName() + ": unknown block " + token.kind);
		}
	}
	
	
	// --- Blocks --- //
	
	private Object[] substitute(Block block, int meta)
	{
		return StructureVillageVN.getBiomeSpecificBlockObject(block, meta, this.materialType, this.biome, this.disallowModSubs);
	}
	
	protected void setBiomeBlock(World world, Block block, int meta, int x, int y, int z)
	{
		Object[] blockObject = this.substitute(block, meta);
		world.setBlock(x, y, z, (Block)blockObject[0], (Integer)blockObject[1], 2);
	}
	
	/** Lets some of the plain stone turn mossy, unless the biome substitution replaced it */
	private void markMossy(World world, int u, int v, int w, int x, int y, int z)
	{
		int[] uvw = new int[]{u, v, w};
		Block block = world.getBlock(x, y, z);
		this.coordsCobblestone = FunctionsVN.addSingleCoordinate(block, Blocks.cobblestone, null, this.coordsCobblestone, uvw);
		this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(block, Blocks.stonebrick, null, this.coordsStoneBrick, uvw);
	}
	
	private int color(Token token)
	{
		String color = token.args[0];
		if (!color.startsWith("town")) {return Integer.parseInt(color);}
		if (!GeneralConfig.useVillageColors) {return token.intArg(1, 0);}
		int[] colors = new int[]{this.townColor, this.townColor2, this.townColor3, this.townColor4, this.townColor5, this.townColor6, this.townColor7};
		return colors[Integer.parseInt(color.substring(4))-1] & 15;
	}
	
	private static Block stairsBlock(String material)
	{
		switch (material)
		{
			case "wood":       return Blocks.oak_stairs;
			case "cobble":     return Blocks.stone_stairs;
			case "stonebrick": return Blocks.stone_brick_stairs;
			case "brick":      return Blocks.brick_stairs;
			case "sandstone":  return Blocks.sandstone_stairs;
			default: throw new IllegalArgumentException("Unknown stairs material " + material);
		}
	}
	
	private void placeSlab(World world, Token token, int x, int y, int z)
	{
		int top = token.hasArg("top") ? 8 : 0;
		switch (token.args[0])
		{
			case "wood":       this.setBiomeBlock(world, Blocks.wooden_slab, top, x, y, z); return;
			case "cobble":     this.setBiomeBlock(world, Blocks.stone_slab, 3+top, x, y, z); return;
			case "stonebrick": this.setBiomeBlock(world, Blocks.stone_slab, 5+top, x, y, z); return;
			case "brick":      this.setBiomeBlock(world, Blocks.stone_slab, 4+top, x, y, z); return;
			case "sandstone":  this.setBiomeBlock(world, Blocks.stone_slab, 1+top, x, y, z); return;
			default: throw new IllegalArgumentException("Unknown slab material " + token.args[0]);
		}
	}
	
	private void placeDoor(World world, Token token, int x, int y, int z)
	{
		Block door = (Block)this.substitute(Blocks.wooden_door, 0)[0];
		world.setBlock(x, y, z, door, doorMeta(this.side(token.args[0])), 2);
		world.setBlock(x, y+1, z, door, token.hasArg("right") ? 9 : 8, 2);
	}
	
	private void placeLantern(World world, boolean hanging, int x, int y, int z)
	{
		Object[] lantern = ModObjects.chooseModLanternBlock(hanging);
		world.setBlock(x, y, z, (Block)lantern[0], lantern[0]==Blocks.torch ? 5 : (Integer)lantern[1], 2);
	}
	
	private void placeFlower(World world, int x, int y, int z)
	{
		int flower = this.randomAt(world, x, y, z).nextInt(10); // Nine red flowers, and the dandelion
		if (flower == 9) {world.setBlock(x, y, z, Blocks.yellow_flower, 0, 2);}
		else {world.setBlock(x, y, z, Blocks.red_flower, flower, 2);}
	}
	
	private void placePot(World world, StructureBoundingBox structureBB, String plant, int x, int y, int z)
	{
		Block block; int meta = 0;
		switch (plant)
		{
			case "poppy":     block = Blocks.red_flower; break;
			case "dandelion": block = Blocks.yellow_flower; break;
			case "cactus":    block = Blocks.cactus; break;
			case "fern":      block = Blocks.tallgrass; meta = 2; break;
			case "mushroom":  block = Blocks.red_mushroom; break;
			case "sapling":
				Object[] sapling = this.substitute(Blocks.sapling, 0);
				block = (Block)sapling[0]; meta = (Integer)sapling[1];
				break;
			default: throw new IllegalArgumentException("Unknown potted plant " + plant);
		}
		StructureVillageVN.generateStructureFlowerPot(world, structureBB, this.randomAt(world, x, y, z), x, y, z, block, meta);
	}
	
	private void placeChest(World world, Token token, int x, int y, int z)
	{
		world.setBlock(x, y, z, (Block)this.substitute(Blocks.chest, 0)[0], 0, 2);
		world.setBlockMetadataWithNotify(x, y, z, this.side(token.args[0]), 2); // The chest picks its own facing when it's placed
		TileEntity tileEntity = world.getTileEntity(x, y, z);
		if (!(tileEntity instanceof IInventory)) {return;}
		
		// A pool name may hold a colon of its own
		StringBuilder pool = new StringBuilder(token.args[1]);
		for (int i=2; i<token.args.length; i++) {pool.append(':').append(token.args[i]);}
		
		Random random = this.randomAt(world, x, y, z);
		ChestGenHooks loot = ChestGenHooks.getInfo(pool.toString());
		WeightedRandomChestContent[] items = loot.getItems(random);
		// Some mods fill a pool but leave its count at zero, because their own building rolls for it. This is Forestry's roll.
		int count = loot.getMax() > 0 ? loot.getCount(random) : 5 + random.nextInt(4) + random.nextInt(4);
		if (items.length > 0) {WeightedRandomChestContent.generateChestContents(random, items, (IInventory)tileEntity, count);}
	}
	
	private void placeModBlock(World world, Token token, int x, int y, int z)
	{
		boolean facing = token.kind.equals("modfacing");
		Block block = Block.getBlockFromName(token.args[0].replaceFirst("\\.", ":"));
		if (block == null || block == Blocks.air)
		{
			// The other mod turned this block off
			String fallback = facing ? "" : token.arg(2, "");
			if (fallback.equals("table")) {this.setBiomeBlock(world, Blocks.crafting_table, 0, x, y, z);}
			else {this.setBiomeBlock(world, Blocks.stonebrick, 0, x, y, z);}
			return;
		}
		world.setBlock(x, y, z, block, token.intArg(1, 0), 2);
		if (!facing) {return;}
		
		TileEntity tileEntity = world.getTileEntity(x, y, z);
		if (tileEntity == null) {return;}
		NBTTagCompound tag = new NBTTagCompound();
		tileEntity.writeToNBT(tag);
		tag.setByte("Direction", (byte)this.side(token.args[2]));
		tileEntity.readFromNBT(tag);
		tileEntity.markDirty();
	}
	
	
	// --- Entities --- //
	
	private void hang(World world, Token token, int x, int y, int z)
	{
		int side = this.side(token.args[0]);
		int direction = Direction.facingToDirection[side];
		int wallX = x - Direction.offsetX[direction], wallZ = z - Direction.offsetZ[direction];
		Random random = this.randomAt(world, x, y, z);
		
		if (token.kind.equals("frame"))
		{
			EntityItemFrame frame = new EntityItemFrame(world, wallX, y, wallZ, direction);
			ItemStack stack = this.framedItem(world, random);
			if (stack != null) {frame.setDisplayedItem(stack);}
			world.spawnEntityInWorld(frame);
		}
		else
		{
			// The first seven paintings are one block in size
			EntityPainting painting = new EntityPainting(world, wallX, y, wallZ, direction);
			painting.art = EntityPainting.EnumArt.values()[random.nextInt(7)];
			painting.setDirection(direction);
			world.spawnEntityInWorld(painting);
		}
	}
	
	private void spawnVillager(World world, StructureBoundingBox structureBB, Blueprint blueprint)
	{
		int profession = this.villagerProfession();
		if (profession < 0) {return;}
		
		List<int[]> spots = new ArrayList<int[]>();
		for (int v=0; v<blueprint.height; v++) {for (int w=0; w<blueprint.depth; w++) {for (int u=0; u<blueprint.width; u++) {
			Token token = blueprint.get(u, v, w);
			if (token != null && token.kind.equals("villager")) {spots.add(new int[]{u, v, w});}
		}}}
		if (spots.isEmpty()) {return;}
		
		// Every chunk of the building picks the same spot, and only the chunk that holds it spawns the villager
		Random random = this.randomAt(world, this.boundingBox.minX, this.boundingBox.minY, this.boundingBox.minZ);
		int[] uvw = spots.get(random.nextInt(spots.size()));
		int x = this.getXWithOffset(uvw[0], uvw[2]), y = this.getYWithOffset(uvw[1]), z = this.getZWithOffset(uvw[0], uvw[2]);
		if (!structureBB.isVecInside(x, y, z)) {return;}
		
		EntityVillager villager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, this.villagerCareer(), 0);
		// Hardly above the floor: half a block up, the head would be in the ceiling of a room two blocks high
		villager.setLocationAndAngles(x + 0.5D, y + 0.1D, z + 0.5D, random.nextFloat()*360F, 0F);
		world.spawnEntityInWorld(villager);
	}
	
	/** The same random numbers for the same spot, however the chunks around it load */
	protected Random randomAt(World world, int x, int y, int z)
	{
		return new Random(world.getSeed() + FunctionsVN.getUniqueLongForXYZ(x, y, z));
	}
	
	
	// --- Directions. World sides are Minecraft's: 2 north, 3 south, 4 west, 5 east --- //
	
	/** The world side that a blueprint direction points to */
	public int side(String direction)
	{
		int du = 0, dw = 0;
		switch (direction)
		{
			case "back":  dw = 1; break;
			case "front": dw = -1; break;
			case "right": du = 1; break;
			case "left":  du = -1; break;
			default: throw new IllegalArgumentException(this.blueprintName() + ": unknown direction " + direction);
		}
		int dx = this.getXWithOffset(du, dw) - this.getXWithOffset(0, 0);
		int dz = this.getZWithOffset(du, dw) - this.getZWithOffset(0, 0);
		return dz < 0 ? 2 : dz > 0 ? 3 : dx < 0 ? 4 : 5;
	}
	
	private int logMeta(String axis)
	{
		if (axis.isEmpty()) {return 0;}
		return this.side(axis.equals("u") ? "right" : "back") >= 4 ? 4 : 8;
	}
	
	private static int stairsMeta(int side)   {return side==5 ? 0 : side==4 ? 1 : side==3 ? 2 : 3;}
	private static int torchMeta(int side)    {return side==5 ? 1 : side==4 ? 2 : side==3 ? 3 : 4;}
	private static int trapdoorMeta(int side) {return side==3 ? 0 : side==2 ? 1 : side==5 ? 2 : 3;}
	private static int doorMeta(int side)     {return side==4 ? 0 : side==2 ? 1 : side==5 ? 2 : 3;}
}
