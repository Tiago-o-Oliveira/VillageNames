package astrotibs.villagenames.village.modstructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

import astrotibs.villagenames.banner.TileEntityBanner;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModConfigs;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.biomestructures.BlueprintData;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.block.Block;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraftforge.common.ChestGenHooks;

public class ImmersiveEngineering {

	private static final float COKE_BRICK_DROPOUT_CHANCE = 0.25F;

	
	// --- Plains Engineer's House --- //
	// designed by BluSunrize, AstroTibs, and THASSELHOFF

	public static class PlainsEngineersHouse extends StructureVillageVN.VNComponent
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
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			"    F      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsEngineersHouse() {}

		public PlainsEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{10,0,1}, 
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
            	{4,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Back porch
    			{1,0,9, 9,0,14}, 
    			// Foundation
    			{1,0,8, 2,0,8}, {4,0,8, 9,0,8}, 
    			{1,0,4, 1,0,7}, {9,0,4, 9,0,7}, 
    			{1,0,3, 3,0,3}, {5,0,3, 9,0,3}, 
    			// Front porch 
    			{1,0,1, 5,0,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{5,8,8, 5,8,8}, 
            	{3,7,8, 7,7,8}, 
            	{2,6,8, 2,6,8}, {5,6,8, 5,6,8}, {8,6,8, 8,6,8}, 
            	{2,5,8, 8,5,8}, 
            	{2,3,8, 8,3,8}, 
            	{2,1,8, 2,2,8}, {4,1,8, 4,2,8}, 
            	{6,2,8, 8,2,8}, 
            	{5,1,8, 8,1,8}, 
            	// Right wall
            	{9,6,4, 9,6,4}, {9,6,7, 9,6,7}, 
            	{9,5,4, 9,5,7}, 
            	{9,3,4, 9,3,7}, 
            	{9,2,4, 9,2,4}, {9,2,7, 9,2,7}, 
            	{9,1,4, 9,1,7}, 
            	// Left wall
            	{6,5,4, 6,7,4}, 
            	{1,5,6, 1,5,7}, 
            	{1,3,4, 1,3,7}, 
            	{1,2,4, 1,2,4}, {1,2,7, 1,2,7}, 
            	{1,1,4, 1,1,7}, 
            	// Front wall
            	{2,5,5, 2,6,5}, {3,7,5, 4,7,5}, {5,5,5, 5,8,5}, {7,5,3, 8,5,3}, {7,7,3, 7,7,3}, 
            	{2,3,3, 8,3,3}, 
            	{2,1,3, 3,1,3}, {3,2,3, 3,2,3}, {5,1,3, 8,1,3}, {5,2,3, 5,2,3}, {7,2,3, 7,2,3}, 
            	{5,8,5, 5,8,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Back porch
            	{1,1,9, 1,1,14}, {2,1,14, 8,1,14}, {9,1,9, 9,1,14}, 
            	// Balcony
            	{1,5,4, 1,5,4}, {1,5,3, 5,5,3}, 
            	// Front porch
            	{1,1,2, 1,1,2}, {5,1,1, 5,1,2}, 
            	{1,1,1, 3,1,1}, 
            	// Interior pole
            	{7,1,6, 7,5,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
    		
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 12, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabUpperBlock = (Block)blockObject[0]; int biomeBrickSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{0,6,2, 0,6,9}, {5,8,3, 5,8,3}, {10,6,2, 10,6,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, false);	
    		}
    		
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{9,7,2, 9,7,9}, 
    			{7,8,2, 7,8,9}, 
    			{5,9,2, 5,9,9}, 
    			{3,8,2, 3,8,2}, {3,8,5, 3,8,9}, 
    			{1,7,2, 1,7,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Central platform
    			{2,7,2, 2,7,2, 0}, {2,7,5, 2,7,9, 0}, 
    			{4,8,2, 4,8,2, 0}, {4,8,5, 4,8,9, 0}, 
    			{6,8,2, 6,8,3, 1}, {6,8,5, 6,8,9, 1}, 
    			{8,7,2, 8,7,9, 1}, 
    			{5,8,4, 5,8,4, 3+4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					false);	
    		}
    		
    		
    		// Brick Blocks
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_block, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickBlock = (Block)blockObject[0]; int biomeBrickMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Chimney
        		{6,8,4, 6,10,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickBlock, biomeBrickMeta, biomeBrickBlock, biomeBrickMeta, false);	
    		}
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Front porch
				{1,2,1, 0}, {5,2,1, 0}, 
				// Balcony
				{1,6,3, 0}, {5,6,3, 0}, 
				// Downstairs
				{3,3,4, 1}, {5,3,4, 1}, 
				// Upstairs
				{7,6,6, 0}, 
				{5,8,6, 1}, {5,8,7, 1}, 
				// Back porch
				{1,2,14, 0}, {4,2,14, 0}, {6,2,14, 0}, {9,2,14, 0}, 
				{1,2,11, 0},                           {9,2,11, 0}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
	    	
    		
			// Coke Oven
			Block cokeBrickBlock = Blocks.stonebrick;
            int cokeBrickMeta = 0;
            trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
            boolean cokeBrickValid = trymodblock != null;
            if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
            
            for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
                {6,1,11}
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
                
                for (int u=-1; u<=1; u++) {
                    for (int w=-1; w<=1; w++) {
                        float columnHeightRandom = randomFromXYZ.nextFloat();
                        int columnHeight = 0;
                        if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
                        {
                            columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
                            this.fillWithMetadataBlocks(world, structureBB,
                                    uvw[0]+u, uvw[1], uvw[2]+w,
                                    uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
                                    cokeBrickBlock, cokeBrickMeta,
                                    cokeBrickBlock, cokeBrickMeta, false);
                            this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
                        }
                    }
                }
            }
			
        	
            // Treated Wood Packaged Planks which default to Logs (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block treatedPackagedPlankBlock = (Block)blockObject[0]; int treatedPackagedPlankMeta = (Integer)blockObject[1];
    		Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
    		boolean usingIETreatedWoodPlanks = tryIETreatedWood != null;
			if (usingIETreatedWoodPlanks) {treatedPackagedPlankBlock = tryIETreatedWood; treatedPackagedPlankMeta = 2;} // Meta 2 for Treated Packaged Planks
            for(int[] uvwuvw : new int[][]{
            	// Downstairs Frame
            	{1,1,8, 1,3,8}, {9,1,8, 9,3,8}, 
            	{1,1,3, 1,3,3}, {9,1,3, 9,3,3},
            	// Upstairs Frame
            	{1,5,8, 1,6,8}, {9,5,8, 9,6,8}, 
            	{1,5,5, 1,6,5}, {6,5,3, 6,7,3}, {9,5,3, 9,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPackagedPlankBlock, treatedPackagedPlankMeta, treatedPackagedPlankBlock, treatedPackagedPlankMeta, false);	
            }
    		
    		
    		// Treated Wood Vertical Planks which default to Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block treatedVerticalPlankToLogHorAcrossBlock = (Block)blockObject[0]; int treatedVerticalPlankToLogHorAcrossMeta = (Integer)blockObject[1];
			if (usingIETreatedWoodPlanks) {treatedVerticalPlankToLogHorAcrossBlock = tryIETreatedWood; treatedVerticalPlankToLogHorAcrossMeta = 1;} // Meta 1 for Treated Vertical Planks
    		for(int[] uvwuvw : new int[][]{
    			// Frame
    			{1,4,8, 9,4,8}, 
    			{1,4,3, 9,4,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedVerticalPlankToLogHorAcrossBlock, treatedVerticalPlankToLogHorAcrossMeta, treatedVerticalPlankToLogHorAcrossBlock, treatedVerticalPlankToLogHorAcrossMeta, false);	
    		}
            
            
            // Treated Wood Vertical Planks which default to Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block treatedVerticalPlankToLogHorAlongBlock = (Block)blockObject[0]; int treatedVerticalPlankToLogHorAlongMeta = (Integer)blockObject[1];
    		if (usingIETreatedWoodPlanks) {treatedVerticalPlankToLogHorAlongBlock = tryIETreatedWood; treatedVerticalPlankToLogHorAlongMeta = 1;} // Meta 1 for Treated Vertical Planks
            for(int[] uvwuvw : new int[][]{
            	// Frame
            	{1,4,4, 1,4,7}, {9,4,4, 9,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedVerticalPlankToLogHorAlongBlock, treatedVerticalPlankToLogHorAlongMeta, treatedVerticalPlankToLogHorAlongBlock, treatedVerticalPlankToLogHorAlongMeta, false);	
            }
            
            
            // Treated Planks
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
			if (usingIETreatedWoodPlanks) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	// Upstairs
            	{2,4,7, 4,4,7}, 
            	{2,4,6, 6,4,6}, 
            	{2,4,4, 8,4,5}, 
            	// Stairwell
            	{8,1,7, 8,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Desk
        		{2,1,5, 1+4}, {2,1,6, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Treated wood stairs
            Block treatedWoodenStairsBlock = biomeWoodStairsBlock;
            trymodblock = Block.getBlockFromName(ModObjects.woodenStairs_IE);
			if (trymodblock != null) {treatedWoodenStairsBlock = trymodblock;} // Meta 0 for Treated Horizontal Planks
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Stairwell
        		{8,1,6, 3}, {7,2,7, 1}, {6,3,7, 1}, {5,4,7, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, treatedWoodenStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB); 
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{2,5,6}, {2,5,7}, 
        		{7,5,4}, {8,5,4}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		// Upstairs
        		{7,6,3}, {8,6,3}, 
        		// Downstairs
        		{3,6,8}, {4,6,8}, {6,6,8}, {7,6,8}, 
        		{5,2,8}, 
        		{1,6,6}, {1,6,7}, {9,6,5}, {9,6,6}, 
        		{1,2,5}, {1,2,6}, {9,2,5}, {9,2,6}, 
        		{2,2,3}, {6,2,3}, {8,2,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Glass Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Front windows
        		{2,7,3, 2,7,4}, {3,8,3, 4,8,4}, 
            	})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.glass, 0, Blocks.glass, 0, false);	
            }
            
            
            // Wool
            Block woolBlock = Blocks.wool; int woolMeta = (GeneralConfig.useVillageColors ? this.townColor3 : 13); // Green
            for (int[] uvwuvw : new int[][]{
            	{3,0,8, 3,0,8}, 
            	{2,0,4, 8,0,7}, 
            	{4,0,3, 4,0,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], woolBlock, woolMeta, woolBlock, woolMeta, false);
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		{3,5,7, 4,5,7, (GeneralConfig.useVillageColors ? this.townColor3 : 13)}, // Green
        		{3,5,6, 6,5,6, (GeneralConfig.useVillageColors ? this.townColor3 : 13)}, // Green
        		{6,5,5, 8,5,5, (GeneralConfig.useVillageColors ? this.townColor3 : 13)}, // Green
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Front
            	{4,1,3, 2, 1, 1}, 
            	// Balcony
            	{3,5,5, 2, 1, 1}, {4,5,5, 2, 1, 0}, 
            	// Back
            	{3,1,8, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Front of building
    			{6,0,1, 1, -1, 0}, 
    			{8,0,2, 2, -1, 0}, 
    			// Interior
    			{2,1,4, 1, 1, 0}, 
    			// Back porch
    			{3,1,12, 2, -1, 0}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
            boolean clampIsOnTheRight = true; // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{5,1,7, 2, clampIsOnTheRight ? 0: 1}, // Left half
            	{6,1,7, 2, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
    		
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{2,1,7}, {3,1,7}, {4,1,7},
            		         {3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, 
            		         {3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, 
            		         {3,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4}, {8,1,4}, 
            		// Stairs
            		{8,2,6}, {8,2,7}, {7,3,7}, {6,4,7}, {5,5,7}, 
            		// Upstairs
            		{3,5,7}, {4,5,7}, 
            		{3,5,6}, {4,5,6}, {5,5,6}, {6,5,6}, 
            		                           {6,5,5}, {7,5,5}, {8,5,5}, 
            		// Balcony
            		{2,5,3}, {3,5,3}, {4,5,3}, {5,5,3}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{4,3,3, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
	
	
	// --- Desert Engineer's House --- //
	// designed by THASSELHOFF
	
	public static class DesertEngineersHouse extends StructureVillageVN.VNComponent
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
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
    			" FFFFFFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertEngineersHouse() {}

		public DesertEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		// Foundation
        		{1,0,3, 1,0,7}, {9,0,3, 9,0,7}, 
        		{1,0,2, 4,0,2}, {6,0,2, 9,0,2}, 
        		// Back porch
        		{1,0,8, 9,0,14}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandstoneBlock, biomeSandstoneMeta, biomeSandstoneBlock, biomeSandstoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeSandstoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
            // Cut Sandstone which defaults to Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		// If it winds up being a log, switch it to Treated Packaged Planks
        	if (biomeLogVertBlock == Blocks.log || biomeLogVertBlock == Blocks.log2)
    		{
    			Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
        		boolean usingIETreatedWoodPlanks = tryIETreatedWood != null;
    			if (usingIETreatedWoodPlanks) {biomeLogVertBlock = tryIETreatedWood; biomeLogVertMeta = 2;} // Meta 2 for Treated Packaged Planks
    		}
        	for(int[] uvwuvw : new int[][]{
        		// Corner poles
        		{1,1,8, 1,7,8}, {9,1,8, 9,7,8}, 
        		{1,1,2, 1,7,2}, {9,1,2, 9,7,2}, 
        		// Roof
        		{3,7,8, 3,7,8}, {5,7,8, 5,7,8}, {7,7,8, 7,7,8}, 
        		{1,7,6, 1,7,6}, {9,7,6, 9,7,6}, 
        		{1,7,4, 1,7,4}, {9,7,4, 9,7,4}, 
        		{3,7,2, 3,7,2}, {5,7,2, 5,7,2}, {7,7,2, 7,7,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
        	
        	// Smooth Sandstone, part 1
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Upstairs "belt" so that lanterns can be placed
        		{2,4,2, 5,4,2}, {8,4,2, 8,4,2}, 
        		{1,4,3, 1,4,7}, 
        		{2,4,8, 2,4,8}, {4,4,8, 8,4,8}, 
        		{9,4,3, 9,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		// Downstairs
            	{7,1,7}, {8,1,7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Front porch
            	{1,1,0, 1,2,0}, {4,1,0, 4,2,0}, {6,1,0, 6,2,0}, {9,1,0, 9,2,0}, 
            	// Balcony
            	{1,4,0, 1,4,1}, {2,4,0, 8,4,0}, {9,4,0, 9,4,1}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{1,2,1, 2}, {9,2,1, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Front balcony
				{1,5,0, 0}, {4,5,0, 0}, {6,5,0, 0}, {9,5,0, 0}, 
				// Downstairs
				{2,2,3, 0}, {8,2,7, 0}, 
				// Upstairs
				{1,5,4, 0}, {4,5,2, 0}, {7,5,8, 0}, {9,5,4, 0}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
            
            
            // Treated Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
            Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
			if (tryIETreatedWood != null) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	// Entryway
            	{5,0,2, 5,0,2}, 
            	{2,0,1, 8,0,1}, 
            	{1,0,0, 1,0,0}, {4,0,0, 4,0,0}, {6,0,0, 6,0,0}, {9,0,0, 9,0,0}, 
            	// Balcony
            	{1,3,0, 1,3,0}, {4,3,0, 4,3,0}, {6,3,0, 6,3,0}, {9,3,0, 9,3,0}, 
            	// Back stairs
            	{3,3,9, 3,3,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
            
            
            // Treated Wood Slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block treatedWoodSlabUpperBlock = (Block)blockObject[0]; int treatedWoodSlabUpperMeta = (Integer)blockObject[1];
        	Block tryIEWoodenDecoration = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (tryIEWoodenDecoration != null) {treatedWoodSlabUpperBlock = tryIEWoodenDecoration; treatedWoodSlabUpperMeta = 3;} // Meta 3 for Treated Wood Slab (upper)
            for(int[] uvwuvw : new int[][]{
            	// Upstairs
            	{3,3,4, 8,3,7}, 
            	{2,3,3, 8,3,3}, 
            	// Balcony
            	{2,3,1, 8,3,1}, 
            	{5,3,0, 5,3,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedWoodSlabUpperBlock, treatedWoodSlabUpperMeta, treatedWoodSlabUpperBlock, treatedWoodSlabUpperMeta, false);	
            }
            
        	
            // Treated wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
            Block treatedWoodenStairsBlock = biomeWoodStairsBlock;
            trymodblock = Block.getBlockFromName(ModObjects.woodenStairs_IE);
			if (trymodblock != null) {treatedWoodenStairsBlock = trymodblock;} // Meta 0 for Treated Horizontal Planks
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Balcony
        		{1,3,1, 2+4}, {9,3,1, 2+4}, 
        		{2,3,0, 1+4}, {3,3,0, 0+4}, {7,3,0, 1+4}, {8,3,0, 0+4}, 
        		// Entry porch
        		{1,0,1, 0}, {9,0,1, 1}, 
        		{2,0,0, 3}, {3,0,0, 3}, {5,0,0, 3}, {7,0,0, 3}, {8,0,0, 3}, 
        		// Interior stairs
        		{2,1,6, 2}, {2,2,5, 2}, {2,3,4, 2}, 
        		{2,1,5, 3+4}, {2,2,4, 3+4}, {2,3,3, 3+4}, 
        		// Back stairs
        		{6,1,9, 1}, {5,2,9, 1}, {4,3,9, 1}, 
        		{5,1,9, 0+4}, {4,2,9, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, treatedWoodenStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB); 
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// u, v, w, orientation, isUpper, isVertical
            	
            	// Front windows
            	{3,5,1, 2, 1, 1}, {4,5,1, 2, 1, 1}, 
            	{3,2,1, 2, 1, 1}, {7,2,1, 2, 1, 1}, 
            	// Left windows
            	{0,5,4, 3, 1, 1}, {0,5,6, 3, 1, 1}, 
            	// Right windows
            	{10,5,4, 1, 1, 1}, {10,5,6, 1, 1, 1}, 
            	{10,2,4, 1, 1, 1}, {10,2,6, 1, 1, 1}, 
            	// Back windows
            	{7,5,9, 0, 1, 1}, {5,5,9, 0, 1, 1}, 
            	{7,2,9, 0, 1, 1}, 
            	// Upstairs railing
            	{3,4,4, 1, 0, 1}, {3,4,5, 1, 0, 1}, {3,4,6, 1, 0, 1}, {3,4,7, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Smooth Sandstone, part 2
        	for(int[] uvwuvw : new int[][]{
        		// Front wall
        		{2,3,2, 8,3,2}, 
        		{2,1,2, 4,1,2}, {2,2,2, 2,2,2}, {4,2,2, 4,2,2}, 
        		{6,1,2, 8,1,2}, {6,2,2, 6,2,2}, {8,2,2, 8,2,2}, 
        		{2,6,2, 8,6,2}, 
        		{2,5,2, 2,5,2}, {5,5,2, 5,5,2}, {8,5,2, 8,5,2}, 
        		// Left wall
        		{1,6,3, 1,6,7}, 
        		{1,5,3, 1,5,3}, {1,5,5, 1,5,5}, {1,5,7, 1,5,7}, 
        		{1,1,3, 1,3,7}, 
        		// Right wall
        		{9,6,3, 9,6,7}, 
        		{9,5,3, 9,5,3}, {9,5,5, 9,5,5}, {9,5,7, 9,5,7}, 
        		{9,3,3, 9,3,7}, 
        		{9,2,3, 9,2,3}, {9,2,5, 9,2,5}, {9,2,7, 9,2,7}, 
        		{9,1,3, 9,1,7}, 
        		// Back wall
        		{2,6,8, 8,6,8}, 
        		{2,5,8, 2,5,8}, {4,5,8, 4,5,8}, {6,5,8, 6,5,8}, {8,5,8, 8,5,8}, 
        		{2,3,8, 8,3,8}, 
        		{2,2,8, 2,2,8}, {4,2,8, 6,2,8}, {8,2,8, 8,2,8}, 
        		{2,1,8, 8,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
            
            
            // Wool
            Block woolBlock = Blocks.wool; int woolMeta = (GeneralConfig.useVillageColors ? this.townColor3 : 13); // Green
            for (int[] uvwuvw : new int[][]{
            	{2,0,3, 8,0,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], woolBlock, woolMeta, woolBlock, woolMeta, false);
            }
        	
        	
        	// Smooth Sandstone Slab (upper)
            Object[] tryObject = ModObjects.chooseModSmoothSandstoneSlab(true, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)tryObject[0], (Integer)tryObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabUpperBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabUpperMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{2,6,3, 8,6,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabUpperBlock, biomeSmoothSandstoneSlabUpperMeta, biomeSmoothSandstoneSlabUpperBlock, biomeSmoothSandstoneSlabUpperMeta, false);	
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
        		{2,7,8}, {4,7,8}, {6,7,8}, {8,7,8}, 
        		{1,7,7}, {9,7,7}, 
        		{1,7,5}, {9,7,5}, 
        		{1,7,3}, {9,7,3}, 
        		{2,7,2}, {4,7,2}, {6,7,2}, {8,7,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeCutSandstoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw, biomeCutSandstoneSlabLowerMeta);
            }
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwuvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Back wall
        		{2,6,9, 8,6,9, 0}, 
        		{2,3,9, 2,3,9, 0}, {5,3,9, 8,3,9, 0}, 
        		// Left
        		{0,6,3, 0,6,7, 3}, 
        		{0,3,3, 0,3,7, 3}, 
        		// Right
        		{10,6,3, 10,6,7, 1}, 
        		{10,3,3, 10,3,7, 1}, 
        		// Front wall
        		{2,6,1, 8,6,1, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), false);	
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// Front
            	{5,1,2, 2, 1, 0}, 
            	// Balcony
            	{6,4,2, 2, 1, 1}, {7,4,2, 2, 1, 0}, 
            	// Back
            	{3,4,8, 0, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Downstairs
    			{2,1,3, 1, 1, 0}, {8,1,3, 3, 3, 0}, {8,1,4, 3, 3, 0}, 
    			// Upstairs
    			{8,4,3, 3, 3, 0}, {8,4,6, 3, 3, 0}, {8,4,7, 3, 3, 0}, {7,4,7, 3, 3, 1}, 
    			{5,4,7, 2, 2, 0}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
            boolean clampIsOnTheRight = false; // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{5,1,7, 2, clampIsOnTheRight ? 0: 1}, // Left half
            	{6,1,7, 2, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = Blocks.stonebrick;
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{3,1,12}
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
				
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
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
            		{2,1,7}, {3,1,7}, {4,1,7}, 
   		                     {3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, {7,1,6}, {8,1,6}, 
            		         {3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, 
            		{2,1,4}, {3,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4}, 
            		         {3,1,3}, {4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, 
    		        // Stairs
    		        {2,2,6}, {2,3,5}, {2,4,4}, 
    		        // Upstairs
    		                 {3,4,7}, {4,4,7},          {6,4,7}, 
    		                 {3,4,6}, {4,4,6}, {5,4,6}, {6,4,6}, {7,4,6}, 
    		                 {3,4,5}, {4,4,5}, {5,4,5}, {6,4,5}, {7,4,5}, {8,4,5}, 
    		                 {3,4,4}, {4,4,4}, {5,4,4}, {6,4,4}, {7,4,4}, {8,4,4}, 
    		        {2,4,3}, {3,4,3}, {4,4,3}, {5,4,3}, {6,4,3}, {7,4,3}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{
                	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	// ItemOrientation
                	{4,2,2, 2, 0}, 
//                	{6,3,0, 2, 3}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                    	itemFrame.setItemRotation(uvwo[4]);
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
	
	
	// --- Taiga Engineer's House --- //
	// designed by THASSELHOFF
	
	public static class TaigaEngineersHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"                ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFF F   ",
    			"FFFFFFFFFFF     ",
    			"         F      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 13;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaEngineersHouse() {}

		public TaigaEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{14,0,1}, 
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
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front stair
        		{9,0,0, 9,0,0, 3}, 
        		// Roof
        		{5,8,9, 15,8,9, 2}, 
        		{5,9,8, 15,9,8, 2}, 
        		{5,9,6, 11,9,6, 3}, {12,9,2, 12,9,6, 0}, {13,9,2, 13,9,6, 1}, {14,9,6, 15,9,6, 3}, 
        		{5,8,5, 10,8,5, 3}, {11,8,2, 11,8,5, 0}, {14,8,2, 14,8,5, 1}, {15,8,5, 15,8,5, 3}, 
        		// Roof trim
        		{12,8,2, 12,8,2, 1+4}, {13,8,2, 13,8,2, 0+4}, 
        		{5,8,6, 5,8,6, 2+4}, {5,8,8, 5,8,8, 3+4}, {15,8,6, 5,8,6, 2+4}, {15,8,8, 5,8,8, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{0,0,10, 6,0,10}, 
    			{0,0,8, 14,0,9}, 
    			{0,0,7, 5,0,7}, {8,0,7, 14,0,7}, 
    			{0,0,3, 14,0,6}, 
    			{0,0,1, 10,0,2}, 
    			// Ceiling
    			{7,9,7, 13,9,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3+8, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabUpperBlock = (Block)blockObject[0]; int biomeCobblestoneSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{5,7,10, 15,7,10}, 
    			{5,7,4, 10,7,4}, {10,7,2, 10,7,3}, {15,7,2, 15,7,4}, 
    			// Roof trim
    			{5,9,7, 5,9,7}, {15,9,7, 15,9,7}, 
    			// Ceiling
    			{7,8,6, 7,8,8}, 
    			{9,8,6, 9,8,8}, 
    			{11,8,6, 11,8,8}, 
    			{13,8,4, 13,8,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, biomeCobblestoneSlabUpperBlock, biomeCobblestoneSlabUpperMeta, false);	
    			this.coordsCobblestoneSlabTop  = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvwuvw, biomeCobblestoneSlabUpperMeta);
    		}
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{5,10,7, 5,10,7}, {7,10,7, 15,10,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw, biomeCobblestoneSlabLowerMeta);
    		}
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Fence
            	{10,1,1, 10,1,2}, 
            	{0,1,1, 8,1,1}, 
            	{0,1,2, 0,1,9}, 
            	{0,1,10, 6,1,10}, 
            	// Balcony
            	{6,5,3, 6,5,4}, {7,5,3, 10,5,3}, 
            	// Upstairs
            	{12,5,6, 12,5,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
        	
            // Treated wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	Block treatedWoodenStairsBlock = biomeWoodStairsBlock;
            trymodblock = Block.getBlockFromName(ModObjects.woodenStairs_IE);
			if (trymodblock != null) {treatedWoodenStairsBlock = trymodblock;} // Meta 0 for Treated Horizontal Planks
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Stairwell
        		{12,1,4, 0}, {13,2,5, 3}, {13,3,7, 3}, {12,4,8, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, treatedWoodenStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB); 
            }
            
            
            // Treated Wood Slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block treatedWoodSlabUpperBlock = (Block)blockObject[0]; int treatedWoodSlabUpperMeta = (Integer)blockObject[1];
        	Block tryIEWoodenDecoration = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (tryIEWoodenDecoration != null) {treatedWoodSlabUpperBlock = tryIEWoodenDecoration; treatedWoodSlabUpperMeta = 3;} // Meta 3 for Treated Wood Slab (upper)
            for(int[] uvwuvw : new int[][]{
            	// Upstairs
            	{7,4,4, 11,4,8}, {12,4,6, 12,4,6}, 
            	// Stairwell
            	{13,1,4, 13,1,4}, {13,2,6, 13,2,6}, {13,3,8, 13,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedWoodSlabUpperBlock, treatedWoodSlabUpperMeta, treatedWoodSlabUpperBlock, treatedWoodSlabUpperMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Outside fences
            	{0,2,10, -1}, {6,2,10, -1}, 
            	{0,2,1, -1}, {4,2,1, -1}, {8,2,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Front balcony
				{6,6,3, 0}, 
				// Downstairs
				{12,3,8, 1}, 
				// Upstairs
				{12,6,6, 0}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left walls
            	{6,6,9, 6,6,9}, {6,5,8, 6,8,8}, {6,5,6, 6,8,6}, {6,6,5, 6,6,5}, 
            	{6,4,8, 6,4,9}, {6,4,3, 6,4,6}, 
            	{6,3,8, 6,3,8}, {6,3,4, 6,3,6}, 
            	{6,2,9, 6,2,9}, {6,2,3, 6,2,5}, 
            	{6,1,4, 6,1,5}, 
            	{11,7,4, 11,7,4}, 
            	{11,6,3, 11,6,5}, 
            	{11,5,4, 11,5,4}, 
            	// Right walls
            	{14,9,7, 14,9,7}, 
            	{14,8,6, 14,8,8}, 
            	{14,7,4, 14,7,8}, 
            	{14,6,3, 14,6,5}, {14,6,7, 14,6,9}, 
            	{14,5,4, 14,5,8}, 
            	{14,4,3, 14,4,9}, 
            	{14,3,4, 14,3,8}, 
            	{14,2,3, 14,2,9}, 
            	{14,1,4, 14,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Front wall
    			{12,8,3, 13,8,3}, 
    			{6,7,5, 11,7,5}, {11,7,3, 14,7,3}, 
    			{7,6,5, 7,6,5}, {10,6,5, 10,6,5}, 
    			{6,5,5, 7,5,5}, {10,5,5, 11,5,5}, {11,5,3, 14,5,3}, 
    			{7,4,3, 13,4,3}, 
    			{6,3,3, 14,3,3}, 
    			{7,2,3, 8,2,3}, {10,2,3, 11,2,3}, {13,2,3, 13,2,3}, 
    			{6,1,3, 8,1,3}, {10,1,3, 14,1,3}, 
    			// Back wall
    			{6,7,9, 14,7,9}, 
    			{7,6,9, 7,6,9}, {9,6,9, 11,6,9}, {13,6,9, 13,6,9}, 
    			{6,5,9, 14,5,9}, 
    			{7,4,9, 13,4,9}, 
    			{6,3,9, 14,3,9}, 
    			{7,2,9, 8,2,9}, {11,2,9, 13,2,9}, 
    			{6,1,9, 14,1,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{12,1,5, 12,7,5}, {12,1,7, 12,7,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{8,8,6, 8,8,8}, {10,8,6, 10,8,8}, {12,8,4, 12,8,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
        	
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		// Upstairs
        		{12,6,3}, {13,6,3}, {14,6,6}, {12,6,9}, {8,6,9}, 
        		// Downstairs
        		{12,2,3}, {10,2,9}, {9,2,9}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// u, v, w, orientation, isUpper, isVertical
            	
            	// Front windows
            	{11,6,2, 2, 0, 1}, {14,6,2, 2, 0, 1}, 
            	{11,2,2, 2, 0, 1}, {13,2,2, 2, 0, 1}, 
            	// Right windows
            	{15,6,5, 1, 0, 1}, {15,6,7, 1, 0, 1}, 
            	// Back windows
            	{13,6,10, 0, 0, 1}, {11,6,10, 0, 0, 1}, {9,6,10, 0, 0, 1}, {7,6,10, 0, 0, 1}, 
            	{8,2,10, 0, 0, 1}, {11,2,10, 0, 0, 1}, 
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
            	{9,1,3, 2, 1, 1}, 
            	// Balcony
            	{8,5,5, 2, 1, 1}, {9,5,5, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{7,5,6, 7,5,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
    		
    		
    		// == Brick stuff that gets turned into stone brick otherwise == //
    		
    		Block biomeBrickBlock = Blocks.brick_block; int biomeBrickMeta = 0;
    		Block biomeBrickSlabUpperBlock = Blocks.stone_slab; int biomeBrickSlabUpperMeta = 4+8;
    		Block biomeBrickSlabLowerBlock = Blocks.stone_slab; int biomeBrickSlabLowerMeta = 4;
    		Block biomeBrickStairsBlock = Blocks.brick_stairs;
    		Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		boolean useBrick = false;
    		boolean useStoneBrick = false;
    		
    		// First, attempt to obtain modded brick wall
        	blockObject = ModObjects.chooseModBrickWall();
        	
        	// Then, if that fails, try stone brick
        	if (blockObject==null)
        	{
        		// Then, if THAT fails, set everything to cobblestone
        		blockObject = ModObjects.chooseModStoneBrickWallBlock();
        		
        		if (blockObject==null)
            	{
        			// Cobblestone
            		biomeBrickBlock = Blocks.cobblestone; biomeBrickMeta = 0;
            		biomeBrickSlabUpperBlock = Blocks.stone_slab; biomeBrickSlabUpperMeta = 3+8;
            		biomeBrickSlabLowerBlock = Blocks.stone_slab; biomeBrickSlabLowerMeta = 3;
            		biomeBrickStairsBlock = Blocks.stone_stairs;
            	}
            	else
            	{
            		// Stone brick
            		useStoneBrick = true;
            		biomeBrickBlock = Blocks.stonebrick; biomeBrickMeta = 0;
            		biomeBrickSlabUpperBlock = Blocks.stone_slab; biomeBrickSlabUpperMeta = 5+8;
            		biomeBrickSlabLowerBlock = Blocks.stone_slab; biomeBrickSlabLowerMeta = 5;
            		biomeBrickStairsBlock = Blocks.stone_brick_stairs;
            	}
        	}
        	else
        	{
        		// Adobe brick
        		useBrick = true;
        		biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];
        	}
        	
        	// Finally, convert the blocks by biome and place them
        	
    		// Brick Blocks, part 1
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeBrickBlock, biomeBrickMeta, this.materialType, this.biome, this.disallowModSubs); biomeBrickBlock = (Block)blockObject[0]; biomeBrickMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{6,0,7, 7,0,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickBlock, biomeBrickMeta, biomeBrickBlock, biomeBrickMeta, false);
    			if (useStoneBrick)
    			{
        			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    			}
    			else if (!useBrick)
    			{
    				this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeBrickBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
    			}
    		}
        	
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,1,7}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
    		// Brick Blocks, part 2
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeBrickBlock, biomeBrickMeta, this.materialType, this.biome, this.disallowModSubs); biomeBrickBlock = (Block)blockObject[0]; biomeBrickMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{6,3,7, 6,10,7}, 
        		{5,1,6, 5,2,8}, {5,3,7, 5,3,7}, {6,1,6, 6,2,6}, {7,1,6, 7,1,6}, {6,1,8, 6,2,8}, {7,1,8, 7,1,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickBlock, biomeBrickMeta, biomeBrickBlock, biomeBrickMeta, false);
    			if (useStoneBrick)
    			{
        			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    			}
    			else if (!useBrick)
    			{
    				this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeBrickBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
    			}
    		}
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, this.materialType, this.biome, this.disallowModSubs); biomeBrickSlabUpperBlock = (Block)blockObject[0]; biomeBrickSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{7,2,7}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			if (useStoneBrick)
    			{
        			this.coordsStoneBrickSlabTop = FunctionsVN.addSingleCoordinate(biomeBrickSlabUpperBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabTop, uvw, biomeBrickSlabUpperMeta);
    			}
    			else if (!useBrick)
    			{
        			this.coordsCobblestoneSlabTop = FunctionsVN.addSingleCoordinate(biomeBrickSlabUpperBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, uvw, biomeCobblestoneSlabUpperMeta);
    			}
    		}
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, this.materialType, this.biome, this.disallowModSubs); biomeBrickSlabLowerBlock = (Block)blockObject[0]; biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{7,3,7}, 
    			{5,4,7}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			if (useBrick || useStoneBrick)
    			{
        			this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeBrickSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw, biomeBrickSlabLowerMeta);
    			}
    			else
    			{
        			this.coordsCobblestoneSlabBottom = FunctionsVN.addSingleCoordinate(biomeBrickSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvw, biomeCobblestoneSlabLowerMeta);
    			}
    		}
    		
    		// Brick stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{5,3,6, 3}, {5,3,8, 2}, 
    			{7,2,6, 3}, {7,2,8, 2}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    			if (useStoneBrick)
    			{
        			this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(biomeBrickStairsBlock, Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    			}
    			else if (!useBrick)
    			{
        			this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeBrickStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
    			}
    		}
    		
    		// Brick walls
        	for(int[] uvwuvw : new int[][]{
    			{6,11,7, 6,12,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickWallBlock, biomeBrickWallMeta, biomeBrickWallBlock, biomeBrickWallMeta, false);
    			if (useStoneBrick)
    			{
        			this.coordsStoneBrickWall = FunctionsVN.addRangeOfCoordinates(biomeBrickWallBlock, (Block)ModObjects.chooseModStoneBrickWallBlock()[0], null, this.coordsStoneBrickWall, uvwuvw);
    			}
    			else if (!useBrick)
    			{
        			this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeBrickWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
    			}
    		}
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{7,1,7, 7,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = useBrick || !useStoneBrick ? Blocks.stonebrick : Blocks.brick_block; // Makes the coke oven substitute be brick of the chimney is stone brick, and vice-versa
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{3,1,7}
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
				
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
					}
				}
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Front of building
    			{12,0,2, 2, 2, 0}, 
    			// Interior
    			{7,1,4, 1, 1, 0}, {13,1,8, 3, 3, 0}, 
    			// Side porch
    			{3,1,3, 2, 2, 0}, {4,1,3, 2, -1, 0}, 
    			{4,1,2, 2, -1, 1}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
        	
        	// Set random seed
        	Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(
    							this.getXWithOffset(this.boundingBox.minX, this.boundingBox.minZ),
    							this.getYWithOffset(this.boundingBox.minY),
    							this.getZWithOffset(this.boundingBox.minX, this.boundingBox.minZ)
    							)
        			);
            
            boolean clampIsOnTheRight = randomFromXYZ.nextBoolean(); // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{9,1,8, 2, clampIsOnTheRight ? 0: 1}, // Left half
            	{10,1,8, 2, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
    		
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		         {8,1,8},                    {11,1,8}, {12,1,8}, 
            		         {8,1,7}, {9,1,7}, {10,1,7}, {11,1,7}, 
            		         {8,1,6}, {9,1,6}, {10,1,6}, {11,1,6}, {12,1,6}, 
            		{7,1,5}, {8,1,5}, {9,1,5}, {10,1,5}, {11,1,5}, 
            		         {8,1,4}, {9,1,4}, {10,1,4}, {11,1,4}, 
            		// Stairs
            		{12,2,4}, {13,2,4}, {13,3,5}, {13,3,6}, {13,4,7}, {13,4,8}, {12,5,8}, 
            		// Upstairs
            		{8,5,8}, {9,5,8}, {10,5,8}, {11,5,8}, 
            		{8,5,7}, {9,5,7}, {10,5,7}, {11,5,7}, 
            		{8,5,6}, {9,5,6}, {10,5,6}, {11,5,6}, 
            		// Balcony
            		{7,5,4}, {8,5,4}, {9,5,4}, {10,5,4}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{9,3,3, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
	
	
	// --- Savanna Engineer's House --- //
	// designed by THASSELHOFF
	
	public static class SavannaEngineersHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFFFF     ",
    			"FFFFFFFFFFFFF   ",
    			"FFFFFFFFFFFFFF  ",
    			"FFFFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFF",
    			"  FFFFFFFFFFFFFF",
    			"   FFFFFFFFFFFF ",
    			"   FFFFFFFFFFFF ",
    			"    FFFFFFFFFF  ",
    			"     FFFFFFFF   ",
    			"       FFFF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaEngineersHouse() {}

		public SavannaEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{5,1,10, 5,7,10}, {7,1,11, 7,2,11}, {10,1,11, 10,2,11}, {12,1,10, 12,7,10}, 
            	{4,1,8, 4,2,8},                                         {13,1,8, 13,2,8}, 
            	{4,1,5, 4,2,5},                                         {13,1,5, 13,2,5}, 
            	{5,1,3, 5,7,3},   {7,1,2, 7,2,2},   {10,1,2, 10,2,2},   {12,1,3, 12,7,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entry
        		{8,3,2, 3}, {9,3,2, 3}, 
        		{8,2,1, 3}, {9,2,1, 3}, 
        		{8,1,0, 3}, {9,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Treated Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
            Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
			if (tryIETreatedWood != null) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{7,3,10, 10,3,10}, 
            	{6,3,9, 11,3,9}, 
            	{5,3,5, 12,3,8}, 
            	{6,3,4, 11,3,4}, 
            	{7,3,3, 10,3,3}, 
            	// Ceiling
            	{7,7,10, 10,7,10}, 
            	{6,7,9, 11,7,9}, 
            	{5,7,5, 12,7,8}, 
            	{6,7,4, 11,7,4}, 
            	{7,7,3, 10,7,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Entry stairs
            	{7,3,1, 7,3,1}, {10,3,1, 10,3,1}, 
            	{7,2,0, 7,2,0}, {10,2,0, 10,2,0}, 
            	// Interior supports
            	{7,4,8, 7,6,8}, {10,4,8, 10,6,8}, 
            	{7,4,5, 7,6,5}, {10,4,5, 10,6,5}, 
            	// Lamp posts
            	{6,4,9, 6,4,9}, {11,4,9, 11,4,9}, 
            	{6,4,4, 6,4,4}, {11,4,4, 11,4,4}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Entry
				{7,3,0, 0}, {10,3,0, 0}, 
				// Interior 
				{6,5,9, 0}, {11,5,9, 0}, 
				{6,5,4, 0}, {11,5,4, 0}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
            
        	
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Entry
        		{7,1,0, 7,1,0, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,1,0, 10,1,0, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,2,1, 7,2,1, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,2,1, 10,2,1, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Front wall
        		{7,3,2, 7,3,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,3,2, 10,3,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,4,2, 7,5,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,4,2, 10,5,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{7,6,2, 7,6,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{8,6,2, 9,6,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,6,2, 10,6,2, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{6,4,3, 6,6,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{6,3,3, 6,3,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{11,4,3, 11,6,3, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{11,3,3, 11,3,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Left wall
        		{5,4,9, 5,6,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,3,9, 5,3,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{4,4,8, 4,6,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{4,3,8, 4,3,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{4,6,6, 4,6,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{4,4,6, 4,4,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{4,3,6, 4,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{4,4,5, 4,6,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{4,3,5, 4,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,4,4, 5,6,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{5,3,4, 5,3,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Right wall
        		{12,4,9, 12,6,9, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,3,9, 12,3,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,4,8, 13,6,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,3,8, 13,3,8, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{13,6,6, 13,6,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{13,4,6, 13,4,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{13,3,6, 13,3,7, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,4,5, 13,6,5, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,3,5, 13,3,5, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,4,4, 12,6,4, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{12,3,4, 12,3,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		// Back wall
        		{6,3,10, 6,3,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{6,4,10, 6,6,10, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,3,11, 7,3,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{7,4,11, 7,6,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{8,6,11, 9,6,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{8,4,11, 9,4,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{8,3,11, 9,3,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{10,3,11, 10,3,11, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		{10,4,11, 10,6,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{11,3,10, 11,3,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{11,4,10, 11,6,10, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Behind the roof
        		{6,7,3, 6,7,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{7,7,2, 10,7,2, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{11,7,3, 11,7,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,7,4, 12,7,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{13,7,5, 13,7,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{12,7,9, 12,7,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{11,7,10, 11,7,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{7,7,11, 10,7,11, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{6,7,10, 6,7,10, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{5,7,9, 5,7,9, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{4,7,5, 4,7,8, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{5,7,4, 5,7,4, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		{6,7,3, 6,7,3, GeneralConfig.useVillageColors ? this.townColor : 1}, // Orange
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
    		
    		
    		// Hay bales
    		for(int[] uvwuvwo : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			// Roof
    			{5,7,2, 6,7,2, 0}, {7,7,1, 10,7,1, 0}, {11,7,2, 12,7,2, 0}, {13,7,3, 13,7,4, 0}, {14,7,5, 14,7,8, 0}, {13,7,9, 13,7,10, 0}, 
    			{11,7,11, 12,7,11, 0}, {7,7,12, 10,7,12, 0}, {5,7,11, 6,7,11, 0}, {4,7,9, 4,7,10, 0}, {3,7,5, 3,7,8, 0}, {4,7,3, 4,7,4, 0}, 
    			
    			{4,8,5, 4,8,8, 0}, {5,8,3, 6,8,10, 0}, {7,8,2, 10,8,11, 0}, {11,8,3, 12,8,10, 0}, {13,8,5, 13,8,8, 0}, 
    			
    			{5,9,6, 5,9,7, 0}, {6,9,4, 7,9,9, 0}, {8,9,3, 9,9,10, 0}, {10,9,4, 11,9,9, 0}, {12,9,6, 12,9,7, 0}, 
    			
    			{7,10,5, 10,10,8, 0},
    			
    			{8,11,6, 9,11,7, 0}, 
    			})
    		{
        		this.fillWithMetadataBlocks(world, structureBB,  uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5],
        				Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						false);
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{10,4,10}, {10,5,10}, 
        		{12,4,8}, {12,5,8}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, 
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	{8,4,3, 2, 1, 1}, {9,4,3, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Under Floor
            	{8,2,11, 9,2,11}, 
            	{6,2,10, 11,2,10}, 
            	{5,2,8, 12,2,9}, 
            	{4,2,6, 13,2,7}, 
            	{5,2,4, 12,2,5}, 
            	{6,2,3, 11,2,3}, 
            	{8,2,2, 9,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// u, v, w, orientation, isUpper, isVertical
            	
            	// Left window
            	{4,5,7, 1, 1, 1}, {4,5,6, 1, 1, 1}, 
            	
            	// Right window
            	{13,5,7, 3, 1, 1}, {13,5,6, 3, 1, 1},
            	
            	// Back window
            	{8,5,11, 2, 1, 1}, {9,5,11, 2, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			{5,4,7, 1, -1, 0}, {5,4,8, 1, 2, 0}, {5,5,8, 1, 1, 0}, 
    			
    			{7,4,10, 2, 2, 0}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
        	
        	
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,4,5, 0}, 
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
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
        	
        	// Set random seed
        	Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(
    							this.getXWithOffset(this.boundingBox.minX, this.boundingBox.minZ),
    							this.getYWithOffset(this.boundingBox.minY),
    							this.getZWithOffset(this.boundingBox.minX, this.boundingBox.minZ)
    							)
        			);
            
            boolean clampIsOnTheRight = randomFromXYZ.nextBoolean(); // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{12,4,7, 3, clampIsOnTheRight ? 0: 1}, // Left half
            	{12,4,6, 3, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = Blocks.stonebrick;
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{2,1,12}
        		})
            {
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
					}
				}
            }
            
        	
//            // Tall Grass
//            for (int[] uvws : new int[][]{ // s is size: 0=Grass, 1=Tall Grass
//            	{7,1,13, 0}, {8,1,13, 1}, {9,1,13, 0}, 
//            	{6,1,12, 0}, {7,1,12, 0}, {8,1,12, 1}, {10,1,12, 0}, 
//            	{6,1,11, 1}, {8,1,11, 0}, {9,1,11, 0}, {12,1,11, 0}, 
//            	{6,1,10, 0}, {7,1,10, 0}, {8,1,10, 0}, {9,1,10, 0}, {10,1,10, 0}, 
//            	{6,1,9, 0}, {7,1,9, 0}, {8,1,9, 0}, {9,1,9, 0}, {10,1,9, 0}, {11,1,9, 0}, {12,1,9, 0}, 
//            	{5,1,8, 0}, {6,1,8, 0}, {7,1,8, 0}, {8,1,8, 0}, {9,1,8, 0}, {10,1,8, 0}, {11,1,8, 0}, {12,1,8, 0}, 
//            	{4,1,7, 0}, {5,1,7, 0}, {6,1,7, 0}, {7,1,7, 0}, {8,1,7, 0}, {10,1,7, 0}, {11,1,7, 0}, {12,1,7, 0}, {13,1,7, 0}, 
//            	{5,1,6, 0}, {6,1,6, 0}, {7,1,6, 0}, {8,1,6, 0}, {9,1,6, 0}, {10,1,6, 0}, {12,1,6, 0}, 
//            	{5,1,5, 0}, {6,1,5, 0}, {7,1,5, 0}, {8,1,5, 0}, {9,1,5, 0}, {10,1,5, 0}, {12,1,5, 0}, 
//            	{3,1,4, 0}, {4,1,4, 1}, {5,1,4, 0}, {6,1,4, 0}, {7,1,4, 0}, {8,1,4, 0}, {10,1,4, 0}, {11,1,4, 0}, {12,1,4, 0}, {13,1,4, 0}, 
//            	{3,1,3, 0}, {6,1,3, 0}, {11,1,3, 0}, {11,1,3, 0}, 
//            	{8,1,2, 0}, 
//            })
//            {
//    			if (uvws[3]==0) // Short grass
//    			{
//    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvws[0], uvws[1], uvws[2], structureBB);
//    			}
//    			else // Tall grass
//    			{
//    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvws[0], uvws[1], uvws[2], structureBB);
//    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvws[0], uvws[1]+1, uvws[2], structureBB);
//    			}
//            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
	                  		                   {8,4,10}, {9,4,10}, 
   		         	                  {7,4,9}, {8,4,9}, {9,4,9}, {10,4,9}, 
            		         {6,4,8},          {8,4,8}, {9,4,8},           {11,4,8}, 
            		         {6,4,7}, {7,4,7}, {8,4,7}, {9,4,7}, {10,4,7}, {11,4,7}, 
            		{5,4,6}, {6,4,6}, {7,4,6}, {8,4,6}, {9,4,6}, {10,4,6}, {11,4,6}, 
            		         {6,4,5},          {8,4,5}, {9,4,5},           {11,4,5}, {12,4,5}, 
            		                  {7,4,4}, {8,4,4}, {9,4,4}, {10,4,4}, 
            		                  {7,4,3}, {8,4,3}, {9,4,3}, {10,4,3}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{7,5,2, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
	
	
	// --- Snowy Engineer's House --- //
	// designed by THASSELHOFF
	
	public static class SnowyEngineersHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   FF    FFF     ",
    			" FFFFFFFFFFFFFF  ",
    			"FFFFFFFFFFFFFFF  ",
    			"FFFFFFFFFFFFFFF  ",
    			" FFFFFFFFFFFFFF  ",
    			" FFFFFFFFFFFFFF  ",
    			"  FFFFFFFFFFFFFF ",
    			"  FFFFFFFFFFFFFFF",
    			"    FFFFFFFFFFFFF",
    			"      FFFFFFFFFFF",
    			"      FFFFFFFFFFF",
    			"      FFFFFFFFFFF",
    			"       FFFFFFFFPF",
    			"       FFFFFFFFPF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 14;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyEngineersHouse() {}

		public SnowyEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Entry porch
        		{14,0,2, 16,0,5}, 
        		// Foundation
        		{7,0,3, 7,0,7}, {13,0,3, 13,0,7}, 
        		{7,0,2, 13,0,2}, 
        		// Interior
        		{7,0,8, 13,0,11}, {9,0,12, 11,0,13}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{10,1,11}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	           
            
        	// Stripped Log (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{7,3,2, 7,3,11}, 
            	{7,2,3, 7,2,6}, {7,2,8, 7,2,10}, 
            	{7,1,2, 7,1,11}, 
            	// Right wall
            	{13,3,2, 13,3,11}, 
            	{13,2,3, 13,2,3}, {13,2,5, 13,2,6}, {13,2,8, 13,2,10}, 
            	{13,1,2, 13,1,3}, {13,1,5, 13,1,11}, 
            	// Ceiling beams
            	{10,7,2, 10,7,11}, 
            	{9,5,2, 9,5,11}, {11,5,2, 11,5,11},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{9,6,2, 11,6,2}, 
            	{10,5,2, 10,5,2}, 
            	{8,4,2, 12,4,2}, 
            	{8,3,2, 8,3,2}, {10,2,2, 10,3,2}, {12,3,2, 12,3,2}, 
            	{7,2,2, 8,2,2}, {12,2,2, 13,2,2}, 
            	{8,1,2, 12,1,2}, 
            	// Back wall
            	{9,6,11, 11,6,11}, 
            	{10,5,11, 10,5,11}, 
            	{8,4,11, 12,4,11}, 
            	{8,3,11, 9,3,11}, {11,3,11, 12,3,11}, 
            	{7,2,11, 8,2,11}, {12,2,11, 13,2,11}, 
            	{8,1,11, 8,1,11}, {12,1,11, 12,1,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{7,5,1, 7,5,2}, {7,5,5, 7,5,5}, {7,5,8, 7,5,8}, {7,5,11, 7,5,12}, 
            	{13,5,1, 13,5,2}, {13,5,5, 13,5,5}, {13,5,8, 13,5,8}, {13,5,11, 13,5,12}, 
            	{6,3,1, 6,3,12}, {7,4,1, 7,4,12}, {8,5,1, 8,6,12}, {9,7,1, 9,7,12}, {11,7,1, 11,7,12}, {12,5,1, 12,6,12}, {13,4,1, 13,4,12}, {14,3,1, 14,3,12}, 
            	{9,6,3, 11,6,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Treated Planks
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
            Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
			if (tryIETreatedWood != null) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{8,0,3, 12,0,7}, {13,0,4, 13,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Entry porch
            	{14,1,2, 14,1,2}, {14,1,5, 16,1,5}, {16,1,2, 16,1,4}, 
            	// Exterior posts
            	{9,6,1, 11,6,1}, {10,7,1, 10,7,1}, 
            	{9,6,12, 9,6,12}, {11,6,12, 11,6,12}, 
            	// Interior posts
            	{10,5,3, 10,5,3}, {10,5,5, 10,5,5}, {10,5,8, 10,5,8}, {10,5,10, 10,5,10}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{6,2,2}, {6,2,3}, {6,2,10}, {6,2,11}, 
            	{14,2,2}, {14,2,3}, {14,2,10}, {14,2,11}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{6,4,1}, {6,4,2}, {6,4,5}, {6,4,8}, {6,4,11}, {6,4,12}, 
            	{7,5,3}, {7,5,4}, {7,5,6}, {7,5,7}, {7,5,9}, {7,5,10}, 
            	{8,7,1}, {8,7,2}, {8,7,5}, {8,7,8}, {8,7,11}, {8,7,12}, 
            	{10,8,1}, {10,8,2}, {10,8,3}, {10,8,4}, {10,8,5}, {10,8,6}, {10,8,7}, {10,8,8}, {10,8,9}, {10,8,10}, {10,8,11}, 
            	{12,7,1}, {12,7,2}, {12,7,5}, {12,7,8}, {12,7,11}, {12,7,12}, 
            	{13,5,3}, {13,5,4}, {13,5,6}, {13,5,7}, {13,5,9}, {13,5,10}, 
            	{14,4,1}, {14,4,2}, {14,4,5}, {14,4,8}, {14,4,11}, {14,4,12}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
    		
    		// Brick Blocks
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_block, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickBlock = (Block)blockObject[0]; int biomeBrickMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Fireplace
        		{9,1,12, 11,2,13}, 
        		{9,1,11, 9,2,11}, {10,3,11, 10,3,11}, {11,1,11, 11,2,11}, 
        		{9,1,10, 9,1,10}, {11,1,10, 11,1,10}, 
        		// Chimney
        		{10,4,12, 10,9,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickBlock, biomeBrickMeta, biomeBrickBlock, biomeBrickMeta, false);	
    		}
    		
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 12, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabUpperBlock = (Block)blockObject[0]; int biomeBrickSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{10,2,10, 10,2,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, false);	
    		}
    		
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{10,3,10, 10,3,10}, 
    			{9,3,12, 9,3,12}, {11,3,12, 11,3,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{9,2,10, 9,2,10, 0}, {11,2,10, 11,2,10, 1}, 
    			{9,3,12, 9,3,12, 0}, {10,3,13, 10,3,13, 2}, {11,3,12, 11,3,12, 1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					false);	
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{8,1,6}, {8,1,7}, {8,1,8}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{9,3,2}, {11,3,2}, 
        		{9,2,2}, {11,2,2}, 
        		{7,2,7}, {13,2,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{10,1,10, 10,1,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// u, v, w, orientation, isUpper, isVertical
            	
            	// Front windows
            	{8,3,1, 2, 0, 1}, {10,3,1, 2, 0, 1}, {12,3,1, 2, 0, 1}, 
            	{8,2,1, 2, 0, 1}, {10,2,1, 2, 0, 1}, {12,2,1, 2, 0, 1}, 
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
            	{13,1,4, 1, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Entryway
				{16,2,2, 0}, {16,2,5, 0}, 
				// Front face
				{9,5,1, 1}, {11,5,1, 1}, 
				// Back face
				{9,5,12, 1}, {11,5,12, 1}, 
				// Interior
				{10,4,3, 1}, {10,4,5, 1}, {10,4,8, 1}, {10,4,10, 1}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			{8,2,3, 0, 0, 0}, 
    			{8,1,4, 1, 1, 0}, 
    			{8,1,3, 1, 0, 0}, {9,1,3, 0, 0, 1}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
            boolean clampIsOnTheRight = true; // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{12,1,7, 3, clampIsOnTheRight ? 0: 1}, // Left half
            	{12,1,6, 3, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = Blocks.stonebrick;
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{3,1,10}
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
				
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
						// Add ice in the empty spaces
						if (columnHeight < 3 && this.materialType == FunctionsVN.MaterialType.SNOW)
						{
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1]+(columnHeight), uvw[2]+w,
									uvw[0]+u, uvw[1]+2, uvw[2]+w,
									Blocks.packed_ice, 0,
									Blocks.packed_ice, 0, false);
						}
					}
				}
            }
            
            
            // Snow Block or nothing
            if (this.materialType == FunctionsVN.MaterialType.SNOW)
            {
            	for(int[] uvwm : new int[][]{
                	// Around the coke oven
            		         {5,2,10}, {5,2,11}, 
            		{5,1,9}, {5,1,10}, {5,1,11}, 
            		// By entry
            		{14,1,8}, 
            		// By front
            		{9,1,1}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, Blocks.snow, 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
                }
            }
            
            
            // Snow Layer or nothing
            if (this.materialType == FunctionsVN.MaterialType.SNOW)
            {
            	for(int[] uvwm : new int[][]{
                	// Front
                	{7,1,1, 2}, {8,1,1, 4}, {9,2,1, 2}, {10,1,1, 5}, {11,1,1, 4}, {12,1,1, 2}, {13,1,1, 1}, {14,1,1, 0}, {16,1,1, 0}, 
                	{7,1,0, 0}, {8,1,0, 1}, {9,1,0, 3}, {10,1,0, 3}, {11,1,0, 2}, {12,1,0, 1}, {13,1,0, 0}, {14,1,0, 0}, {16,1,0, 0}, 
            		// Entry
                	{14,1,3, 5}, 
                	// Right
                	{14,1,6, 1}, {14,1,7, 1}, {14,1,9, 3}, {14,1,10, 2}, {14,1,11, 1}, {14,1,12, 1}, 
                	{15,1,6, 1}, {15,1,7, 1}, 
                	{16,1,6, 1}, 
                	// Back
                	{7,1,12, 2}, {8,1,12, 3}, {12,1,12, 2}, {13,1,12, 1}, 
                	// Left
                	{6,1,12, 1}, 
                	{6,1,11, 1}, 
                	{6,1,10, 0}, 
                	{6,1,9, 1}, 
                	{6,1,8, 1}, {5,1,8, 2}, 
                	{6,1,7, 1}, {5,1,7, 1}, {4,1,7, 2}, 
                	{6,1,6, 2}, {5,1,6, 0}, {4,1,6, 0}, {3,1,6, 1}, {2,1,6, 0}, 
                	{6,1,5, 1}, {5,1,5, 0}, {4,1,5, 0}, 
                	{6,1,4, 1}, 
                	{6,1,3, 0}, 
                	{6,1,2, 1}, 
                	// Roof
                	{6,4,10, 0}, {8,7,10, 0}, {12,7,10, 1}, {14,4,10, 1}, 
                	{6,4,9, 1}, {8,7,9, 1}, {12,7,9, 2}, {14,4,9, 0}, 
                	{6,4,7, 1}, {8,7,7, 0}, {12,7,7, 1}, {14,4,7, 0}, 
                	{6,4,6, 0}, {8,7,6, 0}, {12,7,6, 1}, {14,4,6, 2}, 
                	{6,4,4, 1}, {8,7,4, 0}, {12,7,4, 2}, {14,4,4, 1}, 
                	{6,4,3, 0}, {8,7,3, 1}, {12,7,3, 1}, {14,4,3, 0}, 
                	// Top of the coke oven
                	{3,4,11, 2}, {4,4,11, 0}, 
                	{4,4,9, 0}, 
                	})
                {
                	this.placeBlockAtCurrentPosition(world, Blocks.snow_layer, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB); 
                }
            }
            
            
            // Packed ice or nothing
            if (this.materialType == FunctionsVN.MaterialType.SNOW)
            {
            	for(int[] uvwuvw : new int[][]{
            		// Fireplace
            		{2,1,12, 4,3,12}, {3,1,13, 4,1,13}, 
            		{5,2,9, 5,3,9}, {5,3,10, 5,3,11}, {5,1,12, 5,1,12}, 
            		{1,1,9, 1,3,11}, {0,1,10, 1,0,11}, {2,1,12, 2,1,12}, 
            		{1,1,8, 4,2,8}, {2,3,8, 4,3,8}, 
            		{2,1,7, 3,1,7}, 
            		{2,4,9, 3,4,10}, {4,4,10, 4,4,10}, {2,4,11, 2,4,11}, {3,5,10, 3,5,10}, 
        			})
        		{
        			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.packed_ice, 0, Blocks.packed_ice, 0, false);	
        		}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{8,1,10},                             {12,1,10}, 
            		{8,1,9}, {9,1,9}, {10,1,9}, {11,1,9}, {12,1,9}, 
            		         {9,1,8}, {10,1,8}, {11,1,8}, {12,1,8}, 
            		         {9,1,7}, {10,1,7}, {11,1,7}, 
            		         {9,1,6}, {10,1,6}, {11,1,6}, 
            		{8,1,5}, {9,1,5}, {10,1,5}, {11,1,5}, {12,1,5}, 
            		         {9,1,4}, {10,1,4}, {11,1,4}, {12,1,4}, 
            		                  {10,1,3}, {11,1,3}, {12,1,3}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{10,5,2, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
	
	
	// --- Jungle Engineer's House --- //
	// designed by THASSELHOFF
	
	public static class JungleEngineersHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   F             ",
    			"FFFFFFF   FFFFFF ",
    			"FFFFFFF   FFFFFF ",
    			"FFFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFFFF ",
    			"FFFFFFF   FFFFFF ",
    			"FFFFFFF   FFFFFF ",
    			"   F             ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 5; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 10;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public JungleEngineersHouse() {}

		public JungleEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JungleEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JungleEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{3,0,0, 3}, 
            	{3,0,8, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Front entry
    			{0,0,1, 6,0,7}, {7,0,3, 9,0,5}, 
    			// Foundation
    			{10,0,7, 15,0,7}, 
    			{10,0,2, 10,0,3}, {10,0,5, 10,0,6}, {15,0,2, 15,0,6}, 
    			{10,0,1, 15,0,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{10,1,7, 10,3,7}, {15,1,7, 15,3,7}, 
            	{10,1,1, 10,3,1}, {15,1,1, 15,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{11,4,7, 11,4,7}, {14,4,7, 14,4,7}, 
            	{11,4,1, 11,4,1}, {14,4,1, 14,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
    		
            
            // Stained Terracotta
        	for (int[] uvwuvwc : new int[][]{
        		// Back wall
        		{12,5,7, 13,5,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,4,7, 11,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{14,4,7, 14,4,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,3,7, 14,3,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,2,7, 11,2,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{14,2,7, 14,2,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,1,7, 14,1,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Front wall
        		{12,5,1, 13,5,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,4,1, 11,4,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{14,4,1, 14,4,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,3,1, 14,3,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,2,1, 11,2,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{14,2,1, 14,2,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{11,1,1, 14,1,1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Left wall
        		{10,1,2, 10,2,3, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{10,3,2, 10,3,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{10,1,5, 10,2,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Right wall
        		{15,3,2, 15,3,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{15,2,2, 15,2,4, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{15,2,6, 15,2,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{15,1,2, 15,2,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, uvwuvwc[6], Blocks.stained_hardened_clay, uvwuvwc[6], false);
            }
    		
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 12, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabUpperBlock = (Block)blockObject[0]; int biomeBrickSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{9,3,0, 9,3,2}, {9,3,6, 9,3,8}, 
    			{10,3,0, 10,3,0}, {10,3,8, 10,3,8}, 
    			{16,3,0, 16,3,8}, 
    			{15,3,0, 15,3,0}, {15,3,8, 15,3,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, false);	
    		}
    		
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{12,6,0, 13,6,8}, 
    			{6,4,4, 9,4,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
    		
    		
    		// Brick Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickStairsBlock = (Block)blockObject[0];
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Entryway
    			{6,3,5, 9,3,5, 3+4}, 
    			{6,3,3, 9,3,3, 2+4}, 
    			// Roof
    			{10,4,0, 10,4,8, 0}, {11,5,0, 11,5,8, 0}, {14,5,0, 14,5,8, 1}, {15,4,0, 15,4,8, 1}, 
    			// Roof trim
    			{11,4,8, 11,4,8, 1+4}, {12,5,8, 12,5,8, 1+4}, {13,5,8, 13,5,8, 0+4}, {14,4,8, 14,4,8, 0+4}, 
    			{11,4,0, 11,4,0, 1+4}, {12,5,0, 12,5,0, 1+4}, {13,5,0, 13,5,0, 0+4}, {14,4,0, 14,4,0, 0+4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					biomeBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, 
    					false);	
    		}
            
            
            // Treated Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
            Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
			if (tryIETreatedWood != null) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	{10,0,4, 10,0,4}, {11,0,2, 14,0,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{1,1,7, 2,1,7}, {4,1,7, 5,1,7}, {6,1,5, 6,1,7}, {7,1,5, 9,1,5}, {6,2,5, 6,2,5}, {9,2,5, 9,2,5}, 
            	{0,1,1, 0,1,7}, 
            	{1,1,1, 2,1,1}, {4,1,1, 5,1,1}, {6,1,1, 6,1,3}, {7,1,3, 9,1,3}, {6,2,3, 6,2,3}, {9,2,3, 9,2,3}, 
            	// Ceiling
            	{12,5,2, 13,5,6}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Treated Wood Slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block treatedWoodSlabUpperBlock = (Block)blockObject[0]; int treatedWoodSlabUpperMeta = (Integer)blockObject[1];
        	Block tryIEWoodenDecoration = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (tryIEWoodenDecoration != null) {treatedWoodSlabUpperBlock = tryIEWoodenDecoration; treatedWoodSlabUpperMeta = 3;} // Meta 3 for Treated Wood Slab (upper)
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{11,4,2, 11,4,6}, 
            	{12,4,3, 13,4,3}, {12,4,5, 13,4,5}, 
            	{14,4,2, 14,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedWoodSlabUpperBlock, treatedWoodSlabUpperMeta, treatedWoodSlabUpperBlock, treatedWoodSlabUpperMeta, false);	
            }
        	
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		// Front wall
        		{12,2,1}, {13,2,1}, 
        		// Right window
        		{15,2,5}, 
        		// Back wall
        		{12,2,7}, {13,2,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// u, v, w, orientation, isUpper, isVertical
            	
            	// Front windows
            	{11,2,8, 0, 0, 1}, {12,4,8, 0, 1, 1}, {13,4,8, 0, 1, 1}, {14,2,8, 0, 0, 1}, 
            	// Back windows
            	{11,2,0, 2, 0, 1}, {12,4,0, 2, 1, 1}, {13,4,0, 2, 1, 1}, {14,2,0, 2, 0, 1}, 
            	// Interior
            	{12,4,6, 2, 1, 1}, {13,4,6, 2, 1, 1}, 
            	{12,4,2, 0, 1, 1}, {13,4,2, 0, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation, isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{10,1,4, 3, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{12,1,2}, {13,1,2}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Entryway
				{2,2,7, 0}, {4,2,7, 0}, 
				{2,2,1, 0}, {4,2,1, 0}, 
				// Interior
				{12,4,4, 1}, {13,4,4, 1}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
        	
        	// Set random seed
        	Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(
    							this.getXWithOffset(this.boundingBox.minX, this.boundingBox.minZ),
    							this.getYWithOffset(this.boundingBox.minY),
    							this.getZWithOffset(this.boundingBox.minX, this.boundingBox.minZ)
    							)
        			);
            
            boolean clampIsOnTheRight = randomFromXYZ.nextBoolean(); // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{12,1,6, 2, clampIsOnTheRight ? 0: 1}, // Left half
            	{13,1,6, 2, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Interior
    			{14,2,3, 3, 3, 0}, 
    			{14,1,4, 3, 3, 1}, {14,1,3, 3, 3, 0}, {14,1,2, 3, 3, 0}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = Blocks.stonebrick;
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{3,1,4}
        		})
            {
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
					}
				}
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{11,2,6},                     {14,2,6}, 
            		{11,2,5}, {12,2,5}, {13,2,5}, {14,2,5}, 
            		{11,2,4}, {12,2,4}, {13,2,4}, 
            		{11,2,3}, {12,2,3}, {13,2,3}, 
            		{11,2,2}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{10,3,4, 3}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
	
	
	// --- Swamp Engineer's House --- //
	// designed by THASSELHOFF
	
	public static class SwampEngineersHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"FFFFFFFFF ",
    			"FFFFFFFFF ",
    			"FFFFFFFFFF",
    			"FFFFFFFFFF",
    			"FFFFFFFFFF",
    			"FFFFFFFFFF",
    			"FFFFFFFFFF",
    			"FFFFFFFFFF",
    			"FFFFFFFFFF",
    			"   FFFFFFF",
    			"   F      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SwampEngineersHouse() {}

		public SwampEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
			
        	
            // Treated Wood Packaged Planks which default to Logs (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block treatedPackagedPlankBlock = (Block)blockObject[0]; int treatedPackagedPlankMeta = (Integer)blockObject[1];
    		Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
    		boolean usingIETreatedWoodPlanks = tryIETreatedWood != null;
			if (usingIETreatedWoodPlanks) {treatedPackagedPlankBlock = tryIETreatedWood; treatedPackagedPlankMeta = 2;} // Meta 2 for Treated Packaged Planks
            for(int[] uvwuvw : new int[][]{
            	{1,1,9, 1,8,9}, {7,1,9, 7,8,9}, {9,1,8, 9,4,8}, 
            	{1,1,3, 1,8,3}, {7,1,3, 7,8,3}, {9,1,1, 9,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPackagedPlankBlock, treatedPackagedPlankMeta, treatedPackagedPlankBlock, treatedPackagedPlankMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front stairs
            	{3,0,0, 3,0,2}, {4,1,1, 5,1,1}, {6,2,1, 7,2,1}, {8,3,1, 9,3,1}, {9,3,2, 9,3,3}, {9,4,4, 9,4,5}, {9,5,6, 9,5,8}, {8,5,7, 8,5,8}, 
            	// Back face
            	{2,8,9, 6,8,9}, 
            	{2,7,9, 2,7,9}, {4,7,9, 4,7,9}, {6,7,9, 6,7,9}, 
            	{2,5,9, 6,6,9}, 
            	// Left wall
            	{1,8,4, 1,8,8}, 
            	{1,7,4, 1,7,4}, {1,7,6, 1,7,6}, {1,7,8, 1,7,8}, 
            	{1,5,4, 1,6,8}, 
            	// Right wall
            	{7,8,4, 7,8,8}, 
            	{7,7,4, 7,7,4}, {7,7,6, 7,7,6}, {7,7,8, 7,7,8}, 
            	{7,6,4, 7,6,6}, {7,6,8, 7,6,8}, 
            	{7,5,4, 7,5,8}, 
            	// Front face
            	{2,8,3, 6,8,3}, 
            	{2,7,3, 2,7,3}, {6,7,3, 6,7,3}, 
            	{2,5,3, 6,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{3,7,9}, {5,7,9}, 
        		{1,7,7}, 
        		{1,7,5}, {7,7,5}, 
        		{3,7,3}, {4,7,3}, {5,7,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry stairs
            	{5,1,2, 5,1,2}, {7,2,2, 7,2,2}, {8,3,3, 8,3,3}, {8,4,5, 8,4,5}, 
            	// Under Floor
            	{3,4,9, 3,4,9}, {5,4,9, 5,4,9}, 
            	{1,4,7, 1,4,7}, {1,4,5, 1,4,5}, 
            	{2,4,4, 6,4,8}, 
            	{7,4,7, 7,4,7}, {7,4,5, 7,4,5}, 
            	{3,4,3, 3,4,3}, {5,4,3, 5,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wood slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry stairs
            	{4,1,2, 4,1,2}, {6,2,2, 6,2,2}, {8,3,2, 8,3,2}, {8,4,4, 8,4,4}, {8,5,6, 8,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		{2,4,9, 1+4}, {6,4,9, 0+4}, 
        		{1,4,8, 3+4}, {1,4,4, 2+4}, {7,4,8, 3+4}, {7,4,4, 2+4}, 
        		{2,4,3, 1+4}, {6,4,3, 0+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Entry stairs
            	{4,2,1, 5,2,1}, {6,3,1, 7,3,1}, {8,4,1, 9,4,1}, {9,4,2, 9,4,3}, {9,5,4, 9,5,5}, {9,6,6, 9,6,8}, {8,6,8, 8,6,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Treated Planks
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
			if (usingIETreatedWoodPlanks) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	{2,5,4, 6,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
    		
    		
    		// Brick Blocks
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_block, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickBlock = (Block)blockObject[0]; int biomeBrickMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{4,10,6, 4,10,6}, 
        		{2,9,4, 6,9,4}, {2,9,5, 2,9,7}, {6,9,5, 6,9,7}, {2,9,8, 6,9,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickBlock, biomeBrickMeta, biomeBrickBlock, biomeBrickMeta, false);	
    		}
    		
    		
    		// Brick Slab (upper)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 12, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabUpperBlock = (Block)blockObject[0]; int biomeBrickSlabUpperMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{0,8,10, 8,8,10}, 
    			{0,8,3, 0,8,9}, {8,8,3, 8,8,9}, 
    			{0,8,2, 8,8,2}, 
    			{3,9,5, 5,10,5}, {3,9,6, 3,9,6}, {3,9,7, 5,9,7}, {5,9,6, 5,9,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, biomeBrickSlabUpperBlock, biomeBrickSlabUpperMeta, false);	
    		}
    		
    		
    		// Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 4, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickSlabLowerBlock = (Block)blockObject[0]; int biomeBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,9,3, 7,9,3}, {1,9,4, 1,9,8}, {7,9,4, 7,9,8}, {1,9,9, 7,9,9}, 
    			{3,10,5, 5,10,5}, {3,10,6, 3,10,6}, {3,10,7, 5,10,7}, {5,10,6, 5,10,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, biomeBrickSlabLowerBlock, biomeBrickSlabLowerMeta, false);	
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{2,6,5}, 
            	{2,6,4}, {3,6,4}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w, orientation
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Front
            	{7,6,7, 1, 1, 0},  
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				// Exterior
				{4,4,9, 1}, 
				{1,4,6, 1}, {7,4,6, 1}, 
				{4,4,3, 1}, 
				// Interior
				{4,9,6, 1}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
            boolean clampIsOnTheRight = false; // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{5,6,4, 0, clampIsOnTheRight ? 0: 1}, // Left half
            	{4,6,4, 0, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
    			
    			{2,7,8, 1, 1, 0}, 
    			{2,6,8, 2, 2, 0}, {3,6,8, 2, 2, 0}, 
    			{2,6,7, 1, 1, 1}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = Blocks.stonebrick;
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{4,1,6}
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
				
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
					}
				}
            }
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Front face
        			{1,7,2, 2}, {2,7,2, 2}, 
        			{1,6,2, 2}, {2,6,2, 2}, 
        			{1,5,2, 2}, {2,5,2, 2}, 
        			{1,4,2, 2}, {2,4,2, 2}, 
        			{1,3,2, 2}, 
        			{1,2,2, 2}, 
        			{1,1,2, 2}, 
        			// Left face
        			{0,7,8, 3}, {0,7,6, 3}, 
        			{0,6,8, 3}, {0,6,7, 3}, {0,6,6, 3}, 
        			{0,5,7, 3}, {0,5,6, 3}, 
        			{0,4,6, 3}, 
        			// Right wall
        			{8,7,3, 1}, {8,7,4, 1}, {8,7,9, 1}, 
        			{8,6,3, 1}, {8,6,9, 1}, 
        			{8,5,9, 1}, 
        			{8,4,9, 1}, 
        			// Back wall
        			{4,7,10, 0}, 
        			{3,6,10, 0}, {4,6,10, 0}, 
        			{3,5,10, 0}, {4,5,10, 0}, 
        			{3,4,10, 0}, 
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
            		                  {4,6,8}, {5,6,8}, {6,6,8}, 
            		         {3,6,7}, {4,6,7}, {5,6,7}, {6,6,7}, 
            		{2,6,6}, {3,6,6}, {4,6,6}, {5,6,6}, {6,6,6}, 
            		         {3,6,5}, {4,6,5}, {5,6,5}, {6,6,5}, 
            		                                    {6,6,4}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{4,1,1, 3}, {7,7,6, 1}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}

	
	// --- Grove Engineer's House --- //
	// designed by BluSunrize, AstroTibs, and THASSELHOFF

	public static class GroveEngineersHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"  FFFFFFFFF  ",
    			"     F       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public GroveEngineersHouse() {}

		public GroveEngineersHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GroveEngineersHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveEngineersHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{11,0,1}, 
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
            	{5,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Back porch
    			{2,0,10, 10,0,15}, 
    			// Foundation
    			{2,0,9, 3,0,9}, {5,0,9, 10,0,9}, 
    			{2,0,4, 2,0,8}, {10,0,4, 10,0,8}, 
    			{2,0,3, 4,0,3}, {6,0,3, 10,0,3}, 
    			// Front porch 
    			{2,0,1, 6,0,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		

    		// Stained Terracotta, or Concrete if white
        	Block concreteOrTerracottaBlock = Blocks.stained_hardened_clay; int concreteOrTerracottaMeta = GeneralConfig.useVillageColors ? townColor3 : 6; // Pink
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor3 : 6); // Pink
        	if (concreteOrTerracottaMeta==0 && tryConcrete != null) {concreteOrTerracottaBlock = (Block) tryConcrete[0]; concreteOrTerracottaMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{3,7,9, 9,7,9}, 
            	{3,6,9, 3,6,9}, {6,6,9, 6,6,9}, {9,6,9, 9,6,9}, 
            	{3,5,9, 9,5,9}, 
            	{3,3,9, 9,3,9}, 
            	{3,1,9, 3,2,9}, {5,1,9, 5,2,9}, 
            	{7,2,9, 9,2,9}, 
            	{6,1,9, 9,1,9}, 
            	// Right wall
            	{10,9,5, 10,9,5}, {10,9,7, 10,9,7}, 
            	{10,8,4, 10,8,5}, {10,8,7, 10,8,8}, 
            	{10,7,4, 10,7,8}, 
            	{10,6,4, 10,6,4}, {10,6,8, 10,6,8}, 
            	{10,5,4, 10,5,8}, 
            	{10,3,4, 10,3,8}, 
            	{10,2,4, 10,2,4}, {10,2,8, 10,2,8}, 
            	{10,1,4, 10,1,8}, 
            	// Left wall
            	{7,5,4, 7,8,5}, 
            	{2,9,7, 2,9,7}, 
            	{2,9,5, 2,9,5}, 
            	{2,8,4, 2,8,5}, 
            	{2,7,3, 2,7,5}, {2,7,7, 2,8,8}, 
            	{2,5,7, 2,5,8}, 
            	{2,3,4, 2,3,8}, 
            	{2,2,4, 2,2,4}, {2,2,8, 2,2,8}, 
            	{2,1,4, 2,1,8}, 
            	// Front wall
            	{6,8,6, 6,8,6}, 
            	{3,5,6, 3,7,6}, {4,7,6, 5,7,6}, {6,5,6, 6,7,6}, {8,5,3, 9,5,3}, {8,7,3, 9,7,3}, 
            	{3,3,3, 9,3,3}, 
            	{3,1,3, 4,1,3}, {4,2,3, 4,2,3}, {6,1,3, 9,1,3}, {6,2,3, 6,2,3}, {9,2,3, 9,2,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteOrTerracottaBlock, concreteOrTerracottaMeta, concreteOrTerracottaBlock, concreteOrTerracottaMeta, false);	
    		}
            
            
            // Treated Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	Block trymodblock = Block.getBlockFromName(ModObjects.woodenDecoration_IE);
			if (trymodblock != null) {biomeFenceBlock = trymodblock; biomeFenceMeta = 1;} // Meta 1 for Treated Wood Fence
            for(int[] uvwuvw : new int[][]{
            	// Back porch
            	{2,1,10, 2,1,15}, {3,1,15, 9,1,15}, {10,1,10, 10,1,15}, 
            	// Balcony
            	{2,5,3, 2,6,5}, {3,5,3, 6,5,3}, 
            	// Front porch
            	{2,1,2, 2,1,2}, {6,1,1, 6,1,2}, 
            	{2,1,1, 4,1,1}, 
            	// Interior pole
            	{8,1,7, 8,5,7}, 
            	// Roof supports
            	{2,6,10, 2,6,10}, {10,6,10, 10,6,10}, 
            	{1,6,9, 1,6,9}, {11,6,9, 11,6,9}, 
            	{1,6,6, 1,6,6}, 
            	{1,6,3, 1,6,3}, {11,6,3, 11,6,3}, 
            	{2,6,2, 2,6,2}, {7,6,2, 7,6,2}, {10,6,2, 10,6,2}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{2,8,9, 10,8,9, 2}, 
        		{2,9,8, 10,9,8, 2}, 
        		{2,10,7, 10,10,7, 2}, 
        		{2,10,5, 10,10,5, 3}, 
        		{2,9,4, 10,9,4, 3}, 
        		{2,8,3, 10,8,3, 3}, 
        		// Balcony ceiling
        		{3,8,4, 6,8,4, 2+4}, 
        		{3,7,3, 6,7,3, 2+4}, 
        		// Table
        		{3,1,5, 3,1,5, 2+4}, {3,1,7, 3,1,7, 3+4}, 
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
    		
    		
    		// Nether Brick Slab (upper)
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{1,7,11, 2,7,11}, {10,7,11, 11,7,11}, 
    			{0,7,9, 0,7,10}, {12,7,9, 12,7,10}, 
    			{0,7,2, 0,7,3}, {12,7,2, 12,7,3}, 
    			{1,7,1, 2,7,1}, {10,7,1, 11,7,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower)
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{2,11,6, 10,11,6}, 
    			// Trim
    			{3,7,11, 9,7,11}, 
    			{0,7,4, 0,7,8}, {12,7,4, 12,7,8}, 
    			{3,7,1, 9,7,1}, 
    			// Corners
    			{0,8,11, 0,8,11}, {12,8,11, 12,8,11}, 
    			{0,8,1, 0,8,1}, {12,8,1, 12,8,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof horns
    			{0,11,6, 0+4}, {1,11,6, 1}, {11,11,6, 0}, {12,11,6, 1+4}, 
    			
    			// Left trim
    			{1,10,5, 3}, {1,10,6, 0+4}, {1,10,7, 2}, 
    			{1,9,4, 3}, {1,9,5, 2+4}, {1,9,7, 3+4}, {1,9,8, 2}, 
    			{1,8,3, 3}, {1,8,4, 2+4}, {1,8,8, 3+4}, {1,8,9, 2}, 
    			// Right trim
    			{11,10,5, 3}, {11,10,6, 1+4}, {11,10,7, 2}, 
    			{11,9,4, 3}, {11,9,5, 2+4}, {11,9,7, 3+4}, {11,9,8, 2}, 
    			{11,8,3, 3}, {11,8,4, 2+4}, {11,8,8, 3+4}, {11,8,9, 2}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Roof trim
        		{1,7,10, 11,7,10}, 
        		{1,7,3, 1,7,9}, {11,7,3, 11,7,9}, 
        		{1,7,2, 11,7,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{3,8,7, 9,8,8}, 
            	{3,8,5, 6,8,5}, {8,8,4, 9,8,5}, 
            	// Table
            	{3,1,6, 3,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Attic
            	{3,10,6, 9,10,6}, 
            	{3,9,5, 9,9,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
			// Lanterns (Immersive Engineering)
    		blockObject = ModObjects.chooseModLanternBlock(true); Block lanternHangingBlock = (Block)blockObject[0]; int lanternHangingMeta = (Integer)blockObject[1];
    		blockObject = ModObjects.chooseModLanternBlock(false); Block lanternSittingBlock = (Block)blockObject[0]; int lanternSittingMeta = (Integer)blockObject[1];
			trymodblock = Block.getBlockFromName(ModObjects.metalDecoration_IE);
			boolean lanternValid = trymodblock != null;
			if (lanternValid)
			{
				lanternHangingBlock = trymodblock;
				lanternSittingBlock = trymodblock;
				lanternSittingMeta = 2; // Meta 2 for Lantern
			}
			for (int[] uvwh : new int[][]{
				// 1 = hanging, 0 = sitting
				
				// Front porch
				{2,2,1, 0}, {4,2,1, 0}, {6,2,1, 0}, 
				// Balcony
				{6,6,3, 0}, 
				// Downstairs
				{4,3,4, 1}, {6,3,4, 1}, 
				// Upstairs
				{8,6,7, 0}, 
				// Back porch
				{2,2,15, 0}, {5,2,15, 0}, {7,2,15, 0}, {10,2,15, 0}, 
				{2,2,12, 0},                           {10,2,12, 0}, 
				})
			{
				if (lanternValid)
				{
					int posX = this.getXWithOffset(uvwh[0], uvwh[2]);
			        int posY = this.getYWithOffset(uvwh[1]);
			        int posZ = this.getZWithOffset(uvwh[0], uvwh[2]);
			    
				    // Set the block down
				    world.setBlock(posX, posY, posZ, lanternSittingBlock, lanternSittingMeta, 2);
				    
				    // Obtain the Tile Entity and assign the orientation
				    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
					if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
					
					NBTTagCompound NBTTagCompound = new NBTTagCompound();
					tileEntity.writeToNBT(NBTTagCompound);
					// Set the information here. May be redundant, but better safe than sorry
				    NBTTagCompound.setInteger(Reference.KEY_facing, 1-uvwh[3]);
				    NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_Lantern);
				    NBTTagCompound.setInteger(Reference.KEY_x, posX);
				    NBTTagCompound.setInteger(Reference.KEY_y, posY);
				    NBTTagCompound.setInteger(Reference.KEY_z, posZ);
				    
			    	tileEntity.readFromNBT(NBTTagCompound);
			    	
			    	world.setTileEntity(posX, posY, posZ, tileEntity);
				}
				else
				{
					this.placeBlockAtCurrentPosition(world, uvwh[3]==1 ? lanternHangingBlock : lanternSittingBlock, uvwh[3]==1 ? lanternHangingMeta : lanternSittingMeta, uvwh[0], uvwh[1], uvwh[2], structureBB);
				}
			}
	    	
    		
			// Coke Oven
	        Block cokeBrickBlock = Blocks.stonebrick;
	        int cokeBrickMeta = 0;
	  		trymodblock = Block.getBlockFromName(ModObjects.stoneDecoration_IE);
	  		boolean cokeBrickValid = trymodblock != null;
			if (cokeBrickValid) {cokeBrickBlock = trymodblock; cokeBrickMeta = 1;} // Meta 1 for Coke Bricks
			
			for (int[] uvw : new int[][]{ // Position of the bottom center of the oven multiblock
				{7,1,12}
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
				
				for (int u=-1; u<=1; u++) {
					for (int w=-1; w<=1; w++) {
						float columnHeightRandom = randomFromXYZ.nextFloat();
						int columnHeight = 0;
						if (columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 3))
						{
							columnHeight = columnHeightRandom > COKE_BRICK_DROPOUT_CHANCE ? 3 : columnHeightRandom > Math.pow(COKE_BRICK_DROPOUT_CHANCE, 2) ? 2 : 1;
							this.fillWithMetadataBlocks(world, structureBB,
									uvw[0]+u, uvw[1], uvw[2]+w,
									uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,
									cokeBrickBlock, cokeBrickMeta,
									cokeBrickBlock, cokeBrickMeta, false);
			    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(cokeBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvw[0]+u, uvw[1], uvw[2]+w, uvw[0]+u, uvw[1]+columnHeight-1, uvw[2]+w,});
						}
					}
				}
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Upstairs Frame
            	{2,5,6, 2,10,6}, {7,5,3, 7,7,3}, {10,8,6, 10,10,6}, 
            	// Downstairs Frame
            	{2,1,9, 2,7,9}, {10,1,9, 10,7,9}, 
            	{2,1,3, 2,4,3}, {10,1,3, 10,7,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
    			// Frame
    			{3,4,9, 9,4,9}, 
    			{3,4,3, 9,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
        	// Stripped Log (Across)
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,8,6, 9,8,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Frame
            	{2,4,4, 2,4,8}, {10,4,4, 10,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Treated Planks
    		Block tryIETreatedWood = Block.getBlockFromName(ModObjects.treatedWood_IE);
    		boolean usingIETreatedWoodPlanks = tryIETreatedWood != null;
            Block treatedPlankBlock = biomePlankBlock; int treatedPlankMeta = biomePlankMeta;
			if (usingIETreatedWoodPlanks) {treatedPlankBlock = tryIETreatedWood; treatedPlankMeta = 0;} // Meta 0 for Treated Horizontal Planks
            for(int[] uvwuvw : new int[][]{
            	// Upstairs
            	{3,4,8, 5,4,8}, 
            	{3,4,7, 7,4,7}, 
            	{3,4,4, 9,4,6}, 
            	// Stairwell
            	{9,1,8, 9,1,8}, 
            	// Downstairs
            	{4,0,9, 4,0,9}, 
            	{3,0,4, 9,0,8}, 
            	{5,0,3, 5,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], treatedPlankBlock, treatedPlankMeta, treatedPlankBlock, treatedPlankMeta, false);	
            }
            
        	
            // Treated wood stairs
            Block treatedWoodenStairsBlock = biomeWoodStairsBlock;
            trymodblock = Block.getBlockFromName(ModObjects.woodenStairs_IE);
			if (trymodblock != null) {treatedWoodenStairsBlock = trymodblock;} // Meta 0 for Treated Horizontal Planks
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Stairwell
        		{9,1,7, 3}, {8,2,8, 1}, {7,3,8, 1}, {6,4,8, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, treatedWoodenStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB); 
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{3,5,7}, {3,5,8}, 
        		{8,5,4}, {9,5,4}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		// Upstairs
        		{8,6,3}, {9,6,3}, 
        		{4,6,9}, {5,6,9}, {7,6,9}, {8,6,9}, 
        		{2,6,7}, {2,6,8}, {10,6,5}, {10,6,6}, {10,6,7}, 
        		// Downstairs
        		{6,2,9}, 
        		{2,2,5}, {2,2,6}, {2,2,7}, {10,2,5}, {10,2,6}, {10,2,7}, 
        		{3,2,3}, {7,2,3}, {8,2,3}, 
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
            	{5,1,3, 2, 1, 1}, 
            	// Balcony
            	{4,5,6, 0, 1, 0}, {5,5,6, 0, 1, 1}, 
            	// Back
            	{4,1,9, 0, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
        	// Wooden Storage Crate
        	// First set it as a chest
        	Block woodenStorageCrateBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	int crateOrBarrelOrChest = 0; // 0 = Chest, 1 = Barrel, 2 = IE Crate
        	// Then check to see if IE storage crates can be used
        	trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE);
        	if (trymodblock != null)
        	{
        		// It will be an IE Storage Crate
        		crateOrBarrelOrChest = 2;
        		woodenStorageCrateBlock = trymodblock;
        	}
        	else
        	{
        		trymodblock = ModObjects.chooseModBarrelBlock();
        		if (trymodblock != null)
            	{
        			// It will be a Barrel
        			crateOrBarrelOrChest = 1;
        			woodenStorageCrateBlock = trymodblock;
            	}
        	}
        	// Retrieve chest loot based on whether IE is installed
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(crateOrBarrelOrChest==2 ? Reference.IE_CRATE : random.nextBoolean() ? Reference.VN_TOOLSMITH : Reference.VN_MASON);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=forward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	
    			// Front of building
    			{7,0,1, 1, -1, 0}, 
    			{9,0,2, 2, -1, 0}, 
    			// Interior
    			{3,1,4, 1, 1, 0}, 
    			// Back porch
    			{4,1,12, 2, -1, 0}, 
            })
            {
    			// Don't place a chest, to prevent three chest blocks from abutting one another
    			if (crateOrBarrelOrChest==0 && uvwoor[5]==1) {continue;} 
    			
    			// Place the block and set the meta as appropriate
    			this.placeBlockAtCurrentPosition(world, woodenStorageCrateBlock, crateOrBarrelOrChest==2 ? 4 : 0, uvwoor[0], uvwoor[1], uvwoor[2], structureBB);
    			if (crateOrBarrelOrChest < 2)
    			{
    				world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]), StructureVillageVN.chooseFurnaceMeta(uvwoor[crateOrBarrelOrChest == 1 ? 4 : 3], this.coordBaseMode), 2);
    			}
    			
    			// Grab the tile entity so that you can cram it with goodies
    			TileEntity te = world.getTileEntity(this.getXWithOffset(uvwoor[0], uvwoor[2]), this.getYWithOffset(uvwoor[1]), this.getZWithOffset(uvwoor[0], uvwoor[2]));
    			if (te instanceof IInventory)
            	{
    				// Only add loot if the chest hasn't had loot added before
    				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
    				{
    					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
    				}
            	}
            }
    		
    		
            // Engineer's Workbench
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block engineersWorkbenchBlock = (Block)blockObject[0]; int engineersWorkbenchMeta = (Integer)blockObject[1];
            trymodblock = Block.getBlockFromName(ModObjects.woodenDevice_IE); // Meta 5 for Engineer's Workbench
            boolean isEngineersWorkbench = trymodblock != null;
            if (isEngineersWorkbench)
            {
            	engineersWorkbenchBlock = trymodblock;
            	engineersWorkbenchMeta = 5;
            }
            boolean clampIsOnTheRight = true; // This applies to ALL WORKBENCHES!
            for (int[] uvwmc : new int[][]{
            	// Orientation - 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// This is the clamp piece - 0=no, 1=yes
            	
            	{6,1,8, 2, clampIsOnTheRight ? 0: 1}, // Left half
            	{7,1,8, 2, clampIsOnTheRight ? 1: 0}, // Right half
            	})
            {
            	if (isEngineersWorkbench)
            	{
            		int posX = this.getXWithOffset(uvwmc[0], uvwmc[2]);
                    int posY = this.getYWithOffset(uvwmc[1]);
                    int posZ = this.getZWithOffset(uvwmc[0], uvwmc[2]);
                    int facing = StructureVillageVN.chooseFurnaceMeta(uvwmc[3], this.coordBaseMode);
                    boolean thisIsTheClampPart = uvwmc[4]==1;
                    
                    boolean dummy = !thisIsTheClampPart;
            		int dummyOffset = 0;
                    switch (uvwmc[3])
                    {
                    case 0: // Fore-facing
                    	dummyOffset = clampIsOnTheRight ? 1 : -1;
                    	break;
                    case 1: // Right-facing
                    	dummyOffset = (this.coordBaseMode==0 || this.coordBaseMode==3) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    case 2: // Back-facing
                    	dummyOffset = clampIsOnTheRight ? -1 : 1;
                    	break;
                    case 3: // Left-facing
                    	dummyOffset = (this.coordBaseMode==1 || this.coordBaseMode==2) ? (clampIsOnTheRight ? -1 : 1) : (clampIsOnTheRight ? 1 : -1);
                    	break;
                    }
                    
                    // Set the block
                    world.setBlock(posX, posY, posZ, engineersWorkbenchBlock, engineersWorkbenchMeta, 2);
                    
                    // Obtain the Tile Entity and assign the orientation
                    TileEntity tileEntity = world.getTileEntity(posX, posY, posZ);
                    if (tileEntity==null) {continue;} // Skip if modded tileentity isn't found
                    
            		NBTTagCompound NBTTagCompound = new NBTTagCompound();
            		tileEntity.writeToNBT(NBTTagCompound);
            		// Set the information here. May be redundant, but better safe than sorry
            		NBTTagCompound.setTag(Reference.KEY_inventory, new NBTTagCompound());
            		
            		NBTTagCompound.setBoolean(Reference.KEY_dummy, dummy);
            		NBTTagCompound.setInteger(Reference.KEY_dummyOffset, dummyOffset);
            		
            		NBTTagCompound.setInteger(Reference.KEY_facing, facing);
            		NBTTagCompound.setString(Reference.KEY_id, Reference.KEY_ImmersiveEngineering_ModWorkbench);
            		NBTTagCompound.setInteger(Reference.KEY_x, posX);
            		NBTTagCompound.setInteger(Reference.KEY_y, posY);
            		NBTTagCompound.setInteger(Reference.KEY_z, posZ);
            		
            		tileEntity.readFromNBT(NBTTagCompound);
            		
            		world.setTileEntity(posX, posY, posZ, tileEntity);
            	}
            	else
            	{
            		if (uvwmc[4]==1) {continue;} // Place only a crafting table on the non-clamp half
            		this.placeBlockAtCurrentPosition(world, engineersWorkbenchBlock, engineersWorkbenchMeta, uvwmc[0], uvwmc[1], uvwmc[2], structureBB);
            	}
            }
    		
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		// Downstairs
            		{3,1,8}, {4,1,8}, {5,1,8},
            		         {4,1,7}, {5,1,7}, {6,1,7}, {7,1,7}, 
            		         {4,1,6}, {5,1,6}, {6,1,6}, {7,1,6}, {8,1,6}, {9,1,6}, 
            		         {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, {9,1,5}, 
            		         {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4}, {8,1,4}, {9,1,4}, 
            		// Stairs
            		{9,2,7}, {9,2,8}, {8,3,8}, {7,4,8}, {6,5,8}, 
            		// Upstairs
            		{4,5,8}, {5,5,8}, 
            		{4,5,7}, {5,5,7}, {6,5,7}, {7,5,7}, 
            		                           {7,5,6}, {8,5,6}, {9,5,6},
            		                                    {8,5,5}, {9,5,5}, 
            		// Balcony
                    {3,5,4}, {4,5,4}, {5,5,4}, {6,5,4}, 
            		{3,5,3}, {4,5,3}, {5,5,3}, {6,5,3}, 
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
            	int profession = 3, career = 3 + random.nextInt(2); // Toolsmith or Mason
            	if (ModConfigs.immersiveengineeringEngineerID != -1) {profession = ModConfigs.immersiveengineeringEngineerID; career = 0;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, profession, career, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
                
            	// Item Frame
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{5,3,3, 2}, 
                	})
                {
                	int x = this.getXWithOffset(uvwo[0], uvwo[2]);
                	int y = this.getYWithOffset(uvwo[1]);
                	int z = this.getZWithOffset(uvwo[0], uvwo[2]);
                	EntityItemFrame itemFrame = new EntityItemFrame(world, x, y, z, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode));
                	
                	if (itemFrame.onValidSurface())
                	{
                    	// Set item
                		Item engineersHammer_IE = FunctionsVN.getItemFromName(ModObjects.tool_IE);
                		if (engineersHammer_IE == null) {engineersHammer_IE = Items.stone_pickaxe;}
                		
                    	itemFrame.setDisplayedItem(new ItemStack(engineersHammer_IE));
                		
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
        protected int getVillagerType (int number) {return ModConfigs.immersiveengineeringEngineerID == -1 ? 3 : ModConfigs.immersiveengineeringEngineerID;}
	}
}
