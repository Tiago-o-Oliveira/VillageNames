package astrotibs.villagenames.village.modstructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.banner.TileEntityBanner;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModConfigs;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.CropAndSoilBlockstates;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.biomestructures.BlueprintData;
import net.minecraft.block.Block;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraftforge.common.ChestGenHooks;

public class Growthcraft {
	
	// --- Plains Tavern --- //
	// designed by Gwafu and AstroTibs

	public static class PlainsTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"     FFF      ",
    			" FFFFFFFFFFFF ",
    			" FFFFFFFFFFFF ",
    			" FFFFFFFFFFFF ",
    			" FFFFFFFFFFFF ",
    			" FFFFFFFFFFFF ",
    			" FFFFFFFFFFFF ",
    			" FFFFFFFFFFFF ",
    			"      F       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsTavern() {}

		public PlainsTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static PlainsTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    			// Floor
    			{5,0,8, 7,0,8}, 
    			{1,0,1, 12,0,6}, {1,0,7, 5,0,7}, {7,0,7, 12,0,7}, 
    			// Chimney
    			{5,1,6, 5,2,6}, {7,1,6, 7,2,6}, 
    			{4,1,7, 5,4,7}, {7,1,7, 8,4,7}, 
    			{5,1,8, 7,2,8}, 
    			{4,3,8, 8,3,8}, 
    			{6,4,8, 6,8,8}, {5,5,7, 5,8,7}, {7,5,7, 7,8,7}, {6,4,6, 6,8,6}, 
    			{4,4,7, 4,4,7}, {8,4,7, 8,4,7}, 
    			{4,5,6, 5,5,6}, {7,5,6, 8,5,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3+8, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabUpperBlock = (Block)blockObject[0]; int biomeCobblestoneSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			// Fireplace
    			{6,3,6}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestoneSlabTop = FunctionsVN.addSingleCoordinate(biomeCobblestoneSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvw, biomeCobblestoneSlabUpperMeta);
    		}
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Front Stairs
            	{6,0,0, 3}, 
            	// Chimney
            	{4,1,6, 0}, {5,3,6, 0}, {7,3,6, 1}, {8,1,6, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,3,1, 12,3,1}, 
            	{1,2,1, 1,2,1}, {5,2,1, 5,2,1}, {7,2,1, 7,2,1}, {12,2,1, 12,2,1}, 
            	{1,1,1, 5,1,1}, {7,1,1, 12,1,1}, 
            	// Back wall
            	{1,1,7, 3,3,7}, 
            	{9,1,7, 12,1,7}, {12,2,7, 12,2,7}, {9,3,7, 12,3,7}, 
            	// Left wall
            	{1,6,4, 1,6,4}, 
            	{1,5,3, 1,5,5}, 
            	{1,3,2, 1,4,6}, 
            	{1,1,2, 1,1,6}, 
            	// Right wall
            	{12,5,3, 12,5,5}, 
            	{12,4,2, 12,4,2}, {12,4,6, 12,4,6}, 
            	{12,1,2, 12,3,6}, 
            	// Barrel counter
            	{11,1,2, 11,1,6}, 
            	// Ceiling
            	{2,4,2, 11,4,2}, {2,5,3, 11,5,3}, {2,5,5, 11,5,5}, {2,4,6, 5,4,6}, {7,4,6, 11,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling beam
            	{9,3,2, 9,3,6}, 
            	// Brewery area
            	{11,2,2, 11,2,2}, {11,2,4, 11,2,4}, {11,2,6, 11,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Ceiling beam
        		{3,5,4, 3,5,4}, {6,5,4, 6,5,4}, {9,5,4, 9,5,4}, 
        		// Brewing section
        		{9,4,3, 9,4,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{0,3,8, 3,3,8, 2}, {9,3,8, 13,3,8, 2}, 
        		{0,4,7, 3,4,7, 2}, {9,4,7, 13,4,7, 2}, 
        		{0,5,6, 3,5,6, 2}, {9,5,6, 13,5,6, 2}, 
        		{0,6,5, 13,6,5, 2}, 
        		{0,6,3, 13,6,3, 3}, 
        		{0,5,2, 13,5,2, 3}, 
        		{0,4,1, 13,4,1, 3}, 
        		{0,3,0, 13,3,0, 3}, 
        		// Roof trim
        		{0,3,1, 0,3,1, 2+4}, {0,4,2, 0,4,2, 2+4}, {0,5,3, 0,5,3, 2+4}, {0,5,5, 0,5,5, 3+4}, {0,4,6, 0,4,6, 3+4}, {0,3,7, 0,3,7, 3+4}, 
        		{13,3,1, 13,3,1, 2+4}, {13,4,2, 13,4,2, 2+4}, {13,5,3, 13,5,3, 2+4}, {13,5,5, 13,5,5, 3+4}, {13,4,6, 13,4,6, 3+4}, {13,3,7, 13,3,7, 3+4}, 
        		// Seats
        		{3,1,2, 4,1,2, 2}, {3,1,4, 4,1,4, 3}, 
        		// Brewery counters
        		{9,1,2, 9,1,4, 0+4}, {9,1,6, 10,1,6, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,3,4, 1}, 
            	{11,3,3, 3}, {11,3,5, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	{9,1,5, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front
            	{6,1,1, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Iron bars
            for(int[] uvw : new int[][]{
            	{6,1,6}, 
            	{6,5,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.iron_bars, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Netherrack
            for(int[] uvw : new int[][]{
            	{6,0,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.netherrack, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Fire
            for(int[] uvw : new int[][]{
            	{6,1,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.fire, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,2,1, 2,2,1}, {4,2,1, 4,2,1}, {8,2,1, 8,2,1}, {11,2,1, 11,2,1}, 
            	// Back wall
            	{9,2,7, 9,2,7}, {11,2,7, 11,2,7}, 
            	// Right wall
            	{12,4,3, 12,4,3}, {12,4,5, 12,4,5}, 
            	// Left wall
            	{1,2,2, 1,2,2}, {1,2,6, 1,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{0,6,4, 13,6,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{3,2,1}, {9,2,1}, {10,2,1}, 
        		// Back windows
        		{10,2,7}, 
        		// Left windows
        		{1,2,3}, {1,2,4}, {1,2,5}, 
        		// Right windows
        		{12,4,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
    		
            
            // Table
            for (int[] uvwo : new int[][]{
    			// orientation (of replacement stairs) since non-vanilla pressure plates + fences aren't allowed without BugTorch:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = facing forward, away from you
    			// 3 = facing back towards you
            	{3,1,3, -2}, 
            	{4,1,3, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
        		}
            }
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				{6,4,5, 2, 0}, // White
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
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Side of building
    			{11,3,4, 3, 3, 0}, 
    			{11,2,5, 3, 3, 0}, {11,2,3, 3, 3, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{10,1,2}, {10,1,3}, {10,1,4}, {10,1,5}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Plains Apiary --- //
	// designed by Gwafu and AstroTibs

	public static class PlainsApiary extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
                "           ",
                " FFFFFFF   ",
                " FFFFFFF   ",
                " FFFFFFF   ",
                " FFFFFFF   ",
                " FFFFFFF   ",
                " FFFFFFFFF ",
                " FFFFFFFFF ",
                " FFFFFFFFF ",
                " FFFFFFFFF ",
                " FFFFFFFFF ",
                " FFFFFFFFF ",
                "     FFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsApiary() {}

		public PlainsApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{10,0,9}, 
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
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{1,0,7, 7,0,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front wall
    			{2,0,1, 5,1,1}, {2,2,1, 2,2,1}, {5,2,1, 5,2,1}, 
    			{2,3,1, 8,3,1}, {7,0,1, 8,2,1}, 
    			// Left wall
    			{1,0,2, 1,0,5}, {1,1,2, 1,4,2}, {1,1,5, 1,4,5}, 
    			// Right wall
    			{9,0,2, 9,0,5}, {9,1,2, 9,4,2}, {9,1,5, 9,4,5}, 
    			// Back wall
    			{2,3,6, 8,3,6}, 
    			{2,0,6, 3,2,6}, {5,0,6, 8,1,6}, {5,2,6, 5,2,6}, {7,2,6, 8,2,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,0,6, 1,3,6}, {9,0,6, 9,3,6}, 
            	{1,0,1, 1,3,1}, {9,0,1, 9,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{6,0,1, 6,0,1}, 
            	{2,0,2, 8,0,5}, 
            	{4,0,6, 4,0,6}, 
            	// Under chest
            	{2,1,5, 2,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Left wall
        		{1,5,3, 1,5,4, 12}, // Brown
        		{1,4,3, 1,4,4, 4}, // Yellow
        		{1,3,3, 1,3,4, 12}, // Brown
        		{1,2,3, 1,2,4, 4}, // Yellow
        		{1,1,3, 1,1,4, 12}, // Brown
        		// Right wall
        		{9,5,3, 9,5,4, 12}, // Brown
        		{9,4,3, 9,4,4, 4}, // Yellow
        		{9,3,3, 9,3,4, 12}, // Brown
        		{9,2,3, 9,2,4, 4}, // Yellow
        		{9,1,3, 9,1,4, 12}, // Brown
        		// Roof
        		{2,5,3, 2,5,4, 4}, // Yellow
        		{3,5,3, 3,5,4, 12}, // Brown
        		{4,5,3, 4,5,4, 4}, // Yellow
        		{5,5,3, 5,5,4, 12}, // Brown
        		{6,5,3, 6,5,4, 4}, // Yellow
        		{7,5,3, 7,5,4, 12}, // Brown
        		{8,5,3, 8,5,4, 4}, // Yellow
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling beam
            	{3,3,2, 3,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Ceiling
        		{3,4,2, 3,4,6}, 
        		// Backyard
        		{1,1,7, 1,1,10}, {7,1,7, 7,1,10}, {1,1,11, 4,1,11}, {6,1,11, 7,1,11}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front entrance
        		{5,0,0, 5,0,0, 0}, {6,0,0, 6,0,0, 3}, {7,0,0, 7,0,0, 1}, 
        		// Roof
        		{0,3,7, 10,3,7, 2}, {0,4,6, 10,4,6, 2}, {0,5,5, 10,5,5, 2}, 
        		{0,3,0, 10,3,0, 3}, {0,4,1, 10,4,1, 3}, {0,5,2, 10,5,2, 3}, 
        		// Roof trim
        		{0,3,1, 0,3,1, 2+4}, {0,4,2, 0,4,2, 2+4}, {0,5,3, 0,5,3, 2+4}, {0,3,6, 0,3,6, 3+4}, {0,4,5, 0,4,5, 3+4}, {0,5,4, 0,5,4, 3+4}, 
        		{10,3,1, 10,3,1, 2+4}, {10,4,2, 10,4,2, 2+4}, {10,5,3, 10,5,3, 2+4}, {10,3,6, 10,3,6, 3+4}, {10,4,5, 10,4,5, 3+4}, {10,5,4, 10,5,4, 3+4}, 
        		// Counter
        		{3,1,3, 3,1,5, 1+4}, 
        		// Chair
        		{6,1,5, 6,1,5, 3}, 
        		// Ceiling
        		{8,4,2, 8,4,5, 0+4}, {2,4,2, 2,4,5, 1+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5,3,5, 2}, 
            	{5,3,2, 0}, 
            	// Yard
            	{1,2,11, -1}, {7,2,11, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{3,2,1}, {4,2,1}, 
        		// Back windows
        		{6,2,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	{3,1,2, 2, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{8,1,3, 8,3,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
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
        		// On counter
        		{3,2,5, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		// To be used as the base of the fake decorative trees
        		{8,1,5, 10}, 
        		{8,1,2, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{5,1,11, 5,4,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvws : new int[][]{ // Put 0 as the index 7 value if unsheared, 4 if sheared
        		// On the yard tree
        		{4,3,10, 6,4,10, yardTreeID, 0},
        		{4,3,11, 4,5,11, yardTreeID, 0}, {6,3,11, 6,5,11, yardTreeID, 0}, 
        		{4,3,12, 6,4,12, yardTreeID, 0},
        		{5,3,10, 5,5,10, yardTreeID, 0}, {5,5,12, 5,5,12, yardTreeID, 0}, 
        		{5,5,11, 5,6,11, yardTreeID, 0}, 
        		// Interior decor
        		{8,2,2, 8,3,2, 1, 4}, // Spruce
        		{8,2,5, 8,3,5, 1, 4}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvws[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvws[6]%4 + uvwuvws[7]; 
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvws[0], uvwuvws[1], uvwuvws[2], uvwuvws[3], uvwuvws[4], uvwuvws[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front
            	{6,1,1, 2, 1, 0}, 
            	// To yard
            	{4,1,6, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{5,2,10, 2}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{2,1,10}, {3,1,10}, {4,1,10}, {5,1,10}, {6,1,10}, 
            	{2,1,9},            {4,1,9},            {6,1,9}, 
            	{2,1,8},  {3,1,8},  {4,1,8},  {5,1,8},  {6,1,8}, 
            	{2,1,7},  {3,1,7},  {4,1,7},  {5,1,7},  {6,1,7}, 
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
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,9, 2}, 
            	{5,1,9, 2}, 
            	})
            {
        		if (beeBoxBlock!=null)
                {
                	this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
                }
        		else // Flowers when there are no bee boxes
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
            }
            
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,5, 2}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{2,1,2}, {2,1,3}, {2,1,4}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Plains Rice Field --- //
	// designed by Gwafu, AstroTibs, and THASSELHOFF

	public static class PlainsRiceField extends StructureVillageVN.VNComponent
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
    			"     FFF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsRiceField() {}

		public PlainsRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    			{1,1,13, 11,1,13}, 
    			{0,1,12, 12,1,12}, 
    			{0,1,2, 1,1,11}, {11,1,2, 12,1,11}, 
    			{0,1,2, 12,1,2}, 
    			{1,1,1, 4,1,1}, {6,1,1, 6,1,1}, {8,1,1, 11,1,1}, 
    			// Center
    			{6,1,7, 6,1,7}, 
//    			// Stepping stone
//    			{6,1,4, 6,1,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{5,1,0, 0}, {6,1,0, 3}, {7,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,13, 0,3,13}, {12,1,13, 12,3,13}, 
            	{0,1,1, 0,3,1}, {5,1,1, 5,2,1}, {7,1,1, 7,2,1}, {12,1,1, 12,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,2,2, 0,2,12}, {12,2,2, 12,2,12}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,2,13, 11,2,13}, 
    			{1,2,1, 4,2,1}, {8,2,1, 11,2,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
    		
            
//            // Planks
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
//            for(int[] uvw : new int[][]{
//            	// Back wall
//            	{6,0,4}, 
//            	})
//            {
//            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, uvw[0], uvw[1], uvw[2], structureBB);	
//            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,3,13, 11,3,13}, 
        		{0,3,2, 0,3,12}, {12,3,2, 12,3,12}, 
        		{1,3,1, 5,3,1}, {7,3,1, 11,3,1}, 
        		// Individual poles
        		{0,4,13, 0,4,13}, {12,4,13, 12,4,13}, 
        		{6,2,7, 6,2,7}, 
        		{0,4,1, 0,4,1}, {12,4,1, 12,4,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{6,3,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// On posts
            	{0,5,13, -1}, {12,5,13, -1}, 
        		{6,3,7, -1}, 
        		{0,5,1, -1}, {12,5,1, -1}, 
        		// On fence
        		{4,4,13, -1}, {8,4,13, -1}, 
        		{0,4,9, -1}, {12,4,9, -1}, 
        		{0,4,5, -1}, {12,4,5, -1}, 
        		{4,4,1, -1}, {8,4,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	{2,1,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {8,1,11}, {9,1,11}, {10,1,11}, 
            	{2,1,10},                                                                       {10,1,10}, 
            	{2,1,9},            {4,1,9},  {5,1,9},  {6,1,9},  {7,1,9},  {8,1,9},            {10,1,9}, 
            	{2,1,8},            {4,1,8},                                {8,1,8},            {10,1,8}, 
            	{2,1,7},            {4,1,7},                                {8,1,7},            {10,1,7}, 
            	{2,1,6},            {4,1,6},                                {8,1,6},            {10,1,6}, 
            	{2,1,5},            {4,1,5},  {5,1,5},  {6,1,5},  {7,1,5},  {8,1,5},            {10,1,5}, 
            	{2,1,4},                                                                        {10,1,4}, 
            	{2,1,3},  {3,1,3},  {4,1,3},  {5,1,3},  {6,1,3},  {7,1,3},  {8,1,3},  {9,1,3},  {10,1,3}, 
            	})
            {
            	CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
            	        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
            	        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
    	                7, // Maximum crop growth meta
    	                random);
            	// Paddy
        		this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
        		// Crop
        		this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	// Outer ring
            	{3,0,10, 9,0,10}, 
            	{3,0,5, 3,0,9}, {9,0,5, 9,0,9}, 
            	{3,0,4, 9,0,4}, 
            	// Inner ring
            	{5,0,8, 7,0,8}, 
            	{5,0,7, 5,0,7}, {7,0,7, 7,0,7}, 
            	{5,0,6, 7,0,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	// Outer ring
            	{3,1,10, 9,1,10}, 
            	{3,1,5, 3,1,9}, {9,1,5, 9,1,9}, 
            	{3,1,4, 9,1,4}, 
            	// Inner ring
            	{5,1,8, 7,1,8}, 
            	{5,1,7, 5,1,7}, {7,1,7, 7,1,7}, 
            	{5,1,6, 7,1,6}, 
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
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.09+randomFromXYZ.nextFloat()*0.02, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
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
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Plains Grape Vineyard --- //
	// designed by Gwafu, AstroTibs, and THASSELHOFF

	public static class PlainsGrapeVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"      FFF      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsGrapeVineyard() {}

		public PlainsGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		{6,1,0, 0}, {7,1,0, 3}, {8,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,11, 0,2,11}, {7,1,11, 7,2,11}, {14,1,11, 14,2,11}, 
            	{0,1,6, 0,2,6}, {14,1,6, 14,2,6}, 
            	{0,1,1, 0,2,1}, {6,1,1, 6,2,1}, {8,1,1, 8,2,1}, {14,1,1, 14,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,7, 0,1,10}, {14,1,7, 14,1,10}, 
            	{0,1,2, 0,1,5}, {14,1,2, 14,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,1,11, 6,1,11}, {8,1,11, 13,1,11}, 
    			{1,1,1, 5,1,1}, {9,1,1, 13,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
    		
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			{1,1,10, 13,1,10},
    			{1,1,3, 1,1,9}, {13,1,3, 13,1,9}, 
    			{1,1,2, 13,1,2}, 
    			// Entry step
    			{7,1,1, 7,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	{0,2,7, 0,2,10}, {14,2,7, 14,2,10}, 
            	{0,2,2, 0,2,5}, {14,2,2, 14,2,5}, 
    			{1,2,11, 6,2,11}, {8,2,11, 13,2,11}, 
    			{1,2,1, 5,2,1}, {9,2,1, 13,2,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{7,2,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,3,11, -1}, {7,3,11, -1}, {14,3,11, -1}, 
            	{0,3,6, -1}, {14,3,6, -1}, 
            	{0,3,1, -1}, {6,3,1, -1}, {8,3,1, -1}, {14,3,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{2,0,4, 2,0,5}, {2,0,7, 2,0,8}, 
            	{4,0,4, 4,0,5}, {4,0,7, 4,0,8}, 
            	{6,0,4, 6,0,5}, {6,0,7, 6,0,8}, 
            	{8,0,4, 8,0,5}, {8,0,7, 8,0,8}, 
            	{10,0,4, 10,0,5}, {10,0,7, 10,0,8}, 
            	{12,0,4, 12,0,5}, {12,0,7, 12,0,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{2,1,4, 2,1,5}, {2,1,7, 2,1,8}, 
            	{4,1,4, 4,1,5}, {4,1,7, 4,1,8}, 
            	{6,1,4, 6,1,5}, {6,1,7, 6,1,8}, 
            	{8,1,4, 8,1,5}, {8,1,7, 8,1,8}, 
            	{10,1,4, 10,1,5}, {10,1,7, 10,1,8}, 
            	{12,1,4, 12,1,5}, {12,1,7, 12,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
            
            
            // Grass
            for(int[] uvw : new int[][]{
            	{2,1,9}, {4,1,9}, {6,1,9}, {8,1,9}, {10,1,9}, {12,1,9}, 
            	{2,1,3}, {4,1,3}, {6,1,3}, {8,1,3}, {10,1,3}, {12,1,3}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Grass Path
        	Block grassPathBlock = ModObjects.chooseModPathBlock();
        	if (grassPathBlock==Blocks.gravel) {grassPathBlock = Blocks.grass;}
        	for (int[] uvwuvw : new int[][]{
            	{3,1,3, 3,1,9}, 
            	{5,1,3, 5,1,9}, 
            	{7,1,3, 7,1,9}, 
            	{9,1,3, 9,1,9}, 
            	{11,1,3, 11,1,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grassPathBlock, 0, grassPathBlock, 0, false);
            }
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
            	{2,2,9, 2,3,9}, {4,2,9, 4,3,9}, {6,2,9, 6,3,9}, {8,2,9, 8,3,9}, {10,2,9, 10,3,9}, {12,2,9, 12,3,9}, 
            	{2,2,3, 2,3,3}, {4,2,3, 4,3,3}, {6,2,3, 6,3,3}, {8,2,3, 8,3,3}, {10,2,3, 10,3,3}, {12,2,3, 12,3,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
            	{2,4,9}, {4,4,9}, {6,4,9}, {8,4,9}, {10,4,9}, {12,4,9}, 
            	{2,4,3}, {4,4,3}, {6,4,3}, {8,4,3}, {10,4,3}, {12,4,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
            	{2,2,6, 2,3,6}, {4,2,6, 4,3,6}, {6,2,6, 6,3,6}, {8,2,6, 8,3,6}, {10,2,6, 10,3,6}, {12,2,6, 12,3,6}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
            	{2,4,4, 2,4,8}, 
            	{4,4,4, 4,4,8}, 
            	{6,4,4, 6,4,8}, 
            	{8,4,4, 8,4,8}, 
            	{10,4,4, 10,4,8}, 
            	{12,4,4, 12,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
                	{2,3,8}, {4,3,8}, {6,3,8}, {8,3,8}, {10,3,8}, {12,3,8}, 
                	{2,3,7}, {4,3,7}, {6,3,7}, {8,3,7}, {10,3,7}, {12,3,7}, 
                	{2,3,5}, {4,3,5}, {6,3,5}, {8,3,5}, {10,3,5}, {12,3,5}, 
                	{2,3,4}, {4,3,4}, {6,3,4}, {8,3,4}, {10,3,4}, {12,3,4}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Plains Hop Vineyard --- //
	// designed by Gwafu, AstroTibs, and THASSELHOFF

	public static class PlainsHopVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF",
    			"      FFF      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsHopVineyard() {}

		public PlainsHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		{6,1,0, 0}, {7,1,0, 3}, {8,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,11, 0,2,11}, {7,1,11, 7,2,11}, {14,1,11, 14,2,11}, 
            	{0,1,6, 0,2,6}, {14,1,6, 14,2,6}, 
            	{0,1,1, 0,2,1}, {6,1,1, 6,2,1}, {8,1,1, 8,2,1}, {14,1,1, 14,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,7, 0,1,10}, {14,1,7, 14,1,10}, 
            	{0,1,2, 0,1,5}, {14,1,2, 14,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,1,11, 6,1,11}, {8,1,11, 13,1,11}, 
    			{1,1,1, 5,1,1}, {9,1,1, 13,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
    		
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			{1,1,10, 13,1,10},
    			{1,1,3, 1,1,9}, {13,1,3, 13,1,9}, 
    			{1,1,2, 13,1,2}, 
    			// Entry step
    			{7,1,1, 7,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	{0,2,7, 0,2,10}, {14,2,7, 14,2,10}, 
            	{0,2,2, 0,2,5}, {14,2,2, 14,2,5}, 
    			{1,2,11, 6,2,11}, {8,2,11, 13,2,11}, 
    			{1,2,1, 5,2,1}, {9,2,1, 13,2,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{7,2,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,3,11, -1}, {7,3,11, -1}, {14,3,11, -1}, 
            	{0,3,6, -1}, {14,3,6, -1}, 
            	{0,3,1, -1}, {6,3,1, -1}, {8,3,1, -1}, {14,3,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{2,0,5, 2,0,5}, {2,0,7, 2,0,7}, 
            	{4,0,5, 4,0,5}, {4,0,7, 4,0,7}, 
            	{6,0,5, 6,0,5}, {6,0,7, 6,0,7}, 
            	{8,0,5, 8,0,5}, {8,0,7, 8,0,7}, 
            	{10,0,5, 10,0,5}, {10,0,7, 10,0,7}, 
            	{12,0,5, 12,0,5}, {12,0,7, 12,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{2,1,5, 2,1,5}, {2,1,7, 2,1,7}, 
            	{4,1,5, 4,1,5}, {4,1,7, 4,1,7}, 
            	{6,1,5, 6,1,5}, {6,1,7, 6,1,7}, 
            	{8,1,5, 8,1,5}, {8,1,7, 8,1,7}, 
            	{10,1,5, 10,1,5}, {10,1,7, 10,1,7}, 
            	{12,1,5, 12,1,5}, {12,1,7, 12,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
            
            
            // Grass
            for(int[] uvw : new int[][]{
            	{2,1,9}, {4,1,9}, {6,1,9}, {8,1,9}, {10,1,9}, {12,1,9}, 
            	{2,1,3}, {4,1,3}, {6,1,3}, {8,1,3}, {10,1,3}, {12,1,3}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Grass Path
        	Block grassPathBlock = ModObjects.chooseModPathBlock();
        	if (grassPathBlock==Blocks.gravel) {grassPathBlock = Blocks.grass;}
        	for (int[] uvwuvw : new int[][]{
            	{3,1,3, 3,1,9}, 
            	{5,1,3, 5,1,9}, 
            	{7,1,3, 7,1,9}, 
            	{9,1,3, 9,1,9}, 
            	{11,1,3, 11,1,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grassPathBlock, 0, grassPathBlock, 0, false);
            }
            
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
            	{2,2,9, 2,6,9}, {4,2,9, 4,6,9}, {6,2,9, 6,6,9}, {8,2,9, 8,6,9}, {10,2,9, 10,6,9}, {12,2,9, 12,6,9}, 
            	{2,2,3, 2,6,3}, {4,2,3, 4,6,3}, {6,2,3, 6,6,3}, {8,2,3, 8,6,3}, {10,2,3, 10,6,3}, {12,2,3, 12,6,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
            	{2,7,9}, {4,7,9}, {6,7,9}, {8,7,9}, {10,7,9}, {12,7,9}, 
            	{2,7,3}, {4,7,3}, {6,7,3}, {8,7,3}, {10,7,3}, {12,7,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
            	{2,7,4, 2,7,8}, 
            	{4,7,4, 4,7,8}, 
            	{6,7,4, 6,7,8}, 
            	{8,7,4, 8,7,8}, 
            	{10,7,4, 10,7,8}, 
            	{12,7,4, 12,7,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
            	{2,2,4}, {2,3,4}, {2,4,4}, {2,5,4}, {2,6,4},  {2,2,6}, {2,3,6}, {2,4,6}, {2,5,6}, {2,6,6},  {2,2,8}, {2,3,8}, {2,4,8}, {2,5,8}, {2,6,8}, 
            	{4,2,4}, {4,3,4}, {4,4,4}, {4,5,4}, {4,6,4},  {4,2,6}, {4,3,6}, {4,4,6}, {4,5,6}, {4,6,6},  {4,2,8}, {4,3,8}, {4,4,8}, {4,5,8}, {4,6,8}, 
            	{6,2,4}, {6,3,4}, {6,4,4}, {6,5,4}, {6,6,4},  {6,2,6}, {6,3,6}, {6,4,6}, {6,5,6}, {6,6,6},  {6,2,8}, {6,3,8}, {6,4,8}, {6,5,8}, {6,6,8}, 
            	{8,2,4}, {8,3,4}, {8,4,4}, {8,5,4}, {8,6,4},  {8,2,6}, {8,3,6}, {8,4,6}, {8,5,6}, {8,6,6},  {8,2,8}, {8,3,8}, {8,4,8}, {8,5,8}, {8,6,8}, 
            	{10,2,4}, {10,3,4}, {10,4,4}, {10,5,4}, {10,6,4},  {10,2,6}, {10,3,6}, {10,4,6}, {10,5,6}, {10,6,6},  {10,2,8}, {10,3,8}, {10,4,8}, {10,5,8}, {10,6,8}, 
            	{12,2,4}, {12,3,4}, {12,4,4}, {12,5,4}, {12,6,4},  {12,2,6}, {12,3,6}, {12,4,6}, {12,5,6}, {12,6,6},  {12,2,8}, {12,3,8}, {12,4,8}, {12,5,8}, {12,6,8}, 
        		})
            {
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
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
            	{2,1,4}, {2,1,6}, {2,1,8},
            	{4,1,4}, {4,1,6}, {4,1,8}, 
            	{6,1,4}, {6,1,6}, {6,1,8}, 
            	{8,1,4}, {8,1,6}, {8,1,8}, 
            	{10,1,4}, {10,1,6}, {10,1,8}, 
            	{12,1,4}, {12,1,6}, {12,1,8}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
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
	
	
	// --- Desert Tavern --- //
	// designed by AstroTibs
	// Modeled after Taverna Cretekou in Alexandria, VA
	
	public static class DesertTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"     FFF ",
    			"     FFF ",
    			"     FFF ",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			" FFFFFFFF",
    			" FFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			" FFFFFFFF",
    			"     FFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertTavern() {}

		public DesertTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static DesertTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1LimeMeta = GeneralConfig.useVillageColors ? this.townColor : 5;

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
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Foundation
        		{1,0,15, 8,0,15}, 
        		{1,0,2, 1,0,14}, {8,0,2, 8,0,14}, 
        		{5,0,2, 7,0,11}, {2,0,11, 4,0,11}, 
        		{0,0,2, 0,0,4}, {0,0,7, 0,0,9}, 
        		{1,0,1, 8,0,1},
        		{2,0,11, 7,0,13}, 
//        		// Under entryway
//        		{6,0,0, 6,0,0}, 
//        		// Under back steps
//        		{6,0,15, 6,0,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
        	// Smooth Sandstone
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Back wall
        		{2,4,15, 7,4,15}, 
        		{2,2,15, 3,3,15}, {5,2,15, 5,3,15}, {7,1,15, 7,3,15}, 
        		{2,1,15, 5,1,15}, 
        		// Front wall
        		{2,1,1, 5,1,1}, {2,4,1, 7,4,1}, 
        		{2,2,1, 2,3,1}, {5,2,1, 5,3,1}, {7,1,1, 7,3,1}, 
        		// Left wall
        		{1,1,10, 1,4,11}, {1,1,13, 1,4,13}, 
        		// Right wall
        		{8,4,2, 8,4,14},
        		{8,3,3, 8,3,3}, {8,3,5, 8,3,5}, {8,3,7, 8,3,7}, {8,3,9, 8,3,9}, {8,3,11, 8,3,11}, {8,3,13, 8,3,13}, 
        		{8,2,2, 8,2,2}, {8,2,4, 8,2,4}, {8,2,6, 8,2,6}, {8,2,8, 8,2,8}, {8,2,10, 8,2,10}, {8,2,12, 8,2,12}, {8,2,14, 8,2,14}, 
        		{8,1,2, 8,1,14}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Corners
        		{1,1,15, 1,4,15}, {8,1,15, 8,4,15}, 
        		{1,1,1, 1,4,1}, {8,1,1, 8,4,1}, 
        		// Windows
        		{3,3,1, 4,3,1}, {4,2,15, 4,2,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
        	
            // Cut sandstone via stone brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Roof lining
            	{1,5,15, 8,5,15}, 
            	{1,5,5, 1,5,6}, {1,5,10, 1,5,14}, 
            	{8,5,2, 8,5,14}, 
            	{1,5,1, 8,5,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            }
        	
        	
            // Sandstone slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 1, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneSlabBottomBlock = (Block)blockObject[0]; int biomeSandstoneSlabBottomMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Ramparts
        		{1,6,15, 1,6,15}, {4,6,15, 5,6,15}, {8,6,15, 8,6,15}, 
        		{1,6,10, 1,6,11}, {8,6,10, 8,6,11}, 
        		{1,6,5, 1,6,6}, {8,6,5, 8,6,6}, 
        		{1,6,1, 1,6,1}, {4,6,1, 5,6,1}, {8,6,1, 8,6,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneSlabBottomBlock, biomeSandstoneSlabBottomMeta, biomeSandstoneSlabBottomBlock, biomeSandstoneSlabBottomMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeSandstoneSlabBottomBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw, biomeSandstoneSlabBottomMeta);
            }
        	
        	
        	// Smooth Sandstone Slab, bottom
        	blockObject = ModObjects.chooseModSmoothSandstoneSlab(false, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabBottomBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabBottomMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{2,5,2, 2,5,2}, {2,5,4, 2,5,7}, {2,5,9, 2,5,14}, 
        		{3,5,2, 6,5,14}, {7,5,2, 7,5,6}, {7,5,10, 7,5,14}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabBottomBlock, biomeSmoothSandstoneSlabBottomMeta, biomeSmoothSandstoneSlabBottomBlock, biomeSmoothSandstoneSlabBottomMeta, false);	
            }
            
        	
            // Chiseled sandstone via chiseled stone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBlock = (Block)blockObject[0]; int biomeChiseledStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{8,3,2}, {8,3,4}, {8,3,6}, {8,3,8}, {8,3,10}, {8,3,12}, {8,3,14}, 
        		{8,2,3}, {8,2,5}, {8,2,7}, {8,2,9}, {8,2,11}, {8,2,13}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBlock, biomeChiseledStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Brick Blocks - not biome adjusted, part 1
        	for(int[] uvw : new int[][]{
        		// Under campfires
        		{1,1,3}, {1,1,8}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.brick_block, 0, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
        		{1,2,3}, {1,2,8}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5,3,14, 2}, 
            	{7,3,5, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Potted cactus
            for(int[] uvwm : new int[][]{
        		{2,2,2, 9}, 
        		{7,3,3, 9},  
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
    		
    		
    		// Brick Blocks - not biome adjusted
        	for(int[] uvwuvw : new int[][]{
        		{0,1,7, 0,4,9}, {0,5,8, 0,7,8}, {2,5,8, 2,7,8}, {1,5,7, 1,7,7}, {1,5,9, 1,7,9}, 
        		{0,1,2, 0,4,4}, {0,5,3, 0,7,3}, {2,5,3, 2,7,3}, {1,5,2, 1,7,2}, {1,5,4, 1,7,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Brick Stairs - not biome adjusted
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{0,5,7, 3}, {0,5,9, 2}, 
    			{0,5,2, 3}, {0,5,4, 2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
            
            
            // Cobblestone - not biome modified
        	for(int[] uvwuvw : new int[][]{
        		{2,1,11, 7,1,14}, {6,1,15, 6,1,15}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], 
    					Blocks.cobblestone, 0, Blocks.cobblestone, 0,  
    					false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(Blocks.cobblestone, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{6,1,0, 3}, 
        		// Stairwell
        		{7,2,7, 3}, {7,3,8, 3}, {7,4,9, 3}, 
        		// Downstairs to seating area
        		{5,1,6, 0}, {5,1,7, 0}, 
        		// Seats
        		{4,1,2, 0}, 
        		{2,1,4, 2}, {2,1,7, 3}, {2,1,10, 1}, {4,1,10, 0}, 
        		// Back steps
        		{6,1,16, 2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Biome top (for under the entry stairs)
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{5,0,0, 7,0,0}, 
            	// Back steps
            	{5,0,16, 7,0,17}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Barrels
            	{2,2,12, 2,2,14}, 
            	// Lower area
            	{2,0,2, 4,0,10}, 
            	// Upper area
            	{5,1,2, 5,1,2}, {5,1,4, 5,1,4}, {5,1,9, 5,1,9}, 
            	{6,1,1, 6,1,11}, 
            	{7,1,2, 7,1,11}, 
            	// Under stairwell
            	{7,4,10, 7,4,10}, 
            	{7,3,9, 7,3,10}, 
            	{7,2,8, 7,2,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Bar
            	{2,4,12, 2,4,12}, {2,4,14, 2,4,14}, 
            	{2,3,13, 2,3,13}, 
            	// Railing
            	{2,2,11, 4,2,11}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Bar area
    			{2,4,13, 1, 1, 0}, 
    			{2,3,12, 1, 1, 0}, {2,3,14, 1, 1, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }
    		
            
            // Table
            for (int[] uvwo : new int[][]{
    			// orientation (of replacement stairs) since non-vanilla pressure plates + fences aren't allowed without BugTorch:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = facing forward, away from you
    			// 3 = facing back towards you
            	
            	// Bar area
            	{4,2,13, -2}, 
            	{4,2,12, -2}, 
            	// Floor area
            	{3,1,10, -2}, 
            	{2,1,5, -2}, {2,1,6, -2}, 
            	{3,1,2, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
        		}
            }
    		
    		
    		// Concrete
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor2 : 0); // White
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor2 : 0; // White
        	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back fireplace
    			{1,1,9, 1,4,9}, 
    			{2,1,8, 2,1,8}, {2,3,8, 2,4,8}, 
    			{1,1,7, 1,4,7}, 
    			// Front fireplace
    			{1,1,4, 1,4,4}, 
    			{2,1,3, 2,1,3}, {2,3,3, 2,4,3}, 
    			{1,1,2, 1,4,2}, 
    			// Back area
    			{2,4,11, 4,4,11}, 
    			{2,1,11, 4,1,11}, 
    			// Separator
    			{5,4,2, 5,4,11}, 
    			{5,2,10, 5,3,11}, 
    			{5,1,8, 5,3,8}, {4,1,8, 4,1,8}, 
    			{5,1,5, 5,3,5}, {4,1,5, 4,1,5}, 
    			{5,1,3, 5,3,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
        	
        	
            // Terracotta
        	for (int[] uvwuvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Flower pot tables
        		{2,1,2, 2,1,2}, {7,2,3, 7,2,3}, 
        		// Behind bar
        		{1,1,12, 1,4,12}, {1,1,14, 1,4,14}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.hardened_clay, 0, Blocks.hardened_clay, 0, false);	
            }
        	
        	
            // Glazed terracotta
        	Object[] tryGlazedTerracotta;
        	for (int[] uvwoc : new int[][]{ // u,v,w, orientation, dye color
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{1,4,6, 3, color1LimeMeta}, // Lime
        		{1,4,5, 0, color1LimeMeta}, // Lime	
        		{1,3,6, 2, color1LimeMeta}, // Lime
        		{1,3,5, 1, color1LimeMeta}, // Lime
        		{1,2,6, 3, color1LimeMeta}, // Lime
        		{1,2,5, 0, color1LimeMeta}, // Lime
        		{1,1,6, 2, color1LimeMeta}, // Lime
        		{1,1,5, 1, color1LimeMeta}, // Lime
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
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{3,2,1}, {4,2,1}, 
        		// Back windows
        		{4,3,15}, 
        		// Interior
        		{5,2,2}, {5,2,4}, {5,2,9}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{7,5,9, 1, 0, 0}, 
            	{7,5,8, 1, 0, 0}, 
            	{7,5,7, 1, 0, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Entry
            	{6,2,1, 2, 1, 1}, 
            	// Back door
            	{6,2,15, 0, 1, 0}, 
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
            		// Upper area
            		{6,2,11}, {7,2,11}, 
            		{6,2,10}, 
            		{6,2,9},  
            		{6,2,8},  
            		{6,2,7}, 
            		{6,2,6}, {7,2,6}, 
            		{6,2,5}, {7,2,5}, 
            		{6,2,4}, {7,2,4}, 
            		{6,2,3}, 
            		{6,2,2}, {7,2,2}, 
            		// Lower area
            		{2,1,9}, {3,1,9}, {4,1,9}, 
            		         {3,1,8}, 
            		         {3,1,7}, {4,1,7}, 
            		         {3,1,6}, {4,1,6}, 
            		         {3,1,5}, 
            		         {3,1,4}, {4,1,4}, 
            		         {3,1,3}, {4,1,3}, 
            		// Bar area
             		{3,2,14}, {4,2,14}, {5,2,14}, {6,2,14}, {7,2,14},
            		{3,2,13},           {5,2,13}, {6,2,13}, {7,2,13},
            		{3,2,12},           {5,2,12}, {6,2,12}, {7,2,12}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Desert Apiary --- //
	// designed by AstroTibs

	public static class DesertApiary extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
    			"FFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertApiary() {}

		public DesertApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
        	
            // Cut sandstone via stone brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{0,0,6, 0,4,6}, {6,0,6, 6,4,6}, 
            	{0,0,0, 0,4,0}, {6,0,0, 6,4,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            }
        	
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{0,0,7, 0,0,13}, {1,0,13, 5,0,13}, {6,0,7, 6,0,13}, 
        		{1,1,13, 1,1,13}, {3,1,13, 3,1,13}, {5,1,13, 5,1,13}, 
        		{0,1,12, 0,1,12}, {6,1,12, 6,1,12}, 
        		{0,1,10, 0,1,10}, {6,1,10, 6,1,10}, 
        		{0,1,8, 0,1,8}, {6,1,8, 6,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
            
        	// Smooth Sandstone
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Back wall
        		{1,4,6, 5,4,6}, 
        		{1,0,6, 3,1,6}, {1,2,6, 1,3,6}, {3,2,6, 3,3,6}, {5,1,6, 5,3,6}, 
        		// Left wall
        		{0,4,1, 0,4,5}, 
        		{0,0,1, 0,1,5}, {0,2,1, 0,3,1}, {0,2,3, 0,3,3}, {0,2,5, 0,3,5}, 
        		// Right wall
        		{6,4,1, 6,4,5}, 
        		{6,0,1, 6,1,5}, {6,2,1, 6,3,1}, {6,2,3, 6,3,3}, {6,2,5, 6,3,5}, 
        		// Front wall
        		{1,4,0, 5,4,0}, 
        		{1,0,0, 1,3,0}, {2,0,0, 2,1,0}, {3,0,0, 3,3,0}, {4,0,0, 4,0,0}, {5,0,0, 5,3,0}, 
        		// Floor
        		{1,0,1, 4,0,5}, 
        		{4,0,0, 4,0,0}, {4,0,6, 4,0,6}, 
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
        		{0,5,6}, {6,5,6}, 
        		{0,5,0}, {6,5,0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeCutSandstoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw, biomeCutSandstoneSlabLowerMeta);
            }
        	
        	
        	// Smooth Sandstone Slab (lower)
        	tryObject = ModObjects.chooseModSmoothSandstoneSlab(false, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)tryObject[0], (Integer)tryObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabLowerBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabLowerMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{2,5,6}, {4,5,6}, 
        		{0,5,4}, {6,5,4}, 
        		{0,5,2}, {6,5,2}, 
        		{2,5,0}, {4,5,0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeSmoothSandstoneSlabLowerBlock, biomeSmoothSandstoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Smooth Sandstone Slab (upper)
        	tryObject = ModObjects.chooseModSmoothSandstoneSlab(true, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)tryObject[0], (Integer)tryObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabUpperBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabUpperMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{1,4,1, 5,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabUpperBlock, biomeSmoothSandstoneSlabUpperMeta, biomeSmoothSandstoneSlabUpperBlock, biomeSmoothSandstoneSlabUpperMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,1,1, 2,1,4, 1+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{1,1,1, 1,2,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,3,3, 1}, {5,3,3, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back windows
            	{2,2,6, 2,3,6}, 
            	// Left windows
            	{0,2,2, 0,3,2}, {0,2,4, 0,3,4}, 
            	// Right windows
            	{6,2,2, 6,3,2}, {6,2,4, 6,3,4}, 
            	// Front windows
            	{2,2,0, 2,3,0}, 
            	// Back yard
            	{0,1,13, 0,1,13}, {2,1,13, 2,1,13}, {4,1,13, 4,1,13}, {6,1,13, 6,1,13}, 
            	{0,1,11, 0,1,11}, {6,1,11, 6,1,11}, 
            	{0,1,9, 0,1,9}, {6,1,9, 6,1,9}, 
            	{0,1,7, 0,1,7}, {6,1,7, 6,1,7}, 
            	{0,2,7, 0,2,13}, {1,2,13, 5,2,13}, {6,2,7, 6,2,13}, 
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
            	{4,3,0, 0, 1, 1}, 
            	{4,3,6, 2, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{4,1,6, 0, 1, 0}, 
            	{4,1,0, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{1,0,12, 4,0,12},  
            	{5,0,1, 5,0,12},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
        	
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{2,1,10, 2,4,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvw : new int[][]{
        		// On the yard tree
        		{1,3,9, 3,4,9, yardTreeID},
        		{1,3,10, 1,5,10, yardTreeID}, {3,3,10, 3,5,10, yardTreeID}, 
        		{1,3,11, 3,4,11, yardTreeID},
        		{2,3,9, 2,5,9, yardTreeID}, {2,5,11, 2,5,11, yardTreeID}, 
        		{2,5,10, 2,6,10, yardTreeID}, 
        		})
            {
        		Block leafBlock = uvwuvw[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvw[6]%4;
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,2,10, 1}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{1,0,7, 4,0,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, 
            	{1,1,10},           {3,1,10}, {4,1,10}, 
            	{1,1,9}, {2,1,9}, {3,1,9}, {4,1,9}, 
            	{1,1,8},          {3,1,8}, {4,1,8}, 
            	{1,1,7}, {2,1,7}, {3,1,7}, {4,1,7}, 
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
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,1,8, 1}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{1,3,1, 0}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Backyard
//            		{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, 
//            		{1,1,10},                     {4,1,10}, 
//            		{1,1,9}, {2,1,9}, {3,1,9}, {4,1,9}, 
//            		{1,1,8},          {3,1,8}, {4,1,8}, 
//            		{1,1,7}, {2,1,7}, {3,1,7}, {4,1,7}, 
            		// Interior
            		{1,1,5}, {2,1,5}, {3,1,5}, {4,1,5}, 
            		{1,1,4},          {3,1,4}, {4,1,4}, 
            		{1,1,3},          {3,1,3}, {4,1,3}, 
            		{1,1,2},          {3,1,2}, {4,1,2}, 
            		                  {3,1,1}, {4,1,1}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Desert Rice Field --- //
	// designed by THASSELHOFF

	public static class DesertRiceField extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFFF  ",
    			"FFFFFFFFFFFF  ",
    			"FFFFFFFFFFFF  ",
    			"FFFFFFFFFFFF  ",
    			"FFFFFFFFFFFF  ",
    			"FFFFFFFFFFFF  ",
    			"FFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFF",
    			"        FFFFFF",
    			"        FFFFFF",
    			"        FFFFFF",
    			"          FFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 9;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertRiceField() {}

		public DesertRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{0,1,4, 0,2,11}, 
        		{1,1,4, 7,2,4}, 
        		{1,1,11, 9,2,11}, 
        		{10,2,4, 11,2,6}, {11,2,7, 11,2,9}, {10,2,10, 11,2,11}, 
        		{1,1,4, 8,2,4}, 
        		{8,2,1, 8,2,3}, {9,2,1, 13,2,2}, {12,2,3, 13,2,3}, {12,2,4, 13,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
            // Sandstone wall into fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneWallIntoFenceBlock = (Block)blockObject[0]; int biomeSandstoneWallIntoFenceMeta = (Integer)blockObject[1];
        	Object[] tryObject = ModObjects.chooseModSandstoneWall(this.materialType==MaterialType.MESA);
        	if ((this.materialType==MaterialType.SAND || this.materialType==MaterialType.MESA) && tryObject != null)
        	{
        		blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)(tryObject[0]), (Integer)(tryObject[1]), this.materialType, this.biome, this.disallowModSubs); biomeSandstoneWallIntoFenceBlock = (Block)blockObject[0]; biomeSandstoneWallIntoFenceMeta = (Integer)blockObject[1];
        	}
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{0,3,4, 0,3,11}, 
        		{1,3,11, 11,3,11}, 
        		{11,3,5, 11,3,10}, 
        		{11,3,5, 12,3,5}, 
        		{13,3,1, 13,3,5}, {12,3,1, 12,3,1}, 
        		{8,3,1, 10,3,1}, 
        		{8,3,2, 8,3,4}, 
        		{1,3,4, 7,3,4}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeSandstoneWallIntoFenceBlock, biomeSandstoneWallIntoFenceMeta, biomeSandstoneWallIntoFenceBlock, biomeSandstoneWallIntoFenceMeta, false);
            }
        	
        	
        	// Air
        	for(int[] uvwuvw : new int[][]{
            	{1,2,5, 9,4,10}, 
            	})
            {
            	this.fillWithAir(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5]);	
            }
        	
        	
        	// Sandstone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{10,2,0, 3}, {11,2,0, 3}, {12,2,0, 3}, 
        		// Onto planks
        		{10,2,9, 3}, 
        		{10,2,8, 0}, 
        		{10,2,7, 2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
        		this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeSandstoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
            
            
            // Biome top
            for(int[] uvwuvw : new int[][]{
            	{9,1,6, 9,1,10}, 
            	{9,1,3, 10,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,4,11, -1}, {4,4,11, -1}, {7,4,11, -1}, {11,4,11, -1}, 
            	{0,4,8, -1}, {11,4,8, -1}, 
            	{13,4,5, -1}, 
            	{13,4,1, -1}, {8,4,1, -1}, 
            	{8,4,4, -1}, 
            	{4,4,4, -1}, 
            	{0,4,4, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{11,3,3, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
        	
//        	// Lever
//        	for(int[] uvwo : new int[][]{
//        		// u, v, w
//        		// Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
//        		// isUp
//        		{12,3,3, 1, 0}, 
//            	})
//            {	
//                this.placeBlockAtCurrentPosition(world, Blocks.lever, StructureVillageVN.chooseButtonMeta(uvwo[3], this.coordBaseMode) + uvwo[4]==1 ? 0:8, uvwo[0], uvwo[1], uvwo[2], structureBB);
//            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,2,8, 9,2,8}, 
            	{4,2,5, 4,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{1,1,8, 8,1,8}, 
            	{4,1,6, 4,1,7}, 
            	{1,1,5, 9,1,5}, 
            	{9,1,4, 9,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			{9,2,3}, {10,2,3},
    			{10,3,3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{1,0,8, 8,0,8}, 
            	{4,0,6, 4,0,7}, 
            	{1,0,5, 9,0,5}, 
            	{9,0,4, 9,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
        	
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	{1,1,10}, {2,1,10}, {3,1,10}, {4,1,10}, {5,1,10}, {6,1,10}, {7,1,10}, {8,1,10}, 
            	{1,1,9}, {2,1,9}, {3,1,9}, {4,1,9}, {5,1,9}, {6,1,9}, {7,1,9}, {8,1,9}, 
            	{1,1,7}, {2,1,7}, {3,1,7},          {5,1,7}, {6,1,7}, {7,1,7}, {8,1,7}, 
            	{1,1,6}, {2,1,6}, {3,1,6},          {5,1,6}, {6,1,6}, {7,1,6}, {8,1,6}, 
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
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
	
	
	// --- Desert Grape Vineyard --- //
	// designed by THASSELHOFF

	public static class DesertGrapeVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FFFFF      ",
    			" FFFFFFF     ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFF    ",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"   FFFFFFFFFF",
    			"         FFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 8;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertGrapeVineyard() {}

		public DesertGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		// Entry
        		{9,1,0, 3}, {10,1,0, 3}, {11,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
        		this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeSandstoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{0,1,3, 0,1,12}, 
        		{1,1,12, 2,1,13}, 
        		{2,1,14, 6,1,14}, 
        		{6,1,12, 7,1,13}, 
        		{8,1,6, 8,1,12}, 
        		{8,1,5, 12,1,5}, 
        		{6,1,4, 12,1,4}, 
        		{10,1,3, 12,1,3}, 
        		{0,1,2, 12,1,2}, 
        		{3,1,1, 12,1,1}, 
        		// Path
        		{4,1,3, 4,1,5}, {4,1,7, 4,1,9}, {4,1,11, 4,1,12}, 
        		// Juts
        		{2,1,12, 2,1,12}, {6,1,12, 6,1,12}, 
        		{3,1,10, 3,1,10}, {5,1,10, 5,1,10}, 
        		{1,1,8, 2,1,8}, {6,1,8, 7,1,8}, 
        		{3,1,6, 3,1,6}, {5,1,6, 5,1,6}, 
        		{1,1,4, 2,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
            // Sandstone wall into fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneWallIntoFenceBlock = (Block)blockObject[0]; int biomeSandstoneWallIntoFenceMeta = (Integer)blockObject[1];
        	Object[] tryObject = ModObjects.chooseModSandstoneWall(this.materialType==MaterialType.MESA);
        	if ((this.materialType==MaterialType.SAND || this.materialType==MaterialType.MESA) && tryObject != null)
        	{
        		blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)(tryObject[0]), (Integer)(tryObject[1]), this.materialType, this.biome, this.disallowModSubs); biomeSandstoneWallIntoFenceBlock = (Block)blockObject[0]; biomeSandstoneWallIntoFenceMeta = (Integer)blockObject[1];
        	}
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{3,2,1, 9,2,1}, 
        		{0,2,2, 3,2,2}, 
        		{0,2,3, 0,2,12}, 
        		{1,2,12, 1,2,13}, 
        		{2,2,13, 2,2,14}, 
        		{3,2,14, 6,2,14}, 
        		{6,2,13, 7,2,13}, 
        		{7,2,12, 8,2,12}, 
        		{8,2,5, 8,2,11}, 
        		{9,2,5, 12,2,5}, 
        		{12,2,1, 12,2,4}, 
        		{11,2,1, 11,2,1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeSandstoneWallIntoFenceBlock, biomeSandstoneWallIntoFenceMeta, biomeSandstoneWallIntoFenceBlock, biomeSandstoneWallIntoFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// On posts
            	{4,3,14, -1}, 
            	{1,3,13, -1}, {7,3,13, -1}, 
            	{0,3,8, -1}, {8,3,8, -1}, 
            	{0,3,5, -1}, {8,3,5, -1}, {12,3,5, -1}, 
            	{3,3,1, -1}, {12,3,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Terracotta
        	for (int[] uvwuvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{4,1,6, 4,1,6}, {4,1,10, 4,1,10}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.hardened_clay, 0, Blocks.hardened_clay, 0, false);	
            }
        	
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{3,0,13, 5,0,13}, 
            	{3,0,12, 3,0,12}, {5,0,12, 5,0,12}, 
            	{1,0,11, 3,0,11}, {5,0,11, 7,0,11}, 
            	{1,0,10, 1,0,10}, {7,0,10, 7,0,10}, 
            	{1,0,9, 3,0,9}, {5,0,9, 7,0,9}, 
            	{3,0,8, 3,0,8}, {5,0,8, 5,0,8}, 
            	{1,0,7, 3,0,7}, {5,0,7, 7,0,7}, 
            	{1,0,6, 1,0,6}, {7,0,6, 7,0,6}, 
            	{1,0,5, 3,0,5}, {5,0,5, 7,0,5}, 
            	{3,0,4, 3,0,4}, {5,0,4, 5,0,4}, 
            	{1,0,3, 3,0,3}, {5,0,3, 9,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{3,1,13, 5,1,13}, 
            	{3,1,12, 3,1,12}, {5,1,12, 5,1,12}, 
            	{1,1,11, 3,1,11}, {5,1,11, 7,1,11}, 
            	{1,1,10, 1,1,10}, {7,1,10, 7,1,10}, 
            	{1,1,9, 3,1,9}, {5,1,9, 7,1,9}, 
            	{3,1,8, 3,1,8}, {5,1,8, 5,1,8}, 
            	{1,1,7, 3,1,7}, {5,1,7, 7,1,7}, 
            	{1,1,6, 1,1,6}, {7,1,6, 7,1,6}, 
            	{1,1,5, 3,1,5}, {5,1,5, 7,1,5}, 
            	{3,1,4, 3,1,4}, {5,1,4, 5,1,4}, 
            	{1,1,3, 3,1,3}, {5,1,3, 9,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			{9,2,3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	{2,2,12, 2,3,12}, {6,2,12, 6,3,12}, 
            	{2,2,8, 2,3,8}, {6,2,8, 6,3,8}, 
            	{2,2,4, 2,3,4}, {6,2,4, 6,3,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
            	{2,4,12}, {6,4,12}, 
            	{2,4,8}, {6,4,8}, 
            	{2,4,4}, {6,4,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
        		{2,2,10, 2,3,10}, {6,2,10, 6,3,10}, 
        		{2,2,6, 2,3,6}, {6,2,6, 6,3,6}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
            	{2,4,9, 2,4,11}, {6,4,9, 6,4,11}, 
            	{2,4,5, 2,4,7}, {6,4,5, 6,4,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
                	{2,3,11}, {6,3,11}, 
                	{2,3,9}, {6,3,9}, 
                	{2,3,7}, {6,3,7}, 
                	{2,3,5}, {6,3,5}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{10,2,3, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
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
	
	
	// --- Desert Hop Vineyard --- //
	// designed by THASSELHOFF

	public static class DesertHopVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"        FFF     ",
    			"        FFF     ",
    			"      FFFFFFF   ",
    			"      FFFFFFF   ",
    			"    FFFFFFFFFFF ",
    			"    FFFFFFFFFFFF",
    			"    FFFFFFFFFFFF",
    			"   FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFF FFF   ",
    			"FFFFFF          ",
    			" FFF            ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 11;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertHopVineyard() {}

		public DesertHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		// Entry
        		{1,1,0, 3}, {2,1,0, 3}, {3,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeSandstoneStairsBlock, this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
        		this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeSandstoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.sandstone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
            
        	// Sandstone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sandstone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneBlock = (Block)blockObject[0]; int biomeSandstoneMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{8,1,13, 10,1,13}, 
        		{8,1,12, 8,1,12}, {10,1,12, 10,1,12}, 
        		{6,1,11, 8,1,11}, {10,1,11, 12,1,11}, 
        		{6,1,10, 6,1,10}, {12,1,10, 12,1,10}, 
        		{4,1,9, 6,1,9}, {8,1,9, 8,1,9}, {10,1,9, 10,1,9}, {12,1,9, 14,1,9}, 
        		{4,1,8, 5,1,8}, {9,1,8, 9,1,8}, {13,1,8, 15,1,8}, 
        		{4,1,7, 6,1,7}, {8,1,7, 10,1,7}, {12,1,7, 15,1,7}, 
        		{3,1,6, 5,1,6}, {9,1,6, 9,1,6}, {13,1,6, 15,1,6}, 
        		{0,1,5, 6,1,5}, {8,1,5, 10,1,5}, {12,1,5, 15,1,5}, 
        		{0,1,4, 5,1,4}, {9,1,4, 9,1,4}, {13,1,4, 15,1,4}, 
        		{0,1,3, 2,1,3}, {8,1,3, 10,1,3}, {12,1,3, 14,1,3}, 
        		{0,1,2, 8,1,2}, {10,1,2, 12,1,2}, 
        		{0,1,1, 5,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
            // Sandstone wall into fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandstoneWallIntoFenceBlock = (Block)blockObject[0]; int biomeSandstoneWallIntoFenceMeta = (Integer)blockObject[1];
        	Object[] tryObject = ModObjects.chooseModSandstoneWall(this.materialType==MaterialType.MESA);
        	if ((this.materialType==MaterialType.SAND || this.materialType==MaterialType.MESA) && tryObject != null)
        	{
        		blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)(tryObject[0]), (Integer)(tryObject[1]), this.materialType, this.biome, this.disallowModSubs); biomeSandstoneWallIntoFenceBlock = (Block)blockObject[0]; biomeSandstoneWallIntoFenceMeta = (Integer)blockObject[1];
        	}
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{0,2,1, 1,2,1}, 
        		{0,2,2, 0,2,5}, 
        		{1,2,5, 3,2,5}, 
        		{3,2,6, 4,2,6}, 
        		{4,2,7, 4,2,9}, 
        		{5,2,9, 6,2,9}, 
        		{6,2,10, 6,2,11}, 
        		{7,2,11, 8,2,11}, 
        		{8,2,12, 8,2,13}, 
        		{9,2,13, 10,2,13}, 
        		{10,2,11, 10,2,12}, 
        		{11,2,11, 12,2,11}, 
        		{12,2,9, 12,2,10}, 
        		{13,2,9, 14,2,9}, 
        		{14,2,8, 15,2,8}, 
        		{15,2,4, 15,2,7}, 
        		{14,2,3, 14,2,4}, 
        		{12,2,3, 13,2,3}, 
        		{10,2,2, 12,2,2}, 
        		{8,2,3, 10,2,3}, 
        		{5,2,2, 8,2,2}, 
        		{3,2,1, 5,2,1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeSandstoneWallIntoFenceBlock, biomeSandstoneWallIntoFenceMeta, biomeSandstoneWallIntoFenceBlock, biomeSandstoneWallIntoFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{8,3,11, -1}, {10,3,11, -1}, 
            	{10,3,8, -1}, 
            	{3,3,6, -1}, 
            	{14,3,4, -1}, 
            	{8,3,3, -1}, {10,3,3, -1}, 
            	{5,3,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{7,2,5, 7,2,5}, {7,2,7, 7,2,10}, 
            	{8,2,10, 10,2,10}, 
            	{11,2,5, 11,2,5}, {11,2,7, 11,2,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{9,2,12, 9,4,12}, 
            	{5,2,8, 5,4,8}, {9,2,8, 9,4,8}, {13,2,8, 13,4,8}, 
            	{5,2,6, 5,4,6}, {9,2,6, 9,4,6}, {13,2,6, 13,4,6}, 
            	{5,2,4, 5,4,4}, {9,2,4, 9,4,4}, {13,2,4, 13,4,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
        		{9,5,12}, 
            	{5,5,8}, {9,5,8}, {13,5,8}, 
            	{5,5,6}, {9,5,6}, {13,5,6}, 
            	{5,5,4}, {9,5,4}, {13,5,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
        		{9,5,9, 9,5,11}, 
            	{6,5,8, 8,5,8}, {10,5,8, 12,5,8}, 
            	{6,5,6, 8,5,6}, {10,5,6, 12,5,6}, 
            	{6,5,4, 8,5,4}, {10,5,4, 12,5,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
        		{9,2,11}, {9,3,11}, {9,4,11}, 
        		{9,2,9}, {9,3,9}, {9,4,9}, 
        		
        		{6,4,8}, {8,4,8}, {10,4,8}, {12,4,8}, 
        		{6,3,8}, {8,3,8}, {10,3,8}, {12,3,8}, 
        		{6,2,8}, {8,2,8}, {10,2,8}, {12,2,8}, 
        		
        		{6,4,6}, {8,4,6}, {10,4,6}, {12,4,6}, 
        		{6,3,6}, {8,3,6}, {10,3,6}, {12,3,6}, 
        		{6,2,6}, {8,2,6}, {10,2,6}, {12,2,6}, 
        		
        		{6,4,4}, {8,4,4}, {10,4,4}, {12,4,4}, 
        		{6,3,4}, {8,3,4}, {10,3,4}, {12,3,4}, 
        		{6,2,4}, {8,2,4}, {10,2,4}, {12,2,4}, 
        		})
            {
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
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
        		{9,1,11}, 
        		{9,1,9}, 
        		{6,1,8}, {8,1,8}, {10,1,8}, {12,1,8}, 
        		{6,1,6}, {8,1,6}, {10,1,6}, {12,1,6}, 
        		{6,1,4}, {8,1,4}, {10,1,4}, {12,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,3, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{8,0,10, 10,0,10}, 
            	{7,0,4, 7,0,10}, {11,0,3, 11,0,10}, 
            	{3,0,3, 7,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{8,1,10, 10,1,10}, 
            	{7,1,4, 7,1,10}, {11,1,3, 11,1,10}, 
            	{3,1,3, 7,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			{3,2,3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
	
	
	// --- Taiga Tavern --- //
	// designed by THASSELHOFF
	
	public static class TaigaTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"      FFF      ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			"     FFFFF     ",
    			"     FFFFF     ",
    			"     FFFFF     ",
    			"     FFFFF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaTavern() {}
		
		public TaigaTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static TaigaTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color4WhiteMeta = GeneralConfig.useVillageColors ? this.townColor4 : 0;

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
            	{2,0,1}, {12,0,1}, 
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
    			// Back wall
    			{2,3,10, 4,3,10}, {10,3,10, 12,3,10}, 
    			{2,2,10, 2,2,10}, {4,2,10, 4,2,10}, {10,2,10, 10,2,10}, {12,2,10, 12,2,10}, 
    			{2,0,10, 4,1,10}, {10,0,10, 12,1,10}, 
    			// Left wall
    			{1,6,6, 1,6,6}, {1,6,8, 1,6,8}, 
    			{1,5,5, 1,5,9}, 
    			{1,3,5, 1,3,9}, 
    			{1,2,5, 1,2,5}, {1,2,9, 1,2,9}, 
    			{1,0,5, 1,1,9}, 
    			// Right wall
    			{13,6,6, 13,6,6}, {13,6,8, 13,6,8}, 
    			{13,5,5, 13,5,9}, 
    			{13,0,5, 13,3,9}, 
    			// Front wall
    			{2,3,4, 4,3,4}, {10,3,4, 12,3,4}, 
    			{2,2,4, 2,2,4}, {4,2,4, 4,2,4}, {10,2,4, 10,2,4}, {12,2,4, 12,2,4}, 
    			{2,0,4, 4,1,4}, {6,0,4, 6,3,4}, {7,3,4, 7,3,4}, {8,0,4, 8,3,4}, {10,0,4, 12,1,4}, 
    			// Floor
    			{2,0,9, 5,0,9}, {9,0,9, 12,0,9}, 
    			{2,0,5, 12,0,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Frame
            	{1,0,10, 1,3,10}, {5,0,10, 5,3,10}, {9,0,10, 9,3,10}, {13,0,10, 13,3,10}, 
            	{1,0,4, 1,3,4}, {5,0,4, 5,3,4}, {9,0,4, 9,3,4}, {13,0,4, 13,3,4}, 
            	// Entry
            	{5,0,1, 5,3,1}, {9,0,1, 9,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,5,1, 8,5,4}, 
            	{5,4,1, 6,4,3}, {8,4,1, 9,4,3}, 
            	{1,4,5, 1,4,9}, {13,4,5, 13,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{0,7,6, 14,7,6}, {0,7,7, 1,7,7}, {5,7,7, 5,7,7}, {9,7,7, 9,7,7}, {13,7,7, 14,7,7}, {0,7,8, 14,7,8}, 
    			{0,4,10, 5,4,10}, {9,4,10, 14,4,10}, 
    			{0,4,4, 14,4,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{5,5,5, 5,5,9}, {9,5,5, 9,5,9}, 
            	// Entry ground
            	{7,0,4, 7,0,4}, 
            	{6,0,1, 8,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{5,0,2, 5,0,3}, {9,0,2, 9,0,3}, 
            	// Ceiling
            	{2,5,9, 4,5,9}, {6,5,9, 6,5,9}, {8,5,9, 8,5,9}, {10,5,9, 12,5,9}, 
            	{2,5,5, 4,5,5}, {6,5,5, 8,5,5}, {10,5,5, 12,5,5}, 
            	{2,6,6, 12,6,6}, {2,6,8, 12,6,8}, 
            	// Pub area
            	{12,1,5, 12,1,9}, 
            	// 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{0,5,10, 5,5,10, 2}, {9,5,10, 14,5,10, 2}, 
        		{0,6,9, 6,6,9, 2}, {8,6,9, 14,6,9, 2}, 
        		{0,6,5, 14,6,5, 3}, 
        		{0,5,4, 5,5,4, 3}, {9,5,4, 14,5,4, 3}, 
        		// Roof trim
        		{14,5,9, 14,5,9, 3+4}, {14,6,8, 14,6,8, 3+4}, {14,6,6, 14,6,6, 2+4}, {14,5,5, 14,5,5, 2+4}, 
        		{0,5,9, 0,5,9, 3+4}, {0,6,8, 0,6,8, 3+4}, {0,6,6, 0,6,6, 2+4}, {0,5,5, 0,5,5, 2+4}, 
        		// Entry steps
        		{5,0,0, 5,0,0, 0}, {6,0,0, 8,0,0, 3}, {9,0,0, 9,0,0, 1}, 
        		// Seats
        		{3,1,7, 4,1,7, 2}, {3,1,9, 4,1,9, 3}, 
        		// Pub counter
        		{10,1,5, 10,1,5, 2+4}, {10,1,6, 10,1,7, 1+4}, {10,1,8, 10,1,8, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{12,4,5, 12,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
    		
    		
    		// Brick Blocks - not biome adjusted
        	for(int[] uvwuvw : new int[][]{
        		{7,3,11, 7,8,11},
        		{6,0,11, 8,2,11}, 
        		{6,0,10, 6,8,10}, {8,0,10, 8,8,10}, 
        		{7,3,9, 7,8,9},
        		{6,1,9, 6,1,9}, {8,1,9, 8,1,9}, 
        		{6,0,9, 8,0,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
    		
    		// Brick Stairs - not biome adjusted
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{6,2,9, 0}, {8,2,9, 1}, 
    			{6,3,11, 0}, {8,3,11, 1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
    		
    		
    		// Brick Slab (upper) - not biome adjusted
    		for(int[] uvw : new int[][]{
    			{7,2,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 4+8, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Brick Slab (lower) - not biome adjusted
    		for(int[] uvw : new int[][]{
    			{7,9,11}, 
    			{6,9,10}, {8,9,10}, 
    			{7,9,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 4, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Hay bales
    		for(int[] uvwo : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			{7,0,10, 0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, uvwo[3]==0 ? 0 : 4 + (uvwo[3]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{7,1,10}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvw : new int[][]{
            	{7,1,9}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.iron_bars, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Back windows
        		{3,2,10}, {11,2,10}, 
        		{1,2,6}, {1,2,7}, {1,2,8}, 
        		{3,2,4}, {11,2,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwuvwm : new int[][]{
        		// Left tower
        		{2,7,7, 4,7,7, color4WhiteMeta},
        		{6,7,7, 8,7,7, color4WhiteMeta},
        		{10,7,7, 12,7,7, color4WhiteMeta},
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass, uvwuvwm[6], Blocks.stained_glass, uvwuvwm[6], false);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chair arm rests
        		{2,1,9, 3}, {5,1,9, 1}, 
        		{2,1,7, 3}, {5,1,7, 1}, 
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
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Bar counter
            	{10,1,9, 0, 1, 0}, 
            	// Lantern posts
            	{2,4,5, 1, 0, 1}, {2,4,9, 1, 0, 1}, 
            	// Rear shutters
            	{2,2,11, 0, 1, 1}, {4,2,11, 0, 1, 1}, {10,2,11, 0, 1, 1}, {12,2,11, 0, 1, 1}, 
            	// Left shutters
            	{0,6,7, 3, 1, 1}, 
            	{0,2,5, 3, 1, 1}, {0,2,9, 3, 1, 1}, 
            	// Front shutters
            	{2,2,3, 2, 1, 1}, {4,2,3, 2, 1, 1}, {10,2,3, 2, 1, 1}, {12,2,3, 2, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	// Seating area
//            	{2,1,5, 5,1,5}, {3,1,8, 4,1,8}, 
            	// Pub area
            	{12,3,5, 12,3,6}, {12,3,8, 12,3,9}, 
            	{12,2,5, 12,2,5}, {12,2,7, 12,2,7}, {12,2,9, 12,2,9}, 
            	// Ceiling windows
            	{1,6,7, 1,6,7}, {13,6,7, 13,6,7}, 
            	// Lantern posts
            	{2,4,5, 2,4,5}, {2,4,9, 2,4,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Entry
            	{7,4,2}, 
            	// Interior
            	{2,3,5}, {2,3,9}, 
            	{5,4,7}, {9,4,7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
            
            // Table
            for (int[] uvwo : new int[][]{
    			// orientation (of replacement stairs) since non-vanilla pressure plates + fences aren't allowed without BugTorch:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = forward facing, away from you
    			// 3 = back facing, towards you
            	{2,1,5, 2}, {3,1,5, 2}, {4,1,5, 2}, {5,1,5, 2}, 
            	{3,1,8, -2}, {4,1,8, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
        		}
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{7,1,4, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Side of building
    			{12,3,7, 3, 3, 0}, 
    			{12,2,8, 3, 3, 0}, {12,2,6, 3, 3, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				{4,5,7, 3, 0}, // White
    				{6,5,7, 1, 0}, // White
    				{8,5,7, 3, 0}, // White
    				{10,5,7, 1, 0}, // White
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Bar area
            		{11,1,5}, {11,1,6}, {11,1,7}, {11,1,8}, {11,1,9}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Taiga Apiary --- //
	// designed by THASSELHOFF
	
	public static class TaigaApiary extends StructureVillageVN.VNComponent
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
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"      FFF    ",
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
    	
		public TaigaApiary() {}

		public TaigaApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color4WhiteMeta = GeneralConfig.useVillageColors ? this.townColor4 : 0;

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
            	// Front Stairs
            	{6,0,0, 3}, {7,0,0, 3}, {8,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front porch
    			{3,0,1, 3,0,3}, 
    			{3,0,1, 9,0,3}, 
    			// Front wall
    			{3,3,3, 9,3,3}, 
    			{3,2,3, 3,2,3}, {6,2,3, 6,2,3}, 
    			{3,1,3, 6,1,3}, {8,1,3, 9,2,3}, 
    			// Left wall
    			{3,3,4, 3,3,9}, 
    			{3,2,3, 3,2,4}, {3,2,6, 3,2,7}, {3,2,9, 3,2,9}, 
    			{3,0,4, 3,1,9}, 
    			// Right wall
    			{9,3,4, 9,3,9}, 
    			{9,2,3, 9,2,4}, {9,2,6, 9,2,7}, {9,2,9, 9,2,9}, 
    			{9,0,4, 9,1,9}, 
    			// Back wall
    			{3,3,10, 9,3,10}, 
    			{3,0,10, 4,2,10}, 
    			{6,0,10, 6,2,10}, {9,0,10, 9,2,10}, 
    			{7,0,10, 8,1,10}, 
    			{5,0,10, 5,0,10}, 
    			// Garden
    			{4,0,11, 6,0,12}, 
    			{0,0,10, 2,0,10}, {10,0,10, 12,0,10}, 
    			{0,0,11, 0,0,16}, {12,0,11, 12,0,16}, 
    			{1,0,16, 11,0,16}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Front porch
        		{3,1,1, 3,1,2}, {4,1,1, 5,1,1}, {9,1,1, 9,1,2}, 
        		// Back garden
        		{4,1,11, 4,1,11}, {6,1,11, 6,1,11}, 
        		{0,1,10, 2,1,10}, {10,1,10, 12,1,10}, 
    			{0,1,11, 0,1,16}, {12,1,11, 12,1,16}, 
    			{1,1,16, 11,1,16}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{5,4,3, 7,4,3}, 
            	// Back wall
            	{5,4,10, 7,4,10}, 
            	// Ceiling
            	{6,6,3, 6,6,10}, 
            	{5,5,3, 5,5,10}, {7,5,3, 7,5,10}, 
            	{4,4,3, 4,4,10}, {8,4,3, 8,4,10}, 
            	// Floor
            	{4,0,4, 8,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,6,2, 7,6,11}, 
            	{2,3,2, 2,3,11}, {3,4,2, 3,4,11}, {4,5,2, 4,5,11}, {5,6,2, 5,6,11}, 
            	{10,3,2, 10,3,11}, {9,4,2, 9,4,11}, {8,5,2, 8,5,11}, {7,6,2, 7,6,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Counter
        		{7,1,6, 2+4}, {7,1,9, 3+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{7,1,7, 7,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Counter
        		{6,1,9, 3}, 
        		{6,1,8, 3}, 
        		{6,1,7, 3}, 
        		{6,1,6, 3}, 
        		{7,1,5, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Front
        		{4,4,2, 8,4,2}, 
        		// Ceiling
        		{6,5,3, 6,5,10}, 
        		{6,4,5, 6,4,5}, {6,4,8, 6,4,8}, 
        		// Back
        		{4,4,11, 8,4,11}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{6,3,5}, {6,3,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Front porch
            	{3,2,1}, {9,2,1}, 
            	// Garden
            	{4,2,11}, 
            	{0,2,10}, {12,2,10}, 
            	{0,2,16}, {12,2,16}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Counter
            	{8,1,6, 1, 1, 0}, 
            	// Front shutters
            	{3,2,2, 2, 1, 1}, {6,2,2, 2, 1, 1}, 
            	// Left shutters
            	{2,2,4, 3, 1, 1}, {2,2,6, 3, 1, 1}, {2,2,7, 3, 1, 1}, {2,2,9, 3, 1, 1}, 
            	// Right shutters
            	{10,2,4, 1, 1, 1}, {10,2,6, 1, 1, 1}, {10,2,7, 1, 1, 1}, {10,2,9, 1, 1, 1}, 
            	// Back shutters
            	{6,2,11, 0, 1, 1}, {9,2,11, 0, 1, 1}, 
            	// Front trim
            	{5,5,2, 2, 0, 0}, {6,5,2, 2, 0, 0}, {7,5,2, 2, 0, 0}, 
            	{3,3,2, 2, 1, 0}, {4,3,2, 2, 1, 0}, {5,3,2, 2, 1, 0}, {6,3,2, 2, 1, 0}, {7,3,2, 2, 1, 0}, {8,3,2, 2, 1, 0}, {9,3,2, 2, 1, 0}, 
            	// Back trim
            	{5,5,11, 0, 0, 0}, {6,5,11, 0, 0, 0}, {7,5,11, 0, 0, 0}, 
            	{3,3,11, 0, 1, 0}, {4,3,11, 0, 1, 0}, {5,3,11, 0, 1, 0}, {6,3,11, 0, 1, 0}, {7,3,11, 0, 1, 0}, {8,3,11, 0, 1, 0}, {9,3,11, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{4,1,4, 4,1,5}, {4,1,6, 4,3,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Back windows
        		{7,2,10, 8,2,10, color4WhiteMeta},
        		// Left windows
        		{3,2,5, 3,2,5, color4WhiteMeta},
        		{3,2,8, 3,2,8, color4WhiteMeta},
        		// Right windows
        		{9,2,5, 9,2,5, color4WhiteMeta},
        		{9,2,8, 9,2,8, color4WhiteMeta},
        		// Front windows
        		{4,2,3, 5,2,3, color4WhiteMeta},
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Front
            	{7,1,3, 0, 1, 0}, 
            	// Back
            	{5,1,10, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		// To be used as the base of the fake decorative trees
        		{4,1,9, 10}, {8,1,4, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Podzol
            for(int[] uvwuvw : new int[][]{
            	{7,0,11, 8,0,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.dirt, 2, Blocks.grass, 0, false);	
            }
            
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{10,1,14, 10,6,14}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvws : new int[][]{ // Put 0 as the index 7 value if unsheared, 4 if sheared
        		// On the yard tree
        		{9,4,16, 12,5,16, yardTreeID, 0}, 
        		{8,4,15, 12,5,15, yardTreeID, 0}, {9,6,15, 10,6,15, yardTreeID, 0}, {10,7,15, 10,7,15, yardTreeID, 0}, 
        		{8,4,14, 9,5,14, yardTreeID, 0}, {9,6,14, 9,7,14, yardTreeID, 0}, {10,7,14, 10,7,14, yardTreeID, 0}, {11,6,14, 11,7,14, yardTreeID, 0}, {11,4,14, 12,5,14, yardTreeID, 0}, 
        		{8,4,13, 12,5,13, yardTreeID, 0}, {10,6,13, 11,6,13, yardTreeID, 0}, {10,7,13, 10,7,13, yardTreeID, 0}, 
        		{8,4,12, 11,4,12, yardTreeID, 0}, {9,5,12, 12,5,12, yardTreeID, 0}, 
        		
        		// Interior decor
        		{4,2,9, 4,3,9, 1, 4}, // Spruce
        		{8,2,4, 8,3,4, 1, 4}, // Spruce
        		// Back bushes
        		{7,1,11, 8,1,11, 1, 4}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvws[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvws[6]%4 + uvwuvws[7];
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvws[0], uvwuvws[1], uvwuvws[2], uvwuvws[3], uvwuvws[4], uvwuvws[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{9,3,14, 3}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{1,0,11, 3,0,12}, {7,0,12, 8,0,12}, {9,0,11, 11,0,12}, 
            	{1,0,13, 11,0,13}, 
            	{1,0,14, 9,0,14}, {11,0,14, 11,0,14}, 
            	{1,0,15, 11,0,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{1,1,15}, {2,1,15}, {3,1,15}, {4,1,15}, {5,1,15}, {6,1,15}, {7,1,15}, {8,1,15}, {9,1,15}, {10,1,15}, {11,1,15}, 
            	{1,1,14}, {2,1,14}, {3,1,14}, {4,1,14}, {5,1,14}, {6,1,14}, {7,1,14}, {8,1,14}, {9,1,14},            {11,1,14}, 
            	{1,1,13}, {2,1,13}, {3,1,13}, {4,1,13}, {5,1,13}, {6,1,13}, {7,1,13},           {9,1,13}, {10,1,13}, {11,1,13}, 
            	{1,1,12}, {2,1,12}, {3,1,12},                               {7,1,12}, {8,1,12}, {9,1,12}, {10,1,12}, {11,1,12}, 
            	{1,1,11}, {2,1,11}, {3,1,11},                                                   {9,1,11}, {10,1,11}, {11,1,11}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// -1 is nothing
            	// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==-1) {continue;}
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{8,1,13, 3}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{8,1,9, 2}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{8,1,7}, {8,1,8}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Taiga Rice Field --- //
	// designed by THASSELHOFF
	
	public static class TaigaRiceField extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"        FFFF       ",
    			"     FFFFFFFFFF    ",
    			"    FFFFFFFFFFFF   ",
    			"   FFFFFFFFFFFFFF  ",
    			" FFFFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFFPF ",
    			"   FFFFFFFFFFFFFPF ",
    			"   FFFFFFFFFFFFFFF ",
    			"    FFFFFFFFFFFFFFF",
    			"     FFFFPPPPPPPFFF",
    			"      FFFPFFF   FF ",
    			"       FFPFF       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaRiceField() {}

		public TaigaRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,2,8, 7,2,8}, 
            	{9,2,3, 9,2,6}, {9,2,10, 9,2,12},  
            	{16,2,2, 16,2,4}, {16,2,8, 16,2,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Decor
            int[][] decorUVW = new int[][]{
            	{2,1,0},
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
            
            
            // Water underneath slabs
            for(int[] uvwuvw : new int[][]{
            	{5,1,8, 7,1,8}, 
            	{9,1,3, 9,1,6}, {9,1,10, 9,1,12},  
            	{16,1,2, 16,1,3}, {16,1,8, 16,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
            
            
            // Water
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	{1,1,10, 3,1,10}, 
            	{4,1,5, 4,1,11}, {5,1,4, 5,1,5}, {5,1,11, 5,1,12}, {6,1,12, 6,1,13}, 
            	{7,1,13, 12,1,13}, 
            	{12,1,12, 13,1,12}, {13,1,11, 14,1,11}, 
            	{14,1,5, 14,1,10}, {15,1,8, 15,1,8}, {17,1,8, 17,1,8}, 
            	{15,1,3, 15,1,5}, {17,1,2, 17,1,2}, 
            	{13,1,4, 13,1,5}, {12,1,3, 12,1,4}, {10,1,3, 11,1,3}, 
            	{12,1,8, 13,1,8}, 
            	{11,1,6, 11,1,10}, {10,1,6, 10,1,6}, {10,1,10, 10,1,10}, 
            	{8,1,6, 8,1,6}, {8,1,10, 8,1,10}, 
            	{7,1,6, 7,1,7}, {7,1,9, 7,1,10}, 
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
	            List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.09+randomFromXYZ.nextFloat()*0.02, randomFromXYZ);
	    		for (int[] uvw : lilypadPositions) {
	    			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
	    		}
            }
        	
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{1,0,10, 3,0,10}, 
            	{4,0,5, 4,0,11}, {5,0,4, 5,0,5}, {5,0,11, 5,0,12}, {6,0,12, 6,0,13}, 
            	{7,0,13, 12,0,13}, 
            	{12,0,12, 13,0,12}, {13,0,11, 14,0,11}, 
            	{14,0,5, 14,0,10}, {15,0,8, 15,0,8}, {17,0,8, 17,0,8}, 
            	{15,0,3, 15,0,5}, {17,0,2, 17,0,2}, 
            	{13,0,4, 13,0,5}, {12,0,3, 12,0,4}, {10,0,3, 11,0,3}, 
            	{12,0,8, 13,0,8}, 
            	{11,0,6, 11,0,10}, {10,0,6, 10,0,6}, {10,0,10, 10,0,10}, 
            	{8,0,6, 8,0,6}, {8,0,10, 8,0,10}, 
            	{7,0,6, 7,0,7}, {7,0,9, 7,0,10}, 
            	// Slab parts
            	{5,0,8, 7,0,8}, 
            	{9,0,3, 9,0,6}, {9,0,10, 9,0,12},  
            	{16,0,2, 16,0,3}, {16,0,8, 16,0,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,2,1, 6,5,1}, {6,5,2, 6,5,2}, 
            	{12,2,1, 12,5,1}, {12,5,2, 12,5,2}, 
            	{18,2,2, 18,5,2}, {17,5,2, 17,5,2}, 
            	{3,2,6, 3,5,6}, {3,5,7, 3,5,7}, 
            	{18,2,7, 18,5,7}, {17,5,7, 17,5,7}, 
            	{4,2,12, 4,5,12}, {4,5,11, 4,5,11}, 
            	{16,2,12, 16,5,12}, {15,5,12, 15,5,12}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{6,4,2}, 
            	{12,4,2}, 
            	{17,4,2}, 
            	{3,4,7}, 
            	{17,4,7}, 
            	{4,4,11}, 
            	{15,4,12}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	{7,1,12}, {8,1,12}, {10,1,12}, {11,1,12}, {14,1,12}, 
            	{6,1,11}, {7,1,11}, {8,1,11}, {10,1,11}, {11,1,11}, {12,1,11}, {15,1,11}, 
            	{5,1,10}, {6,1,10}, {12,1,10}, {13,1,10}, {15,1,10}, {16,1,10}, 
            	{5,1,9}, {6,1,9}, {8,1,9}, {9,1,9}, {10,1,9}, {12,1,9}, {13,1,9}, {15,1,9}, {16,1,9}, 
            	{8,1,8}, {9,1,8}, {10,1,8}, {10,1,8}, 
            	{5,1,7}, {6,1,7}, {8,1,7}, {9,1,7}, {10,1,7}, {12,1,7}, {13,1,7}, {15,1,7}, {16,1,7}, 
            	{5,1,6}, {6,1,6}, {12,1,6}, {13,1,6}, {15,1,6}, 
            	{6,1,5}, {7,1,5}, {8,1,5}, {10,1,5}, {11,1,5}, {12,1,5}, 
            	{6,1,4}, {7,1,4}, {8,1,4}, {10,1,4}, {11,1,4}, {14,1,4}, 
            	{6,1,3}, {7,1,3}, {8,1,3}, {13,1,3}, {14,1,3}, 
            	{7,1,2}, {8,1,2}, 
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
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
	
	
	// --- Taiga Grape Vineyard --- //
	// designed by THASSELHOFF

	public static class TaigaGrapeVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFF ",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			" FFFFFFFFFF",
    			"  FFFFFFFFF",
    			"    FFFFFF ",
    			"     FFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+4+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaGrapeVineyard() {}

		public TaigaGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1,0,0},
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
            	// Front Stairs
            	{4,1,9, 3}, {7,1,11, 0}, 
            	{2,1,6, 3}, {5,1,5, 2}, {8,1,5, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
            
            // Podzol
            for(int[] uvw : new int[][]{
            	{1,1,10}, {5,1,10}, 
            	{1,1,7}, {5,1,7}, 
            	{2,1,4}, {6,1,4}, 
            	{8,1,8}, {8,1,12}, 
            	{9,1,2}, {9,1,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.dirt, 2, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{0,1,11, 0,3,11}, {5,1,13, 5,3,13}, 
        		{0,1,8, 0,3,8}, {10,1,8, 10,3,8}, 
        		{4,1,1, 4,3,1}, {8,1,1, 8,3,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{0,4,11}, {5,4,13}, 
        		{0,4,8}, {10,4,8}, 
        		{4,4,1}, {8,4,1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical

            	{1,1,11, 0, 0, 1}, {2,1,11, 0, 0, 1}, {3,1,11, 0, 0, 1}, {4,1,11, 0, 0, 1}, {5,1,11, 0, 0, 1}, 
            	{0,1,10, 3, 0, 1},                                                       {6,1,10, 1, 0, 1}, 
            	{1,1,9, 2, 0, 1}, {2,1,9, 2, 0, 1}, {3,1,9, 2, 0, 1},                   {5,1,9, 2, 0, 1}, 

            	{1,1,8, 0, 0, 1}, {2,1,8, 0, 0, 1}, {3,1,8, 0, 0, 1}, {4,1,8, 0, 0, 1}, {5,1,8, 0, 0, 1}, 
            	{0,1,7, 3, 0, 1},                                                       {6,1,7, 1, 0, 1}, 
            	{1,1,6, 2, 0, 1},                   {3,1,6, 2, 0, 1}, {4,1,6, 2, 0, 1}, {5,1,6, 2, 0, 1}, 

            	{2,1,5, 0, 0, 1}, {3,1,5, 0, 0, 1}, {4,1,5, 0, 0, 1},                   {6,1,5, 0, 0, 1}, 
            	{1,1,4, 3, 0, 1},                                                       {7,1,4, 1, 0, 1}, 
            	{2,1,3, 2, 0, 1}, {3,1,3, 2, 0, 1}, {4,1,3, 2, 0, 1}, {5,1,3, 2, 0, 1}, {6,1,3, 2, 0, 1},
            	
            	{7,1,12, 3, 0, 1}, {8,1,13, 0, 0, 1}, {9,1,12, 1, 0, 1},
            	                                     {9,1,11, 1, 0, 1}, 
            	{7,1,10, 3, 0, 1},                   {9,1,10, 1, 0, 1}, 
            	{7,1,9, 3, 0, 1},                   {9,1,9, 1, 0, 1}, 
            	{7,1,8, 3, 0, 1}, {8,1,7, 2, 0, 1}, {9,1,8, 1, 0, 1}, 
            	
            	{8,1,6, 3, 0, 1}, {9,1,7, 0, 0, 1}, {10,1,6, 1, 0, 1}, 
            	                                    {10,1,5, 1, 0, 1}, 
            	{8,1,4, 3, 0, 1},                   {10,1,4, 1, 0, 1}, 
            	{8,1,3, 3, 0, 1},                   {10,1,3, 1, 0, 1}, 
            	{8,1,2, 3, 0, 1}, {9,1,1, 2, 0, 1}, {10,1,2, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{1,2,10, 1,2,10}, {5,2,10, 5,2,10}, 
            	{1,2,7, 1,2,7}, {5,2,7, 5,2,7}, 
            	{2,2,4, 2,2,4}, {6,2,4, 6,2,4}, 
            	{8,2,8, 8,2,8}, {8,2,12, 8,2,12}, 
            	{9,2,2, 9,2,2}, {9,2,6, 9,2,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
        		{1,3,10}, {5,3,10}, 
            	{1,3,7}, {5,3,7}, 
            	{2,3,4}, {6,3,4}, 
            	{8,3,8}, {8,3,12}, 
            	{9,3,2}, {9,3,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
        		{3,2,10, 3,2,10}, 
            	{3,2,7, 3,2,7}, 
            	{4,2,4, 4,2,4}, 
            	{8,2,10, 8,2,10}, 
            	{9,2,4, 9,2,4}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
        		{2,3,10, 4,3,10}, 
            	{2,3,7, 4,3,7}, 
            	{3,3,4, 5,3,4}, 
            	{8,3,9, 8,3,11}, 
            	{9,3,3, 9,3,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
        			{2,2,10}, {4,2,10}, 
                	{2,2,7}, {4,2,7}, 
                	{3,2,4}, {5,2,4}, 
                	{8,2,9}, {8,2,11}, 
                	{9,2,3}, {9,2,5}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{2,1,10}, {4,1,10}, 
            	{2,1,7}, {4,1,7}, 
            	{3,1,4}, {5,1,4}, 
            	{8,1,9}, {8,1,11}, 
            	{9,1,3}, {9,1,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Filler, for underneath the water
            for(int[] uvw : new int[][]{
            	{2,0,10}, {4,0,10}, 
            	{2,0,7}, {4,0,7}, 
            	{3,0,4}, {5,0,4}, 
            	{8,0,9}, {8,0,11}, 
            	{9,0,3}, {9,0,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Composter - nothing on default
            Block compostBin = ModObjects.chooseModComposterBlock();
            if (compostBin != null)
            {
            	for(int[] uvw : new int[][]{
                	{6,1,1}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Taiga Hop Vineyard --- //
	// designed by THASSELHOFF

	public static class TaigaHopVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"       F   ",
    			"     FFFF  ",
    			"   FFFFFF  ",
    			" FFFFFFFF  ",
    			" PPFFFFFFFF",
    			" FFFFFFFFFF",
    			" FFFFFFFFFF",
    			" FFFFFFFFFF",
    			" PPPFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"PPFFFFFFFF ",
    			"FFFFFFFFFF ",
    			" FFFFFFFF  ",
    			"  FPF      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 4;
    	
		public TaigaHopVineyard() {}

		public TaigaHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,2,10, 7,2,10}, 
            	{4,2,6, 7,2,6}, 
            	{2,2,3, 7,2,3}, 
            	{8,2,3, 8,2,10}, 
            	{3,2,1, 3,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Water underneath slabs
            for(int[] uvwuvw : new int[][]{
            	{4,1,10, 7,1,10}, 
            	{5,1,6, 7,1,6}, 
            	{3,1,3, 4,1,3}, {7,1,3, 7,1,3}, 
            	{8,1,3, 8,1,5}, {8,1,7, 8,1,9}, 
            	{3,1,2, 3,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
            
            
            // Water
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	{7,1,8, 7,1,9}, {9,1,9, 9,1,9}, 
            	{5,1,7, 5,1,7}, 
            	{4,1,4, 4,1,5}, {5,1,5, 5,1,5}, {7,1,5, 7,1,5}, 
            	{7,1,2, 7,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            	waterCoords = FunctionsVN.addRangeOfCoordinates(Blocks.water, Blocks.water, null, waterCoords, uvwuvw);
            }
    		
    		
    		// Lilypads, placed randomly
            Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(structureBB.minX, structureBB.minY, structureBB.minZ)
        			);
            if (this.villageType != FunctionsVN.VillageType.DESERT && this.villageType != FunctionsVN.VillageType.SNOWY)
            {
            	
	            List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.09+randomFromXYZ.nextFloat()*0.02, randomFromXYZ);
	    		for (int[] uvw : lilypadPositions) {
	    			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
	    		}
            }
        	
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{4,0,10, 7,0,10}, 
            	{5,0,6, 7,0,6}, 
            	{3,0,3, 4,0,3}, {7,0,3, 7,0,3}, 
            	{8,0,3, 8,0,5}, {8,0,7, 8,0,9}, 
            	{3,0,2, 3,0,2}, 
            	{7,0,8, 7,0,9}, {9,0,9, 9,0,9}, 
            	{5,0,7, 5,0,7}, 
            	{4,0,4, 4,0,5}, {5,0,5, 5,0,5}, {7,0,5, 7,0,5}, 
            	{7,0,2, 7,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,2,11, 1,5,11}, {2,5,11, 2,5,11}, 
            	{0,2,5, 0,5,5}, {1,5,5, 1,5,5}, 
            	{2,2,0, 2,5,0}, {2,5,1, 2,5,1}, 
            	{8,2,1, 8,5,1}, {8,5,2, 8,5,2}, 
            	{10,2,6, 10,5,6}, {9,5,6, 9,5,6}, 
            	{10,2,10, 10,5,10}, {9,5,10, 9,5,10}, 
            	{7,2,14, 7,5,14}, {7,5,13, 7,5,13}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{2,4,11}, 
            	{1,4,5}, 
            	{2,4,1}, 
            	{8,4,2}, 
            	{9,4,6}, 
            	{9,4,10}, 
            	{7,4,13}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{4,2,12, 4,4,12}, {6,2,12, 6,4,12}, 
        		{4,2,8, 4,4,8}, {6,2,8, 6,4,8}, {10,2,8, 10,4,8}, 
        		{2,2,4, 2,4,4}, {6,2,4, 6,4,4}, {10,2,4, 10,4,4}, 
        		{1,2,2, 1,4,2}, {5,2,2, 5,4,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
        		{4,5,12}, {6,5,12}, 
        		{4,5,8}, {6,5,8}, {10,5,8}, 
        		{2,5,4}, {6,5,4}, {10,5,4}, 
        		{1,5,2}, {5,5,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
        		{4,5,9, 4,5,11}, {6,5,9, 6,5,11}, 
        		{7,5,8, 9,5,8}, 
        		{6,5,5, 6,5,7}, 
        		{3,5,4, 5,5,4}, {7,5,4, 9,5,4}, 
        		{2,5,2, 4,5,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
        		{4,2,9}, {4,3,9}, {4,4,9}, 
        		{4,2,11}, {4,3,11}, {4,4,11}, 
        		{6,2,9}, {6,3,9}, {6,4,9}, 
        		{6,2,11}, {6,3,11}, {6,4,11}, 
        		{7,2,8}, {7,3,8}, {7,4,8}, 
        		{9,2,8}, {9,3,8}, {9,4,8}, 
        		{6,2,5}, {6,3,5}, {6,4,5}, 
        		{6,2,7}, {6,3,7}, {6,4,7}, 
        		{3,2,4}, {3,3,4}, {3,4,4}, 
        		{5,2,4}, {5,3,4}, {5,4,4}, 
        		{7,2,4}, {7,3,4}, {7,4,4}, 
        		{9,2,4}, {9,3,4}, {9,4,4}, 
        		{2,2,2}, {2,3,2}, {2,4,2}, 
        		{4,2,2}, {4,3,2}, {4,4,2}, 
        		})
            {
        		// Set random seed
            	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(uvw[1]),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
            			);
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
        		{4,1,9}, 
        		{4,1,11}, 
        		{6,1,9}, 
        		{6,1,11}, 
        		{7,1,8}, 
        		{9,1,8}, 
        		{6,1,5}, 
        		{6,1,7}, 
        		{3,1,4}, 
        		{5,1,4}, 
        		{7,1,4}, 
        		{9,1,4}, 
        		{2,1,2}, 
        		{4,1,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Composter - nothing on default
            Block compostBin = ModObjects.chooseModComposterBlock();
            if (compostBin != null)
            {
            	for(int[] uvw : new int[][]{
                	{2,2,7}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
        protected int getVillagerType (int number) {return 0;}
	}
	
	
	// --- Savanna Tavern --- //
	// designed by AstroTibs
	
	public static class SavannaTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   FFF   ",
    			"  FFFFF  ",
    			" FFFFFFF ",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			" FFFFFFF ",
    			"  FFFFF  ",
    			"   FFF   ",
    			"    P    ",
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
    	
		public SavannaTavern() {}
		
		public SavannaTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static SavannaTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color3BrownMeta = GeneralConfig.useVillageColors ? this.townColor3 : 12;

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
            	{0,0,1},
            	{8,0,1},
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
        	
        	
            // Terracotta
        	for (int[] uvw : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{3,0,9}, {4,0,9}, {5,0,9}, 
        		{2,0,8}, {4,0,8}, {6,0,8}, 
        		{1,0,7}, {3,0,7}, {5,0,7}, {7,0,7}, 
        		{0,0,6}, {2,0,6}, {4,0,6}, {6,0,6}, {8,0,6}, 
        		{0,0,5}, {1,0,5}, {3,0,5}, {5,0,5}, {7,0,5}, {8,0,5}, 
        		{0,0,4}, {2,0,4}, {4,0,4}, {6,0,4}, {8,0,4}, 
        		{1,0,3}, {3,0,3}, {5,0,3}, {7,0,3}, 
        		{2,0,2}, {4,0,2}, {6,0,2}, 
        		{3,0,1}, {5,0,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.hardened_clay, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Stained Terracotta
        	int colorMeta = color3BrownMeta; // brown
        	for (int[] uvw : new int[][]{
        		{3,0,8}, {5,0,8}, 
        		{2,0,7}, {4,0,7}, {6,0,7}, 
        		{1,0,6}, {3,0,6}, {5,0,6}, {7,0,6}, 
        		{2,0,5}, {4,0,5}, {6,0,5}, 
        		{1,0,4}, {3,0,4}, {5,0,4}, {7,0,4}, 
        		{2,0,3}, {4,0,3}, {6,0,3}, 
        		{3,0,2}, {5,0,2}, 
        		{4,0,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, colorMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Ceiling beams
        		{3,4,9, 5,4,9}, 
        		{2,4,8, 6,4,8}, 
        		{1,4,7, 3,4,7}, {5,4,7, 7,4,7}, 
        		{0,4,6, 2,4,6}, {6,4,6, 8,4,6}, 
        		{0,4,5, 1,4,5}, {7,4,5, 8,4,5}, 
        		{0,4,4, 2,4,4}, {6,4,4, 8,4,4}, 
        		{1,4,3, 3,4,3}, {5,4,3, 7,4,3}, 
        		{2,4,2, 6,4,2}, 
        		{3,4,1, 5,4,1}, 
        		
        		{3,5,7, 5,5,7}, 
        		{2,5,4, 6,5,6}, 
        		{3,5,3, 5,5,3}, 
        		
        		// Torch posts
        		{2,1,7, 2,1,7}, 
        		{2,1,3, 2,1,3}, 
        		
        		// Windows
        		{0,2,5, 0,2,5}, {8,2,5, 8,2,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,2,3, -1}, {2,2,7, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Walls
            	{3,1,9, 5,3,9}, 
            	{1,1,7, 1,3,7}, {2,1,8, 2,3,8}, {6,1,8, 6,3,8}, {7,1,7, 7,3,7}, 
            	{0,1,4, 0,3,6}, {0,2,4, 0,2,4}, {0,2,6, 0,2,6}, {0,3,4, 0,3,6}, 
            	{8,1,4, 8,3,6}, {8,2,4, 8,2,4}, {8,2,6, 8,2,6}, {8,3,4, 8,3,6}, 
            	{1,1,3, 1,3,3}, {2,1,2, 2,3,2}, {6,1,2, 6,3,2}, {7,1,3, 7,3,3}, 
            	// Tables
            	{6,1,3, 6,1,3}, {6,1,7, 6,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
    		
    		// Stripped logs (Vertical)
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{3,1,1, 3,3,1}, {5,1,1, 5,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
    		
    		
    		// Hay bales
    		for(int[] uvwuvwo : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			{3,6,7, 5,6,7, 0}, 
    			{2,6,4, 6,6,6, 0}, 
    			{3,6,3, 5,6,3, 0}, 
    			
    			{3,5,8, 5,5,8, 0}, 
    			{2,5,7, 2,5,7, 0}, {6,5,7, 6,5,7, 0}, 
    			{1,5,4, 1,5,6, 0}, {7,5,4, 7,5,6, 0}, 
    			{2,5,3, 2,5,3, 0}, {6,5,3, 6,5,3, 0}, 
    			{3,5,2, 5,5,2, 0}, 
    			})
    		{
        		this.fillWithMetadataBlocks(world, structureBB,  uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5],
        				Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						false);
    		}
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Seats
        		{1,1,4, 2}, {1,1,6, 3}, 
        		{6,1,4, 2}, {6,1,6, 3}, 
        		{7,1,4, 2}, {7,1,6, 3}, 
        		// Counter
        		{3,1,8, 1+4}, {5,1,8, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
    		
            
            // Table
            for (int[] uvwo : new int[][]{
    			// orientation (of replacement stairs) since non-vanilla pressure plates + fences aren't allowed without BugTorch:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = facing forward, away from you
    			// 3 = facing back towards you
            	{1,1,5, -2}, {6,1,5, -2}, {7,1,5, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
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
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
//            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{6,2,3, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{6,2,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Entry
            	{4,3,1}, 
            	// Counter
            	{4,1,8}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{4,1,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
    			{4,3,8, 2, 2, 1}, 
    			{3,2,8, 2, 2, 0}, {4,2,8, 2, 2, 1}, {5,2,8, 2, 2, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{4,3,0, 2, 1, color3BrownMeta},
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
            		         {2,1,6}, {3,1,6}, {4,1,6}, {5,1,6}, 
            		         {2,1,5}, {3,1,5}, {4,1,5}, {5,1,5}, 
            		         {2,1,4}, {3,1,4}, {4,1,4}, {5,1,4}, 
            		                  {3,1,3}, {4,1,3}, {5,1,3}, 
            		                  {3,1,2}, {4,1,2}, {5,1,2}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Savanna Apiary --- //
	// designed by AstroTibs

	public static class SavannaApiary extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"           ",
    			"    FFF    ",
    			"   FFFFF   ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"  FFFFFFF  ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"   FFFFF   ",
    			"           ",
    			"     F     ",
    			"     F     ",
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
    	
		public SavannaApiary() {}

		public SavannaApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front entrance
            	{5,0,1, 5,0,1}, 
            	// Interior
            	{4,4,6, 4,4,9}, 
            	{7,2,7, 7,2,8}, 
            	// Backyard
            	{3,3,11, 3,3,12}, {7,3,11, 7,3,12}, 
            	{2,2,12, 3,2,12}, {7,2,12, 8,2,12}, 
            	{2,2,13, 2,2,14}, {8,2,13, 8,2,14}, 
            	{3,2,14, 3,2,15}, {7,2,14, 7,2,15}, 
            	{4,2,15, 4,2,16}, {6,2,15, 6,2,16}, 
            	// Wings
            	{3,5,6, 3,5,6}, {7,5,6, 7,5,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Head
        		{4,2,2, 4,3,2, 4}, // Yellow
        		{4,4,2, 4,4,2, 12}, // Brown
        		{5,4,2, 5,4,2, 4}, // Yellow
        		{6,4,2, 6,4,2, 12}, // Brown
        		{6,2,2, 6,3,2, 4}, // Yellow
        		
        		{3,2,3, 3,4,3, 12}, // Brown
        		{4,5,3, 6,5,3, 12}, // Brown
        		{7,2,3, 7,4,3, 12}, // Brown
        		
        		{3,2,4, 3,4,4, 4}, // Yellow
        		{4,5,4, 6,5,4, 4}, // Yellow
        		{7,2,4, 7,4,4, 4}, // Yellow
        		
        		{3,2,5, 3,4,5, 12}, // Brown
        		{4,5,5, 6,5,5, 12}, // Brown
        		{7,2,5, 7,4,5, 12}, // Brown
        		
        		{3,2,6, 3,4,6, 4}, // Yellow
        		{7,2,6, 7,4,6, 4}, // Yellow
        		
        		{2,2,7, 2,4,7, 12}, // Brown
        		{3,5,7, 3,5,7, 12}, // Brown
        		{7,5,7, 7,5,7, 12}, // Brown
        		{8,2,7, 8,4,7, 12}, // Brown
        		
        		{2,2,8, 2,4,8, 4}, // Yellow
        		{3,5,8, 3,5,8, 4}, // Yellow
        		{7,5,8, 7,5,8, 4}, // Yellow
        		{8,2,8, 8,4,8, 4}, // Yellow
        		
        		{3,2,9, 3,2,9, 12}, // Brown
        		{7,2,9, 7,2,9, 12}, // Brown
        		{3,5,9, 7,5,9, 12}, // Brown
        		
        		{3,2,10, 4,4,10, 4}, // Yellow
        		{5,4,10, 5,4,10, 4}, // Yellow
        		{6,2,10, 7,4,10, 4}, // Yellow
        		
        		{3,0,11, 3,2,11, 12}, // Brown
        		{7,0,11, 7,2,11, 12}, // Brown
        		{4,0,11, 6,0,11, 12}, // Brown
        		
        		{2,0,12, 2,1,12, 4}, // Yellow
        		{8,0,12, 8,1,12, 4}, // Yellow
        		{3,0,12, 7,0,12, 4}, // Yellow
        		
        		{2,0,13, 2,1,13, 12}, // Brown
        		{8,0,13, 8,1,13, 12}, // Brown
        		{3,0,13, 7,0,13, 12}, // Brown
        		
        		{2,0,14, 2,1,14, 4}, // Yellow
        		{8,0,14, 8,1,14, 4}, // Yellow
        		{3,0,14, 7,0,14, 4}, // Yellow
        		
        		{3,0,15, 3,1,15, 12}, // Brown
        		{7,0,15, 7,1,15, 12}, // Brown
        		{4,0,15, 6,0,15, 12}, // Brown
        		
        		{4,0,16, 4,1,16, 4}, // Yellow
        		{5,0,16, 5,1,16, 4}, // Yellow
        		{6,0,16, 6,1,16, 4}, // Yellow
        		
        		{5,1,17, 5,1,17, 12}, // Brown
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	
            	// Antennae
            	{4,5,2, 2}, {6,5,2, 2}, 
            	
            	// Interior
            	{5,4,3, 0}, {5,4,9, 2}, 
            	
            	// Garden
            	{2,3,13, -1}, {8,3,13, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{2,0,9, 2,4,9}, {8,0,9, 8,4,9}, 
            	{2,0,6, 2,4,6}, {8,0,6, 8,4,6}, 	
            	{3,0,3, 3,1,3}, {7,0,3, 7,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,5,6, 6,5,8}, 
            	{3,5,5, 3,5,5}, {7,5,5, 7,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{5,1,2, 5,1,2}, 
    			{3,1,10, 7,1,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Wood with bark on all sides
        	blockObject = ModObjects.chooseModBarkBlock(biomeLogVertBlock, biomeLogVertMeta); Block biomeWoodBlock = (Block)blockObject[0]; int biomeWoodMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{3,5,4}, {7,5,4}, 
            	{4,1,2}, {6,1,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodBlock, biomeWoodMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{5,0,0, 3}, {5,1,1, 3}, 
        		// Desk
        		{4,2,8, 2+4}, {4,2,9, 3+4}, 
        		// Wings
        		{2,5,6, 0}, {2,5,7, 2}, {8,5,7, 2}, {8,5,6, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			{2,4,11, 4,4,12}, {6,4,11, 8,4,12}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
    			{1,5,8, 2,5,11}, {8,5,8, 9,5,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,1,4, 7,1,9}, 
            	{4,1,3, 6,1,3}, 
            	// Table
            	{4,2,6, 4,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{7,3,7, 7,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	{4,2,7, 2, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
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
//            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		{4,3,6, flowerPotContents[random.nextInt(flowerPotContents.length)]},  
        		// To be used as the base of the fake decorative trees
        		{7,3,9, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Front entrance
            	{5,2,2, 2, 1, 1}, 
            	// To yard
            	{5,2,10, 0, 1, 0}, 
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
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,3,9, 2}, 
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
            
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{5,2,16, 5,4,16}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvws : new int[][]{ // Put 0 as the index 7 value if unsheared, 4 if sheared
        		// On the yard tree
        		{4,4,17, 6,5,17, yardTreeID, 0}, {5,6,17, 5,6,17, yardTreeID, 0}, 
        		{4,4,16, 4,6,16, yardTreeID, 0}, {5,6,16, 5,6,16, yardTreeID, 0}, {6,4,16, 6,6,16, yardTreeID, 0}, 
        		{4,4,15, 6,5,15, yardTreeID, 0}, {5,6,15, 5,6,15, yardTreeID, 0}, 
        		
        		// Interior decor
        		{7,4,9, 7,4,9, 1, 4}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvws[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvws[6]%4 + uvwuvws[7];
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvws[0], uvwuvws[1], uvwuvws[2], uvwuvws[3], uvwuvws[4], uvwuvws[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{5,3,15, 2}, 
                	}) 
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{4,1,15, 6,1,15}, 
            	{3,1,12, 7,1,14}, 
            	{4,1,11, 6,1,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{4,2,14}, {5,2,14}, {6,2,14}, 
            	{4,2,13}, {5,2,13}, {6,2,13}, 
            	{4,2,12}, {5,2,12}, {6,2,12}, 
            	{4,2,11}, {5,2,11}, {6,2,11}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// -1 is nothing
            	// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==-1) {continue;}
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{3,2,13, 1}, 
        		{7,2,13, 3}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{3,2,8}, 
            		{3,2,7}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Savanna Rice Field --- //
	// designed by THASSELHOFF
	
	public static class SavannaRiceField extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   FFFFFFFFFFFFFFF",
    			"   FFFFFFFFFFFFFFF",
    			"   FFFFFFFFFFFFFFF",
    			"   FFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+3; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 14;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 11;
    	
		public SavannaRiceField() {}

		public SavannaRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
        	
        	// Air
        	for(int[] uvwuvw : new int[][]{
        		{5,2,12, 15,3,12}, 
        		{7,2,11, 13,3,11}, 
        		{6,2,8, 14,3,10}, 
        		{6,2,7, 9,3,7}, {11,2,7, 14,3,7}, 
        		{6,2,4, 14,3,6}, 
        		{7,2,3, 13,3,3}, 
        		{5,2,2, 15,3,2}, 
            	})
            {
            	this.fillWithAir(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5]);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{1,2,3, 3}, {2,2,3, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Left
    			{1,2,10, 2,2,10}, 
    			{1,2,4, 2,2,4}, 
    			// Back
    			{4,2,14, 9,2,14}, {11,2,14, 16,2,14}, 
    			// Front
    			{4,2,0, 9,2,0}, {11,2,0, 16,2,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left
            	{3,2,11, 3,2,13}, 
            	{0,2,5, 0,2,9}, 
            	{3,2,1, 3,2,3}, 
            	// Right
            	{17,2,8, 17,2,13}, 
            	{17,2,1, 17,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left
            	{3,2,14, 3,3,14}, 
            	{0,2,10, 0,3,10}, {3,2,10, 3,3,10}, 
            	{0,2,4, 0,3,4}, {3,2,4, 3,3,4}, 
            	{3,2,0, 3,3,0}, 
            	// Right
            	{17,2,14, 17,3,14}, 
            	{17,2,7, 17,3,7}, 
            	{17,2,0, 17,3,0}, 
            	// Back
            	{10,2,14, 10,3,14}, 
            	// Front
            	{10,2,0, 10,3,0}, 
            	
            	// In farm
            	{6,2,11, 6,2,11}, {14,2,11, 14,2,11}, 
            	{10,2,7, 10,2,7}, 
            	{6,2,3, 6,2,3}, {14,2,3, 14,2,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Biome top
            for(int[] uvwuvw : new int[][]{
            	{4,2,13, 16,2,13}, 
            	{4,2,10, 4,2,12}, 
            	{1,2,8, 4,2,9}, 
            	{1,2,7, 2,2,7}, {16,2,2, 16,2,12}, 
            	{1,2,5, 4,2,6}, 
            	{4,2,2, 4,2,4}, 
            	{4,2,1, 16,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
            }
            
            
            // Coarse Dirt - not biome adjusted
            for(int[] uvwuvw : new int[][]{
            	{5,1,12, 15,1,12}, 
            	{5,1,8, 5,1,11}, {6,1,11, 6,1,11}, {14,1,11, 14,1,11}, 
            	{15,1,3, 15,1,11}, {10,1,7, 14,1,7}, 
            	{5,1,3, 5,1,6}, {6,1,3, 6,1,3}, {14,1,3, 14,1,3}, 
            	{5,1,2, 15,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.dirt, 1, Blocks.dirt, 1, false);	
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{4,3,14, 9,3,14}, {11,3,14, 16,3,14}, 
        		{3,3,11, 3,3,13}, {17,3,8, 17,3,13}, 
        		{0,3,5, 0,3,9}, {1,3,10, 2,3,10}, 
        		{3,3,1, 3,3,3}, {17,3,1, 17,3,6}, 
        		{4,3,0, 9,3,0}, {11,3,0, 16,3,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{1,3,4}, {2,3,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,4,14, -1}, {10,4,14, -1}, {17,4,14, -1}, 
            	{0,4,10, -1}, {3,4,10, -1}, 
            	{17,4,7, -1}, 
            	{0,4,4, -1}, {3,4,4, -1}, 
            	{3,4,0, -1}, {10,4,0, -1}, {17,4,0, -1}, 
            	
            	{6,3,11, -1}, {14,3,11, -1}, 
            	{10,3,7, -1}, 
            	{6,3,3, -1}, {14,3,3, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Water from the spout
            for(int[] uvwuvw : new int[][]{
            	{3,3,7, 3,3,7}, 
            	{3,2,7, 4,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.flowing_water, 0, Blocks.flowing_water, 0, false);	
            }
            
            
            // Water
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	{9,1,9, 14,1,9}, 
            	{5,1,7, 7,1,7}, {8,1,5, 8,1,9}, 
            	{9,1,5, 14,1,5}, 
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
	            List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.09+randomFromXYZ.nextFloat()*0.02, randomFromXYZ);
	    		for (int[] uvw : lilypadPositions) {
	    			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
	    		}
            }
        	
        	
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	          {7,1,11}, {8,1,11}, {9,1,11}, {10,1,11}, {11,1,11}, {12,1,11}, {13,1,11}, 
            	{6,1,10}, {7,1,10}, {8,1,10}, {9,1,10}, {10,1,10}, {11,1,10}, {12,1,10}, {13,1,10}, {14,1,10}, 
            	{6,1,9}, {7,1,9},  
            	{6,1,8}, {7,1,8},          {9,1,8}, {10,1,8}, {11,1,8}, {12,1,8}, {13,1,8}, {14,1,8}, 
            	                           {9,1,7},  
            	{6,1,6}, {7,1,6},          {9,1,6}, {10,1,6}, {11,1,6}, {12,1,6}, {13,1,6}, {14,1,6}, 
            	{6,1,5}, {7,1,5},  
            	{6,1,4}, {7,1,4}, {8,1,4}, {9,1,4}, {10,1,4}, {11,1,4}, {12,1,4}, {13,1,4}, {14,1,4}, 
            	         {7,1,3}, {8,1,3}, {9,1,3}, {10,1,3}, {11,1,3}, {12,1,3}, {13,1,3},  
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,3,7, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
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
	
	
	// --- Savanna Grape Vineyard --- //
	// designed by THASSELHOFF

	public static class SavannaGrapeVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"    FFFFF    ",
    			"    FFFFF    ",
    			"    FFFFF    ",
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
    			"   F     F   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 4;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaGrapeVineyard() {}

		public SavannaGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		{3,1,0, 3}, {9,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,1,11, 3,1,11}, {5,1,14, 7,1,14}, {9,1,11, 11,1,11}, 
    			{1,1,1, 5,1,1}, {7,1,1, 11,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,1,12, 4,1,13}, {8,1,12, 8,1,13}, 
            	{0,1,7, 0,1,10}, {12,1,7, 12,1,10}, 
            	{0,1,2, 0,1,5}, {12,1,2, 12,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,1,14, 4,2,14}, {8,1,14, 8,2,14}, 
            	{0,1,11, 0,2,11}, {4,1,11, 4,2,11}, {8,1,11, 8,2,11}, {12,1,11, 12,2,11}, 
            	{0,1,6, 0,2,6}, {12,1,6, 12,2,6}, 
            	{0,1,1, 0,2,1}, {6,1,1, 6,2,1}, {12,1,1, 12,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,3,14, -1}, {8,3,14, -1}, 
            	{0,3,11, -1}, {4,3,11, -1}, {8,3,11, -1}, {12,3,11, -1}, 
            	{0,3,6, -1}, {12,3,6, -1}, 
            	{0,3,1, -1}, {6,3,1, -1}, {12,3,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,2,14, 7,2,14}, 
            	{4,2,12, 4,2,13}, {8,2,12, 8,2,13}, 
            	{1,2,11, 3,2,11}, {9,2,11, 11,2,11}, 
            	{0,2,7, 0,2,10}, {12,2,7, 12,2,10}, 
            	{0,2,2, 0,2,5}, {12,2,2, 12,2,5}, 
            	{1,2,1, 2,2,1}, {4,2,1, 5,2,1}, {7,2,1, 8,2,1}, {10,2,1, 11,2,1}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{3,2,1}, {9,2,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Path
            for (int[] uvw : new int[][]{
                                                    {5,1,13}, {6,1,13}, {7,1,13}, 
                                                    {5,1,12},          {7,1,12}, 
                                                    {5,1,11},          {7,1,11}, 
        		{1,1,10}, {2,1,10}, {3,1,10}, {4,1,10}, {5,1,10},          {7,1,10}, {8,1,10}, {9,1,10}, {10,1,10}, {11,1,10}, 
        		{1,1,9},                                                                                   {11,1,9}, 
        		{1,1,8},                                                                                   {11,1,8}, 
        		{1,1,7}, {2,1,7},          {4,1,7},          {6,1,7},          {8,1,7},          {10,1,7}, {11,1,7}, 
        		{1,1,6},                                                                                   {11,1,6}, 
        		{1,1,5}, {2,1,5},          {4,1,5},          {6,1,5},          {8,1,5},          {10,1,5}, {11,1,5}, 
        		{1,1,4},                                                                                   {11,1,4}, 
        		{1,1,3},                                                                                   {11,1,3}, 
        		{1,1,2}, {2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, {7,1,2}, {8,1,2}, {9,1,2}, {10,1,2}, {11,1,2}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
        	
            
        	// Top block
            for (int[] uvw : new int[][]{
            	{6,1,12}, 
    			{2,1,9}, {4,1,9}, {8,1,9}, {10,1,9}, 
    			{2,1,8}, {6,1,8}, {10,1,8}, 
    			{2,1,6}, {6,1,6}, {10,1,6}, 
    			{2,1,4}, {6,1,4}, {10,1,4}, 
    			{2,1,3}, {6,1,3}, {10,1,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{6,2,12, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{2,2,8, 2,3,8}, {6,2,8, 6,3,8}, {10,2,8, 10,3,8}, 
        		{2,2,6, 2,3,6}, {6,2,6, 6,3,6}, {10,2,6, 10,3,6}, 
        		{2,2,4, 2,3,4}, {6,2,4, 6,3,4}, {10,2,4, 10,3,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
        		{2,4,8}, {6,4,8}, {10,4,8}, 
        		{2,4,6}, {6,4,6}, {10,4,6}, 
        		{2,4,4}, {6,4,4}, {10,4,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
        		{4,2,8, 4,3,8}, {8,2,8, 8,3,8}, 
        		{4,2,6, 4,3,6}, {8,2,6, 8,3,6}, 
        		{4,2,4, 4,3,4}, {8,2,4, 8,3,4}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
        		{3,4,8, 5,4,8}, {7,4,8, 9,4,8}, 
        		{3,4,6, 5,4,6}, {7,4,6, 9,4,6}, 
        		{3,4,4, 5,4,4}, {7,4,4, 9,4,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
        			{3,3,8}, {5,3,8}, {7,3,8}, {9,3,8}, 
            		{3,3,6}, {5,3,6}, {7,3,6}, {9,3,6}, 
            		{3,3,4}, {5,3,4}, {7,3,4}, {9,3,4}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{3,2,7}, {5,2,7}, {7,2,7}, {9,2,7}, 
            	{3,2,5}, {5,2,5}, {7,2,5}, {9,2,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Water that should not have lilypads
            for(int[] uvw : new int[][]{
            	{6,1,11}, 
            	{6,1,10}, 
            	{3,1,7}, {5,1,7}, {7,1,7}, {9,1,7}, 
            	{3,1,5}, {5,1,5}, {7,1,5}, {9,1,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			{6,2,11}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Water
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvw : new int[][]{
            	{3,1,9},          {5,1,9}, {6,1,9}, {7,1,9},          {9,1,9}, 
            	{3,1,8},          {5,1,8},          {7,1,8},          {9,1,8}, 
            	{3,1,6},          {5,1,6},          {7,1,6},          {9,1,6}, 
            	{3,1,4},          {5,1,4},          {7,1,4},          {9,1,4}, 
            	{3,1,3}, {4,1,3}, {5,1,3},          {7,1,3}, {8,1,3}, {9,1,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB);	
            	waterCoords = FunctionsVN.addSingleCoordinate(Blocks.water, Blocks.water, null, waterCoords, uvw);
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
        	
            
            
            // Filler, for underneath the water
            for(int[] uvw : new int[][]{
            	{6,0,11}, 
            	{6,0,10}, 
            	
            	{3,0,9},          {5,0,9}, {6,0,9}, {7,0,9},          {9,0,9}, 
            	{3,0,8},          {5,0,8},          {7,0,8},          {9,0,8}, 
            	{3,0,7},          {5,0,7},          {7,0,7},          {9,0,7},
            	{3,0,6},          {5,0,6},          {7,0,6},          {9,0,6}, 
            	{3,0,5},          {5,0,5},          {7,0,5},          {9,0,5}, 
            	{3,0,4},          {5,0,4},          {7,0,4},          {9,0,4}, 
            	{3,0,3}, {4,0,3}, {5,0,3},          {7,0,3}, {8,0,3}, {9,0,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1], uvw[2], structureBB);	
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
	
	
	// --- Savanna Hop Vineyard --- //
	// designed by THASSELHOFF

	public static class SavannaHopVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"    FFFFFFFFFFFFF",
    			"    FFFFFFFFFFFFF",
    			"    FFFFFFFFFFFFF",
    			"    FFFFFFFFFFFFF",
    			"    FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			" FFF             ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 12;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaHopVineyard() {}

		public SavannaHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		{1,1,0, 3}, {2,1,0, 3}, {3,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
            
            // Top
            for(int[] uvwuvw : new int[][]{
            	{5,1,5, 5,1,10}, 
            	{6,1,10, 15,1,10}, 
            	{7,1,9, 7,1,9}, {9,1,9, 9,1,9}, {11,1,9, 11,1,9}, {13,1,9, 13,1,9}, {15,1,9, 15,1,9}, 
            	{7,1,7, 7,1,7}, {9,1,7, 9,1,7}, {11,1,7, 11,1,7}, {13,1,7, 13,1,7}, {15,1,7, 15,1,7}, 
            	{6,1,6, 14,1,6}, 
            	{1,1,5, 4,1,5}, {7,1,5, 7,1,5}, {9,1,5, 9,1,5}, {11,1,5, 11,1,5}, {13,1,5, 13,1,5}, {15,1,5, 15,1,5}, 
            	{1,1,4, 3,1,4}, 
            	{1,1,3, 5,1,3}, {7,1,3, 7,1,3}, {9,1,3, 9,1,3}, {11,1,3, 11,1,3}, {13,1,3, 13,1,3}, {15,1,3, 15,1,3}, 
            	{1,1,2, 15,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,1,11, 4,2,11}, {10,1,11, 10,2,11}, {16,1,11, 16,2,11}, 
            	{0,1,6, 0,2,6}, {4,1,6, 4,2,6}, {10,1,6, 10,2,6}, {16,1,6, 16,2,6}, 
            	{0,1,1, 0,2,1}, {4,1,1, 4,2,1}, {10,1,1, 10,2,1}, {16,1,1, 16,2,1}, 
            	// Torch post
            	{7,2,6, 7,2,6}, {9,2,6, 9,2,6}, {11,2,6, 11,2,6}, {13,2,6, 13,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,1,6, 3,1,6}, {5,1,11, 9,1,11}, {11,1,11, 15,1,11}, 
    			{1,1,1, 3,1,1}, {5,1,1, 9,1,1}, {11,1,1, 15,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,1,7, 4,1,10}, {16,1,7, 16,1,10}, 
            	{0,1,2, 0,1,5}, {16,1,2, 16,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,3,11, -1}, {10,3,11, -1}, {16,3,11, -1}, 
            	{0,3,6, -1}, {4,3,6, -1}, {10,3,6, -1}, {16,3,6, -1}, 
            	{0,3,1, -1}, {4,3,1, -1}, {10,3,1, -1}, {16,3,1, -1}, 
            	// Torch post
            	{7,3,6, -1}, {9,3,6, -1}, {11,3,6, -1}, {13,3,6, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1]; 
            for(int[] uvwuvw : new int[][]{
            	{1,2,6, 3,2,6}, {5,2,11, 9,2,11}, {11,2,11, 15,2,11}, 
    			{1,2,1, 1,2,1}, {3,2,1, 3,2,1}, {5,2,1, 9,2,1}, {11,2,1, 15,2,1}, 
    			{4,2,7, 4,2,10}, {16,2,7, 16,2,10}, 
            	{0,2,2, 0,2,5}, {16,2,2, 16,2,5}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{2,2,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,2,8, 15,2,8}, 
            	{15,2,5, 15,2,7}, 
            	{6,2,4, 15,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{6,1,8, 15,1,8}, 
            	{15,1,5, 15,1,7}, 
            	{4,1,4, 15,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			{4,2,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
        	
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{6,0,8, 15,0,8}, 
            	{15,0,5, 15,0,7}, 
            	{4,0,4, 15,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{6,2,10, 6,4,10}, {8,2,10, 8,4,10}, {10,2,10, 10,4,10}, {12,2,10, 12,4,10}, {14,2,10, 14,4,10}, 
        		{6,2,6, 6,4,6}, {8,2,6, 8,4,6}, {10,2,6, 10,4,6}, {12,2,6, 12,4,6}, {14,2,6, 14,4,6}, 
        		{6,2,2, 6,4,2}, {8,2,2, 8,4,2}, {10,2,2, 10,4,2}, {12,2,2, 12,4,2}, {14,2,2, 14,4,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
        		{6,5,10}, {8,5,10}, {10,5,10}, {12,5,10}, {14,5,10}, 
        		{6,5,6}, {8,5,6}, {10,5,6}, {12,5,6}, {14,5,6}, 
        		{6,5,2}, {8,5,2}, {10,5,2}, {12,5,2}, {14,5,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
        		{6,5,7, 6,5,9}, {8,5,7, 8,5,9}, {10,5,7, 10,5,9}, {12,5,7, 12,5,9}, {14,5,7, 14,5,9}, 
        		{6,5,3, 6,5,5}, {8,5,3, 8,5,5}, {10,5,3, 10,5,5}, {12,5,3, 12,5,5}, {14,5,3, 14,5,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
        		{6,4,7}, {6,4,9}, {8,4,7}, {8,4,9}, {10,4,7}, {10,4,9}, {12,4,7}, {12,4,9}, {14,4,7}, {14,4,9}, 
        		{6,4,3}, {6,4,5}, {8,4,3}, {8,4,5}, {10,4,3}, {10,4,5}, {12,4,3}, {12,4,5}, {14,4,3}, {14,4,5},
        		
        		{6,3,7}, {6,3,9}, {8,3,7}, {8,3,9}, {10,3,7}, {10,3,9}, {12,3,7}, {12,3,9}, {14,3,7}, {14,3,9}, 
        		{6,3,3}, {6,3,5}, {8,3,3}, {8,3,5}, {10,3,3}, {10,3,5}, {12,3,3}, {12,3,5}, {14,3,3}, {14,3,5}, 
        		
        		{6,2,7}, {6,2,9}, {8,2,7}, {8,2,9}, {10,2,7}, {10,2,9}, {12,2,7}, {12,2,9}, {14,2,7}, {14,2,9}, 
        		{6,2,3}, {6,2,5}, {8,2,3}, {8,2,5}, {10,2,3}, {10,2,5}, {12,2,3}, {12,2,5}, {14,2,3}, {14,2,5}, 
        		})
            {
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
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
        		{6,1,7}, {6,1,9}, {8,1,7}, {8,1,9}, {10,1,7}, {10,1,9}, {12,1,7}, {12,1,9}, {14,1,7}, {14,1,9}, 
        		{6,1,3}, {6,1,5}, {8,1,3}, {8,1,5}, {10,1,3}, {10,1,5}, {12,1,3}, {12,1,5}, {14,1,3}, {14,1,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,4, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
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
	
	
	// --- Snowy Tavern --- //
	// designed by AstroTibs
	
	public static class SnowyTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
    			"FFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyTavern() {}
		
		public SnowyTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static SnowyTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject();
        	Object[] dioriteSlabUpperObject = ModObjects.chooseModDioriteSlabBlock(true);
        	if (dioriteBlockObject==null || dioriteSlabUpperObject==null)
        	{
            	dioriteBlockObject = new Object[]{Blocks.cobblestone, 0};
            	dioriteSlabUpperObject = new Object[]{Blocks.stone_slab, 3+8};
        	}
        	Block dioriteBlock=(Block)dioriteBlockObject[0]; int dioriteMeta=(Integer)dioriteBlockObject[1];
        	Block dioriteSlabUpperBlock=(Block)dioriteSlabUpperObject[0]; int dioriteSlabUpperMeta=(Integer)dioriteSlabUpperObject[1];
        	
        	// Diorite block
        	for(int[] uvwuvw : new int[][]{
            	// Floor
        		{4,1,1, 4,1,1}, 
        		{2,1,2, 6,1,7}, 
        		// Chimney
        		{3,0,9, 5,1,9}, 
        		{3,0,8, 3,1,8}, {5,0,8, 5,1,8}, 
        		{3,0,7, 5,1,7}, 
        		
        		{4,7,9, 4,9,9}, 
        		{3,0,9, 5,6,9}, 
        		{3,2,8, 3,9,8}, {5,2,8, 5,9,8}, 
        		{4,5,7, 4,9,7}, 
        		{3,2,7, 3,6,7}, {4,5,7, 4,9,7}, {5,2,7, 5,6,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	// Diorite slabs upper
        	for(int[] uvw : new int[][]{
            	// Chimney
        		{4,4,7},
            	})
            {
        		this.placeBlockAtCurrentPosition(world, dioriteSlabUpperBlock, dioriteSlabUpperMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		this.coordsCobblestoneSlabTop = FunctionsVN.addSingleCoordinate(dioriteSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvw, dioriteSlabUpperMeta);
            }
        	
        	
        	// Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{3,4,1, 3,5,1}, {4,6,1, 4,6,1}, {5,4,1, 5,5,1}, 
            	{1,1,1, 1,2,1}, {3,1,1, 3,2,1}, {5,1,1, 5,2,1}, {7,1,1, 7,2,1}, 
            	// Left wall
            	{1,1,2, 1,3,7}, 
            	// Right wall
            	{7,1,2, 7,3,7}, 
            	// Back wall
            	{1,1,8, 1,2,8}, {2,3,8, 2,3,8}, {6,3,8, 6,3,8}, {7,1,8, 7,2,8}, 
            	// Table
            	{3,2,6, 3,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	// Front wall
            	{1,3,1}, 
            	{2,1,1}, {2,2,1}, {2,4,1}, {2,5,1}, 
            	{3,3,1}, {3,6,1}, 
            	{4,4,1}, {4,5,1}, {4,7,1}, 
            	{5,3,1}, {5,6,1}, 
            	{6,1,1}, {6,2,1}, {6,4,1}, {6,5,1}, 
            	{7,3,1}, 
            	// Back wall
            	{1,3,8}, 
            	{2,1,8}, {2,2,8}, {2,4,8}, {2,5,8}, 
            	{6,1,8}, {6,2,8}, {6,4,8}, {6,5,8}, 
            	{7,3,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,0, 0,3,9}, 
            	{1,4,0, 1,4,9}, {1,5,0, 1,5,2}, {1,5,4, 1,5,5}, {1,5,7, 1,5,9}, 
            	{2,6,0, 2,6,9}, 
            	{3,7,0, 3,7,7}, {3,7,9, 3,7,9}, 
            	{4,8,0, 4,8,0}, 
            	{5,7,0, 5,7,7}, {5,7,9, 5,7,9}, 
            	{6,6,0, 6,6,9}, 
            	{7,4,0, 7,4,9}, {7,5,0, 7,5,2}, {7,5,4, 7,5,5}, {7,5,7, 7,5,9}, 
            	{8,3,0, 8,3,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	// Roof
            	{0,2,1}, {0,2,2}, {0,2,4}, {0,2,5}, {0,2,7}, {0,2,8}, 
            	{2,5,0}, 
            	{6,5,0}, 
            	{8,2,1}, {8,2,2}, {8,2,4}, {8,2,5}, {8,2,7}, {8,2,8}, 
            	// Ceiling
            	{2,5,2}, {2,5,3}, {2,5,5}, {2,5,6}, {2,5,7}, 
            	{6,5,2}, {6,5,3}, {6,5,5}, {6,5,6}, {6,5,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,4,0}, {0,4,3}, {0,4,6}, {0,4,9}, 
            	{1,5,3}, {1,5,6}, 
            	{2,7,0}, {2,7,1}, {2,7,4}, {2,7,5}, {2,7,7}, {2,7,8}, 
            	{3,8,0}, 
            	{4,8,1}, {4,8,2}, {4,8,3}, {4,8,4}, {4,8,5}, {4,8,6}, 
            	{5,8,0}, 
            	{6,7,0}, {6,7,1}, {6,7,4}, {6,7,5}, {6,7,7}, {6,7,8}, 
            	{7,5,3}, {7,5,6}, 
            	{8,4,0}, {8,4,3}, {8,4,6}, {8,4,9}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{4,1,0, 3}, 
        		// Counter
        		{3,2,4, 2+4}, {3,2,5, 3+4}, 
        		// Seats
        		{6,2,3, 2}, {6,2,5, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Front
            	{4,5,0}, 
            	// Interior
            	{2,5,4}, {6,5,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Counter
            	{2,2,4, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
    		
            
            // Table
            for (int[] uvwo : new int[][]{
    			// orientation (of replacement stairs) since non-vanilla pressure plates + fences aren't allowed without BugTorch:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = facing forward, away from you
    			// 3 = facing back towards you
            	{6,2,4, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
        		}
            }
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			{2,4,7, 2, 2, 0}, 
    			{2,3,7, 2, 2, 0}, 
    			{2,2,7, 2, 2, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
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
        		// On counter
        		{3,3,6, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
            
            // Lantern
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Front
            	{4,4,0}, 
            	// Interior
            	{2,4,4}, {6,4,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvw : new int[][]{
            	{4,6,8}, 
            	{4,2,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.iron_bars, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Netherrack
            for(int[] uvw : new int[][]{
            	{4,1,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.netherrack, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Fire
            for(int[] uvw : new int[][]{
            	{4,2,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.fire, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{2,3,1}, {6,3,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{4,2,1, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Block or nothing
            if (this.materialType == FunctionsVN.MaterialType.SNOW)
            {
            	for(int[] uvwm : new int[][]{
            		// Ground
            		{1,1,0}, {8,1,1}, {8,1,8}, {8,1,9}, 
            		// Roof
            		{0,4,1}, {8,4,2}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, Blocks.snow, 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
                }
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Ground
	            	{0,1,9, 0}, {1,2,9, 0}, {2,1,9, 1},                         {6,1,9, 2}, {7,1,9, 1}, {8,2,9, 0}, 
	            	{0,1,8, 1}, 
	            	{0,1,7, 3},                                                                         {8,1,7, 0}, 
	            	{0,1,6, 0},                                                                         {8,1,6, 1}, 
	            	{0,1,5, 1},                                                                         {8,1,5, 3}, 
	            	{0,1,4, 0},                                                                         {8,1,4, 0}, 
	            	{0,1,3, 1},                                                                         {8,1,3, 2}, 
	            	{0,1,2, 4},                                                                         {8,1,2, 3}, 
	            	{0,1,1, 3}, 
	            	{0,1,0, 1}, {1,2,0, 1}, {2,1,0, 3}, {3,1,0, 0}, {5,1,0, 0}, {6,5,0, 0}, {7,1,0, 2}, {8,1,0, 3}, 
	            	// Roof
	            	{0,4,2, 1}, {0,4,4, 0}, 
	            	{1,6,1, 0}, {1,6,2, 0}, {1,6,4, 1}, {1,6,7, 0}, 
	            	{2,7,3, 0}, 
	            	{7,6,0, 0}, {7,6,1, 1}, {7,6,2, 0}, {7,6,4, 0}, 
	            	{8,4,1, 3}, {8,5,2, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{2,2,5}, {2,2,6}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Snowy Apiary --- //
	// designed by AstroTibs
	
	public static class SnowyApiary extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"F    F       ",
    			"FFFFFFFFFFFF ",
    			"FFFFFFFFFFFF ",
    			"FFFFFFFFFFFF ",
    			"FFFFFFFFFFFF ",
    			"FFFFFFFFFFFF ",
    			"FFFFFFFFFFFF ",
    			"FFFFFFFFFFFF ",
    			"F    F    F  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 9;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyApiary() {}

		public SnowyApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Front wall
            	{7,0,1, 7,4,1}, 
            	{8,0,1, 8,0,1}, 
            	{9,0,1, 9,7,1}, 
            	{10,0,1, 10,0,1}, 
            	{11,0,1, 11,4,1}, 
            	// Back wall
            	{7,0,7, 7,4,7}, 
            	{8,0,7, 8,1,7}, 
            	{9,0,7, 9,7,7}, 
            	{10,0,7, 10,1,7}, 
            	{11,0,7, 11,4,7}, 
            	// Left wall
            	{6,0,2, 6,0,6}, 
            	{7,0,2, 7,1,2}, {7,0,3, 7,4,3}, {7,0,4, 7,1,4}, {7,0,5, 7,4,5}, {7,0,6, 7,0,6}, 
            	// Right wall
            	{11,0,2, 11,1,2}, {11,0,3, 11,4,3}, {11,0,4, 11,1,4}, {11,0,5, 11,4,5}, {11,0,6, 11,1,6}, 
            	// Floor
            	{8,0,2, 10,0,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{8,1,1, 8,1,1}, {8,5,1, 8,6,1}, {10,5,1, 10,6,1}, 
            	// Back wall
            	{8,5,7, 8,6,7}, {10,5,7, 10,6,7}, 
            	// Left wall
            	{7,4,6, 7,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{8,4,7, 8,4,7}, {10,4,7, 10,4,7}, 
            	{8,4,1, 8,4,1}, {10,4,1, 10,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry stairs
        		{10,0,0, 3}, 
        		// Above doors
        		{10,3,1, 2+4}, {7,3,6, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Exterior
            	{0,0,8}, {5,0,8}, 
            	{0,0,0}, {5,0,0}, 
            	// Interior
            	{9,7,3}, {9,6,3}, 
            	{9,7,5}, {9,6,5}, 
            	// Under bookshelves
            	{7,2,2}, {7,2,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{0,1,8}, {5,1,8}, 
            	{0,1,0}, {5,1,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{9,5,3}, {9,5,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{8,2,7}, {8,3,7}, {10,2,7}, {10,3,7}, 
            	{8,2,1}, {8,3,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{6,1,0, 6,4,5}, {6,3,6, 6,4,6}, {6,1,7, 6,4,8}, 
            	{7,5,0, 7,6,8}, 
            	{8,7,0, 8,7,8}, 
            	{10,7,0, 10,7,8}, 
            	{11,5,0, 11,6,8}, 
            	{12,1,0, 12,4,8}, 
            	// Table
            	{8,1,2, 8,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Wooden slabs (Top)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{8,6,0, 8,6,0}, {8,6,8, 8,6,8}, 
    			{9,7,0, 9,7,0}, {9,7,8, 9,7,8}, 
    			{10,6,0, 10,6,0}, {10,6,8, 10,6,8}, 
    			
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
    		}
    		
    		
    		// Wooden slabs (Bottom)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{6,5,0, 6,5,2}, {6,5,6, 6,5,8}, 
    			{9,8,0, 9,8,8}, 
    			{12,5,0, 12,5,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
    		}
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Left wall
        		{0,0,1, 4}, // Yellow
        		{1,0,1, 12}, // Brown
        		{2,0,1, 4}, // Yellow
        		{3,0,1, 12}, // Brown
        		{4,0,1, 4}, // Yellow
        		{5,0,1, 12}, // Brown
        		{6,0,1, 4}, // Yellow
        		
        		{0,0,2, 12}, // Brown
        		{0,0,3, 4}, // Yellow
        		{0,0,4, 12}, // Brown
        		{0,0,5, 4}, // Yellow
        		{0,0,6, 12}, // Brown
        		
        		{0,0,7, 4}, // Yellow
        		{1,0,7, 12}, // Brown
        		{2,0,7, 4}, // Yellow
        		{3,0,7, 12}, // Brown
        		{4,0,7, 4}, // Yellow
        		{5,0,7, 12}, // Brown
        		{6,0,71, 4}, // Yellow
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, uvwuvwc[3], uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], structureBB);
            }
            
            
            // Greenhouse glass
        	Block greenhouseGlassBlock = Block.getBlockFromName(ModObjects.greenhouseGlass_SS);
        	int greenhouseGlassMeta = 0;
        	if (greenhouseGlassBlock == null)
        	{
        		greenhouseGlassBlock = Blocks.stained_glass;
        		greenhouseGlassMeta = 9; // Cyan
        	}
            for (int[] uvwuvw : new int[][]{
            	{0,1,7, 5,3,7}, 
            	{0,4,6, 5,4,6}, 
            	{0,5,5, 6,5,5}, 
            	{0,6,4, 6,6,4}, 
            	{0,5,3, 6,5,3}, 
            	{0,4,2, 5,4,2}, 
            	{0,1,1, 5,3,1}, 
            	
            	{0,1,2, 0,3,6}, {0,4,3, 0,4,5}, {0,5,4, 0,5,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], greenhouseGlassBlock, greenhouseGlassMeta, greenhouseGlassBlock, greenhouseGlassMeta, false);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{7,3,2, 7,4,2}, {7,3,4, 7,4,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		// To be used as the base of the fake decorative trees
        		{11,2,2, 10},
        		{11,2,4, 10}, 
        		{11,2,6, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front
            	{10,1,1, 2, 1, 1}, 
            	{7,1,6, 3, 1, 0}, 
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
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{8,2,2, 0}, 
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
            
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{2,1,4, 2,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvws : new int[][]{ // Put 0 as the index 7 value if unsheared, 4 if sheared
        		// On the yard tree
        		{2,4,4, 2,5,4, yardTreeID, 0}, 
        		
        		{2,4,5, 2,4,5, yardTreeID, 0}, 
        		{1,3,5, 3,3,5, yardTreeID, 0}, 
        		
        		{1,3,4, 1,4,4, yardTreeID, 0}, {3,3,4, 3,4,4, yardTreeID, 0}, 
        		
        		{2,4,3, 2,4,3, yardTreeID, 0}, 
        		{1,3,3, 3,3,3, yardTreeID, 0}, 
        		
        		// Interior decor
        		{11,3,2, 11,4,2, 1, 4}, // Spruce
        		{11,3,4, 11,4,4, 1, 4}, // Spruce
        		{11,3,6, 11,4,6, 1, 4}, // Spruce
        		})
            {
        		Block leafBlock = uvwuvws[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvws[6]%4 + uvwuvws[7];
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvws[0], uvwuvws[1], uvwuvws[2], uvwuvws[3], uvwuvws[4], uvwuvws[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,2,4, 1}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{1,0,2, 5,0,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{1,1,6}, {2,1,6}, {3,1,6}, {4,1,6}, {5,1,6}, 
            	{1,1,5}, {2,1,5},          {4,1,5}, {5,1,5}, 
            	{1,1,4},          {3,1,4}, {4,1,4}, {5,1,4}, 
            	{1,1,3}, {2,1,3},          {4,1,3}, {5,1,3}, 
            	{1,1,2}, {2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// -1 is nothing
            	// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==-1) {continue;}
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{3,1,3, 1}, 
        		{3,1,5, 1}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{8,1,6}, {9,1,6}, {10,1,6}, 
            		{8,1,5}, {9,1,5}, {10,1,5}, 
            		{8,1,4}, {9,1,4}, {10,1,4}, 
            		{8,1,3}, {9,1,3}, {10,1,3}, 
            		         {9,1,2}, {10,1,2}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Snowy Rice Field --- //
	// designed by Unspoken1807
	
	public static class SnowyRiceField extends StructureVillageVN.VNComponent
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
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"    FFF    ",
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
    	
		public SnowyRiceField() {}

		public SnowyRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
				// Frames
				{0,1,11, 0,4,11}, {5,1,11, 5,6,11}, {10,1,11, 10,4,11}, 
				{0,1,6, 0,4,6}, {10,1,6, 10,4,6}, 
				{0,1,1, 0,4,1}, {5,1,1, 5,1,1}, {5,5,1, 5,6,1}, {10,1,1, 10,4,1}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
			}
			
			
			// Stripped Log (Along)
			blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
			Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				// Left wall
				{0,1,2, 0,1,5}, {0,1,7, 0,1,10}, 
				// Right wall
				{10,1,2, 10,1,5}, {10,1,7, 10,1,10}, 
				// Roof
				{5,7,1, 5,7,11}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
			}
			
			
			// Stripped Log (Across)
			blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
			Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				// Front
				{4,5,1, 4,5,1}, {6,5,1, 6,5,1}, 
				{1,1,1, 4,1,1}, {6,1,1, 9,1,1}, 
				// Roof
				{1,1,1, 4,1,1}, {6,1,1, 9,1,1}, 
				//Roof
				{1,5,6, 1,5,6}, {2,6,6, 3,6,6}, {4,7,6, 4,7,6}, {6,7,6, 6,7,6}, {7,6,6, 8,6,6}, {9,5,6, 9,5,6}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
			}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{2,5,6, 2,5,6}, 
        		{5,6,3, 5,6,9}, 
        		{8,5,6, 8,5,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{2,4,6}, 
            	{5,5,3}, {5,5,5}, {5,5,7}, {5,5,9}, 
            	{8,4,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Above front door
        		{5,4,1, 5,4,1, 2+4}, 
        		// Roof lining
        		{0,5,11, 4,5,11, 2}, {6,5,11, 10,5,11, 2}, 
        		{0,5,2, 0,5,10, 0}, {10,5,2, 10,5,10, 1}, 
        		{0,5,1, 3,5,1, 3}, {7,5,1, 10,5,1, 3}, 
        		// Entrance
        		{4,1,0, 6,1,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Greenhouse glass
        	Block greenhouseGlassBlock = Block.getBlockFromName(ModObjects.greenhouseGlass_SS);
        	int greenhouseGlassMeta = 0;
        	if (greenhouseGlassBlock == null)
        	{
        		greenhouseGlassBlock = Blocks.stained_glass;
        		greenhouseGlassMeta = 9; // Cyan
        	}
            for (int[] uvwuvw : new int[][]{
            	// Front
            	{1,2,1, 4,4,1}, {6,2,1, 9,4,1}, 
            	// Left wall
            	{0,2,2, 0,4,5}, {0,2,7, 0,4,10}, 
            	// Right wall
            	{10,2,2, 10,4,5}, {10,2,7, 10,4,10}, 
            	// Back
            	{1,2,11, 4,4,11}, {6,2,11, 9,4,11}, 
            	// Roof
            	{1,5,7, 1,5,10}, {2,6,7, 3,6,10}, {4,7,7, 4,7,10}, {6,7,7, 6,7,10}, {7,6,7, 8,6,10}, {9,5,7, 9,5,10}, 
            	{4,6,10, 4,6,10}, {6,6,10, 6,6,10}, 
            	{1,5,2, 1,5,5}, {2,6,2, 3,6,5}, {4,7,2, 4,7,5}, {6,7,2, 6,7,5}, {7,6,2, 8,6,5}, {9,5,2, 9,5,5}, 
            	{4,6,2, 4,6,2}, {6,6,2, 6,6,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], greenhouseGlassBlock, greenhouseGlassMeta, greenhouseGlassBlock, greenhouseGlassMeta, false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{5,2,1, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{5,2,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Path
            for (int[] uvw : new int[][]{
            	{1,1,10}, {2,1,10}, {3,1,10}, {4,1,10}, {5,1,10}, {6,1,10}, {7,1,10}, {8,1,10}, {9,1,10}, 
            	{1,1,9},                                                                {9,1,9}, 
            	{1,1,8},                                                                {9,1,8}, 
            	{1,1,7},                                                                {9,1,7}, 
            	{1,1,6},                                                                {9,1,6}, 
            	{1,1,5},                                                                {9,1,5}, 
            	{1,1,4},                                                                {9,1,4}, 
            	{1,1,3},                                                                {9,1,3}, 
        		{1,1,2}, {2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, {7,1,2}, {8,1,2}, {9,1,2}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{3,0,8, 7,0,8}, 
            	{3,0,5, 3,0,7}, {7,0,5, 7,0,7}, 
            	{3,0,4, 7,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{3,1,8, 7,1,8}, 
            	{3,1,5, 3,1,7}, {7,1,5, 7,1,7}, 
            	{3,1,4, 7,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
        	
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	{2,1,9}, {3,1,9}, {4,1,9}, {5,1,9}, {6,1,9}, {7,1,9}, {8,1,9}, 
            	{2,1,8},                                              {8,1,8}, 
            	{2,1,7},          {4,1,7}, {5,1,7}, {6,1,7},          {8,1,7}, 
            	{2,1,6},          {4,1,6}, {5,1,6}, {6,1,6},          {8,1,6}, 
            	{2,1,5},          {4,1,5}, {5,1,5}, {6,1,5},          {8,1,5}, 
            	{2,1,4},                                              {8,1,4}, 
            	{2,1,3}, {3,1,3}, {4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, {8,1,3}, 
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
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
	
	
	// --- Snowy Grape Vineyard --- //
	// designed by Unspoken1807

	public static class SnowyGrapeVineyard extends StructureVillageVN.VNComponent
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
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyGrapeVineyard() {}

		public SnowyGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
				// Vertical supports
				{0,1,12, 0,4,12}, {5,1,12, 5,6,12}, {10,1,12, 10,4,12}, 
				{0,1,6, 0,4,6}, {10,1,6, 10,4,6}, 
				{0,1,0, 0,4,0}, {5,5,0, 5,6,0}, {10,1,0, 10,4,0}, 
				// Foundation frame
				{1,1,12, 9,1,12}, 
				{0,1,1, 0,1,5}, {0,1,7, 0,1,11}, 
				{10,1,1, 10,1,5}, {10,1,7, 10,1,11}, 
				{1,1,0, 9,1,0}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
			}
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{5,7,0, 5,7,12}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{5,6,1, 5,6,11}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Above front door
        		{5,4,0, 5,4,0, 2+4}, 
        		// Roof
        		{0,5,0, 0,5,12, 0}, {10,5,0, 10,5,12, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,5,12, 2,5,12}, {3,6,12, 4,6,12}, {6,6,12, 7,6,12}, {8,5,12, 9,5,12}, 
            	{1,5,6, 2,5,6}, {3,6,6, 4,6,6}, {6,6,6, 7,6,6}, {8,5,6, 9,5,6}, 
            	{1,5,0, 2,5,0}, {3,6,0, 4,6,0}, {6,6,0, 7,6,0}, {8,5,0, 9,5,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{1,4,6}, 
            	{5,5,1}, {5,5,6}, {5,5,11}, 
            	{9,4,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Greenhouse glass
        	Block greenhouseGlassBlock = Block.getBlockFromName(ModObjects.greenhouseGlass_SS);
        	int greenhouseGlassMeta = 0;
        	if (greenhouseGlassBlock == null)
        	{
        		greenhouseGlassBlock = Blocks.stained_glass;
        		greenhouseGlassMeta = 9; // Cyan
        	}
            for (int[] uvwuvw : new int[][]{
            	// Front
            	{3,5,0, 4,5,0}, {6,5,0, 7,5,0}, 
            	{1,2,0, 4,4,0}, {6,2,0, 9,4,0}, 
            	// Back
            	{3,5,12, 4,5,12}, {6,5,12, 7,5,12}, 
            	{1,2,12, 4,4,12}, {6,2,12, 9,4,12}, 
            	// Left
            	{0,2,1, 0,4,5}, {0,2,7, 0,4,11}, 
            	// Right
            	{10,2,1, 10,4,5}, {10,2,7, 10,4,11}, 
            	// Roof
            	{1,5,7, 2,5,11}, {3,6,7, 4,6,11}, {6,6,7, 7,6,11}, {8,5,7, 9,5,11}, 
            	{1,5,1, 2,5,5}, {3,6,1, 4,6,5}, {6,6,1, 7,6,5}, {8,5,1, 9,5,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], greenhouseGlassBlock, greenhouseGlassMeta, greenhouseGlassBlock, greenhouseGlassMeta, false);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{5,2,0, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Path
            for (int[] uvw : new int[][]{
            	{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {8,1,11}, {9,1,11}, 
            	{1,1,10}, {2,1,10}, {3,1,10}, {4,1,10}, {5,1,10}, {6,1,10}, {7,1,10}, {8,1,10}, {9,1,10}, 
            	{1,1,9},                                                                {9,1,9}, 
            	{1,1,8}, {2,1,8}, {3,1,8}, {4,1,8}, {5,1,8}, {6,1,8}, {7,1,8}, {8,1,8}, {9,1,8}, 
            	{1,1,7}, {2,1,7}, {3,1,7}, {4,1,7}, {5,1,7}, {6,1,7}, {7,1,7}, {8,1,7}, {9,1,7}, 
            	{1,1,6},                                                                {9,1,6}, 
            	{1,1,5}, {2,1,5}, {3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, {9,1,5}, 
            	{1,1,4}, {2,1,4}, {3,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4}, {8,1,4}, {9,1,4}, 
            	{1,1,3},                                                                {9,1,3}, 
            	{1,1,2}, {2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, {7,1,2}, {8,1,2}, {9,1,2}, 
            	{1,1,1}, {2,1,1}, {3,1,1}, {4,1,1}, {5,1,1}, {6,1,1}, {7,1,1}, {8,1,1}, {9,1,1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{3,0,8, 7,0,8}, 
            	{3,0,5, 3,0,7}, {7,0,5, 7,0,7}, 
            	{3,0,4, 7,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{2,2,9, 2,3,9}, {8,2,9, 8,3,9}, 
        		{2,2,6, 2,3,6}, {8,2,6, 8,3,6}, 
        		{2,2,3, 2,3,3}, {8,2,3, 8,3,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
        		{2,4,9}, {8,4,9}, 
        		{2,4,6}, {8,4,6}, 
        		{2,4,3}, {8,4,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
        		{5,2,9, 5,3,9}, 
        		{5,2,6, 5,3,6}, 
        		{5,2,3, 5,3,3}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
        		{3,4,9, 7,4,9}, 
        		{3,4,6, 7,4,6}, 
        		{3,4,3, 7,4,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
        			{3,3,9}, {4,3,9}, {6,3,9}, {7,3,9}, 
            		{3,3,6}, {4,3,6}, {6,3,6}, {7,3,6}, 
            		{3,3,3}, {4,3,3}, {6,3,3}, {7,3,3}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
        		{3,1,9, 4,1,9}, {6,1,9, 7,1,9}, 
        		{3,1,6, 4,1,6}, {6,1,6, 7,1,6}, 
        		{3,1,3, 4,1,3}, {6,1,3, 7,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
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
	
	
	// --- Snowy Hop Vineyard --- //
	// designed by Unspoken1807

	public static class SnowyHopVineyard extends StructureVillageVN.VNComponent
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
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"    FFF    ",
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
    	
		public SnowyHopVineyard() {}

		public SnowyHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{4,1,0, 6,1,0, 3},
        		// Above front door
        		{5,4,1, 5,4,1, 2+4}, 
        		// Roof
        		{1,6,13, 4,6,13, 2}, {6,6,13, 9,6,13, 2}, 
        		{0,6,1, 0,6,13, 0}, {10,6,1, 10,6,13, 1}, 
        		{1,6,1, 4,6,1, 3}, {6,6,1, 9,6,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
			// Stripped Log (Vertical)
			blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
			Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				// Frames
				{0,1,13, 0,5,13}, {5,1,13, 5,7,13}, {10,1,13, 10,5,13}, 
				{0,1,7, 0,5,7},                   {10,1,7, 10,5,7}, 
				{0,1,1, 0,5,1}, {5,1,1, 5,1,1}, {5,5,1, 5,8,1}, {10,1,1, 10,5,1}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
			}
			
			
			// Stripped Log (Along)
			blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
			Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				{10,1,2, 10,1,6}, {10,1,8, 10,1,12}, 
				{0,1,2, 0,1,6}, {0,1,8, 0,1,12}, 
				{5,8,1, 5,8,13}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
			}
			
			
			// Stripped Log (Across)
			blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
			Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
			for(int[] uvwuvw : new int[][]{
				{1,1,13, 4,1,13}, {6,1,13, 9,1,13}, 
				{1,6,7, 1,6,7}, {2,7,7, 3,7,7}, {4,8,7, 4,8,7}, {6,8,7, 6,8,7}, {7,7,7, 8,7,7}, {9,6,7, 9,6,7}, 
				{1,1,1, 4,1,1}, {6,1,1, 9,1,1}, 
				})
			{
				this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
			}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	{5,2,1, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{5,7,2, 5,7,12}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{1,5,7}, 
            	{5,6,2}, {5,6,4}, {5,6,6}, {5,6,8}, {5,6,10}, 
            	{9,5,7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Greenhouse glass
        	Block greenhouseGlassBlock = Block.getBlockFromName(ModObjects.greenhouseGlass_SS);
        	int greenhouseGlassMeta = 0;
        	if (greenhouseGlassBlock == null)
        	{
        		greenhouseGlassBlock = Blocks.stained_glass;
        		greenhouseGlassMeta = 9; // Cyan
        	}
            for (int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,2,1, 4,5,1}, {6,2,1, 9,5,1}, 
            	// Left wall
            	{0,2,2, 0,5,6}, {0,2,8, 0,5,12}, 
            	// Right wall
            	{10,2,2, 10,5,6}, {10,2,8, 10,5,12}, 
            	// Back wall
            	{1,2,13, 4,5,13}, {6,2,13, 9,5,13}, 
            	// Roof
            	{4,7,12, 4,7,12}, {6,7,12, 6,7,12}, 
            	{1,6,8, 1,6,12}, {2,7,8, 3,7,12}, {4,8,8, 4,8,12}, {6,8,8, 6,8,12}, {7,7,8, 8,7,12}, {9,6,8, 9,6,12}, 
            	{1,6,2, 1,6,6}, {2,7,2, 3,7,6}, {4,8,2, 4,8,6}, {6,8,2, 6,8,6}, {7,7,2, 8,7,6}, {9,6,2, 9,6,6}, 
            	{4,7,2, 4,7,2}, {6,7,2, 6,7,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], greenhouseGlassBlock, greenhouseGlassMeta, greenhouseGlassBlock, greenhouseGlassMeta, false);
            }
            
            
            // Path
            for (int[] uvw : new int[][]{
            	{1,1,12}, {2,1,12}, {3,1,12}, {4,1,12}, {5,1,12}, {6,1,12}, {7,1,12}, {8,1,12}, {9,1,12}, 
            	{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {8,1,11}, {9,1,11}, 
            	{1,1,10},                                                                       {9,1,10}, 
            	{1,1,9}, {2,1,9}, {3,1,9}, {4,1,9}, {5,1,9}, {6,1,9}, {7,1,9}, {8,1,9}, {9,1,9}, 
            	{1,1,8}, {2,1,8}, {3,1,8}, {4,1,8}, {5,1,8}, {6,1,8}, {7,1,8}, {8,1,8}, {9,1,8}, 
            	{1,1,7},                                                                {9,1,7}, 
            	{1,1,6}, {2,1,6}, {3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, {7,1,6}, {8,1,6}, {9,1,6}, 
            	{1,1,5}, {2,1,5}, {3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, {9,1,5}, 
            	{1,1,4},                                                                {9,1,4}, 
            	{1,1,3}, {2,1,3}, {3,1,3}, {4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, {8,1,3}, {9,1,3}, 
            	{1,1,2}, {2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, {7,1,2}, {8,1,2}, {9,1,2}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
        	
            
        	// Top block
            for (int[] uvw : new int[][]{
            	{2,1,10}, {8,1,10}, 
            	{2,1,7}, {8,1,7}, 
            	{2,1,4}, {8,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	{4,0,10, 4,0,10}, {6,0,10, 6,0,10}, 
            	{4,0,7, 4,0,7}, {6,0,7, 6,0,7}, 
            	{4,0,4, 4,0,4}, {6,0,4, 6,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{4,1,10, 4,1,10}, {6,1,10, 6,1,10}, 
            	{4,1,7, 4,1,7}, {6,1,7, 6,1,7}, 
            	{4,1,4, 4,1,4}, {6,1,4, 6,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
        	
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{2,2,10, 2,4,10}, {8,2,10, 8,4,10}, 
        		{2,2,7, 2,4,7}, {8,2,7, 8,4,7}, 
        		{2,2,4, 2,4,4}, {8,2,4, 8,4,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
        		{2,5,10}, {8,5,10}, 
        		{2,5,7}, {8,5,7}, 
        		{2,5,4}, {8,5,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
        		{3,5,10, 7,5,10}, 
        		{3,5,7, 7,5,7}, 
        		{3,5,4, 7,5,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
        		
        		{3,4,10}, {5,4,10}, {7,4,10}, 
        		{3,3,10}, {5,3,10}, {7,3,10}, 
        		{3,2,10}, {5,2,10}, {7,2,10}, 
        		
        		{3,4,7}, {5,4,7}, {7,4,7}, 
        		{3,3,7}, {5,3,7}, {7,3,7}, 
        		{3,2,7}, {5,2,7}, {7,2,7}, 
        		
        		{3,4,4}, {5,4,4}, {7,4,4}, 
        		{3,3,4}, {5,3,4}, {7,3,4}, 
        		{3,2,4}, {5,2,4}, {7,2,4}, 
        		})
            {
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
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
        		{3,1,10}, {5,1,10}, {7,1,10}, 
        		{3,1,7}, {5,1,7}, {7,1,7}, 
        		{3,1,4}, {5,1,4}, {7,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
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
	
	
	// --- Jungle Tavern --- //
	// designed by THASSELHOFF
	
	public static class JungleTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
    			"FFFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleTavern() {}
		
		public JungleTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static JungleTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{2,1,0, 2,1,0}, {4,1,0, 4,1,0}, 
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

            // Mossify once so that moss placed later won't rotate a torch
    		this.mossify_low(world);
            
        	
            // Stone, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBlock = (Block)blockObject[0]; int biomeStoneMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{2,3,9, 2,3,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBlock, biomeStoneMeta, biomeStoneBlock, biomeStoneMeta, false);
            }
        	
            
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Floor
        		{2,0,9, 9,0,11, 12}, // Brown, doesn't change with village color
        		{3,0,5, 9,0,8, 12}, // Brown, doesn't change with village color
        		{2,0,2, 9,0,4, 12}, // Brown, doesn't change with village color
        		{3,0,1, 3,0,1, 12}, // Brown, doesn't change with village color
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
    		
    		
    		// Andesite - not biome adjusted
    		blockObject = ModObjects.chooseModAndesiteObject();
    		if (blockObject==null) // Try stone
    		{
    			blockObject = new Object[]{Blocks.stone, 0}; // Guarantees a vanilla stone if this fails
    		};
    		Block andesiteBlock = (Block)blockObject[0]; int andesiteMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			{3,5,3, 8,5,10}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], andesiteBlock, andesiteMeta, andesiteBlock, andesiteMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Interior
            	{7,1,6, 7,1,10}, {8,1,6, 8,1,6}, {9,1,6, 9,1,10}, 
            	// Roof
            	{4,6,4, 7,6,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof skirt
            	{0,3,13, 11,3,13}, 
            	{0,3,1, 0,3,12}, {11,3,1, 11,3,12}, 
            	{0,3,0, 11,3,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Pub
            	{7,4,6, 9,4,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1]; 
            for(int[] uvwuvw : new int[][]{
            	// Pub
            	{7,3,6, 9,3,6}, {7,3,7, 7,3,11}, 
            	{9,2,7, 9,2,7}, {9,3,8, 9,3,8}, {9,2,9, 9,2,10}, {9,3,10, 9,3,11}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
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
        		{4,1,7, -1}, {4,1,11, -1}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvws[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvws[0], uvws[1]+1-i, uvws[2], structureBB);
        		}
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Counter
            	{7,1,11, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
            // Cauldron
        	for (int[] uvw : new int[][]{
        		{9,1,11}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, 3, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Tripwire Hook
        	for (int[] uvwc : new int[][]{ // u,v,w, orientation
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{9,2,11, 3},
           		})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.tripwire_hook, StructureVillageVN.chooseHangingMeta(uvwc[3], this.coordBaseMode), uvwc[0], uvwc[1], uvwc[2], structureBB);
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chair arm rests
        		{7,1,5, 3}, {9,1,5, 1}, 
        		{5,1,6, 1}, {5,1,8, 1}, 
        		{6,1,7, 2}, {6,1,9, 0}, 
        		{3,1,10, 2}, {5,1,10, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{2,2,0, -1}, {4,2,0, -1}, 
            	// Interior
            	{2,2,4, -1}, {7,2,6, -1}, {7,2,10, -1}, {2,4,9, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Stone, part 2
            for (int[] uvwuvw : new int[][]{
            	{2,1,4, 2,1,4}, {3,1,5, 3,1,8}, {2,1,9, 2,1,9}, 
            	{3,2,5, 3,2,5}, 
            	{2,3,5, 2,3,6}, {3,3,6, 3,4,8}, 
            	{5,1,2, 5,3,2}, {6,1,2, 6,1,2}, 
            	{2,4,2, 5,4,3}, {2,4,4, 4,4,4}, {2,4,5, 3,4,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBlock, biomeStoneMeta, biomeStoneBlock, biomeStoneMeta, false);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{1,4,1, 10,4,1, 3}, {1,4,2, 1,4,11, 0}, {10,4,2, 10,4,11, 1}, {1,4,12, 10,4,12, 2}, 
        		{2,5,2, 9,5,2, 3}, {2,5,3, 2,5,10, 0}, {9,5,3, 9,5,10, 1}, {2,5,11, 9,5,11, 2}, 
        		{3,6,3, 8,6,3, 3}, {3,6,4, 3,6,9, 0}, {8,6,4, 8,6,9, 1}, {3,6,10, 8,6,10, 2}, 
        		// Chairs
        		{8,1,5, 8,1,5, 2}, 
        		{4,1,6, 4,1,6, 2}, {4,1,8, 4,1,8, 3}, 
        		{6,1,8, 6,1,8, 1}, 
        		{3,1,11, 3,1,11, 1}, {5,1,11, 5,1,11, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Under entryway
    			{2,0,0, 4,0,0}, 
    			// Back wall
    			{1,3,12, 10,3,12}, 
    			{1,2,12, 1,2,12}, {10,2,12, 10,2,12}, 
    			{1,0,12, 10,1,12}, 
    			// Left wall
    			{1,3,2, 1,3,11}, 
    			{1,0,2, 1,1,11}, 
    			// Right wall
    			{10,3,2, 10,3,11}, 
    			{10,0,2, 10,1,11}, 
    			// Front wall
    			{1,0,1, 2,3,1}, {3,3,1, 3,3,1}, 
    			{4,3,1, 10,3,1}, 
    			{4,2,1, 4,2,1}, {10,2,1, 10,2,1}, 
    			{4,0,1, 10,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back wall
    			{2,2,12, 9,2,12, 2}, 
    			// Left wall
    			{1,2,2, 1,2,11, 0}, 
    			// Right wall
    			{10,2,2, 10,2,11, 1}, 
    			// Front wall
    			{5,2,1, 9,2,1, 3}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    			this.coordsStoneBrickStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
    		}
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Below the plank flooring
            	{2,1,5, 2,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{6,1,3, 6,1,3, 0}, {7,1,3, 9,1,3, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
        	
            // Dirt
            for (int[] uvwuvw : new int[][]{
            	{7,1,2, 9,1,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.dirt, 0, Blocks.dirt, 0, false);
            }
            
        	
            // Tall Grass
            for (int[] uvws : new int[][]{ // s is size: 0=Grass, 1=Tall Grass
            	// Interior
            	{7,2,2, 1}, 
            	{8,2,2, 1}, 
            	{9,2,2, 1}, 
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
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
    			{9,3,7, 3, 3, 0}, {9,3,9, 3, 3, 0}, 
    			{9,2,8, 3, 3, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }
    		
            
            // Leaves
        	for (int[] uvwuvw : new int[][]{
        		{2,3,4, 2,3,4, this.materialType.woodMeta},
        		{3,3,5, 3,3,5, this.materialType.woodMeta},
        		{4,4,5, 4,4,8, this.materialType.woodMeta},
        		{3,4,9, 3,4,11, this.materialType.woodMeta},
        		
        		{2,1,10, 2,3,11, this.materialType.woodMeta},
        		{3,3,11, 3,4,11, this.materialType.woodMeta},
        		{4,4,11, 6,4,11, this.materialType.woodMeta},
        		{6,4,6, 6,4,11, this.materialType.woodMeta},
        		{7,4,5, 9,4,5, this.materialType.woodMeta},
        		{8,4,4, 9,4,4, this.materialType.woodMeta},
        		{7,4,2, 9,4,3, this.materialType.woodMeta},
        		{4,3,2, 4,3,2, this.materialType.woodMeta},
        		{5,3,3, 5,3,3, this.materialType.woodMeta},
        		{6,2,2, 6,4,2, this.materialType.woodMeta},
        		})
            {
        		Block leafBlock = uvwuvw[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvw[6]%4 + 4; // +4 for sheared
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Left wall
        			{2,1,2, 1}, {2,3,2, 1}, {2,3,3, 1}, {2,2,7, 1}, {2,3,7, 1}, {2,3,8, 1}, {3,3,9, 1}, {4,3,8, 1}, 
        			// Back wall
        			{4,3,11, 2}, {5,3,11, 2}, 
        			{4,2,11, 2}, {5,2,11, 2}, 
        			{5,1,11, 2}, 
        			// Right wall
        			{9,3,5, 3}, {9,3,4, 3}, {9,3,3, 3}, 
        			{9,2,5, 3}, {9,2,4, 3}, 
        			{9,1,4, 3}, 
        			{4,1,2, 3}, {4,2,2, 3}, 
        			// Front wall
        			{5,2,3, 0}, 
        			{5,1,3, 0}, 
        			// Leaves
        			{3,3,4, 1}, {4,3,5, 1}, {5,4,5, 1}, {5,4,8, 1}, 
        			{4,4,10, 1}, 
        			{4,4,9, 1}, 
        			{3,3,10, 1}, 
        			{3,2,10, 1}, 
        			{5,4,8, 3}, 
        			{6,4,5, 3}, {7,4,4, 3}, 
        			{6,2,3, 0}, {6,3,3, 0}, {6,4,3, 0}, 
            		})
                {
        			// Replace only when air to prevent overwriting stuff outside the bb
        			if (world.isAirBlock(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2])))
        			{
        				this.placeBlockAtCurrentPosition(world, Blocks.vine, StructureVillageVN.chooseVineMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        			}
                }
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front
            	{3,1,1, 2, 1, 1}, 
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
            		{8,1,7}, {8,1,8}, {8,1,9}, {8,1,10}, {8,1,11}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Jungle Apiary --- //
	// designed by THASSELHOFF
	
	public static class JungleApiary extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			" FFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFPFPFFF",
    			" FFFFFFFFFPFPFPFF",
    			" FFFFFFFFPFPFFFFF",
    			" FFFFFFFFFPFFFFFF",
    			" FFFFFFFFPFF     ",
    			" FFFFFFFFFPF     ",
    			" FFFFFFFFPFF     ",
    			"FFFFFFFFPFPF     ",
    			" FFFFPFPFFFF     ",
    			" FFFFFPFFFFF     ",
    			" FFFFPFFFFFF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 9;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleApiary() {}

		public JungleApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{3,1,12, 3,4,12}, {8,1,12, 8,4,12}, 
            	{3,1,7, 3,4,7}, {8,1,7, 8,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,4,8, 3,4,11}, {8,4,8, 8,4,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{4,4,12, 7,4,12}, 
    			{4,4,7, 7,4,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entrance
        		{5,4,6, 6,4,6, 3}, 
        		{5,3,5, 6,3,5, 3}, {5,3,6, 6,3,6, 2+4}, 
        		{5,2,4, 6,2,4, 3}, {5,2,5, 6,2,5, 2+4}, 
        		{5,1,3, 6,1,3, 3}, {5,1,4, 6,1,4, 2+4}, 
        		// Roof
        		{2,7,6, 2,7,13, 0}, {3,8,6, 3,8,13, 0}, {4,9,6, 4,9,13, 0}, {5,10,6, 5,10,13, 0}, 
        		{9,7,6, 9,7,13, 1}, {8,8,6, 8,8,13, 1}, {7,9,6, 7,9,13, 1}, {6,10,6, 6,10,13, 1}, 
        		// Roof trim
        		{3,7,6, 3,7,6, 1+4}, {4,8,6, 4,8,6, 1+4}, {5,9,6, 5,9,6, 1+4}, {8,7,6, 8,7,6, 0+4}, {7,8,6, 7,8,6, 0+4}, {6,9,6, 6,9,6, 0+4}, 
        		{3,7,13, 3,7,13, 1+4}, {4,8,13, 4,8,13, 1+4}, {5,9,13, 5,9,13, 1+4}, {8,7,13, 8,7,13, 0+4}, {7,8,13, 7,8,13, 0+4}, {6,9,13, 6,9,13, 0+4}, 
        		// Desk
        		{5,5,9, 5,5,9, 1+4}, {7,5,9, 7,5,9, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{4,4,8, 7,4,11}, 
            	// Desk
            	{6,5,9, 6,5,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Back wall
        		{4,5,12, 4,8,12, 12}, // Brown
        		{5,9,12, 5,9,12, 4}, // Yellow
        		{5,7,12, 5,7,12, 4}, // Yellow
        		{5,5,12, 5,5,12, 4}, // Yellow
        		{6,9,12, 6,9,12, 12}, // Brown
        		{6,7,12, 6,7,12, 12}, // Brown
        		{6,5,12, 6,5,12, 12}, // Brown
        		{7,5,12, 7,8,12, 4}, // Yellow
        		// Left wall
        		{3,5,8, 3,7,8, 12}, // Brown
        		{3,7,9, 3,7,9, 4}, // Yellow
        		{3,5,9, 3,5,9, 4}, // Yellow
        		{3,7,10, 3,7,10, 12}, // Brown
        		{3,5,10, 3,5,10, 12}, // Brown
        		{3,5,11, 3,7,11, 4}, // Yellow
        		// Right wall
        		{8,5,8, 8,7,8, 4}, // Yellow
        		{8,7,9, 8,7,9, 12}, // Brown
        		{8,5,9, 8,5,9, 12}, // Brown
        		{8,7,10, 8,7,10, 4}, // Yellow
        		{8,5,10, 8,5,10, 4}, // Yellow
        		{8,5,11, 8,7,11, 12}, // Brown
        		// Front wall
        		{4,5,7, 4,8,7, 4}, // Yellow
        		{5,9,7, 5,9,7, 12}, // Brown
        		{5,7,7, 5,7,7, 12}, // Brown
        		{6,9,7, 6,9,7, 4}, // Yellow
        		{6,7,7, 6,7,7, 4}, // Yellow
        		{7,5,7, 7,8,7, 12}, // Brown
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwm : new int[][]{
        		// Back windows
        		{5,8,12, 4}, // Yellow
        		{6,8,12, 12}, // Brown
        		{5,6,12, 4}, // Yellow
        		{6,6,12, 12}, // Brown
        		// Left windows
        		{3,6,9, 12}, // Brown
        		{3,6,10, 4}, // Yellow
        		// Right windows
        		{8,6,9, 4}, // Yellow
        		{8,6,10, 12}, // Brown
        		// Front windows
        		{5,8,7, 12}, // Brown
        		{6,8,7, 4}, // Yellow
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);	
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{3,5,12, 3,7,12}, {8,5,12, 8,7,12}, 
            	{3,5,7, 3,7,7}, {8,5,7, 8,7,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,1,5, 1,1,14}, 
        		{2,1,14, 15,1,14}, 
        		{16,1,8, 16,1,14}, 
        		{12,1,7, 16,1,7}, 
        		{1,1,1, 1,1,1}, {11,1,1, 11,1,7}, 
        		{1,1,0, 4,1,0}, {7,1,0, 11,1,0}, 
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
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Fence
            	{1,2,14, -1}, {11,2,14, -1}, {16,2,14, -1}, 
            	{11,2,7, -1}, {16,2,7, -1}, 
            	{4,2,0, -1}, {7,2,0, -1}, 
            	// Fountain
            	{2,4,3, 1}, 
            	// Log posts
            	{4,3,12, 1}, {7,3,12, 3}, 
            	{3,3,11, 2}, {8,3,11, 2}, 
            	{3,3,8, 0}, {8,3,8, 0}, 
            	{4,3,7, 1}, {7,3,7, 3}, 
            	// Interior
            	{7,6,9, -1},  
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Desk
            	{4,5,9, 3, 1, 0}, 
            	// Shutters
            	{2,6,11, 3, 1, 1}, {2,6,8, 3, 1, 1}, 
            	{9,6,11, 1, 1, 1}, {9,6,8, 1, 1, 1},
            	{4,6,13, 0, 1, 1}, {7,6,13, 0, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{5,5,7, 0, 1, 0}, {6,5,7, 0, 1, 1}, 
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
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,6,11, 2}, 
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
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{4,5,11, 7,5,11}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			{0,1,3, 0,3,3}, {1,1,2, 1,2,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
        	
            // Chiseled stone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBlock = (Block)blockObject[0]; int biomeChiseledStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{1,3,2}, {1,4,3}, {1,3,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBlock, biomeChiseledStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{0,4,3, 0}, 
    			{1,4,2, 3}, {1,4,4, 2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    		}
            
    		
    		// Cobblestone
    		for(int[] uvw : new int[][]{
    			{10,0,10}, {12,0,10}, {14,0,10}, 
    			{9,0,9}, {11,0,9}, {13,0,9}, 
    			{10,0,8}, 
    			{9,0,7}, 
    			{10,0,6}, 
    			{9,0,5}, 
    			{8,0,4}, {10,0,4}, 
    			{7,0,3}, {9,0,3}, 
    			{6,0,2}, {8,0,2}, 
    			{5,0,1}, {7,0,1}, 
    			{6,0,0}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    		}
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Ground
            	{3,0,3, 3,0,5}, 
            	{4,0,5, 4,0,6}, 
            	{5,0,6, 5,0,9}, 
            	{6,0,9, 7,0,9}, 
            	{7,0,10, 9,0,10}, 
            	{9,0,11, 15,0,11}, 
            	// Fountain
            	{2,0,3, 2,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			{1,3,3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{13,1,12, 13,5,12}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvw : new int[][]{
        		// On the yard tree
        		{12,3,14, 14,3,14, yardTreeID}, {11,4,14, 15,4,14, yardTreeID}, 
        		{11,3,13, 15,4,13, yardTreeID}, {13,5,13, 13,6,13, yardTreeID}, 
        		{11,3,12, 12,4,12, yardTreeID}, {12,5,12, 12,6,12, yardTreeID}, {13,6,12, 13,6,12, yardTreeID}, {14,5,12, 14,6,12, yardTreeID}, {14,3,12, 15,4,12, yardTreeID}, 
        		{11,3,11, 15,4,11, yardTreeID}, {13,5,11, 13,6,11, yardTreeID}, 
        		{12,3,10, 14,4,10, yardTreeID}, {15,3,10, 15,3,10, yardTreeID}, 
        		})
            {
        		Block leafBlock = uvwuvw[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvw[6]%4;
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{13,2,11, 2}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{12,0,8, 15,0,8}, 
            	{15,0,9, 15,0,10}, 
            	
            	{9,0,12, 15,0,13}, 
//            	{7,0,11, 8,0,13}, 
//            	{5,0,10, 6,0,13}, 
//            	{4,0,7, 4,0,13}, 
//            	{3,0,6, 3,0,13}, 
//            	{2,0,4, 2,0,13}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{9,1,13}, {10,1,13}, {11,1,13}, {12,1,13}, {13,1,13}, {14,1,13}, {15,1,13}, 
            	{9,1,12}, {10,1,12}, {11,1,12}, {12,1,12},            {14,1,12}, {15,1,12}, 
            	{15,1,10}, 
            	{15,1,9}, 
            	{13,1,8}, {15,1,8}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// -1 is nothing
            	// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==-1) {continue;}
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{12,1,8, 0}, 
        		{14,1,8, 0}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{4,5,10}, {5,5,10}, {6,5,10}, {7,5,10}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Jungle Rice Field --- //
	// designed by THASSELHOFF
	
	public static class JungleRiceField extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"       FFF       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleRiceField() {}

		public JungleRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Ground
    			{0,1,9, 8,1,10}, {9,1,10, 10,1,10}, {11,1,9, 16,1,10}, 
    			{0,1,7, 1,1,8}, {15,1,7, 16,1,8}, 
    			{0,1,6, 0,1,6}, 
    			{0,1,5, 0,1,5}, {4,1,5, 4,1,6}, {16,1,5, 16,1,6}, 
    			{0,1,4, 0,1,4}, {12,1,4, 12,1,8}, 
    			{0,1,3, 1,1,3}, {8,1,3, 8,1,7}, {15,1,3, 16,1,4}, 
    			{0,1,2, 4,1,2}, {7,1,2, 10,1,2}, {12,1,2, 13,1,2}, 
    			{0,1,1, 3,1,1}, {6,1,1, 10,1,1}, {13,1,1, 14,1,1}, 
    			// Troughs
    			{2,0,3, 2,0,8}, {3,0,3, 6,0,3}, {6,0,4, 6,0,4}, {6,0,7, 6,0,8}, {7,0,8, 10,0,8}, {10,0,3, 10,0,7}, {11,0,3, 13,0,3}, {14,0,4, 14,0,8}, 
    			// Fountain
    			{8,3,10, 8,3,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
        	
            // Cracked Stone Brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 2, this.materialType, this.biome, this.disallowModSubs); Block biomeCrackedStoneBlock = (Block)blockObject[0]; int biomeCrackedStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		// Ground
        		{9,1,9}, {10,1,9}, 
        		{1,1,6}, {15,1,6}, 
        		{15,1,5}, 
        		{1,1,4}, {4,1,4}, 
        		{5,1,2}, {6,1,2}, 
        		// Fountain
        		{9,2,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCrackedStoneBlock, biomeCrackedStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
            
        	
            // Chiseled stone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBlock = (Block)blockObject[0]; int biomeChiseledStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{8,5,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBlock, biomeChiseledStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
            
    		
    		// Cobblestone
    		for(int[] uvw : new int[][]{
    			// Ground
    			{4,1,8}, 
    			{4,1,7}, 
    			{1,1,5}, 
    			{11,1,2}, {14,1,2}, {15,1,2}, {16,1,2}, 
    			{4,1,1}, {5,1,1}, {11,1,1}, {12,1,1}, {15,1,1}, {16,1,1}, 
    			// Trough
    			{6,0,6}, 
    			{6,0,5}, 
    			{14,0,3}, 
    			// Fountain
    			{9,3,9}, 
    			{8,2,10}, 
    			{7,2,9}, {7,3,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    		}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Fountain
    			{7,4,9, 7,4,9, 0}, {8,4,10, 8,4,10, 2}, 
    			// Entry
    			{7,1,0, 7,1,0, 0}, {8,1,0, 8,1,0, 3}, {9,1,0, 9,1,0, 1}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    			this.coordsStoneBrickStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
    		}
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	{9,4,9, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,2,10, 7,2,10}, {10,2,10, 12,2,10}, {15,2,10, 16,2,10}, 
        		{16,2,9, 16,2,9}, 
        		{16,2,3, 16,2,7}, 
        		{0,2,9, 0,2,10}, 
        		{0,2,1, 0,2,5}, {3,2,1, 6,2,1}, {7,2,1, 7,3,1}, {9,2,1, 9,4,1}, {10,2,1, 10,2,1}, {12,2,1, 14,2,1}, 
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
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{9,2,10}, {13,2,10}, {14,2,10}, 
        		{0,2,8}, {16,2,8}, 
        		{0,2,7}, 
        		{0,2,6}, 
        		{16,2,2}, 
        		{1,2,1}, {2,2,1}, {7,4,1}, {8,4,1}, {11,2,1}, {15,2,1}, {16,2,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Irrigation
            	                        {7,1,8, 9,1,8}, 
            	{2,1,3, 2,1,8}, {6,1,3, 6,1,8}, {10,1,3, 10,1,8}, {14,1,3, 14,1,8}, 
            	        {3,1,3, 5,1,3},                   {9,1,3, 13,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
    			// Fountain
    			{8,4,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,3,10, -1}, {4,3,10, -1}, {8,5,8, 2}, {12,3,10, -1}, {16,3,10, -1}, 
            	{0,3,7, -1},                                         {16,3,7, -1}, 
            	{0,3,4, -1},                                         {16,3,4, -1}, 
            	{0,3,1, -1}, {4,3,1, -1}, {8,5,1, -1}, {12,3,1, -1}, {16,3,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
        	
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	{3,1,8}, {5,1,8},                   {11,1,8}, {13,1,8}, 
            	{3,1,7}, {5,1,7}, {7,1,7}, {9,1,7}, {11,1,7}, {13,1,7}, 
            	{3,1,6}, {5,1,6}, {7,1,6}, {9,1,6}, {11,1,6}, {13,1,6}, 
            	{3,1,5}, {5,1,5}, {7,1,5}, {9,1,5}, {11,1,5}, {13,1,5}, 
            	{3,1,4}, {5,1,4}, {7,1,4}, {9,1,4}, {11,1,4}, {13,1,4}, 
            	                  {7,1,3}, {9,1,3}, 
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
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
	
	
	// --- Jungle Grape Vineyard --- //
	// designed by THASSELHOFF

	public static class JungleGrapeVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"    FFFFFFFFFFF    ",
    			"    FFFFFFFFFFF    ",
    			"    FFFFFFFFFFF    ",
    			"    FFFFFFFFFFF    ",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFF",
    			"    FFFFFFFFFFF    ",
    			"    FFFFFFFFFFF    ",
    			"    FFFFFFFFFFF    ",
    			"    FFFFFFFFFFF    ",
    			"        FFF        ",
    			"        FFF        ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 7;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleGrapeVineyard() {}

		public JungleGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Ground
    			{6,1,17, 6,1,18}, {8,1,17, 8,1,18}, {10,1,17, 10,1,18}, {12,1,17, 12,1,18}, 
    			{6,1,147, 6,1,15}, {8,1,14, 8,1,15}, {10,1,14, 10,1,15}, {12,1,14, 12,1,15}, 
    			{2,1,14, 3,1,14}, {5,1,14, 5,1,14}, {13,1,14, 13,1,14}, {15,1,14, 16,1,14}, 
    			
    			{2,1,12, 3,1,12}, {5,1,12, 6,1,12}, {12,1,12, 13,1,12}, {15,1,12, 16,1,12}, 
    			{8,1,10, 10,1,12}, 
    			{2,1,10, 3,1,10}, {5,1,10, 6,1,10}, {12,1,10, 13,1,10}, {15,1,10, 16,1,10}, 
    			
    			{2,1,8, 3,1,8}, {5,1,8, 5,1,8}, {13,1,8, 13,1,8}, {15,1,8, 16,1,8}, 
    			{6,1,7, 6,1,8}, {8,1,7, 8,1,8}, {10,1,7, 10,1,8}, {12,1,7, 12,1,8}, 
    			{6,1,4, 6,1,5}, {8,1,4, 8,1,5}, {10,1,4, 10,1,5}, {12,1,4, 12,1,5}, 
    			// Troughs
    			{7,0,14, 7,0,18}, {11,0,14, 11,0,18}, 
        		{2,0,13, 16,0,13}, 
        		{7,0,10, 7,0,12}, {11,0,10, 11,0,12}, 
        		{2,0,9, 16,0,9}, 
        		{7,0,4, 7,0,8}, {11,0,4, 11,0,8}, 
    			// Fountain
    			{9,2,11, 9,2,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
        	
            // Chiseled stone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBlock = (Block)blockObject[0]; int biomeChiseledStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{9,3,11}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBlock, biomeChiseledStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{5,2,20, 6,2,20}, {10,2,20, 13,2,20}, 
        		{4,2,17, 4,2,17}, {4,2,19, 4,2,20}, {14,2,17, 14,2,20}, 
        		{2,2,16, 4,2,16}, {14,2,16, 15,2,16}, {17,2,16, 18,2,16}, 
        		{0,2,7, 0,2,14}, {18,2,8, 18,2,13}, 
        		{0,2,6, 3,2,6}, {14,2,6, 18,2,6}, 
        		{4,2,3, 4,2,6}, {14,2,3, 14,2,3}, 
        		{4,2,2, 7,2,2}, {8,2,1, 8,2,2}, {8,2,0, 8,4,0}, {9,4,0, 9,5,0}, {10,4,0, 10,4,0}, {10,2,2, 14,2,2}, 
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
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{4,2,18}, 
        		{0,2,15}, {0,2,16}, {1,2,16}, 
        		{7,2,20}, {8,2,20}, {9,2,20}, 
        		{16,2,16}, 
        		{18,2,15}, 
        		{18,2,14}, 
        		{18,2,7}, 
        		{14,2,5}, 
        		{14,2,4}, 
        		{10,2,0}, {10,3,0}, {10,2,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{4,3,20}, {9,3,20}, {14,3,20}, 
        		{0,3,16}, {4,3,16}, {14,3,16}, {18,3,16}, 
        		{8,2,12}, {10,2,12}, 
        		{0,3,11}, {18,3,11}, 
        		{8,2,10}, {10,2,10}, 
        		{0,3,6}, {4,3,6}, {14,3,6}, {18,3,6}, 
            	{4,3,2}, {9,6,0}, {14,3,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,4,20, -1}, {9,4,20, -1}, {14,4,20, -1}, 
        		{0,4,16, -1}, {4,4,16, -1}, {14,4,16, -1}, {18,4,16, -1}, 
        		{8,3,12, -1}, {10,3,12, -1}, 
        		{0,4,11, -1}, {18,4,11, -1}, 
        		{8,3,10, -1}, {10,3,10, -1}, 
        		{0,4,6, -1}, {4,4,6, -1}, {14,4,6, -1}, {18,4,6, -1}, 
            	{4,4,2, -1}, {9,7,0, -1}, {14,4,2, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Path
            for (int[] uvw : new int[][]{
            	                                        {5,1,19}, {6,1,19}, {7,1,19}, {8,1,19}, {9,1,19}, {10,1,19}, {11,1,19}, {12,1,19}, {13,1,19}, 
            	                                        {5,1,18},                       {9,1,18},                              {13,1,18}, 
                                                        {5,1,17},                       {9,1,17},                              {13,1,17}, 
                                                        {5,1,16},                       {9,1,16},                              {13,1,16}, 
            	{1,1,15}, {2,1,15}, {3,1,15}, {4,1,15}, {5,1,15},                       {9,1,15},                              {13,1,15}, {14,1,15}, {15,1,15}, {16,1,15}, {17,1,15}, 
            	{1,1,14},                                                               {9,1,14},                                                                          {17,1,14}, 
            	{1,1,13}, {17,1,13}, 
            	{1,1,12}, {17,1,12}, 
            	{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11},                                         {12,1,11}, {13,1,11}, {14,1,11}, {15,1,11}, {16,1,11}, {17,1,11}, 
            	{1,1,10}, {17,1,10}, 
            	{1,1,9}, {17,1,9}, 
            	{1,1,8},                                                                {9,1,8},                                                                       {17,1,8}, 
            	{1,1,7}, {2,1,7}, {3,1,7}, {4,1,7}, {5,1,7},                            {9,1,7},                               {13,1,7}, {14,1,7}, {15,1,7}, {16,1,7}, {17,1,7}, 
            	                                    {5,1,6},                            {9,1,6},                               {13,1,6}, 
            	                                    {5,1,5},                            {9,1,5},                               {13,1,5}, 
            	                                    {5,1,4},                            {9,1,4},                               {13,1,4}, 
            	                                    {5,1,3}, {6,1,3}, {7,1,3}, {8,1,3}, {9,1,3}, {10,1,3}, {11,1,3}, {12,1,3}, {13,1,3}, 
            	                                                                        {9,1,2}, 
            	                                                                        {9,1,1}, 
            	                                                                        {9,1,0}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		                  {6,2,18, 6,3,18}, {8,2,18, 8,3,18}, {10,2,18, 10,3,18}, {12,2,18, 12,3,18}, 
        		{2,2,14, 2,3,14}, {6,2,14, 6,3,14}, {8,2,14, 8,3,14}, {10,2,14, 10,3,14}, {12,2,14, 12,3,14}, {16,2,14, 16,3,14}, 
        		{2,2,12, 2,3,12}, {6,2,12, 6,3,12},                                       {12,2,12, 12,3,12}, {16,2,12, 16,3,12}, 
        		{2,2,10, 2,3,10}, {6,2,10, 6,3,10},                                       {12,2,10, 12,3,10}, {16,2,10, 16,3,10}, 
        		{2,2,8, 2,3,8}, {6,2,8, 6,3,8}, {8,2,8, 8,3,8}, {10,2,8, 10,3,8}, {12,2,8, 12,3,8}, {16,2,8, 16,3,8}, 
        		                {6,2,4, 6,3,4}, {8,2,4, 8,3,4}, {10,2,4, 10,3,4}, {12,2,4, 12,3,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
        				  {6,4,18}, {8,4,18}, {10,4,18}, {12,4,18}, 
        	    {2,4,14}, {6,4,14}, {8,4,14}, {10,4,14}, {12,4,14}, {16,4,14}, 
				{2,4,12}, {6,4,12},                            {12,4,12}, {16,4,12}, 
				{2,4,10}, {6,4,10},                            {12,4,10}, {16,4,10}, 
				          {2,4,8}, {6,4,8}, {8,4,8}, {10,4,8}, {12,4,8}, {16,4,8}, 
				          {6,4,4}, {8,4,4}, {10,4,4}, {12,4,4}, 
				})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
        		{6,2,16, 6,3,16}, {8,2,16, 8,3,16}, {10,2,16, 10,3,16}, {12,2,16, 12,3,16}, 
        		{4,2,14, 4,3,14}, {14,2,14, 14,3,14}, 
        		{4,2,12, 4,3,12}, {14,2,12, 14,3,12}, 
        		{4,2,10, 4,3,10}, {14,2,10, 14,3,10}, 
        		{4,2,8, 4,3,8}, {14,2,8, 14,3,8}, 
        		{6,2,6, 6,3,6}, {8,2,6, 8,3,6}, {10,2,6, 10,3,6}, {12,2,6, 12,3,6}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
				{6,4,15, 6,4,17}, {8,4,15, 8,4,17}, {10,4,15, 10,4,17}, {12,4,15, 12,4,17}, 
        		{3,4,14, 5,4,14}, {13,4,14, 15,4,14}, 
        		{3,4,12, 5,4,12}, {13,4,12, 15,4,12}, 
        		{3,4,10, 5,4,10}, {13,4,10, 15,4,10}, 
				{3,4,8, 5,4,8}, {13,4,8, 15,4,8}, 
				{6,4,5, 6,4,7}, {8,4,5, 8,4,7}, {10,4,5, 10,4,7}, {12,4,5, 12,4,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
        			{6,3,15}, {6,3,17}, {8,3,15}, {8,3,17}, {10,3,15}, {10,3,17}, {12,3,15}, {12,3,17}, 
            		{3,3,14}, {5,3,14}, {13,3,14}, {15,3,14}, 
            		{3,3,12}, {5,3,12}, {13,3,12}, {15,3,12}, 
            		{3,3,10}, {5,3,10}, {13,3,10}, {15,3,10}, 
    				{3,3,8}, {5,3,8}, {13,3,8}, {15,3,8}, 
    				{6,3,5}, {6,3,7}, {8,3,5}, {8,3,7}, {10,3,5}, {10,3,7}, {12,3,5}, {12,3,7}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Troughs
        		{7,1,14, 7,1,18}, {11,1,14, 11,1,18}, 
        		{2,1,13, 16,1,13}, 
        		{7,1,10, 7,1,12}, {11,1,10, 11,1,12}, 
        		{2,1,9, 16,1,9}, 
        		{7,1,4, 7,1,8}, {11,1,4, 11,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
        		// Fountain
        		{9,4,11}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
	
	
	// --- Jungle Hop Vineyard --- //
	// designed by THASSELHOFF

	public static class JungleHopVineyard extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"        FFFFF    ",
    			"FFFFFFFFFFFFF    ",
    			"FFFFFFFFFFFFFFF  ",
				"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF    ",
    			"FFFFFFFFFFFFF    ",
    			"  FFFFFFFFFFF    ",
    			"     FFF  FFF    ",
    			"          FFF    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 10;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleHopVineyard() {}

		public JungleHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		
        	
        	// Stone Brick wall
    		Object[] tryStoneBrickWall = ModObjects.chooseModStoneBrickWallBlock();
    		boolean isStoneBrickWall = tryStoneBrickWall!=null;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(isStoneBrickWall?(Block)tryStoneBrickWall[0]:Blocks.cobblestone_wall, isStoneBrickWall?(Integer)tryStoneBrickWall[1]:0, this.materialType, this.biome, this.disallowModSubs);
        	Block biomeStoneBrickWallBlock = (Block)blockObject[0]; int biomeStoneBrickWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,2,17, 1,2,17}, {8,2,17, 8,2,17}, {8,2,18, 11,2,18}, 
        		{0,2,13, 0,2,17}, {14,2,15, 14,2,16}, 
        		{0,2,6, 0,2,8}, {16,2,12, 16,2,14}, 
        		{0,2,3, 1,2,3}, {16,2,6, 16,2,8}, 
        		{2,2,2, 2,2,3}, {9,2,2, 9,2,2}, {13,2,5, 16,2,5}, 
        		{10,2,1, 10,2,2}, {12,2,1, 12,2,5}, 
        		{10,2,0, 10,4,0}, {11,4,0, 11,4,0}, {12,2,0, 12,4,0}, 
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
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{12,2,18}, 
        		{2,2,17}, {6,2,17}, {7,2,17}, {12,2,17}, 
        		{12,2,16}, {13,2,16}, 
        		{15,2,15}, {16,2,15}, 
        		{0,2,12}, 
        		{0,2,11}, {16,2,11}, 
        		{0,2,10}, {16,2,10}, 
        		{0,2,9}, {16,2,9}, 
        		{0,2,5}, 
        		{0,2,4}, 
        		{3,2,2}, {4,2,2}, {5,2,2}, {7,2,2}, {8,2,2}, 
        		{5,2,1}, {6,2,1}, {7,2,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
        	
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Outer wall
        		{10,3,18}, 
        		{0,3,17}, {8,3,17}, 
        		{12,3,16}, 
        		{14,3,15}, 
        		{0,3,12}, 
        		{16,3,10}, 
        		{0,3,8}, 
        		{12,3,5}, {16,3,5}, 
        		{0,3,3}, 
        		{2,3,2}, {10,3,2}, {12,3,2}, 
        		{5,3,1}, {7,3,1}, 
        		{11,5,0}, 
        		// Fountain
        		{3,3,14}, {5,3,14}, 
        		// Interior
        		{9,2,13}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Outer wall
        		{10,4,18, -1}, 
        		{0,4,17, -1}, {8,4,17, -1}, 
        		{12,4,16, -1}, 
        		{14,4,15, -1}, 
        		{0,4,12, -1}, 
        		{16,4,10, -1}, 
        		{0,4,8, -1}, 
        		{12,4,5, -1}, {16,4,5, -1}, 
        		{0,4,3, -1}, 
        		{2,4,2, -1}, {10,4,2, -1}, {12,4,2, -1}, 
        		{5,4,1, -1}, {7,4,1, -1}, 
        		{11,6,0, -1},
        		// Fountain
        		{3,4,14, -1}, {5,4,14, -1}, 
        		// Interior
        		{9,3,13, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Fountain
    			{3,5,17, 5,6,17}, 
    			{4,3,17, 5,4,17}, 
    			{3,4,16, 3,6,16}, {5,4,16, 5,6,16}, 
    			{5,2,15, 5,4,15}, 
    			// Ground
    			{3,1,14, 3,1,15}, {5,1,14, 5,1,15}, 
    			{8,1,15, 9,1,15}, {12,1,15, 13,1,15}, 
    			{7,1,13, 7,1,15}, {9,1,13, 9,1,13}, {11,1,13, 11,1,13}, {13,1,13, 13,1,13}, 
    			{3,1,5, 3,1,5}, {5,1,5, 5,1,5}, {7,1,5, 7,1,5}, {9,1,5, 9,1,5}, 
    			{3,1,3, 5,1,3}, {7,1,3, 9,1,3}, 
    			// Troughs
    			{9,0,14, 11,0,14}, 
    			{4,0,4, 4,0,15}, {8,0,4, 8,0,14}, {12,0,5, 12,0,14}, 
    			{5,0,4, 7,0,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
            
    		
    		// Cobblestone
    		for(int[] uvw : new int[][]{
    			{5,2,16}, {5,3,16}, {5,2,17}, 
    			{4,2,16}, {4,3,17}, 
    			{3,2,15}, {3,3,15}, {3,4,15}, {3,2,16}, {3,3,16}, {3,2,17}, {3,3,17}, {3,4,17}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    		}
            
        	
            // Chiseled stone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeChiseledStoneBlock = (Block)blockObject[0]; int biomeChiseledStoneMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
        		{4,8,16}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeChiseledStoneBlock, biomeChiseledStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Fountain
    			{3,7,17, 5,7,17, 2}, 
    			{3,7,16, 3,7,16, 0}, {5,7,16, 5,7,16, 1}, 
    			{5,5,15, 5,5,15, 1}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    			this.coordsStoneBrickStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
    		}
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	{3,5,15, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{11,2,14}, {12,2,14}, 
            	{4,2,13}, 
            	{4,2,11}, {8,2,11}, {12,2,11}, 
            	{4,2,9}, {8,2,9}, {12,2,9}, 
            	{4,2,7}, {8,2,7}, {12,2,7}, 
            	{4,2,4}, {5,2,4}, {6,2,4}, {7,2,4}, {8,2,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Path
            for (int[] uvw : new int[][]{
            	{9,1,17}, {10,1,17}, {11,1,17}, 
            	{6,1,16}, {7,1,16}, {8,1,16}, {9,1,16}, {11,1,16}, 
            	{6,1,15}, {11,1,15}, 
            	{6,1,14}, {13,1,14}, {14,1,14}, {15,1,14}, 
            	{1,1,13}, {2,1,13}, {3,1,13}, {5,1,13}, {6,1,13}, {15,1,13}, 
            	{15,1,12}, 
            	{1,1,11}, {2,1,11}, {3,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {9,1,11}, {10,1,11}, {11,1,11}, {13,1,11}, {14,1,11}, {15,1,11}, 
            	{1,1,10}, 
            	{1,1,9}, {2,1,9}, {3,1,9}, {5,1,9}, {6,1,9}, {7,1,9}, {9,1,9}, {10,1,9}, {11,1,9}, {13,1,9}, {14,1,9}, {15,1,9}, 
            	{15,1,8}, 
            	{1,1,7}, {2,1,7}, {3,1,7}, {5,1,7}, {6,1,7}, {7,1,7}, {9,1,7}, {10,1,7}, {11,1,7}, {13,1,7}, {14,1,7}, {15,1,7}, 
            	{1,1,6}, 
            	{1,1,5}, 
            	{1,1,4}, {2,1,4}, {3,1,4}, {9,1,4}, {10,1,4}, {11,1,4}, 
            	{11,1,3}, 
            	{11,1,2}, 
            	{11,1,1}, 
            	{11,1,0}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
        	
        	
        	// Composter - nothing on default
            Block compostBin = ModObjects.chooseModComposterBlock();
            if (compostBin != null)
            {
            	for(int[] uvw : new int[][]{
                	{2,2,15}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
            }
            
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		                                    {10,2,16, 10,4,16}, 
            	{2,2,12, 2,4,12}, {6,2,12, 6,4,12}, {10,2,12, 10,4,12}, {14,2,12, 14,4,12}, 
            	{2,2,10, 2,4,10}, {6,2,10, 6,4,10}, {10,2,10, 10,4,10}, {14,2,10, 14,4,10}, 
            	{2,2,8, 2,4,8}, {6,2,8, 6,4,8}, {10,2,8, 10,4,8}, {14,2,8, 14,4,8}, 
            	{2,2,6, 2,4,6}, {6,2,6, 6,4,6}, {10,2,6, 10,4,6}, {14,2,6, 14,4,6}, 
            	                {6,2,2, 6,4,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
			                    {10,5,16}, 
			{2,5,12}, {6,5,12}, {10,5,12}, {14,5,12}, 
			{2,5,10}, {6,5,10}, {10,5,10}, {14,5,10}, 
			{2,5,8}, {6,5,8}, {10,5,8}, {14,5,8}, 
			{2,5,6}, {6,5,6}, {10,5,6}, {14,5,6}, 
			         {6,5,2}, 
			})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
        		{10,5,13, 10,5,15}, 
        		{3,5,12, 5,5,12}, {7,5,12, 9,5,12}, {11,5,12, 13,5,12}, 
    			{3,5,10, 5,5,10}, {7,5,10, 9,5,10}, {11,5,10, 13,5,10}, 
    			{3,5,8, 5,5,8}, {7,5,8, 9,5,8}, {11,5,8, 13,5,8}, 
    			{3,5,6, 5,5,6}, {7,5,6, 9,5,6}, {11,5,6, 13,5,6}, 
    			{6,5,3, 6,5,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
        		{10,2,13}, {10,2,15}, 
        		{3,2,12}, {5,2,12}, {7,2,12}, {9,2,12}, {11,2,12}, {13,2,12}, 
    			{3,2,10}, {5,2,10}, {7,2,10}, {9,2,10}, {11,2,10}, {13,2,10}, 
    			{3,2,8}, {5,2,8}, {7,2,8}, {9,2,8}, {11,2,8}, {13,2,8}, 
    			{3,2,6}, {5,2,6}, {7,2,6}, {9,2,6}, {11,2,6}, {13,2,6}, 
    			{6,2,3}, {6,2,5}, 
    			
        		{10,3,13}, {10,3,15}, 
        		{3,3,12}, {5,3,12}, {7,3,12}, {9,3,12}, {11,3,12}, {13,3,12}, 
    			{3,3,10}, {5,3,10}, {7,3,10}, {9,3,10}, {11,3,10}, {13,3,10}, 
    			{3,3,8}, {5,3,8}, {7,3,8}, {9,3,8}, {11,3,8}, {13,3,8}, 
    			{3,3,6}, {5,3,6}, {7,3,6}, {9,3,6}, {11,3,6}, {13,3,6}, 
    			{6,3,3}, {6,3,5}, 

        		{10,4,13}, {10,4,15}, 
        		{3,4,12}, {5,4,12}, {7,4,12}, {9,4,12}, {11,4,12}, {13,4,12}, 
    			{3,4,10}, {5,4,10}, {7,4,10}, {9,4,10}, {11,4,10}, {13,4,10}, 
    			{3,4,8}, {5,4,8}, {7,4,8}, {9,4,8}, {11,4,8}, {13,4,8}, 
    			{3,4,6}, {5,4,6}, {7,4,6}, {9,4,6}, {11,4,6}, {13,4,6}, 
    			{6,4,3}, {6,4,5}, 
        		})
            {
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
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
        		{10,1,13}, {10,1,15}, 
        		{3,1,12}, {5,1,12}, {7,1,12}, {9,1,12}, {11,1,12}, {13,1,12}, 
    			{3,1,10}, {5,1,10}, {7,1,10}, {9,1,10}, {11,1,10}, {13,1,10}, 
    			{3,1,8}, {5,1,8}, {7,1,8}, {9,1,8}, {11,1,8}, {13,1,8}, 
    			{3,1,6}, {5,1,6}, {7,1,6}, {9,1,6}, {11,1,6}, {13,1,6}, 
    			{6,1,3}, {6,1,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Troughs
            	{8,1,14, 12,1,14}, 
            	{4,1,5, 4,1,15}, {8,1,5, 8,1,13}, {12,1,5, 12,1,13}, 
        		{4,1,4, 8,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Flowing water
    		for(int[] uvw : new int[][]{ 
        		// Fountain
        		{4,7,16}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
	
	
	// --- Swamp Tavern --- //
	// designed by THASSELHOFF
	
	public static class SwampTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"                 ",
    			"       FFF       ",
    			"         F       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampTavern() {}
		
		public SwampTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static SwampTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1PurpleMeta = GeneralConfig.useVillageColors ? this.townColor : 10;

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
    			{10,1,12, 10,4,12}, {16,1,12, 16,4,12}, 
    			{0,1,9, 0,6,9}, {5,1,9, 5,6,9}, {10,1,9, 10,6,9}, {16,1,9, 16,6,9}, 
    			{0,1,3, 0,6,3}, {5,1,3, 5,6,3}, {10,1,3, 10,6,3}, {16,1,3, 16,6,3}, 
    			{0,1,1, 0,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
    		// Stripped log foundation
    		for(int[] uvw : new int[][]{
    			{10,0,12}, {16,0,12}, 
    			{0,0,9}, {5,0,9}, {10,0,9}, {16,0,9}, 
    			{0,0,3}, {5,0,3}, {10,0,3}, {16,0,3}, 
    			{0,0,1}, 
    			})
    		{
    			this.func_151554_b(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{13,9,3, 13,9,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left building counter
            	{2,4,6, 4,4,6}, 
            	// Left building barrel shelf
            	{1,4,8, 4,4,8}, 
            	// Entry path
            	{9,0,0, 9,0,1}, 
            	
            	// Left building front wall
            	{1,4,3, 1,7,3}, {2,7,3, 3,7,3}, {4,4,3, 4,7,3}, 
            	// Left building left wall
            	{0,4,4, 0,6,4}, {0,4,5, 0,4,6}, {0,6,5, 0,6,6}, {0,4,7, 0,6,8},
            	// Left building back wall
            	{1,4,9, 4,7,9}, {1,7,8, 1,7,8}, {4,7,8, 4,7,8}, 
            	
            	// Right building left wall
            	{10,4,4, 10,6,6}, {10,6,7, 10,6,7}, {10,4,8, 10,6,8}, 
            	// Right building front wall
            	{12,8,3, 14,8,3}, 
            	{11,7,3, 11,7,3}, {13,7,3, 13,7,3}, {15,7,3, 15,7,3}, 
            	{12,6,3, 14,6,3}, 
            	{11,4,3, 11,5,3}, {12,4,3, 14,4,3}, {15,4,3, 15,5,3}, 
            	// Right building right wall
            	{16,6,4, 16,6,8}, 
            	{16,5,4, 16,5,4}, {16,5,8, 16,5,8}, 
            	{16,4,4, 16,4,8}, 
            	// Right building back wall
            	{13,4,12, 13,4,12}, 
            	
            	// Suspended walkway
            	{7,3,4, 7,3,4}, {8,3,8, 8,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1]; 
            for(int[] uvwuvw : new int[][]{
            	// Front railings
            	{0,4,1, 0,6,2}, {5,6,1, 5,6,1}, {5,4,2, 5,6,2}, 
            	// Left building roof
            	{1,7,1, 1,7,1}, {2,8,1, 3,8,1}, {4,7,1, 4,7,1}, 
            	{1,7,10, 1,7,10}, {2,8,10, 3,8,10}, {4,7,10, 4,7,10}, 
            	// Left building window
            	{0,5,6, 0,5,6}, 
            	// Left building barrels
            	{1,6,8, 1,6,8}, {2,5,8, 2,5,8}, {3,6,8, 4,6,8}, {4,5,8, 4,5,8}, 
            	
            	// Suspended walkway
            	{6,4,6, 6,4,7}, {7,4,7, 7,4,7}, {7,4,8, 9,4,8}, 
            	{6,4,4, 8,4,4}, {8,4,5, 9,4,5}, {9,4,6, 9,4,6}, 
            	// Walkway supports
            	{7,1,4, 7,2,4}, {8,1,8, 8,2,8}, 
            	
            	// Right building roof 
            	{13,9,2, 13,9,2}, 
            	{11,7,2, 11,7,2}, {12,8,2, 14,8,2}, {15,7,2, 15,7,2}, 
            	{13,9,12, 13,9,12}, 
            	{11,7,12, 11,7,12}, {12,8,12, 14,8,12}, {15,7,12, 15,7,12}, 
            	// Right building windows
            	{16,5,5, 16,5,5}, {16,5,7, 16,5,7}, 
            	{12,5,3, 12,5,3}, {14,5,3, 14,5,3}, 
            	// Right building back balcony
            	{10,5,12, 10,6,12}, {16,5,12, 16,6,12}, 
            	{10,4,10, 10,4,11}, {10,5,10, 10,6,10}, {16,4,10, 16,4,11}, {16,5,10, 16,6,10}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
    		// Fence foundation
    		for(int[] uvw : new int[][]{
    			{7,0,4}, {8,0,8}, 
    			})
    		{
    			this.func_151554_b(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Right building counter
        		{4,5,6}, 
        		// Walkway
        		{8,5,4}, {7,5,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left building right wall
            	{5,4,4, 5,6,4}, {5,6,5, 5,6,5}, {5,4,6, 5,6,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Front of left building
        		{1,6,1}, {4,6,1}, 
        		// Under left building
        		{0,3,6}, {5,3,6}, 
        		// Under right building
        		{13,3,12}, 
        		{10,3,6}, {16,3,6}, 
        		{13,3,3}, 
        		// Rear of right building
        		{11,6,12}, {15,6,12}, 
        		// Right building ceiling
        		{13,8,4}, {13,8,5}, {13,8,7}, {13,8,8}, {13,8,10}, {13,8,11}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	{1,4,6, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
    			{1,5,8, 2, 2, 0}, {2,6,8, 2, 2, 0}, {3,5,8, 2, 2, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{11,3,12, 12,4,12}, {14,3,12, 15,4,12}, // Also back railing
            	{10,3,10, 16,3,11}, 
            	{1,3,9, 4,3,9}, {11,3,9, 15,3,9}, 
            	{0,3,8, 5,3,8}, {7,3,8, 7,3,8}, {9,3,8, 16,3,8}, 
            	{0,3,7, 16,3,7}, 
            	{1,3,6, 4,3,6}, {6,3,6, 9,3,6}, {11,3,6, 15,3,6}, 
            	{0,3,5, 16,3,5}, 
            	{0,3,4, 6,3,4}, {8,3,4, 8,3,4}, {10,3,4, 16,3,4}, 
            	{1,3,3, 4,3,3}, {11,3,3, 12,3,3}, {14,3,3, 15,3,3}, 
            	{0,3,2, 5,3,2}, 
            	{1,3,1, 4,3,1}, 
            	// Ceiling beams
            	{12,7,6, 14,7,6}, {12,7,9, 14,7,9}, 
            	// Ceiling
            	{13,8,6, 13,8,6}, {13,8,9, 13,8,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }

            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Above barrels
            	{2,7,8, 3,7,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry stairs
        		{5,3,1, 0+4}, {6,3,1, 1}, 
        		{6,2,1, 0+4}, {7,2,1, 1}, 
        		{7,1,1, 0+4}, {8,1,1, 1}, 
        		
        		// Left building
        		// Front
        		{2,6,3, 1}, {3,6,3, 0}, 
        		// Ceiling
        		{1,7,4, 1+4}, {1,7,5, 1+4}, {1,7,6, 1+4}, {1,7,7, 1+4}, 
        		{2,8,3, 1+4}, {2,8,4, 1+4}, {2,8,5, 1+4}, {2,8,6, 1+4}, {2,8,7, 1+4}, {2,8,8, 1+4}, {2,8,9, 1+4}, 
        		{3,8,3, 0+4}, {3,8,4, 0+4}, {3,8,5, 0+4}, {3,8,6, 0+4}, {3,8,7, 0+4}, {3,8,8, 0+4}, {3,8,9, 0+4}, 
        		{4,7,4, 0+4}, {4,7,5, 0+4}, {4,7,6, 0+4}, {4,7,7, 0+4}, 
        		
        		// Right building
        		// Front
        		{12,7,3, 1}, {14,7,3, 0}, 
        		{11,6,3, 1}, {15,6,3, 0}, 
        		// Ceiling
        		{11,7,4, 1+4}, {11,7,5, 1+4}, {11,7,6, 1+4}, {11,7,7, 1+4}, {11,7,8, 1+4}, {11,7,9, 1+4}, 
        		{12,8,4, 1+4}, {12,8,5, 1+4}, {12,8,6, 1+4}, {12,8,7, 1+4}, {12,8,8, 1+4}, {12,8,9, 1+4}, 
        		{14,8,4, 0+4}, {14,8,5, 0+4}, {14,8,6, 0+4}, {14,8,7, 0+4}, {14,8,8, 0+4}, {14,8,9, 0+4}, 
        		{15,7,4, 0+4}, {15,7,5, 0+4}, {15,7,6, 0+4}, {15,7,7, 0+4}, {15,7,8, 0+4}, {15,7,9, 0+4}, 
        		// Seats
        		{12,4,10, 1}, {14,4,10, 0}, 
        		{12,4,9, 1}, {14,4,9, 0}, 
        		{11,4,6, 1}, {13,4,6, 0}, 
        		{11,4,5, 1}, {13,4,5, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
            	{13,4,10, -2}, 
        		{13,4,9, -2}, 
        		{12,4,6, -2}, 
        		{12,4,5, -2}, 
        		{15,4,4, 0}, {15,4,5, 0}, {15,4,6, 0}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvws[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvws[0], uvws[1]+1-i, uvws[2], structureBB);
        		}
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chair arm rests
        		{12,4,11, 0}, {14,4,11, 0}, 
        		{12,4,8, 2}, {14,4,8, 2}, 
        		{11,4,7, 0}, {13,4,7, 0}, 
        		{11,4,4, 2}, {13,4,4, 2}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Left building
        		{0,7,1, 0,7,10, 0}, 
        		{1,8,1, 1,8,10, 0}, 
        		{2,9,1, 2,9,10, 0}, 
        		{3,9,1, 3,9,10, 1}, 
        		{4,8,1, 4,8,10, 1}, 
        		{5,7,1, 5,7,10, 1}, 
        		// Right building
        		{10,7,2, 10,7,12, 0}, 
        		{11,8,2, 11,8,12, 0}, 
        		{12,9,2, 12,9,12, 0}, 
        		{14,9,2, 14,9,12, 1}, 
        		{15,8,2, 15,8,12, 1}, 
        		{16,7,2, 16,7,12, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{13,10,2, 13,10,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw, biomeCobblestoneSlabLowerMeta);
    		}
            
    		
    		// Doors
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
    		for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
    			{2,4,3, 2, 1, 1}, {3,4,3, 2, 1, 0}, 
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
    				{11,7,10, 0, 1, color1PurpleMeta},
    				{12,7,10, 0, 1, color1PurpleMeta},
    				{13,7,10, 0, 1, color1PurpleMeta},
    				{14,7,10, 0, 1, color1PurpleMeta},
    				{15,7,10, 0, 1, color1PurpleMeta},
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
            		{1,4,7}, {2,4,7}, {3,4,7}, {4,4,7}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Swamp Apiary --- //
	// designed by THASSELHOFF
	
	public static class SwampApiary extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                ",
    			"                ",
    			"   F F          ",
    			"  FFFFFFF       ",
    			" FFFFFFFF       ",
    			" FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFF   ",
    			"  FFFFFFFFF     ",
    			"  FFFFFFFFF     ",
    			"        FFF     ",
    			"         F      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 8;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampApiary() {}

		public SwampApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1PurpleMeta = GeneralConfig.useVillageColors ? this.townColor : 10;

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
            	// Corner posts
            	{2,1,10, 2,3,10}, {7,1,10, 7,3,10}, 
            	{11,0,8, 11,0,9}, {13,0,8, 13,0,9}, 
            	{2,0,4, 2,3,4}, {7,0,4, 7,3,4}, 
            	// Under the front balcony
            	{2,0,2, 2,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
    		for(int[] uvwuvw : new int[][]{
    			{2,1,2, 7,1,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entry path
        		{8,1,3, 8,1,3, 1}, 
        		// Front wall
        		{4,5,4, 4,5,4, 1+4}, {5,5,4, 5,5,4, 0+4}, 
        		// Back wall
        		{4,5,10, 4,5,10, 1+4}, {5,5,10, 5,5,10, 0+4}, 
        		// Roof
        		{2,4,2, 2,4,11, 0}, 
        		{3,5,2, 3,5,11, 0}, 
        		{4,6,2, 4,6,11, 0}, 
        		{5,6,2, 5,6,11, 1}, 
        		{6,5,2, 6,5,5, 1}, {6,5,9, 6,5,11, 1}, 
        		{7,4,2, 7,4,4, 1}, {7,4,10, 7,4,11, 1}, 
        		// Back roof trim
        		{3,4,11, 3,4,11, 1+4}, {4,5,11, 4,5,11, 1+4}, {5,5,11, 5,5,11, 0+4}, {6,4,11, 6,4,11, 0+4}, 
        		// Greenhouse walkway
        		{8,1,8, 8,1,9, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{4,5,5, 5,5,9}, 
            	// Roof trim
            	{1,3,2, 1,3,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{9,1,8, 13,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{9,0,0, 9,0,3}, 
            	// Front porch
            	{2,1,3, 7,1,3}, 
            	// Floor
            	{3,1,4, 6,1,9}, 
            	// Front wall
            	{3,2,4, 3,4,4}, {5,2,4, 5,3,4}, {4,4,4, 6,4,4}, {6,2,4, 6,2,4}, 
            	// Back wall
            	{3,1,10, 6,2,10}, 
            	{3,3,10, 3,3,10}, {6,3,10, 6,3,10}, 
            	{3,4,10, 6,4,10}, 
            	// Left wall
            	{2,3,5, 2,3,5}, {2,3,9, 2,3,9}, 
            	{2,1,5, 2,2,9}, 
            	// Right wall
            	{6,5,6, 6,5,8}, 
            	{7,4,5, 7,4,9}, 
            	{7,3,7, 7,3,7}, 
            	{7,2,5, 7,2,7}, {7,2,9, 7,3,9}, 
            	{7,1,5, 7,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1]; 
            for(int[] uvwuvw : new int[][]{
            	// Entrance
            	{4,5,2, 5,5,2}, 
            	{2,2,2, 2,3,3}, {7,2,2, 7,3,2}, 
            	// Windows
            	{5,3,10, 5,3,10},
            	{2,3,6, 2,3,6}, {2,3,8, 2,3,8},
            	{7,3,5, 7,3,5}, 
            	{6,3,4, 6,3,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Shutters
            	{6,3,3, 2, 0, 1}, 
            	{8,3,5, 1, 0, 1}, {8,3,6, 1, 0, 1}, 
            	{4,3,11, 0, 0, 1}, {5,3,11, 0, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{3,2,9, 4,2,9}, 
            	{6,2,5, 6,2,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Interior
        		{4,3,9}, {6,3,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Front entrance
        		{3,4,2}, {6,4,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{4,2,4, 2, 1, 1}, 
            	{7,2,8, 1, 1, 0}, 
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
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,3,9, 2}, 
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
            
            
            // Water with modular boundary
    		// This puts up a dirt/grass wall to keep in the water if it's not level with the surrounding ground
            for(int[] uvwb : new int[][]{
            	// u,v,w (of exterior water block)
            	// Sides - 1:forward (away from you), 2:rightward, 4:backward (toward you), 8: leftward
            	// 0: Just place water, don't enclose
            	                                                     {8,0,13, 1+8}, {9,0,13, 1+2},                                     {13,0,13, 1+2+8}, 
            	                                      {7,0,12, 1+8}, {8,0,12, 0}, {9,0,12, 0}, {10,0,12, 1}, {11,0,12, 1}, {12,0,12, 1}, {13,0,12, 0}, {14,0,12, 1+2+4}, 
            	                                                                {9,0,11, 0}, {10,0,11, 0}, {11,0,11, 0}, {12,0,11, 0}, {13,0,11, 0}, {14,0,11, 2}, 
            	                                                                {9,0,10, 0}, {10,0,10, 0}, {11,0,10, 0}, {12,0,10, 0}, {13,0,10, 0}, {14,0,10, 1+2+4}, 
            	                                                                             {10,0,9, 0},            {12,0,9, 0}, 
            	                                                                             {10,0,8, 0},            {12,0,8, 0}, 
            	                                                                             {10,0,7, 0},            {12,0,7, 0}, {13,0,7, 2}, 
            	                                                                                                                  {13,0,6, 2}, 
            	{1,0,5, 1+8}, {2,0,5, 0}, {3,0,5, 0}, 
            	{1,0,4, 8},                           {4,0,4, 0},                            {10,0,4, 0},                         {13,0,4, 2+4}, 
            	              {2,0,3, 8},                                                                {11,0,3, 0}, {12,0,3, 2}, 
            	{1,0,2, 1+8},             {3,0,2, 0}, {4,0,2, 0}, {5,0,2, 0}, {6,0,2, 0},                {11,0,2, 4}, {12,0,2, 2+4}, 
            	{1,0,1, 4+8}, {2,0,1, 4}, {3,0,1, 2+4},           {5,0,1, 4+8}, {6,0,1, 2+4},
    			})
    		{
            	ArrayList<int[]> uw_offset_list = new ArrayList<int[]>();
            	int u = uvwb[0];
            	int v = uvwb[1];
            	int w = uvwb[2];
            	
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
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{4,2,6, 5,2,8, color1PurpleMeta},
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
    		
    		
    		// Lilypad
    		if (this.villageType != FunctionsVN.VillageType.DESERT && this.villageType != FunctionsVN.VillageType.SNOWY)
            {
    			for (int[] uvw : new int[][]{
	    			{1,1,2}, {2,1,1}, {5,1,1}, 
	    			{9,1,12}, {11,1,11}, {13,1,12}, 
	    			}) {
	    			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1], uvw[2], structureBB);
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
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{2,3,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		{4,3,10, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		// To be used as the base of the fake decorative trees
        		{3,2,5, 10}, {6,2,9, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Greenhouse glass
        	Block greenhouseGlassBlock = Block.getBlockFromName(ModObjects.greenhouseGlass_SS);
        	int greenhouseGlassMeta = 0;
        	if (greenhouseGlassBlock == null)
        	{
        		greenhouseGlassBlock = Blocks.stained_glass;
        		greenhouseGlassMeta = 9; // Cyan
        	}
            for (int[] uvwuvw : new int[][]{
            	{8,1,10, 12,3,10}, {13,1,10, 13,2,10}, 
            	{8,4,9, 12,4,9}, {13,3,9, 13,3,9}, {14,1,9, 14,2,9}, 
            	{7,5,6, 12,5,8}, {13,4,6, 13,4,8}, {14,1,6, 14,3,8}, 
            	{8,4,5, 12,4,5}, {13,3,5, 13,3,5}, {14,1,5, 14,2,5}, 
            	{8,1,4, 12,3,4}, {13,1,4, 13,2,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], greenhouseGlassBlock, greenhouseGlassMeta, greenhouseGlassBlock, greenhouseGlassMeta, false);
            }
            
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{11,1,6, 11,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvws : new int[][]{ // Put 0 as the index 7 value if unsheared, 4 if sheared
        		// On the yard tree
        		{10,2,5, 13,2,5, yardTreeID, 0}, 
        		{10,3,5, 12,3,7, yardTreeID, 0}, {11,4,6, 11,4,6, yardTreeID, 0}, 
        		{12,2,6, 13,2,6, yardTreeID, 0}, 
        		{12,2,7, 12,2,7, yardTreeID, 0}, 
        		// Interior decor
        		{3,3,5, 3,4,5, 0, 4}, // Oak
        		{6,3,9, 6,4,9, 0, 4}, // Oak
        		})
            {
        		Block leafBlock = uvwuvws[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvws[6]%4 + uvwuvws[7];
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvws[0], uvwuvws[1], uvwuvws[2], uvwuvws[3], uvwuvws[4], uvwuvws[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{10,2,6, 3}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{8,0,7, 9,0,7}, {11,0,7, 11,0,7}, 
            	{8,0,6, 12,0,6}, 
            	{8,0,5, 13,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{8,1,7}, {9,1,7},           {11,1,7}, 
            	         {9,1,6}, {10,1,6},           {12,1,6}, 
            	{8,1,5}, {9,1,5}, {10,1,5}, {11,1,5}, {12,1,5}, {13,1,5}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// -1 is nothing
            	// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==-1) {continue;}
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{8,1,6, 1}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{5,2,9}, 
            		{3,2,8}, {4,2,8}, {5,2,8}, {6,2,8}, 
            		{3,2,7}, {4,2,7}, {5,2,7}, {6,2,7}, 
            		{3,2,6}, {4,2,6}, {5,2,6}, {6,2,6}, 
            		{4,2,5}, {5,2,5}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
	
	
	// --- Swamp Rice Field --- //
	// designed by THASSELHOFF
	
	public static class SwampRiceField extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"     FFFFFFFFFFFFFFF",
    			"   FFFFFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			" FFFFFFFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFFFFFF",
    			"    FFFFFFFFFFFFFFFF",
    			"     FFFFFFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 3; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 10;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampRiceField() {}

		public SwampRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    			{6,2,13, 20,2,14}, {19,2,2, 20,2,12}, 
    			{6,2,11, 7,2,12}, 
    			{6,2,8, 7,2,9}, 
    			{6,2,5, 7,2,6}, 
    			{6,2,2, 7,2,3}, 
    			{6,2,0, 20,2,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Gate
            	{6,3,14, 20,3,14}, 
            	{6,3,1, 6,3,13}, {20,3,1, 20,3,13}, 
            	{6,3,0, 9,3,0}, {12,3,0, 14,3,0}, {17,3,0, 20,3,0}, 
            	// Lantern posts
            	{8,4,14, 8,7,14}, {13,4,14, 13,7,14}, {18,4,14, 18,7,14}, 
            	{6,4,12, 6,7,12}, {20,4,12, 20,7,12}, 
            	{6,4,7, 6,7,7}, {20,4,7, 20,7,7}, 
            	{6,4,2, 6,7,2}, {20,4,2, 20,7,2}, 
            	{8,4,0, 8,7,0}, {13,4,0, 13,7,0}, {18,4,0, 18,7,0}, 
            	// Lantern tops
            	{8,7,13, 8,7,13}, {13,7,12, 13,7,13}, {18,7,13, 18,7,13}, 
            	{7,7,12, 8,7,12},                   {18,7,12, 19,7,12}, 
            	{7,7,7, 8,7,7},                   {18,7,7, 19,7,7}, 
            	{7,7,2, 8,7,2},                   {18,7,2, 19,7,2}, 
            	{8,7,1, 8,7,1}, {13,7,1, 13,7,2}, {18,7,1, 18,7,1}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate (front-facing)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{10,3,0}, {11,3,0}, {15,3,0}, {16,3,0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{8,6,12}, {13,6,12}, {18,6,12}, 
            	{8,6,7},           {18,6,7}, 
            	{8,6,2}, {13,6,2}, {18,6,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Dispenser
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{7,2,10, 1}, 
            	{7,2,7, 1}, 
            	{7,2,4, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.dispenser, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Coarse Dirt - not biome adjusted
            for(int[] uvwuvw : new int[][]{
            	{8,2,12, 18,2,12}, 
            	{8,1,11, 18,1,11}, 
            	{8,1,3, 18,1,3}, 
            	{8,2,2, 18,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.dirt, 1, Blocks.dirt, 1, false);	
            }
        	
        	
        	// Air
        	for(int[] uvwuvw : new int[][]{
            	{8,2,3, 18,2,11}, 
            	})
            {
            	this.fillWithAir(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5]);	
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	// Outer ring
            	{3,0,10, 9,0,10}, 
            	{3,0,5, 3,0,9}, {9,0,5, 9,0,9}, 
            	{3,0,4, 9,0,4}, 
            	// Inner ring
            	{5,0,8, 7,0,8}, 
            	{5,0,7, 5,0,7}, {7,0,7, 7,0,7}, 
            	{5,0,6, 7,0,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Pond
            	{1,2,8, 1,2,9}, {2,2,6, 2,2,10}, {2,2,3, 2,2,4}, {3,2,3, 3,2,11}, {4,2,2, 5,2,12}, 
            	{2,1,10, 3,1,10}, {3,1,6, 3,1,8}, {4,1,4, 5,1,10}, {6,1,4, 6,2,4}, {6,1,7, 6,2,7}, {6,1,10, 6,2,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
    		
    		
    		// Lilypad
    		if (this.villageType != FunctionsVN.VillageType.DESERT && this.villageType != FunctionsVN.VillageType.SNOWY)
            {
    			for (int[] uvw : new int[][]{
	    			{4,3,10}, 
	    			{3,3,8}, 
	    			{4,3,7}, 
	    			{4,3,5}, 
	    			}) {
	    			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1], uvw[2], structureBB);
	    		}
            }
    		
            
            
            // Water for random lilypads
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	// Troughs
            	{8,1,4, 18,1,4}, {8,1,7, 18,1,7}, {8,1,10, 18,1,10}, 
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
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.18+randomFromXYZ.nextFloat()*0.04, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
        		}
            }
    		
        	
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	{8,1,9}, {9,1,9}, {10,1,9}, {11,1,9}, {12,1,9}, {13,1,9}, {14,1,9}, {15,1,9}, {16,1,9}, {17,1,9}, {18,1,9}, 
            	{8,1,8}, {9,1,8}, {10,1,8}, {11,1,8}, {12,1,8}, {13,1,8}, {14,1,8}, {15,1,8}, {16,1,8}, {17,1,8}, {18,1,8}, 
            	
            	{8,1,6}, {9,1,6}, {10,1,6}, {11,1,6}, {12,1,6}, {13,1,6}, {14,1,6}, {15,1,6}, {16,1,6}, {17,1,6}, {18,1,6}, 
            	{8,1,5}, {9,1,5}, {10,1,5}, {11,1,5}, {12,1,5}, {13,1,5}, {14,1,5}, {15,1,5}, {16,1,5}, {17,1,5}, {18,1,5}, 
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
            
            
            // Mossify
    		this.mossify_high(world);
            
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
	
	
	// --- Swamp Grape Vineyard --- //
	// designed by THASSELHOFF

	public static class SwampGrapeVineyard extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+4+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampGrapeVineyard() {}

		public SwampGrapeVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampGrapeVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampGrapeVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    			{0,1,12, 12,1,12}, 
    			{0,1,1, 0,1,11}, {12,1,1, 12,1,11}, 
    			{0,1,0, 12,1,0}, 
    			// Trough lining
    			{2,1,9, 10,1,9}, 
    			{2,1,7, 10,1,7},
    			{2,1,5, 10,1,5}, 
    			{2,1,3, 10,1,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Path
            for (int[] uvw : new int[][]{
            	{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {8,1,11}, {9,1,11}, {10,1,11}, {11,1,11}, 
            	{1,1,10},                                                                                            {11,1,10}, 
            	{1,1,9},                                                                                   {11,1,9}, 
            	{1,1,8},                                                                                   {11,1,8}, 
            	{1,1,7},                                                                                   {11,1,7}, 
            	{1,1,6},                                                                                   {11,1,6}, 
            	{1,1,5},                                                                                   {11,1,5}, 
            	{1,1,4},                                                                                   {11,1,4}, 
            	{1,1,3},                                                                                   {11,1,3}, 
            	{1,1,2},                                                                                   {11,1,2}, 
            	{1,1,1}, {2,1,1}, {3,1,1}, {4,1,1}, {5,1,1}, {6,1,1}, {7,1,1}, {8,1,1}, {9,1,1}, {10,1,1}, {11,1,1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
    		
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{0,2,12, 0,5,12}, {12,2,12, 12,5,12}, 
    			{0,2,0, 0,5,0}, {12,2,0, 12,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Bottom gating
    			{1,2,12, 5,2,12}, {7,2,12, 11,2,12}, 
    			{0,2,7, 0,2,11}, {12,2,7, 12,2,11}, 
    			{0,2,1, 0,2,5}, {12,2,1, 12,2,5}, 
    			{1,2,0, 5,2,0}, {7,2,0, 11,2,0}, 
    			// Corner post abuttings
    			{1,3,12, 1,5,12}, {11,3,12, 11,5,12},
    			{0,3,11, 0,5,11}, {12,3,11, 12,5,11}, 
    			{0,3,1, 0,5,1}, {12,3,1, 12,5,1}, 
    			{1,3,0, 1,5,0}, {11,3,0, 11,5,0}, 
    			// Top awning
    			{0,6,12, 12,6,12}, 
    			{0,6,7, 0,6,11}, {6,6,7, 6,6,11}, {12,6,7, 12,6,11}, 
    			{0,6,6, 12,6,6}, 
    			{0,6,1, 0,6,5}, {6,6,1, 6,6,5}, {12,6,1, 12,6,5}, 
    			{0,6,0, 12,6,0}, 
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
        		{6,2,12, 0, 0}, 
        		{0,2,6, 3, 0}, {12,2,6, 1, 0}, 
        		{6,2,0, 2, 0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{3,5,12}, {6,5,12}, {9,5,12}, 
            	{0,5,9}, {12,5,9}, 
            	{0,5,6}, {6,5,6}, {12,5,6}, 
            	{0,5,3}, {12,5,3}, 
            	{3,5,0}, {6,5,0}, {9,5,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Grape Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	int biomeFenceWithRopeMeta = 0;
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			grapeLeavesBlock != null &&
//					grapeCropBlock != null &&
//					grapeVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = Blocks.leaves;
    			biomeFenceWithRopeMeta = 3 + 4; // +4 for sheared
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{2,2,10, 2,3,10}, {6,2,10, 6,3,10}, {10,2,10, 10,3,10}, 
        		{2,2,6, 2,3,6}, {6,2,6, 6,3,6}, {10,2,6, 10,3,6}, 
        		{2,2,2, 2,3,2}, {6,2,2, 6,3,2}, {10,2,2, 10,3,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes jungle leaves if unsupported
        	for (int[] uvw : new int[][]{
        		{2,4,10}, {6,4,10}, {10,4,10}, 
        		{2,4,6}, {6,4,6}, {10,4,6}, 
        		{2,4,2}, {6,4,2}, {10,4,2}, 
				})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, biomeFenceWithRopeMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Grape Vine - becomes fence if unsupported
        	Block grapeVineBlock = Block.getBlockFromName(ModObjects.grapeTrunk_Grc_Gr); int grapeVineMeta = 1;
        	boolean grapeVineSupported = grapeVineBlock != null;
        	if (!grapeVineSupported) {grapeVineBlock = useOakPosts ? Blocks.fence : biomeFenceBlock; grapeVineMeta = useOakPosts ? 0 : biomeFenceMeta;}
        	for (int[] uvwuvw : new int[][]{
        		{4,2,10, 4,3,10}, {8,2,10, 8,3,10}, 
        		{4,2,6, 4,3,6}, {8,2,6, 8,3,6}, 
        		{4,2,2, 4,3,2}, {8,2,2, 8,3,2}, 
        		})
            {
        		// Farm underneath
        		this.placeBlockAtCurrentPosition(world, grapeVineSupported ? Blocks.farmland : Blocks.grass, grapeVineSupported ? 7 : 0, uvwuvw[0], uvwuvw[1]-1, uvwuvw[2], structureBB);
        		// Then the vine
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			grapeVineBlock, grapeVineMeta, grapeVineBlock, grapeVineMeta, false);
            }
        	
        	// Grape leaves - becomes jungle leaves if unsupported
        	Block grapeLeavesBlock = Block.getBlockFromName(ModObjects.grapeLeaves_Grc_Gr); int grapeLeavesMeta = 0;
        	if (grapeLeavesBlock == null) {grapeLeavesBlock = Blocks.leaves; grapeLeavesMeta = 3 + 4;} // +4 for sheared
        	for (int[] uvwuvw : new int[][]{
        		{3,4,10, 5,4,10}, {7,4,10, 9,4,10}, 
        		{3,4,6, 5,4,6}, {7,4,6, 9,4,6}, 
        		{3,4,2, 5,4,2}, {7,4,2, 9,4,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], grapeLeavesBlock, grapeLeavesMeta, grapeLeavesBlock, grapeLeavesMeta, false);
            }
        	
        	// Grapes
        	Block grapeCropBlock = Block.getBlockFromName(ModObjects.grapeBlock_Grc_Gr);
        	if (grapeCropBlock != null)
        	{
        		for (int[] uvw : new int[][]{
        			{3,3,10}, {5,3,10}, {7,3,10}, {9,3,10}, 
            		{3,3,6}, {5,3,6}, {7,3,6}, {9,3,6}, 
            		{3,3,2}, {5,3,2}, {7,3,2}, {9,3,2}, 
            		})
                {
            		this.placeBlockAtCurrentPosition(world, grapeCropBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
        	}
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	// Water troughs
            	{2,0,8, 10,0,8}, 
            	{2,0,4, 10,0,4}, 
            	// Under the grapes
            	{3,0,10, 3,0,10}, {5,0,10, 5,0,10}, {7,0,10, 7,0,10}, {9,0,10, 9,0,10}, 
            	{3,0,6, 3,0,6}, {5,0,6, 5,0,6}, {7,0,6, 7,0,6}, {9,0,6, 9,0,6}, 
            	{3,0,2, 3,0,2}, {5,0,2, 5,0,2}, {7,0,2, 7,0,2}, {9,0,2, 9,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Water troughs
            	{2,1,8, 10,1,8}, 
            	{2,1,4, 10,1,4}, 
            	// Under the grapes
            	{3,1,10, 3,1,10}, {5,1,10, 5,1,10}, {7,1,10, 7,1,10}, {9,1,10, 9,1,10}, 
            	{3,1,6, 3,1,6}, {5,1,6, 5,1,6}, {7,1,6, 7,1,6}, {9,1,6, 9,1,6}, 
            	{3,1,2, 3,1,2}, {5,1,2, 5,1,2}, {7,1,2, 7,1,2}, {9,1,2, 9,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
            }
            
            
            // Mossify
    		this.mossify_high(world);
            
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
	
	
	// --- Swamp Hop Vineyard --- //
	// designed by THASSELHOFF

	public static class SwampHopVineyard extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+4+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampHopVineyard() {}

		public SwampHopVineyard(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampHopVineyard buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampHopVineyard(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    			{0,1,12, 12,1,12}, 
    			{0,1,8, 12,1,8}, 
    			{0,1,1, 0,1,11}, {12,1,1, 12,1,11}, 
    			{0,1,4, 12,1,4}, 
    			{0,1,0, 12,1,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Path
            for (int[] uvw : new int[][]{
            	{1,1,11}, {2,1,11}, {3,1,11}, {4,1,11}, {5,1,11}, {6,1,11}, {7,1,11}, {8,1,11}, {9,1,11}, {10,1,11}, {11,1,11}, 
            	{1,1,10},                                                                                            {11,1,10}, 
            	{1,1,9}, {2,1,9}, {3,1,9}, {4,1,9}, {5,1,9}, {6,1,9}, {7,1,9}, {8,1,9}, {9,1,9}, {10,1,9}, {11,1,9}, 
            	
            	{1,1,7}, {2,1,7}, {3,1,7}, {4,1,7}, {5,1,7}, {6,1,7}, {7,1,7}, {8,1,7}, {9,1,7}, {10,1,7}, {11,1,7}, 
            	{1,1,6},                                                                                   {11,1,6}, 
            	{1,1,5}, {2,1,5}, {3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, {9,1,5}, {10,1,5}, {11,1,5}, 
            	
            	{1,1,3}, {2,1,3}, {3,1,3}, {4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, {8,1,3}, {9,1,3}, {10,1,3}, {11,1,3}, 
            	{1,1,2},                                                                                   {11,1,2}, 
            	{1,1,1}, {2,1,1}, {3,1,1}, {4,1,1}, {5,1,1}, {6,1,1}, {7,1,1}, {8,1,1}, {9,1,1}, {10,1,1}, {11,1,1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV, pathW, structureBB);
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV), this.getZWithOffset(pathU, pathW), false);
        	}
    		
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
    		Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{0,2,12, 0,7,12}, {6,2,12, 6,7,12}, {12,2,12, 12,7,12}, 
    			{3,7,9, 3,7,9}, {9,7,9, 9,7,9}, 
    			{0,2,6, 0,7,6}, {6,7,6, 6,7,6}, {12,2,6, 12,7,6}, 
    			{3,7,3, 3,7,3}, {9,7,3, 9,7,3}, 
    			{0,2,0, 0,7,0}, {6,2,0, 6,7,0}, {12,2,0, 12,7,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{0,7,7, 0,7,11}, {6,7,7, 6,7,11}, {12,7,7, 12,7,11}, 
            	{0,7,1, 0,7,5}, {6,7,1, 6,7,5}, {12,7,1, 12,7,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,7,12, 5,7,12}, {7,7,12, 11,7,12}, 
            	{1,7,6, 5,7,6}, {7,7,6, 11,7,6}, 
            	{1,7,0, 5,7,0}, {7,7,0, 11,7,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		
        		// Bottom
            	{1,2,12, 2,2,12}, {4,2,12, 5,2,12}, {7,2,12, 8,2,12}, {10,2,12, 11,2,12}, 
            	{0,2,10, 0,2,11}, {12,2,10, 12,2,11}, 
            	{0,2,7, 0,2,8}, {12,2,7, 12,2,8}, 
            	{0,2,4, 0,2,5}, {12,2,4, 12,2,5}, 
            	{0,2,1, 0,2,2}, {12,2,1, 12,2,2}, 
            	{1,2,0, 2,2,0}, {4,2,0, 5,2,0}, {7,2,0, 8,2,0}, {10,2,0, 11,2,0}, 
            	// Awning
    	               {3,7,10, 3,7,11},                  {9,7,10, 9,7,11}, 
    	        {1,7,9, 2,7,9}, {4,7,9, 5,7,9},  {7,7,9, 8,7,9}, {10,7,9, 11,7,9}, 
    	               {3,7,7, 3,7,8},                  {9,7,7, 9,7,8}, 
            	       {3,7,4, 3,7,5},                  {9,7,4, 9,7,5}, 
            	{1,7,3, 2,7,3}, {4,7,3, 5,7,3},  {7,7,3, 8,7,3}, {10,7,3, 11,7,3}, 
            	       {3,7,1, 3,7,2},                  {9,7,1, 9,7,2}, 
            	// Torch posts
            	{1,5,12, 1,5,12}, {5,5,12, 5,5,12}, {7,5,12, 7,5,12}, {11,5,12, 11,5,12}, 
            	{0,5,11, 0,5,11}, {12,5,11, 12,5,11}, 
            	{0,5,7, 0,5,7}, {12,5,7, 12,5,7}, 
            	{0,5,5, 0,5,5}, {12,5,5, 12,5,5}, 
            	{0,5,1, 0,5,1}, {12,5,1, 12,5,1}, 
            	{1,5,0, 1,5,0}, {5,5,0, 5,5,0}, {7,5,0, 7,5,0}, {11,5,0, 11,5,0}, 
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
        		{3,2,12, 0, 0}, {9,2,12, 0, 0}, 
        		{0,2,9, 3, 0}, {12,2,9, 1, 0}, 
        		{0,2,3, 3, 0}, {12,2,3, 1, 0}, 
        		{3,2,0, 2, 0}, {9,2,0, 2, 0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Hanging off torch posts
            	{1,4,12}, {5,4,12}, {7,4,12}, {11,4,12}, 
            	{0,4,11}, {12,4,11}, 
            	{0,4,7}, {12,4,7}, 
            	{0,4,5}, {12,4,5}, 
            	{0,4,1}, {12,4,1}, 
            	{1,4,0}, {5,4,0}, {7,4,0}, {11,4,0}, 
            	// Above quadrants
            	{3,6,9}, {9,6,9}, 
    			{3,6,3}, {9,6,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Hop Vine structure
        	// Support fences
        	Block biomeFenceWithRopeBlock = ModObjects.chooseGrowthcraftFenceWithRope(this.materialType.woodMeta);
        	
        	boolean useOakPosts = false;
        	if (biomeFenceWithRopeBlock == null && this.materialType.woodMeta != 0)
        	{
        		Block fenceWithRopeBlock = Block.getBlockFromName(ModObjects.fenceWithRope_Grc);
        		if (fenceWithRopeBlock != null)
        		{
        			biomeFenceWithRopeBlock = fenceWithRopeBlock;
        			useOakPosts = true;
        		}
        	}
        	
//        	boolean growthcraftFullySupported = 
//        			hopLeavesBlock != null &&
//					hopCropBlock != null &&
//					hopVineBlock != null &&
//					biomeFenceWithRopeBlock != null;
        	
        	if (biomeFenceWithRopeBlock == null)
        	{
        		biomeFenceWithRopeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;
        	} 
        	
        	// Support fence
        	for (int[] uvwuvw : new int[][]{
        		{2,2,10, 2,4,10}, {10,2,10, 10,4,10}, 
        		{2,2,6, 2,4,6}, {10,2,6, 10,4,6}, 
        		{2,2,2, 2,4,2}, {10,2,2, 10,4,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta, useOakPosts ? Blocks.fence : biomeFenceBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Fence with rope - becomes fence if unsupported
        	for (int[] uvw : new int[][]{
        		{2,5,10}, {10,5,10}, 
        		{2,5,6}, {10,5,6}, 
        		{2,5,2}, {10,5,2}, 
				})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceWithRopeBlock, useOakPosts ? 0 : biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	// Rope - becomes fence if unsupported
        	Block ropeBlock = Block.getBlockFromName(ModObjects.ropeBlock_Grc);
        	boolean ropeBlocksupported = ropeBlock != null;
        	if (!ropeBlocksupported) {ropeBlock = useOakPosts ? Blocks.fence : biomeFenceBlock;}
        	for (int[] uvwuvw : new int[][]{
        		{3,5,10, 9,5,10}, 
        		{3,5,6, 9,5,6}, 
        		{3,5,2, 9,5,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			ropeBlock, useOakPosts ? 0 : biomeFenceMeta, ropeBlock, useOakPosts ? 0 : biomeFenceMeta,
            			false);
            }
        	
        	// Hop leaves - becomes jungle leaves if unsupported
        	Block hopLeavesBlock = Block.getBlockFromName(ModObjects.hopBlock_Grc_Ho);
        	boolean hopLeavesSupported = hopLeavesBlock != null;
        	for (int[] uvw : new int[][]{
        		{3,4,10}, {5,4,10}, {7,4,10}, {9,4,10}, 
        		{3,4,6}, {5,4,6}, {7,4,6}, {9,4,6}, 
        		{3,4,2}, {5,4,2}, {7,4,2}, {9,4,2}, 
        		
        		{3,3,10}, {5,3,10}, {7,3,10}, {9,3,10}, 
        		{3,3,6}, {5,3,6}, {7,3,6}, {9,3,6}, 
        		{3,3,2}, {5,3,2}, {7,3,2}, {9,3,2}, 
        		
        		{3,2,10}, {5,2,10}, {7,2,10}, {9,2,10}, 
        		{3,2,6}, {5,2,6}, {7,2,6}, {9,2,6}, 
        		{3,2,2}, {5,2,2}, {7,2,2}, {9,2,2}, 
        		})
            {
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
        		// Hop leaves
        		this.placeBlockAtCurrentPosition(world, 
        				hopLeavesSupported ? hopLeavesBlock : Blocks.leaves, hopLeavesSupported ? randomFromXYZ.nextInt(4)==0? 2:3 : 3+4, // +4 for sheared
								uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Farmland underneath
        	for (int[] uvw : new int[][]{
        		{3,1,10}, {5,1,10}, {7,1,10}, {9,1,10}, 
        		{3,1,6}, {5,1,6}, {7,1,6}, {9,1,6}, 
        		{3,1,2}, {5,1,2}, {7,1,2}, {9,1,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, hopLeavesSupported ? Blocks.farmland : Blocks.grass, hopLeavesSupported ? 7 : 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{4,1,10}, {6,1,10}, {8,1,10}, 
            	{4,1,6}, {6,1,6}, {8,1,6}, 
            	{4,1,2}, {6,1,2}, {8,1,2}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Mossify
    		this.mossify_high(world);
            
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
	
	
	
	// --- Grove Tavern --- //
	// designed by Gwafu and AstroTibs
	
	public static class GroveTavern extends StructureVillageVN.VNComponent
	{
		private int vanillaVillagerProfession = -1;
		
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                ",
    			"      FFF       ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF  ",
    			"      FFF       ",
    			"      FFF       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public GroveTavern() {}

		public GroveTavern(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
            int randomDefault = random.nextInt(3);
            this.vanillaVillagerProfession = randomDefault == 0 ? 0 : randomDefault == 1 ? 2 : 4;
		}
		
        public static GroveTavern buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveTavern(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    			// Floor
    			{6,0,9, 8,0,9}, 
    			{2,0,2, 13,0,7}, {2,0,8, 6,0,8}, {8,0,8, 13,0,8}, 
    			{7,0,1, 7,0,1}, 
    			// Chimney
    			{6,1,7, 6,2,7}, {8,1,7, 8,2,7}, 
    			{5,1,8, 6,4,8}, {8,1,8, 9,4,8}, 
    			{6,1,9, 8,3,9}, 
    			{7,4,9, 7,8,9}, {6,5,8, 6,8,8}, {8,5,8, 8,8,8}, {7,4,7, 7,8,7}, 
    			{5,4,8, 5,4,8}, {9,4,8, 9,4,8}, 
    			{5,5,7, 6,5,7}, {8,5,7, 9,5,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3+8, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabUpperBlock = (Block)blockObject[0]; int biomeCobblestoneSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			// Fireplace
    			{7,3,7}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestoneSlabTop = FunctionsVN.addSingleCoordinate(biomeCobblestoneSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvw, biomeCobblestoneSlabUpperMeta);
    		}
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Chimney
            	{5,1,7, 0}, {6,3,7, 0}, {8,3,7, 1}, {9,1,7, 1}, 
            	// Front Stairs
            	{6,0,1, 0}, {8,0,1, 1}, 
            	{6,0,0, 3}, {7,0,0, 3}, {8,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
    		

    		// Stained Terracotta, or Concrete if white
        	Block concreteOrTerracottaBlock = Blocks.stained_hardened_clay; int concreteOrTerracottaMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteOrTerracottaMeta==0 && tryConcrete != null) {concreteOrTerracottaBlock = (Block) tryConcrete[0]; concreteOrTerracottaMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{3,1,8, 4,3,8}, 
            	{10,3,8, 12,3,8}, 
            	{10,1,8, 12,1,8}, 
            	// Left wall
            	{2,5,4, 2,5,6}, 
            	{2,4,3, 2,4,3}, {2,4,7, 2,4,7}, 
            	{2,3,3, 2,3,7}, 
            	{2,1,3, 2,1,7}, 
            	// Right wall
            	{13,5,4, 13,5,6}, 
            	{13,4,3, 13,4,3}, {13,4,7, 13,4,7}, 
            	{13,1,3, 13,3,7}, 
            	// Front wall
            	{3,3,2, 5,3,2}, {9,3,2, 12,3,2}, 
            	{3,1,2, 5,1,2}, {9,1,2, 12,1,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteOrTerracottaBlock, concreteOrTerracottaMeta, concreteOrTerracottaBlock, concreteOrTerracottaMeta, false);	
    		}
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Barrel counter
            	{12,1,3, 12,1,7}, 
            	// Ceiling
            	{3,4,3, 12,4,3}, {3,5,4, 12,5,4}, {3,5,6, 12,5,6}, {3,4,7, 6,4,7}, {8,4,7, 12,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Wooden slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling beam
            	{10,3,3, 10,3,7}, 
            	// Brewery area
            	{12,2,3, 12,2,3}, {12,2,5, 12,2,5}, {12,2,7, 12,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Ceiling beam
        		{4,5,5, 4,5,5}, {7,5,5, 7,5,5}, {10,5,5, 10,5,5}, 
        		// Brewing section
        		{10,4,4, 10,4,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{2,4,8, 4,4,8, 2}, {10,4,8, 13,4,8, 2}, 
        		{2,5,7, 4,5,7, 2}, {10,5,7, 13,5,7, 2}, 
        		{2,6,6, 13,6,6, 2}, 
        		{2,6,4, 13,6,4, 3}, 
        		{2,5,3, 13,5,3, 3}, 
        		{2,4,2, 13,4,2, 3}, 
        		// Roof trim
        		{1,3,2, 1,3,2, 2+4}, {1,4,3, 1,4,3, 2+4}, {1,5,4, 1,5,4, 2+4}, {1,5,6, 1,5,6, 3+4}, {1,4,7, 1,4,7, 3+4}, {1,3,8, 1,3,8, 3+4}, 
        		{14,3,2, 14,3,2, 2+4}, {14,4,3, 14,4,3, 2+4}, {14,5,4, 14,5,4, 2+4}, {14,5,6, 14,5,6, 3+4}, {14,4,7, 14,4,7, 3+4}, {14,3,8, 14,3,8, 3+4}, 
        		// Seats
        		{4,1,3, 5,1,3, 2}, {4,1,5, 5,1,5, 3}, 
        		// Brewery counters
        		{10,1,3, 10,1,5, 0+4}, {10,1,7, 11,1,7, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		{1,3,9, 5,3,9}, {9,3,9, 14,3,9}, 
        		{1,3,2, 1,3,8}, {14,3,2, 14,3,8}, 
        		{1,3,1, 5,3,1}, {9,3,1, 14,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{0,7,5, 0+4}, {1,7,5, 1}, {14,7,5, 0}, {15,7,5, 1+4}, 
    			
    			{1,6,6, 2}, {14,6,6, 2}, 
    			{1,6,5, 0+4}, {14,6,5, 1+4}, 
    			{1,6,4, 3}, {14,6,4, 3}, 
    			
    			{1,5,7, 2}, {14,5,7, 2}, 
    			{1,5,6, 3+4}, {14,5,6, 3+4}, 
    			{1,5,4, 2+4}, {14,5,4, 2+4}, 
    			{1,5,3, 3}, {14,5,3, 3}, 
    			
    			{1,4,8, 2}, {14,4,8, 2}, 
    			{1,4,7, 3+4}, {14,4,7, 3+4}, 
    			{1,4,3, 2+4}, {14,4,3, 2+4}, 
    			{1,4,2, 3}, {14,4,2, 3}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
        	
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{1,3,10}, {14,3,10}, 
    			{0,3,9}, {15,3,9}, 
    			{0,3,1}, {6,3,1}, {8,3,1}, {15,3,1}, 
    			{1,3,0}, {6,3,0}, {8,3,0}, {14,3,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{2,7,5, 13,7,5}, 
    			// Corners
    			{0,4,10, 0,4,10}, {2,3,10, 13,3,10}, {15,4,10, 15,4,10}, 
    			{0,3,2, 0,3,8}, {15,3,2, 15,3,8}, 
    			{0,4,0, 0,4,0}, {2,3,0, 5,3,0}, {7,4,0, 7,4,1}, {9,3,0, 13,3,0}, {15,4,0, 15,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,5, 1}, 
            	{12,3,4, 3}, {12,3,6, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	{10,1,6, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front
            	{7,1,2, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Iron bars
            for(int[] uvw : new int[][]{
            	{7,1,7}, 
            	{7,5,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.iron_bars, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Netherrack
            for(int[] uvw : new int[][]{
            	{7,0,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.netherrack, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Fire
            for(int[] uvw : new int[][]{
            	{7,1,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.fire, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{6,1,2, 6,3,2}, {8,1,2, 8,3,2}, 
            	// Corner beams
            	{2,1,8, 2,3,8}, {13,1,8, 13,3,8}, 
            	{2,1,2, 2,3,2}, {13,1,2, 13,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
            	// Front wall
            	{3,2,2}, {5,2,2}, {9,2,2}, {12,2,2}, 
            	// Back wall
            	{10,2,8}, {12,2,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Ceiling beam
            	{2,6,5, 13,6,5}, 
            	// Above front door
            	{7,3,2, 7,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Left wall
            	{2,4,4}, {2,4,6}, 
            	{2,2,3}, {2,2,7}, 
            	// Right wall
            	{13,4,4}, {13,4,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAlongBlock, biomeLogHorAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{4,2,2}, {10,2,2}, {11,2,2}, 
        		// Back windows
        		{11,2,8}, 
        		// Left windows
        		{2,4,5}, 
        		{2,2,4}, {2,2,5}, {2,2,6}, 
        		// Right windows
        		{13,4,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
    		
            
            // Table
            for (int[] uvwo : new int[][]{
    			// orientation (of replacement stairs) since non-vanilla pressure plates + fences aren't allowed without BugTorch:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = facing forward, away from you
    			// 3 = facing back towards you
            	{4,1,4, -2}, 
            	{5,1,4, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
        		}
            }
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				
    				{7,4,6, 2, 0}, // White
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
        	
        	
        	// Fermentation Barrels
    		Block fermentationBarrelBlock = ModObjects.chooseModBarrelBlock();
    		Block tryFermentationBarrel = Block.getBlockFromName(ModObjects.fermentationBarrel_Grc_Ce);
    		if (tryFermentationBarrel != null) {fermentationBarrelBlock = tryFermentationBarrel;}
    		boolean isChestType=(fermentationBarrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Side of building
    			{12,3,5, 3, 3, 0}, 
    			{12,2,6, 3, 3, 0}, {12,2,4, 3, 3, 0}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType)
    			{
    				if (uvwoor[5]==1) {continue;} // Don't place anything, to prevent three chest blocks from abutting one another
    				fermentationBarrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
    			}
    			this.placeBlockAtCurrentPosition(world, fermentationBarrelBlock, 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoor[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoor[4], this.coordBaseMode), 2);
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{11,1,3}, {11,1,4}, {11,1,5}, {11,1,6}, 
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
            	
            	// Default to farmer, priest, or butcher unless the brewer is detected
            	int profession = this.vanillaVillagerProfession;
            	int career = 1;
            	if (ModConfigs.growthcraftBrewerID != -1)
            	{
            		profession = ModConfigs.growthcraftBrewerID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftBrewerID == -1 ? this.vanillaVillagerProfession : ModConfigs.growthcraftBrewerID;}
	}
	
	
	// --- Grove Rice Field --- //
	// designed by THASSELHOFF

	public static class GroveRiceField extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                 ",
    			"      FFFFFF     ",
    			"     FFFFFFFF    ",
    			"   FFFFFFFFFFF   ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFF   ",
    			"  FFFFFFFFFFFF   ",
    			"   FFFFFFFFFFP   ",
    			"    FFFFFFFFPP   ",
    			"     FFFFFF PP   ",
    			"            PP   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+4+8; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 6;
    	private static final int DECREASE_MAX_W = 5;
    	
		public GroveRiceField() {}

		public GroveRiceField(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GroveRiceField buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveRiceField(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            			false, // I don't want piles obscuring the coarse dirt clue
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			{8,1,9, 8,3,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Back entrance
            	{3,1,14}, {4,1,14}, 
            	{3,1,13}, {4,1,13}, 
            	{5,2,12}, {6,2,12}, 
            	{5,2,11}, 
            	// Front entrance
			  	          {10,2,6}, 
			  	{9,2,5}, {10,2,5}, 
            	          {12,1,5}, 
            	{11,1,4}, {12,1,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Back entrance
            	          {4,2,14}, 
            	{3,2,13}, {4,2,13}, 
            	{5,3,12}, {6,3,12}, 
            	{5,3,11}, 
            	// Front entrance
			  	          {10,3,6}, 
			  	{9,3,5}, {10,3,5}, 
            	          {12,2,5}, 
            	{11,2,4}, {12,2,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{8,7,10, 8,7,10}, 
        		{7,7,9, 9,7,9}, 
        		{8,7,8, 8,7,8}, 
        		{8,4,9, 8,6,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{8,6,10}, 
        		{7,6,9}, {9,6,9}, 
        		{8,6,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Biome Topper
            for(int[] uvwuvw : new int[][]{
            	// Second level
            	{7,2,15, 10,2,15}, 
            	{6,2,14, 6,2,14}, {11,2,14, 11,2,14}, 
            	{5,2,13, 5,2,13}, {12,2,13, 12,2,13}, 
            	{4,2,12, 4,2,12}, 
            	{3,2,8, 3,2,11}, {13,2,8, 13,2,12}, 
            	{12,2,7, 12,2,7}, 
            	{4,2,5, 4,2,7}, {11,2,5, 11,2,6}, 
            	{5,2,4, 5,2,4}, {10,2,4, 10,2,4}, 
            	{6,2,3, 9,2,3}, 
            	// Third level
            	{7,3,12, 9,3,12}, 
            	{6,3,11, 6,3,11}, 
            	{5,3,9, 5,3,10}, {10,3,8, 10,3,11}, 
            	{6,3,7, 6,3,8}, {9,3,7, 9,3,7}, 
            	{7,3,6, 9,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTopBlock, biomeTopMeta, biomeTopBlock, biomeTopMeta, false);	
            }
            
            
            // Filler, for underneath the water
            for(int[] uvwuvw : new int[][]{
            	// Bottom ring
            	{13,0,7, 13,0,12}, 
            	{14,0,7, 14,0,12}, 
            	{13,0,13, 14,0,13}, 
            	{12,0,14, 13,0,14}, 
            	{11,0,15, 12,0,15}, 
            	{7,0,16, 11,0,16}, 
            	{6,0,15, 6,0,16}, 
            	{5,0,14, 5,0,15}, 
            	{2,0,7, 2,0,12}, {3,0,12, 3,0,12}, 
            	{3,0,5, 3,0,7}, 
            	{3,0,4, 4,0,4}, 
            	{4,0,3, 5,0,3}, {10,0,3, 11,0,3}, 
            	{5,0,2, 10,0,2}, 
            	// Second level
            	{7,0,15, 10,1,15}, 
            	{6,0,14, 11,1,14}, 
            	{5,0,13, 12,1,13}, 
            	{4,0,12, 13,1,12}, 
            	{3,0,8, 13,1,11}, 
            	{4,0,7, 12,1,7}, 
            	{4,0,5, 11,1,6}, 
            	{5,0,4, 10,1,4}, 
            	{6,0,3, 9,1,3}, 
            	// Third level
            	{7,2,12, 9,2,12}, 
            	{6,2,11, 10,2,11}, 
            	{5,2,9, 10,2,10}, 
            	{6,2,8, 10,2,8}, 
            	{6,2,7, 9,2,7}, 
            	{7,2,6, 9,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFillerBlock, biomeFillerMeta, biomeFillerBlock, biomeFillerMeta, false);	
            }
            
            
            // Water boundary
    		// This puts up a dirt/grass wall to keep in the water if it's not level with the surrounding ground
            for(int[] uwuwvs : new int[][]{ // u/w box corners, v height, and the side that is to be evaluated.
            	// Side - 0:forward (away from you), 1:rightward, 2:backward (toward you), 3: leftward
            	{6,17, 11,17, 1, 0}, 
            	{6,17, 6,17, 1, 3}, {11,17, 11,17, 1, 1}, 
            	
            	{5,16, 5,16, 1, 0}, {12,16, 12,16, 1, 0}, 
            	{5,16, 5,16, 1, 3}, {12,16, 12,16, 1, 1}, 

            	{3,15, 4,15, 1, 0}, {13,15, 13,15, 1, 0}, 
            	{3,15, 3,15, 1, 3}, {13,15, 13,15, 1, 1}, 
            	
            	{2,14, 2,14, 1, 0}, {14,14, 14,14, 1, 0}, 
            	{2,13, 2,14, 1, 3}, {14,14, 14,14, 1, 1}, 
            	
            	{1,12, 1,12, 1, 0}, {15,13, 15,13, 1, 0}, 
            	{1,7, 1,12, 1, 3}, {15,7, 15,13, 1, 1}, 
            	{1,7, 1,7, 1, 2}, {15,7, 15,7, 1, 2}, 
            	
            	{14,6, 14,6, 1, 2}, {14,6, 14,6, 1, 1}, 
            	
            	{2,4, 2,6, 1, 3}, {13,5, 13,5, 1, 1}, 
            	{2,4, 2,4, 1, 2}, 
            	
//            	{11,0, 13,0, 1, 2}, 
            	
            	{3,3, 3,3, 1, 3}, //{12,3, 12,3, 1, 1}, 
            	{3,3, 3,3, 1, 2}, //{12,3, 12,3, 1, 2}, 
            	
            	{4,2, 4,2, 1, 3}, //{11,2, 11,2, 1, 1}, 
            	{4,2, 4,2, 1, 2}, {11,2, 11,2, 1, 2}, 
            	
            	{11,0, 11,0, 1, 3},
            	
            	{5,1, 5,1, 1, 3}, {10,1, 10,1, 1, 1}, 
            	{5,1, 10,1, 1, 2}, 
    			})
    		{
            	int u_offset=0, w_offset=0;
            	int v = uwuwvs[4];
            	
            	switch(uwuwvs[5])
            	{
            	case 0: w_offset=1; break; // forward
            	case 1: u_offset=1; break; // rightward
            	case 2: w_offset=-1; break; // backward
            	case 3: u_offset=-1; break; // leftward
            	default:
            	}
            	
            	// Scan boundary and add containment if necessary
            	for (int u=uwuwvs[0]; u<=uwuwvs[2]; u++) {for (int w=uwuwvs[1]; w<=uwuwvs[3]; w++)
            	{
            		int x = this.getXWithOffset(u+u_offset, w+w_offset);
            		int y = this.getYWithOffset(v);
            		int z = this.getZWithOffset(u+u_offset, w+w_offset);
            		
            		// If space above bordering block is liquid, fill below with filler and cap with topper
            		if (world.getBlock(x, y+1, z).getMaterial().isLiquid())
            		{
            			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+u_offset, v, w+w_offset, structureBB);
            			this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+u_offset, v+1, w+w_offset, structureBB);
            		}
            		// If bordering block is air, fill below with filler and cap with topper
            		else if (world.isAirBlock(x, y, z))
            		{
            			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u+u_offset, v-1, w+w_offset, structureBB);
            			this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u+u_offset, v, w+w_offset, structureBB);
            		}
            	}}
    		}
            
            
            // Rice Paddies
            Block ricePaddyBlock = Blocks.farmland;
            Block cropBlock = Blocks.wheat;
            int wheatOrHCRiceOrGCRice = 0;
            
            Block tryRicePaddy = Block.getBlockFromName(ModObjects.ricePaddy_Grc_Ri);
            Block tryRiceCrop = Block.getBlockFromName(ModObjects.riceBlock_Grc_Ri);
            // Try to assign Growthcraft rice
            if (tryRicePaddy != null && tryRiceCrop != null)
            {
            	wheatOrHCRiceOrGCRice = 2;
            	ricePaddyBlock = tryRicePaddy;
            	cropBlock = tryRiceCrop;
            }
            // Try to assign Harvestcraft rice
            else
            {
            	tryRiceCrop = Block.getBlockFromName(ModObjects.cropRiceHC);
            	if (tryRiceCrop != null)
            	{
            		cropBlock = tryRiceCrop;
            		ricePaddyBlock = Blocks.water;
            		wheatOrHCRiceOrGCRice = 1;
            	}
            }
            for(int[] uvw : new int[][]{
            	// Bottom ring
            	{2,1,4}, {2,1,5}, {2,1,6}, 
            	{3,1,3}, 
            	{4,1,2}, 
            	{5,1,1}, {6,1,1}, {7,1,1}, {8,1,1}, {9,1,1}, {10,1,1}, 
            	{11,1,2}, 
            	{12,1,3}, 
            	{13,1,5}, {13,1,4}, 
            	{14,1,6}, 
            	{15,1,13}, {15,1,12}, {15,1,11}, {15,1,10}, {15,1,9}, {15,1,8}, {15,1,7}, 
            	{14,1,14}, 
            	{13,1,15}, 
            	{12,1,16}, 
            	{6,1,17}, {7,1,17}, {8,1,17}, {9,1,17}, {10,1,17}, {11,1,17}, 
            	{5,1,16}, 
            	{3,1,15}, {4,1,15}, 
            	{2,1,14}, {2,1,13}, 
            	{1,1,12}, {1,1,11}, {1,1,10}, {1,1,9}, {1,1,8}, {1,1,7}, 
            	// Second level
            	{11,2,7}, 
            	{12,2,12}, {12,2,11}, {12,2,10}, {12,2,9}, {12,2,8}, 
            	{11,2,13}, 
            	{7,2,14}, {8,2,14}, {9,2,14}, {10,2,14}, 
            	{6,2,13}, 
            	{4,2,8}, {4,2,9}, {4,2,10}, {4,2,11}, 
            	{5,2,5}, {5,2,6}, {5,2,7}, 
            	{6,2,4}, {7,2,4}, {8,2,4}, {9,2,4}, 
            	// Third level
            	{9,3,10}, {9,3,9}, {9,3,8}, 
            	{7,3,11}, {8,3,11}, {9,3,11}, 
            	{6,3,9}, {6,3,10}, 
            	{7,3,8}, 
            	{7,3,7}, {8,3,7}, 
            	})
            {
                CropAndSoilBlockstates cropstate = new CropAndSoilBlockstates(
                        cropBlock, random.nextBoolean() ? 6 : 7, // Crop and meta
                        ricePaddyBlock, wheatOrHCRiceOrGCRice==2 ? 6 + random.nextInt(2) : wheatOrHCRiceOrGCRice==1 ? 0 : 7, // Soil and meta
                        7, // Maximum crop growth meta
                        random);
                // Paddy
                this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), cropstate.getSoilMeta(), uvw[0], uvw[1], uvw[2], structureBB);
                // Crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
            
            
            // Water
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	// Bottom layer
            	{12,1,6, 13,1,6}, 
            	{13,1,7, 13,1,7}, 
            	{14,1,7, 14,1,12}, 
            	{13,1,13, 14,1,13}, 
            	{12,1,14, 13,1,14}, 
            	{11,1,15, 12,1,15}, 
            	{7,1,16, 11,1,16}, 
            	{6,1,15, 6,1,16}, 
            	{5,1,14, 5,1,15}, 
            	{2,1,7, 2,1,12}, {3,1,12, 3,1,12}, 
            	{3,1,5, 3,1,7}, 
            	{3,1,4, 4,1,4}, 
            	{4,1,3, 5,1,3}, {10,1,3, 11,1,3}, 
            	{5,1,2, 10,1,2}, 
            	// Second layer
            	{5,2,8, 5,2,8}, 
            	{6,2,6, 6,2,6}, 
            	{6,2,5, 8,2,5}, 
            	{10,2,7, 10,2,7}, 
            	{11,2,8, 11,2,12}, 
            	{10,2,12, 10,2,12}, 
            	{7,2,13, 10,2,13}, 
            	// Third layer
            	{7,3,10, 8,3,10}, 
            	{7,3,9, 7,3,9}, 
            	{8,3,8, 8,3,8}, 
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
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.09+randomFromXYZ.nextFloat()*0.02, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
        		}
            }
        	
            
            // Mossify
    		this.mossify_high(world);
            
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
	
	
	// --- Grove Apiary --- //
	// designed by THASSELHOFF
	
	public static class GroveApiary extends StructureVillageVN.VNComponent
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
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"   FFFFFFF   ",
    			"      FFF    ",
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
    	
		public GroveApiary() {}

		public GroveApiary(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GroveApiary buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveApiary(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Front Stairs
            	{6,0,0, 3}, {7,0,0, 3}, {8,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front porch
    			{3,0,1, 3,0,3}, 
    			{3,0,1, 9,0,3},  
    			{3,0,4, 3,0,9}, 
    			// Right wall
    			{9,0,4, 9,0,9}, 
    			// Back wall
    			{3,0,10, 4,0,10}, 
    			{6,0,10, 6,0,10}, {9,0,10, 9,0,10}, 
    			{7,0,10, 8,0,10}, 
    			{5,0,10, 5,0,10}, 
    			// Garden
    			{4,0,11, 6,0,12}, 
    			{0,0,10, 2,0,10}, {10,0,10, 12,0,10}, 
    			{0,0,11, 0,0,16}, {12,0,11, 12,0,16}, 
    			{1,0,16, 11,0,16}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Yellow terracotta
            for(int[] uvwuvw : new int[][]{
                // Front wall
                {5,5,3, 5,5,3}, {7,5,3, 7,5,3}, 
                {4,3,3, 8,3,3}, 
                {4,1,3, 6,1,3}, {8,1,3, 8,1,3}, 
                // Left wall
                {3,3,4, 3,3,9},
                {3,1,4, 3,1,9}, 
                // Right wall
                {9,3,4, 9,3,9}, 
                {9,1,4, 9,1,9}, 
                // Back wall
                {5,5,10, 5,5,10}, {7,5,10, 7,5,10}, 
                {4,3,10, 8,3,10}, 
                
                {4,1,10, 4,1,10}, 
                {6,1,10, 6,1,10}, 
                
                {7,1,10, 8,1,10}, 
                {5,1,10, 5,1,10}, 
                })
            {
                this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stained_hardened_clay, 4, Blocks.stained_hardened_clay, 4, false); 
            }
            
            
            // Brown terracotta
            for(int[] uvwuvw : new int[][]{
                // Front wall
                {4,2,3, 4,2,3}, {6,2,3, 6,2,3}, 
                {8,2,3, 8,2,3}, 
                // Left wall
                {3,2,3, 3,2,4}, {3,2,6, 3,2,7}, {3,2,9, 3,2,9}, 
                // Right wall
                {9,2,3, 9,2,4}, {9,2,6, 9,2,7}, {9,2,9, 9,2,9}, 
                // Back wall
                {4,2,10, 4,2,10}, 
                {6,2,10, 6,2,10}, {8,2,10, 8,2,10}, 
                })
            {
                this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stained_hardened_clay, 12, Blocks.stained_hardened_clay, 12, false); 
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Front porch
        		{3,1,1, 3,1,2}, {4,1,1, 5,1,1}, {9,1,1, 9,1,2}, 
        		// Back garden
        		{4,1,11, 4,1,11}, {6,1,11, 6,1,11}, 
        		{0,1,10, 2,1,10}, {10,1,10, 12,1,10}, 
    			{0,1,11, 0,1,16}, {12,1,11, 12,1,16}, 
    			{1,1,16, 11,1,16}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{6,6,4, 6,6,9}, 
            	// Floor
            	{4,0,4, 8,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Corner beams
            	{3,1,10, 3,3,10}, {9,1,10, 9,3,10}, 
            	{3,1,3, 3,3,3}, {9,1,3, 9,3,3}, 
            	// In the front and rear walls
            	{6,5,10, 6,6,10}, 
            	{6,5,3, 6,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{4,4,3, 8,4,3}, 
            	{4,4,10, 8,4,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{4,5,2, 4,5,11, 0},  
        		{5,6,2, 5,6,11, 0},  
        		{7,6,2, 7,6,11, 1},  
        		{8,5,2, 8,5,11, 1},  
        		
    			// Front trim
        		{5,5,2, 5,5,2, 1+4}, {6,6,2, 6,6,2, 3+4}, {7,5,2, 7,5,2, 0+4}, 
        		
        		// Rear trim
        		{5,5,11, 5,5,11, 1+4}, {6,6,11, 6,6,11, 2+4}, {7,5,11, 7,5,11, 0+4}, 
        		
        		// Roof horns
        		{6,7,12, 6,7,12, 2+4}, 
        		{6,7,1, 6,7,1, 3+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Behind roof horns
        		{6,7,11, 6,7,11}, 
        		{6,7,2, 6,7,2}, 
        		// Roof rim
        		{3,4,11, 9,4,11}, 
        		{3,4,3, 3,4,10}, {9,4,3, 9,4,10}, 
        		{3,4,2, 9,4,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof trim
    			{3,4,12, 4,4,12}, {8,4,12, 9,4,12}, 
    			{2,4,11, 2,4,11}, {10,4,11, 10,4,11}, 
    			{2,4,2, 2,4,2}, {10,4,2, 10,4,2}, 
    			{3,4,1, 4,4,1}, {8,4,1, 9,4,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{6,7,3, 6,7,10}, 
    			// Roof trim
    			{5,4,12, 7,4,12}, 
    			{2,4,3, 2,4,10}, {10,4,3, 10,4,10}, 
    			{5,4,1, 7,4,1}, 
    			// Corners
    			{2,5,12, 2,5,12}, {10,5,12, 10,5,12}, 
    			{2,5,1, 2,5,1}, {10,5,1, 10,5,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Counter
        		{7,1,6, 7,1,6, 2+4}, {7,1,9, 7,1,9, 3+4}, 
        		// Ceiling
        		{4,4,4, 4,4,9, 1+4}, 
        		{5,5,4, 5,5,9, 1+4}, 
        		{7,5,4, 7,5,9, 0+4}, 
        		{8,4,4, 8,4,9, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Counter
            	{7,1,7, 7,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Ceiling
        		{6,5,4, 6,5,9}, 
        		// Exterior roof posts
        		{2,3,10, 2,3,10}, {3,3,11, 3,3,11}, {9,3,11, 9,3,11}, {10,3,10, 10,3,10}, 
        		{2,3,3, 2,3,3}, {3,3,2, 3,3,2}, {9,3,2, 9,3,2}, {10,3,3, 10,3,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{6,4,5}, {6,4,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Front porch
            	{3,2,1}, {9,2,1}, 
            	// Garden
            	{4,2,11}, 
            	{0,2,10}, {12,2,10}, 
            	{0,2,16}, {12,2,16}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	
            	// Counter
            	{8,1,6, 1, 1, 0},  
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{4,1,4, 4,1,5}, {4,1,6, 4,3,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		{7,2,10}, 
        		{3,2,5}, 
        		{3,2,8}, 
        		{9,2,5}, 
        		{9,2,8}, 
        		{5,2,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Front
            	{7,1,3, 0, 1, 0}, 
            	// Back
            	{5,1,10, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
        	// Flower pots
        	for(int[] uvwm : new int[][]{
        		// To be used as the base of the fake decorative trees
        		{4,1,9, 10}, {8,1,4, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Podzol
            for(int[] uvwuvw : new int[][]{
            	{7,0,11, 8,0,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.dirt, 2, Blocks.grass, 0, false);	
            }
            
            
        	// Make a custom tree
            
            // Tree Log
        	int yardTreeID = random.nextInt(6);
        	Block yardTreeBlock = yardTreeID <= 3 ? Blocks.log : Blocks.log2;
        	int yardTreeMeta = yardTreeID%4;
            for(int[] uvwuvw : new int[][]{
            	{10,1,14, 10,6,14}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5],
            			yardTreeBlock, yardTreeMeta, yardTreeBlock, yardTreeMeta, false);
            }
            // Leaves
        	for (int[] uvwuvws : new int[][]{ // Put 0 as the index 7 value if unsheared, 4 if sheared
        		// On the yard tree
        		{9,4,16, 12,5,16, yardTreeID, 0}, 
        		{8,4,15, 12,5,15, yardTreeID, 0}, {9,6,15, 10,6,15, yardTreeID, 0}, {10,7,15, 10,7,15, yardTreeID, 0}, 
        		{8,4,14, 9,5,14, yardTreeID, 0}, {9,6,14, 9,7,14, yardTreeID, 0}, {10,7,14, 10,7,14, yardTreeID, 0}, {11,6,14, 11,7,14, yardTreeID, 0}, {11,4,14, 12,5,14, yardTreeID, 0}, 
        		{8,4,13, 12,5,13, yardTreeID, 0}, {10,6,13, 11,6,13, yardTreeID, 0}, {10,7,13, 10,7,13, yardTreeID, 0}, 
        		
        		{10,4,12, 11,4,12, yardTreeID, 0}, {11,5,12, 12,5,12, yardTreeID, 0}, 
        		
        		// Interior decor
        		{4,2,9, 4,3,9, 0, 4}, // Oak
        		{8,2,4, 8,3,4, 0, 4}, // Oak
        		// Back bushes
        		{7,1,11, 8,1,11, 2, 4}, // Birch
        		})
            {
        		Block leafBlock = uvwuvws[6] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwuvws[6]%4 + uvwuvws[7];
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvws[0], uvwuvws[1], uvwuvws[2], uvwuvws[3], uvwuvws[4], uvwuvws[5], leafBlock, leafMeta, leafBlock, leafMeta, false);
            }
        	
            
            // Beehive
            Block beeHive = Block.getBlockFromName(ModObjects.beeHive_Grc_Be);
            if (beeHive != null)
            {
            	for(int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{9,3,14, 3}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, beeHive, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                    world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
                }
            }
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{1,0,11, 3,0,12}, {7,0,12, 8,0,12}, {9,0,11, 11,0,12}, 
            	{1,0,13, 11,0,13}, 
            	{1,0,14, 9,0,14}, {11,0,14, 11,0,14}, 
            	{1,0,15, 11,0,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Flowers
        	Block flowerblock; int flowermeta;
            for (int[] uvw : new int[][]{
            	{1,1,15}, {2,1,15}, {3,1,15}, {4,1,15}, {5,1,15}, {6,1,15}, {7,1,15}, {8,1,15}, {9,1,15}, {10,1,15}, {11,1,15}, 
            	{1,1,14}, {2,1,14}, {3,1,14}, {4,1,14}, {5,1,14}, {6,1,14}, {7,1,14}, {8,1,14}, {9,1,14},            {11,1,14}, 
            	{1,1,13}, {2,1,13}, {3,1,13}, {4,1,13}, {5,1,13}, {6,1,13}, {7,1,13},           {9,1,13}, {10,1,13}, {11,1,13}, 
            	{1,1,12}, {2,1,12}, {3,1,12},                               {7,1,12}, {8,1,12}, {9,1,12}, {10,1,12}, {11,1,12}, 
            	{1,1,11}, {2,1,11}, {3,1,11},                                                   {9,1,11}, {10,1,11}, {11,1,11}, 
        		})
            {
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// -1 is nothing
            	// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	if (flowerindex==-1) {continue;}
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Bee Box
            Block beeBoxBlock = null; int beeBoxMeta = 0;
            Object[] beeBoxObject = ModObjects.chooseModBeeBoxBlockObject(this.materialType.woodMeta);
            if (beeBoxObject!=null) {beeBoxBlock = (Block)beeBoxObject[0]; beeBoxMeta = (Integer)beeBoxObject[1];}
            for(int[] uvw : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{8,1,13, 3}, 
            	})
            {
            	if (beeBoxBlock!=null)
            	{
            		this.placeBlockAtCurrentPosition(world, beeBoxBlock, beeBoxMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	}
        		else // Flowers when there are no bee boxes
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
            }
            
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.GC_APIARIST);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{8,1,9, 2}, 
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
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{8,1,7}, {8,1,8}, 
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
            	
            	// Default to farmer unless the apiarist is detected
            	int profession = 0;
            	int career = 1;
            	if (ModConfigs.growthcraftApiariastID != -1)
            	{
            		profession = ModConfigs.growthcraftApiariastID;
            		career = 0;
            	}
            	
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
        protected int getVillagerType (int number) {return ModConfigs.growthcraftApiariastID == -1 ? 0 : ModConfigs.growthcraftApiariastID;}
	}
}
