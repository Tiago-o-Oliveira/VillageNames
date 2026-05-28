package astrotibs.villagenames.village.modstructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

import astrotibs.villagenames.VillageNames;
import astrotibs.villagenames.banner.TileEntityBanner;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.ModComponentConfigHandler;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModConfigs;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.BlockPos;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.biomestructures.BlueprintData;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.ChestGenHooks;

public class DragonQuestRespectMod {
	
	// -------------------- //
    // --- Start Pieces --- //
	// -------------------- //
	
	// --- Mini Medal King Well --- //
	// designed by AstroTibs
    
    public static class MiniMedalWell extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path
        private static final String[] foundationPattern = new String[]{
        		"    PPP  ",
        		"    PPP  ",
        		"    PPP  ",
        		"    PPP  ",
        		"    PPP  ",
        		"   PPPPP ",
            	"  PPPPPPP",
            	"PPPFFFFPP",
            	"PPPF  FPP",
            	"PPPF  FPP",
            	" PPFFFFPP",
            	"  PPPPPP ",
            	"  FPPPPF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 19;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 14; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1 + 2 + 4 + 8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
	    public MiniMedalWell() {}
		
		@SuppressWarnings("rawtypes")
		public MiniMedalWell(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
		{
		    super(chunkManager, componentType, random, posX, posZ, components, villageSize);
    		
		    // Establish orientation and bounding box
            this.coordBaseMode = random.nextInt(4);
            switch (this.coordBaseMode)
            {
	            case 0: // North
	            case 2: // South
                    this.boundingBox = new StructureBoundingBox(posX, 64, posZ, posX + STRUCTURE_WIDTH-1, 64 + STRUCTURE_HEIGHT-1, posZ + STRUCTURE_DEPTH-1);
                    break;
                default: // 1: East; 3: West
                    this.boundingBox = new StructureBoundingBox(posX, 64, posZ, posX + STRUCTURE_DEPTH-1, 64 + STRUCTURE_HEIGHT-1, posZ + STRUCTURE_WIDTH-1);
            }
		}
		
		/*
		 * Add the paths that lead outward from this structure
		 */
		@SuppressWarnings("rawtypes")
		@Override
		public void buildComponent(StructureComponent start, List components, Random random)
		{
    		if (GeneralConfig.debugMessages)
    		{
    			LogHelper.info(
    					this.materialType + Reference.SPACE_1 +  this.villageType + " village generated in "
    					+ this.worldChunkMngr.getBiomeGenAt((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2).biomeName
    					+ " at x=" + (this.boundingBox.minX+this.boundingBox.maxX)/2 + ", y=" + (this.boundingBox.minY+this.boundingBox.maxY)/2 + ", z=" + (this.boundingBox.minZ+this.boundingBox.maxZ)/2
    					+ " with town center: " + start.getClass().toString().substring(start.getClass().toString().indexOf(Reference.DOLLARSIGN)+1) + " and coordBaseMode: " + this.coordBaseMode
    					);
    		}

			// Northward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + new int[]{3,7,4,3}[this.coordBaseMode], this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + new int[]{2,3,8,4}[this.coordBaseMode], 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + new int[]{4,8,3,2}[this.coordBaseMode], this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + new int[]{3,4,7,3}[this.coordBaseMode], 1, this.getComponentType());
		}
		
		/*
		 * Construct the structure
		 */
		@Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
			if (this.field_143015_k < 0)
            {
        		this.field_143015_k = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, MEDIAN_BORDERS, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
        	// Generate or otherwise obtain village name and banner and colors
        	BlockPos signpos = new BlockPos(2,14,0);
        	
        	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world,
        			this.getXWithOffset(signpos.getX(), signpos.getZ()),
        			this.getYWithOffset(signpos.getY()),
        			this.getZWithOffset(signpos.getX(), signpos.getZ()));
        	
        	// Load the values of interest into memory
        	if (this.townColor==-1) {this.townColor = villageNBTtag.getInteger(Reference.KEY_townColor);}
        	if (this.townColor2==-1) {this.townColor2 = villageNBTtag.getInteger(Reference.KEY_townColor2);}
        	if (this.townColor3==-1) {this.townColor3 = villageNBTtag.getInteger(Reference.KEY_townColor3);}
        	if (this.townColor4==-1) {this.townColor4 = villageNBTtag.getInteger(Reference.KEY_townColor4);}
        	if (this.townColor5==-1) {this.townColor5 = villageNBTtag.getInteger(Reference.KEY_townColor5);}
        	if (this.townColor6==-1) {this.townColor6 = villageNBTtag.getInteger(Reference.KEY_townColor6);}
        	if (this.townColor7==-1) {this.townColor7 = villageNBTtag.getInteger(Reference.KEY_townColor7);}
        	if (this.namePrefix.equals(Reference.EMPTYSTRING)) {this.namePrefix = villageNBTtag.getString(Reference.KEY_namePrefix);}
        	if (this.nameRoot.equals(Reference.EMPTYSTRING)) {this.nameRoot = villageNBTtag.getString(Reference.KEY_nameRoot);}
        	if (this.nameSuffix.equals(Reference.EMPTYSTRING)) {this.nameSuffix = villageNBTtag.getString(Reference.KEY_nameSuffix);}

        	WorldChunkManager chunkManager= world.getWorldChunkManager();
        	int posX = (this.boundingBox.minX+this.boundingBox.maxX)/2; int posZ = (this.boundingBox.minZ+this.boundingBox.maxZ)/2;
            BiomeGenBase biome = chunkManager.getBiomeGenAt(posX, posZ);
			Map<String, ArrayList<String>> mappedBiomes = VillageGeneratorConfigHandler.unpackBiomes(VillageGeneratorConfigHandler.spawnBiomesNames);
            
			if (this.villageType==null || this.materialType==null)
			{
				try {
	            	String mappedVillageType = (String) (mappedBiomes.get(Reference.KEY_VillageTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(biome.biomeName));
	            	if (mappedVillageType.equals(Reference.EMPTYSTRING)) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
	            	else {this.villageType = FunctionsVN.VillageType.getVillageTypeFromName(mappedVillageType, FunctionsVN.VillageType.PLAINS);}
	            	}
				catch (Exception e) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
				
				try {
	            	String mappedMaterialType = (String) (mappedBiomes.get(Reference.KEY_MaterialTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(biome.biomeName));
	            	if (mappedMaterialType.equals(Reference.EMPTYSTRING)) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
	            	else {this.materialType = FunctionsVN.MaterialType.getMaterialTypeFromName(mappedMaterialType, FunctionsVN.MaterialType.OAK);}
	            	}
				catch (Exception e) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
				
				// Check if this biome was specified as "noSub" via "Spawn Biome Names" config entry
				try {
	            	String mappedBlockModSubs = (String) (mappedBiomes.get(Reference.KEY_DisallowBlockSubs)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(biome.biomeName));
	            	if (mappedBlockModSubs.toLowerCase().trim().equals(Reference.KEY_nosub)) {this.disallowModSubs = true;}
	            	else {this.disallowModSubs = false;}
	            	}
				catch (Exception e) {this.disallowModSubs = false;}
				// Check if this biome was specified as "noSub" via "Disallow Block Subs From Biome Tag"
				if (!this.disallowModSubs)
				{
					boolean breakLoop = false;
	    			try {
	    				for (String configBiomeTag : VillageGeneratorConfigHandler.disallowBlockSubsFromBiomeTag)
	    				{
	    					for (BiomeDictionary.Type biomeTag : BiomeDictionary.getTypesForBiome(biome))
	        				{
	        					if (biomeTag.name().toLowerCase().equals(configBiomeTag.trim().toLowerCase()))
	        					{
	        						this.disallowModSubs = true;
	        						breakLoop = true;
	        						break;
	        					}
	        				}
	    					if (breakLoop) {break;}
	    				}
	            	}
	    			catch (Exception e) {this.disallowModSubs = false;}
				}
			}
			
			
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
        	
        	
            // Decor
            int[][] decorUVW = new int[][]{
            	{1,13,7}, 
            	{2,13,11}, {2,13,10}, 
            };  
            
            for (int j=0; j<decorUVW.length; j++)
            {
            	// Get coordinates
            	int[] uvw = decorUVW[j];
            	
            	// Set random seed
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(uvw[1]),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
            			);
            	
            	int decorHeightY;
            	
            	// Get ground level
            	if (this.decorHeightY.size()<(j+1))
            	{
            		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
            		// Add new ground level
            		decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
            		this.decorHeightY.add(decorHeightY);
            	}
            	else
            	{
            		// There is already (presumably) a value for this ground level, so this decor is being multiply generated.
            		// Retrieve ground level
            		decorHeightY = this.decorHeightY.get(j);
            	}
            	
            	
            	// Generate decor
            	ArrayList<BlueprintData> decorBlueprint = StructureVillageVN.getRandomDecorBlueprint(this.villageType, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ, 
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 3,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
            
            
            // --- First, build the well part --- //
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Well corner posts
            	{3,14,5, 3,14,5}, {6,14,5, 6,14,5}, 
            	{3,14,2, 3,14,2}, {6,14,2, 6,14,2}, 
            	// Well rim
            	{3,10,5, 6,13,5}, 
            	{3,10,3, 3,13,4}, {6,10,3, 6,13,4}, 
            	{3,10,2, 6,13,2}, 
            	// Well bottom, except for the hole at 4, 10, 4
            	{5,10,4, 5,10,4}, 
            	{4,10,3, 5,10,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{4,14,5, 5,14,5, 2}, 
        		{3,14,3, 3,14,4, 0}, {6,14,3, 6,14,4, 1}, 
        		{4,14,2, 5,14,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	{3,15,5, 3,16,5}, {6,15,5, 6,16,5}, 
            	{3,15,2, 3,16,2}, {6,15,2, 6,16,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Well roof
        		{3,17,5, 6,17,5, 2}, 
        		{3,18,4, 6,18,4, 2}, 
        		{3,17,3, 3,17,4, 0+4}, {6,17,3, 6,17,4, 1+4}, 
        		{3,18,3, 6,18,3, 3}, 
        		{3,17,2, 6,17,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
        	
            // Glazed terracotta
        	int[] glazedTerracottaOrientations = new int[] {0, 1, 2, 3};
        	if (this.coordBaseMode <= 1)
        	{
        		glazedTerracottaOrientations = new int[] {2, 3, 0, 1};
        	}
        	Object[] tryGlazedTerracotta;
        	int glazedTerracottaColorMeta = GeneralConfig.useVillageColors ? this.townColor: 4; // Yellow
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{4,17,4, glazedTerracottaOrientations[3]}, {5,17,4, glazedTerracottaOrientations[0]}, 
        		{4,17,3, glazedTerracottaOrientations[2]}, {5,17,3, glazedTerracottaOrientations[1]}, 
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(glazedTerracottaColorMeta, StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, glazedTerracottaColorMeta, uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
        	
        	
            // Sign
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
            if (GeneralConfig.nameSign)
            {
            	int signU = 2;
    			int signV = 14;
    			int signW = 0;
    			int signO = 4; // Right-facing
                int signX = this.getXWithOffset(signU, signW);
                int signY = this.getYWithOffset(signV);
                int signZ = this.getZWithOffset(signU, signW);
                boolean isHanging=false;
                
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
        		// Put a cobblestone underneath
        		int[] uvw = new int[] {signU, signV-1, signW};
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    			
        		// Put the sign
    			world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(signO, this.coordBaseMode, isHanging), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX, signY, signZ, signContents);
            }
        	
    		
			// Banner    		
    		if (GeneralConfig.villageBanners)
    		{
    			Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    			
        		if (testForBanner!=null)
    			{
                    int bannerU = 7;
        			int bannerV = 14;
        			int bannerW = 0;
        			int bannerO = 12; // Left-facing
        			boolean isHanging=false;

            		// Put a cobblestone underneath
            		int[] uvw = new int[] {bannerU, bannerV-1, bannerW};
        			this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
        			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
        			
        			int bannerX = this.getXWithOffset(bannerU, bannerW);
        			int bannerY = this.getYWithOffset(bannerV);
                    int bannerZ = this.getZWithOffset(bannerU, bannerW);
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(bannerO, this.coordBaseMode, isHanging), 2);
    				
    				// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				
    				ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
    				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
    				
    				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
    		}
    		
    		
    		// Pick whether this will have a King chamber
    		
        	Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(
    							this.boundingBox.minX,
    							this.boundingBox.minY,
    							this.boundingBox.minZ)
    							);
    		
    		if (randomFromXYZ.nextFloat() < ModComponentConfigHandler.dragonQuestRespectModMiniMedalWellChanceForKing)
    		{
            	// Air
            	for(int[] uvwuvw : new int[][]{
            		{4,4,10, 4,4,10}, 
            		{4,4,8, 4,4,8}, 
            		{4,4,6, 4,4,6}, 
                	{3,4,6, 3,4,10}, {5,4,6, 5,4,10}, 

                	{2,3,5, 6,3,11}, 
                	
            		{3,1,11, 5,2,11}, 
            		{2,1,10, 2,2,10}, {4,1,10, 4,2,10}, {6,1,10, 6,2,10}, 
                	{2,1,6, 6,2,9}, 
                	{3,1,5, 5,2,5}, 
                	
                	// Ladder space
                	{4,1,4, 4,10,4}, 
                	})
                {
                	this.fillWithAir(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5]);
                }
            	
            	
        		// Cobblestone
        		for(int[] uvwuvw : new int[][]{
        			// Back side of well
        			// Left side of well
        			{2,10,3, 2,10,5}, 
        			// Right side of well
        			// Front side of well
        			{2,6,5, 6,9,5}, 
        			{2,0,3, 6,9,3}, 
        			// Lantern bases
        			{2,8,4, 3,8,4}, {5,8,4, 6,8,4}, 
        			{2,6,4, 3,6,4}, {5,6,4, 6,6,4}, 
        			{3,0,4, 3,0,4}, {5,0,4, 5,0,4}, 
        			// Bottom
        			})
        		{
        			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
        			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
        		}
                
        		
            	// Try to establish polished diorite blocks used for the fireplace and chimney
            	Block biomePolishedDioriteStairsBlock;
            	Block biomePolishedDioriteSlabUpperBlock; int biomePolishedDioriteSlabUpperMeta;
            	
        		boolean useOnlyStone = false; // This flag will indicate to use stone instead of diorite, should we need to.
            	while (true)
            	{
                	// Polished diorite stairs
                	if (useOnlyStone) {biomePolishedDioriteStairsBlock = Blocks.stone_brick_stairs;} // Set to stone brick stairs
                	else
                	{
                		biomePolishedDioriteStairsBlock = ModObjects.chooseModPolishedDioriteStairsBlock(); 
                    	if (biomePolishedDioriteStairsBlock==null) // Try regular diorite stairs
                    	{
                    		// Trigger flag and reset
                    		useOnlyStone=true; 
                    		continue;
                    	}
                	}
                	
                	// Polished diorite slab (upper)
                	if (useOnlyStone) {blockObject = new Object[]{Blocks.stone_slab, 5+8};} // Set to stone brick
                	else
                	{
                		blockObject = ModObjects.chooseModPolishedDioriteSlabBlock(true);
                    	if (blockObject==null) // Try regular diorite block
                    	{
                    		// Trigger flag and reset
                    		useOnlyStone=true; 
                    		continue;
                    	}; 
                	}
                	biomePolishedDioriteSlabUpperBlock = (Block)blockObject[0]; biomePolishedDioriteSlabUpperMeta = (Integer)blockObject[1];
                	
                	// If you make it here, all blocks are either diorite-type or stone-type.
                	break;
                }
        		// Polished Diorite stairs
        		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        			{3,1,10, 1+4}, {5,1,10, 0+4}, 
        			})
        		{
        			this.placeBlockAtCurrentPosition(world, biomePolishedDioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
        			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomePolishedDioriteStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
        		}
                // Polished Diorite slab upper
            	for(int[] uvw : new int[][]{
            		{4,1,10}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, biomePolishedDioriteSlabUpperBlock, biomePolishedDioriteSlabUpperMeta, uvw[0], uvw[1], uvw[2], structureBB);
                	this.coordsStoneBrickSlabTop = FunctionsVN.addSingleCoordinate(biomePolishedDioriteSlabUpperBlock, Blocks.stonebrick, null, this.coordsStoneBrickSlabTop, uvw);
                }
            	
            	
            	// Hype of Hepaitos
                Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
            	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
        		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
        		{
                	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
        		}
                for (int[] uvwo : new int[][]{
                	// Orientation of handle
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	
                	// On the desk
                	{5,2,10, 0}, 
                	// Sides of the chamber
                	{1,2,9, 3}, {7,2,9, 1}, 
                	{1,2,7, 3}, {7,2,7, 1}, 
                	// Sides of the column
                	{3,9,4, 3}, {5,9,4, 1}, 
                	{3,7,4, 3}, {5,7,4, 1}, 
                	{3,5,4, 3}, {5,5,4, 1}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    if (tryHypeOfHepaitos!=null)
                    {
                        world.setBlockMetadataWithNotify(
                        		this.getXWithOffset(uvwo[0], uvwo[2]), 
                        		this.getYWithOffset(uvwo[1]), 
                        		this.getZWithOffset(uvwo[0], uvwo[2]), 
                        		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                        		2 // Notify flag
                        		);
                    }
                }
        		
        		
        		// Wool - always red
                for (int[] uvwuvw : new int[][]{
                	{3,0,5, 5,0,11}, 
                	{4,0,4, 4,0,4}, 
            		})
                {
                	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.wool, 14, Blocks.wool, 14, false);
                }
                
                
            	// Chiseled Stone Brick
            	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBrickBlock = (Block)blockObject[0]; int biomeChiseledStoneBrickMeta = (Integer)blockObject[1];
            	for(int[] uvw : new int[][]{
                	// Front wall
            		{2,0,11}, {6,0,11}, 
            		{2,0,5}, {6,0,5}, 
                	})
                {
            		this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBrickBlock, StructureVillageVN.getMetadataWithOffset(biomeChiseledStoneBrickBlock, biomeChiseledStoneBrickMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
                }
                
                
                // Candle Stand which defaults into a diorite wall column
            	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
            	Block dioriteWallBlock = Blocks.cobblestone_wall;
            	int dioriteWallMeta = 0;
            	if (candleStandBlock==null)
            	{
            		candleStandBlock = Blocks.cobblestone_wall;
            		candleStandMeta=0;
            		Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject(); 
            		if (dioriteWallObject != null)
            		{
            			dioriteWallBlock=(Block)dioriteWallObject[0]; dioriteWallMeta=(Integer)dioriteWallObject[1];
            		}
            	}
            	for (int[] uvw : new int[][]{
            		{2,1,11}, {6,1,11}, 
            		{2,1,5}, {6,1,5}, 
            		})
                {
            		if (candleStandBlock==null)
                	{
            			int[] uvwuvw = new int[] {uvw[0], uvw[1], uvw[2], uvw[0], uvw[1]+2, uvw[2]};
            			
                    	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
                    	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
                	}
            		else
            		{
            			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
            			this.fillWithAir(world, structureBB, uvw[0], uvw[1]+1, uvw[2], uvw[0], uvw[1]+1, uvw[2]);
            		}
                }
        		
        		
        		// Stone Brick
        		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
        		for (int[] uvwuvw : new int[][]{
        			// Back wall
        			{1,4,12, 7,5,12}, 
        			{1,1,12, 2,3,12}, {4,1,12, 4,3,12}, {6,1,12, 7,3,12}, 
        			{1,0,12, 7,0,12}, 
        			// Left wall
        			{1,0,11, 1,5,11}, 
        			{1,4,6, 1,5,10}, 
        			{1,1,9, 1,1,9}, {1,3,9, 1,3,9}, 
        			{1,1,7, 1,1,7}, {1,3,7, 1,3,7}, 
        			{1,0,4, 1,5,5}, 
        			{1,0,6, 1,0,10}, 
        			// Right wall
        			{7,0,11, 7,5,11}, 
        			{7,4,6, 7,5,10}, 
        			{7,1,9, 7,1,9}, {7,3,9, 7,3,9}, 
        			{7,1,7, 7,1,7}, {7,3,7, 7,3,7}, 
        			{7,0,4, 7,5,5}, 
        			{7,0,6, 7,0,10}, 
        			// Front wall
        			{2,0,4, 2,4,4}, {6,0,4, 6,4,4}, 
        			// Ceiling
        			{2,5,10, 3,5,11}, {5,5,10, 6,5,11}, 
        			{2,5,8, 3,5,8}, {5,5,8, 6,5,8}, 
        			{2,5,5, 3,5,6}, {5,5,5, 6,5,6}, 
        			// Floor
        			{2,0,6, 2,0,10}, {6,0,6, 6,0,10}, 
        			})
        		{
        			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
        			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
        		}
                
                
                // Logs (Along)
            	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
                for(int[] uvwuvw : new int[][]{
                	{4,5,5, 4,5,11}, 
                	})
                {
                	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
                }
        		
        		
        		// Logs (Across)
        		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
        		for(int[] uvwuvw : new int[][]{
        			{2,5,9, 3,5,9}, {5,5,9, 6,5,9}, 
        			{2,5,7, 3,5,7}, {5,5,7, 6,5,7}, 
        			})
        		{
        			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
        		}
            	
            	
                // Glazed terracotta
            	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
            		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            		
            		// Column
            		{2,9,4, glazedTerracottaOrientations[2]}, {6,9,4, glazedTerracottaOrientations[0]}, 
            		{2,7,4, glazedTerracottaOrientations[2]}, {6,7,4, glazedTerracottaOrientations[0]}, 
            		{2,5,4, glazedTerracottaOrientations[2]}, {6,5,4, glazedTerracottaOrientations[0]}, 
            		
            		// Chamber
            		{0,2,9, glazedTerracottaOrientations[3]}, {8,2,9, glazedTerracottaOrientations[3]}, 
            		{0,2,7, glazedTerracottaOrientations[3]}, {8,2,7, glazedTerracottaOrientations[3]}, 
               		})
            	{
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(glazedTerracottaColorMeta, StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
            		if (tryGlazedTerracotta != null)
                	{
            			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
                	}
            		else
            		{
            			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, glazedTerracottaColorMeta, uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            		}
                }
            	
            	
            	// Quartz pillar (vertical)
            	for(int[] uvwuvw : new int[][]{
        			{3,1,12, 3,3,12}, {5,1,12, 5,3,12}, 
        			{1,1,10, 1,3,10}, {7,1,10, 7,3,10}, 
        			{1,1,8, 1,3,8}, {7,1,8, 7,3,8}, 
        			{1,1,6, 1,3,6}, {7,1,6, 7,3,6}, 
        			{3,1,4, 3,3,4}, {5,1,4, 5,3,4}, 
        			})
        		{
        			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.quartz_block, 2, Blocks.quartz_block, 0, false);	
        		}
                
            	
            	// Quartz block
            	for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{3,4,4}, {5,4,4}, 
                	}) {
                	this.placeBlockAtCurrentPosition(world, Blocks.quartz_block, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
            	
            	
            	// Quartz stairs
            	for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
                	{3,4,11, 3+4}, {5,4,11, 3+4}, 
            		{2,4,10, 1+4}, {6,4,10, 0+4}, 
            		{2,4,8, 1+4}, {6,4,8, 0+4}, 
            		{2,4,6, 1+4}, {6,4,6, 0+4}, 
                	{3,4,5, 2+4}, {5,4,5, 2+4}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, Blocks.quartz_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                }
            	
                
                // Lantern (Hanging)
            	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
                for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
                	{4,4,9}, 
                	{4,4,7}, 
                	}) {
                	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
                
                
                // Concrete
        		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 4); // Yellow
            	Block concreteBlock = Blocks.stained_hardened_clay;
            	int concreteMeta = GeneralConfig.useVillageColors ? townColor : 4; // Yellow
            	if (tryConcrete != null) // Default to terracotta
            	{
            		concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];
            	}
            	for (int[] uvw : new int[][]{
            		{2,4,11}, {4,4,11}, {6,4,11}, 
                	{2,4,9}, {6,4,9}, 
                	{2,4,7}, {6,4,7}, 
                	{2,4,5}, {4,4,5}, {6,4,5}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
            	
            	
            	// Flower pots
                int[] flowerPotContents = new int[] {
//                		0,  // Nothing
                		1,  // Poppy
                		2,  // Dandelion
                		3,  // Oak Sapling
                		4,  // Spruce Sapling
                		5,  // Birch Sapling
                		6,  // Jungle Sapling
//                		7,  // Red Mushroom
//                		8,  // Brown Mushroom
                		9,  // Cactus
//                		10, // Dead Bush
//                		11, // Fern
                		12, // Acacia Sapling
                		13  // Dark Oak Sapling
                };
            	for(int[] uvwm : new int[][]{
            		{3,2,10, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
            	})
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            	}
            	
                
                // Iron bars
                for(int[] uvw : new int[][]{
                	{2,1,10}, {6,1,10}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, Blocks.iron_bars, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
                
                
                // Ladder
            	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
            	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
            		{4,1,4, 4,10,4, 0}, 
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
                }
        		
        		
            	// Patterned banners
        		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    			if (testForBanner!=null && GeneralConfig.useVillageColors)
    			{
        			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
        				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        				
        				{3,3,5, 0, 4}, // Yellow
        				{5,3,5, 0, 4}, // Yellow
        				
        				{2,3,6, 1, 4}, // Yellow
        				{2,3,8, 1, 4}, // Yellow
        				{2,3,10, 1, 4}, // Yellow
        				
        				{6,3,6, 3, 4}, // Yellow
        				{6,3,8, 3, 4}, // Yellow
        				{6,3,10, 3, 4}, // Yellow
        			})
        			{
            			int bannerXBB = uvwoc[0];
            			int bannerYBB = uvwoc[1];
            			int bannerZBB = uvwoc[2];
            			
            			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
            			int bannerY = this.getYWithOffset(bannerYBB);
                        int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                        
                        boolean isHanging = true;
                        
                    	// Set the banner and its orientation
        				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
        				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwoc[3], this.coordBaseMode, true), 2);
        				
        				// Set the tile entity
        				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
        				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
        				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
        				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
        				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
        				
    					ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
        				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
        				
        				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
        				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
        				
        				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
        			}
    			}
                
    			
                if (!this.villagersGenerated)
                {
                	// Villager in the secret chamber
                	int[] entityPos = new int[] {4,1,11};
                	
                	int u = entityPos[0];
                	int v = entityPos[1];
                	int w = entityPos[2];
                	
                	// Try to make a Mini Medal King
                	EntityLiving testEntity = null;
                	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_mini_medal_king, world);}
        			catch (Exception e) {}
                	if (testEntity == null)
                	{
                		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, 1, 1, 0); // Librarian
                	}
                	
                	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(testEntity);
                	
                    
                	// Item Frames with Mini Medals
        			Item miniMedal = FunctionsVN.getItemFromName(ModObjects.miniMedal_DQRM);
        			if (miniMedal == null) {miniMedal = Items.emerald;}
        			
                    for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                    	{3,2,12, 2}, {4,3,12, 2}, {5,2,12, 2}, 
                    	})
                    {
                    	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                    	int y = this.getYWithOffset(uvwo[1]);
                    	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                    	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                    	
                    	if (itemFrame.onValidSurface())
                    	{
                    		itemFrame.setDisplayedItem(new ItemStack(miniMedal));
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    }
                }
    		}
    		else // Just place a chest
    		{
                // Cobblestone
                for(int[] uvwuvw : new int[][]{
                	// Under the chest
                	{3,9,3, 5,9,5}, 
                	})
                {
                	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
                }
                
                // Chests
            	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            	ChestGenHooks chestGenHook;
            	if (VillageNames.dragonQuestRespectModLoaded) {chestGenHook = ChestGenHooks.getInfo(Reference.DQRM_PAWN_SHOP);}
            	else {chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);}
            	
            	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{4,10,4, 2}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                	TileEntity te = world.getTileEntity(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]));
                	if (te instanceof IInventory)
                	{
        				// Only add loot if the chest hasn't had loot added before
        				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
        				{
        					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
        				}
                	}
                }
    		}
        	
            
    		// Water
    		for(int[] uvwuvw : new int[][]{
    			{4,11,3, 5,14,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
    		}
    		
            
    		// Entities
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{5,14,9, -1, 0}, 
	        			{1,14,4, -1, 0}, {8,14,3, -1, 0}, 
	        			{4,14,1, -1, 0}, 
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			
	        			// Nitwits more often than not
	        			if (GeneralConfig.enableNitwit && random.nextInt(3)==0) {entityvillager.setProfession(5);}
	        			else {entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], -12000-random.nextInt(12001));}
	        			
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 0.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
	                    		random.nextFloat()*360F, 0.0F);
	                    world.spawnEntityInWorld(entityvillager);
	        		}
            	}
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
    }
	
    
	// --- Plains Armory --- //
	// designed by THASSELHOFF and KibaTheBarbarian

	public static class PlainsArmory extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"          ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			"    FF    ",
    			"    PP    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsArmory() {}

		public PlainsArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
            
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{4,0,1, 3}, {5,0,1, 3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Front wall
    			{1,1,2, 1,3,2}, {8,1,2, 8,3,2}, 
    			{3,1,2, 3,1,2}, {6,1,2, 6,1,2}, 
    			{2,0,2, 7,0,2}, 
    			// Left wall
    			{1,0,3, 1,0,9}, 
    			// Right wall
    			{8,0,3, 8,0,9}, 
    			// Back wall
    			{1,1,10, 1,3,10}, {8,1,10, 8,3,10}, 
    			{2,0,10, 7,0,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{2,0,3, 7,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,0,2, 1,0,2}, {2,1,2, 2,1,2}, {3,2,2, 3,2,2}, {4,3,2, 5,3,2}, {6,2,2, 6,2,2}, {7,1,2, 7,1,2}, {8,0,2, 8,0,2}, 
            	// Left wall
            	{1,1,3, 1,1,3}, {1,2,4, 1,2,4}, {1,3,5, 1,3,5}, {1,4,6, 1,4,6}, {1,3,7, 1,3,7}, {1,2,8, 1,2,8}, {1,1,9, 1,1,9}, 
            	// Right wall
            	{8,1,3, 8,1,3}, {8,2,4, 8,2,4}, {8,3,5, 8,3,5}, {8,4,6, 8,4,6}, {8,3,7, 8,3,7}, {8,2,8, 8,2,8}, {8,1,9, 8,1,9}, 
            	// Back wall
            	{1,0,10, 1,0,10}, {2,1,10, 2,1,10}, {3,2,10, 3,2,10}, {4,3,10, 5,3,10}, {6,2,10, 6,2,10}, {7,1,10, 7,1,10}, {8,0,10, 8,0,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
			// Stripped Log (Vertical)
			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
	    	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				// Front wall
				{2,2,2, 2,3,2}, {3,3,2, 3,3,2}, {6,3,2, 6,3,2}, {7,2,2, 7,3,2}, 
				// Left wall
				{1,2,3, 1,3,3}, {1,3,4, 1,3,4}, {1,3,8, 1,3,8}, {1,2,9, 1,3,9}, 
				// Right wall
				{8,2,3, 8,3,3}, {8,3,4, 8,3,4}, {8,3,8, 8,3,8}, {8,2,9, 8,3,9}, 
				// Back wall
				{2,2,10, 2,3,10}, {3,3,10, 3,3,10}, {6,3,10, 6,3,10}, {7,2,10, 7,3,10}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
			}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{4,5,9, 5,5,9}, 
            	{2,5,6, 2,5,6}, {7,5,6, 7,5,6}, 
            	{4,5,3, 5,5,3}, 
            	
            	{2,4,9, 3,4,9}, {6,4,9, 7,4,9}, 
            	{2,4,7, 2,4,8}, {7,4,7, 7,4,8}, 
            	{2,4,4, 2,4,5}, {7,4,4, 7,4,5}, 
            	{2,4,3, 3,4,3}, {6,4,3, 7,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Above Counter
            	{3,4,8, 3,4,8}, {6,4,8, 6,4,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
        	// Chains
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	blockObject = ModObjects.chooseModChainObject(null);
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	for(int[] uvwuvw : new int[][]{
            	{2,2,8, 2,3,8}, {7,2,8, 7,3,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{2,1,8, 7,1,8}, 
            	// Above counter
            	{3,3,8, 6,3,8}, 
            	// Ceiling
            	{4,5,7, 5,5,9}, 
            	{2,5,6, 3,5,6}, {6,5,6, 7,5,6}, 
            	{4,5,3, 5,5,5}, 
            	
            	{4,4,9, 5,4,9}, 
            	{2,4,6, 2,4,6}, {7,4,6, 7,4,6}, 
            	{4,4,3, 5,4,3}, 
            	// Roof
            	{0,3,11, 2,3,11}, {4,4,11, 5,4,11}, {7,3,11, 9,3,11}, 
            	{0,3,8, 0,3,10}, {9,3,8, 9,3,10}, 
            	{0,4,6, 0,4,6}, {9,4,6, 9,4,6}, 
            	{0,3,2, 0,3,4}, {9,3,2, 9,3,4}, 
            	{0,3,1, 2,3,1}, {4,4,1, 5,4,1}, {7,3,1, 9,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{4,6,7, 5,6,8}, 
            	{3,6,6, 3,6,6}, {6,6,6, 6,6,6}, 
            	{4,6,4, 5,6,5}, 
            	
            	{4,5,10, 5,5,10}, 
            	{3,5,9, 3,5,9}, {6,5,9, 6,5,9}, 
            	{2,5,7, 2,5,8}, {7,5,7, 7,5,8}, 
            	{1,5,6, 1,5,6}, {8,5,6, 8,5,6}, 
            	{2,5,4, 2,5,5}, {7,5,4, 7,5,5}, 
            	{3,5,3, 3,5,3}, {6,5,3, 6,5,3}, 
            	{4,5,2, 5,5,2}, 
            	
            	{3,4,11, 3,4,11}, {6,4,11, 6,4,11}, 
            	{0,4,7, 0,4,7}, {9,4,7, 9,4,7}, 
            	{0,4,5, 0,4,5}, {9,4,5, 9,4,5}, 
            	{3,4,1, 3,4,1}, {6,4,1, 6,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,4,10, 2}, {2,4,10, 2}, {3,4,10, 0}, {6,4,10, 1}, {7,4,10, 2}, {8,4,10, 2}, 
        		{1,4,9, 0},                                                 {8,4,9, 1}, 
        		{1,4,8, 0},                                                 {8,4,8, 1}, 
        		{1,4,7, 2},                                                 {8,4,7, 2}, 
        		{1,4,5, 3},                                                 {8,4,5, 3}, 
        		{1,4,4, 0},                                                 {8,4,4, 1}, 
        		{1,4,3, 0},                                                 {8,4,3, 1}, 
        		{1,4,2, 3}, {2,4,2, 3}, {3,4,2, 0}, {6,4,2, 1}, {7,4,2, 3}, {8,4,2, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwuvwm : new int[][]{
        		{4,4,10, 5,4,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,5,7, 6,5,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,5,7, 3,5,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{4,6,6, 5,6,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,5,4, 6,5,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,5,4, 3,5,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{4,4,2, 5,4,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass, uvwuvwm[6], Blocks.stained_glass, uvwuvwm[6], false);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{2,1,6}, {7,1,6}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Left wall
    			{1,3,6, 1,3,6}, 
    			{1,2,5, 1,2,7}, 
    			{1,1,4, 1,1,8}, 
    			// Right wall
    			{8,3,6, 8,3,6}, 
    			{8,2,5, 8,2,7}, 
    			{8,1,4, 8,1,8}, 
    			// Back wall
    			{4,2,10, 5,2,10}, 
    			{3,1,10, 6,1,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Box (DQRM)
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock!=null)
        	{
        		for (int[] uvw : new int[][]{
                	// Front of store
                	{2,1,9}, {7,1,9}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
    		for (int[] uvwom : new int[][]{
            	// u, v, w
    			// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			// Pot content meta (in case it reverts to a flower pot)
    			
    			// Behind the counter
    			{2,1,3, 3, 0}, // Nothing 
    			{7,1,3, 1, 0}, // Nothing 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwom[3], this.coordBaseMode, false), uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwom[4], uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,9, 1}, {7,2,9, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{6,3,7, 2}, 
                	// Outside
                	{7,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{3,3,7, 2}, 
                	// Outside
                	{2,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{4,1,2, 2, 1, 1}, {5,1,2, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				{3,3,1, 2, 4}, // Yellow
    				{6,3,1, 2, 4}, // Yellow
    			})
    			{
        			int bannerXBB = uvwoc[0];
        			int bannerYBB = uvwoc[1];
        			int bannerZBB = uvwoc[2];
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    boolean isHanging = true;
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwoc[3], this.coordBaseMode, true), 2);
    				
    				// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				
    				if (GeneralConfig.useVillageColors)
    				{
    					NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
    	            			(this.boundingBox.minX+this.boundingBox.maxX)/2,
    	            			(this.boundingBox.minY+this.boundingBox.maxY)/2,
    	            			(this.boundingBox.minZ+this.boundingBox.maxZ)/2);
    					
    					ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
        				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
        				
        				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				}
    				else
    				{
    					bannerNBTTagCompound.setInteger(Reference.KEY_Base, uvwoc[4]);
    				}
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
			}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {3,1,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {6,1,9};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
	
	
	// --- Plains Bank --- //
	// designed by THASSELHOFF and KibaTheBarbarian

	public static class PlainsBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 9;
    	
		public PlainsBank() {}

		public PlainsBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
            
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{0,0,2, 2},                                                                                                             {10,0,2, 2}, 
    			{0,0,1, 0},                         {3,0,1, 1}, {4,0,1, 0},             {6,0,1, 1}, {7,0,1, 0},                         {10,0,1, 1}, 
    			{0,0,0, 0}, {1,0,0, 3}, {2,0,0, 3}, {3,0,0, 1}, {4,0,0, 0}, {5,0,0, 3}, {6,0,0, 1}, {7,0,0, 0}, {8,0,0, 3}, {9,0,0, 3}, {10,0,0, 1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Entry
    			{5,0,1, 5,0,1}, 
    			// Foundation
    			{1,0,2, 4,0,2}, {6,0,2, 9,0,2}, 
    			{1,0,3, 1,0,9}, {9,0,3, 9,0,9}, 
    			{1,0,10, 9,0,10}, 
    			// Corners
    			{1,1,10, 1,4,10}, {9,1,10, 9,4,10}, 
    			{1,1,2, 1,4,2}, {9,1,2, 9,4,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{5,0,2, 5,0,2}, 
        		{2,0,3, 8,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{2,4,7, 8,4,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{2,3,7, 8,3,7}, 
            	{2,2,7, 2,2,7}, {4,2,7, 6,2,7}, {8,2,7, 8,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Glass Panes
        	for(int[] uvwuvw : new int[][]{
        		// Front windows
        		{3,2,2, 3,3,2}, {7,2,2, 7,3,2}, 
        		// Left windows
        		{1,2,8, 1,3,8}, 
        		{1,2,6, 1,3,6}, 
        		{1,2,4, 1,3,4}, 
        		// Right windows
        		{9,2,8, 9,3,8}, 
        		{9,2,6, 9,3,6}, 
        		{9,2,4, 9,3,4}, 
        		// Back windows
        		{3,2,10, 3,3,10}, {5,2,10, 5,3,10}, {7,2,10, 7,3,10}, 
            	})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);	
            }
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{2,1,7, 8,1,7, 3+4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					false);	
    		}
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Front wall
            	{3,4,2}, {7,4,2}, 
            	{5,4,2}, 
            	{5,3,2}, 
            	{3,1,2}, {7,1,2}, 
            	// Left wall
            	{1,4,8}, {1,4,6}, {1,4,4}, 
            	{1,1,8}, {1,1,6}, {1,1,4}, 
            	// Right wall
            	{9,4,8}, {9,4,6}, {9,4,4}, 
            	{9,1,8}, {9,1,6}, {9,1,4}, 
            	// Back wall
            	{3,4,10}, {5,4,10}, {7,4,10}, 
            	{3,1,10}, {5,1,10}, {7,1,10}, 
            	// Roof
            	{0,4,11}, {1,5,10}, {2,6,9}, {3,7,8}, {7,7,8}, {8,6,9}, {9,5,10}, {10,4,11}, 
            	{0,4,1}, {1,5,2}, {2,6,3}, {3,7,4}, {7,7,4}, {8,6,3}, {9,5,2}, {10,4,1}, 
            	})
            {
    			this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof front
        		{4,7,4, 6,7,4, 3}, 
        		{3,6,3, 7,6,3, 3}, 
        		{2,5,2, 8,5,2, 3}, 
        		// Roof left
        		{3,7,5, 3,7,7, 0}, 
        		{2,6,4, 2,6,8, 0}, 
        		{1,5,3, 1,5,9, 0}, 
        		// Roof right
        		{7,7,5, 7,7,7, 1}, 
        		{8,6,4, 8,6,8, 1}, 
        		{9,5,3, 9,5,9, 1}, 
        		// Roof back
        		{4,7,8, 6,7,8, 2}, 
        		{3,6,9, 7,6,9, 2}, 
        		{2,5,10, 8,5,10, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,4,11, 9,4,11}, 
            	{0,4,2, 0,4,10}, {10,4,2, 10,4,10}, 
            	{1,4,1, 9,4,1}, 
            	// Ceiling
            	{3,6,8, 7,6,8}, 
            	{3,6,5, 3,6,7}, {7,6,5, 7,6,7}, 
            	{3,6,4, 7,6,4}, 
            	
            	{2,5,9, 8,5,9}, 
            	{2,5,4, 2,5,8}, {8,5,4, 8,5,8}, 
            	{2,5,3, 8,5,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwm : new int[][]{
        		{4,7,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,7,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,7,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{4,7,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{5,7,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{6,7,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{4,7,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,7,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,7,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
            	})
            {
    			this.placeBlockAtCurrentPosition(world, Blocks.stained_glass, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Grass - not biome adjusted
            for(int[] uvwuvw : new int[][]{
    			// Front planters
            	{1,0,1, 2,0,1}, {8,0,1, 9,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
        		{1,1,1}, {2,1,1}, {8,1,1}, {9,1,1}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{0,3,11}, {10,3,11}, 
            	{0,3,1}, {10,3,1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{2,1,9, 2, -1, 0},  
            	{4,1,9, 2, -1, 0},  
            	{6,1,9, 2, -1, 0},  
            	{8,1,9, 2, -1, 0},  
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Candle Stand
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{2,1,5}, {8,1,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
            
			// Stripped Log (Vertical)
			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
	    	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				// Front wall
				{2,1,2, 2,4,2}, {4,1,2, 4,4,2}, {6,1,2, 6,4,2}, {8,1,2, 8,4,2}, 
				// Left wall
				{1,1,9, 1,4,9}, 
				{1,1,7, 1,4,7}, 
				{1,1,5, 1,4,5}, 
				{1,1,3, 1,4,3}, 
				// Right wall
				{9,1,9, 9,4,9}, 
				{9,1,7, 9,4,7}, 
				{9,1,5, 9,4,5}, 
				{9,1,3, 9,4,3}, 
				// Back wall
				{2,1,10, 2,4,10}, {4,1,10, 4,4,10}, {6,1,10, 6,4,10}, {8,1,10, 8,4,10}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
			}
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{7,2,7, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{4,3,9, 2}, 
                	// Outside
                	{5,3,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{5,1,2, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{2,4,9, 2, 4}, // Yellow
    				{8,4,9, 2, 4}, // Yellow
    			})
    			{
        			int bannerXBB = uvwoc[0];
        			int bannerYBB = uvwoc[1];
        			int bannerZBB = uvwoc[2];
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    boolean isHanging = true;
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwoc[3], this.coordBaseMode, true), 2);
    				
    				// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				
    				if (GeneralConfig.useVillageColors)
    				{
    					NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
    	            			(this.boundingBox.minX+this.boundingBox.maxX)/2,
    	            			(this.boundingBox.minY+this.boundingBox.maxY)/2,
    	            			(this.boundingBox.minZ+this.boundingBox.maxZ)/2);
    					
    					ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
        				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
        				
        				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				}
    				else
    				{
    					bannerNBTTagCompound.setInteger(Reference.KEY_Base, uvwoc[4]);
    				}
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
			}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {3,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Plains Inn --- //
	// designed by THASSELHOFF, KibaTheBarbarian, and AstroTibs

	public static class PlainsInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"           ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			"  FFF      ",
    			"  PPP      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsInn() {}

		public PlainsInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			{2,0,1, 4,0,1}, 
    			{1,0,2, 9,0,8}, 
    			{1,0,9, 1,0,9}, {3,0,9, 9,0,9}, 
    			{1,0,10, 9,0,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvw : new int[][]{
        		{2,0,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.brick_block, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,2, 1,3,2}, {5,1,2, 5,3,2}, {9,1,2, 9,3,2}, 
            	// Left wall
            	{1,1,6, 1,3,6}, 
            	// Right wall
            	{9,1,6, 9,3,6}, 
            	// Back wall
            	{1,1,10, 1,3,10}, {5,1,10, 5,3,10}, {9,1,10, 9,3,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,4,1, 1,4,11}, 
            	{5,4,1, 5,4,2}, {5,4,10, 5,4,11}, 
            	{9,4,1, 9,4,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{5,4,3, 5,4,5}, {5,4,7, 5,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{0,4,10, 0,4,10}, {2,4,10, 4,4,10}, {6,4,10, 8,4,10}, {10,4,10, 10,4,10}, 
    			{0,4,6, 0,4,6}, {10,4,6, 10,4,6}, 
    			{0,4,2, 0,4,2}, {2,4,2, 4,4,2}, {6,4,2, 8,4,2}, {10,4,2, 10,4,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,6, 8,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{0,5,1, 0,5,11, 0}, 
        		{1,6,1, 1,6,11, 0}, 
        		{2,7,1, 2,7,11, 0}, 
        		{4,7,1, 4,7,11, 1}, 
        		{6,7,1, 6,7,11, 0}, 
        		{8,7,1, 8,7,11, 1}, 
        		{9,6,1, 9,6,11, 1}, 
        		{10,5,1, 10,5,11, 1}, 
        		
        		{3,7,1, 3,7,1, 3+4}, {7,7,1, 7,7,1, 3+4}, 
        		{1,5,1, 1,5,1, 1+4}, {2,6,1, 2,6,1, 1+4}, {4,6,1, 4,6,1, 0+4}, {6,6,1, 6,6,1, 1+4}, {8,6,1, 8,6,1, 0+4}, {9,5,1, 9,5,1, 0+4}, 
        		
        		{3,7,11, 3,7,11, 2+4}, {7,7,11, 7,7,11, 2+4}, 
        		{1,5,11, 1,5,11, 1+4}, {2,6,11, 2,6,11, 1+4}, {4,6,11, 4,6,11, 0+4}, {6,6,11, 6,6,11, 1+4}, {8,6,11, 8,6,11, 10+4}, {9,5,11, 9,5,11, 0+4}, 
        		// Counter
        		{2,1,8, 3,1,8, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Above counter
            	{2,3,9, 4,3,9}, 
            	// Upper floor
            	{2,4,7, 4,4,9}, 
            	{3,4,5, 4,4,5}, 
            	{2,4,3, 4,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,8,1, 3,8,11}, {7,8,1, 7,8,11}, 
            	// Upper floor
            	{3,8,1, 3,8,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		// Downstairs
            	{6,2,6, 8,3,6}, 
            	
            	// Upstairs
            	{3,7,9, 3,7,9}, 
            	{3,7,3, 3,7,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Torch posts
        		{3,4,11, 3,4,11}, {7,4,11, 7,4,11}, 
        		{3,4,1, 3,4,1}, {7,4,1, 7,4,1}, 
        		// Windows
        		{3,6,10, 3,6,10}, {7,6,10, 7,6,10}, 
        		{3,6,2, 3,6,2}, {7,6,2, 7,6,2}, 
        		// Ceiling lantern holders
        		{7,7,4, 7,7,4}, {7,7,8, 7,7,8}, 
        		// Rafters
        		{1,5,3, 1,5,9}, {5,5,3, 5,5,9}, {9,5,3, 9,5,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{2,1,3}, {4,1,3}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{5,6,1, 5,6,11}, 
            	// Front wall
            	{3,7,2, 3,7,2}, {7,7,2, 7,7,2}, 
            	{2,6,2, 2,6,2}, {4,6,2, 4,6,2}, {6,6,2, 6,6,2}, {8,6,2, 8,6,2}, 
            	{1,5,2, 9,5,2}, 
            	{5,5,1, 5,5,1}, 
            	// Back wall
            	{3,7,10, 3,7,10}, {7,7,10, 7,7,10}, 
            	{2,6,10, 2,6,10}, {4,6,10, 4,6,10}, {6,6,10, 6,6,10}, {8,6,10, 8,6,10}, 
            	{1,5,10, 9,5,10}, 
            	{5,5,11, 5,5,11}, 
            	// Downstairs wall
            	{5,3,3, 5,3,9}, 
            	{5,1,3, 5,2,3}, {5,1,5, 5,2,7}, {5,1,9, 5,2,9}, 
            	{6,1,6, 8,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Stained Terracotta
        	for(int[] uvwuvwc : new int[][]{
        		// Front wall
        		{2,1,2, 2,3,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,3,2, 3,3,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{4,1,2, 4,3,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,1,2, 6,3,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,1,2, 7,1,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,3,2, 7,3,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,1,2, 8,3,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Left wall
        		{1,1,3, 1,3,3, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,1,4, 1,1,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,3,4, 1,3,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,1,5, 1,3,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,1,7, 1,3,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,1,8, 1,1,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,3,8, 1,3,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,1,9, 1,3,9, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Right wall
        		{9,1,3, 9,3,3, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,1,4, 9,1,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,3,4, 9,3,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,1,5, 9,3,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,1,7, 9,3,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,1,8, 9,1,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,3,8, 9,3,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,1,9, 9,3,9, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Back wall
        		{2,1,10, 2,3,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,1,10, 3,1,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,3,10, 3,3,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{4,1,10, 4,3,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,1,10, 6,3,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,1,10, 7,1,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,3,10, 7,3,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,1,10, 8,3,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Front windows
            	{7,2,1, 2, 0, 1}, 
            	// Left windows
            	{0,2,8, 3, 0, 1}, 
            	{0,2,4, 3, 0, 1}, 
            	// Right windows
            	{10,2,8, 1, 0, 1}, 
            	{10,2,4, 1, 0, 1}, 
            	// Back windows
            	{3,2,11, 0, 0, 1}, 
            	{7,2,11, 0, 0, 1}, 
            	// Roof
            	{4,5,1, 3, 1, 1}, {5,5,0, 2, 1, 1}, {6,5,1, 1, 1, 1}, 
            	{4,5,11, 3, 1, 1}, {5,5,12, 0, 1, 1}, {6,5,11, 1, 1, 1}, 
            	// Desk
            	{3,1,9, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{2,1,5, 2,4,5, 1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{3,7,6}, 
        		{7,6,8}, 
        		{7,6,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		// Exterior
        		{3,5,11}, {7,5,11}, 
        		{3,5,1}, {7,5,1}, 
        		// Desk
//        		{2,2,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,8, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, 
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Entry
            	{3,1,2, 2, 1, 1}, 
            	// Downstairs doors
            	{5,1,4, 3, 1, 0}, 
            	{5,1,8, 3, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Upstairs
            	{2,5,7, 1}, 
            	// Downstairs
            	{6,1,9, 2}, 
            	{6,1,3, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{3,3,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Downstairs
                	{8,1,8, 2}, 
                	{8,1,4, 0}, 
                	// Upstairs
                	{3,5,9, 1}, 
                	{3,5,3, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	else
        	{
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Downstairs
                	{7,1,8, 3, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
                	{7,1,4, 3, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
                	// Upstairs
                	{3,5,8, 2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
                	{3,5,4, 0, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
        	}
    		
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {2,1,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Plains Pawn Shop --- //
	// designed by THASSELHOFF

	public static class PlainsPawnShop extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"        ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
    			"   P    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsPawnShop() {}

		public PlainsPawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsPawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsPawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{3,0,4, 5,0,5}, 
        		{2,0,6, 5,0,6}, 
        		{3,0,7, 4,0,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{3,0,1, 6,0,1}, 
    			{1,0,2, 6,0,3}, 
    			{1,0,4, 2,0,5}, {6,0,4, 6,0,6}, 
    			{1,0,6, 1,0,6}, 
    			{1,0,7, 2,0,7}, {5,0,7, 6,0,7}, 
    			// Front wall
    			{3,3,1, 3,3,1}, {5,3,1, 6,3,1}, 
    			{4,2,1, 4,2,1}, {6,2,1, 6,2,1}, 
    			{1,2,1, 1,3,1}, {4,1,1, 5,1,1}, 
    			// Left wall
    			{1,3,2, 1,3,3}, 
    			{1,1,2, 1,1,2}, 
    			// Right wall
    			{6,2,2, 6,2,2}, 
    			// Back wall
    			{4,5,7, 4,5,7}, 
    			{5,3,7, 5,4,7}, {2,4,7, 2,4,7}, 
    			{1,1,7, 1,3,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,4,7, 4,4,7}, 
            	{3,4,1, 4,4,1}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{2,1,2}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		
    		
    		// Stone Brick, part 1
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Left wall
    			{1,3,4, 1,3,6}, 
    			{1,2,2, 1,2,6}, 
    			{1,1,3, 1,1,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{2,1,6, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
    		
    		
    		// Stone Brick, part 2
    		for (int[] uvwuvw : new int[][]{
    			// Front wall
    			{2,2,1, 2,3,1}, {4,3,1, 4,3,1}, 
    			{1,0,1, 2,1,1}, {6,1,1, 6,1,1}, 
    			// Right wall
    			{6,3,2, 6,3,6}, 
    			{6,2,3, 6,2,6}, 
    			{6,1,2, 6,1,6}, 
    			// Back wall
    			{2,3,7, 4,3,7}, {6,3,7, 6,3,7}, 
    			{2,1,7, 6,2,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{1,3,0, 1,3,0, 1+4}, {2,4,0, 2,4,0, 1+4}, {3,5,0, 3,5,0, 1+4}, {4,5,0, 4,5,0, 0+4}, {5,4,0, 5,4,0, 0+4}, {6,3,0, 6,3,0, 0+4}, 
        		
        		{0,3,0, 0,3,8, 0}, 
        		{1,4,0, 1,4,2, 0}, {1,4,6, 1,4,8, 0}, 
        		{2,5,0, 2,5,3, 0}, {2,5,7, 2,5,8, 0}, 
        		{3,6,0, 3,6,8, 0}, 
        		{4,6,0, 4,6,2, 1}, {4,6,4, 4,6,8, 1}, 
        		{5,5,0, 5,5,1, 1}, {5,5,4, 5,5,4, 1}, {5,5,8, 5,5,8, 1}, 
        		{6,4,0, 6,4,3, 1}, {6,4,6, 6,4,8, 1}, 
        		{7,3,0, 7,3,8, 1},
        		
        		{1,3,8, 1,3,8, 1+4}, {2,4,8, 2,4,8, 1+4}, {3,5,8, 3,5,8, 1+4}, {4,5,8, 4,5,8, 0+4}, {5,4,8, 5,4,8, 0+4}, {6,3,8, 6,3,8, 0+4}, 
        		
        		// Desk
        		{3,1,5, 5,1,5, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Roof
            	{1,4,3, 0}, {1,4,4, 0}, {1,4,5, 0}, 
            	{2,5,4, 0}, {2,5,5, 0}, {2,5,6, 0}, 
            	{4,6,3, 1}, 
            	{5,5,2, 1}, {5,5,3, 1}, {5,5,5, 1}, {5,5,6, 1}, {5,5,7, 1}, 
            	{6,4,4, 1}, {6,4,5, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{3,5,7}, 
            	{2,4,1}, {3,5,1}, {4,5,1}, {5,4,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{2,4,5, 5,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
        	
    		
    		// Cobblestone
    		for(int[] uvw : new int[][]{
    			{2,4,7}, {4,5,7}, {5,4,7}, 
    			})
    		{
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    		}
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{2,3,5, 5,3,5}, 
            	{3,2,5, 4,2,5}, 
            	// Window
            	{5,2,1, 5,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,5, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{2,4,4}, {5,4,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Box (DQRM) that reverts to a plank
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock==null) {boxBlock = biomePlankBlock; boxMeta = biomePlankMeta;}
    		for (int[] uvw : new int[][]{
            	{5,1,2}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
            		0,  // Nothing
            		0,  // Nothing
            		0,  // Nothing
            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
//            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
            		9,  // Cactus
            		10, // Dead Bush
//            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,2,2, 0}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{3,1,1, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn Broker
            	int[] entityPos = new int[] {5,1,6};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{2,2,7, 2}, {3,2,7, 2}, {4,2,7, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
    
    
    // --- Desert Armory --- //
	// designed by THASSELHOFF and KibaTheBarbarian
    
    public static class DesertArmory extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			"         ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 6;
    	
        public DesertArmory() {}

        public DesertArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static DesertArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new DesertArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, (byte)1, this.coordBaseMode);
        		
                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	// In the event that this village construction is resuming after being unloaded
        	// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
            Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 2, this.materialType, this.biome, this.disallowModSubs); Block biomeCutSandstoneBlock = (Block)blockObject[0]; int biomeCutSandstoneMeta = (Integer)blockObject[1];
        	// Sandstone wall that defaults to cobblestone wall
        	Object[] tryObject = ModObjects.chooseModSandstoneWall(this.materialType==MaterialType.MESA);
        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
        	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{2,0,1, 7,0,2}, 
        		{5,0,3, 7,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
        	
        	// Cut Sandstone
        	for(int[] uvwuvw : new int[][]{
        		// Frame
        		{1,1,10, 1,4,10}, {7,1,10, 7,4,10}, 
        		{4,1,5, 4,4,5}, {7,1,5, 7,4,5}, 
        		{1,1,1, 1,4,1}, {4,0,1, 4,4,1}, {7,0,1, 7,4,1}, 
        		// Floor
        		{1,0,1, 1,0,10}, {7,0,5, 7,0,10}, 
        		{2,0,10, 6,0,10}, 
        		// Ceiling
        		{2,4,5, 4,4,5}, 
        		{2,4,2, 4,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCutSandstoneBlock, biomeCutSandstoneMeta, biomeCutSandstoneBlock, biomeCutSandstoneMeta, false);
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeCutSandstoneBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            }
            
        	
        	// Smooth Sandstone
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	// Ensure rock material so lava doesn't burn it
        	if (biomeSmoothSandstoneBlock.getMaterial() != Material.rock) 
        	{
        		biomeSmoothSandstoneBlock = Blocks.cobblestone; biomeSmoothSandstoneMeta = 0;
        	}
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{2,0,3, 4,0,5}, 
        		// Front wall
        		{2,4,1, 3,4,1}, {5,4,1, 6,4,1}, 
        		// Left wall
        		{1,4,2, 1,4,9}, 
        		{1,2,4, 1,3,5}, 
        		{1,1,2, 1,1,9}, 
        		// Right wall
        		{7,4,2, 7,4,4}, 
        		{7,3,6, 7,4,9}, 
        		{7,2,6, 7,2,6}, {7,2,9, 7,2,9}, 
        		{7,1,6, 7,1,9}, 
        		// Back wall
        		{2,3,10, 6,4,10}, 
        		{2,2,10, 2,2,10}, {4,2,10, 4,2,10}, {6,2,10, 6,2,10}, 
        		{2,1,10, 6,1,10}, 
        		// Basin separator
        		{2,3,5, 3,3,5}, 
        		{2,2,5, 2,2,5}, 
        		{2,1,5, 3,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSmoothSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,0,5, 6,0,5}, 
            	{4,0,6, 6,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{2,0,6, 3,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front entrance
        		{8,0,5, 8,0,5, 2}, 
        		{1,0,0, 1,0,0, 0}, {2,0,0, 7,0,0, 3}, {8,0,0, 8,0,4, 1}, 
        		// Desk
        		{4,1,6, 4,1,6, 2+4}, {4,1,8, 4,1,8, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
        		// Above counter
        		{3,3,6, 3,3,9},
        		// Desk
            	{4,1,7, 4,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
        	
        	// Torches
        	for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{7,3,4, 2}, 
        		{4,3,9, 2}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Smooth Sandstone Stairs
        	if (ModObjects.chooseModSmoothSandstoneStairs(this.materialType==MaterialType.MESA)==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone_stairs, 0, this.materialType, this.biome, this.disallowModSubs);} else {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(ModObjects.chooseModSmoothSandstoneStairs(this.materialType==MaterialType.MESA), 0, this.materialType, this.biome, this.disallowModSubs);} Block biomeSmoothSandstoneStairsBlock = (Block)blockObject[0];
        	// Ensure rock material so lava doesn't burn it
        	if (biomeSmoothSandstoneStairsBlock.getMaterial() != Material.rock) 
        	{
        		biomeSmoothSandstoneStairsBlock = Blocks.stone_stairs;
        	}
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left wall
        		{1,3,9, 1,3,9, 3+4}, {1,3,8, 1,3,8, 2+4}, 
        		{1,2,9, 1,2,9, 3}, {1,2,8, 1,2,8, 2}, 
        		{1,3,7, 1,3,7, 3+4}, {1,3,6, 1,3,6, 2+4}, 
        		{1,2,7, 1,2,7, 3}, {1,2,6, 1,2,6, 2}, 
        		{1,3,3, 1,3,3, 3+4}, {1,3,2, 1,3,2, 2+4}, 
        		{1,2,3, 1,2,3, 3}, {1,2,2, 1,2,2, 2}, 
        		// Roof
        		{3,4,9, 5,4,9, 3+4}, 
        		{2,4,6, 2,4,9, 1+4}, {6,4,6, 6,4,9, 0+4}, 
        		{3,4,6, 5,4,6, 2+4}, 
        		// Basin
        		{2,3,3, 3,3,3, 3+4}, {4,3,3, 4,3,4, 1+4}, 
        		{2,1,3, 3,1,3, 3}, {4,1,3, 4,1,4, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeSmoothSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeSmoothSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeSmoothSandstoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
        	
        	// Smooth Sandstone Slab (top)
        	blockObject = ModObjects.chooseModSmoothSandstoneSlab(true, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabTopBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabTopMeta = (Integer)blockObject[1];
        	// Ensure rock material so lava doesn't burn it
        	if (biomeSmoothSandstoneSlabTopBlock.getMaterial() != Material.rock) 
        	{
        		biomeSmoothSandstoneSlabTopBlock = Blocks.stone_slab;
        		biomeSmoothSandstoneSlabTopMeta = 3+8;
        	}
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{3,4,7, 5,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabTopBlock, biomeSmoothSandstoneSlabTopMeta, biomeSmoothSandstoneSlabTopBlock, biomeSmoothSandstoneSlabTopMeta, false);	
    			this.coordsCobblestoneSlabTop = FunctionsVN.addRangeOfCoordinates(biomeSmoothSandstoneSlabTopBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvwuvw);
            }
        	
        	
        	// Cut Sandstone Slab (lower)
            Block biomeCutSandstoneSlabLowerBlock = Blocks.stone_slab;
            int biomeCutSandstoneSlabLowerMeta = 1;
            tryObject = ModObjects.chooseModCutSandstoneSlab(false, this.materialType==MaterialType.MESA);
            if (tryObject != null)
            {
            	biomeCutSandstoneSlabLowerBlock = (Block)tryObject[0];
            	biomeCutSandstoneSlabLowerMeta = (Integer)tryObject[1];
            }
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, this.materialType, this.biome, this.disallowModSubs);
            biomeCutSandstoneSlabLowerBlock = (Block)blockObject[0];
        	biomeCutSandstoneSlabLowerMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{2,5,10}, {4,5,10}, {6,5,10}, 
        		{1,5,9},           {7,5,9}, 
        		{1,5,8},           {7,5,8}, 
        		{1,5,6},           {7,5,6}, 
        		{1,5,5},           {7,5,5}, 
        		{1,5,3},           {7,5,3}, 
        		{1,5,2},           {7,5,2}, 
        		{2,5,1}, {4,5,1}, {6,5,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeCutSandstoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw);
            }
            
        	
            // Chiseled sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 1, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBlock = (Block)blockObject[0]; int biomeChiseledStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{1,5,10}, {3,5,10}, {5,5,10}, {7,5,10}, 
        		{1,5,7},                   {7,5,7}, 
        		{1,5,4},                   {7,5,4}, 
        		{1,5,1}, {3,5,1}, {5,5,1}, {7,5,1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBlock, biomeChiseledStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
        	
        	
        	// Double Stone Slab
        	for(int[] uvw : new int[][]{
        		{3,1,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.double_stone_slab, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Lava
            this.fillWithMetadataBlocks(world, structureBB, 2,1,4, 2,1,4, Blocks.lava, 0, Blocks.lava, 0, false);
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{2,2,3, 3,2,3}, {4,2,3, 4,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Left wall
            	{0,3,9, 3, 1, 1}, {0,3,8, 3, 1, 1}, {0,3,7, 3, 1, 1}, {0,3,6, 3, 1, 1}, 
            	{0,2,9, 3, 0, 1}, {0,2,8, 3, 0, 1}, {0,2,7, 3, 0, 1}, {0,2,6, 3, 0, 1}, 
            	// Right wall
            	{8,2,7, 1, 1, 1}, {8,2,8, 1, 1, 1}, 
            	// Back wall
            	{5,2,11, 0, 1, 1}, {3,2,11, 0, 1, 1}, 
            	// Counter
            	{4,1,9, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{2,1,7, 2,2,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwuvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Back wall
        		{2,4,11, 6,4,11, 0}, 
        		// Left wall
        		{0,4,2, 0,4,9, 3}, 
        		// Right wall
        		{8,4,2, 8,4,4, 1}, {8,4,6, 8,4,8, 1}, 
        		// Front wall
        		{2,4,0, 3,4,0, 2}, {5,4,0, 6,4,0, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), false);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{5,1,6, 1}, 
        		{5,1,7, 1}, 
        		{5,1,8, 1}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Box (DQRM) that reverts to a plank
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock==null) {boxBlock = biomePlankBlock; boxMeta = biomePlankMeta;}
    		for (int[] uvw : new int[][]{
            	{2,1,6}, {2,1,9}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,6, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
            		0,  // Nothing
            		0,  // Nothing
            		0,  // Nothing
            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
//            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
            		9,  // Cactus
            		10, // Dead Bush
//            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,9, 1}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
        			{2,3,7, 1}, 
                	// Outside
                	{4,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{2,3,8, 1}, 
                	// Outside
                	{7,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				{5,3,5, 1, 5}, // Lime
    				{6,3,5, 3, 5}, // Lime
    			})
    			{
        			int bannerXBB = uvwoc[0];
        			int bannerYBB = uvwoc[1];
        			int bannerZBB = uvwoc[2];
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    boolean isHanging = true;
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwoc[3], this.coordBaseMode, true), 2);
    				
    				// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				
    				if (GeneralConfig.useVillageColors)
    				{
    					NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
    	            			(this.boundingBox.minX+this.boundingBox.maxX)/2,
    	            			(this.boundingBox.minY+this.boundingBox.maxY)/2,
    	            			(this.boundingBox.minZ+this.boundingBox.maxZ)/2);
    					
    					ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
        				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
        				
        				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				}
    				else
    				{
    					bannerNBTTagCompound.setInteger(Reference.KEY_Base, uvwoc[4]);
    				}
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
			}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {3,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {3,1,7};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
    }
	
	
	// --- Desert Bank --- //
	// designed by THASSELHOFF

	public static class DesertBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FFFFFFFF  ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertBank() {}

		public DesertBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{1,0,1, 10,0,2}, 
            	{5,0,3, 6,0,3}, 
            	{2,0,4, 9,0,7}, 
            	{2,0,8, 3,0,8}, {8,0,8, 9,0,8}, 
            	// Roof sign
            	{4,6,3, 4,7,3}, {7,6,3, 7,7,3}, 
            	// Above counter
            	{3,4,7, 3,4,8}, {4,4,7, 7,4,7}, {8,4,7, 8,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{4,0,8, 7,0,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Entry stairs
            	{5,0,0, 6,0,0, 3}, 
            	// Front windows
            	{3,3,3, 3,3,3, 3}, {8,3,3, 8,3,3, 3}, 
            	{3,1,3, 3,1,3, 3+4}, {8,1,3, 8,1,3, 3+4}, 
            	// Left windows
            	{1,4,5, 1,4,7, 0}, 
            	{1,1,5, 1,1,7, 0+4}, 
            	// Right windows
            	{10,4,5, 10,4,7, 1}, 
            	{10,1,5, 10,1,7, 1+4}, 
            	// Back stairwell
            	{9,0,10, 9,0,10, 1}, 
            	{8,1,10, 8,1,10, 1}, 
            	{7,2,10, 7,2,10, 1}, 
            	{6,3,10, 6,3,10, 1}, 
            	{5,4,10, 5,4,10, 1}, 
            	{4,5,10, 4,5,10, 1}, 
            	// Counter
            	{3,1,7, 3,1,7, 1+4}, {8,1,7, 8,1,7, 0+4}, 
            	// Roof sign
            	{5,7,3, 5,7,3, 3+4}, {6,7,3, 6,7,3, 3+4}, 
            	{5,6,3, 5,6,3, 3}, {6,6,3, 6,6,3, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{1,0,3, 4,0,3}, {7,0,3, 10,0,3}, 
        		{1,0,4, 1,0,9}, {10,0,4, 10,0,9}, 
        		{2,0,9, 9,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Corner posts
        		{1,1,9, 1,6,9}, {4,6,9, 4,6,9}, {7,6,9, 7,6,9}, {10,1,9, 10,6,9}, 
        		{1,6,6, 1,6,6}, {10,6,6, 10,6,6}, 
        		{1,1,3, 1,6,3}, {10,1,3, 10,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Tethers
            	{1,0,0, 4,0,0}, {7,0,0, 10,0,0}, 
            	// Front porch
            	{1,1,1, 1,1,2}, {1,2,1, 1,3,1}, {2,3,1, 3,3,1}, {4,1,1, 4,3,1}, 
            	{7,1,1, 7,3,1}, {8,3,1, 9,3,1}, {10,2,1, 10,3,1}, {10,1,1, 10,1,2}, 
            	// Back stairs
            	{2,5,10, 3,5,10}, 
            	{2,4,10, 4,4,10}, 
            	{2,3,10, 5,3,10}, 
            	{2,2,10, 6,2,10}, 
            	{2,1,10, 7,1,10}, 
            	{2,0,10, 8,0,10}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{4,1,4}, {7,1,4}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
        	
            
        	// Smooth Sandstone
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Front wall
        		{2,4,3, 9,5,3}, 
        		{5,3,3, 6,3,3}, 
        		{2,1,3, 2,3,3}, {4,1,3, 4,3,3}, {7,1,3, 7,3,3}, {9,1,3, 9,3,3}, 
        		// Left wall
        		{1,1,4, 1,5,4}, {1,5,5, 1,5,7}, {1,1,8, 1,5,8}, 
        		// Right wall
        		{10,1,4, 10,5,4}, {10,5,5, 10,5,7}, {10,1,8, 10,5,8}, 
        		// Back wall
        		{2,1,9, 9,5,9}, 
        		// Ceiling
        		{2,5,4, 9,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front porch
            	{2,2,1}, {9,2,1}, 
            	// Behind counter
            	{4,4,8}, {7,4,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Cut Sandstone Slab (lower)
            Block biomeCutSandstoneSlabLowerBlock = Blocks.stone_slab;
            int biomeCutSandstoneSlabLowerMeta = 1;
            Object[] tryObject = ModObjects.chooseModCutSandstoneSlab(false, this.materialType==MaterialType.MESA);
            if (tryObject != null)
            {
            	biomeCutSandstoneSlabLowerBlock = (Block)tryObject[0];
            	biomeCutSandstoneSlabLowerMeta = (Integer)tryObject[1];
            }
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, this.materialType, this.biome, this.disallowModSubs);
            biomeCutSandstoneSlabLowerBlock = (Block)blockObject[0];
        	biomeCutSandstoneSlabLowerMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{2,6,9, 3,6,9}, {5,6,9, 6,6,9}, {8,6,9, 9,6,9}, 
        		{1,6,7, 1,6,8}, {10,6,7, 10,6,8}, 
        		{1,6,4, 1,6,5}, {10,6,4, 10,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, false);	
    			this.coordsStoneBrickSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCutSandstoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvwuvw);
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{1,4,1, 10,4,2}, 
            	// Roof sign
            	{2,6,3, 3,6,3}, {8,6,3, 9,6,3}, 
            	// Ceiling
            	{2,4,7, 2,4,8}, {5,4,8, 6,4,8}, {9,4,7, 9,4,8}, 
            	{2,4,4, 9,4,6}, 
            	// Top of rear stairs
            	{2,6,10, 3,6,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{4,1,7, 7,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{3,1,8, 0, 1, 0}, {8,1,8, 0, 1, 0}, 
            	{5,2,7, 3, 0, 1}, {6,2,7, 1, 0, 1}, 
            	// Around crate
            	{8,1,4, 3, 0, 1}, {9,1,5, 0, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{3,1,6, 2}, {4,1,6, 2}, {5,1,6, 2}, {6,1,6, 2}, {7,1,6, 2}, {8,1,6, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Interior railing
            	{3,3,8, 3,3,8}, {8,3,8, 8,3,8}, 
            	{3,3,7, 8,3,7}, 
            	{3,2,7, 4,2,7}, {7,2,7, 8,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front wall
        		{3,2,3, 3,2,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{8,2,3, 8,2,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		// Left wall
        		{1,2,5, 1,3,7, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		// Right wall
        		{10,2,5, 10,3,7, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwuvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Back wall
        		{5,5,10, 9,5,10, 0}, 
        		// Left
        		{0,5,4, 0,5,8, 3}, 
        		// Right
        		{11,5,4, 11,5,8, 1}, 
        		// Front wall
        		{2,5,2, 9,5,2, 2}, 
        		{4,3,2, 7,3,2, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), false);	
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
                	{7,2,2, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Box (DQRM) that reverts to a plank
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock==null) {boxBlock = biomePlankBlock; boxMeta = biomePlankMeta;}
    		for (int[] uvw : new int[][]{
            	{9,1,4}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
//            		0,  // Nothing
//            		0,  // Nothing
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
//            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{9,2,4, 0}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		{2,1,4, 10}, // To be used as the base of the fake decorative tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	for (int[] uvwm : new int[][]{
        		{2,3,4, 1}, // Spruce
        		{2,2,4, 1}, // Spruce
        		})
            {
        		Block leafBlock = uvwm[3] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwm[3]%4 + 4; // +4 for sheared
        		this.placeBlockAtCurrentPosition(world, leafBlock, leafMeta, uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{5,1,3, 0, 1, 0}, {6,1,3, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {6,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Desert Inn --- //
	// designed by THASSELHOFF

	public static class DesertInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                    ",
    			" FFFFFFFFFFFFFFFFF  ",
    			" FFFFFFFFFFFFFFFFF  ",
    			" FFFFFFFFFFFFFFFFF  ",
    			"FFFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 9;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 8;
    	
		public DesertInn() {}

		public DesertInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Entry
    			{19,0,2, 1}, 
    			{19,0,1, 1}, 
    			{10,0,0, 3}, {11,0,0, 3}, {12,0,0, 3}, {16,0,0, 0}, {17,0,0, 3}, {18,0,0, 3}, {19,0,0, 1}, 
    			// Stairs
    			{11,3,6, 2}, 
    			{11,2,7, 2}, 
    			{11,1,8, 2}, 
    			{10,1,8, 0}, 
    			
    			{11,1,6, 1+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
    		
    		
    		// Planks
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{3,0,1, 18,0,2}, 
    			{3,0,3, 4,0,5}, 
    			{2,0,6, 4,0,7}, {6,0,4, 16,0,7}, 
    			{2,0,8, 16,0,8}, 
    			// Front post tops
    			{5,3,1, 5,3,1}, {9,3,1, 9,3,1}, {13,3,1, 13,3,1}, {17,3,1, 17,3,1}, 
    			// Bottom of stairs
    			{11,1,8, 11,1,8}, 
    			// Upstairs Interior walls
    			{9,6,4, 9,8,8}, 
    			{9,4,4, 9,5,4}, {9,4,6, 9,5,8}, 
    			{13,6,4, 13,8,8}, 
    			{13,4,4, 13,5,4}, {13,4,6, 13,5,8}, 
    			// Downstairs Interior walls
    			{8,3,4, 8,3,6}, 
    			{6,3,7, 8,3,7}, 
    			{8,1,4, 8,2,5}, {6,1,7, 8,2,7}, 
    			{14,3,4, 14,3,8}, 
    			{14,1,4, 14,2,4}, {14,1,6, 14,2,8}, 
    			// Roof
    			{6,7,4, 8,7,9}, {8,8,4, 9,8,9}, {10,9,4, 12,9,9}, {13,8,4, 14,8,9}, {14,7,4, 16,7,9}, 
    			// Top of desk
            	{12,3,6, 13,3,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
    		}
        	
            
        	// Smooth Sandstone - Part 1
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Bath house
        		{2,3,5, 4,3,5}, 
        		{2,1,5, 2,1,5}, {3,1,5, 3,2,5},
        		
        		{2,1,9, 2,3,9}, 
        		{3,1,9, 3,1,9}, {3,3,9, 3,3,9}, 
        		{4,1,9, 4,3,9}, 
        		// Front wall
        		{6,6,3, 16,7,3}, 
        		{6,1,3, 6,5,3}, {16,1,3, 16,5,3}, 
        		{9,4,3, 9,5,3}, {11,4,3, 11,5,3}, {13,4,3, 13,5,3}, 
        		{6,3,3, 16,3,3}, 
        		{8,1,3, 8,2,3}, {10,1,3, 10,2,3}, {12,1,3, 12,2,3}, {14,1,3, 14,2,3}, 
        		// Left wall
        		{5,6,4, 5,6,8}, 
        		{5,5,4, 5,5,4}, {5,5,6, 5,5,6}, {5,5,8, 5,5,8}, 
        		{5,3,4, 5,4,8}, 
        		{5,1,4, 5,2,7}, 
        		// Right wall
        		{17,6,4, 17,6,8}, 
        		{17,5,4, 17,5,4}, {17,5,6, 17,5,6}, {17,5,8, 17,5,8}, 
        		{17,3,4, 17,4,8}, 
        		{17,2,4, 17,2,4}, {17,2,6, 17,2,6}, {17,2,8, 17,2,8}, 
        		{17,1,4, 17,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front porch
            	{5,1,1, 5,2,1}, {9,1,1, 9,2,1}, {13,1,1, 13,2,1}, {17,1,1, 17,2,1}, 
            	// Balcony railing
            	{5,4,2, 5,4,2}, {5,4,1, 17,4,1}, {17,4,2, 17,4,2}, 
            	// Upstairs railing
//            	{10,4,6, 10,4,6}, {12,4,6, 12,4,6}, 
            	// Ceiling
            	{11,8,5, 11,8,7}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{3,2,4, 2}, 
            	{8,2,2, 2}, {14,2,2, 2}, 
            	// Bath house
            	{3,3,6, 0}, 
            	// Balcony railing
            	{5,5,1, -1}, {11,5,1, -1}, {17,5,1, -1}, 
            	// Downstairs
            	{8,2,8, 0}, 
            	{6,2,4, 0}, {10,2,4, 0}, {12,2,4, 0}, {16,2,6, 3}, 
            	// Upstairs
            	{6,5,6, 1}, {16,5,6, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{11,7,5}, {11,7,6}, {11,7,7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Tripwire Hook
        	for (int[] uvwc : new int[][]{ // u,v,w, orientation
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{2,2,8, 2}, 
           		})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.tripwire_hook, StructureVillageVN.chooseHangingMeta(uvwc[3], this.coordBaseMode), uvwc[0], uvwc[1], uvwc[2], structureBB);
            }
        	
            
        	// Smooth Sandstone - Part 2
        	for(int[] uvwuvw : new int[][]{
        		// Back wall
        		{11,9,9, 11,9,9}, 
        		{9,8,9, 13,8,9}, 
        		{7,7,9, 15,7,9}, 
        		{6,1,9, 16,6,9},
        		
        		// Bath house
        		{1,1,6, 1,3,6}, 
        		{1,1,7, 1,1,7}, {1,3,7, 1,3,7}, 
        		{1,1,8, 1,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry awning
            	{5,3,2, 17,3,2}, 
            	{6,3,1, 8,3,1}, {10,3,1, 12,3,1}, {14,3,1, 16,3,1}, 
            	// Upstairs floor
            	{6,3,5, 7,3,6}, 
            	{9,3,5, 9,3,5}, 
            	{10,3,4, 10,3,6}, {11,3,4, 11,3,5}, {12,3,4, 12,3,5}, 
            	{13,3,5, 13,3,5}, 
            	{15,3,4, 16,3,8}, 
            	// Roof
            	{14,8,10, 14,8,10}, 
            	{12,9,10, 12,9,10}, 
            	{10,9,10, 10,9,10}, 
            	{8,8,10, 8,8,10}, 
            	{6,7,10, 6,7,10}, 
            	{4,6,4, 4,6,10}, {18,6,4, 18,6,10}, 
            	// Desk
            	{12,1,6, 12,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Bath house roof
            	{0,4,4, 4,4,10}, 
            	// Main roof
            	{5,7,4, 5,7,10}, 
            	{7,8,4, 7,8,10}, 
            	{9,9,4, 9,9,10}, 
            	{11,10,4, 11,10,10}, 
            	{13,9,4, 13,9,10}, 
            	{15,8,4, 15,8,10}, 
            	{17,7,4, 17,7,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
    		
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Bath house frame
        		{1,0,9, 1,3,9}, {2,0,9, 4,0,9}, 
        		{1,0,6, 1,0,8}, 
        		{1,0,5, 1,3,5}, {2,0,5, 2,0,5}, 
        		// House frame
        		{5,0,9, 5,6,9}, {6,0,9, 16,0,9}, {17,0,9, 17,6,9}, 
        		{5,0,4, 5,0,7}, {17,0,4, 17,0,8}, 
        		{5,0,3, 5,7,3}, {17,0,3, 17,7,3}, 
        		{6,0,3, 16,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
        	for(int[] uvwuvw : new int[][]{
        		{5,8,3, 17,8,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		// Upstairs
            	{6,4,8, 8,4,8}, {14,4,8, 16,4,8}, 
        		// Desk
        		{13,1,8, 13,1,8}, 
        		// Downstairs bedrooms
        		{6,3,4, 7,3,4}, 
        		{16,1,4, 16,2,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front wall
        		{2,2,5, 2,2,5, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		
        		{7,1,3, 7,2,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{9,1,3, 9,2,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{13,1,3, 13,2,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{15,1,3, 15,2,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		
        		{10,4,3, 10,5,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{12,4,3, 12,5,3, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		// Left wall
        		{1,2,7, 1,2,7, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{5,5,5, 5,5,5, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{5,5,7, 5,5,7, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		// Right wall
        		{17,5,5, 17,5,5, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{17,5,7, 17,5,7, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{17,2,5, 17,2,5, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		{17,2,7, 17,2,7, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
        		// Back wall
        		{3,2,9, 3,2,9, (GeneralConfig.useVillageColors? this.townColor4 : 9)}, // Cyan
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Basin
            	{3,1,8, 1, 0, 1}, 
            	{3,1,7, 1, 0, 1}, 
            	{2,1,6, 2, 0, 1}, 
            	// Main stairwell
            	{12,3,8, 1, 0, 1}, 
            	{12,2,8, 1, 0, 1}, 
            	{12,1,8, 1, 0, 1}, 
            	{10,4,7, 3, 0, 1}, {12,4,7, 1, 0, 1}, 
            	{10,3,7, 3, 0, 1}, {12,3,7, 1, 0, 1}, 
            	{10,2,7, 3, 0, 1}, {12,2,7, 1, 0, 1}, 
            	{10,1,7, 3, 0, 1}, {12,1,7, 1, 0, 1}, 
            	
            	{10,4,6, 2, 0, 1}, {12,4,6, 2, 0, 1}, 
            	
            	// Counter
            	{13,1,6, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Basin
            	{2,1,7, 2,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwuvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Back wall
        		{6,6,10, 16,6,10, 0}, 
        		{2,3,10, 4,3,10, 0}, {6,3,10, 16,3,10, 0}, 
        		// Left wall
        		{0,3,6, 0,3,8, 3}, 
        		// Right wall
        		{18,3,4, 18,3,8, 1}, 
        		// Front wall
        		{6,7,2, 8,7,2, 2}, {14,7,2, 16,7,2, 2}, 
        		{2,3,4, 4,3,4, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), false);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Front face
        		{10,7,2, 2}, {11,7,2, 2}, {12,7,2, 2}, 
        		// Desk
        		{10,1,6, 3}, {11,1,5, 2}, {12,1,5, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{4,3,2, 3}, {11,3,0, 2}, {18,3,2, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{13,2,8, 2}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
    		// Spittoon
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,0,4, 2}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{0,0,6, 3, -1, 0}, 
            	{18,0,5, 1, -1, 0}, 
            	{18,0,4, 1, -1, 0}, 
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{6,4,4, 8,4,5, (GeneralConfig.useVillageColors ? this.townColor : 5)}, // Lime
        		{14,4,4, 16,4,5, (GeneralConfig.useVillageColors ? this.townColor : 5)}, // Lime
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Downstairs
                	{6,1,5, 2}, 
                	{16,1,7, 2}, 
                	// Upstairs 
                	{7,4,7, 1}, 
                	{15,4,7, 3}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	else
        	{
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Downstairs
                	{6,1,5, 2, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
                	{16,1,6, 2, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
                	// Upstairs
                	{7,4,6, 2, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
                	{15,4,6, 2, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
        	}
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		{11,4,4, 10}, // To be used as the base of the fake decorative tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	for (int[] uvwm : new int[][]{
        		{11,6,4, 1}, // Acacia
        		{11,5,4, 1}, // Acacia
        		})
            {
        		Block leafBlock = uvwm[3] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwm[3]%4 + 4; // +4 for sheared
        		this.placeBlockAtCurrentPosition(world, leafBlock, leafMeta, uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
        	
        	// Painting (1x2)
    		int paintingWidth = 1;
    		EntityPainting.EnumArt[] a_1x2_paintings = new EntityPainting.EnumArt[]{
        			EntityPainting.EnumArt.Graham,
        			EntityPainting.EnumArt.Wanderer,
        	};
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{11,6,9, 2},
            	})
            {
            	int uWithOffset = uvwo[0];
            	int wWithOffset = uvwo[2];
            	
            	if (this.coordBaseMode<2) // Correction because of structure mirroring
            	{
            		uWithOffset += uvwo[3]==0 ? -(paintingWidth-1) : uvwo[3]==2 ? (paintingWidth-1) : 0;
            		wWithOffset += uvwo[3]==1 ? (paintingWidth-1) : uvwo[3]==3 ? -(paintingWidth-1) : 0;
            	}
            	
            	int x = this.getXWithOffset(uWithOffset, wWithOffset);
            	int y = this.getYWithOffset(uvwo[1]);
            	int z = this.getZWithOffset(uWithOffset, wWithOffset);
            	EntityPainting painting = new EntityPainting(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
            	
            	if (painting.onValidSurface())
            	{
                	// Set art
            		painting.art = a_1x2_paintings[random.nextInt(a_1x2_paintings.length)];
                	
                	world.spawnEntityInWorld(painting);
            	}
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{11,2,6, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	// Bath house
            	{4,1,5, 2, 1, 0}, {5,1,8, 1, 1, 0}, 
            	// Front entrance
            	{11,1,3, 0, 1, 1}, 
            	// Balcony doors
            	{7,4,3, 0, 1, 0}, {8,4,3, 0, 1, 1}, 
            	{14,4,3, 0, 1, 0}, {15,4,3, 0, 1, 1}, 
            	// Downstairs
            	{8,1,6, 3, 1, 0}, {14,1,5, 1, 1, 0}, 
            	// Upstairs
            	{9,4,5, 3, 1, 1}, {13,4,5, 1, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {13,1,7};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Desert Pawn Shop --- //
	// designed by THASSELHOFF

	public static class DesertPawnShop extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"         ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			"   F     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertPawnShop() {}

		public DesertPawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertPawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertPawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{2,0,6, 6,0,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{2,0,2, 6,0,2}, 
        		{2,0,3, 4,0,3}, 
        		{2,0,4, 3,0,4}, 
        		{2,0,5, 2,0,5}, 
        		{7,0,5, 7,0,6}, 
        		{3,0,7, 7,0,7}, 
        		// Back corner
        		{7,1,7, 7,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,5, 6,0,5}, 
            	{4,0,4, 6,0,5}, 
            	{5,0,3, 6,0,3}, 
            	// Roof
            	{5,3,5, 5,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{1,0,7, 2,0,7}, 
        		{1,0,2, 1,0,6}, {7,0,2, 7,0,4}, 
        		{1,0,1, 7,0,1}, 
        		// Corners
        		{1,1,7, 1,4,7}, {7,4,7, 7,4,7}, 
        		{1,1,1, 1,4,1}, {7,1,1, 7,4,1}, 
        		// Crenelations
        		{4,4,7, 4,4,7}, 
        		{1,4,4, 1,4,4}, {7,4,4, 7,4,4}, 
        		{4,4,1, 4,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
        	
        	// Terracotta, part 1
        	for(int[] uvwuvw : new int[][]{
        		// Right wall
        		{7,3,4, 7,3,5}, 
        		{7,1,4, 7,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.hardened_clay, 0, Blocks.hardened_clay, 0, false);	
            }
        	
            
        	// Smooth Sandstone
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Front wall
        		{2,3,1, 6,3,1}, 
        		{2,1,1, 2,2,1}, {4,1,1, 4,2,1}, {5,1,1, 5,1,1}, {6,1,1, 6,2,1}, 
        		// Left wall
        		{1,1,2, 1,3,2}, 
        		{1,1,3, 1,1,3}, {1,3,3, 1,3,3}, 
        		{1,1,4, 1,3,6}, 
        		// Right wall
        		{7,1,2, 7,3,2}, 
        		{7,1,3, 7,3,3}, {7,3,3, 7,3,3}, 
        		{7,3,6, 7,3,6}, 
        		// Back wall
        		{2,3,7, 6,3,7}, 
        		{2,2,7, 3,2,7}, 
        		{2,1,7, 2,1,7}, 
        		// Above counter
        		{2,3,5, 4,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
        	
        	
        	// Cut Sandstone Slab (lower)
            Block biomeCutSandstoneSlabLowerBlock = Blocks.stone_slab;
            int biomeCutSandstoneSlabLowerMeta = 1;
            Object[] tryObject = ModObjects.chooseModCutSandstoneSlab(false, this.materialType==MaterialType.MESA);
            if (tryObject != null)
            {
            	biomeCutSandstoneSlabLowerBlock = (Block)tryObject[0];
            	biomeCutSandstoneSlabLowerMeta = (Integer)tryObject[1];
            }
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, this.materialType, this.biome, this.disallowModSubs);
            biomeCutSandstoneSlabLowerBlock = (Block)blockObject[0];
        	biomeCutSandstoneSlabLowerMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		// Entry
        		{3,0,0}, 
        		// Roof lining
        		{2,4,7}, {3,4,7}, {5,4,7}, {6,4,7}, 
        		{1,4,6}, {7,4,6}, 
        		{1,4,5}, {7,4,5}, 
        		{1,4,3}, {7,4,3}, 
        		{1,4,2}, {7,4,2}, 
        		{2,4,1}, {3,4,1}, {5,4,1}, {6,4,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeCutSandstoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw);
            }
        	
        	
        	// Smooth Sandstone Slab (upper)
        	blockObject = ModObjects.chooseModSmoothSandstoneSlab(true, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabTopBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabTopMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{2,3,2, 6,3,2}, 
        		{2,3,3, 4,3,3}, 
        		{2,3,4, 3,3,4}, {6,3,3, 6,3,4}, 
        		{2,3,6, 4,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabTopBlock, biomeSmoothSandstoneSlabTopMeta, biomeSmoothSandstoneSlabTopBlock, biomeSmoothSandstoneSlabTopMeta, false);	
            }
            
        	
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{4,3,4, 4,3,4}, 
            	{5,3,3, 5,3,4}, {5,3,6, 5,3,6}, 
            	{6,3,5, 6,3,6}, 
            	// Desk
            	{3,1,5, 4,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
            
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Windows
        		{5,2,1}, 
        		{1,2,3}, {7,2,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Desk
        		{2,1,5, 1+4}, {5,1,5, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Shelf
            	{6,1,3, 3, 1, 0}, 
            	{6,1,2, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{6,1,5, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{6,1,6, 3, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
        	
        	
        	// Torches
        	for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{2,2,4, 1}, 
        		{6,2,4, 3}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Terracotta, part 2
        	for(int[] uvwuvw : new int[][]{
        		// Back wall 
        		{4,2,7, 6,2,7}, 
        		{3,1,7, 6,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.hardened_clay, 0, Blocks.hardened_clay, 0, false);	
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{2,2,5, 2,2,5}, {4,2,5, 5,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{2,1,4, 2}, {3,1,4, 2}, {4,1,4, 2}, {5,1,4, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwuvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Back wall
        		{2,3,8, 6,3,8, 0}, 
        		// Left wall
        		{0,3,2, 0,3,6, 3}, 
        		// Right wall
        		{8,3,2, 8,3,6, 1}, 
        		// Front wall
        		{2,3,0, 6,3,0, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), false);	
            }
            
            
            // Box (DQRM)
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock!=null)
        	{
        		for (int[] uvw : new int[][]{
	            	{2,1,2}, 
	        		})
	            {
	            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
	            }
        	}
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{4,2,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{3,1,1, 0, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn broker
            	int[] entityPos = new int[] {3,1,6};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{2,2,7, 2}, {4,2,7, 2}, 
                	{7,2,2, 3}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
    
    
    // --- Taiga Armory --- //
	// designed by AstroTibs and THASSELHOFF
    
    public static class TaigaArmory extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			"     FFF     ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			"     FFF     ",
    			"   F FFF F   ",
    			"     FFF     ",
    			"     FFF     ",
    			"     FFF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaArmory() {}

        public TaigaArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, (byte)1, this.coordBaseMode);
        		
                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,0,6, 10,0,6}, 
            	{4,0,7, 8,0,7}, 
            	{5,0,8, 7,0,8}, 
            	// Interior walls
            	{1,4,10, 1,4,11}, {11,4,10, 11,4,11}, 
            	{2,4,9, 2,5,9}, {10,4,9, 10,5,9}, 
            	{2,1,9, 2,2,9}, {10,1,9, 10,2,9}, 
            	// Ceiling supports
            	{4,5,9, 4,5,9}, {6,5,9, 6,5,9}, {8,5,9, 8,5,9}, 
            	// Inside ceiling
            	{6,7,6, 6,7,11}, 
            	{4,6,6, 8,6,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{2,0,5, 5,0,5}, {7,0,5, 10,0,5}, 
    			{1,0,5, 1,0,12}, {11,0,5, 11,0,12}, 
    			{2,0,7, 3,0,9}, {9,0,7, 10,0,9}, 
    			{4,0,8, 4,0,9}, {8,0,8, 8,0,9}, 
    			{5,0,9, 7,0,9}, 
    			{1,0,12, 4,0,12}, {5,0,11, 7,0,13}, {8,0,12, 11,0,12}, 
    			// Front wall
    			{6,7,5, 6,7,5}, 
    			{4,6,5, 8,6,5}, 
    			{1,4,5, 3,4,5}, {5,4,5, 7,4,5}, {9,4,5, 11,4,5}, 
    			{1,2,5, 2,2,5}, {4,2,5, 5,2,5}, {7,2,5, 8,2,5}, {10,2,5, 11,2,5}, 
    			// Left wall
    			{1,4,6, 1,4,8}, 
    			{1,2,8, 1,2,9}, 
    			{1,2,6, 1,2,6}, 
    			// Right wall
    			{11,4,6, 11,4,8}, 
    			{11,2,8, 11,2,9}, 
    			{11,2,6, 11,2,6}, 
    			// Back wall
    			{4,6,12, 5,6,12}, {7,6,12, 8,6,12}, 
    			{1,4,12, 4,4,12}, {8,4,12, 11,4,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{2,0,10, 4,0,11}, {5,0,10, 7,0,10}, {8,0,10, 10,0,11}, 
        		// Left wall
        		{1,1,10, 1,2,12}, 
        		// Right wall
        		{11,1,10, 11,2,12}, 
        		// Back wall
        		{2,1,12, 4,2,12}, {8,1,12, 10,2,12}, 
        		// Fireplace
        		{6,5,12, 6,7,12}, 
        		{5,3,12, 7,4,12}, 
        		{5,2,12, 5,2,12}, {6,2,13, 6,2,13}, {7,2,12, 7,2,12}, 
        		{5,1,12, 7,1,13}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Furnace basin
    			{5,1,11, 1}, {6,1,11, 2}, {7,1,11, 0}, 
    			// Furnace back
    			{5,2,13, 0}, {6,3,13, 2}, {7,2,13, 1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Corners
        		{3,0,3}, {9,0,3}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,1,3, -1}, {9,1,3, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Interior beams
            	{3,1,9, 3,4,9}, {9,1,9, 9,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{5,8,4, 7,8,13}, 
            	{3,7,4, 5,7,13}, {7,7,4, 9,7,13}, 
            	{1,6,4, 3,6,13}, {9,6,4, 11,6,13}, 
            	{1,5,4, 1,5,13}, {11,5,4, 11,5,13}, 
            	{0,4,4, 0,5,13}, {12,4,4, 12,5,13}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{6,0,5, 6,0,5}, 
            	{5,0,1, 7,0,4}, 
            	// Left wall
            	{1,3,6, 1,3,8}, {1,3,10, 1,3,11}, 
            	{1,1,6, 1,1,8}, 
            	// Right wall
            	{11,3,6, 11,3,8}, {11,3,10, 11,3,11}, 
            	{11,1,6, 11,1,8}, 
            	// Ceiling
            	{3,5,6, 3,5,11}, 
            	{5,5,6, 5,5,11}, 
            	{7,5,6, 7,5,11}, 
            	{9,5,6, 9,5,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,5,5, 10,5,5}, 
            	{1,3,5, 11,3,5}, 
            	{1,1,5, 5,1,5}, {7,1,5, 11,1,5}, 
            	// Back wall 
            	{2,5,12, 5,5,12}, {7,5,12, 10,5,12}, 
            	{1,3,12, 4,3,12}, {8,3,12, 11,3,12}, 
            	// Interior
            	{1,3,9, 2,3,9}, {10,3,9, 11,3,9}, 
            	{1,1,9, 1,1,9}, {11,1,9, 11,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
    		
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Front steps
    			{5,0,0, 0}, {6,0,0, 3}, {7,0,0, 1}, 
    			// Front awning
    			{5,3,4, 0}, {7,3,4, 1}, 
    			{5,3,3, 0}, {7,3,3, 1}, 
    			{5,3,2, 0}, {7,3,2, 1}, 
    			// Desk
    			{5,1,9, 1+4}, {7,1,9, 0+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{4,4,9, 8,4,9}, 
            	// Entry posts
            	{5,1,2, 5,2,2}, {7,1,2, 7,2,2}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{6,3,2, 6,3,4}, 
            	// Ceiling
            	{2,5,6, 2,5,8}, {2,5,10, 2,5,11}, 
            	{4,5,6, 4,5,8}, {4,5,10, 4,5,11}, 
            	{6,5,6, 6,5,8}, {6,5,10, 6,5,11}, 
            	{8,5,6, 8,5,8}, {8,5,10, 8,5,11}, 
            	{10,5,6, 10,5,8}, {10,5,10, 10,5,11}, 
            	// Counter
            	{6,1,9, 6,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Front awning
            	{6,4,2, 6,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwm : new int[][]{
        		// Front wall
        		{4,4,5, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // Purple
        		{8,4,5, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // Purple
        		{3,2,5, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // Purple
        		{9,2,5, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // Purple
        		// Left wall
        		{1,2,7, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // Purple
        		// Right wall
        		{11,2,7, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // Purple
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{5,1,8, 2}, {6,1,8, 2}, {7,1,8, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// u, v, w, orientation, isUpper, isVertical
            	
            	// Front wall
            	{3,4,4, 2, 0, 1}, {5,4,4, 2, 0, 1}, {7,4,4, 2, 0, 1}, {9,4,4, 2, 0, 1}, 
            	{2,2,4, 2, 0, 1}, {4,2,4, 2, 0, 1}, {8,2,4, 2, 0, 1}, {10,2,4, 2, 0, 1}, 
            	// Left wall
            	{0,2,6, 3, 0, 1}, {0,2,8, 3, 0, 1}, 
            	// Right wall
            	{12,2,6, 1, 0, 1}, {12,2,8, 1, 0, 1}, 
            	// Desk
            	{4,1,9, 3, 1, 0}, {8,1,9, 1, 1, 0}, 
            	// Above desk
            	{4,3,9, 2, 1, 0}, {5,3,9, 2, 1, 0}, {6,3,9, 2, 1, 0}, {7,3,9, 2, 1, 0}, {8,3,9, 2, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{6,2,12, 2}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{3,4,10}, {9,4,10}, 
            	{3,4,8}, {9,4,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Brick Chimney on brick wall - becomes two brick walls
        	Block brickChimneyBlock = Block.getBlockFromName(ModObjects.brickChimney_DQRM);
			Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		blockObject = ModObjects.chooseModBrickWall();
    		if (blockObject!=null)
        	{
    			biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];
        	}
        	for (int[] uvwoh : new int[][]{
        		// u, v, w
            	// Orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chimney height (1 or 2) - make the uvw coordinates equal to the TOP of the chimney
    			{6,10,12, 2}, 
        		})
            {
    			if (brickChimneyBlock!=null)
            	{
    				// Chimney
    				this.placeBlockAtCurrentPosition(world, brickChimneyBlock, StructureVillageVN.getBedOrientationMeta(uvwoh[3], this.coordBaseMode, false), uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
    				// Brick wall underneath
    				int [] uvw = new int[] {uvwoh[0], uvwoh[1]-1, uvwoh[2]};
    				this.placeBlockAtCurrentPosition(world, biomeBrickWallBlock, biomeBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
    				this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            	}
    			else
    			{
    				// Make non-DQ chimney
    				for (int i=0; i<uvwoh[3]; i++)
    				{
    					int[] uvw = new int[] {uvwoh[0], uvwoh[1]-i, uvwoh[2]};
    					// Two brick walls
    					this.placeBlockAtCurrentPosition(world, biomeBrickWallBlock, biomeBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
    	    			this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
    				}
    			}
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
        			{7,3,11, 2}, 
                	// Outside
                	{8,3,4, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
        			{5,3,11, 2}, 
                	// Outside
                	{4,3,4, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
    		for (int[] uvwom : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			// Pot content meta (in case it reverts to a flower pot)
    			
    			// Behind the counter
    			{10,1,11, 2, 0}, // Nothing 
    			// In the main area
    			{2,1,8, 1, 0}, // Nothing
    			{10,1,6, 3, 0}, // Nothing
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwom[3], this.coordBaseMode, false), uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwom[4], uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            }
            
            
            // Small Chair (DQRM)
        	Block smallChairBlock = Block.getBlockFromName(ModObjects.smallChair_DQRM);
        	if (smallChairBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        			{4,1,11, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, smallChairBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Main area
    			{2,1,6, 1, -1, 0}, 
    			{10,1,8, 3, -1, 0}, 
    			// Behind the counter
    			{2,1,11, 2, -1, 0}, 
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Firewood (DQRM)
        	Block firewoodBlock = Block.getBlockFromName(ModObjects.firewood_DQRM);
        	if (firewoodBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{8,1,11, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, firewoodBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{6,2,9, 0},
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{6,1,5, 0, 1, 1}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {5,1,10};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {7,1,10};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
    }
	
	
	// --- Taiga Bank --- //
	// designed by THASSELHOFF

	public static class TaigaBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFF",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			"FFFFFFFFFFF",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaBank() {}

		public TaigaBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{3,0,0, 7,0,2}, 
    			{3,0,3, 3,0,5}, {7,0,3, 7,0,5}, 
    			{2,0,5, 2,0,5}, {8,0,5, 8,0,5}, 
    			{1,0,5, 1,0,11}, {9,0,5, 9,0,11}, 
    			{2,0,11, 8,0,11}, 
    			// Entry
    			{3,3,3, 3,3,4}, {7,3,3, 7,3,4}, 
    			{3,1,3, 3,1,4}, {7,1,3, 7,1,4}, 
    			{4,1,2, 4,3,2}, {5,3,2, 5,3,2}, {6,1,2, 6,3,2}, 
    			// Front wall
    			{2,1,5, 2,4,5}, {8,1,5, 8,4,5}, 
    			// Left wall
    			{1,7,8, 1,7,8}, 
    			{1,6,7, 1,6,9}, 
    			{1,4,6, 1,4,10}, 
    			{1,2,6, 1,3,6}, {1,2,10, 1,3,10}, 
    			{1,1,6, 1,1,10}, 
    			// Right wall
    			{9,7,8, 9,7,8}, 
    			{9,6,7, 9,6,9}, 
    			{9,4,6, 9,4,10}, 
    			{9,2,6, 9,3,6}, {9,2,10, 9,3,10}, 
    			{9,1,6, 9,1,10}, 
    			// Back wall
    			{2,1,11, 8,4,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{4,0,10, 6,0,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Entry
        		{3,1,0, 3,1,1}, {7,1,0, 7,1,1}, 
    			// Buttresses 
        		{0,1,11, 0,1,11}, {10,1,11, 10,1,11}, 
        		{0,1,5, 0,1,5}, {10,1,5, 10,1,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{4,0,3, 6,0,5}, 
            	{2,0,6, 8,0,9}, 
            	{2,0,10, 8,0,10}, {7,0,10, 8,0,10}, 
            	// Ceiling
            	{4,4,3, 6,4,5}, 
            	{2,5,6, 8,5,6}, 
            	{2,6,7, 8,6,7}, 
            	{2,7,8, 8,7,8}, 
            	{2,6,9, 8,6,9}, 
            	{2,5,10, 8,5,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front buttressing
            	{3,2,1, 3,3,1}, {7,2,1, 7,3,1}, 
            	// Side buttressing
            	{0,2,11, 0,4,11}, {10,2,11, 10,4,11}, 
            	{0,2,5, 0,4,5}, {10,2,5, 10,4,5}, 
            	// Ceiling
            	{3,5,7, 3,5,9}, {3,6,8, 3,6,8}, 
            	{5,5,7, 5,5,9}, {5,6,8, 5,6,8}, 
            	{7,5,7, 7,5,9}, {7,6,8, 7,6,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{3,1,6}, {7,1,6}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Left wall
        		{3,2,3, 3,2,4, (GeneralConfig.useVillageColors? this.townColor : 10)}, // Purple
        		{1,2,7, 1,3,9, (GeneralConfig.useVillageColors? this.townColor : 10)}, // Purple
        		// Right wall
        		{7,2,3, 7,2,4, (GeneralConfig.useVillageColors? this.townColor : 10)}, // Purple
        		{9,2,7, 9,3,9, (GeneralConfig.useVillageColors? this.townColor : 10)}, // Purple
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
    		
    		
    		// Logs (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Corners
    			{1,1,11, 1,4,11}, {9,1,11, 9,4,11}, 
    			{1,1,5, 1,4,5}, {9,1,5, 9,4,5}, 
    			{3,1,5, 3,4,5}, {7,1,5, 7,4,5}, 
    			{3,1,2, 3,3,2}, {7,1,2, 7,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry roof
            	{3,4,1, 3,4,4}, 
            	{4,5,1, 6,5,4}, 
            	{7,4,1, 7,4,4}, 
            	// Side beams
            	{1,5,6, 1,5,10}, {9,5,6, 9,5,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Entry
    			{4,4,2, 6,4,2}, 
    			// Main roof
    			{0,5,5, 10,5,5}, 
    			{0,6,6, 10,6,6}, 
    			{0,7,7, 10,7,7}, 
    			{0,8,8, 10,8,8}, 
    			{0,7,9, 10,7,9}, 
    			{0,6,10, 10,6,10}, 
    			{0,5,11, 10,5,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry chairs
        		{4,1,4, 1}, {6,1,4, 0}, 
        		// Desk
        		{3,1,9, 1+4}, {7,1,9, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{4,1,9, 6,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,4,9, 7,4,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Entryway
            	{4,4,1, 2, 0, 0}, {5,4,1, 2, 0, 0}, {6,4,1, 2, 0, 0}, 
            	// Counter
            	{3,1,10, 0, 1, 0}, {7,1,10, 0, 1, 0}, 
            	// Tops of interior trees?
            	{2,4,6, 1, 0, 0}, {8,4,6, 3, 0, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
    		
            
            // Leaves
        	for (int[] uvwuvwm : new int[][]{
        		{2,2,6, 2,3,6, 1}, // Spruce
        		{8,2,6, 8,3,6, 1}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvwm[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvwm[6]%4 + 4; // +4 for sheared
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], leafBlock, leafMeta, leafBlock, leafMeta, false);	
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		{2,1,6, 10}, // To be used as the base of the fake decorative tree
        		{8,1,6, 10}, // To be used as the base of the fake decorative tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{3,4,8}, {5,4,8}, {7,4,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,2,0, -1}, {7,2,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{5,3,10, 2}, 
                	// Outside
                	{5,3,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{3,1,8, 2}, {4,1,8, 2}, {5,1,8, 2}, {6,1,8, 2}, {7,1,8, 2}, 
        		// Chairs
        		{4,1,5, 0}, {6,1,5, 0}, 
        		{4,1,3, 2}, {6,1,3, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{3,3,10, 3,3,10}, {7,3,10, 7,3,10}, 
            	{3,3,9, 7,3,9}, 
            	{3,2,9, 4,2,9}, {6,2,9, 7,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{5,1,2, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {5,1,10};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Taiga Inn --- //
	// designed by THASSELHOFF

	public static class TaigaInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                 ",
    			"  FFFFF          ",
    			"  FFFFF          ",
    			"  FFFFF          ",
    			"  FFFFF          ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFF       ",
    			"  FFFFFFFF       ",
    			"  FFFFFPPP       ",
    			"  FFFFFPPP       ",
    			"       PPP       ",
    			"       PPP       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaInn() {}

		public TaigaInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Decor
            int[][] decorUVW = new int[][]{
            	{0,0,0},
            	{10,0,13},
            	{14,0,3},
            };  
            
            for (int j=0; j<decorUVW.length; j++)
            {
            	// Get coordinates
            	int[] uvw = decorUVW[j];
            	
            	// Set random seed
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(uvw[1]),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
            			);
            	
            	int decorHeightY;
            	
            	// Get ground level
            	if (this.decorHeightY.size()<(j+1))
            	{
            		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
            		// Add new ground level
            		decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
            		this.decorHeightY.add(decorHeightY);
            	}
            	else
            	{
            		// There is already (presumably) a value for this ground level, so this decor is being multiply generated.
            		// Retrieve ground level
            		decorHeightY = this.decorHeightY.get(j);
            	}
            	
            	
            	// Generate decor - no trough
            	ArrayList<BlueprintData> decorBlueprint = StructureVillageVN.getRandomDecorBlueprint(this.villageType, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ, 
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Entry
    			{9,1,5, 9,1,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
    		
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Desk
    			{6,1,8, 1+4}, {8,1,8, 0+4}, 
    			// Upstairs chair
    			{6,4,7, 2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		// Downstairs
            	{13,1,9}, 
            	{5,1,3}, 
            	{5,1,13}, 
            	// Upstairs
            	{3,4,3}, 
            	{5,4,11}, 
            	{7,4,9}, 
            	{13,4,7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{9,2,5, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		// Downstairs
        		{13,2,9}, 
        		{5,2,3}, 
        		{5,2,13}, 
        		// Upstairs
            	{7,5,9}, 
            	{4,5,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Upstairs
            	{3,5,3, 1}, 
            	{5,5,11, 0}, 
            	{13,5,7, 0}, 
        		// Downstairs
            	{6,2,8, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{7,0,4, 9,0,4, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
        	
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Entry steps
    			{7,0,5, 9,0,5}, 
    			// Front walls
    			{4,7,2, 4,7,2}, 
    			{3,6,2, 5,6,2}, 
    			{2,5,2, 3,5,2}, {5,5,2, 6,5,2}, 
    			{2,3,2, 6,3,2}, 
    			{2,2,2, 3,2,2}, {5,2,2, 6,2,2}, 
    			{2,0,2, 6,1,2}, 
    			
    			{7,0,6, 7,3,6}, 
    			{8,3,6, 8,3,6}, 
    			{9,0,6, 11,3,6}, 
    			{12,0,6, 12,1,6}, {12,3,6, 12,3,6}, 
    			{13,0,6, 14,3,6}, 
    			// Left walls
    			{2,7,8, 2,7,8}, 
    			{2,6,7, 2,6,9}, 
    			{2,5,6, 2,5,7}, {2,5,9, 2,5,10}, 
    			{2,3,3, 2,3,13}, 
    			{2,2,3, 2,2,3}, {2,2,5, 2,2,7}, {2,2,9, 2,2,11}, {2,2,13, 2,2,13}, 
    			{2,0,3, 2,1,13}, 
    			// Right walls
    			{6,3,2, 6,3,5}, 
    			{6,2,2, 6,2,3}, {6,2,5, 6,2,5}, 
    			{6,0,2, 6,1,5}, 
    			
    			{14,7,8, 14,7,8}, 
    			{14,6,7, 14,6,9}, 
    			{14,5,7, 14,5,7}, {14,5,9, 14,5,9}, 
    			{14,3,7, 14,3,9}, 
    			{14,2,7, 14,2,7}, {14,2,9, 14,2,9}, 
    			{14,0,7, 14,1,9}, 
    			
    			{6,3,11, 6,3,13}, 
    			{6,2,11, 6,2,11}, {6,2,13, 6,2,13}, 
    			{6,0,11, 6,1,13}, 
    			// Back walls
    			{3,6,14, 5,6,14}, 
    			{2,5,14, 3,5,14}, {5,5,14, 6,5,14}, 
    			{2,3,14, 6,3,14}, 
    			{2,2,14, 3,2,14}, {5,2,14, 6,2,14}, 
    			{2,0,14, 6,1,14}, 
    			
    			{7,3,10, 13,3,10}, 
    			{7,2,10, 11,2,10}, {13,2,10, 13,2,10}, 
    			{7,0,10, 13,1,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Stained Glass Panes
        	for(int[] uvwm : new int[][]{
        		// Upstairs
        		{2,5,8, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		// Downstairs
        		{2,2,4, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{2,2,8, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{2,2,12, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		
        		{4,2,2, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{6,2,4, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{12,2,6, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{14,2,8, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{12,2,10, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{6,2,12, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{4,2,14, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);	
            }
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,3, 5,0,13}, 
            	{6,0,7, 13,0,9}, 
            	{8,0,6, 8,0,6}, 
            	// Downstairs Walls
            	{3,1,10, 3,3,10}, 
            	{4,3,10, 4,3,10}, 
            	{5,1,10, 6,3,10}, 
            	
            	{3,1,6, 3,3,6}, 
            	{4,3,6, 4,3,6}, 
            	{5,1,6, 6,3,6}, 
            	
            	{10,1,7, 10,3,7}, {10,3,8, 10,3,8}, {10,1,9, 10,3,9}, 
            	// Upstairs walls
            	{3,4,10, 3,5,10}, 
            	{4,6,10, 4,6,10}, 
            	{5,4,10, 5,5,10}, {6,5,10, 13,5,10}, 
            	
            	{9,4,9, 9,5,9}, 
            	{9,5,8, 9,6,8}, 
            	{9,4,7, 9,5,7}, 

            	{3,4,6, 3,5,6}, 
            	{4,6,6, 4,6,6}, 
            	{5,4,6, 5,5,6}, {6,5,6, 13,5,6}, 
            	
            	{2,5,11, 2,5,13}, {6,5,11, 6,5,13}, 
            	{2,5,3, 2,5,5}, {6,5,3, 6,5,5}, 
            	// Ceiling
            	{3,6,9, 3,6,13}, {5,6,9, 5,6,13}, {6,6,9, 13,6,9}, 
            	{3,6,3, 3,6,7}, {5,6,3, 5,6,7}, {6,6,7, 13,6,7}, 
            	// Roof filling
            	{4,7,3, 4,7,13}, 
            	{2,7,8, 2,7,8}, {5,7,8, 14,7,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,8,1, 4,8,7}, {4,8,9, 4,8,15}, 
            	{3,7,1, 3,7,6}, {3,7,10, 3,7,15}, {5,7,1, 5,7,6}, {5,7,10, 5,7,15}, 
            	{2,6,1, 2,6,5}, {2,6,11, 2,6,15}, {6,6,1, 6,6,5}, {6,6,11, 6,6,15}, 
            	{1,5,1, 1,5,4}, {1,5,12, 1,5,15}, {7,5,1, 7,5,4}, {7,5,12, 7,5,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,5,11, 1,5,11}, {7,5,11, 15,5,11}, 
    			{1,6,10, 2,6,10}, {6,6,10, 15,6,10}, 
    			{1,7,9, 3,7,9}, {5,7,9, 15,7,9}, 
    			{1,8,8, 15,8,8}, 
    			{1,7,7, 3,7,7}, {5,7,7, 15,7,7}, 
    			{1,6,6, 2,6,6}, {6,6,6, 15,6,6}, 
    			{1,5,5, 1,5,5}, {7,5,5, 15,5,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,3, 2,4,13}, 
            	{6,4,3, 6,4,6}, 
            	{6,4,10, 6,4,13}, 
            	{14,4,5, 14,4,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,4,14, 7,4,14}, 
            	{1,4,2, 7,4,2}, 
            	{7,4,10, 13,4,10}, 
            	{7,4,6, 13,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{8,3,5, 8,3,5}, 
            	// Desk
            	{7,1,8, 7,1,8}, 
            	// Upstairs floor
            	{3,3,11, 5,3,13}, 
            	{4,3,9, 9,3,9}, 
            	{3,3,7, 9,3,8}, {11,3,7, 13,3,9}, 
            	{4,3,6, 4,3,6}, 
            	{3,3,3, 5,3,5}, 
            	// Ceiling
            	{4,6,11, 4,6,13}, 
            	{4,6,9, 4,6,9}, 
            	{3,6,8, 8,6,8}, {10,6,8, 13,6,8}, 
            	{4,6,7, 4,6,7}, 
            	{4,6,3, 4,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Entry awning
            	{7,3,5}, {9,3,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chair arm rests
        		{5,4,7, 3}, {7,4,7, 1}, 
        		// Desk
        		{6,1,7, 2}, {7,1,7, 2}, {8,1,7, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Front wall
            	{4,5,1, 2, 0, 1}, 
            	{3,2,1, 2, 1, 1}, {5,2,1, 2, 1, 1}, 
            	{11,2,5, 2, 1, 1}, {13,2,5, 2, 1, 1}, 
            	// Left wall
            	{1,2,13, 3, 1, 1}, 
            	{1,2,11, 3, 1, 1}, 
            	{1,2,9, 3, 1, 1}, {1,5,9, 3, 1, 1}, 
            	{1,2,7, 3, 1, 1}, {1,5,7, 3, 1, 1}, 
            	{1,2,5, 3, 1, 1}, 
            	{1,2,3, 3, 1, 1}, 
            	// Right wall
            	{7,2,3, 1, 1, 1}, {7,2,5, 1, 1, 1}, 
            	{15,5,8, 1, 0, 1}, 
            	{15,2,7, 1, 1, 1}, {15,2,9, 1, 1, 1}, 
            	{7,2,11, 1, 1, 1}, {7,2,13, 1, 1, 1}, 
            	// Back wall
            	{3,2,15, 0, 1, 1}, 
            	{4,5,15, 0, 0, 1}, 
            	{5,2,15, 0, 1, 1}, 
            	{11,2,11, 0, 1, 1}, 
            	{13,2,11, 0, 1, 1}, 
            	// Counter
            	{6,1,9, 0, 1, 0}, {8,1,9, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{3,1,9, 3,3,9, 1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        			
                	// Upstairs
                	{4,4,13, 3}, 
                	{5,4,4, 0}, 
                	{12,4,9, 3}, 
                	
                	// Downstairs
                	{3,1,12, 2}, 
                	{3,1,4, 0}, 
                	{12,1,7, 3}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	else
        	{
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Upstairs
                	{4,4,12, 3, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
                	{5,4,4, 0, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
                	{12,4,8, 3, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
                	
                	// Downstairs
                	{4,1,12, 2, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
                	{4,1,4, 0, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
                	{12,1,8, 3, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
        	}
            
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Front entry
//                	{10,2,5, 2}, 
                	// Hanging signs
                	{1,3,2, 1}, {7,3,2, 3}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Front entrance
            	{8,1,6, 2, 1, 1}, 
            	// Downstairs doors
            	{10,1,8, 1, 1, 0}, 
            	{4,1,6, 2, 1, 0}, 
            	{4,1,10, 0, 1, 1}, 
            	// Upstairs doors
            	{4,4,10, 0, 1, 1}, 
            	{4,4,6, 2, 1, 1}, 
            	{9,4,8, 1, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {7,1,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Taiga Pawn Shop --- //
	// designed by THASSELHOFF

	public static class TaigaPawnShop extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"         ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			"     FFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaPawnShop() {}

		public TaigaPawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaPawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaPawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{0,0,0},
            };  
            
            for (int j=0; j<decorUVW.length; j++)
            {
            	// Get coordinates
            	int[] uvw = decorUVW[j];
            	
            	// Set random seed
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(uvw[1]),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
            			);
            	
            	int decorHeightY;
            	
            	// Get ground level
            	if (this.decorHeightY.size()<(j+1))
            	{
            		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
            		// Add new ground level
            		decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
            		this.decorHeightY.add(decorHeightY);
            	}
            	else
            	{
            		// There is already (presumably) a value for this ground level, so this decor is being multiply generated.
            		// Retrieve ground level
            		decorHeightY = this.decorHeightY.get(j);
            	}
            	
            	
            	// Generate decor - no trough
            	ArrayList<BlueprintData> decorBlueprint = StructureVillageVN.getRandomDecorBlueprint(this.villageType, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ, 
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{6,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone, part 1
    		for(int[] uvwuvw : new int[][]{
    			// Ground
    			{4,0,7, 7,0,7}, 
    			{7,0,6, 7,0,6}, 
    			{4,0,5, 7,0,5}, 
    			{1,0,2, 7,0,4}, 
    			{5,0,1, 7,0,1}, 
    			{5,0,0, 5,0,0}, {7,0,0, 7,0,0}, 
    			// Front wall
    			{3,3,2, 4,3,2}, 
    			// Right wall
    			{7,2,5, 7,3,6}, {7,3,3, 7,3,3}, 
    			{7,1,3, 7,1,6}, 
    			// Back wall
    			{3,3,7, 7,3,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{7,1,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
            
        	// Brick wall
			Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		blockObject = ModObjects.chooseModBrickWall();
    		if (blockObject!=null)
        	{
    			biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];
        	}
        	for (int[] uvw : new int[][]{
    			{5,1,1}, 
        		})
            {
				this.placeBlockAtCurrentPosition(world, biomeBrickWallBlock, biomeBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Entry
            	{5,2,1, -1}, {7,2,1, -1}, 
            	// Interior
            	{4,3,3, 0}, 
            	{4,3,6, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{6,1,6, 3, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
            
    		
    		// Cobblestone, part 2
    		for(int[] uvwuvw : new int[][]{
    			// Front wall
    			{4,6,2, 4,6,2}, 
    			{3,5,2, 5,5,2}, 
    			{1,2,2, 2,2,2}, 
    			{1,0,2, 4,1,2}, 
    			// Left wall
    			{1,3,2, 1,3,5}, 
    			{1,2,4, 1,2,5}, 
    			{1,0,3, 1,1,4}, 
    			// Back wall
    			{4,6,7, 4,6,7}, 
    			{3,5,7, 5,5,7}, 
    			{1,3,7, 1,3,7}, 
    			{6,2,7, 7,2,7}, {4,2,7, 4,2,7}, 
    			{5,1,7, 7,1,7}, 
    			// Ceiling
    			{2,4,4, 2,4,4}, 
    			{3,5,3, 3,5,6}, 
    			{4,6,3, 4,6,6}, 
    			{5,5,3, 5,5,6}, 
    			{6,4,3, 6,4,6}, 
    			// Around door
    			{5,1,2, 5,3,2}, {6,3,2, 6,3,2}, {7,1,2, 7,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Ground
        		{1,0,5, 3,0,7}, {4,0,6, 6,0,6}, 
        		// Front wall
        		{2,3,2, 2,3,2}, {4,2,2, 4,2,2}, 
        		// Left wall
        		{1,1,6, 1,3,6}, {1,1,5, 1,1,5}, 
        		{1,2,3, 1,2,3}, 
        		// Right wall
        		{7,3,4, 7,3,4}, 
        		{7,2,3, 7,2,4}, 
        		// Back wall
        		{2,3,7, 2,3,7}, 
        		{1,2,7, 2,2,7}, 
        		{1,1,7, 4,1,7}, 
        		// Ceiling
        		{2,4,3, 2,4,3}, {2,4,5, 2,4,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,3,1, 0,3,4}, {0,3,7, 0,3,8}, 
            	{1,4,1, 1,4,2}, {1,4,7, 1,4,8}, 
            	{2,5,1, 2,5,4}, {2,5,6, 2,5,8}, 
            	{3,6,1, 3,6,8}, 
            	{4,7,1, 4,7,8}, 
            	{5,6,2, 5,6,7}, 
            	{6,5,1, 6,5,2}, {6,5,4, 6,5,5}, 
            	{7,4,1, 7,4,3}, {7,4,7, 7,4,8}, 
            	{8,3,1, 8,3,2}, {8,3,5, 8,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{0,3,5, 0,3,6}, 
            	{1,4,3, 1,4,6}, 
            	{2,5,5, 2,5,5}, 
            	
            	{5,6,1, 5,6,1}, {5,6,8, 5,6,8}, 
            	{6,5,3, 6,5,3}, {6,5,6, 6,5,8}, 
            	{7,4,4, 7,4,6}, 
            	{8,3,3, 8,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	// Roof lining
        		{2,4,1, 6,4,1}, 
        		{2,4,8, 6,4,8}, 
        		// Windows
        		{3,2,2, 3,2,2}, 
        		// Ceiling
        		{4,5,3, 4,5,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Upper walls
            	{2,4,2, 3,4,2}, {5,4,2, 6,4,2}, 
            	{2,4,7, 2,4,7}, {4,4,7, 6,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Counter
        		{2,1,5, 1+4}, {5,1,5, 0+4}, 
        		// Wall tops
        		{3,4,7, 1+4}, 
        		{5,4,2, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Wall
            	{4,4,2, 4,4,2}, 
            	// Counter
            	{3,1,5, 4,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof supports
            	{3,5,8, 5,5,8}, 
            	{3,5,1, 5,5,1}, 
            	// Counter
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{2,1,4, 2}, {3,1,4, 2}, {4,1,4, 2}, {5,1,4, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Front wall
            	{2,0,1, 2, 0, 1}, {4,2,1, 2, 0, 1}, 
            	// Shelf
            	{2,2,4, 1, 1, 0}, 
            	{2,2,3, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{2,3,5, 6,3,5}, 
            	{2,2,5, 2,2,5}, {4,2,5, 5,2,5}, 
            	// Back windows
            	{3,2,7, 3,2,7}, {5,2,7, 5,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{6,1,5, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Box (DQRM)
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock!=null)
        	{
        		for (int[] uvw : new int[][]{
                	// Front of store
                	{2,1,3}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{6,3,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{6,1,2, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn broker
            	int[] entityPos = new int[] {3,1,6};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{2,2,7, 2}, {4,2,7, 2}, {6,2,7, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
    
    
    // --- Savanna Armory --- //
	// designed by AstroTibs and THASSELHOFF
    
    public static class SavannaArmory extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			" FFFFFF   FFFFFF ",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			" FFFFFF   FFPPFF ",
    			"            PP   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 11;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SavannaArmory() {}

        public SavannaArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SavannaArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SavannaArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, (byte)1, this.coordBaseMode);
        		
                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{12,0,2, 13,0,2}, 
            	{11,0,3, 14,0,5}, 
            	{11,0,6, 11,0,6}, 
            	{4,0,3, 5,0,6}, 
            	{6,0,4, 10,0,5}, 
            	// Roof
            	{3,4,6, 5,4,6}, 
            	{2,4,4, 2,4,5}, {5,4,4, 5,4,5}, 
            	{2,4,3, 5,4,3}, 
            	
            	{7,4,4, 9,4,5}, 
            	
            	{11,4,6, 14,4,6}, 
            	{11,4,4, 11,4,5}, {14,4,4, 14,4,5}, 
            	{11,4,3, 14,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Stained Terracotta, part 1
        	for (int[] uvwuvwc : new int[][]{
        		// Left wall
        		{1,1,3, 1,3,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{1,1,4, 1,1,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{1,3,4, 1,3,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{1,1,6, 1,3,6, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Front face
        		{3,3,2, 4,3,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{3,1,2, 4,1,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Front door
        		{11,1,2, 11,3,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,3,2, 13,3,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{14,1,2, 14,3,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Right wall
        		{15,1,4, 15,1,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{15,3,4, 15,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Back wall
        		{3,1,7, 4,1,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{3,3,7, 4,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,1,7, 13,1,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,3,7, 13,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Interior posts
        		{6,1,6, 6,3,6, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{6,1,3, 6,3,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,1,6, 10,3,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,1,3, 10,3,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Logs (Vertical), part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{8,3,3, 8,3,3}, {8,1,3, 8,1,3}, 
            	// Back wall
            	{8,3,6, 8,3,6}, {8,1,6, 8,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
			
			
			// Torches
			for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
				// Front wall
				{4,2,2, -1}, 
				{8,2,3, -1}, 
				// Right wall
				{15,2,5, -1}, 
				// Back wall
				{3,2,7, -1}, 
				{8,2,6, -1}, 
				{12,2,7, -1}, 
				}) {
				this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
			}
            
        	
            // Stained Terracotta, part 2
        	for (int[] uvwuvwc : new int[][]{
        		// Front face
        		{2,1,2, 2,3,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,1,2, 5,3,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Right wall
        		{15,1,3, 15,3,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{15,1,6, 15,3,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Back wall
        		{2,1,7, 2,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{5,1,7, 5,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{11,1,7, 11,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{14,1,7, 14,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Logs (Vertical), part 2
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{7,1,3, 7,3,3}, 
            	{9,1,3, 9,3,3}, 
            	// Back wall
            	{7,1,6, 7,3,6}, 
            	{9,1,6, 9,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
    		// Stripped logs (Vertical)
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{1,1,7, 1,3,7}, {6,1,7, 6,3,7}, {10,1,7, 10,3,7}, {15,1,7, 15,3,7}, 
    			{1,1,2, 1,3,2}, {6,1,2, 6,3,2}, {10,1,2, 10,3,2}, {15,1,2, 15,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Ceiling
        		{3,4,5, 3+4}, {4,4,5, 0+4}, 
        		{3,4,4, 1+4}, {4,4,4, 2+4}, 
        		
        		{12,4,5, 3+4}, {13,4,5, 0+4}, 
        		{12,4,4, 1+4}, {13,4,4, 2+4}, 
        		// Left desk
        		{4,1,6, 3+4}, 
        		{4,1,4, 2+4}, 
        		// Right desk
        		{12,1,5, 1+4}, {14,1,5, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,2, 0,3,7}, 
            	{1,3,1, 6,3,1}, {7,3,2, 9,3,2}, {10,3,1, 15,3,1}, 
            	{16,3,2, 16,3,7}, 
            	{1,3,8, 6,3,8}, {7,3,7, 9,3,7}, {10,3,8, 15,3,8}, 
            	// Ceiling
            	{12,3,6, 14,3,6}, 
            	{5,3,3, 5,3,6}, 
            	{6,3,4, 10,3,5}, 
            	// Desk
            	{4,1,5, 4,1,5}, 
            	{13,1,5, 13,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,5,4, 4,5,5}, {12,5,4, 13,5,5}, 
            	
            	{1,4,2, 1,4,7}, 
            	{2,4,2, 5,4,2}, {2,4,7, 5,4,7}, 
            	{6,4,2, 6,4,7}, 
            	{7,4,3, 9,4,3}, {7,4,6, 9,4,6}, 
            	{10,4,2, 10,4,7}, 
            	{11,4,2, 14,4,2}, {11,4,7, 14,4,7}, 
            	{15,4,2, 15,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Front
            	{3,2,1, 2, 0, 1}, 
            	{4,2,1, 2, 0, 1}, 
            	{8,2,2, 2, 0, 1}, 
            	// Left
            	{0,2,5, 3, 0, 1}, 
            	{0,2,4, 3, 0, 1}, 
            	// Right
            	{16,2,5, 1, 0, 1}, 
            	{16,2,4, 1, 0, 1}, 
            	// Back
            	{3,2,8, 0, 0, 1}, 
            	{4,2,8, 0, 0, 1}, 
            	{8,2,7, 0, 0, 1}, 
            	{12,2,8, 0, 0, 1}, 
            	{13,2,8, 0, 0, 1}, 
            	// Counters
            	{4,1,3, 2, 1, 0}, 
            	{12,1,6, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{5,1,6, 1}, 
        		{5,1,5, 1}, 
        		{5,1,4, 1}, 
        		{12,1,4, 2}, {13,1,4, 2}, {14,1,4, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{14,2,5, flowerPotContents[random.nextInt(flowerPotContents.length)]},
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Blast furnace
        		{2,3,6, 2,4,6}, 
        		{2,1,6, 2,1,6}, 
        		// Floor
        		{2,0,3, 3,0,6}, 
        		{12,0,6, 14,0,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
        	
        	// Brick wall
			Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		blockObject = ModObjects.chooseModBrickWall();
    		if (blockObject!=null)
        	{
    			biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];
        	}
        	for (int[] uvwuvw : new int[][]{
    			{2,5,6, 2,6,6}, 
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickWallBlock, biomeBrickWallMeta, biomeBrickWallBlock, biomeBrickWallMeta, false);	
    			this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{12,2,5, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{14,1,6, 3, -1, 0}, 
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{9,3,1, 3}, 
                	// Inside
        			{2,3,4, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{16,3,1, 1}, 
                	// Inside
        			{13,3,5, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Firewood (DQRM)
        	Block firewoodBlock = Block.getBlockFromName(ModObjects.firewood_DQRM);
        	if (firewoodBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{2,1,5, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, firewoodBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{2,2,6, 1}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
        	
        	
        	// Anvil
        	for (int[] uvw : new int[][]{
        		// u,w,v
        		// Orientation:
        		// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Wear level (0-2)
        		{2,1,3, 1, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world,
        				VillageGeneratorConfigHandler.replaceAnvils ? Blocks.double_stone_slab : Blocks.anvil,
						VillageGeneratorConfigHandler.replaceAnvils ? 0 : StructureVillageVN.chooseAnvilMeta(uvw[3], this.coordBaseMode) + 4*uvw[4],
						uvw[0], uvw[1], uvw[2], structureBB);
            }
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{12,1,2, 2, 1, 1}, {13,1,2, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {13,1,6};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {3,1,5};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
    }
	
	
	// --- Savanna Bank --- //
	// designed by THASSELHOFF

	public static class SavannaBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FFFFFFFFFF  ",
    			" FFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			" FFFFFFFFFFFF ",
    			"  FFFFFFPPFF  ",
    			"       FPPF   ",
    			"        PP    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaBank() {}

		public SavannaBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Logs (Vertical), part 1
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Corner posts
    			{1,1,10, 1,4,10}, {2,1,11, 2,4,11}, {11,1,11, 11,4,11}, {12,1,10, 12,4,10}, 
    			{2,3,10, 2,4,10}, {11,3,10, 11,4,10}, 
    			{1,1,4, 2,4,4}, {2,1,3, 2,4,3}, {11,1,3, 11,4,3}, {11,1,4, 12,4,4}, 
    			// Tables
    			{6,1,4, 6,1,4}, 
    			{11,1,7, 11,1,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
    		}
        	
        	
            // Stained Terracotta, part 1
        	for (int[] uvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{7,2,3}, {10,2,3}, 
        		// Behind the lever
        		{3,2,11}, 
        		})
            {
        		// Yellow
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, (GeneralConfig.useVillageColors ? this.townColor2 : 4), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{7,1,1, 7,2,1}, {10,1,1, 10,2,1}, 
            	// Lane enders
            	{5,1,7, 5,1,7}, {7,1,7, 7,1,7}, 
            	// Chandelier
            	{6,5,6, 7,5,7}, 
            	{5,4,6, 8,4,7}, 
            	{6,4,5, 7,4,5}, {6,4,8, 7,4,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior posts
            	{0,3,10, 3}, {2,3,12, 0}, {11,3,12, 0}, {13,3,10, 1}, 
            	{0,3,4, 3}, {2,3,2, 2},              {13,3,4, 1}, 
            	// Entry
            	{7,2,2, 2}, {10,2,2, 2}, 
            	// Interior
            	{3,3,10, 1}, {10,3,10, 3}, 
            	{2,3,5, 0}, {3,3,4, 1}, {10,3,4, 3}, {11,3,5, 0}, 
            	// Chandelier
            	{6,5,8, -1}, {7,5,8, -1}, 
            	{5,5,7, -1}, {8,5,7, -1}, 
            	{5,5,6, -1}, {8,5,6, -1}, 
            	{6,5,5, -1}, {7,5,5, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{3,2,10, 2, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
    		
    		
    		// Logs (Vertical), part 2
    		for(int[] uvwuvw : new int[][]{
    			// Corner posts
    			{2,1,10, 2,2,10}, {11,1,10, 11,2,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
    		}
        	
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			{2,0,3, 11,0,3}, 
    			{1,0,4, 12,0,8}, 
    			{1,0,9, 2,0,10}, {4,0,9, 12,0,9}, 
    			{11,0,10, 12,0,10}, 
    			{2,0,11, 11,0,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{3,0,9, 3,0,9}, 
        		{3,0,10, 10,0,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
        	
            // Stained Terracotta, part 2
        	for (int[] uvwuvwc : new int[][]{
        		// Front wall
        		{3,4,3, 10,4,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{3,1,3, 7,1,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,1,3, 10,1,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{3,2,3, 3,3,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,3,3, 10,3,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Left wall
        		{1,4,5, 1,4,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{1,2,5, 1,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,2,9, 1,3,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,1,5, 1,1,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Right wall
        		{12,4,5, 12,4,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,2,5, 12,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,2,9, 12,3,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,1,5, 12,1,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Back wall
        		{3,4,11, 10,4,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{3,3,11, 3,3,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,2,11, 7,3,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,2,11, 10,3,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{3,1,11, 10,1,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
        	
        	// Stripped Log (Vertical)
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,1,9, 2,3,9}, {3,3,9, 3,3,9}, {4,1,9, 4,3,9}, 
            	{11,1,9, 11,3,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{5,1,9, 10,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,5,10, 10,5,10}, 
            	{2,5,5, 2,5,9}, {11,5,5, 11,5,9}, 
            	{3,5,4, 10,5,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Awning
            	{7,3,2, 10,3,2}, 
            	// Roof
            	{1,4,11, 1,4,11}, {2,4,12, 11,4,12}, {12,4,11, 12,4,11}, 
            	{0,4,4, 0,4,10}, {13,4,4, 13,4,10}, 
            	{1,4,3, 1,4,3}, {2,4,2, 11,4,2}, {12,4,3, 12,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Awning
            	{7,3,1, 10,3,1}, 
            	// Roof
            	{3,6,5, 10,6,9}, 

            	{2,5,11, 11,5,11}, 
            	{1,5,10, 2,5,10}, {11,5,10, 12,5,10}, 
            	{1,5,5, 1,5,9}, {12,5,5, 12,5,9}, 
            	{1,5,4, 2,5,4}, {11,5,4, 12,5,4}, 
            	{2,5,3, 11,5,3}, 
            	// Above wall
            	{2,4,9, 11,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front wall
        		{4,2,3, 4,3,3, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		{5,2,3, 5,3,3, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{6,2,3, 6,3,3, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		// Left wall
        		{1,2,6, 1,3,6, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		{1,2,7, 1,3,7, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{1,2,8, 1,3,8, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		// Right wall
        		{12,2,6, 12,3,6, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		{12,2,7, 12,3,7, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{12,2,8, 12,3,8, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		// Back wall
        		{4,2,11, 4,3,11, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{5,2,11, 5,3,11, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
        		{6,2,11, 6,3,11, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		
        		{8,2,11, 8,3,11, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{9,2,11, 9,3,11, GeneralConfig.useVillageColors? this.townColor2 : 4}, // Yellow
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
            
            
            // Coarse Dirt
            for(int[] uvw : new int[][]{
            	{2,1,5}, {3,1,5}, 
            	{3,1,4}, 
            	})
            {
    			this.placeBlockAtCurrentPosition(world, Blocks.dirt, 1, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
            for(int[] uvw : new int[][]{
            	{2,2,5}, {3,2,5}, 
            	{3,2,4}, 
            	})
            {
    			this.placeBlockAtCurrentPosition(world, biomeLeavesBlock, biomeLeavesMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Around the planter
            	{2,1,6, 0, 0, 1}, {3,1,6, 0, 0, 1}, 
            	{4,1,5, 1, 0, 1}, 
            	{4,1,4, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0];
        	for(int[] uvwoo : new int[][]{
        		// u,v,w
        		// Orientation:  0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// isOpen (0=no, 1=yes)
        		{5,1,8, 3, 0}, {7,1,8, 1, 0}, 
        		{5,1,10, 3, 0}, {7,1,10, 1, 0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Interior railing
            	{5,3,9, 10,3,9}, 
            	{5,2,9, 5,2,9}, {7,2,9, 10,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
        	
            // Table
            for (int[] uvws : new int[][]{
            	// substitution, if table cannot be placed:
    			// -2 = use nothing
    			// -1 = use plank instead
    			// 0 = left-facing stairs
    			// 1 = right-facing stairs
    			// 2 = stairs facing forward, away from you
    			// 3 = stairs facing back towards you
        		{9,1,7, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvws[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvws[0], uvws[1]+1-i, uvws[2], structureBB);
        		}
            }
        	
            
            // Iron door
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,9, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.iron_door, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
            int randomPotContentIndex = random.nextInt(flowerPotContents.length);
    		for (int[] uvwom : new int[][]{
            	// u, v, w
    			// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			// Pot content meta (in case it reverts to a flower pot)
    			
    			// Behind the counter
    			{6,2,4, 0}, 
    			{11,2,7, 3}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwom[3], this.coordBaseMode, false), uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[randomPotContentIndex], uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{7,3,10, 2}, 
                	// Outside
                	{3,3,2, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{
    				// u, v, w, 
    				// orientation
    				// isHanging
    				// color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				// Entry
    				{6,3,2, 3, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				{11,3,2, 1, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				// Behind the counter
    				{4,3,10, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
    				{5,3,10, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
    				{6,3,10, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
    				{8,3,10, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
    				{9,3,10, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
    			})
    			{
        			int bannerXBB = uvwohc[0];
        			int bannerYBB = uvwohc[1];
        			int bannerZBB = uvwohc[2];
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    boolean isHanging = uvwohc[4]==1;
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwohc[3], this.coordBaseMode, true), 2);
    				
            		// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				bannerNBTTagCompound.setInteger(Reference.KEY_Base, uvwohc[5]);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
			}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{8,1,3, 0, 1, 0}, {9,1,3, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {6,1,10};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Savanna Inn --- //
	// designed by THASSELHOFF and AstroTibs

	public static class SavannaInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"             FFFFF      ",
    			"      FFF   FFFFFFF     ",
    			"     FFFFF  FFFFFFF     ",
    			"    FFFFFFFFFFFFFFF     ",
    			"    FFFFFFPPFFFFFFF     ",
    			"    FFFFFFFPFFFFFFF     ",
    			"     FFFFFFPFFFPFF      ",
    			"     FFFPPPPPPPPFFFFFFF ",
    			" FFFFFFPPFFPFFPFFFFFFFFF",
    			" FFFFFFPFFFFFFPPPPFFFFFF",
    			"FFFFFFFPFFFFFFFPPFFFFFFF",
    			"FFFFFFPPFFFFFFFPFFFFFFFF",
    			"FFFFFFFPFFFFFFFPFFFFFFFF",
    			" FFFFFFPFFFFFFFPFFFFFFF ",
    			"  FFFFFPFFFFFFFPFFF     ",
    			"    FFFPFFFFFFFPFF      ",
    			"      FPFFFFFFFPF       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 7;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaInn() {}

		public SavannaInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Logs (Vertical), part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front posts
            	{8,1,1, 8,3,1}, 
            	{6,1,1, 6,3,1}, 
            	{14,1,1, 14,3,1}, 
            	{16,1,1, 16,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
        	
    		// Stripped logs (Vertical), part 1
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
            	// Office
    			{18,1,8, 18,3,8}, {22,1,8, 22,3,8}, 
    			
    			{18,1,4, 18,3,4}, {22,1,4, 22,3,4}, 
    			// Back-right building
    			{13,1,15, 13,3,15}, {17,1,15, 17,3,15}, 
    			{13,1,11, 13,3,11}, {17,1,11, 17,3,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front-right building
            	{17,3,6, 17,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Stained Terracotta, part 1
        	for(int[] uvwuvwc : new int[][]{
        		// Front-left building
        		{2,3,5, 2,3,5, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		// Front-center building
        		{11,1,2, 11,1,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Back-left building
        		{9,3,12, 9,3,12, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		// Back-right building
        		{17,1,12, 17,1,14, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{4,1,1}, 
        		{6,1,8}, 
        		// In front of building
        		{14,1,10}, {16,1,10}, 
        		// Windows
        		{7,2,14}, 
        		{7,2,10}, 
        		{5,2,12}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front posts
            	{6,3,0, 2}, {8,3,0, 2}, 
            	{14,3,0, 2}, {16,3,0, 2}, 
            	// On fences
            	{4,2,1, -1}, 
            	{6,2,8, -1}, 
            	{14,2,10, -1}, {16,2,10, -1}, 
            	// Front-left building
            	{3,3,5, 1}, 
            	// Front-center building
            	{11,2,2, -1}, 
            	// Front-right building
            	{18,2,9, 0}, {22,2,9, 0}, 
            	{18,2,3, 2}, {22,2,3, 2}, 
            	{18,3,6, 1}, 
            	// Back-left building
            	{8,3,12, 3}, 
            	// Back-right building
            	{14,2,10, -1}, {16,2,10, -1}, 
            	{17,2,13, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical), part 2
            for(int[] uvwuvw : new int[][]{
            	// Back-right building
            	{14,2,15, 14,3,15}, {15,3,15, 15,3,15}, {16,2,15, 16,3,15}, 
            	{13,2,14, 13,3,14}, {17,2,14, 17,3,14}, 
            	{13,3,13, 13,3,13}, {13,3,13, 13,3,13}, 
            	{13,2,12, 13,3,12}, {17,2,12, 17,3,12}, 
            	{14,2,11, 14,3,11}, {15,3,11, 15,3,11}, {16,2,11, 16,3,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
        	
    		// Stripped logs (Vertical), part 2
    		// Try to see if stripped logs exist
    		for (int[] uvwuvw : new int[][]{
            	// Office
    			{17,1,7, 18,3,7}, {17,1,5, 18,3,5}, 
    			// Front-center building
    			{11,0,6, 11,0,7}, 
    			{10,0,3, 12,0,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
            
            // Stained Terracotta, part 2
        	for(int[] uvwuvwc : new int[][]{
        		// Front-left building
        		{1,1,4, 1,2,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,1,3, 4,2,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,1,7, 4,2,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,1,4, 5,2,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,1,6, 5,2,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,3,6, 4,3,6, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{4,3,5, 4,3,5, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{2,3,4, 4,3,4, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		// Front-center building
        		{9,1,3, 9,2,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{9,1,4, 9,1,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{9,1,5, 9,2,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,1,2, 10,2,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,1,2, 12,2,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,1,3, 13,2,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,1,4, 13,1,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,1,5, 13,2,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,1,6, 10,2,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,1,6, 12,2,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Front-right building
        		{19,3,8, 21,3,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{21,2,8, 21,2,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{19,2,8, 19,2,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{19,1,8, 21,1,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{22,3,5, 22,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{22,2,7, 22,2,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{22,2,5, 22,2,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{22,1,5, 22,1,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{19,3,4, 21,3,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{21,2,4, 21,2,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{19,2,4, 19,2,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{19,1,4, 21,1,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Back-left building
        		{5,1,13, 5,3,13, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{5,1,12, 5,1,12, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{5,3,12, 5,3,12, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{5,1,11, 5,3,11, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{6,1,10, 6,3,10, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{7,1,10, 7,1,10, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{7,3,10, 7,3,10, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{8,1,10, 8,3,10, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{6,1,14, 6,3,14, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{7,1,14, 7,1,14, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{7,3,14, 7,3,14, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{8,1,14, 8,3,14, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{9,1,11, 9,3,11, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{9,1,13, 9,3,13, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		// Back-right building
        		{13,1,12, 13,1,14, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{14,1,11, 14,1,11, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{16,1,11, 16,1,11, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
        		{14,1,15, 16,1,15, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front-right building
            	{18,4,6, 18,4,6}, 
            	{19,4,5, 21,4,7}, 
            	// Back-left building
            	{6,4,11, 8,4,13}, 
            	// Back-right building
            	{15,0,11, 15,0,11}, 
            	{14,0,12, 16,0,14}, 
            	// Front-left building
            	{5,0,5, 5,0,5}, 
            	{2,0,4, 4,0,6}, 
            	// Front-center building
            	{11,3,6, 11,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front posts
            	{7,4,1, 7,4,1},
            	{15,4,1, 15,4,1},
            	
            	// Front-center building
            	{10,2,8, 10,2,8}, {12,2,8, 12,2,8}, 
            	{9,2,6, 9,2,7}, {13,2,6, 13,2,7}, 
            	{8,2,3, 8,2,5}, {14,2,3, 14,2,5}, 
            	{9,2,2, 9,2,2}, {13,2,2, 13,2,2}, 
            	{10,2,1, 12,2,1}, 
            	
            	{10,3,3, 12,3,5}, 
            	// Front-right building
            	{18,3,9, 22,3,9}, 
            	{17,3,8, 17,3,8}, 
            	{16,3,5, 16,3,7}, {23,3,4, 23,3,8}, 
            	{17,3,4, 17,3,4}, 
            	{18,3,3, 22,3,3}, 
            	// Back-right building
            	{13,3,16, 17,3,16}, 
            	{12,3,11, 12,3,15}, {18,3,11, 18,3,15}, 
            	{13,3,10, 17,3,10}, 
            	
            	{14,4,12, 16,4,14}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	
            	// Front-center building
            	{10,3,2, 12,3,2},
            	{9,3,3, 9,3,5},
            	{10,3,6, 10,3,7},
            	{11,3,8, 11,3,8},
            	{13,3,3, 13,3,5},
            	{12,3,6, 12,3,7},
            	
            	// Back-Right building 
            	{13,4,15, 17,4,15},
            	{13,4,12, 13,4,14}, {17,4,12, 17,4,14},
            	{13,4,11, 17,4,11},
            	
            	// Front-Right building
            	{18,4,7, 18,4,7}, {18,4,8, 22,4,8}, 
            	{17,4,5, 17,4,7}, {22,4,5, 22,4,7}, 
            	{18,4,5, 18,4,5}, {18,4,4, 22,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Counter
        		{20,1,7, 3+4}, 
        		{20,1,6, 2+4}, 
        		// Front posts
            	{6,4,1, 0}, {8,4,1, 1}, 
            	{14,4,1, 0}, {16,4,1, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front-right building
            	{18,0,6, 18,0,6}, 
            	{19,0,5, 21,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            }
            
            
            // Coarse Dirt
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 1, this.materialType, this.biome, this.disallowModSubs); Block biomeCoarseDirtBlock = (Block)blockObject[0]; int biomeCoarseDirtMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{9,0,12, 9,0,12},  
            	{6,0,11, 8,0,13},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCoarseDirtBlock, biomeCoarseDirtMeta, biomeCoarseDirtBlock, biomeCoarseDirtMeta, false);	
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwm : new int[][]{
        		{20,2,4, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{22,2,6, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
        		{20,2,8, GeneralConfig.useVillageColors? this.townColor4 : 14}, // Red
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Front-right building
            	{20,1,5, 2, 1, 0}, 
            	// Back-right building
            	{12,2,13, 3, 0, 1}, 
            	{15,2,16, 0, 0, 1}, 
            	{18,2,13, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
    		
    		
    		// Hay bales
    		for(int[] uvwuvwo : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			// Front-left building
    			{2,2,8, 4,2,8, 2}, 
    			{2,3,7, 4,3,7, 2}, 
    			{2,3,3, 4,3,3, 2}, 
    			{2,2,2, 4,2,2, 2}, 
    			
    			{1,2,7, 1,2,7, 0}, {5,2,7, 5,2,7, 0}, 
    			{1,2,3, 1,2,3, 0}, {5,2,3, 5,2,3, 0}, 
    			
    			{2,4,4, 4,4,6, 0}, 
    			
    			{0,2,4, 0,2,6, 1}, 
    			{1,3,4, 1,3,6, 1}, 
    			{5,3,4, 5,3,6, 1}, 
    			{6,2,4, 6,2,4, 1}, 
    			{6,2,6, 6,2,6, 1}, 
    			// Back-left building
    			{6,3,15, 8,3,15, 2}, 
    			{6,4,14, 8,4,14, 2}, 
    			{6,4,10, 8,4,10, 2}, 
    			{6,3,9, 8,3,9, 2}, 
    			
    			{5,3,14, 5,3,14, 0}, {9,3,14, 9,3,14, 0}, 
    			{5,3,10, 5,3,10, 0}, {9,3,10, 9,3,10, 0}, 
    			
    			{6,5,4+7, 8,5,13, 0}, 
    			
    			{0+4,3,4+7, 0+4,3,13, 1}, 
    			{5,4,4+7, 5,4,13, 1}, 
    			{9,4,4+7, 9,4,13, 1}, 
    			{10,3,4+7, 10,3,13, 1}, 
    			})
    		{
        		this.fillWithMetadataBlocks(world, structureBB,  uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5],
        				Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						false);
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Office
            	{21,3,5, 21,3,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Front-left building
                	{3,1,5, 0}, 
                	// Front-center building
                	{11,1,4, 3}, 
                	// Back-left building
                	{7,1,12, 0}, 
                	// Back-right building
                	{15,1,13, 3}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	else
        	{
        		// Place beds
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Front-left building
                	{3,1,5, 1, GeneralConfig.useVillageColors ? this.townColor4 : 14}, // Red
                	// Front-center building
                	{11,1,4, 0, GeneralConfig.useVillageColors ? this.townColor3 : 12}, // Brown
                	// Back-left building
                	{7,1,12, 1, GeneralConfig.useVillageColors ? this.townColor5 : 0}, // White
                	// Back-right building
                	{15,1,13, 3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
                // Place other bookshelves
                for (int[] uvw : new int[][]{
                	// Back-right building
                	{16,1,14}, 
                	// Back-left building
                	{6,1,11},
                	// Front-center building
                	{10,1,3},
                	// Front-left building
                	{2,1,6},
            		})
                {
                	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{13,1,6, 1}, 
            	{17,1,4, 3}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{9,1,10, 1, -1, 0},  
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Front posts
                	{5,3,1, 3}, {17,3,1, 1}, 
                	// Office
                	{16,3,8, 0}, 
                	{16,3,4, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front-left building
            	{5,1,5, 1, 1, 1}, 
            	// Front-center building
            	{11,1,7, 2, 1, 0}, 
            	// Front-right building
            	{18,1,6, 3, 1, 1}, 
            	// Back-left building
            	{9,1,12, 1, 1, 1}, 
            	// Back-right building
            	{15,1,11, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {21,1,6};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Savanna Pawn Shop --- //
	// designed by THASSELHOFF

	public static class SavannaPawnShop extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FFFFF  ",
    			" FFFFFFF ",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			" FFFFFFF ",
    			"  FFPFF  ",
    			"   FPF   ",
    			"   FPF   ",
    			"   FPF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaPawnShop() {}

		public SavannaPawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaPawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaPawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,0,5, 3,0,8}, 
            	{4,0,4, 4,0,7}, 
            	{5,0,5, 6,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{5,0,6, 6,0,7}, 
            	// Front awning
            	{3,3,2, 3,3,2}, {5,3,2, 5,3,2}, 
            	// Roof
            	{3,5,6, 5,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{4,0,8, 6,0,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Back wall
        		{5,2,9, 5,3,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{3,2,9, 4,3,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{4,1,9, 4,1,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,1,9, 2,1,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Left wall
        		{1,1,5, 1,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,1,6, 1,1,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,3,6, 1,3,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Right wall
        		{7,2,7, 7,2,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,1,6, 7,1,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,3,6, 7,3,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,1,5, 7,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Front wall
        		{2,1,4, 3,3,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{4,3,4, 4,3,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,1,4, 6,3,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
        	
        	
        	// Terracotta
        	for(int[] uvwuvw : new int[][]{
        		// Back wall
        		{2,2,9, 2,3,9}, 
        		{3,1,9, 3,1,9}, 
        		{5,1,9, 5,2,9}, 
        		{6,1,9, 6,3,9}, 
        		// Left wall
        		{1,1,7, 1,2,7}, 
        		{1,1,8, 1,3,8}, 
        		// Right wall
        		{7,2,8, 7,3,8}, 
        		{7,3,7, 7,3,7}, 
        		// Front wall
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.hardened_clay, 0, Blocks.hardened_clay, 0, false);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{3,3,3, 5,3,3}, 
            	{4,3,2, 4,3,2}, 
            	// Counter
            	{4,1,7, 5,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{2,4,7, 6,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Roof
            	{2,4,9, 6,4,9, 2}, 
            	{1,4,5, 1,4,8, 0}, {7,4,5, 7,4,8, 1}, 
            	{2,4,4, 6,4,4, 3}, 
            	
            	{2,5,8, 6,5,8, 2},
            	{2,5,6, 2,5,7, 0}, {6,5,6, 6,5,7, 1}, 
            	{2,5,5, 6,5,5, 3}, 
            	// Counter
            	{3,1,7, 3,1,7, 1+4}, {6,1,7, 6,1,7, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front posts
            	{3,1,2, 3,2,2}, {5,1,2, 5,2,2}, 
            	// Window
            	{7,2,6, 7,2,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Shutters
            	{0,2,6, 3, 0, 1}, 
            	{8,1,6, 1, 0, 1}, 
            	// Shelves
            	{2,2,5, 0, 1, 0}, 
            	{6,2,5, 0, 1, 0}, 
            	// Counter
            	{2,1,7, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{3,1,6, 2}, {4,1,6, 2}, {5,1,6, 2}, {6,1,6, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
        	
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{2,3,7, 6,3,7}, 
            	{3,2,7, 4,2,7}, {6,2,7, 6,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		// On shelf
        		{2,3,5, 0}, // Nothing
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
			
			
			// Torches
			for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
				{4,4,5, 0}, 
				{4,4,8, 2}, 
				{2,4,6, 1}, 
				{6,4,6, 3}, 
				}) {
				this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
			}
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
    		for (int[] uvwom : new int[][]{
            	// u, v, w
    			// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			// Pot content meta (in case it reverts to a flower pot)
    			
    			// Behind the counter
    			{2,1,5, 1, 0}, // Nothing 
    			{6,1,5, 3, 0}, // Nothing 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwom[3], this.coordBaseMode, false), uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwom[4], uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            }
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{4,3,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{
    				// u, v, w, 
    				// orientation, 
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				// isHanging
    				// color
    				{2,3,3, 3, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				{5,3,1, 2, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				{6,3,2, 1, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				{6,3,3, 1, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    			})
    			{
        			int bannerXBB = uvwohc[0];
        			int bannerYBB = uvwohc[1];
        			int bannerZBB = uvwohc[2];
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    boolean isHanging = uvwohc[4]==1;
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwohc[3], this.coordBaseMode, true), 2);
    				
            		// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				bannerNBTTagCompound.setInteger(Reference.KEY_Base, uvwohc[5]);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
			}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{4,1,4, 2, 1, 1}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn broker
            	int[] entityPos = new int[] {5,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{3,3,9, 2}, 
                	{4,2,9, 2}, 
                	{6,3,9, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
    
    
    // --- Snowy Armory --- //
	// designed by THASSELHOFF
    
    public static class SnowyArmory extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			"         FFF   ",
    			"       FFFFFFF ",
    			"  FFFFFFFFFFFF ",
    			"  FFFFFFFFFFFF ",
    			"  FFFFFFFFFFFF ",
    			"  FFFFFFFFFFFF ",
    			"  FFFFFFFFFFFF ",
    			"    FFFFFFFFFF ",
    			"    FFFFFFFFFF ",
    			"    FFFFFFFFFF ",
    			"    FFF        ",
    			"    FF         ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 8;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 8;
    	
        public SnowyArmory() {}

        public SnowyArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, (byte)1, this.coordBaseMode);
        		
                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{3,0,6, 4,0,8}, 
        		{8,1,7, 12,1,9}, 
        		// Fireplace
        		{10,5,10, 10,8,10}, 
        		{9,4,10, 9,4,10}, {10,4,9, 10,4,11}, {11,4,10, 11,4,10}, 
        		{9,3,9, 9,3,11}, {10,3,10, 10,3,11}, {11,3,9, 11,3,11}, 
        		{9,2,9, 11,2,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
            
        	// Diorite block
        	Block dioriteBlock = Blocks.cobblestone;
        	int dioriteMeta = 0;
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject(); 
    		if (dioriteBlockObject != null)
    		{
    			dioriteBlock=(Block)dioriteBlockObject[0]; dioriteMeta=(Integer)dioriteBlockObject[1];
    		}
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{4,0,0, 5,0,1}, 
        		{4,0,2, 6,0,4}, 
        		{2,0,5, 6,0,5}, 
        		{2,0,6, 2,0,8}, {5,0,6, 6,0,8}, 
        		{2,0,9, 6,0,9}, 
        		{7,1,2, 13,1,4}, 
        		{6,1,5, 13,1,5}, 
        		{7,1,6, 13,1,6}, 
        		{13,1,7, 13,1,9}, 
        		{7,1,10, 13,1,10}, 
        		{9,1,11, 11,1,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Diorite wall
        	Block dioriteWallBlock = Blocks.cobblestone_wall;
        	int dioriteWallMeta = 0;
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject(); 
    		if (dioriteWallObject != null)
    		{
    			dioriteWallBlock=(Block)dioriteWallObject[0]; dioriteWallMeta=(Integer)dioriteWallObject[1];
    		}
        	for(int[] uvwuvw : new int[][]{
        		{13,2,3, 13,2,3}, 
        		{7,2,2, 13,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
        	// Diorite stairs
        	Block dioriteStairsBlock = ModObjects.chooseModDioriteStairsBlock();
        	if (dioriteStairsBlock==null) {dioriteStairsBlock = Blocks.stone_stairs;}
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{7,1,6, 0}, 
        		{6,1,3, 0}, 
        		})
            {
                this.placeBlockAtCurrentPosition(world, dioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(dioriteStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Front face
        		{8,6,3, 12,6,3}, 
        		// Front window
        		{10,7,4, 10,7,4}, 
        		// Left face
        		{1,4,6, 1,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{12,2,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
            
        	// Stripped Log (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{2,3,6, 2,3,8}, 
            	{2,2,5, 2,2,9}, 
            	{2,1,6, 2,1,8}, 
            	// Interior wall
            	{7,5,4, 7,5,10}, 
            	{7,4,5, 7,4,9}, 
            	{7,3,7, 7,3,10}, {7,3,4, 7,3,5}, 
            	{7,1,7, 7,2,9}, {7,2,5, 7,2,5}, 
            	// Right wall
            	{13,5,4, 13,5,10}, 
            	{13,4,5, 13,4,9}, 
            	{13,3,4, 13,3,5}, {13,3,7, 13,3,10}, 
            	{13,2,5, 13,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,3,5, 6,3,5}, 
            	{3,2,5, 6,2,5}, 
            	{2,1,5, 7,1,5}, 
            	
            	{8,5,4, 12,5,4}, 
            	{7,4,4, 13,4,4}, 
            	{8,3,4, 8,3,4}, {10,3,4, 10,3,4}, {12,3,4, 12,3,4}, 
            	{7,2,4, 8,2,4}, {10,2,4, 13,2,4}, 
            	// Back wall
            	{2,3,9, 6,3,9}, 
            	{3,2,9, 6,2,9}, 
            	{2,1,9, 6,1,9}, 
            	
            	{11,5,10, 12,5,10}, {8,5,10, 9,5,10}, 
            	{12,4,10, 13,4,10}, {7,4,10, 8,4,10}, 
            	{12,3,10, 12,3,10}, {8,3,10, 8,3,10}, 
            	{12,2,10, 13,2,10}, {7,2,10, 8,2,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front face
            	{9,8,4, 11,8,4}, 
            	{8,7,4, 9,7,4}, {11,7,4, 12,7,4}, 
            	{8,6,4, 12,6,4}, 
            	// Back face
            	{11,8,10, 11,8,10}, {9,8,10, 9,8,10}, 
            	{11,6,10, 12,7,10}, {8,6,10, 9,7,10}, 
            	// Left wall
            	{2,4,6, 2,5,8}, 
            	// Top of interior wall / roof
            	{6,5,9, 6,5,11}, 
            	{6,5,3, 6,5,5}, 
            	{14,5,3, 14,5,11}, 
            	{6,4,5, 6,4,5}, {6,4,9, 6,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left wing roof
        		{1,4,9, 5,4,9, 2}, 
        		{1,5,8, 1,5,8, 3+4}, {3,5,8, 6,5,8, 3+4}, 
        		{0,6,7, 0,6,7, 0+4}, {1,6,7, 1,6,7, 1}, 
        		{1,5,6, 1,5,6, 2+4}, {3,5,6, 6,5,6, 2+4}, 
        		{1,4,5, 5,4,5, 3}, 
        		// Main roof
        		{6,4,3, 6,4,4, 1+4}, {6,4,10, 6,4,11, 1+4}, 
        		{7,6,3, 7,6,11, 0}, 
        		{8,7,3, 8,7,3, 1+4}, {8,7,5, 8,7,9, 1+4}, {8,7,11, 8,7,11, 1+4}, 
        		{9,8,3, 9,8,3, 1+4}, {9,8,5, 9,8,9, 1+4}, {9,8,11, 9,8,11, 1+4}, 
        		{10,9,2, 10,9,2, 3+4}, {10,9,3, 10,9,3, 2}, {10,9,11, 10,9,11, 3}, {10,9,12, 10,9,12, 2+4}, 
        		{11,8,3, 11,8,3, 0+4}, {11,8,5, 11,8,9, 0+4}, {11,8,11, 11,8,11, 0+4}, 
        		{12,7,3, 12,7,3, 0+4}, {12,7,5, 12,7,9, 0+4}, {12,7,11, 12,7,11, 0+4}, 
        		{13,6,3, 13,6,11, 1}, 
        		{14,4,3, 14,4,11, 0+4}, 
        		// Repair desk
        		{5,1,6, 5,1,6, 2+4}, {5,1,7, 5,1,7, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Above counter
            	{4,3,6, 4,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof lining
            	{10,9,4, 10,9,9}, 
            	{2,6,7, 6,6,7}, 
            	// Horn tips
            	{10,10,12, 10,10,12}, 
            	{10,10,2, 10,10,2}, 
            	// Ceiling beams
            	{9,6,5, 9,6,9}, {11,6,5, 11,6,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Brick Chimney on brick wall - becomes brick wall on brick block
        	Block brickChimneyBlock = Block.getBlockFromName(ModObjects.brickChimney_DQRM);
			Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		blockObject = ModObjects.chooseModBrickWall();
    		if (blockObject!=null)
        	{
    			biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];
        	}
        	for (int[] uvwoh : new int[][]{
        		// u, v, w
            	// Orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chimney height (1 or 2) - make the uvw coordinates equal to the TOP of the chimney
    			{10,10,10, 2}, 
        		})
            {
    			if (brickChimneyBlock!=null)
            	{
    				// Chimney
    				this.placeBlockAtCurrentPosition(world, brickChimneyBlock, StructureVillageVN.getBedOrientationMeta(uvwoh[3], this.coordBaseMode, false), uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
    				// Wood slab underneath
    				int [] uvw = new int[] {uvwoh[0], uvwoh[1]-1, uvwoh[2]};
    				this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
    			else
    			{
    				// Make non-DQ chimney
    				
    				// Brick walls
    				int [] uvw = new int[] {uvwoh[0], uvwoh[1], uvwoh[2]};
					this.placeBlockAtCurrentPosition(world, biomeBrickWallBlock, biomeBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
	    			this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
	    			this.placeBlockAtCurrentPosition(world, Blocks.brick_block, 0, uvw[0], uvw[1]-1, uvw[2], structureBB);
    			}
            }
    		
    		
    		// Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			{9,2,7, 11,2,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stone_slab, 4+8, Blocks.stone_slab, 4+8, false);	
    		}
    		
    		
    		// Brick Slab (lower) - not biome modified
    		for(int[] uvw : new int[][]{
    			{10,5,11}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 4, uvw[0], uvw[1], uvw[2], structureBB);
    		}
    		
    		
    		// Brick Stairs - not biome modified
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Furnace back
    			{9,4,11, 0}, {10,5,11, 2}, {11,4,11, 1}, 
    			// Furnace front
    			{9,4,9, 0}, {10,5,9, 3}, {11,4,9, 1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
        	
        	
        	// Chains
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	blockObject = ModObjects.chooseModChainObject(null);
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	for(int[] uvwuvw : new int[][]{
            	// Repair shop area
        		{4,4,7, 4,5,7}, 
        		// Armory area
        		{9,3,7, 9,5,7}, {11,3,7, 11,5,7}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		// Front walkway
        		{7,3,2}, {13,3,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Interior ceiling
        		{3,5,7}, {6,5,7}, {9,5,6}, {11,5,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Above door
            	{8,5,3, 2, 1, 0}, 
            	{9,5,3, 2, 1, 0}, 
            	{10,5,3, 2, 1, 0}, 
            	{11,5,3, 2, 1, 0}, 
            	{12,5,3, 2, 1, 0}, 
            	// Counter
            	{5,1,8, 0, 1, 0}, 
            	// Left decoration
            	{1,3,6, 3, 1, 0}, 
            	{1,3,7, 3, 1, 0}, 
            	{1,3,8, 3, 1, 0}, 
            	// Shutters
            	{10,7,3, 2, 1, 1}, 
            	{10,3,3, 2, 1, 1}, {12,3,3, 2, 1, 1}, 
            	
            	{14,3,5, 1, 1, 1}, {14,3,7, 1, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{11,3,4}, 
        		// Right windows
        		{13,3,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,2,6, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Firewood (DQRM)
        	Block firewoodBlock = Block.getBlockFromName(ModObjects.firewood_DQRM);
        	if (firewoodBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{8,2,9, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, firewoodBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{3,1,8, 1, -1, 0}, 
            	{3,1,6, 1, -1, 0}, 
            	{12,2,9, 2, 2, 0}, 
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{10,3,9, 2}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{12,5,2, 2}, 
                	// Inside
        			{10,2,6, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{8,5,2, 2}, 
                	// Inside
        			{8,4,6, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
        	if (biomeSnowBlock == Blocks.snow)
        	{
        		for(int[] uvw : new int[][]{
                	{6,2,4}, 
                	{5,1,4}, {6,1,4}, 
                	{6,1,2}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, biomeSnowBlock, biomeSnowMeta, uvw[0], uvw[1], uvw[2], structureBB); 
                }
        	}
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
            	for(int[] uvwm : new int[][]{
	            	// Front steps
	            	{4,1,4, 2}, {5,2,4, 1}, 
	            	{4,1,3, 0},                         {7,2,3, 0}, {10,2,3, 0}, {11,2,3, 1}, {12,2,3, 3}, 
	            	{4,1,2, 0}, {5,1,2, 0}, {6,2,2, 0}, 
	            	{4,1,1, 0},             {6,1,1, 0}, 
	            	{4,1,0, 0}, 
	            	// Left roof
	            	{6,6,11, 0}, 
	            	{6,6,10, 2}, 
	            	{6,6,9, 0}, 
	            	{1,6,8, 0}, {2,6,8, 0}, {3,6,8, 0}, {4,6,8, 1}, {5,6,8, 0}, {6,6,8, 4}, 
	            	{1,6,6, 0}, {2,6,6, 1}, {3,6,6, 0}, {4,6,6, 1}, {5,6,6, 0}, {6,6,6, 2}, 
	            	// Main roof
	            	{8,8,11, 0},                            {12,8,11, 1}, {14,6,11, 1}, 
	            	{8,8,10, 0},                            {12,8,10, 0}, {14,6,10, 1}, 
	            	{8,8,9, 0},                             {12,8,9, 0},  {14,6,9, 0}, 
	            	{8,8,8, 0},  {9,9,8, 0},  {11,9,8, 0},  {12,8,8, 0},  {14,6,8, 1}, 
	            	             {9,9,7, 1},  {11,9,7, 0},  {12,8,7, 0},  {14,6,7, 1}, 
	            	{8,8,6, 1},  {9,9,6, 2},  {11,9,6, 1},  {12,8,6, 1},  {14,6,6, 0}, 
	            	{8,8,5, 0},  {9,9,5, 0},  {11,9,5, 0},  {12,8,5, 0}, 
	            	{8,8,4, 0},  {9,9,4, 0},  {11,9,4, 0},  {12,8,4, 0}, 
	            	{8,8,3, 0},  {9,9,3, 0},  {11,9,3, 0},  {12,8,3, 1}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{9,2,4, 2, 1, 1}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {4,1,7};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {10,2,8};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
    }
	
	
	// --- Snowy Bank --- //
	// designed by THASSELHOFF

	public static class SnowyBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			" FFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			" FFFFFFFFFFFF ",
    			"  FFFFFFFFFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyBank() {}

		public SnowyBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
        	// Diorite block
            Block dioriteBlock = Blocks.cobblestone;
        	int dioriteMeta = 0;
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject(); 
    		if (dioriteBlockObject != null)
    		{
    			dioriteBlock=(Block)dioriteBlockObject[0]; dioriteMeta=(Integer)dioriteBlockObject[1];
    		}
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{5,0,0, 8,0,1}, 
        		{6,0,2, 7,0,2}, 
        		{2,0,3, 11,0,3}, 
        		{2,0,4, 2,0,8}, {11,0,4, 11,0,8}, 
        		{2,0,9, 11,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Diorite wall
        	Block dioriteWallBlock = Blocks.cobblestone_wall;
        	int dioriteWallMeta = 0;
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject(); 
    		if (dioriteWallObject != null)
    		{
    			dioriteWallBlock=(Block)dioriteWallObject[0]; dioriteWallMeta=(Integer)dioriteWallObject[1];
    		}
        	for(int[] uvwuvw : new int[][]{
        		{5,1,0, 5,2,0}, 
        		{8,1,0, 8,2,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,4, 10,0,7}, 
            	{3,0,8, 3,0,8}, {10,0,8, 10,0,8}, 
            	// Left wall
            	{2,6,7, 2,7,7}, 
            	{2,6,5, 2,7,5}, 
            	// Right wall
            	{11,6,7, 11,7,7}, 
            	{11,6,5, 11,7,5}, 
            	// Roof
            	{1,5,9, 12,6,9}, 
            	{1,7,8, 12,7,8}, 
            	{1,8,7, 12,8,7}, 
            	{1,8,5, 12,8,5}, 
            	{1,7,4, 12,7,4}, 
            	{1,5,3, 12,6,3}, 
            	{3,6,4, 10,6,4}, 
            	{3,6,8, 10,6,8}, 
            	// Back wall
            	{3,1,9, 4,4,9}, 
            	{6,1,9, 7,4,9}, 
            	{9,1,9, 10,4,9}, 
            	// Entrance
            	{6,3,3, 7,3,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{4,0,8, 9,0,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Stripped logs (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{2,1,9, 2,4,9}, {5,1,9, 5,4,9}, {8,1,9, 8,4,9}, {11,1,9, 11,4,9}, 
    			{2,6,8, 2,6,8}, {11,6,8, 11,6,8}, 
    			{2,1,7, 2,4,7}, {11,1,7, 11,4,7}, 
    			{2,6,6, 2,8,6}, {11,6,6, 11,8,6}, 
    			{2,1,5, 2,4,5}, {11,1,5, 11,4,5}, 
    			{2,6,4, 2,6,4}, {11,6,4, 11,6,4}, 
    			{2,1,3, 2,4,3}, {5,1,3, 5,4,3}, {8,1,3, 8,4,3}, {11,1,3, 11,4,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}

            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,5,4, 2,5,8}, 
            	{5,5,4, 5,5,8}, 
            	{8,5,4, 8,5,8}, 
            	{11,5,4, 11,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{6,4,3, 7,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front window
        		{3,4,3, 3+4}, {4,4,3, 3+4}, {9,4,3, 3+4}, {10,4,3, 3+4}, 
        		{3,1,3, 3}, {4,1,3, 3}, {9,1,3, 3}, {10,1,3, 3}, 
        		// Left walls
        		{2,1,8, 0}, {2,4,8, 0+4}, 
        		{2,1,6, 0}, {2,4,6, 0+4}, 
        		{2,1,4, 0}, {2,4,4, 0+4}, 
        		// Right walls
        		{11,1,8, 1}, {11,4,8, 1+4}, 
        		{11,1,6, 1}, {11,4,6, 1+4}, 
        		{11,1,4, 1}, {11,4,4, 1+4}, 
        		// Counter
        		{4,1,7, 1+4}, {9,1,7, 0+4}, 
        		// Ceiling
        		{3,5,8, 3+4}, {4,5,8, 3+4}, {6,5,8, 3+4}, {7,5,8, 3+4}, {9,5,8, 3+4}, {10,5,8, 3+4}, 
        		{3,5,4, 2+4}, {4,5,4, 2+4}, {6,5,4, 2+4}, {7,5,4, 2+4}, {9,5,4, 2+4}, {10,5,4, 2+4}, 
        		// Roof horns
        		{0,9,6, 0+4}, {1,9,6, 1}, {12,9,6, 0}, {13,9,6, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{6,3,0, 7,3,2}, 
            	// Counter
            	{5,1,7, 8,1,7}, 
            	// Roof
            	{1,4,2, 12,4,2}, 
            	{1,4,10, 12,4,10}, 
            	{1,8,6, 1,8,6}, {12,8,6, 12,8,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{5,3,0, 5,3,2}, {8,3,0, 8,3,2}, 
            	// Counter
            	{3,4,7, 10,4,7}, 
            	// Roof
            	{1,5,2, 12,5,2}, 
            	{2,9,6, 11,9,6}, 
            	{1,5,10, 12,5,10}, 
            	// Roof horns
            	{0,10,6, 0,10,6}, {13,10,6, 13,10,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Desk
            	{3,1,7, 3, 1, 0}, {10,1,7, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{4,1,6, 2}, {5,1,6, 2}, {6,1,6, 2}, {7,1,6, 2}, {8,1,6, 2}, {9,1,6, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front wall
        		{3,2,3, 4,3,3}, {9,2,3, 10,3,3}, 
        		// Left wall
        		{2,2,8, 2,3,8}, 
        		{2,2,6, 2,3,6}, 
        		{2,2,4, 2,3,4}, 
        		// Right wall
        		{11,2,8, 11,3,8}, 
        		{11,2,6, 11,3,6}, 
        		{11,2,4, 11,3,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Interior railing
            	{3,3,7, 10,3,7}, 
            	{4,2,7, 5,2,7}, {8,2,7, 9,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
//            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{3,1,5, 10}, // To be used as the base of the fake decorative tree
        		{5,1,4, 10}, // To be used as the base of the fake decorative tree
        		{8,1,4, 10}, // To be used as the base of the fake decorative tree
        		{10,1,5, 10}, // To be used as the base of the fake decorative tree
        		{7,2,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, // On counter 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	for (int[] uvwuvw : new int[][]{
        		// Interior trees
        		{3,2,5, 3,3,5, 1}, // Spruce
        		{5,2,4, 5,3,4, 1}, // Spruce
        		{8,2,4, 8,3,4, 1}, // Spruce
        		{10,2,5, 10,3,5, 1}, // Spruce
        		// Exterior
        		{1,1,8, 1,1,8, 1}, // Spruce
        		{1,1,6, 1,1,6, 1}, // Spruce
        		{1,1,4, 1,1,4, 1}, // Spruce
        		{12,1,8, 12,1,8, 1}, // Spruce
        		{12,1,6, 12,1,6, 1}, // Spruce
        		{12,1,4, 12,1,4, 1}, // Spruce
        		{2,1,10, 2,3,10, 1}, // Spruce
        		{5,1,10, 5,3,10, 1}, // Spruce
        		{8,1,10, 8,3,10, 1}, // Spruce
        		{11,1,10, 11,3,10, 1}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvw[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvw[6]%4 + 4; // +4 for sheared
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	// Back wall
            	{6,1,10, 1}, {7,1,10, 1}, 
            	{3,1,10, 0}, {4,1,10, 0}, {9,1,10, 0}, {10,1,10, 0}, 
            	// Left wall
            	{1,1,9, 0}, 
            	{1,1,7, 0}, 
            	{1,1,5, 0}, 
            	{1,1,3, 0}, 
            	// Right wall
            	{12,1,9, 0}, 
            	{12,1,7, 0}, 
            	{12,1,5, 0}, 
            	{12,1,3, 0}, 
            	// Front wall
            	{2,1,2, 1}, {3,1,2, 0}, {4,1,2, 0}, {5,1,2, 1}, {8,1,2, 1}, {9,1,2, 0}, {10,1,2, 0}, {11,1,2, 1}, 
            })
            {
    			if (uwg[3]==0) // Fern
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 2, uwg[0], uwg[1], uwg[2], structureBB);
    			}
    			else // Large Fern
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 3, uwg[0], uwg[1], uwg[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uwg[0], uwg[1]+1, uwg[2], structureBB);
    			}
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Entry
        		{5,2,1}, {8,2,1}, 
        		// Interior
        		{5,4,6}, {8,4,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Coarse Dirt - not biome adjusted
            for(int[] uvwuvw : new int[][]{
            	{2,0,10, 11,0,10}, 
            	{1,0,3, 1,0,9}, {12,0,3, 12,0,9}, 
            	{2,0,2, 5,0,2}, {8,0,2, 11,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.dirt, 1, Blocks.dirt, 1, false);	
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{3,1,4, 0}, 
        		{10,1,4, 0}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{1,3,3, 3}, 
                	{12,3,3, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{6,1,3, 0, 1, 0}, {7,1,3, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
            	for(int[] uvwm : new int[][]{
                	// Front steps
                	             {1,1,11, 0}, {2,1,11, 0}, {3,1,11, 2}, {4,1,11, 0}, {5,1,11, 0}, {6,1,11, 1}, {7,1,11, 0}, {8,1,11, 0}, {9,1,11, 1}, {10,1,11, 0}, {11,1,11, 0}, {12,1,11, 0}, 
                	{0,1,10, 1}, {1,1,10, 0},                                                                                                                                     {12,1,10, 1}, {13,1,10, 0},
                	{0,1,9, 0},                                                                                                                                                                 {13,1,9, 0}, 
                	{0,1,8, 0},  {1,8,8, 1},  {2,8,8, 1},  {3,8,8, 0},  {4,8,8, 1},  {5,8,8, 1},  {6,8,8, 1},  {7,8,8, 0},  {8,8,8, 2},  {9,8,8, 2},  {10,8,8, 1},  {11,8,8, 1},  {12,8,8, 0},  {13,1,8, 2}, 
                	{0,1,7, 0},  {1,9,7, 1},  {2,9,7, 1},  {3,9,7, 0},  {4,9,7, 2},  {5,9,7, 0},  {6,9,7, 2},  {7,9,7, 1},  {8,9,7, 1},  {9,9,7, 1},  {10,9,7, 1},  {11,9,7, 1},  {12,9,7, 0},  {13,1,7, 0}, 
                	{0,1,6, 0},                                                                                                                                                                 {13,1,6, 0}, 
                	{0,1,5, 0},  {1,9,5, 0},  {2,9,5, 0},  {3,9,5, 1},  {4,9,5, 1},  {5,9,5, 0},  {6,9,5, 0},  {7,9,5, 1},  {8,9,5, 0},  {9,9,5, 0},  {10,9,5, 0},  {11,9,5, 0},  {12,9,5, 0},  {13,1,5, 0}, 
                	{0,1,4, 0},  {1,8,4, 0},  {2,8,4, 1},  {3,8,4, 2},  {4,8,4, 1},  {5,8,4, 1},  {6,8,4, 0},  {7,8,4, 1},  {8,8,4, 0},  {9,8,4, 2},  {10,8,4, 0},  {11,8,4, 0},  {12,8,4, 0},  {13,1,4, 0}, 
                	{0,1,3, 0},                                                                                                                                                   {12,1,3, 3},  {13,1,3, 0}, 
                	{0,1,2, 1},  {1,1,2, 0},                                                                                                                                      {12,1,2, 0},  {13,1,2, 1}, 
                	             {1,1,1, 0},  {2,1,1, 0},  {3,1,1, 1},  {4,1,1, 0},  {5,1,1, 0},                            {8,1,1, 0},  {9,1,1, 0},  {10,1,1, 0},  {11,1,1, 0},  {12,1,1, 0},  
                	                          {2,1,0, 0},  {3,1,0, 0},  {4,1,0, 0},                                                      {9,1,0, 0},  {10,1,0, 0},  {11,1,0, 0},
                	// Under roof, on fern bed
                	{1,1,5, 3},  
                	})
                {
                	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
                }
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {6,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Snowy Inn --- //
	// designed by THASSELHOFF and AstroTibs

	public static class SnowyInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                ",
    			"      FFFFFFFFF ",
    			"      FFFFFFFFF ",
    			"      FFFFFFFFF ",
    			"      FFFFFFFFF ",
    			"  FFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFF ",
    			"     FFFFFFFFFF ",
    			"     FFFFFFFFFF ",
    			"      FFFFFFFFF ",
    			"      FFFFFFFFF ",
    			"           FFF  ",
    			"           FFF  ",
    			"           FFF  ",
    			"           FFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 10;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 16;
    	
		public SnowyInn() {}

		public SnowyInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{7,0,5, 13,0,5}, 
            	{8,0,6, 13,0,8}, 
            	{3,0,9, 5,0,11}, {6,0,10, 6,0,10}, {7,0,9, 13,0,11}, 
            	{8,0,12, 8,0,12}, {10,0,12, 12,0,12}, 
            	{7,0,13, 9,0,15}, {11,0,13, 13,0,15}, 
            	// Roofs
            	{6,4,3, 6,5,6}, {6,4,13, 6,5,17}, 
            	{7,6,3, 7,6,17}, 
            	{8,7,3, 8,7,4}, {8,7,16, 8,7,17}, 
            	{9,8,3, 9,8,17}, 
            	{11,8,3, 11,8,17}, 
            	{12,7,3, 12,7,4}, {12,7,16, 12,7,17}, 
            	{13,6,3, 13,6,17}, 
            	{14,4,3, 14,5,17}, 
            	
            	{1,4,12, 6,5,12}, 
            	{1,6,11, 6,6,11}, 
            	{1,6,9, 6,6,9}, 
            	{1,4,8, 6,5,8}, 
            	// Interior walls
            	{10,1,13, 10,6,15}, 
            	{7,1,12, 7,6,12}, {9,1,12, 9,6,12}, {11,1,12, 11,6,12}, {13,1,12, 13,6,12}, 
            	{8,6,12, 8,6,12}, {12,6,12, 12,6,12}, 
            	{8,3,12, 8,3,12}, {12,3,12, 12,3,12}, 
            	{6,1,9, 6,6,9}, {6,1,11, 6,6,11}, 
            	{6,6,10, 6,6,10}, 
            	{6,3,10, 6,3,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{2,6,10, 2,6,10}, 
            	{2,5,9, 2,5,9}, {2,5,11, 2,5,11}, 
            	{2,3,9, 2,4,11}, 
            	{2,2,8, 2,2,9}, {2,2,11, 2,2,12}, 
            	{2,1,9, 2,1,11}, 
            	
            	{6,1,5, 6,3,5}, 
            	{6,2,4, 6,2,4}, 
            	
            	{6,3,12, 6,3,15}, 
            	{6,2,12, 6,2,13}, {6,2,15, 6,2,16}, 
            	{6,1,12, 6,1,15}, 
            	
            	{14,3,5, 14,3,15}, 
            	{14,2,4, 14,2,5}, {14,2,8, 14,2,9}, {14,2,11, 14,2,13}, {14,2,15, 14,2,16}, 
            	{14,1,5, 14,1,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{10,8,16, 10,8,16}, 
            	{9,7,16, 11,7,16}, 
            	{8,6,16, 12,6,16}, 
            	{7,5,16, 7,5,16}, {9,5,16, 11,5,16}, {13,5,16, 13,5,16}, 
            	{7,4,16, 13,4,16}, 
            	{6,3,16, 14,3,16}, 
            	{7,2,16, 7,2,16}, {9,2,16, 11,2,16}, {13,2,16, 13,2,16}, 
            	{6,1,16, 14,1,16}, 
            	
            	{2,3,12, 5,3,12}, 
            	{3,2,12, 5,2,12}, 
            	{2,1,12, 5,1,12}, 
            	
            	{2,3,8, 5,3,8}, 
            	{3,2,8, 5,2,8}, 
            	{2,1,8, 5,1,8}, 
            	
            	{10,8,4, 10,8,4}, 
            	{9,7,4, 11,7,4}, 
            	{8,6,4, 9,6,4}, {11,6,4, 12,6,4}, 
            	{7,4,4, 8,5,4}, {12,4,4, 13,5,4}, 
            	{6,3,4, 14,3,4}, 
            	{7,2,4, 8,2,4}, {11,2,4, 11,2,4}, {13,2,4, 13,2,4}, 
            	{6,1,4, 11,1,4}, {13,1,4, 14,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
        	// Diorite block
        	Block dioriteBlock = Blocks.cobblestone;
        	int dioriteMeta = 0;
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject(); 
    		if (dioriteBlockObject != null)
    		{
    			dioriteBlock=(Block)dioriteBlockObject[0]; dioriteMeta=(Integer)dioriteBlockObject[1];
    		}
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{11,0,0, 13,0,3}, 
        		{6,0,4, 14,0,4}, 
        		{6,0,5, 6,0,6}, 
        		{5,0,6, 5,0,8}, 
        		{6,0,8, 6,0,9}, 
        		{2,0,8, 4,0,8}, 
        		{2,0,9, 2,0,11}, 
        		{2,0,12, 5,0,12}, 
        		{6,0,11, 6,0,16}, 
        		{7,0,16, 13,0,16}, 
        		{7,0,12, 7,0,12}, {9,0,12, 9,0,12}, {13,0,12, 13,0,12}, 
        		{10,0,13, 10,0,13}, 
        		{10,0,15, 10,0,15}, 
        		{14,0,5, 14,0,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Diorite wall
        	Block dioriteWallBlock = Blocks.cobblestone_wall;
        	int dioriteWallMeta = 0;
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject(); 
    		if (dioriteWallObject != null)
    		{
    			dioriteWallBlock=(Block)dioriteWallObject[0]; dioriteWallMeta=(Integer)dioriteWallObject[1];
    		}
        	for(int[] uvwuvw : new int[][]{
        		{11,1,3, 11,1,3}, {13,1,3, 13,1,3}, 
        		{11,1,2, 11,2,2}, {13,1,2, 13,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
        	// Try to establish polished diorite blocks used for the fireplace and chimney
        	Block biomePolishedDioriteBlock; int biomePolishedDioriteMeta;
        	Block biomePolishedDioriteStairsBlock;
        	Block biomePolishedDioriteSlabUpperBlock; int biomePolishedDioriteSlabUpperMeta;
        	Block biomePolishedDioriteSlabLowerBlock; int biomePolishedDioriteSlabLowerMeta;
        	
    		boolean useOnlyStone = false; // This flag will indicate to use stone instead of diorite, should we need to.
        	while (true)
        	{
            	// Polished diorite blocks
            	if (useOnlyStone) {blockObject = new Object[]{Blocks.stonebrick, 0};} // Set to stone brick
            	else
            	{
            		blockObject = ModObjects.chooseModPolishedDioriteObject();
                	if (blockObject==null) // Try regular diorite block
                	{
                		// Trigger flag and reset
                		useOnlyStone=true; 
                		continue;
                	}; 
            	}
            	biomePolishedDioriteBlock = (Block)blockObject[0]; biomePolishedDioriteMeta = (Integer)blockObject[1];
            	
            	// Polished diorite stairs
            	if (useOnlyStone) {biomePolishedDioriteStairsBlock = Blocks.stone_brick_stairs;} // Set to stone brick stairs
            	else
            	{
            		biomePolishedDioriteStairsBlock = ModObjects.chooseModPolishedDioriteStairsBlock(); 
                	if (biomePolishedDioriteStairsBlock==null) // Try regular diorite stairs
                	{
                		// Trigger flag and reset
                		useOnlyStone=true; 
                		continue;
                	}
            	}
            	
            	// Polished diorite slab (upper)
            	if (useOnlyStone) {blockObject = new Object[]{Blocks.stone_slab, 5+8};} // Set to stone brick
            	else
            	{
            		blockObject = ModObjects.chooseModPolishedDioriteSlabBlock(true);
                	if (blockObject==null) // Try regular diorite block
                	{
                		// Trigger flag and reset
                		useOnlyStone=true; 
                		continue;
                	}; 
            	}
            	biomePolishedDioriteSlabUpperBlock = (Block)blockObject[0]; biomePolishedDioriteSlabUpperMeta = (Integer)blockObject[1];
            	
            	// Polished diorite slab (lower)
            	if (useOnlyStone) {blockObject = new Object[]{Blocks.stone_slab, 5};} // Set to stone brick
            	else
            	{
            		blockObject = ModObjects.chooseModPolishedDioriteSlabBlock(false);
                	if (blockObject==null) // Try regular diorite block
                	{
                		// Trigger flag and reset
                		useOnlyStone=true; 
                		continue;
                	}; 
            	}
            	biomePolishedDioriteSlabLowerBlock = (Block)blockObject[0]; biomePolishedDioriteSlabLowerMeta = (Integer)blockObject[1];
            	
            	// If you make it here, all blocks are either diorite-type or stone-type.
            	break;
            }
            // Polished Diorite block
        	for(int[] uvwuvw : new int[][]{
        		{6,3,7, 6,8,7}, 
        		{6,2,6, 6,3,8}, 
        		{6,2,6, 6,3,6}, 
        		{6,1,8, 7,1,8}, 
        		{5,1,6, 5,1,7}, {6,1,6, 7,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePolishedDioriteBlock, biomePolishedDioriteMeta, biomePolishedDioriteBlock, biomePolishedDioriteMeta, false);	
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomePolishedDioriteBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            }
    		// Polished Diorite stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{5,2,7, 0}, {7,2,8, 2}, 
    			{5,2,6, 3}, {7,2,6, 3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomePolishedDioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomePolishedDioriteStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
            // Polished Diorite slab upper
        	for(int[] uvw : new int[][]{
        		{7,2,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePolishedDioriteSlabUpperBlock, biomePolishedDioriteSlabUpperMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsStoneBrickSlabTop = FunctionsVN.addSingleCoordinate(biomePolishedDioriteSlabUpperBlock, Blocks.stonebrick, null, this.coordsStoneBrickSlabTop, uvw);
            }
            // Polished Diorite slab lower
        	for(int[] uvw : new int[][]{
        		{7,3,7}, 
        		{7,1,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePolishedDioriteSlabLowerBlock, biomePolishedDioriteSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomePolishedDioriteSlabLowerBlock, Blocks.stonebrick, null, this.coordsStoneBrickSlabBottom, uvw);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front awning
        		{11,3,1, 11,3,3, 0}, 
        		{13,3,1, 13,3,3, 1}, 
        		// Ceiling
        		{8,7,5, 8,7,15, 1+4}, 
        		{7,6,5, 7,6,11, 1+4}, {7,6,13, 7,6,15, 1+4}, 
        		{12,7,5, 12,7,15, 0+4}, 
        		{13,6,5, 13,6,11, 0+4}, {13,6,13, 13,6,15, 0+4}, 
        		// Roof horns
        		{12,4,0, 12,4,0, 3+4}, 
        		{12,4,1, 12,4,1, 2}, 
        		
        		{10,9,2, 10,9,2, 3+4}, 
        		{10,9,3, 10,9,3, 2}, 
        		
        		{10,9,18, 10,9,18, 2+4}, 
        		{10,9,17, 10,9,17, 3}, 
        		
        		{0,7,10, 0,7,10, 0+4}, 
        		{1,7,10, 1,7,10, 1}, 
        		// Stairwell
        		{8,3,10, 8,3,10, 0+4}, {9,3,10, 9,3,10, 1}, 
        		{9,2,10, 9,2,10, 0+4}, {10,2,10, 10,2,10, 1}, 
        		{10,1,10, 10,1,10, 0+4}, {11,1,10, 11,1,10, 1}, 
        		// Desk
        		{11,1,7, 11,1,7, 1+4}, {13,1,7, 13,1,7, 0+4}, 
        		// Chair
        		{9,1,6, 9,1,6, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,3,7, 5,3,7}, {5,3,3, 5,3,6}, 
            	{15,3,3, 15,3,17}, 
            	{5,3,13, 5,3,17}, {1,3,13, 4,3,13}, 
            	{10,8,3, 10,8,3}, 
            	{10,8,17, 10,8,17}, 
            	{1,6,10, 1,6,10}, 
            	// Awning
            	{12,3,1, 12,3,3}, 
            	// Desk
            	{12,1,7, 12,1,7}, 
            	// Upstairs floor
            	{3,3,9, 5,3,11}, 
            	{10,3,12, 10,3,12}, 
            	{7,3,11, 13,3,11}, 
            	{7,3,10, 7,3,10}, {13,3,10, 13,3,10}, 
            	{7,3,9, 13,3,9}, 
            	{11,3,8, 13,3,8}, 
            	{7,3,13, 9,3,15}, {11,3,13, 13,3,15}, 
            	{8,6,13, 9,6,15}, {11,6,13, 12,6,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Awning
            	{12,4,2, 12,4,3}, 
            	// Roof
            	{2,7,10, 6,7,10}, 
            	{7,7,3, 7,7,17}, 
            	{10,9,4, 10,9,16}, 
            	{13,7,3, 13,7,17}, 
            	{15,4,3, 15,4,17}, 
            	
            	{1,4,7, 5,4,7}, {5,4,3, 5,4,6}, 
            	{5,4,13, 5,4,17}, {1,4,13, 4,4,13}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Chandelier
        		{10,5,7, 10,8,7}, 
        		{10,6,6, 10,6,6}, 
        		{10,6,8, 10,6,8}, 
        		{9,6,7, 9,6,7}, {11,6,7, 11,6,7}, 
        		// Railing
        		{7,4,9, 11,4,9}, 
        		{11,4,8, 13,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		// Rooms
            	{3,4,9}, {9,4,15}, {11,4,15}, 
        		{3,1,11}, {7,1,15}, {13,1,15}, 
        		// Hallway
        		{10,1,12}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Chandelier
        		{10,4,7}, 
        		{10,5,6}, 
        		{10,5,8}, 
        		{9,5,7}, {11,5,7}, 
        		// Way in the back
        		{10,8,15}, 
        		// Entrance
        		{11,2,1}, {13,2,1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{10,2,12}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,1,7}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Firewood (DQRM)
        	Block firewoodBlock = Block.getBlockFromName(ModObjects.firewood_DQRM);
        	if (firewoodBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{7,1,5, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, firewoodBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, 
            	// orientation
            	// isUpper
            	// isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Window shutters
            	{15,2,5, 1, 1, 1}, 
            	{15,2,8, 1, 1, 1}, 
            	{15,2,9, 1, 1, 1}, 
            	{15,2,11, 1, 1, 1}, 
            	{15,2,13, 1, 1, 1}, 
            	{15,2,15, 1, 1, 1}, 
            	
            	{1,2,9, 3, 1, 1}, 
            	{1,2,11, 3, 1, 1}, 
            	
            	{5,2,15, 3, 1, 1}, 
            	{5,2,13, 3, 1, 1}, 
            	
            	{7,2,17, 0, 1, 1}, 
            	{9,2,17, 0, 1, 1}, 
            	{11,2,17, 0, 1, 1}, 
            	{13,2,17, 0, 1, 1}, 
            	{7,5,17, 0, 1, 1}, 
            	{9,5,17, 0, 1, 1}, 
            	{11,5,17, 0, 1, 1}, 
            	{13,5,17, 0, 1, 1}, 
            	// Desk
            	{11,1,8, 0, 1, 0}, 
            	{11,1,9, 0, 0, 1}, {12,1,9, 0, 0, 1}, {13,1,9, 0, 0, 1}, 
            	// Chair
            	{8,1,6, 3, 0, 1}, {10,1,6, 1, 0, 1}, 
            	{9,1,5, 2, 0, 1}, 
            	// Planter
            	{12,3,10, 3, 1, 0}, 
            	{11,4,10, 3, 0, 1}, 
            	{13,4,10, 1, 0, 1}, 
            	{12,4,9, 2, 0, 1}, 
            	{12,4,11, 0, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front wall
        		{10,6,4}, 
        		{9,5,4}, {10,5,4}, {11,5,4}, 
        		{9,4,4}, {10,4,4}, {11,4,4}, 
        		{9,2,4}, {10,2,4}, 
        		// Left wall
        		{6,2,14}, 
        		{2,5,10}, 
        		{2,2,10}, 
        		// Right wall
        		{14,2,6}, 
        		{14,2,7}, 
        		{14,2,10}, 
        		{14,2,14}, 
        		// Back wall
        		{8,5,16}, {12,5,16}, 
        		{8,2,16}, {12,2,16}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{10,1,7, 3}, {11,1,6, 2}, {12,1,6, 2}, {13,1,6, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
//            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{13,2,7, flowerPotContents[random.nextInt(flowerPotContents.length)]},
        		// Tree bases
        		{13,1,5, 10}, // Dead bush as the base of a fake tree
        		{12,4,10, 10}, // Dead bush as the base of a fake tree
        		{10,4,12, 10}, // Dead bush as the base of a fake tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
        	for (int[] uvwuvwm : new int[][]{
        		{13,2,5, 13,4,5}, 
        		{12,5,10, 12,5,10}, 
        		{10,5,12, 10,6,12}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Rooms
            	{3,5,9, 0}, {9,5,15, 3}, {11,5,15, 1}, 
        		{3,2,11, 2}, {7,2,15, 1}, {13,2,15, 3}, 
        		// Desk
        		{11,2,7, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Upstairs
                	{4,4,11, 1}, 
                	{7,4,14, 2}, 
                	{13,4,14, 2}, 
                	// Downstairs
                	{4,1,9, 1}, 
                	{9,1,14, 2}, 
                	{11,1,14, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	else
        	{
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Upstairs
                	{4,4,10, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
                	{8,4,14, 2, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
                	{12,4,14, 2, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
                	// Downstairs
                	{4,1,10, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
                	{8,1,14, 2, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
                	{12,1,14, 2, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
        	}
            
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{12,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Entry
            	{12,1,4, 0, 1, 0}, 
            	// Upstairs
            	{6,4,10, 1, 1, 1}, 
            	{8,4,12, 2, 1, 1}, 
            	{12,4,12, 2, 1, 0}, 
            	// Downstairs
            	{6,1,10, 1, 1, 1}, 
            	{8,1,12, 2, 1, 1}, 
            	{12,1,12, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{6,6,17, 0}, {8,8,17, 0}, {9,9,17, 0}, {11,9,17, 0}, {12,8,17, 0}, {14,6,17, 0}, 
	            	{6,6,16, 0}, {8,8,16, 0}, {9,9,16, 0}, {11,9,16, 0}, {12,8,16, 3}, {14,6,16, 0}, 
	            	{6,6,15, 0}, {8,8,15, 0}, {9,9,15, 0}, {11,9,15, 0}, {12,8,15, 2}, {14,6,15, 0}, 
	            	{6,6,14, 1}, {8,8,14, 0}, {9,9,14, 0}, {11,9,14, 0}, {12,8,14, 1}, {14,6,14, 1}, 
	            	{6,6,13, 4}, {8,8,13, 1}, {9,9,13, 0}, {11,9,13, 0}, {12,8,13, 0}, {14,6,13, 1}, 
	            	             {8,8,12, 2}, {9,9,12, 0}, {11,9,12, 0}, {12,8,12, 4}, {14,6,12, 1}, 
	            	             {8,8,11, 3}, {9,9,11, 0}, {11,9,11, 0}, {12,8,11, 0}, {14,6,11, 0}, 
	            	             {8,8,10, 4}, {9,9,10, 0}, {11,9,10, 1}, {12,8,10, 0}, {14,6,10, 0}, 
	            	             {8,8,9, 3},  {9,9,9, 1},  {11,9,9, 0},  {12,8,9, 1},  {14,6,9, 0},  
	            	             {8,8,8, 2},  {9,9,8, 0},  {11,9,8, 1},  {12,8,8, 2},  {14,6,8, 2},  
	            	             {8,8,7, 1},  {9,9,7, 1},  {11,9,7, 0},  {12,8,7, 0},  {14,6,7, 0},  
	            	{6,6,6, 2},  {8,8,6, 0},  {9,9,6, 0},  {11,9,6, 2},  {12,8,6, 2},  {14,6,6, 0},  
	            	{6,6,5, 1},  {8,8,5, 0},  {9,9,5, 0},  {11,9,5, 0},  {12,8,5, 0},  {14,6,5, 0},  
	            	{6,6,4, 0},  {8,8,4, 0},  {9,9,4, 0},  {11,9,4, 0},  {12,8,4, 0},  {14,6,4, 1},  
	            	{6,6,3, 1},  {8,8,3, 0},  {9,9,3, 0},  {11,9,3, 0},  {12,8,3, 1},  {14,6,3, 0},  
	            	
	            	{1,6,12, 0}, {2,6,12, 0}, {3,6,12, 1}, {4,6,12, 0}, {5,6,12, 1}, {6,6,12, 4},  
	            	{1,7,11, 0}, {2,7,11, 0}, {3,7,11, 0}, {4,7,11, 0}, {5,7,11, 1}, {6,7,11, 4},  
	            	{1,7,9, 0},  {2,7,9, 0},  {3,7,9, 1},  {4,7,9, 0},  {5,7,9, 0},  {6,7,9, 2},  
	            	{1,6,8, 0},  {2,6,8, 0},  {3,6,8, 0},  {4,6,8, 1},  {5,6,8, 2},  {6,6,8, 4},  
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {12,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Snowy Pawn Shop --- //
	// designed by Unspoken107

	public static class SnowyPawnShop extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"FFFFFFFF",
    			"F FFFF F",
    			"   PP   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyPawnShop() {}

		public SnowyPawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyPawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyPawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			// Front wall
    			{3,5,2, 4,5,2}, 
    			{2,4,2, 5,4,2}, 
    			{1,2,2, 2,3,2}, {5,2,2, 6,3,2}, 
    			{1,1,2, 6,1,2}, 
    			// Back wall
    			{3,5,8, 4,5,8}, 
    			{2,4,8, 5,4,8}, 
    			{1,3,8, 2,3,8}, {5,3,8, 6,3,8}, 
    			{1,1,8, 6,2,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{1,1,3, 6,1,6}, 
            	{1,1,7, 2,1,7}, {5,1,7, 6,1,7}, 
            	{1,1,8, 6,1,8}, 
            	// Roof
            	{2,4,1, 2,4,1}, {5,4,1, 5,4,1}, 
            	{1,3,1, 1,3,1}, {6,3,1, 6,3,1}, 
            	{0,1,1, 0,2,9}, {7,1,1, 7,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{1,2,7, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{2,1,7, 5,1,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{2,5,1, 2,5,9, 0}, {5,5,1, 5,5,9, 1}, 
        		{1,4,1, 1,4,9, 0}, {6,4,1, 6,4,9, 1}, 
        		{0,3,1, 0,3,9, 0}, {7,3,1, 7,3,9, 1}, 
        		{3,5,1, 3,5,1, 1+4}, {4,5,1, 4,5,1, 0+4}, 
        		{2,3,1, 2,3,1, 1+4}, {5,3,1, 5,3,1, 0+4}, 
        		// Desk
        		{1,2,3, 2,2,3, 2+4}, 
        		{5,2,3, 6,2,3, 2+4}, {6,2,4, 6,2,4, 0+4}, 
        		// Counter
        		{2,2,6, 2,2,6, 1+4}, {6,2,6, 6,2,6, 0+4}, 
        		// Front stairs
        		{3,1,1, 4,1,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwo : new int[][]{
        		// Front
        		{2,4,0}, {5,4,0}, 
        		// Back
        		{3,5,9}, {4,5,9}, 
        		})
            {
    			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
        		// Basement shelves
        		{3,2,6, 5,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Roof
            	{3,6,1, 4,6,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, 
            	// orientation
            	// isUpper
            	// isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{2,2,5, 2, 1, 1}, {3,2,5, 2, 1, 1}, {4,2,5, 2, 1, 1}, {5,2,5, 2, 1, 1}, {6,2,5, 2, 1, 1}, 
            	// Back shutters
            	{2,3,9, 0, 1, 1}, {5,3,9, 0, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0];
        	for(int[] uvwoo : new int[][]{
        		// u,v,w
        		// Orientation:  0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// isOpen (0=no, 1=yes)
        		// Front wall
        		{1,2,1, 3, 1}, {6,2,1, 1, 1}, 
        		{1,1,1, 3, 1}, {6,1,1, 1, 1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
            
            
            // Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Back wall
        		{3,3,8, 4,3,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Front wall
        		{2,3,0}, {5,3,0}, 
        		// Back wall
        		{1,3,9}, {6,3,9}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,3,3}, {6,3,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Interior railing
            	{2,4,6, 5,4,6}, 
            	{2,3,6, 3,3,6}, {5,3,6, 6,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{1,2,6, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Coarse Dirt
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 1, this.materialType, this.biome, this.disallowModSubs); Block biomeCoarseDirtBlock = (Block)blockObject[0]; int biomeCoarseDirtMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,0,1, 2,0,1}, {5,0,1, 5,0,1}, 
            	// Back
            	{1,0,9, 6,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCoarseDirtBlock, biomeCoarseDirtMeta, biomeCoarseDirtBlock, biomeCoarseDirtMeta, false);	
            }
    		
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
        	for (int[] uvwuvwm : new int[][]{
        		// Front
            	{2,1,1, 2,2,1}, {5,1,1, 5,2,1}, 
            	// Back
            	{1,1,9, 6,1,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
    		for (int[] uvwom : new int[][]{
            	// u, v, w
    			// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			// Pot content meta (in case it reverts to a flower pot)
    			
    			// Behind the counter
    			{6,2,7, 3, 0}, // Nothing 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwom[3], this.coordBaseMode, false), uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwom[4], uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            }
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{1,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{3,2,2, 2, 1, 1}, {4,2,2, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn broker
            	int[] entityPos = new int[] {4,2,7};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{2,3,8, 2}, 
                	{3,4,8, 2}, 
                	{5,4,8, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
    
    
    // --- Jungle Armory --- //
	// designed by THASSELHOFF
    
    public static class JungleArmory extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public JungleArmory() {}

        public JungleArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static JungleArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new JungleArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, (byte)1, this.coordBaseMode);
        		
                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{3,0,6, 4,0,6}, {8,0,6, 9,0,6}, 
        		{2,0,7, 5,0,10}, {7,0,7, 10,0,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{0,0,0, 12,0,5}, 
    			{0,0,6, 2,0,6}, {5,0,6, 7,0,6}, {10,0,6, 12,0,6}, 
    			{0,0,7, 1,0,10}, {6,0,7, 6,0,10}, {11,0,7, 12,0,10}, 
    			{0,0,11, 12,0,12}, 
    			// Right wall
    			{11,1,3, 11,1,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Front wall
    			{1,1,1, 3,1,1}, {5,1,1, 7,1,1}, {9,1,1, 11,1,1}, 
    			// Left wall
    			{1,1,2, 1,1,10}, 
    			// Right wall
    			{11,1,1, 11,1,2}, 
    			{11,1,6, 11,1,10}, 
    			// Back wall
    			{1,1,11, 11,1,11}, 
    			// Dividing wall
    			{6,3,2, 6,3,10}, 
    			{6,2,2, 6,2,4}, {6,2,8, 6,2,10}, 
    			{6,1,2, 6,1,10}, 
    			// Roof
    			{6,8,6, 6,8,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front wall exterior
        		{4,8,4, 8,8,4, 3}, 
        		{3,6,3, 4,6,3, 3}, {7,6,3, 9,6,3, 3}, 
        		{2,4,2, 7,4,2, 3}, {9,4,2, 10,4,2, 3}, 
        		{4,3,1, 4,3,1, 3+4}, {8,3,1, 8,3,1, 3+4}, 
        		{3,2,1, 3,2,1, 3}, {5,2,1, 7,2,1, 3}, {9,2,1, 10,2,1, 3}, 
        		// Left wall exterior
        		{4,8,5, 4,8,5, 0}, {4,8,7, 4,8,7, 0}, 
        		{3,6,4, 3,6,8, 0}, 
        		{2,4,3, 2,4,7, 0}, 
        		{1,2,2, 1,2,10, 0}, 
        		// Right wall exterior
        		{9,8,6, 9,8,7, 1}, 
        		{9,6,4, 9,6,8, 1}, 
        		{10,4,3, 10,4,6, 1}, {10,4,9, 10,4,9, 1}, 
        		{11,2,3, 11,2,10, 1}, 
        		// Back wall exterior
        		{4,8,8, 8,8,8, 2}, 
        		{3,6,9, 9,6,9, 2}, 
        		{2,4,10, 2,4,10, 2}, {5,4,10, 5,4,10, 2}, {7,4,10, 10,4,10, 2}, 
        		{1,2,11, 8,2,11, 2}, {10,2,11, 11,2,11, 2}, 
        		// Front wall interior
        		{4,7,4, 8,7,4, 2+4}, 
        		{3,5,3, 4,5,3, 2+4}, {8,5,3, 9,5,3, 2+4}, 
        		{4,3,2, 5,3,2, 2+4}, {7,3,2, 10,3,2, 2+4}, 
        		// Left wall interior
        		{4,7,5, 4,7,5, 1+4}, {4,7,7, 4,7,7, 1+4}, 
        		{3,5,4, 3,5,4, 1+4}, {3,5,6, 3,5,6, 1+4}, {3,5,8, 3,5,8, 1+4}, 
        		{2,3,3, 2,3,8, 1+4}, 
        		// Right wall interior
        		{8,7,5, 8,7,5, 0+4}, {8,7,7, 8,7,7, 0+4}, 
        		{9,5,4, 9,5,4, 0+4}, {9,5,6, 9,5,6, 0+4}, {9,5,8, 9,5,8, 0+4}, 
        		{10,3,3, 10,3,9, 0+4}, 
        		// Back wall interior
        		{5,7,8, 7,7,8, 3+4}, 
        		{3,5,9, 4,5,9, 3+4}, {6,5,9, 6,5,9, 3+4}, {8,5,9, 9,5,9, 3+4}, 
        		{4,3,10, 5,3,10, 3+4}, {7,3,10, 10,3,10, 3+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsStoneBrickStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickStairsBlock, Blocks.stone_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front wall exterior
        		{5,6,3, 6,6,3, 3}, 
        		{8,4,2, 8,4,2, 3}, 
        		{1,2,1, 2,2,1, 3}, {11,2,1, 11,2,1, 3}, 
        		// Left wall exterior
        		{4,8,6, 4,8,6, 0}, 
        		{2,4,8, 2,4,9, 0}, 
        		// Right wall exterior
        		{9,8,5, 9,7,5, 1}, 
        		{10,4,7, 10,4,8, 1}, 
        		{11,2,2, 11,2,2, 1}, 
        		// Back wall exterior
        		{3,4,10, 4,4,10, 2}, {6,4,10, 6,4,10, 2}, 
        		{9,2,11, 9,2,11, 2}, 
        		// Front wall interior
        		{6,5,3, 6,5,3, 2+4}, 
        		{2,3,2, 3,3,2, 2+4}, 
        		// Left wall interior
        		{4,7,6, 4,7,6, 1+4}, 
        		{2,3,9, 2,3,9, 1+4}, 
        		// Right wall interior
        		{8,7,6, 8,7,6, 0+4}, 
        		// Back wall interior
        		{2,3,10, 3,3,10, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
    		
    		
    		// Stone Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 5+8, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickSlabUpperBlock = (Block)blockObject[0]; int biomeStoneBrickSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Back wall interior
    			{4,6,8, 8,6,8}, 
    			{3,4,9, 9,4,9}, 
    			{3,3,9, 5,3,9}, {7,3,9, 9,3,9}, 
    			// Left wall interior
    			{4,6,5, 4,6,7}, 
    			{3,4,4, 3,4,8}, 
    			// Right wall interior
    			{8,6,5, 8,6,7}, 
    			{9,4,4, 9,4,8}, 
    			// Front wall interior
    			{4,6,4, 8,6,4}, 
    			{3,4,3, 9,4,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickSlabUpperBlock, biomeStoneBrickSlabUpperMeta, biomeStoneBrickSlabUpperBlock, biomeStoneBrickSlabUpperMeta, false);
    			this.coordsStoneBrickSlabTop = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickSlabUpperBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabTop, uvwuvw);
    		}
    		
    		
    		// Stone Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 5, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickSlabLowerBlock = (Block)blockObject[0]; int biomeStoneBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Back wall exterior
    			{4,9,8, 8,9,8}, 
    			{3,7,9, 9,7,9}, 
    			{2,5,10, 2,5,10}, {4,5,10, 6,5,10}, {8,5,10, 10,5,10}, 
    			{1,3,11, 9,3,11}, 
    			{10,1,12, 12,1,12}, 
    			// Left wall exterior
    			{4,9,6, 4,9,7}, 
    			{3,7,4, 3,7,5}, {3,7,8, 3,7,8}, 
    			{2,5,3, 2,5,5}, {2,5,8, 2,5,9}, 
    			{1,3,2, 1,3,8}, 
    			{0,1,1, 0,1,11}, 
    			// Right wall exterior
    			{8,9,5, 8,9,7}, 
    			{9,7,5, 9,7,8}, 
    			{10,5,3, 10,5,9}, 
    			{11,3,2, 11,3,10}, 
    			{12,1,1, 12,1,3}, {12,1,5, 12,1,11}, 
    			// Front wall exterior
    			{6,9,4, 8,9,4}, 
    			{3,7,3, 6,7,3}, {8,7,3, 9,7,3}, 
    			{2,5,2, 5,5,2}, {8,5,2, 10,5,2}, 
    			{5,3,1, 7,3,1}, {9,3,1, 9,3,1}, 
    			{0,1,0, 2,1,0}, {10,1,0, 12,1,0}, 
    			// Top center
    			{6,9,6, 6,9,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickSlabLowerBlock, biomeStoneBrickSlabLowerMeta, biomeStoneBrickSlabLowerBlock, biomeStoneBrickSlabLowerMeta, false);	
    			this.coordsStoneBrickSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Back wall exterior
    			{3,5,10, 3,5,10}, {7,5,10, 7,5,10}, 
    			{10,3,11, 11,3,11}, 
    			{9,1,12, 9,1,12}, 
    			// Left wall exterior
    			{4,9,5, 4,9,5}, 
    			{3,7,6, 3,7,7}, 
    			{2,5,6, 2,5,7}, 
    			{1,3,9, 1,3,10}, 
    			// Right wall exterior
    			{9,7,4, 9,7,4}, 
    			{12,1,4, 12,1,4}, 
    			// Front wall exterior
    			{4,9,4, 5,9,4}, 
    			{7,7,3, 7,7,3}, 
    			{6,5,2, 7,5,2}, 
    			{1,3,1, 3,3,1}, {10,3,1, 11,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
    		}
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Chandelier
        		{6,7,6}, 
        		// Entrance
        		{3,1,0}, {5,1,0}, {7,1,0}, {9,1,0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneBrickWallBlock,  biomeStoneBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	if (isStoneBrickWall)
            	{
            		this.coordsStoneBrickWall = FunctionsVN.addSingleCoordinate(biomeStoneBrickWallBlock, (Block)ModObjects.chooseModStoneBrickWallBlock()[0], null, this.coordsStoneBrickWall, uvw);
            	}
            	else
            	{
            		this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeStoneBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            	}
            }
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Left desk
    			{2,1,8, 1+4}, {5,1,8, 0+4}, 
    			// Right desk
    			{7,1,8, 1+4}, {10,1,8, 0+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4+8, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{3,1,8, 4,1,8}, {8,1,8, 9,1,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
        	
            
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Chandelier
        		{6,6,6}, 
        		{6,5,6}, 
        		{5,5,6}, {7,5,6}, 
        		{6,5,5}, {6,5,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwm : new int[][]{
        		// White
        		{5,8,7}, {6,8,7}, {7,8,7}, 
        		{5,8,6},          {7,8,6}, 
        		{5,8,5}, {6,8,5}, {7,8,5}, 
        		
        		// Walls
        		{5,5,9}, {7,5,9}, 
        		{3,5,7}, {9,5,7}, 
        		{3,5,5}, {9,5,5}, 
        		{5,5,3}, {7,5,3}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass, GeneralConfig.useVillageColors ? this.townColor : 0, uvwm[0], uvwm[1], uvwm[2], structureBB);	
            }
        	
        	
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{6,2,5, 6,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{3,2,0, -1}, {5,2,0, -1}, {7,2,0, -1}, {9,2,0, -1}, 
            	// Interior wall
            	{5,2,8, 3}, {7,2,8, 1}, 
            	{5,2,4, 3}, {7,2,4, 1}, 
            	// Chandelier
        		{5,6,6, -1}, {7,6,6, -1}, 
        		{6,6,5, -1}, {6,6,7, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Box (DQRM) that reverts to a plank
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock==null) {boxBlock = biomePlankBlock; boxMeta = biomePlankMeta;}
    		for (int[] uvw : new int[][]{
    			{2,2,4}, 
    			{2,1,4}, {2,1,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,8, 0}, {10,2,8, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{7,1,10, 2}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
        	
        	
        	// Anvil
        	for (int[] uvw : new int[][]{
        		// u,w,v
        		// Orientation:
        		// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Wear level (0-2)
        		{10,1,10, 2, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world,
        				VillageGeneratorConfigHandler.replaceAnvils ? Blocks.double_stone_slab : Blocks.anvil,
						VillageGeneratorConfigHandler.replaceAnvils ? 0 : StructureVillageVN.chooseAnvilMeta(uvw[3], this.coordBaseMode) + 4*uvw[4],
						uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,10, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Firewood (DQRM)
        	Block firewoodBlock = Block.getBlockFromName(ModObjects.firewood_DQRM);
        	if (firewoodBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{8,1,10, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, firewoodBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Left counter
    			{5,1,10, 2, -1, 1}, 
    			// Right area
    			{10,1,2, 0, 0, 0}, 
    			{7,1,3, 1, 1, 0}, 
    			{10,1,5, 3, 3, 0}, 
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{8,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{4,3,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{4,1,1, 0, 1, 1}, {8,1,1, 0, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {8,1,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {4,1,9};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
    }
	
	
	// --- Jungle Bank --- //
	// designed by THASSELHOFF and WhatsUpMoe2

	public static class JungleBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"      FF     FF",
    			"  FFF FFFFFFFFF",
    			"PPFFFFFFFFFFFF ",
    			"PPFFFFFFFFFFFF ",
    			"PPFFFFFFFFFFFF ",
    			"PPFFFFFFFFFFFF ",
    			"PPFFFFFFFFFFFF ",
    			"PPFFF FFFFFFFFF",
    			"PP    FF     FF",
    			"PP             ",
    			"PP             ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 12;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleBank() {}

		public JungleBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{12,1,3, 12,1,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Foundation
    			                {6,0,10, 7,0,10}, {13,0,10, 14,0,10}, 
    			{2,0,9, 4,0,9}, {6,0,9, 14,0,9}, 
    			{2,0,4, 13,0,8}, 
    			{2,0,3, 4,0,3}, {6,0,3, 14,0,3}, 
    			                {6,0,2, 7,0,2},   {13,0,2, 14,0,2}, 
    			// Entry
    			{2,5,3, 2,5,3}, {2,5,9, 2,5,9}, 
    			{2,1,3, 2,1,3}, {2,1,9, 2,1,9}, 
    			{4,1,4, 4,4,4}, 
    			{5,1,5, 5,4,5}, 
    			{5,1,7, 5,4,7}, 
    			{4,1,8, 4,4,8}, 
    			// Back face
    			{5,2,8, 5,2,8}, 
    			{5,1,8, 6,1,8}, 
    			{6,2,8, 7,2,8}, 
    			{7,2,9, 9,2,9}, {11,2,9, 13,2,9}, 
    			{7,1,9, 7,1,9}, {9,1,9, 9,1,9}, {11,1,9, 11,1,9}, {13,1,9, 13,1,9}, 
    			{6,5,9, 6,5,10}, {14,5,10, 14,5,10}, 
    			{6,1,10, 6,1,10}, {14,1,10, 14,1,10}, 
    			// Front face
    			{5,2,4, 5,2,4}, 
    			{5,1,4, 6,1,4}, 
    			{6,2,4, 7,2,4}, 
    			{7,2,3, 9,2,3}, {11,2,3, 13,2,3}, 
    			{7,1,3, 7,1,3}, {9,1,3, 9,1,3}, {11,1,3, 11,1,3}, {13,1,3, 13,1,3}, 
    			{6,5,2, 6,5,3}, {14,5,2, 14,5,2}, 
    			{6,1,2, 6,1,2}, {14,1,2, 14,1,2}, 
    			// Right wall
    			{13,2,3, 13,2,5}, {13,2,7, 13,2,9}, 
    			{13,1,9, 13,1,9}, 
    			{13,1,7, 13,1,7}, 
    			{13,1,5, 13,1,5}, 
    			{13,1,3, 13,1,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
            
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back facing (toward street)
    			{3,5,3, 3+4}, {5,5,3, 3+4}, {7,5,2, 3+4}, {10,5,2, 3+4}, 
    			{10,2,3, 3+4}, {13,5,2, 3+4}, 
    			{8,1,3, 3}, {10,1,3, 3}, {12,1,3, 3}, 
    			{3,1,3, 3}, {7,1,2, 3}, {13,1,2, 3}, 
    			// Left facing
    			{5,4,6, 0+4}, 
    			{2,5,4, 0+4}, {2,5,6, 0+4}, {2,5,8, 0+4}, 
    			{2,1,4, 0}, {2,1,5, 0}, {2,1,6, 0}, {2,1,7, 0}, {2,1,8, 0}, 
    			{6,1,3, 0}, {6,1,9, 0}, 
    			// Right facing
    			{4,1,3, 1}, {4,1,9, 1}, 
    			{13,2,6, 1+4}, {14,5,3, 1+4}, {14,5,6, 1+4}, {14,5,9, 1+4}, 
    			{14,1,3, 1}, {13,1,4, 1}, {13,1,6, 1}, {13,1,8, 1}, {14,1,9, 1}, 
    			// Front facing
    			{3,5,9, 2+4}, {5,5,9, 2+4}, {7,5,10, 2+4}, {10,5,10, 2+4}, 
    			{10,2,9, 2+4}, {13,5,10, 2+4}, 
    			{8,1,9, 2}, {10,1,9, 2}, {12,1,9, 2}, 
    			{3,1,9, 2}, {7,1,10, 2}, {13,1,10, 2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{3,6,4, 6,6,8}, 
            	{7,6,3, 8,6,9}, 
            	{9,6,3, 11,6,4}, {9,6,8, 11,6,9}, 
            	{12,6,3, 13,6,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1]; 
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{10,6,6, 10,7,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{7,2,7}, 
            	{7,2,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
        	
        	
            // Terracotta
        	for (int[] uvwuvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front face
        		{7,4,8}, {5,4,8}, {8,4,9}, {10,4,9}, {12,4,9}, 
        		{6,3,8}, {7,3,9}, {9,3,9}, {11,3,9}, {13,3,9}, 
        		// Back face
        		{7,4,4}, {5,4,4}, {8,4,3}, {10,4,3}, {12,4,3}, 
        		{6,3,4}, {7,3,3}, {9,3,3}, {11,3,3}, {13,3,3}, 
        		// Right face
        		{13,4,4}, {13,4,6}, {13,4,8}, 
        		{13,3,5}, {13,3,7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.hardened_clay, 0, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);	
            }
        	
        	
            // Stained Terracotta
        	for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entry steps
        		{3,1,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,1,7, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{5,1,6, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{3,1,6, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,1,5, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{3,1,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{3,1,7, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{4,1,6, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{3,1,5, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		
        		// Ceiling
        		{3,5,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,5,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{5,5,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{6,5,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{7,5,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		
        		{7,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{8,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{9,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{10,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{11,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{12,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,3, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,4, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,5, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,6, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		
        		{3,5,5, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,5,5, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{3,5,6, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,5,6, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		//
        		{3,5,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,5,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{5,5,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{6,5,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{7,5,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		
        		{7,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{8,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{9,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{10,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{11,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{12,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,9, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,8, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{13,5,7, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		
        		{3,5,7, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{4,5,7, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		
        		// Front face
        		{5,3,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{6,4,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{7,3,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{7,4,3, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{9,4,3, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{11,4,3, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{13,4,3, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		// Back face
        		{5,3,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{6,4,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{7,3,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{7,4,9, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{9,4,9, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{11,4,9, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{13,4,9, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		// Right face
        		{13,4,5, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{13,3,6, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{13,4,7, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		
        		// Floor
        		{8,1,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{9,1,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{10,1,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{11,1,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{12,1,4, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		
        		{6,1,5, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{7,1,5, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{8,1,5, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{9,1,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{10,1,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,1,5, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		{6,1,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,1,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,1,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,1,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{10,1,6, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
        		{11,1,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		{6,1,7, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{7,1,7, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{8,1,7, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{9,1,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{10,1,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,1,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		{8,1,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{9,1,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{10,1,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{11,1,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		{12,1,8, GeneralConfig.useVillageColors ? this.townColor3 : 1}, // Orange
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
    		
    		
    		// Cobblestone Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3+8, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabUpperBlock = (Block)blockObject[0]; int biomeCobblestoneSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof trim 
    			{2,5,7, 2,5,7}, 
    			{4,5,9, 4,5,9}, 
    			{8,5,10, 9,5,10}, 
    			{11,5,10, 12,5,10}, 
    			{14,5,7, 14,5,8}, 
    			{2,5,5, 2,5,5}, 
    			{4,5,3, 4,5,3}, 
    			{8,5,2, 9,5,2}, 
    			{11,5,2, 12,5,2}, 
    			{14,5,4, 14,5,5}, 
    			// Interior ceiling
    			{6,5,5, 7,5,7}, 
    			{8,5,4, 8,5,8}, {12,5,4, 12,5,8}, 
    			{9,5,4, 11,5,4}, {9,5,8, 11,5,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, false);	
    			this.coordsCobblestoneSlabTop = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvwuvw);
    		}
        	
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Above entry
    			{5,5,5, 5,5,7}, 
    			// Pillars
    			{6,2,10, 6,4,10}, {14,2,10, 14,4,10}, 
    			{6,2,2, 6,4,2}, {14,2,2, 14,4,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Entry columns
        		{2,2,9, 2,4,9}, 
        		{2,2,3, 2,4,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
    		
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			                                    {6,6,10, 0}, {7,6,10, 2}, {9,6,10, 2}, {10,6,10, 2}, {11,6,10, 2},              {13,6,10, 2}, {14,6,10, 1}, 
    			{2,6,9, 0}, {3,6,9, 2}, {5,6,9, 2}, {6,6,9, 2},                                                                                   {14,6,9, 1}, 
                                                                              {9,7,8, 0},  {10,7,8, 2},  {11,7,8, 1},
    			{2,6,8, 0},                                      {8,7,7, 2},                                           {12,7,7, 2},               {14,6,7, 1}, 
    			{2,6,6, 0},                                      {8,7,6, 0},                                           {12,7,6, 1},               {14,6,6, 1}, 
    			{2,6,4, 0},                                      {8,7,5, 3},                                           {12,7,5, 3},               {14,6,5, 1}, 
    			                                                              {9,7,4, 0},  {10,7,4, 3},  {11,7,4, 1},
    			{2,6,3, 0}, {3,6,3, 3}, {5,6,3, 3}, {6,6,3, 3},                                                                                   {14,6,3, 1}, 
    			                                    {6,6,2, 0},  {7,6,2, 3},  {9,6,2, 3},  {10,6,2, 3},  {11,6,2, 3},               {13,6,2, 3},  {14,6,2, 1},
    			// Ceiling
    			{9,7,7, 3+4}, {10,7,7, 3+4}, {11,7,7, 3+4}, 
    			{9,7,6, 1+4},                {11,7,6, 0+4}, 
    			{9,7,5, 2+4}, {10,7,5, 2+4}, {11,7,5, 2+4}, 
    			// Counter
                {11,2,7, 3+4}, {11,2,4, 2+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{11,2,5, 11,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Roof
            	{4,6,3}, {8,6,2}, {12,6,2}, 
            	{2,6,5}, {2,6,7}, {4,6,9}, {8,6,10}, {12,6,10}, {14,6,8}, {14,6,4}, 
            	         {10,8,7}, 
            	{9,8,6}, {10,8,6}, {11,8,6}, 
                         {10,8,5}, 
            	// Counter
            	{11,4,4}, {11,4,5}, {11,4,6}, {11,4,7}, {11,4,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{11,2,8, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{10,2,7, 3}, 
        		{10,2,6, 3}, 
        		{10,2,5, 3}, 
        		{10,2,4, 3}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwm : new int[][]{
        		// Cyan
        		{8,3,9}, {10,3,9}, {12,3,9}, {13,3,8}, 
        		{8,3,3}, {10,3,3}, {12,3,3}, {13,3,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, GeneralConfig.useVillageColors ? this.townColor4 : 9, uvwm[0], uvwm[1], uvwm[2], structureBB);	
            }
            
            
//    		// Polished Diorite stairs
//            Block biomePolishedDioriteStairsBlock = ModObjects.chooseModPolishedDioriteStairsBlock();
//            if (biomePolishedDioriteStairsBlock==null) {biomePolishedDioriteStairsBlock = Blocks.stone_brick_stairs;} 
//    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
//    			{7,2,7, 3}, 
//    			{9,2,5, 2}, 
//    			})
//    		{
//    			this.placeBlockAtCurrentPosition(world, biomePolishedDioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
//    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomePolishedDioriteStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
//    		}
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		{6,2,5, 10}, // To be used as the base of the fake decorative tree
        		{6,2,7, 10}, // To be used as the base of the fake decorative tree
        		{9,2,4, 10}, // To be used as the base of the fake decorative tree
        		{9,2,8, 10}, // To be used as the base of the fake decorative tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
        	for (int[] uvwuvwm : new int[][]{
        		{6,3,5, 6,4,5}, 
        		{6,3,7, 6,4,7}, 
        		{9,3,4, 9,4,4}, 
        		{9,3,8, 9,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Interior railing
            	{11,3,4, 11,3,4}, 
            	{11,3,6, 11,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
			
			
			// Torches
			for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
				{6,4,6, 1}, 
				}) {
				this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
			}
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Chandelier
        		{10,5,6}, 
        		// Entry
        		{3,4,4}, {3,4,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Box (DQRM)
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock!=null)
        	{
        		for (int[] uvw : new int[][]{
                	// Front of store
                	{12,2,4}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{1,5,6, 3}, 
                	{3,5,2, 2}, 
                	{3,5,10, 0}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{5,2,6, 1, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {12,2,5};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Jungle Inn --- //
	// designed by THASSELHOFF and AstroTibs

	public static class JungleInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"            ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			" FFFFFFFFFF ",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFF ",
    			" PPFFFF     ",
    			" PPFFF      ",
    			" PP         ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 8;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 12;
    	
		public JungleInn() {}

		public JungleInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Entry
    			{3,0,1, 3,0,2}, 
    			{5,1,2, 6,1,4}, 
    			{5,1,5, 6,1,5}, 
    			{2,1,7, 9,1,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Front posts
    			{1,2,4, 1,2,4}, 
    			{4,2,4, 4,2,4}, 
    			{7,2,4, 7,2,4}, 
    			{10,2,4, 10,2,4}, 
    			// Foundation
    			{1,1,4, 4,1,4}, {7,1,4, 10,1,6}, 
    			{1,1,5, 3,1,6}, {5,1,6, 6,1,6}, 
    			// Lower front wall
    			{1,4,7, 10,4,7}, 
    			{1,3,7, 2,3,7}, {4,3,7, 5,3,7}, 
    			{1,1,7, 1,1,7}, {10,1,7, 10,1,7}, 
    			{1,2,7, 5,2,7}, {8,2,7, 10,3,7}, 
    			// Upper front wall
    			{5,10,4, 6,10,4}, 
    			{3,9,4, 8,9,4}, 
    			{1,7,4, 4,8,4}, {7,7,4, 10,8,4}, 
    			{1,5,4, 10,6,4}, 
    			// Left wall
    			{1,5,5, 1,8,12}, 
    			{1,1,8, 1,4,12}, 
    			// Right wall
    			{10,5,5, 10,8,12}, 
    			{10,4,8, 10,4,12}, 
    			{10,3,8, 10,3,8}, {10,3,10, 10,3,10}, {10,3,12, 10,3,12}, 
    			{10,1,8, 10,2,12}, 
    			// Back wall
    			{5,10,13, 6,10,13}, 
    			{3,9,13, 8,9,13}, 
    			{1,7,13, 4,8,13}, {7,7,13, 10,8,13}, 
    			{1,1,13, 10,6,13}, 
    			// Upstairs floor
    			{2,5,12, 3,5,12}, {8,5,12, 9,5,12}, 
    			{2,5,5, 9,5,11}, 
    			// Under the stairs
    			{4,4,12, 4,4,12}, 
    			{4,3,12, 5,3,12}, 
    			{4,2,12, 6,2,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
        	
            // Cracked Stone Brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 2, this.materialType, this.biome, this.disallowModSubs); Block biomeCrackedStoneBlock = (Block)blockObject[0]; int biomeCrackedStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{4,1,5}, {5,1,5}, 
        		{4,1,6}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCrackedStoneBlock, biomeCrackedStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Upstairs ceiling
        		{5,10,5, 6,10,12}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Upstairs ceiling
            	{5,9,9}, {6,9,9}, 
            	{5,9,8}, {6,9,8}, 
            	// Patio
            	{1,4,5}, {4,4,5}, {7,4,5}, {10,4,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Bookshelves, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		// Upstairs
            	{2,6,12}, {9,6,12}, 
            	{2,6,11}, 
            	
            	{2,8,9}, {3,8,9}, 
            	{2,8,5}, {3,8,5}, 
            	{2,6,5}, {3,6,5}, 
            	
            	{8,8,9}, {9,8,9}, 
            	
            	// Downstairs
            	{2,2,8}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Roof
            	{11,8,3, 11,8,14, 1}, 
            	{9,9,3, 9,9,14, 1}, 
            	{7,10,3, 7,10,14, 1}, 
            	{4,10,3, 4,10,14, 0}, 
            	{2,9,3, 2,9,14, 0}, 
            	{0,8,3, 0,8,14, 0}, 
            	// Roof trim
            	{1,8,14, 1,8,14, 1+4}, {3,9,14, 3,9,14, 1+4}, {5,10,14, 5,10,14, 1+4}, {6,10,14, 6,10,14, 0+4}, {8,9,14, 8,9,14, 0+4}, {10,8,14, 10,8,14, 0+4}, 
            	{1,8,3, 1,8,3, 1+4}, {3,9,3, 3,9,3, 1+4}, {5,10,3, 5,10,3, 1+4}, {6,10,3, 6,10,3, 0+4}, {8,9,3, 8,9,3, 0+4}, {10,8,3, 10,8,3, 0+4}, 
            	// Counter
            	{8,2,10, 8,2,10, 3+4}, 
            	{8,2,8, 8,2,8, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Ceiling
            	{2,8,8}, {2,8,7}, {2,8,6}, 
            	{3,8,8}, {3,8,7}, {3,8,6}, 
            	// Counter
            	{8,2,9}, 
            	// Upstairs room
            	{8,7,5}, 
            	{8,6,5}, 
            	// Ceiling to keep the innkeeper in
            	{8,4,8}, {8,4,9}, {8,4,10}, {9,4,10}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	
            	// Upstairs hall
            	{2,7,12, 2}, {9,7,12, 2}, 
            	// Upstairs rooms
            	{3,7,5, 3}, {8,8,5, 0}, 
            	// Downstairs room
            	{2,3,8, 1}, 
            	// Desk
            	{8,3,10, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Upstairs
                	{2,6,8, 2}, 
                	
                	{9,6,8, 2}, 
                	// Downstairs
                	{2,2,11, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	else
        	{
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Upstairs
                	{2,6,8, 2, GeneralConfig.useVillageColors ? this.townColor2 : 14}, // Red
                	{3,6,8, 2, GeneralConfig.useVillageColors ? this.townColor2 : 14}, // Red
                	
                	{9,6,7, 2, GeneralConfig.useVillageColors ? this.townColor2 : 14}, // Red
                	// Downstairs
                	{2,2,10, 2, GeneralConfig.useVillageColors ? this.townColor2 : 14}, // Red
                	{3,2,10, 2, GeneralConfig.useVillageColors ? this.townColor2 : 14}, // Red
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
                
                // Also place stuff at the bed heads that wouldn't fit with DQ
                
                // Bookshelves, part 1
                for (int[] uvw : new int[][]{
                	// Upstairs
                	{8,6,9}, {9,6,9}, 
                	// Downstairs
                	{2,2,12}, {3,2,12}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
                // Lantern (Sitting)
            	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
                for (int[] uvwo : new int[][]{
                	// Upstairs rooms
                	{8,7,9}, 
                	// Downstairs room
                	{3,3,12}, 
                	}) {
                	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
                // Bookshelves, part 2
                for (int[] uvw : new int[][]{
                	// Upstairs
                	{9,7,9}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Stairwell
    			{4,5,12, 1}, 
    			{5,4,12, 1}, 
    			{6,3,12, 1}, 
    			{7,2,12, 1}, 
    			// Windows
    			{10,3,9, 2}, 
    			{10,3,11, 3}, 
    			{3,3,7, 1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,3,4, 1,4,4}, {4,3,4, 4,4,4}, {7,3,4, 7,4,4}, {10,3,4, 10,4,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{4,1,2}, 
    			{4,1,1}, {5,1,1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestoneSlabBottom  = FunctionsVN.addSingleCoordinate(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvw);
    		}
            
        	
            // Biome filler
        	for (int[] uvwuvw : new int[][]{
        		{4,0,1, 5,0,1}, 
        		{4,0,2, 6,0,2}, 
        		{5,0,3, 5,0,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Walls
            	{9,6,10, 9,8,10}, 
            	{8,6,10, 8,9,10}, 
            	{7,9,10, 7,9,10}, 
            	{7,6,5, 7,9,6}, {7,8,7, 7,9,7}, {7,6,8, 7,9,9}, 
            	
            	{2,6,10, 2,8,10}, 
            	{3,6,10, 3,9,10}, 
            	{4,9,10, 4,9,10}, 
            	{4,6,5, 4,9,5}, {4,8,6, 4,9,7}, {4,6,8, 4,9,9}, 
            	{4,2,8, 4,4,8}, {4,4,9, 4,4,9}, {4,2,10, 4,4,11}, 
            	
            	// Upstairs ceilings
            	{3,9,5, 3,9,9}, {8,9,5, 8,9,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Roof
            	{1,9,3, 1,9,14}, 
            	{3,10,3, 3,10,14}, 
            	{5,11,3, 6,11,14}, 
            	{8,10,3, 8,10,14}, 
            	{10,9,3, 10,9,14}, 
            	// Upstairs room
            	{9,6,5, 9,8,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Desk
            	{9,2,10, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{7,2,10, 3}, 
        		{7,2,9, 3}, 
        		{7,2,8, 3}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Upstairs
            	{4,6,10, 1}, {7,6,10, 3}, 
            	// Downstairs
            	{3,2,8, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
        	
            // Lecterns
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{9,6,11, 3},
            })
            {
        		ModObjects.setModLecternBlock(world,
            			this.getXWithOffset(uvwo[0], uvwo[2]),
            			this.getYWithOffset(uvwo[1]),
            			this.getZWithOffset(uvwo[0], uvwo[2]),
            			uvwo[3],
            			this.coordBaseMode,
            			this.materialType.woodMeta,
            			-1 // Carpet color
        				);
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		{5,2,11, 10}, // To be used as the base of the fake decorative tree
        		{9,2,12, 10}, // To be used as the base of the fake decorative tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
        	for (int[] uvwuvwm : new int[][]{
        		// Planters
        		{5,3,11, 5,4,11},  
        		{9,3,12, 9,4,12},  
        		// Porch decoration
        		{1,2,5, 1,2,6}, {10,2,5, 10,2,6}, 
        		{2,2,4, 3,2,4}, {8,2,4, 9,2,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
            }
        	// Porch overgrowth
        	if (this.villageType!=FunctionsVN.VillageType.SNOWY)
        	{
        		for (int[] uvwuvwm : new int[][]{
            		{0,1,3, 4,1,3}, 
            		{0,1,4, 0,1,6}, 
            		{0,2,4, 0,2,5}, 
            		{1,3,5, 1,3,6}, 
            		{1,4,6, 1,4,6}, 
            		{1,2,3, 1,2,3}, 
            		{2,3,4, 2,3,4}, 
            		{7,1,3, 10,1,3}, {11,1,4, 11,1,6}, 
            		})
                {
                	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
                }
        	}
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Forward facing
        			{4,9,14, 0}, 
        			{2,8,14, 0}, {3,8,14, 0}, {4,8,14, 0}, {8,8,14, 0}, {9,8,14, 0}, 
        			{1,7,14, 0}, {2,7,14, 0}, {3,7,14, 0}, {7,7,14, 0}, {8,7,14, 0}, {9,7,14, 0}, 
        			{1,6,14, 0}, {2,6,14, 0}, {6,6,14, 0}, {7,6,14, 0}, {8,6,14, 0}, {9,6,14, 0}, {10,6,14, 0}, 
        			{1,5,14, 0}, {2,5,14, 0}, {6,5,14, 0}, {7,5,14, 0}, {8,5,14, 0}, {9,5,14, 0}, {10,5,14, 0}, 
        			{1,4,14, 0}, {2,4,14, 0}, {6,4,14, 0}, {7,4,14, 0}, {9,4,14, 0}, {10,4,14, 0}, 
        			{1,3,14, 0}, {2,3,14, 0}, {5,3,14, 0}, {6,3,14, 0}, {7,3,14, 0}, {10,3,14, 0}, 
        			{1,2,14, 0}, {5,2,14, 0}, {6,2,14, 0}, {10,2,14, 0}, 
        			{1,1,14, 0}, {5,1,14, 0}, {6,1,14, 0}, 
        			// Left facing
        			{0,7,5, 3}, {0,7,6, 3}, {0,7,7, 3}, {0,7,8, 3}, {0,7,9, 3}, {0,7,10, 3}, {0,7,12, 3}, {0,7,13, 3}, 
        			{0,6,5, 3}, {0,6,6, 3}, {0,6,7, 3}, {0,6,8, 3}, {0,6,9, 3}, {0,6,12, 3}, {0,6,13, 3}, 
        			{0,5,6, 3}, {0,5,7, 3}, {0,5,8, 3}, {0,5,13, 3}, 
        			{0,4,6, 3}, {0,4,8, 3}, {0,4,9, 3}, {0,4,12, 3}, {0,4,13, 3}, 
        			{0,3,8, 3}, {0,3,9, 3}, {0,3,12, 3}, 
        			{0,2,8, 3}, {0,2,9, 3}, {0,2,10, 3}, {0,2,12, 3}, {0,2,13, 3}, 
        			{0,1,9, 3}, {0,1,12, 3}, {0,1,13, 3}, 
        			// Right facing
        			{11,7,6, 1}, {11,7,10, 1}, {11,7,11, 1}, {11,7,12, 1}, 
        			{11,6,6, 1}, {11,6,9, 1}, {11,6,10, 1}, {11,6,11, 1}, {11,6,12, 1}, 
        			{11,5,6, 1}, {11,5,7, 1}, {11,5,9, 1}, {11,5,10, 1}, {11,5,11, 1}, 
        			{11,4,7, 1}, {11,4,9, 1}, {11,4,10, 1}, {11,4,11, 1}, 
        			{11,3,7, 1}, {11,3,10, 1}, {11,3,11, 1}, 
        			{11,2,6, 1}, {11,2,7, 1}, {11,2,9, 1}, {11,2,10, 1}, {11,2,11, 1}, 
        			{11,1,9, 1}, {11,1,11, 1}, 
        			// Back facing
        			{4,9,3, 2}, {5,9,3, 2}, {6,9,3, 2}, 
        			{2,8,3, 2}, {3,8,3, 2}, {4,8,3, 2}, {5,8,3, 2}, {6,8,3, 2}, {7,8,3, 2},  
        			{2,7,3, 2}, {3,7,3, 2}, {4,7,3, 2}, {5,7,3, 2}, {7,7,3, 2}, {8,7,3, 2}, 
        			{1,6,3, 2}, {2,6,3, 2}, {3,6,3, 2}, {4,6,3, 2}, {8,6,3, 2}, {9,6,3, 2}, {10,6,3, 2}, 
        			{1,5,3, 2}, {2,5,3, 2}, {3,5,3, 2}, {4,5,3, 2}, {7,5,3, 2}, {8,5,3, 2}, {10,5,3, 2}, 
        			{1,4,3, 2}, {4,4,3, 2}, {7,4,3, 2}, {10,4,3, 2}, 
        			{1,3,3, 2}, {2,3,3, 2}, {4,3,3, 2}, {7,3,3, 2}, {10,3,3, 2}, 
        			{0,2,3, 2}, {1,2,2, 2}, {2,2,3, 2}, {3,2,3, 2}, {4,2,3, 2}, {7,2,3, 2}, {10,2,3, 2}, 
        			
        			{3,4,6, 2}, {4,4,6, 2}, {5,4,6, 2}, {6,4,6, 2}, {7,4,6, 2}, {8,4,6, 2}, 
        			{3,3,6, 2}, {4,3,6, 2}, {8,3,6, 2}, 
        			{3,2,6, 2}, 
            		})
                {
        			// Replace only when air to prevent overwriting stuff outside the bb
        			if (world.isAirBlock(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2])))
        			{
        				this.placeBlockAtCurrentPosition(world, Blocks.vine, StructureVillageVN.chooseVineMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        			}
                }
        	}
    		
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{0,5,4, 3}, 
                	{11,5,4, 1}, 
                	{5,3,6, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Entry
            	{6,2,7, 2, 1, 1}, {7,2,7, 2, 1, 0}, 
            	// Upstairs
            	{4,6,7, 1, 1, 0}, {7,6,7, 3, 1, 1}, 
            	{4,6,6, 1, 1, 1}, 
            	// Downstairs
            	{4,2,9, 1, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {9,2,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Jungle Pawn Shop --- //
	// designed by THASSELHOFF

	public static class JunglePawnShop extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			" FFFF ",
    			"FFFFFF",
    			"FFFFFF",
    			"FFFFFF",
    			"FFFFFF",
    			" FFFF ",
    			" FPF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JunglePawnShop() {}

		public JunglePawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JunglePawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JunglePawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{1,0,6, 4,0,6}, 
    			{0,0,3, 5,0,4}, {0,0,5, 1,0,5}, {5,0,5, 5,0,5}, 
    			{0,0,2, 4,0,2}, 
    			{1,0,1, 3,0,1}, 
    			// Walls
    			{4,1,2, 4,1,2}, 
    			{5,3,4, 5,3,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Candle Stand
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{1,1,2}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{2,0,5, 4,0,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
            
        	// Cracked Stone Brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 2, this.materialType, this.biome, this.disallowModSubs); Block biomeCrackedStoneBrickBlock = (Block)blockObject[0]; int biomeCrackedStoneBrickMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	// Front wall
        		{1,3,1}, {2,3,1}, 
        		{1,2,1}, 
            	// Left wall
        		{0,3,2}, 
        		{0,1,4}, {0,2,5}, 
            	// Right wall
        		{5,3,3}, 
        		{5,2,4}, 
            	// Back wall
        		{4,2,6}, 
        		{1,1,6}, {3,1,6}, {4,1,6}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCrackedStoneBrickBlock, StructureVillageVN.getMetadataWithOffset(biomeCrackedStoneBrickBlock, biomeCrackedStoneBrickMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{1,1,5, 2, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Front wall
    			{1,1,1, 1,1,1}, {3,1,1, 3,2,1}, 
    			// Left wall
    			{0,3,4, 0,3,5}, 
    			{0,1,2, 0,2,2}, 
    			{0,1,3, 0,1,5}, 
    			// Right wall
    			{4,3,2, 4,3,2}, 
    			{5,1,3, 5,2,3}, 
    			{5,1,5, 5,3,5}, 
    			// Back wall
    			{2,2,6, 2,2,6}, 
    			{3,3,6, 3,3,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
            
        	// Chiseled Stone Brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBrickBlock = (Block)blockObject[0]; int biomeChiseledStoneBrickMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	// Front wall
        		{3,3,1}, 
            	// Back wall
        		{1,3,6}, {4,3,6}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBrickBlock, StructureVillageVN.getMetadataWithOffset(biomeChiseledStoneBrickBlock, biomeChiseledStoneBrickMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{0,3,3, 2}, 
    			{5,1,4, 1}, 
    			{2,3,6, 1}, 
    			{3,2,6, 0}, 
    			{2,1,6, 2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
            
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{1,2,6, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Counter
    			{2,1,4, 1+4}, {4,1,4, 0+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4+8, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{3,1,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,4,3, 4,4,5}, 
            	{1,4,2, 3,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{2,4,6, 2}, {3,4,6, 2}, 
        		{0,4,4, 0}, {5,4,4, 1}, 
        		{0,4,3, 0}, 
        		{2,4,1, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{2,5,5, 3,5,5}, 
            	{1,5,4, 4,5,4}, 
            	{1,5,3, 3,5,3}, 
            	{2,5,2, 2,5,2}, 
            	
            	{1,4,6, 1,4,6}, {4,4,6, 4,4,6}, 
            	{0,4,5, 0,4,5}, {5,4,5, 5,4,5}, 
            	{5,4,3, 5,4,3}, 
            	{0,4,2, 0,4,2}, {4,4,2, 4,4,2}, 
            	{1,4,1, 1,4,1}, {3,4,1, 3,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{1,3,4, 4,3,4}, 
            	{2,2,4, 3,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Glass Blocks
        	for(int[] uvw : new int[][]{
        		{4,2,2}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		{0,2,3, 0,2,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{1,1,4, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
            for(int[] uvw : new int[][]{
            	{5,1,2}, 
            	{4,1,1}, 
            	})
            {
    			this.placeBlockAtCurrentPosition(world, biomeLeavesBlock, biomeLeavesMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Forward facing
        			{1,3,7, 0}, {4,3,7, 0}, 
        			{1,2,7, 0}, {2,2,7, 0}, {4,2,7, 0}, 
        			{2,1,7, 0}, 
        			// Left facing
        			{-1,3,5, 3}, {-1,3,4, 3}, {-1,3,2, 3}, {0,3,1, 3}, 
        			{-1,2,4, 3}, {0,2,1, 3}, 
        			{-1,1,4, 3}, 
        			// Right facing
        			{5,3,2, 1}, {6,3,3, 1}, {6,3,4, 1}, {6,3,5, 1}, {5,3,6, 1}, 
        			{5,2,2, 1}, {6,2,4, 1}, {6,2,5, 1}, 
        			{6,1,4, 1}, 
        			// Back facing
        			{1,3,0, 2}, {2,3,0, 2}, {3,3,0, 2}, {5,3,2, 2}, 
        			{1,2,0, 2}, 
            		})
                {
        			// Replace only when air to prevent overwriting stuff outside the bb
        			if (world.isAirBlock(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2])))
        			{
        				this.placeBlockAtCurrentPosition(world, Blocks.vine, StructureVillageVN.chooseVineMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        			}
                }
        	}
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,2,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{2,1,1, 2, 1, 1}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn broker
            	int[] entityPos = new int[] {4,1,5};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{1,3,6, 2}, {3,3,6, 2}, {4,3,6, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
    
    
    // --- Swamp Armory --- //
	// designed by THASSELHOFF
    
    public static class SwampArmory extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			"                 ",
    			"            F    ",
    			"  FF  F  F  FF   ",
    			"  FFFFFFFFFFFF   ",
    			"   FFFFFFFFFFF   ",
    			"   FFFFFFFFFFF   ",
    			"  FFFFFFFFFFFF   ",
    			"  FFFFFFFFFFFF   ",
    			"  FFFFFFFFFFFF   ",
    			"  FFFFFFFFFFFFF  ",
    			"   F  FFFF  FF   ",
    			"       FF        ",
    			"       FF        ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 7;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SwampArmory() {}

        public SwampArmory(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SwampArmory buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SwampArmory(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
        				true, (byte)1, this.coordBaseMode);
        		
                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);

            
        	// Stripped Log (Along)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{6,5,4, 6,5,8}, {9,5,4, 9,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Corners
        		{6,1,2}, {9,1,2}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
			
			
			// Torches
			for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
				// Entry posts
				{6,2,2, -1}, {9,2,2, -1}, 
				// Ceiling beams
				{5,5,8, 3}, {7,5,8, 1}, {8,5,8, 3}, {10,5,8, 1}, 
				{5,5,6, 3}, {7,5,6, 1}, {8,5,6, 3}, {10,5,6, 1}, 
				{5,5,4, 3}, {7,5,4, 1}, {8,5,4, 3}, {10,5,4, 1}, 
				}) {
				this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
			}
        	
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Entry
    			{6,0,2, 9,0,2}, 
    			{7,0,0, 8,0,1}, 
    			// Foundation
    			{3,0,2, 3,0,2}, {12,0,2, 12,0,2}, 
    			{2,0,3, 6,0,3}, {9,0,3, 13,0,3}, 
    			{3,0,4, 3,0,8}, {12,0,4, 12,0,8}, 
    			{2,0,9, 13,0,9}, 
    			{3,0,10, 3,0,10}, {6,0,10, 6,0,10}, {9,0,10, 9,0,10}, {12,0,10, 12,0,10}, 
    			// Back wall
    			{6,4,9, 6,6,9}, {9,4,9, 9,6,9}, 
    			{5,5,9, 5,5,9}, {10,5,9, 10,5,9}, 
    			{4,4,9, 4,4,9}, {11,4,9, 11,4,9}, 
    			{3,1,9, 12,3,9}, 
    			// Left wall
    			{3,2,4, 3,3,4}, {3,2,6, 3,3,6}, {3,2,8, 3,3,8}, 
    			{3,1,4, 3,1,8}, 
    			// Right wall
    			{12,2,4, 12,3,4}, {12,2,6, 12,3,6}, {12,2,8, 12,3,8}, 
    			{12,1,4, 12,1,8}, 
    			// Front wall
    			{6,4,3, 6,6,3}, {9,4,3, 9,6,3}, 
    			{5,5,3, 5,5,3}, {10,5,3, 10,5,3}, 
    			{4,2,3, 4,4,3}, {11,2,3, 11,4,3}, 
    			{3,2,3, 3,3,3}, {12,2,3, 12,3,3}, 
    			{3,1,3, 6,1,3}, {9,1,3, 12,1,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Buttresses
        		{3,2,10, 3,2,10, 2}, {6,2,10, 6,2,10, 2}, {9,2,10, 9,2,10, 2}, {12,2,10, 12,2,10, 2}, 
        		{3,1,10, 3,1,10, 2+4}, {6,1,10, 6,1,10, 2+4}, {9,1,10, 9,1,10, 2+4}, {12,1,10, 12,1,10, 2+4}, 

        		{2,2,9, 2,2,9, 0}, {13,2,9, 13,2,9, 1}, 
        		{2,1,9, 2,1,9, 0+4}, {13,1,9, 13,1,9, 1+4}, 
        		{2,2,6, 2,2,6, 0}, {13,2,6, 13,2,6, 1}, 
        		{2,1,6, 2,1,6, 0+4}, {13,1,6, 13,1,6, 1+4}, 
        		{2,2,3, 2,2,3, 0}, {13,2,3, 13,2,3, 1}, 
        		{2,1,3, 2,1,3, 0+4}, {13,1,3, 13,1,3, 1+4}, 
        		
        		{3,2,2, 3,2,2, 3}, {12,2,2, 12,2,2, 3}, 
        		{3,1,2, 3,1,2, 3+4}, {12,1,2, 12,1,2, 3+4}, 
        		// Front wall
        		{7,6,3, 7,6,3, 1+4}, {8,6,3, 8,6,3, 0+4}, 
        		{7,5,3, 7,5,3, 0+4}, {8,5,3, 8,5,3, 1+4}, 
        		{5,4,3, 5,4,3, 1}, {7,4,3, 7,4,3, 0}, {8,4,3, 8,4,3, 1}, {10,4,3, 10,4,3, 0}, 
        		{5,3,3, 6,3,3, 0+4}, {7,3,3, 7,3,3, 1}, {8,3,3, 8,3,3, 0}, {9,3,3, 10,3,3, 1+4}, 
        		{5,2,3, 6,2,3, 0}, {9,2,3, 10,2,3, 1}, 
        		// Back wall
        		{7,6,9, 7,6,9, 1+4}, {8,6,9, 8,6,9, 0+4}, 
        		{7,5,9, 7,5,9, 0+4}, {8,5,9, 8,5,9, 1+4}, 
        		{5,4,9, 5,4,9, 1}, {7,4,9, 7,4,9, 0}, {8,4,9, 8,4,9, 1}, {10,4,9, 10,4,9, 0}, 
        		// Left wall
        		{3,3,7, 3,3,7, 2+4}, {3,3,5, 3,3,5, 3+4}, 
        		{3,2,7, 3,2,7, 2}, {3,2,5, 3,2,5, 3}, 
        		// Right wall
        		{12,3,7, 12,3,7, 2+4}, {12,3,5, 12,3,5, 3+4}, 
        		{12,2,7, 12,2,7, 2}, {12,2,5, 12,2,5, 3}, 
        		// Roof
        		{3,4,3, 3,4,9, 0}, 
        		{4,5,3, 4,5,5, 0}, {4,5,7, 4,5,9, 0}, 
        		{5,6,3, 5,6,9, 0}, 
        		{10,6,3, 10,6,9, 1}, 
        		{11,5,3, 11,5,9, 1}, 
        		{12,4,3, 12,4,9, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{6,7,3, 9,7,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
    		}
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{4,0,4, 5,0,8}, {10,0,4, 11,0,8}, 
        		// Walls
        		{4,4,4, 4,4,8}, {11,4,4, 11,4,8}, 
        		{4,2,8, 4,3,8}, {11,2,8, 11,3,8}, 
        		{4,3,6, 4,3,6}, {11,2,6, 11,3,6}, 
        		{4,2,4, 4,3,4}, {11,2,4, 11,3,4}, 
        		{4,1,4, 4,1,8}, {11,1,4, 11,1,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
        		{7,0,3, 8,0,3}, 
        		{6,0,4, 9,0,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Brick Stairs - not biome modified
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{4,3,5, 4,3,5, 3+4}, {4,3,7, 4,3,7, 2+4}, 
    			{4,2,5, 4,2,5, 3}, {4,2,7, 4,2,7, 2}, 
    			{11,3,5, 11,3,5, 3+4}, {11,3,7, 11,3,7, 2+4}, 
    			{11,2,5, 11,2,5, 3}, {11,2,7, 11,2,7, 2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], 
    					Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					false);	
    		}
    		
    		
    		// Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			{6,1,5, 6,1,7}, {9,1,5, 9,1,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stone_slab, 4+8, Blocks.stone_slab, 4+8, false);	
    		}
        	
        	
        	// Chains
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	blockObject = ModObjects.chooseModChainObject(null);
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	for(int[] uvwuvw : new int[][]{
            	{6,2,7, 6,4,7}, {9,2,7, 9,4,7}, 
            	{6,2,5, 6,4,5}, {9,2,5, 9,4,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
            
            
            // Brick Chimney with cobblestone underneath becomes brick wall with brick block underneath
        	Block brickChimneyBlock = Block.getBlockFromName(ModObjects.brickChimney_DQRM);
			Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		blockObject = ModObjects.chooseModBrickWall();
    		if (blockObject!=null)
        	{
    			biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];
        	}
        	for (int[] uvwoh : new int[][]{
        		// u, v, w
            	// Orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chimney height (1 or 2) - make the uvw coordinates equal to the TOP of the chimney
    			{4,6,6, 3}, 
        		})
            {
    			if (brickChimneyBlock!=null)
            	{
    				// Chimney
    				this.placeBlockAtCurrentPosition(world, brickChimneyBlock, StructureVillageVN.getBedOrientationMeta(uvwoh[3], this.coordBaseMode, false), uvwoh[0], uvwoh[1], uvwoh[2], structureBB);

        			// Cobblestone
    				int[] uvw = new int[] {uvwoh[0], uvwoh[1]-1, uvwoh[2]}; 
    				this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            	}
    			else
    			{
    				// Brick wall
					this.placeBlockAtCurrentPosition(world, biomeBrickWallBlock, biomeBrickWallMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
					int[] uvw = new int[] {uvwoh[0], uvwoh[1], uvwoh[2]};
	    			this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
	    			
	    			// Brick block
					this.placeBlockAtCurrentPosition(world, Blocks.brick_block, 0, uvwoh[0], uvwoh[1]-1, uvwoh[2], structureBB);
    			}
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{4,2,6, 1}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
            
            
            // Box (DQRM) that reverts to a plank
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock==null) {boxBlock = biomePlankBlock; boxMeta = biomePlankMeta;}
    		for (int[] uvw : new int[][]{
            	{5,1,8}, {10,1,8}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
//            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
    		for (int[] uvwo : new int[][]{
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,2,8, 1}, 
            	{10,2,8, 3}, 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowerPotContents[random.nextInt(flowerPotContents.length)], uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
            
            // Repair Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signRepairShop_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        			{4,3,2, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Weapon Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signWeaponShop_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Outside
        			{11,3,2, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{7,1,3, 2, 1, 1}, {8,1,3, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
            // Water with modular boundary
    		// This puts up a dirt/grass wall to keep in the water if it's not level with the surrounding ground
    		List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwb : new int[][]{
            	// u,v,w (of exterior water block)
            	// Sides - 1:forward (away from you), 2:rightward, 4:backward (toward you), 8: leftward
            	// 0: Just place water, don't enclose
            	{6,0,13, 1+2+8}, 
            	{5,0,12, 1+8}, {6,0,12, 0}, {7,0,12, 1+2}, 
            	{4,0,11, 1+8}, {5,0,11, 0}, {6,0,11, 0}, {7,0,11, 0}, {8,0,11, 1}, {9,0,11, 1}, {10,0,11, 1+2}, 
            	{4,0,10, 0}, {5,0,10, 0}, {7,0,10, 0}, {8,0,10, 0}, {10,0,10, 0}, {11,0,10, 1}, 
            	{1,0,8, 1+8}, {2,0,8, 0}, {14,0,8, 1+2}, 
            	{1,0,7, 4+8}, {2,0,7, 0}, {14,0,7, 2}, 
            	{14,0,6, 0}, {15,0,6, 2+4}, 
            	{14,0,5, 2+4}, 
            	{1,0,3, 1+8}, 
            	{1,0,2, 4+8}, {2,0,2, 4}, {4,0,2, 0}, {5,0,2, 4}, {10,0,2, 0}, {11,0,2, 0}, 
            	{3,0,1, 4+8}, {4,0,1, 2+4}, {6,0,1, 4+8}, {10,0,1, 4+8}, {11,0,1, 2+4}, 
    			})
    		{
            	ArrayList<int[]> uw_offset_list = new ArrayList<int[]>();
            	int u = uvwb[0];
            	int v = uvwb[1];
            	int w = uvwb[2];
            	waterCoords = FunctionsVN.addSingleCoordinate(Blocks.water, Blocks.water, null, waterCoords, new int[] {u,v,w});
            	
            	// Forward (away-from-you) side
            	if ((uvwb[3] & 1)!=0) {uw_offset_list.add(new int[]{0, 1});}
            	// Right side
            	if ((uvwb[3] & 2)!=0) {uw_offset_list.add(new int[]{1, 0});}
            	// Backward (towards-you) side
            	if ((uvwb[3] & 4)!=0) {uw_offset_list.add(new int[]{0, -1});}
            	// Left side
            	if ((uvwb[3] & 8)!=0) {uw_offset_list.add(new int[]{-1, 0});}
            	
            	// Place water here
            	boolean testWithGlowstone = false;
            	this.placeBlockAtCurrentPosition(world, testWithGlowstone ? Blocks.glowstone : Blocks.flowing_water, 0, uvwb[0], uvwb[1], uvwb[2], structureBB);
            	// Fill below
            	this.func_151554_b(world, testWithGlowstone ?  Blocks.glowstone : Blocks.flowing_water, 0, uvwb[0], uvwb[1]-1, uvwb[2], structureBB);
            	
            	// Enclose the water, if necessary
            	for (int[] uw_offset : uw_offset_list)
            	{
            		int x = this.getXWithOffset(u+uw_offset[0], w+uw_offset[1]);
            		int y = this.getYWithOffset(v);
            		int z = this.getZWithOffset(u+uw_offset[0], w+uw_offset[1]);
            		
            		// If space above bordering block is liquid, fill below with filler and cap with topper
            		if (world.getBlock(x, y+1, z).getMaterial().isLiquid())
            		{
            			if (testWithGlowstone) {this.func_151554_b(world, Blocks.netherrack, 0, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			else {this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			if (testWithGlowstone) {this.placeBlockAtCurrentPosition(world, Blocks.obsidian, 0, u+uw_offset[0], v+1, w+uw_offset[1], structureBB);}
            			else {this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+uw_offset[0], v+1, w+uw_offset[1], structureBB);}
            		}
            		// If bordering block is air, fill below with filler and cap with topper
            		else if (!world.getBlock(x, y, z).getMaterial().isSolid() && !world.getBlock(x, y, z).getMaterial().isLiquid())
            		{
            			if (testWithGlowstone) {this.func_151554_b(world, Blocks.netherrack, 0, u+uw_offset[0], v-1, w+uw_offset[1], structureBB);}
            			else {this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+uw_offset[0], v-1, w+uw_offset[1], structureBB);}
            			if (testWithGlowstone) {this.placeBlockAtCurrentPosition(world, Blocks.obsidian, 0, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			else {this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            		}
            	}
    		}
            
            
            // Lilypads, placed randomly
            if (this.villageType != FunctionsVN.VillageType.DESERT && this.villageType != FunctionsVN.VillageType.SNOWY)
            {
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(structureBB.minX, structureBB.minY, structureBB.minZ)
            			);
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.18+randomFromXYZ.nextFloat()*0.04, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
        		}
            }
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Back facing
        			{6,6,2, 2}, {9,6,2, 2}, 
        			{5,5,2, 2}, {6,5,2, 2}, {9,5,2, 2}, {10,5,2, 2}, 
        			{4,4,2, 2}, {5,4,2, 2}, {9,4,2, 2}, {10,4,2, 2}, 
        			{3,3,2, 2}, {10,3,2, 2}, 
        			{4,2,2, 2}, {10,2,2, 2}, {11,2,2, 2}, 
        			{4,1,2, 2}, {10,1,2, 2}, 
        			// Left facing
        			{2,3,8, 3}, {2,3,4, 3}, {2,3,3, 3}, 
        			{2,2,8, 3}, {2,2,4, 3}, 
        			{2,1,5, 3}, {2,1,4, 3}, 
        			// Right facing
        			{13,3,4, 1}, 
        			{13,2,4, 1}, 
        			{13,1,4, 1}, 
        			// Front facing
        			{9,6,10, 0}, {6,6,10, 0}, 
        			{10,5,10, 0}, {9,5,10, 0}, {6,5,10, 0}, 
        			{9,4,10, 0}, {6,4,10, 0}, 
        			{11,3,10, 0}, {9,3,10, 0}, {8,3,10, 0}, {5,3,10, 0}, {4,3,10, 0}, 
        			{11,2,10, 0}, {8,2,10, 0}, {5,2,10, 0}, {4,2,10, 0}, 
        			{11,1,10, 0}, {8,1,10, 0}, {4,1,10, 0}, 
            		})
                {
        			// Replace only when air to prevent overwriting stuff outside the bb
        			if (world.isAirBlock(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2])))
        			{
        				this.placeBlockAtCurrentPosition(world, Blocks.vine, StructureVillageVN.chooseVineMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        			}
                }
        	}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Equipment Dealer
            	int[] entityPos = new int[] {10,1,6};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 3; // Blacksmith
            	int career = 1; // Armorer
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_equipment_dealer_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            	
                
            	// Repair Smith Dealer
            	entityPos = new int[] {5,1,6};
            	
            	u = entityPos[0];
            	v = entityPos[1];
            	w = entityPos[2];
            	profession = 3; // Blacksmith
            	career = 2; // Weaponsmith
            	
            	// Try to make an equipment dealer
            	testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_repair_smith_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Armorer villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
    }
	
	
	// --- Swamp Bank --- //
	// designed by THASSELHOFF

	public static class SwampBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"              ",
    			" FFFFFFFFFF   ",
    			" FFFFFFFFF    ",
    			" FFFFFFFFF    ",
    			" FFFFFFFFF    ",
    			" FFFFFFFFF    ",
    			" FFFFFFFFF    ",
    			" FFFFFFFFF    ",
    			" FFFFFFFFF    ",
    			"      F       ",
    			" F F FFF F    ",
    			"      F       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampBank() {}

		public SwampBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Back wall
    			{4,7,10, 6,7,10}, 
    			{3,6,10, 7,6,10}, 
    			{2,5,10, 4,5,10}, {6,5,10, 8,5,10}, 
    			{1,0,10, 9,4,10}, 
    			// Left wall
    			{1,3,4, 1,3,9}, 
    			{1,2,4, 1,2,4}, {1,2,8, 1,2,9}, 
    			{1,0,4, 1,1,9}, 
    			// Right wall
    			{9,3,4, 9,3,9}, 
    			{9,2,4, 9,2,4}, {9,2,8, 9,2,9}, 
    			{9,0,4, 9,1,9}, 
    			// Front wall
    			{4,7,3, 6,7,3}, 
    			{3,6,3, 7,6,3}, 
    			{2,5,3, 4,5,3}, {6,5,3, 8,5,3}, 
    			{1,4,3, 9,4,3}, 
    			{1,2,3, 1,3,3}, {5,2,3, 5,3,3}, {6,3,3, 6,3,3}, {7,2,3, 7,3,3}, {9,2,3, 9,3,3}, 
    			{1,1,3, 5,1,3}, {7,1,3, 9,1,3}, 
    			{1,0,3, 9,0,3}, 
    			// Post bases
    			{1,0,1, 1,0,1}, {3,0,1, 3,0,1}, {5,0,1, 5,0,1}, {7,0,1, 7,0,1}, {9,0,1, 9,0,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
    			// Post bases
    			{1,1,1, 1,3,1}, {3,1,1, 3,3,1}, {5,1,1, 5,3,1}, {7,1,1, 7,3,1}, {9,1,1, 9,3,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front wall 
        		{2,2,3, 4,3,3, 1+4}, {8,2,3, 8,3,3, 0+4}, 
        		// Left wall
        		{1,2,5, 1,2,7, 3}, 
        		// Right wall
        		{9,2,5, 9,2,7, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{6,0,0, 6,0,2}, 
            	{2,0,4, 8,0,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{2,0,9, 8,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{0,3,3, 0,3,10, 0+4}, 
        		{1,4,4, 1,4,9, 0}, 
        		{2,5,4, 2,5,9, 0}, 
        		{3,6,4, 3,6,9, 0}, 
        		{7,6,4, 7,6,9, 1}, 
        		{8,5,4, 8,5,9, 1}, 
        		{9,4,4, 9,4,9, 1}, 
        		{10,3,3, 10,3,10, 1+4}, 
        		// Awning
        		{1,4,2, 9,4,2, 3}, 
        		// Desk
        		{2,1,8, 2,1,8, 1+4}, {7,1,8, 7,1,8, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{3,1,8, 6,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{4,7,4, 6,7,9},
            	// Counter
            	{2,4,8, 7,4,8}, 
            	// Front awning
            	{1,4,1, 9,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	{8,1,8, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{2,1,7, 2}, {3,1,7, 2}, {4,1,7, 2}, {5,1,7, 2}, {6,1,7, 2}, {7,1,7, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Windows
        		{5,5,3, 5,5,3}, 
        		{5,5,10, 5,5,10}, 
        		// Chandelier
        		{5,5,6, 5,6,6}, 
        		{4,4,6, 6,4,6}, 
        		{5,4,5, 5,4,5}, {5,4,7, 5,4,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{2,3,8, 8,3,8}, 
            	{2,2,8, 2,2,8}, {4,2,8, 7,2,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		{4,1,4, 10}, // To be used as the base of the fake decorative tree
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
        	for (int[] uvwuvwm : new int[][]{
        		{4,2,4, 4,3,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{6,3,2, 2}, 
            	// Interior
            	{2,4,9, 1}, {8,4,9, 3}, 
            	{2,4,7, 1}, {8,4,7, 3}, 
            	{2,4,5, 1}, {8,4,5, 3}, 
            	// Chandelier
            	{4,5,6, -1}, {6,5,6, -1}, 
            	{5,5,5, -1}, {5,5,7, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{2,1,5}, {8,1,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{5,6,2, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{6,1,3, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Water with modular boundary
    		// This puts up a dirt/grass wall to keep in the water if it's not level with the surrounding ground
    		List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwb : new int[][]{
            	// u,v,w (of exterior water block)
            	// Sides - 1:forward (away from you), 2:rightward, 4:backward (toward you), 8: leftward
            	// 0: Just place water, don't enclose
            	{1,0,11, 1+8}, {2,0,11, 1+2}, {8,0,11, 1+8}, {9,0,11, 1+2}, 
            	{0,0,10, 1+8}, 
            	{0,0,9, 8}, 
            	{0,0,8, 4+8}, 
            	{10,0,7, 1}, {11,0,7, 1+2}, 
            	{10,0,6, 0}, {11,0,6, 0}, {12,0,6, 1+2}, 
            	{10,0,5, 0}, {11,0,5, 0}, {12,0,5, 0}, {13,0,5, 1+2+4}, 
            	{10,0,4, 0}, {11,0,4, 0}, {12,0,4, 2+4}, 
            	{11,0,3, 2+4}, 
            	{0,0,2, 1+8}, {1,0,2, 0}, {2,0,2, 0}, {3,0,2, 0}, {4,0,2, 0}, {5,0,2, 0}, {7,0,2, 0}, {8,0,2, 0}, {9,0,2, 0}, {10,0,2, 2+4}, 
            	{0,0,1, 4+8}, {2,0,1, 0}, {4,0,1, 0}, {8,0,1, 0}, 
            	{1,0,0, 4+8}, {2,0,0, 4}, {3,0,0, 4}, {4,0,0, 4}, {5,0,0, 4}, {5,0,0, 4}, {7,0,0, 4}, {8,0,0, 4}, {9,0,0, 4}, {10,0,0, 1+2+4}, 
    			})
    		{
            	ArrayList<int[]> uw_offset_list = new ArrayList<int[]>();
            	int u = uvwb[0];
            	int v = uvwb[1];
            	int w = uvwb[2];
            	waterCoords = FunctionsVN.addSingleCoordinate(Blocks.water, Blocks.water, null, waterCoords, new int[] {u,v,w});
            	
            	// Forward (away-from-you) side
            	if ((uvwb[3] & 1)!=0) {uw_offset_list.add(new int[]{0, 1});}
            	// Right side
            	if ((uvwb[3] & 2)!=0) {uw_offset_list.add(new int[]{1, 0});}
            	// Backward (towards-you) side
            	if ((uvwb[3] & 4)!=0) {uw_offset_list.add(new int[]{0, -1});}
            	// Left side
            	if ((uvwb[3] & 8)!=0) {uw_offset_list.add(new int[]{-1, 0});}
            	
            	// Place water here
            	boolean testWithGlowstone = false;
            	this.placeBlockAtCurrentPosition(world, testWithGlowstone ? Blocks.glowstone : Blocks.flowing_water, 0, uvwb[0], uvwb[1], uvwb[2], structureBB);
            	// Fill below
            	this.func_151554_b(world, testWithGlowstone ?  Blocks.glowstone : Blocks.flowing_water, 0, uvwb[0], uvwb[1]-1, uvwb[2], structureBB);
            	
            	// Enclose the water, if necessary
            	for (int[] uw_offset : uw_offset_list)
            	{
            		int x = this.getXWithOffset(u+uw_offset[0], w+uw_offset[1]);
            		int y = this.getYWithOffset(v);
            		int z = this.getZWithOffset(u+uw_offset[0], w+uw_offset[1]);
            		
            		// If space above bordering block is liquid, fill below with filler and cap with topper
            		if (world.getBlock(x, y+1, z).getMaterial().isLiquid())
            		{
            			if (testWithGlowstone) {this.func_151554_b(world, Blocks.netherrack, 0, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			else {this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			if (testWithGlowstone) {this.placeBlockAtCurrentPosition(world, Blocks.obsidian, 0, u+uw_offset[0], v+1, w+uw_offset[1], structureBB);}
            			else {this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+uw_offset[0], v+1, w+uw_offset[1], structureBB);}
            		}
            		// If bordering block is air, fill below with filler and cap with topper
            		else if (!world.getBlock(x, y, z).getMaterial().isSolid() && !world.getBlock(x, y, z).getMaterial().isLiquid())
            		{
            			if (testWithGlowstone) {this.func_151554_b(world, Blocks.netherrack, 0, u+uw_offset[0], v-1, w+uw_offset[1], structureBB);}
            			else {this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+uw_offset[0], v-1, w+uw_offset[1], structureBB);}
            			if (testWithGlowstone) {this.placeBlockAtCurrentPosition(world, Blocks.obsidian, 0, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			else {this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            		}
            	}
    		}
            
            
            // Lilypads, placed randomly
            if (this.villageType != FunctionsVN.VillageType.DESERT && this.villageType != FunctionsVN.VillageType.SNOWY)
            {
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(structureBB.minX, structureBB.minY, structureBB.minZ)
            			);
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.09+randomFromXYZ.nextFloat()*0.02, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
        		}
            }
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Front facing
        			{5,7,11, 0}, 
        			{4,6,11, 0}, {5,6,11, 0}, {6,6,11, 0}, 
        			{3,5,11, 0}, {4,5,11, 0}, {5,5,11, 0}, {6,5,11, 0}, {7,5,11, 0}, {8,5,11, 0}, 
        			{3,4,11, 0}, {4,4,11, 0}, {6,4,11, 0}, {8,4,11, 0}, 
        			{3,3,11, 0}, {6,3,11, 0}, {7,3,11, 0}, {9,3,11, 0}, 
        			{3,2,11, 0}, {5,2,11, 0}, {6,2,11, 0}, {7,2,11, 0}, {9,2,11, 0}, 
        			{3,1,11, 0}, {5,1,11, 0}, {7,1,11, 0}, 
        			// Left facing
        			{3,7,3, 3}, 
        			{2,6,3, 3}, 
        			// Right facing
        			{7,7,3, 1}, 
        			{8,6,3, 1}, 
        			{9,5,3, 1}, 
        			{10,4,3, 1}, 
        			// Back facing
        			{4,7,2, 2}, 
        			{3,6,2, 2}, {4,6,2, 2}, {7,6,2, 2}, 
        			{3,5,2, 2}, {8,5,2, 2}, 
        			{1,3,2, 2}, {5,3,2, 2}, {7,3,2, 2}, 
        			{1,2,2, 2}, {5,2,2, 2}, {7,2,2, 2}, 
        			{2,1,2, 2}, {5,1,2, 2}, {7,1,2, 2}, 
            		})
                {
        			// Replace only when air to prevent overwriting stuff outside the bb
        			if (world.isAirBlock(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2])))
        			{
        				this.placeBlockAtCurrentPosition(world, Blocks.vine, StructureVillageVN.chooseVineMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        			}
                }
        	}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {3,1,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Swamp Inn --- //
	// designed by THASSELHOFF and AstroTibs

	public static class SwampInn extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FF           FF",
    			"F             F",
    			"               ",
    			"               ",
    			"               ",
				"F             F",
    			"               ",
    			"               ",
    			"               ",
    			"F             F",
    			"               ",
    			"               ",
    			"               ",
    			"F             F",
    			"FF   F   F   FF",
    			" FFFFF         ",
    			"  PPP          ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 9;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampInn() {}

		public SwampInn(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampInn buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampInn(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{0,0,0},
            	{6,0,0},
            	{14,0,0},
            };  
            
            for (int j=0; j<decorUVW.length; j++)
            {
            	// Get coordinates
            	int[] uvw = decorUVW[j];
            	
            	// Set random seed
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(uvw[1]),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
            			);
            	
            	int decorHeightY;
            	
            	// Get ground level
            	if (this.decorHeightY.size()<(j+1))
            	{
            		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
            		// Add new ground level
            		decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
            		this.decorHeightY.add(decorHeightY);
            	}
            	else
            	{
            		// There is already (presumably) a value for this ground level, so this decor is being multiply generated.
            		// Retrieve ground level
            		decorHeightY = this.decorHeightY.get(j);
            	}
            	
            	
            	// Generate decor - no trough
            	ArrayList<BlueprintData> decorBlueprint = StructureVillageVN.getRandomDecorBlueprint(this.villageType, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ, 
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Support posts
        		{0,0,16, 1,0,16}, {5,0,16, 5,0,16}, {9,0,16, 9,0,16}, {13,0,16, 14,0,16}, 
        		{0,0,15, 0,0,15}, {14,0,15, 14,0,15}, 
        		{0,0,11, 0,0,11}, {14,0,11, 14,0,11}, 
        		{0,0,7, 0,0,7}, {14,0,7, 14,0,7}, 
        		{0,0,3, 0,0,3}, {14,0,3, 14,0,3}, 
        		{0,0,2, 1,0,2}, {5,0,2, 5,0,2}, {9,0,2, 9,0,2}, {13,0,2, 14,0,2}, 
        		// Porch frame
        		{0,2,16, 0,3,16}, {14,2,16, 14,3,16}, 
        		{0,2,2, 0,3,2}, {14,2,2, 14,3,2}, 
        		{0,4,16, 14,4,16}, 
        		{0,4,3, 0,4,15}, {14,4,3, 14,4,15}, 
        		{0,4,2, 14,4,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Planks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,1,4, 12,1,14}, 
            	// Left wall
            	{2,4,4, 2,4,14}, 
            	{2,3,4, 2,3,5}, {2,3,7, 2,3,11}, {2,3,13, 2,3,14}, 
            	{2,2,4, 2,2,14}, 
            	// Porch post bases
        		{0,1,16, 0,1,16}, {14,1,16, 14,1,16}, 
        		{0,1,2, 0,1,2}, {14,1,2, 14,1,2}, 
            	// Upstairs walls
            	{6,7,9, 8,7,9}, 
            	{5,5,9, 9,6,9}, 
            	{4,5,6, 4,6,12}, {10,5,6, 10,6,12}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Bookshelves (not adjacent to DQ beds)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Upstairs
        		{5,5,6, 6,5,6}, 
        		{5,5,12, 6,5,12}, 
        		{5,5,12, 9,5,12}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{7,8,9, 7,8,9}, 
    			
    			{5,7,9, 5,7,9}, {9,7,9, 9,7,9}, 
    			
    			{3,6,13, 11,6,13}, 
    			{3,6,6, 3,6,12}, {11,6,6, 11,6,12}, 
    			{3,6,5, 11,6,5}, 
    			
    			{1,5,15, 13,5,15}, 
    			{1,5,4, 1,5,14}, {13,5,4, 13,5,14}, 
    			{1,5,3, 13,5,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof / ceiling
    			{5,7,11, 9,7,11, 3+4}, 
    			{5,7,10, 5,7,10, 1+4}, {9,7,10, 9,7,10, 0+4}, 
    			{5,7,8, 5,7,8, 1+4}, {9,7,8, 9,7,8, 0+4}, 
    			{5,7,7, 9,7,7, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{6,8,10, 8,8,10}, 
    			{6,8,9, 6,8,9}, {8,8,9, 8,8,9}, 
    			{6,8,8, 8,8,8}, 
    			
    			{4,7,12, 10,7,12}, 
    			{4,7,7, 4,7,11}, {10,7,7, 10,7,11}, 
    			{4,7,6, 10,7,6}, 
    			
    			{2,6,14, 12,6,14}, 
    			{2,6,5, 2,6,13}, {12,6,5, 12,6,13}, 
    			{2,6,4, 12,6,4}, 
    			
    			{0,5,16, 14,5,16}, 
    			{0,5,3, 0,5,15}, {14,5,3, 14,5,15}, 
    			{0,5,2, 14,5,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
    		}
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,9, 1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Lantern (Hanging), part 1
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Upstairs
            	{7,7,10}, 
            	{7,7,8}, 
            	// Downstairs
            	{4,4,12}, 
            	{4,4,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front steps
        		{2,0,1, 3}, {3,0,1, 3}, {4,0,1, 3}, 
        		// Desk
        		{10,2,8, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{10,3,8, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{11,2,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
            
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{2,4,14, 12,4,14}, 
            	{2,3,14, 3,3,14}, {5,3,14, 7,3,14}, {10,3,14, 12,3,14}, 
            	{2,2,14, 12,2,14}, 
            	// Right wall
            	{12,4,4, 12,4,14}, 
            	{12,3,4, 12,3,5}, {12,3,9, 12,3,11}, {12,3,13, 12,3,14}, 
            	{12,2,4, 12,2,14}, 
            	// Front wall
            	{2,4,4, 12,4,4}, 
            	{2,3,4, 3,3,4}, {5,3,4, 6,3,4}, {9,3,4, 9,3,4}, {11,3,4, 12,3,4}, 
            	{2,2,4, 9,2,4}, {11,2,4, 12,2,4}, 
            	// Downstairs walls
            	{7,2,10, 8,4,10}, {9,4,10, 9,4,10}, {10,2,10, 11,4,10}, 
            	{6,2,11, 6,4,13}, 
            	{3,2,10, 3,4,10}, {4,4,10, 4,4,10}, {5,2,10, 5,4,10}, 
            	{3,2,8, 3,4,8}, {4,4,8, 4,4,8}, {5,2,8, 5,4,8}, 
            	{6,2,5, 6,4,7}, 
            	// Inside roof
            	{2,5,13, 12,5,14}, 
            	{2,5,5, 3,5,12}, {11,5,5, 12,5,12}, 
            	{2,5,4, 12,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{6,2,10, 6,4,10, 2}, 
        		{6,2,8, 6,4,8, 0}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Downstairs ceiling
            	{7,4,13, 11,4,13}, 
            	{7,4,12, 8,4,12}, {10,4,12, 11,4,12}, 
            	{7,4,11, 11,4,11}, 
            	
            	{3,4,13, 5,4,13}, 
            	{3,4,12, 3,4,12}, {5,4,12, 5,4,12}, 
            	{3,4,11, 5,4,11}, 
            	
            	{3,4,7, 5,4,7}, 
            	{3,4,6, 3,4,6}, {5,4,6, 5,4,6}, 
            	{3,4,5, 5,4,5}, 
            	
            	{3,4,9, 11,4,9}, 
            	{7,4,5, 11,4,8}, 
            	// Desk
            	{11,2,8, 11,2,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Wrap-around porch
            	{1,1,16, 13,1,16}, 
            	{0,1,15, 14,1,15}, 
            	{0,1,4, 1,1,14}, {13,1,4, 14,1,14}, 
            	{0,1,3, 14,1,3}, 
            	{1,1,2, 13,1,2}, 
            	// Couch seat
            	{8,2,6, 8,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Shutters
            	{3,3,15, 0, 1, 1}, {5,3,15, 0, 1, 1}, {7,3,15, 0, 1, 1}, {10,3,15, 0, 1, 1}, 
            	{1,3,13, 3, 1, 1}, {13,3,13, 1, 1, 1}, 
            	{1,3,11, 3, 1, 1}, {13,3,11, 1, 1, 1}, 
            	{1,3,7, 3, 1, 1}, {13,3,9, 1, 1, 1}, 
            	{1,3,5, 3, 1, 1}, {13,3,5, 1, 1, 1}, 
            	{3,3,3, 2, 1, 1}, {5,3,3, 2, 1, 1}, 
            	// Exterior planters
            	{7,2,3, 2, 1, 0}, 
            	{8,2,3, 2, 1, 0}, 
            	// Desk
            	{10,2,9, 0, 1, 0}, 
            	// Upstairs doors
            	{6,5,10, 0, 0, 0}, 
            	{6,5,8, 2, 0, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Back windows
        		{4,3,14}, {8,3,14}, {9,3,14}, 
        		// Left windows
        		{2,3,6}, {2,3,12}, 
        		// Right windows
        		{12,3,6}, {12,3,7}, {12,3,8}, {12,3,12}, 
        		// Front windows
        		{4,3,4}, {7,3,4}, {8,3,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chair arm rests
        		{10,2,7, 2}, {11,2,7, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
//            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{7,3,3, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{8,3,3, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		// To be used as the base of the fake decorative trees
        		{7,2,5, 10}, {7,2,8, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
            for(int[] uvw : new int[][]{
            	{7,3,5}, {7,3,8}, 
            	})
            {
    			this.placeBlockAtCurrentPosition(world, biomeLeavesBlock, biomeLeavesMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		// Wool
    		for (int[] uvwo : new int[][] {
    			// Couch
    			{8,2,8, GeneralConfig.useVillageColors ? this.townColor : 10 }, // Purple
    			{7,2,7, GeneralConfig.useVillageColors ? this.townColor : 10 }, // Purple
    			{7,2,6, GeneralConfig.useVillageColors ? this.townColor : 10 }, // Purple
    			{8,2,5, GeneralConfig.useVillageColors ? this.townColor : 10 }, // Purple
    			})
    		{
    			placeBlockAtCurrentPosition(world, Blocks.wool, uvwo[3], uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Couch
        		{9,2,8, 1}, 
        		{9,2,5, 1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{1,0,1, 2, -1, 0}, 
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Bed (DQRM)
        	Block dqBedBlock = Block.getBlockFromName(ModObjects.bedRed_DQRM);
            flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	if (dqBedBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Upstairs
                	{8,5,10, 3}, 
                	{8,5,7, 3}, 
                	// Downstairs
                	{4,2,12, 1}, {8,2,12, 2}, {10,2,12, 2}, 
                	{4,2,6, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, dqBedBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
            	
        		// Place stuff that needs to be moved with DQ beds
        		
            	// Flower pots
            	for(int[] uvwm : new int[][]{
            		// In rooms
            		{6,6,12, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
            		{6,6,6, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
            	})
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            	}
        	}
        	else
        	{
                for (int[] uvwoc : new int[][]{
                	// u, v, w of foot
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// Color meta
                	
                	// Upstairs
                	{8,5,11, 3, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
                	{8,5,7, 3, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
                	// Downstairs
                	{4,2,12, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
                	{8,2,12, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
                	{10,2,12, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
                	{4,2,6, 1, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
                })
                {
                	for (boolean isHead : new boolean[]{false, true})
                	{
                		int orientation = uvwoc[3];
                		int u = uvwoc[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
                		int v = uvwoc[1];
                		int w = uvwoc[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                		ModObjects.setModBedBlock(world,
                    			this.getXWithOffset(u, w),
                    			this.getYWithOffset(v),
                    			this.getZWithOffset(u, w),
                    			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                    			uvwoc[4]);
                	}
                }
                
                // Also place stuff that wouldn't fit with DQ
                
                // Bookshelves
                for (int[] uvwuvw : new int[][]{
            		// Upstairs
            		{7,5,6, 9,5,6}, 
            		// Downstairs
            		{5,2,13, 5,2,13}, 
            		{7,2,13, 7,2,13}, 
            		{11,2,13, 11,2,13}, 
            		{3,2,5, 3,2,5}, 
            		})
                {
                	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
                }
            	
            	// Flower pots
            	for(int[] uvwm : new int[][]{
            		// In rooms
            		{7,6,12, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
            		{7,6,6, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
            	})
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            	}
        	}
        	
            
            // Lantern (Hanging), part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Downstairs
            	{9,4,12}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
            
            // Inn Sign (DQRM)
        	Block innSignBlock = Block.getBlockFromName(ModObjects.signInn_DQRM);
        	if (innSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{11,3,3, 2}, 
                	{0,1,1, 2}, {14,1,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, innSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Entry
            	{10,2,4, 0, 1, 0}, 
            	// Downstairs
            	{4,2,10, 0, 1, 1}, {9,2,10, 0, 1, 1}, 
            	{4,2,8, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Cleric
            	int[] entityPos = new int[] {11,2,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = 2; // Priest
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	String[] DQclerics = new String[]{
            			ModObjects.DQRM_attribute_cleric_entity, 
            			ModObjects.DQRM_combat_cleric_entity, 
            			ModObjects.DQRM_vocation_cleric_entity
            			};
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(DQclerics[random.nextInt(DQclerics.length)], world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Priest
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Swamp Pawn Shop --- //
	// designed by THASSELHOFF

	public static class SwampPawnShop extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			"   F       ",
    			" F F F   F ",
    			"   F       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 7;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampPawnShop() {}

		public SwampPawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampPawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampPawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{1,0,3, 9,0,3}, 
            	{3,0,0, 3,0,2}, 
            	// Awning
            	{1,3,2, 9,3,3}, 
            	// Roof sign
            	{3,5,4, 3,5,4}, {7,5,4, 7,5,4}, 
            	{2,4,4, 8,4,4}, 
            	// Above counter
            	{2,3,8, 8,3,8}, 
            	// Back wall
            	{5,2,10, 8,3,10}, 
            	{6,1,10, 6,1,10}, 
            	// Right wall
            	{9,2,8, 9,3,8}, 
            	{9,1,9, 9,2,9}, 
            	// Front wall
            	{5,3,4, 5,3,4}, 
            	{5,2,4, 5,2,4}, 
            	{4,1,4, 4,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Awning
        		{0,3,2, 0,3,3, 0}, {10,3,2, 10,3,3, 1}, 
        		{0,3,1, 10,3,1, 3}, 
        		// Roof sign
        		{3,6,4, 3,6,4, 0}, {4,6,4, 6,6,4, 3+4}, {7,6,4, 7,6,4, 1}, 
        		{2,5,4, 2,5,4, 0}, {4,5,4, 6,5,4, 3}, {8,5,4, 8,5,4, 1}, 
        		{1,4,4, 1,4,4, 0}, {9,4,4, 9,4,4, 1}, 
        		// Desk
        		{3,1,8, 3,1,8, 1+4}, {8,1,8, 8,1,8, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			// Ceiling
            	{3,3,9, 4,3,9}, {8,3,9, 8,3,9}, 
            	{2,3,7, 2,3,7}, {4,3,7, 8,3,7}, 
            	{2,3,6, 3,3,6}, {6,3,6, 8,3,6}, 
            	{2,3,5, 6,3,5}, 
            	// Desk
            	{4,1,8, 7,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Roof
        		{1,4,3, 2}, {2,4,3, 2}, {3,4,3, 2}, {4,4,3, 2}, {5,4,3, 2}, {6,4,3, 2}, {7,4,3, 2}, {8,4,3, 2}, {9,4,3, 2}, 
        		// Counter
        		{3,1,7, 2}, {4,1,7, 2}, {5,1,7, 2}, {6,1,7, 2}, {7,1,7, 2}, {8,1,7, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{3,2,8, 6,2,8}, {8,2,8, 8,2,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
    		
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{1,0,1, 1,2,1}, {5,0,1, 5,2,1}, {9,0,1, 9,2,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
        	
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{1,0,4, 1,0,9}, {9,0,4, 9,0,9}, 
    			
    			{2,0,4, 6,0,4}, {8,0,4, 8,0,5}, 
    			{2,0,5, 5,0,5}, 
    			{2,0,6, 7,0,6}, 
    			{2,0,7, 3,0,7}, {6,0,7, 8,0,7}, 
    			{3,0,8, 4,0,8}, {7,0,8, 8,0,8}, 
    			{1,0,10, 9,0,10}, 
    			// Roof
    			{4,5,5, 6,5,10}, 
    			{2,4,5, 9,4,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwo : new int[][]{
        		// Windows
        		{1,2,6}, {9,2,6}, 
        		})
            {
    			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{8,1,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{7,0,4, 7,0,4}, 
        		{6,0,5, 7,0,5}, 
        		{8,0,6, 8,0,6}, 
        		{4,0,7, 5,0,7}, 
        		{2,0,8, 2,0,8}, {5,0,8, 6,0,8}, 
        		{2,0,9, 8,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Cobblestone Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3+8, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabUpperBlock = (Block)blockObject[0]; int biomeCobblestoneSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{0,3,4, 0,3,10}, 
    			{10,3,4, 10,3,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, false);	
    			this.coordsCobblestoneSlabTop = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{1,4,5, 1,4,10}, 
    			{3,5,5, 3,5,10}, 
    			{5,6,5, 5,6,10}, 
    			{7,5,5, 7,5,10}, 
    			{9,4,5, 9,4,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
    		}
            
        	
            // Stained Terracotta - Green, part 1
        	for (int[] uvwuvwc : new int[][]{
        		// Left wall
        		{1,3,5, 1,3,9}, 
        		{1,2,5, 1,2,5}, {1,2,7, 1,2,9}, 
        		{1,1,5, 1,1,9}, 
        		// Right wall
        		{9,3,4, 9,3,7}, {9,3,9, 9,3,9}, 
        		{9,2,4, 9,2,5}, {9,2,7, 9,2,7}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? this.townColor2 : 13, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? this.townColor2 : 9, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	
            	// Exterior logs
            	{0,2,1, 3}, {2,2,1, 1}, 
            	{4,2,1, 3}, {6,2,1, 1}, 
            	{8,2,1, 3}, {10,2,1, 1}, 
            	// Interior
            	{2,2,7, 1}, {8,2,7, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Shutters
            	{2,2,3, 2, 0, 1}, {5,2,3, 2, 0, 1}, 
            	// Ceiling
            	{7,3,5, 2, 1, 0}, {8,3,5, 2, 1, 0}, 
            	{4,3,6, 2, 1, 0}, {5,3,6, 2, 1, 0}, 
            	{3,3,7, 2, 1, 0}, 
            	{2,3,9, 2, 1, 0}, {5,3,9, 2, 1, 0}, {6,3,9, 2, 1, 0}, {7,3,9, 2, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,8, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{2,1,9, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
            
        	
            // Stained Terracotta - Green, part 2
        	for (int[] uvwuvwc : new int[][]{
        		// Back wall
        		{9,2,10, 9,3,10}, {1,2,10, 4,3,10}, 
        		{7,1,10, 9,1,10}, {1,1,10, 5,1,10}, 
        		{9,1,4, 9,1,8}, 
        		// Front wall
        		{1,3,4, 3,3,4}, {6,3,4, 9,3,4}, 
        		{1,2,4, 2,2,4}, {6,2,4, 6,2,4}, 
        		{1,1,4, 3,1,4}, {5,1,4, 6,1,4}, {8,1,4, 9,3,4}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? this.townColor2 : 13, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? this.townColor2 : 9, false);
            }
            
            
            // Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front wall
        		{3,2,4, 4,2,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{2,1,5, 1, -1, 0},  
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{5,2,0, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{7,1,4, 0, 1, 1}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
            // Water with modular boundary
    		// This puts up a dirt/grass wall to keep in the water if it's not level with the surrounding ground
    		List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwb : new int[][]{
            	// u,v,w (of exterior water block)
            	// Sides - 1:forward (away from you), 2:rightward, 4:backward (toward you), 8: leftward
            	// 0: Just place water, don't enclose
            	{1,0,2, 8}, {2,0,2, 0}, {4,0,2, 0}, {5,0,2, 0}, {6,0,2, 0}, {7,0,2, 0}, {8,0,2, 0}, {9,0,2, 2}, 
            	              {2,0,1, 0}, {4,0,1, 0},             {6,0,1, 0}, {7,0,1, 0}, {8,0,1, 0}, 
            	{1,0,0, 4+8}, {2,0,0, 4}, {4,0,0, 4}, {5,0,0, 4}, {6,0,0, 4}, {7,0,0, 4}, {8,0,0, 4}, {9,0,0, 2+4}, 
    			})
    		{
            	ArrayList<int[]> uw_offset_list = new ArrayList<int[]>();
            	int u = uvwb[0];
            	int v = uvwb[1];
            	int w = uvwb[2];
            	waterCoords = FunctionsVN.addSingleCoordinate(Blocks.water, Blocks.water, null, waterCoords, new int[] {u,v,w});
            	
            	// Forward (away-from-you) side
            	if ((uvwb[3] & 1)!=0) {uw_offset_list.add(new int[]{0, 1});}
            	// Right side
            	if ((uvwb[3] & 2)!=0) {uw_offset_list.add(new int[]{1, 0});}
            	// Backward (towards-you) side
            	if ((uvwb[3] & 4)!=0) {uw_offset_list.add(new int[]{0, -1});}
            	// Left side
            	if ((uvwb[3] & 8)!=0) {uw_offset_list.add(new int[]{-1, 0});}
            	
            	// Place water here
            	boolean testWithGlowstone = false;
            	this.placeBlockAtCurrentPosition(world, testWithGlowstone ? Blocks.glowstone : Blocks.flowing_water, 0, uvwb[0], uvwb[1], uvwb[2], structureBB);
            	// Fill below
            	this.func_151554_b(world, testWithGlowstone ?  Blocks.glowstone : Blocks.flowing_water, 0, uvwb[0], uvwb[1]-1, uvwb[2], structureBB);
            	
            	// Enclose the water, if necessary
            	for (int[] uw_offset : uw_offset_list)
            	{
            		int x = this.getXWithOffset(u+uw_offset[0], w+uw_offset[1]);
            		int y = this.getYWithOffset(v);
            		int z = this.getZWithOffset(u+uw_offset[0], w+uw_offset[1]);
            		
            		// If space above bordering block is liquid, fill below with filler and cap with topper
            		if (world.getBlock(x, y+1, z).getMaterial().isLiquid())
            		{
            			if (testWithGlowstone) {this.func_151554_b(world, Blocks.netherrack, 0, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			else {this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			if (testWithGlowstone) {this.placeBlockAtCurrentPosition(world, Blocks.obsidian, 0, u+uw_offset[0], v+1, w+uw_offset[1], structureBB);}
            			else {this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+uw_offset[0], v+1, w+uw_offset[1], structureBB);}
            		}
            		// If bordering block is air, fill below with filler and cap with topper
            		else if (!world.getBlock(x, y, z).getMaterial().isSolid() && !world.getBlock(x, y, z).getMaterial().isLiquid())
            		{
            			if (testWithGlowstone) {this.func_151554_b(world, Blocks.netherrack, 0, u+uw_offset[0], v-1, w+uw_offset[1], structureBB);}
            			else {this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+uw_offset[0], v-1, w+uw_offset[1], structureBB);}
            			if (testWithGlowstone) {this.placeBlockAtCurrentPosition(world, Blocks.obsidian, 0, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            			else {this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+uw_offset[0], v, w+uw_offset[1], structureBB);}
            		}
            	}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn broker
            	int[] entityPos = new int[] {7,1,9};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{4,2,10, 2}, {6,2,10, 2}, {8,2,10, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
	
	
	// --- Grove Bank --- //
	// designed by THASSELHOFF and KibaTheBarbarian

	public static class GroveBank extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"             ",
    			"             ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 90;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 9;
    	
		public GroveBank() {}

		public GroveBank(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GroveBank buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveBank(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{1,0,2, 2},                                                                                                             {11,0,2, 2}, 
    			{1,0,1, 0},                         {4,0,1, 1}, {5,0,1, 0},             {7,0,1, 1}, {8,0,1, 0},                         {11,0,1, 1}, 
    			{1,0,0, 0}, {2,0,0, 3}, {3,0,0, 3}, {4,0,0, 1}, {5,0,0, 0}, {6,0,0, 3}, {7,0,0, 1}, {8,0,0, 0}, {9,0,0, 3}, {10,0,0, 3}, {11,0,0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
    		
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Entry
            	{6,0,1, 6,0,1}, 
    			// Foundation
    			{3,0,10, 9,0,10}, 
    			{2,0,3, 2,0,9}, {10,0,3, 10,0,9}, 
    			{3,0,2, 5,0,2}, {7,0,2, 9,0,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
        		{2,7,5, 10,7,7}, 
        		{2,6,4, 10,6,8}, 
            	{3,5,9, 9,5,9}, 
            	{3,5,8, 3,5,8}, {5,5,8, 5,5,8}, {7,5,8, 7,5,8}, {9,5,8, 9,5,8}, 
            	{3,5,7, 9,5,7}, 
            	{3,5,6, 3,5,6}, {5,5,6, 5,5,6}, {7,5,6, 7,5,6}, {9,5,6, 9,5,6}, 
            	{3,5,5, 9,5,5}, 
            	{3,5,4, 3,5,4}, {5,5,4, 5,5,4}, {7,5,4, 7,5,4}, {9,5,4, 9,5,4}, 
            	{3,5,3, 9,5,3}, 
            	// Floor
            	{3,0,3, 9,0,7}, 
            	{6,0,2, 6,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Ceiling
            	{4,4,8, 2, 1, 0}, {6,4,8, 2, 1, 0}, {8,4,8, 2, 1, 0}, 
            	{4,4,6, 2, 1, 0}, {6,4,6, 2, 1, 0}, {8,4,6, 2, 1, 0}, 
            	{4,4,4, 2, 1, 0}, {6,4,4, 2, 1, 0}, {8,4,4, 2, 1, 0}, 
            	
            	// Over front entrance
            	{6,4,3, 0, 1, 1}, 
            	{6,4,1, 2, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		// Floor below counter
        		{3,0,8, 9,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Roof trim
        		{1,4,11, 11,4,11}, 
        		{1,4,2, 1,4,10}, {11,4,2, 11,4,10}, 
        		{1,4,1, 4,4,1}, {8,4,1, 11,4,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			// Corners
        		{1,4,12}, {11,4,12}, 
        		{0,4,11}, {12,4,11}, 
        		{0,4,1}, {5,4,1}, {7,4,1}, {12,4,1}, 
        		{1,4,0}, {5,4,0}, {7,4,0}, {11,4,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{2,8,6, 10,8,6}, 
    			// Rear trim
    			{2,4,12, 10,4,12}, 
    			// Left trim
    			{0,4,2, 0,4,10}, 
    			// Right trim
    			{12,4,2, 12,4,10}, 
    			// Front trim
    			{2,4,0, 4,4,0}, {8,4,0, 10,4,0}, 
    			// Above entry
    			{6,5,0, 6,5,1}, 
    			// Above counter
    			{3,4,7, 9,4,7}, 
    			// Triangular roof parts
    			{1,5,10, 1,5,10}, {11,5,10, 11,5,10}, 
    			{1,5,2, 1,5,2}, {11,5,2, 11,5,2}, 
    			// Corners
    			{0,5,12, 0,5,12}, {12,5,12, 12,5,12}, 
    			{0,5,0, 0,5,0}, {12,5,0, 12,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof horn
    			{0,8,6, 0+4}, {1,8,6, 1}, {11,8,6, 0}, {12,8,6, 1+4}, 
    			
    			// Left side
    			{1,7,5, 3}, {1,7,6, 0+4}, {1,7,7, 2}, 
    			{1,6,4, 3}, {1,6,5, 2+4}, {1,6,7, 3+4}, {1,6,8, 2}, 
    			{1,5,3, 3}, {1,5,4, 2+4}, {1,5,8, 3+4}, {1,5,9, 2}, 
    			
    			// Right side
    			{11,7,5, 3}, {11,7,6, 1+4}, {11,7,7, 2}, 
    			{11,6,4, 3}, {11,6,5, 2+4}, {11,6,7, 3+4}, {11,6,8, 2}, 
    			{11,5,3, 3}, {11,5,4, 2+4}, {11,5,8, 3+4}, {11,5,9, 2}, 	
    			    			
    			// Counter
    			{3,1,7, 3+4}, {4,1,7, 3+4}, {5,1,7, 3+4}, {6,1,7, 3+4}, {7,1,7, 3+4}, {8,1,7, 3+4}, {9,1,7, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof front
        		{2,5,9, 10,5,9, 2}, 
        		{2,6,8, 10,6,8, 2}, 
        		{2,7,7, 10,7,7, 2}, 
        		{2,7,5, 10,7,5, 3}, 
        		{2,6,4, 10,6,4, 3}, 
        		{2,5,3, 10,5,3, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{3,3,10}, {9,3,10}, 
        		{1,3,9}, {11,3,9}, 
        		{1,3,7}, {11,3,7}, 
        		{1,3,5}, {11,3,5}, 
        		{1,3,3}, {11,3,3}, 
        		{3,3,1}, {9,3,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Ceiling
        		{4,5,8}, {6,5,8}, {8,5,8}, 
            	{4,5,6}, {6,5,6}, {8,5,6}, 
            	{4,5,4}, {6,5,4}, {8,5,4}, 
            	
            	// Above entrance
            	{6,4,2}, 
            	
//        		// Roof
//        		{0,4,12}, {12,4,12}, 
//        		{0,4,0}, {6,4,0}, {12,4,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Wood slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{2,5,10, 10,5,10}, 
            	{2,5,2, 10,5,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{3,3,7, 9,3,7}, 
            	{3,2,7, 3,2,7}, {5,2,7, 7,2,7}, {9,2,7, 9,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Glass Panes
        	for(int[] uvwuvw : new int[][]{
        		// Front windows
        		{4,2,2, 4,3,2}, {8,2,2, 8,3,2}, 
        		// Left windows
        		{2,2,8, 2,3,8}, 
        		{2,2,6, 2,3,6}, 
        		{2,2,4, 2,3,4}, 
        		// Right windows
        		{10,2,8, 10,3,8}, 
        		{10,2,6, 10,3,6}, 
        		{10,2,4, 10,3,4}, 
        		// Back windows
        		{4,2,10, 4,3,10}, {6,2,10, 6,3,10}, {8,2,10, 8,3,10}, 
            	})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);	
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Upper walls
            	{2,5,6, 2,7,6}, {10,5,6, 10,7,6}, 
            	// Corners
            	{2,0,10, 2,4,10}, {10,0,10, 10,4,10}, 
            	{2,0,2, 2,4,2}, {10,0,2, 10,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
            // Grass - not biome adjusted
            for(int[] uvwuvw : new int[][]{
    			// Front planters
            	{2,0,1, 3,0,1}, {9,0,1, 10,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
        		{2,1,1}, {3,1,1}, {9,1,1}, {10,1,1}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Decorative barrel (DQRM)
        	Block barrelDecorativeBlock = Block.getBlockFromName(ModObjects.barrelDecorative_DQRM);
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{3,1,9, 2, -1, 0},  
            	{5,1,9, 2, -1, 0},  
            	{7,1,9, 2, -1, 0},  
            	{9,1,9, 2, -1, 0},  
        		})
            {
    			if (barrelDecorativeBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, barrelDecorativeBlock, StructureVillageVN.getBedOrientationMeta(uvwoor[3], this.coordBaseMode, false), uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
            	}
            	else
            	{
        			// Set the barrel, or a chest if it's not supported
        			if (isChestType)
        			{
        				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
        				barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        			}
        			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            	}
            }
            
            
            // Candle Stand
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{3,1,5}, {9,1,5}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back wall
    			{3,4,10, 9,4,10}, 
    			{3,2,10, 3,3,10}, {5,2,10, 5,3,10}, {7,2,10, 7,3,10}, {9,2,10, 9,3,10}, 
    			{3,1,10, 9,1,10}, 
            	// Left wall
    			{2,6,5, 2,6,5}, {2,6,7, 2,6,7}, 
    			{2,5,4, 2,5,5}, {2,5,7, 2,5,8}, 
    			{2,4,3, 2,4,9}, 
    			{2,2,3, 2,3,3}, {2,2,5, 2,3,5}, {2,2,7, 2,3,7}, {2,2,9, 2,3,9}, 
    			{2,1,3, 2,1,9}, 
            	// Right wall
    			{10,6,5, 10,6,5}, {10,6,7, 10,6,7}, 
    			{10,5,4, 10,5,5}, {10,5,7, 10,5,8}, 
    			{10,4,3, 10,4,9}, 
    			{10,2,3, 10,3,3}, {10,2,5, 10,3,5}, {10,2,7, 10,3,7}, {10,2,9, 10,3,9}, 
    			{10,1,3, 10,1,9}, 
            	// Front wall
    			{3,4,2, 5,4,2}, {7,4,2, 9,4,2}, 
    			{3,1,2, 3,3,2}, {4,1,2, 4,1,2}, {5,1,2, 5,3,2}, {6,3,2, 6,3,2}, {7,1,2, 7,3,2}, {8,1,2, 8,1,2}, {9,1,2, 9,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
        	
        	
        	// Hype of Hepaitos
            Block tryHypeOfHepaitos = Block.getBlockFromName(ModObjects.hypeOfHepaitos_DQRM);
        	Block hypeofHepaitosBlock = tryHypeOfHepaitos; int hypeofHepaitosMeta = 0; 
    		if (tryHypeOfHepaitos == null) // Substitute with sitting lantern
    		{
            	blockObject = ModObjects.chooseModLanternBlock(false); hypeofHepaitosBlock = (Block)blockObject[0]; hypeofHepaitosMeta = (Integer)blockObject[1];
    		}
            for (int[] uvwo : new int[][]{
            	// Orientation of handle
            	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{8,2,7, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, hypeofHepaitosBlock, hypeofHepaitosMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                if (tryHypeOfHepaitos!=null)
                {
                    world.setBlockMetadataWithNotify(
                    		this.getXWithOffset(uvwo[0], uvwo[2]), 
                    		this.getYWithOffset(uvwo[1]), 
                    		this.getZWithOffset(uvwo[0], uvwo[2]), 
                    		StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), 
                    		2 // Notify flag
                    		);
                }
            }
            
            
            // Bank Sign (DQRM)
        	Block repairShopSignBlock = Block.getBlockFromName(ModObjects.signBank_DQRM);
        	if (repairShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	// Inside
                	{5,3,9, 2}, 
                	// Outside
                	{6,3,1, 2}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, repairShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{6,1,2, 2, 1, 0}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{3,4,9, 2, 4}, // Yellow
    				{9,4,9, 2, 4}, // Yellow
    			})
    			{
        			int bannerXBB = uvwoc[0];
        			int bannerYBB = uvwoc[1];
        			int bannerZBB = uvwoc[2];
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    boolean isHanging = true;
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(uvwoc[3], this.coordBaseMode, true), 2);
    				
    				// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, !isHanging);
    				
    				if (GeneralConfig.useVillageColors)
    				{
    					NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
    	            			(this.boundingBox.minX+this.boundingBox.maxX)/2,
    	            			(this.boundingBox.minY+this.boundingBox.maxY)/2,
    	            			(this.boundingBox.minZ+this.boundingBox.maxZ)/2);
    					
    					ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
        				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
        				
        				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				}
    				else
    				{
    					bannerNBTTagCompound.setInteger(Reference.KEY_Base, uvwoc[4]);
    				}
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
			}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Banker
            	int[] entityPos = new int[] {4,1,8};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	// Try to make an equipment dealer
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_banker_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Banker villager
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Grove Pawn Shop --- //
	// designed by THASSELHOFF

	public static class GrovePawnShop extends StructureVillageVN.VNComponent
	{
//		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"          ",
    			"          ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			"   FPF    ",
    			"   FPF    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public GrovePawnShop() {}

		public GrovePawnShop(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GrovePawnShop buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GrovePawnShop(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
		}
    	
    	
    	@Override
    	public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
    	{
			if (this.averageGroundLevel < 0)
			{
				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
						// Set the bounding box version as this bounding box but with Y going from 0 to 512
						new StructureBoundingBox(
								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
						true, MEDIAN_BORDERS, this.coordBaseMode);
				
				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
				
				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
			}
    		
    		// In the event that this village construction is resuming after being unloaded
    		// you may need to reestablish the village name/color/type info
        	this.populateVillageFields(world);
        	
    		Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		
    		
    		// Brick Blocks - needed to keep the DQ NPCs from despawning
        	for(int[] uvwuvw : new int[][]{
        		{4,0,5, 6,0,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{3,0,8, 6,0,8}, 
    			{2,0,6, 3,0,7}, {7,0,6, 7,0,7}, 
    			{3,0,5, 3,0,5}, 
    			{2,0,3, 7,0,4}, 
    			{3,0,2, 6,0,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
    		
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{7,1,8}, {7,2,8}, {7,3,8}, 
            	{7,0,5}, {7,1,5}, {7,2,5}, {7,3,5}, {7,6,5}, 
            	{7,1,2}, 
            	{2,1,5}, {2,3,5}, {2,4,5}, {2,5,5}, {2,6,5}, 
            	{2,0,2}, {2,1,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Stripped Log (Vertical)
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{7,0,8}, 
            	{7,4,5}, {7,5,5}, 
            	{7,0,2}, {7,2,2}, {7,3,2}, 
            	{2,0,8}, {2,1,8}, {2,2,8}, {2,3,8}, 
            	{2,0,5}, {2,2,5}, 
            	{2,2,2}, {2,3,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Candle Stand
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block candleStandBlock = Block.getBlockFromName(ModObjects.candleStand_DQRM); int candleStandMeta = 0;
        	for (int[] uvw : new int[][]{
            	{3,1,3}, 
        		})
            {
        		if (candleStandBlock==null)
            	{
            		// Put fence with torch atop
        			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
        			this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, candleStandBlock, candleStandMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		

    		// White Concrete, or Stained Terracotta for any other color, part 1
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{3,1,8, 3,3,8}, 
            	{4,3,8, 4,3,8}, 
            	{5,1,8, 5,3,8}, 
            	{6,1,8, 6,2,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{3,1,7, 2, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color, part 2
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{2,5,4, 2,5,4}, {2,5,6, 2,5,6}, 
            	{2,4,3, 2,4,4}, 
            	{2,2,3, 2,2,4}, 
            	{2,1,4, 2,1,4}, {2,1,6, 2,4,7}, 
            	// Right wall
            	{7,5,4, 7,5,4}, {7,5,6, 7,5,6}, 
            	{7,3,3, 7,4,4}, 
            	{7,2,4, 7,2,4}, 
            	{7,1,3, 7,1,4}, {7,1,6, 7,4,7}, 
            	// Front wall
    			{4,3,2, 5,3,2}, 
    			{3,1,2, 3,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{6,3,8, 6,3,8}, 
            	{4,1,8, 4,2,8}, 
            	// Left wall
            	{2,3,3, 2,3,4}, 
            	{2,1,3, 2,1,3}, 
            	// Right wall
            	{7,2,3, 7,2,3}, 
            	// Front wall
            	{5,2,2, 5,2,2}, {6,3,2, 6,3,2}, 
            	{5,1,2, 6,1,2}, 
            	// Ceiling
            	{3,6,5, 6,6,5}, 
            	{3,5,4, 6,5,6}, 
            	{3,4,6, 6,4,7}, 
            	{3,4,5, 3,4,5}, {6,4,5, 6,4,5}, 
            	{3,4,3, 6,4,4}, 
            	// Counter
            	{4,1,6, 6,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,3,5, 2, 1, 0}, 
            	{5,3,5, 2, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Horns
        		{1,7,5, 1,7,5}, {8,7,5, 8,7,5}, 
        		// Roof skirt
        		{1,3,9, 8,3,9}, 
        		{1,3,2, 1,3,8}, {8,3,2, 8,3,8}, 
        		{1,3,1, 8,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Horns
    			{0,7,5, 0+4}, {9,7,5, 1+4}, 
    			// Roof sides
    			{1,6,6, 2}, {8,6,6, 2}, 
    			{1,6,5, 0+4}, {8,6,5, 1+4}, 
    			{1,6,4, 3}, {8,6,4, 3}, 
    			
    			{1,5,7, 2}, {8,5,7, 2}, 
    			{1,5,6, 3+4}, {8,5,6, 3+4}, 
    			{1,5,4, 2+4}, {8,5,4, 2+4}, 
    			{1,5,3, 3}, {8,5,3, 3}, 
    			
    			{1,4,8, 2}, {8,4,8, 2}, 
    			{1,4,7, 3+4}, {8,4,7, 3+4}, 
    			{1,4,3, 2+4}, {8,4,3, 2+4}, 
    			{1,4,2, 3}, {8,4,2, 3}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
        		// Roof trim
    			{1,3,10}, {8,3,10}, 
    			{0,3,9}, {9,3,9}, 
    			{0,3,1}, {9,3,1}, 
    			{1,3,0}, {8,3,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
        		// Roof spine
    			{2,7,5, 7,7,5}, 
    			// Corners
    			{0,4,10, 0,4,10}, {9,4,10, 9,4,10}, 
    			{0,4,0, 0,4,0}, {9,4,0, 9,4,0}, 
    			// Roof skirt
    			{2,3,10, 7,3,10}, 
    			{0,3,2, 0,3,8}, {9,3,2, 9,3,8}, 
    			{2,3,0, 7,3,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{2,4,8, 7,4,8, 2}, 
        		{2,5,7, 7,5,7, 2}, 
        		{2,6,6, 7,6,6, 2}, 
        		{2,6,4, 7,6,4, 3}, 
        		{2,5,3, 7,5,3, 3}, 
        		{2,4,2, 7,4,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{3,3,6, 6,3,6}, 
            	{4,2,6, 5,2,6}, 
            	// Window
            	{6,2,2, 6,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Iron Trapdoor
            Block ironTrapdoorBlock = ModObjects.chooseModIronTrapdoorBlock();
            if (ironTrapdoorBlock==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); ironTrapdoorBlock = (Block)blockObject[0];}
        	
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,6, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, ironTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{4,4,5}, {5,4,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Collector Sign (DQRM)
        	Block weaponShopSignBlock = Block.getBlockFromName(ModObjects.signCollector_DQRM);
        	if (weaponShopSignBlock!=null)
        	{
        		for (int[] uvwo : new int[][]{
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{5,2,0, 3}, {6,2,0, 1}, 
            		})
                {
                	this.placeBlockAtCurrentPosition(world, weaponShopSignBlock, StructureVillageVN.getBedOrientationMeta(uvwo[3], this.coordBaseMode, false), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
        	}
            
            
            // Box (DQRM) that reverts to a plank
        	Block boxBlock = Block.getBlockFromName(ModObjects.boxLightBrown_DQRM); int boxMeta = 0;
        	if (boxBlock==null) {boxBlock = biomePlankBlock; boxMeta = biomePlankMeta;}
    		for (int[] uvw : new int[][]{
            	{6,1,3}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, boxBlock, boxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Pot (DQRM)
        	Block potBlock = Block.getBlockFromName(ModObjects.potDecorative_DQRM);
    		for (int[] uvwom : new int[][]{
            	// u, v, w
    			// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			// Pot content meta (in case it reverts to a flower pot)
    			
    			// Behind the counter
    			{6,2,3, 0, 0}, // Nothing 
        		})
            {
    			if (potBlock!=null)
            	{
    				this.placeBlockAtCurrentPosition(world, potBlock, StructureVillageVN.getBedOrientationMeta(uvwom[3], this.coordBaseMode, false), uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwom[4], uvwom[0], uvwom[1], uvwom[2], structureBB);
            	}
            }
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{4,1,2, 2, 1, 1}, 
    		})
    		{
    			for (int height=0; height<=1; height++)
    			{
    				this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
    						uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
    			}
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Pawn Broker
            	int[] entityPos = new int[] {6,1,7};
            	
            	int u = entityPos[0];
            	int v = entityPos[1];
            	int w = entityPos[2];
            	
            	// Try to make a pawn broker
            	EntityLiving testEntity = null;
            	try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.DQRM_collector_entity, world);}
    			catch (Exception e) {}
            	if (testEntity == null) // Nitwit
            	{
            		testEntity = StructureVillageVN.makeVillagerWithProfession(world, random, GeneralConfig.enableNitwit ? 5 : -1, 0, 0);
            	}
            	
            	testEntity.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(testEntity);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{4,3,8, 2}, {5,2,8, 2}, {6,3,8, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Try a DQ item first
                		ItemStack frameItem = null;
                		try
                		{
                			frameItem = ChestGenHooks.getOneItem(Reference.DQRM_PAWN_SHOP, random);
                		}
                		catch (Exception e) {}
                		
                    	if (frameItem != null)
                    	{
                    		itemFrame.setDisplayedItem(frameItem);
                    		world.spawnEntityInWorld(itemFrame);
                    	}
                    	else
                    	{
                    		// Try an item from another random pool
                    		
                    		// Construct a list of potential item pools
                    		String[] lootPoolList = new String[] {
                    				Reference.VN_ARMORER,
                    				Reference.VN_CARTOGRAPHER,
                    				Reference.VN_FLETCHER,
                    				Reference.VN_LIBRARY,
                    				Reference.VN_MASON,
                    				Reference.VN_SHEPHERD,
                    				Reference.VN_TANNERY,
                    				Reference.VN_TEMPLE,
                    				Reference.VN_TOOLSMITH,
                    				ChestGenHooks.VILLAGE_BLACKSMITH,
                    				Reference.THC_WIZARD_TOWER,
                    				Reference.THC_BANK,
                    				Reference.WY_APOTHECARY,
                    				Reference.WY_BOOK_STORE,
                    				Reference.WY_KEEP,
                    		};
                    		int fallbackLootAttempts = 0;
                    		while (fallbackLootAttempts++ < 100)
                    		{
                    			try
                        		{
                    				frameItem = ChestGenHooks.getOneItem(lootPoolList[random.nextInt(lootPoolList.length)], random);
                        		}
                        		catch (Exception e) {}
                    			
                            	if (frameItem != null)
                            	{
                            		itemFrame.setDisplayedItem(frameItem);
                            		world.spawnEntityInWorld(itemFrame);
                            		break;
                            	}
                    		}
                    	}
                	}
                }
            }
            
            
            // Mossify
    		this.mossify_low(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
    	}
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 3;}
	}
}
