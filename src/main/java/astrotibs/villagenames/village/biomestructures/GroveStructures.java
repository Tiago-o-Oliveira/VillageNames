package astrotibs.villagenames.village.biomestructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

import astrotibs.villagenames.banner.TileEntityBanner;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.handler.ChestLootHandler;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.AnimalType;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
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

public class GroveStructures
{
	// -------------------- //
    // --- Start Pieces --- //
	// -------------------- //
    
    
	// --- Cherry Tree --- //
    // Designed by AstroTibs
	
    public static class GroveTree extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"  FFPFPPFPFFF  ",
            	"  PFPPFPFFPPF  ",
            	"  PPPPPPFPFPF  ",
            	"  FPPFPPFPFFP  ",
            	"PPFFPPFFFPPPFPP",
            	"PPPPPPFFFPFPPPP",
            	"PPPPPFFFFPFFPPP",
            	"  FPFPPPPFFPF  ",
            	"  PFPPFPPFPPF  ",
            	"  PPPFFPFPPFP  ",
            	"  FPPPFPPFFFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public GroveTree() {}
    	
    	@SuppressWarnings("rawtypes")
		public GroveTree(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode%2==0 ? 6 : 4), this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode%2==1 ? 6 : 4), 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode%2==0 ? 6 : 4), this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode%2==1 ? 6 : 4), 1, this.getComponentType());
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
        				true, (byte)14, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];	
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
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
            
        	// Generate or otherwise obtain village name and banner and colors
        	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
        			this.getXWithOffset(5, 5),
        			this.getYWithOffset(2),
        			this.getZWithOffset(5, 5));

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
	            	String mappedVillageType = (String) (mappedBiomes.get(Reference.KEY_VillageTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
	            	if (mappedVillageType.equals(Reference.EMPTYSTRING)) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
	            	else {this.villageType = FunctionsVN.VillageType.getVillageTypeFromName(mappedVillageType, FunctionsVN.VillageType.PLAINS);}
	            	}
				catch (Exception e) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
				
				try {
	            	String mappedMaterialType = (String) (mappedBiomes.get(Reference.KEY_MaterialTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
	            	if (mappedMaterialType.equals(Reference.EMPTYSTRING)) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
	            	else {this.materialType = FunctionsVN.MaterialType.getMaterialTypeFromName(mappedMaterialType, FunctionsVN.MaterialType.OAK);}
	            	}
				catch (Exception e) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
				
				// Check if this biome was specified as "noSub" via "Spawn Biome Names" config entry
				try {
	            	String mappedBlockModSubs = (String) (mappedBiomes.get(Reference.KEY_DisallowBlockSubs)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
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
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof / ceiling
    			{6,0,6, 8,0,6, 2}, 
    			{6,0,5, 6,0,5, 0}, {8,0,5, 8,0,5, 1}, 
    			{6,0,4, 8,0,4, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
        	
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,8,5, 3,8,5},                 {10,5,5, 10,8,5}, 
            	{4,4,5, 4,7,5}, {7,0,5, 7,6,5}, {9,3,5, 9,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			{3,7,5, 3,7,5}, {4,3,5, 6,3,5}, {8,2,5, 9,2,5}, {10,4,5, 10,4,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{2,11,4, 3,11,6}, {4,11,5, 4,11,5}, {10,11,4, 11,11,6}, {12,11,4, 12,11,5}, 
            	{1,10,3, 5,10,7}, {9,10,3, 12,10,7}, {13,10,4, 13,10,6}, 
            	{0,9,3, 0,9,7}, {1,9,3, 1,9,8}, {2,9,2, 5,9,8}, {6,9,3, 6,9,7}, {7,9,6, 7,9,6}, {8,9,3, 8,9,7}, {9,9,2, 12,9,8}, {13,9,2, 13,9,7}, {14,9,3, 14,9,7}, 
            	{0,8,3, 0,8,4}, {0,8,6, 0,8,7}, {1,7,2, 1,8,7}, {2,8,4, 2,8,9}, {3,7,2, 3,8,4}, {3,7,6, 3,8,8}, {4,7,2, 5,8,8}, {6,7,3, 7,8,7}, {8,7,3, 8,8,6}, {9,7,2, 9,8,7}, {10,7,2, 10,8,4}, {10,7,6, 10,8,7}, {11,7,2, 12,8,8}, {13,7,2, 13,8,7}, {14,7,3, 14,8,7}, 
            	{2,7,3, 2,7,7}, {3,7,3, 3,7,4}, {3,7,6, 3,7,7}, {4,7,2, 4,7,4}, {4,7,6, 4,7,8}, {5,7,2, 7,7,8}, {8,7,3, 8,7,8}, {9,7,3, 9,7,7}, {10,7,3, 10,7,4}, {10,7,6, 10,7,7}, {11,7,2, 11,7,7}, {12,7,2, 12,7,8}, {13,7,4, 13,7,7}, {14,7,6, 14,7,6}, 
            	{3,4,4, 3,6,4}, {3,6,5, 3,6,5}, {4,6,2, 4,6,4}, {4,5,6, 4,6,7}, {5,5,3, 5,6,7}, {6,6,3, 6,6,8}, {7,6,2, 7,6,4}, {7,6,6, 7,6,8}, {8,5,2, 8,6,7}, {9,6,3, 9,6,7}, {11,6,3, 11,6,3}, {11,6,6, 11,6,6}, {12,6,2, 12,6,2}, {12,6,7, 12,6,7}, 
            	{3,5,3, 3,5,4}, {6,5,3, 6,5,7}, {7,5,3, 7,5,4}, {7,5,6, 7,5,7}, {9,5,3, 9,5,3}, {9,5,5, 9,5,6}, 
            	{4,4,6, 4,4,6}, {5,4,7, 5,4,7}, {5,4,5, 5,4,5}, {6,4,3, 6,4,3}, {7,4,7, 7,4,7}, 
            	{5,3,6, 5,3,6}, {6,3,7, 6,3,7}, 
            	})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);
            }
        	
        	
        	// Torches
        	for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{7,2,6, 0}, 
        		{7,2,4, 2}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,0,9, 6,3,9}, {7,3,9, 7,3,9}, {8,0,9, 8,3,9}, 
            	{6,0,1, 6,3,1}, {7,3,1, 7,3,1}, {8,0,1, 8,3,1}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{6,4,9, 1}, {8,4,9, 0}, 
    			{6,4,1, 1}, {8,4,1, 0}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
    		
    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay;
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor5 : 7); // Gray
        	int concreteMeta = GeneralConfig.useVillageColors ? townColor5 : 7; // Gray
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
        	for (int[] uvw : new int[][]{
    			{7,4,9}, 
    			{7,4,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null && GeneralConfig.useVillageColors)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{5,4,9, 3, 0}, // White
    				{9,4,9, 1, 0}, // White
    				{5,4,1, 3, 0}, // White
    				{9,4,1, 1, 0}, // White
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
            
        	
            // Signs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 7;
    			int signYBB = 4;
    			int signZBB = 0;
    			int signZBB2 = 10;
    			int signX = this.getXWithOffset(signXBB, signZBB);
                int signX2 = this.getXWithOffset(signXBB, signZBB2);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
                int signZ2 = this.getZWithOffset(signXBB, signZBB2);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(2, this.coordBaseMode, true), 2); // 2 is "send change to clients without block update notification"
    			world.setTileEntity(signX, signY, signZ, signContents);
        		
                // I need to make a duplicate TileEntity because the first one gets consumed when applied to the first sign
        		TileEntitySign signContents2 = new TileEntitySign();
        		for (int i=0; i<4; i++) {signContents2.signText[i] = signContents.signText[i];}
        		
    			world.setBlock(signX2, signY, signZ2, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(0, this.coordBaseMode, true), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX2, signY, signZ2, signContents2);
            }
    		
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{10,0,6, -1, 0},
	        			{11,0,2, -1, 0},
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
    
    
	// --- Statue --- //
    // Designed by AstroTibs
    
    public static class GroveStatue extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"     FPPPF     ",
            	"     FPPPF     ",
            	"   FFFPPPFFF   ",
            	"  FFPPPPPPPFF  ",
            	"  FPPPPPPPPPF  ",
            	"FFFPPFFFFFPPFFF",
            	"PPPPPFFFFFPPPPP",
            	"PPPPPFFFFFPPPPP",
            	"PPPPPFFFFFPPPPP",
            	"FFFPPFFFFFPPFFF",
            	"  FPPPPPPPPPF  ",
            	"  FFPPPPPPPFF  ",
            	"   FFFPPPFFF   ",
            	"     FPPPF     ",
            	"     FPPPF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public GroveStatue() {}
    	
    	@SuppressWarnings("rawtypes")
		public GroveStatue(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 6, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 6, 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 6, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 6, 1, this.getComponentType());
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
        				true, (byte)14, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];	
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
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
            
        	// Generate or otherwise obtain village name and banner and colors
        	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
        			this.getXWithOffset(5, 5),
        			this.getYWithOffset(2),
        			this.getZWithOffset(5, 5));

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
	            	String mappedVillageType = (String) (mappedBiomes.get(Reference.KEY_VillageTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
	            	if (mappedVillageType.equals(Reference.EMPTYSTRING)) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
	            	else {this.villageType = FunctionsVN.VillageType.getVillageTypeFromName(mappedVillageType, FunctionsVN.VillageType.PLAINS);}
	            	}
				catch (Exception e) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
				
				try {
	            	String mappedMaterialType = (String) (mappedBiomes.get(Reference.KEY_MaterialTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
	            	if (mappedMaterialType.equals(Reference.EMPTYSTRING)) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
	            	else {this.materialType = FunctionsVN.MaterialType.getMaterialTypeFromName(mappedMaterialType, FunctionsVN.MaterialType.OAK);}
	            	}
				catch (Exception e) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
				
				// Check if this biome was specified as "noSub" via "Spawn Biome Names" config entry
				try {
	            	String mappedBlockModSubs = (String) (mappedBiomes.get(Reference.KEY_DisallowBlockSubs)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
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
        	
    		
    		// Cobblestone
    		for(int[] uvw : new int[][]{
    			// Under the torii gates
    			{5,0,0}, {9,0,0}, 
    			{0,0,5}, {0,0,9}, {14,0,5}, {14,0,9}, 
    			{5,0,14}, {9,0,14}, 
    			// Under the sign and banner
    			{5,0,5}, {9,0,5}, 
    			})
    		{
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
    		}
        	
    		
			// Banner    		
    		if (GeneralConfig.villageBanners)
    		{
    			Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    			
        		if (testForBanner!=null)
    			{
                    int bannerU = 5;
        			int bannerV = 1;
        			int bannerW = 5;
        			int bannerO = 8; // Back-facing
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
        	
        	
            // Sign
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
            if (GeneralConfig.nameSign)
            {
            	int signU = 9;
    			int signV = 1;
    			int signW = 5;
    			int signO = 8; // Back-facing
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
    		
    		
    		// Stone Brick stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_brick_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Pedestal
        		{5,1,9, 9,1,9, 2}, 
        		{5,1,7, 5,1,8, 0}, {9,1,7, 9,1,8, 1}, 
        		{5,1,6, 9,1,6, 3}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneBrickStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsStoneBrickStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickStairsBlock, Blocks.stone_stairs, null, this.coordsStoneBrickStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
    		}
    		
    		
    		// Stone Brick Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 5, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickSlabLowerBlock = (Block)blockObject[0]; int biomeStoneBrickSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
        		// Pedestal
        		{5,2,9, 9,2,9}, 
        		{5,2,7, 5,2,8}, {9,2,7, 9,2,8}, 
        		{5,2,6, 9,2,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickSlabLowerBlock, biomeStoneBrickSlabLowerMeta, biomeStoneBrickSlabLowerBlock, biomeStoneBrickSlabLowerMeta, false);	
    			this.coordsStoneBrickSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickSlabLowerBlock, Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, uvwuvw);
    		}
            
        	
            // Stone brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Pedestal
            	{6,1,7, 8,1,8}, 
            	// Head
    			{7,5,8, 7,5,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            }
            
        	
        	// Stone buttons
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_button, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneButtonBlock = (Block)blockObject[0];
        	for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward, 3:leftward
        		// Ears
        		{6,5,8, 3}, {8,5,8, 1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneButtonBlock, StructureVillageVN.chooseButtonMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
    		
    		// Concrete
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Legs
    			{6,2,7, 8,2,8}, 
    			// Back
    			{7,3,8, 7,4,8}, 
    			// Shoulder
    			{8,4,8, 8,4,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			// Head Cap
    			{7,6,8}, 
    			// Hands
    			{7,3,7}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestoneSlabBottom  = FunctionsVN.addSingleCoordinate(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvw);
    		}
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Hands
            	{6,3,7, 0+4}, {8,3,7, 1+4}, 
            	// Shoulder
            	{6,4,8, 2+4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
        	
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{6,1,5}, {7,1,5}, {8,1,5}, 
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
        	
        	
        	// Torii arches
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
	    	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwo : new int[][]{ // Orientation - 0:along, 1:across
        		{7,1,14, 1}, 
        		{0,1,7, 0}, {14,1,7, 0}, 
        		{7,1,0, 1}, 
           		})
        	{
        		boolean isAcross = uvwo[3]%2==1;
        		
        		// Symmetric parts
        		for(int offset : new int[]
                	{-2, 2} 
                	)
                {
//        			// Stone Brick
//        			this.placeBlockAtCurrentPosition(world, biomeStoneBrickBlock, biomeStoneBrickMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
//                	this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvwo[0], uvwo[1], uvwo[2]});
        			
        			// Log (Vertical)
        			this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvwo[0]+(isAcross ? offset : 0), uvwo[1], uvwo[2]+(!isAcross ? offset : 0), structureBB);
        			
        			// Stripped Log (Vertical)
        			this.fillWithMetadataBlocks(world, structureBB, 
        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+1, uvwo[2]+(!isAcross ? offset : 0), 
        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset : 0), 
        					biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
        			
        			// Wood slab (lower)
        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
        					uvwo[0]+(isAcross ? offset-1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset-1 : 0),
        					structureBB);
        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
        					uvwo[0]+(isAcross ? offset+1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset+1 : 0),
        					structureBB);
        			
        			// Lantern (Hanging)
        			this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, 
        					uvwo[0]+(isAcross ? offset*3/2 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? offset*3/2 : 0),
        					structureBB);
                }
        		
    			// Logs (Horizontal)
        		Block biomeLogHorizBlock = isAcross ? biomeLogHorAcrossBlock : biomeLogHorAlongBlock;
        		int biomeLogHorizMeta = isAcross ? biomeLogHorAcrossMeta : biomeLogHorAlongMeta;
    			this.fillWithMetadataBlocks(world, structureBB, 
    					uvwo[0]+(isAcross ? -4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ? -4 : 0), 
    					uvwo[0]+(isAcross ?  4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ?  4 : 0), 
    					biomeLogHorizBlock, biomeLogHorizMeta, biomeLogHorizBlock, biomeLogHorizMeta, 
    					false);
    			
    			// Fence
    			this.fillWithMetadataBlocks(world, structureBB, 
    					uvwo[0]+(isAcross ? -1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? -1 : 0), 
    					uvwo[0]+(isAcross ?  1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ?  1 : 0), 
    					biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, 
    					false);
    			
    			// Central stripped log (vertical)
    			this.placeBlockAtCurrentPosition(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvwo[0], uvwo[1]+4, uvwo[2], structureBB);
            }
        	
        	
//        	// Torches
//        	for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
//        		{5,3,13, 2}, {9,3,13, 2}, 
//        		{1,3,5, 1}, {1,3,9, 1}, 
//        		{13,3,5, 3}, {13,3,9, 3}, 
//        		{5,3,1, 0}, {9,3,1, 0}, 
//           		})
//        	{
//            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
//            }
    		
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{4,1,4, -1, 0},
	        			{10,1,4, -1, 0},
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
    
    
    // --- Koi pond --- //
    // Designed by AstroTibs
    
    public static class GroveFountain extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"    FFFFPPPF ",
            	"  FFPPPPPPPF ",
            	" FPPPPPPPPPPF",
            	"PPPPPFFFFFPPP",
            	"PPPPFFFFFFFPP",
            	"PPPPPFFFFFFPP",
            	" FPPPPFFFFFPP",
            	"  FFPPPFFFPPP",
            	"    FPPPPPPPF",
            	"     FPPPPPF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public GroveFountain() {}
    	
    	@SuppressWarnings("rawtypes")
		public GroveFountain(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
    		
			// Northward (not for 1 or 3!)
    		if (this.coordBaseMode%2!=1) {
    			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random,
    					this.boundingBox.minX + (new int[] {7,2,8,4})[this.coordBaseMode], this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
    		}
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random,
					this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + (new int[] {3,7,3,8})[this.coordBaseMode], 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random,
					this.boundingBox.minX + (new int[] {8,3,7,3})[this.coordBaseMode], this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward (not for 0 or 2!)
			if (this.coordBaseMode%2!=0) {
				StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random,
						this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + (new int[] {4,8,2,7})[this.coordBaseMode], 1, this.getComponentType());
    		}
			
			
			
			/*
			 * Attach non-road structures
			 */
			
			// Left-hand side
			int structureX = this.boundingBox.minX;
			int structureY = this.boundingBox.minY; // This structure is lifted a bit up by the ramped ground
			int structureZ = this.boundingBox.minZ;
			int structureHorizIndex = this.coordBaseMode;
			int sideOffset = this.coordBaseMode > 0 & this.coordBaseMode < 3 ? 0 : 1; // Average building entry is 4 blocks from the left; attachment point on the koi pond is 5 blocks from the corner
			switch(this.coordBaseMode) {
			case 0:
				structureX = this.boundingBox.minX + (-1);
				structureZ = this.boundingBox.minZ + sideOffset;
				structureHorizIndex = 1;
				break;
			case 1:
				structureX = this.boundingBox.minX + sideOffset;
				structureZ = this.boundingBox.minZ + (-1);
				structureHorizIndex = 2;
				break;
			case 2:
				structureX = this.boundingBox.minX + (-1);
				structureZ = this.boundingBox.minZ + sideOffset;
				structureHorizIndex = 1;
				break;
			case 3:
				structureX = this.boundingBox.minX + sideOffset;
				structureZ = this.boundingBox.minZ + (-1);
				structureHorizIndex = 2;
				break;
			default:
			}
			StructureVillageVN.getNextVillageStructureComponent((StartVN)start, components, random, structureX, structureY, structureZ, structureHorizIndex, this.getComponentType());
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
        				true, (byte)9, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];	
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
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
            
            
        	// Generate or otherwise obtain village name and banner and colors
        	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world,
        			this.getXWithOffset(2, 3),
        			this.getYWithOffset(2),
        			this.getZWithOffset(2, 3));
        	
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
	            	String mappedVillageType = (String) (mappedBiomes.get(Reference.KEY_VillageTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
	            	if (mappedVillageType.equals(Reference.EMPTYSTRING)) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
	            	else {this.villageType = FunctionsVN.VillageType.getVillageTypeFromName(mappedVillageType, FunctionsVN.VillageType.PLAINS);}
	            	}
				catch (Exception e) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, posX, posZ);}
				
				try {
	            	String mappedMaterialType = (String) (mappedBiomes.get(Reference.KEY_MaterialTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
	            	if (mappedMaterialType.equals(Reference.EMPTYSTRING)) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
	            	else {this.materialType = FunctionsVN.MaterialType.getMaterialTypeFromName(mappedMaterialType, FunctionsVN.MaterialType.OAK);}
	            	}
				catch (Exception e) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, posX, posZ);}
				
				// Check if this biome was specified as "noSub" via "Spawn Biome Names" config entry
				try {
	            	String mappedBlockModSubs = (String) (mappedBiomes.get(Reference.KEY_DisallowBlockSubs)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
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
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Torii bases
    			{1,0,7, 1,0,7}, 
    			{1,0,3, 1,0,3}, 
    			// Fountain rim
    			{7,1,6, 9,1,6}, 
    			{4,1,5, 4,1,5}, 
    			{5,1,4, 5,1,6}, {5,2,4, 5,2,4}, 
    			{6,1,3, 6,1,6}, {10,1,3, 10,1,5}, 
    			{7,1,2, 9,1,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Cobblestone Slab (lower)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabLowerBlock = (Block)blockObject[0]; int biomeCobblestoneSlabLowerMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{7,2,6}, 
    			{6,2,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneSlabLowerBlock, biomeCobblestoneSlabLowerMeta, uvw[0], uvw[1], uvw[2], structureBB);	
    			this.coordsCobblestoneSlabBottom  = FunctionsVN.addSingleCoordinate(biomeCobblestoneSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvw);
    		}
    		
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{4,2,5, 0}, 
    			{5,2,6, 2}, {6,2,6, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
            
        	
            // Gravel
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.gravel, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGravelBlock = (Block)blockObject[0]; int biomeGravelMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{7,0,3, 9,0,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeGravelBlock, biomeGravelMeta, biomeGravelBlock, biomeGravelMeta, false);
            }
        	
        	
        	// Flowing water
        	this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, 5,2,5, structureBB);
        	
        	// Standing Water
        	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, 7,1,5, structureBB);
            
            // Standing Water with lilypads
            List<int[]> waterCoords = new ArrayList<int[]>();
            for(int[] uvwuvw : new int[][]{
            	{8,1,5, 9,1,5}, 
            	{7,1,3, 9,1,4}, 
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
                List<int[]> lilypadPositions = FunctionsVN.shuffleListAndTakeSubset(waterCoords, 0.35+randomFromXYZ.nextFloat()*0.15, randomFromXYZ);
        		for (int[] uvw : lilypadPositions) {
        			this.placeBlockAtCurrentPosition(world, Blocks.waterlily, 0, uvw[0], uvw[1]+1, uvw[2], structureBB);
        		}
            }
            
        	
            // Signs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 5;
    			int signYBB = 2;
    			int signZBB = 3;
    			int signX = this.getXWithOffset(signXBB, signZBB);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(2, this.coordBaseMode, true), 2); // 2 is "send change to clients without block update notification"
    			world.setTileEntity(signX, signY, signZ, signContents);
            }
    		
    		
        	// Patterned banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
			if (testForBanner!=null && GeneralConfig.useVillageColors)
			{
    			for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{2,5,5, 1, 0}, // White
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
        	
        	
        	// Torii arches
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
	    	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwo : new int[][]{ // Orientation - 0:along, 1:across
        		{1,1,5, 0}, 
           		})
        	{
        		boolean isAcross = uvwo[3]%2==1;
        		
        		// Symmetric parts
        		for(int offset : new int[]
                	{-2, 2} 
                	)
                {
//        			// Stone Brick
//        			this.placeBlockAtCurrentPosition(world, biomeStoneBrickBlock, biomeStoneBrickMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
//                	this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvwo[0], uvwo[1], uvwo[2]});
        			
        			// Log (Vertical)
        			this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvwo[0]+(isAcross ? offset : 0), uvwo[1], uvwo[2]+(!isAcross ? offset : 0), structureBB);
        			
        			// Stripped Log (Vertical)
        			this.fillWithMetadataBlocks(world, structureBB, 
        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+1, uvwo[2]+(!isAcross ? offset : 0), 
        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset : 0), 
        					biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
        			
        			// Wood slab (lower)
        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
        					uvwo[0]+(isAcross ? offset-1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset-1 : 0),
        					structureBB);
        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
        					uvwo[0]+(isAcross ? offset+1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset+1 : 0),
        					structureBB);
        			
        			// Lantern (Hanging)
        			this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, 
        					uvwo[0]+(isAcross ? offset*3/2 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? offset*3/2 : 0),
        					structureBB);
                }
        		
    			// Logs (Horizontal)
        		Block biomeLogHorizBlock = isAcross ? biomeLogHorAcrossBlock : biomeLogHorAlongBlock;
        		int biomeLogHorizMeta = isAcross ? biomeLogHorAcrossMeta : biomeLogHorAlongMeta;
    			this.fillWithMetadataBlocks(world, structureBB, 
    					uvwo[0]+(isAcross ? -4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ? -4 : 0), 
    					uvwo[0]+(isAcross ?  4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ?  4 : 0), 
    					biomeLogHorizBlock, biomeLogHorizMeta, biomeLogHorizBlock, biomeLogHorizMeta, 
    					false);
    			
    			// Fence
    			this.fillWithMetadataBlocks(world, structureBB, 
    					uvwo[0]+(isAcross ? -1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? -1 : 0), 
    					uvwo[0]+(isAcross ?  1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ?  1 : 0), 
    					biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, 
    					false);
    			
    			// Central stripped log (vertical)
    			this.placeBlockAtCurrentPosition(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvwo[0], uvwo[1]+4, uvwo[2], structureBB);
            }
    		
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{4,1,6, -1, 0},
	        			{10,1,2, -1, 0},
	        			{10,1,7, -1, 0},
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
    		this.mossify_high(world);
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
    }
    
    
    
    // ------------------ //
    // --- Components --- //
    // ------------------ //
    
    
    // --- Animal Pen 1 --- //
    // designed by THASSELHOFF
    
    public static class GroveAnimalPen1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
    			"        ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
    			" FFFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public GroveAnimalPen1() {}

    	public GroveAnimalPen1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
    	{
    		super();
    		this.coordBaseMode = coordBaseMode;
    		this.boundingBox = boundingBox;
    		// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
    	}
    	
        public static  GroveAnimalPen1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
    	{
    		StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
    		
    		return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveAnimalPen1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            for(int[] uvw : new int[][]{
            	{1,0,3}, {6,0,3}, 
            	{1,0,1}, {6,0,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
    		
    		// Stripped logs (Vertical)
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{1,1,3, 1,2,3}, {6,1,3, 6,2,3}, 
            	{1,1,1, 1,2,1}, {6,1,1, 6,2,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
    		
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{1,2,2}, {6,2,2}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,2,3, 5,2,3}, 
            	{2,2,1, 5,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,3,2, 6,3,2}, 
            	{2,2,2, 5,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,3,3, 6,3,3, 2}, 
        		{1,3,1, 6,3,1, 3}, 
        		// Base
        		{2,0,3, 5,0,3, 2+4}, 
        		{1,0,2, 1,0,2, 0+4}, {6,0,2, 6,0,2, 1+4}, 
        		{2,0,1, 5,0,1, 3+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
        	
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back wall
    			{1,2,4, 2+4}, {2,2,4, 2}, {3,2,4, 2}, {4,2,4, 2}, {5,2,4, 2}, {6,2,4, 2+4}, 
    			// Left wall
    			{0,3,3, 2}, {0,2,3, 0+4}, 
    			{0,3,2, 0+4}, 
    			{0,3,1, 3}, {0,2,1, 0+4}, 
    			// Right wall
    			{7,3,3, 2}, {7,2,3, 1+4}, 
    			{7,3,2, 1+4}, 
    			{7,3,1, 3}, {7,2,1, 1+4}, 
    			// Front wall
    			{1,2,0, 3+4}, {2,2,0, 3}, {3,2,0, 3}, {4,2,0, 3}, {5,2,0, 3}, {6,2,0, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{0,4,2}, {7,4,2}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{1,4,2, 6,4,2}, 
    			// Corners
    			{0,3,4, 0,3,4}, {7,3,4, 7,3,4}, 
    			{0,3,0, 0,3,0}, {7,3,0, 7,3,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Hay bales
    		for(int[] uvwuvwo : new int[][]{
    			// Orientation: 0=vertical, 1=along, 2=across
    			{2,0,2, 5,0,2, 0}, 
    			})
    		{
        		this.fillWithMetadataBlocks(world, structureBB,  uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5],
        				Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						Blocks.hay_block, uvwuvwo[6]==0 ? 0 : 4 + (uvwuvwo[6]==1 ? (this.coordBaseMode%2!=0? 0:4) : (this.coordBaseMode%2==0? 0:4)), 
						false);
    		}
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	{1,1,2, 1,1,2}, {2,1,3, 5,1,3}, {6,1,2, 6,1,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
    		
    		
    		// Trapdoor (Top Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,1, 2}, {3,1,1, 2}, {4,1,1, 2}, {5,1,1, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
    		
    		// Entities
    		if (!this.entitiesGenerated)
    		{
    			this.entitiesGenerated=true;
    			
            	// Chickens
            	for (int[] uvw : new int[][]{
        			{3, 1, 2},
        			{4, 1, 2},
        			})
        		{
                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, AnimalType.CHICKEN, this.materialType==MaterialType.MUSHROOM);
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
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    // --- Armorer House --- //
    
    public static class GroveArmorerHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"        ",
            	" FFFFFF ",
            	" FFFFFF ",
            	" FFFFFFF",
            	" FFFFFFF",
            	" FFFFFFF",
            	" FFFFFF ",
            	" FFFFFF ",
            	"   FF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveArmorerHouse1() {}

        public GroveArmorerHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveArmorerHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveArmorerHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Cobblestone
        	for(int[] uvwuvw : new int[][]{
        		// Floor
        		{1,0,2, 1,0,6}, 
        		{2,0,1, 5,0,1}, {2,0,2, 4,0,6}, {5,0,2, 5,0,3}, {5,0,5, 5,0,6}, 
        		{6,0,2, 6,0,3}, 
        		{2,0,7, 5,0,7}, 
        		{6,0,4, 6,0,6}, 
        		// Furnace
        		{5,1,3, 5,2,3}, {5,3,4, 5,3,4}, {5,1,5, 5,2,5}, {7,0,3, 7,1,5}, 
        		// Chimney
        		{6,4,4, 6,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		
    		
    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
        		// Front wall
        		{2,1,1, 2,2,1}, {5,1,1, 5,2,1}, {2,3,1, 5,4,1}, {3,5,1, 4,5,1}, 
        		// Back wall
        		{2,1,7, 5,1,7}, {2,3,7, 5,4,7}, {3,5,7, 4,5,7}, 
        		// Replacing logs
        		{2,2,7, 2,2,7}, {5,2,7, 5,2,7}, 
            	// Left wall
        		{1,1,2, 1,1,6}, {1,3,2, 1,3,6}, 
        		// Replacing logs
        		{1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,2,6, 1,2,6}, 
        		// Right wall
        		{6,1,2, 6,3,3}, {6,3,4, 6,3,4}, {6,1,5, 6,3,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,0,1, 1,3,1}, {1,0,7, 1,3,7},
            	{6,0,1, 6,3,1}, {6,0,7, 6,3,7} 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
            // Left windows
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            this.fillWithMetadataBlocks(world, structureBB, 1, 2, 2, 1, 2, 6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);

            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{1,2,2}, 
            	{1,2,4}, 
            	{1,2,6}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{2,2,7}, {5,2,7}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Back windows
        		{3,2,7}, {4,2,7}, 
        		// Left windows
        		{1,2,3}, {1,2,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,4,1, 1,4,7, 0}, 
        		{2,5,1, 2,5,7, 0}, 
        		{3,6,1, 3,6,7, 0}, 
        		{4,6,1, 4,6,7, 1}, 
        		{5,5,1, 5,5,7, 1}, 
        		{6,4,1, 6,4,3, 1}, {6,4,5, 6,4,7, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left trim
        		{0,3,1, 0,3,1, 0+4}, 
        		{0,3,2, 0,3,6, 0}, 
        		{0,3,7, 0,3,7, 0+4}, 
        		
        		// Right trim
        		{7,3,6, 7,3,7, 1+4}, 
        		{7,3,1, 7,3,2, 1+4}, 
        		
    			// Front trim
        		{2,5,0, 2,5,0, 0}, 
        		{3,6,0, 3,6,0, 0}, 
        		{4,6,0, 4,6,0, 1}, 
        		{5,5,0, 5,5,0, 1}, 
        		
        		{1,3,0, 1,3,0, 3+4}, {6,3,0, 6,3,0, 3+4}, 
//        		{2,4,0, 2,4,0, 1+4}, {5,4,0, 5,4,0, 0+4}, 
        		{3,5,0, 3,5,0, 3+4}, {4,5,0, 4,5,0, 3+4}, 
        		
        		// Rear trim
        		{2,5,8, 2,5,8, 0}, 
        		{3,6,8, 3,6,8, 0}, 
        		{4,6,8, 4,6,8, 1}, 
        		{5,5,8, 5,5,8, 1}, 
        		
        		{1,3,8, 1,3,8, 2+4}, {6,3,8, 6,3,8, 2+4}, 
//        		{2,4,8, 2,4,8, 1+4}, {5,4,8, 5,4,8, 0+4}, 
        		{3,5,8, 3,5,8, 2+4}, {4,5,8, 4,5,8, 2+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{1,4,8}, {6,4,8}, 
        		{1,4,0}, {6,4,0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Chimney area
    			{7,3,3, 7,3,5}, 
    			// Front crossbeam
    			{2,4,0, 2,4,0}, {5,4,0, 5,4,0}, 
    			{2,3,0, 5,3,0}, 
    			// Rear crossbeam
    			{2,4,8, 2,4,8}, {5,4,8, 5,4,8}, 
    			{2,3,8, 5,3,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
        		{0,4,8}, {7,4,8}, 
        		{0,4,0}, {7,4,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
            // Torches
            for (int i : new int[]{2,5}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(2, this.coordBaseMode), i, 2, 0, structureBB);
            }
            this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(1, this.coordBaseMode), 2, 2, 4, structureBB);
            for (int i : new int[]{2,6}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(3, this.coordBaseMode), 5, 4, i, structureBB);
            }
            
            // Counter
        	blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block smoothStoneBlock = (Block)blockObject[0]; int smoothStoneMeta = (Integer)blockObject[1];
            for (int[] uuww : new int[][]{
            	{2,2,2,5},
            	{2,5,6,6}
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uuww[0], 1, uuww[2], uuww[1], 1, uuww[3], smoothStoneBlock, smoothStoneMeta, smoothStoneBlock, smoothStoneMeta, false);
            }
            
            // Stone Stairs - Fireplace and stairs out front
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int[] uvwm : new int[][]{
            	// Front Stairs
            	{3,0,0,3},
            	{4,0,0,3},
            	// Furnace exterior
            	{7,2,3,3},
            	{7,2,4,1},
            	{7,2,5,2},
            	// Furnace interior
            	{5,3,3,3},
            	{5,3,5,2},
            	{5,4,4,0},
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]), uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]));
            }
            // Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, 6, 7, 4, structureBB);
            this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, new int[] {6, 7, 4});
            
            // Brick
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.brick_block, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBrickBlock = (Block)blockObject[0]; int biomeBrickMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeBrickBlock, biomeBrickMeta, 5, 0, 4, structureBB);
            this.placeBlockAtCurrentPosition(world, biomeBrickBlock, biomeBrickMeta, 6, 2, 4, structureBB);
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	blockObject = ModObjects.chooseModBlastFurnaceBlock(3, this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
        	for (int[] uvw : new int[][]{{6,1,4}})
            {
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int height=0; height<2; height++) {for (int leftright=0; leftright<2; leftright++) {
            	this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(2, this.coordBaseMode, true, leftright==0)[height], 3+leftright, 1+height, 1, structureBB);
            }}
            
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	int u = random.nextInt(2)+3;
            	int v = 1;
            	int w = random.nextInt(4)+2;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 3, 1, 0);
    			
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
        protected int getVillagerType (int number) {return 3;}
    }
    
    
    
//    // --- Large House --- //
//    
//    public static class GroveBigHouse1 extends StructureVillageVN.VNComponent
//    {
//    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
//        private static final String[] foundationPattern = new String[]{
//            	"           ",
//            	" FFFFFFFFF ",
//            	" FFFFFFFFF ",
//            	" FFFFFFFFF ",
//            	" FFFFFFFFF ",
//            	" FFFFFFFFF ",
//            	"     P     ",
//        };
//    	// Here are values to assign to the bounding box
//    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
//    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
//    	public static final int STRUCTURE_HEIGHT = 12;
//    	// Values for lining things up
//    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
//    	private static final int INCREASE_MIN_U = 0;
//    	private static final int DECREASE_MAX_U = 0;
//    	private static final int INCREASE_MIN_W = 0;
//    	private static final int DECREASE_MAX_W = 0;
//    	
//    	private int averageGroundLevel = -1;
//    	
//        public GroveBigHouse1() {}
//
//        public GroveBigHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
//        {
//            super();
//            this.coordBaseMode = coordBaseMode;
//            this.boundingBox = boundingBox;
//            // Additional stuff to be used in the construction
//            this.ascertainVillageStatsFromStartPiece(start);
//        }
//
//        public static GroveBigHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
//        {
//            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
//            
//            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveBigHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
//        }
//        
//        
//        @Override
//        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
//        {
//        	if (this.averageGroundLevel < 0)
//            {
//        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
//        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
//        				new StructureBoundingBox(
//        						this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
//        						this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
//        				true, (byte)1, this.coordBaseMode);
//        		
//                if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
//
//                this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
//            }
//        	
//        	// In the event that this village construction is resuming after being unloaded
//        	// you may need to reestablish the village name/color/type info
//        	this.populateVillageFields(world);
//        	
//            Object[] blockObject;
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
//            blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
//        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
//        	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
//        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
//        	
//        	// Clear space above
//        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
//            
//            // Follow the blueprint to set up the starting foundation
//        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
//       		this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
//       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
//					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
//					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
//					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
//
//            
//        	
//        	// Stripped Log (Vertical)
//    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
//            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
//            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
//            for(int[] uvwuvw : new int[][]{
//            	{5,5,5, 5,7,5}, 
//            	{5,5,1, 5,7,1}, 
//            	{1,1,5, 1,7,5}, {9,1,5, 9,7,5}, 
//            	{1,1,1, 1,7,1}, {9,1,1, 9,7,1}, 
//            	})
//            {
//            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
//            }
//            
//            
//        	// Stripped Log (Along)
//        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
//        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
//            for(int[] uvwuvw : new int[][]{
//            	{1,4,2, 1,4,4}, {9,4,2, 9,4,4}, 
//            	})
//            {
//            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
//            }
//            
//            
//        	// Stripped Log (Across)
//        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
//        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
//            for(int[] uvwuvw : new int[][]{
//            	{2,4,5, 8,4,5}, 
//            	{2,4,1, 8,4,1}, 
//            	})
//            {
//            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
//            }
//    		
//    		
//			// White Concrete, or Stained Terracotta for any other color
//			Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
//			Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
//			if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
//        	// if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
//    		for(int[] uvwuvw : new int[][]{
//            	// Front wall
//            	{2,1,1, 4,1,1}, {6,1,1, 8,1,1}, 
//            	{2,2,1, 2,2,1}, {4,2,1, 4,2,1}, {6,2,1, 6,2,1}, {8,2,1, 8,2,1}, 
//            	{2,3,1, 8,3,1}, 
//            	// Left wall
//            	{1,1,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
//            	// Right wall
//            	{9,1,2, 9,1,4}, {9,2,2, 9,2,2}, {9,2,4, 9,2,4}, {9,3,2, 9,3,4},
//            	// Back wall
//            	{3,3,5, 3,3,5}, {7,3,5, 7,3,5}, 
//            	{3,1,5, 3,1,5}, {7,1,5, 7,1,5}, 
//            	{2,1,5, 2,3,5}, {4,1,5, 6,3,5}, {8,1,5, 8,3,5}, 
//    			})
//    		{
//    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
//    		}
//            
//            
//            // Planks
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
//            for(int[] uvwuvw : new int[][]{
//            	// Floor
//            	{2,0,2, 8,0,4}, 
//            	{5,0,1, 5,0,1}, 
//            	// Stairs
//            	{4,1,4, 5,1,4}, {4,2,4, 4,2,4}, {2,3,4, 3,3,4}, 
//            	// Left wall
//            	{1,5,4, 1,8,4}, 
//            	{1,5,3, 1,5,3}, {1,7,3, 1,9,3}, 
//            	{1,5,2, 1,8,2}, 
//            	// Right wall
//            	{9,5,4, 9,8,4}, 
//            	{9,5,3, 9,5,3}, {9,7,3, 9,9,3}, 
//            	{9,5,2, 9,8,2}, 
//            	// Front wall
//            	{2,7,1, 4,7,1}, {6,7,1, 8,7,1}, 
//            	{2,6,1, 2,6,1}, {4,6,1, 4,6,1}, {6,6,1, 6,6,1}, {8,6,1, 8,6,1}, 
//            	{2,5,1, 4,5,1}, {6,5,1, 8,5,1}, 
//            	// Back wall
//            	{2,7,5, 4,7,5}, {6,7,5, 8,7,5}, 
//            	{2,6,5, 2,6,5}, {4,6,5, 4,6,5}, {6,6,5, 6,6,5}, {8,6,5, 8,6,5}, 
//            	{2,5,5, 4,5,5}, {6,5,5, 8,5,5}, 
//            	// Roof
//            	{1,8,5, 9,8,5}, 
//            	{1,9,4, 9,9,4}, 
//            	{1,9,2, 9,9,2}, 
//            	{1,8,1, 9,8,1}, 
//            	})
//            {
//            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
//            }
//            
//            
//            // Windows
//            for (int v : new int[]{2, 6})
//            {
//            	for (int[] uw : new int[][]{
//            		{1, 3}, {9, 3},
//            		{3, 1}, {7, 1}, {3, 5}, {7, 5},
//            		})
//                {
//            		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], v, uw[1], structureBB);
//                }
//            }
//    		
//    		
//    		// Nether Brick Blocks
//        	for(int[] uvwuvw : new int[][]{
//        		{1,7,6, 9,7,6}, 
//        		
//        		{0,8,5, 0,8,5}, {10,8,5, 10,8,5}, 
//        		{0,9,4, 0,9,4}, {10,9,4, 10,9,4}, 
//        		
//        		{0,10,3, 10,10,3}, 
//        		
//        		{0,9,2, 0,9,2}, {10,9,2, 10,9,2}, 
//        		{0,8,1, 0,8,1}, {10,8,1, 10,8,1}, 
//        		
//        		{1,7,0, 9,7,0}, 
//    			})
//    		{
//    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
//    		}
//    		
//    		
//    		// Nether Brick Slab (lower) - not biome modified
//    		for (int[] uvw : new int[][]{
//    			{0,11,3}, {10,11,3}, 
//        		})
//            {
//        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
//            }
//    		
//    		
//    		// Nether Brick Slab (upper) - not biome modified
//    		for(int[] uvwuvw : new int[][]{
//    			{0,7,0, 0,7,6}, {10,7,0, 10,7,6}, 
//    			})
//    		{
//    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
//    		}
//    		
//    		
//    		// Nether Brick Slab (lower) - not biome modified
//    		for (int[] uvw : new int[][]{
//        		{0,8,6}, {10,8,6}, 
//        		{0,8,0}, {10,8,0}, 
//        		})
//            {
//        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
//            }
//            
//            
//            // Planks
//            for(int[] uvwuvw : new int[][]{
//            	// Roof
//            	{1,9,2, 9,9,2}, {1,9,4, 9,9,4}, 
//            	{1,8,1, 9,8,1}, {1,8,5, 9,8,5}, 
//            	})
//            {
//            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
//            }
//            
//            
//            // Front door
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
//            for (int height=0; height<=1; height++) {
//            	this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(2, this.coordBaseMode, true, true)[height], 5, 1+height, 1, structureBB);
//            }
//            
//            // Clear path for easier entry
//            for (int[] uvw : new int[][]{
//        		{5, GROUND_LEVEL, -1}, 
//           		})
//        	{
//            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
//                
//                // Clear above and set foundation below
//                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
//            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
//            	// Top is grass which is converted to path
//            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
//            	{
//            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
//            	}
//            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
//            }
//            
//        	
//            // --- Interior --- //
//                        
//            // Stone stairs
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
//            for (int i=0; i<4; i++) {
//            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, 1), 3+i, 4-i, 4, structureBB);
//                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {3+i, 4-i, 4}, this.getMetadataWithOffset(Blocks.stone_stairs, 1));
//            }
//            
//        	
//            // Wood stairs
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
//        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
//        		// Stairs
//        		{6,1,4, 1}, 
//        		{5,2,4, 1}, 
//        		{4,3,4, 1}, 
//        		{3,4,4, 1}, 
//        		})
//            {
//        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
//            }
//        	
//            
//            // Wood floor
//            this.fillWithMetadataBlocks(world, structureBB, 2, 4, 2, 8, 4, 3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
//            this.fillWithMetadataBlocks(world, structureBB, 7, 4, 4, 8, 4, 4, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
//            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 2, 4, 4, structureBB);
//            
//            
//            // Torches
//            for (int[] uvwm : new int[][]{
//            	{2,3,3,1},
//            	{8,3,3,3},
//            	{2,7,3,1},
//            	{8,7,3,3},
//            	{5,6,4,2},
//            })
//            {
//            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwm[3], this.coordBaseMode), uvwm[0], uvwm[1], uvwm[2], structureBB);
//            }
//            
//            
//            // Beds
//            for (int[] uvwm : new int[][]{
//            	{2,1,3,2},
//            	{7,1,2,3},
//            	{3,5,2,1},
//            	{7,5,2,3},
//            })
//            {
//            	for (boolean isHead : new boolean[]{false, true})
//            	{
//            		int orientation = uvwm[3];
//            		int u = uvwm[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
//            		int v = uvwm[1];
//            		int w = uvwm[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
//                	ModObjects.setModBedBlock(world,
//                			this.getXWithOffset(u, w),
//                			this.getYWithOffset(v),
//                			this.getZWithOffset(u, w),
//                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
//                			GeneralConfig.useVillageColors ? this.townColor2 : 14); // Red
//            	}
//            }
//            
//            // Chest
//        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
//            int chestU = 8;
//        	int chestV = 5;
//        	int chestW = 4;
//        	int chestO = 3;
//        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
//        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
//            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
//        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
//        	if (te instanceof IInventory)
//        	{
//            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
//				// Only add loot if the chest hasn't had loot added before
//				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
//				{
//					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
//				}
//        	}
//            
//    		// Villagers
//            if (!this.entitiesGenerated)
//            {
//            	this.entitiesGenerated=true;
//            	
//            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
//            	{
//	            	int[][] villagerPositions = new int[][]{
//	        			{3,1,3, -1, 0},
//	        			{8,1,3, -1, 0},
//	        			{2,5,3, -1, 0},
//	        			{8,5,3, -1, 0},
//	        			};
//	        		int countdownToAdult = 1+random.nextInt(villagerPositions.length); // One of the villagers here is an adult
//	            	
//	        		for (int[] ia :villagerPositions)
//	        		{
//	        			EntityVillager entityvillager = new EntityVillager(world);
//	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], (--countdownToAdult)==0?0:Math.min(random.nextInt(24001)-12000,0));
//	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
//	                    		random.nextFloat()*360F, 0.0F);
//	                    world.spawnEntityInWorld(entityvillager);
//	        		}
//            	}
//            }
//            
//            // Mossify
//    		this.mossify_low(world);
//            
//            // Clean items
//            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
//            return true;
//        }
//        
//        /**
//         * Returns the villager type to spawn in this component, based on the number
//         * of villagers already spawned.
//         */
//        @Override
//        protected int getVillagerType (int number) {return 0;}
//    }
    
    
    
    // --- Small Butcher Shop --- //
    
    public static class GroveButcherShop1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"            ",
            	" FFFFFFFFFFF",
            	" FFFFFFFFFFF",
            	" FFFFFFFFFFF",
            	" FFFFFFFFFFF",
            	" FFFFFFFFFFF",
            	" FFFFFFFFFFF",
            	" FFFFFFFFFFF",
            	" FFFFFF     ",
            	" FFFFFF     ",
            	"   FF       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveButcherShop1() {}

        public GroveButcherShop1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveButcherShop1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveButcherShop1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Pen
            	{7,0,9, 11,0,9}, 
            	{11,0,4, 11,0,8}, 
            	{7,0,3, 11,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
            	// Pen
            	{7,1,9, 11,1,9}, 
            	{11,1,4, 11,1,8}, 
            	{7,1,3, 11,1,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
        	
        	// Stripped Log (Vertical)
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Frame
            	{1,0,9, 1,3,9}, {6,0,9, 6,3,9}, 
            	{1,0,5, 1,2,5}, 
            	{1,0,1, 1,3,1}, {6,0,1, 6,3,1}, 
            	
            	// Trim
            	{2,2,1, 2,2,1}, {5,2,1, 5,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,2,8, 1,2,8}, 
            	{1,2,6, 1,2,6}, 
            	{1,2,4, 1,2,4}, {6,2,5, 6,2,6}, 
            	{1,2,2, 1,2,2}, {6,2,2, 6,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,2,9, 2,2,9}, {5,2,9, 5,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,0,1, 5,0,1}, {2,1,1, 2,1,1}, {5,1,1, 5,1,1}, {2,3,1, 5,4,1}, {3,5,1, 4,5,1}, 
            	// Left wall
            	{1,0,2, 1,1,4}, {1,0,6, 1,1,8},
            	// Right wall
            	{6,0,2, 6,1,6}, {6,0,7, 7,0,7}, {6,0,8, 6,2,8}, 
            	// Back wall
            	{2,0,9, 5,1,9}, {2,3,9, 5,4,9}, {3,5,9, 4,5,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }	
            
            // Windows
        	for (int[] uw : new int[][]{
        		{1, 3}, {1, 7}, // Left wall
        		{6, 3}, {6, 4}, // Right wall, facing yard
        		{3, 9}, {4, 9}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], 2, uw[1], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Upper roof
        		{3,6,1, 3,6,9, 0}, {4,6,1, 4,6,9, 1}, 
        		{2,5,1, 2,5,9, 0}, {5,5,9, 5,5,9, 1}, {5,5,1, 5,5,7, 1}, 
        		{1,4,1, 1,4,9, 0}, {6,4,1, 6,4,9, 1}, 
        		{0,3,1, 0,3,9, 0}, {7,3,1, 7,3,9, 1}, 
        		// Chair
        		{2,1,4, 2,1,4, 3}, 
        		{2,1,2, 2,1,2, 2}, 
        		// Front stairs
        		{3,0,0, 4,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Ceiling trim
    			// Front wall
    			{3,6,0, 0}, {4,6,0, 1}, 
    			{2,5,0, 0}, {3,5,0, 1+4}, {4,5,0, 0+4}, {5,5,0, 1}, 
//    			{2,4,0, 1+4}, {5,4,0, 0+4}, 
    			{1,3,0, 3+4}, {6,3,0, 3+4}, 
    			  
        		// Back wall
    			{3,6,10, 0}, {4,6,10, 1}, 
    			{2,5,10, 0}, {3,5,10, 1+4}, {4,5,10, 0+4}, {5,5,10, 1}, 
//    			{2,4,10, 1+4}, {5,4,10, 0+4}, 
    			{1,3,10, 2+4}, {6,3,10, 2+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Left skirts
    			{0,3,3, 0,3,7, 0}, 
    			{0,3,1, 0,3,2, 0+4}, {0,3,8, 0,3,9, 0+4}, 
    			// Right skirts
    			{7,3,3, 7,3,7, 1}, 
    			{7,3,1, 7,3,2, 1+4}, {7,3,8, 7,3,9, 1+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{1,4,10}, {6,4,10}, 
        		{1,4,0}, {6,4,0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
        		// Front beam
        		{2,4,0, 2,4,0}, {5,4,0, 5,4,0}, 
        		// Back beam
        		{2,4,10, 2,4,10}, {5,4,10, 5,4,10}, 
        		{2,3,10, 5,3,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
        		{0,4,10}, {7,4,10}, 
        		{0,4,0}, {7,4,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Interior roof
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for (int i=0; i<3; i++) {
            	// Left side meta 0
            	this.fillWithMetadataBlocks(world, structureBB, 1+i, 3+i, 2, 1+i, 3+i, STRUCTURE_DEPTH-3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            	// Right side meta 1
            	this.fillWithMetadataBlocks(world, structureBB, 6-i, 3+i, 2, 6-i, 3+i, STRUCTURE_DEPTH-3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            }
            
            
            // Planks
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,0,2, 5,0,5}, 
            	{5,0,6, 5,0,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Yard sard
        	
        	// Grass
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front accent
        		{7,0,4, 10,0,6}, {8,0,7, 10,0,7}, {7,0,8, 10,0,8}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
            
            
            // Hay bales
            this.fillWithMetadataBlocks(world, structureBB, 7, 1, 5, 7, 1, 6, Blocks.hay_block, 0, Blocks.hay_block, 0, false);
            
            
            // Torches
            for (int[] uvwm : new int[][]{
            	{2,2,0,2}, {5,2,0,2}, {0,2,5,3}, // House exterior
            	{2,3,3,1}, {5,3,7,3}, // House interior
            	{11,2,3,-1}, {11,2,9,-1}, // Animal pen
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwm[3], this.coordBaseMode), uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Counter
            this.fillWithMetadataBlocks(world, structureBB, 2, 0, 6, 4, 0, 8, Blocks.double_stone_slab, 0, Blocks.double_stone_slab, 0, false);
            this.fillWithMetadataBlocks(world, structureBB, 2, 1, 7, 3, 1, 7, Blocks.double_stone_slab, 0, Blocks.double_stone_slab, 0, false);
            
            
            // Fireplace
            // Furnace - this is a TileEntity and needs to have its meta assigned manually
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{{5,1,8,2}})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            // Chimney
            this.placeBlockAtCurrentPosition(world, Blocks.cobblestone, 0, 5, 5, 8, structureBB);
            this.coordsCobblestone = FunctionsVN.addSingleCoordinate(Blocks.cobblestone, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {5, 5, 8});
            
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{5,2,8, 5,4,8}, {5,6,8,5,7,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.cobblestone_wall, 0, Blocks.cobblestone_wall, 0, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(Blocks.cobblestone_wall, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            // Table
            for (int[] uvwuvwo : new int[][]{
            	{2,1,3, -2},  
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
            
            // 0: nuffin
            // 1: poppy
            // 2: dandelion
            int flowernumber = random.nextInt(2)+1;
            
            // Flower pot on table
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 5, 1, 2, structureBB);
        	this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowernumber, 5, 2, 2, structureBB);
        	
        	
			// Solid color banners
    		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
    		if (testForBanner!=null)
			{
    			for (int[] uvwohc : new int[][]{ // u, v, w, orientation, isHanging, color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				// Front window
    				{3,4,0, 2, 1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
    				{4,4,0, 2, 1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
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
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 1, 2, 1, 1},
            	{4, 1, 1, 2, 1, 0},
            	{6, 1, 7, 1, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
        		{4, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{9, 1, 6},
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, true, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
		                    world.spawnEntityInWorld(animal);	
		            	}
	        		}
            	}
            	
            	// Villager
            	int u = random.nextInt(3)+3;
            	int v = 1;
            	int w = random.nextInt(4)+3;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 4, 1, 0);
    			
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
        protected int getVillagerType (int number) {return 4;}
    }
    
    
    
    // --- Large Butcher Shop --- //
    
    public static class GroveButcherShop2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	"   P   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveButcherShop2() {}

        public GroveButcherShop2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveButcherShop2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveButcherShop2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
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
            for (int uvw[] : new int[][]{
            	{6, 0, 5},
            	{0, 0, 14},
            	})
            {
                // Add foundations
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
        		
                // The actual decor
        		for (int j=0; j<uvw.length; j++)
                {
        			int decorHeightY = uvw[1]+1;
        			
        			// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(decorHeightY),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
                			);
                	
                	// Get ground level
                	if (this.decorHeightY.size()<(j+1))
                	{
                		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
                		// Add new ground level
                		//decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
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
                			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 1,
                			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
                	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
                }
            }
            
        	
        	// Stripped Log (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,1,1, 1,4,1}, 
            	{1,1,8, 1,8,8}, 
            	{1,5,4, 1,8,4}, 
            	{5,1,1, 5,4,1}, 
            	{5,1,8, 5,8,8}, 
            	{5,5,4, 5,8,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,8,5, 1,8,7}, 
            	{1,6,5, 1,6,5}, {1,6,7, 1,6,7}, 
            	{1,4,2, 1,4,7}, 
            	{1,2,2, 1,2,2}, {1,2,4, 1,2,5}, {1,2,7, 1,2,7}, 
            	
            	{5,8,5, 5,8,7}, 
            	{5,6,5, 5,6,5}, {5,6,7, 5,6,7}, 
            	{5,4,2, 5,4,7}, 
            	{5,2,2, 5,2,2}, {5,2,4, 5,2,5}, {5,2,7, 5,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,1, 4,4,1}, {2,8,4, 4,8,4}, 
            	{2,4,8, 4,4,8}, {2,8,8, 4,8,8}, 
            	
            	{2,6,8, 2,6,8}, {4,6,8, 4,6,8}, 
            	{2,6,4, 4,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Floors
            this.fillWithMetadataBlocks(world, structureBB, 2, 0, 4, 2, 0, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
            // Wood second story
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	this.fillWithMetadataBlocks(world, structureBB, 3, 4, 5, 4, 4, 7, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            
        	
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Under entry
            	{3,0,1, 3,0,1}, 
            	// Floor
            	{2,0,2, 4,0,2}, {2,0,3, 2,0,3}, {4,0,4, 4,0,4}, {2,0,6, 4,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
    		
    		
    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front wall
    			{3,6,1, 3,6,1}, 
    			{2,5,1, 4,5,1}, 
            	{2,1,1, 2,3,1}, {3,3,1, 3,3,1}, {4,1,1, 4,3,1}, 
            	{2,5,4, 4,5,4}, {2,7,4, 4,7,4}, {2,9,4, 4,9,4}, 
            	// Left wall
            	{1,1,2, 1,1,7}, {1,3,2, 1,3,7}, {1,5,5, 1,5,7}, {1,7,5, 1,7,7}, 
            	// Right wall
            	{5,1,2, 5,1,7}, {5,3,2, 5,3,7}, {5,5,5, 5,5,7}, {5,7,5, 5,7,7}, 
            	// Back wall
            	{2,1,8, 2,3,8}, {3,0,8, 3,0,8}, {3,3,8, 3,3,8}, {4,1,8, 4,3,8}, 
            	{2,5,8, 4,5,8}, {2,7,8, 4,7,8}, {2,9,8, 4,9,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1,2,3}, {1,2,6}, {5,2,3}, {5,2,6}, // First floor
        		{1,6,6}, {5,6,6}, {3,6,8}, // Second floor
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Lower crossbeam
    			{2,4,0, 4,4,0}, 
    			// Upper crossbeam
    			{2,8,3, 4,8,3}, {2,8,9, 4,8,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);
    		}
    		for (int[] uvw : new int[][]{
    			{2,5,0}, {4,5,0}, 
    			{2,9,3}, {4,9,3}, 
    			{2,9,9}, {4,9,9}, 
    			// Upper roof corners
        		{0,9,10}, {6,9,10}, 
        		{0,9,2}, {6,9,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Lower rooftop
    			{3,7,0, 3,7,3}, 
    			// Upper rooftop
    			{3,11,4, 3,11,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);
    		}
    		for (int[] uvw : new int[][]{
    			// Upper roof
        		{0,9,9}, {1,9,10}, {5,9,10}, {6,9,9}, 
        		{0,9,3}, {1,9,2}, {5,9,2}, {6,9,3}, 
        		// Lower roof
        		{0,5,9}, {6,5,9}, 
        		{0,5,0}, {6,5,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Ceiling trim
    			// Front wall
    			{3,6,0, 3+4}, 
    			{2,6,0, 0}, {4,6,0, 1}, 
//    			{2,5,0, 1+4}, {4,5,0, 0+4}, 
    			{1,5,0, 0}, {5,5,0, 1}, 
    			{1,4,0, 3+4}, {5,4,0, 3+4}, 
    			
    			// Upper front wall
    			{3,10,3, 3+4}, 
    			{2,10,3, 0}, {4,10,3, 1}, 
    			{1,9,3, 0}, {5,9,3, 1}, 
        		{1,8,3, 3+4}, {5,8,3, 3+4}, 
        		
        		// Upper back wall
        		{3,10,9, 2+4}, 
    			{2,10,9, 0}, {4,10,9, 1}, 
    			{1,9,9, 0}, {5,9,9, 1}, 
        		{1,8,9, 2+4}, {5,8,9, 2+4}, 
        		
        		// Back wall
        		{1,4,9, 2+4}, {5,4,9, 2+4}, 
        		
        		// Side trims
        		{0,8,8, 0+4}, {6,8,8, 1+4}, 
        		{0,8,4, 0+4}, {6,8,4, 1+4}, 
        		
        		// Upper roof horns
        		{3,11,10, 2+4}, 
        		{3,11,9, 3}, 
        		{3,11,3, 2}, 
        		{3,11,2, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Ceiling trim
    			// Lower
    			{0,4,1, 0,4,2, 0+4}, {0,4,3, 0,4,6, 0}, {0,4,7, 0,4,8, 0+4}, 
    			{6,4,1, 6,4,2, 1+4}, {6,4,3, 6,4,6, 1}, {6,4,7, 6,4,8, 1+4}, 
    			{2,4,9, 4,4,9, 2}, 
    			// Upper
    			{0,8,4, 0,8,4, 0+4}, {0,8,5, 0,8,7, 0}, {0,8,8, 0,8,8, 0+4}, 
    			{6,8,4, 6,8,8, 1+4}, {6,8,5, 6,8,7, 1}, {6,8,8, 6,8,8, 1+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Upper roof
        		{2,10,4, 2,10,8, 0}, {4,10,4, 4,10,4, 1}, {4,10,6, 4,10,8, 1}, 
        		{1,9,4, 1,9,8, 0}, {5,9,4, 5,9,8, 1}, 
        		// Lower roof
        		{2,6,1, 2,6,3, 0}, {4,6,1, 4,6,3, 1}, 
        		{1,5,1, 1,5,3, 0}, {5,5,1, 5,5,3, 1}, 
        		// Floor separators
        		{3,4,4, 4,4,4, 7}, 
        		// Bench
        		{2,1,6, 2,1,7, 1}, 
        		// Stairs
        		{2,4,7, 2,4,7, 3}, 
        		{2,3,6, 2,3,6, 3}, 
        		{2,2,5, 2,2,5, 3}, 
        		{2,1,4, 2,1,4, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Planks
            for(int[] uvwuvw : new int[][]{
            	// Lower front roof
            	{3,6,2, 3,6,3}, 
            	{2,5,2, 4,5,3}, 
            	// Upper roof
            	{3,10,4, 3,10,8}, 
            	// Stairs
        		{2,3,7, 2,3,7, 3}, 
        		{2,1,5, 2,1,5, 3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	

        	// Grass
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front accent
        		{1,0,9, 5,0,14}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
        	
        	
        	// Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int u : new int[]{1,5})
        	{
        		this.fillWithMetadataBlocks(world, structureBB, u, 1, 9, u, 1, 13, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
        	}
        	this.fillWithMetadataBlocks(world, structureBB, 1, 1, 14, 5, 1, 14, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
        	
            // Torches
        	for (int u : new int[]{1,5})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, u, 2, 14, structureBB);
        	}
            for (int[] uvwo : new int[][]{
            	{3,3,0, 2},
            	{3,3,9, 0},
            	{3,9,3, 2},
            	{3,3,2, 0},
            	{3,3,7, 2},
            	{3,7,7, 2},
            	{3,7,5, 0},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            // Counter
            this.fillWithMetadataBlocks(world, structureBB, 3, 0, 3, 4, 0, 3, Blocks.double_stone_slab, 0, Blocks.double_stone_slab, 0, false);
            this.placeBlockAtCurrentPosition(world, Blocks.double_stone_slab, 0, 3, 0, 4, structureBB);
            this.fillWithMetadataBlocks(world, structureBB, 3, 0, 5, 4, 0, 5, Blocks.double_stone_slab, 0, Blocks.double_stone_slab, 0, false);
            this.placeBlockAtCurrentPosition(world, Blocks.double_stone_slab, 0, 4, 1, 4, structureBB);
            
            // Chimney
            for(int[] uvwuvw : new int[][]{
            	{4,6,5, 4,9,5}, {4,11,5, 4,11,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.cobblestone_wall, 0, Blocks.cobblestone_wall, 0, false);
                this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(Blocks.cobblestone_wall, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);	
            }
            // Smoker - this is a TileEntity and needs to have its meta assigned manually
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{{4,5,5,0}})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            // Roof plug
            this.placeBlockAtCurrentPosition(world, Blocks.cobblestone, 0, 4,10,5, structureBB);
            this.coordsCobblestone = FunctionsVN.addSingleCoordinate(Blocks.cobblestone, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {4, 10, 5});
                        
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 1, 2, 1, 0},
            	{3, 1, 8, 0, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }

        	
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{3, 1, 12},
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, true, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
		                    world.spawnEntityInWorld(animal);	
		            	}
	        		}
            	}
            	
            	// Villager
            	boolean levelflag = random.nextBoolean();
            	int u = levelflag ? random.nextInt(2)+3 : 3;
            	int v = levelflag ? 5 : 1;
            	int w = levelflag ? random.nextInt(2)+6 : random.nextInt(6)+2;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 4, 1, 0);
    			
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
        protected int getVillagerType (int number) {return 4;}
    }
    
    
    
    // --- Cartographer House --- //
    
    public static class GroveCartographer1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"       ",
            	"       ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFFFF ",
            	" FFPFF ",
            	"   P   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveCartographer1() {}

        public GroveCartographer1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveCartographer1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveCartographer1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
                        
            
            // Left windows
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            this.fillWithMetadataBlocks(world, structureBB, 1, 2, 2, 1, 2, 6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
       		
            
            // Log Frame
            // Corners
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for (int[] uw : new int[][]{
            	{1,2}, {5,2},
            	{1,8}, {5,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 1, uw[1], uw[0], 4, uw[1], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
            }
            // Upper rim
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for (int u : new int[]{1, 5})
            {
            	this.fillWithMetadataBlocks(world, structureBB, u, 4, 3, u, 4, 7, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);
            }
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for (int w : new int[]{2, 8})
            {
            	this.fillWithMetadataBlocks(world, structureBB, 2, 4, w, 4, 4, w, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,0,3, 4,0,7}, 
            	// Roof
            	{3,6,2, 3,6,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Entry floor
            	{3,0,2, 3,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,1,3, 1,1,7}, 
        		{1,2,3, 1,2,3}, {1,2,5, 1,2,5}, {1,2,7, 1,2,7}, 
        		{1,3,3, 1,3,7}, 
        		// Right wall
            	{5,1,3, 5,1,7}, 
        		{5,2,3, 5,2,3}, {5,2,5, 5,2,5}, {5,2,7, 5,2,7}, 
        		{5,3,3, 5,3,7},
        		// Front wall
        		{2,1,2, 2,2,2}, {2,3,2, 4,3,2}, {4,1,2, 4,2,2}, {2,5,2, 4,5,2}, 
        		// Back wall 
        		{2,1,8, 2,3,8}, {3,1,8, 3,1,8}, {3,3,8, 3,3,8}, {4,1,8, 4,3,8}, {2,5,8, 4,5,8},
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 4}, {1, 2, 6}, // Left wall
        		{5, 2, 4}, {5, 2, 6}, // Right wall
        		{3, 2, 8}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{2,6,2, 2,6,8, 0}, {4,6,2, 4,6,8, 1}, 
        		{1,5,2, 1,5,8, 0}, {5,5,2, 5,5,8, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left trim
    			{0,4,7, 0,4,8, 0+4}, 
    			{0,4,4, 0,4,6, 0},
    			{0,4,2, 0,4,3, 0+4}, 
        		        		
        		// Right trim
    			{6,4,7, 6,4,8, 1+4}, 
        		{6,4,4, 6,4,6, 1}, 
        		{6,4,2, 6,4,3, 1+4},
        		
    			// Front trim
        		{3,7,1, 3,7,1, 2}, 
        		{3,7,0, 3,7,0, 3+4}, 
        		{2,6,1, 2,6,1, 0}, {3,6,1, 3,6,1, 3+4}, {4,6,1, 4,6,1, 1}, 
        		{1,5,1, 1,5,1, 0}, {2,5,1, 2,5,1, 1+4}, {4,5,1, 4,5,1, 0+4}, {5,5,1, 5,5,1, 1}, 
        		{1,4,1, 1,4,1, 3+4}, {5,4,1, 5,4,1, 3+4}, 
        		
        		// Rear trim
        		{3,7,9, 9,7,9, 3}, 
        		{3,7,10, 3,7,10, 2+4}, 
        		{2,6,9, 2,6,9, 0}, {3,6,9, 3,6,9, 2+4}, {4,6,9, 4,6,9, 1}, 
        		{1,5,9, 1,5,9, 0}, {2,5,9, 2,5,9, 1+4}, {4,5,9, 4,5,9, 0+4}, {5,5,9, 5,5,9, 1}, 
        		{1,4,9, 1,4,9, 2+4}, {5,4,9, 5,4,9, 2+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			// Corners
        		{0,5,10}, {6,5,10}, 
        		{0,5,0}, {6,5,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{3,7,2, 3,7,8}, 
    			// Corners
        		{1,5,10, 1,5,10}, {5,5,10, 5,5,10}, 
        		{0,5,9, 0,5,9}, {6,5,9, 6,5,9}, 
        		{0,5,1, 0,5,1}, {6,5,1, 6,5,1}, 
        		{1,5,0, 1,5,0}, {5,5,0, 5,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
        	
            // Torches
            for (int[] uvwo : new int[][]{
            	{3,4,1,2}, {3,4,3,0}, // Front wall
            	{3,4,7,2}, // Back wall
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 2, 2, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            // Table
            for (int[] uvwuvwo : new int[][]{
            	{2,1,3, 3},  
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
            
            // Cartography Table
        	blockObject = ModObjects.chooseModCartographyTable(this.materialType.woodMeta); Block cartographyTableBlock = (Block) blockObject[0]; int cartographyTableMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, cartographyTableBlock, cartographyTableMeta, 3, 1, 6, structureBB);
            // Carpet
            int[] carpetU = new int[]{2,2,2,3,4,4,4,3};
            int[] carpetW = new int[]{5,6,7,7,7,6,5,5};
            for (int i=0; i<=7; i++)
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.carpet, i%2==0?
            			(GeneralConfig.useVillageColors ? this.townColor3 : 6):(GeneralConfig.useVillageColors ? this.townColor2 : 14), // Pink and Red
            			carpetU[i], 1, carpetW[i], structureBB);
            }
            
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 4;
        	int chestV = 1;
        	int chestW = 3;
        	int chestO = 3;
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_CARTOGRAPHER);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
            
        	
            // Trapdoor rim
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 6 : 4, 0, 1, 1, structureBB); // Left
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 7 : 5, 6, 1, 1, structureBB); // Right
        	for (int u : new int[]{1,2,4,5})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, u, 1, 1, structureBB); // Sod
        		this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[this.coordBaseMode], u, 1, 0, structureBB); // Front face
        	}
        	
        	// Flowers on top
        	for (int f : new int[]{1,2,4,5})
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
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, f, 2, 1, structureBB);
        	}
        	
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
        	
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = random.nextInt(3)+2;
            	int v =  1;
            	int w = random.nextInt(2)+4;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 1, 2, 0);
    			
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
        protected int getVillagerType (int number) {return 1;}
    }
        
    
    
    // --- Fisher Cottage --- //
    
    public static class GroveFisherCottage1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"          ",
            	"     FFF  ",
            	"    FFFF  ",
            	"  FFFFFFF ",
            	" FFFFFFFF ",
            	" FFFFFFFF ",
            	" FFFFFFFF ",
            	"  FFFFFF  ",
            	"  FFFFFF  ",
            	"   FFFFF  ",
            	"    FFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveFisherCottage1() {}

        public GroveFisherCottage1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveFisherCottage1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveFisherCottage1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Log Frame
        	// Stripped Log (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,2,5, 3,6,5}, {7,2,5, 7,6,5}, 
            	{3,2,1, 3,6,1}, {7,2,1, 7,6,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,6,2, 3,6,4}, 
            	{7,6,2, 7,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{4,6,1, 6,6,1}, 
            	{4,6,5, 6,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Floor
            this.fillWithMetadataBlocks(world, structureBB, 3, 1, 1, 7, 1, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 4, 2, 2, 4, 2, 4, Blocks.water, 0, Blocks.water, 0, false);
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{5,2,2, 6,2,4}, 
            	// Balcony
            	{5,1,6, 5,1,7}, // Instead of fences b/c waterlogging
            	// Ceiling
            	{5,8,1, 5,8,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{3,2,2, 3,3,4}, {3,4,2, 3,4,2}, {3,4,4, 3,4,4}, {3,5,2, 3,5,4}, 
            	// Right wall
            	{7,2,2, 7,3,4}, {7,4,2, 7,4,2}, {7,4,4, 7,4,4}, {7,5,2, 7,5,4}, 
            	// Front wall
            	{4,2,1, 6,2,1}, {4,3,1, 4,4,1}, {6,3,1, 6,4,1}, {4,5,1, 6,5,1}, {4,7,1, 6,7,1}, 
            	// Back wall
            	{4,2,5, 6,2,5}, {4,3,5, 4,4,5}, {6,3,5, 6,4,5}, {4,5,5, 6,5,5}, {4,7,5, 6,7,5}, 
            	// Basin floor
            	{4,1,2, 4,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{3, 4, 3}, // Left wall
        		{7, 4, 3}, // Right wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{4,8,1, 4,8,5, 0}, {6,8,1, 6,8,5, 1}, 
        		{3,7,1, 3,7,5, 0}, {7,7,1, 7,7,5, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left trim
    			{2,6,5, 2,6,5, 0+4}, 
    			{2,6,2, 2,6,4, 0}, 
    			{2,6,1, 2,6,1, 0+4}, 
        		        		
        		// Right trim
    			{8,6,5, 8,6,5, 1+4}, 
    			{8,6,2, 8,6,4, 1}, 
    			{8,6,1, 8,6,1, 1+4}, 
        		
    			// Front trim
        		{4,8,0, 4,8,0, 0}, {5,8,0, 5,8,0, 3+4}, {6,8,0, 6,8,0, 1}, 
//        		{4,7,0, 4,7,0, 1+4}, {6,7,0, 6,7,0, 0+4}, 
        		{3,7,0, 3,7,0, 0}, {7,7,0, 7,7,0, 1}, 
        		{3,6,0, 3,6,0, 3+4}, {7,6,0, 7,6,0, 3+4}, 
        		
        		// Rear trim
        		{4,8,6, 4,8,6, 0}, {5,8,6, 5,8,6, 2+4}, {6,8,6, 6,8,6, 1}, 
//        		{4,7,6, 4,7,6, 1+4}, {6,7,6, 6,7,6, 0+4}, 
        		{3,7,6, 3,7,6, 0}, {7,7,6, 7,7,6, 1}, 
        		{3,6,6, 3,6,6, 2+4}, {7,6,6, 7,6,6, 2+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{5,9,6}, 
        		{5,9,0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
        	for(int[] uvwuvw : new int[][]{
        		{4,6,6, 6,6,6}, 
        		{4,7,6, 4,7,6}, {6,7,6, 6,7,6}, 
        		
        		{4,6,0, 6,6,0},
        		{4,7,0, 4,7,0}, {6,7,0, 6,7,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{5,9,1, 5,9,5}, 
    			// Corners
        		{2,7,6, 2,7,6}, {8,7,6, 8,7,6}, 
        		{2,7,0, 2,7,0}, {8,7,0, 8,7,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
        	
        	// Various wooden stairs
        	for (int[] uvwo : new int[][]{
        		{5, 2, 6, 2}, // Back platform
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
            // Torches
            for (int[] uvwo : new int[][]{
            	{5,5,0,2},
            	{5,5,6,0},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{5, 3, 1, 2, 1, 1},
            	{5, 3, 5, 0, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            // Trapdoor gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
    		this.fillWithMetadataBlocks(world, structureBB, 4, 3, 2, 4, 3, 4, biomeTrapdoorBlock, this.coordBaseMode%2==0?6:4, biomeTrapdoorBlock, this.coordBaseMode%2==0?6:4, false);
    		
    		//this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 6 : 4, 0, 1, 1, structureBB); // Left
        	//this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 7 : 5, 6, 1, 1, structureBB); // Right
    		
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 6;
        	int chestV = 3;
        	int chestW = 4;
        	int chestO = 2;
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_FISHER);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
            
        	
        	// --- Backyard --- //
            
        	
//            // Grass rim
//        	for (int[] uvwm : new int[][]{
//        		{1,3}, 
//        		{0,4}, {0,5}, {0,6}, 
//        		{1,7}, 
//        		{2,8}, {3,8}, 
//        		{4,9}, {4,10}, {5,10}, {6,10}, {7,10}, 
//        		{8,8}, 
//        		{9,8}, {9,7}, {9,6}, {9,5}, {9,4}, 
//        		{8,3}, 
//        		{7,0}, 
//           		})
//        	{
//            	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uvwm[0], 1, uvwm[1], structureBB);
//            }
            
            
            // Water with modular boundary
    		// This puts up a dirt/grass wall to keep in the water if it's not level with the surrounding ground
            for(int[] uvwb : new int[][]{
            	// u,v,w (of exterior water block)
            	// Sides - 1:forward (away from you), 2:rightward, 4:backward (toward you), 8: leftward
            	// 0: Just place water, don't enclose
            	                                                      {5,1,9, 1+8}, {6,1,9, 1}, 
            	                                        {4,1,8, 1+8}, {5,1,8, 0},   {6,1,8, 0}, {7,1,8, 2}, 
            	              {2,1,7, 1+8}, {3,1,7, 1}, {4,1,7, 0},                 {6,1,7, 0}, {7,1,7, 0}, {8,1,7, 1+2}, 
            	{1,1,6, 1+8}, {2,1,6, 0}, {3,1,6, 0}, {4,1,6, 0},                   {6,1,6, 0}, {7,1,6, 0}, {8,1,6, 2}, 
            	{1,1,5, 8},   {2,1,5, 0},                                                                   {8,1,5, 2}, 
            	{1,1,4, 4+8}, {2,1,4, 0},                                                                   {8,1,5, 2+4}, 
            	              {2,1,3, 8}, 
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
        	
        	// Balcony
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBlock = (Block)blockObject[0]; int biomeWoodSlabMeta = (Integer)blockObject[1];
        	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBlock, biomeWoodSlabMeta, 5, 2, 7, structureBB);
    		
    		// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoo : new int[][]{
    			// u, v, w, orientationIfChest, orientationIfUTDBarrel
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfUTDBarrel:  1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
            	{2,2,2, 3,-1},
            	{7,2,9, 1,-1},
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType) {barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];}
    			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoo[0], uvwoo[2]), this.getYWithOffset(uvwoo[1]), this.getZWithOffset(uvwoo[0], uvwoo[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoo[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoo[4], this.coordBaseMode), 2);
                // Dirt beneath
                this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvwoo[0], uvwoo[1]-1, uvwoo[2], structureBB);
            }
    		
    		
    		// Front steps
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int uvwm[] : new int[][]{
        		{4, 2, 0, 0}, // Corner
        		{5, 2, 0, 3},
        		{6, 2, 0, 1}, // Corner
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]), uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]));
        	}
        	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 7, 1, 0, structureBB);
        	
            // Clear path for easier entry
        	for (int[] uvw : new int[][]{
        		{4, GROUND_LEVEL, -1}, 
        		{5, GROUND_LEVEL, -1}, 
        		{6, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
        	
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = random.nextInt(2)+5;
            	int v =  3;
            	int w = random.nextInt(2)+2;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 2, 0);
    			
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
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Fletcher House --- //
    
    public static class GroveFletcherHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"           ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	"   FFFFF   ",
            	"    FFF    ",
            	"     P  F F",
            	"    FPF FFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveFletcherHouse1() {}

        public GroveFletcherHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveFletcherHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveFletcherHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Decor
            for (int uvw[] : new int[][]{
            	{1, 1, 1},
            	})
            {
                // Add foundations
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
        		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-2, uvw[2], structureBB);
        		
                // The actual decor
        		for (int j=0; j<uvw.length; j++)
                {
        			int decorHeightY = uvw[1];
        			
        			// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(decorHeightY),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
                			);
                	
                	// Get ground level
                	if (this.decorHeightY.size()<(j+1))
                	{
                		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
                		// Add new ground level
                		//decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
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
                			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
                			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
                	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
                }
            }
        	
            // The grass patch in front
            for (int[] uwg : new int[][]{ // g is grass type
            	{8,0,0},
            	{9,0,1},
            	{10,0,1},
            	{8,1,0},
            	{10,1,0},
            })
            {
    			if (uwg[2]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uwg[0], GROUND_LEVEL, uwg[1], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uwg[0], GROUND_LEVEL, uwg[1], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uwg[0], GROUND_LEVEL+1, uwg[1], structureBB);
    			}
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,1,7, 1,4,7}, 
            	{9,1,7, 9,4,7}, 
            	{1,1,4, 1,4,4}, 
            	{9,1,4, 9,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,4,5, 1,4,6}, 
            	{9,4,5, 9,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,7, 8,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Floor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            this.fillWithMetadataBlocks(world, structureBB, 4, 0, 3, 6, 0, 3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 3, 0, 4, 7, 0, 4, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 2, 0, 5, 8, 0, 6, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 5, 0, 2, structureBB);
            

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front walls
            	{2,1,4, 2,4,4}, {8,1,4, 8,4,4}, 
            	// Left wall
            	{1,1,5, 1,1,6}, {1,3,5, 1,3,6}, {1,5,5, 1,5,6}, 
            	// Right wall
            	{9,1,5, 9,1,6}, {9,3,5, 9,3,6}, {9,5,5, 9,5,6}, 
            	// Back wall
            	{2,1,7, 8,1,7}, {2,2,7, 2,2,7}, {4,2,7, 4,2,7}, {6,2,7, 6,2,7}, {8,2,7, 8,2,7}, {2,3,7, 8,3,7}, {4,5,7, 6,5,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
    		
            
            // Front wall
            this.fillWithMetadataBlocks(world, structureBB, 4, 1, 2, 6, 4, 2, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 5}, {1, 2, 6}, // Left wall
        		{9, 2, 5}, {9, 2, 6}, // Right wall
        		{3, 2, 7}, {5, 2, 7}, {7, 2, 7}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Planks across roof
        	this.fillWithMetadataBlocks(world, structureBB, 5, 6, 3, 5, 6, 8, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,5,7, 3,5,7, 2}, {7,5,7, 9,5,7, 2}, 
        		
        		{4,6,7, 4,6,7, 0}, {6,6,7, 6,6,7, 1},
        		{1,6,6, 4,6,6, 2}, {6,6,6, 9,6,6, 2},
        		
        		{1,6,5, 4,6,5, 3}, {6,6,5, 9,6,5, 3},
        		{4,6,3, 4,6,4, 0}, {6,6,3, 6,6,4, 1}, 
        		
        		{1,5,4, 3,5,4, 3}, {7,5,4, 9,5,4, 3}, 
        		{3,5,3, 3,5,3, 0}, {7,5,3, 7,5,3, 1}, 
        		
        		// Ceiling struts
        		{3,5,5, 3,5,6, 0}, {7,5,5, 7,5,6, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Ceiling trim
    			// Front side
    			{5,6,2, 3}, 
    			{1,4,3, 3}, {2,4,3, 0}, {8,4,3, 1}, {9,4,3, 3}, 
    			{3,4,2, 0}, {4,5,2, 0}, {6,5,2, 1}, {7,4,2, 1}, 
    			
    			// Left side
    			{0,6,6, 2}, {0,6,5, 3}, 
//    			{0,5,6, 3+4}, {0,5,5, 2+4}, 
    			{0,5,7, 2}, {0,5,4, 3}, 
    			{0,4,8, 2+4}, {0,4,7, 3+4}, {0,4,4, 2+4}, {0,4,3, 3+4}, 
    			
    			// Right side
    			{10,6,6, 2}, {10,6,5, 3}, 
//    			{10,5,6, 3+4}, {10,5,5, 2+4}, 
    			{10,5,7, 2}, {10,5,4, 3}, 
    			{10,4,8, 2+4}, {10,4,7, 3+4}, {10,4,4, 2+4}, {10,4,3, 3+4}, 
    			
        		// Back side
    			{7,5,8, 1}, {6,6,8, 1}, {4,6,8, 0}, {3,5,8, 0}, 
    			{9,4,8, 2}, {8,4,8, 2}, {7,4,8, 0+4}, {6,5,8, 0+4}, {5,6,8, 2}, {4,5,8, 1+4}, {3,4,8, 1+4}, {2,4,8, 2}, {1,4,8, 2}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
        	for(int[] uvwuvw : new int[][]{
        		// Left
        		{0,5,6, 0,5,6}, {0,5,5, 0,5,5}, 
        		{0,4,5, 0,4,6}, 
        		// Right
        		{10,5,6, 10,5,6}, {10,5,5, 10,5,5}, 
        		{10,4,5, 10,4,6}, 
        		// Back
        		{4,5,8, 4,5,8}, {6,5,8, 6,5,8}, 
        		{4,4,8, 6,4,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{5,7,2, 5,7,8}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	
        	// Torches
            for (int[] uvwo : new int[][]{
            	{5,3,1,2}, {5,3,3,0}, // Front door
            	{4,4,6,2}, {6,4,6,2}, {4,2,8,0}, {6,2,8,0}, // Back wall
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{5, 1, 2, 2, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            // Plank framework
            for (int u : new int[]{3,7})
            {
            	this.fillWithMetadataBlocks(world, structureBB, u, 1, 3, u, 4, 3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            }
            for (int u : new int[]{4,6})
            {
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, u, 5, 3, structureBB);
            }
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 5, 5, 2, structureBB);
            
            // Table
            this.fillWithMetadataBlocks(world, structureBB, 8, 1, 5, 8, 1, 6, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            
            // 0: nuffin
            // 1: poppy
            // 2: dandelion
            int flowernumber = random.nextInt(2)+1;
            
            // Flower pot on table
        	this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowernumber, 8, 2, 6, structureBB);
        	
            // Fletching Table
        	blockObject = ModObjects.chooseModFletchingTable(this.materialType.woodMeta); Block fletchingTableBlock = (Block) blockObject[0]; int fletchingTableMeta = (Integer) blockObject[1];
        	this.placeBlockAtCurrentPosition(world, fletchingTableBlock, fletchingTableMeta, 2, 1, 6, structureBB);
            
            // Carpet
            this.fillWithMetadataBlocks(world, structureBB, 4, 1, 5, 6, 1, 5, Blocks.carpet, (GeneralConfig.useVillageColors ? this.townColor3 : 4), Blocks.carpet, (GeneralConfig.useVillageColors ? this.townColor2 : 6), false); // Pink
            
            
            // --- Front awning --- //
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for (int u : new int[]{4,6})
            {
            	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, u, 0, 0, structureBB);
                this.fillWithMetadataBlocks(world, structureBB, u, 1, 0, u, 3, 0, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
                this.fillWithMetadataBlocks(world, structureBB, u, 4, 0, u, 4, 1, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);
            }
            // Wool
            this.placeBlockAtCurrentPosition(world, Blocks.wool, (GeneralConfig.useVillageColors ? this.townColor3 : 6), 5, 4, 0, structureBB); // Pink
            this.placeBlockAtCurrentPosition(world, Blocks.wool, (GeneralConfig.useVillageColors ? this.townColor2 : 14), 5, 4, 1, structureBB); // Red
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{5, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = random.nextInt(5)+3;
            	int v =  1;
            	int w = random.nextInt(3)+4;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 4, 0);
    			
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
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Grove Large Library --- //
    
    public static class GroveLibrary1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"                   ",
            	"  FFFFFFFFFFFFFFF  ",
            	"  FFFFFFFFFFFFFFF  ",
            	"  FFFFFFFFFFFFFFF  ",
            	"  FFFFFFFFFFFFFFF  ",
            	"  FFFFFFFFFFFFFFF  ",
            	"  FFFFFFFFFFFFFFF  ",
            	"  FFFFFFFFFFFFFFF  ",
            	"       FFFFF       ",
            	"        FFF        ",
            	"         F         ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveLibrary1() {}
        
        public GroveLibrary1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveLibrary1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveLibrary1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Stone
            for(int[] uvwuvw : new int[][]{
            	// Foundation
            	{2,0,9, 16,0,9}, 
            	{2,0,3, 6,0,3}, {12,0,3, 16,0,3},
            	{2,0,4, 2,0,8},
            	{16,0,4, 16,0,8},
            	{8,0,1, 10,0,1},
            	// Around front door
            	{7,0,2, 7,3,2}, {11,0,2, 11,3,2},
            	{8,1,1, 8,3,1}, {10,1,1, 10,3,1},
            	// Interior stairs
            	{6,1,5, 6,2,5}, {12,1,5, 12,2,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
        	for (int[] uvw : new int[][]{
        			{9,3,1},
        			{5,1,5},
        			{13,1,5},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
                this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            }	

            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Platform
            	{8,3,2, 10,3,2}, {7,3,3, 11,3,5},
            	// Interior plank beams
            	{3,6,4, 6,6,4}, {12,6,4, 15,6,4}, {3,6,8, 15,6,8},
            	{3,7,4, 7,7,5}, {11,7,4, 15,7,5}, {3,7,7, 15,7,7}, {1,8,6, 17,8,6},
            	{9,9,3, 9,9,5}, 
            	{8,8,4, 10,8,5}, 
            	// Floor
            	{3,0,4, 15,0,8}, 
            	{7,0,3, 11,0,3}, 
            	{8,0,2, 10,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Left walls
    			{2,5,4, 2,6,8}, 
    			{2,3,4, 2,3,8}, 
    			{2,2,4, 2,2,4}, {2,2,8, 2,2,8}, 
    			{2,1,4, 2,1,8}, 
            	// Right walls
    			{16,5,4, 16,6,8}, 
    			{16,3,4, 16,3,8}, 
    			{16,2,4, 16,2,4}, {16,2,8, 16,2,8}, 
    			{16,1,4, 16,1,8}, 
            	// Front walls
    			{3,5,3, 5,5,3}, 
    			{3,3,3, 5,3,3}, 
    			{3,2,3, 3,2,3}, {5,2,3, 5,2,3}, 
    			{3,1,3, 5,1,3}, 
    			
    			{8,8,3, 10,8,3}, 
    			{7,6,3, 11,6,3}, 
    			{7,4,3, 7,5,3}, {9,4,3, 9,5,3}, {11,4,3, 11,5,3}, 
    			
    			{13,5,3, 15,5,3}, 
    			{13,3,3, 15,3,3}, 
    			{13,2,3, 13,2,3}, {15,2,3, 15,2,3}, 
    			{13,1,3, 15,1,3}, 
    			
            	// Back wall
    			{3,5,9, 15,5,9}, 
    			{3,3,9, 15,3,9}, 
    			{3,2,9, 3,2,9}, {7,2,9, 7,2,9}, {11,2,9, 11,2,9}, {15,2,9, 15,2,9}, 
    			{3,1,9, 15,1,9}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
        	
    		
        	// Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Frame
            	{2,0,9, 2,5,9}, {16,0,9, 16,5,9}, 
            	{2,0,3, 2,5,3}, {16,0,3, 16,5,3}, 
            	{6,0,3, 6,6,3}, {12,0,3, 12,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{2,2,5}, {2,2,7}, 
            	{16,2,5}, {16,2,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAlongBlock, biomeLogHorAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			{14,2,9}, {12,2,9}, {10,2,9}, {8,2,9}, {6,2,9}, {4,2,9}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,7,5, 2,7,7}, {16,7,4, 16,7,8}, 
            	{2,4,4, 2,4,8}, {16,4,4, 16,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,4,9, 15,4,9}, 
            	{7,7,3, 11,7,3}, 
            	{3,4,3, 5,4,3}, {13,4,3, 15,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
    		
            
            // Windows
        	for (int[] uw : new int[][]{
        		{4, 3}, {14, 3}, // Front wall
        		{2, 6}, {16, 6}, // Left and right walls
        		{5, 9}, {9, 9}, {13, 9}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], 2, uw[1], structureBB);
            }
            
        	// Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward; +4:inverted
        		
        		// Left roof
        		{2,8,5, 6,8,5, 3},
        		{2,7,4, 5,7,4, 3}, 
        		{2,6,3, 5,6,3, 3}, 
//        		{2,5,2, 5,5,2, 3}, 
        		// Right roof
        		{12,8,5, 16,8,5, 3},
        		{13,7,4, 16,7,4, 3}, 
        		{13,6,3, 16,6,3, 3}, 
//        		{13,5,2, 16,5,2, 3}, 
        		// Back roof
//        		{8,9,6, 10,9,6, 2},
        		{1,8,7, 17,8,7, 2}, 
        		{1,7,8, 17,7,8, 2}, 
        		{1,6,9, 17,6,9, 2}, 
//        		{1,5,10, 17,5,10, 2}, 
        		// Front roof
        		{8,9,3, 8,9,5, 0}, {10,9,3, 10,9,5, 1},
        		{7,8,3, 7,8,5, 0}, {11,8,3, 11,8,5, 1},
        		{6,7,3, 6,7,4, 0}, {12,7,3, 12,7,4, 1},
        		
        		// Trim
        		{7,7,2, 7,7,2, 1+4}, {11,7,2, 11,7,2, 0+4}, {8,8,2, 8,8,2, 1+4}, {10,8,2, 10,8,2, 0+4},
        		{1,5,3, 1,5,3, 2+4}, {1,5,9, 1,5,9, 3+4}, {1,6,4, 1,6,4, 2+4}, {1,6,8, 1,6,8, 3+4}, {1,7,5, 1,7,5, 2+4}, {1,7,7, 1,7,7, 3+4},
        		{17,5,3, 17,5,3, 2+4}, {17,5,9, 17,5,9, 3+4}, {17,6,4, 17,6,4, 2+4}, {17,6,8, 17,6,8, 3+4}, {17,7,5, 17,7,5, 2+4}, {17,7,7, 17,7,7, 3+4},
        		
        		// Interior between doors
        		{9,4,4, 9,4,4, 2},
        		// Benches
        		{3,1,7, 3,1,8, 1}, {4,1,8, 5,1,8, 3},
        		{15,1,7, 15,1,8, 0}, {13,1,8, 14,1,8, 3},
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Left trim
    			{1,8,7, 2}, {1,8,6, 0+4}, {1,8,5, 3}, 
    			{1,7,8, 2}, {1,7,7, 3+4}, {1,7,5, 2+4}, {1,7,4, 3}, 
//    			{1,6,8, 3+4}, {1,6,4, 2+4}, 
    			{1,6,9, 2}, {1,6,3, 3}, 
    			{1,5,9, 0+4}, {1,5,3, 0+4}, 
    			
        		// Right trim
    			{17,8,7, 2}, {17,8,6, 1+4}, {17,8,5, 3}, 
    			{17,7,8, 2}, {17,7,7, 3+4}, {17,7,5, 2+4}, {17,7,4, 3}, 
//    			{17,6,8, 3+4}, {17,6,4, 2+4}, 
    			{17,6,9, 2}, {17,6,3, 3}, 
    			{17,5,9, 1+4}, {17,5,3, 1+4}, 
    			
    			// Front trim
    			{8,9,2, 0}, {9,9,2, 3+4}, {10,9,2, 1}, 
//    			{8,8,2, 1+4}, {10,8,2, 0+4}, 
    			{7,8,2, 0}, {11,8,2, 1}, 
    			{6,7,2, 0}, {7,7,2, 1+4}, {11,7,2, 0+4}, {12,7,2, 1}, 
    			{2,5,2, 3+4}, {3,5,2, 3+4}, {4,5,2, 3}, {5,5,2, 3}, {13,5,2, 3}, {14,5,2, 3}, {15,5,2, 3+4}, {16,5,2, 3+4}, 
    			
    			// Top
    			{8,9,6, 0}, {9,9,6, 2}, {10,9,6, 1}, 
    			
        		// Rear trim 
    			{2,5,10, 2+4}, {3,5,10, 2+4}, {4,5,10, 2}, {5,5,10, 2}, {6,5,10, 2}, {7,5,10, 2}, {8,5,10, 2}, {9,5,10, 2}, {10,5,10, 2}, {11,5,10, 2}, {12,5,10, 2}, {13,5,10, 2}, {14,5,10, 2}, {15,5,10, 2+4}, {16,5,10, 2+4}, 
    			
    			// Roof horns
    			{0,9,6, 0+4}, {9,10,1, 3+4}, {18,9,6, 1+4}, 
    			{1,9,6, 1}, {9,10,2, 2}, {17,9,6, 0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Side linings
    			{1,6,8, 1,6,8}, {1,6,4, 1,6,4}, 
    			{1,5,4, 1,5,8}, 
    			
    			{17,6,8, 17,6,8}, {17,6,4, 17,6,4}, 
    			{17,5,4, 17,5,8}, 
    			
    			{8,8,2, 8,8,2}, {10,8,2, 10,8,2}, 
    			
    			// Corners
    			{0,6,10, 0,6,10}, {18,6,10, 18,6,10}, 
    			{0,6,2, 0,6,2}, {18,6,2, 18,6,2}, 
    			
    			{5,7,1, 5,7,1}, {13,7,1, 13,7,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Corners
    			{0,6,9, 0,6,9}, {18,6,9, 18,6,9}, 
    			{1,6,10, 1,6,10}, {17,6,10, 17,6,10}, 
    			{1,6,2, 1,6,2}, {17,6,2, 17,6,2}, 
    			{0,6,3, 0,6,3}, {18,6,3, 18,6,3}, 
    			
    			{5,7,2, 5,7,2}, {13,7,2, 13,7,2}, 
    			{6,7,1, 6,7,1}, {12,7,1, 12,7,1}, 
    			
    			// Roof spines
    			{2,9,6, 7,9,6}, {11,9,6, 16,9,6}, 
    			{9,10,3, 9,10,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	// Torches
            for (int[] uvwo : new int[][]{
            	{2,2,2,2}, {16,2,2,2}, {8,2,0,2}, {10,2,0,2}, // Front
            	{7,2,10,0}, {11,2,10,0}, // Back
            	{7,3,6,0}, {11,3,6,0}, // Floor separation
            	{3,5,6,1}, {15,5,6,3}, // Upper interior walls
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	// Interior
        	// Various stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		// Left
        		{4,1,5, 0}, {5,2,5, 0}, {6,3,5, 0},
        		// Right
        		{14,1,5, 1}, {13,2,5, 1}, {12,3,5, 1},
        		// Front door
        		{9,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,1,8, 8,1,8}, {7,2,8, 7,2,8},
            	{10,1,8, 12,1,8}, {11,2,8, 11,2,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);	
            }
        	
            // Lecterns
        	/*
            blockObject = ModObjects.chooseModLectern(); Block lecternBlock = (Block) blockObject[0]; int lecternMeta = (Integer) blockObject[1];
            for (int u : new int[]{7, 11})
            {
            	this.placeBlockAtCurrentPosition(world, lecternBlock, lecternMeta, u, 1, 5, structureBB);
            }
            */
            
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{7,1,5, 1},
            	{11,1,5, 3},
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
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{9,1,1, 2, 1, 0},
            	{8,4,3, 2, 1, 0},
            	{10,4,3, 2, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            this.fillWithMetadataBlocks(world, structureBB, 8,4,1, 10,4,1, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            for (int u : new int[]{7, 11}) {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, u, 4, 2, structureBB);
            }
            
            
            // Clear path for easier entry
        	for (int[] uvw : new int[][]{
        		{9, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u;
            	int w;
            	int v;
            	
            	if (random.nextBoolean())
            	{
            		// Upstairs
                	u=7+random.nextInt(5);
                	v=4;
                	w=5;
            	}
            	else
            	{
            		// Downstairs
                	u=4+random.nextInt(11);
                	v=1;
                	w=6+random.nextInt(2);
            	}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 1, 1, 0);
    			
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
        protected int getVillagerType (int number) {return 1;}
    }
    
    
    
    // --- Grove Small Library --- //
    
    public static class GroveLibrary2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"         ",
            	"         ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	"   P P   ",
            	"  FPFPF  ",
            };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveLibrary2() {}
        
        public GroveLibrary2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveLibrary2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveLibrary2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor3 : 6; // Pink
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor3 : 6); // Pink
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Upstairs
            	// Front
            	{2,7,2, 6,7,2}, 
            	{2,5,2, 2,6,2}, {4,5,2, 4,6,2}, {6,5,2, 6,6,2}, 
            	// Back
            	{2,7,6, 6,7,6}, 
            	{2,6,6, 2,6,6}, {4,6,6, 4,6,6}, {6,6,6, 6,6,6}, 
            	{2,5,6, 6,5,6}, 
            	// Left
            	{1,7,3, 1,7,5}, 
            	{1,6,3, 1,6,3}, {1,6,5, 1,6,5}, 
            	{1,5,3, 1,5,5}, 
            	// Right
            	{7,7,3, 7,7,5}, 
            	{7,6,3, 7,6,3}, {7,6,5, 7,6,5}, 
            	{7,5,3, 7,5,5}, 
            	
            	// Downstairs
    			// Front
    			{2,3,2, 6,3,2}, 
            	{2,1,2, 2,2,2}, {4,1,2, 4,2,2}, {6,1,2, 6,2,2}, 
            	// Back
            	{2,3,6, 6,3,6}, 
            	{2,2,6, 2,2,6}, {4,2,6, 4,2,6}, {6,2,6, 6,2,6}, 
            	{2,1,6, 6,1,6}, 
            	// Left
            	{1,1,3, 1,1,5}, {1,2,3, 1,2,3}, {1,2,5, 1,2,5}, {1,3,3, 1,3,5}, 
            	// Right
            	{7,1,3, 7,1,5}, {7,2,3, 7,2,3}, {7,2,5, 7,2,5}, {7,3,3, 7,3,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	
            	// Second floor
            	// Floor
            	{2,4,3, 6,4,4},
            	// Balcony
            	{2,4,1, 6,4,1},
            	// Corner of second floor
            	{6,4,5, 6,4,5},
            	// Stairs
            	{4,1,5, 4,1,5},
            	
            	// First floor
            	// Floor
            	{2,0,3, 6,0,5}, 
            	// Under doors
            	{3,0,2, 3,0,2}, 
            	{5,0,2, 5,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,1,2, 1,3,2}, {1,5,2, 1,6,2}, 
            	{1,1,6, 1,3,6}, {1,5,6, 1,6,6},
            	{7,1,2, 7,3,2}, {7,5,2, 7,6,2}, 
            	{7,1,6, 7,3,6}, {7,5,6, 7,6,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Frame
            	{1,4,3, 1,4,5}, 
            	{7,4,3, 7,4,5}, 
            	{4,9,1, 4,9,7}, 
            	{1,4,1, 1,4,1}, {7,4,1, 7,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,0, 6,4,0},
            	{1,4,2, 7,4,2},
            	{3,8,2, 5,8,2},
            	{1,4,6, 7,4,6},
            	{3,8,6, 5,8,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            // Glass Pane
        	for (int[] uvw : new int[][]{
    			// Rear
        		{3,6,6}, {5,6,6}, 
        		{3,2,6}, {5,2,6}, 
        		// Left
        		{1,6,4}, 
        		{1,2,4}, 
        		// Right
        		{7,6,4}, 
        		{7,2,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Roof
        		{1,7,2, 1,7,2, 0}, {1,7,6, 1,7,6, 0}, 
        		{2,8,2, 2,8,6, 0}, 
        		{3,9,2, 3,9,6, 0}, 
        		
        		{5,9,2, 5,9,6, 1}, 
        		{6,8,2, 6,8,6, 1}, 
        		{7,7,2, 7,7,2, 1}, {7,7,6, 7,7,6, 1}, 
        		
        		// Roof trim
        		
        		// Inside stairs
        		{5,1,5, 5,1,5, 1}, 
        		{4,2,5, 4,2,5, 1},
        		{3,3,5, 3,3,5, 1},
        		{2,4,5, 2,4,5, 1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Left trim
    			{0,7,3, 0}, {0,7,4, 0}, {0,7,5, 0}, 
    			{0,6,2, 0+4}, {0,6,3, 2+4}, {0,6,5, 3+4}, {0,6,6, 0+4}, 
    			
        		// Right trim
    			{8,7,3, 1}, {8,7,4, 1}, {8,7,5, 1}, 
    			{8,6,2, 1+4}, {8,6,3, 2+4}, {8,6,5, 3+4}, {8,6,6, 1+4}, 
    			
    			// Front trim
    			{4,10,0, 3+4}, 
    			{4,10,1, 2}, 
    			{3,9,1, 0}, {5,9,1, 1}, 
    			{2,8,1, 0}, {3,8,1, 1+4}, {5,8,1, 0+4}, {6,8,1, 1}, 
    			{1,7,1, 0}, {7,7,1, 1}, 
    			
        		// Rear trim  
    			{4,10,8, 2+4}, 
    			{4,10,7, 3}, 
    			{3,9,7, 0}, {5,9,7, 1}, 
    			{2,8,7, 0}, {3,8,7, 1+4}, {5,8,7, 0+4}, {6,8,7, 1}, 
    			{2,7,7, 1+4}, {6,7,7, 0+4}, 
    			{1,7,7, 0}, {7,7,7, 1}, 
    			{1,6,7, 2+4}, {7,6,7, 2+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
        		// Front trim
    			{2,7,1}, {6,7,1}, 
        		
        		// Back beam
        		{3,7,7}, {4,7,7}, {5,7,7}, 
        		
        		// Corners
        		{0,7,8}, {8,7,8}, 
        		{0,7,0}, {8,7,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Corners
    			{1,7,8, 1,7,8}, {7,7,8, 7,7,8}, 
    			{0,7,7, 0,7,7}, {8,7,7, 8,7,7}, 
    			{0,7,1, 0,7,1}, {8,7,1, 8,7,1}, 
    			{1,7,0, 1,7,0}, {7,7,0, 7,7,0}, 
    			// Roof spines
    			{4,10,2, 4,10,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
        	
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright; 
            	// Front
            	{3,3,1,2}, {5,3,1,2}, {3,7,1,2}, {5,7,1,2},
            	// Back
            	{4,2,7,0}, {4,6,7,0}, 
            	// Left
            	{0,4,4,3}, 
            	// Right
            	{8,4,4,1},
            	
            	// Interior
            	{4,2,3,0}, {4,4,5,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	// Interior
        	
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,1,5, 3,1,5}, 
            	{2,1,5, 2,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);	
            }
        	
            // Lecterns
        	/*
            blockObject = ModObjects.chooseModLectern(); Block lecternBlock = (Block) blockObject[0]; int lecternMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, lecternBlock, lecternMeta, 2, 1, 3, structureBB);
            */
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3, 1},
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
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 2, 2, 1, 1},
            	{5, 1, 2, 2, 1, 0},
            	{3, 5, 2, 2, 1, 1},
            	{5, 5, 2, 2, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{2,1,0, 2,2,0}, {4,1,0, 4,2,0}, {6,1,0, 6,2,0}, 
            	{2,3,0, 6,3,0}, {2,5,0, 6,5,0},
            	{1,5,1, 1,6,1}, {7,5,1, 7,6,1}, 
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            // Front path
            for (int u : new int[]{2,4,6})
            {
            	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, u, GROUND_LEVEL-1, 0, structureBB);
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
        		{4, GROUND_LEVEL, -1}, 
        		{5, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3+random.nextInt(4);
            	int v = random.nextBoolean() ? 5 : 1;
            	int w = 3+random.nextInt(2);
            	            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 1, 1, 0);
    			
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
        protected int getVillagerType (int number) {return 1;}
    }
    
	
	
	// --- Grove Mansion --- //
	// designed by THASSELHOFF and AstroTibs
    // Inspired by Hokkaido castle in Akibara
    
	public static class GroveMansion extends StructureVillageVN.VNComponent
	{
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 18;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public GroveMansion() {}

		public GroveMansion(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static GroveMansion buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new GroveMansion(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
//    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
//    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
//    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
//    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
//        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
                    biomeCobblestoneBlock, //FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
                    biomeCobblestoneMeta, //FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
                    biomeCobblestoneBlock, //FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
                    biomeCobblestoneMeta //FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta
                    );
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Floor
    			{0,0,0, 11,0,11}, 
    			// Back wall
    			{1,5,10, 10,5,10}, 
    			{1,3,10, 6,4,10}, {8,3,10, 10,4,10}, 
    			{0,1,11, 11,2,11}, 
    			// Left wall
    			{1,5,1, 1,5,10}, 
    			{1,3,2, 1,4,10}, 
    			{0,1,1, 0,2,10}, 
    			// Right wall
    			{10,3,1, 10,5,10}, 
    			{11,1,1, 11,2,10}, 
    			// Front wall
    			{1,3,1, 10,5,1}, 
    			{0,1,0, 4,2,0}, {7,1,0, 11,2,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
    		
            // Cobblestone Stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Rear trim
        		{1,6,10, 10,6,10, 2}, 
        		{0,3,11, 11,3,11, 2}, 
        		// Left trim
        		{1,6,2, 1,6,9, 0}, 
        		{0,3,1, 0,3,10, 0}, 
        		// Right trim
        		{10,6,2, 10,6,9, 1}, 
        		{11,3,1, 11,3,10, 1}, 
        		// Front trim
        		{1,6,1, 10,6,1, 3}, 
        		{0,3,0, 3,3,0, 3}, {4,3,0, 4,3,0, 0}, {5,3,0, 6,3,0, 3+4}, {7,3,0, 7,3,0, 1}, {8,3,0, 11,3,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Planks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Upstairs columns above stairwells
            	{3,6,5, 3,9,5}, {8,6,5, 8,9,5}, 
            	
            	// Downstairs left wall, to before stairs
            	{1,1,1, 1,2,3}, 
            	// Downstairs left stairwell up to the bathroom door
            	{3,3,7, 3,3,7}, 
            	{3,2,6, 3,2,6}, 
            	{3,1,5, 3,1,6}, 
            	// Downstairs right wall
            	{10,1,1, 10,2,10}, 
            	// Downstairs right stairwell
            	{8,4,8, 8,4,8}, 
            	{8,3,7, 8,3,8}, 
            	{8,2,6, 8,2,6}, 
            	{8,1,5, 8,1,6}, {8,1,9, 8,2,10}, 
            	// Downstairs back of bathroom wall
            	{2,1,10, 4,2,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
    		// White Concrete, or Stained Terracotta for any other color, part 1
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
        	for (int[] uvw : new int[][]{
        		// Attic library corners
    			{4,12,8}, {7,12,8}, 
    			{4,12,3}, {7,12,3}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		// Attic library corners
    			{4,12,7, 2}, {7,12,7, 2}, 
    			{4,12,4, 0}, {7,12,4, 0}, 
    			
            	// In bedroom
            	{4,8,5, 1}, {7,8,5, 3}, 
            	// Above stairwells
            	{3,6,6, 0}, {8,6,6, 0}, 
            	
            	// Kitchen
            	{6,2,10, 2}, 
            	// Bathroom
            	{2,2,9, 2}, 
            	// On stairwells
            	{4,3,7, 1}, {7,3,7, 3}, 
            	// Downstairs near entrance
            	{2,2,3, 1}, {9,2,3, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Steeple
            	{5,15,7, 6,15,7}, 
            	{4,15,5, 4,15,6}, {7,15,5, 7,15,6}, 
            	{5,15,4, 6,15,4}, 
            	// Upstairs walls
            	{3,9,6, 8,9,6}, 
            	{3,8,6, 4,8,6}, {7,8,6, 8,8,6}, 
            	{4,6,6, 4,7,6}, {7,6,6, 7,7,6}, 
            	// Back wall
            	{2,4,9, 9,5,9}, 
            	{9,1,10, 9,2,10}, 
            	
            	// Left wall
            	{2,4,3, 2,5,8}, 
            	{3,3,8, 3,4,8}, 
            	{3,1,8, 3,2,9}, 
            	{2,1,4, 2,2,6}, 
            	{1,1,4, 1,2,10}, 
            	
            	// Right wall
            	{9,4,3, 9,5,8}, 
            	// Front wall
            	{2,4,2, 9,5,2}, 
            	{2,1,1, 4,2,1}, {7,1,1, 9,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		

    		// White Concrete, or Stained Terracotta for any other color, part 2
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{5,12,9, 6,12,9}, 
    			{4,11,9, 4,11,9}, {7,11,9, 7,11,9}, 
    			{3,9,9, 8,10,9}, 
    			{3,7,9, 3,8,9}, {5,7,9, 6,8,9}, {8,7,9, 8,8,9}, 
    			{3,6,9, 8,6,9}, 
    			// Left
    			{3,12,3, 3,12,8}, 
    			{3,11,3, 3,11,4}, {3,11,7, 3,11,8}, 
    			{3,10,3, 3,10,8}, 
    			{2,9,3, 2,9,8}, 
    			{2,7,3, 2,8,3}, {2,7,5, 2,8,6}, {2,7,8, 2,8,8}, 
    			{2,6,3, 2,6,8}, 
    			// Right
    			{8,12,3, 8,12,8}, 
    			{8,11,3, 8,11,4}, {8,11,7, 8,11,8}, 
    			{8,10,3, 8,10,8}, 
    			{9,9,3, 9,9,8}, 
    			{9,7,3, 9,8,3}, {9,7,5, 9,8,6}, {9,7,8, 9,8,8}, 
    			{9,6,3, 9,6,8}, 
    			// Front
    			{5,12,2, 6,12,2}, 
    			{4,11,2, 4,11,2}, {7,11,2, 7,11,2}, 
    			{3,9,2, 8,10,2}, 
    			{3,7,2, 3,8,2}, {5,7,2, 6,8,2}, {8,7,2, 8,8,2}, 
    			{3,6,2, 8,6,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{5,6,8, 6,9,8, 2}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Glass Panes
        	for (int[] uvwuvw : new int[][]{
        		// Back
        		{5,11,9, 6,11,9}, 
        		{4,7,9, 4,8,9}, {7,7,9, 7,8,9}, 
        		// Left
        		{3,11,5, 3,11,6}, 
        		{2,7,7, 2,8,7}, 
        		{2,7,4, 2,8,4}, 
        		// Right
        		{8,11,5, 8,11,6}, 
        		{9,7,7, 9,8,7}, 
        		{9,7,4, 9,8,4}, 
        		// Front
        		{5,11,2, 6,11,2}, 
        		{4,7,2, 4,8,2}, {7,7,2, 7,8,2}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);
            }
            
        	
        	// Stripped Log (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Steeple
            	{4,14,7, 4,15,7}, {7,14,7, 7,15,7}, 
            	{4,14,4, 4,15,4}, {7,14,4, 7,15,4}, 
            	// Upstairs
            	{2,6,9, 2,9,9}, {9,6,9, 9,9,9}, 
            	{2,6,2, 2,9,2}, {9,6,2, 9,9,2}, 
            	// Downstairs
            	{9,1,2, 9,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,3,3, 2,3,8}, {9,3,3, 9,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,3,9, 9,3,9},
            	{3,3,2, 8,3,2},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Tip of spire
            	{5,16,5, 6,16,6}, 
            	// Attic library
            	{3,9,8, 4,9,8}, {7,9,8, 8,9,8}, 
            	{3,9,7, 8,9,7}, 
            	{4,9,5, 7,9,5}, 
            	{3,9,3, 8,9,4}, 
            	// Bedroom
            	{3,5,3, 3,5,4}, {8,5,3, 8,5,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof trim
            	{2,10,3, 2,10,8}, {9,10,3, 9,10,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		// Attic
        		{5,10,5, 6,10,6, (GeneralConfig.useVillageColors ? this.townColor3 : 6)}, // Yellow
        		
        		// Bedroom
        		{5,6,3, 7,6,4, (GeneralConfig.useVillageColors ? this.townColor2 : 14)}, // Red
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
    		
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Steeple
    			{4,16,7, 2}, {5,16,7, 2}, {6,16,7, 2}, {7,16,7, 2}, 
    			{4,16,6, 0}, {7,16,6, 1}, 
    			{4,16,5, 0}, {7,16,5, 1}, 
    			{4,16,4, 3}, {5,16,4, 3}, {6,16,4, 3}, {7,16,4, 3}, 
    			// Library ceiling
    			{4,13,7, 3+4}, {5,13,7, 3+4}, {6,13,7, 3+4}, {7,13,7, 3+4}, 
    			{4,13,6, 1+4}, {7,13,6, 0+4}, 
    			{4,13,5, 1+4}, {7,13,5, 0+4}, 
    			{4,13,4, 2+4}, {5,13,4, 2+4}, {6,13,4, 2+4}, {7,13,4, 2+4}, 
    			// Upper roof trim
    			{2,10,9, 0}, {3,11,9, 0}, {4,12,9, 0}, {7,12,9, 1}, {8,11,9, 1}, {9,10,9, 1}, 
    			{2,10,2, 0}, {3,11,2, 0}, {4,12,2, 0}, {7,12,2, 1}, {8,11,2, 1}, {9,10,2, 1}, 
    			// Above bedroom door
    			{5,8,6, 3+4}, {6,8,6, 3+4}, 
    			// Above stairs
    			{3,7,6, 2+4}, {8,7,6, 2+4}, 
    			// Bedroom desk
    			{4,6,5, 1+4}, 
    			// Cafe ceiling
    			{4,5,8, 3+4}, {5,5,8, 2+4}, {6,5,8, 3+4}, {7,5,8, 2+4}, 
    			{4,5,7, 3+4}, {5,5,7, 2+4}, {6,5,7, 3+4}, {7,5,7, 2+4}, 
    			{4,5,6, 3+4}, {5,5,6, 2+4}, {6,5,6, 3+4}, {7,5,6, 2+4}, 
    			{4,5,5, 3+4}, {5,5,5, 2+4}, {6,5,5, 3+4}, {7,5,5, 2+4}, 
    			{4,5,4, 3+4}, {5,5,4, 2+4}, {6,5,4, 3+4}, {7,5,4, 2+4}, 
    			{4,5,3, 3+4}, {5,5,3, 2+4}, {6,5,3, 3+4}, {7,5,3, 2+4}, 
    			// Pantry
    			{8,2,7, 1}, {8,2,8, 1}, 
    			{8,1,7, 1}, {8,1,8, 1}, 
    			// Counter
    			{6,1,8, 0+4}, 
    			{6,1,7, 3+4}, {7,1,7, 3+4}, 
    			// Bench
    			{6,1,5, 2}, {7,1,5, 2}, 
    			// Lowest stairs
    			{3,5,8, 3}, {8,5,8, 3}, 
    			{3,4,7, 3}, {8,4,7, 3}, 
    			{3,3,6, 3}, {8,3,6, 3}, 
    			{3,2,5, 3}, {8,2,5, 3}, 
    			{3,1,4, 3}, {8,1,4, 3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Spire Cap
        		{5,17,6, 5,17,6, 0}, {6,17,6, 6,17,6, 2}, 
        		{5,17,5, 5,17,5, 3}, {6,17,5, 6,17,5, 1}, 

    			// Third floor
    			// Rear trim
        		{4,15,8, 4,15,8, 2+4}, {5,15,8, 6,15,8, 2}, {7,15,8, 7,15,8, 2+4}, 
        		// Left trim
        		{3,15,7, 3,15,7, 0+4}, 
        		{3,15,5, 3,15,6, 0}, 
        		{3,15,4, 3,15,4, 0+4}, 
        		// Right trim 
        		{8,15,7, 8,15,7, 1+4}, 
        		{8,15,5, 8,15,6, 1}, 
        		{8,15,4, 8,15,4, 1+4}, 
    			// Front trim
        		{4,15,3, 4,15,3, 3+4}, {5,15,3, 6,15,3, 3}, {7,15,3, 7,15,3, 3+4}, 
        		
    			// Second floor
    			// Rear trim
        		{5,13,8, 5,13,10, 0}, {6,13,8, 6,13,10, 1}, 
        		{3,13,8, 5,13,8, 2}, {6,13,8, 8,13,8, 2}, 
        		// Left trim
        		{3,13,4, 3,13,7, 0}, 
        		// Right trim 
        		{8,13,4, 8,13,7, 1}, 
    			// Front trim
        		{3,13,3, 5,13,3, 3}, {6,13,3, 8,13,3, 3}, 
        		{5,13,1, 5,13,3, 0}, {6,13,1, 6,13,3, 1}, 
        		
    			// First floor
        		// Rear triangle
        		{4,12,10, 4,12,10, 0}, {7,12,10, 7,12,10, 1}, 
        		{4,11,10, 4,11,10, 1+4}, {7,11,10, 7,11,10, 0+4}, 
        		{3,11,10, 3,11,10, 0}, {8,11,10, 8,11,10, 1}, 
        		{2,10,10, 2,10,10, 0}, {9,10,10, 9,10,10, 1}, 
    			// Rear trim
        		{1,9,10, 10,9,10, 2}, 
        		// Left trim
        		{1,9,2, 1,9,9, 0}, 
        		// Right trim 
        		{10,9,2, 10,9,9, 1}, 
        		// Front triangle
        		{4,12,1, 4,12,1, 0}, {7,12,1, 7,12,1, 1}, 
        		{4,11,1, 4,11,1, 1+4}, {7,11,1, 7,11,1, 0+4}, 
        		{3,11,1, 3,11,1, 0}, {8,11,1, 8,11,1, 1}, 
        		{2,10,1, 2,10,1, 0}, {9,10,1, 9,10,1, 1}, 
    			// Front trim
        		{1,9,1, 10,9,1, 3}, 
        		
        		// Entry 
        		{5,4,0, 5,4,0, 0}, {6,4,0, 6,4,0, 1}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{5,12,10}, {6,12,10}, 
    			{5,12,1}, {6,12,1}, 
    			
    			{1,10,11}, {10,10,11}, 
    			{3,10,10}, {8,10,10}, 
    			{3,10,1}, {8,10,1}, 
    			{1,10,0}, {10,10,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
    			{3,16,8}, {8,16,8}, 
    			{3,16,3}, {8,16,3}, 
    			
    			{2,10,11}, {9,10,11}, 
    			{1,10,10}, {10,10,10}, 
    			{1,10,1}, {10,10,1}, 
    			{2,10,0}, {9,10,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Spire
        		{5,14,7, 6,14,7}, 
        		{4,14,5, 4,14,6}, {7,14,5, 7,14,6}, 
        		{5,14,4, 6,14,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, orientation
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	{7,4,10, 2, 1, 1}, 
            	{1,4,2, 1, 1, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{7,2,10, 7,3,10}, 
        		{1,3,2, 2,3,2}, 
        		{2,2,2, 2,2,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Bookshelves (not adjacent to DQ beds)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Library
        		{5,12,8, 6,12,8}, 
        		{4,10,3, 4,11,3}, {5,12,3, 6,12,3}, {7,10,3, 7,11,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,1,2, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
        	
        	// Crafting Table
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCraftingTableBlock = (Block)blockObject[0]; int biomeCraftingTableMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{2,1,3}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, biomeCraftingTableBlock, biomeCraftingTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Cauldron
        	for (int[] uvwm : new int[][]{
        		{2,1,9, 3}, 
        		{5,1,10, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
        	
        	
        	// Smooth Stone Block
        	blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block smoothStoneBlock = (Block)blockObject[0]; int smoothStoneMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Counter
            	{6,1,10}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, smoothStoneBlock, smoothStoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Smoker
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{7,1,10, 2}
            	})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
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
//            		7,  // Red Mushroom
//            		8,  // Brown Mushroom
//            		9,  // Cactus
//            		10, // Dead Bush
//            		11, // Fern
//            		12, // Acacia Sapling
//            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// To be used as the base of the fake decorative trees
        		{4,1,9, 10}, 
        		{4,7,5, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
            for(int[] uvw : new int[][]{
            	{4,2,9}, 
            	})
            {
    			this.placeBlockAtCurrentPosition(world, biomeLeavesBlock, biomeLeavesMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{7,6,5, 3}, 
            	{9,1,9, 2}, 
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
    		
        	
            // Lectern
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,10,3, 1}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	
            	{4,6,4, 1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
            	{4,6,3, 1, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
            	
            	{8,6,3, 2, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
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
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Upstairs
            	{5,6,6, 0, 1, 0}, {6,6,6, 0, 1, 1}, 
            	
            	// Downstairs
            	// Bathroom
            	{3,1,7, 1, 1, 0}, 
            	// Pantry
            	{9,1,6, 2, 1, 0}, 
            	// Entrance
            	{5,1,1, 2, 1, 1}, {6,1,1, 2, 1, 0}, 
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
            	
            	// Entity positions
            	int[][] villager_pos = new int[][] {
            		// Attic
            		{4,10,8},                     {7,10,8}, 
            		{4,10,7}, {5,10,7}, {6,10,7}, {7,10,7}, 
            		{4,10,6}, {5,10,6}, {6,10,6}, {7,10,6}, 
            		{4,10,5}, {5,10,5}, {6,10,5}, {7,10,5}, 
            		{4,10,4}, {5,10,4}, {6,10,4}, {7,10,4}, 
            		                    {6,10,3}, 
            		// Second floor
            		{4,6,8}, {5,6,8}, {6,6,8}, {7,6,8}, 
            		{4,6,7}, {5,6,7}, {6,6,7}, {7,6,7}, 
            		         {5,6,6}, {6,6,6}, 
            		         {5,6,5}, {6,6,5}, 
            		         {5,6,4}, {6,6,4}, {7,6,4}, 
            		         {5,6,3}, {6,6,3}, {7,6,3},
            		// Stairs
            		{3,6,8}, {8,6,8}, 
            		{3,5,7}, {8,5,7}, 
            		{3,4,6}, {8,4,6}, 
            		{3,3,5}, {8,3,5}, 
            		{3,2,4}, {8,2,4}, 
            		// First floor
            		                           {5,1,9}, {6,1,9}, {7,1,9}, 
            		{2,1,8},          {4,1,8}, {5,1,8},          {7,1,8},          {9,1,8}, 
            		{2,1,7}, {3,1,7}, {4,1,7}, {5,1,7},                            {9,1,7}, 
            		                  {4,1,6}, {5,1,6}, {6,1,6}, {7,1,6},          {9,1,6}, 
            		                  {4,1,5}, {5,1,5},                            {9,1,5}, 
            		                  {4,1,4}, {5,1,4}, {6,1,4}, {7,1,4},          {9,1,4}, 
            		         {3,1,3}, {4,1,3}, {5,1,3}, {6,1,3}, {7,1,3}, {8,1,3}, {9,1,3}, 
            		         {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, {7,1,2}, {8,1,2}, 
            	};
            	
            	// Figure out if the villger (or equivalent) spawns inside anything
            	if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality && GeneralConfig.debugMessages)
            	{
            		this.reportPotentialEntityLivingObstructions(villager_pos, world);
            	}
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
                	// Convert to ArrayList so you can shuffle it
                	ArrayList<int[]> entityPosList = new ArrayList<int[]>();
                	for (int[] array : villager_pos) {entityPosList.add(array);}
                	Collections.shuffle(entityPosList);
                	
                	int numVillagers = 2+random.nextInt(3);
                	
                	for (int i=0; i<numVillagers; i++)
                	{
                		int[] chosenPos = entityPosList.get(i);
                    	
                    	int u = chosenPos[0];
                    	int v = chosenPos[1];
                    	int w = chosenPos[2];
                    	int countdownToAdult = 1+random.nextInt(numVillagers); // One of the villagers here is an adult
                    	
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, -1, 0, (--countdownToAdult)==0?0:Math.min(random.nextInt(24001)-12000,0));
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
	                    world.spawnEntityInWorld(entityvillager);
                	}
            	}
                
                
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
                	{6,8,6, 0}, 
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
        protected int getVillagerType (int number) {return 1;}
	}
    
    
    
    // --- Grove Mason House --- //
    
    public static class GroveMasonsHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"         ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	" FFFFFFF ",
            	"  FFFFFF ",
            	"   FFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveMasonsHouse1() {}
        
        public GroveMasonsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveMasonsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveMasonsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Stone
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{1,0,2, 7,0,6},
            	{3,0,1, 7,0,1},
            	{4,0,0, 7,0,0},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{3,0,4, 5,0,4},
            	// Roof
            	{4,6,2, 4,6,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		
    		
    		// Stone Brick
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
            	// Front
    			{3,5,2, 5,5,2}, 
    			{2,3,2, 6,3,2}, 
            	{2,1,2, 2,1,2}, {4,1,2, 6,1,2}, 
            	// Back
            	{3,5,6, 5,5,6}, 
            	{2,3,6, 6,3,6}, 
            	{2,1,6, 6,1,6}, 
            	// Left
            	{1,3,3, 1,3,5}, 
            	{1,1,3, 1,1,5}, 
            	// Right
            	{7,3,3, 7,3,5}, 
            	{7,1,3, 7,1,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStoneBrickBlock, biomeStoneBrickMeta, biomeStoneBrickBlock, biomeStoneBrickMeta, false);
    			this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
    		}
    		
    		
    		// Concrete
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor2 : 14); // Red
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor2 : 14; // Red
        	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front
    			{3,5,2, 5,5,2}, 
            	{2,2,2, 2,2,2}, {4,2,2, 4,2,2}, {6,2,2, 6,2,2}, 
            	// Back
            	{3,5,6, 5,5,6}, 
            	{2,2,6, 2,2,6}, {4,2,6, 4,2,6}, {6,2,6, 6,2,6}, 
            	// Left
            	{1,2,3, 1,2,3}, {1,2,5, 1,2,5}, 
            	// Right
            	{7,2,3, 7,2,3}, {7,2,5, 7,2,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
        	
        	// Stripped Log (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,1,2, 1,3,2}, 
            	{1,1,6, 1,3,6}, 
            	{7,1,2, 7,3,2}, 
            	{7,1,6, 7,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,2, 6,4,2},
            	{2,4,6, 6,4,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
    			{5,2,2},
    			{5,2,6},
    			{3,2,6},
    			{1,2,4},
    			{7,2,4},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0:leftward, 1:rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Roof
        		{1,4,2, 1,4,6, 0}, {7,4,2, 7,4,6, 1}, 
        		{2,5,2, 2,5,6, 0}, {6,5,2, 6,5,6, 1}, 
        		{3,6,2, 3,6,6, 0}, {5,6,2, 5,6,6, 1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Ceiling trim
    			// Front wall
    			{4,7,0, 3+4}, 
    			{4,7,1, 2}, 
    			{3,6,1, 0}, {4,6,1, 3+4}, {5,6,1, 1}, 
//    			{3,5,1, 1+4}, {5,5,1, 0+4}, 
    			{2,5,1, 0}, {6,5,1, 1}, 
    			{1,4,1, 0}, {2,4,1, 1+4}, {6,4,1, 0+4}, {7,4,1, 1}, 
    			{1,3,1, 3+4}, {7,3,1, 3+4}, 
    			
    			// Left skirts
    			{0,3,2, 0+4}, 
    			{0,3,3, 0}, {0,3,4, 0}, {0,3,5, 0}, 
    			{0,3,6, 0+4}, 
    			
    			// Right skirts
    			{8,3,2, 1+4}, 
    			{8,3,3, 1}, {8,3,4, 1}, {8,3,5, 1}, 
    			{8,3,6, 1+4}, 
    			
        		// Back wall
    			{4,7,8, 2+4}, 
    			{4,7,7, 3}, 
    			{3,6,7, 0}, {4,6,7, 2+4}, {5,6,7, 1}, 
//    			{3,5,7, 1+4}, {5,5,7, 0+4}, 
    			{2,5,7, 0}, {6,5,7, 1}, 
    			{1,4,7, 0}, {2,4,7, 1+4}, {6,4,7, 0+4}, {7,4,7, 1}, 
    			{1,3,7, 2+4}, {7,3,7, 2+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
        		// Face beams
    			{3,5,7}, {5,5,7}, 
        		{3,4,7}, {4,4,7}, {5,4,7}, 
        		
        		{3,5,1}, {5,5,1}, 
        		{3,4,1}, {4,4,1}, {5,4,1}, 
        		
        		// Corner
    			{0,4,8}, {8,4,8}, 
        		{0,4,0}, {8,4,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
        		// Top beam
        		{4,7,2, 4,7,6}, 
        		// Corners
    			{1,4,8, 1,4,8}, {7,4,8, 7,4,8}, 
    			{0,4,7, 0,4,7}, {8,4,7, 8,4,7}, 
        		{0,4,1, 0,4,1}, {8,4,1, 8,4,1}, 
        		{1,4,0, 1,4,0}, {7,4,0, 7,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}

            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,1,0, 7,1,0}, {7,1,1, 7,1,1}, 
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright; 
            	// Porch
            	{4,2,0,-1}, {7,2,0,-1},
            	{4,4,3,0}, {4,4,5,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	// Interior
        	
            // Clay
            for(int[] uvw : new int[][]{
            	{2,1,5}, 
            	{3,1,5}, 
            	{2,2,5}, 
            	{2,1,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.clay, 0, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            // Terracotta
            for(int[] uvw : new int[][]{
            	{4,1,5}, 
            	{2,3,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.hardened_clay, 0, uvw[0], uvw[1], uvw[2], structureBB);	
            }
        	
            // Stone Cutter
            // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	blockObject = ModObjects.chooseModStonecutter(3, this.coordBaseMode, this.materialType.woodMeta); Block stonecutterBlock = (Block) blockObject[0]; int stonecutterMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, stonecutterBlock, stonecutterMeta, 6, 1, 4, structureBB);
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 2, 2, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            // Front stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		{3,0,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
            
            
        	// Flower planter out front
        	this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, 2, 0, 1, structureBB); // Sod
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 6 : 4, 1, 0, 1, structureBB); // Left
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[this.coordBaseMode], 2, 0, 0, structureBB); // Front
        	
        	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
        	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
    		// 0-8 is "red" flower
    		// 9 is a basic yellow flower
    		// 10 is cornflower, 11 is lily of the valley
        	Block flowerblock; int flowermeta;
        	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
        	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
        	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
    		
    		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, 2, 1, 1, structureBB);
        	
    		
        	
            // Clear path for easier entry
        	for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3+random.nextInt(3);
            	int v = 1;
            	int w = 3+random.nextInt(2);
            	            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 3, 4, 0);
    			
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
        protected int getVillagerType (int number) {return 3;}
    }
    
    
    
    // --- Grove Medium House 1 --- //
    
    public static class GroveMediumHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"           ",
        		"   FFFFFFF ",
        		"   FFFFFFF ",
        		"   FFFFFFF ",
        		"   FFFFFFF ",
        		"   FFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		"   F       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveMediumHouse1() {}
        
        public GroveMediumHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveMediumHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveMediumHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
        	// For stripped logs specifically
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorizAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorizAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
        	Block biomeStrippedLogVerticBlock = biomeLogVertBlock; int biomeStrippedLogVerticMeta = biomeLogVertMeta;
        	Block biomeStrippedLogHorizAlongBlock = biomeLogHorizAlongBlock; int biomeStrippedLogHorizAlongMeta = biomeLogHorAlongMeta;
        	Block biomeStrippedLogHorizAcrossBlock = biomeLogHorizAcrossBlock; int biomeStrippedLogHorizAcrossMeta = biomeLogHorAcrossMeta;
        	
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
        	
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
            for (int uvw[] : new int[][]{
            	{0, GROUND_LEVEL, 10},
            	})
            {
                // Add foundations
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
        		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-2, uvw[2], structureBB);
        		
                // The actual decor
        		for (int j=0; j<uvw.length; j++)
                {
        			int decorHeightY = uvw[1];
        			
        			// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(decorHeightY),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
                			);
                	
                	// Get ground level
                	if (this.decorHeightY.size()<(j+1))
                	{
                		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
                		// Add new ground level
                		//decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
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
                			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
                			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
                	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
                }
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 8,1,1}, 
            	// Left wall
            	{1,1,2, 1,1,5}, 
            	{2,1,6, 3,1,6}, 
            	{3,1,7, 3,1,10}, 
            	// Back wall
            	{4,1,11, 8,1,11},
            	// Right wall
            	{9,1,2, 9,1,10},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor2 : 14; // Red
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor2 : 14); // Red
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front wall
    			{2,2,1, 2,2,1}, {4,2,1, 8,2,1}, 
            	// Left wall
            	{1,2,2, 1,2,5}, {1,4,2, 1,5,5}, {1,6,3, 1,6,4},
            	{2,2,6, 3,2,6}, 
            	{3,2,7, 3,2,10}, 
            	{3,4,7, 3,4,10}, 
            	{2,3,6, 3,4,6},
            	// Back wall
            	{5,6,11, 7,6,11}, 
            	{4,5,11, 4,5,11}, {8,5,11, 8,5,11}, 
            	{4,2,11, 8,4,11}, 
            	// Right wall
            	{9,2,2, 9,2,10},
            	{9,4,2, 9,5,10},
            	{9,6,3, 9,6,4},
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,1,2, 8,1,5},
            	{4,1,6, 8,1,10},
            	// Roof
            	{2,4,1, 8,4,1},
            	{2,5,2, 8,5,2},
            	{2,6,3, 8,6,3},
            	{2,6,4, 8,6,4},
            	{2,5,5, 4,5,5},
            	
            	{4,5,5, 4,5,10},
            	{5,6,5, 5,6,10}, 
            	{6,7,4, 6,7,11},
            	{7,6,5, 7,6,10},
            	{8,5,3, 8,5,10}, 
            	
            	// Roof touchup
            	// Back
//            	{3,4,12, 3,4,12},
//            	{9,4,12, 9,4,12},
            	// Top
            	{4,6,5, 4,6,5},
            	{3,5,6, 3,5,6},
//            	{2,4,7, 2,4,7},
            	{8,6,5, 8,6,5},
            	// Left
//            	{0,4,6, 0,4,6},
//            	{10,4,6, 10,4,6},
            	// Right
//            	{9,5,5, 9,5,5},
            	}) // 6 7 4 | 6 7 10
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Stripped logs
            // Vertical
            for(int[] uvwuvw : new int[][]{
            	{1,1,1, 1,4,1},
            	{9,1,1, 9,4,1},
            	{1,1,6, 1,4,6},
            	{3,1,11, 3,4,11},
            	{9,1,11, 9,4,11},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            // Stripped log across
        	for (int[] uvw : new int[][]{
    			{2,3,1},
    			{4,3,1},
    			{8,3,1},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            // Stripped log along
        	for (int[] uvw : new int[][]{
    			{9,3,6},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Logs
            // Window frames
        	for (int[] uvw : new int[][]{
    			{1,3,2}, {1,3,5},
    			{9,3,2}, {9,3,5},
    			{9,3,7}, {9,3,10},
    			{3,3,7}, {3,3,10},
    			{5,3,1}, {7,3,1},
    			{5,5,11}, {7,5,11},
    			})
	        {
	    		this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvw[0], uvw[1], uvw[2], structureBB);
	        }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
    			{1,3,3}, {1,3,4},
    			{9,3,3}, {9,3,4},
    			{9,3,8}, {9,3,9},
    			{3,3,8}, {3,3,9},
    			{6,3,1},
    			{6,5,11},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0:leftward, 1:rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Roof
        		// Front
//        		{0,4,0, 10,4,0, 3},
        		{1,5,1, 9,5,1, 3},
        		{1,6,2, 9,6,2, 3},
//        		{0,7,3, 10,7,3, 3},
        		// Back
//        		{1,4,7, 1,4,7, 2},
        		{1,5,6, 2,5,6, 2},
        		{1,6,5, 3,6,5, 2},
//        		{0,7,4, 4,7,4, 2},
//        		{10,4,7, 10,4,7, 2},
        		{9,5,6, 9,5,6, 2},
        		{9,6,5, 9,6,5, 2},
//        		{8,7,4, 9,7,4, 2},
        		// Left
//        		{2,4,8, 2,4,11, 0},
        		{3,5,7, 3,5,11, 0},
        		{4,6,6, 4,6,11, 0},
//        		{5,7,5, 5,7,11, 0},
//        		{10,4,8, 10,4,12, 1},
        		{9,5,7, 9,5,11, 1},
        		{8,6,6, 8,6,11, 1},
//        		{7,7,5, 7,7,11, 1},
            	// Benches
            	{5,2,2, 5,2,2, 1},
            	{7,2,2, 7,2,2, 0},
            	// Front steps
            	{3,1,0, 3,1,0, 3},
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
        		// Right trim
    			{10,6,2, 10,6,2, 3}, {10,6,3, 10,6,3, 2+4}, {10,6,4, 10,6,4, 3+4}, {10,6,5, 10,6,5, 2}, 
    			{10,5,1, 10,5,1, 3}, {10,5,2, 10,5,2, 2+4}, {10,5,5, 10,5,5, 3+4}, {10,5,6, 10,5,6, 2}, 
    			{10,4,1, 10,4,1, 1+4}, {10,4,6, 10,4,6, 1+4}, 
    			
    			{10,4,7, 10,4,7, 2}, 
    			{10,4,8, 10,4,9, 1}, 
    			{10,4,10, 10,4,11, 1+4}, 
    			
        		// Left trim
        		{0,7,3, 0,7,3, 3}, {0,7,4, 0,7,4, 2}, 
        		{0,6,2, 0,6,2, 3}, {0,6,3, 0,6,3, 2+4}, {0,6,4, 0,6,4, 3+4}, {0,6,5, 0,6,5, 2}, 
        		{0,5,1, 0,5,1, 3}, {0,5,2, 0,5,2, 2+4}, {0,5,5, 0,5,5, 3+4}, {0,5,6, 0,5,6, 2}, 
        		{0,4,6, 0,4,6, 0+4}, {0,4,1, 0,4,1, 0+4}, 
        		
        		{2,4,8, 2,4,9, 0}, {2,4,10, 2,4,11, 0+4}, 
        		{1,4,7, 1,4,7, 2+4}, 
        		
    			// Front trim
        		{1,4,0, 2,4,0, 3+4}, 
        		{3,4,0, 7,4,0, 3}, 
        		{8,4,0, 9,4,0, 3+4}, 
        		
        		// Rear trim
        		{5,7,12, 5,7,12, 0}, {6,7,12, 6,7,12, 2+4}, {7,7,12, 7,7,12, 1}, 
        		{4,6,12, 4,6,12, 0}, {5,6,12, 5,6,12, 1+4}, {7,6,12, 7,6,12, 0+4}, {8,6,12, 8,6,12, 1}, 
        		{3,5,12, 3,5,12, 0}, {4,5,12, 4,5,12, 1+4}, {8,5,12, 8,5,12, 0+4}, {9,5,12, 9,5,12, 1}, 
        		{3,4,12, 3,4,12, 2+4}, {9,4,12, 9,4,12, 2+4}, 
        		
        		// Roof spine
        		{5,7,5, 5,7,12, 0}, {7,7,5, 7,7,12, 1}, 
        		{0,7,4, 4,7,4, 2}, {8,7,4, 10,7,4, 2}, 
        		{0,7,3, 10,7,3, 3}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{5,7,4}, 
        		{7,7,4}, 
        		{2,4,7}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
        		// Corners
    			{2,5,12, 2,5,12}, {10,5,12, 10,5,12}, 
    			{0,5,7, 0,5,7}, 
    			{0,5,0, 0,5,0}, {10,5,0, 10,5,0}, 
        		// Top beam
    			{6,8,4, 6,8,12},
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
            
            // Table
        	for (int[] uvwuvwo : new int[][]{
    			{6,2,2, -2},
    			{8,2,6, 0},
    			{8,2,10, 0},
    			{4,2,10, 1},
        		})
            {
        		Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
            
            
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright; 
            	// Front
            	{2,3,0,2}, {4,3,0,2},
            	// Back
            	{6,3,12,0},
            	// Interior
            	{3,4,2,0}, {8,4,6,3}, {6,3,10,2},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	// Interior
            
            // Beds
            for (int[] uvwm : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,2,9,2},
            	{7,2,9,2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwm[3];
            		int u = uvwm[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwm[1];
            		int w = uvwm[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
            	}
            }
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 2, 1, 2, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            // Grass block is supposed to be under front stairs, but that's underneath stairs so I'm moving it to the side
            for (int[] uvw : new int[][]{
    			{4,0,0},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
            
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{7,2,4, -1, 0},
	        			{6,2,6, -1, 0},
	        			};
	        		int countdownToAdult = 1+random.nextInt(villagerPositions.length); // One of the villagers here is an adult
	            	
	        		for (int[] ia :villagerPositions)
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], (--countdownToAdult)==0?0:Math.min(random.nextInt(24001)-12000,0));
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Grove Medium House 2 --- //
    
    public static class GroveMediumHouse2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"             ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		"      F      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveMediumHouse2() {}
        
        public GroveMediumHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveMediumHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveMediumHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,0,1, 4,0,1}, 
            	{8,0,1, 10,0,1}, 
            	// Back wall
            	{2,0,5, 4,0,5}, 
            	{8,0,5, 10,0,5}, 
            	{6,0,5, 6,0,5}, 
            	// Left
            	{1,0,2, 1,0,4}, 
            	// Right
            	{11,0,2, 11,0,4}, 
            	// Floor
            	{6,0,1, 6,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 4,1,1}, {2,2,1, 2,2,1}, {4,2,1, 4,2,1}, {2,3,1, 4,3,1}, 
            	{8,1,1, 10,1,1}, {8,2,1, 8,2,1}, {10,2,1, 10,2,1}, {8,3,1, 10,3,1}, 
            	{6,3,1, 6,3,1},
            	// Back wall
            	{2,1,5, 4,1,5}, {2,2,5, 2,2,5}, {4,2,5, 4,2,5}, {2,3,5, 4,3,5}, 
            	{8,1,5, 10,1,5}, {8,2,5, 8,2,5}, {10,2,5, 10,2,5}, {8,3,5, 10,3,5}, 
            	{6,1,5, 6,3,5}, 
            	// Left
            	{1,1,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
            	// Right
            	{11,1,2, 11,1,4}, {11,2,2, 11,2,2}, {11,2,4, 11,2,4}, {11,3,2, 11,3,4}, 
            	// Floor
            	{6,0,2, 6,0,4}, {3,0,3, 4,0,3}, {8,0,3, 9,0,3},
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 2,0,4}, {3,0,2, 4,0,2}, {3,0,4, 4,0,4}, {5,0,2, 5,0,4},
            	{7,0,2, 7,0,4}, {8,0,2, 9,0,2}, {8,0,4, 9,0,4}, {10,0,2, 10,0,4},
            	// Double roof
            	{3,5,1, 3,5,5}, {9,5,1, 9,5,5},
            	// Center
            	{6,4,1, 6,4,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
        	// Stripped Log (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,0,1, 1,3,1}, {5,0,1, 5,3,1}, {7,0,1, 7,3,1}, {11,0,1, 11,3,1},
            	{1,0,5, 1,3,5}, {5,0,5, 5,3,5}, {7,0,5, 7,3,5}, {11,0,5, 11,3,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,1, 4,4,1}, {8,4,1, 10,4,1},
            	{2,4,5, 4,4,5}, {8,4,5, 10,4,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0:leftward, 1:rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Roof
        		{1,4,1, 1,4,5, 0}, 
        		{2,5,1, 2,5,5, 0}, 
        		{4,5,1, 4,5,5, 1}, 
        		{5,4,1, 5,4,5, 1}, 

        		{7,4,1, 7,4,5, 0}, 
        		{8,5,1, 8,5,5, 0}, 
        		{10,5,1, 10,5,5, 1}, 
        		{11,4,1, 11,4,5, 1}, 
        		
        		// A single bench
        		{2,1,4, 2,1,4, 1},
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
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back trim
    			{1,4,6, 0}, {2,5,6, 0}, {4,5,6, 1}, {5,4,6, 1}, 
    			{1,3,6, 2+4}, {2,4,6, 1+4}, {3,5,6, 2+4}, 
    			{7,4,6, 0}, {8,5,6, 0}, {10,5,6, 1}, {11,4,6, 1}, 
    			{9,5,6, 3+4}, {10,4,6, 0+4}, {11,3,6, 2+4}, 
    			// Left trim
    			{0,3,5, 0+4}, {0,3,4, 0}, {0,3,3, 0}, {0,3,2, 0}, {0,3,1, 0+4}, 
    			// Right trim
    			{12,3,5, 1+4}, {12,3,4, 1}, {12,3,3, 1}, {12,3,2, 1}, {12,3,1, 1+4}, 
    			// Front trim
    			{1,4,0, 0}, {2,5,0, 0}, {4,5,0, 1}, {5,4,0, 1}, 
    			{1,3,0, 3+4}, {2,4,0, 1+4}, {3,5,0, 3+4}, 
    			{7,4,0, 0}, {8,5,0, 0}, {10,5,0, 1}, {11,4,0, 1}, 
    			{9,5,0, 3+4}, {10,4,0, 0+4}, {11,3,0, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{3,6,6}, {6,4,6}, {9,6,6}, 
        		{3,6,0}, {6,4,0}, {9,6,0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
        		// Roof trim
    			{4,4,6}, {6,3,6}, {8,4,6}, 
    			{4,4,0}, {6,3,0}, {8,4,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
        		// Corners
    			{0,4,6, 0,4,6}, {12,4,6, 12,4,6}, 
    			{0,4,0, 0,4,0}, {12,4,0, 12,4,0}, 
    			// Roof spines
    			{3,6,1, 3,6,5}, {9,6,1, 9,6,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
            
            // Windows
        	for (int[] uvw : new int[][]{
    			{3,2,1}, {9,2,1},
    			{3,2,5}, {9,2,5},
    			{1,2,3}, {11,2,3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Table
        	for (int[] uvwuvwo : new int[][]{
        		{3,1,4, -2},
        		})
            {
        		Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
            
            
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright; 
            	// Front
            	{5,2,0,2}, {7,2,0,2},
            	// Back
            	{6,2,6,0},
            	// Interior
            	{5,2,4,2}, {7,2,4,2},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	// Interior
            
            // Beds
            for (int[] uvwm : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,2,1},
            	{9,1,4,3},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwm[3];
            		int u = uvwm[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwm[1];
            		int w = uvwm[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor3 : 6);  // Pink
            	}
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{6, 1, 1, 2, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Front stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		// Left
        		{6,0,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
            
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 10;
        	int chestV = 1;
        	int chestW = 2;
        	int chestO = 3; // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
        	
        	
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{6, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above 
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            }
        	
        	
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{4,1,3, -1, 0},
	        			{8,1,3, -1, 0},
	        			};
	        		int countdownToAdult = 1+random.nextInt(villagerPositions.length); // One of the villagers here is an adult
	            	
	        		for (int[] ia :villagerPositions)
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], (--countdownToAdult)==0?0:Math.min(random.nextInt(24001)-12000,0));
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Shepherd's House --- //
    
    public static class GroveShepherdsHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"   FFFFFFF   ",
        		"   FFFFFFF   ",
        		"   FFFFFFF   ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		"      P      ",
        		"     FPF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveShepherdsHouse1() {}

        public GroveShepherdsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveShepherdsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveShepherdsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
            // Decor
            for (int uvw[] : new int[][]{
            	{0, GROUND_LEVEL, 0},
            	{1, GROUND_LEVEL, 8},
            	})
            {
                // Add foundations
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
        		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-2, uvw[2], structureBB);
        		
                // The actual decor
        		for (int j=0; j<uvw.length; j++)
                {
        			int decorHeightY = uvw[1];
        			
        			// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(decorHeightY),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
                			);
                	
                	// Get ground level
                	if (this.decorHeightY.size()<(j+1))
                	{
                		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
                		// Add new ground level
                		//decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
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
                			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 1,
                			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
                	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
                }
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,1,5, 1,3,5}, {11,1,5, 11,3,5}, 
            	{1,1,2, 1,3,2}, {11,1,2, 11,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{2,2,5}, {4,2,5}, {5,2,5}, {7,2,5}, {8,2,5}, {10,2,5}, 
            	{2,2,2}, {4,2,2}, {8,2,2}, {10,2,2}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front wall
    			{5,4,2, 7,4,2}, 
    			{2,3,2, 10,3,2}, 
    			{5,2,2, 5,2,2}, {7,2,2, 7,2,2}, 
            	{2,1,2, 5,3,2}, {7,1,2, 10,3,2}, 
            	// Back wall
    			{5,4,5, 7,4,5}, 
    			{2,3,5, 10,3,5}, 
            	{2,1,5, 5,1,5}, {7,1,5, 10,1,5}, 
            	// Left wall
            	{1,1,3, 1,3,4},
            	// Right wall
            	{11,1,3, 11,3,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Wood planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,4,3, 4,4,4}, {8,4,3, 11,4,4}, 
            	{6,5,3, 6,5,5}, 
            	// Floor
            	{2,0,3, 2,0,4}, {6,0,2, 6,0,5}, {10,0,3, 10,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{3, 2, 2}, {9, 2, 2}, // Front wall
        		{3, 2, 5}, {9, 2, 5}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{5,5,3, 5,5,5, 0}, {7,5,3, 7,5,5, 1}, 
        		{1,4,5, 3,4,5, 2}, {4,4,5, 4,4,5, 0}, {8,4,5, 8,4,5, 1}, {9,4,5, 11,4,5, 2}, 
        		{1,4,2, 3,4,2, 3}, {4,4,2, 4,4,2, 0}, {8,4,2, 8,4,2, 1}, {9,4,2, 11,4,2, 3}, 
        		// Bench
        		{10,1,3, 10,1,4, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back trim
    			{6,6,7, 2+4}, 
    			{6,6,6, 3}, 
    			{5,5,6, 0}, {6,5,6, 2+4}, {7,5,6, 1}, 
    			{4,4,6, 0}, {5,4,6, 1+4}, {7,4,6, 0+4}, {8,4,6, 1}, 
    			{1,3,6, 2+4}, {2,3,6, 2}, {3,3,6, 2}, {9,3,6, 2}, {10,3,6, 2}, {11,3,6, 2+4}, 
    			// Left trim
    			{0,4,5, 2}, {0,4,4, 0+4}, {0,4,3, 0+4}, {0,4,2, 3}, 
    			{0,3,5, 0+4}, {0,3,2, 0+4}, 
    			// Right trim 
    			{12,4,5, 2}, {12,4,4, 1+4}, {12,4,3, 1+4}, {12,4,2, 3}, 
    			{12,3,5, 1+4}, {12,3,2, 1+4}, 
    			// Front trim 
    			{6,6,2, 2}, 
    			{6,6,1, 3+4}, 
    			{5,5,2, 0}, {7,5,2, 1}, 
    			{5,4,1, 3}, {7,4,1, 3}, 
    			{1,3,1, 3+4}, {2,3,1, 3}, {3,3,1, 3}, {9,3,1, 3}, {10,3,1, 3}, {11,3,1, 3+4}, 
    			{4,3,1, 3+4}, {8,3,1, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{4,3,6}, {8,3,6}, 
    			{5,3,1}, {7,3,1}, 

        		// Corners
    			{0,4,7}, {12,4,7}, 
    			{0,4,0}, {12,4,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{6,5,2}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
        		// Corners
    			{1,4,7, 1,4,7}, {11,4,7, 11,4,7}, 
    			{0,4,6, 0,4,6}, {12,4,6, 12,4,6}, 
    			{0,4,1, 0,4,1}, {12,4,1, 12,4,1}, 
    			{1,4,0, 1,4,0}, {11,4,0, 11,4,0}, 
    			
    			// Over the awning
    			{5,4,0, 5,4,0}, {7,4,0, 7,4,0}, 
    			// Roof spines
    			{0,5,3, 0,5,4}, {6,6,3, 6,6,5}, {12,5,3, 12,5,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5,2,1, 2}, {7,2,1, 2}, // Front door
            	{6,3,6, 0}, // Back porch
            	// Interior
            	{2,3,3, 1}, {2,3,4, 1}, {10,3,3, 3}, {10,3,4, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{6, 1, 2, 2, 1, 0},
            	{6, 1, 5, 0, 1, 1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            // Grass out back
            this.fillWithMetadataBlocks(world, structureBB, 3, 0, 6, 9, 0, 8, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front entrance
            	{5,1,0, 5,3,0}, {7,1,0, 7,3,0}, 
            	// Backyard
            	{3,1,6, 3,1,8}, {9,1,6, 9,1,8}, {4,1,8, 8,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // Wool
            // Pink
            for (int[] uvw : new int[][]{
            	{6,4,1}, 
            	{3,0,3}, {4,0,4}, {5,0,3}, 
            	{7,0,4}, {8,0,3}, {9,0,4}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor3 : 6, uvw[0], uvw[1], uvw[2], structureBB); // Yellow
            }
            // Red
            for (int[] uvw : new int[][]{
            	{6,4,0}, 
            	{3,0,4}, {4,0,3}, {5,0,4}, 
            	{7,0,3}, {8,0,4}, {9,0,3}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor2 : 14, uvw[0], uvw[1], uvw[2], structureBB); // White
            }
            
            
            // --- Interior --- //
            
            // Loom
        	blockObject = ModObjects.chooseModLoom(1, this.coordBaseMode, this.materialType.woodMeta); Block loomBlock = (Block) blockObject[0]; int loomMeta = (Integer) blockObject[1];
            for (int i=0; i<2; i++)
            {
            	this.placeBlockAtCurrentPosition(world, loomBlock, loomMeta, 2, 1, 3+i, structureBB);
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{6, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3+random.nextInt(7);
            	int v =  1;
            	int w = 3+random.nextInt(2);
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 3, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	                // Sheep in the yard
	            	for (int[] uvw : new int[][]{
	        			{5, 1, 7},
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, AnimalType.SHEEP, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
		                    world.spawnEntityInWorld(animal);	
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
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 1 --- //
    
    public static class GroveSmallHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"   F   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse1() {}

        public GroveSmallHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
        	// Stripped Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
            // Follow the blueprint to set up the starting foundation
        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
       		this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
            
            
            // Log Frame
            // Corners
            for (int[] uw : new int[][]{
            	{1,1}, {5,1},
            	{1,5}, {5,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 3, uw[1], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,0,1, 4,0,1}, 
            	// Back wall
            	{2,0,5, 4,0,5}, 
            	// Left
            	{1,0,2, 1,0,4}, 
            	// Right
            	{5,0,2, 5,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor2 : 14; // Red
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor2 : 14); // Red
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front wall
    			{2,3,1, 4,3,1}, 
            	{2,1,1, 2,2,1}, {4,1,1, 4,2,1}, 
            	// Back wall
    			{2,3,5, 4,3,5}, 
            	{2,2,5, 2,2,5}, {4,2,5, 4,2,5}, 
            	{2,1,5, 4,1,5}, 
            	// Left
            	{1,1,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
            	// Right
            	{5,1,2, 5,1,4}, {5,2,2, 5,2,2}, {5,2,4, 5,2,4}, {5,3,2, 5,3,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 4,0,4}, 
            	// Ceiling
            	{1,4,1, 5,4,1}, 
            	{1,4,5, 5,4,5}, 
            	{1,4,2, 1,4,4}, 
            	{5,4,2, 5,4,4},
            	
            	{2,5,2, 4,5,2}, 
            	{2,5,4, 4,5,4}, 
            	{2,5,3, 2,5,3}, 
            	{4,5,3, 4,5,3}, 
            	{3,6,3, 3,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 3}, 
        		{5, 2, 3}, 
        		{3, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{1,5,5, 2}, {2,5,5, 2}, {3,5,5, 2}, {4,5,5, 2}, {5,5,5, 2}, 
        		{1,5,4, 0}, {5,5,4, 1}, 
        		{1,5,3, 0}, {5,5,3, 1}, 
        		{1,5,2, 0}, {5,5,2, 1}, 
        		{1,5,1, 3}, {2,5,1, 3}, {3,5,1, 3}, {4,5,1, 3}, {5,5,1, 3}, 
        		// Chair
        		{4,1,4, 3}, 
        		
        		// Front entrance
        		{3,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back trim
    			{5,4,6, 2+4}, {4,4,6, 2}, {3,4,6, 2}, {2,4,6, 2}, {1,4,6, 2+4}, 
    			// Left trim
    			{0,4,1, 0+4}, {0,4,2, 0}, {0,4,3, 0}, {0,4,4, 0}, {0,4,5, 0+4}, 
    			// Right trim 
    			{6,4,1, 1+4}, {6,4,2, 1}, {6,4,3, 1}, {6,4,4, 1}, {6,4,5, 1+4}, 
    			// Front trim 
    			{5,4,0, 3+4}, {4,4,0, 3}, {3,4,0, 3}, {2,4,0, 3}, {1,4,0, 3+4}, 
    			// Top
    			{2,6,4, 2}, {3,6,4, 2}, {4,6,4, 2}, 
    			{2,6,3, 0}, {4,6,3, 1}, 
    			{2,6,2, 3}, {3,6,2, 3}, {4,6,2, 3},  
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{3,7,3}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
        		// Corners
    			{0,5,6}, {6,5,6}, 
    			{0,5,0}, {6,5,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,2,0,2}, {4,2,0,2}, // Front wall
            	{3,3,4,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 1, 2, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3,2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above 
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{3, 1, 3, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 2 --- //
    // designed by THASSELHOFF
    
    public static class GroveSmallHouse2 extends StructureVillageVN.VNComponent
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
        		"   PPP   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse2() {}

        public GroveSmallHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Foundation
            	{2,0,6, 6,0,6}, 
            	{2,0,2, 2,0,5}, {6,0,2, 6,0,5}, 
            	{3,0,1, 5,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Attic interior
            	{3,7,4, 5,7,4}, 
            	{2,6,3, 6,6,5}, 
            	// Back
            	{3,1,6, 5,1,6}, 
            	// Left
            	{2,1,3, 2,1,5}, 
            	// Right
            	{6,1,3, 6,1,5}, 
            	// Front
            	{3,1,2, 5,1,2}, 
            	// Floor
            	{3,0,3, 5,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back
            	{3,4,6, 5,5,6}, 
            	{3,2,6, 5,2,6}, 
            	// Left
            	{2,4,3, 2,5,5}, 
            	{2,2,3, 2,2,5}, 
            	// Right
            	{6,4,3, 6,5,5}, 
            	{6,2,3, 6,2,5}, 
            	// Front
            	{3,4,2, 5,5,2}, 
            	{3,2,2, 3,3,2}, {5,2,2, 5,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{2,2,1}, {6,2,1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front posts
            	{2,3,1, -1}, {6,3,1, -1}, 
            	// Interior
            	{4,4,3, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{2,1,6, 2,5,6}, {6,1,6, 6,5,6}, 
            	{2,1,2, 2,5,2}, {6,1,2, 6,5,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
    		
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{2,3,5}, {6,3,5}, 
            	{2,3,3}, {6,3,3}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{3,5,4}, {4,5,4}, {5,5,4}, 
            	{3,3,6}, {5,3,6}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Glass Pane
        	for (int[] uvw : new int[][]{
        		{4,3,6}, 
        		{2,3,4}, {6,3,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Left trim and horn
    			{0,8,4, 0+4}, {1,8,4, 1}, 
    			{1,7,3, 3}, {1,7,4, 0+4}, {1,7,5, 2}, 
    			{1,6,2, 3}, {1,6,3, 2+4}, {1,6,5, 3+4}, {1,6,6, 2}, 
    			// Right trim and horn
    			{8,8,4, 1+4}, {7,8,4, 0}, 
    			{7,7,3, 3}, {7,7,4, 1+4}, {7,7,5, 2}, 
    			{7,6,2, 3}, {7,6,3, 2+4}, {7,6,5, 3+4}, {7,6,6, 2}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
        	
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{1,5,8}, {7,5,8}, 
    			{0,5,7}, {8,5,7}, 
    			{0,5,1}, {8,5,1}, 
    			{1,5,0}, {7,5,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{2,8,4, 6,8,4}, 
    			// Trim
    			{2,5,8, 6,5,8}, 
    			{0,5,2, 0,5,6}, {8,5,2, 8,5,6}, 
    			{2,5,0, 6,5,0}, 
    			// Corners
    			{0,6,8, 0,6,8}, {8,6,8, 8,6,8}, 
    			{0,6,0, 0,6,0}, {8,6,0, 8,6,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		{1,5,7, 7,5,7}, 
        		{1,5,2, 1,5,6}, {7,5,2, 7,5,6}, 
        		{1,5,1, 7,5,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{2,6,6, 6,6,6, 2}, 
        		{2,7,5, 6,7,5, 2}, 
        		{2,7,3, 6,7,3, 3}, 
        		{2,6,2, 6,6,2, 3}, 
        		// Entrance
        		{3,1,1, 3,1,1, 1}, {4,1,1, 4,1,1, 3}, {5,1,1, 5,1,1, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
            // Wood slab (upper)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabUpperBlock = (Block)blockObject[0]; int biomeWoodSlabUpperMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{3,5,5, 5,5,5}, 
            	{3,5,3, 5,5,3}, 
            	// Entrance
            	{2,1,1, 2,1,1}, {6,1,1, 6,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, biomeWoodSlabUpperBlock, biomeWoodSlabUpperMeta, false);	
            }
            
            
            // Wooden slab (lower)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Shelf
            	{3,2,3, 3,2,5}, 
            	// Floor
            	{4,1,3, 4,1,5}, {5,1,3, 5,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, false);	
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
    			// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	{4,2,2, 0, 1, 0},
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
            	{3,1,5}, 
            	{3,1,3}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 3;
        	int chestV = 1;
        	int chestW = 4;
        	int chestO = 1; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_LIBRARY);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,1,4, 2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor3 : 6); // Pink
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{4, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above 
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            }
            
        	
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	                	{4,2,4, -1, 0}, 
	        			};
	        		int countdownToAdult = 1+random.nextInt(villagerPositions.length); // One of the villagers here is an adult
	            	
	        		for (int[] ia :villagerPositions)
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], (--countdownToAdult)==0?0:Math.min(random.nextInt(24001)-12000,0));
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 3 --- //
    
    public static class GroveSmallHouse3 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"   F   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse3() {}

        public GroveSmallHouse3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Log Frame
            // Corners
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	{1,1}, {5,1},
            	{1,5}, {5,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 3, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,0,1, 4,0,1}, 
            	// Back wall
            	{2,0,5, 4,0,5}, 
            	// Left
            	{1,0,2, 1,0,4}, 
            	// Right
            	{5,0,2, 5,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor3 : 6; // Pink
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor3 : 6); // Pink
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{2,3,5, 4,3,5}, 
    			{2,1,5, 4,1,5}, 
    			// Front
    			{2,3,1, 4,3,1}, 
    			{2,1,1, 2,2,1}, {4,1,1, 4,2,1}, 
    			// Sides
    			{1,3,2, 1,3,4}, {5,3,2, 5,3,4}, 
    			{1,1,2, 1,1,4}, {5,1,2, 5,1,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
    		
        	// Stripped Log (Along)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{1,2,4}, {5,2,4}, 
            	{1,2,2}, {5,2,2}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{2,2,5}, {4,2,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 4,0,4}, 
            	// Ceiling
            	{1,4,1, 5,4,1}, 
            	{1,4,5, 5,4,5}, 
            	{1,4,2, 1,4,4}, 
            	{5,4,2, 5,4,4},
            	
            	{2,5,2, 4,5,2}, 
            	{2,5,4, 4,5,4}, 
            	{2,5,3, 2,5,3}, 
            	{4,5,3, 4,5,3}, 
            	{3,6,3, 3,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 3}, 
        		{5, 2, 3}, 
        		{3, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Upper roof
    			{2,6,4, 2}, {3,6,4, 2}, {4,6,4, 2}, 
    			{2,6,3, 0}, {4,6,3, 1}, 
    			{2,6,2, 3}, {3,6,2, 3}, {4,6,2, 3}, 
    			// Lower roof
    			{1,4,6, 2+4}, {2,4,6, 2}, {3,4,6, 2}, {4,4,6, 2}, {5,4,6, 2+4}, 
    			{0,4,5, 0+4}, {6,4,5, 1+4}, 
    			{0,4,4, 0}, {6,4,4, 1}, 
    			{0,4,3, 0}, {6,4,3, 1}, 
    			{0,4,2, 0}, {6,4,2, 1}, 
    			{0,4,1, 0+4}, {6,4,1, 1+4}, 
    			{1,4,0, 3+4}, {2,4,0, 3}, {3,4,0, 3}, {4,4,0, 3}, {5,4,0, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
        		// Top
    			{3,7,3}, 
    			// Corners
        		{0,5,6}, {6,5,6}, 
        		{0,5,0}, {6,5,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,5,5, 5,5,5, 2}, 
        		{1,5,2, 1,5,4, 0}, {5,5,2, 5,5,4, 1}, 
        		{1,5,1, 5,5,1, 3}, 
        		// Entrance
        		{3,0,0, 3,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,0,2}, // Front wall
            	{3,3,4,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 1, 2, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3,2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above 
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{3, 1, 3, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 4 --- //
    
    public static class GroveSmallHouse4 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"   F   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse4() {}

        public GroveSmallHouse4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	{2,0,5, 4,0,5}, 
            	{1,0,2, 1,0,4}, {5,0,2, 5,0,4}, 
            	{2,0,1, 4,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{2,5,5, 4,5,5}, 
    			{2,3,5, 4,3,5}, 
    			{2,2,5, 2,2,5}, {4,2,5, 4,2,5}, 
    			{2,1,5, 4,1,5}, 
    			// Front
    			{2,5,1, 4,5,1}, 
    			{2,3,1, 4,3,1}, 
    			{2,1,1, 2,2,1}, {4,1,1, 4,2,1}, 
    			// Sides
    			{1,3,2, 1,3,4}, {5,3,2, 5,3,4}, 
    			{1,1,2, 1,1,4}, {5,1,2, 5,1,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,0,5, 1,4,5}, {5,0,5, 5,4,5}, 
            	{1,0,1, 1,4,1}, {5,0,1, 5,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,2,4, 1,2,4}, {5,2,4, 5,2,4}, 
            	{1,2,2, 1,2,2}, {5,2,2, 5,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,1, 4,4,1}, 
            	{2,4,5, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 4,0,4}, 
            	// Ceiling
            	{1,4,2, 1,4,4}, {5,4,2, 5,4,4}, 
            	{2,5,2, 2,5,4}, {4,5,2, 4,5,4}, {3,5,2, 3,5,2}, {3,5,4, 3,5,4}, 
            	{3,6,1, 3,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 3}, 
        		{5, 2, 3}, 
        		{3, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Bench
    			{4,1,4, 0}, 
    			{4,1,3, 0}, 
    			{4,1,2, 0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{2,6,6, 0}, {3,6,6, 2+4}, {4,6,6, 1}, 
    			{1,5,6, 0}, {5,5,6, 1}, 
    			{1,4,6, 2+4}, {5,4,6, 2+4}, 
    			
    			{0,4,5, 0+4}, {6,4,5, 1+4}, 
    			{0,4,4, 0}, {6,4,4, 1}, 
    			{0,4,3, 0}, {6,4,3, 1}, 
    			{0,4,2, 0}, {6,4,2, 1}, 
    			{0,4,1, 0+4}, {6,4,1, 1+4}, 
    			
    			{2,6,0, 0}, {3,6,0, 3+4}, {4,6,0, 1}, 
    			{1,5,0, 0}, {5,5,0, 1}, 
    			{1,4,0, 3+4}, {5,4,0, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Rear crossbeam
    			{2,5,6, 2,5,6}, {4,5,6, 4,5,6}, 
    			{2,4,6, 4,4,6}, 
    			// Front crossbeam
    			{2,5,0, 2,5,0}, {4,5,0, 4,5,0}, 
    			{2,4,0, 4,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{3,7,1, 3,7,5}, 
    			// Corners
    			{0,5,6, 0,5,6}, {6,5,6, 6,5,6}, 
    			{0,5,0, 0,5,0}, {6,5,0, 6,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{3,7,6}, 
        		{3,7,0}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,5,1, 1,5,5, 0}, 
        		{2,6,1, 2,6,5, 0}, 
        		{4,6,1, 4,6,5, 1}, 
        		{5,5,1, 5,5,5, 1}, 
        		// Entrance
        		{3,0,0, 3,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,0,2}, // Front wall
            	{3,3,4,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 1, 2, 1, 0},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3,2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor2 : 14); // Red
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{3, 1, 3, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 5 --- //
    
    public static class GroveSmallHouse5 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"         ",
        		" FFFFFFF ",
        		" FFFFFFF ",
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
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse5() {}

        public GroveSmallHouse5(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse5 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse5(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
            // Decor
            for (int uvw[] : new int[][]{
            	{1, 1, 0},
            	{3, 1, 8},
            	{7, 1, 1},
            	})
            {
                // Add foundations
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
        		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-2, uvw[2], structureBB);
        		
                // The actual decor
        		for (int j=0; j<uvw.length; j++)
                {
        			int decorHeightY = uvw[1];
        			
        			// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(decorHeightY),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
                			);
                	
                	// Get ground level
                	if (this.decorHeightY.size()<(j+1))
                	{
                		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
                		// Add new ground level
                		//decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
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
                			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
                			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
                	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
                }
            }
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Left
            	{1,1,4, 1,1,6}, 
            	// Right
            	{7,1,4, 7,1,6}, {2,1,7, 6,1,7}, 
            	// Front
            	{2,1,2, 2,4,2}, {6,1,2, 6,4,2}, {3,1,1, 3,4,1}, {4,1,1, 4,1,1}, {4,4,1, 4,4,1}, {5,1,1, 5,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor5 : 7; // Gray
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor5 : 7); // Gray
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{3,9,7, 5,9,7}, 
    			{2,7,7, 6,7,7}, 
    			{2,6,7, 2,6,7}, {6,6,7, 6,6,7}, 
    			{2,4,7, 6,5,7}, 
    			{2,3,7, 2,3,7}, {6,3,7, 6,3,7}, 
    			{2,2,7, 6,2,7}, 
    			// Front
    			{3,9,3, 5,9,3}, 
    			{2,7,3, 6,7,3}, 
    			{2,5,3, 2,6,3}, {4,5,3, 4,6,3}, {6,5,3, 6,6,3}, 
    			// Sides
    			{1,6,4, 1,7,6}, {7,6,4, 7,7,6}, 
    			{1,4,4, 1,4,6}, {7,4,4, 7,4,6}, 
    			{1,3,4, 1,3,4}, {1,3,6, 1,3,6}, {7,3,4, 7,3,4}, {7,3,6, 7,3,6}, 
    			{1,2,4, 1,2,6}, {7,2,4, 7,2,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Corner beams
            	{1,1,7, 1,7,7}, {7,1,7, 7,7,7}, 
            	{1,1,3, 1,7,3}, {7,1,3, 7,7,3}, 
            	// Window trims
            	{3,6,7, 3,6,7}, {5,6,7, 5,6,7}, 
            	{3,3,7, 3,3,7}, {5,3,7, 5,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,5,4, 1,5,6}, {7,5,4, 7,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,8,7, 6,8,7}, 
            	{2,8,3, 6,8,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{3,1,2, 5,1,2}, {2,1,3, 6,1,6}, 
            	// Second floor
            	{3,4,4, 6,4,4}, 
            	{2,4,3, 6,4,3}, 
            	{3,4,2, 5,4,2}, 
            	// Ceiling
            	{2,8,4, 2,8,6}, {3,9,4, 3,9,6}, {5,9,4, 5,9,6}, {6,8,4, 6,8,6}, 
            	{4,10,3, 4,10,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 3, 5}, 
        		{7, 3, 5}, 
        		{4, 3, 7}, {4, 6, 7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{4,11,9, 2+4}, 
    			{4,11,8, 3}, 
    			{3,10,8, 0}, {4,10,8, 2+4}, {5,10,8, 1}, 
    			{2,9,8, 0}, {6,9,8, 1}, 
    			{1,8,8, 0}, {2,8,8, 1+4}, {6,8,8, 0+4}, {7,8,8, 1}, 
    			{1,7,8, 2+4}, {7,7,8, 2+4}, 
    			
    			{0,7,7, 0+4}, {8,7,7, 7+4}, 
    			{0,7,6, 0}, {8,7,6, 1}, 
    			{0,7,5, 0}, {8,7,5, 1}, 
    			{0,7,4, 0}, {8,7,4, 1}, 
    			{0,7,3, 0+4}, {8,7,3, 1+4}, 
    			
    			{4,11,1, 3+4}, 
    			{4,11,2, 2}, 
    			{3,10,2, 0}, {4,10,2, 3+4}, {5,10,2, 1}, 
    			{2,9,2, 0}, {6,9,2, 1}, 
    			{1,8,2, 0}, {2,8,2, 1+4}, {6,8,2, 0+4}, {7,8,2, 1}, 
    			{1,7,2, 3+4}, {7,7,2, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Rear crossbeam
    			{3,9,8, 3,9,8}, {5,9,8, 5,9,8}, 
    			{3,8,8, 5,8,8}, 
    			// Front crossbeam
    			{3,9,2, 3,9,2}, {5,9,2, 5,9,2}, 
    			{3,8,2, 5,8,2}, 
    			// Corners
    			{0,8,9, 0,8,9}, {8,8,9, 8,8,9}, 
    			{0,8,1, 0,8,1}, {8,8,1, 8,8,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{4,11,3, 4,11,7}, 
    			// Corners
    			{1,8,9, 1,8,9}, {7,8,9, 7,8,9}, 
    			{0,8,8, 0,8,8}, {8,8,8, 8,8,8}, 
    			{0,8,2, 0,8,2}, {8,8,2, 8,8,2}, 
    			{1,8,1, 1,8,1}, {7,8,1, 7,8,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{7,8,3, 7,8,7, 1}, 
        		{6,9,3, 6,9,7, 1}, 
        		{5,10,3, 5,10,7, 1}, 
        		{3,10,3, 3,10,7, 0}, 
        		{2,9,3, 2,9,7, 0}, 
        		{1,8,3, 1,8,7, 0}, 
        		// Seats
        		{5,2,6, 6,2,6, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entrance
        		{4,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{4,4,0,2}, 
            	// Back
            	{5,3,8,0}, {3,6,8,0}, {5,6,8,0}, {3,3,8,0}, // Last one interferes with decor post 
            	// Interior
            	{3,3,2,0}, {5,3,2,0}, 
            	{4,7,6,2}, {4,7,4,0}, 
            	}) {
            	if (world.isAirBlock(
            			this.getXWithOffset(uvwo[0], uvwo[2]),
            			this.getYWithOffset(uvwo[1]),
            			this.getZWithOffset(uvwo[0], uvwo[2]))
            			)
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            	}
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{4, 2, 1, 2, 1, 1}, 
            	{3, 5, 3, 2, 1, 1}, {5, 5, 3, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Balcony
            	{2,5,2, 2,5,2}, {3,5,1, 5,5,1}, {6,5,2, 6,5,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // --- Interior --- //
            
            // Table
            for (int[] uvwuvwo : new int[][]{
    			// orientation:
    			// -2 = use nothing
    			// -1 = use plank instead!
    			// 0 = left-facing
    			// 1 = right-facing
    			// 2 = facing forward, away from you
    			// 3 = facing back towards you
            	{6,2,5, -2},  
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
            
            
            // Carpet
            this.fillWithMetadataBlocks(world, structureBB, 4,2,4, 5,2,4, Blocks.carpet, GeneralConfig.useVillageColors ? this.townColor : 0, Blocks.carpet, GeneralConfig.useVillageColors ? this.townColor4 : 4, false); // White
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
            this.fillWithMetadataBlocks(world, structureBB, 2, 2, 4, 2, 4, 4, biomeLadderBlock, StructureVillageVN.chooseLadderMeta(1, this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(1, this.coordBaseMode), false);
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,5,2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor4 : 4); // Yellow
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{4, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{2, 2, 3, -1, 0},
	        			{5, 2, 3, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 6 --- //
    
    public static class GroveSmallHouse6 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"  FFF  ",
        		"   F   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse6() {}

        public GroveSmallHouse6(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse6 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse6(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Stone
            for(int[] uvwuvw : new int[][]{
            	// Ground
            	{2,0,2, 4,0,5}, 
            	{1,0,3, 1,0,4}, {5,0,3, 5,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            // Bed table with torch
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 2, 1, 4, structureBB);
            this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(-1, this.coordBaseMode), 2,2,4, structureBB);
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor2 : 14; // Red
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor2 : 14); // Red
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{2,5,5, 4,5,5}, 
    			{2,3,5, 4,3,5}, 
    			{2,2,5, 2,2,5}, {4,2,5, 4,2,5}, 
    			{2,1,5, 4,1,5}, 
    			// Sides
    			{1,1,3, 1,3,4}, {5,1,3, 5,3,4}, 
    			// Front
    			{2,5,2, 4,5,2}, 
    			{2,3,2, 4,3,2}, 
    			{2,1,2, 2,2,2}, {4,1,2, 4,2,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
    		
            // Planks
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{3,6,2, 3,6,5},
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
            	{1,0,5, 1,4,5}, {5,0,5, 5,4,5}, 
            	{1,0,2, 1,4,2}, {5,0,2, 5,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,4,3, 1,4,4}, {5,4,3, 5,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,4,5, 4,4,5}, 
            	{2,4,2, 4,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{3, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{3,7,7, 2+4}, 
    			{3,7,6, 3}, 
    			{2,6,6, 0}, {3,6,6, 2+4}, {4,6,6, 1}, 
    			{1,5,6, 0}, {5,5,6, 1}, 
    			{1,4,6, 2+4}, {5,4,6, 2+4}, 
    			
    			{0,4,5, 0+4}, {6,4,5, 1+4}, 
    			{0,4,4, 0}, {6,4,4, 1}, 
    			{0,4,3, 0}, {6,4,3, 1}, 
    			{0,4,2, 0+4}, {6,4,2, 1+4}, 
    			
    			{3,7,0, 3+4}, 
    			{3,7,1, 2}, 
    			{2,6,1, 0}, {3,6,1, 3+4}, {4,6,1, 1}, 
    			{1,5,1, 0}, {5,5,1, 1}, 
    			{1,4,1, 3+4}, {5,4,1, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Rear crossbeam
    			{2,5,6, 2,5,6}, {4,5,6, 4,5,6}, 
    			{2,4,6, 4,4,6}, 
    			// Front crossbeam
    			{2,5,1, 2,5,1}, {4,5,1, 4,5,1}, 
    			{2,4,1, 4,4,1}, 
    			// Corners
    			{0,5,7, 0,5,7}, {6,5,7, 6,5,7}, 
    			{0,5,0, 0,5,0}, {6,5,0, 6,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{3,7,2, 3,7,5}, 
    			// Corners
    			{1,5,7, 1,5,7}, {5,5,7, 5,5,7}, 
    			{0,5,6, 0,5,6}, {6,5,6, 6,5,6}, 
    			{0,5,1, 0,5,1}, {6,5,1, 6,5,1}, 
    			{1,5,0, 1,5,0}, {5,5,0, 5,5,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{3,7,6}, 
        		{3,7,1}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{5,5,2, 5,5,5, 1}, 
        		{4,6,2, 4,6,5, 1}, 
        		{2,6,2, 2,6,5, 0}, 
        		{1,5,2, 1,5,5, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{3,0,1, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,1,2}, // Front wall
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3,1,2, 2,1,1},
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,4, 3},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
            	}
            }
            
            
                        
        	// Flower planters out front
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for (int u : new int[]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	2,4
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, u, 0, 1, structureBB); // Sod
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[this.coordBaseMode], u, 0, 0, structureBB); // Front trapdoor
            	
            	Object[] cornflowerObject = ModObjects.chooseModCornflower(); Object[] lilyOfTheValleyObject = ModObjects.chooseModLilyOfTheValley();
            	int flowerindex = random.nextInt(10 + (cornflowerObject!=null && lilyOfTheValleyObject!=null ? 2:0));
        		// 0-8 is "red" flower
        		// 9 is a basic yellow flower
        		// 10 is cornflower, 11 is lily of the valley
            	Block flowerblock; int flowermeta;
            	if (flowerindex==10 && cornflowerObject!=null) {flowerblock=(Block) cornflowerObject[0]; flowermeta=(Integer) cornflowerObject[1];}
            	else if (flowerindex==11 && lilyOfTheValleyObject!=null) {flowerblock=(Block) lilyOfTheValleyObject[0]; flowermeta=(Integer) lilyOfTheValleyObject[1];}
            	else {flowerblock = flowerindex==9 ? Blocks.yellow_flower:Blocks.red_flower; flowermeta = new int[]{0,1,2,3,4,5,6,7,8,0}[flowerindex];}
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, u, 1, 1, structureBB);
            }
            
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 6 : 4, 1, 0, 1, structureBB); // Left trapdoor
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 7 : 5, 5, 0, 1, structureBB); // Right trapdoor
        	
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{4, 1, 3, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 7 --- //
    
    public static class GroveSmallHouse7 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"        ",
        		" FFFFFF ",
        		" FFFFFF ",
        		" FFFFFF ",
        		" FFFFFF ",
        		" FFFFFF ",
        		"  FFFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse7() {}

        public GroveSmallHouse7(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse7 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse7(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
       		
       		
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,0,1, 5,0,1}, 
            	// Back
            	{2,0,5, 5,0,5}, 
            	// Left 
            	{1,0,2, 1,0,4}, 
            	// Right
            	{6,0,2, 6,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor3 : 6; // Pink
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor3 : 6); // Pink
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{3,5,5, 4,5,5}, 
    			{2,3,5, 5,4,5}, 
    			{2,1,5, 5,1,5}, 
    			// Sides
    			{1,3,2, 1,3,4}, {6,3,2, 6,3,4}, 
    			{1,1,2, 1,1,4}, {6,1,2, 6,1,4}, 
    			// Front
    			{3,5,1, 4,5,1}, 
    			{2,3,1, 5,4,1}, 
    			{2,1,1, 2,1,1}, {5,1,1, 5,1,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Corner beams
            	{1,0,5, 1,3,5}, {6,0,5, 6,3,5}, 
            	{1,0,1, 1,3,1}, {6,0,1, 6,3,1}, 
            	// Floor level
            	{2,0,4, 2,0,4}, {5,0,4, 5,0,4}, 
            	{2,0,2, 2,0,2}, {5,0,2, 5,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
    		
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{1,2,4}, {6,2,4}, 
            	{1,2,2}, {6,2,2}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{2,2,5}, {5,2,5}, 
            	{2,2,1}, {5,2,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{3,6,6, 0}, {4,6,6, 1}, 
    			{2,5,6, 0}, {3,5,6, 1+4}, {4,5,6, 0+4}, {5,5,6, 1}, 
    			{1,4,6, 0}, {6,4,6, 1}, 
    			{1,3,6, 2+4}, {6,3,6, 2+4}, 
    			
    			{0,3,5, 0+4}, {7,3,5, 1+4}, 
    			{0,3,4, 0}, {7,3,4, 1}, 
    			{0,3,3, 0}, {7,3,3, 1}, 
    			{0,3,2, 0}, {7,3,2, 1}, 
    			{0,3,1, 0+4}, {7,3,1, 1+4}, 
    			
    			{3,6,0, 0}, {4,6,0, 1}, 
    			{2,5,0, 0}, {3,5,0, 1+4}, {4,5,0, 0+4}, {5,5,0, 1}, 
    			{1,4,0, 0}, {6,4,0, 1}, 
    			{1,3,0, 3+4}, {6,3,0, 3+4}, 
    			
    			// Top trim
    			{3,6,5, 0}, {4,6,5, 1}, 
    			{3,6,4, 0}, {4,6,4, 1}, 
    			{3,6,3, 0}, {4,6,3, 1}, 
    			{3,6,2, 0}, {4,6,2, 1}, 
    			{3,6,1, 0}, {4,6,1, 1}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Rear crossbeam
    			{2,4,6, 2,4,6}, {5,4,6, 5,4,6}, 
    			{2,3,6, 5,3,6}, 
    			// Front crossbeam
    			{2,4,0, 2,4,0}, {5,4,0, 5,4,0}, 
    			{2,3,0, 5,3,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Corners
    			{0,4,6, 0,4,6}, {7,4,6, 7,4,6}, 
    			{0,4,0, 0,4,0}, {7,4,0, 7,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{6,4,1, 6,4,5, 1}, 
        		{5,5,1, 5,5,5, 1}, 
        		{2,5,1, 2,5,5, 0}, 
        		{1,4,1, 1,4,5, 0}, 
        		// Seat
        		{2,1,4, 2,1,4, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,2, 4,0,2}, {2,0,3, 5,0,3}, {3,0,4, 4,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 3}, {6, 2, 3}, 
        		{3, 2, 5}, {4, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,0,0, 0}, 
        		{3,0,0, 3}, 
        		{4,0,0, 3}, 
        		{5,0,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{2,2,0, 2}, {5,2,0, 2}, 
            	{3,3,2, 0}, {4,3,2, 0}, // Interior
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3, 1, 1, 2, 1, 1}, 
            	{4, 1, 1, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // --- Interior --- //
            
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 5;
        	int chestV = 1;
        	int chestW = 4;
        	int chestO = 3;
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3,0},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{2, GROUND_LEVEL, -1}, 
        		{3, GROUND_LEVEL, -1}, 
        		{4, GROUND_LEVEL, -1}, 
        		{5, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
            // Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{4, 0, 3, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Small House 8 --- //
    
    public static class GroveSmallHouse8 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"   FFF   ",
        		"   FFF   ",
        		"  FFFFF  ",
        		" FFFFFFF ",
        		"FFFFFFFFF",
        		" FFFFFFF ",
        		"  FFFFF  ",
        		"   FFF   ",
        		"   PPP   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveSmallHouse8() {}

        public GroveSmallHouse8(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveSmallHouse8 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveSmallHouse8(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{3,2,2, 5,2,2}, 
            	// Back
            	{3,2,6, 5,2,6}, 
            	// Left
            	{2,2,3, 2,2,5}, 
            	// Right
            	{6,2,3, 6,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		
            
    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor4 : 4; // Yellow
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor4 : 4); // Yellow
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Back
    			{3,7,6, 5,7,6}, 
    			{3,5,6, 5,5,6}, 
    			{3,4,6, 3,4,6}, {5,4,6, 5,4,6}, 
    			{3,3,6, 5,3,6}, 
    			// Sides
    			{2,5,3, 2,6,5}, 
    			{2,4,3, 2,4,3}, {2,4,5, 2,4,5}, 
    			{2,2,3, 2,3,5}, 
    			
    			{6,5,3, 6,6,5}, 
    			{6,4,3, 6,4,3}, {6,4,5, 6,4,5}, 
    			{6,2,3, 6,3,5}, 
    			// Front
    			{3,7,2, 5,7,2}, 
    			{3,5,2, 5,5,2}, 
    			{3,3,2, 3,4,2}, {5,3,2, 5,4,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Corner beams
            	{2,2,2, 2,6,2}, {6,2,2, 6,6,2}, 
            	{2,2,6, 2,6,6}, {6,2,6, 6,6,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,6,2, 5,6,2}, {3,6,6, 5,6,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{4,9,8, 2+4}, 
    			{4,9,7, 3}, 
    			{3,8,7, 0}, {4,8,7, 2+4}, {5,8,7, 1}, 
    			{2,7,7, 0}, {6,7,7, 1}, 
    			{2,6,7, 2+4}, {6,6,7, 2+4}, 
    			
    			{1,6,6, 0+4}, {7,6,6, 1+4}, 
    			{1,6,5, 0}, {7,6,5, 1}, 
    			{1,6,4, 0}, {7,6,4, 1}, 
    			{1,6,3, 0}, {7,6,3, 1}, 
    			{1,6,2, 0+4}, {7,6,2, 1+4}, 
    			
    			{4,9,0, 3+4}, 
    			{4,9,1, 2}, 
    			{3,8,1, 0}, {4,8,1, 3+4}, {5,8,1, 1}, 
    			{2,7,1, 0}, {6,7,1, 1}, 
    			{2,6,1, 3+4}, {6,6,1, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Rear crossbeam
    			{3,7,7, 3,7,7}, {5,7,7, 5,7,7}, 
    			{3,6,7, 5,6,7}, 
    			// Front crossbeam
    			{3,7,1, 3,7,1}, {5,7,1, 5,7,1}, 
    			{3,6,1, 5,6,1}, 
    			// Corners
    			{1,7,8, 1,7,8}, {7,7,8, 7,7,8}, 
    			{1,7,0, 1,7,0}, {7,7,0, 7,7,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{4,9,2, 4,9,6}, 
    			// Corners
    			{2,7,8, 2,7,8}, {6,7,8, 6,7,8}, 
    			{1,7,7, 1,7,7}, {7,7,7, 7,7,7}, 
    			{1,7,1, 1,7,1}, {7,7,1, 7,7,1}, 
    			{2,7,0, 2,7,0}, {6,7,0, 6,7,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
            
    		
    		// Wood stairs
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Roof
    			{2,7,6, 0}, {3,8,6, 0}, {5,8,6, 1}, {6,7,6, 1}, 
    			{2,8,5, 2}, {6,8,5, 2}, 
    			{2,8,4, 0}, {6,8,4, 1}, 
    			{2,8,3, 3}, {6,8,3, 3}, 
    			{2,7,2, 0}, {3,8,2, 0}, {5,8,2, 1}, {6,7,2, 1}, 
    			// Seat
    			{5,3,5, 3}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
    		}
        	
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,2,3, 5,2,5}, 
            	// High walls
            	{2,7,5, 2,7,5}, {6,7,5, 6,7,5}, 
            	{2,7,3, 2,7,3}, {6,7,3, 6,7,3}, 
            	// Ceiling
            	{4,8,6, 4,8,6}, 
            	{3,8,3, 5,8,5}, 
            	{4,8,2, 4,8,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{2,4,4}, {2,7,4}, {6,4,4}, {6,7,4}, {4,4,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{3,2,1, 0}, 
        		{4,2,1, 3}, 
        		{5,2,1, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{4,5,1, 2}, 
            	// Interior
            	{4,6,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{4,3,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            // Farmland with wheat
            for(int[] uvw : new int[][]{
            	// Left
            	{1,1,3}, {1,1,5}, 
            	// Right
            	{7,1,3}, {7,1,5}, 
            	// Back
            	{3,1,7}, {5,1,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, uvw[0], uvw[1], uvw[2], structureBB);
            	this.placeBlockAtCurrentPosition(world, Blocks.wheat, 7, uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
            
            // Water for the farmland
            for(int[] uvw : new int[][]{
            	// Left
            	{1,1,4}, 
            	// Right
            	{7,1,4}, 
            	// Back
            	{4,1,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // --- Interior --- //
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,3,4,2},
            })
            {
            	for (boolean isHead : new boolean[]{false, true})
            	{
            		int orientation = uvwo[3];
            		int u = uvwo[0] + (isHead?(new int[]{0,-1,0,1}[orientation]):0);
            		int v = uvwo[1];
            		int w = uvwo[2] + (isHead?(new int[]{-1,0,1,0}[orientation]):0);
                	ModObjects.setModBedBlock(world,
                			this.getXWithOffset(u, w),
                			this.getYWithOffset(v),
                			this.getZWithOffset(u, w),
                			StructureVillageVN.getBedOrientationMeta(orientation, this.coordBaseMode, isHead),
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
            	}
            }
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{4, GROUND_LEVEL, 0}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
            // Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	        		for (int[] ia : new int[][]{
	        			{4, 3, 4, -1, 0},
	        			})
	        		{
	        			EntityVillager entityvillager = new EntityVillager(world);
	        			entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, ia[3], ia[4], 0); // Adult
	        			entityvillager.setLocationAndAngles((double)this.getXWithOffset(ia[0], ia[2]) + 0.5D, (double)this.getYWithOffset(ia[1]) + 1.5D, (double)this.getZWithOffset(ia[0], ia[2]) + 0.5D,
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
        
        /**
         * Returns the villager type to spawn in this component, based on the number
         * of villagers already spawned.
         */
        @Override
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Stable 1 --- //
    
    public static class GroveStable1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFF           ",
        		"FFFFFF F      F  ",
        		"FFFFFFFFFFFFFFF  ",
        		"FFFFFFFFFFFFFFF  ",
        		"FFFFFFFFFFFFFFF  ",
        		"FFFFFFFFFFFFFFF  ",
        		"FFFFFFFFFFFFFFF  ",
        		"FFFFFF P         ",
        		"FFFFFF P         ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveStable1() {}

        public GroveStable1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveStable1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveStable1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
            // Decor
            for (int uvw[] : new int[][]{
            	{1, 1, 6}, 
            	{11, 1, 0}, {15, 1, 0}, 
            	})
            {
                // Add foundations
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
        		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-2, uvw[2], structureBB);
        		
                // The actual decor
        		for (int j=0; j<uvw.length; j++)
                {
        			int decorHeightY = uvw[1];
        			
        			// Set random seed
                	Random randomFromXYZ = new Random();
                	randomFromXYZ.setSeed(
        					world.getSeed() +
        					FunctionsVN.getUniqueLongForXYZ(
        							this.getXWithOffset(uvw[0], uvw[2]),
        							this.getYWithOffset(decorHeightY),
        							this.getZWithOffset(uvw[0], uvw[2])
        							)
                			);
                	
                	// Get ground level
                	if (this.decorHeightY.size()<(j+1))
                	{
                		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
                		// Add new ground level
                		//decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.boundingBox.minY;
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
                			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 1,
                			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
                	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
                }
            }
            
        	
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,1,6, 5,4,6}, {14,1,6, 14,4,6}, 
            	{5,1,2, 5,4,2}, {14,1,2, 14,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{5,4,3, 5,4,5}, {14,4,3, 14,4,5}, 
            	{14,2,3, 14,2,3}, {14,2,5, 14,2,5}, 
            	// Basin
            	{12,1,3, 12,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{6,4,2, 13,4,2}, {6,4,6, 13,4,6}, 
            	{9,2,2, 9,2,2}, {11,2,2, 11,2,2}, {13,2,2, 13,2,2}, 
            	{8,2,6, 8,2,6}, {10,2,6, 10,2,6}, {12,2,6, 12,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{5,6,4, 14,6,4}, 
            	// Back wall
            	{6,3,6, 13,3,6}, 
            	{6,2,6, 7,2,6}, {13,2,6, 13,2,6}, 
            	{6,1,6, 13,1,6}, 
            	// Left wall
            	{5,5,3, 5,5,5}, 
            	// Right wall
            	{14,5,3, 14,5,5}, 
            	{14,3,3, 14,3,5}, 
            	{14,1,3, 14,1,5}, 
            	// Front wall
            	{6,3,2, 13,3,2}, 
            	{8,2,2, 8,2,2}, 
            	{6,1,2, 6,2,2}, {8,1,2, 13,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{5,5,6, 14,5,6, 2}, 
        		{5,6,5, 14,6,5, 2}, 
        		{5,6,3, 14,6,3, 3}, 
        		{5,5,2, 14,5,2, 3}, 
        		// Entry trim
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Back trim
        		{5,4,7, 7,4,7, 2+4}, {8,4,7, 11,4,7, 2}, {12,4,7, 14,4,7, 2+4}, 
    			// Left trim
        		{4,6,5, 4,6,5, 2}, {4,6,4, 4,6,4, 0+4}, {4,6,3, 4,6,3, 3}, 
        		{4,5,6, 4,5,6, 2}, {4,5,5, 4,5,5, 3+4}, {4,5,3, 4,5,3, 2+4}, {4,5,2, 4,5,2, 3}, 
        		{4,4,2, 4,4,2, 0+4}, {4,4,6, 4,4,6, 0+4}, 
        		// Right trim
        		{15,6,5, 15,6,5, 2}, {15,6,4, 15,6,4, 0+4}, {15,6,3, 15,6,3, 3}, 
        		{15,5,6, 15,5,6, 2}, {15,5,5, 15,5,5, 3+4}, {15,5,3, 15,5,3, 2+4}, {15,5,2, 15,5,2, 3}, 
        		{15,4,2, 15,4,2, 1+4}, {15,4,6, 15,4,6, 1+4}, 
        		// Front trim
        		{5,4,1, 7,4,1, 3+4}, {8,4,1, 11,4,1, 3}, {12,4,1, 14,4,1, 3+4}, 
        		// Horns
        		{3,7,4, 3,7,4, 0+4}, {16,7,4, 16,7,4, 1+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{4,7,4}, {15,7,4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{5,7,4, 14,7,4}, 
    			// Corners
    			{4,5,7, 4,5,7}, {15,5,7, 15,5,7}, 
    			{4,5,1, 4,5,1}, {15,5,1, 15,5,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{10, 2, 2}, {12, 2, 2}, 
        		{9, 2, 6}, {11, 2, 6},
        		{14, 2, 4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{0,1,0, 0,1,8}, 
        		{5,1,0, 5,1,1}, {5,1,7, 5,1,8}, 
        		{1,1,0, 4,1,0}, 
        		{1,1,8, 4,1,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{4,4,4, 3}, {15,4,4, 1}, 
            	// Interior
            	{6,4,4, 1}, {13,4,4, 3}, 
            	{10,4,3, 0}, {10,4,5, 2}, 
            	// Stables
            	{0,2,0, -1}, {5,2,0, -1}, 
            	{0,2,8, -1}, {5,2,8, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{7,1,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Hay bales
        	for (int[] uvw : new int[][]{
        		// Outside of the barn
        		{3, 1, 3}, {5, 1, 5}, 
        		// Inside of the barn
        		{8, 1, 3}, {9, 1, 3}, {8, 2, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Grass
        	for (int[] uvwuvw : new int[][]{
        		{0,0,0, 5,0,8},
        		{5,0,3, 13,0,5}, 
        		{7,0,2, 7,0,2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);	
            }
            
        	
            // Water
        	this.fillWithMetadataBlocks(world, structureBB, 13,1,3, 13,1,5, Blocks.water, 0, Blocks.water, 0, false);
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{7, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
            // Animals
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{2, 1, 2}, 
	        			{10, 1, 4}, 
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, false, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
		                    world.spawnEntityInWorld(animal);	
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
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Stable 2 --- //
    
    public static class GroveStable2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		" F               ",
        		"FFFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFFF ",
        		"   F     FP      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveStable2() {}

        public GroveStable2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveStable2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveStable2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back
    			{9,3,5, 11,3,5}, 
    			{9,2,5, 9,2,5}, {11,2,5, 11,2,5}, 
            	{6,1,5, 7,3,5}, {9,1,5, 11,1,5}, {13,1,5, 13,3,5}, 
            	// Right
            	{15,3,2, 15,4,4}, 
            	{15,2,2, 15,2,2}, {15,2,4, 15,2,4}, 
            	{15,1,2, 15,1,4}, 
            	// Left
            	{5,4,2, 5,4,4}, 
            	// Front
    			{9,3,1, 11,3,1}, 
            	{6,1,1, 7,3,1}, {9,1,1, 9,2,1}, {11,1,1, 11,2,1}, {13,1,1, 13,3,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Vertical logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	{5,1,1, 5,3,1}, {8,1,1, 8,3,1}, {12,1,1, 12,3,1}, {15,1,1, 15,3,1}, 
            	{5,1,5, 5,3,5}, {8,1,5, 8,3,5}, {12,1,5, 12,3,5}, {15,1,5, 15,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            
            // Along logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{5,3,2, 5,3,4}, 
            	// Trough
            	{13,1,2, 13,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{5,5,3, 15,5,3}, 
            	// Segments above the door
            	{9,4,1, 11,4,1}, {9,4,5, 11,4,5}, 
            	// Awning
            	{2,4,2, 4,4,2}, {2,4,4, 4,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Bottom wood slab
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Awning
            	{2,5,3, 3,5,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Top wood slab
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Awning
            	{2,4,3, 4,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{5,4,5, 8,4,5, 2}, {12,4,5, 15,4,5, 2}, 
        		{5,5,4, 15,5,4, 2}, 
        		{5,5,2, 15,5,2, 3}, 
        		{5,4,1, 8,4,1, 3}, {12,4,1, 15,4,1, 3}, 
        		// Awning
        		{2,4,5, 3,4,5, 2}, 
        		{2,4,1, 3,4,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Back trim
    			{9,4,6, 11,4,6, 2}, 
        		{5,3,6, 6,3,6, 2+4}, {7,3,6, 8,3,6, 2}, {9,3,6, 9,3,6, 1+4}, {11,3,6, 11,3,6, 0+4}, {12,3,6, 13,3,6, 2}, {14,3,6, 15,3,6, 2+4}, 
    			// Left trim
        		{4,4,1, 4,4,1, 3}, {4,5,2, 4,5,2, 3}, {4,5,4, 4,5,4, 2}, {4,4,5, 4,4,5, 2}, 
        		{4,3,1, 4,3,1, 0+4}, {4,3,5, 4,3,5, 0+4}, 
        		// Right trim
        		{16,5,2, 16,5,2, 3}, {16,5,3, 16,5,3, 1+4}, {16,5,4, 16,5,4, 2}, 
        		{16,4,1, 16,4,1, 3}, {16,4,2, 16,4,2, 2+4}, {16,4,4, 16,4,4, 3+4}, {16,4,5, 16,4,5, 2}, 
        		{16,3,1, 16,3,1, 1+4}, {16,3,5, 16,3,5, 1+4}, 
        		// Front trim
    			{9,4,0, 11,4,0, 3}, 
        		{5,3,0, 6,3,0, 3+4}, {7,3,0, 8,3,0, 3}, {9,3,0, 9,3,0, 1+4}, {11,3,0, 11,3,0, 0+4}, {12,3,0, 13,3,0, 3}, {14,3,0, 15,3,0, 3+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvw : new int[][]{
        		{4,6,3}, {16,6,3}, 
        		{4,5,3}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Roof spine
    			{5,6,3, 15,6,3}, 
    			// Corners
    			{4,4,6, 4,4,6}, {16,4,6, 16,4,6}, 
    			{4,4,0, 4,4,0}, {16,4,0, 16,4,0}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{15, 2, 3}, {10, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{0,1,1, 4,1,1}, {0,1,5, 4,1,5}, {0,1,2, 0,1,4}, 
        		{2,2,1, 2,3,1}, {2,2,5, 2,3,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{4,3,3, 3}, {6,3,3, 1}, 
            	{10,3,2, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{10,1,1, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Hay bales, vertical
        	for (int[] uvw : new int[][]{
        		{6,1,2}, {7,1,4}, {8,1,4}, {8,2,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	// Hay bales, along
        	for (int[] uvw : new int[][]{
        		{9,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.hay_block, 4+(this.coordBaseMode%2==0? 0:4), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Grass
        	for (int[] uvwuvw : new int[][]{
        		{0,0,1, 4,0,5},
        		// Interior
        		{5,0,2, 14,0,4},
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);	
            }
        	
        	
            // Water trough
        	this.fillWithMetadataBlocks(world, structureBB, 14,1,2, 14,1,4, Blocks.water, 0, Blocks.water, 0, false);
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{10, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
            // Animals
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{2, 1, 3}, 
	        			{4, 1, 3}, 
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, false, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
		                    world.spawnEntityInWorld(animal);	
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
        protected int getVillagerType (int number) {return 0;}
    }
    
    
    
    // --- Tannery --- //
    
    public static class GroveTannery1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"          ",
        		" FFFFFFFF ",
        		" FFFFFFFF ",
        		" FFFFFFFF ",
        		" FFFFFFFF ",
        		" FFFFFFFF ",
        		" FFFFFFFF ",
        		" FFFFFFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveTannery1() {}

        public GroveTannery1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveTannery1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveTannery1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,0,3, 6,0,3}, 
            	// Back
            	{2,0,6, 7,0,6}, 
            	// Left
            	{1,0,4, 1,0,5}, 
            	// Right
            	{8,0,3, 8,0,5}, 
            	// Front door
            	{7,0,2, 7,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,1,3, 6,3,3}, 
            	// Back
            	{2,1,6, 7,1,6}, {2,2,6, 2,2,6}, {4,2,6, 5,2,6}, {7,2,6, 7,2,6}, {2,3,6, 7,3,6}, 
            	// Left
            	{1,1,4, 1,3,5}, 
            	// Right
            	{8,1,3, 8,1,5}, {8,2,3, 8,2,3}, {8,2,5, 8,2,5}, {8,3,3, 8,3,5}, 
            	// Front door
            	{7,3,2, 7,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back trim
    			{1,3,7, 2+4}, {2,3,7, 2+4}, {3,3,7, 2}, {4,3,7, 2}, {5,3,7, 2}, {6,3,7, 2}, {7,3,7, 2+4}, {8,3,7, 2+4}, 
    			// Left trim
    			{0,5,4, 3}, {0,5,5, 2}, 
    			{0,4,3, 3}, {0,4,6, 2}, 
    			{0,3,3, 0+4}, {0,3,6, 0+4}, 
    			// Right trim
    			{9,5,3, 3}, {9,5,4, 1+4}, {9,5,5, 2}, 
    			{9,4,2, 3}, {9,4,6, 2}, 
    			{9,3,2, 1+4}, {9,3,6, 1+4}, 
    			// Front trim
    			{6,4,1, 0}, {7,4,1, 3+4}, {8,4,1, 1}, 
    			{6,3,1, 3+4}, {8,3,1, 3+4}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			// Left crossbeam
    			{0,3,4, 0,4,5}, {0,3,2, 0,3,2}, 
    			// Right crossbeam
    			{9,4,3, 9,4,3}, {9,4,5, 9,4,5}, 
    			{9,3,3, 9,3,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
    			// Corners
        		{0,4,7}, {9,4,7}, 
        		{9,4,1}, 
        		// Above door
        		{7,5,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{1,4,6, 8,4,6, 2}, 
        		{1,5,5, 8,5,5, 2}, 
        		{1,5,4, 4,5,4, 3}, 
        		{1,4,3, 4,4,3, 3}, {5,5,3, 8,5,3, 3}, 
        		{1,3,2, 4,3,2, 3}, {6,4,2, 6,4,2, 0}, {8,4,2, 8,4,2, 1}, 
        		{5,3,1, 5,3,2, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{5,5,4, 8,5,4}, 
            	// Above door frame
            	{5,4,3, 8,4,3}, 
            	// Door awning
            	{7,4,2, 7,4,2}, 
            	// Floor
            	{2,0,4, 7,0,5}, {7,0,3, 7,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Bottom wood slab
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Awning
            	{1,3,1, 4,3,1}, 
            	{1,3,0, 5,3,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{8, 2, 4}, {6, 2, 6}, {3, 2, 6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{7,0,1, 7,0,1, 3},
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,0,0, 1,2,0}, {5,0,0, 5,2,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
        		{6,0,1}, {8,0,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
                this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{6,1,1, -1}, {8,1,1, -1}, 
            	{7,3,3, 0}, 
            	{2,3,4, 1}, {2,3,5, 1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Stripped Log (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,0,3, 1,3,3}, {1,0,6, 1,3,6}, 
            	{8,0,2, 8,3,2}, {8,0,6, 8,3,6}, 
            	{6,0,2, 6,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,4,4, 1,4,5}, {8,4,3, 8,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Smooth stone
        	blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block smoothStoneBlock = (Block)blockObject[0]; int smoothStoneMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, smoothStoneBlock, smoothStoneMeta, 2, 1, 4, structureBB);
            
        	
            // Cauldron
        	for (int[] uvwuvw : new int[][]{
        		{2,0,2, 4,0,2}, 
        		{2,1,5, 2,1,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.cauldron, 3, Blocks.cauldron, 3, false);	
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{7,1,2, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 7;
        	int chestV = 1;
        	int chestW = 5;
        	int chestO = 3;
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_TANNERY);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
        	
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{7, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3+random.nextInt(4);
            	int v = 1;
            	int w = 4+random.nextInt(2);
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 4, 2, 0);
    			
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
        protected int getVillagerType (int number) {return 4;}
    }
    
    
    
    // --- Shrine --- //
    // designed by AstroTibs
    
    public static class GroveTemple1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFF",
        		"F       F",
        		"F FFFFF F",
        		"F FFFFF F",
        		"F FFFFF F",
        		"F FFFFF F",
        		"F FFFFF F",
        		"F   P   F",
        		"FFFFPFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 3;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveTemple1() {}

        public GroveTemple1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveTemple1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveTemple1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			{2,0,2, 6,0,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,5,5, 4,5,5}, 
            	{4,2,5, 4,3,5}, 
            	{3,1,6, 5,2,6}, 
            	{2,1,4, 6,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			{2,1,6, 2,3,6}, {6,1,6, 6,3,6}, 
            	{3,2,5, 3,5,5}, {5,2,5, 5,5,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,3,6, 5,3,6}, 
            	{4,4,5, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{4,1,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Outside perimeter
        		{0,1,8, 8,1,8}, 
        		{0,1,1, 0,1,7}, {8,1,1, 8,1,7}, 
        		{0,1,0, 3,1,0}, {5,1,0, 8,1,0}, 
        		// Front torii
        		{2,4,2, 6,4,2}, 
        		{3,1,2, 3,3,2}, {5,1,2, 5,3,2}, 
        		// Misc
        		{4,5,4, 4,5,4}, // Bell holder
        		{2,4,6, 2,4,6}, {6,4,6, 6,4,6}, 
        		{2,2,4, 2,2,5}, {6,2,4, 6,2,5}, 
        		{2,1,3, 3,1,3}, {5,1,3, 6,1,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	
        	
        	// Wind Bell
    		blockObject = ModObjects.chooseModLanternBlock(true);
    		Block suzuBlock = (Block)blockObject[0];
    		int suzuMeta = (Integer)blockObject[1];
    		
        	Block suzuSupportBlock = biomeFenceBlock;
        	int suzuSupportMeta = biomeFenceMeta;
        	
        	for (int[] uvwoh : new int[][]{ // u,v,w, orientation
        		// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{4,4,4, 2, 1},
           		})
        	{
        		// Check if Suzu exists
        		blockObject = ModObjects.chooseModWindBellObject(uvwoh[3], this.coordBaseMode);
            	if (blockObject!=null)
                {
            		suzuBlock = (Block)blockObject[0];
            		suzuMeta = (Integer)blockObject[1];
            		
            		// If this is a Sakura wind bell, change the support to a stripped log
            		if (suzuBlock==Block.getBlockFromName("sakura:windbell"))
            		{
                    	suzuSupportBlock = biomeStrippedLogVerticBlock;
                    	suzuSupportMeta = biomeStrippedLogVerticMeta;
            		}
                }
            	else
            	{
            		// Check if Bells exists
            		blockObject = ModObjects.chooseModBellObject(uvwoh[3], this.coordBaseMode, uvwoh[4]==1);
                	if (blockObject!=null)
                    {
                		suzuBlock = (Block)blockObject[0];
                		suzuMeta = (Integer)blockObject[1];
                    }
            	}
        		
            	// Support post
            	this.placeBlockAtCurrentPosition(world, suzuSupportBlock, suzuSupportMeta, uvwoh[0], uvwoh[1]+1, uvwoh[2], structureBB);
            	// Bell
            	this.placeBlockAtCurrentPosition(world, suzuBlock, suzuMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
            }
    		
    					
    		// Brewing stand
    		for (int[] uvw : new int[][]{
    			{4,2,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, ModObjects.chooseModBrewingStandBlock(), 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
    		
        	
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{2,3,4, -1}, {6,3,4, -1}, 
            	// Front
            	{3,2,0, -1}, {5,2,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	FunctionsVN.BlockMetaPair groveRoofBlockMetaPair = grs.getBlock();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			// Back trim
    			{2,5,6, 2}, {6,5,6, 2},
    			{3,6,5, 2}, {5,6,5, 2}, 
    			{3,6,3, 3}, {5,6,3, 3}, 
    			{2,5,2, 3}, {6,5,2, 3}, 
    			})
    		{
        		this.placeBlockAtCurrentPosition(world, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Nether Brick Blocks
        	for(int[] uvwuvw : new int[][]{
        		{4,6,4, 4,7,4}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), groveRoofBlockMetaPair.getBlock(), groveRoofBlockMetaPair.getMeta(), false);	
    		}
    		
        	
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{1,5,7}, {7,5,7}, 
    			{1,5,1}, {7,5,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			{2,5,7, 6,5,7}, 
    			{1,5,2, 1,5,6}, {7,5,2, 7,5,6}, 
    			{2,5,1, 6,5,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Entrance
        		{4,1,3, 4,1,3, 3}, 
        		// Roof
        		{4,6,5, 4,6,5, 2}, 
        		{3,6,4, 3,6,4, 0}, {5,6,4, 5,6,4, 1}, 
        		{4,6,3, 4,6,3, 3}, 
        		
        		{3,5,6, 5,5,6, 2}, 
        		{2,5,3, 2,5,5, 0}, {6,5,3, 6,5,5, 1}, 
        		{3,5,2, 5,5,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{4,2,3}, 
            		{4,2,2}, 
            		{4,1,1}, 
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
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 2, 1, 0); // Cleric
    			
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
        protected int getVillagerType (int number) {return 2;}
    }
    
    
    
    // --- Temple --- //
    // designed by AstroTibs
    
    public static class GroveTemple2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"         ",
        		" FFFFFFF ",
        		" FFFFFFF ",
        		" FFFFFFF ",
        		" FFFFFFF ",
        		" FFFFFFF ",
        		"  FFFFF  ",
        		"   FFF   ",
        		"   PPP   ",
        		"   FFF   ",
        		"   FFF   ",
        		"   FFF   ",
        		"   PPP   ",
        		"  FPPPF  ",
        		"   PPP   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveTemple2() {}

        public GroveTemple2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveTemple2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveTemple2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
        	
        	// Torii arches
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
	    	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int[] uvwo : new int[][]{ // Orientation - 0:along, 1:across
        		{4,1,1, 1}, 
           		})
        	{
        		boolean isAcross = uvwo[3]%2==1;
        		
        		// Symmetric parts
        		for(int offset : new int[]
                	{-2, 2} 
                	)
                {
//        			// Stone Brick
//        			this.placeBlockAtCurrentPosition(world, biomeStoneBrickBlock, biomeStoneBrickMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
//                	this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvwo[0], uvwo[1], uvwo[2]});
        			
        			// Log (Vertical)
        			this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvwo[0]+(isAcross ? offset : 0), uvwo[1], uvwo[2]+(!isAcross ? offset : 0), structureBB);
        			
        			// Stripped Log (Vertical)
        			this.fillWithMetadataBlocks(world, structureBB, 
        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+1, uvwo[2]+(!isAcross ? offset : 0), 
        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset : 0), 
        					biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
        			
        			// Wood slab (lower)
        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
        					uvwo[0]+(isAcross ? offset-1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset-1 : 0),
        					structureBB);
        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
        					uvwo[0]+(isAcross ? offset+1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset+1 : 0),
        					structureBB);
        			
        			// Lantern (Hanging)
        			this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, 
        					uvwo[0]+(isAcross ? offset*3/2 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? offset*3/2 : 0),
        					structureBB);
                }
        		
    			// Logs (Horizontal)
        		Block biomeLogHorizBlock = isAcross ? biomeLogHorAcrossBlock : biomeLogHorAlongBlock;
        		int biomeLogHorizMeta = isAcross ? biomeLogHorAcrossMeta : biomeLogHorAlongMeta;
    			this.fillWithMetadataBlocks(world, structureBB, 
    					uvwo[0]+(isAcross ? -4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ? -4 : 0), 
    					uvwo[0]+(isAcross ?  4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ?  4 : 0), 
    					biomeLogHorizBlock, biomeLogHorizMeta, biomeLogHorizBlock, biomeLogHorizMeta, 
    					false);
    			
    			// Fence
    			this.fillWithMetadataBlocks(world, structureBB, 
    					uvwo[0]+(isAcross ? -1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? -1 : 0), 
    					uvwo[0]+(isAcross ?  1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ?  1 : 0), 
    					biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, 
    					false);
    			
    			// Central stripped log (vertical)
    			this.placeBlockAtCurrentPosition(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvwo[0], uvwo[1]+4, uvwo[2], structureBB);
            }
            
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Building foundation
    			{1,1,9, 7,1,13}, 
    			{2,1,8, 6,1,8}, 
    			// Brewing stand base
    			{4,3,12, 4,3,12}, 
    			// Lanterned walkway
    			{3,1,4, 5,1,4}, 
    			// Under the torii gates
    			{2,0,1, 2,0,1}, {6,0,1, 6,0,1}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
    		
    		
    		// Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
    			// Interior
    			{3,3,12}, {5,3,12}, 
    			// Front path
    			{3,2,4}, {5,2,4}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			this.coordsCobblestoneWall  = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
    		}
        	
        	
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		{3,1,7, 5,1,7, 3}, 
        		{3,1,5, 5,1,5, 2}, 
        		{3,1,3, 5,1,3, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Fence
            for(int[] uvwuvw : new int[][]{
            	// Building
            	{1,6,11, 1,6,12}, {7,6,11, 7,6,12}, 
            	{1,3,9, 2,3,9}, {6,3,9, 7,3,9}, 
            	{3,2,8, 3,5,8}, {4,5,8, 4,5,8}, {5,2,8, 5,5,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
			
			
			// Torches
			for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
				{1,4,9, -1}, {7,4,9, -1}, 
				}) {
				this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
			}
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		// Building interior
        		{3,4,12}, {5,4,12}, 
        		// Front walkway
        		{3,3,4}, {5,3,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
    		
    		// Stripped logs (Vertical)
    		for (int[] uvwuvw : new int[][]{
    			{1,2,13, 1,6,13}, {4,2,13, 4,6,13}, {7,2,13, 7,6,13}, 
    			{1,2,10, 1,6,10}, {3,2,10, 3,6,10}, {5,2,10, 5,6,10}, {7,2,10, 7,6,10}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
    		
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{4,5,10}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{1,7,11, 7,7,12}, 
            	// Back wall
            	{2,3,13, 3,6,13}, {5,3,13, 6,6,13}, 
            	// Left wall
            	{1,3,11, 1,5,12}, 
            	// Right wall
            	{7,3,11, 7,5,12}, 
            	// Front wall
            	{2,5,10, 2,6,10}, {4,6,10, 4,6,10}, {6,5,10, 6,6,10}, 
            	{2,3,10, 2,3,10}, {6,3,10, 6,3,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		{2,4,10}, {6,4,10}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{1,7,13, 7,7,13, 2}, 
//        		{1,8,12, 7,8,12, 2}, 
//        		{1,8,11, 7,8,11, 3}, 
        		{1,7,10, 7,7,10, 3}, 
        		// Front steps
        		{3,2,9, 3,2,9, 1}, {4,2,9, 4,2,9, 3}, {5,2,9, 5,2,9, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Back trim
        		{1,6,14, 1,6,14, 2+4}, {2,6,14, 6,6,14, 2}, {7,6,14, 7,6,14, 2+4}, 
        		// Roof spine
        		{0,8,12, 8,8,12, 2}, 
        		{0,8,11, 8,8,11, 3}, 
        		// Side trim
        		{0,7,13, 0,7,13, 2}, {8,7,13, 8,7,13, 2}, 
        		{0,7,12, 0,7,12, 3+4}, {8,7,12, 8,7,12, 3+4}, 
        		{0,7,11, 0,7,11, 2+4}, {8,7,11, 8,7,11, 2+4}, 
        		{0,7,10, 0,7,10, 3}, {8,7,10, 8,7,10, 3}, 
        		
        		{0,6,13, 0,6,13, 0+4}, {8,6,13, 8,6,13, 1+4}, 
        		{0,6,10, 0,6,10, 0+4}, {8,6,10, 8,6,10, 1+4}, 
        		// Front trim
        		{1,6,9, 1,6,9, 3+4}, {2,6,9, 6,6,9, 3}, {7,6,9, 7,6,9, 3+4}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
    			{0,6,14}, {8,6,14}, 
    			{0,6,9}, {8,6,9}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for(int[] uvwuvw : new int[][]{
    			{2,6,8, 6,6,8},
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), false);	
    		}
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,2,13, 3,2,13}, {5,2,13, 6,2,13}, 
            	{1,2,11, 7,2,12}, 
            	{2,2,10, 2,2,10}, {4,2,10, 4,2,10}, {6,2,10, 6,2,10}, 
            	// Front porch
            	{1,2,9, 2,2,9}, {6,2,9, 7,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
    		
    					
    		// Brewing stand
    		for (int[] uvw : new int[][]{
    			{4,4,12}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, ModObjects.chooseModBrewingStandBlock(), 0, uvw[0], uvw[1], uvw[2], structureBB);
    		}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	{4,3,10, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int[][] villager_pos = new int[][] {
            		{2,3,12},                               {6,3,12}, 
            		{2,3,11}, {3,3,11}, {4,3,11}, {5,3,11}, {6,3,11}, 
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
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 2, 1, 0); // Cleric
    			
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
        protected int getVillagerType (int number) {return 2;}
    }
    
    
    
    // --- Tool Smithy --- //
    
    public static class GroveToolSmith1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"            ",
        		" FFFFFFFFFF ",
        		" FFFFFFFFFF ",
        		" FFFFFFFFFF ",
        		" FFFFFFFFFF ",
        		"       FFFF ",
        		"       FFFF ",
        		"        FF  ",
        		"        PP  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveToolSmith1() {}

        public GroveToolSmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveToolSmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveToolSmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Posts out front
            	{1,0,4, 10,0,7}, 
            	{7,0,2, 10,0,3}, 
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
            	{1,0,7, 1,3,7}, {10,0,7, 10,3,7}, 
            	{1,0,4, 1,3,4}, {7,0,4, 7,3,4}, 
            	{7,0,2, 7,3,2}, {10,0,2, 10,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
            	// Back
    			{2,3,7, 9,3,7}, 
    			{2,2,7, 2,2,7}, {9,2,7, 9,2,7}, 
    			{2,1,7, 9,1,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Table
            	{2,1,5, 2,1,5}, 
            	// Top of left wall
            	{10,4,5, 10,4,6}, 
            	// Top of entry
            	{8,4,2, 9,4,3}, 
            	// Top of left wall
            	{1,4,5, 1,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{3,2,7}, {5,2,7}, {6,2,7}, {8,2,7}, 
            	{3,2,4}, {5,2,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Torches
        	for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Side
            	{0,2,4, 3}, {0,2,7, 3}, 
            	// Entrance
            	{7,2,1, 2}, {10,2,1, 2}, 
            	// Interior
            	{4,3,6, 2}, {7,3,6, 2}, 
            	{8,4,4, 0}, {9,4,4, 0}, 
            	}) 
        	{
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
    		
    		// Stained Terracotta, part 2
//        	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			// Left
    			{1,1,5, 1,3,6}, 
    			// Right
            	{10,1,3, 10,3,6}, 
            	// Front
            	{2,3,4, 6,3,4}, 
            	{2,2,4, 2,2,4}, {6,2,4, 6,2,4}, 
            	{2,1,4, 6,1,4}, 
            	
            	{7,1,3, 7,3,3}, 
            	{8,3,2, 9,3,2}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Windows
            for (int[] uvw : new int[][]{
            	{4,2,4}, {4,2,7}, {7,2,7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front roof
        		{1,4,7, 10,4,7, 2}, 
        		{1,4,4, 7,4,4, 3}, {10,4,4, 10,4,4, 3}, 
        		{7,4,2, 7,4,3, 0}, {10,4,2, 10,4,3, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left trim
    			{0,4,7, 0,4,7, 2}, {0,4,6, 0,4,6, 3+4}, {0,4,5, 0,4,5, 2+4}, {0,4,4, 0,4,4, 3}, 
    			{0,3,7, 0,3,7, 0+4}, {0,3,4, 0,3,4, 0+4}, 
    			
        		// Right trim
    			{11,4,4, 11,4,4, 3}, {11,4,5, 11,4,5, 2+4}, {11,4,6, 11,4,6, 3+4}, {11,4,7, 11,4,7, 2}, 
    			{11,3,2, 11,3,2, 1+4}, {11,3,3, 11,3,3, 1}, {11,3,4, 11,3,4, 2+4}, {11,3,7, 11,3,7, 1+4}, 
        		
    			// Front trim
    			{1,3,3, 2,3,3, 3+4}, {3,3,3, 5,3,3, 3}, {6,3,3, 6,3,3, 0}, {6,3,2, 6,3,2, 0+4}, 
    			
    			{7,4,1, 7,4,1, 0}, {8,4,1, 8,4,1, 1+4}, {9,4,1, 9,4,1, 0+4}, {10,4,1, 10,4,1, 1}, 
    			{7,3,1, 7,3,1, 3+4}, {10,3,1, 10,3,1, 3+4}, 
    			
        		// Rear trim
    			{1,3,8, 2,3,8, 2+4}, {3,3,8, 8,3,8, 2}, {9,3,8, 10,3,8, 2+4}, 
    			
    			// Ceiling spine
    			{0,5,6, 11,5,6, 2}, 
    			{0,5,5, 7,5,5, 3}, {10,5,5, 11,5,5, 3}, 
    			{8,5,1, 8,5,5, 0}, {9,5,1, 9,5,5, 1}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
    			{0,4,8},                   {11,4,8}, 
    			{0,4,3}, {6,4,1}, {6,4,1}, {11,4,1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front steps
        		{8,0,1, 9,0,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Smithing table
        	blockObject = ModObjects.chooseModSmithingTable(this.materialType.woodMeta); Block smithingTableBlock = (Block) blockObject[0]; int smithingTableMeta = (Integer) blockObject[1];
        	for (int[] uvw : new int[][]{
        		{2,1,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, smithingTableBlock, smithingTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{8,1,2, 2, 1, 1}, {9,1,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3 + random.nextInt(9);
            	int v = 1;
            	int w = 5 + random.nextInt(2);
            	
            	// Put in the section by the door
            	if (u > 9)
            	{
            		u-=2; w-=2;
            	}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 3, 3, 0);
            	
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
        protected int getVillagerType (int number) {return 3;}
    }
    
    
    
    // --- Weapon Smithy --- //
    
    public static class GroveWeaponsmith1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"           ",
        		"FFFFFFFFFF ",
        		"FFFFFFFFFF ",
        		"FFFFFFFFFF ",
        		"FFFFFFFFFF ",
        		"FFFFFFFFFF ",
        		"FFFFFFFFFF ",
        		"FFFFFFFFFF ",
        		" FFF       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 6;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveWeaponsmith1() {}

        public GroveWeaponsmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static GroveWeaponsmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveWeaponsmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{0,0,1, 5,0,7}, {6,0,2, 6,0,6}, {7,0,2, 8,0,7}, {9,0,2, 9,0,6}, {7,0,1, 8,0,1}, 
            	// Back wall
            	{0,1,7, 5,1,7}, {0,2,7, 2,2,7}, {0,3,7, 5,3,7}, 
            	// Ceiling
            	{0,4,1, 5,4,5}, {0,4,7, 5,4,7}, {0,4,6, 0,4,6}, {3,4,6, 5,4,6}, {6,4,2, 8,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Cobblestone - not modifiable
            for(int[] uvwuvw : new int[][]{
            	// Basin
            	{0,1,5, 0,1,6}, {0,3,5, 2,3,6}, {1,1,5, 2,1,5}, {3,1,4, 3,1,6}, {4,1,4, 4,3,4}, {3,2,5, 3,3,6}, 
            	// Chimney
            	{1,4,6, 2,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.cobblestone, 0, Blocks.cobblestone, 0, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(Blocks.cobblestone, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Chimney
            for (int[] uvw : new int[][]{
            	{1,6,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.cobblestone_wall, 0, uvw[0], uvw[1], uvw[2], structureBB);
                this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(Blocks.cobblestone_wall, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvw);
            }
            
            
            // Smooth stone roof trim
            for(int[] uvwuvw : new int[][]{
            	{0,5,1, 4,5,1}, 
            	{0,5,2, 0,5,6}, 
            	{0,5,7, 4,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stone_slab, 0, Blocks.stone_slab, 0, false);
            }
            
            
            // Lava basin
            this.fillWithMetadataBlocks(world, structureBB, 1, 2, 5, 2, 2, 6, Blocks.air, 0, Blocks.air, 0, false);
            this.fillWithMetadataBlocks(world, structureBB, 1, 1, 6, 2, 1, 6, Blocks.lava, 0, Blocks.lava, 0, false);
            this.fillWithMetadataBlocks(world, structureBB, 0, 2, 5, 0, 2, 6, Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
    		

    		// White Concrete, or Stained Terracotta for any other color
        	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = GeneralConfig.useVillageColors ? townColor : 0; // White
    		Object[] tryConcrete = ModObjects.chooseModConcrete(GeneralConfig.useVillageColors ? townColor : 0); // White
        	if (concreteMeta==0 && tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			{6,3,2, 6,3,2}, {6,1,3, 6,3,3}, 
            	{7,1,1, 8,3,1}, {7,5,1, 8,6,1}, 
            	{7,1,7, 8,3,7}, {7,5,7, 8,6,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5,2,3, 3}, 
            	{1,2,8, 0}, 
            	{8,2,6, 2}, 
            	{3,5,4, -1}, 
            	// Placed in the attic to prevent mob spawning
            	{7,5,4, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
    		
    		
    		// Stained Terracotta, part 2
//        	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
    		for(int[] uvwuvw : new int[][]{
    			{6,5,2, 6,5,6}, {9,5,2, 9,5,6}, 
            	{9,3,2, 9,3,6}, 
            	{9,2,2, 9,2,2}, {9,2,4, 9,2,4}, {9,2,6, 9,2,6}, 
            	{9,1,2, 9,1,6}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);	
    		}
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
            	// Table
            	{8,1,6, 8,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
                {10,2,4, 1}, 
                })
            {
                this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,1,4, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }     
        	
            
        	// Stripped Log (Vertical)
            BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
            Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{6,0,1, 6,5,1}, {9,0,1, 9,5,1}, 
            	{6,0,7, 6,5,7}, {9,0,7, 9,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{9,4,2, 9,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvw : new int[][]{
            	{3,2,7}, {5,2,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	{7,4,1}, {8,4,1}, 
            	{7,4,7}, {8,4,7}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,1, 0,3,1}, {4,1,1, 4,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // Windows
            for (int[] uvw : new int[][]{
            	{4,2,7}, {9,2,3}, {9,2,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{6,6,1, 6,6,7, 0}, 
        		{9,6,1, 9,6,7, 1}, 
        		// Chairs
        		{7,1,6, 7,1,6, 3}, {8,1,5, 8,1,5, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
        	
        	// Generate set of roof blocks to be used in this structure
        	FunctionsVN.GroveRoofSet grs = ModObjects.chooseGroveRoofBlockSet();
        	Block groveRoofStairsBlock = grs.getStair();
        	FunctionsVN.BlockMetaPair groveRoofSlabUpperBlockMetaPair = grs.getUpperSlab();
        	FunctionsVN.BlockMetaPair groveRoofSlabLowerBlockMetaPair = grs.getLowerSlab();
    		
    		
    		// Nether Brick Stairs
    		for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Left trim
    			{5,5,1, 5,5,7, 0}, 
        		
        		// Right trim
    			{10,5,6, 10,5,7, 1+4}, 
    			{10,5,3, 10,5,5, 1}, 
    			{10,5,1, 10,5,2, 1+4}, 
    			
    			// Front trim
    			{6,6,0, 6,6,0, 0}, {7,6,0, 7,6,0, 1+4}, {8,6,0, 8,6,0, 0+4}, {9,6,0, 9,6,0, 1}, 
    			{6,5,0, 6,5,0, 3+4}, {9,5,0, 9,5,0, 3+4}, 
    			
        		// Rear trim
    			{6,6,8, 6,6,8, 0}, {7,6,8, 7,6,8, 1+4}, {8,6,8, 8,6,8, 0+4}, {9,6,8, 9,6,8, 1}, 
    			{6,5,8, 6,5,8, 2+4}, {9,5,8, 9,5,8, 2+4}, 
    			
    			// Roof trim
    			{7,7,0, 7,7,8, 0}, {8,7,0, 8,7,8, 1}, 
    			})
    		{
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, groveRoofStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
    		}
    		
    		
    		// Nether Brick Slab (upper) - not biome modified
    		for (int[] uvw : new int[][]{
        		{5,5,8}, 
        		{5,5,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabUpperBlockMetaPair.getBlock(), groveRoofSlabUpperBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
    		
    		// Nether Brick Slab (lower) - not biome modified
    		for (int[] uvw : new int[][]{
        		{10,6,8}, 
        		{10,6,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, groveRoofSlabLowerBlockMetaPair.getBlock(), groveRoofSlabLowerBlockMetaPair.getMeta(), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Table
            for (int[] uvwuvwo : new int[][]{
        		{7,1,5, -2},
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
        	
        	
            // Stone stairs
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front steps
        		{1,0,0, 3,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], Blocks.stone_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, Blocks.stone_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(Blocks.stone_stairs, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Grindstone
        	for (int[] uvwoh : new int[][]{
        		{1,1,2, 2, 0}, // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		})
            {
        		// Generate the blockObject here so that we have the correct meta on hand
        		blockObject = ModObjects.chooseModGrindstone(uvwoh[3], this.coordBaseMode, uvwoh[4]==1); Block biomeGrindstoneBlock = (Block)blockObject[0]; int biomeGrindstoneMeta = (Integer)blockObject[1];
            	
        		this.placeBlockAtCurrentPosition(world, biomeGrindstoneBlock, biomeGrindstoneMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{
            	{3,2,4, 2}, 
            	{3,3,4, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 4;
        	int chestV = 1;
        	int chestW = 6;
        	int chestO = 1;
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestGenHooks.VILLAGE_BLACKSMITH);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{6,1,2, 3, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{1, GROUND_LEVEL, -1}, 
        		{2, GROUND_LEVEL, -1}, 
        		{3, GROUND_LEVEL, -1}, 
           		})
        	{
            	int pathU = uvw[0]; int pathV = uvw[1]; int pathW = uvw[2];
                
                // Clear above and set foundation below
                this.clearCurrentPositionBlocksUpwards(world, pathU, pathV, pathW, structureBB);
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, pathU, pathV-2, pathW, structureBB);
            	// Top is grass which is converted to path
            	if (world.isAirBlock(this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW)))
            	{
            		this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, pathU, pathV-1, pathW, structureBB);
            	}
            	StructureVillageVN.setPathSpecificBlock(world, this.materialType, this.biome, this.disallowModSubs, this.getXWithOffset(pathU, pathW), this.getYWithOffset(pathV-1), this.getZWithOffset(pathU, pathW), false);
            }
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u;
            	int v = 1;
            	int w;
            	
            	if (random.nextInt(14)<8)
            	{ // Outside
            		u = 2 + random.nextInt(4);
            		w = 2 + random.nextInt(2);
            	}
            	else
            	{ // Inside
            		u = 7 + random.nextInt(2);
            		w = 2 + random.nextInt(3);
            	}
            	
            	// Put in the section by the door
            	if (u > 9)
            	{
            		u-=2; w-=2;
            	}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 3, 2, 0);
            	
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
        protected int getVillagerType (int number) {return 3;}
    }
    
    
    // --- Torii Arch --- //
    // designed by AstroTibs, THASSELHOFF, and Dakotah2468
    // Removed because it breaks too often
    
//    public static class GroveRoadAccent extends StructureVillageVN.VNComponent
//    {
////    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
////    	private static final String[] foundationPattern = new String[]{
////				"   ",
////				"   ",
////				"   ",
////				"PPP",
////				"PPP",
////				"PPP",
////				"   ",
////				"   ",
////				"   ",
////    	};
//    	// Here are values to assign to the bounding box
//    	public static final int STRUCTURE_WIDTH = 1;//foundationPattern[0].length();
//    	public static final int STRUCTURE_DEPTH = 3;//foundationPattern.length;
//    	public static final int STRUCTURE_HEIGHT = 7;
//    	// Values for lining things up
//    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
//    	private static final int W_OFFSET = -6; // How much to shift the bounding box to ensure it is positioned onto the road
//    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
//    	private static final int INCREASE_MIN_U = 0;
//    	private static final int DECREASE_MAX_U = 0;
//    	private static final int INCREASE_MIN_W = -Reference.STREET_WIDTH-1;
//    	private static final int DECREASE_MAX_W = STRUCTURE_DEPTH-1;
//        
////    	private int averageGroundLevel = -1;
////    	private int otherSideOffset = 0; // Vertical offset of the other side of the road
////    	// Range of U values to check the height of the opposite side
////    	private static final int OTHERSIDE_MIN_U = 0;
////    	private static final int OTHERSIDE_MAX_U = 0;
//    	
//        public GroveRoadAccent() {}
//
//        public GroveRoadAccent(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
//        {
//    		super();
//    		this.coordBaseMode = coordBaseMode;
//    		this.boundingBox = boundingBox;
//            this.isDecoration = true;
//    		
//    		// Offset the bounding box to position it onto the street
//    		this.boundingBox.offset(
//    				this.coordBaseMode==1 ? -W_OFFSET : this.coordBaseMode==3 ? W_OFFSET : 0,
//    				0,
//    				this.coordBaseMode==0 ? W_OFFSET : this.coordBaseMode==2 ? -W_OFFSET: 0);
//    		
//    		// Additional stuff to be used in the construction
//            this.ascertainVillageStatsFromStartPiece(start);
//        }
//        
//        public static GroveRoadAccent buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
//        {
//			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 
//					0, 0, 0, 
//					STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH+W_OFFSET, 
//					coordBaseMode);
//			
//			// Bounding box on the other side of the road
//			StructureBoundingBox structureBBOtherSide = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 
//					0, -16, -Reference.STREET_WIDTH-1-STRUCTURE_DEPTH-W_OFFSET, 
//					STRUCTURE_WIDTH, STRUCTURE_HEIGHT+16, -Reference.STREET_WIDTH-1, 
//					coordBaseMode);
//			
//			if (canVillageGoDeeper(structureboundingbox)
//            		&& StructureComponent.findIntersecting(pieces, structureboundingbox) == null
//            		&& StructureComponent.findIntersecting(pieces, structureBBOtherSide) == null)
//			{
//				LogHelper.info("Torii arch placed at " + x + " " + y + " " + z + " with horizIndex " + coordBaseMode);
//			}
//			
//            return canVillageGoDeeper(structureboundingbox)
//            		&& StructureComponent.findIntersecting(pieces, structureboundingbox) == null
//            		&& StructureComponent.findIntersecting(pieces, structureBBOtherSide) == null
//            		? new GroveRoadAccent(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
//        }
//        
//        
//        @Override
//        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
//        {
//			if (this.averageGroundLevel < 0)
//			{
//				this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
//						// Set the bounding box version as this bounding box but with Y going from 0 to 512
//						new StructureBoundingBox(
//								this.boundingBox.minX+(new int[]{INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U,INCREASE_MIN_W}[this.coordBaseMode]), this.boundingBox.minZ+(new int[]{INCREASE_MIN_W,INCREASE_MIN_U,DECREASE_MAX_W,INCREASE_MIN_U}[this.coordBaseMode]),
//								this.boundingBox.maxX-(new int[]{DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U,DECREASE_MAX_W}[this.coordBaseMode]), this.boundingBox.maxZ-(new int[]{DECREASE_MAX_W,DECREASE_MAX_U,INCREASE_MIN_W,DECREASE_MAX_U}[this.coordBaseMode])),
//						true, MEDIAN_BORDERS, this.coordBaseMode);
//				
//				if (this.averageGroundLevel < 0) {return true;} // Do not construct in a void
//				
//				this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.minY - GROUND_LEVEL, 0);
//			}
//        	
////        	// Determine the median ground level offset of the portion to be placed on the other side of the road
////        	ArrayList<Integer> otherSideRoadHeights = new ArrayList<Integer>();
////        	for (int i=OTHERSIDE_MIN_U; i<=OTHERSIDE_MAX_U; i++)
////        	{
////        		int aboveTopLevel = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(i, -Reference.STREET_WIDTH-1), this.getZWithOffset(i, -Reference.STREET_WIDTH-1));
////        		if (aboveTopLevel != -1) {otherSideRoadHeights.add(aboveTopLevel);}
////        	}
////        	if (FunctionsVN.medianIntArray(otherSideRoadHeights, true)>0) {this.otherSideOffset = FunctionsVN.medianIntArray(otherSideRoadHeights, true)-this.averageGroundLevel;}
//        	
//    		// In the event that this village construction is resuming after being unloaded
//    		// you may need to reestablish the village name/color/type info
//        	this.populateVillageFields(world);
//        	
//    		Object[] blockObject;
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
//    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
//    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
//    		// Establish top and filler blocks, substituting Grass and Dirt if they're null
//    		Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
//    		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
//        	
////        	// Clear space above
////        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
////            
////            // Follow the blueprint to set up the starting foundation
////        	BiomeGenBase thisStructureBiome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);
////            this.establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, this.materialType, this.disallowModSubs, this.biome,
////       				FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeTopBlock,
////					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeTopMeta,
////					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneBlock : biomeFillerBlock,
////					FunctionsVN.shouldUseCobblestoneFoundation(thisStructureBiome) ? biomeCobblestoneMeta : biomeFillerMeta);
//        	
//    		// Foundation
//    		
//    		
//    		// Cobblestone and foundation
//    		for(int[] uvw : new int[][]{
//    			// Under the torii gates
////    			{4,0,2+W_OFFSET}, {4,0,6+W_OFFSET}, 
//    			{4,0,2}, {4,0,6}, 
//    			})
//    		{
//    			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
//    			
//            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
//    			this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
//    		}
//        	
//        	
//        	// Torii arches
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
//			BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
//	    	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
//        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
//    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
//        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
//        	for (int[] uvwo : new int[][]{ // Orientation - 0:along, 1:across
////        		{4,1,4+W_OFFSET, 0}, 
//        		{4,1,4, 0}, 
//           		})
//        	{
//        		boolean isAcross = uvwo[3]%2==1;
//        		
//        		// Symmetric parts
//        		for(int offset : new int[]
//                	{-2, 2} 
//                	)
//                {
////        			// Stone Brick
////        			this.placeBlockAtCurrentPosition(world, biomeStoneBrickBlock, biomeStoneBrickMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
////                	this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {uvwo[0], uvwo[1], uvwo[2]});
//        			
//        			// Log (Vertical)
//        			this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uvwo[0]+(isAcross ? offset : 0), uvwo[1], uvwo[2]+(!isAcross ? offset : 0), structureBB);
//        			
//        			// Stripped Log (Vertical)
//        			this.fillWithMetadataBlocks(world, structureBB, 
//        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+1, uvwo[2]+(!isAcross ? offset : 0), 
//        					uvwo[0]+(isAcross ? offset : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset : 0), 
//        					biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
//        			
//        			// Wood slab (lower)
//        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
//        					uvwo[0]+(isAcross ? offset-1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset-1 : 0),
//        					structureBB);
//        			this.placeBlockAtCurrentPosition(world, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta, 
//        					uvwo[0]+(isAcross ? offset+1 : 0), uvwo[1]+4, uvwo[2]+(!isAcross ? offset+1 : 0),
//        					structureBB);
//        			
//        			// Lantern (Hanging)
//        			this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, 
//        					uvwo[0]+(isAcross ? offset*3/2 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? offset*3/2 : 0),
//        					structureBB);
//                }
//        		
//    			// Logs (Horizontal)
//        		Block biomeLogHorizBlock = isAcross ? biomeLogHorAcrossBlock : biomeLogHorAlongBlock;
//        		int biomeLogHorizMeta = isAcross ? biomeLogHorAcrossMeta : biomeLogHorAlongMeta;
//    			this.fillWithMetadataBlocks(world, structureBB, 
//    					uvwo[0]+(isAcross ? -4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ? -4 : 0), 
//    					uvwo[0]+(isAcross ?  4 : 0), uvwo[1]+5, uvwo[2]+(!isAcross ?  4 : 0), 
//    					biomeLogHorizBlock, biomeLogHorizMeta, biomeLogHorizBlock, biomeLogHorizMeta, 
//    					false);
//    			
//    			// Fence
//    			this.fillWithMetadataBlocks(world, structureBB, 
//    					uvwo[0]+(isAcross ? -1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ? -1 : 0), 
//    					uvwo[0]+(isAcross ?  1 : 0), uvwo[1]+3, uvwo[2]+(!isAcross ?  1 : 0), 
//    					biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, 
//    					false);
//    			
//    			// Central stripped log (vertical)
//    			this.placeBlockAtCurrentPosition(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvwo[0], uvwo[1]+4, uvwo[2], structureBB);
//            }
//            
//    		
//    		// Mossify
//    		this.mossify_low(world);
//            
//            // Clean items
//    		if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
//    		return true;
//        }
//        
//        /**
//         * Returns the villager type to spawn in this component, based on the number
//         * of villagers already spawned.
//         */
//        @Override
//        protected int getVillagerType (int number) {return 0;}
//    }
    
    
    
    // ------------------ //
    // --- Road Decor --- //
    // ------------------ //
    
    
    // --- Road Decor --- //
    
    public static class GroveStreetDecor1 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = 3;
    	public static final int STRUCTURE_DEPTH = 6;
    	public static final int STRUCTURE_HEIGHT = 4;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public GroveStreetDecor1() {}

        public GroveStreetDecor1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            this.isDecoration = true;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static GroveStreetDecor1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new GroveStreetDecor1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
        	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (this.biome!=null && this.biome.topBlock!=null) {biomeTopBlock=this.biome.topBlock; biomeTopMeta=this.biome.field_150604_aj;}
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
            
        	
            // Decor
        			
            int[][] decorUVW = new int[][]{
            	{1, 0, 1},
            };  
            
            for (int j=0; j<decorUVW.length; j++)
            {
            	// Get coordinates
            	int[] uvw = decorUVW[j];
            	
            	// Select a random distance from the path
            	// Set random seed
            	Random randomFromXYZ = new Random();
            	randomFromXYZ.setSeed(
    					world.getSeed() +
    					FunctionsVN.getUniqueLongForXYZ(
    							this.getXWithOffset(uvw[0], uvw[2]),
    							this.getYWithOffset(uvw[1]),
    							this.getZWithOffset(uvw[0], uvw[2]))
    							);
            	int decorDepth = (Integer) FunctionsVN.weightedRandom(
            			Reference.decorDistances,
            			Reference.groveDecorWeights, // Re-using this for Grove type
            			randomFromXYZ);
            	
            	uvw[2] = decorDepth;
            	
            	int decorHeightY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uvw[0], uvw[2]), this.getZWithOffset(uvw[0], uvw[2]))-this.getYWithOffset(0);
            	
            	// If the decor is ON the road, do a surround check to make sure it isn't sunken into the ground
            	if (decorDepth<0)
            	{
	            	int nonairSurrounding = 0;
	            	int decorY = this.getYWithOffset(decorHeightY);
	            	for (int i=0; i<8; i++)
	            	{
	            		int[][] surroundpos = new int[][]{
	            			{0,0},
	            			{0,1},
	            			{0,2},
	            			{1,2},
	            			{2,2},
	            			{2,1},
	            			{2,0},
	            			{1,0},
	            		};
	            		int u = surroundpos[i][0]; int w = surroundpos[i][0];
	            		int x = this.getXWithOffset(u, w);
	            		int z = this.getZWithOffset(u, w);
	            		if (world.getBlock(x, decorY, z)!=Blocks.air)
	            		{
	            			if (++nonairSurrounding >=4) {decorHeightY++; break;}
	            		}
	            	}
            	}
            	
            	this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], decorHeightY-2, uvw[2], structureBB);
            	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, uvw[0], decorHeightY-1, uvw[2], structureBB);
            	this.clearCurrentPositionBlocksUpwards(world, uvw[0], decorHeightY+1, uvw[2], structureBB);
            	
            	// Get ground level
            	if (this.decorHeightY.size()<(j+1))
            	{
            		// There are fewer stored ground levels than this decor number, so this is being generated for the first time.
            		// Add new ground level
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
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 4,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            	
            	// Grass base
            	if (!world.getBlock(
            			this.getXWithOffset(uvw[0], uvw[2]),
            			this.getYWithOffset(decorHeightY-1),
            			this.getZWithOffset(uvw[0], uvw[2])
            			).isNormalCube()
            			|| decorDepth < 0 // If it's in the center of the road, make sure the base is grass so it doesn't become path -> dirt
            			) {
            		this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uvw[0], decorHeightY-1, uvw[2], structureBB);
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
    
    
    // ------------------- //
    // --- Biome Decor --- //
    // ------------------- //
    
    public static enum DecorType
	{
		LAMP, 
		HANGING_LAMP,
		LANTERN_ON_POST,
		LANTERN_ON_TAPERING_POST,
		BARREL,
		CHERRY_TREE, 
		FLOWER_PATCH, 
		HAY_PILE, 
		NOTHING;
	}
    
	/**
	 * Returns a list of blocks and coordinates used to construct a decor piece
	 */
	public static ArrayList<BlueprintData> getRandomGroveDecorBlueprint(MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random, boolean allowPiles)
	{
		DecorType decor = (DecorType) FunctionsVN.weightedRandom(
    			new DecorType[] {
    			        DecorType.LAMP, 
    			        DecorType.HANGING_LAMP,
    			        DecorType.LANTERN_ON_POST,
    			        DecorType.LANTERN_ON_TAPERING_POST,
    			        DecorType.BARREL,
    			        DecorType.CHERRY_TREE, 
    			        DecorType.FLOWER_PATCH, 
    			        DecorType.HAY_PILE, 
    			        DecorType.NOTHING
    			        },
    			new double[] {
    					1, // Tall covered lamp on a fence by AstroTibs
    					1, // Hanging covered lamp by AstroTibs
                        1, // Lantern on cobblestone wall by AstroTibs
                        1, // Lantern on cobblestone wall on cobblestone block by AstroTibs
                        ModObjects.chooseModBarrelBlock()==null ? 0 : 1, // Barrel
    					1, // Cherry tree
    					1, // Grove flower patch
    					allowPiles ? 1 : 0, // Pile of hay
    					2  // Nothing
    					},
    			random);
		
		return getGroveDecorBlueprint(decor, materialType, disallowModSubs, biome, coordBaseMode, random);
	}
	public static ArrayList<BlueprintData> getGroveDecorBlueprint(DecorType decorType, MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random)
	{
		ArrayList<BlueprintData> blueprint = new ArrayList<BlueprintData>(); // The blueprint to export

		
		// Generate per-material blocks
		
		Object[] blockObject;
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, materialType, biome, disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (biome!=null && biome.topBlock!=null) {biomeTopBlock=biome.topBlock; biomeTopMeta=0;}
		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, materialType, biome, disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (biome!=null && biome.fillerBlock!=null) {biomeFillerBlock=biome.fillerBlock; biomeFillerMeta=0;}
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, materialType, biome, disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, materialType, biome, disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, materialType, biome, disallowModSubs); Block biomeWoodSlabLowerBlock = (Block)blockObject[0]; int biomeWoodSlabLowerMeta = (Integer)blockObject[1];
        blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, materialType, biome, disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
        
        // Barrel
        Block barrelBlock = ModObjects.chooseModBarrelBlock();
        boolean isChestType=(barrelBlock==null);
        if (isChestType) {barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, materialType, biome, disallowModSubs)[0];}
        
    	// For pile generation
    	List<int[]>[] pileUVWCoords;
    	
    	
        switch (decorType)
        {
    	case LAMP: // Tall covered lamp on a fence

            BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
            BlueprintData.addFillWithBlocks(blueprint, 0, 0, 0, 0, 2, 0, biomeFenceBlock, biomeFenceMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 3, 0, biomeSittingLanternBlock, biomeSittingLanternMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 4, 0, biomeWoodSlabLowerBlock, biomeWoodSlabLowerMeta);
            // Trap door enclosure
            // Left
            BlueprintData.addPlaceBlock(blueprint, -1, 3, 0, biomeTrapdoorBlock, coordBaseMode%2==0 ? 6 : 4);
            // Right
            BlueprintData.addPlaceBlock(blueprint, 1, 3, 0, biomeTrapdoorBlock, coordBaseMode%2==0 ? 7 : 5);
            // Front
            BlueprintData.addPlaceBlock(blueprint, 0, 3, -1, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[coordBaseMode]);
            // Back
            BlueprintData.addPlaceBlock(blueprint, 0, 3, 1, biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[coordBaseMode]);
            break;
            
    	case HANGING_LAMP: // Tall covered overhanging lamp

            BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
            BlueprintData.addFillWithBlocks(blueprint, 0, 0, 0, 0, 4, 0, biomeFenceBlock, biomeFenceMeta);
            BlueprintData.addFillWithBlocks(blueprint, 0, 4, -2, 0, 4, -1, biomeFenceBlock, biomeFenceMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 3, -2, biomeHangingLanternBlock, biomeHangingLanternMeta);
            // Trap door enclosure
            // Left
            BlueprintData.addPlaceBlock(blueprint, -1, 3, -2, biomeTrapdoorBlock, coordBaseMode%2==0 ? 6 : 4);
            // Right
            BlueprintData.addPlaceBlock(blueprint, 1, 3, -2, biomeTrapdoorBlock, coordBaseMode%2==0 ? 7 : 5);
            // Front
            BlueprintData.addPlaceBlock(blueprint, 0, 3, -3, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[coordBaseMode]);
            // Back
            BlueprintData.addPlaceBlock(blueprint, 0, 3, -1, biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[coordBaseMode]);
    		break;
    	
        case LANTERN_ON_POST: // Lamp on a cobblestone wall

            BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
            BlueprintData.addFillWithBlocks(blueprint, 0, 0, 0, 0, 1, 0, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 2, 0, biomeSittingLanternBlock, biomeSittingLanternMeta);
            break;
        
        case LANTERN_ON_TAPERING_POST: // Lamp on a cobblestone wall atop a cobblestone block

            BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 0, 0, biomeCobblestoneBlock, biomeCobblestoneMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 1, 0, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 2, 0, biomeSittingLanternBlock, biomeSittingLanternMeta);
            break;
    	
        case BARREL:
            BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
            BlueprintData.addPlaceBlock(blueprint, 0, 0, 0, barrelBlock, StructureVillageVN.chooseFurnaceMeta(isChestType?2:-1, coordBaseMode));
            break;
        
    	case CHERRY_TREE: // Cherry tree
    		break;
    		
    	case FLOWER_PATCH: // Flower patch
    		break;
    	
    	case HAY_PILE: // Hay pile
    		
    		pileUVWCoords = FunctionsVN.generatePileCoords(random);
    		// Make foundation
    		for (int[] foundationUVWCoord : pileUVWCoords[1])
    		{
    			BlueprintData.addFillBelowTo(blueprint, foundationUVWCoord[0], foundationUVWCoord[1], foundationUVWCoord[2], biomeFillerBlock, biomeFillerMeta);
    		}
    		// Make pile
    		for (int[] pileUVWCoord : pileUVWCoords[0])
    		{
    			BlueprintData.addPlaceBlockAtGroundLevel(blueprint, pileUVWCoord[0], pileUVWCoord[1], pileUVWCoord[2], Blocks.hay_block, random.nextInt(3)*4, new Block[] {Blocks.hay_block});
    		}
    		
    		break;
    	
    	case NOTHING: // Nothing
    		break;
        }
        
        // Return the decor blueprint
        return blueprint;
	}
}
