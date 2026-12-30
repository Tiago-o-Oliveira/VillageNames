package astrotibs.villagenames.village.modstructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.village.modstructures.blueprint.Blueprint.Token;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintBuildings.Building;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintComponent;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.VillagerRegistry;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.AlleleManager;
import net.minecraft.block.Block;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.config.Configuration;

/** Village versions of the bee house of Forestry */
public class Forestry
{
	public static final String MOD_ID = "Forestry";
	public static final String CATEGORY = "forestry";
	
	private static final int BEEKEEPER = 80; // Fixed in Forestry
	private static final int FARMER = 0;
	
	private static final int APIARY = 0, ESCRITOIRE = 1; // Metadata
	
	private static boolean stockApiaries = true;
	private static float escritoireChance = 0.5F;
	
	public static final List<Building> BUILDINGS = Arrays.asList(
			new Building(MOD_ID, CATEGORY, "Bee House", "forestry.apiculture.worldgen.ComponentVillageBeeHouse", "15, 1, 0, 1, 1")
				.with(VillageType.PLAINS, "FoPlBeeHs", PlainsBeeHouse::new)
				.with(VillageType.DESERT, "FoDeBeeHs", DesertBeeHouse::new)
				.with(VillageType.TAIGA, "FoTaBeeHs", TaigaBeeHouse::new)
				.with(VillageType.SAVANNA, "FoSaBeeHs", SavannaBeeHouse::new)
				.with(VillageType.SNOWY, "FoSnBeeHs", SnowyBeeHouse::new)
				.with(VillageType.JUNGLE, "FoJuBeeHs", JungleBeeHouse::new)
				.with(VillageType.SWAMP, "FoSwBeeHs", SwampBeeHouse::new)
				.with(VillageType.GROVE, "FoGrBeeHs", GroveBeeHouse::new)
			);
	
	public static void loadConfig(Configuration config)
	{
		stockApiaries = config.getBoolean("Stocked apiaries", CATEGORY, true, "The apiaries of the village bee house come with a princess, a drone, and sometimes frames.");
		escritoireChance = config.getFloat("Escritoire chance", CATEGORY, 0.5F, 0F, 1F, "How often the village bee house has an escritoire.");
	}
	
	
	// --- Bee House --- //
	
	private abstract static class BeeHouse extends BlueprintComponent
	{
		// The beekeeper, or a farmer if Forestry's villagers are turned off
		@Override protected int villagerProfession() {return VillagerRegistry.getRegisteredVillagers().contains(BEEKEEPER) ? BEEKEEPER : FARMER;}
		
		@Override
		protected void placeSpecial(World world, Token token, int x, int y, int z)
		{
			switch (token.args[0])
			{
				case "apiary":
					TileEntity apiary = place(world, "apiculture", APIARY, x, y, z);
					if (apiary != null && stockApiaries) {Bees.stock(world, this.randomAt(world, x, y, z), apiary);}
					return;
				case "escritoire":
					if (this.randomAt(world, x, y, z).nextFloat() < escritoireChance) {placeEscritoire(world, this.side(token.args[1]), x, y, z);}
					return;
				default:
					super.placeSpecial(world, token, x, y, z);
			}
		}
		
		private static void placeEscritoire(World world, int side, int x, int y, int z)
		{
			TileEntity escritoire = place(world, "core", ESCRITOIRE, x, y, z);
			if (escritoire == null) {return;}
			NBTTagCompound tag = new NBTTagCompound();
			escritoire.writeToNBT(tag);
			tag.setInteger("Orientation", side);
			escritoire.readFromNBT(tag);
			escritoire.markDirty();
		}
		
		/** The tile entity of the block, or null if Forestry doesn't have the block */
		private static TileEntity place(World world, String name, int meta, int x, int y, int z)
		{
			Block block = GameRegistry.findBlock(MOD_ID, name);
			if (block == null) {return null;}
			world.setBlock(x, y, z, block, meta, 2);
			return world.getTileEntity(x, y, z);
		}
	}
	
	/** Kept apart, so that Forestry's classes only load when Forestry is there */
	private static class Bees
	{
		private static final int FIRST_FRAME_SLOT = 9, FRAME_SLOTS = 3;
		private static final double UNCOMMON_BEE_CHANCE = 0.2;
		
		static void stock(World world, Random random, TileEntity apiary)
		{
			if (BeeManager.beeRoot == null || BeeManager.villageBees == null || BeeManager.villageBees[0].isEmpty()) {return;}
			IBeeHousing housing = (IBeeHousing)apiary;
			housing.getBeeInventory().setQueen(randomBee(world, random, apiary, EnumBeeType.PRINCESS));
			housing.getBeeInventory().setDrone(randomBee(world, random, apiary, EnumBeeType.DRONE));
			for (int i=0; i<FRAME_SLOTS; i++) {((IInventory)apiary).setInventorySlotContents(FIRST_FRAME_SLOT+i, randomFrame(random));}
			apiary.markDirty();
		}
		
		/** Each kind of frame in a fifth of the slots, as in the original */
		private static ItemStack randomFrame(Random random)
		{
			String[] frames = new String[]{"frameUntreated", "frameImpregnated", "frameProven"};
			int roll = random.nextInt(5);
			return roll < frames.length ? GameRegistry.findItemStack(MOD_ID, frames[roll], 1) : null;
		}
		
		/** One of Forestry's village bees, preferably one that can live here */
		private static ItemStack randomBee(World world, Random random, TileEntity apiary, EnumBeeType type)
		{
			List<IBeeGenome> uncommon = BeeManager.villageBees[1];
			boolean isUncommon = uncommon != null && !uncommon.isEmpty() && random.nextDouble() < UNCOMMON_BEE_CHANCE;
			
			BiomeGenBase biome = world.getBiomeGenForCoords(apiary.xCoord, apiary.zCoord);
			EnumTemperature temperature = EnumTemperature.getFromBiome(biome, apiary.xCoord, apiary.yCoord, apiary.zCoord);
			EnumHumidity humidity = EnumHumidity.getFromValue(biome.rainfall);
			List<IBeeGenome> candidates = new ArrayList<IBeeGenome>();
			for (IBeeGenome genome : isUncommon ? uncommon : BeeManager.villageBees[0])
			{
				if (AlleleManager.climateHelper.isWithinLimits(temperature, humidity,
						genome.getPrimary().getTemperature(), genome.getToleranceTemp(),
						genome.getPrimary().getHumidity(), genome.getToleranceHumid())) {candidates.add(genome);}
			}
			if (candidates.isEmpty()) {candidates = BeeManager.villageBees[0];}
			
			IBeeGenome genome = candidates.get(random.nextInt(candidates.size()));
			return BeeManager.beeRoot.getMemberStack(BeeManager.beeRoot.getBee(world, genome), type.ordinal());
		}
	}
	
	public static class PlainsBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/plains_bee_house";}}
	public static class DesertBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/desert_bee_house";}}
	public static class TaigaBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/taiga_bee_house";}}
	public static class SavannaBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/savanna_bee_house";}}
	public static class SnowyBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/snowy_bee_house";}}
	public static class JungleBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/jungle_bee_house";}}
	public static class SwampBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/swamp_bee_house";}}
	public static class GroveBeeHouse extends BeeHouse {@Override protected String blueprintName() {return "forestry/grove_bee_house";}}
}
