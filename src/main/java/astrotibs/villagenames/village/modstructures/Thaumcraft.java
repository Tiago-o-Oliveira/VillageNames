package astrotibs.villagenames.village.modstructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.banner.TileEntityBanner;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModConfigs;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.AnimalType;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.biomestructures.BlueprintData;
import net.minecraft.block.Block;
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
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraftforge.common.ChestGenHooks;

public class Thaumcraft {
    
	// --- Plains Wizard Tower --- //
	// designed by AstroTibs and Dakotah2468

	public static class PlainsWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"   F   F   ",
    			"   FFFFF   ",
    			" FFFFFFFFF ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			" FFFFFFFFF ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"     F     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 14;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsWizardTower() {}

		public PlainsWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{0,0,13}, {10,0,13}, 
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
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front house foundation
    			{3,0,2, 3,0,5}, {7,0,2, 7,0,5}, 
    			{4,0,1, 6,0,1}, 
    			// Tower
    			{4,0,10, 6,3,10}, 
    			{3,0,7, 3,3,9}, {7,0,7, 7,3,9}, 
    			// Tower windows
    			{3,5,7, 3,5,7}, {3,5,9, 3,5,9}, 
    			{3,7,7, 3,7,7}, {3,7,9, 3,7,9}, 
    			{7,5,7, 7,5,7}, {7,5,9, 7,5,9}, 
    			{7,7,7, 7,7,7}, {7,7,9, 7,7,9}, 
    			{4,5,10, 4,5,10}, {4,7,10, 4,7,10}, 
    			{6,5,10, 6,5,10}, {6,7,10, 6,7,10}, 
    			// Tower door
    			{4,6,6, 4,7,6}, {6,6,6, 6,7,6}, 
    			{4,5,6, 6,5,6}, 
    			// Expanded walls - Dakotah2468
    			{4,0,11, 6,2,11}, 
    			{2,0,7, 2,2,9}, {8,0,7, 8,2,9}, 
    			{4,9,5, 6,9,5}, 
        		{2,9,7, 2,9,9}, {4,9,11, 6,9,11}, {8,9,7, 8,9,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stair
        		{5,0,0, 5,0,0, 3}, 
        		
        		// Tower buttressing - Dakotah2468
        		{4,8,5, 6,8,5, 3+4}, 
        		{2,8,7, 2,8,9, 0+4}, {4,8,11, 6,8,11, 2+4}, {8,8,7, 8,8,9, 1+4}, 
        		{2,3,7, 2,3,9, 0}, {4,3,11, 6,3,11, 2}, {8,3,7, 8,3,9, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{4,3,1, 6,3,1},
    			{4,4,6, 6,4,6}, {4,4,10, 6,4,10}, 
    			{4,8,6, 6,8,6}, {4,8,10, 6,8,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Side windows
            	{3,2,2, 3,2,2}, {3,2,5, 3,2,5}, {7,2,2, 7,2,2}, {7,2,5, 7,2,5}, 
            	// Tower
            	{3,4,7, 3,4,9}, {7,4,7, 7,4,9}, 
            	{3,8,7, 3,8,9}, {7,8,7, 7,8,9}, 
            	// Balcony
            	{4,5,0, 4,5,5}, {6,5,0, 6,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{3,0,1, 3,3,1}, {7,0,1, 7,3,1}, 
            	// Tower
            	{3,0,10, 3,9,10}, {7,0,10, 7,9,10}, 
            	{3,0,6, 3,9,6}, {7,0,6, 7,9,6}, 
            	// Buttresses - Dakotah2468
            	{3,0,10, 3,3,11}, {7,0,10, 7,3,11}, 
            	{2,0,10, 2,3,10}, {8,0,10, 8,3,10}, 
            	{2,0,6, 2,3,6}, {8,0,6, 8,3,6}, 
            	
            	{3,8,10, 3,9,11}, {7,8,10, 7,9,11}, 
            	{2,8,10, 2,9,10}, {8,8,10, 8,9,10}, 
            	{2,8,6, 2,9,6}, {8,8,6, 8,9,6}, 
            	{3,8,5, 3,9,5}, {7,8,5, 7,9,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{3,1,2, 3,1,5}, {3,3,2, 3,4,5}, 
            	// Right wall
            	{7,1,2, 7,1,5}, {7,3,2, 7,4,5}, 
            	// Front wall
            	{4,1,1, 4,2,1}, {6,1,1, 6,2,1}, {3,4,1, 7,4,1}, 
            	// Front table
            	{6,1,4, 6,1,4}, 
            	// Back table
            	{5,1,9, 5,1,9}, 
            	// Downstairs ceiling
            	{5,5,1, 5,5,5}, 
//            	// Tower top
//            	{5,11,8, 5,12,8},
            	
            	// Tower roof - Dakotah2468
            	{3,9,12, 7,9,12}, 
            	{2,9,11, 2,9,11}, {8,9,11, 8,9,11}, 
            	{1,9,6, 1,9,10}, {9,9,6, 9,9,10}, 
            	{2,9,5, 2,9,5}, {8,9,5, 8,9,5}, 
            	{3,9,4, 7,9,4}, 
            	
            	{3,10,10, 7,10,10}, 
            	{3,10,7, 3,10,9}, {7,10,7, 7,10,9}, 
            	{3,10,6, 7,10,6}, 
            	
            	{5,11,10, 5,11,10}, 
            	{3,11,8, 3,11,8}, {7,11,8, 7,11,8}, 
            	{5,11,6, 5,11,6}, 
            	
//            	{4,12,9, 6,12,9}, 
//            	{4,12,8, 4,12,8}, {6,12,8, 6,12,8}, 
            	{4,12,7, 6,12,9}, 
            	
            	{5,13,8, 5,13,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Downstairs
            	{5,3,2, 0}, 
            	{5,4,5, 2}, {5,4,7, 0}, 
            	// Balcony
            	{4,7,0, -1}, {6,7,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling beam
            	{4,3,5, 6,3,5}, 
            	// Stairwell
            	{4,2,9, 4,2,9}, {6,3,9, 6,3,9}, {4,5,7, 5,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Shelves
            	{4,3,2, 4,3,2}, {6,3,2, 6,3,2}, 
            	// Stairwell
            	{6,5,7, 6,5,7}, 
//            	// Tower roof skirt
//            	{2,9,4, 8,9,4}, 
//            	{1,9,5, 1,9,11}, {9,9,5, 9,9,11}, 
//            	{2,9,12, 8,9,12}, 
            	// Tower roof skirt - Dakotah2468
            	{0,9,6, 0,9,10}, {1,9,11, 1,9,11}, {2,9,12, 2,9,12}, {3,9,13, 7,9,13}, {8,9,12, 8,9,12}, {9,9,11, 9,9,11}, {10,9,6, 10,9,10}, 
            	{1,9,5, 1,9,5}, {2,9,4, 2,9,4}, {3,9,3, 7,9,3}, {8,9,4, 8,9,4}, {9,9,5, 9,9,5}, 
            	
            	{3,10,11, 7,10,11}, 
            	{2,10,6, 2,10,10}, {8,10,6, 8,10,10}, 
            	{3,10,5, 7,10,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Lower roof
        		{2,4,0, 2,4,5, 0}, {3,5,0, 3,5,5, 0}, 
        		{8,4,0, 8,4,5, 1}, {7,5,0, 7,5,5, 1}, 
        		{3,4,0, 3,4,0, 1+4}, {5,5,0, 5,5,0, 3+4}, {7,4,0, 7,4,0, 0+4}, 
        		// Lower ceiling
        		{4,4,3, 4,4,5, 1+4}, {4,4,2, 6,4,2, 2+4}, {6,4,3, 6,4,5, 0+4}, 
//        		// Tower roof
//        		{2,9,5, 8,9,5, 2+4}, {2,9,6, 2,9,10, 1+4}, {2,9,11, 8,9,11, 3+4}, {8,9,6, 8,9,10, 0+4}, 
//        		{3,10,6, 7,10,6, 3}, {3,10,10, 7,10,10, 2}, 
//        		{3,10,7, 3,10,9, 0}, {7,10,7, 7,10,9, 1},
//        		{4,11,7, 6,11,7, 3}, {4,11,9, 6,11,9, 2}, 
//        		{4,11,8, 4,11,8, 0}, {6,11,8, 6,11,8, 1}, 
//        		// Tower ceiling
//        		{4,10,7, 6,10,7, 2+4}, {4,10,9, 6,10,9, 3+4}, 
//        		{4,10,8, 4,10,8, 1+4}, {6,10,8, 6,10,8, 0+4}, 
        		// Stairway
        		{4,1,7, 4,1,7, 3}, {4,2,8, 4,2,8, 3}, {5,3,9, 5,3,9, 0}, {6,4,8, 6,4,8, 2}, 
        		
            	// Buttress caps - Dakotah2468
        		{3,0,12, 3,0,12, 2}, {7,0,12, 7,0,12, 2}, 
        		{1,0,10, 1,0,10, 0}, {9,0,10, 9,0,10, 1}, 
        		{1,0,6, 1,0,6, 0}, {9,0,6, 9,0,6, 1}, 
        		
        		{3,4,11, 3,4,11, 2}, {7,4,11, 7,4,11, 2}, 
        		{2,4,10, 2,4,10, 0}, {8,4,10, 8,4,10, 1}, 
        		{2,4,6, 2,4,6, 0}, {8,4,6, 8,4,6, 1}, 
        		
        		{3,7,11, 3,7,11, 2+4}, {7,7,11, 7,7,11, 2+4}, 
        		{2,7,10, 2,7,10, 0+4}, {8,7,10, 8,7,10, 1+4}, 
        		{2,7,6, 2,7,6, 0+4}, {8,7,6, 8,7,6, 1+4}, 
        		{3,7,5, 3,7,5, 3+4}, {7,7,5, 7,7,5, 3+4}, 
        		
        		// Tower roof - Dakotah2468
        		{4,11,10, 4,11,10, 2}, {6,11,10, 6,11,10, 2}, 
        		{3,11,9, 3,11,9, 0}, {7,11,9, 7,11,9, 1}, 
        		{3,11,7, 3,11,7, 0}, {7,11,7, 7,11,7, 1}, 
        		{4,11,6, 4,11,6, 3}, {6,11,6, 6,11,6, 3}, 
        		
        		{5,13,9, 5,13,9, 2}, 
        		{4,13,8, 4,13,8, 0}, {6,13,8, 6,13,8, 1}, 
        		{5,13,7, 5,13,7, 3}, 
        		// Tower ceiling - Dakotah2468
        		{4,10,9, 6,10,9, 3+4}, 
        		{4,10,8, 4,10,8, 1+4}, {6,10,8, 6,10,8, 0+4}, 
        		{4,10,7, 6,10,7, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{5,1,1, 2, 1, 0}, 
            	// Balcony
            	{5,6,6, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{4,6,0, 4,6,5}, {6,6,0, 6,6,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{5,6,0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Left
        		{3,2,3, 3,2,4, (GeneralConfig.useVillageColors? this.townColor2 : 4)}, // Yellow
        		{7,2,3, 7,2,4, (GeneralConfig.useVillageColors? this.townColor2 : 4)}, // Yellow
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwuvwm : new int[][]{
        		// Left
        		{3,7,8, 3,7,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		{3,6,7, 3,6,9, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
            	{3,5,8, 3,5,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		// Right
        		{7,7,8, 7,7,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		{7,6,7, 7,6,9, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
            	{7,5,8, 7,5,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		// Back
        		{5,7,10, 5,7,10, (GeneralConfig.useVillageColors? this.townColor2 : 4)}, // Yellow
        		{4,6,10, 6,6,10, (GeneralConfig.useVillageColors? this.townColor2 : 4)}, // Yellow
            	{5,5,10, 5,5,10, (GeneralConfig.useVillageColors? this.townColor2 : 4)}, // Yellow
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass, uvwuvwm[6], Blocks.stained_glass, uvwuvwm[6], false);
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{5,6,1, 5,6,5, (GeneralConfig.useVillageColors ? this.townColor3 : 13)}, // Green
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
//            		3,  // Oak Sapling
            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{6,2,4, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
//        		{5,2,9, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
        	
        	// Tallow candles which become sitting lanterns if Thc is not available, or upright torches if neither are available
        	int tallowCandleColor = GeneralConfig.useVillageColors ? this.townColor : 0; // White
            blockObject = ModObjects.chooseModLanternBlock(false); Block tallowCandleOrSittingLanternBlock = (Block)blockObject[0]; int tallowCandleOrSittingLanternMeta = (Integer)blockObject[1];
        	Block testBlock = ModObjects.getThaumcraftTallowCandle();
        	if (testBlock!=null)
    		{
        		tallowCandleOrSittingLanternBlock = testBlock;
        		tallowCandleOrSittingLanternMeta = tallowCandleColor;
        	}
        	for (int[] uvwo : new int[][]{
            	{5,2,9}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, tallowCandleOrSittingLanternBlock, tallowCandleOrSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{5,9,8, 5,10,8}, 
            	// Extended because of Dakotah2468 additions
            	{5,11,8, 5,11,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{5,8,8}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{4,0,2, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,2, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,2, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,3, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,3, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,3, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,4, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,4, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,4, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,5, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,5, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,5, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,6, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,6, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,6, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,7, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,7, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,7, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,8, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,8, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,8, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{4,0,9, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{5,0,9, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{6,0,9, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(uvwoc[4], StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwoc[4], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{5,4,0, 2, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
    				{4,3,6, 0, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
    				{5,3,6, 0, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
    				{6,3,6, 0, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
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
    		
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,1,9, 1}, 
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
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
            Block trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{5,1,8}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{4,6,7}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		                  {6,1,9},
            		                  {6,1,8},
            		         {5,1,7}, {6,1,7},
            		{4,1,6}, {5,1,6}, {6,1,6},
            		{4,1,5}, {5,1,5}, {6,1,5},
            		{4,1,4}, {5,1,4}, 
            		{4,1,3}, {5,1,3}, {6,1,3},
            		{4,1,2}, {5,1,2}, {6,1,2},
            		// Stairwell
            		{4,3,9},          {6,4,9}, 
            		// Upstairs
            		{5,6,1}, {5,6,2}, {5,6,3}, {5,6,4}, {5,6,5}, {5,6,6}, {5,6,7}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Plains Bank --- //
	// designed by jss2a98aj

	public static class PlainsBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FF     FF  ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			"  FFFFFFFFF  ",
    			"    FFF      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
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

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{12,0,0},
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

        	
        	// Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stair
        		{5,0,0, 5,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }

    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front platform
    			{4,0,0, 4,0,0}, {6,0,0, 6,0,0}, {4,0,1, 8,0,1}, 
    			// Front wall
    			{2,0,1, 3,3,1}, 
    			{4,1,2, 4,2,2}, {6,1,2, 8,2,2}, {4,3,2, 8,3,2}, 
    			{9,0,1, 10,3,1}, 
    			// Left wall
    			{1,0,2, 1,3,3}, {2,0,4, 2,3,5}, {1,0,6, 1,3,7}, 
    			// Right wall
    			{11,0,2, 11,3,3}, {10,0,4, 10,3,5}, {11,0,6, 11,3,7}, 
    			// Back wall
    			{2,0,8, 3,3,8}, {4,0,7, 8,3,7}, {9,0,8, 10,3,8}, 
    			// Interior
    			{7,0,3, 7,1,5}, {7,2,5, 7,2,5}, {7,3,3, 7,3,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{4,1,0, 4,1,0}, {6,1,0, 6,1,0}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0];
        	for(int[] uvwoo : new int[][]{
        		// u,v,w
        		// Orientation:  0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// isOpen (0=no, 1=yes)
        		{7,1,6, 1, 0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,5,2, 4,5,2}, {4,6,2, 5,6,2}, {6,4,2, 6,5,2}, {7,6,2, 8,6,2}, {8,5,2, 10,5,2}, 
            	// Back wall
            	{2,5,7, 4,5,7}, {4,6,7, 5,6,7}, {6,4,7, 6,5,7}, {7,6,7, 8,6,7}, {8,5,7, 10,5,7}, 
            	// Left wall
            	{2,5,3, 2,5,6}, 
            	// Right wall
            	{10,5,3, 10,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entryway
            	{4,1,1, 4,1,1}, {6,1,1, 6,1,1}, 
            	// Ceiling beams
            	{1,4,2, 1,4,7}, {4,4,2, 4,4,7}, {6,6,2, 6,6,7}, {8,4,2, 8,4,7}, {11,4,2, 11,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Entryway
            	{4,2,0, -1}, {6,2,0, -1}, 
            	// Interior
            	{4,2,3, 0}, {8,2,3, 0}, 
            	{4,2,6, 2}, {8,2,6, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Corner seat
        		{2,1,3, 2,1,3, 3},  
        		// Front counter
        		{4,1,5, 4,1,5, 1+4}, {6,1,5, 6,1,5, 0+4}, 
        		// Ceiling trim
        		{2,3,6, 2,3,6, 2+4}, {10,3,6, 10,3,6, 2+4}, 
        		{2,3,3, 2,3,3, 3+4}, {10,3,3, 10,3,3, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Interior trim
            	{2,3,7, 3,3,7}, {9,3,7, 10,3,7}, 
            	{2,3,2, 3,3,2}, {9,3,2, 10,3,2}, 
            	// Front counter
            	{5,1,5, 5,1,5}, 
            	// Roof
            	{0,4,1, 0,4,8}, 
            	{2,5,1, 2,5,1}, {2,5,8, 2,5,8}, 
            	{4,6,1, 4,6,1}, {4,6,3, 4,6,6}, {4,6,8, 4,6,8}, 
            	{8,6,1, 8,6,1}, {8,6,3, 8,6,6}, {8,6,8, 8,6,8}, 
            	{10,5,1, 10,5,1}, {10,5,8, 10,5,8}, 
            	{12,4,1, 12,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Interior
            	{3,3,5, 6,3,5}, 
            	// Roof
            	{1,5,1, 1,5,8}, {3,6,1, 3,6,8}, {5,7,1, 7,7,8}, {9,6,1, 9,6,8}, {11,5,1, 11,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
        	
        	// Smooth Stone Block
        	blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block smoothStoneBlock = (Block)blockObject[0]; int smoothStoneMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Behind the counter
            	{4,0,6, 7,0,6}, 
            	// Front entrance
            	{5,0,2, 5,0,2}, {4,0,3, 6,0,3}, 
            	
            	{8,0,3, 9,0,6}, {10,0,6, 10,0,6}, {9,0,7, 10,0,7}, 
            	{10,0,3, 10,0,3}, {9,0,2, 10,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], smoothStoneBlock, smoothStoneMeta, smoothStoneBlock, smoothStoneMeta, false);
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{2,0,3, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{3,0,3, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{3,0,2, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{2,0,2, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		
        		{3,0,4, 3, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{4,0,4, 2, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{3,0,5, 0, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{4,0,5, 1, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{5,0,4, 3, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{6,0,4, 2, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{5,0,5, 0, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		{6,0,5, 1, GeneralConfig.useVillageColors ? this.townColor2: 4}, // Yellow
        		
        		{2,0,7, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{3,0,7, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{3,0,6, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{2,0,6, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(uvwoc[4], StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwoc[4], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{3,1,5, 3, 1, 0}, 
            	// Flower planter
            	{7,1,0, 2, 0, 1}, {8,1,0, 2, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{9,1,7, 10,1,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
        	
            // Potted Cactus
            this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, 9, // 9 is cactus
            		10,2,7, structureBB); 
        	
        	
            // Chests: content split across multiple positions
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{10,1,3, 3}, 
            	{10,1,2, 3}, 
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
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te,
    							FunctionsVN.getSplitChestContentCount(chestGenHook, 2, random));
    				}
            	}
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
        		{2,1,2, 2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvws[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvws[0], uvws[1]+1-i, uvws[2], structureBB);
        		}
            }
        	
            
        	// Grass (unaltered)
        	for(int[] uvwuvw : new int[][]{
            	{7,1,1, 8,1,1},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
    		
    		
            // Double-tall plant
        	int[] doublePlantMetas = new int[] {
//        			0, // Sunflower
        			1, // Lilac
//        			2, // Tall grass
//        			3, // Large fern
        			4, // Rose bush
        			5, // Peony
        	};
        	int randomDoublePlantBaseMeta = doublePlantMetas[random.nextInt(doublePlantMetas.length)];
            for (int[] uvw : new int[][]{
        		{7,2,1}, {8,2,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.double_plant, randomDoublePlantBaseMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{4,2,5, 6,2,5}, {7,2,3, 7,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front windows
        		{2,4,2, 3,4,2, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{5,4,2, 5,5,2, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{7,4,2, 7,5,2, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{9,4,2, 10,4,2, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		// Back windows
        		{2,4,7, 3,4,7, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{5,4,7, 5,5,7, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{7,4,7, 7,5,7, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{9,4,7, 10,4,7, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{5,1,2, 2, 1, 1}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, {8,1,6}, {9,1,6}, 
            		{8,1,5}, {9,1,5}, 
            		{8,1,4}, {9,1,4}, 
            		{8,1,3}, {9,1,3}, 
            		{9,1,2}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Painting (2x1)
        		int paintingWidth = 2;
        		EntityPainting.EnumArt[] a_2x1_paintings = new EntityPainting.EnumArt[]{
            			EntityPainting.EnumArt.Pool,
            			EntityPainting.EnumArt.Courbet,
            			EntityPainting.EnumArt.Sea,
            			EntityPainting.EnumArt.Sunset,
            			EntityPainting.EnumArt.Creebet,
            	};
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{10,2,5, 3},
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
                		painting.art = a_2x1_paintings[random.nextInt(a_2x1_paintings.length)];
                    	
                    	world.spawnEntityInWorld(painting);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
	

	// --- Desert Wizard Tower --- //
	// designed by jss2a98aj

	public static class DesertWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FFFFF  ",
    			" FFFFFFF ",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			" FFFFFFF ",
    			"  FFFFF  ",
    			"   FFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertWizardTower() {}

		public DesertWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
        	
        	// Sandstone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front entrance
        		{3,0,0, 0}, {4,0,0, 3}, {5,0,0, 1}, 
        		// Doorway
        		{3,4,1, 1+4}, {5,4,1, 0+4}, 
        		{3,1,1, 1},  {5,1,1, 0}, 
        		// Lower floor buttressing
        		{1,4,7, 1+4}, {2,4,8, 3+4}, {6,4,8, 3+4}, {7,4,7, 0+4}, 
        		{1,4,3, 1+4}, {2,4,2, 2+4}, {6,4,2, 2+4}, {7,4,3, 0+4}, 
        		// Ramparts
        		{0,6,3, 1}, {0,6,5, 1}, {0,6,7, 1}, 
        		{8,6,3, 0}, {8,6,5, 0}, {8,6,7, 0}, 
        		{2,6,1, 2}, {4,6,1, 2}, {6,6,1, 2}, 
        		{2,6,9, 3}, {4,6,9, 3}, {6,6,9, 3}, 
        		// Upper roof buttressing
        		{2,9,6, 1+4}, {3,9,7, 3+4}, {5,9,7, 3+4}, {6,9,6, 0+4}, 
        		{2,9,4, 1+4}, {3,9,3, 2+4}, {5,9,3, 2+4}, {6,9,4, 0+4}, 
        		// Spire
        		{4,11,6, 3}, 
        		{3,11,5, 1}, {5,11,5, 0}, 
        		{4,11,4, 2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
        		this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeSandstoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Perimeter
        		{1,0,2, 1,5,2}, {2,0,1, 2,5,1}, {6,0,1, 6,5,1}, {7,0,2, 7,5,2}, 
        		{1,0,8, 1,5,8}, {2,0,9, 2,5,9}, {6,0,9, 6,5,9}, {7,0,8, 7,5,8}, 
            	{8,0,3, 8,5,3}, {8,0,7, 8,5,7}, 
            	{0,0,3, 0,5,3}, {0,0,7, 0,5,7}, 
            	// Second floor
            	{3,6,8, 3,9,8}, {5,6,8, 5,9,8}, 
            	{7,6,4, 7,9,4}, {7,6,6, 7,9,6}, 
            	{1,6,4, 1,9,4}, {1,6,6, 1,9,6}, 
            	{3,6,2, 3,9,2}, {5,6,2, 5,9,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
        	for(int[] uvwuvw : new int[][]{
        		// Front window
        		{3,0,1, 5,0,1}, {3,5,1, 5,5,1}, 
        		// Back window
        		{3,0,9, 5,0,9}, {3,1,9, 3,1,9}, {5,1,9, 5,1,9}, {3,4,9, 3,4,9}, {5,4,9, 5,4,9}, {3,5,9, 5,5,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
        	for(int[] uvwuvw : new int[][]{
        		// Left window
        		{0,0,4, 0,0,6}, 
        		{0,1,4, 0,1,4}, {0,1,6, 0,1,6}, {0,4,4, 0,4,4}, {0,4,6, 0,4,6}, 
        		{0,5,4, 0,5,6}, 
        		// Right window
        		{8,0,4, 8,0,6}, 
        		{8,1,4, 8,1,4}, {8,1,6, 8,1,6}, {8,4,4, 8,4,4}, {8,4,6, 8,4,6},
        		{8,5,4, 8,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
        	
            
        	// Smooth Sandstone
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Lower ceiling
        		{1,5,7, 1,5,7}, {2,5,8, 2,5,8}, {6,5,8, 6,5,8}, {7,5,7, 7,5,7}, 
        		{1,5,3, 1,5,3}, {2,5,2, 2,5,2}, {6,5,2, 6,5,2}, {7,5,3, 7,5,3}, 
        		// Upper ceiling
        		{3,10,4, 5,10,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
        	
        	
        	// Smooth Sandstone Slab (lower)
        	Object[] tryObject = ModObjects.chooseModSmoothSandstoneSlab(false, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)tryObject[0], (Integer)tryObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabLowerBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabLowerMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{3,10,7, 5,10,7}, 
        		{2,10,4, 2,10,6}, {6,10,4, 6,10,6}, 
        		{3,10,3, 5,10,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabLowerBlock, biomeSmoothSandstoneSlabLowerMeta, biomeSmoothSandstoneSlabLowerBlock, biomeSmoothSandstoneSlabLowerMeta, false);	
            }
        	
        	
        	// Smooth Sandstone Slab (upper)
        	tryObject = ModObjects.chooseModSmoothSandstoneSlab(true, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)tryObject[0], (Integer)tryObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabUpperBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabUpperMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{2,9,7, 2,9,7}, {6,9,7, 6,9,7}, 
        		{2,9,3, 2,9,3}, {6,9,3, 6,9,3}, 
        		
        		{1,9,5, 1,9,5}, {7,9,5, 7,9,5}, 
        		{4,9,2, 4,9,2}, {4,9,8, 4,9,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabUpperBlock, biomeSmoothSandstoneSlabUpperMeta, biomeSmoothSandstoneSlabUpperBlock, biomeSmoothSandstoneSlabUpperMeta, false);	
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Left window
        		{0,1,5, 0,1,5, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{0,2,4, 0,3,4, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{0,2,6, 0,3,6, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{0,4,5, 0,4,5, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{0,2,5, 0,3,5, (GeneralConfig.useVillageColors? this.townColor5 : 3)}, // Light Blue
        		// Right window
        		{8,1,5, 8,1,5, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{8,2,4, 8,3,4, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{8,2,6, 8,3,6, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{8,4,5, 8,4,5, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{8,2,5, 8,3,5, (GeneralConfig.useVillageColors? this.townColor5 : 3)}, // Light Blue
        		// Back window
        		{3,2,9, 3,3,9, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
        		{5,2,9, 5,3,9, (GeneralConfig.useVillageColors? this.townColor3 : 13)}, // Green
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
        	
        	
            // Terracotta
        	for (int[] uvwuvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Downstairs floor
        		{2,0,2, 3,0,2}, {3,0,3, 5,0,3}, {5,0,2, 6,0,2}, 
        		{1,0,3, 1,0,4}, {2,0,4, 2,0,6}, {1,0,6, 1,0,7}, 
        		{4,0,5, 4,0,5}, {3,0,4, 3,0,4}, {3,0,6, 3,0,6}, {5,0,4, 5,0,4}, {5,0,6, 5,0,6}, 
        		{7,0,3, 7,0,4}, {6,0,4, 6,0,6}, {7,0,6, 7,0,7}, 
        		{2,0,8, 3,0,8}, {3,0,7, 5,0,7}, {5,0,8, 6,0,8}, 
        		// Upstairs floor
        		{3,5,8, 3,5,8}, {5,5,8, 5,5,8}, 
        		{2,5,7, 2,5,7}, {4,5,7, 4,5,7}, {6,5,7, 6,5,7}, 
        		{1,5,6, 1,5,7}, {3,5,6, 5,5,6}, {7,5,6, 7,5,6}, 
        		{1,5,5, 3,5,5}, {5,5,5, 7,5,5}, 
        		{1,5,4, 1,5,4}, {3,5,4, 5,5,4}, {7,5,4, 7,5,4}, 
        		{2,5,3, 2,5,3}, {4,5,3, 4,5,3}, {6,5,3, 6,5,3}, 
        		{3,5,2, 5,5,2}, 
        		// Back wall
        		{4,1,9, 4,1,9}, {4,4,9, 4,4,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.hardened_clay, 0, Blocks.hardened_clay, 0, false);	
            }
        	
        	
            // Stained Terracotta
        	for (int[] uvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Downstairs floor
        		{4,0,8}, 
        		{2,0,7}, {6,0,7}, 
        		{4,0,6}, 
        		{1,0,5}, {3,0,5}, {5,0,5}, {7,0,5}, 
        		{4,0,4}, 
        		{2,0,3}, {6,0,3}, 
        		{4,0,2}, 
        		// Upstairs floor
        		{3,5,7}, {5,5,7}, 
        		{2,5,6}, {6,5,6}, 
        		{4,5,5}, 
        		{2,5,4}, {6,5,4}, 
        		{3,5,3}, {5,5,3}, 
        		// Back wall
        		{4,2,9}, {4,3,9}, 
        		})
            {
        		// Cyan
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, (GeneralConfig.useVillageColors ? this.townColor4 : 9), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{4,1,8, 4,5,8, 2}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{1,3,7}, {2,3,8}, {6,3,8}, {7,3,7}, 
        		                  {6,1,8}, {7,1,7},
                {1,3,3}, {7,3,3}, 
                {1,1,3}, {7,1,3}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,8, 2}, 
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
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
    		Block trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{1,1,7}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{6,2,8}, 
            		{1,2,3}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
    		
    		
    		// Arcane Stone Bricks
    		Block arcaneStoneBrickBlock = Blocks.stonebrick; int arcaneStoneBrickMeta = 0;
    		trymodblock = Block.getBlockFromName(ModObjects.blockCosmeticSolid_Thc); // Meta 7 for Arcane Stone Bricks
			if (trymodblock != null) {arcaneStoneBrickBlock = trymodblock; arcaneStoneBrickMeta = 7;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,6,6}, {5,6,6}, 
        		{3,6,4}, {5,6,4}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneStoneBrickBlock, arcaneStoneBrickMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Arcane Stone Block
    		blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block arcaneStoneBlockBlock = (Block)blockObject[0]; int arcaneStoneBlockMeta = (Integer)blockObject[1];
    		trymodblock = Block.getBlockFromName(ModObjects.blockCosmeticSolid_Thc); // Meta 6 for Arcane Stone Block
			if (trymodblock != null) {arcaneStoneBlockBlock = trymodblock; arcaneStoneBlockMeta = 6;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,7,6}, {5,7,6}, 
        		{3,7,4}, {5,7,4},  
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneStoneBlockBlock, arcaneStoneBlockMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Arcane Pedestal
    		blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block arcanePedestalBlock = (Block)blockObject[0]; int arcanePedestalMeta = (Integer)blockObject[1];
    		trymodblock = Block.getBlockFromName(ModObjects.blockStoneDevice_Thc); // Meta 1 for Arcane Pedestal
			if (trymodblock != null) {arcanePedestalBlock = trymodblock; arcanePedestalMeta = 1;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
    			{4,6,7}, 
    			{2,6,5}, {4,6,5}, {6,6,5}, 
    			{4,6,3}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcanePedestalBlock, arcanePedestalMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
//            		9,  // Cactus
            		10, // Dead Bush
//            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{7,2,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{4,4,5, 4,4,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{4,9,5}, 
            	{4,3,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{4,9,9, 0, 1, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
    				{0,9,5, 3, 1, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
    				{8,9,5, 1, 1, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
    				{4,9,1, 2, 1, GeneralConfig.useVillageColors ? this.townColor4 : 9}, // Cyan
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
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		                  {3,1,7}, {4,1,7}, {5,1,7}, 
            		         {2,1,6}, {3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, 
            		{1,1,5}, {2,1,5}, {3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, 
            		{1,1,4}, {2,1,4}, {3,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4}, 
            		{1,1,3}, {2,1,3}, {3,1,3}, {4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, 
            		         {2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, 
            		         {2,1,1}, {3,1,1}, {4,1,1}, {5,1,1}, {6,1,1}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Desert Bank --- //
	// designed by AstroTibs

	public static class DesertBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 0;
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
            
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Exterior frame
        		{1,0,7, 1,3,7}, {10,0,7, 10,3,7}, 
        		{1,0,2, 1,5,2}, {10,0,2, 10,5,2}, 
            	// Interior pole
        		{8,1,5, 8,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
        	for(int[] uvwuvw : new int[][]{
        		// Front
        		{1,6,2, 10,6,2}, 
        		// Back
        		{1,4,7, 10,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{10,0,3, 10,0,6}, 
        		{1,0,3, 1,0,6}, 
        		{2,0,2, 4,0,2}, {7,0,2, 9,0,2}, 
        		{2,0,7, 9,0,7}, 
        		// Exterior roof
        		{1,6,3, 1,6,3}, {1,5,5, 1,5,5}, 
        		{10,6,3, 10,6,3}, {10,5,5, 10,5,5}, 
        		// Wall tops
        		{4,6,3, 4,6,3}, {4,5,5, 4,5,5}, 
        		// Top of pole
        		{8,5,5, 8,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
            // Sandstone slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 1+8, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneSlabTopBlock = (Block)blockObject[0]; int biomeSandstoneSlabTopMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{2,5,5, 3,5,5}, {5,5,5, 9,5,5}, 
        		{2,6,3, 3,6,3}, {5,6,3, 9,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneSlabTopBlock, biomeSandstoneSlabTopMeta, biomeSandstoneSlabTopBlock, biomeSandstoneSlabTopMeta, false);	
    			this.coordsCobblestoneSlabTop = FunctionsVN.addRangeOfCoordinates(biomeSandstoneSlabTopBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvwuvw, biomeSandstoneSlabTopMeta);
            }
        	
        	
            // Sandstone slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 1, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneSlabBottomBlock = (Block)blockObject[0]; int biomeSandstoneSlabBottomMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{1,5,6, 10,5,6}, 
        		{1,6,4, 10,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneSlabBottomBlock, biomeSandstoneSlabBottomMeta, biomeSandstoneSlabBottomBlock, biomeSandstoneSlabBottomMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeSandstoneSlabBottomBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw, biomeSandstoneSlabBottomMeta);
            }
            
        	
        	// Smooth Sandstone, part 1
        	if (ModObjects.chooseModSmoothSandstoneStairs(this.materialType==MaterialType.MESA)==null) {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone_stairs, 0, this.materialType, this.biome, this.disallowModSubs);} else {blockObject = StructureVillageVN.getBiomeSpecificBlockObject(ModObjects.chooseModSmoothSandstoneStairs(this.materialType==MaterialType.MESA), 0, this.materialType, this.biome, this.disallowModSubs);} Block biomeSmoothSandstoneStairsBlock = (Block)blockObject[0];
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Right wall
        		{10,1,3, 10,4,6}, {10,5,3, 10,5,4}, 
        		// Front wall
        		{2,1,2, 2,5,2}, 
        		{3,1,2, 3,1,2}, {3,3,2, 3,3,2}, 
        		{4,1,2, 4,5,2}, 
        		{5,3,2, 5,3,2}, 
        		{6,3,2, 6,5,2}, 
        		{7,1,2, 7,5,2}, 
        		{8,1,2, 8,1,2}, {8,3,2, 8,4,2}, 
        		{9,1,2, 9,5,2}, 
        		// Upstairs room separator
        		{4,4,3, 4,5,4}, {4,4,5, 4,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
        	
        	
        	// Smooth Sandstone Stairs
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Downstairs counter 
        		{4,1,3, 4,1,5, 1+4}, 
        		// Upstairs table
        		{2,4,4, 2,4,4, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeSmoothSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeSmoothSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
        	
        	// Wood planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Entry
        		{1,0,1, 10,0,1}, 
        		{1,0,0, 4,0,0}, {7,0,0, 10,0,0}, 
        		// Floor
        		{5,0,2, 6,0,2}, {2,0,3, 9,0,6}, 
        		// Ceiling beam
        		{4,3,3, 4,3,6}, 
        		// Balcony
        		{1,3,0, 1,3,0}, {4,3,0, 4,3,0}, {7,3,0, 7,3,0}, {10,3,0, 10,3,0}, 
        		// Roof decoration
        		{4,7,2, 4,7,2}, {7,7,2, 7,7,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{5,0,0, 3}, {6,0,0, 3}, 
        		// Balcony
        		{1,3,1, 2+4},                                                         {10,3,1, 2+4}, 
        		{2,3,0, 1+4}, {3,3,0, 0+4}, {5,3,0, 1+4}, {6,3,0, 0+4}, {8,3,0, 1+4}, {9,3,0, 0+4}, 
        		// Roof decoration
        		
        		{4,7,3, 2}, {5,7,3, 2}, {6,7,3, 2}, {7,7,3, 2}, 
        		{3,7,2, 1}, {5,7,2, 3}, {6,7,2, 3}, {8,7,2, 0}, 
        		{4,8,2, 0}, {5,8,2, 3+4}, {6,8,2, 3+4}, {7,8,2, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{2,3,1, 9,3,1}, 
            	// Lower ceiling
            	{2,3,3, 2,3,3}, {2,3,5, 2,3,6}, 
            	{3,3,3, 3,3,6}, 
            	{5,3,3, 7,3,6}, 
            	{8,3,3, 8,3,4}, 
            	// Spiral staircase
            	{9,1,6, 9,1,6}, {9,2,4, 9,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Spiral staircase
            	{8,1,6, 8,1,6}, {9,2,5, 9,2,5}, {9,3,3, 9,3,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Entry posts
        		{1,1,0, 1,2,0}, {4,1,0, 4,2,0}, {7,1,0, 7,2,0}, {10,1,0, 10,2,0}, 
        		// Balcony railing
        		{1,4,1, 1,4,1}, {1,4,0, 10,4,0}, {10,4,1, 10,4,1}, 
        		// Upstairs
        		{8,4,4, 8,4,4}, {7,4,5, 7,4,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Front windows
            	{3,2,2, 0, 0, 1}, {8,2,2, 0, 0, 1}, {8,5,2, 0, 0, 1}, 
            	// Counter
            	{4,1,6, 0, 1, 0}, 
            	// Ceiling
            	{2,3,4, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Downstairs
            	{4,2,3, 0}, {7,2,3, 0}, 
            	{8,2,6, 0}, 
            	// Upstairs
            	{9,5,4, 3}, {5,5,4, 1}, 
            	{2,5,3, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Entry
            	{5,1,2, 2, 1, 1}, {6,1,2, 2, 1, 0}, 
            	// Upstairs
            	{5,4,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
            // Potted Cactus
            this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, 9, // 9 is cactus
            		2,5,4, structureBB);
            
        	
        	// Smooth Sandstone, part 2
        	for(int[] uvwuvw : new int[][]{
        		// Left wall
        		{1,1,3, 1,4,6}, {1,5,3, 1,5,4}, 
        		// Back wall
        		{2,1,7, 9,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
            
            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Downstairs
            	{4,2,6, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Chests: content split across multiple positions
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,4,6, 2}, 
            	{3,4,6, 2}, 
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
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te,
    							FunctionsVN.getSplitChestContentCount(chestGenHook, 2, random));
    				}
            	}
            }
        	
            
            // Iron door
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,4,2, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.iron_door, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
        	// Lever
        	for(int[] uvwop : new int[][]{ 
        		// u, v, w, orientation, isPulledDown (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{2,4,3, 0, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwop[3], this.coordBaseMode) + (uvwop[4]==1 ? 8 : 0), uvwop[0],uvwop[1],uvwop[2], structureBB);
            }
    		
    		
    		// Cobweb
    		for(int[] uvwo : new int[][]{
    			{5,4,6}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.web, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
    		
    		
    		// Head
    		for(int[] uvwoh : new int[][]{
    			// Orientation:
    			// 0 = forward (away from you)
    			// 4 = rightward
    			// 8 = backward (towards you)
    			// 12 = leftward
    			
    			// Head type
    			// 0 = Skull
    			// 1 = Wither Skull
    			// 2 = Zombie
    			// 3 = Steve
    			// 4 = Creeper
    			{6,4,6, 9, 0}, 
    			})
    		{
    			int headX = this.getXWithOffset(uvwoh[0], uvwoh[2]);
                int headY = this.getYWithOffset(uvwoh[1]);
                int headZ = this.getZWithOffset(uvwoh[0], uvwoh[2]);
        		
                // Set the head down
                world.setBlock(headX, headY, headZ, Blocks.skull, 1, 2); // Meta seems to need to be 1
                
                // Obtain the Tile Entity and assign the orientation
                TileEntity tileEntity = world.getTileEntity(headX, headY, headZ);
        		if (tileEntity==null) {tileEntity = new TileEntitySkull();}
                
        		NBTTagCompound NBTTagCompound = new NBTTagCompound();
        		tileEntity.writeToNBT(NBTTagCompound);
        		// Set the information here. May be redundant, but better safe than sorry
        		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_Skull);
        		NBTTagCompound.setByte(Reference.KEY_Rot, (byte) StructureVillageVN.getSignRotationMeta((uvwoh[3]+8)%16, this.coordBaseMode, false));
        		NBTTagCompound.setByte(Reference.KEY_SkullType, (byte) uvwoh[4]);
        		NBTTagCompound.setInteger(Reference.KEY_x, headX);
        		NBTTagCompound.setInteger(Reference.KEY_y, headY);
        		NBTTagCompound.setInteger(Reference.KEY_z, headZ);
        		
        		tileEntity.readFromNBT(NBTTagCompound);
        		
        		world.setTileEntity(headX, headY, headZ, tileEntity);
    		}
        	
        	
        	// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Side of building
    			{0,0,4, 3, -1, 0}, 
    			{0,0,5, 3, -1, 0},
    			{0,1,5, 3, -1, 0}, 
    			{0,0,6, 3, -1, 1}, 
    			// Front porch
    			{9,1,1, 2, -1, 0}, 
            })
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
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{2,1,6}, {3,1,6}, 
            		{2,1,5}, {3,1,5}, 
            		{2,1,4}, {3,1,4}, 
            		{2,1,3}, {3,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
	

	// --- Taiga Wizard Tower --- //
	// designed by AstroTibs and jss2a98aj

	public static class TaigaWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"     FFF   ",
    			" FFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFF ",
    			" FFFFPPPFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 29;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaWizardTower() {}

		public TaigaWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		
    		
    		// Cobblestone, part 1
    		for(int[] uvwuvw : new int[][]{
    			// Lava basin 
    			{5,0,3, 7,0,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,1,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Cobblestone, part 2
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{5,1,7, 7,1,7}, 
    			{4,1,6, 8,1,6}, 
    			{3,1,5, 9,1,5}, 
    			{3,1,4, 5,1,4}, {7,1,4, 9,1,4}, 
    			{3,1,3, 9,1,3}, 
    			{4,1,2, 8,1,2}, 
    			{5,1,1, 7,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	{4,2,0, 4,2,0}, {8,2,0, 8,2,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Corner columns
    			{4,2,6, 4,23,6}, {8,2,6, 8,23,6}, 
    			{4,2,2, 4,23,2}, {8,2,2, 8,23,2}, 
    			// Front wall
    			{5,2,1, 5,23,1}, 
    			{6,4,1, 6,8,1}, {6,11,1, 6,17,1}, {6,20,1, 6,23,1}, 
    			{7,2,1, 7,23,1}, 
    			// Left wall
    			{3,2,3, 3,23,3}, 
    			{3,2,4, 3,8,4}, {3,11,4, 3,17,4}, {3,20,4, 3,23,4}, 
    			{3,2,5, 3,23,5}, 
    			// Right wall
    			{9,2,3, 9,23,3}, 
    			{9,2,4, 9,8,4}, {9,11,4, 9,17,4}, {9,20,4, 9,23,4}, 
    			{9,2,5, 9,23,5}, 
    			// Back wall
    			{5,2,7, 5,23,7}, 
    			{6,2,7, 6,8,7}, {6,11,7, 6,17,7}, {6,20,7, 6,23,7}, 
    			{7,2,7, 7,23,7}, 
    			// Interior wall belts
    			{5,8,2, 7,10,2}, {4,8,3, 4,10,5}, {8,8,3, 8,10,5}, {5,8,6, 7,10,6}, 
    			{5,16,2, 7,16,2}, {4,16,3, 4,16,5}, {8,16,3, 8,16,5}, {5,16,6, 7,16,6}, 
    			// Ceiling
    			{5,24,2, 7,24,2}, {4,24,3, 4,24,5}, {8,24,3, 8,24,5}, {5,24,6, 7,24,6}, 
    			{6,25,4, 6,25,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Windows
    			{6,18,1, 3}, {6,19,1, 3+4}, {3,18,4, 0}, {3,19,4, 0+4}, {6,18,7, 2}, {6,19,7, 2+4}, {9,18,4, 1}, {9,19,4, 1+4}, 
    			{6,9,1, 3}, {6,10,1, 3+4}, {3,9,4, 0}, {3,10,4, 0+4}, {6,9,7, 2}, {6,10,7, 2+4}, {9,9,4, 1}, {9,10,4, 1+4}, 
    			// Exterior accents
    			{6,8,0, 3+4}, {2,8,4, 0+4}, {6,8,8, 2+4}, {10,8,4, 1+4}, 
    			{6,17,0, 3+4}, {2,17,4, 0+4}, {6,17,8, 2+4}, {10,17,4, 1+4}, 
    			// Ceiling
    			{5,24,5, 3+4}, {6,24,5, 3+4}, {7,24,5, 3+4}, 
    			{5,24,4, 1+4},                {7,24,4, 0+4}, 
    			{5,24,3, 2+4}, {6,24,3, 2+4}, {7,24,3, 2+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
    		
    		
    		// Stripped logs (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{4,2,4, 4,15,4}, {4,17,4, 4,23,4}, 
    			{8,2,4, 8,15,4}, {8,17,4, 8,23,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{4,6,3, 4,6,3}, {4,6,5, 4,6,5}, {8,6,3, 8,6,3}, {8,6,5, 8,6,5}, 
            	{4,6,3, 4,6,3}, {4,6,5, 4,6,5}, {8,6,3, 8,6,3}, {8,6,5, 8,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Wood with bark on all sides
        	blockObject = ModObjects.chooseModBarkBlock(biomeLogVertBlock, biomeLogVertMeta); Block biomeWoodBlock = (Block)blockObject[0]; int biomeWoodMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Roof
            	{6,28,4, 6,28,4}, 
            	
            	{5,27,4, 7,27,4}, {6,27,3, 6,27,3}, {6,27,5, 6,27,5}, 
            	
            	{5,26,3, 7,26,5}, 
            	{5,26,2, 5,26,2}, {7,26,2, 7,26,2}, {5,26,6, 5,26,6}, {7,26,6, 7,26,6}, 
            	{4,26,3, 4,26,3}, {4,26,5, 4,26,5}, {8,26,3, 8,26,3}, {8,26,5, 8,26,5}, 
            	
            	{4,25,7, 4,25,7}, {8,25,7, 8,25,7}, 
            	{3,25,6, 9,25,6}, 
            	{4,25,5, 8,25,5}, 
            	{4,25,4, 5,25,4}, {7,25,4, 8,25,4}, 
            	{4,25,3, 8,25,3}, 
            	{3,25,2, 9,25,2}, 
            	{4,25,1, 4,25,1}, {8,25,1, 8,25,1}, 
            	
            	{4,24,8, 4,24,8}, {8,24,8, 8,24,8}, 
            	{3,24,7, 9,24,7}, 
            	{2,24,6, 4,24,6}, {8,24,6, 10,24,6}, 
            	{3,24,3, 3,24,5}, {9,24,3, 9,24,5}, 
            	{2,24,2, 4,24,2}, {8,24,2, 10,24,2}, 
            	{3,24,1, 9,24,1}, 
            	{4,24,0, 4,24,0}, {8,24,0, 8,24,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodBlock, biomeWoodMeta, biomeWoodBlock, biomeWoodMeta, false);
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2!=0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{5,24,0, 7,24,0}, {5,25,1, 7,25,1}, {6,26,2, 6,26,2}, 
    			{5,24,8, 7,24,8}, {5,25,7, 7,25,7}, {6,26,6, 6,26,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Logs (Along)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{2,24,3, 2,24,5}, {3,25,3, 3,25,5}, {4,26,4, 4,26,4}, 
            	{10,24,3, 10,24,5}, {9,25,3, 9,25,5}, {8,26,4, 8,26,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		// Left wall
            	{4,15,3}, 
            	{4,14,3}, 
            	{4,12,3}, 
            	{4,2,3}, {4,3,3}, {4,2,5}, 
            	// Right wall
            	{8,15,3}, {8,15,5}, 
            	{8,14,5}, 
            	{8,12,3}, 
            	// Front wall
            	{5,15,2}, 
            	{5,13,2}, 
            	{5,12,2}, 
            	{7,4,2}, 
            	{5,3,2}, {7,3,2}, 
            	{5,2,2}, {7,2,2}, 
            	// Back wall
            	{6,17,6}, 
            	{5,15,6}, 
            	{5,14,6}, 
            	{6,12,6}, {7,12,6}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{2,6,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Interior
        		// Back wall
        		{7,15,6, 1+4}, 
        		{7,14,6, 1+4}, 
        		{7,13,6, 1+4}, 
        		{7,11,6, 1+4}, 
        		{5,2,6, 1+4}, {7,2,6, 0+4}, 
        		// Front wall
        		{6,15,2, 0+4}, 
        		{6,14,2, 0+4}, 
        		{6,13,2, 0+4}, 
        		{6,12,2, 0+4}, 
        		
        		// Shelves
        		{6,9,3, 2+4}, 
        		{7,14,3, 3+4}, 
        		
        		// Exterior
        		{5,21,8, 2}, {6,21,8, 2}, {7,21,8, 2}, 
        		{10,21,3, 1}, {10,21,4, 1}, {10,21,5, 1}, 
        		{2,21,3, 0}, {2,21,4, 0}, {2,21,5, 0}, 
        		{5,21,0, 3}, {6,21,0, 3}, {7,21,0, 3}, 
        		// Lower awning
        		{2,6,5, 2}, 
        		{1,6,3, 0}, {1,6,4, 0}, {1,6,5, 0}, 
        		{2,6,3, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Back wall
            	          {6,15,6}, 
            	          {6,14,6}, 
            	{5,13,6}, {6,13,6}, 
            	{5,12,6}, 
            	{5,11,6}, {6,11,6}, 
            	{5,10,5}, {6,10,5}, 
            	{6,2,6}, 
            	// Left wall
            	          {4,15,5}, 
            	{5,14,3}, {4,14,5}, 
            	          {4,13,5},
            	{5,12,3}, {4,12,5}, 
            	{4,11,3}, {4,11,5}, 
            	// Right wall
            	          {8,14,3}, 
            	{8,13,5}, {8,13,3}, {7,13,3}, 
            	{8,12,5}, 
            	{8,11,5}, {8,11,3}, 
            	{8,2,5}, 
            	// Front wall
            	                    {7,15,2}, 
            	{5,14,2}, {5,14,3}, {7,14,2}, 
            	                    {7,13,2}, {7,13,3}, 
            	                    {7,12,2}, 
            	{5,11,2}, {6,11,2}, {7,11,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Back wall
            	{6,8,5}, 
            	{5,5,6}, {7,5,6}, 
            	{5,4,6}, {7,4,6}, 
            	{6,4,2}, 
            	// Right wall
            	{8,5,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Hay awning
            	{2,5,3, 2,5,3}, {2,5,5, 2,5,5}, 
            	// Chandelier
            	{6,21,4, 6,23,4}, 
            	{5,21,3, 7,21,3}, 
            	{5,21,5, 7,21,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Front wall
            	{5,19,0, 2, 0, 1}, {7,19,0, 2, 0, 1}, 
            	{5,18,0, 2, 1, 1}, {7,18,0, 2, 1, 1}, 
            	{5,10,0, 2, 0, 1}, {7,10,0, 2, 0, 1}, 
            	{5,9,0, 2, 1, 1}, {7,9,0, 2, 1, 1},
            	// Left wall
            	{2,19,3, 3, 1, 1}, {2,19,5, 3, 1, 1}, 
            	{2,18,3, 3, 1, 1}, {2,18,5, 3, 1, 1}, 
            	{2,10,3, 3, 1, 1}, {2,10,5, 3, 1, 1}, 
            	{2,9,3, 3, 1, 1}, {2,9,5, 3, 1, 1}, 
            	// Right wall
            	{10,19,3, 1, 1, 1}, {10,19,5, 1, 1, 1}, 
            	{10,18,3, 1, 1, 1}, {10,18,5, 1, 1, 1}, 
            	{10,10,3, 1, 1, 1}, {10,10,5, 1, 1, 1}, 
            	{10,9,3, 1, 1, 1}, {10,9,5, 1, 1, 1}, 
            	// Back wall
            	{5,19,8, 0, 0, 1}, {7,19,8, 0, 0, 1}, 
            	{5,18,8, 0, 1, 1}, {7,18,8, 0, 1, 1}, 
            	{5,10,8, 0, 0, 1}, {7,10,8, 0, 0, 1}, 
            	{5,9,8, 0, 1, 1}, {7,9,8, 0, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{4,3,0, -1}, {8,3,0, -1}, 
            	// Interior
            	{5,21,4, 1}, {7,21,4, 3}, 
            	{5,11,4, 1}, {7,11,4, 3}, 
            	{5,4,4, 1}, {7,4,4, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Crucible
            Block crucibleBlock = Blocks.cauldron;
            int crucibleMeta = 3; // Filled cauldron
    		Block trymodblock = Block.getBlockFromName(ModObjects.blockMetalDevice_Thc); // Meta 0 for Crucible
    		boolean crucibleValid = trymodblock != null;
			if (crucibleValid) {crucibleBlock = trymodblock; crucibleMeta = 0;}
        	for (int[] uvw : new int[][]{
        		{6,2,4}, 
        		})
            {
        		if (crucibleValid)
        		{
        			int posX = this.getXWithOffset(uvw[0], uvw[2]);
                    int posY = this.getYWithOffset(uvw[1]);
                    int posZ = this.getZWithOffset(uvw[0], uvw[2]);
            		
                    // Set the block down
                    world.setBlock(posX, posY, posZ, crucibleBlock, crucibleMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_Aspects, new NBTTagCompound());
            		NBTTagCompound.setInteger(Reference.KEY_Amount, 1000);
            		NBTTagCompound.setString(Reference.KEY_FluidName, Reference.KEY_water);
            		NBTTagCompound.setShort(Reference.KEY_Heat, (short) 200);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_TileCrucible);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
        		}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, crucibleBlock, crucibleMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{6,10,3}, {6,11,5}, {5,13,3}, {7,15,3}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
        	
        	
        	// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
    			
    			// Front wall
    			                    {6,18,2, 0, -1, 0}, 
    			{5,17,2, 0, -1, 0}, {6,17,2, 0, -1, 0}, {7,17,2, 0, -1, 1},
    			// Left wall
    			{4,18,3, 1, -1, 0}, 
    			{4,17,3, 1, -1, 0}, 
    			// Right wall
    			{8,18,5, 3, -1, 0}, 
    			{8,17,5, 3, -1, 0}, {8,17,3, 3, -1, 0}, 
    			// Back wall
    			{7,18,6, 2, -1, 0}, 
    			{7,17,6, 2, -1, 0}, 
            })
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
    		
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	boolean frogInChest = (world.getSeed() + FunctionsVN.getUniqueLongForXYZ(this.boundingBox.minX, this.boundingBox.minY, this.boundingBox.minZ))%2 == 0;
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{6,18,6, 2}, 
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
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (TileEntityChest)te, chestGenHook.getCount(random));
                    	
                    	// Add raw frog sometimes
                    	if (frogInChest)
                    	{
                    		chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER_MIS_HOP);
                    		if (chestGenHook.getItems(random).length > 0)
                    		{
                    			WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (TileEntityChest)te, chestGenHook.getCount(random));
                    		}
                    	}
    				}
            	}
            }
        	
        	
        	// Chains
        	blockObject = ModObjects.chooseModChainObject();
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{6,24,4, 6,24,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	
        	
        	// Harvestcraft candles which become sitting lanterns if HC is not available, or upright torches if neither are available
        	Block candleOrLanternOrTorchBlock = ModObjects.substituteTorchWithHarvestcraftCandle(Blocks.torch, 0);
        	int candleOrLanternOrTorchMeta = StructureVillageVN.getTorchRotationMeta(-1, this.coordBaseMode);
        	if (candleOrLanternOrTorchBlock==Blocks.torch)
        	{
        		blockObject = ModObjects.chooseModLanternBlock(false); candleOrLanternOrTorchBlock = (Block)blockObject[0]; candleOrLanternOrTorchMeta = (Integer)blockObject[1];
        	}
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{5,22,5}, {7,22,5}, 
        		{5,22,3}, {7,22,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, candleOrLanternOrTorchBlock, candleOrLanternOrTorchMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{6,2,1, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
    		
    		
    		// Hay bales
    		for(int[] uvw : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			{2,3,4, 0}, 
    			{2,2,4, 0}, {2,2,5, 0}, 
    			{1,2,4, 2}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, uvw[3]==0 ? 0 : 4 + (uvw[3]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Logs (Vertical)
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,2,1, 2,5,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Smooth Stone Slab (Bottom)
            for(int[] uvw : new int[][]{
            	// Roof trim
            	{2,6,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	

            // Ferns
            for (int[] uvws : new int[][]{ // s is size: 0=Fern, 1=Large Fern
            	{1,2,2, 0}, {3,2,6, 0}, {4,2,1, 0}, {8,2,1, 0}, {9,2,1, 1}, 
            })
            {
    			if (uvws[3]==0) // Fern
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 2, uvws[0], uvws[1], uvws[2], structureBB);
    			}
    			else // Large Fern
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 3, uvws[0], uvws[1], uvws[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvws[0], uvws[1]+1, uvws[2], structureBB);
    			}
            }
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				{2,5,0, 2, 10}, // Purple
    				{1,5,1, 3, 10}, // Purple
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
            	
            	// Entity positions
            	int[][] entity_pos = new int[][] {
            		{5,2,5}, {6,2,5}, {7,2,5}, 
            		{5,2,4},          {7,2,4}, 
            		{5,2,3}, {6,2,3}, {7,2,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	// Convert to ArrayList so you can shuffle it
            	ArrayList<int[]> entityPosList = new ArrayList<int[]>();
            	for (int[] array : entity_pos) {entityPosList.add(array);}
            	Collections.shuffle(entityPosList);
            	
            	
            	int[] chosenPos = entityPosList.get(0);
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                // Forgg
                if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1 && !frogInChest)
            	{
                	int[] uvw = entityPosList.get(1);
                	
                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, AnimalType.FROG, this.materialType==MaterialType.MUSHROOM);
	            	if (animal != null)
	            	{
		            	animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
	                    world.spawnEntityInWorld(animal);	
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Taiga Bank --- //
	// designed by HazelBiter and AstroTibs

	public static class TaigaBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   FFFFFF ",
    			"  FFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			"F FFFFFFFF",
    			"   FFFFPF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 1;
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

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{0,1,1}, 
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{6,2,0, 6,2,0}, {8,2,0, 8,2,0}, 
            	// Windows
            	{4,2,1, 5,2,1}, {3,2,3, 3,3,3}, {8,2,3, 8,3,3}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{6,3,0, -1}, {8,3,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,0,5, 3,4,5}, {8,0,5, 8,4,5}, 
            	{3,0,1, 3,3,1}, {8,0,1, 8,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
            
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{2,4,1, 9,4,1}, {2,5,2, 9,5,2}, {2,6,3, 9,6,4}, {2,5,5, 9,5,5}, {2,4,6, 9,4,6}, {2,3,7, 9,3,7}, {2,2,8, 9,2,8}, {3,1,8, 8,1,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{4,0,2, 7,0,5}, 
    			// Front wall
    			{4,0,1, 5,1,1}, {6,0,1, 6,2,1}, {7,0,1, 7,0,1}, {4,3,1, 7,3,1}, 
    			// Left wall
    			{3,0,2, 3,1,4}, {3,2,2, 3,4,2}, {3,2,4, 3,3,4}, {3,4,3, 3,5,4}, 
    			// Right wall
    			{8,0,2, 8,1,4}, {8,2,2, 8,4,2}, {8,2,4, 8,3,4}, {8,4,3, 8,5,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{4,3,5, 1}, 
            	{7,3,5, 3}, 
            	{7,3,2, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Vault floor
    			{3,0,6, 8,0,8}, 
    			// Vault walls
    			{3,1,6, 3,2,7}, {3,3,6, 3,3,6}, 
    			{8,1,6, 8,2,7}, {8,3,6, 8,3,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,4,5, 7,4,5}, 
            	{4,5,3, 7,5,4}, 
            	{4,4,2, 7,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Counter
        		{5,1,2, 3+4}, {5,1,4, 2+4}, {5,1,5, 3+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{5,1,3, 2, 1, 0}, 
            	// Shutters
            	{2,3,4, 3, 0, 1}, {2,3,2, 3, 0, 1}, 
            	{2,2,4, 3, 1, 1}, {2,2,2, 3, 1, 1},
            	
            	{9,3,4, 1, 0, 1}, {9,3,2, 1, 0, 1}, 
            	{9,2,4, 1, 1, 1}, {9,2,2, 1, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{5,1,6, 7,2,6}, {4,3,6, 7,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
        	
        	// Flower pots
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
        	for(int[] uvwm : new int[][]{
        		{4,1,2, 10}, // To be used as the base of the fake decorative tree
        		{5,2,5, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	for (int[] uvwuvw : new int[][]{
        		{4,2,2, 4,3,2, 1}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvw[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvw[6]%4 + 4; // +4 for sheared
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{7,1,7, 3}, 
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
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{7,1,1, 0, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	

            // Ferns
            for (int[] uvws : new int[][]{ // s is size: 0=Fern, 1=Large Fern
            	// Front
            	{5,1,0, 0}, {6,1,0, 0}, {8,1,0, 0}, 
            	// Left
            	{1,1,5, 0}, {2,1,1, 1}, {2,1,2, 0}, {2,1,3, 0}, {2,1,6, 0}, {2,1,8, 0}, 
            	// Right
            	{9,1,1, 1}, {9,1,5, 1}, {9,1,6, 0}, {9,1,7, 0}, 
            	// Back
            	{3,1,9, 1}, {4,1,9, 0}, {6,1,9, 1}, {7,1,9, 0}, 
            })
            {
    			if (uvws[3]==0) // Fern
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 2, uvws[0], uvws[1], uvws[2], structureBB);
    			}
    			else // Large Fern
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 3, uvws[0], uvws[1], uvws[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvws[0], uvws[1]+1, uvws[2], structureBB);
    			}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{4,1,7}, {5,1,7}, {6,1,7}, 
            		{4,1,6}, 
            		{4,1,5}, 
            		{4,1,4}, 
            		{4,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
	

	// --- Savanna Wizard Tower --- //
	// designed by AstroTibs and jss2a98aj

	public static class SavannaWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"      F     FFF   ",
    			" FFFFFFFFFFFFFFF  ",
    			"FFFFFFPFPFFFFFFFF ",
    			"FPPFFFPPPPFFFFFFF ",
    			"FPFFFPPPFPFFFFFFF ",
    			" PFPPPFFPPFFFFFFF ",
    			" FFFFFFFFPPPFFFFF ",
    			"         FFPPPFF  ",
    			"          FFFPF F ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 10;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaWizardTower() {}

		public SavannaWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{6,1,2}, 
            	{6,1,8}, 
            	{16,1,0}, 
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
            for(int[] uvwuvw : new int[][]{
            	// Left tower
            	{2,2,6, 2,5,6}, {3,1,6, 3,1,6}, {3,5,6, 3,5,6}, {4,2,6, 4,5,6}, 
            	                                {4,1,5, 4,1,5}, {4,5,5, 4,5,5}, 
            	{2,2,4, 2,5,4}, {3,1,4, 3,1,4}, {3,5,4, 3,5,4}, {4,2,4, 4,5,4}, 
            	
            	// Walkway
            	{5,6,6, 8,6,6}, {8,5,6, 9,5,6}, 
            	{5,6,4, 8,6,4}, {8,5,4, 9,5,4}, 
            	
            	// Right tower
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Left tower base
            	{3,2,4, -1}, {4,2,5, -1}, {3,2,6, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left tower
            	{3,1,5, 3,6,5}, {2,6,4, 4,6,4}, {4,6,5, 4,6,5}, {2,6,6, 4,6,6}, 
            	// Right tower
            	{11,1,7, 11,9,7}, {15,1,7, 15,9,7}, 
            	{11,1,3, 11,9,3}, {15,1,3, 15,9,3},
            	
            	{12,5,7, 14,5,7}, 
            	{11,5,4, 11,5,6}, {15,5,4, 15,5,6}, 
            	{12,5,3, 14,5,3}, 
            	
            	{12,0,7, 14,0,7}, 
            	{11,0,4, 11,0,6}, {15,0,4, 15,0,6}, 
            	{12,0,3, 14,0,3}, {13,0,2, 13,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front wall
        		{12,1,2, 12,2,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{14,1,2, 14,2,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,3,2, 14,4,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,5,2, 14,5,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{12,6,2, 14,6,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,9,2, 14,9,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Right wall
        		{10,1,4, 10,1,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,2,4, 10,3,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,2,6, 10,3,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,4,4, 10,4,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,5,4, 10,5,6, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,6,4, 10,7,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,6,6, 10,7,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,8,4, 10,9,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Left wall
        		{16,1,4, 16,1,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{16,2,4, 16,3,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{16,2,6, 16,3,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{16,4,4, 16,4,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{16,5,4, 16,5,6, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{16,6,4, 16,6,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{16,8,4, 16,9,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Back wall
        		{12,1,8, 14,1,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,2,8, 12,3,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{14,2,8, 14,3,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,4,8, 14,4,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,5,8, 14,5,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{12,6,8, 14,6,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,9,8, 14,9,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwuvwm : new int[][]{
        		// Left tower
        		{2,8,7, 4,8,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,8,4, 1,8,6, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,8,3, 4,8,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		
        		// Right tower
        		{12,7,2, 14,8,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{16,7,4, 16,8,6, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,7,8, 14,8,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,2,5, 10,3,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,2,8, 13,3,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{16,2,5, 16,3,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass, uvwuvwm[6], Blocks.stained_glass, uvwuvwm[6], false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left tower
            	// Base
            	{2,1,6, 2,1,6}, {4,1,6, 4,1,6}, 
            	{2,1,4, 2,1,4}, {4,1,4, 4,1,4}, 
            	// Tower bottom rim
            	{2,7,7, 4,7,7}, 
            	{1,7,4, 1,7,6}, 
            	{2,7,3, 4,7,3}, 
            	// Tower upper rim
            	{2,9,7, 4,10,7}, 
            	{1,9,4, 1,10,6}, {5,9,4, 5,10,6}, 
            	{2,9,3, 4,10,3}, 
            	// Doorway
            	{5,7,4, 5,8,4}, {5,7,6, 5,8,6}, 
            	// Walkway
            	{6,7,4, 6,7,4}, {6,7,6, 6,7,6}, {9,6,4, 9,6,4}, {9,6,6, 9,6,6}, 
            	{5,6,5, 6,6,5}, {9,5,5, 9,5,5}, 
            	
            	// Right tower
            	// Floor
            	{12,0,4, 14,0,6}, 
            	// Stair
            	{11,1,6, 11,1,6}, 
            	// Center column
            	{13,4,5, 13,5,5}, 
            	// Upper floor
            	{12,5,5, 12,5,6}, 
            	// Roof
            	{12,10,8, 14,10,8}, {11,10,7, 12,10,7}, {14,10,7, 15,10,7}, 
            	{10,10,4, 10,10,6}, {11,10,4, 11,10,4}, {11,10,6, 11,10,6}, 
            	{16,10,4, 16,10,6}, {15,10,4, 15,10,4}, {15,10,6, 15,10,6}, 
            	{12,10,2, 14,10,2}, {11,10,3, 12,10,3}, {14,10,3, 15,10,3}, 
            	{12,11,5, 14,11,5}, {13,11,4, 13,11,4}, {13,11,6, 13,11,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	
            	// Walkway
            	{6,9,5, 1}, {9,8,5, 3}, 
            	
            	// Right tower
            	{13,3,1, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left tower
            	// Skirting
            	{1,6,5, 1,6,5}, {3,6,3, 3,6,3}, {3,6,7, 3,6,7}, 
            	// Ceiling
            	{2,10,6, 2,10,6}, {4,10,6, 4,10,6}, 
            	{2,10,4, 2,10,4}, {4,10,4, 4,10,4}, 
            	
            	// Walkway
            	{7,5,5, 8,5,5}, 
            	
            	// Right tower
            	// Desk
            	{15,1,5, 15,1,5}, 
            	// Spiral staircase
            	{13,2,6, 13,2,6}, {14,3,5, 14,3,5}, {13,4,4, 13,4,4}, {12,5,5, 12,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left tower
            	// Roof 
            	{0,10,4, 0,10,6}, {1,10,7, 1,10,7}, {2,10,8, 4,10,8}, {5,10,7, 5,10,7}, {6,10,4, 6,10,6}, {5,10,3, 5,10,3}, {2,10,2, 4,10,2}, {1,10,3, 1,10,3}, 
            	{2,11,4, 4,11,6}, 
            	
            	// Walkway
            	{7,6,5, 8,6,5}, {7,7,4, 8,7,4}, {7,7,6, 8,7,6}, 
            	
            	// Right tower
            	// Roof skirt
            	{9,10,4, 9,10,6}, {10,10,7, 10,10,7}, {11,10,8, 11,10,8}, 
            	{12,10,9, 14,10,9}, {15,10,8, 15,10,8}, {16,10,7, 16,10,7}, 
            	{17,10,4, 17,10,6}, {16,10,3, 16,10,3}, {15,10,2, 15,10,2}, 
            	{12,10,1, 14,10,1}, {11,10,2, 11,10,2}, {10,10,3, 10,10,3}, 
            	
            	{11,11,4, 11,11,6}, {12,11,6, 12,11,7}, {13,11,7, 13,11,7}, {14,11,6, 14,11,7}, 
            	{15,11,4, 15,11,6}, {14,11,3, 14,11,4}, {13,11,3, 13,11,3}, {12,11,3, 12,11,4}, 
            	
            	// Spiral staircase
            	{11,1,5, 11,1,5}, {12,2,6, 12,2,6}, {14,3,6, 14,3,6}, {14,4,4, 14,4,4}, {12,5,4, 12,5,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Desk
        		{15,1,4, 2+4}, {15,1,6, 3+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		// Downstairs
            	{12,1,6, 12,1,6}, {12,4,7, 14,4,7}, 
            	
            	// Upstairs
            	{12,6,7, 14,6,7}, {12,6,3, 14,6,3}, {15,6,4, 15,6,6}, 
            	{11,9,6, 11,9,6}, {12,9,7, 12,9,7}, {14,9,7, 14,9,7}, {15,9,6, 15,9,6}, 
            	{11,9,4, 11,9,4}, {12,9,3, 12,9,3}, {14,9,3, 14,9,3}, {15,9,4, 15,9,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{2,1,5, 2,6,5, 3}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	{2,7,5, 1, 0, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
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
            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{15,2,5, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{13,7,3, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{14,7,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	// Left tower
        		{3,10,5, 3,10,5}, 
            	// Right tower, upstairs
        		{13,9,5, 13,10,5}, 
            	// Right tower, downstairs
        		{13,3,5, 13,3,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	// Left tower
        		{3,9,5}, 
            	// Right tower, upstairs
        		{13,8,5}, 
        		// Right tower, downstairs
            	{13,2,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Left tower
            	{5,7,5, 3, 1, 1}, 
            	// Right tower 
            	{10,6,5, 1, 1, 0}, 
            	{13,1,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
            Block trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,7,5}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{13,6,5, 3}, 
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
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{6,7,3, 2, 1, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
    				{9,6,3, 2, 1, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
    				{6,7,7, 0, 1, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
    				{9,6,7, 0, 1, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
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
            
        	
            // Tall Grass
            for (int[] uvws : new int[][]{ // s is size: 0=Grass, 1=Tall Grass
            	{0,1,4, 0}, 
            	{1,1,7, 0}, 
            	{4,1,7, 0}, 
            	{7,1,2, 0}, {7,1,7, 0}, 
            	{9,1,1, 0}, {9,1,7, 0}, 
            	{10,1,0, 0}, {10,1,7, 0}, 
            	{15,1,1, 0}, {16,1,3, 1}, 
            })
            {
    			if (uvws[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvws[0], uvws[1], uvws[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvws[0], uvws[1], uvws[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvws[0], uvws[1]+1, uvws[2], structureBB);
    			}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Entity positions
            	int[][] entity_pos = new int[][] {
            		// Left tower
            		{2,7,5}, {3,7,5}, {4,7,5}, 
            		                  {4,7,5}, 
            		{2,7,4}, {3,7,4}, {4,7,4}, 
            		// Walkway
            		{6,7,5}, {7,7,5}, {8,7,5}, {9,6,5}, 
            		// Right tower (upstairs)
            		{11,6,6}, {12,6,6}, {13,6,6}, 
            		{11,6,5}, {12,6,5}, 
            		{11,6,4}, 
            		// Right tower (downstairs)
            		          {12,1,7}, {13,1,7}, {14,1,7}, 
            		                    {13,1,6}, {14,1,6}, 
            		          {12,1,5}, {13,1,5}, {14,1,5}, 
            		{11,1,4}, {12,1,4}, {13,1,4}, {14,1,4}, 
            		// Outside
            		{1,1,3}, {1,1,4}, {1,1,5}, 
            		{2,1,5}, 
            		{3,1,3}, 
            		{4,1,3}, 
            		{5,1,3}, {5,1,4}, 
            		{6,1,4}, {6,1,5}, {6,1,6}, 
            		{7,1,4}, {7,1,5}, 
            		{8,1,3}, {8,1,5}, {8,1,6}, 
            		{9,1,2}, {9,1,3}, {9,1,4}, {9,1,5}, 
            		{10,1,2}, 
            		{11,1,1}, {11,1,2}, 
            		{12,1,1}, 
            		{13,1,0}, {13,1,1}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	// Convert to ArrayList so you can shuffle it
            	ArrayList<int[]> entityPosList = new ArrayList<int[]>();
            	for (int[] array : entity_pos) {entityPosList.add(array);}
            	Collections.shuffle(entityPosList);
            	
            	
            	int[] chosenPos = entityPosList.get(0);
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Savanna Bank --- //
	// designed by AstroTibs and THASSELHOFF

	public static class SavannaBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"          ",
    			"  FFFFFF  ",
    			"  FFFFFF  ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			" FFFFFFFF ",
    			"  FFFFFF  ",
    			"    PP    ",
    			"   FPPF   ",
    			"    PP    ",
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

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{0,1,0},
            	{9,1,0},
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
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{3,1,1, 3,2,1}, {6,1,1, 6,2,1}, 
            	// Roof
            	{4,4,2, 5,4,2}, {4,6,6, 5,6,8}, 
            	// Interior
            	{2,2,8, 2,3,8}, 
            	{3,2,8, 3,2,8}, {3,4,8, 3,5,8}, 
            	{4,3,8, 5,3,8}, 
            	{6,2,8, 6,2,8}, {6,4,8, 6,5,8}, 
            	{7,2,8, 7,3,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Counter
            	{2,4,8, -1}, {7,4,8, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Floor
        		{2,0,10, 7,0,11, 12}, // Brown, doesn't change with village color
        		{1,0,4, 8,0,9, 12}, // Brown, doesn't change with village color
        		{2,0,3, 7,0,3, 12}, // Brown, doesn't change with village color
        		
        		// Front wall
        		{2,1,3, 3,1,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{6,1,3, 7,1,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{3,2,3, 3,2,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{6,2,3, 6,2,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{3,3,3, 6,3,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,4,3, 7,4,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		// Left wall
        		{1,1,4, 1,1,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{1,2,5, 1,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,2,8, 1,3,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{1,4,4, 1,4,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		// Right wall
        		{8,1,4, 8,1,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{8,2,5, 8,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{8,2,8, 8,3,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{8,4,4, 8,4,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		// Back wall
        		{2,1,10, 2,1,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{2,2,10, 2,3,10, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,4,10, 2,4,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{2,4,11, 7,4,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{4,2,11, 5,3,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{2,1,11, 7,1,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{7,1,10, 7,1,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		{7,2,10, 7,3,10, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,4,10, 7,4,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{3,3,4, 0}, {6,3,4, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{1,2,4, 1,3,4}, {2,2,3, 2,3,3}, {7,2,3, 7,3,3}, {8,2,4, 8,3,4}, 
            	{2,1,4, 2,4,4}, {7,1,4, 7,4,4}, 
            	// Back
            	{1,2,9, 1,3,9}, {2,1,9, 2,4,9}, {7,1,9, 7,4,9}, {8,2,9, 8,3,9}, 
            	{2,2,11, 3,3,11}, {6,2,11, 7,3,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{3,3,2, 6,3,2}, 
            	// Roof
            	{0,4,4, 0,4,9}, {1,4,10, 1,4,11}, {2,4,12, 7,4,12}, {8,4,10, 8,4,11}, {9,4,4, 9,4,9}, 
            	{1,4,3, 1,4,3}, {2,4,2, 3,4,2}, {6,4,2, 7,4,2}, {8,4,3, 8,4,3}, 
            	
            	{2,5,5, 2,5,8}, {3,5,4, 6,5,4}, {7,5,5, 7,5,8}, {3,5,10, 6,5,10}, 
            	// Counter
            	{6,1,8, 6,1,8}, 
            	
            	// Interior ceiling
            	{3,5,9, 3,5,9}, {6,5,9, 6,5,9}, 
            	{3,5,5, 3,5,5}, {6,5,5, 6,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{3,3,1, 6,3,1}, 
            	// Roof
            	{1,5,4, 1,5,9}, {2,5,10, 2,5,11}, 
            	{3,5,11, 6,5,11}, 
            	{7,5,10, 7,5,11}, {8,5,4, 8,5,9}, 
            	{2,5,3, 2,5,4}, {7,5,3, 7,5,4}, 
            	{3,5,3, 6,5,3}, {4,5,2, 5,5,2}, 
            	
            	{3,6,9, 3,6,9}, {6,6,9, 6,6,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Interior 
        		{2,1,8, 1+4}, {3,1,8, 0+4}, {5,1,8, 1+4}, {7,1,8, 0+4}, 
        		// Roof
        		{2,5,9, 2}, {7,5,9, 2}, 
        		{3,6,9, 2}, {6,6,9, 2}, 
        		{3,6,5, 3}, {6,6,5, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,6,6, 3,6,8}, 
        		{4,6,9, 5,6,9}, 
        		{6,6,6, 6,6,8}, 
        		{4,6,5, 5,6,5}, 
        		// Counter
        		{3,3,8, 3,3,8}, {6,3,8, 6,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Left window
            	{1,3,6, 3, 1, 1}, {1,3,7, 3, 1, 1}, 
            	{1,2,6, 3, 1, 1}, {1,2,7, 3, 1, 1}, 
            	
            	// Right window
            	{8,3,6, 1, 1, 1}, {8,3,7, 1, 1, 1}, 
            	{8,2,6, 1, 1, 1}, {8,2,7, 1, 1, 1}, 
            	
            	// Counter
            	{4,1,8, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
    		
    		
    		// Hay bales
    		for(int[] uvw : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			             {6,2,10, 0}, 
    			{5,1,10, 0}, {6,1,10, 0}, 
    			             {6,1,9, 0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, uvw[3]==0 ? 0 : 4 + (uvw[3]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), uvw[0], uvw[1], uvw[2], structureBB);
    		}
    		
    		
    		// Melon
    		for(int[] uvw : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			{3,1,10},
    			{3,1,9},
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, Blocks.melon_block, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
        	
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,1,10, 2}, 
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
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,1,3, 2, 1, 1}, 
            	{5,1,3, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				// Entryway
    				{2,3,2, 3, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				{7,3,2, 1, 1, GeneralConfig.useVillageColors ? this.townColor3: 12}, // Brown
    				
    				// Counter
    				{3,3,7, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
    				{6,3,7, 2, 1, GeneralConfig.useVillageColors ? this.townColor4: 14}, // Red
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
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{4,1,9}, {5,1,9}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
	

	// --- Snowy Wizard Tower --- //
	// designed by jss2a98aj

	public static class SnowyWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   FFFFF   ",
    			"   FFFFFF  ",
    			" FFFFFFFF  ",
    			" FFFFFFFFF ",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			" FFFFFFFFF ",
    			"   FFFFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyWizardTower() {}

		public SnowyWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Entrance
        		{5,0,0, 7,0,1}, 
        		// Floor
        		{5,0,2, 7,0,2}, 
        		{3,0,3, 8,0,3}, 
        		{2,0,4, 8,0,5}, 
        		{3,0,6, 8,0,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{2,1,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entrance
            	{5,1,0, 5,1,0}, {7,1,0, 7,1,0}, 
            	// Support post
            	{6,1,5, 6,3,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{5,2,0, -1}, {7,2,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Right desk
        		{8,1,3, 2+4}, {8,1,6, 3+4}, 
        		// Left desk
        		{4,1,3, 3+4}, {5,1,3, 3+4}, 
        		{5,1,2, 2+4}, 
        		// Roof
        		{4,8,7, 2}, {5,8,7, 2}, {7,8,7, 2}, {8,8,7, 2}, 
        		{4,8,6, 0}, {8,8,6, 1}, 
        		{4,8,3, 0}, {8,8,3, 1}, 
        		{4,8,2, 3}, {5,8,2, 3}, {7,8,2, 3}, {8,8,2, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{6,8,7, 6,8,7}, 
            	{4,8,4, 4,8,5}, {6,9,4, 6,9,5}, {8,8,4, 8,8,5}, 
            	{6,8,2, 6,8,2}, 
            	// Floor separator
            	{5,4,4, 7,4,5}, 
            	{6,4,3, 6,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Right desk
            	{8,1,4}, {8,1,5}, 
            	// Upstairs desk
            	{7,5,4}, {7,5,5}, 
            	// Tower ceiling
            	{5,8,4}, {5,8,5}, 
            	{6,8,6}, {6,8,3}, 
            	{7,8,4}, {7,8,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
        	
        	
        	// Tallow candles which become sitting lanterns if Thc is not available, or upright torches if neither are available
        	int tallowCandleColor = GeneralConfig.useVillageColors ? this.townColor2 : 0; // White
            blockObject = ModObjects.chooseModLanternBlock(false); Block tallowCandleOrSittingLanternBlock = (Block)blockObject[0]; int tallowCandleOrSittingLanternMeta = (Integer)blockObject[1];
        	Block testBlock = ModObjects.getThaumcraftTallowCandle();
        	if (testBlock!=null)
    		{
        		tallowCandleOrSittingLanternBlock = testBlock;
        		tallowCandleOrSittingLanternMeta = tallowCandleColor;
        	}
        	for (int[] uvwo : new int[][]{
            	{8,2,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, tallowCandleOrSittingLanternBlock, tallowCandleOrSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{6,8,4, 6,8,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{6,7,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{5,8,8, 7,8,8}, 
            	{3,8,3, 3,8,6}, {9,8,3, 9,8,6}, 
            	{5,8,1, 7,8,1}, 
            	{6,9,6, 6,9,6}, 
            	{5,9,3, 5,9,6}, {7,9,3, 7,9,6}, 
            	{6,9,3, 6,9,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Packed Ice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{3,0,9, 7,0,9}, {4,1,9, 4,1,9}, {7,1,9, 7,1,9}, 
            	{3,0,8, 8,0,8}, {3,1,8, 7,1,8}, {4,2,8, 7,2,8}, {5,3,8, 7,3,8}, 
            	
            	{1,0,7, 8,0,7}, {2,1,7, 3,1,7}, {6,1,7, 6,1,7}, {8,1,7, 8,1,7}, 
            	{3,2,7, 3,2,7}, {6,2,7, 6,2,7}, {8,2,7, 8,2,7}, 
            	{3,3,7, 8,3,7}, {5,4,7, 7,4,7}, 
            	
            	{1,0,6, 1,1,6}, {2,0,6, 2,4,6}, {2,0,6, 2,4,6}, 
            	{3,3,6, 3,4,6}, {4,4,6, 5,4,6}, {7,4,6, 7,4,6}, 
            	{8,3,6, 8,4,6}, {9,0,6, 9,3,6}, 
            	
            	// Left wall
            	{0,0,2, 0,0,5}, 
            	{1,0,1, 1,0,5}, {1,1,2, 1,1,5}, {1,2,3, 1,2,5}, {1,3,4, 1,3,5}, {1,4,5, 1,4,5}, 
            	{2,0,1, 2,0,3}, {2,1,2, 2,2,3}, {2,3,3, 2,3,4}, {2,4,4, 2,4,4}, 
            	{3,0,0, 4,0,2}, {3,1,1, 3,1,2}, {3,2,2, 3,2,2}, {3,3,2, 3,3,3}, {3,4,4, 3,4,4}, {3,3,5, 3,4,5}, 
            	{4,1,0, 4,1,2}, {4,2,1, 4,2,2}, {4,3,2, 4,3,2}, {4,4,3, 4,4,5}, 
            	
            	// Right wall
            	{8,0,1, 8,1,1}, {8,0,2, 8,3,2}, {8,3,3, 8,4,3}, {8,4,4, 8,4,5}, 
            	{9,0,1, 9,0,1}, {9,0,2, 9,1,2}, {9,0,3, 9,3,5}, 
            	{10,0,2, 10,0,2}, {10,0,3, 10,1,3}, {10,0,4, 10,2,5}, 
            	
            	// Entryway and ceiling
            	{5,1,1, 5,2,1}, {5,3,1, 7,3,1}, {7,1,1, 7,2,1}, 
            	{7,3,2, 7,3,2}, {7,3,2, 7,3,2}, 
            	{5,4,2, 7,4,2}, 
            	{4,4,3, 5,4,3}, {7,4,3, 8,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePackedIceBlock, biomePackedIceMeta, biomePackedIceBlock, biomePackedIceMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
        	// Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{6,5,7, 6,7,7}, 
            	{5,7,6, 5,7,6}, {7,7,6, 7,7,6}, 
            	{5,5,6, 5,5,6}, {7,5,6, 7,5,6},
            	{4,5,4, 4,7,5}, {8,5,4, 8,7,5},
            	{5,7,3, 5,7,3}, {7,7,3, 7,7,3}, 
            	{5,5,3, 5,5,3}, {7,5,3, 7,5,3}, 
            	{6,5,2, 6,7,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{4,1,7, 5,2,7}, {7,1,7, 7,2,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Glass Blocks
        	for(int[] uvw : new int[][]{
        		{5,6,6}, {7,6,6}, 
        		{5,6,3}, {7,6,3}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
//            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
//            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
            		9,  // Cactus
            		10, // Dead Bush
            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{4,2,3, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{8,2,6, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{6,1,6, 6,5,6, 2}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Chimney
            	{2,5,6, 0, 0, 1}, 
            	{1,5,5, 3, 0, 1}, {3,5,5, 1, 0, 1}, 
            	{2,5,4, 2, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{6,1,1, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,6, 3, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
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
            
        	
            // Crucible
            Block crucibleBlock = Blocks.cauldron;
            int crucibleMeta = 3; // Filled cauldron
    		Block trymodblock = Block.getBlockFromName(ModObjects.blockMetalDevice_Thc); // Meta 0 for Crucible
    		boolean crucibleValid = trymodblock != null;
			if (crucibleValid) {crucibleBlock = trymodblock; crucibleMeta = 0;}
        	for (int[] uvw : new int[][]{
        		{2,1,4}, 
        		})
            {
        		if (crucibleValid)
        		{
        			int posX = this.getXWithOffset(uvw[0], uvw[2]);
                    int posY = this.getYWithOffset(uvw[1]);
                    int posZ = this.getZWithOffset(uvw[0], uvw[2]);
            		
                    // Set the block down
                    world.setBlock(posX, posY, posZ, crucibleBlock, crucibleMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_Aspects, new NBTTagCompound());
            		NBTTagCompound.setInteger(Reference.KEY_Amount, 1000);
            		NBTTagCompound.setString(Reference.KEY_FluidName, Reference.KEY_water);
            		NBTTagCompound.setShort(Reference.KEY_Heat, (short) 0);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_TileCrucible);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
        		}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, crucibleBlock, crucibleMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		}
            }
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{6,5,3}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{7,6,4}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
    		
    		
    		// Head
    		for(int[] uvwoh : new int[][]{
    			// Orientation:
    			// 0 = forward (away from you)
    			// 4 = rightward
    			// 8 = backward (towards you)
    			// 12 = leftward
    			
    			// Head type
    			// 0 = Skull
    			// 1 = Wither Skull
    			// 2 = Zombie
    			// 3 = Steve
    			// 4 = Creeper
    			{7,6,5, 11, (new int[] {0, 2,2, 3, 4})[random.nextInt(4)]}, // Any type except Wither, dobule weight for Zombie
    			})
    		{
    			int headX = this.getXWithOffset(uvwoh[0], uvwoh[2]);
                int headY = this.getYWithOffset(uvwoh[1]);
                int headZ = this.getZWithOffset(uvwoh[0], uvwoh[2]);
        		
                
                // Set the head down
                world.setBlock(headX, headY, headZ, Blocks.skull, 1, 2); // Meta seems to need to be 1
                
                // Obtain the Tile Entity and assign the orientation
                TileEntity tileEntity = world.getTileEntity(headX, headY, headZ);
        		if (tileEntity==null) {tileEntity = new TileEntitySkull();}
                
        		NBTTagCompound NBTTagCompound = new NBTTagCompound();
        		tileEntity.writeToNBT(NBTTagCompound);
        		// Set the information here. May be redundant, but better safe than sorry
        		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_Skull);
        		NBTTagCompound.setByte(Reference.KEY_Rot, (byte) StructureVillageVN.getSignRotationMeta((uvwoh[3]+8)%16, this.coordBaseMode, false));
        		NBTTagCompound.setByte(Reference.KEY_SkullType, (byte) uvwoh[4]);
        		NBTTagCompound.setInteger(Reference.KEY_x, headX);
        		NBTTagCompound.setInteger(Reference.KEY_y, headY);
        		NBTTagCompound.setInteger(Reference.KEY_z, headZ);
        		
    			// Assign a player texture sometimes
        		if (uvwoh[4]==3)
        		{
                	// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(world.getSeed() + FunctionsVN.getUniqueLongForXYZ(headX, headY, headZ));
                	
        			String choosePlayer = (String) FunctionsVN.weightedRandom(Reference.skull_UUIDs, Reference.skull_weightings, randomFromXYZ);
        			if (!choosePlayer.equals(Reference.KEY_none))
        			{
        				NBTTagCompound = FunctionsVN.getPlayerSkullNBT(NBTTagCompound, choosePlayer, Reference.UUID_to_SkullValue.get(choosePlayer), "Research Subject");
        			}
        		}
        		        		
        		tileEntity.readFromNBT(NBTTagCompound);
        		
        		world.setTileEntity(headX, headY, headZ, tileEntity);
    		}
    		
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,3, 0}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Entity positions
            	int[][] entity_pos = new int[][] {
            		// Upstairs
            		{5,5,5}, {6,5,5}, 
            		{5,5,4}, {6,5,4}, 
            		// Downstairs
            		                  {5,1,6}, {6,1,6}, {7,1,6}, 
            		{3,1,5}, {4,1,5}, {5,1,5},          {7,1,5}, 
            		{3,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4}, 
            		                           {6,1,3}, {7,1,3}, 
            		                           {6,1,2}, {7,1,2}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	// Convert to ArrayList so you can shuffle it
            	ArrayList<int[]> entityPosList = new ArrayList<int[]>();
            	for (int[] array : entity_pos) {entityPosList.add(array);}
            	Collections.shuffle(entityPosList);
            	
            	
            	int[] chosenPos = entityPosList.get(0);
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Snowy Bank --- //
	// designed by AstroTibs and THASSELHOFF

	public static class SnowyBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"    FFF   ",
    			"   FFFFF  ",
    			"  FFFFFFF ",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFFF",
    			" FFFFFFFF ",
    			"FFFFFFFFF ",
    			"FFFFFFFF  ",
    			"FFFFFFF   ",
    			"FFFFFFF   ",
    			"FFFFFFF   ",
    			"FFFFFF    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 5; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 4;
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
            
            
            // Clear out basement
            for(int[] uvwuvw : new int[][]{
            	{2,2,6, 2,4,7}, {2,4,8, 2,4,8}, {2,2,9, 2,2,9}, 
            	{3,2,5, 3,3,5}, {3,1,6, 3,2,6}, {3,4,6, 3,4,6}, {3,1,7, 3,4,9}, {3,2,10, 3,4,10}, 
            	{4,1,5, 4,3,5}, {4,4,6, 4,4,6}, {4,3,7, 4,4,7}, {4,1,8, 4,4,8}, {4,1,9, 4,3,9}, {4,1,10, 4,4,10}, {4,2,11, 4,2,11}, 
            	{5,2,5, 5,2,5}, {5,1,6, 5,4,6}, {5,1,7, 5,1,7}, {5,3,7, 5,4,7}, {5,2,8, 5,4,8}, {5,1,9, 5,4,10}, {5,2,11, 5,2,11}, {5,4,11, 5,4,11}, 
            	{6,1,5, 6,3,5}, {6,1,6, 6,4,7}, {6,2,8, 6,4,8}, {6,1,9, 6,4,10}, 
            	{7,1,6, 7,3,9}, {7,2,10, 7,3,10}, 
            	{8,2,7, 8,2,9}, 
            	})
            {
            	this.fillWithAir(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5]);	
            }

            
        	// Diorite block
            Block dioriteBlock = Blocks.cobblestone;
        	int dioriteMeta = 0;
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject(); 
    		if (dioriteBlockObject != null)
    		{
    			dioriteBlock=(Block)dioriteBlockObject[0]; dioriteMeta=(Integer)dioriteBlockObject[1];
    		}
        	for(int[] uvw : new int[][]{
        		{3,4,0}, 
        		{1,4,1}, {2,4,1}, {4,4,1}, 
        		{0,4,2}, {1,4,2}, {3,4,2}, {5,4,2}, 
        		{0,4,3}, {2,4,3}, {4,4,3}, {5,4,3}, 
        		{0,4,4}, {1,4,4}, {3,4,4}, {5,4,4}, 
        		{0,4,5}, {1,4,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, dioriteBlock, dioriteMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            	this.coordsCobblestone = FunctionsVN.addSingleCoordinate(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            }
    		
    		
    		// Polished Diorite - not biome adjusted
    		blockObject = ModObjects.chooseModPolishedDioriteObject();
        	if (blockObject==null) // Try regular diorite block
        	{
        		blockObject = ModObjects.chooseModDioriteObject();
        		if (blockObject==null)
        		{
        			blockObject = ModObjects.chooseModSmoothStoneBlockObject();
        		}
        	}; 
        	Block polishedDioriteBlock = (Block)blockObject[0]; int polishedDioriteMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{2,4,0}, 
        		{3,4,1}, 
        		{2,4,2}, {4,4,2}, 
        		{1,4,3}, {3,4,3}, 
        		{2,4,4}, {4,4,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, polishedDioriteBlock, polishedDioriteMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Packed Ice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,2,12}, {5,3,12}, {4,4,12}, {5,4,12}, {6,4,12}, 
            	{3,4,11}, {7,4,11}, {3,5,11}, {4,5,11}, {5,5,11}, {6,5,11}, {5,6,11}, {6,6,11}, 
            	{7,1,10}, {2,3,10}, {8,3,10}, {8,4,10}, {2,5,10}, {3,5,10}, {7,5,10}, {4,6,10}, {5,6,10}, {6,6,10}, {5,7,10}, 
            	{8,3,9}, {1,4,9}, {8,4,9}, {1,5,9}, {2,5,9}, {7,5,9}, {3,6,9}, {4,6,9}, {5,6,9}, {6,6,9}, {5,7,9}, 
            	{1,3,8}, {8,4,8}, {1,5,8}, {2,5,8}, {7,5,8}, {2,6,8}, {3,6,8}, {4,6,8}, {5,6,8}, {6,6,8}, 
            	{1,2,7}, {8,4,7}, {7,5,7}, {5,6,7}, {6,6,7}, 
            	{8,4,6}, {6,5,6}, {7,5,6}, {5,6,6}, 
            	{3,1,5}, {2,2,5}, {7,3,5}, {7,4,5}, {6,5,5}, 
            	{5,2,4}, {3,3,4}, {5,3,4}, {6,3,4}, {6,4,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePackedIceBlock, biomePackedIceMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            	this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            }
            
            
            // Blue Ice
            Object[] blueIceObject = ModObjects.chooseModBlueIceBlock();
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blueIceObject[0], (Integer)blueIceObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeBlueIceBlock = (Block)blockObject[0]; int biomeBlueIceMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{4,1,12}, {5,1,12}, {6,1,12}, {4,2,12}, {5,2,12}, {4,3,12}, {6,3,12}, 
            	{4,0,11}, {5,0,11}, {6,0,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {3,2,11}, {7,2,11}, {3,3,11}, {7,3,11}, {6,4,11}, 
            	{3,0,10}, {4,0,10}, {5,0,10}, {6,0,10}, {7,0,10}, {2,1,10}, {3,1,10}, {8,1,10}, {2,2,10}, {8,2,10}, {2,4,10}, {7,4,10}, {4,5,10}, {6,5,10}, 
            	{2,0,9}, {3,0,9}, {4,0,9}, {5,0,9}, {6,0,9}, {7,0,9}, {8,0,9}, {1,1,9}, {2,1,9}, {8,1,9}, {9,1,9}, {1,2,9}, {9,2,9}, {1,3,9}, {9,3,9}, {9,3,9}, {7,4,9}, {3,5,9}, 
            	{2,0,8}, {3,0,8}, {4,0,8}, {5,0,8}, {6,0,8}, {7,0,8}, {9,0,8}, {1,1,8}, {2,1,8}, {8,1,8}, {9,1,8}, {1,2,8}, {9,2,8}, {8,3,8}, {9,3,8}, {1,4,8}, {7,4,8}, 
            	{2,0,7}, {3,0,7}, {4,0,7}, {5,0,7}, {6,0,7}, {7,0,7}, {9,0,7}, {1,1,7}, {2,1,7}, {8,1,7}, {9,1,7}, {9,2,7}, {1,3,7}, {8,3,7}, {9,3,7}, {1,4,7}, {7,4,7}, {6,5,7}, 
            	{2,0,6}, {3,0,6}, {4,0,6}, {5,0,6}, {6,0,6}, {7,0,6}, {8,0,6}, {1,1,6}, {2,1,6}, {8,1,6}, {1,2,6}, {8,2,6}, {1,3,6}, {8,3,6}, {1,4,6}, {7,4,6}, 
            	{2,0,5}, {3,0,5}, {4,0,5}, {5,0,5}, {6,0,5}, {7,0,5}, {2,1,5}, {7,1,5}, {7,2,5}, {2,3,5}, {4,4,5}, {5,4,5}, {6,4,5}, 
            	{3,0,4}, {4,0,4}, {5,0,4}, {6,0,4}, {3,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, {3,2,4}, {4,2,4}, {6,2,4}, {4,3,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBlueIceBlock, biomeBlueIceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeBlueIceBlock, Blocks.stonebrick, null, this.coordsCobblestone, uvw);
            	this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeBlueIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,5,5, 1,6,7}, {4,5,5, 4,6,5}, 
            	{0,5,5, 0,7,5}, {5,5,5, 5,7,5}, 
            	{0,5,2, 0,7,2}, {5,5,2, 5,7,2}, {5,6,3, 5,6,3}, 
            	{1,5,1, 1,7,1}, {4,5,1, 4,7,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Side windows
            	{0,7,3, 0,7,4}, {5,7,3, 5,7,4}, 
            	{0,5,3, 0,5,4}, {5,5,3, 5,5,4}, 
            	// Back ceiling
            	{1,7,5, 1,7,6}, {4,7,5, 4,7,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,7,4, 2}, {4,7,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{2,4,5, 3,4,5}, 
            	{3,3,6, 4,3,6}, 
            	{4,2,7, 5,2,7}, 
            	{5,1,8, 6,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,7,1, 3,7,1}, 
            	{2,7,5, 3,7,5}, 
            	{1,7,7, 4,7,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		// Back
        		{1,8,7, 2}, {4,8,7, 2}, {2,9,5, 1}, {3,9,5, 0},
        		// Left
        		{0,8,3, 0}, {0,8,4, 0}, {1,9,3, 2}, {1,9,4, 3}, 
        		// Right
        		{5,8,3, 1}, {5,8,4, 1}, {4,9,3, 2}, {4,9,4, 3}, 
        		// Front
        		{2,8,1, 3}, {3,8,1, 3}, {2,9,2, 1}, {3,9,2, 0}, 
        		
        		// Counter
        		{1,7,3, 1}, {4,7,3, 0}, 
        		{2,5,3, 1+4}, 
        		// Downstairs shelf
        		{2,3,9, 3+4}, 
        		{4,3,11, 1+4}, {6,3,11, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,8,5, 4,8,6}, 
            	{5,8,2, 5,8,2}, {5,8,5, 5,8,5}, 
            	{0,8,2, 0,8,2}, {0,8,5, 0,8,5}, 
            	{1,8,1, 1,8,1}, {4,8,1, 4,8,1}, 
            	{2,9,3, 3,9,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{1,8,4, 1,8,4}, {4,8,4, 4,8,4}, 
            	{1,8,2, 1,8,2}, {4,8,2, 4,8,2}, 
            	// Front counter
            	{3,5,3, 4,5,3}, 
            	// Basement
            	{2,3,8, 2,3,8}, {5,3,11, 5,3,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{2,8,7, 3,8,7}, 
            	{1,9,5, 1,9,5}, {4,9,5, 4,9,5}, 
            	{1,9,2, 1,9,2}, {4,9,2, 4,9,2}, 
            	// Front counter
            	{2,7,3, 3,7,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Back windows
        		{0,6,3}, {0,6,4}, 
        		{5,6,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{2,6,3, 4,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{2,5,1, 2, 1, 1}, {3,5,1, 2, 1, 0}, 
            	// Basement
            	{2,5,5, 0, 1, 0}, {3,5,5, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{1,5,3, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{4,1,6, 4,2,6}, {4,1,7, 4,1,7}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
            // Chests: content split across multiple positions
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,8, 1}, 
            	{5,1,5, 0}, 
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
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te,
    							FunctionsVN.getSplitChestContentCount(chestGenHook, 2, random));
    				}
            	}
            }
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{4,5,9, 4,5,9}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{4,4,9}, {5,3,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Hay bales
    		for(int[] uvw : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			{4,4,11, 0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, uvw[3]==0 ? 0 : 4 + (uvw[3]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), uvw[0], uvw[1], uvw[2], structureBB);
    		}
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
//            		9,  // Cactus
            		10, // Dead Bush
//            		11, // Fern
//            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{6,2,11, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
        	
    		// Head
    		for(int[] uvwoh : new int[][]{
    			// Orientation:
    			// 0 = forward (away from you)
    			// 4 = rightward
    			// 8 = backward (towards you)
    			// 12 = leftward
    			
    			// Head type
    			// 0 = Skull
    			// 1 = Wither Skull
    			// 2 = Zombie
    			// 3 = Steve
    			// 4 = Creeper
    			{2,4,9, 6, 0}, 
    			})
    		{
    			int headX = this.getXWithOffset(uvwoh[0], uvwoh[2]);
                int headY = this.getYWithOffset(uvwoh[1]);
                int headZ = this.getZWithOffset(uvwoh[0], uvwoh[2]);
        		
                // Set the head down
                world.setBlock(headX, headY, headZ, Blocks.skull, 1, 2); // Meta seems to need to be 1
                
                // Obtain the Tile Entity and assign the orientation
                TileEntity tileEntity = world.getTileEntity(headX, headY, headZ);
        		if (tileEntity==null) {tileEntity = new TileEntitySkull();}
                
        		NBTTagCompound NBTTagCompound = new NBTTagCompound();
        		tileEntity.writeToNBT(NBTTagCompound);
        		// Set the information here. May be redundant, but better safe than sorry
        		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_Skull);
        		NBTTagCompound.setByte(Reference.KEY_Rot, (byte) StructureVillageVN.getSignRotationMeta((uvwoh[3]+8)%16, this.coordBaseMode, false));
        		NBTTagCompound.setByte(Reference.KEY_SkullType, (byte) uvwoh[4]);
        		NBTTagCompound.setInteger(Reference.KEY_x, headX);
        		NBTTagCompound.setInteger(Reference.KEY_y, headY);
        		NBTTagCompound.setInteger(Reference.KEY_z, headZ);
        		
        		tileEntity.readFromNBT(NBTTagCompound);
        		
        		world.setTileEntity(headX, headY, headZ, tileEntity);
    		}
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{9,5,9, 0}, 
	            	{9,5,8, 1}, 
	            	{9,5,7, 0}, 
	            	{8,5,5, 0}, 
	            	{7,5,4, 0}, 
	            	{6,5,3, 0}, 
	            	{6,5,2, 1}, 
	            	{0,5,1, 4}, {5,5,1, 4}, {6,5,1, 0}, 
	            	{0,5,0, 1}, {1,5,0, 0}, {4,5,0, 1}, {5,5,0, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
//            // RANDOM TABLES AND LAMPS
//            FunctionsVN.MaterialType[] materialTypes = FunctionsVN.MaterialType.values();
//            for (int interant=0; interant<40; interant++)
//        	{
//            	LogHelper.info("--------------------");
//            	Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
//            	FunctionsVN.MaterialType chosenMaterial = materialTypes[random.nextInt(materialTypes.length)];
//        		if (true)
//        		{
//    				LogHelper.info("Chose " + chosenMaterial + " for jar");
//        			blockObject = ModObjects.chooseModJarBlock(chosenMaterial.woodMeta);
//        			if (blockObject!=null)
//        			{
//        				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
//        			}
//        		}
//        		if (wardedJarBlock != null)
//        		{
//                    	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, 
//                    			random.nextInt(5) + 4, 
//                    			random.nextInt(3) + 3, 
//                    			random.nextInt(5) + 3, 
//                    			structureBB);
//                }
//    			chosenMaterial = materialTypes[random.nextInt(materialTypes.length)];
//    			LogHelper.info("Chose " + chosenMaterial + " for table");
//        		Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(chosenMaterial.woodMeta, random.nextInt(4), this.coordBaseMode);
//        		for (int i=1; i>=0; i--)
//        		{
//        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], 
//                			random.nextInt(5) + 4, 
//                			random.nextInt(3) + 3, 
//                			random.nextInt(5) + 3, 
//        					structureBB);
//        		}
//        	}
            
            
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{1,5,4}, {2,5,4}, {3,5,4}, {4,5,4}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
            	
                
            	// Item Frame
                Item[] frameItemPool = new Item[] {
                		Items.golden_sword, 
                		Items.stone_sword, 
                		Items.iron_sword
                		};
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{5,2,12, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                    	itemFrame.setDisplayedItem(new ItemStack(frameItemPool[random.nextInt(frameItemPool.length)]));
                		
                    	world.spawnEntityInWorld(itemFrame);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
	

	// --- Jungle Wizard Tower --- //
	// designed by jss2a98aj

	public static class JungleWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"              ",
    			"              ",
    			"              ",
    			"            FF",
    			"           FFF",
    			"          FFFF",
    			"          FFFF",
    			"          FFFF",
    			"           FFF",
    			"           PFF",
    			"           PPF",
    			"           PPP",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 22;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleWizardTower() {}

		public JungleWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Dirt mound holding up stairs
            for(int[] uvwuvw : new int[][]{
            	{11,1,4, 11,1,6}, 
            	{12,1,4, 12,1,7}, {12,2,5, 12,2,6}, 
            	{13,1,2, 13,1,7}, {13,2,4, 13,2,6}, {13,3,5, 13,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            // Grass holding up stairs
            for(int[] uvwuvw : new int[][]{
            	{10,1,4, 10,1,6}, 
            	{11,1,3, 12,1,3}, 
            	{11,2,4, 11,2,6}, {11,1,7, 11,1,7}, 
            	{12,2,4, 12,2,4}, {12,3,5, 12,3,6}, {12,2,7, 13,2,7}, {12,1,8, 13,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
            }
            
            
            // Jungle Logs (Vertical) - not biome-adjusted
            Block jungleLogVertBlock = Blocks.log; int jungleLogVertMeta = 3;
            for(int[] uvwuvw : new int[][]{
            	// Main beam
            	{8,1,5, 9,20,6},
            	// Lower branch
            	{9,11,4, 9,12,4}, {8,12,3, 8,12,3}, {7,13,2, 7,13,2}, 
            	// Higher branch
            	{8,13,7, 8,13,7}, {9,14,8, 9,14,8}, {9,15,8, 9,15,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], jungleLogVertBlock, jungleLogVertMeta, jungleLogVertBlock, jungleLogVertMeta, false);	
            }
            // Extend down to the ground
    		for(int[] uvw : new int[][]{
            	{8,0,6}, {9,0,6}, 
            	{8,0,5}, {9,0,5}, 
    			})
    		{
    			this.func_151554_b(world, jungleLogVertBlock, jungleLogVertMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry stairs
            	{13,2,3, 13,2,3}, {13,4,6, 13,4,6}, 
            	
            	// Downstairs floor
            	{5,4,7, 11,4,8}, 
            	{5,4,5, 7,4,6}, {10,4,5, 11,4,6}, 
            	{5,4,3, 11,4,4}, 
            	// Hanging lantern fixtures
            	{10,10,4, 10,10,4}, {10,10,8, 10,10,8}, 
            	// Upstairs
            	{3,7,3, 4,7,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor skirting
            	{5,4,9, 12,4,9}, 
            	{12,4,3, 12,4,8}, 
            	{5,4,2, 12,4,2}, 
            	// Upper room floor skirting
            	{2,7,3, 2,7,8}, 
            	// Interior stairs
            	{6,6,8, 6,6,8}, 
            	// Upstairs awning
            	{6,7,5, 6,7,6}, 
            	// Shelves over arcane workbench
            	{6,6,4, 6,8,4}, 
            	// Lower room roof skirting
            	{13,7,1, 13,7,1},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry stairs
            	{13,2,2, 13,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry stairs
        		{12,1,2, 0}, 
        		{13,1,1, 3}, {13,3,4, 3}, {13,4,5, 3}, 
        		// Interior stairs
        		{8,5,8, 1}, {7,6,8, 1}, {6,7,7, 2}, 
        		// Window counter
        		{8,5,3, 1+4}, {9,5,3, 0+4}, 
        		// Arcane workbench counter
        		{6,5,5, 2+4}, {6,5,6, 3+4}, 
        		// Downstairs ceiling lining
        		{6,10,4, 2+4}, {7,10,4, 2+4}, {8,10,4, 2+4}, {9,10,4, 2+4}, {11,10,4, 2+4}, 
        		{6,9,3, 2+4}, {7,9,3, 2+4}, {8,9,3, 2+4}, {9,9,3, 2+4}, {10,9,3, 2+4}, {11,9,3, 2+4}, 
        		{6,10,8, 3+4}, {7,10,8, 3+4}, {8,10,8, 3+4}, {9,10,8, 3+4}, {11,10,8, 3+4}, 
        		// Upstairs ceiling
        		{3,11,4, 2+4}, {4,11,4, 2+4}, {3,12,5, 2+4}, {4,12,5, 2+4}, 
        		{3,11,7, 3+4}, {4,11,7, 3+4}, {3,12,6, 3+4}, {4,12,6, 3+4}, 
        		// Lower room roof skirting
        		{5,7,1, 3+4}, {6,7,1, 3+4}, {7,7,1, 3+4}, {10,7,1, 3+4}, {11,7,1, 3+4}, {12,7,1, 3+4}, 
        		{5,10,10, 2+4}, {6,10,10, 2+4}, {7,10,10, 2+4}, {8,10,10, 2+4}, {9,10,10, 2+4}, {10,10,10, 2+4}, {11,10,10, 2+4}, {12,10,10, 2+4}, 
        		{13,10,10, 1+4}, {13,10,9, 1+4}, {13,10,8, 1+4}, {13,10,7, 1+4}, {13,10,6, 1+4}, {13,10,5, 1+4}, {13,10,4, 1+4}, 
        		{13,9,3, 1+4}, 
        		{13,8,2, 1+4}, 
        		// Upper room roof skirting
        		{2,10,2, 3+4}, {3,10,2, 3+4}, {4,10,2, 3+4}, 
        		{2,9,9, 2+4}, {3,9,9, 2+4}, {4,9,9, 2+4}, 
        		{3,12,2, 1+4}, 
        		{2,12,2, 3+4}, 
        		{1,12,2, 0+4}, {1,12,3, 0+4}, {1,12,4, 0+4}, {1,12,5, 0+4}, {1,12,6, 0+4}, {1,12,7, 0+4}, {1,12,8, 0+4}, {1,12,9, 0+4}, 
        		{2,12,9, 2+4}, 
        		{3,12,2, 1+4}, {3,12,3, 1+4}, {3,12,8, 1+4}, {3,12,9, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Jungle leaves - not biome-adjusted
            for(int[] uvwuvw : new int[][]{
            	// Main beam
            	{4,19,5, 4,19,6}, 
            	{5,19,3, 5,19,8}, {5,20,5, 5,20,6}, 
            	{6,19,2, 6,19,9}, {6,20,4, 6,20,8}, {6,21,5, 6,21,7}, 
            	{7,19,2, 7,19,9}, {7,20,3, 7,20,8}, {7,21,4, 7,21,7}, 
            	{8,19,1, 9,19,4}, {8,20,2, 9,20,4}, {8,21,3, 9,21,8}, {8,20,7, 9,20,9}, {8,19,7, 9,19,10}, 
            	{10,19,2, 10,19,9}, {10,20,3, 10,20,8}, {10,21,4, 10,21,7}, 
            	{11,19,3, 11,19,9}, {11,20,4, 11,20,7}, {11,21,5, 11,21,6}, 
            	{12,19,4, 12,19,8}, {12,20,5, 12,20,6}, 
            	{13,19,5, 13,19,6}, 
            	// Lower branch
            	{5,13,2, 5,13,2}, 
            	{6,13,1, 6,13,3}, {6,14,2, 6,14,2}, 
            	{7,13,0, 7,13,1}, {7,13,3, 7,13,4}, {7,14,1, 7,14,3}, 
            	{8,13,1, 8,13,3}, {8,14,2, 8,14,2}, 
            	{9,13,2, 9,13,2}, 
            	// Higher branch
            	{7,16,9, 7,16,9}, 
            	{8,16,8, 8,16,10}, {8,17,9, 8,17,9}, 
            	{9,16,7, 9,16,8}, {9,16,10, 9,16,11}, {9,17,8, 9,17,10}, 
            	{10,16,8, 10,16,10}, {10,17,9, 10,17,9}, 
            	{11,16,9, 11,16,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.leaves, 3, Blocks.leaves, 3, false);	
            }
            
            
            // Stripped Jungle Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(jungleLogVertBlock, jungleLogVertMeta, FunctionsVN.MaterialType.JUNGLE, 0, false);
        	Block strippedJungleLogVertBlock = blockMetaPair.getBlock(); int strippedJungleLogVertMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// House frame
            	{5,5,9, 5,12,9}, {12,5,9, 12,10,9}, 
            	{5,5,2, 5,12,2}, {12,5,2, 12,8,2}, 
            	// Behind the sink
            	{5,5,4, 5,9,4}, {5,5,7, 5,9,7}, 
            	// Upstairs room frame
            	{2,8,3, 2,13,3}, {2,8,8, 2,13,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], strippedJungleLogVertBlock, strippedJungleLogVertMeta, strippedJungleLogVertBlock, strippedJungleLogVertMeta, false);	
            }
            
            
        	// Stripped Jungle Log (Along)
        	// Try to see if stripped logs exist
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(jungleLogVertBlock, jungleLogVertMeta, FunctionsVN.MaterialType.JUNGLE, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block strippedJungleLogHorizAlongBlock = blockMetaPair.getBlock(); int strippedJungleLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Upstairs
            	{2,11,4, 2,11,7}, {2,13,4, 2,13,7}, 
            	{5,12,3, 5,12,8}, {5,10,3, 5,10,8}, 
            	// Downstairs
            	{12,8,3, 12,8,8}, 
            	{5,8,3, 5,8,3}, {5,8,8, 5,8,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], strippedJungleLogHorizAlongBlock, strippedJungleLogHorizAlongMeta, strippedJungleLogHorizAlongBlock, strippedJungleLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Jungle Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(jungleLogVertBlock, jungleLogVertMeta, FunctionsVN.MaterialType.JUNGLE, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block strippedJungleLogHorizAcrossBlock = blockMetaPair.getBlock(); int strippedJungleLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Downstairs upper wall supports
            	{6,8,2, 11,8,2}, {6,8,9, 11,8,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], strippedJungleLogHorizAcrossBlock, strippedJungleLogHorizAcrossMeta, strippedJungleLogHorizAcrossBlock, strippedJungleLogHorizAcrossMeta, false);	
            }
    		
    		
    		// Hay bales
    		for(int[] uvwuvwo : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			// Lower roof
    			{5,8,1, 13,8,1, 0}, 
    			{6,9,2, 13,9,2, 0}, 
    			{6,10,3, 13,10,3, 0}, {6,11,3, 6,11,3, 0}, 
    			{6,11,4, 8,11,4, 0}, {10,11,4, 13,11,10, 0}, 
    			{6,11,5, 7,11,10, 0}, {5,11,10, 5,11,10, 0}, 
    			{8,11,7, 9,11,10, 0}, 
    			{6,12,4, 6,12,9, 0}, 
    			// Upper roof
    			{2,11,2, 4,11,2, 0}, {3,11,3, 4,11,3, 0}, 
    			{3,12,4, 4,12,4, 0}, 
    			
    			{4,13,5, 5,13,6, 0}, 
    			{1,13,2, 1,13,9, 0}, {2,13,2, 2,13,2, 0}, {3,13,2, 3,13,9, 0}, {2,13,9, 2,13,9, 0}, 
    			{2,14,3, 2,14,8, 0}, 
    			
    			{3,12,7, 4,12,7, 0}, 
    			{3,11,8, 4,11,8, 0}, 
    			{2,10,9, 4,10,9, 0}, 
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
        		// Downstairs
            	{7,5,3, 7,5,3}, {10,5,3, 10,5,3}, 
            	{6,5,8, 6,5,8}, 
            	// Upstairs
            	{3,8,4, 4,9,4}, 
        		{3,8,7, 4,9,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
        	
        	// Tallow candles which become sitting lanterns if Thc is not available, or upright torches if neither are available
        	int tallowCandleColor = GeneralConfig.useVillageColors ? this.townColor : 0; // White
            blockObject = ModObjects.chooseModLanternBlock(false); Block tallowCandleOrSittingLanternBlock = (Block)blockObject[0]; int tallowCandleOrSittingLanternMeta = (Integer)blockObject[1];
        	Block testBlock = ModObjects.getThaumcraftTallowCandle();
        	if (testBlock!=null)
    		{
        		tallowCandleOrSittingLanternBlock = testBlock;
        		tallowCandleOrSittingLanternMeta = tallowCandleColor;
        	}
        	for (int[] uvwo : new int[][]{
            	{6,6,6}, 
            	{4,10,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, tallowCandleOrSittingLanternBlock, tallowCandleOrSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{10,9,8, 10,9,8}, 
            	{10,9,4, 10,9,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{10,8,8}, 
            	{10,8,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Concrete
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
        	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Downstairs
    			// Front wall
    			{6,5,2, 7,7,2}, {8,5,2, 9,5,2}, {10,5,2, 11,7,2}, 
    			// Left wall
    			{5,5,3, 5,6,3}, {5,5,5, 5,7,6}, {5,5,8, 5,6,8}, 
    			// Right wall
    			{12,5,3, 12,7,3}, {12,5,4, 12,5,4}, {12,7,4, 12,7,4}, {12,5,5, 12,7,5}, {12,7,6, 12,7,6}, {12,5,7, 12,7,8}, 
    			{12,9,3, 12,9,8}, 
    			// Back wall
    			{6,5,9, 7,7,9}, {8,5,9, 9,5,9}, {10,5,9, 11,7,9}, {6,9,9, 11,9,9}, 
    			
    			// Upstairs
    			// Front wall
    			{3,8,3, 4,10,3}, 
    			// Left wall
    			{2,8,4, 2,10,4}, {2,8,5, 2,8,6}, {2,8,7, 2,10,7}, 
    			// Back wall
    			{3,8,8, 4,10,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front wall
        		{8,6,2, 9,7,2}, 
        		// Back wall
        		{8,6,9, 9,7,9}, 
        		// Right wall
        		{12,6,4, 12,6,4}, 
        		// Upstairs
        		{2,9,5, 2,10,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		// Downstairs
        		{6,5,3, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{6,6,3, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{11,5,3, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{11,6,3, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{11,5,8, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{11,6,8, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		// In the wall
        		{5,9,3, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,7,3, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,9,8, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,7,8, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		// In the upstairs room
        		{5,11,4, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,11,5, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,11,6, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,11,7, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{2,12,4, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{2,12,5, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{2,12,6, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{2,12,7, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(uvwoc[4], StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwoc[4], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Over entry door
            	{11,7,6, 3, 0, 1}, {13,7,4, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{12,5,6, 3, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
        	// Flower pots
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
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{11,7,8, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{8,5,7, 9,5,7, (GeneralConfig.useVillageColors ? this.townColor5 : 4)}, // Yellow
        		{8,5,4, 9,5,4, (GeneralConfig.useVillageColors ? this.townColor5 : 4)}, // Yellow
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				// Front window
    				{8,7,3, 0, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				{9,7,3, 0, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				// Back window
    				{8,7,8, 2, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				{9,7,8, 2, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				// Between rooms
    				{5,9,5, 0, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				{5,9,6, 2, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				// Upstairs room
    				{3,10,5, 1, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
    				{3,10,6, 1, 1, GeneralConfig.useVillageColors ? this.townColor5 : 4}, // Yellow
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
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
            Block trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{6,5,4}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		// Downstairs
    				{6,7,3}, {6,9,4}, 
            		{7,5,8}, 
            		// Upstairs
            		{4,10,7}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{11,7,3, 0}, 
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
    		
    		
        	// Vines - Always place because this is a jungle tree
    		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
    			// Tree
    			// Crown
    			{4,19,3, 3}, {4,18,3, 3}, {4,17,3, 3}, {4,16,3, 3}, {4,15,3, 3}, 
    			{4,19,6, 3}, {4,18,6, 3}, {4,17,6, 3}, {4,16,6, 3}, {4,15,6, 3}, 
    			{6,21,4, 2}, {9,21,2, 2}, 
    			{6,20,3, 2}, 
    			{5,19,1, 2}, {5,18,1, 2}, {5,17,1, 2}, {5,16,1, 2}, {5,15,1, 2}, 
    			{7,19,0, 2}, {7,18,0, 2}, {7,17,0, 2}, {7,16,0, 2}, {7,15,0, 2}, 
    			{13,19,4, 1}, {13,18,4, 1}, {13,17,4, 1}, {13,16,4, 1}, {13,15,4, 1}, 
    			{12,19,9, 0}, {12,18,9, 0}, {12,17,9, 0}, {12,16,9, 0}, {12,15,9, 0}, 
    			{10,19,10, 1}, {10,18,10, 1}, {10,17,10, 1}, 
    			// Upper branch
    			{10,16,11, 1}, {10,15,11, 1}, {10,14,11, 1}, {10,13,11, 1}, {10,12,11, 1}, 
    			{8,19,11, 0}, {8,18,11, 0}, {8,17,11, 0}, {8,16,11, 0}, {8,15,11, 0}, 
    			{7,16,10, 3}, {7,15,10, 3}, {7,14,10, 3}, {7,13,10, 3}, {7,12,10, 3}, 
    			{8,15,8, 3}, 
    			{7,14,7, 3}, {8,14,8, 0}, 
    			// Lower branch
    			{5,13,1, 2}, {8,13,0, 2}, {8,12,0, 2}, {8,11,0, 2}, {8,10,0, 2}, 
    			{8,12,2, 2}, {9,12,3, 2}, {10,12,4, 1}, {8,12,4, 3}, 
    			// Trunk upper
    			             {8,18,5, 0}, 
    			             {8,17,5, 0}, 
    			             {8,16,5, 0}, 
    			{9,15,5, 0}, {8,15,5, 0}, 
    			{9,14,5, 0}, 
    			             {8,13,5, 0}, 
    			             {8,12,5, 0}, 
    			
    			{7,18,6, 3}, {7,18,5, 3}, 
    			{7,16,6, 3}, {7,16,5, 3}, 
    			{7,15,6, 3}, {7,15,5, 3}, 
    			             {7,14,5, 3}, 
    			{7,13,6, 3}, {7,13,5, 3}, 
    			{7,12,6, 3}, {7,12,5, 3}, 
    			
    			{8,18,4, 2}, 
    			{8,17,4, 2}, {9,17,4, 2}, 
    			             {9,16,4, 2}, 
    			{8,15,4, 2}, 
    			{8,14,4, 2}, {9,14,4, 2}, 
    			             {9,13,4, 2}, 
    			             
    			{10,18,5, 1}, {10,18,6, 1}, 
    			{10,17,5, 1}, {10,17,6, 1}, 
    			{10,16,5, 1}, {10,16,6, 1}, 
    			              {10,15,6, 1}, 
    			{10,14,5, 1}, {10,14,6, 1}, 
    			{10,13,5, 1}, {10,13,6, 1}, 
    			{10,12,5, 1}, {10,12,6, 1}, 
    			// Trunk bottom
    			{10,3,5, 1}, {10,3,6, 1}, 
    			{10,2,5, 1}, 
    			{9,3,7, 0}, {8,3,7, 0},
    			            {8,2,7, 0},
    			            {8,1,7, 0}, 
    			{7,3,6, 3}, {7,3,5, 3}, 
    			{7,2,6, 3}, {7,2,5, 3}, 
    			{7,1,6, 3}, {7,1,5, 3}, 
    			{8,3,4, 2}, {9,3,4, 2}, 
    			{8,2,4, 2}, {9,2,4, 2}, 
    			{8,1,4, 2}, 
    			
    			// Downstairs front wall
    			{5,6,1, 2},                                       {12,6,1, 2}, 
    			{5,5,1, 2}, {6,5,1, 2}, {10,5,1, 2}, {11,5,1, 2}, {12,5,1, 2}, 
    			// Downstairs left wall
                {4,9,2, 3}, 
				{4,8,9, 3},                                                                         {4,8,2, 3}, {4,8,1, 3}, 
				{4,7,9, 3},                                                                         {4,7,2, 3}, 
				{4,6,9, 3}, {4,6,8, 3}, {4,6,7, 3}, {4,6,6, 3}, {4,6,5, 3}, {4,6,4, 3}, {4,6,3, 3}, {4,6,2, 3}, 
				{4,5,9, 3}, {4,5,8, 3}, {4,5,7, 3}, {4,5,6, 3}, {4,5,5, 3}, {4,5,4, 3}, {4,5,3, 3}, {4,5,2, 3}, 
				{4,4,8, 3}, {4,4,7, 3}, {4,4,6, 3}, {4,4,5, 3}, {4,4,4, 3}, {4,4,3, 3}, 
				// Downstairs back wall
				{12,9,10, 0}, {10,9,10, 0}, {8,9,10, 0}, {7,9,10, 0}, {6,9,10, 0}, {5,9,10, 0},
				{12,8,10, 0},               {8,8,10, 0},              {6,8,10, 0}, {5,8,10, 0},
				{12,7,10, 0},               {8,7,10, 0},              {6,7,10, 0}, {5,7,10, 0},
				{12,6,10, 0},                                                      {5,6,10, 0}, 
				{12,5,10, 0},                                                      {5,5,10, 0}, 
    			// Downstairs right wall
				                          {13,9,4, 1}, {13,9,8, 1}, {13,9,9, 1}, 
				             {13,8,3, 1},                           {13,8,9, 1}, 
				{13,7,2, 1}, {13,7,3, 1},                           {13,7,9, 1},
				{13,6,2, 1}, 
				
				// Upstairs front wall
    			{2,9,2, 2}, {3,9,2, 2}, 
    			{2,8,2, 2}, {3,8,2, 2}, 
    			            {3,7,2, 2}, 
    			// Upstairs left wall
    			             {1,11,8, 3}, {1,11,7, 3}, {1,11,6, 3}, {1,11,5, 3}, {1,11,4, 3}, {1,11,3, 3}, {1,11,2, 3}, 
    			{1,10,9, 3}, {1,10,8, 3}, {1,10,7, 3},                           {1,10,4, 3}, {1,10,3, 3},
    			             {1,9,8, 3}, {1,9,7, 3},                         {1,9,4, 3}, {1,9,3, 3}, 
    			             {1,8,8, 3}, {1,8,7, 3}, {1,8,6, 3}, {1,8,5, 3}, {1,8,4, 3}, {1,8,3, 3}, 
    			// Upstairs back wall
    			{4,11,9, 0}, {3,11,9, 0}, {2,11,9, 0}, 
    			{4,10,10, 0}, {3,10,10, 0}, {2,10,10, 0}, 
    			                  {3,8,9, 0}, {2,8,9, 0}, 
    			                  {3,7,9, 0}, 
    			
    			// Roof front wall
    			             {2,14,2, 2},
    			{1,13,1, 2}, {2,13,1, 2}, {3,13,1, 2}, 
    			{2,11,1, 2}, {3,11,1, 2}, {4,11,1, 2}, 
    			
    			{5,12,1, 2}, 
    			{5,11,1, 2}, {6,11,2, 2}, 
    			{5,10,1, 2}, {6,10,2, 2}, {7,10,2, 2},                       {13,10,2, 2}, 
    			{5,9,1, 2}, {6,9,1, 2}, {7,9,1, 2}, {8,9,1, 2}, {12,9,1, 2}, {13,9,1, 2}, 
    			// Roof left wall
    			             {1,14,8, 3}, {1,14,7, 3}, {1,14,6, 3}, {1,14,5, 3}, {1,14,4, 3}, {1,14,3, 3}, 
    			{0,13,9, 3}, {0,13,8, 3}, {0,13,7, 3}, {0,13,6, 3}, {0,13,5, 3}, {0,13,4, 3}, {0,13,3, 3}, {0,13,2, 3}, 
    			// Roof back wall
    			              {2,14,9, 0}, 
    			{3,13,10, 0}, {2,13,10, 0}, {1,13,10, 0}, 
    			{10,11,11, 0}, {7,11,11, 0}, {6,11,11, 0}, 
        		})
            {
    			// Replace only when air to prevent overwriting stuff outside the bb
    			if (world.isAirBlock(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2])))
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.vine, StructureVillageVN.chooseVineMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
    			}
            }
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Entity positions
            	int[][] entity_pos = new int[][] {
            		// Upstairs
            		{3,8,6}, {4,8,6}, {5,8,6}, {6,8,6}, 
            		{3,8,5}, {4,8,5}, {5,8,5}, {6,8,5}, 
            		// Stairs
            		{6,7,8}, {7,7,8}, {8,6,8}, 
            		{6,8,7}, 
            		// Downstairs
            		                           {9,5,8}, {10,5,8}, 
            		{6,5,7}, {7,5,7}, {8,5,7}, {9,5,7}, {10,5,7}, {11,5,7}, 
            		         {7,5,6},                   {10,5,6}, {11,5,6}, 
            		         {7,5,5},                   {10,5,5}, {11,5,5}, 
            		         {7,5,4}, {8,5,4}, {9,5,4}, {10,5,4}, {11,5,4}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	// Convert to ArrayList so you can shuffle it
            	ArrayList<int[]> entityPosList = new ArrayList<int[]>();
            	for (int[] array : entity_pos) {entityPosList.add(array);}
            	Collections.shuffle(entityPosList);
            	
            	
            	int[] chosenPos = entityPosList.get(0);
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Jungle Bank --- //
	// designed by HazelBiter

	public static class JungleBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"           ",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 13;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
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
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{0,0,0, 10,0,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
            // Stone brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Foundation skirt
            	{1,1,7, 9,1,7}, 
            	{1,1,2, 1,1,6}, {9,1,2, 9,1,6}, 
            	{1,1,1, 9,1,1}, 
            	// Under the front windows
            	{2,1,7, 3,1,7}, {7,1,7, 8,1,7}, 
            	{2,1,2, 2,1,2}, {8,1,2, 8,1,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            }
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{0,1,8, 10,1,8, 2}, 
    			{0,1,1, 0,1,7, 0}, {10,1,1, 10,1,7, 1}, 
    			{0,1,0, 10,1,0, 3}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], 
            			biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
            			biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    			this.coordsStoneBrickStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
    		}
    		
    		
    		// Polished Diorite - not biome adjusted
    		blockObject = ModObjects.chooseModPolishedDioriteObject();
        	if (blockObject==null) // Try regular diorite block
        	{
        		blockObject = ModObjects.chooseModDioriteObject();
        		if (blockObject==null)
        		{
        			blockObject = ModObjects.chooseModSmoothStoneBlockObject();
        		}
        	}; 
        	Block polishedDioriteBlock = (Block)blockObject[0]; int polishedDioriteMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Floor
        		{4,1,7, 6,1,7}, 
        		{2,1,3, 8,1,6}, 
        		{3,1,2, 7,1,2}, 
        		// Counters
        		{4,2,4, 6,2,4}, 
        		{3,2,2, 3,2,2}, {7,2,2, 7,2,2}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], polishedDioriteBlock, polishedDioriteMeta, polishedDioriteBlock, polishedDioriteMeta, false);
    		}
        	
        	
        	// Polished diorite stairs
    		Block biomePolishedDioriteStairsBlock = ModObjects.chooseModPolishedDioriteStairsBlock(); 
        	if (biomePolishedDioriteStairsBlock==null) // Try regular diorite stairs
        	{
        		biomePolishedDioriteStairsBlock = ModObjects.chooseModDioriteStairsBlock();
        		if (biomePolishedDioriteStairsBlock==null)
        		{
        			biomePolishedDioriteStairsBlock = Blocks.stone_brick_stairs;
        		} 
        	}
        	biomePolishedDioriteStairsBlock = (Block) StructureVillageVN.getBiomeSpecificBlockObject(biomePolishedDioriteStairsBlock, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Counter
    			{4,2,4, 2+4}, {5,2,4, 2+4}, {6,2,4, 2+4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomePolishedDioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomePolishedDioriteStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
            
            
            // Smooth Stone Slab (Bottom)
        	blockObject = ModObjects.chooseModPolishedDioriteSlabBlock(false);
        	Block biomePolishedDioriteSlabLowerBlock = Blocks.stone_slab; int biomePolishedDioriteSlabLowerMeta = 0;
        	if (blockObject!=null) {biomePolishedDioriteSlabLowerBlock = (Block)blockObject[0]; biomePolishedDioriteSlabLowerMeta = (Integer)blockObject[1];}
            for(int[] uvw : new int[][]{
            	// Roof trim
            	{5,9,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePolishedDioriteSlabLowerBlock, biomePolishedDioriteSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Left wall
        		{1,2,2, 1,2,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,3,2, 1,4,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,3,4, 1,4,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,3,6, 1,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,6,2, 1,6,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,7,2, 1,8,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,7,4, 1,8,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{1,7,6, 1,8,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		// Right wall
        		{9,2,2, 9,2,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,3,2, 9,4,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,3,4, 9,4,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,3,6, 9,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,6,2, 9,6,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,7,2, 9,8,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,7,4, 9,8,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,7,6, 9,8,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		// Front wall
        		{2,2,2, 2,2,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,2,2, 8,2,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{2,6,2, 2,6,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,6,2, 8,6,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{4,6,2, 6,8,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,10,2, 7,10,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{5,11,2, 5,11,2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		// Back wall
        		{2,2,7, 2,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,2,7, 3,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,2,7, 7,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,2,7, 8,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{2,6,7, 2,8,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,6,7, 8,8,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{3,10,7, 7,10,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{5,11,7, 5,11,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		
        		// Interior, over door
        		{2,4,4, 2,4,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry arch
        		{3,5,1, 0}, {4,5,1, 1+4}, {4,6,1, 0}, {6,6,1, 1}, {6,5,1, 0+4}, {7,5,1, 1}, 
        		// Front chair
        		{8,2,3, 0}, 
        		// Stairwell
        		{7,2,6, 0}, {8,3,5, 2}, {8,4,4, 2}, {8,5,3, 2}, 
        		// Upstairs desk
        		{4,6,7, 1+4}, {6,6,7, 0+4}, 
        		{4,5,7, 1+4}, {6,5,7, 0+4}, 
        		// Upstairs chair
        		{5,6,6, 2}, 
        		// Upstairs window frame
        		{4,9,7, 1+4}, {6,9,7, 0+4}, 
        		// Upstairs couch
        		{2,6,3, 2}, {2,6,4, 1}, {2,6,5, 1}, {2,6,6, 3}, 
        		// Upstairs ceiling
        		{2,10,3, 2+4}, {2,10,6, 3+4}, 
        		{4,11,3, 2+4}, {4,11,6, 3+4}, 
        		{6,11,3, 2+4}, {6,11,6, 3+4}, 
        		{8,10,3, 2+4}, {8,10,6, 3+4}, 
        		// Back wall window trim
        		{3,9,8, 2}, {4,9,8, 0}, {6,9,8, 1}, {7,9,8, 2}, 
        		{3,2,8, 0+4}, {4,2,8, 2+4}, {5,2,8, 2+4}, {6,2,8, 2+4}, {7,2,8, 1+4}, 
        		// Roof trim
        		{0,9,8, 0+4}, {1,9,8, 1+4}, {9,9,8, 0+4}, {10,9,8, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Clock
            	{5,8,3, 5,8,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{3,6,2, 3,8,2}, {7,6,2, 7,8,2}, 
            	// Lobby
            	{3,2,4, 3,4,4}, {7,2,4, 7,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Under entry bell
            	{5,6,1, 5,6,1}, 
            	// Front wall
            	{1,9,2, 9,9,2}, 
            	{1,5,2, 9,5,2}, 
            	{1,9,7, 3,9,7}, {7,9,7, 9,9,7}, 
            	{1,5,7, 3,5,7}, {7,5,7, 9,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Upstairs
            	{3,9,6, 2}, {7,9,6, 2}, 
            	{3,9,3, 0}, {7,9,3, 0}, 
            	// Stairwell
            	{8,5,6, 2}, 
            	// Downstairs
            	{2,4,5, 0}, 
            	{2,4,3, 2}, {8,4,3, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,9,3, 1,9,6}, {9,9,3, 9,9,6}, 
            	{1,5,3, 1,5,6}, {9,5,3, 9,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
    		
    		
    		// Wooden slabs (Top)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Upstairs desk
    			{5,5,7, 5,6,7}, 
    			// Ceiling
    			{2,10,4, 2,10,5}, {4,11,4, 4,11,5}, {6,11,4, 6,11,5}, {8,10,4, 8,10,5}, 
    			// Roof
    			{0,9,1, 0,9,7}, {0,9,9, 0,9,9}, 
    			{2,10,1, 2,10,1}, {2,10,9, 2,10,9}, 
    			{4,11,1, 4,11,1}, {4,11,9, 4,11,9}, 
    			{6,11,1, 6,11,1}, {6,11,9, 6,11,9}, 
    			{8,10,1, 8,10,1}, {8,10,9, 8,10,9}, 
    			{10,9,1, 10,9,7}, {10,9,9, 10,9,9}, 
    			{3,10,8, 3,10,8}, {7,10,8, 7,10,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
    		}
    		
    		
    		// Wooden slabs (Bottom)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{1,10,1, 1,10,9}, {3,11,1, 3,11,9}, {5,12,1, 5,12,9}, {7,11,1, 7,11,9}, {9,10,1, 9,10,9}, 
    			// Above back lantern
    			{5,10,8, 5,10,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
    		}
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{5,6,0, 5,6,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickWallBlock, biomeStoneBrickWallMeta, biomeStoneBrickWallBlock, biomeStoneBrickWallMeta, false);
            	if (isStoneBrickWall)
            	{
            		this.coordsStoneBrickWall = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickWallBlock, (Block)ModObjects.chooseModStoneBrickWallBlock()[0], null, this.coordsStoneBrickWall, uvwuvw);
            	}
            	else
            	{
            		this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            	}
            }
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{5,5,0}, 
            	{5,9,9}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{7,2,5, 7,4,5}, {7,6,4, 7,6,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Exterior flower pots
            	{2,2,0, 2, 0, 1}, {1,2,1, 3, 0, 1}, 
            	{8,2,0, 2, 0, 1}, {9,2,1, 1, 0, 1}, 
            	// Front bell enclosure
            	{5,8,1, 2, 0, 0}, 
            	{4,7,1, 3, 1, 1}, {5,7,0, 2, 1, 1}, {6,7,1, 1, 1, 1},
            	// Front door
            	                  {5,5,1, 2, 1, 1}, 
            	{4,4,1, 2, 1, 1}, {5,4,1, 2, 1, 1}, {6,4,1, 2, 1, 1}, 
            	{4,3,1, 2, 1, 1},                   {6,3,1, 2, 1, 1}, 
            	{4,2,1, 2, 1, 1},                   {6,2,1, 2, 1, 1}, 
            	// Front window shutters
            	{1,8,1, 2, 0, 1}, {3,8,1, 2, 0, 1}, {7,8,1, 2, 0, 1}, {9,8,1, 2, 0, 1}, 
            	{1,7,1, 2, 1, 1}, {3,7,1, 2, 1, 1}, {7,7,1, 2, 1, 1}, {9,7,1, 2, 1, 1}, 
            	// Top of front wall
            	{5,11,1, 2, 1, 1}, 
            	// Left window shutters
            	{0,8,6, 3, 0, 1}, {0,8,4, 3, 0, 1}, {0,8,2, 3, 0, 1}, 
            	{0,7,6, 3, 1, 1}, {0,7,4, 3, 1, 1}, {0,7,2, 3, 1, 1}, 
            	{0,4,6, 3, 0, 1}, {0,4,4, 3, 0, 1}, {0,4,2, 3, 0, 1}, 
            	{0,3,6, 3, 1, 1}, {0,3,4, 3, 1, 1}, {0,3,2, 3, 1, 1}, 
            	// Right window shutters
            	{10,8,2, 1, 0, 1}, {10,8,4, 1, 0, 1}, {10,8,6, 1, 0, 1}, 
            	{10,7,2, 1, 1, 1}, {10,7,4, 1, 1, 1}, {10,7,6, 1, 1, 1}, 
            	{10,4,2, 1, 0, 1}, {10,4,4, 1, 0, 1}, {10,4,6, 1, 0, 1}, 
            	{10,3,2, 1, 1, 1}, {10,3,4, 1, 1, 1}, {10,3,6, 1, 1, 1}, 
            	// Back window shutters
            	{2,8,8, 0, 0, 1}, {8,8,8, 0, 0, 1}, 
            	{2,7,8, 0, 1, 1}, {8,7,8, 0, 1, 1}, 
            	{2,4,8, 0, 0, 1}, {8,4,8, 0, 0, 1}, 
            	{2,3,8, 0, 1, 1}, {8,3,8, 0, 1, 1}, 
            	// Top of back wall
            	{5,11,8, 0, 1, 1}, 
            	// Back lantern enclosure
            	{4,9,9, 3, 0, 1}, {5,9,10, 0, 0, 1}, {6,9,9, 1, 0, 1}, 
            	// Upstairs clock
            	{4,7,3, 3, 0, 1}, {5,7,4, 0, 0, 1}, {6,7,3, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{2,10,7, 2,10,8}, {4,11,7, 4,11,8}, {6,11,7, 6,11,8}, {8,10,7, 8,10,8}, 
            	{2,10,2, 2,10,2}, {4,11,2, 4,11,2}, {6,11,2, 6,11,2}, {8,10,2, 8,10,2}, 
            	// Entry arch
            	{3,2,1, 3,4,1}, {7,2,1, 7,4,1}, 
            	// Below stairs
            	{8,2,4, 8,3,4}, {8,2,5, 8,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{4,3,4, 4,4,4}, {5,4,4, 5,4,4}, {6,3,4, 6,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{2,2,3, 7,2,3, (GeneralConfig.useVillageColors ? this.townColor4 : 9)}, // Cyan
        		{4,2,2, 6,2,2, (GeneralConfig.useVillageColors ? this.townColor4 : 9)}, // Cyan
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{2,8,2}, {8,8,2}, 
        		{2,7,2}, {8,7,2}, 
        		// Left windows
        		{1,8,5}, {1,8,3}, 
        		{1,7,5}, {1,7,3}, 
        		{1,4,5}, {1,4,3}, 
        		{1,3,5}, {1,3,3}, 
        		// Right windows
        		{9,8,5}, {9,8,3}, 
        		{9,7,5}, {9,7,3}, 
        		{9,4,5}, {9,4,3}, 
        		{9,3,5}, {9,3,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Glass Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Front windows
        		{2,3,2, 2,4,2}, {8,3,2, 8,4,2}, 
        		// Back windows
        		{7,6,7, 7,8,7}, {3,6,7, 3,8,7}, 
        		{4,3,8, 6,8,8}, {5,9,8, 5,9,8}, 
        		{7,3,7, 7,4,7}, {3,3,7, 3,4,7}, 
            	})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.glass, 0, Blocks.glass, 0, false);	
            }
        	
        	
        	// Flower pots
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
        	for(int[] uvwm : new int[][]{
        		// To be used as the base of the fake decorative trees
        		{2,2,1, 10}, {8,2,1, 10}, 
        		{4,2,7, 10}, {6,2,7, 10}, 
        		{3,3,2, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{7,3,2, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{6,7,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
            
            // Leaves
        	int chosenLeafIndex1 = random.nextInt(6);
        	int chosenLeafIndex2 = random.nextInt(6);
        	Block chosenLeafBlock1 = chosenLeafIndex1 <= 3 ? Blocks.leaves : Blocks.leaves2; int chosenLeafMeta1 = chosenLeafIndex1%4 + 4; // +4 for sheared
        	Block chosenLeafBlock2 = chosenLeafIndex2 <= 3 ? Blocks.leaves : Blocks.leaves2; int chosenLeafMeta2 = chosenLeafIndex2%4 + 4; // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
        		// Outside
        		{2,3,1, 2,4,1}, {8,3,1, 8,4,1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], chosenLeafBlock1, chosenLeafMeta1, chosenLeafBlock1, chosenLeafMeta1, false);
            }
        	for (int[] uvwuvw : new int[][]{
        		// Inside
        		{4,3,7, 6,3,7}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], chosenLeafBlock2, chosenLeafMeta2, chosenLeafBlock2, chosenLeafMeta2, false);
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{2,5,3, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{3,5,3, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{4,5,3, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,5,3, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{6,5,3, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{7,5,3, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		
        		{2,5,4, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{3,5,4, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{4,5,4, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,5,4, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{6,5,4, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{7,5,4, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		
        		{2,5,5, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{3,5,5, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{4,5,5, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,5,5, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{6,5,5, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{7,5,5, 0, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		
        		{2,5,6, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{3,5,6, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{4,5,6, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{5,5,6, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{6,5,6, 2, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
        		{7,5,6, 3, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(uvwoc[4], StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwoc[4], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front entrance
            	{5,2,1, 0, 1, 1}, 
            	// Counter
            	{2,2,4, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Bells
            Block bellBlock = null;
            int bellMeta = 0;
        	for (int[] uvwoh : new int[][]{
        		// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		
            	// Above front entrance
        		{5,7,1, 2, 1}, 
        		// Interior Clock
        		{5,7,3, 0, 1}, 
            	}) {
        		
            	blockObject = ModObjects.chooseModBellObject(uvwoh[3], this.coordBaseMode, uvwoh[3]==1);
            	
            	if (blockObject != null)
            	{
            		bellBlock = (Block)blockObject[0]; bellMeta = (Integer)blockObject[1];
            		
            		this.placeBlockAtCurrentPosition(world, bellBlock, bellMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
            	}
            }
        	        	
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,6,3, 0}, 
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
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Front wall
        			            {3,10,1, 2}, {5,10,1, 2}, {6,10,1, 2}, 
        			{1,9,1, 2}, {3,9,1, 2}, {5,9,1, 2}, {6,9,1, 2}, {9,9,1, 2}, 
        			                                    {6,8,1, 2}, 
        			{1,6,1, 2}, {2,6,1, 2},                         {9,6,1, 2}, 
        			{1,5,1, 2},                                     {9,5,1, 2}, 
        			{1,4,1, 2},                                     {9,4,1, 2}, 
        			{1,3,1, 2},                                     {9,3,1, 2}, 
        			// Left wall
        			{0,8,7, 3}, 
        			{0,7,7, 3}, 
        			{0,6,7, 3}, {0,6,3, 3}, {0,6,2, 3}, 
        			{0,5,7, 3}, {0,5,3, 3}, 
        			{0,4,7, 3}, 
        			{0,3,7, 3}, 
        			{0,2,7, 3}, 
        			// Back wall
        			{9,8,8, 0},             {1,8,8, 0}, 
        			{9,7,8, 0},             {1,7,8, 0}, 
        			{9,6,8, 0}, {2,6,8, 0}, {1,6,8, 0}, 
        			{9,5,8, 0},             {1,5,8, 0}, 
        			                        {1,4,8, 0}, 
        			// Right wall
        			                                       {10,8,7, 1}, 
        			                                       {10,7,7, 1}, 
        			{10,6,2, 1}, {10,6,3, 1}, {10,6,4, 1}, {10,6,7, 1}, 
        			{10,5,2, 1},              {10,5,4, 1}, 
        			{10,2,2, 1},              {10,2,4, 1}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{2,2,6}, {3,2,6}, {4,2,6}, {5,2,6}, {6,2,6}, 
            		{2,2,5}, {3,2,5}, {4,2,5}, {5,2,5}, {6,2,5}, 
            		{2,2,4}, 
            		// Stairwell
            		{7,3,6}, {8,3,6}, {8,4,5}, {8,5,4}, {8,6,3}, 
            		// Upstairs
            		{3,6,6}, {4,6,6},          {6,6,6}, 
            		{3,6,5}, {4,6,5}, {5,6,5}, {6,6,5}, 
            		{3,6,4}, {4,6,4}, {5,6,4}, {6,6,4}, 
            		{3,6,3}, {4,6,3}, {6,6,3}, {7,6,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2]; 
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{5,8,3, 0}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                    	itemFrame.setDisplayedItem(new ItemStack(Items.clock));
                		
                    	world.spawnEntityInWorld(itemFrame);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
	

	// --- Swamp Wizard Tower --- //
	// designed by jss2a98aj

	public static class SwampWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"    FFF    ",
    			"   FFFFF   ",
    			"  FFFFFFF  ",
    			" FFFFFFFFFF",
    			" FFFFFFFFFF",
    			" FFFFFFFFFF",
    			"  FFFFFFFFF",
    			"   FFFFFFFF",
    			"    FFFFFPF",
    			"    FFFFPPP",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 14;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 7; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampWizardTower() {}

		public SwampWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{10,7,9}, 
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
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Corner columns
    			{4,0,9, 6,3,9}, {4,4,9, 4,4,9}, {6,4,9, 6,4,9}, {4,5,9, 6,9,9}, {5,10,9, 6,10,9}, {4,11,9, 6,11,9}, 
    			{3,0,8, 3,11,8}, {7,0,8, 7,11,8}, 
    			{2,0,7, 2,1,7}, {2,3,7, 2,10,7}, {8,0,7, 8,11,7}, 
    			{1,0,4, 1,9,6}, {1,10,5, 1,10,5}, {9,0,4, 9,10,6}, {9,11,4, 9,11,4}, {9,11,6, 9,11,6}, {9,12,5, 9,12,5}, 
    			{2,0,3, 2,0,3}, {2,2,3, 2,10,3}, {7,7,3, 7,10,3}, {8,0,3, 8,1,3}, {8,3,3, 8,6,3}, {8,9,3, 8,10,3}, 
    			{3,0,2, 3,10,2}, {3,0,2, 3,10,2}, {7,0,2, 7,6,2}, {7,9,2, 7,11,2}, 
    			{4,0,1, 6,2,1}, {5,3,1, 6,3,1}, {4,4,1, 5,4,1}, {4,5,1, 6,8,1}, {4,9,1, 4,9,1}, {6,9,1, 6,9,1}, {4,10,1, 6,11,1}, {5,12,1, 5,12,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
            
        	// Cracked Stone Brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 2, this.materialType, this.biome, this.disallowModSubs); Block biomeCrackedStoneBrickBlock = (Block)blockObject[0]; int biomeCrackedStoneBrickMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{5,4,9}, {4,10,9}, {5,12,9}, 
        		{2,2,7}, {2,11,7}, 
        		{1,10,4}, {1,11,5}, {1,10,6}, {9,11,5}, 
        		{2,1,3}, {2,11,3}, {8,2,3}, {8,11,3}, 
        		{3,11,2}, 
        		{4,3,1}, {6,4,1}, {5,9,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCrackedStoneBrickBlock, StructureVillageVN.getMetadataWithOffset(biomeCrackedStoneBrickBlock, biomeCrackedStoneBrickMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Ramparts
    			{6,12,9, 0}, 
    			{3,12,8, 3}, {7,12,8, 3}, 
    			{8,12,7, 0}, 
    			{9,12,6, 3}, 
    			{9,12,4, 2}, 
    			{2,12,3, 1}, 
    			{3,12,2, 2}, {7,12,2, 2}, 
    			{4,12,1, 1}, {6,12,1, 0}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
    		
    		
    		// Stone Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 5, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickSlabLowerBlock = (Block)blockObject[0]; int biomeStoneBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{9,7,2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickSlabLowerBlock, biomeStoneBrickSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeStoneBrickSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw, biomeStoneBrickSlabLowerMeta);
    		}
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front house foundation
    			{4,0,8, 4,0,8}, 
    			{3,0,7, 3,0,7}, 
    			{2,0,4, 2,1,4}, {3,0,4, 3,0,4}, {3,0,3, 3,1,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
        	// Gravel
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.gravel, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGravelBlock = (Block)blockObject[0]; int biomeGravelMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	// Exterior
        		{7,6,1}, {8,6,1}, {8,6,2}, {8,7,3}, {9,7,3}, {8,8,3}, {8,7,4}, 
        		// Interior
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeGravelBlock, biomeGravelMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{2,11,4, 2,11,4}, {3,11,3, 3,11,5}, 
            	{4,11,2, 4,11,8}, {5,11,2, 5,11,7}, {6,11,2, 6,11,8}, 
            	{7,11,3, 7,11,7}, {8,11,4, 8,11,6}, 
            	// Floor
            	{2,6,5, 2,6,6}, {3,6,3, 3,6,5}, {4,6,2, 4,6,5}, 
            	{4,6,7, 6,6,8}, 
            	{5,6,2, 5,6,3}, {6,6,2, 6,6,5}, {7,6,3, 7,6,7}, {8,6,4, 8,6,5}, 
            	// Jar pedestal
            	{2,7,5, 2,7,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
        	// Grass (unaltered)
        	for(int[] uvwuvw : new int[][]{
            	{2,6,4, 2,6,4}, {8,6,6, 8,6,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
        		{8,7,6}, 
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
            
        	
            // Tall Grass
            for (int[] uvws : new int[][]{ // s is size: 0=Grass, 1=Tall Grass
            	// Exterior
            	{7,7,0, 1}, {10,7,1, 1}, {10,7,4, 1}, 
            	// Interior
            	{2,7,4, 1}, 
            })
            {
    			if (uvws[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvws[0], uvws[1], uvws[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvws[0], uvws[1], uvws[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvws[0], uvws[1]+1, uvws[2], structureBB);
    			}
            }
            
            
            // Water, except for top
            for(int[] uvwuvw : new int[][]{
            	// Below the plank flooring
            	{4,1,8, 6,5,8}, 
            	{3,1,7, 7,5,7}, 
            	{2,1,6, 8,1,6}, {2,2,6, 6,3,6}, {8,2,6, 8,5,6}, {7,3,6, 7,5,6}, {6,4,6, 6,5,6}, {5,5,6, 5,5,6}, {2,4,6, 4,5,6}, 
            	{2,1,5, 2,5,5}, {3,1,5, 3,1,5}, {3,3,5, 3,5,5}, {4,1,5, 8,5,5}, 
            	{2,2,4, 2,5,4}, {3,1,4, 8,5,4}, 
            	{3,2,3, 7,5,3}, {4,1,3, 6,1,3}, 
            	{4,2,2, 4,2,2}, {4,3,2, 6,5,2}, {6,2,2, 6,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
        	
        	
        	// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{3,2,5, 1, 1, 0}, 
            	{7,2,6, 3, -1, 0}, 
            	{5,4,6, 2, 2, 0}, 
            })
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
            
            
            // Water for random lilypads
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	// Plank flooring level
            	{3,6,6, 3,6,7}, 
            	{4,6,6, 6,6,6}, 
            	{5,6,4, 5,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            	waterCoords = FunctionsVN.addRangeOfCoordinates(Blocks.water, Blocks.water, null, waterCoords, uvwuvw);
            }
    		
    		
    		// Lilypads, placed randomly
            if (this.villageType != FunctionsVN.VillageType.DESERT && this.villageType != FunctionsVN.VillageType.SNOWY)
            {
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(structureBB.minX, structureBB.minY, structureBB.minZ)
            			);
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.36+randomFromXYZ.nextFloat()*0.08, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
        		}
            }
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
            Block trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{8,7,5}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{2,8,5}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
    		
    		
    		// Arcane Stone Bricks
    		Block arcaneStoneBrickBlock = Blocks.stonebrick; int arcaneStoneBrickMeta = 0;
    		trymodblock = Block.getBlockFromName(ModObjects.blockCosmeticSolid_Thc); // Meta 7 for Arcane Stone Bricks
			if (trymodblock != null) {arcaneStoneBrickBlock = trymodblock; arcaneStoneBrickMeta = 7;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{4,12,4}, {6,12,4}, {6,12,6}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneStoneBrickBlock, arcaneStoneBrickMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Arcane Stone Block
    		blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block arcaneStoneBlockBlock = (Block)blockObject[0]; int arcaneStoneBlockMeta = (Integer)blockObject[1];
    		trymodblock = Block.getBlockFromName(ModObjects.blockCosmeticSolid_Thc); // Meta 6 for Arcane Stone Block
			if (trymodblock != null) {arcaneStoneBlockBlock = trymodblock; arcaneStoneBlockMeta = 6;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{6,13,4}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneStoneBlockBlock, arcaneStoneBlockMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Arcane Pedestal
    		blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block arcanePedestalBlock = (Block)blockObject[0]; int arcanePedestalMeta = (Integer)blockObject[1];
    		trymodblock = Block.getBlockFromName(ModObjects.blockStoneDevice_Thc); // Meta 1 for Arcane Pedestal
			if (trymodblock != null) {arcanePedestalBlock = trymodblock; arcanePedestalMeta = 1;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
    			{5,12,2}, {5,12,5}, 
    			{7,12,3}, {8,12,5}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcanePedestalBlock, arcanePedestalMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{4,10,3, 4,10,3}, 
            	{6,10,7, 6,10,7}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{4,9,3}, 
            	{6,9,7}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Tallow candles which become sitting lanterns if Thc is not available, or upright torches if neither are available
        	int tallowCandleColor = GeneralConfig.useVillageColors ? this.townColor : 10; // Purple
            blockObject = ModObjects.chooseModLanternBlock(false); Block tallowCandleOrSittingLanternBlock = (Block)blockObject[0]; int tallowCandleOrSittingLanternMeta = (Integer)blockObject[1];
        	Block testBlock = ModObjects.getThaumcraftTallowCandle();
        	if (testBlock!=null)
    		{
        		tallowCandleOrSittingLanternBlock = testBlock;
        		tallowCandleOrSittingLanternMeta = tallowCandleColor;
        	}
        	for (int[] uvwo : new int[][]{
            	{9,13,5}, 
            	{5,13,1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, tallowCandleOrSittingLanternBlock, tallowCandleOrSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,12,5, -1}, 
            	{5,13,9, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{5,7,8, 5,11,8, 2}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{7,7,2, 3, 0, 1}, 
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
    				
    				{5,12,0, 2, 10}, // Purple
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
    		
    		
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,2,2, 0}, 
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
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Front wall
        			{2,9,2, 2}, 
        			{6,11,0, 2}, 
        			{5,10,0, 2}, {6,10,0, 2}, 
        			{4,9,0, 2}, {5,9,0, 2}, {6,9,0, 2}, 
        			{4,8,0, 2}, {5,8,0, 2}, {6,8,0, 2}, 
        			{5,7,0, 2}, 
        			// Left wall
        			{0,9,4, 3},
        			// Back wall
        			{4,10,10, 0}, {5,10,10, 0}, {6,9,10, 0}, {5,7,10, 0}, 
        			{8,10,8, 0}, {9,9,7, 0}, {9,8,7, 0}, {9,7,7, 0}, 
        			// Right wall
        			{7,10,1, 1}, 
        			{10,10,5, 1}, {10,10,6, 1}, {10,9,6, 1}, 
//        			{9,8,7, 1}, 
        			{8,9,8, 1}, {8,8,8, 1}, {8,7,8, 1}, 
        			{7,9,9, 1}, 
        			// Arcane structure
        			{6,12,5, 0}, 
        			{5,12,4, 3}, {7,12,4, 1}, 
        			{6,12,3, 2}, 
        			{6,13,5, 0}, 
        			{5,13,4, 3}, {7,13,4, 1}, 
        			{6,13,3, 2}, 
        			
        			{3,12,4, 3}, {4,12,5, 0}, {5,12,6, 3}, 
        			// Hole in roof
        			{2,11,5, 3}, {3,11,6, 0}, 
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
            	
            	// Entity positions
            	int[][] entity_pos = new int[][] {
            		// Upstairs
            		{4,12,8}, {6,12,8}, 
            		{4,12,7}, {5,12,7}, {6,12,7}, {7,12,7}, 
            		{4,12,6}, {5,12,6}, {7,12,6}, {8,12,6}, 
            		{3,12,5}, {4,12,5}, {6,12,5}, {7,12,5}, 
            		{2,12,4}, {3,12,4}, {5,12,4}, {7,12,4}, {8,12,4}, 
            		{3,12,3}, {4,12,3}, {5,12,3}, {6,12,3}, 
            		{4,12,2}, {6,12,2}, 
            		// Downstairs
            		{4,7,8}, {5,7,8}, {6,7,8}, 
            		{4,7,7}, {5,7,7}, {6,7,7}, {5,7,7}, 
            		{7,7,6}, 
            		{3,7,5}, {4,7,5}, {6,7,5}, {7,7,5}, 
            		{3,7,4}, {4,7,4}, {6,7,4}, {7,7,4}, 
            		{3,7,3}, {4,7,3}, {5,7,3}, {6,7,3}, 
            		{4,7,2}, {5,7,2}, {6,7,2}, 
            		// Outside
            		{7,7,2}, {8,7,2}, 
            		{7,7,1}, {8,7,1}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	// Convert to ArrayList so you can shuffle it
            	ArrayList<int[]> entityPosList = new ArrayList<int[]>();
            	for (int[] array : entity_pos) {entityPosList.add(array);}
            	Collections.shuffle(entityPosList);
            	
            	
            	int[] chosenPos = entityPosList.get(0);
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Swamp Bank --- //
	// designed by AstroTibs

	public static class SwampBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"          ",
    			" FFFFF    ",
    			" FFFFF    ",
    			" FFFFF    ",
    			" FFFFF    ",
    			" FFFFF    ",
    			" FFFFF    ",
    			"          ",
    			"          ",
    			"          ",
    			"   FFFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 6; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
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
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Frame
            	{1,5,9, 1,10,9}, {8,5,9, 8,10,9}, 
            	{1,5,4, 1,10,4}, {8,5,4, 8,10,4}, 
            	// Front awning
            	{1,5,2, 1,9,2}, {8,5,2, 8,9,2}, 
            	// Counter
            	{3,1,5, 3,7,5}, {3,7,6, 3,7,7}, {4,7,7, 6,7,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            // Extend down to the ground
    		for(int[] uvw : new int[][]{
            	// Frame
    			{8,4,9}, 
            	{8,4,4}, 
            	// Front awning
            	{1,4,2}, {8,4,2}, 
    			})
    		{
    			this.func_151554_b(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Windows
            	{1,9,6, 1,9,7}, {8,9,6, 8,9,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,10,5, 1,10,8}, 
            	{1,8,5, 1,9,5}, {1,8,8, 1,9,8}, 
            	{1,7,5, 1,7,8}, 
            	
            	// Front wall
            	{2,9,4, 7,10,4}, 
            	{3,8,4, 3,8,4}, {6,8,4, 6,8,4}, 
            	{2,7,4, 3,7,4}, {6,7,4, 7,7,4}, 
            	
            	// Right wall
            	{8,10,5, 8,10,8}, 
            	{8,8,5, 8,9,5}, {8,8,8, 8,9,8}, 
            	{8,7,5, 8,7,8}, 
            	
            	// Back wall
            	{2,7,9, 7,10,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Windows
            	{1,8,6, 1,8,7}, {8,8,6, 8,8,7}, 
            	{2,8,4, 2,8,4}, {7,8,4, 7,8,4}, 
            	// Bar suspension
            	{3,10,7, 3,10,7}, {6,10,7, 6,10,7}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{1,6,6, 8,6,8}, {2,6,9, 7,6,9}, 
            	{1,6,5, 1,6,5}, {4,6,5, 8,6,5}, 
            	// Under the doorway
            	{4,6,4, 5,6,4}, 
            	// Balcony
            	{1,6,3, 8,6,3}, 
            	{2,6,2, 7,6,2}, 
            	{1,6,1, 8,6,1}, 
            	// Front awning
            	{2,9,2, 7,9,2}, 
            	// Interior drop bar to keep the villager in
            	{3,9,5, 3,9,7}, {4,9,7, 7,9,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{1,9,1, 8,9,1}, {1,10,3, 8,10,3}, 
            	// Front walkway
            	{3,6,0, 6,6,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Basement
    			// Floor
    			{1,0,4, 5,0,9}, 
    			// Walls
    			{1,1,9, 5,4,9}, 
    			{1,1,5, 1,4,8}, {5,1,5, 5,4,8}, 
    			{1,1,4, 5,4,4}, 
    			// Ceiling
    			{4,4,5, 4,4,5}, {2,4,6, 4,4,8}, 
    			// Against the post
    			{2,1,5, 2,1,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
            // Extend posts down to the ground
    		for(int u = 1; u <= 5; u++)
    		{
    			for(int w = 4; w <= 9; w++)
        		{
    				this.func_151554_b(world, Blocks.cobblestone, 0, u, 0, w, structureBB);
        		}
    		}
            
    		
            // Clear out basement
            for(int[] uvwuvw : new int[][]{
            	{3,1,6, 4,1,6}, 
            	{2,2,8, 3,2,8}, {2,2,6, 4,2,7}, 
            	{2,3,8, 4,3,8}, {2,3,7, 2,3,7}, {4,3,5, 4,3,7}, {2,3,6, 3,3,6}, 
            	})
            {
            	this.fillWithAir(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5]);	
            }
            
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Front Stairs
            	{2,1,6, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Basement desk
        		{4,1,7, 2+4}, {4,1,8, 3+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{7,7,7, 1, 1, 0}, 
            	// To basement
            	{2,6,5, 1, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,7,4, 2, 1, 1}, {5,7,4, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
//            // Biome top block
//            for(int[] uvwuvw : new int[][]{
//            	// Left wall
//            	{1,5,6, 3,5,6}, 
//            	{1,5,5, 1,5,5}, 
//            	{2,5,4, 3,5,4}, 
//            	})
//            {
//            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
//            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{2,2,5, 2,5,5, 3}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{4,2,8}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
    		
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,11,9, 8,11,9}, 
    			{1,11,6, 1,11,8}, {8,11,6, 8,11,8}, {3,11,7, 6,11,7}, 
    			{1,11,5, 8,11,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
    		
    		
    		// Brick Blocks
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_block, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickBlock = (Block)blockObject[0]; int biomeBrickMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{2,11,8, 7,11,8}, 
        		{2,11,7, 2,11,7}, {7,11,7, 7,11,7}, 
        		{2,11,6, 7,11,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickBlock, biomeBrickMeta, biomeBrickBlock, biomeBrickMeta, false);	
    		}
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Balcony
        		{3,9,3}, {6,9,3}, 
        		// Interior
        		{2,10,8}, {7,10,8}, 
        		{2,10,5}, {7,10,5}, 
        		// Basement
            	{3,3,7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		// Upstairs
        		{4,7,5, 4,7,6, GeneralConfig.useVillageColors ? this.townColor3 : 15}, // Black
        		{5,7,5, 5,7,6, GeneralConfig.useVillageColors ? this.townColor2 : 13}, // Green
        		{6,7,5, 6,7,6, GeneralConfig.useVillageColors ? this.townColor3 : 15}, // Black
        		{7,7,5, 7,7,6, GeneralConfig.useVillageColors ? this.townColor2 : 13}, // Green
        		// Basement
        		{2,1,7, 3,1,8, GeneralConfig.useVillageColors ? this.townColor4 : 14}, // Red
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{4,1,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,2,5, 0}, 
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
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Left wall
        			            {0,10,4, 3}, 
        			{0,9,9, 3}, {0,9,4, 3}, 
        			{0,8,9, 3}, 
        			{0,7,9, 3}, 
        			{0,6,9, 3}, 
        			// Back wall
        			{7,10,10, 0}, {6,10,10, 0}, {2,10,10, 0}, {1,10,10, 0}, 
        			{7,9,10, 0}, {6,9,10, 0}, {2,9,10, 0}, {1,9,10, 0}, 
        			{7,8,10, 0},             {2,8,10, 0}, {1,8,10, 0}, 
        			{7,7,10, 0},             {2,7,10, 0}, 
        			{7,6,10, 0},             {2,6,10, 0}, 
        			// Right wall 
        			{9,8,8, 1}, 
        			{9,7,8, 1}, 
        			{9,6,8, 1}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{2,7,8}, {3,7,8}, {4,7,8}, {5,7,8}, {6,7,8}, {7,7,8}, 
            		{2,7,7}, 
            		{2,7,6}, 
            		{2,7,5}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{5,8,3, 0}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                    	itemFrame.setDisplayedItem(new ItemStack(Items.clock));
                		
                    	world.spawnEntityInWorld(itemFrame);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
    
	
	// --- Grove Wizard Tower --- //
	// designed by AstroTibs and Dakotah2468

	public static class GroveWizardTower extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"   F   F   ",
    			"   FFFFF   ",
    			" FFFFFFFFF ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			" FFFFFFFFF ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"     F     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 15;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public GroveWizardTower() {}

		public GroveWizardTower(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GroveWizardTower buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveWizardTower(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{0,0,13}, {10,0,13}, 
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
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front house foundation
    			{3,0,2, 3,0,5}, {7,0,2, 7,0,5}, 
    			{4,0,1, 6,0,1}, 
    			// Tower
    			{4,0,10, 6,3,10}, 
    			{3,0,7, 3,3,9}, {7,0,7, 7,3,9}, 
    			// Tower windows
    			{3,5,7, 3,5,7}, {3,5,9, 3,5,9}, 
    			{3,7,7, 3,7,7}, {3,7,9, 3,7,9}, 
    			{7,5,7, 7,5,7}, {7,5,9, 7,5,9}, 
    			{7,7,7, 7,7,7}, {7,7,9, 7,7,9}, 
    			{4,5,10, 4,5,10}, {4,7,10, 4,7,10}, 
    			{6,5,10, 6,5,10}, {6,7,10, 6,7,10}, 
    			// Tower door
    			{4,6,6, 4,7,6}, {6,6,6, 6,7,6}, 
    			{4,5,6, 6,5,6}, 
    			// Expanded walls - Dakotah2468
    			{4,0,11, 6,2,11}, 
    			{2,0,7, 2,2,9}, {8,0,7, 8,2,9}, 
    			{4,9,5, 6,9,5}, 
        		{2,9,7, 2,9,9}, {4,9,11, 6,9,11}, {8,9,7, 8,9,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stair
        		{5,0,0, 5,0,0, 3}, 
        		
        		// Tower buttressing - Dakotah2468
        		{4,8,5, 6,8,5, 3+4}, 
        		{2,8,7, 2,8,9, 0+4}, {4,8,11, 6,8,11, 2+4}, {8,8,7, 8,8,9, 1+4}, 
        		{2,3,7, 2,3,9, 0}, {4,3,11, 6,3,11, 2}, {8,3,7, 8,3,9, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
        	// Stripped Log (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{4,3,1, 6,3,1},
    			{4,4,6, 6,4,6}, {4,4,10, 6,4,10}, 
    			{4,8,6, 6,8,6}, {4,8,10, 6,8,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Side windows
            	{3,2,2, 3,2,2}, {3,2,5, 3,2,5}, {7,2,2, 7,2,2}, {7,2,5, 7,2,5}, 
            	// Tower
            	{3,4,7, 3,4,9}, {7,4,7, 7,4,9}, 
            	{3,8,7, 3,8,9}, {7,8,7, 7,8,9}, 
            	// Balcony
            	{4,5,0, 4,5,5}, {6,5,0, 6,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
        	
        	// Stripped Log (Vertical)
            blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{3,0,1, 3,3,1}, {7,0,1, 7,3,1}, 
            	// Tower
            	{3,0,10, 3,9,10}, {7,0,10, 7,9,10}, 
            	{3,0,6, 3,9,6}, {7,0,6, 7,9,6}, 
            	// Buttresses - Dakotah2468
            	{3,0,10, 3,3,11}, {7,0,10, 7,3,11}, 
            	{2,0,10, 2,3,10}, {8,0,10, 8,3,10}, 
            	{2,0,6, 2,3,6}, {8,0,6, 8,3,6}, 
            	
            	{3,8,10, 3,9,11}, {7,8,10, 7,9,11}, 
            	{2,8,10, 2,9,10}, {8,8,10, 8,9,10}, 
            	{2,8,6, 2,9,6}, {8,8,6, 8,9,6}, 
            	{3,8,5, 3,9,5}, {7,8,5, 7,9,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Downstairs ceiling
            	{5,5,1, 5,5,5}, 
            	// Front table
            	{6,1,4, 6,1,4}, 
            	// Back table
            	{5,1,9, 5,1,9}, 
            	
            	// Tower roof - Dakotah2468
            	{3,9,12, 7,9,12}, 
            	
            	{1,9,6, 1,9,10}, {9,9,6, 9,9,10}, 
            	 
            	{3,9,4, 7,9,4}, 
            	
            	{4,10,10, 6,10,10}, 
            	{3,10,7, 3,10,9}, {7,10,7, 7,10,9}, 
            	{4,10,6, 6,10,6}, 
            	
            	{4,11,9, 6,11,9}, 
            	{4,11,8, 4,11,8}, {6,11,8, 6,11,8}, 
            	{4,11,7, 6,11,7}, 
            	
            	{4,12,8, 4,12,8}, {5,12,7, 5,12,9}, {6,12,8, 6,12,8}, 
            	
            	{5,13,8, 5,13,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		

    		// Stained Terracotta, or Concrete if white
        	Block concreteOrTerracottaBlock = Blocks.stained_hardened_clay; int concreteOrTerracottaMeta = GeneralConfig.useVillageColors ? townColor2 : 14; // Red
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor2 : 14); // Red
        	if (concreteOrTerracottaMeta==0 && tryConcrete != null) {concreteOrTerracottaBlock = (Block) tryConcrete[0]; concreteOrTerracottaMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{3,1,2, 3,1,5}, {3,3,2, 3,4,5}, 
            	// Right wall
            	{7,1,2, 7,1,5}, {7,3,2, 7,4,5}, 
            	// Front wall
            	{3,4,1, 7,4,1}, 
            	{4,1,1, 4,2,1}, {6,1,1, 6,2,1}, 
//            	// Tower top
//            	{5,11,8, 5,12,8},
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteOrTerracottaBlock, concreteOrTerracottaMeta, concreteOrTerracottaBlock, concreteOrTerracottaMeta, false);	
    		}
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Downstairs
            	{5,3,2, 0}, 
            	{5,4,5, 2}, {5,4,7, 0}, 
            	// Balcony
            	{4,7,0, -1}, {6,7,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling beam
            	{4,3,5, 6,3,5}, 
            	// Stairwell
            	{4,2,9, 4,2,9}, {6,3,9, 6,3,9}, {4,5,7, 5,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Shelves
            	{4,3,2, 4,3,2}, {6,3,2, 6,3,2}, 
            	// Stairwell
            	{6,5,7, 6,5,7}, 
//            	// Tower roof skirt
//            	{2,9,4, 8,9,4}, 
//            	{1,9,5, 1,9,11}, {9,9,5, 9,9,11}, 
//            	{2,9,12, 8,9,12}, 
            	{4,10,11, 6,10,11}, 
            	{2,10,7, 2,10,9}, {8,10,7, 8,10,9}, 
            	{4,10,5, 6,10,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Lower roof
        		{3,5,1, 3,5,5, 0}, {7,5,1, 7,5,5, 1}, 
        		// Lower ceiling
        		{4,4,3, 4,4,5, 1+4}, {4,4,2, 6,4,2, 2+4}, {6,4,3, 6,4,5, 0+4}, 
//        		// Tower roof
//        		{2,9,5, 8,9,5, 2+4}, {2,9,6, 2,9,10, 1+4}, {2,9,11, 8,9,11, 3+4}, {8,9,6, 8,9,10, 0+4}, 
//        		{3,10,6, 7,10,6, 3}, {3,10,10, 7,10,10, 2}, 
//        		{3,10,7, 3,10,9, 0}, {7,10,7, 7,10,9, 1},
//        		{4,11,7, 6,11,7, 3}, {4,11,9, 6,11,9, 2}, 
//        		{4,11,8, 4,11,8, 0}, {6,11,8, 6,11,8, 1}, 
//        		// Tower ceiling
//        		{4,10,7, 6,10,7, 2+4}, {4,10,9, 6,10,9, 3+4}, 
//        		{4,10,8, 4,10,8, 1+4}, {6,10,8, 6,10,8, 0+4}, 
        		// Stairway
        		{4,1,7, 4,1,7, 3}, {4,2,8, 4,2,8, 3}, {5,3,9, 5,3,9, 0}, {6,4,8, 6,4,8, 2}, 
        		
            	// Buttress caps - Dakotah2468
        		{3,0,12, 3,0,12, 2}, {7,0,12, 7,0,12, 2}, 
        		{1,0,10, 1,0,10, 0}, {9,0,10, 9,0,10, 1}, 
        		{1,0,6, 1,0,6, 0}, {9,0,6, 9,0,6, 1}, 
        		
        		{3,4,11, 3,4,11, 2}, {7,4,11, 7,4,11, 2}, 
        		{2,4,10, 2,4,10, 0}, {8,4,10, 8,4,10, 1}, 
        		{2,4,6, 2,4,6, 0}, {8,4,6, 8,4,6, 1}, 
        		
        		{3,7,11, 3,7,11, 2+4}, {7,7,11, 7,7,11, 2+4}, 
        		{2,7,10, 2,7,10, 0+4}, {8,7,10, 8,7,10, 1+4}, 
        		{2,7,6, 2,7,6, 0+4}, {8,7,6, 8,7,6, 1+4}, 
        		{3,7,5, 3,7,5, 3+4}, {7,7,5, 7,7,5, 3+4}, 
        		
        		// Tower ceiling - Dakotah2468
        		{4,10,9, 6,10,9, 3+4}, 
        		{4,10,8, 4,10,8, 1+4}, {6,10,8, 6,10,8, 0+4}, 
        		{4,10,7, 6,10,7, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Lower roof
    			{3,5,0, 3,5,0, 0}, {7,5,0, 7,5,0, 1}, 
    			{2,4,5, 2,4,5, 0+4}, {8,4,5, 8,4,5, 1+4}, 
    			{2,4,2, 2,4,4, 0}, {8,4,2, 8,4,4, 1}, 
    			{2,4,1, 2,4,1, 0+4}, {8,4,1, 8,4,1, 1+4}, 
        		{3,4,0, 3,4,0, 3+4}, {5,5,0, 5,5,0, 3+4}, {7,4,0, 7,4,0, 3+4}, 
        		
        		// Tower roof - Dakotah2468
        		{4,11,10, 4,11,10, 2}, {6,11,10, 6,11,10, 2}, 
        		{3,11,9, 3,11,9, 0}, {7,11,9, 7,11,9, 1}, 
        		{3,11,7, 3,11,7, 0}, {7,11,7, 7,11,7, 1}, 
        		{4,11,6, 4,11,6, 3}, {6,11,6, 6,11,6, 3}, 

            	// Buttress caps - Dakotah2468
        		{5,13,9, 5,13,9, 2}, 
        		{4,13,8, 4,13,8, 0}, {6,13,8, 6,13,8, 1}, 
        		{5,13,7, 5,13,7, 3}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
            	// Tower roof - Dakotah2468
        		{4,12,9}, {6,12,9}, 
        		{4,12,7}, {6,12,7}, 
        		
        		{5,11,10}, 
            	{3,11,8}, {7,11,8}, 
            	{5,11,6}, 
            	
            	{3,10,10}, {7,10,10}, 
            	{3,10,6}, {7,10,6}, 
            	
            	{2,9,11}, {8,9,11}, 
            	{2,9,5}, {8,9,5}, 
            	
            	// Tower ceiling
            	{5,14,8}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
            	// Tower roof skirt - Dakotah2468
            	{3,10,11, 3,10,11}, {7,10,11, 7,10,11}, 
            	{2,10,10, 2,10,10}, {8,10,10, 8,10,10}, 
            	{2,10,6, 2,10,6}, {8,10,6, 8,10,6}, 
            	{3,10,5, 3,10,5}, {7,10,5, 7,10,5}, 
            	
    			{0,9,6, 0,9,10}, {1,9,11, 1,9,11}, {2,9,12, 2,9,12}, {3,9,13, 7,9,13}, {8,9,12, 8,9,12}, {9,9,11, 9,9,11}, {10,9,6, 10,9,10}, 
            	{1,9,5, 1,9,5}, {2,9,4, 2,9,4}, {3,9,3, 7,9,3}, {8,9,4, 8,9,4}, {9,9,5, 9,9,5}, 
            	            	
    			// Lower Corners
        		{2,5,6, 2,5,6}, {8,5,6, 8,5,6}, 
        		{2,5,0, 2,5,0}, {8,5,0, 8,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{5,1,1, 2, 1, 0}, 
            	// Balcony
            	{5,6,6, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{4,6,0, 4,6,5}, {6,6,0, 6,6,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{5,6,0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Left
        		{3,2,3, 3,2,4, (GeneralConfig.useVillageColors? this.townColor3 : 4)}, // Yellow
        		{7,2,3, 7,2,4, (GeneralConfig.useVillageColors? this.townColor3 : 4)}, // Yellow
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwuvwm : new int[][]{
        		// Left
        		{3,7,8, 3,7,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		{3,6,7, 3,6,9, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
            	{3,5,8, 3,5,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		// Right
        		{7,7,8, 7,7,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		{7,6,7, 7,6,9, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
            	{7,5,8, 7,5,8, (GeneralConfig.useVillageColors? this.townColor : 0)}, // White
        		// Back
        		{5,7,10, 5,7,10, (GeneralConfig.useVillageColors? this.townColor3 : 4)}, // Yellow
        		{4,6,10, 6,6,10, (GeneralConfig.useVillageColors? this.townColor3: 4)}, // Yellow
            	{5,5,10, 5,5,10, (GeneralConfig.useVillageColors? this.townColor3 : 4)}, // Yellow
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass, uvwuvwm[6], Blocks.stained_glass, uvwuvwm[6], false);
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{5,6,1, 5,6,5, (GeneralConfig.useVillageColors ? this.townColor3 : 6)}, // Pink
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
            		1,  // Poppy
            		2,  // Dandelion
            		3,  // Oak Sapling
//            		4,  // Spruce Sapling
            		5,  // Birch Sapling
//            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
//            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{6,2,4, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
//        		{5,2,9, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
        	
        	// Tallow candles which become sitting lanterns if Thc is not available, or upright torches if neither are available
        	int tallowCandleColor = GeneralConfig.useVillageColors ? this.townColor3 : 6; // Pink
            blockObject = ModObjects.chooseModLanternBlock(false); Block tallowCandleOrSittingLanternBlock = (Block)blockObject[0]; int tallowCandleOrSittingLanternMeta = (Integer)blockObject[1];
        	Block testBlock = ModObjects.getThaumcraftTallowCandle();
        	if (testBlock!=null)
    		{
        		tallowCandleOrSittingLanternBlock = testBlock;
        		tallowCandleOrSittingLanternMeta = tallowCandleColor;
        	}
        	for (int[] uvwo : new int[][]{
            	{5,2,9}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, tallowCandleOrSittingLanternBlock, tallowCandleOrSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(hangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
            	{5,9,8, 5,10,8}, 
            	// Extended because of Dakotah2468 additions
            	{5,11,8, 5,11,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
            	{5,8,8}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{4,0,2, 2, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,2, 3, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,2, 2, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,3, 1, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,3, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,3, 1, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,4, 3, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,4, 2, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,4, 3, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,5, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,5, 1, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,5, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,6, 2, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,6, 3, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,6, 2, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,7, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,7, 1, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,7, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,8, 3, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,8, 2, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,8, 3, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		
        		{4,0,9, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{5,0,9, 1, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
        		{6,0,9, 0, GeneralConfig.useVillageColors ? this.townColor3: 6}, // Pink
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(uvwoc[4], StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwoc[4], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{4,3,6, 0, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
    				{5,3,6, 0, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
    				{6,3,6, 0, 1, GeneralConfig.useVillageColors ? this.townColor: 0}, // White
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
    		
    		
        	// Patterned banners
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{5,4,0, 2, 0}, // White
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
    		
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,1,9, 1}, 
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
    		
    		
    		// Arcane Worktable
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block arcaneWorktableBlock = (Block)blockObject[0]; int arcaneWorktableMeta = (Integer)blockObject[1];
            Block trymodblock = Block.getBlockFromName(ModObjects.blockTable_Thc); // Meta 15 for Arcane Worktable
			if (trymodblock != null) {arcaneWorktableBlock = trymodblock; arcaneWorktableMeta = 15;}
    		
    		for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{5,1,8}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, arcaneWorktableBlock, arcaneWorktableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Warded Jar - nothing if fails
    		Block wardedJarBlock = Block.getBlockFromName(ModObjects.blockJar_Thc); int wardedJarMeta = 0; // Meta 0 for empty
    		if (wardedJarBlock == null)
    		{
    			blockObject = ModObjects.chooseModJarBlock(this.materialType.woodMeta);
    			if (blockObject!=null)
    			{
    				wardedJarBlock = (Block)blockObject[0]; wardedJarMeta = (Integer)blockObject[1];
    			}
    		}
    		if (wardedJarBlock != null)
    		{
    			for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            		{4,6,7}, 
               		})
            	{
                	this.placeBlockAtCurrentPosition(world, wardedJarBlock, wardedJarMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
    		}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		                  {6,1,9},
            		                  {6,1,8},
            		         {5,1,7}, {6,1,7},
            		{4,1,6}, {5,1,6}, {6,1,6},
            		{4,1,5}, {5,1,5}, {6,1,5},
            		{4,1,4}, {5,1,4}, 
            		{4,1,3}, {5,1,3}, {6,1,3},
            		{4,1,2}, {5,1,2}, {6,1,2},
            		// Stairwell
            		{4,3,9},          {6,4,9}, 
            		// Upstairs
            		{5,6,1}, {5,6,2}, {5,6,3}, {5,6,4}, {5,6,5}, {5,6,6}, {5,6,7}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftWizardID == -1 ? 2 : ModConfigs.thaumcraftWizardID;}
	}
	
    
	// --- Grove Bank --- //
	// designed by jss2a98aj

	public static class GroveBank extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"             ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			" FFFFFFFFFFF ",
    			"    FFF      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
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

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{12,0,0},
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

        	
        	// Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stair
        		{5,0,0, 5,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }

    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Back foundation
    			{1,0,8, 11,0,8}, 
    			// Side foundations
    			{1,0,2, 1,0,7}, {11,0,2, 11,0,7}, 
    			// Front foundation
    			{1,0,1, 4,0,1}, {6,0,1, 11,0,1}, 
    			// Front steps
    			{4,0,0, 4,0,0}, {6,0,0, 6,0,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		

    		// Stained Terracotta, or Concrete if white
        	Block concreteOrTerracottaBlock = Blocks.stained_hardened_clay; int concreteOrTerracottaMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteOrTerracottaMeta==0 && tryConcrete != null) {concreteOrTerracottaBlock = (Block) tryConcrete[0]; concreteOrTerracottaMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back wall
    			{5,6,7, 5,6,7}, {7,6,7, 7,6,7}, 
    			{4,4,7, 8,4,7}, 
    			{2,1,8, 3,3,8}, {4,1,7, 8,3,7}, {9,1,8, 10,3,8}, 
    			// Side walls
    			{1,1,6, 1,3,7}, {11,1,6, 11,3,7}, 
    			{2,1,4, 2,4,5}, {10,1,4, 10,4,5}, 
    			{1,1,2, 1,3,3}, {11,1,2, 11,3,3}, 
    			// Front wall
    			{5,6,2, 5,6,2}, {7,6,2, 7,6,2}, 
    			{4,4,2, 8,4,2}, 
    			{2,1,1, 3,3,1}, {4,1,2, 4,3,2}, {5,3,2, 5,3,2}, {6,1,2, 8,3,2}, {9,1,1, 10,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteOrTerracottaBlock, concreteOrTerracottaMeta, concreteOrTerracottaBlock, concreteOrTerracottaMeta, false);	
    		}
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front entrance
            	{4,1,0, 4,1,0}, {6,1,0, 6,1,0}, 
            	// Roof support
            	{3,3,9, 3,3,9}, {9,3,9, 9,3,9}, 
            	{0,3,6, 0,3,6}, {12,3,6, 12,3,6}, 
            	{0,3,3, 0,3,3}, {12,3,3, 12,3,3}, 
            	{3,3,0, 3,3,0}, {9,3,0, 9,3,0}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0];
        	for(int[] uvwoo : new int[][]{
        		// u,v,w
        		// Orientation:  0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// isOpen (0=no, 1=yes)
        		{7,1,6, 1, 0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Lower ceiling
            	{2,4,6, 2,4,7}, {10,4,6, 10,4,7}, 
            	{3,4,7, 3,4,7}, {9,4,7, 9,4,7},
            	{3,4,4, 3,4,5}, {4,4,3, 4,4,6}, {8,4,3, 8,4,6}, {9,4,4, 9,4,5}, 
            	{3,4,2, 3,4,2}, {9,4,2, 9,4,2}, 
            	{2,4,2, 2,4,3}, {10,4,2, 10,4,3}, 
            	// Upper roof
            	{5,6,3, 7,6,6}, 
            	// Separating wall
            	{7,3,6, 7,3,6}, 
            	{7,1,3, 7,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Side Supports
            	{1,1,8, 1,3,8}, {4,1,8, 4,3,8}, {8,1,8, 8,3,8}, {11,1,8, 11,3,8}, 
            	{1,1,4, 1,3,5}, {11,1,4, 11,3,5}, 
            	{1,1,1, 1,3,1}, {11,1,1, 11,3,1}, 
            	// Front and back upper floor
            	{6,5,7, 6,7,7}, 
            	{6,5,2, 6,7,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Entryway
            	{4,1,1, 4,1,1}, {6,1,1, 6,1,1}, 
            	// Ceiling beams
            	{4,5,2, 4,5,7}, {8,5,2, 8,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Corner seat
        		{2,1,3, 2,1,3, 3},  
        		// Front counter
        		{4,1,5, 4,1,5, 1+4}, {6,1,5, 6,1,5, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front counter
            	{5,1,5, 5,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Above iron gates
            	{5,4,5, 6,4,5}, {7,4,3, 7,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
        	
        	
        	// Smooth Stone Block
        	blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block smoothStoneBlock = (Block)blockObject[0]; int smoothStoneMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Behind the counter
            	{4,0,6, 7,0,6},
            	// Front entrance
            	{5,0,1, 5,0,2}, {4,0,3, 6,0,3}, 
            	
            	// Back room
            	{8,0,3, 9,0,6}, {10,0,6, 10,0,6}, {9,0,7, 10,0,7}, 
            	{10,0,3, 10,0,3}, {9,0,2, 10,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], smoothStoneBlock, smoothStoneMeta, smoothStoneBlock, smoothStoneMeta, false);
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{2,0,3, 2, GeneralConfig.useVillageColors ? this.townColor3: 4}, // Yellow
        		{3,0,3, 3, GeneralConfig.useVillageColors ? this.townColor3: 4}, // Yellow
        		{3,0,2, 0, GeneralConfig.useVillageColors ? this.townColor3: 4}, // Yellow
        		{2,0,2, 1, GeneralConfig.useVillageColors ? this.townColor3: 4}, // Yellow
        		
        		{3,0,4, 3, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{4,0,4, 2, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{3,0,5, 0, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{4,0,5, 1, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{5,0,4, 3, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{6,0,4, 2, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{5,0,5, 0, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		{6,0,5, 1, GeneralConfig.useVillageColors ? this.townColor2: 6}, // Pink
        		
        		{2,0,7, 2, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{3,0,7, 3, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{3,0,6, 0, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
        		{2,0,6, 1, GeneralConfig.useVillageColors ? this.townColor3: 13}, // Green
           		})
        	{
        		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(uvwoc[4], StructureVillageVN.chooseGlazedTerracottaMeta(uvwoc[3], this.coordBaseMode));
        		if (tryGlazedTerracotta != null)
            	{
        			this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
            	}
        		else
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwoc[4], uvwoc[0], uvwoc[1], uvwoc[2], structureBB);
        		}
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Roof Tile Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{5,7,1, 5,7,8, 0}, {7,7,1, 7,7,8, 1}, 
    			{4,6,1, 4,6,8, 0}, {8,6,1, 8,6,8, 1}, 
    			{3,5,1, 3,5,8, 0}, {9,5,1, 9,5,8, 1}, 
    			// Roof trim
    			{6,7,8, 6,7,8, 2+4}, 
    			{4,5,8, 4,5,8, 1+4}, {5,6,8, 5,6,8, 1+4}, {7,6,8, 7,6,8, 0+4}, {8,5,8, 8,5,8, 0+4}, 
    			
    			{6,7,1, 6,7,1, 3+4}, 
    			{4,5,1, 4,5,1, 1+4}, {5,6,1, 5,6,1, 1+4}, {7,6,1, 7,6,1, 0+4}, {8,5,1, 8,5,1, 0+4}, 
    			// Horns
    			{6,8,8, 6,8,8, 3}, {6,8,9, 6,8,9, 2+4}, 
    			{6,8,1, 6,8,1, 2}, {6,8,0, 6,8,0, 3+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    		}
    		
    		
    		// Roof Tile Blocks
        	for(int[] uvwuvw : new int[][]{
        		{1,4,8, 11,4,8}, 
        		{1,4,2, 1,4,7}, {11,4,2, 11,4,7}, 
        		{1,4,1, 11,4,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Roof Tile Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof trim
    			{1,4,9, 2,4,9}, {10,4,9, 11,4,9}, 
    			{0,4,7, 0,4,8}, {12,4,7, 12,4,8}, 
    			{0,4,1, 0,4,2}, {12,4,1, 12,4,2}, 
    			{1,4,0, 2,4,0}, {10,4,0, 11,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Roof Tile Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Corners
    			{0,5,9, 0,5,9}, {12,5,9, 12,5,9}, 
    			{0,5,0, 0,5,0}, {12,5,0, 12,5,0}, 
    			// Roof trim
    			{3,4,9, 9,4,9}, 
    			{0,4,3, 0,4,6}, {12,4,3, 12,4,6}, 
    			{3,4,0, 9,4,0}, 
    			// Spine
    			{6,8,2, 6,8,7}, 
    			// Bottoms of slopes
    			{2,5,1, 2,5,8}, {10,5,1, 10,5,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,2,0}, {6,2,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Interior
        		{3,4,6}, {9,4,6}, 
            	{3,4,3}, {9,4,3}, 
            	// Exterior
            	{6,3,8}, 
//            	{0,4,9}, {12,4,9}, 
//            	{0,4,0}, {12,4,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{3,1,5, 3, 1, 0}, 
            	// Back flower planter
            	{5,1,9, 0, 1, 1}, {6,1,9, 0, 1, 1}, {7,1,9, 0, 1, 1}, 
            	// Front flower planter
            	{7,1,0, 2, 1, 1}, {8,1,0, 2, 1, 1}, 
            	// Ceiling
            	{3,3,6, 2, 1, 0}, {9,3,6, 2, 1, 0}, 
            	{3,3,3, 0, 1, 0}, {9,3,3, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{9,1,7, 10,1,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
    		
            // Flower Pot
    		int flower_u=10; int flower_v=2; int flower_w=7;
            int flower_x = this.getXWithOffset(flower_u, flower_w);
            int flower_y = this.getYWithOffset(flower_v);
            int flower_z = this.getZWithOffset(flower_u, flower_w);
            
    		int randomPottedPlant = random.nextInt(10)-1;
    		if (randomPottedPlant==-1) {StructureVillageVN.generateStructureFlowerPot(world, structureBB, random, flower_x, flower_y, flower_z, Blocks.yellow_flower, 0);} // Dandelion specifically
    		else {StructureVillageVN.generateStructureFlowerPot(world, structureBB, random, flower_x, flower_y, flower_z, Blocks.red_flower, randomPottedPlant);}          // Every other type of flower
        	
        	
            // Chests: content split across multiple positions
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.THC_BANK);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{10,1,3, 3}, 
            	{10,1,2, 3}, 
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
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te,
    							FunctionsVN.getSplitChestContentCount(chestGenHook, 2, random));
    				}
            	}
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
        		{2,1,2, 2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvws[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvws[0], uvws[1]+1-i, uvws[2], structureBB);
        		}
            }
        	
            
        	// Grass (unaltered)
        	for(int[] uvwuvw : new int[][]{
            	// Back
        		{5,1,8, 7,1,8}, 
        		// Front
        		{7,1,1, 8,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
    		
    		
            // Double-tall plant
        	int[] doublePlantMetas = new int[] {
//        			0, // Sunflower
        			1, // Lilac
//        			2, // Tall grass
//        			3, // Large fern
        			4, // Rose bush
        			5, // Peony
        	};
        	int randomDoublePlantBaseMeta = doublePlantMetas[random.nextInt(doublePlantMetas.length)];
            for (int[] uvw : new int[][]{
        		{7,2,1}, {8,2,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.double_plant, randomDoublePlantBaseMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{4,2,5, 6,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{5,2,8}, {6,2,8}, {7,2,8}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	Block flowerblock; int flowermeta;
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{5,5,7}, {7,5,7}, 
        		{5,5,2}, {7,5,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{5,1,2, 2, 1, 0}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{2,1,8}, {3,1,8}, 
            		{2,1,7}, {3,1,7}, {4,1,7}, {5,1,7}, {6,1,7}, {7,1,7}, {8,1,7}, {9,1,7}, {10,1,7}, 
            		                                                      {8,1,6}, {9,1,6}, 
            		                                                      {8,1,5}, {9,1,5}, 
            		                                                      {8,1,4}, {9,1,4}, 
            		                                                               {9,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	int[] chosenPos = villager_pos[random.nextInt(villager_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	int profession = ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;
            	int career = 0;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
        protected int getVillagerType (int number) {return ModConfigs.thaumcraftBankerID == -1 ? 1 : ModConfigs.thaumcraftBankerID;}
	}
}
