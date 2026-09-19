package astrotibs.villagenames.village.modstructures;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.banner.TileEntityBanner;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraftforge.common.ChestGenHooks;

public class Rats {
	
	// --- Plains Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class PlainsPlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"  FFF  ",
    			"  FFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsPlagueDoctorHouse() {}

		public PlainsPlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsPlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsPlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1WhiteMeta = GeneralConfig.useVillageColors ? this.townColor : 0;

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
            	{2,0,1, 0}, {4,0,1, 1}, 
            	{2,0,0, 0}, {3,0,0, 3}, {4,0,0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{2,0,7, 4,0,7}, 
    			{1,0,3, 1,0,6}, {5,0,3, 5,0,6}, 
    			{2,0,2, 2,0,2}, {3,0,1, 3,0,1}, {4,0,2, 4,0,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,2, 3,0,2}, 
            	{2,0,3, 4,0,6}, 
            	// Roof apex
            	{3,5,1, 3,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Corner posts
            	{1,0,7, 1,3,7}, {5,0,7, 5,3,7}, 
            	{1,0,2, 1,3,2}, {5,0,2, 5,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Frame
    			{2,4,2, 4,4,2}, 
    			{2,4,7, 4,4,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{0,3,1, 0,3,8, 0}, {6,3,1, 6,3,8, 1}, 
        		{1,4,1, 1,4,8, 0}, {5,4,1, 5,4,8, 1}, 
        		{2,5,1, 2,5,8, 0}, {4,5,1, 4,5,8, 1}, 
        		// Roof trim
        		{1,3,1, 1,3,1, 1+4}, {1,3,8, 1,3,8, 1+4}, 
        		{2,4,1, 2,4,1, 1+4}, {2,4,8, 2,4,8, 1+4}, 
        		{4,4,1, 4,4,1, 0+4}, {4,4,8, 4,4,8, 0+4}, 
        		{5,3,1, 5,3,1, 0+4}, {5,3,8, 5,3,8, 0+4}, 
        		// Ceiling
        		{2,4,6, 4,4,6, 3+4}, 
        		{2,4,4, 2,4,5, 1+4}, {4,4,4, 4,4,5, 0+4}, 
        		{2,4,3, 4,4,3, 2+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof apex
            	{3,6,1, 3,6,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
        	
            
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{1,2,4}, 
        		{1,2,5}, 
        		{5,2,4}, 
        		{5,2,5}, 
        		{3,2,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{4,1,6, 4,2,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
            
            // Stained Terracotta - white
        	for(int[] uvwuvwc : new int[][]{
        		// Back wall
        		{2,1,7, 2,3,7}, {3,3,7, 3,3,7}, {3,1,7, 3,1,7}, {4,1,7, 4,3,7}, 
        		// Left wall
        		{1,3,3, 1,3,6}, 
        		{1,2,3, 1,2,3}, {1,2,6, 1,2,6}, 
        		{1,1,3, 1,1,6}, 
        		// Right wall
        		{5,3,3, 5,3,6}, 
        		{5,2,3, 5,2,3}, {5,2,6, 5,2,6}, 
        		{5,1,3, 5,1,6}, 
        		// Front wall
        		{2,1,2, 2,3,2}, {3,3,2, 3,3,2}, {4,1,2, 4,3,2}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, color1WhiteMeta, Blocks.stained_hardened_clay, color1WhiteMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,4,4}, 
            	{3,4,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,6, 2}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{4,1,4, 0, color1WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats); 
    		if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{2,1,3, 0}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{2,1,6}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{3,1,2, 2, 1, 1}, 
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{2,1,5}, {3,1,5}, {4,1,5}, 
            		{2,1,4}, {3,1,4}, 
            		{3,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Desert Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class DesertPlagueDoctorHouse extends StructureVillageVN.VNComponent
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
    			"    FFF  ",
    			"    FFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public DesertPlagueDoctorHouse() {}

		public DesertPlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static DesertPlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new DesertPlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1WhiteMeta = GeneralConfig.useVillageColors ? this.townColor : 0;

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
    			{4,0,1, 0}, {6,0,1, 1}, 
    			{4,0,0, 3}, {5,0,0, 3}, {6,0,0, 3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
    		
    		
    		// Planks
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{5,0,1, 5,0,2}, 
    			{2,0,3, 6,0,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
    		}
    		
        	
        	// Cut sandstone - via logs (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// House frame
        		{1,0,8, 1,4,8}, {7,0,8, 7,4,8}, 
        		{1,0,2, 1,4,2}, {7,0,2, 7,4,2}, 
        		// Crenelations
        		{3,4,8, 3,4,8}, {5,4,8, 5,4,8}, 
        		{1,4,6, 1,4,6}, {7,4,6, 7,4,6}, 
        		{1,4,4, 1,4,4}, {7,4,4, 7,4,4}, 
        		{3,4,2, 3,4,2}, {5,4,2, 5,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		{1,0,3, 1,0,7}, {7,0,3, 7,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
        	
        	
        	// Cut sandstone - via logs (across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
        	for(int[] uvwuvw : new int[][]{
        		{2,0,8, 6,0,8}, 
        		{2,0,2, 4,0,2}, {6,0,2, 6,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
        	
            
        	// Smooth Sandstone, part 1
        	blockObject = ModObjects.chooseModSmoothSandstoneBlock(this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneBlock = (Block) blockObject[0]; int biomeSmoothSandstoneMeta = (Integer) blockObject[1]; 
        	for(int[] uvwuvw : new int[][]{
        		// Under lanterns
        		{2,1,2, 4,1,2}, 
        		{2,1,8, 6,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, biomeSmoothSandstoneBlock, biomeSmoothSandstoneMeta, false);	
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,2,2}, 
        		{5,2,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
        	// Smooth Sandstone, part 2
        	for(int[] uvwuvw : new int[][]{
        		// Back wall
        		{2,3,8, 6,3,8}, 
        		{2,2,8, 2,2,8}, {4,2,8, 4,2,8}, {6,2,8, 6,2,8}, 
        		// Left wall
        		{1,3,3, 1,3,7}, 
        		{1,2,3, 1,2,3}, {1,2,5, 1,2,5}, {1,2,7, 1,2,7}, 
        		{1,1,3, 1,1,7}, 
        		// Right wall
        		{7,3,3, 7,3,7}, 
        		{7,2,3, 7,2,3}, {7,2,5, 7,2,5}, {7,2,7, 7,2,7}, 
        		{7,1,3, 7,1,7}, 
        		// Front wall
        		{2,3,2, 6,3,2}, 
        		{2,2,2, 2,2,2}, 
        		{4,2,2, 4,2,2}, 
        		{6,1,2, 6,2,2}, 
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
        		// Roof lining
        		{2,4,8}, {4,4,8}, {6,4,8}, 
        		{1,4,7}, {7,4,7}, 
        		{1,4,5}, {7,4,5}, 
        		{1,4,3}, {7,4,3}, 
        		{2,4,2}, {4,4,2}, {6,4,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCutSandstoneSlabLowerBlock, biomeCutSandstoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            	this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(biomeCutSandstoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvw, biomeCutSandstoneSlabLowerMeta);
            }
        	
        	
        	// Smooth Sandstone Slab (upper)
        	blockObject = ModObjects.chooseModSmoothSandstoneSlab(true, this.materialType==MaterialType.MESA); blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeSmoothSandstoneSlabTopBlock = (Block)blockObject[0]; int biomeSmoothSandstoneSlabTopMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
        		// Roof
        		{2,3,7, 6,3,7}, 
        		{2,3,6, 2,3,6}, {4,3,6, 4,3,6}, {6,3,6, 6,3,6}, 
        		{2,3,5, 6,3,5}, 
        		{2,3,4, 2,3,4}, {4,3,4, 4,3,4}, {6,3,4, 6,3,4}, 
        		{2,3,3, 6,3,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSmoothSandstoneSlabTopBlock, biomeSmoothSandstoneSlabTopMeta, biomeSmoothSandstoneSlabTopBlock, biomeSmoothSandstoneSlabTopMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Office
            	{5,1,7, 6,1,7}, 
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
            	
            	// Shutters
            	{3,2,1, 2, 1, 1}, 
            	{0,2,4, 3, 1, 1}, 
            	{0,2,6, 3, 1, 1}, 
            	{8,2,4, 1, 1, 1}, 
            	{8,2,6, 1, 1, 1}, 
            	{3,2,9, 0, 1, 1}, 
            	{5,2,9, 0, 1, 1}, 
            	// Roof
            	{3,3,6, 1, 1, 0}, {5,3,6, 3, 1, 0}, 
            	{3,3,4, 1, 1, 0}, {5,3,4, 3, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
        	
        	// Wood buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodButtonBlock = (Block)blockObject[0];
        	for(int[] uvwuvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Back wall
        		{2,3,9, 6,3,9, 0}, 
        		// Left wall
        		{0,3,3, 0,3,7, 3}, 
        		// Right wall
        		{8,3,3, 8,3,7, 1}, 
        		// Front wall
        		{2,3,1, 6,3,0, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), biomeWoodButtonBlock, StructureVillageVN.chooseButtonMeta(uvwuvwo[6], this.coordBaseMode), false);	
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,7, 2}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{3,1,5, 1, color1WhiteMeta},
            	{3,1,3, 1, color1WhiteMeta},
            	{6,1,4, 0, color1WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats); 
    		if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{2,1,7, 2}, 
                	{6,1,5, 3}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{4,1,7}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{2,1,6}, {3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, 
            		{4,1,5}, {5,1,5}, 
            		{2,1,4}, {4,1,4}, {5,1,4}, 
            		{4,1,3}, {5,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Taiga Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class TaigaPlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"         ",
    			" F     F ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			"  FFFFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaPlagueDoctorHouse() {}

		public TaigaPlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaPlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaPlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Upstairs
            	{2,4,3}, 
        		// Downstairs
            	{5,1,4}, {5,1,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Upstairs
            	{2,5,3}, 
        		// Downstairs
            	{5,2,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Entry steps
    			{3,0,0, 3,0,2}, 
    			// Floor
    			{2,0,3, 6,0,5}, 
    			// Back wall
    			{2,6,6, 6,6,6}, 
    			{2,5,6, 3,5,6}, {5,5,6, 6,5,6}, 
    			{2,3,6, 6,4,6}, 
    			{2,2,6, 3,2,6}, {5,2,6, 6,2,6}, 
    			{2,1,6, 6,1,6}, 
    			// Left wall
    			{1,1,2, 1,6,6}, 
    			// Right wall
    			{7,1,2, 7,6,6}, 
    			// Front wall
    			{2,6,2, 6,6,2}, 
    			{2,5,2, 3,5,2}, {5,5,2, 6,5,2}, 
    			{2,3,2, 6,4,2}, 
    			{4,2,2, 4,2,2}, {6,2,2, 6,2,2}, 
    			{2,1,2, 2,2,2}, {4,1,2, 6,1,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Frame corners
            	{1,1,7, 1,6,7}, {7,1,7, 7,6,7}, 
            	{1,1,1, 1,6,1}, {7,1,1, 7,6,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,6,0, 0,6,8}, 
            	{1,7,0, 1,7,8}, 
            	{2,8,0, 2,8,8}, 
            	{3,9,0, 3,9,8}, 
            	{4,10,0, 4,10,8}, 
            	{5,9,0, 5,9,8}, 
            	{6,8,0, 6,8,8}, 
            	{7,7,0, 7,7,8}, 
            	{8,6,0, 8,6,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{2,7,3, 2,7,5}, {6,7,3, 6,7,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front face
            	{2,7,1, 6,7,1}, 
            	{2,4,1, 6,4,1}, 
            	// Back face
            	{2,7,7, 6,7,7}, 
            	{2,4,7, 6,4,7}, 
            	// Ceiling
            	{3,7,4, 5,7,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{4,9,1}, {4,9,7}, 
        		{6,6,4}, 
            	{2,3,7}, {6,3,7}, 
            	{2,3,1}, {6,3,1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Under roof
            	{3,8,2, 3,8,6}, 
            	{4,9,2, 4,9,6}, 
            	{5,8,2, 5,8,6}, 
            	// Ceiling
            	{2,7,6, 6,7,6}, 
            	{2,7,2, 6,7,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		// Railing
        		{5,4,3}, 
        		{5,4,4}, 
        		// Upstairs windows
        		{4,8,6}, 
        		{4,8,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{3,7,3, 5,7,3}, 
            	{3,7,5, 5,7,5}, 
            	// Floor
            	{2,3,5, 3,3,5}, 
            	{2,3,3, 5,3,4}, 
            	// Stairs
            	{5,2,5, 5,2,5}, 
            	{6,1,4, 6,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Roof
            	{4,3,5}, 
            	{6,2,5}, 
            	{6,1,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		{5,2,2}, 
        		{4,2,6}, 
        		{4,5,2}, 
        		{4,5,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	// Shutters
            	{4,8,1, 2, 1, 1}, 
            	{3,5,1, 2, 1, 1}, {5,5,1, 2, 1, 1}, 
            	{4,2,1, 2, 1, 1}, {6,2,1, 2, 1, 1},
            	
            	{4,8,7, 0, 1, 1}, 
            	{3,5,7, 0, 1, 1}, {5,5,7, 0, 1, 1}, 
            	{3,2,7, 0, 1, 1}, {5,2,7, 0, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{5,1,1, 1}, 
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
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,5, 2}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{2,4,4, 2, color4WhiteMeta},
            	{3,4,3, 3, color4WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats); 
    		if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{2,1,3, 0}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{2,1,5}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{3,1,2, 2, 1, 0}, 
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{3,4,5}, 
            		{3,4,4}, {4,4,4}, 
            		
            		{5,1,5}, 
            		{2,1,4}, {3,1,4}, {4,1,4}, 
            		{3,1,3}, {4,1,3}, {5,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Savanna Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class SavannaPlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"    FFF    ",
    			"   FFFFF   ",
    			"  FFFFFFF  ",
    			" FFFFFFFFF ",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			"FFFFFFFFFFF",
    			" FFFFFFFFF ",
    			"  FFFFFFF  ",
    			"   FFFFF   ",
    			"    FPF    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SavannaPlagueDoctorHouse() {}

		public SavannaPlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SavannaPlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SavannaPlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1OrangeMeta = GeneralConfig.useVillageColors ? this.townColor : 1;
        	int color2YellowMeta = GeneralConfig.useVillageColors ? this.townColor2 : 4;
        	int color3BrownMeta = GeneralConfig.useVillageColors ? this.townColor3 : 12;
        	int color5WhiteMeta = GeneralConfig.useVillageColors ? this.townColor5 : 0;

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
            	{4,0,8, 6,0,8}, 
            	{3,0,7, 7,0,7}, 
            	{2,0,4, 8,0,6}, 
            	{3,0,3, 7,0,3}, 
            	{4,0,2, 6,0,2}, 
            	{5,0,1, 5,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Stained Terracotta - orange
        	for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{4,4,1}, {5,4,1}, {6,4,1}, {9,4,4}, {9,4,5}, {9,4,6}, {6,4,9}, {5,4,9}, {4,4,9}, {1,4,6}, {1,4,5}, {1,4,4},
        		{2,3,3}, {3,3,2}, {7,3,2}, {8,3,3}, {8,3,7}, {7,3,8}, {3,3,8}, {2,3,7}, 
        		{2,2,3}, {3,2,2}, {7,2,2}, {8,2,3}, {8,2,7}, {7,2,8}, {3,2,8}, {2,2,7}, 
        		{4,1,1}, {6,1,1}, {9,1,4}, {9,1,5}, {9,1,6}, {6,1,9}, {5,1,9}, {4,1,9}, {1,1,6}, {1,1,5}, {1,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, color1OrangeMeta, uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
        	// Stripped Log (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{5,4,2, 5,4,4}, {5,4,6, 5,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
    		blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
    		Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,5, 8,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
			
			
			// Torches
			for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
				{4,3,8, 1}, {6,3,8, 3}, 
				{2,3,6, 2}, {8,3,6, 2}, 
				{2,3,4, 0}, {8,3,4, 0}, 
				{4,3,2, 1}, {6,3,2, 3}, 
				{5,5,5, -1}, 
				}) {
				this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
			}
        	
        	
            // Stained Terracotta - yellow
        	for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,4,3}, {3,4,2}, {7,4,2}, {8,4,3}, {8,4,7}, {7,4,8}, {3,4,8}, {2,4,7}, 
        		{4,3,1}, {5,3,1}, {6,3,1}, {9,3,4}, {9,3,6}, {6,3,9}, {4,3,9}, {1,3,6}, {1,3,4}, 
        		{4,2,1}, {6,2,1}, {9,2,4}, {9,2,6}, {6,2,9}, {4,2,9}, {1,2,6}, {1,2,4}, 
        		{2,1,3}, {3,1,2}, {7,1,2}, {8,1,3}, {8,1,7}, {7,1,8}, {3,1,8}, {2,1,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, color2YellowMeta, uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Ceiling
            	{4,4,8}, {6,4,8}, 
            	{3,4,7}, {4,4,7}, {6,4,7}, {7,4,7}, 
            	{2,4,6}, {3,4,6}, {4,4,6}, {6,4,6}, {7,4,6}, {8,4,6}, 
            	{2,4,4}, {3,4,4}, {4,4,4}, {6,4,4}, {7,4,4}, {8,4,4}, 
            	{3,4,3}, {4,4,3}, {6,4,3}, {7,4,3}, 
            	{4,4,2}, {6,4,2}, 
            	
            	// Roof
            	{5,6,6}, 
            	{4,6,5}, {5,6,5}, {6,6,5}, 
            	{5,6,4}, 
            	
            	{4,5,8}, {5,5,8}, {6,5,8}, 
            	{3,5,7}, {7,5,7}, 
            	{2,5,6}, {8,5,6}, 
            	{2,5,5}, {8,5,5}, 
            	{2,5,4}, {8,5,4}, 
            	{3,5,3}, {7,5,3}, 
            	{4,5,2}, {5,5,2}, {6,5,2}, 
            	
            	{4,4,10}, {5,4,10}, {6,4,10}, 
            	{3,4,9}, {7,4,9}, 
            	{2,4,8}, {8,4,8}, 
            	{1,4,7}, {9,4,7}, 
            	{0,4,6}, {10,4,6}, 
            	{0,4,5}, {10,4,5}, 
            	{0,4,4}, {10,4,4}, 
            	{1,4,3}, {9,4,3}, 
            	{2,4,2}, {8,4,2}, 
            	{3,4,1}, {7,4,1}, 
            	{4,4,0}, {5,4,0}, {6,4,0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{4,6,7}, {5,6,7}, {6,6,7}, 
            	{3,6,6}, {4,6,6}, {6,6,6}, {7,6,6}, 
            	{3,6,5}, {7,6,5}, 
            	{3,6,4}, {4,6,4}, {6,6,4}, {7,6,4}, 
            	{4,6,3}, {5,6,3}, {6,6,3}, 
            	
            	{4,5,9}, {5,5,9}, {6,5,9}, 
            	{3,5,8}, {7,5,8}, 
            	{2,5,7}, {8,5,7}, 
            	{1,5,6}, {9,5,6}, 
            	{1,5,5}, {9,5,5}, 
            	{1,5,4}, {9,5,4}, 
            	{2,5,3}, {8,5,3}, 
            	{3,5,2}, {7,5,2}, 
            	{4,5,1}, {5,5,1}, {6,5,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{2,1,6}, 
            	{3,1,7}, 
            	{4,1,8}, 
            	{7,1,7}, 
            	{8,1,6}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Left windows
            	{0,3,5, 3, 1, 1}, 
            	{0,2,5, 3, 0, 1}, 
            	
            	// Right windows
            	{10,3,5, 1, 1, 1}, 
            	{10,2,5, 1, 0, 1}, 
            	
            	// Back windows
            	{5,3,10, 0, 1, 1}, 
            	{5,2,10, 0, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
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
    				{4,3,0, 2, 1, color3BrownMeta}, // Brown
    				{6,3,0, 2, 1, color3BrownMeta}, // Brown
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
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,5, 1}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{8,1,4, 2, color5WhiteMeta},
            	{6,1,8, 1, color5WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats);
            if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,1,3, 0}, 
                	{4,1,6, random.nextInt(4)}, 
                	{6,1,4, random.nextInt(4)}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{2,1,4}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{5,1,1, 2, 1, 1}, 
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{4,1,7}, {5,1,7}, {6,1,7}, 
            		{3,1,6}, {5,1,6}, {6,1,6}, {7,1,6}, 
            		{3,1,5}, {4,1,5}, {5,1,5}, {6,1,5}, {7,1,5}, 
            		{3,1,4}, {4,1,4}, {5,1,4}, {7,1,4}, 
            		{4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, 
            		{4,1,2}, {5,1,2}, {6,1,2}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Snowy Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class SnowyPlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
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
    			"   FFF   ",
    			"   FFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public SnowyPlagueDoctorHouse() {}

		public SnowyPlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyPlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyPlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color2WhiteMeta = GeneralConfig.useVillageColors ? this.townColor2 : 0;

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
            
            
            // Blue Ice
            Object[] blueIceObject = ModObjects.chooseModBlueIceBlock();
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blueIceObject[0], (Integer)blueIceObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeBlueIceBlock = (Block)blockObject[0]; int biomeBlueIceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ground
            	{3,0,9, 5,0,9}, 
            	{2,0,8, 6,0,8}, 
            	{1,0,5, 7,0,7}, 
            	{2,0,4, 6,0,4}, 
            	{3,0,3, 5,0,3}, 
            	{4,0,0, 4,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBlueIceBlock, biomeBlueIceMeta, biomeBlueIceBlock, biomeBlueIceMeta, false);	
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Snow Blocks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,3,1, 4,3,2}, 
            	{3,0,0, 3,1,0}, {5,0,0, 5,1,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,4,1}, 
            	{3,2,0}, {5,2,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Blocks, part 2
            for(int[] uvwuvw : new int[][]{
            	{3,0,1, 3,2,1}, 
            	{3,0,2, 3,3,2}, 
            	{2,0,3, 2,3,3}, 
            	{1,0,4, 1,3,4}, 
            	{0,0,5, 0,3,7}, 
            	{1,0,8, 1,3,8}, 
            	{2,0,9, 2,3,9}, 
            	{3,0,10, 5,3,10}, 
            	{6,0,9, 6,3,9}, 
            	{7,0,8, 7,3,8}, 
            	{8,0,5, 8,3,7}, 
            	{7,0,4, 7,3,4}, 
            	{6,0,3, 6,3,3}, 
            	{5,0,2, 5,3,2}, 
            	{5,0,1, 5,2,1}, 
            	
            	{3,4,3, 5,4,3}, 
            	{7,4,5, 7,4,7}, 
            	{3,4,9, 5,4,9}, 
            	{2,4,4, 2,4,4}, 
            	{6,4,4, 6,4,4}, 
            	{6,4,8, 6,4,8}, 
            	{2,4,8, 2,4,8}, 
            	{1,4,5, 1,4,5}, {1,4,7, 1,4,7}, 
            	
            	{2,5,5, 2,5,7}, 
            	{3,5,4, 5,5,8}, 
            	{6,5,5, 6,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
    		
    		
    		// Cobblestone
    		for(int[] uvw : new int[][]{
    			{1,4,6}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestone  = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    		}
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,5,6, 1,6,6}, 
            	{1,2,6, 1,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{1,1,6, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{2,1,8}, 
        		{3,1,9}, 
        		{6,1,8}, 
        		{7,1,7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{2,3,8}, {6,3,8}, 
        		{4,4,6}, 
        		{2,3,4}, {6,3,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{1,1,7, 1}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{7,1,5, 2, color2WhiteMeta},
            	{5,1,9, 1, color2WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats);
            if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,1,4, 1}, 
                	{5,1,5, 3}, 
                	{4,1,7, 2}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{1,1,5}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{4,1,2, 0, 1, 0}, 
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
	        		{3,4,10, 1}, {4,4,10, 2}, {5,4,10, 1}, 
	            	{2,4,9, 1}, {3,5,9, 0}, {4,5,9, 1}, {5,5,9, 0}, {6,4,9, 0}, 
	            	{1,4,8, 2}, {2,5,8, 1},             {4,6,8, 0}, {5,6,8, 0}, {6,5,8, 1}, {7,4,8, 0}, 
	        		            {1,5,7, 0},                         {4,6,7, 0}, {5,6,7, 0},             {7,5,7, 0}, {8,4,7, 1}, 
	        		                        {2,6,6, 0}, {3,6,6, 0}, {4,6,6, 3}, {5,6,6, 0}, {6,6,6, 0}, {7,5,6, 0}, {8,4,6, 1}, 
	        		            {1,5,5, 0},             {3,6,5, 0}, {4,6,5, 1}, {5,6,5, 0},             {7,5,5, 0}, {8,4,5, 0}, 
	        		{1,4,4, 1}, {2,5,4, 1},             {4,6,4, 0},                         {7,4,4, 0}, 
	        		{2,4,3, 0}, {3,5,3, 0}, {4,5,3, 1}, {5,5,3, 0}, {6,4,3, 0}, 
	            	{3,4,2, 0}, {4,4,2, 1}, {5,4,2, 0}, 
	            	{3,3,1, 0}, {5,3,1, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{3,1,8}, {4,1,8}, {5,1,8}, 
            		{2,1,7}, {3,1,7}, {5,1,7}, {6,1,7}, 
            		{2,1,6}, {3,1,6}, {4,1,6}, {5,1,6}, {6,1,6}, 
            		{2,1,5}, {3,1,5}, {4,1,5}, {6,1,5}, 
            		{2,1,4}, {4,1,4}, {5,1,4}, {6,1,4}, 
            		{3,1,3}, {4,1,3}, {5,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Jungle Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class JunglePlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"   FFF   ",
    			"  FFFFF  ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			" FFFFFFF ",
    			"  FFFFF  ",
    			"   FFF   ",
    			"    P    ",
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
    	
		public JunglePlagueDoctorHouse() {}

		public JunglePlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static JunglePlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new JunglePlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1WhiteMeta = GeneralConfig.useVillageColors ? this.townColor : 0;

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
            	{3,0,7, 5,0,7}, 
            	{2,0,6, 6,0,6}, 
            	{1,0,3, 7,0,5}, 
            	{2,0,2, 6,0,2}, 
            	{3,0,1, 5,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			{3,1,1, 3,3,1}, 
    			{2,1,2, 2,3,2}, 
    			{1,1,3, 1,3,3}, 
    			{1,1,4, 1,1,4}, {1,3,4, 1,3,4}, 
    			{1,1,5, 1,3,5}, 
    			{2,1,6, 2,3,6}, 
    			{3,1,7, 3,3,7}, 
    			{4,1,7, 4,1,7}, {4,3,7, 4,3,7}, 
    			{5,1,7, 5,3,7}, 
    			{6,1,6, 6,3,6}, 
    			{7,1,5, 7,3,5}, 
    			{7,1,4, 7,1,4}, {7,3,4, 7,3,4}, 
    			{7,1,3, 7,3,3}, 
    			{6,1,2, 6,3,2}, 
    			{5,1,1, 5,3,1}, 
    			{4,3,1, 4,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	// Roof
            	{0,3,3}, {0,3,4}, {0,3,5}, {1,3,6}, {2,3,7}, {3,3,8}, {4,3,8}, {5,3,8}, {6,3,7}, {7,3,6}, {8,3,5}, {8,3,4}, {8,3,3}, {7,3,2}, {6,3,1}, {5,3,0}, {4,3,0}, {3,3,0}, {2,3,1}, {1,3,2}, 
            	{3,4,2}, {4,4,2}, {5,4,2}, {6,4,3}, {6,4,4}, {6,4,5}, {5,4,6}, {4,4,6}, {3,4,6}, {2,4,5}, {2,4,4}, {2,4,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{3,4,1}, {4,4,1}, {5,4,1}, {6,4,2}, {6,4,2}, {7,4,3}, {7,4,4}, {7,4,5}, {6,4,6}, {5,4,7}, {4,4,7}, {3,4,7}, {2,4,6}, {1,4,5}, {1,4,4}, {1,4,3}, {2,4,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
            	// Roof
            	{3,5,5, 5,5,5, 2}, 
            	{3,5,4, 3,5,4, 0}, {5,5,4, 5,5,4, 1}, 
            	{3,5,3, 5,5,3, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwm : new int[][]{
        		{4,5,4, color1WhiteMeta},
            	})
            {
    			this.placeBlockAtCurrentPosition(world, Blocks.stained_glass, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation, isUpper, isVertical
            	// Orientation - Where the lip is when the trapdoor is horizontal
            	// 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	
            	{0,2,4, 3, 1, 1}, 
            	{8,2,4, 1, 1, 1}, 
            	{4,2,8, 0, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{2,1,5}, 
            	{3,1,6}, 
            	{6,1,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{3,4,5}, {5,4,5}, 
        		{3,4,3}, {5,4,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,1,6, 2}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{2,1,3, 2, color1WhiteMeta},
            	{6,1,3, 2, color1WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats);
            if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,1,5, 2}, 
                	{4,1,3, 3}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{5,1,6}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{4,1,1, 2, 1, 0}, 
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{4,1,5}, {5,1,5}, 
            		{3,1,4}, {4,1,4}, {5,1,4}, 
            		{3,1,3}, {5,1,3}, 
            		{3,1,2}, {4,1,2}, {5,1,2}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Swamp Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class SwampPlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"       ",
    			"FF     ",
    			"F      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 8;
    	
		public SwampPlagueDoctorHouse() {}

		public SwampPlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SwampPlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SwampPlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color3BlackMeta = GeneralConfig.useVillageColors ? this.townColor3 : 15;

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
    			{1,1,8, 1,6,8}, {5,1,8, 5,6,8}, 
    			{1,1,3, 1,6,3}, {5,1,3, 5,6,3}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
    		// Foot foundation
    		for(int[] uvw : new int[][]{
    			// Feet
    			{1,0,8}, {5,0,8}, 
    			{1,0,3}, {5,0,3}, 
    			})
    		{
    			this.func_151554_b(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwo : new int[][]{
        		{3,4,2}, {5,4,2}, 
        		{2,5,3}, {1,5,5}, 
        		{3,5,8}, 
        		{5,5,5}, 
        		{5,5,6}, 
        		})
            {
    			this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,5,2}, {5,5,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{1,7,3, 2,7,8}, 
    			{3,7,3, 3,7,4}, {3,7,7, 3,7,8}, 
    			{4,7,3, 5,7,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{1,8,3, 5,8,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, false);	
    			this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw, biomeCobblestoneSlabLowerMeta);
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		{0,7,9, 6,7,9, 2}, 
        		{0,7,3, 0,7,8, 0}, {6,7,3, 6,7,8, 1}, 
        		{0,7,2, 6,7,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry
            	{0,0,0, 0,0,1}, {1,0,1, 1,0,1}, 
            	// Back face
            	{2,6,8, 4,6,8}, 
            	{2,5,8, 2,5,8}, {4,5,8, 4,5,8}, 
            	{2,4,8, 4,4,8}, 
            	// Left face
            	{1,6,4, 1,6,7}, 
            	{1,5,4, 1,5,4}, {1,5,6, 1,5,7}, 
            	{1,4,4, 1,4,7}, 
            	// Right face
            	{5,6,4, 5,6,7}, 
            	{5,5,4, 5,5,4}, {5,5,7, 5,5,7}, 
            	{5,4,4, 5,4,7}, 
            	// Front face
            	{2,6,3, 4,6,3}, 
            	{3,5,3, 3,5,3}, 
            	{2,4,3, 3,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,3,4, 5,3,7}, 
            	{2,3,8, 2,3,8}, {4,3,8, 4,3,8}, 
            	{2,3,3, 2,3,3}, {4,3,3, 4,3,3}, 
            	{3,3,2, 5,3,2}, 
            	{5,3,1, 5,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front steps
        		{3,3,1, 0}, {4,3,1, 1+4}, 
        		{2,2,1, 0}, {3,2,1, 1+4}, 
        		{1,1,1, 0}, {2,1,1, 1+4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{3,3,3}, {3,3,8}, 
        		{3,7,5}, {3,7,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	{4,4,7}, 
            	{4,5,7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,4,7, 2}, 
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
//            		9,  // Cactus
//            		10, // Dead Bush
            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{4,6,7, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{3,4,4, 1, color3BlackMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats);
            if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{2,4,5, 1}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{2,4,7}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{4,4,3, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
    		
    		
        	// Vines
        	if (this.villageType==FunctionsVN.VillageType.JUNGLE || this.villageType==FunctionsVN.VillageType.SWAMP)
        	{
        		for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        			// Front facing
        			{1,6,9, 0},             {3,6,9, 0}, 
        			{1,5,9, 0},                         {4,5,9, 0}, 
        			{1,4,9, 0}, {2,4,9, 0},             {4,4,9, 0}, 
        			{1,3,9, 0}, {2,3,9, 0}, 
        			{1,2,9, 0}, 
        			{1,1,9, 0}, 
        			// Left facing
        			{0,6,3, 3}, {0,6,4, 3}, {0,6,5, 3}, {0,6,8, 3}, 
        			{0,5,3, 3}, {0,5,4, 3}, {0,5,5, 3}, 
        			{0,4,3, 3}, {0,4,4, 3}, 
        			{0,3,3, 3}, 
        			{0,2,3, 3}, 
        			// Right facing
        			{6,6,3, 1}, {6,6,6, 1}, {6,6,7, 1}, 
        			{6,5,3, 1}, {6,5,6, 1}, {6,5,7, 1}, 
        			{6,4,3, 1},             {6,4,7, 1}, {6,4,8, 1}, 
        			{6,3,3, 1},                         {6,3,8, 1}, 
        			{6,2,3, 1},                         {6,2,8, 1}, 
        			                                    {6,1,8, 1}, 
        			// Back facing
        			{1,6,2, 2}, {5,6,2, 2}, 
        			{1,5,2, 2}, 
        			{1,4,2, 2}, 
        			{1,3,2, 2}, 
        			{1,2,2, 2}, 
        			{1,1,2, 2}, 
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{2,4,6}, {3,4,6}, {4,4,6}, 
            		{3,4,5}, {4,4,5}, 
            		{4,4,4}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
	
	
	// --- Grove Plague Doctor House --- //
	// designed by THASSELHOFF

	public static class GrovePlagueDoctorHouse extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"         ",
    			"         ",
    			"  FFFFF  ",
    			"  FFFFF  ",
    			"  FFFFF  ",
    			"  FFFFF  ",
    			"  FFFFF  ",
    			"  FFFFF  ",
    			"   FFF   ",
    			"   FFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public GrovePlagueDoctorHouse() {}

		public GrovePlagueDoctorHouse(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GrovePlagueDoctorHouse buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GrovePlagueDoctorHouse(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	int color1WhiteMeta = GeneralConfig.useVillageColors ? this.townColor : 0;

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
            	{3,0,1, 0}, {5,0,1, 1}, 
            	{3,0,0, 0}, {4,0,0, 3}, {5,0,0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{2,0,3, 2,0,6}, {6,0,3, 6,0,6}, 
    			{3,0,2, 3,0,2}, {5,0,2, 5,0,2}, 
    			{4,0,1, 4,0,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			// Upper levels
    			{4,5,7, 4,7,7}, 
    			{4,5,2, 4,7,2}, 
    			// Corners
    			{2,0,7, 2,4,7}, {6,0,7, 6,4,7}, 
    			{2,0,2, 2,4,2}, {6,0,2, 6,4,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,3, 5,0,6}, 
            	{4,0,2, 4,0,2}, 
            	// Ceiling
            	{2,5,3, 2,5,6}, {6,5,3, 6,5,6}, 
            	{3,5,3, 5,6,6}, 
            	{3,4,6, 5,4,6}, 
            	{3,4,4, 3,4,5}, {5,4,4, 5,4,5}, 
            	{3,4,3, 5,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	{4,3,5, 2, 1, 0}, 
            	{4,3,4, 0, 1, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{3,7,2, 3,7,7, 0}, {5,7,2, 5,7,7, 1}, 
        		{2,6,2, 2,6,7, 0}, {6,6,2, 6,6,7, 1}, 
        		{1,5,2, 1,5,7, 0}, {7,5,2, 7,5,7, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
    		
    		// Stained Terracotta, or Concrete if white
        	Block concreteOrTerracottaBlock = Blocks.stained_hardened_clay; int concreteOrTerracottaMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteOrTerracottaMeta==0 && tryConcrete != null) {concreteOrTerracottaBlock = (Block) tryConcrete[0]; concreteOrTerracottaMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
        		// Back wall
    			{3,6,7, 3,6,7}, {5,6,7, 5,6,7}, 
    			{2,5,7, 3,5,7}, {5,5,7, 6,5,7}, 
    			{3,3,7, 5,4,7}, 
        		{3,2,7, 3,2,7}, {5,2,7, 5,2,7}, 
        		{3,1,7, 5,1,7}, 
    			// Left wall
        		{2,3,3, 2,3,6}, 
        		{2,2,3, 2,2,3}, {2,2,6, 2,2,6}, 
        		{2,1,3, 2,1,6}, 
    			// Right wall
        		{6,3,3, 6,3,6}, 
        		{6,2,3, 6,2,3}, {6,2,6, 6,2,6}, 
        		{6,1,3, 6,1,6}, 
    			// Front wall
    			{3,6,2, 3,6,2}, {5,6,2, 5,6,2}, 
    			{2,5,2, 3,5,2}, {5,5,2, 6,5,2}, 
    			{3,3,2, 5,4,2}, 
        		{3,1,2, 3,2,2}, {5,1,2, 5,2,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteOrTerracottaBlock, concreteOrTerracottaMeta, concreteOrTerracottaBlock, concreteOrTerracottaMeta, false);	
    		}
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		// Lower roof trim
        		{1,4,8, 7,4,8}, 
        		{1,4,2, 1,4,7}, {7,4,2, 7,4,7}, 
        		{1,4,1, 7,4,1}, 
        		// Horns
        		{4,8,8, 4,8,8}, 
        		{4,8,1, 4,8,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Horns
    			{4,8,9, 2+4}, 
    			{4,8,0, 3+4}, 
    			// Rear trim
    			{3,7,8, 0}, {4,7,8, 2+4}, {5,7,8, 1}, 
    			{2,6,8, 0}, {3,6,8, 1+4}, {5,6,8, 0+4}, {6,6,8, 1}, 
    			{1,5,8, 0}, {2,5,8, 1+4}, {6,5,8, 0+4}, {7,5,8, 1}, 
    			// Front trim
    			{3,7,1, 0}, {4,7,1, 3+4}, {5,7,1, 1}, 
    			{2,6,1, 0}, {3,6,1, 1+4}, {5,6,1, 0+4}, {6,6,1, 1}, 
    			{1,5,1, 0}, {2,5,1, 1+4}, {6,5,1, 0+4}, {7,5,1, 1}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
        	
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{0,4,8}, {1,4,9}, {7,4,9}, {8,4,8}, 
    			{0,4,1}, {1,4,0}, {7,4,0}, {8,4,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{4,8,2, 4,8,7}, 
    			// Corners
        		{0,5,9, 0,5,9}, {8,5,9, 8,5,9}, 
        		{0,5,0, 0,5,0}, {8,5,0, 8,5,0}, 
        		// Trim
        		{2,4,9, 6,4,9}, 
        		{0,4,2, 0,4,7}, {8,4,2, 8,4,7}, 
        		{2,4,0, 6,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{5,1,6, 5,2,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
    		
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Back windows
        		{4,2,7}, 
        		// Left windows
        		{2,2,5}, 
        		{2,2,4}, 
        		// Right windows
        		{6,2,5}, 
        		{6,2,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,4,4}, 
            	{4,4,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
        	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,1,6, 2}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{5,1,4, 0, color1WhiteMeta},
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
            
            
            // Rat trap
            Block ratTrapBlock = Block.getBlockFromName(ModObjects.ratTrap_Rats); 
    		if (ratTrapBlock != null) // Substitute with sitting lantern
    		{
    			for (int[] uvwo : new int[][]{
                	// Orientation
                	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
                	{3,1,3, 0}, 
                	})
                {
                    this.placeBlockAtCurrentPosition(world, ratTrapBlock, StructureVillageVN.chooseHangingMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
                }
    		}
            
            
            // Cheese Cauldron
            Block cheeseCauldronBlock = Block.getBlockFromName(ModObjects.cauldronOfCheese_Rats); 
    		if (cheeseCauldronBlock == null) {cheeseCauldronBlock = Blocks.cauldron;}
			for (int[] uvwo : new int[][]{
            	{3,1,6}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, cheeseCauldronBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false)
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{4,1,2, 2, 1, 0}, 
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
            	
            	// Plague Doctor
            	int[][] entity_pos = new int[][] {
            		{3,1,5}, {4,1,5}, {5,1,5}, 
            		{3,1,4}, {4,1,4}, 
            		         {4,1,3}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(entity_pos, world);
            	}
            	
            	int[] chosenPos = entity_pos[random.nextInt(entity_pos.length)];
            	
            	int u = chosenPos[0];
            	int v = chosenPos[1];
            	int w = chosenPos[2];
            	
            	
            	// Try a plague doctor
            	EntityLiving plagueDoctor = null;
            	try {plagueDoctor = (EntityLiving)EntityList.createEntityByName(ModObjects.plagueDoctor_Rats, world);}
    			catch (Exception e) {}
    			
            	// Failing that, generate a random villager profession
            	if (plagueDoctor == null && VillageGeneratorConfigHandler.spawnVillagersInResidences)
    			{
            		plagueDoctor = new EntityVillager(world);
            		plagueDoctor = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, 0);
            		plagueDoctor.setLocationAndAngles(
        					(double)this.getXWithOffset(u, w) + 0.5D, 
        					(double)this.getYWithOffset(v) + 1.0D, 
        					(double)this.getZWithOffset(u, w) + 0.5D,
                    		random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
    			}
            	
            	// Finally, spawn the resident, if it exists
            	if (plagueDoctor!=null)
            	{
            		plagueDoctor.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                    world.spawnEntityInWorld(plagueDoctor);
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
        protected int getVillagerType (int number) {return 2;}
	}
}
