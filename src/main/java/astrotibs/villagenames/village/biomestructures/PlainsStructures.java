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
import astrotibs.villagenames.name.NameGenerator;
import astrotibs.villagenames.utility.BlockPos;
import astrotibs.villagenames.utility.CropAndSoilBlockstates;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.AnimalType;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSapling;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityHorse;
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

public class PlainsStructures
{
	// -------------------- //
    // --- Start Pieces --- //
	// -------------------- //
	
	// --- Fountain --- //
	
    public static class PlainsFountain01 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	" PPPPPPP ",
            	"PPPPPPPPP",
            	"PPFFFFFPP",
            	"PPFFFFFPP",
            	"PPFFFFFPP",
            	"PPFFFFFPP",
            	"PPFFFFFPP",
            	"PPPPPPPPP",
            	" PPPPPPP ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 4;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public PlainsFountain01() {}
    	
		@SuppressWarnings("rawtypes")
		public PlainsFountain01(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 3, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 3, 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 3, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 3, 1, this.getComponentType());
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
        				true, (byte)15, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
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
            
            
        	// Generate or otherwise obtain village name and banner and colors
        	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
        			this.getXWithOffset(4, 4),
        			this.getYWithOffset(2),
        			this.getZWithOffset(4, 4));
        	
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
        	
        	// Clear out area
        	this.fillWithAir(world, structureBB, 2, 1, 2, 6, 4, 6);
        	
        	// Basin bottom
        	for (int[] uvwuvw : new int[][]{
        		{2,0,3, 2,0,5}, 
        		{3,0,2, 5,0,6}, 
        		{6,0,3, 6,0,5}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
        	// Rim stuff, part 1
            if (GeneralConfig.useVillageColors)
            {
                // Under-torch GT
            	int metaBase = ((int)world.getSeed()%4+this.coordBaseMode)%4; // Procedural based on world seed and base mode
            	
            	BlockPos uvw = new BlockPos(2, 0, 2); // Starting position of the block cluster. Use lowest X, Z.
            	int metaCycle = (metaBase+Math.abs(this.getXWithOffset(uvw.getX(), uvw.getZ())%2 - (this.getZWithOffset(uvw.getX(), uvw.getZ())%2)*3) + uvw.getY())%4; // Procedural based on block X, Y, Z 
            	Object[] tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            	
            	if (tryGlazedTerracotta != null)
            	{
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            		
            		uvw = uvw.south(4); metaCycle = (metaCycle+1)%4;
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            		
            		uvw = uvw.west(4); metaCycle = (metaCycle+1)%4;
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            		
            		uvw = uvw.north(4); metaCycle = (metaCycle+1)%4;
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            	}
                else
                {
                	for (int[] uvw2 : new int[][]{
	                    	{2, 0, 2},
	                    	{2, 0, 6},
	                    	{6, 0, 2},
	                    	{6, 0, 6}
	                    })
                    {
                		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, townColor2, uvw2[0], uvw2[1], uvw2[2], structureBB);
                    }
                }
            }
            else
            {
            	// Basin rim
            	for (int[] uvwuvw : new int[][]{
            		{2,0,2, 2,0,2},
                	{2,0,6, 2,0,6},
                	{6,0,2, 6,0,2},
                	{6,0,6, 6,0,6}
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                    this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
                }
            }
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2, 1, 2, -1},
            	{2, 1, 6, -1},
            	{6, 1, 2, -1},
            	{6, 1, 6, -1},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            // Rim stuff, part 2
            if (GeneralConfig.useVillageColors)
            {
            	// Basin rim
            	Object[] tryConcrete = ModObjects.chooseModConcrete(townColor);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
            	
            	for (int[] uvwuvw : new int[][]{
            		{2,1,3, 2,1,5},
            		{6,1,3, 6,1,5}, 
            		{3,1,2, 5,1,2}, 
            		{3,1,6, 5,1,6}, 
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);
                }
            }
            else
            {
            	// Basin rim
            	for (int[] uvwuvw : new int[][]{
            		{2,1,3, 2,1,5},
            		{6,1,3, 6,1,5}, 
            		{3,1,2, 5,1,2}, 
            		{3,1,6, 5,1,6}, 
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                    this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
                }
            }
            
            // Spout
            if (GeneralConfig.useVillageColors)
            {
            	Object[] tryConcrete = ModObjects.chooseModConcrete(townColor2);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor2;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
            	
            	this.fillWithMetadataBlocks(world, structureBB, 4, 1, 4, 4, 2, 4, concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);
            }
            else
            {
            	this.fillWithMetadataBlocks(world, structureBB, 4, 1, 4, 4, 2, 4, biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {4, 1, 4, 4, 2, 4});
            }
            this.placeBlockAtCurrentPosition(world, Blocks.flowing_water, 0, 4, 3, 4, structureBB);

            
            
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 4;
    			int signYBB = 2;
    			int signZBB = 2;
                int signX = this.getXWithOffset(signXBB, signZBB);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(8, this.coordBaseMode, false), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX, signY, signZ, signContents);
            }
            
    		
    		
			// Banner    		
    		if (GeneralConfig.villageBanners)
    		{
        		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
        		if (testForBanner!=null)
    			{
        			int bannerXBB = 8;
        			int bannerZBB = 6;
        			int bannerYBB = 1;
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    // Place a cobblestone foundation
                    this.fillWithMetadataBlocks(world, structureBB, bannerXBB, bannerYBB-2, bannerZBB, bannerXBB, bannerYBB-1, bannerZBB, biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                    this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {bannerXBB, bannerYBB-2, bannerZBB, bannerXBB, bannerYBB-1, bannerZBB});
                    this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, bannerXBB, bannerYBB-3, bannerZBB, structureBB);
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(8, this.coordBaseMode, false), 2);
    				
            		// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, true);
    				
    				ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
    				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
    				
    				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
    		}
        	
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{6, 1, 1, -1, 0},
	        			{1, 1, 2, -1, 0},
	        			{1, 1, 7, -1, 0},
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
    
    
    
    // --- Well --- //
    
    public static class PlainsMeetingPoint1 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"    PPP   ",
            	" PPPPPPPP ",
            	" PFFFFFFP ",
            	"PPFFFFFFP ",
            	"PPFFFFFFPP",
            	"PPFFFFFFPP",
            	" PFFFFFFPP",
            	" PFFFFFFP ",
            	" PPPPPPPP ",
            	"   PPP    ",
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
    	
		public PlainsMeetingPoint1() {}
		
		@SuppressWarnings("rawtypes")
		public PlainsMeetingPoint1(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
        	StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode<=1? 3 : 4), this.boundingBox.maxY - 5, this.boundingBox.minZ - 1, 2, this.getComponentType());
        	// Eastward
        	StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.maxY - 5, this.boundingBox.minZ + (this.coordBaseMode<=1? 3 : 4), 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode<=1? 4 : 3), this.boundingBox.maxY - 5, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.maxY - 5, this.boundingBox.minZ + (this.coordBaseMode<=1? 4 : 3), 1, this.getComponentType());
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
        				true, (byte)15, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabBlock = (Block)blockObject[0]; int biomeCobblestoneSlabMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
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
            
        	// Generate or otherwise obtain village name and banner and colors
        	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
        			this.getXWithOffset(4, 4),
        			this.getYWithOffset(12),
        			this.getZWithOffset(4, 4));
        	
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
        	
            // The well gets filled completely with water first
			for (int[] uvwuvw : new int[][]{
        		{3,-3,3, 5,1,3},
        		{3,-3,4, 3,1,6}, 
        		{4,-3,6, 6,1,6}, 
        		{6,-3,3, 6,1,5}, 
        		// Corners
        		{3,2,3, 3,2,3},
        		{3,2,6, 3,2,6}, 
        		{6,2,3, 6,2,3}, 
        		{6,2,6, 6,2,6}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            this.fillWithBlocks(world, structureBB, 4, -2, 4, 5, 1, 5, Blocks.water, Blocks.water, false); // Water
            
            // Well rim
            if (GeneralConfig.wellSlabs && GeneralConfig.wellDecorations)
            {
            	for (int[] uvwuvw : new int[][]{
            		{4,2,3, 5,2,3},
            		{4,2,6, 5,2,6}, 
            		{3,2,4, 3,2,5}, 
            		{6,2,4, 6,2,5}, 
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneSlabBlock, biomeCobblestoneSlabMeta, biomeCobblestoneSlabBlock, biomeCobblestoneSlabMeta, false);
                    this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneSlabBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
                }
            }
            else
            {
            	for (int[] uvwuvw : new int[][]{
            		{4,2,3, 5,2,3},
            		{4,2,6, 5,2,6}, 
            		{3,2,4, 3,2,5}, 
            		{6,2,4, 6,2,5}, 
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                    this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
                }
            }
            
            // Well support posts
            for (int i : new int[]{3, 6})
            {
                for (int j : new int[]{3, 6})
                {
                	this.fillWithMetadataBlocks(world, structureBB, i, 3, j, i, 4, j, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
                }
            }
            
            // Roof of the well
            for (int[] uvwuvw : new int[][]{
        		{3,5,3, 6,5,3}, 
        		{3,5,4, 3,5,5}, 
        		{6,5,4, 6,5,5}, 
        		{3,5,6, 6,5,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            if (GeneralConfig.useVillageColors)
            {
            	int metaBase = ((int)world.getSeed()%4+this.coordBaseMode)%4; // Procedural based on world seed and base mode
            	
            	BlockPos uvw = new BlockPos(4, 5, 4); // Starting position of the block cluster. Use lowest X, Z.
            	int metaCycle = (metaBase+Math.abs(this.getXWithOffset(uvw.getX(), uvw.getZ())%2 - (this.getZWithOffset(uvw.getX(), uvw.getZ())%2)*3) + uvw.getY())%4; // Procedural based on block X, Y, Z 
            	Object[] tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            	
            	if (tryGlazedTerracotta != null)
            	{
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            		
            		uvw = uvw.south(); metaCycle = (metaCycle+1)%4;
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            		
            		uvw = uvw.west(); metaCycle = (metaCycle+1)%4;
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            		
            		uvw = uvw.north(); metaCycle = (metaCycle+1)%4;
            		tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor2, metaCycle);
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            	}
            	else
            	{
            		this.fillWithMetadataBlocks(world, structureBB, 4, 5, 4, 5, 5, 5, Blocks.stained_hardened_clay, townColor2, Blocks.stained_hardened_clay, townColor2, false);
            	}
            }
            else
            {
            	for (int[] uvwuvw : new int[][]{
            		{4,5,4, 5,5,5}, 
            		})
                {
            		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
                }
            }
            
            // Line the well with cobblestone
            for (int i = 2; i <= 7; ++i)
            {
                for (int j = 2; j <= 7; ++j)
                {
                    if (j == 2 || j == 7 || i == 2 || i == 7)
                    {
                    	if (GeneralConfig.useVillageColors)
                    	{
                    		Object[] tryConcrete = ModObjects.chooseModConcrete(townColor);
                    		Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
                    		if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
                    		
                    		this.fillWithMetadataBlocks(world, structureBB, j, -3, i, j, 1, i, concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);
                    	}
                    	else
                    	{
                    		this.fillWithMetadataBlocks(world, structureBB, j, -3, i, j, 1, i, biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                            this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {j, -3, i, j, 1, i});
                    	}
                    }
                }
            }
            
            
            // Over-lid torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3, 6, 3, -1},
            	{3, 6, 6, -1},
            	{6, 6, 3, -1},
            	{6, 6, 6, -1},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 6;
    			int signYBB = 2;
    			int signZBB = 7;
                int signX = this.getXWithOffset(signXBB, signZBB);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(0, this.coordBaseMode, false), 2); // 2 is "send change to clients without block update notification"
    			
        		world.setTileEntity(signX, signY, signZ, signContents);
            }
            
    		
    		
			// Banner
    		if (GeneralConfig.villageBanners)
    		{
        		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
        		if (testForBanner!=null)
    			{
                    int bannerXBB = 8;
        			int bannerZBB = 6;
        			int bannerYBB = 1;
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    // Place a cobblestone foundation
                    this.fillWithMetadataBlocks(world, structureBB, bannerXBB, bannerYBB-2, bannerZBB, bannerXBB, bannerYBB-1, bannerZBB, biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                    this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {bannerXBB, bannerYBB-2, bannerZBB, bannerXBB, bannerYBB-1, bannerZBB});
                    this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, bannerXBB, bannerYBB-3, bannerZBB, structureBB);
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(4, this.coordBaseMode, false), 2);
    				
            		// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, true);
    				
    				ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
    				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
    				
    				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
    		}
    		
    		
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{1, 1, 8, -1, 0},
	        			{8, 1, 8, -1, 0},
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
    
    

    // --- Market --- //
    
    public static class PlainsMeetingPoint2 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"FPPFFFFF",
            	"FPPPFFFF",
            	"FFPPFPPF",
            	"FFFPFFPP",
            	"FFFPFPFF",
            	"FFFPPFFP",
            	"FFFFFPPP",
            	"FFFPPPPP",
            	"FFFFPFFP",
            	"FFFFPPPP",
            	"FPFPPPFP",
            	"PPPFPPPP",
            	"PPPPFPPF",
            	"FFPPFFFF",
            	"FPPPFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
	    public PlainsMeetingPoint2() {}
		
		@SuppressWarnings("rawtypes")
		public PlainsMeetingPoint2(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode==0 ? 1 : this.coordBaseMode==1 ? 10 : this.coordBaseMode==2 ? 1 : 2), this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode==0 ? 6 : this.coordBaseMode==1 ? 1 : this.coordBaseMode==2 ? 6 : 1), 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode==0 ? 1 : this.coordBaseMode==1 ? 6 : this.coordBaseMode==2 ? 1 : 6), this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode==0 ? 2 : this.coordBaseMode==1 ? 1 : this.coordBaseMode==2 ? 10 : 1), 1, this.getComponentType());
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
        				true, (byte)15, this.coordBaseMode);
        		
                if (this.field_143015_k < 0) {return true;} // Do not construct in a void

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.minY - GROUND_LEVEL, 0);
            }
        	
        	Object[] blockObject;
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBlock = (Block)blockObject[0]; int biomeWoodSlabMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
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
        			this.getXWithOffset(4, 4),
        			this.getYWithOffset(12),
        			this.getZWithOffset(4, 4));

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
        	
        	// Unkempt grass
        	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, 0, 1, 8, structureBB);
        	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, 1, 1, 7, structureBB);
        	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, 1, 1, 12, structureBB);
        	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, 4, 1, 10, structureBB);
        	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, 4, 1, 11, structureBB);
        	
        	// Stalls
        	this.fillWithMetadataBlocks(world, structureBB, 4, 1, 1, 7, 1, 1, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 4, 0, 1, 7, 0, 1, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	for (int[] uvwuvw : new int[][]{
        		{4,1,0, 4,3,0}, 
        		{4,1,2, 4,3,2}, 
        		{7,1,2, 7,3,2}, 
        		{7,1,0, 7,3,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	
        	this.fillWithMetadataBlocks(world, structureBB, 4, 4, 0, 7, 4, 2, biomeWoodSlabBlock, biomeWoodSlabMeta, biomeWoodSlabBlock, biomeWoodSlabMeta, false);
            for (int[] uvwm : new int[][]{
            	{5, 4, 0, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{6, 4, 1, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{5, 4, 2, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{6, 4, 0, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	{5, 4, 1, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	{6, 4, 2, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
        	
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4, 2, 1, -1},
            	{7, 2, 1, -1},
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	this.fillWithMetadataBlocks(world, structureBB, 2, 1, 5, 2, 1, 8, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 2, 0, 5, 2, 0, 8, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false); 
        	this.fillWithMetadataBlocks(world, structureBB, 4, 0, 1, 7, 0, 1, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	for (int[] uvwuvw : new int[][]{
        		{1,1,5, 1,3,5}, 
        		{1,1,8, 1,3,8}, 
        		{3,1,8, 3,3,8}, 
        		{3,1,5, 3,3,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	this.fillWithMetadataBlocks(world, structureBB, 1, 4, 5, 3, 4, 8, biomeWoodSlabBlock, biomeWoodSlabMeta, biomeWoodSlabBlock, biomeWoodSlabMeta, false);
            for (int[] uvwm : new int[][]{
            	{1, 4, 7, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{2, 4, 6, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{3, 4, 7, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{1, 4, 6, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	{2, 4, 7, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	{3, 4, 6, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }

            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2, 2, 5, -1},
            	{2, 2, 8, -1},
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	this.fillWithMetadataBlocks(world, structureBB, 4, 1, 13, 7, 1, 13, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 4, 0, 13, 7, 0, 13, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	for (int[] uvwuvw : new int[][]{
        		{4,1,12, 4,3,12}, 
        		{4,1,14, 4,3,14}, 
        		{7,1,14, 7,3,14}, 
        		{7,1,12, 7,3,12}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	this.fillWithMetadataBlocks(world, structureBB, 4, 4, 12, 7, 4, 14, biomeWoodSlabBlock, biomeWoodSlabMeta, biomeWoodSlabBlock, biomeWoodSlabMeta, false);
            for (int[] uvwm : new int[][]{
            	{5, 4, 12, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{6, 4, 13, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{5, 4, 14, GeneralConfig.useVillageColors ? townColor : 0}, // White
            	{6, 4, 12, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	{5, 4, 13, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	{6, 4, 14, GeneralConfig.useVillageColors ? townColor2 : 4}, // Yellow
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4, 2, 13, -1},
            	{7, 2, 13, -1},
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	        	        	
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 2;
    			int signYBB = 2;
    			int signZBB = 10;
                int signX = this.getXWithOffset(signXBB, signZBB);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
        		this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, signXBB, signYBB-1, signZBB, structureBB);
        		this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, signXBB, signYBB-2, signZBB, structureBB);
            	
    			world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(12, this.coordBaseMode, false), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX, signY, signZ, signContents);
            }
            
    		
    		
			// Banner
    		if (GeneralConfig.villageBanners)
    		{
        		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
        		if (testForBanner!=null)
    			{
                    int bannerXBB = 6;
        			int bannerZBB = 4;
        			int bannerYBB = 1;
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    // Place a grass foundation
                    this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, bannerXBB, bannerYBB-1, bannerZBB, structureBB);
                    this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, bannerXBB, bannerYBB-2, bannerZBB, structureBB);
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(4, this.coordBaseMode, false), 2);
    				
    				// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, true);
    				
    				ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
    				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
    				
    				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
    		}
    		
    		
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{6, 1, 6, -1, 0},
	        			{5, 1, 8, -1, 0},
	        			{5, 1, 10, -1, 0},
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
    
    
	// --- Tree --- //
	
    public static class PlainsMeetingPoint3 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"FFFFPFFPFFF",
            	"PFPFFPFFPFF",
            	"PFPPFPFFFPF",
            	"FPFFPPFPFFF",
            	"FFPFFFFPPFF",
            	"PFFPFFFFFPP",
            	"FPFFFFFPFFP",
            	"FPFFFPFFFPF",
            	"PFPPFFFFFPF",
            	"FPFFFFFFPFP",
            	"FPPPFPPFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public PlainsMeetingPoint3() {}
    	
    	@SuppressWarnings("rawtypes")
		public PlainsMeetingPoint3(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			if (this.coordBaseMode!=0) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 4, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());}
			// Eastward
			if (this.coordBaseMode!=1) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 4, 3, this.getComponentType());}
			// Southward
			if (this.coordBaseMode!=2) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 4, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());}
			// Westward
			if (this.coordBaseMode!=3) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 4, 1, this.getComponentType());}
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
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
        	
        	// Level the ground with grass and then insert grass paths
        	
        	// Set cobblestone
        	for (int[] offset_xy : new int[][]{
        		{0, 1}, {0, 4}, 
        		{1, 5}, {1, 8}, 
        		{2, 1}, {2, 4}, {2, 5}, {2, 7}, {2, 10}, 
        		{3, 3}, {3, 6}, {3, 9}, 
        		{4, 3}, {4, 8}, 
        		{5, 1}, {5, 2}, {5, 10}, 
        		{6, 2}, {6, 3}, {6, 9}, 
        		{7, 1}, {7, 3}, {7, 5}, {7, 8}, 
        		{8, 2}, {8, 4}, 
        		{9, 6}, {9, 9}, 
        		{10, 7}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, offset_xy[0], 0, offset_xy[1], structureBB);
                this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {offset_xy[0], 0, offset_xy[1]});
        	}
        	
        	// Unkempt grass
        	for (int[] offset_xy : new int[][]{
        		{0, 3}, 
        		{1, 2}, {1, 6}, 
        		{3, 4}, {3, 10}, 
        		{4, 2}, 
        		{6, 7}, {6, 8}, 
        		{7, 0}, 
        		{8, 0}, {8, 5}, {8, 8},
        		{10, 0}, {10, 3}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, offset_xy[0], 1, offset_xy[1], structureBB);
        	}
        	this.placeBlockAtCurrentPosition(world, Blocks.yellow_flower, 0, 3, 1, 1, structureBB);
        	
        	
        	// Tree
        	for (int uvwm[] : new int[][]{
        		{4, 1, 4, 3}, // Corner
        		{5, 1, 4, 3},
        		{6, 1, 4, 1}, // Corner
        		{6, 1, 5, 1},
        		{6, 1, 6, 2}, // Corner
        		{5, 1, 6, 2},
        		{4, 1, 6, 0}, // Corner
        		{4, 1, 5, 0},
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]), uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]));
        	}
        	
        	
        	// Dirt block
        	world.setBlock(this.getXWithOffset(5, 5), this.getYWithOffset(0), this.getZWithOffset(5, 5), biomeDirtBlock, biomeDirtMeta, 2);
        	
        	// Leaves placed into world
        	for (int u=3; u<=7; u++) {for (int v=5; v<=6; v++) {for (int w=4; w<=6; w++) {world.setBlock(this.getXWithOffset(u, w), this.getYWithOffset(v), this.getZWithOffset(u, w), Blocks.leaves, 0, 2);}}}
        	for (int u=4; u<=6; u++) {for (int v=5; v<=6; v++) {for (int w=3; w<=7; w++) {world.setBlock(this.getXWithOffset(u, w), this.getYWithOffset(v), this.getZWithOffset(u, w), Blocks.leaves, 0, 2);}}}
        	for (int u=4; u<=6; u++) {for (int v=7; v<=8; v++) {for (int w=4; w<=6; w++) {world.setBlock(this.getXWithOffset(u, w), this.getYWithOffset(v), this.getZWithOffset(u, w), Blocks.leaves, 0, 2);}}}

        	// Logs need to be set in world so as not to be replaced with sandstone
        	for (int v=1; v<=7; v++) {world.setBlock(this.getXWithOffset(5, 5), this.getYWithOffset(v), this.getZWithOffset(5, 5), Blocks.log, 0, 2);}
        	
        	// Carve out chunks of leaves using air
            for (int[] uvw : new int[][]{
            	{4, 5, 3},
            	{4, 5, 7},
            	{6, 5, 7},
            	{5, 6, 7},
            	{4, 8, 4},
            	{6, 8, 4},
            	{6, 8, 6},
            	{4, 8, 6},
            })
            {
            	world.setBlock(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), Blocks.air, 0, 2);
            }

            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5, 3, 4, 2},
            	{4, 3, 5, 3},
            	{5, 3, 6, 0},
            	{6, 3, 5, 1},
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
                    	        	
            // Posts
        	for (int[] uvwuvw : new int[][]{
        		{4,1,1, 4,4,1}, 
        		{6,1,1, 6,4,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	if (GeneralConfig.useVillageColors)
        	{
        		Object[] tryConcrete = ModObjects.chooseModConcrete(townColor2);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor2;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
        		
        		this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, 5, 4, 1, structureBB);
        	}
        	else
        	{
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, 5, 4, 1, structureBB);
                this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {5, 4, 1});
        	}
        	
        	for (int[] uvwuvw : new int[][]{
        		{4,1,9, 4,4,9}, 
        		{6,1,9, 6,4,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
        	if (GeneralConfig.useVillageColors)
        	{
        		Object[] tryConcrete = ModObjects.chooseModConcrete(townColor);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
        		
        		this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, 5, 4, 9, structureBB);
        	}
        	else
        	{
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, 5, 4, 9, structureBB);
                this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {5, 4, 9});
        	}
        	
            // Signs
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 5;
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
            

    		
			// Banner    		
    		if (GeneralConfig.villageBanners)
    		{
        		Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
        		if (testForBanner!=null)
    			{
                    int bannerXBB = 7;
        			int bannerZBB = 8;
        			int bannerYBB = 1;
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    // Place a cobblestone foundation
                    this.fillWithMetadataBlocks(world, structureBB, bannerXBB, bannerYBB-2, bannerZBB, bannerXBB, bannerYBB-1, bannerZBB, biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                    this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {bannerXBB, bannerYBB-2, bannerZBB, bannerXBB, bannerYBB-1, bannerZBB});
                    this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, bannerXBB, bannerYBB-3, bannerZBB, structureBB);
                    
                	// Set the banner and its orientation
    				world.setBlock(bannerX, bannerY, bannerZ, testForBanner);
    				world.setBlockMetadataWithNotify(bannerX, bannerY, bannerZ, StructureVillageVN.getSignRotationMeta(4, this.coordBaseMode, false), 2);
    				
            		// Set the tile entity
    				TileEntity bannerTileEntity = world.getTileEntity(bannerX, bannerY, bannerZ);
    				if (bannerTileEntity==null) {bannerTileEntity = new TileEntityBanner();}
    				NBTTagCompound bannerNBTTagCompound = new NBTTagCompound();
    				bannerTileEntity.writeToNBT(bannerNBTTagCompound);
    				bannerNBTTagCompound.setBoolean(Reference.KEY_IsStanding, true);
    				
    				ItemStack bannerItemStack = ModObjects.chooseModBannerItem();
    				bannerItemStack.setTagInfo(Reference.KEY_BlockEntityTag, villageNBTtag.getCompoundTag(Reference.KEY_BlockEntityTag));
    				
    				bannerNBTTagCompound = FunctionsVN.setBannerItemValues(bannerItemStack, bannerNBTTagCompound);
    				bannerTileEntity.readFromNBT(bannerNBTTagCompound);
    				
    				world.setTileEntity(bannerX, bannerY, bannerZ, bannerTileEntity);
    			}
    		}
    		
    		
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{8, 1, 6, -1, 0},
	        			{9, 1, 2, -1, 0},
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
    
    
    
    // ------------------ //
    // --- Components --- //
    // ------------------ //
    
    
    // --- Flower planter ---//
    
    public static class PlainsAccessory1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"     ",
            	" FFF ",
            	"     ",
        };
        
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 2;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
        
    	private int averageGroundLevel = -1;
    	
    	public FunctionsVN.VillageType[] defaultVillageTypes = null;
    	
        public PlainsAccessory1() {}

        public PlainsAccessory1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsAccessory1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsAccessory1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        				true, (byte)15, this.coordBaseMode);
        		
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
            
        	
            // Sod filling
            this.fillWithBlocks(world, structureBB, 1, 0, 1, 3, 0, 1, Blocks.grass, Blocks.grass, false);
            // Trapdoor rim
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 6 : 4, 0, 0, 1, structureBB); // Left
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 7 : 5, 4, 0, 1, structureBB); // Right
        	this.fillWithMetadataBlocks(world, structureBB, 1, 0, 0, 3, 0, 0, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[this.coordBaseMode], biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[this.coordBaseMode], false); // Front
        	this.fillWithMetadataBlocks(world, structureBB, 1, 0, 2, 3, 0, 2, biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[this.coordBaseMode], biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[this.coordBaseMode], false); // Back
        	// Flowers on top
        	for (int f=0; f<3; f++)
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
        		
        		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, 1+f, 1, 1, structureBB);
        		// Upper half of double flower block
        		//if (flowerindex>9) {this.placeBlockAtCurrentPosition(world, flowerblock, 11, 1+f, 3, 1, structureBB);} // Meta is always 11?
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
    

    // --- Small Animal Pen --- //
    
    public static class PlainsAnimalPen1 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	private static final int STRUCTURE_WIDTH = 6;
    	public static final int STRUCTURE_HEIGHT = 8;
    	private static final int STRUCTURE_DEPTH = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public PlainsAnimalPen1() {}

        public PlainsAnimalPen1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsAnimalPen1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsAnimalPen1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Make foundation and clear space above
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	for (int u = 0; u < STRUCTURE_WIDTH; ++u) {for (int w = 0; w < STRUCTURE_DEPTH; ++w) {
            		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB);
            		this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, u, GROUND_LEVEL-1, w, structureBB);
                    this.clearCurrentPositionBlocksUpwards(world, u, GROUND_LEVEL, w, structureBB);
                    
                    // Add a fence
                    if (u==0 || u==STRUCTURE_WIDTH-1 || w==0 || w==STRUCTURE_DEPTH-1)
                    {
                    	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, u, 1, w, structureBB);
                    }
            }}
        	
            // Fence gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), 2, 1, 0, structureBB);
            
            // Grass and flower in random places
            ArrayList<Integer> weedpositions = new ArrayList<Integer>();
            
            while (weedpositions.size()<3)
            {
            	while (true)
            	{
            		int candidatevalue = random.nextInt((STRUCTURE_WIDTH-2)*(STRUCTURE_DEPTH-2));
            		if (!weedpositions.contains(candidatevalue))
            		{
            			weedpositions.add(candidatevalue); break;
            		}
            	}
            }
            for (int i=0; i<weedpositions.size(); i++)
            {
            	if (i==0) // Random flower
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
            		
            		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, weedpositions.get(i)%(STRUCTURE_WIDTH-2)+1, 1, weedpositions.get(i)/(STRUCTURE_WIDTH-2)+1, structureBB);
            	}
            	else // Tall grass
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, weedpositions.get(i)%(STRUCTURE_WIDTH-2)+1, 1, weedpositions.get(i)/(STRUCTURE_WIDTH-2)+1, structureBB);
            	}
            }
            
            
        	// Tree
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sapling, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSaplingBlock = (Block)blockObject[0]; int biomeSaplingMeta = (Integer)blockObject[1];
        	for (int[] uvwss : new int[][]{
        		// u,v,w, ushift,wshift: Which adjacent spaces to use if this is a Dark Oak sapling
        		{4,1,3, -1,-1},
        		})
            {
        		Block dirtblock = world.getBlock(this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0], uvwss[2]));

        		// Don't place if there's no dirt beneath to grow
        		if (dirtblock==null || (dirtblock != Blocks.dirt && dirtblock != Blocks.grass)) {continue;}
        		// Don't place if the sapling can't see the sky
        		if (!world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]))) {continue;}
        		// Dark oak version of the above
        		if (biomeSaplingMeta==5)
        		{
        			Block dirtblock1 = world.getBlock(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]));
        			Block dirtblock2 = world.getBlock(this.getXWithOffset(uvwss[0], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0], uvwss[2]+uvwss[4]));
        			Block dirtblock3 = world.getBlock(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]));
        			
        			if (dirtblock1==null || dirtblock2==null || dirtblock3==null || // Foundation blocks are null
        					// Foundation blocks can't support growing a tree
        					(dirtblock1 != Blocks.dirt && dirtblock1 != Blocks.grass)
        					|| (dirtblock2 != Blocks.dirt && dirtblock2 != Blocks.grass)
        					|| (dirtblock3 != Blocks.dirt && dirtblock3 != Blocks.grass)
        					// Foundation blocks can't see the sky
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]))
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]+uvwss[4]))
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]))
        					)
        			{
        				continue;
        			}
        		}
        		
        		// Place the sapling
        		this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0], uvwss[1], uvwss[2], structureBB);
        		
        		// Grow it into a tree
        		if (biomeSaplingBlock instanceof BlockSapling)
                {
        			if (biomeSaplingMeta==5) // This is a dark oak. You need four to grow.
        			{
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0]+uvwss[3], uvwss[1], uvwss[2], structureBB);
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0], uvwss[1], uvwss[2]+uvwss[4], structureBB);
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0]+uvwss[3], uvwss[1], uvwss[2]+uvwss[4], structureBB);
        			}
        			
        			((BlockSapling)biomeSaplingBlock).func_149878_d(world, this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]), world.rand);
                }
            }
        	
            
            // Animal in the pen
            if (!this.entitiesGenerated)
            {
            	entitiesGenerated = true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{1, 1, 2}, 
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
    
    
    
    // --- Large Animal Pen --- //
    
    public static class PlainsAnimalPen2 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	private static final int STRUCTURE_WIDTH = 11;
    	public static final int STRUCTURE_HEIGHT = 7;
    	private static final int STRUCTURE_DEPTH = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public PlainsAnimalPen2() {}

        public PlainsAnimalPen2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsAnimalPen2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsAnimalPen2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
        }
        
        
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				// ONLY USING PART OF THE FRONT for the butcher's shop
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
        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Make foundation and clear space above
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int u = 0; u < STRUCTURE_WIDTH; ++u) {for (int w = 0; w < STRUCTURE_DEPTH; ++w) {
            		this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB);
            		this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, u, GROUND_LEVEL-1, w, structureBB);
                    this.clearCurrentPositionBlocksUpwards(world, u, GROUND_LEVEL, w, structureBB);
                    
                    // Add a fence
                    if (u==0 || u==STRUCTURE_WIDTH-1 || w==0 || w==STRUCTURE_DEPTH-1)
                    {
                    	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, u, 1, w, structureBB);
                    }
            }}
        	
            // Fence gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), 5, 1, 0, structureBB);
            
            // Hay block
            this.placeBlockAtCurrentPosition(world, Blocks.hay_block, 0, 7, 1, 3, structureBB);
            
            // Grass and flower in random places
            ArrayList<Integer> weedpositions = new ArrayList<Integer>();
            
            while (weedpositions.size()<14)
            {
            	while (true)
            	{
            		int candidatevalue = random.nextInt((STRUCTURE_WIDTH-2)*(STRUCTURE_DEPTH-2));
            		if (!weedpositions.contains(candidatevalue))
            		{
            			weedpositions.add(candidatevalue); break;
            		}
            	}
            }
            for (int i=0; i<weedpositions.size(); i++)
            {
            	if (i==0) // Random flower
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
            		
            		this.placeBlockAtCurrentPosition(world, flowerblock, flowermeta, weedpositions.get(i)%(STRUCTURE_WIDTH-2)+1, 1, weedpositions.get(i)/(STRUCTURE_WIDTH-2)+1, structureBB);
            	}
            	else // Tall grass if < 11 or double-tall grass otherwise 
            	{
            		this.placeBlockAtCurrentPosition(world, i<11 ? Blocks.tallgrass : Blocks.double_plant, i<11 ? 1 : 2, weedpositions.get(i)%(STRUCTURE_WIDTH-2)+1, 1, weedpositions.get(i)/(STRUCTURE_WIDTH-2)+1, structureBB);
            		// Double-tall topper
            		if (i >=11) {this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, weedpositions.get(i)%(STRUCTURE_WIDTH-2)+1, 2, weedpositions.get(i)/(STRUCTURE_WIDTH-2)+1, structureBB);}
            	}
            }
            
            
        	// Tree
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sapling, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSaplingBlock = (Block)blockObject[0]; int biomeSaplingMeta = (Integer)blockObject[1];
        	for (int[] uvwss : new int[][]{
        		// u,v,w, ushift,wshift: Which adjacent spaces to use if this is a Dark Oak sapling
        		{2,1,4, -1,1},
        		})
            {
        		Block dirtblock = world.getBlock(this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0], uvwss[2]));

        		// Don't place if there's no dirt beneath to grow
        		if (dirtblock==null || (dirtblock != Blocks.dirt && dirtblock != Blocks.grass)) {continue;}
        		// Don't place if the sapling can't see the sky
        		if (!world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]))) {continue;}
        		// Dark oak version of the above
        		if (biomeSaplingMeta==5)
        		{
        			Block dirtblock1 = world.getBlock(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]));
        			Block dirtblock2 = world.getBlock(this.getXWithOffset(uvwss[0], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0], uvwss[2]+uvwss[4]));
        			Block dirtblock3 = world.getBlock(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]));
        			
        			if (dirtblock1==null || dirtblock2==null || dirtblock3==null || // Foundation blocks are null
        					// Foundation blocks can't support growing a tree
        					(dirtblock1 != Blocks.dirt && dirtblock1 != Blocks.grass)
        					|| (dirtblock2 != Blocks.dirt && dirtblock2 != Blocks.grass)
        					|| (dirtblock3 != Blocks.dirt && dirtblock3 != Blocks.grass)
        					// Foundation blocks can't see the sky
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]))
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]+uvwss[4]))
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]))
        					)
        			{
        				continue;
        			}
        		}
        		
        		// Place the sapling
        		this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0], uvwss[1], uvwss[2], structureBB);
        		
        		// Grow it into a tree
        		if (biomeSaplingBlock instanceof BlockSapling)
                {
        			if (biomeSaplingMeta==5) // This is a dark oak. You need four to grow.
        			{
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0]+uvwss[3], uvwss[1], uvwss[2], structureBB);
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0], uvwss[1], uvwss[2]+uvwss[4], structureBB);
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0]+uvwss[3], uvwss[1], uvwss[2]+uvwss[4], structureBB);
        			}
        			
        			((BlockSapling)biomeSaplingBlock).func_149878_d(world, this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]), world.rand);
                }
            }
            
            // Animal in the pen
            if (!this.entitiesGenerated)
            {
            	entitiesGenerated = true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	for (int[] uvw : new int[][]{
	        			{3, 1, 2},
	        			{7, 1, 4},
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, false, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	if (VillageGeneratorConfigHandler.nameVillageHorses && GeneralConfig.nameEntities && animal instanceof EntityHorse)
		                	{
		                		String[] petname_a = NameGenerator.newRandomName(Reference.KEY_pet, random);
		                		animal.setCustomNameTag((petname_a[1]+Reference.SPACE_1+petname_a[2]+Reference.SPACE_1+petname_a[3]).trim());
		                	}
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
    
    
    
    
    // --- Decorated Animal Pen --- //
    
    public static class PlainsAnimalPen3 extends StructureVillageVN.VNComponent
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"   FFFFFFFF",
            	"FFFFFFFFFFF",
            	"FFFFFFFFFFF",
            	"FFFFFFFFFFF",
            	"FFFFFFFFFFF",
            	"FFFFFFFFF  ",
            	"  FFFFFFF  ",
            	"  FFFFFFF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsAnimalPen3() {}

        public PlainsAnimalPen3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsAnimalPen3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsAnimalPen3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{0, 1, 0},
            	{3, 1, 4},
            	{7, 1, 3},
            	{10, 1, 1},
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
            	
            	int decorHeightY = uvw[1];
            	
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
        	
        	
        	// Add fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int w = 0; w < STRUCTURE_DEPTH; ++w) {for (int u = new int[]{2,2,0,0,0,0,0,3}[w]; u <= new int[]{8,8,8,10,10,10,10,10}[w]; ++u) {
                    // Add a fence
                    if (u==new int[]{2,2,0,0,0,0,0,3}[w] || u==new int[]{8,8,8,10,10,10,10,10}[w] || w==0 || w==STRUCTURE_DEPTH-1)
                    {
                    	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, u, 1, w, structureBB);
                    }
            }}
            // Add fences missed by above algorithm
            for (int uw[] : new int[][]{
            	{1,2}, 
            	{2,2},
            	{9,3},
            	{8,3},
            	{1,6},
            	{2,6},
            	{3,6},
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uw[0], 1, uw[1], structureBB);
            }
            
            // Fence gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), 5, 1, 0, structureBB);
            
            // Torches
            for (int i : new int[]{0,2})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, 4+i, 2, 0, structureBB);
            }
        	

        	// Grass
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front accent
        		{2,0,0, 8,0,1}, {0,0,2, 8,0,2}, {0,0,3, 10,0,6}, {3,0,7, 10,0,7}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
            
            // Cross-shaped watering hole
            for (int u=0; u<3; u++) {for (int w=0; w<3; w++) {
            	if (u==1 || w==1) {this.placeBlockAtCurrentPosition(world, Blocks.water, 0, 6+u, 0, 4+w, structureBB);}
            }}
            
            
            // Animal in the pen
            if (!this.entitiesGenerated)
            {
            	entitiesGenerated = true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	for (int[] uvw : new int[][]{
	        			{1, 1, 4},
	        			{5, 1, 2},
	        			{5, 1, 5},
	        			})
	        		{
	                	EntityLiving animal = StructureVillageVN.getAnimalForVillage(world, random, false, this.materialType==MaterialType.MUSHROOM);
		            	if (animal != null)
		            	{
			            	if (VillageGeneratorConfigHandler.nameVillageHorses && GeneralConfig.nameEntities && animal instanceof EntityHorse)
		                	{
		                		String[] petname_a = NameGenerator.newRandomName(Reference.KEY_pet, random);
		                		animal.setCustomNameTag((petname_a[1]+Reference.SPACE_1+petname_a[2]+Reference.SPACE_1+petname_a[3]).trim());
		                	}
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
    
    
    
    // --- Armorer House --- //
    
    public static class PlainsArmorerHouse1 extends StructureVillageVN.VNComponent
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
    	
        public PlainsArmorerHouse1() {}

        public PlainsArmorerHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsArmorerHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsArmorerHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        		{2,0,1, 5,0,1}, {2,1,1, 2,2,1}, {5,1,1, 5,2,1}, {2,3,1, 5,4,1}, {3,5,1, 4,5,1}, 
        		// Back wall
        		{2,0,7, 5,1,7}, {2,3,7, 5,4,7}, {3,5,7, 4,5,7}, 
        		// Left wall
        		{1,0,2, 1,1,6}, {1,3,2, 1,3,6}, 
        		// Right wall
        		{6,0,2, 6,3,3}, {6,0,4, 6,0,4}, {6,3,4, 6,3,4}, {6,0,5, 6,3,6}, 
        		// Floor
        		{2,0,2, 4,0,6}, {5,0,2, 5,0,3}, {5,0,5, 5,0,6}, 
        		// Furnace
        		{5,1,3, 5,2,3}, {5,3,4, 5,3,4}, {5,1,5, 5,2,5}, {7,0,3, 7,1,5}, 
        		// Chimney
        		{6,4,4, 6,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            // Log corners (vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uw : new int[][]{{1,1},{1,7},{6,1},{6,7}})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 3, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }            
            
            // Left windows
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            this.fillWithMetadataBlocks(world, structureBB, 1,2,6, 1,2,6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 1,2,4, 1,2,4, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 1,2,2, 1,2,2, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            for (int i : new int[]{3,5}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, 1, 2, i, structureBB);
            }
            
            // Back windows
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            this.fillWithMetadataBlocks(world, structureBB, 2,2,7, 2,2,7, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 5,2,7, 5,2,7, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 3, 2, 7, 4, 2, 7, Blocks.glass_pane, 0, Blocks.glass_pane, 0, false);

        	        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Roof
        		{0,3,0, 0,3,8, 0}, 
        		{1,4,0, 1,4,8, 0}, 
        		{2,5,0, 2,5,8, 0}, 
        		{3,6,0, 3,6,8, 0}, 
        		{4,6,0, 4,6,8, 1}, 
        		{5,5,0, 5,5,8, 1}, 
        		{6,4,0, 6,4,3, 1}, {6,4,5, 6,4,8, 1}, 
        		{7,3,0, 7,3,1, 1}, {7,3,2, 7,3,2, 2+4}, {7,3,6, 7,3,6, 3+4}, {7,3,7, 7,3,8, 1}, 
        		// Roof trim
        		{1,3,0, 1,3,0, 1+4}, {6,3,0, 6,3,0, 0+4}, 
        		{2,4,0, 2,4,0, 1+4}, {5,4,0, 5,4,0, 0+4}, 
        		{3,5,0, 3,5,0, 1+4}, {4,5,0, 4,5,0, 0+4}, 
        		{1,3,8, 1,3,8, 1+4}, {6,3,8, 6,3,8, 0+4}, 
        		{2,4,8, 2,4,8, 1+4}, {5,4,8, 5,4,8, 0+4}, 
        		{3,5,8, 3,5,8, 1+4}, {4,5,8, 4,5,8, 0+4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            this.fillWithMetadataBlocks(world, structureBB, 7, 3, 3, 7, 3, 5, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);
            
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
    
    
    
    // --- Large House --- //
    
    public static class PlainsBigHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"           ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	" FFFFFFFFF ",
            	"     P     ",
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
    	
        public PlainsBigHouse1() {}

        public PlainsBigHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsBigHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsBigHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
                    	
            
            // Log frame
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uw : new int[][]{{1,1},{1,5},{9,1},{9,5}})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 1, uw[1], uw[0], 7, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }            
            this.fillWithMetadataBlocks(world, structureBB, 2, 4, 1, 8, 4, 1, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 2, 4, 5, 8, 4, 5, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 5, 1, 5, 5, 3, 5, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            for (int i : new int[]{1,5}) {
            	this.fillWithMetadataBlocks(world, structureBB, 5, 5, i, 5, 7, i, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            for (int i : new int[]{1,9}) {
            	this.fillWithMetadataBlocks(world, structureBB, i, 4, 2, i, 4, 4, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{5,0,1, 5,0,1}, 
            	{2,1,1, 4,1,1}, {6,1,1, 8,1,1}, 
            	{2,2,1, 2,2,1}, {4,2,1, 4,2,1}, {6,2,1, 6,2,1}, {8,2,1, 8,2,1}, 
            	{2,3,1, 8,3,1}, 
            	// Left wall
            	{1,1,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
            	// Right wall
            	{9,1,2, 9,1,4}, {9,2,2, 9,2,2}, {9,2,4, 9,2,4}, {9,3,2, 9,3,4},
            	// Back wall
            	{2,1,5, 4,1,5}, {6,1,5, 8,1,5}, 
            	{2,2,5, 2,2,5}, {4,2,5, 4,2,5}, {6,2,5, 6,2,5}, {8,2,5, 8,2,5}, 
            	{2,3,5, 4,3,5}, {6,3,5, 8,3,5}, 
            	// Floor
            	{2,0,2, 8,0,4}, 
            	// Stairs
            	{4,1,4, 5,1,4}, {4,2,4, 4,2,4}, {2,3,4, 3,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for (int i : new int[]{1,5}) {
            	this.fillWithMetadataBlocks(world, structureBB, 2, 5, i, 4, 7, i, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
                this.fillWithMetadataBlocks(world, structureBB, 6, 5, i, 8, 7, i, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            }
                        
            // Left and right walls
            for (int i : new int[]{1,9}) {
            	this.fillWithMetadataBlocks(world, structureBB, i, 5, 2, i, 8, 4, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, i, 9, 3, structureBB);
            }
            
            // Windows
            for (int v : new int[]{2, 6})
            {
            	for (int[] uw : new int[][]{
            		{1, 3}, {9, 3},
            		{3, 1}, {7, 1}, {3, 5}, {7, 5},
            		})
                {
            		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], v, uw[1], structureBB);
                }
            }
            
            // Roof
            for (int i=0; i<=3; i++) {
            	for (int j : i==0 ? new int[]{i} : new int[]{-i, i})
            	{
            		this.fillWithMetadataBlocks(world, structureBB, 0, 10-i, 3+j, 10, 10-i, 3+j, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            	}
            }
            
            
            // Front door
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int height=0; height<=1; height++) {
            	this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(2, this.coordBaseMode, true, true)[height], 5, 1+height, 1, structureBB);
            }
            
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
            
        	
            // --- Interior --- //
                        
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
            for (int i=0; i<4; i++) {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, 1), 3+i, 4-i, 4, structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {3+i, 4-i, 4}, this.getMetadataWithOffset(Blocks.stone_stairs, 1));
            }
            
            // Wood floor
            this.fillWithMetadataBlocks(world, structureBB, 2, 4, 2, 8, 4, 3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 7, 4, 4, 8, 4, 4, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 2, 4, 4, structureBB);
            
            // Torches
            for (int[] uvwm : new int[][]{
            	{2,3,3,1},
            	{8,3,3,3},
            	{2,7,3,1},
            	{8,7,3,3},
            	{5,6,4,2},
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwm[3], this.coordBaseMode), uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Beds
            for (int[] uvwm : new int[][]{
            	{2,1,3,2},
            	{7,1,2,3},
            	{3,5,2,1},
            	{7,5,2,3},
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
            
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 8;
        	int chestV = 5;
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
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{3,1,3, -1, 0},
	        			{8,1,3, -1, 0},
	        			{2,5,3, -1, 0},
	        			{8,5,3, -1, 0},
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
    
    
    
    // --- Small Butcher Shop --- //
    
    public static class PlainsButcherShop1 extends StructureVillageVN.VNComponent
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
    	
        public PlainsButcherShop1() {}

        public PlainsButcherShop1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsButcherShop1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsButcherShop1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
            // Log frame
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int u : new int[]{1,6}) {for (int w : new int[]{1,9}) {
            	this.fillWithMetadataBlocks(world, structureBB, u, 0, w, u, 3, w, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }}
            this.fillWithMetadataBlocks(world, structureBB, 1, 0, 5, 1, 2, 5, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            for (int[] uw : new int[][]{
            	{2,1}, {5,1}, // Front wall
            	{2,9}, {5,9}, // Back wall
            	{1,2}, {1,4}, {1,6}, {1,8}, // Left wall
            })
            {
            	this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, uw[0], 2, uw[1], structureBB);
            }
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int w : new int[]{2,5,6}) {this.placeBlockAtCurrentPosition(world, biomeLogHorAlongBlock, biomeLogHorAlongMeta, 6, 2, w, structureBB);}
            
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
            
            // Roof
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
            for (int i=0; i<4; i++) {
            	// Left side meta 0
            	this.fillWithMetadataBlocks(world, structureBB, i, 3+i, 0, i, 3+i, STRUCTURE_DEPTH-1, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), false);
            	// Right side meta 1
            	this.fillWithMetadataBlocks(world, structureBB, 7-i, 3+i, 0, 7-i, 3+i, STRUCTURE_DEPTH-1, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), false);
            }
            // Interior roof
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for (int i=0; i<3; i++) {
            	// Left side meta 0
            	this.fillWithMetadataBlocks(world, structureBB, 1+i, 3+i, 2, 1+i, 3+i, STRUCTURE_DEPTH-3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            	// Right side meta 1
            	this.fillWithMetadataBlocks(world, structureBB, 6-i, 3+i, 2, 6-i, 3+i, STRUCTURE_DEPTH-3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            }
            // Roof trim
            for (int i=0; i<3; i++) {for (int j : new int[]{0,STRUCTURE_DEPTH-1}){
            	this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1)+4, 1+i, 3+i, j, structureBB);
            	this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0)+4, 6-i, 3+i, j, structureBB);
            }}
            
            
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
        	
            // Pen rim is vertical logs with fences above
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            Block[] penrimBlock = new Block[]{biomeLogVertBlock, biomeFenceBlock};
            int[] penrimMeta = new int[]{biomeLogVertMeta, biomeFenceMeta};
            for (int i=0; i<=1; i++)
            {
            	for (int w : new int[]{3,9}) {
                	this.fillWithMetadataBlocks(world, structureBB, 7, i, w, 10, i, w, penrimBlock[i], penrimMeta[i], penrimBlock[i], penrimMeta[i], false);
                }
                this.fillWithMetadataBlocks(world, structureBB, 11, i, 3, 11, i, 9, penrimBlock[i], penrimMeta[i], penrimBlock[i], penrimMeta[i], false);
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
        	
            // Chairs
            for (int wo[]: new int[][]{
            		{2,2},
            		{4,3},
            		}) {
            	this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, wo[1]), 2, 1, wo[0], structureBB);
            }
            
            
            // Front stairs
            this.fillWithMetadataBlocks(world, structureBB, 3, 0, 0, 4, 0, 0, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 3), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 3), false);
            
            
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
    
    public static class PlainsButcherShop2 extends StructureVillageVN.VNComponent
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
    	
        public PlainsButcherShop2() {}

        public PlainsButcherShop2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsButcherShop2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsButcherShop2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            // Log corners
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int u : new int[]{1,5})
            {
            	this.fillWithMetadataBlocks(world, structureBB, u, 1, 1, u, 4, 1, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            	this.fillWithMetadataBlocks(world, structureBB, u, 1, 8, u, 8, 8, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            	this.fillWithMetadataBlocks(world, structureBB, u, 5, 4, u, 8, 4, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            
            // Log along
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int u : new int[]{1,5}) {for (int v : new int[]{0,2}) {
                	this.fillWithMetadataBlocks(world, structureBB, u, v+2, 2, u, v+2, 7, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
                	this.fillWithMetadataBlocks(world, structureBB, u, v+6, 5, u, v+6, 7, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }}
            
            // Log across
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] vw : new int[][]{
            	{4,1},
            	{4,8},
            	{6,4},
            	{8,4},
            	{6,8},
            	{8,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, 2, vw[0], vw[1], 4, vw[0], vw[1], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Floors
            this.fillWithMetadataBlocks(world, structureBB, 2, 0, 4, 2, 0, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
            // Wood second story
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	this.fillWithMetadataBlocks(world, structureBB, 3, 4, 5, 4, 4, 7, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 2,3,1}, {3,0,1, 3,0,1}, {3,3,1, 3,3,1}, {4,1,1, 4,3,1}, 
            	{2,5,4, 4,5,4}, {2,7,4, 4,7,4}, {2,9,4, 4,9,4}, 
            	// Left wall
            	{1,1,2, 1,1,7}, {1,3,2, 1,3,7}, {1,5,5, 1,5,7}, {1,7,5, 1,7,7}, 
            	// Right wall
            	{5,1,2, 5,1,7}, {5,3,2, 5,3,7}, {5,5,5, 5,5,7}, {5,7,5, 5,7,7}, 
            	// Back wall
            	{2,1,8, 2,3,8}, {3,0,8, 3,0,8}, {3,3,8, 3,3,8}, {4,1,8, 4,3,8}, 
            	{2,5,8, 4,5,8}, {2,7,8, 4,7,8}, {2,9,8, 4,9,8}, 
            	// Floor
            	{2,0,2, 4,0,2}, {2,0,3, 2,0,3}, {4,0,4, 4,0,4}, {2,0,6, 4,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 2, 3}, {1, 2, 6}, {5, 2, 3}, {5, 2, 6}, // First floor
        		{1, 6, 6}, {5, 6, 6}, {3, 6, 4}, {3, 6, 8}, // Second floor
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            // Roof
        	// First floor
        	this.fillWithMetadataBlocks(world, structureBB, 2, 5, 0, 4, 5, 3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	this.fillWithMetadataBlocks(world, structureBB, 1, 5, 0, 1, 5, 3, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), false);
        	this.fillWithMetadataBlocks(world, structureBB, 5, 5, 0, 5, 5, 3, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), false);
        	this.fillWithMetadataBlocks(world, structureBB, 0, 4, 0, 0, 4, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), false);
        	this.fillWithMetadataBlocks(world, structureBB, 6, 4, 0, 6, 4, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), false);
        	this.fillWithMetadataBlocks(world, structureBB, 1, 4, 9, 5, 4, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 2), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 2), false);
        	// Second floor
        	this.fillWithMetadataBlocks(world, structureBB, 3, 10, 3, 3, 10, 9, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	for (int i=0; i<=2; i++) {
        		this.fillWithMetadataBlocks(world, structureBB, 2-i, 10-i, 3, 2-i, 10-i, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), false);
        		this.fillWithMetadataBlocks(world, structureBB, 4+i, 10-i, 3, 4+i, 10-i, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), false);
        	}
        	
        	// Various wooden stairs
        	for (int[] uvwo : new int[][]{
        		{1, 4, 0, 5}, {5, 4, 0, 4}, 
        		{1, 8, 3, 5}, {5, 8, 3, 4}, {2, 9, 3, 5}, {4, 9, 3, 4},
        		{1, 8, 9, 5}, {5, 8, 9, 4}, {2, 9, 9, 5}, {4, 9, 9, 4},
        		{3, 4, 4, 7}, {4, 4, 4, 7}, // Ceiling trim
        		{2, 1, 6, 1}, {2, 1, 7, 1}, // Bench
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
            	{3,3,0,2},
            	{3,3,9,0},
            	{3,8,3,2},
            	{3,3,2,0},
            	{3,3,7,2},
            	{3,7,7,2},
            	{3,7,5,0},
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
            this.placeBlockAtCurrentPosition(world, Blocks.cobblestone, 0, 4, 10, 5, structureBB);
            this.coordsCobblestone = FunctionsVN.addSingleCoordinate(Blocks.cobblestone, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {4, 10, 5});
            
            // Wooden stairway
            for (int[] vw : new int[][]{
            	{1,5},
            	{3,7},
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 2, vw[0], vw[1], structureBB);
            }
            for (int i=0; i<=3; i++) {
            	this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 3), 2, 1+i, 4+i, structureBB);
            }
            
            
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
    
    public static class PlainsCartographer1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	
        public PlainsCartographer1() {}

        public PlainsCartographer1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsCartographer1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsCartographer1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1,2}, {5,2},
            	{1,8}, {5,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 1, uw[1], uw[0], 4, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            for (int u : new int[]{1, 5})
            {
            	this.fillWithMetadataBlocks(world, structureBB, u, 4, 3, u, 4, 7, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            for (int w : new int[]{2, 8})
            {
            	this.fillWithMetadataBlocks(world, structureBB, 2, 4, w, 4, 4, w, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            
            // Floor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            this.fillWithMetadataBlocks(world, structureBB, 2, 0, 3, 4, 0, 7, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Entry floor
            	{3,0,2, 3,0,2}, 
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
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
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
            
            // Roof
        	// First floor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int i=0; i<=2; i++) {
        		this.fillWithMetadataBlocks(world, structureBB, 2-i, 6-i, 1, 2-i, 6-i, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), false);
        		this.fillWithMetadataBlocks(world, structureBB, 4+i, 6-i, 1, 4+i, 6-i, 9, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), false);
        	}
        	this.fillWithMetadataBlocks(world, structureBB, 3, 6, 1, 3, 6, 9, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	// Wooden slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
        	this.fillWithMetadataBlocks(world, structureBB, 3, 7, 1, 3, 7, 9, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);
        	
        	// Various wooden stairs
        	for (int[] uvwo : new int[][]{
        		{1, 4, 1, 5}, {5, 4, 1, 4}, {2, 5, 1, 5}, {4, 5, 1, 4}, // Front trim
        		{1, 4, 9, 5}, {5, 4, 9, 4}, {2, 5, 9, 5}, {4, 5, 9, 4}, // Rear trim
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
            			(GeneralConfig.useVillageColors ? this.townColor2 : 4):(GeneralConfig.useVillageColors ? this.townColor : 0), // Yellow and white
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
    
    public static class PlainsFisherCottage1 extends StructureVillageVN.VNComponent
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
            	"    FFFF  ",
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
    	
        public PlainsFisherCottage1() {}

        public PlainsFisherCottage1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsFisherCottage1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsFisherCottage1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{3,1}, {7,1},
            	{3,5}, {7,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 2, uw[1], uw[0], 6, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int u : new int[]{3, 7})
            {
            	this.fillWithMetadataBlocks(world, structureBB, u, 6, 2, u, 6, 4, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int w : new int[]{1, 5})
            {
            	this.fillWithMetadataBlocks(world, structureBB, 4, 6, w, 6, 6, w, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Floor
            this.fillWithMetadataBlocks(world, structureBB, 3, 1, 1, 7, 1, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            this.fillWithMetadataBlocks(world, structureBB, 5, 2, 2, 6, 2, 4, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 4, 2, 2, 4, 2, 4, Blocks.water, 0, Blocks.water, 0, false);
            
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
            
            // Roof
        	// First floor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int i=0; i<=2; i++) {
        		this.fillWithMetadataBlocks(world, structureBB, 4-i, 8-i, 0, 4-i, 8-i, 6, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 0), false);
        		this.fillWithMetadataBlocks(world, structureBB, 6+i, 8-i, 0, 6+i, 8-i, 6, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, 1), false);
        	}
        	this.fillWithMetadataBlocks(world, structureBB, 5, 8, 0, 5, 8, 6, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	
        	// Various wooden stairs
        	for (int[] uvwo : new int[][]{
        		{3, 6, 0, 5}, {4, 7, 0, 5}, {6, 7, 0, 4}, {7, 6, 0, 4}, // Front trim
        		{3, 6, 6, 5}, {4, 7, 6, 5}, {6, 7, 6, 4}, {7, 6, 6, 4}, // Rear trim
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
    		this.fillWithMetadataBlocks(world, structureBB, 5, 1, 6, 5, 1, 7, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false); // Instead of fences b/c waterlogging
    		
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
    
    public static class PlainsFletcherHouse1 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsFletcherHouse1() {}

        public PlainsFletcherHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsFletcherHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsFletcherHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            // Log Frame
            // Corners
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	{1,4}, {9,4},
            	{1,7}, {9,7},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 1, uw[1], uw[0], 4, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            // Crossbeams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int u : new int[]{1,9})
            {
            	this.fillWithMetadataBlocks(world, structureBB, u, 4, 5, u, 4, 6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            this.fillWithMetadataBlocks(world, structureBB, 2, 4, 7, 8, 4, 7, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            
            // Floor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            this.fillWithMetadataBlocks(world, structureBB, 4, 0, 3, 6, 0, 3, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 3, 0, 4, 7, 0, 4, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 2, 0, 5, 8, 0, 6, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 5, 0, 2, structureBB);
            
            // Cobblestone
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
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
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
            
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Front awning
        		{3, 4, 2, 0}, {4, 5, 2, 0}, {6, 5, 2, 1}, {7, 4, 2, 1},
        		// Front roof
        		{2, 4, 3, 0}, {3, 5, 3, 0}, {4, 6, 3, 0}, {6, 6, 3, 1}, {7, 5, 3, 1}, {8, 4, 3, 1},
        		{3, 5, 4, 3}, {4, 6, 4, 0}, {6, 6, 4, 1}, {7, 5, 4, 3},
        		{4, 6, 5, 3}, {6, 6, 5, 3},
        		// Back roof
        		{4, 6, 6, 2}, {6, 6, 6, 2},
        		{3, 5, 7, 2}, {4, 6, 7, 0}, {6, 6, 7, 1}, {7, 5, 7, 2},
        		{3, 5, 8, 0}, {4, 6, 8, 0}, {6, 6, 8, 1}, {7, 5, 8, 1},
        		// Left roof
        		{0, 4, 3, 3}, {0, 5, 4, 3}, {0, 6, 5, 3}, {0, 6, 6, 2}, {0, 5, 7, 2}, {0, 4, 8, 2},
        		{1, 4, 3, 3}, {1, 5, 4, 3}, {1, 6, 5, 3}, {1, 6, 6, 2}, {1, 5, 7, 2}, {1, 4, 8, 2},
        		{2, 5, 4, 3}, {2, 6, 5, 3}, {2, 6, 6, 2}, {2, 5, 7, 2}, {2, 4, 8, 2},
        		{3, 6, 5, 3}, {3, 6, 6, 2},
        		// Right roof
        		{7, 6, 5, 3}, {7, 6, 6, 2},
        		{8, 5, 4, 3}, {8, 6, 5, 3}, {8, 6, 6, 2}, {8, 5, 7, 2}, {8, 4, 8, 2},
        		{9, 4, 3, 3}, {9, 5, 4, 3}, {9, 6, 5, 3}, {9, 6, 6, 2}, {9, 5, 7, 2}, {9, 4, 8, 2},
        		{10, 4, 3, 3}, {10, 5, 4, 3}, {10, 6, 5, 3}, {10, 6, 6, 2}, {10, 5, 7, 2}, {10, 4, 8, 2},
        		
        		
        		// Left roof trim
        		{0, 4, 4, 6}, {0, 5, 5, 6}, {0, 5, 6, 7}, {0, 4, 7, 7},
        		// Right roof trim
        		{10, 4, 4, 6}, {10, 5, 5, 6}, {10, 5, 6, 7}, {10, 4, 7, 7},
        		// Back roof trim
        		{3, 4, 8, 5}, {4, 5, 8, 5}, {6, 5, 8, 4}, {7, 4, 8, 4},
        		
        		
        		// Interior supports
        		{3, 5, 5, 0}, {3, 5, 6, 0},
        		{7, 5, 5, 1}, {7, 5, 6, 1},
        		
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	this.fillWithMetadataBlocks(world, structureBB, 5, 6, 3, 5, 6, 8, biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);
        	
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
            this.fillWithMetadataBlocks(world, structureBB, 4, 1, 5, 6, 1, 5, Blocks.carpet, (GeneralConfig.useVillageColors ? this.townColor2 : 4), Blocks.carpet, (GeneralConfig.useVillageColors ? this.townColor2 : 4), false); // Yellow
            
            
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
            this.placeBlockAtCurrentPosition(world, Blocks.wool, (GeneralConfig.useVillageColors ? this.townColor2 : 4), 5, 4, 0, structureBB); // Yellow
            this.placeBlockAtCurrentPosition(world, Blocks.wool, (GeneralConfig.useVillageColors ? this.townColor : 0), 5, 4, 1, structureBB); // White
            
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
    
    
    
    // --- Large Farm --- //
    
    public static class PlainsLargeFarm1 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	private static final int STRUCTURE_WIDTH = 9;
    	public static final int STRUCTURE_HEIGHT = 6;
    	private static final int STRUCTURE_DEPTH = 13;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsLargeFarm1() {}

        public PlainsLargeFarm1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsLargeFarm1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsLargeFarm1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	// Establish top and filler blocks, substituting Grass and Dirt if they're null
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear above and make foundation
            for (int u = 0; u < STRUCTURE_WIDTH; ++u) {for (int w = 0; w < STRUCTURE_DEPTH; ++w) {
            		
        		this.clearCurrentPositionBlocksUpwards(world, u, GROUND_LEVEL+1, w, structureBB); // Clear above
    			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB); // Foundation
    			// Ground-level blocks
    			if(u==0 || u==(STRUCTURE_WIDTH-1) || w==0 || w==(STRUCTURE_DEPTH-1) )
    			{
    				this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, u, GROUND_LEVEL, w, structureBB);
    			}
    			else
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, u, GROUND_LEVEL, w, structureBB);
    			}
            }}
            // Place one non-moistened tilled block
            this.placeBlockAtCurrentPosition(world, Blocks.farmland, 0, 7, GROUND_LEVEL, 2, structureBB);
            
            
            // Log Frame interior
            this.fillWithMetadataBlocks(world, structureBB, 1, 0, 6, STRUCTURE_WIDTH-2, 0, 6, biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            // Water
            for (int w : new int[]{3,9}) {
            	this.fillWithMetadataBlocks(world, structureBB, 1, 0, w, STRUCTURE_WIDTH-2, 0, w, Blocks.water, 0, Blocks.water, 0, false);
            }
            
            
        	// Crops
        	Random cropRandomFromXYZ = new Random();
        	cropRandomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(
							this.getBoundingBox().minX,
							this.getBoundingBox().minY,
							this.getBoundingBox().minZ
							)
        			);
            for (int[] uvwm : new int[][]{
            	{1,1,11, 0}, {2,1,11, 7}, {3,1,11, 7}, {4,1,11, 7}, {5,1,11, 7}, {6,1,11, 7}, {7,1,11, 0}, 
            	{1,1,10, 7}, {2,1,10, 7}, {3,1,10, 3}, {4,1,10, 1}, {5,1,10, 7}, {6,1,10, 1}, {7,1,10, 0}, 
            	
            	{1,1,8, 1}, {2,1,8, 6}, {3,1,8, 2}, {4,1,8, 0}, {5,1,8, 0}, {6,1,8, 7}, {7,1,8, 7}, 
            	{1,1,7, 0}, {2,1,7, 0}, {3,1,7, 1}, {4,1,7, 0}, {5,1,7, 0}, {6,1,7, 0}, {7,1,7, 0}, 

            	{1,1,5, 0}, {2,1,5, 0}, {3,1,5, 1}, {4,1,5, 1}, {5,1,5, 0}, {6,1,5, 1}, {7,1,5, 0}, 
            	{1,1,4, 0}, {2,1,4, 1}, {3,1,4, 0}, {4,1,4, 0}, {5,1,4, 1}, {6,1,4, 0}, {7,1,4, 0}, 

            	{1,1,2, 0}, {2,1,2, 0}, {3,1,2, 0}, {4,1,2, 0}, {5,1,2, 1}, {6,1,2, 0}, {7,1,2, 0}, 
            	{1,1,1, 0}, {2,1,1, 0}, {3,1,1, 0}, {4,1,1, 0}, {5,1,1, 0}, {6,1,1, 0}, {7,1,1, 0}, 
            	}) {
            	CropAndSoilBlockstates cropstate = StructureVillageVN.chooseRandomCrop(this.villageType, uvwm[3], cropRandomFromXYZ);
                // If this crop must be planted on something other than farmland, place it now
                if (cropstate.getSoilBlock() != null) {this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), 0, uvwm[0], uvwm[1]-1, uvwm[2], structureBB);}
                // Place the crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, do nothing
            Block compostBin = ModObjects.chooseModComposterBlock();
            if (compostBin != null)
            {
            	this.placeBlockAtCurrentPosition(world, compostBin, 0, 1, 1, 1, structureBB); this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 1, 0, 1, structureBB);
            	this.placeBlockAtCurrentPosition(world, compostBin, 0, 1, 1, 11, structureBB); this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 1, 0, 11, structureBB);
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u=0;
            	int w=3;
            	int v= 1;
            	
            	while (w==3 || w==9 || (u==1 && (w==1 || w==11)))
            	{
            		u = random.nextInt(STRUCTURE_WIDTH);
                	w = 1+random.nextInt(STRUCTURE_DEPTH-2);
            	}
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 1, 0);
    			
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
    
    
    
    // --- Plains Large Library --- //
    
    public static class PlainsLibrary1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"                 ",
            	" FFFFFFFFFFFFFFF ",
            	" FFFFFFFFFFFFFFF ",
            	" FFFFFFFFFFFFFFF ",
            	" FFFFFFFFFFFFFFF ",
            	" FFFFFFFFFFFFFFF ",
            	" FFFFFFFFFFFFFFF ",
            	" FFFFFFFFFFFFFFF ",
            	"      FFFFF      ",
            	"       FFF       ",
            	"        F        ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsLibrary1() {}
        
        public PlainsLibrary1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsLibrary1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsLibrary1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1,0,3, 5,0,9},
            	{11,0,3, 15,0,9},
            	// Front door
            	{6,0,2, 10,0,9},
            	{7,0,1, 9,0,1},
            	{6,1,2, 6,3,2}, {10,1,2, 10,3,2},
            	{7,1,1, 7,3,1}, {9,1,1, 9,3,1},
            	// Interior stairs
            	{5,1,5, 5,2,5}, {11,1,5, 11,2,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
        	for (int[] uvw : new int[][]{
        			{8, 3, 1},
        			{4, 1, 5},
        			{12, 1, 5},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
                this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            }	

            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left and right walls
            	{1,1,4, 1,6,8},
            	{15,1,4, 15,6,8},
            	// Front walls
            	{2,1,3, 4,5,3}, {12,1,3, 14,5,3}, {6,4,3, 10,6,3}, {7,8,3, 9,8,3},
            	// Back wall
            	{2,1,9, 14,5,9}, 
            	// Platform
            	{7,3,2, 9,3,2}, {6,3,3, 10,3,5},
            	// Interior plank beams
            	{2,6,4, 5,6,4}, {11,6,4, 14,6,4}, {2,6,8, 14,6,8},
            	{2,7,4, 6,7,5}, {10,7,4, 14,7,5}, {2,7,7, 14,7,7}, {0,8,6, 16,8,6},
            	{8,9,2, 8,9,5}, {7,8,4, 7,8,5}, {9,8,4, 9,8,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            // Log frame
            // Exterior corners
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uw : new int[][]{{1,3},{1,9},{15,3},{15,9}})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 5, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            // Interior corners
            for(int[] uw : new int[][]{{5,3},{11,3}})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 6, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            // Across beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{2,4,3, 4,4,3},
            	{12,4,3, 14,4,3},
            	{6,7,3, 10,7,3},
            	{2,4,9, 14,4,9},
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            for(int u : new int[]{3,5,7,9,11,13}){
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, u, 2, 9, structureBB);
            }
            // Along beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for(int[] uvwuvw : new int[][]{
            	{1,4,4, 1,4,8},
            	{1,7,5, 1,7,7},
            	{15,4,4, 15,4,8},
            	{15,7,5, 15,7,7},
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            for (int u : new int[]{1,15}) {for (int w : new int[]{5,7}) {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAlongBlock, biomeLogHorAlongMeta, u, 2, w, structureBB);
            }}
            
            // Windows
        	for (int[] uw : new int[][]{
        		{3, 3}, {13, 3}, // Front wall
        		{1, 6}, {15, 6}, // Left and right walls
        		{4, 9}, {8, 9}, {12, 9}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], 2, uw[1], structureBB);
            }
            
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Left roof
        		{0,5,2, 4,5,2, 3}, {0,6,3, 4,6,3, 3}, {0,7,4, 4,7,4, 3}, {0,8,5, 5,8,5, 3},
        		// Right roof
        		{12,5,2, 16,5,2, 3}, {12,6,3, 16,6,3, 3}, {12,7,4, 16,7,4, 3}, {11,8,5, 16,8,5, 3},
        		// Back roof
        		{0,5,10, 16,5,10, 2}, {0,6,9, 16,6,9, 2}, {0,7,8, 16,7,8, 2}, {0,8,7, 16,8,7, 2}, {7,9,6, 9,9,6, 2},
        		// Front roof
        		{5,7,2, 5,7,4, 0}, {11,7,2, 11,7,4, 1},
        		{6,8,2, 6,8,5, 0}, {10,8,2, 10,8,5, 1},
        		{7,9,2, 7,9,5, 0}, {9,9,2, 9,9,5, 1},
        		// Trim
        		{6,7,2, 6,7,2, 1+4}, {10,7,2, 10,7,2, 0+4}, {7,8,2, 7,8,2, 1+4}, {9,8,2, 9,8,2, 0+4},
        		{0,5,3, 0,5,3, 2+4}, {0,5,9, 0,5,9, 3+4}, {0,6,4, 0,6,4, 2+4}, {0,6,8, 0,6,8, 3+4}, {0,7,5, 0,7,5, 2+4}, {0,7,7, 0,7,7, 3+4},
        		{16,5,3, 16,5,3, 2+4}, {16,5,9, 16,5,9, 3+4}, {16,6,4, 16,6,4, 2+4}, {16,6,8, 16,6,8, 3+4}, {16,7,5, 16,7,5, 2+4}, {16,7,7, 16,7,7, 3+4},
        		// Interior between doors
        		{8,4,4, 8,4,4, 2},
        		// Benches
        		{2,1,7, 2,1,8, 1}, {3,1,8, 4,1,8, 3},
        		{14,1,7, 14,1,8, 0}, {12,1,8, 13,1,8, 3},
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            }
        	
        	// Torches
            for (int[] uvwo : new int[][]{
            	{1,2,2,2}, {15,2,2,2}, {7,2,0,2}, {9,2,0,2}, // Front
            	{6,2,10,0}, {10,2,10,0}, // Back
            	{6,3,6,0}, {10,3,6,0}, // Floor separation
            	{2,5,6,1}, {14,5,6,3}, // Upper interior walls
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	// Interior
        	// Various stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		// Left
        		{3,1,5, 0}, {4,2,5, 0}, {5,3,5, 0},
        		// Right
        		{13,1,5, 1}, {12,2,5, 1}, {11,3,5, 1},
        		// Front door
        		{8,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,1,8, 7,1,8}, {6,2,8, 6,2,8},
            	{9,1,8, 11,1,8}, {10,2,8, 10,2,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);	
            }
        	
            // Lecterns
        	/*
            blockObject = ModObjects.chooseModLectern(); Block lecternBlock = (Block) blockObject[0]; int lecternMeta = (Integer) blockObject[1];
            for (int u : new int[]{6, 10})
            {
            	this.placeBlockAtCurrentPosition(world, lecternBlock, lecternMeta, u, 1, 5, structureBB);
            }
            */
            
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{6,1,5, 1},
            	{10,1,5, 3},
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
            	{8, 1, 1, 2, 1, 0},
            	{7, 4, 3, 2, 1, 0},
            	{9, 4, 3, 2, 1, 1},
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
            this.fillWithMetadataBlocks(world, structureBB, 7, 4, 1, 9, 4, 1, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            for (int u : new int[]{6,10}) {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, u, 4, 2, structureBB);
            }
            
            
            // Clear path for easier entry
        	for (int[] uvw : new int[][]{
        		{8, GROUND_LEVEL, -1}, 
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
                	u=6+random.nextInt(5);
                	v=4;
                	w=5;
            	}
            	else
            	{
            		// Downstairs
                	u=3+random.nextInt(11);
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
    
    
    
    // --- Plains Small Library --- //
    
    public static class PlainsLibrary2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsLibrary2() {}
        
        public PlainsLibrary2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsLibrary2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsLibrary2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,0,3, 6,0,4},
            	// Front
            	{2,1,2, 2,2,2}, {4,1,2, 4,2,2}, {6,1,2, 6,2,2}, {2,3,2, 6,3,2}, 
            	// Back
            	{2,2,6, 2,2,6}, {4,2,6, 4,2,6}, {6,2,6, 6,2,6}, {2,1,6, 6,1,6}, {2,3,6, 6,3,6}, 
            	// Left
            	{1,1,3, 1,1,5}, {1,2,3, 1,2,3}, {1,2,5, 1,2,5}, {1,3,3, 1,3,5}, 
            	// Right
            	{7,1,3, 7,1,5}, {7,2,3, 7,2,3}, {7,2,5, 7,2,5}, {7,3,3, 7,3,5}, 
            	// Under bookshelves
            	{2,0,5, 3,0,5},
            	// Foot of stairs
            	{6,0,5, 6,0,5},
            	// Under doors
            	{3,0,2, 3,0,2},
            	{5,0,2, 5,0,2},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);	
            }
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Second floor
            	
            	// Floor
            	{2,4,3, 6,4,4},
            	// Front
            	{2,5,2, 6,7,2},
            	// Back
            	{2,5,6, 6,7,6},
            	// Left
            	{1,5,3, 1,7,5},
            	// Right
            	{7,5,3, 7,7,5},
            	// Balcony
            	{2,4,1, 6,4,1},
            	// Corner of second floor
            	{6,4,5, 6,4,5},
            	// Stairs
            	{4,1,5, 4,1,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            // Logs
            // Vertical beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,1,2, 1,3,2}, {1,5,2, 1,6,2}, 
            	{1,1,6, 1,3,6}, {1,5,6, 1,6,6},
            	{7,1,2, 7,3,2}, {7,5,2, 7,6,2}, 
            	{7,1,6, 7,3,6}, {7,5,6, 7,6,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            // Across beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{2,4,0, 6,4,0},
            	{1,4,2, 7,4,2},
            	{3,8,2, 5,8,2},
            	{1,4,6, 7,4,6},
            	{3,8,6, 5,8,6},
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Along beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for(int[] uvwuvw : new int[][]{
            	{1,4,3, 1,4,5},
            	{7,4,3, 7,4,5},
            	{4,9,1, 4,9,7},
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            for (int u : new int[]{1,7}) {
            	this.placeBlockAtCurrentPosition(world, biomeLogHorAlongBlock, biomeLogHorAlongMeta, u, 4, 1, structureBB);
            }
            
            // Windows
        	for (int[] uvw : new int[][]{
        			{1,2,4}, {1,6,4},
        			{7,2,4}, {7,6,4},
        			{3,2,6}, {5,2,6}, {3,6,6}, {5,6	,6},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Roof
        		{0,6,1, 0,6,2, 0}, {8,6,1, 8,6,2, 1},
        		{0,6,6, 0,6,7, 0}, {8,6,6, 8,6,7, 1}, 
        		{1,7,1, 1,7,2, 0}, {7,7,1, 7,7,2, 1}, 
        		{1,7,6, 1,7,7, 0}, {7,7,6, 7,7,7, 1}, 
        		{2,8,1, 2,8,7, 0}, {6,8,1, 6,8,7, 1}, 
        		{3,9,1, 3,9,7, 0}, {5,9,1, 5,9,7, 1}, 
        		// Side awning
        		{0,7,3, 0,7,5, 0}, {8,7,3, 8,7,5, 1}, 
        		// Roof trim
        		{1,6,1, 1,6,1, 5}, {7,6,1, 7,6,1, 4}, 
        		{2,7,1, 2,7,1, 5}, {6,7,1, 6,7,1, 4}, 
        		{3,8,1, 3,8,1, 5}, {5,8,1, 5,8,1, 4}, 
        		{1,6,7, 1,6,7, 5}, {7,6,7, 7,6,7, 4}, 
        		{2,7,7, 2,7,7, 5}, {6,7,7, 6,7,7, 4}, 
        		{3,8,7, 3,8,7, 5}, {5,8,7, 5,8,7, 4}, 
        		// Roof awning trims
        		{0,6,3, 0,6,3, 6}, {0,6,5, 0,6,5, 7},
        		{8,6,3, 8,6,3, 6}, {8,6,5, 8,6,5, 7}, 
        		// Inside stairs
        		{5,1,5, 5,1,5, 1}, 
        		{4,2,5, 4,2,5, 1},
        		{3,3,5, 3,3,5, 1},
        		{2,4,5, 2,4,5, 1}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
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
            	{1,5,1, 1,5,1}, {7,5,1, 7,5,1}, 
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
    
	
	
	// --- Plains Mansion --- //
	// designed by THASSELHOFF, Unspoken1807, and AstroTibs

	public static class PlainsMansion extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			" FFFFFFFFF     ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			"FFFFFFFFFFFFFF ",
    			" FFFFFFFFFFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+2+4; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 7;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public PlainsMansion() {}

		public PlainsMansion(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static PlainsMansion buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new PlainsMansion(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{5,0,17, 2}, 
            	{0,0,9, 0}, 
            	{4,0,0, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
    		
    		
    		// Cobblestone
    		for(int[] uvwuvw : new int[][]{
    			// Foundation
    			{1,0,16, 12,0,16}, 
    			{1,0,10, 1,0,15}, 
    			{1,0,7, 5,0,9}, 
    			{2,0,4, 2,0,6}, {12,0,4, 12,0,15}, 
    			{2,0,1, 12,0,3}, 
    			// Front wall
    			{2,8,3, 12,8,3}, 
    			{2,7,3, 3,7,3}, {7,7,3, 7,7,3}, {11,7,3, 12,7,3}, 
    			{2,5,3, 12,6,3}, 
    			// Left wall
    			{2,8,4, 2,8,7}, {2,8,8, 2,8,16}, 
    			{2,7,4, 2,7,4}, 
    			{2,5,4, 2,6,6}, {2,6,7, 2,6,7}, 
    			{1,7,8, 1,7,11}, {1,7,15, 1,7,16}, 
    			{1,6,7, 1,6,16}, 
    			{1,5,11, 1,5,16}, 
    			// Right wall
    			{12,8,4, 12,8,16}, 
    			{12,7,4, 12,7,4}, {12,7,8, 12,7,11}, {12,7,15, 12,7,16}, 
    			{12,5,4, 12,6,16}, 
    			// Back wall
    			{2,8,16, 11,8,16}, 
    			{2,7,16, 2,7,16}, {7,7,16, 7,7,16}, {11,7,16, 11,7,16}, 
    			{2,5,16, 11,6,16}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
    			this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
    		}
            
        	
            // Stained Terracotta (White), part 1
        	for (int[] uvwuvwc : new int[][]{
        		// Front wall
        		{4,8,4, 10,8,4}, 
        		{7,7,4, 7,7,4}, 
        		{4,5,4, 10,6,4}, 
        		{3,4,3, 11,4,7}, {5,4,8, 11,4,15}, 
        		{3,3,3, 5,3,3}, {9,3,3, 11,3,3}, 
        		{3,1,3, 5,1,3}, {9,1,3, 11,1,3}, 
        		// Left wall
        		{2,8,8, 2,8,15}, 
        		{2,7,8, 2,7,11}, {2,7,15, 2,7,15}, 
        		{2,6,8, 2,6,15}, 
        		{2,5,10, 5,5,11}, 
        		{3,8,4, 3,8,7}, 
        		{3,7,4, 3,7,4}, 
        		{3,5,4, 3,6,7}, 
        		{1,5,7, 2,5,7}, {1,5,8, 1,5,10}, 
        		{2,1,3, 2,4,7},                 {1,4,11, 1,4,12}, {1,3,13, 1,4,15}, 
        		{1,1,7, 1,3,8}, {1,3,9, 1,3,9}, {1,1,10, 1,3,12}, {1,1,13, 1,1,15}, 
        		// Right wall
        		{11,8,4, 11,8,14}, 
        		{11,7,4, 11,7,4}, {11,7,8, 11,7,8}, {11,7,10, 11,7,11}, 
        		{11,5,4, 11,6,8}, {11,5,10, 11,6,14}, 
        		{12,3,3, 12,4,15}, 
        		{12,2,3, 12,2,4}, {12,2,8, 12,2,10}, {12,2,14, 12,2,15}, 
        		{12,1,3, 12,1,15}, 
        		{11,1,9, 11,3,10}, 
        		// Back wall
        		{3,8,15, 11,8,15}, 
        		{11,7,15, 11,7,15}, {7,7,15, 7,7,15}, 
        		{3,6,15, 11,6,15}, 
        		{7,5,15, 11,5,15}, 
        		{1,3,16, 12,4,16}, 
        		{11,2,16, 12,2,16}, {1,1,16, 4,2,16}, {6,1,16, 7,2,16}, 
        		{8,1,16, 12,1,16}, 
        		// Downstairs stairwell and bathroom front wall
        		{3,3,7, 3,3,7}, 
        		{3,2,7, 4,2,7}, 
        		{3,1,7, 5,1,7},
        		// Kitchen wall
        		{7,1,9, 7,3,9}, {7,3,14, 7,3,14}, {7,1,15, 7,3,15}, 
        		// Bathroom/back room divider wall
        		{4,1,12, 6,3,12}, 
        		// Bathroom back wall
        		{2,1,10, 3,3,10}, 
        		// Laundry room ceiling
        		{2,4,10, 4,4,15}, 
        		// Upstairs
        		{7,5,5, 7,8,8}, {7,5,11, 7,5,14}, 
        		{3,8,9, 4,8,9}, 
        		{3,7,9, 3,7,9}, 
        		{5,5,8, 5,5,8}, 
        		{3,8,11, 3,8,11}, {6,8,11, 6,8,11}, {8,8,11, 8,8,11}, 
        		{3,6,11, 3,6,11}, 
        		{10,5,10, 10,8,10}, {10,8,9, 10,8,9}, 
        		{7,6,11, 7,8,14}, 
        		// Roof
        		{2,9,9, 2,9,15}, {3,9,4, 11,9,15}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? townColor : 0, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? townColor : 0, false);
            }
            
            
        	// Wool
        	for(int[] uvwuvw : new int[][]{
        		// Downstairs floor
        		{3,0,4, 5,0,6, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,0,4, 11,0,8, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		// Couch
        		{9,1,5, 9,1,7, GeneralConfig.useVillageColors ? this.townColor2 : 4}, // Yellow
        		// Upstairs floor
        		{4,5,5, 6,5,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,5,5, 10,5,7, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{6,5,8, 6,5,15, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{7,5,9, 7,5,10, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{8,5,8, 8,5,14, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{9,5,9, 9,5,14, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{10,5,9, 11,5,14, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		{2,5,12, 5,5,15, GeneralConfig.useVillageColors ? this.townColor : 0}, // White
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.wool, uvwuvw[6], Blocks.wool, uvwuvw[6], false);	
            }
    		
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{4,7,3, 4,7,4}, {6,7,3, 6,7,4}, {8,7,3, 8,7,4}, {10,7,3, 10,7,4}, 
            	{3,2,3, 3,2,3}, {5,2,3, 5,2,3}, {9,2,3, 9,2,3}, {11,2,3, 11,2,3}, 
            	{6,1,3, 6,3,3}, {7,3,3, 7,3,3}, {8,1,3, 8,3,3}, 
            	// Left wall
            	{1,7,14, 2,7,14}, {1,7,12, 2,7,12}, {2,7,7, 3,7,7}, {2,7,5, 3,7,5}, 
            	{1,4,10, 1,4,10}, {1,4,7, 1,4,7}, 
            	{1,2,15, 1,2,15}, {1,2,13, 1,2,13}, 
            	// Right wall
            	{11,7,5, 12,7,5}, {11,7,7, 12,7,7}, {11,7,12, 12,7,12}, {11,7,14, 12,7,14}, 
            	{12,2,5, 12,2,5}, {12,2,7, 12,2,7}, {12,2,11, 12,2,11}, {12,2,13, 12,2,13}, 
            	// Back wall
            	{10,7,15, 10,7,16}, {8,7,15, 8,7,16}, {6,7,15, 6,7,16}, {3,7,15, 3,7,16}, 
            	{10,2,16, 10,2,16}, {8,2,16, 8,2,16}, 
            	// Kitchen door
            	{8,1,9, 8,3,9}, {9,3,9, 9,3,9}, {10,1,9, 10,3,9}, 
            	// Kitchen counters and cabinets
            	{8,3,15, 10,3,15}, 
            	{8,1,15, 8,1,15}, {10,1,15, 10,1,15}, 
            	// Stairwell
            	{2,2,8, 2,2,8}, 
            	{2,1,8, 4,1,8}, 
            	// Back floor
            	{2,0,10, 11,0,15}, 
            	{6,0,9, 11,0,9}, 
            	// Upstairs bathroom floor
            	{10,5,9, 11,5,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{2,4,2, 12,4,2}, 
            	// Above side chest
            	{2,2,9, 2,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front awning
            	{2,4,1, 12,4,1}, 
            	// Couch
            	{10,1,5, 10,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Porch chairs
        		{9,1,2, 9,1,2, 1}, {11,1,2, 11,1,2, 0}, 
        		// Front desk chair
        		{4,1,5, 4,1,5, 0}, 
        		// Stairwell
        		{3,3,9, 3,3,9, 0}, {4,4,9, 4,4,9, 0}, {5,5,9, 5,5,9, 0}, 
        		{3,2,8, 3,2,8, 1}, 
        		{5,1,8, 5,1,8, 1}, 
        		// Kitchen
        		{8,1,12, 8,1,12, 3+4}, 
        		{8,1,11, 8,1,11, 2+4}, {10,1,11, 10,1,12, 1}, 
        		// Back awning
        		{6,3,17, 6,3,17, 1}, {5,3,17, 5,3,17, 2}, {4,3,17, 4,3,17, 0}, 
        		// Left side lower roof
        		{0,5,11, 0,5,11, 2}, 
        		{0,5,7, 0,5,10, 0}, {0,5,6, 1,5,6, 3}, 
        		// Roof
        		{1,9,16, 12,9,16, 2}, 
        		{1,9,8, 1,9,15, 0}, {12,9,4, 12,9,15, 1}, 
        		{2,9,4, 2,9,7, 0}, {2,9,8, 2,9,8, 3}, 
        		{2,9,3, 12,9,3, 3}, 
        		
        		{0,8,17, 13,8,17, 2}, 
        		{0,8,8, 0,8,16, 0}, {13,8,3, 13,8,16, 1}, 
        		{0,8,7, 0,8,7, 3}, {1,8,3, 1,8,7, 0}, 
        		{1,8,2, 13,8,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
    		
    		
    		// Fences
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
    		for (int[] uvwuvw : new int[][]{
    			// Front awning posts
    			{2,1,1, 2,3,1}, {5,1,1, 5,3,1}, {9,1,1, 9,3,1}, {12,1,1, 12,3,1}, 
    			// Front porch table
    			{10,1,2, 10,1,2}, 
    			// Stairwell railings
    			{4,3,7, 4,3,7}, {5,2,7, 5,2,7}, 
    			// Kitchen table
    			{11,1,11, 11,1,12}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
    		}
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		// Downstairs desk
            	{3,1,4, 3,3,4}, {3,3,5, 3,3,5}, {3,1,6, 3,3,6}, 
            	// upstairs
            	{6,6,5, 6,6,6}, {6,6,14, 6,6,14}, {10,6,14, 10,6,14}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
    		
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeafMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{2,0,0, 3,1,0}, {5,0,0, 12,0,0}, 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], 
        				biomeLeavesBlock, biomeLeafMeta,
        				biomeLeavesBlock, biomeLeafMeta, 
        				false);
            }
        	
        	
        	// Andesite wall - not biome adjusted
        	Object[] andesiteWallObject = ModObjects.chooseModAndesiteWallBlock();
        	if (andesiteWallObject==null) {andesiteWallObject = new Object[]{Blocks.cobblestone_wall, 0};}
        	Block andesiteWallBlock=(Block)andesiteWallObject[0]; int andesiteWallMeta=(Integer)andesiteWallObject[1];
        	for(int[] uvwuvw : new int[][]{
            	{5,3,13, 5,3,13}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], andesiteWallBlock, andesiteWallMeta, andesiteWallBlock, andesiteWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(andesiteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
    		// Polished Andesite -  not biome adjusted
    		blockObject = ModObjects.chooseModPolishedAndesiteObject();
    		if (blockObject==null) // Try polished stone
    		{
    			blockObject = ModObjects.chooseModSmoothStoneBlockObject(); // Guarantees a vanilla stone if this fails
    		};
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomePolishedAndesiteBlock = (Block)blockObject[0]; int biomePolishedAndesiteMeta = (Integer)blockObject[1];
    		for (int[] uvw : new int[][]{
    			{5,2,13}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomePolishedAndesiteBlock, biomePolishedAndesiteMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{11,3,15, 11,3,15}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper, isVertical
            	// Porch table
            	{10,2,2, 2, 0, 0}, 
            	// Front wall
            	{4,7,2, 2, 0, 1}, {6,7,2, 2, 0, 1}, {8,7,2, 2, 0, 1}, {10,7,2, 2, 0, 1}, 
            	{3,2,2, 2, 0, 1}, {5,2,2, 2, 0, 1}, {9,2,2, 2, 0, 1}, {11,2,2, 2, 0, 1}, 
            	// Left wall
            	{0,7,14, 3, 0, 1}, {0,7,12, 3, 0, 1}, {1,7,7, 6, 0, 1}, {1,7,5, 3, 0, 1}, 
            	{0,4,10, 3, 0, 1}, {0,4,8, 3, 0, 1}, 
            	{0,2,15, 3, 0, 1}, {0,2,13, 3, 0, 1}, 
            	// Right wall
            	{13,7,5, 1, 0, 1}, {13,7,7, 1, 0, 1}, {13,7,12, 1, 0, 1}, {13,7,14, 1, 0, 1}, 
            	{13,2,5, 1, 0, 1}, {13,2,7, 1, 0, 1}, {13,2,11, 1, 0, 1}, {13,2,13, 1, 0, 1}, 
            	// Back wall
            	{10,7,17, 0, 0, 1}, {8,7,17, 0, 0, 1}, {6,7,17, 0, 0, 1}, {3,7,17, 0, 0, 1}, 
            	{10,2,17, 0, 0, 1}, {8,2,17, 0, 0, 1}, 
            	// Kitchen
            	{8,3,14, 2, 1, 1}, {9,3,14, 2, 1, 1}, {10,3,14, 2, 1, 1}, 
            	{11,2,15, 2, 1, 0}, 
            	{11,2,12, 3, 0, 0}, 
            	{11,2,11, 3, 0, 0}, 
            	// Laundry room
            	{3,3,15, 2, 0, 0}, {4,3,15, 2, 0, 0}, 
            	{2,3,11, 0, 0, 0}, {3,3,11, 0, 0, 0}, 
            	{2,2,11, 0, 0, 0}, {3,2,11, 0, 0, 0}, 
            	// Upstairs
            	{3,7,12, 0, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{5,7,3}, {9,7,3}, 
        		{4,2,3}, {10,2,3}, 
        		// Left windows
        		{1,7,13}, {2,7,6}, 
        		{1,4,9}, {1,4,8}, 
        		{1,2,14}, 
        		// Right windows
        		{12,7,6}, {12,7,13}, 
        		{12,2,6}, {12,2,12}, 
        		// Back windows
        		{9,7,16}, {5,7,16}, {4,7,16}, 
        		{9,2,16}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{6,2,13, 0}, 
            	{5,1,13, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
        	
            // Cauldrons
        	for (int[] uvwuvw : new int[][]{
        		{11,6,9}, 
        		{4,1,10}, {6,1,13}, {9,1,15}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, 3, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
        	
            // Lecterns
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{9,6,7, 2},
            	{3,1,5, 1},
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
            
            
            // Smoker
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{11,1,15, 2}
            	})
            {
            	blockObject = ModObjects.chooseModSmokerBlock(uvwo[3], this.coordBaseMode); Block smokerBlock = (Block) blockObject[0]; int smokerMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, smokerBlock, smokerMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
    		
            
    		// Loom
    		for (int[] uvwo : new int[][] { // Orientation:0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    			{3,6,13, 1}
    		})
    		{
    			blockObject = ModObjects.chooseModLoom(uvwo[3], this.coordBaseMode, this.materialType.woodMeta); Block loomBlock = (Block)blockObject[0]; int loomMeta = ((Integer)blockObject[1]).intValue();
    			this.placeBlockAtCurrentPosition(world, loomBlock, loomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
            
        	
        	// Cartography Table
        	blockObject = ModObjects.chooseModCartographyTable(this.materialType.woodMeta); Block cartographyTableBlock = (Block) blockObject[0]; int cartographyTableMeta = (Integer) blockObject[1];
            for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,6,14}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, cartographyTableBlock, cartographyTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Flower pots
            int[] flowerPotContents = new int[] {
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
        	for(int[] uvwm : new int[][]{
        		{6,7,14, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{10,6,13, 0, GeneralConfig.useVillageColors ? this.townColor3 : 13}, // Green
            	{9,6,13, 0, GeneralConfig.useVillageColors ? this.townColor3 : 13}, // Green
            	{4,6,6, 0, GeneralConfig.useVillageColors ? this.townColor3 : 13}, // Green
            	{10,6,6, 0, GeneralConfig.useVillageColors ? this.townColor3 : 13}, // Green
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
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Desk chair
        		{4,1,4, 2}, {5,1,5, 1}, {4,1,6, 0}, 
        		// Sofa
        		{10,1,4, 2}, {10,1,8, 0}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Living room
            	{7,3,8, 2}, 
            	// Kitchen
            	{8,2,12, -1}, {11,3,14, 3}, 
            	// Laundry room
            	{4,3,13, 0}, 
            	// Downstairs bathroom
            	{4,2,10, 1}, 
            	// Upstairs hallway
            	{9,8,9, 3}, 
            	// Upstairs bathroom
            	{11,7,9, 3}, 
            	// Back-right bedroom
            	{8,8,13, 1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Stained Terracotta (White), part 2
        	for (int[] uvwuvwc : new int[][]{
        		// Front wall
        		// Left wall
        		// Right wall 
        		// Back wall 
        		// Downstairs stairwell and bathroom front wall 
        		{4,3,9, 6,3,9}, 
        		{3,1,9, 5,2,9}, 
        		// Kitchen wall 
        		{7,1,10, 7,3,13}, 
        		// Bathroom/back room divider wall
        		{4,1,11, 6,3,11}, 
        		// Bathroom back wall
        		// Laundry room ceiling
        		// Upstairs 
        		{4,5,8, 4,5,8}, 
        		{3,6,10, 3,8,10}, {4,6,10, 4,8,12}, {5,6,10, 5,8,11}, 
        		{6,8,8, 6,8,8}, {8,8,8, 8,8,8}, {9,5,8, 10,8,8}, 
        		{9,6,11, 10,8,11}, 
        		{3,6,8, 5,8,8}, 
        		// Roof 
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwc[0], uvwuvwc[1], uvwuvwc[2], uvwuvwc[3], uvwuvwc[4], uvwuvwc[5], 
        				Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? townColor : 0, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors ? townColor : 0, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Downstairs living room
            	{4,3,6}, {10,3,6}, 
            	// Front-right bedroom
            	{9,8,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front-left bedroom
            	{5,7,4}, 
            	// Back-left bedroom
            	{3,7,11}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Downstairs
            	{7,1,3, 0, 1, 0}, 
            	{1,1,9, 3, 1, 1}, 
            	{6,1,9, 2, 0, 1}, 
            	{6,1,9, 2, 0, 1}, 
            	{7,1,14, 1, 0, 1}, 
            	// Upstairs
            	{8,6,11, 2, 0, 0}, {6,6,11, 2, 0, 1}, 
            	{8,6,8, 0, 0, 1}, {6,6,8, 0, 0, 1}, 
            	{10,6,9, 3, 0, 1}, 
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
            ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{10,7,14, 3}, 
            	{2,1,9, 3}, 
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
            	int[][] villager_pos = new int[][] {
            		// Upstairs
            		                    {4,6,14}, {5,6,14},                     {8,6,14}, {9,6,14}, 
            		                    {4,6,13}, {5,6,13}, {6,6,13},           {8,6,13}, 
            		                              {5,6,12}, {6,6,12},           {8,6,12}, 
            		                                        {6,6,11},           {8,6,11}, 
            		                                        {6,6,10}, {7,6,10}, {8,6,10}, {9,6,10}, 
            		                                        {6,6,9},  {7,6,9},  {8,6,9},  {9,6,9},  {10,6,9},  
            		                                        {6,6,8},            {8,6,8},  
            		                    {4,6,7},  {5,6,7},  {6,6,7},            {8,6,7},  
            		                              {5,6,6},                      {8,6,6},  {9,6,6},  
            		                              {5,6,5},                      {8,6,5},  {9,6,5},  
            		// Stairwell
            		{2,3,9},  {3,4,9},  {4,5,9},  {5,6,9},  
            		{2,3,8},  {3,3,8},  {4,2,8},  {5,2,8},  
            		// Downstairs
            		{2,1,15}, {3,1,15}, {4,1,15}, {5,1,15}, {6,1,15}, 
            		{2,1,14}, {3,1,14}, {4,1,14}, {5,1,14}, {6,1,14}, {7,1,14}, {8,1,14}, {9,1,14}, {10,1,14}, {11,1,14}, 
            		{2,1,13}, {3,1,13}, {4,1,13},                               {8,1,13}, {9,1,13}, {10,1,13}, {11,1,13}, 
            		{2,1,12}, {3,1,12},                                                   {9,1,12}, 
            		                                                                      {9,1,11}, 
            		                              {5,1,10}, {6,1,10},           {8,1,10}, {9,1,10}, {10,1,10}, 
            		                                        {6,1,9},                      {9,1,9},  
            		                                        {6,1,8},  {7,1,8},  {8,1,8},  {9,1,8},  {10,1,8},  {11,1,8},  
                                                            {6,1,7},  {7,1,7},  {8,1,7},                       {11,1,7},  
            		                    {4,1,6},  {5,1,6},  {6,1,6},  {7,1,6},  {8,1,6},                       {11,1,6},  
            		                              {5,1,5},  {6,1,5},  {7,1,5},  {8,1,5},                       {11,1,5},  
            		                    {4,1,4},  {5,1,4},  {6,1,4},  {7,1,4},  {8,1,4},  {9,1,4},  {10,1,4},  {11,1,4}, 
            		// Front porch
            		{2,1,2}, {3,1,2}, {4,1,2}, {5,1,2}, {6,1,2}, {7,1,2}, {8,1,2}, 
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
    
    
    
    // --- Plains Mason House --- //
    
    public static class PlainsMasonsHouse1 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsMasonsHouse1() {}
        
        public PlainsMasonsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsMasonsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsMasonsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{4,6,1, 4,6,7},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Stained terracotta
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,1,2, 6,3,2}, {3,5,2, 5,5,2},
            	// Back
            	{2,1,6, 6,3,6}, {3,5,6, 5,5,6},
            	// Left
            	{1,1,3, 1,3,5},
            	// Right
            	{7,1,3, 7,3,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, false); // White
            }
            
            
            // Logs
            // Vertical beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,1,2, 1,3,2}, 
            	{1,1,6, 1,3,6}, 
            	{7,1,2, 7,3,2}, 
            	{7,1,6, 7,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            // Across beams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{2,4,2, 6,4,2},
            	{2,4,6, 6,4,6},
            })
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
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
        		{0,3,1, 0,3,7, 0}, {8,3,1, 8,3,7, 1},
        		{1,4,1, 1,4,7, 0}, {7,4,1, 7,4,7, 1}, 
        		{2,5,1, 2,5,7, 0}, {6,5,1, 6,5,7, 1}, 
        		{3,6,1, 3,6,7, 0}, {5,6,1, 5,6,7, 1},
        		// Trim
        		{1,3,1, 1,3,1, 5}, {7,3,1, 7,3,1, 4},
        		{2,4,1, 2,4,1, 5}, {6,4,1, 6,4,1, 4},
        		{3,5,1, 3,5,1, 5}, {5,5,1, 5,5,1, 4},
        		{1,3,7, 1,3,7, 5}, {7,3,7, 7,3,7, 4},
        		{2,4,7, 2,4,7, 5}, {6,4,7, 6,4,7, 4},
        		{3,5,7, 3,5,7, 5}, {5,5,7, 5,5,7, 4},
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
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
    
    
    
    // --- Plains Medium House 1 --- //
    
    public static class PlainsMediumHouse1 extends StructureVillageVN.VNComponent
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
        		"   FF      ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsMediumHouse1() {}
        
        public PlainsMediumHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsMediumHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsMediumHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,1,1, 8,1,1}, {2,2,1, 2,2,1}, {4,2,1, 8,2,1}, 
            	// Left wall
            	{1,1,2, 1,2,5}, {1,4,2, 1,4,5}, {1,5,3, 1,5,4},
            	{2,1,6, 3,2,6}, 
            	{3,1,7, 3,2,10}, 
            	{3,4,7, 3,4,10}, 
            	// Back wall
            	{4,1,11, 8,4,11},
            	{6,6,11, 6,6,11},
            	// Right wall
            	{9,1,2, 9,2,10},
            	{9,4,2, 9,4,10},
            	{9,5,3, 9,5,4},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,1,2, 8,1,5},
            	{4,1,6, 8,1,10},
            	// Wall
            	{1,3,6, 3,4,6},
            	// Roof
            	{0,4,1, 10,4,1},
            	{0,5,2, 10,5,2},
            	{0,6,3, 10,6,3},
            	{0,6,4, 10,6,4},
            	{0,5,5, 4,5,5},
            	{4,5,5, 4,5,12},
            	{5,6,5, 5,6,12},
            	{6,7,5, 6,7,12},
            	{7,6,5, 7,6,12},
            	{8,5,3, 8,5,12},
            	
            	// Roof touchup
            	// Back
            	{3,4,12, 3,4,12},
            	{9,4,12, 9,4,12},
            	// Top
            	{5,7,4, 7,7,4},
            	{4,6,5, 4,6,5},
            	{3,5,6, 3,5,6},
            	{2,4,7, 2,4,7},
            	{8,6,5, 8,6,5},
            	// Left
            	{0,4,6, 0,4,6},
            	{10,4,6, 10,4,6},
            	// Right
            	{9,5,5, 10,5,5},
            	})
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
        		{0,4,0, 10,4,0, 3},
        		{0,5,1, 10,5,1, 3},
        		{0,6,2, 10,6,2, 3},
        		{0,7,3, 10,7,3, 3},
        		//Back
        		{0,4,7, 1,4,7, 2},
        		{0,5,6, 2,5,6, 2},
        		{0,6,5, 3,6,5, 2},
        		{0,7,4, 4,7,4, 2},
        		{10,4,7, 10,4,7, 2},
        		{9,5,6, 10,5,6, 2},
        		{9,6,5, 10,6,5, 2},
        		{8,7,4, 10,7,4, 2},
        		// Left
        		{2,4,8, 2,4,12, 0},
        		{3,5,7, 3,5,12, 0},
        		{4,6,6, 4,6,12, 0},
        		{5,7,5, 5,7,12, 0},
        		{10,4,8, 10,4,12, 1},
        		{9,5,7, 9,5,12, 1},
        		{8,6,6, 8,6,12, 1},
        		{7,7,5, 7,7,12, 1},
            	// Benches
            	{5,2,2, 5,2,2, 1},
            	{7,2,2, 7,2,2, 0},
            	// Front steps
            	{3,1,0, 3,1,0, 3},
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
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
    
    
    
    // --- Plains Medium House 2 --- //
    
    public static class PlainsMediumHouse2 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsMediumHouse2() {}
        
        public PlainsMediumHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsMediumHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsMediumHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Front wall
            	{2,0,1, 4,1,1}, {2,2,1, 2,2,1}, {4,2,1, 4,2,1}, {2,3,1, 4,3,1}, 
            	{8,0,1, 10,1,1}, {8,2,1, 8,2,1}, {10,2,1, 10,2,1}, {8,3,1, 10,3,1}, 
            	{6,3,1, 6,3,1},
            	// Back wall
            	{2,0,5, 4,1,5}, {2,2,5, 2,2,5}, {4,2,5, 4,2,5}, {2,3,5, 4,3,5}, 
            	{8,0,5, 10,1,5}, {8,2,5, 8,2,5}, {10,2,5, 10,2,5}, {8,3,5, 10,3,5}, 
            	{6,0,5, 6,3,5},
            	// Left
            	{1,0,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
            	// Right
            	{11,0,2, 11,1,4}, {11,2,2, 11,2,2}, {11,2,4, 11,2,4}, {11,3,2, 11,3,4}, 
            	// Floor
            	{6,0,1, 6,0,4}, {3,0,3, 4,0,3}, {8,0,3, 9,0,3},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 2,0,4}, {3,0,2, 4,0,2}, {3,0,4, 4,0,4}, {5,0,2, 5,0,4},
            	{7,0,2, 7,0,4}, {8,0,2, 9,0,2}, {8,0,4, 9,0,4}, {10,0,2, 10,0,4},
            	// Double roof
            	{3,5,0, 3,5,6}, {9,5,0, 9,5,6},
            	// Used to be double slab
            	{6,4,0, 6,4,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            // Wooden slabs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
    			{6,3,0},
    			{6,3,6},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Logs
        	// Vertical
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,0,1, 1,3,1}, {5,0,1, 5,3,1}, {7,0,1, 7,3,1}, {11,0,1, 11,3,1},
            	{1,0,5, 1,3,5}, {5,0,5, 5,3,5}, {7,0,5, 7,3,5}, {11,0,5, 11,3,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
        	// Across
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{2,4,1, 4,4,1}, {8,4,1, 10,4,1},
            	{2,4,5, 4,4,5}, {8,4,5, 10,4,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
        	
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0:leftward, 1:rightward, 3:backward, 2:forward; +4:inverted
        		
        		// Roof
        		{0,3,0, 0,3,6, 0},
        		{1,4,0, 1,4,6, 0},
        		{2,5,0, 2,5,6, 0},
        		
        		{5,4,0, 5,4,6, 1},
        		{4,5,0, 4,5,6, 1},
        		
        		{7,4,0, 7,4,6, 0},
        		{8,5,0, 8,5,6, 0},
        		
        		{12,3,0, 12,3,6, 1},
        		{11,4,0, 11,4,6, 1},
        		{10,5,0, 10,5,6, 1},
        		
        		// Trim
        		{1,3,0, 1,3,0, 5},
        		{2,4,0, 2,4,0, 5},
        		{4,4,0, 4,4,0, 4},
        		{8,4,0, 8,4,0, 5},
        		{10,4,0, 10,4,0, 4},
        		{11,3,0, 11,3,0, 4},
        		{1,3,6, 1,3,6, 5},
        		{2,4,6, 2,4,6, 5},
        		{4,4,6, 4,4,6, 4},
        		{8,4,6, 8,4,6, 5},
        		{10,4,6, 10,4,6, 4},
        		{11,3,6, 11,3,6, 4},
        		
        		// A single bench
        		{2,1,4, 2,1,4, 1},
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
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
                			GeneralConfig.useVillageColors ? this.townColor2 : 4);  // Yellow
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
    
    
    
    // --- Plains Large Market (building) --- //
    
    public static class PlainsMeetingPoint4 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFFFFFFFFF",
        		"FFFFFPFPFFPFFPFF",
        		"FFPPPFFFFFFFPFFP",
        		"FFFFFPFFPFPFFPPF",
        		"FFFFPPPPFPFPFFFF",
        		"FFFPFFPFFFFFFFFF",
        		"FFFFPFPPPFFFPFPF",
        		"FFFFPPPFFPFPFFFF",
        		"FFPFFFPFPFPFPFFF",
        		"FPFFFPFPFFPPFFFF",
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
    	
        public PlainsMeetingPoint4() {}
        
        public PlainsMeetingPoint4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsMeetingPoint4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsMeetingPoint4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1, GROUND_LEVEL, 1},
            	{2, GROUND_LEVEL, 8},
            	{13, GROUND_LEVEL, 7},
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
            
            
            // Stone
            for(int[] uw : new int[][]{
            	{3, 3}, {3, 6}, 
            	{4, 1}, {4, 4}, 
            	{5, 4},
            	{6, 6},
            	{7, 2},
            	{8, 0}, {8, 4}, {8, 5},
            	{10, 2}, {10, 4}, {10, 7},
            	{11, 3},
            	{12, 4}, {12, 6},
            	{13, 6},
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uw[0], GROUND_LEVEL-1, uw[1], structureBB);
                this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {uw[0], GROUND_LEVEL-1, uw[1]});
            }
            // Mossy cobblestone
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.mossy_cobblestone, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeMossyCobblestoneBlock = (Block)blockObject[0]; int biomeMossyCobblestoneMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeMossyCobblestoneBlock, biomeMossyCobblestoneMeta, 13, GROUND_LEVEL-1, 1, structureBB);
            
            // Dirt
            for(int[] uuww : new int[][]{
            	{2,0,2, 2,0,5}, 
            	{13,0,2, 13,0,5}, 
            	})
            {
                this.fillWithMetadataBlocks(world, structureBB, uuww[0], uuww[1], uuww[2], uuww[3], uuww[4], uuww[5], biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
            }
            
            
            // Tall grass
            for (int[] uw : new int[][]{
            	{0,0}, {0,2}, {0,5}, {0,7}, 
            	{1,3}, {1,4}, {1,9}, 
            	{3,0}, {3,9}, 
            	{4,6}, {4,8}, {4,9}, 
            	{5,7}, 
            	{6,8}, {6,9}, 
            	{7,9}, 
            	{8,7}, {8,8}, 
            	{11,8}, 
            	{12,0}, {12,9}, 
            	{13,0}, 
            	{14,1}, {14,4}, {14,9}, 
            	{15,2}, {15,3}, {15,9}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uw[0], GROUND_LEVEL, uw[1], structureBB);
            }
            
            // Double-tall grass
            for (int[] uw : new int[][]{
            	{0,8}, 
            	{2,6}, 
            	{5,9}, 
            	{15,0}, {15,1}, 
            })
            {
				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uw[0], GROUND_LEVEL, uw[1], structureBB);
				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uw[0], GROUND_LEVEL+1, uw[1], structureBB);
            }
            
            
            // Yellow flowers
            for (int[] uw : new int[][]{
            	{7,6}, {14,0}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.yellow_flower, 0, uw[0], GROUND_LEVEL, uw[1], structureBB);
            }
            
            
        	// Tree
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sapling, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSaplingBlock = (Block)blockObject[0]; int biomeSaplingMeta = (Integer)blockObject[1];
        	for (int[] uvwss : new int[][]{
        		// u,v,w, ushift,wshift: Which adjacent spaces to use if this is a Dark Oak sapling
        		{9,1,7, -1,-1},
        		})
            {
        		Block dirtblock = world.getBlock(this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0], uvwss[2]));

        		// Don't place if there's no dirt beneath to grow
        		if (dirtblock==null || (dirtblock != Blocks.dirt && dirtblock != Blocks.grass)) {continue;}
        		// Don't place if the sapling can't see the sky
        		if (!world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]))) {continue;}
        		// Dark oak version of the above
        		if (biomeSaplingMeta==5)
        		{
        			Block dirtblock1 = world.getBlock(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]));
        			Block dirtblock2 = world.getBlock(this.getXWithOffset(uvwss[0], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0], uvwss[2]+uvwss[4]));
        			Block dirtblock3 = world.getBlock(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]-1), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]));
        			
        			if (dirtblock1==null || dirtblock2==null || dirtblock3==null || // Foundation blocks are null
        					// Foundation blocks can't support growing a tree
        					(dirtblock1 != Blocks.dirt && dirtblock1 != Blocks.grass)
        					|| (dirtblock2 != Blocks.dirt && dirtblock2 != Blocks.grass)
        					|| (dirtblock3 != Blocks.dirt && dirtblock3 != Blocks.grass)
        					// Foundation blocks can't see the sky
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]))
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]+uvwss[4]))
        					|| !world.canBlockSeeTheSky(this.getXWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0]+uvwss[3], uvwss[2]+uvwss[4]))
        					)
        			{
        				continue;
        			}
        		}
        		
        		// Place the sapling
        		this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0], uvwss[1], uvwss[2], structureBB);
        		
        		// Grow it into a tree
        		if (biomeSaplingBlock instanceof BlockSapling)
                {
        			if (biomeSaplingMeta==5) // This is a dark oak. You need four to grow.
        			{
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0]+uvwss[3], uvwss[1], uvwss[2], structureBB);
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0], uvwss[1], uvwss[2]+uvwss[4], structureBB);
        				this.placeBlockAtCurrentPosition(world, biomeSaplingBlock, biomeSaplingMeta, uvwss[0]+uvwss[3], uvwss[1], uvwss[2]+uvwss[4], structureBB);
        			}
        			
        			((BlockSapling)biomeSaplingBlock).func_149878_d(world, this.getXWithOffset(uvwss[0], uvwss[2]), this.getYWithOffset(uvwss[1]), this.getZWithOffset(uvwss[0], uvwss[2]), world.rand);
                }
            }

            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Stalls
            	{1,1,2, 1,3,2}, {3,1,2, 3,3,2}, {1,1,5, 1,3,5}, {3,1,5, 3,3,5}, 
            	{12,1,2, 12,3,2}, {14,1,2, 14,3,2}, {12,1,5, 12,3,5}, {14,1,5, 14,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Stalls
            	{2,1,2, 2,1,5}, 
            	{13,1,2, 13,1,5},
            	// Bell post
            	{6,1,7, 6,1,7},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            // Wooden slabs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left stall
            	{1,4,2, 3,4,2}, {1,4,5, 3,4,5},
            	// Right stall
            	{12,4,2, 14,4,2}, {12,4,5, 14,4,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signU = 6;
    			int signV = 2;
    			int signW = 7;
                int signX = this.getXWithOffset(signU, signW);
                int signY = this.getYWithOffset(signV);
                int signZ = this.getZWithOffset(signU, signW);
        		
                TileEntitySign signContents;
                
                if (this.namePrefix.equals(Reference.EMPTYSTRING) && this.nameRoot.equals(Reference.EMPTYSTRING) && this.nameSuffix.equals(Reference.EMPTYSTRING))
                {
                	// Something has gone wrong and we can't obtain the name. Substitute nonsense instead.
                	signContents = new TileEntitySign();
                	signContents.signText[1] = "Market";
                }
                else
                {
                	signContents = StructureVillageVN.generateSignContents(this.namePrefix, this.nameRoot, this.nameSuffix);
                }
                
            	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
    			world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(8, this.coordBaseMode, false), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX, signY, signZ, signContents);
            }
            
            
            
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright; 
            	// Left stall
            	{2,2,2,-1}, {2,2,5,-1}, 
            	// Right stall
            	{13,2,2,-1}, {13,2,5,-1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	

            // Wool Awnings
            // Yellow
            for (int[] uvw : new int[][]{
            	{1,4,4}, {2,4,3}, {3,4,4}, 
            	{12,4,3}, {13,4,4}, {14,4,3}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor2 : 4, uvw[0], uvw[1], uvw[2], structureBB); // Yellow
            }
            // White
            for (int[] uvw : new int[][]{
            	{1,4,3}, {2,4,4}, {3,4,3}, 
            	{12,4,4}, {13,4,3}, {14,4,4}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor : 0, uvw[0], uvw[1], uvw[2], structureBB); // White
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
    
    
    
    // --- Plains Small Market --- //
    
    public static class PlainsMeetingPoint5 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFFFF",
        		"FFFFFFFFFFF",
        		"FFFFFFFFPFP",
        		"FFPFFPFPPPF",
        		"FFFPPPFPFPF",
        		"FFFFPPPPFFF",
        		"FFPPPFPPPFF",
        		"FFFPPPPPFFF",
        		"FFFFPPFPPFF",
        		"FPFPFPPPFPF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsMeetingPoint5() {}
        
        public PlainsMeetingPoint5(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsMeetingPoint5 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsMeetingPoint5(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2, GROUND_LEVEL, 7},
            	{8, GROUND_LEVEL, 8},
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
            
            // Dirt
            for(int[] uuww : new int[][]{
            	{1,0,2, 1,0,4}, 
            	{4,0,7, 6,0,7}, 
            	{9,0,2, 9,0,4}, 
            	})
            {
                this.fillWithMetadataBlocks(world, structureBB, uuww[0], uuww[1], uuww[2], uuww[3], uuww[4], uuww[5], biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
            }
            
            
            // Tall grass
            for (int[] uw : new int[][]{
            	{0,0}, {0,6}, {0,9}, 
            	{1,1}, {1,5}, {1,6}, {1,7}, {1,8}, 
            	{2,0}, {2,5}, 
            	{3,8}, {3,9}, 
            	{6,9},
            	{7,0}, {7,5}, 
            	{8,1}, {8,7}, {8,9}, 
            	{9,1}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uw[0], GROUND_LEVEL, uw[1], structureBB);
            }
            
            // Double-tall grass
            for (int[] uw : new int[][]{
            	{5,8},
            	{7,8}, 
            })
            {
				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uw[0], GROUND_LEVEL, uw[1], structureBB);
				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uw[0], GROUND_LEVEL+1, uw[1], structureBB);
            }

            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Stalls
            	{0,1,2, 0,3,2}, {2,1,2, 2,3,2}, {0,1,4, 0,3,4}, {2,1,4, 2,3,4}, 
            	{8,1,2, 8,3,2}, {10,1,2, 10,3,2}, {8,1,4, 8,3,4}, {10,1,4, 10,3,4}, 
            	{4,1,6, 4,3,6}, {6,1,6, 6,3,6}, {4,1,8, 4,3,8}, {6,1,8, 6,3,8},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Stalls
            	{1,1,2, 1,1,4}, 
            	{9,1,2, 9,1,4},
            	{4,1,7, 6,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            // Wooden slabs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left stall
            	{0,4,2, 2,4,2}, {0,4,4, 2,4,4},
            	// Right stall
            	{8,4,2, 10,4,2}, {8,4,4, 10,4,4}, 
            	// Back stall
            	{4,4,6, 4,4,8}, {6,4,6, 6,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signU = 5;
    			int signV = 2;
    			int signW = 7;
                int signX = this.getXWithOffset(signU, signW);
                int signY = this.getYWithOffset(signV);
                int signZ = this.getZWithOffset(signU, signW);
        		
            	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
                TileEntitySign signContents;
                if (this.namePrefix.equals(Reference.EMPTYSTRING) && this.nameRoot.equals(Reference.EMPTYSTRING) && this.nameSuffix.equals(Reference.EMPTYSTRING))
                {
                	// Something has gone wrong and we can't obtain the name. Substitute nonsense instead.
                	//signContents = new TileEntitySign();
                	//signContents.signText[1] = "Market";
                }
                else
                {
                	signContents = StructureVillageVN.generateSignContents(this.namePrefix, this.nameRoot, this.nameSuffix);
                	
                	world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(8, this.coordBaseMode, false), 2); // 2 is "send change to clients without block update notification"
            		world.setTileEntity(signX, signY, signZ, signContents);
                }
            }
            
        	

            // Wool Awnings
            // Yellow
            for (int[] uvw : new int[][]{
            	{0,4,3}, {2,4,3},
            	{8,4,3}, {10,4,3},
            	{5,4,7},
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor2 : 4, uvw[0], uvw[1], uvw[2], structureBB); // Yellow
            }
            // White
            for (int[] uvw : new int[][]{
            	{1,4,3}, 
            	{9,4,3}, 
            	{5,4,6}, {5,4,8},
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor : 0, uvw[0], uvw[1], uvw[2], structureBB); // White
            }
            
            
        	// Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright; 
            	// Left stall
            	{3,4,3,1},  
            	// Right stall
            	{7,4,3,3}, 
            	// Back stall
            	{5,4,5,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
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
    
    public static class PlainsShepherdsHouse1 extends StructureVillageVN.VNComponent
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
        		"    FFPF     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsShepherdsHouse1() {}

        public PlainsShepherdsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsShepherdsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsShepherdsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
            
            // Log Frame
            // Corners
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	{1, 2}, {11, 2}, 
            	{1, 5}, {11, 5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 1, uw[1], uw[0], 3, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            
            
            // Wood planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,0,3, 2,0,4}, {6,0,2, 6,0,5}, {10,0,3, 10,0,4}, 
            	// Front wall
            	{2,1,2, 10,3,2}, {5,4,2, 7,4,2}, 
            	// Back wall
            	{2,1,5, 10,3,5}, {5,4,5, 7,4,5}, 
            	// Left wall
            	{1,1,3, 1,3,4},
            	// Right wall
            	{11,1,3, 11,3,4}, 
            	// Roof
            	{0,4,3, 4,4,4}, {8,4,3, 12,4,4}, {6,5,2, 6,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Crossbeams
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,2,2, 4,2,2}, {8,2,2, 10,2,2},
            	// Back wall
            	{2,2,5, 4,2,5}, {8,2,5, 10,2,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{3, 2, 2}, {9, 2, 2}, // Front wall
        		{3, 2, 5}, {9, 2, 5}, // Back wall
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	// Various wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Left roof
        		{0,3,1, 3}, {1,3,1, 3}, {2,3,1, 3}, {3,3,1, 3}, 
        		{0,4,2, 3}, {1,4,2, 3}, {2,4,2, 3}, {3,4,2, 3}, 
        		{0,4,5, 2}, {1,4,5, 2}, {2,4,5, 2}, {3,4,5, 2}, 
        		{0,3,6, 2}, {1,3,6, 2}, {2,3,6, 2}, {3,3,6, 2}, 
        		// Right roof
        		{9,3,1, 3}, {10,3,1, 3}, {11,3,1, 3}, {12,3,1, 3}, 
        		{9,4,2, 3}, {10,4,2, 3}, {11,4,2, 3}, {12,4,2, 3}, 
        		{9,4,5, 2}, {10,4,5, 2}, {11,4,5, 2}, {12,4,5, 2}, 
        		{9,3,6, 2}, {10,3,6, 2}, {11,3,6, 2}, {12,3,6, 2}, 
        		// Top roof
        		{5,5,2, 0}, {5,5,3, 0}, {5,5,4, 0}, {5,5,5, 0}, {5,5,6, 0}, 
        		{7,5,2, 1}, {7,5,3, 1}, {7,5,4, 1}, {7,5,5, 1}, {7,5,6, 1}, 
        		{4,4,6, 0}, {4,4,5, 0}, 
        		{8,4,6, 1}, {8,4,5, 1}, 
        		// Trims and touchups
        		{4,3,1, 1}, {4,4,2, 0}, {8,3,1, 0}, {8,4,2, 1}, 
        		{4,3,6, 5}, {5,4,6, 5}, {7,4,6, 4}, {8,3,6, 4}, 
        		// Left trim
        		{0,3,2, 6}, {0,3,5, 7}, 
        		// Right trim
        		{12,3,2, 6}, {12,3,5, 7},
        		// Interior bench
        		{10,1,3, 0}, {10,1,4, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
            
            // Wooden slabs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,4,0, 5,4,1}, {7,4,0, 7,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wool
            // Yellow
            for (int[] uvw : new int[][]{
            	{6,4,1},
            	{3,0,3}, {4,0,4}, {5,0,3}, 
            	{7,0,4}, {8,0,3}, {9,0,4}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor2 : 4, uvw[0], uvw[1], uvw[2], structureBB); // Yellow
            }
            // White
            for (int[] uvw : new int[][]{
            	{6,4,0},
            	{3,0,4}, {4,0,3}, {5,0,4}, 
            	{7,0,3}, {8,0,4}, {9,0,3}, 
            })
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor : 0, uvw[0], uvw[1], uvw[2], structureBB); // White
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
    
    
    
    // --- Small Farm --- //
    
    public static class PlainsSmallFarm1 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	private static final int STRUCTURE_WIDTH = 9;
    	public static final int STRUCTURE_HEIGHT = 6;
    	private static final int STRUCTURE_DEPTH = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallFarm1() {}

        public PlainsSmallFarm1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallFarm1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallFarm1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            // Establish top and filler blocks, substituting Grass and Dirt if they're null
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear above and make foundation
            for (int u = 0; u < STRUCTURE_WIDTH; ++u) {for (int w = 0; w < STRUCTURE_DEPTH; ++w) {
            		
        		this.clearCurrentPositionBlocksUpwards(world, u, GROUND_LEVEL+1, w, structureBB); // Clear above
    			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB); // Foundation
    			// Ground-level blocks
            	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    			if(u==0 || u==(STRUCTURE_WIDTH-1) || w==0 || w==(STRUCTURE_DEPTH-1) )
    			{
    				this.placeBlockAtCurrentPosition(world, biomeLogVertBlock, biomeLogVertMeta, u, GROUND_LEVEL, w, structureBB);
    			}
    			else
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, u, GROUND_LEVEL, w, structureBB);
    			}
            }}
            
            // Water
            this.fillWithMetadataBlocks(world, structureBB, 1, 0, 3, STRUCTURE_WIDTH-2, 0, 3, Blocks.water, 0, Blocks.water, 0, false);
            
            
        	// Crops
            Random cropRandomFromXYZ = new Random();
        	cropRandomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(
							this.getBoundingBox().minX,
							this.getBoundingBox().minY,
							this.getBoundingBox().minZ
							)
        			);
            for (int[] uvwm : new int[][]{
            	{1,1,5, 0}, {2,1,5, 1}, {3,1,5, 0}, {4,1,5, 0}, {5,1,5, 0}, {6,1,5, 2}, {7,1,5, 0}, 
            	{1,1,4, 1}, {2,1,4, 0}, {3,1,4, 1}, {4,1,4, 0}, {5,1,4, 0}, {6,1,4, 1}, {7,1,4, 1}, 

            	{1,1,2, 1}, {2,1,2, 0}, {3,1,2, 0}, {4,1,2, 0}, {5,1,2, 1}, {6,1,2, 0}, {7,1,2, 0}, 
            	{1,1,1, 0}, {2,1,1, 0}, {3,1,1, 0}, {4,1,1, 0}, {5,1,1, 0}, {6,1,1, 0}, {7,1,1, 0}, 
            	}) {
            	CropAndSoilBlockstates cropstate = StructureVillageVN.chooseRandomCrop(this.villageType, uvwm[3], cropRandomFromXYZ);
                // If this crop must be planted on something other than farmland, place it now
                if (cropstate.getSoilBlock() != null) {this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), 0, uvwm[0], uvwm[1]-1, uvwm[2], structureBB);}
                // Place the crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, do nothing
            Block compostBin = ModObjects.chooseModComposterBlock();
            if (compostBin != null)
            {
            	this.placeBlockAtCurrentPosition(world, compostBin, 0, STRUCTURE_WIDTH-2, 1, STRUCTURE_DEPTH-2, structureBB);
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, STRUCTURE_WIDTH-2, 0, STRUCTURE_DEPTH-2, structureBB);
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u=0;
            	int w=3;
            	int v=1;
            	
            	while (w==3 || (u==7 && w==5))
            	{
            		u = random.nextInt(STRUCTURE_WIDTH);
                	w = 1+random.nextInt(STRUCTURE_DEPTH-2);
            	}
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 1, 0);
    			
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
    
    
    
    
    // --- Small House 1 --- //
    
    public static class PlainsSmallHouse1 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse1() {}

        public PlainsSmallHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,0,1, 4,0,1}, {2,1,1, 2,2,1}, {4,1,1, 4,2,1}, {2,3,1, 4,3,1}, 
            	// Back wall
            	{2,0,5, 4,1,5}, {2,2,5, 2,2,5}, {4,2,5, 4,2,5}, {2,3,5, 4,3,5}, 
            	// Left
            	{1,0,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
            	// Right
            	{5,0,2, 5,1,4}, {5,2,2, 5,2,2}, {5,2,4, 5,2,4}, {5,3,2, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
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
        		// Front
        		{1,4,0, 3}, {2,4,0, 3}, {3,4,0, 3}, {4,4,0, 3}, {5,4,0, 3}, 
        		{2,5,1, 3}, {3,5,1, 3}, {4,5,1, 3}, 
        		{3,6,2, 3},
        		// Back
        		{3,6,4, 2},
        		{2,5,5, 2}, {3,5,5, 2}, {4,5,5, 2}, 
        		{1,4,6, 2}, {2,4,6, 2}, {3,4,6, 2}, {4,4,6, 2}, {5,4,6, 2}, 
        		// Left
        		{0,4,0, 0}, {0,4,1, 0}, {0,4,2, 0}, {0,4,3, 0}, {0,4,4, 0}, {0,4,5, 0}, {0,4,6, 0}, 
        		{1,5,1, 0}, {1,5,2, 0}, {1,5,3, 0}, {1,5,4, 0}, {1,5,5, 0}, 
        		{2,6,2, 0}, {2,6,3, 0}, {2,6,4, 0}, 
        		// Right
        		{6,4,0, 1}, {6,4,1, 1}, {6,4,2, 1}, {6,4,3, 1}, {6,4,4, 1}, {6,4,5, 1}, {6,4,6, 1}, 
        		{5,5,1, 1}, {5,5,2, 1}, {5,5,3, 1}, {5,5,4, 1}, {5,5,5, 1}, 
        		{4,6,2, 1}, {4,6,3, 1}, {4,6,4, 1}, 
        		// Chair
        		{4,1,4, 3}, 
        		
        		// Front entrance
        		{3,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
    
    public static class PlainsSmallHouse2 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse2() {}

        public PlainsSmallHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Stone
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
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 4,0,4}, 
            	// Table
            	{2,1,3, 2,1,3}, 
            	// Ceiling
            	{0,4,0, 6,4,1}, {0,4,5, 6,4,6}, {0,4,2, 1,4,4}, {5,4,2, 6,4,4}, 
            	{1,5,1, 5,5,2}, {1,5,4, 5,5,5}, {1,5,3, 2,5,3}, {4,5,3, 5,5,3}, 
            	{2,6,2, 4,6,4},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Stained terracotta
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 4,3,1}, 
            	// Back wall
            	{2,1,5, 4,3,5}, 
            	// Left
            	{1,1,2, 1,3,4},
            	// Right
            	{5,1,2, 5,3,4},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, false); // White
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
        		
        		// Chairs
        		{2,1,2, 2}, {2,1,4, 3}, 
        		
        		// Front entrance
        		{3,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,0,2}, // Front wall
            	{3,3,4,2}, // Interior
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
            	{4,1,3,2},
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
                			GeneralConfig.useVillageColors ? this.townColor2 : 4); // Yellow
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
    
    
    
    // --- Small House 3 --- //
    
    public static class PlainsSmallHouse3 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse3() {}

        public PlainsSmallHouse3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,0,1, 2,3,1}, {3,0,1, 3,0,1}, {3,3,1, 3,3,1}, {4,0,1, 4,3,1}, 
            	// Back wall
            	{2,0,5, 4,1,5}, {2,3,5, 4,3,5}, 
            	// Left
            	{1,0,2, 1,1,4}, {1,3,2, 1,3,4},
            	// Right
            	{5,0,2, 5,1,4}, {5,3,2, 5,3,4},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Window frames
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{1,2,2, 1,2,4}, {5,2,2, 5,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Window frames
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{2,2,5, 4,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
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
        		// Front
        		{1,4,0, 3}, {2,4,0, 3}, {3,4,0, 3}, {4,4,0, 3}, {5,4,0, 3}, 
        		{2,5,1, 3}, {3,5,1, 3}, {4,5,1, 3}, 
        		{3,6,2, 3},
        		// Back
        		{3,6,4, 2},
        		{2,5,5, 2}, {3,5,5, 2}, {4,5,5, 2}, 
        		{1,4,6, 2}, {2,4,6, 2}, {3,4,6, 2}, {4,4,6, 2}, {5,4,6, 2}, 
        		// Left
        		{0,4,0, 0}, {0,4,1, 0}, {0,4,2, 0}, {0,4,3, 0}, {0,4,4, 0}, {0,4,5, 0}, {0,4,6, 0}, 
        		{1,5,1, 0}, {1,5,2, 0}, {1,5,3, 0}, {1,5,4, 0}, {1,5,5, 0}, 
        		{2,6,2, 0}, {2,6,3, 0}, {2,6,4, 0}, 
        		// Right
        		{6,4,0, 1}, {6,4,1, 1}, {6,4,2, 1}, {6,4,3, 1}, {6,4,4, 1}, {6,4,5, 1}, {6,4,6, 1}, 
        		{5,5,1, 1}, {5,5,2, 1}, {5,5,3, 1}, {5,5,4, 1}, {5,5,5, 1}, 
        		{4,6,2, 1}, {4,6,3, 1}, {4,6,4, 1}, 
        		// Chair
        		{4,1,4, 3}, 
        		
        		// Front entrance
        		{3,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
                			GeneralConfig.useVillageColors ? this.townColor2 : 4); // Yellow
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
    
    public static class PlainsSmallHouse4 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse4() {}

        public PlainsSmallHouse4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 4, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,0,1, 4,0,1}, {2,1,1, 2,2,1}, {4,1,1, 4,2,1}, {2,3,1, 4,3,1}, {2,5,1, 4,5,1}, 
            	// Back wall
            	{2,0,5, 4,1,5}, {2,2,5, 2,2,5}, {4,2,5, 4,2,5}, {2,3,5, 4,3,5}, {2,5,5, 4,5,5}, 
            	// Left
            	{1,0,2, 1,1,4}, {1,3,2, 1,3,4}, 
            	// Right
            	{5,0,2, 5,1,4}, {5,3,2, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Window frames
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{1,2,2, 1,2,4}, {5,2,2, 5,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Window frames
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{2,4,1, 4,4,1}, {2,4,5, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{2,0,2, 4,0,4}, 
            	// Ceiling
            	{1,4,2, 1,4,4}, {5,4,2, 5,4,4}, 
            	{2,5,2, 2,5,4}, {4,5,2, 4,5,4}, {3,5,2, 3,5,2}, {3,5,4, 3,5,4}, 
            	{3,6,0, 3,6,6}, 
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
        		{0,4,0, 0}, {0,4,1, 0}, {0,4,2, 0}, {0,4,3, 0}, {0,4,4, 0}, {0,4,5, 0}, {0,4,6, 0}, 
        		{1,5,0, 0}, {1,5,1, 0}, {1,5,2, 0}, {1,5,3, 0}, {1,5,4, 0}, {1,5,5, 0}, {1,5,6, 0}, 
        		{2,6,0, 0}, {2,6,1, 0}, {2,6,2, 0}, {2,6,3, 0}, {2,6,4, 0}, {2,6,5, 0}, {2,6,6, 0}, 
        		{4,6,0, 1}, {4,6,1, 1}, {4,6,2, 1}, {4,6,3, 1}, {4,6,4, 1}, {4,6,5, 1}, {4,6,6, 1}, 
        		{5,5,0, 1}, {5,5,1, 1}, {5,5,2, 1}, {5,5,3, 1}, {5,5,4, 1}, {5,5,5, 1}, {5,5,6, 1}, 
        		{6,4,0, 1}, {6,4,1, 1}, {6,4,2, 1}, {6,4,3, 1}, {6,4,4, 1}, {6,4,5, 1}, {6,4,6, 1}, 
        		// Roof trim
        		{1,4,0, 5}, {2,5,0, 5}, {4,5,0, 4}, {5,4,0, 4}, 
        		{1,4,6, 5}, {2,5,6, 5}, {4,5,6, 4}, {5,4,6, 4}, 
        		
        		// Front entrance
        		{3,0,0, 3},
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Bench
        		{4,1,2, 0}, {4,1,3, 0}, {4,1,4, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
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
    
    
    
    // --- Small House 5 --- //
    
    public static class PlainsSmallHouse5 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse5() {}

        public PlainsSmallHouse5(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse5 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse5(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
            
        	// Vertical logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	// Corner posts
            	{1,1,3, 1,7,3}, {7,1,3, 7,7,3}, 
            	{1,1,7, 1,7,7}, {7,1,7, 7,7,7}, 
            	// Window frames
            	{3,3,7, 3,3,7}, {5,3,7, 5,3,7}, 
            	{3,6,7, 3,6,7}, {5,6,7, 5,6,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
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
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Embedded into the floor
            	{3,1,2, 5,1,2}, {2,1,3, 6,1,6}, 
            	// Left wall
            	{1,2,4, 1,2,6}, {1,3,4, 1,3,4}, {1,3,6, 1,3,6}, {1,4,4, 1,4,6}, {1,6,4, 1,7,6}, 
            	// Right wall
            	{7,2,4, 7,2,6}, {7,3,4, 7,3,4}, {7,3,6, 7,3,6}, {7,4,4, 7,4,6}, {7,6,4, 7,7,6}, 
            	// Front wall
            	{2,4,3, 6,4,3}, {2,5,3, 2,6,3}, {4,5,3, 4,6,3}, {6,5,3, 6,6,3}, {2,7,3, 6,7,3}, 
            	{3,9,3, 5,9,3}, 
            	// Back wall
            	{2,2,7, 6,2,7}, {2,3,7, 2,3,7}, {6,3,7, 6,3,7}, {2,4,7, 6,5,7}, {2,6,7, 2,6,7}, {6,6,7, 6,6,7}, {2,7,7, 6,7,7}, 
            	{3,9,7, 5,9,7}, 
            	// Second floor
            	{3,4,2, 5,4,2}, {3,4,4, 6,4,4}, 
            	// Ceiling
            	{2,8,4, 2,8,6}, {3,9,4, 3,9,6}, {5,9,4, 5,9,6}, {6,8,4, 6,8,6}, 
            	{4,10,2, 4,10,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            // Along logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{1,5,4, 1,5,6}, {7,5,4, 7,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Across logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{2,8,3, 6,8,3}, 
            	{2,8,7, 6,8,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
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
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{0,7,2, 0}, {0,7,3, 0}, {0,7,4, 0}, {0,7,5, 0}, {0,7,6, 0}, {0,7,7, 0}, {0,7,8, 0}, 
        		{1,8,2, 0}, {1,8,3, 0}, {1,8,4, 0}, {1,8,5, 0}, {1,8,6, 0}, {1,8,7, 0}, {1,8,8, 0}, 
        		{2,9,2, 0}, {2,9,3, 0}, {2,9,4, 0}, {2,9,5, 0}, {2,9,6, 0}, {2,9,7, 0}, {2,9,8, 0}, 
        		{3,10,2, 0}, {3,10,3, 0}, {3,10,4, 0}, {3,10,5, 0}, {3,10,6, 0}, {3,10,7, 0}, {3,10,8, 0}, 
        		{5,10,2, 1}, {5,10,3, 1}, {5,10,4, 1}, {5,10,5, 1}, {5,10,6, 1}, {5,10,7, 1}, {5,10,8, 1}, 
        		{6,9,2, 1}, {6,9,3, 1}, {6,9,4, 1}, {6,9,5, 1}, {6,9,6, 1}, {6,9,7, 1}, {6,9,8, 1}, 
        		{7,8,2, 1}, {7,8,3, 1}, {7,8,4, 1}, {7,8,5, 1}, {7,8,6, 1}, {7,8,7, 1}, {7,8,8, 1}, 
        		{8,7,2, 1}, {8,7,3, 1}, {8,7,4, 1}, {8,7,5, 1}, {8,7,6, 1}, {8,7,7, 1}, {8,7,8, 1}, 
        		// Roof trim
        		{1,7,2, 5}, {2,8,2, 5}, {3,9,2, 5}, {5,9,2, 4}, {6,8,2, 4}, {7,7,2, 4}, 
        		{1,7,8, 5}, {2,8,8, 5}, {3,9,8, 5}, {5,9,8, 4}, {6,8,8, 4}, {7,7,8, 4}, 
        		// Bench
        		{5,2,6, 3}, {6,2,6, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
            	// Stalls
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
            this.fillWithMetadataBlocks(world, structureBB, 4, 2, 4, 5, 2, 4, Blocks.carpet, GeneralConfig.useVillageColors ? this.townColor3 : 13, Blocks.carpet, GeneralConfig.useVillageColors ? this.townColor3 : 13, false); // 13 is green
            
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
                			GeneralConfig.useVillageColors ? this.townColor : 0); // White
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
    
    public static class PlainsSmallHouse6 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse6() {}

        public PlainsSmallHouse6(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse6 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse6(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1,2}, {5,2},
            	{1,5}, {5,5},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], 0, uw[1], uw[0], 4, uw[1], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }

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
            
            
            // Along logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{1,4,3, 1,4,4}, 
            	{5,4,3, 5,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Across logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{2,4,2, 4,4,2}, {2,4,5, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Bed table with torch
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 2, 1, 4, structureBB);
            this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(-1, this.coordBaseMode), 2,2,4, structureBB);
            
            // Planks
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,2, 4,3,2}, {2,5,2, 4,5,2},
            	// Back wall
            	{2,1,5, 4,3,5}, {2,5,5, 4,5,5}, 
            	// Left wall
            	{1,0,3, 1,3,4}, 
            	// Right wall
            	{5,0,3, 5,3,4}, 
            	
            	// Ceiling
            	{3,6,1, 3,6,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{3, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{0,4,1, 0}, {0,4,2, 0}, {0,4,3, 0}, {0,4,4, 0}, {0,4,5, 0}, {0,4,6, 0}, 
        		{1,5,1, 0}, {1,5,2, 0}, {1,5,3, 0}, {1,5,4, 0}, {1,5,5, 0}, {1,5,6, 0}, 
        		{2,6,1, 0}, {2,6,2, 0}, {2,6,3, 0}, {2,6,4, 0}, {2,6,5, 0}, {2,6,6, 0}, 
        		{4,6,1, 1}, {4,6,2, 1}, {4,6,3, 1}, {4,6,4, 1}, {4,6,5, 1}, {4,6,6, 1}, 
        		{5,5,1, 1}, {5,5,2, 1}, {5,5,3, 1}, {5,5,4, 1}, {5,5,5, 1}, {5,5,6, 1}, 
        		{6,4,1, 1}, {6,4,2, 1}, {6,4,3, 1}, {6,4,4, 1}, {6,4,5, 1}, {6,4,6, 1}, 
        		// Roof trim
        		{1,4,1, 5}, {2,5,1, 5}, {4,5,1, 4}, {5,4,1, 4}, 
        		{1,4,6, 5}, {2,5,6, 5}, {4,5,6, 4}, {5,4,6, 4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,4,3},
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
    
    public static class PlainsSmallHouse7 extends StructureVillageVN.VNComponent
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
    	
        public PlainsSmallHouse7() {}

        public PlainsSmallHouse7(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse7 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse7(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Vertical logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Corner posts
            	{1,0,1, 1,3,1}, {6,0,1, 6,3,1},
            	{1,0,5, 1,3,5}, {6,0,5, 6,3,5},
            	// Floor inset
            	{2,0,2, 2,0,2}, {5,0,2, 5,0,2}, 
            	{2,0,4, 2,0,4}, {5,0,4, 5,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,0,1, 5,0,1}, {2,1,1, 2,1,1}, {5,1,1, 5,1,1}, {2,3,1, 5,4,1}, {3,5,1, 4,5,1}, 
            	// Back
            	{2,0,5, 5,1,5}, {2,3,5, 5,4,5}, {3,5,5, 4,5,5}, 
            	// Left 
            	{1,0,2, 1,1,4}, {1,3,2, 1,3,4}, 
            	// Right
            	{6,0,2, 6,1,4}, {6,3,2, 6,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Along logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{1,2,2, 1,2,4}, 
            	{6,2,2, 6,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Across logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{2,2,1, 5,2,1}, {2,2,5, 5,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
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
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{0,3,0, 0}, {0,3,1, 0}, {0,3,2, 0}, {0,3,3, 0}, {0,3,4, 0}, {0,3,5, 0}, {0,3,6, 0}, 
        		{1,4,0, 0}, {1,4,1, 0}, {1,4,2, 0}, {1,4,3, 0}, {1,4,4, 0}, {1,4,5, 0}, {1,4,6, 0}, 
        		{2,5,0, 0}, {2,5,1, 0}, {2,5,2, 0}, {2,5,3, 0}, {2,5,4, 0}, {2,5,5, 0}, {2,5,6, 0}, 
        		{3,6,0, 0}, {3,6,1, 0}, {3,6,2, 0}, {3,6,3, 0}, {3,6,4, 0}, {3,6,5, 0}, {3,6,6, 0}, 
        		{4,6,0, 1}, {4,6,1, 1}, {4,6,2, 1}, {4,6,3, 1}, {4,6,4, 1}, {4,6,5, 1}, {4,6,6, 1}, 
        		{5,5,0, 1}, {5,5,1, 1}, {5,5,2, 1}, {5,5,3, 1}, {5,5,4, 1}, {5,5,5, 1}, {5,5,6, 1}, 
        		{6,4,0, 1}, {6,4,1, 1}, {6,4,2, 1}, {6,4,3, 1}, {6,4,4, 1}, {6,4,5, 1}, {6,4,6, 1}, 
        		{7,3,0, 1}, {7,3,1, 1}, {7,3,2, 1}, {7,3,3, 1}, {7,3,4, 1}, {7,3,5, 1}, {7,3,6, 1}, 
        		// Roof trim
        		{1,3,0, 5}, {2,4,0, 5}, {3,5,0, 5}, {4,5,0, 4}, {5,4,0, 4}, {6,3,0, 4}, 
        		{1,3,6, 5}, {2,4,6, 5}, {3,5,6, 5}, {4,5,6, 4}, {5,4,6, 4}, {6,3,6, 4}, 
        		// Chair
        		{2,1,4, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
                			GeneralConfig.useVillageColors ? this.townColor2 : 4); // Yellow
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
    
    public static class PlainsSmallHouse8 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 1;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsSmallHouse8() {}

        public PlainsSmallHouse8(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsSmallHouse8 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsSmallHouse8(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Vertical logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Corner posts
            	{2,2,1, 2,6,1}, {6,2,1, 6,6,1}, 
            	{2,2,5, 2,6,5}, {6,2,5, 6,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }

            // Stone
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{3,2,1, 3,5,1}, {4,2,1, 4,2,1}, {4,5,1, 4,5,1}, {5,2,1, 5,5,1}, {3,7,1, 5,7,1}, 
            	// Back
            	{3,2,5, 3,5,5}, {4,2,5, 4,3,5}, {4,5,5, 4,5,5}, {5,2,5, 5,5,5}, {3,7,5, 5,7,5}, 
            	// Left
            	{2,2,2, 2,3,4}, {2,4,2, 2,4,2}, {2,4,4, 2,4,4}, {2,5,2, 2,6,4}, 
            	// Right
            	{6,2,2, 6,3,4}, {6,4,2, 6,4,2}, {6,4,4, 6,4,4}, {6,5,2, 6,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            // Across logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{3,6,1, 5,6,1}, {3,6,5, 5,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,2,2, 5,2,4}, 
            	// High walls
            	{2,7,2, 2,7,4}, {6,7,2, 6,7,4}, 
            	// Ceiling
            	{3,8,2, 5,8,4}, {4,8,0, 4,8,1}, {4,8,5, 4,8,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{2, 4, 3}, {2, 7, 3}, {6, 4, 3}, {6, 7, 3}, {4, 4, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{1,6,0, 0}, {1,6,1, 0}, {2,7,0, 0}, {2,7,1, 0}, {3,8,0, 0}, {3,8,1, 0}, 
        		{1,6,2, 0}, {1,6,3, 0}, {1,6,4, 0}, 
        		{1,6,5, 0}, {1,6,6, 0}, {2,7,5, 0}, {2,7,6, 0}, {3,8,5, 0}, {3,8,6, 0},
        		{2,8,2, 3}, {2,8,3, 0}, {2,8,4, 2}, 
        		
        		{7,6,0, 1}, {7,6,1, 1}, {6,7,0, 1}, {6,7,1, 1}, {5,8,0, 1}, {5,8,1, 1}, 
        		{7,6,2, 1}, {7,6,3, 1}, {7,6,4, 1}, 
        		{7,6,5, 1}, {7,6,6, 1}, {6,7,5, 1}, {6,7,6, 1}, {5,8,5, 1}, {5,8,6, 1},
        		{6,8,2, 3}, {6,8,3, 1}, {6,8,4, 2}, 
        		
        		// Roof trim
        		{2,6,0, 5}, {3,7,0, 5}, {6,6,0, 4}, {5,7,0, 4}, 
        		{2,6,6, 5}, {3,7,6, 5}, {6,6,6, 4}, {5,7,6, 4}, 
        		
        		// Chair
        		{5,3,4, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{3,2,0, 0}, 
        		{4,2,0, 3}, 
        		{5,2,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{4,5,0, 2}, 
            	// Interior
            	{4,6,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{4, 3, 1, 2, 1, 0}, 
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
            	{1,1,2}, {1,1,4}, 
            	// Right
            	{7,1,2}, {7,1,4}, 
            	// Back
            	{3,1,6}, {5,1,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, uvw[0], uvw[1], uvw[2], structureBB);
            	this.placeBlockAtCurrentPosition(world, Blocks.wheat, 7, uvw[0], uvw[1]+1, uvw[2], structureBB);
            }
            
            // Water for the farmland
            for(int[] uvw : new int[][]{
            	// Left
            	{1,1,3},  
            	// Right
            	{7,1,3},  
            	// Back
            	{4,1,6},  
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // --- Interior --- //
            
            
            // Beds
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,3,3,2},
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
	        			{4, 3, 3, -1, 0},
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
    
    
    
    // --- Cobblestone Stable --- //
    
    public static class PlainsStable1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFF          ",
        		"FFFFFF F      F ",
        		"FFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFF ",
        		"FFFFFFFFFFFFFFF ",
        		"FFFFFF P        ",
        		"FFFFFF P        ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsStable1() {}

        public PlainsStable1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsStable1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsStable1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{5,1,2, 6,4,2}, {8,1,2, 14,1,2}, {7,3,2, 14,4,2}, {8,2,2, 8,2,2}, {14,2,2, 14,2,2}, 
            	// Back
            	{5,1,6, 7,4,6}, {13,1,6, 14,4,6}, {8,1,6, 12,1,6}, {8,3,6, 12,4,6}, 
            	// Right
            	{14,1,3, 14,1,5}, {14,3,3, 14,5,5}, 
            	// Left
            	{5,4,3, 5,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            // Along logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	{12,1,3, 12,1,5}, 
            	{14,2,3, 14,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            // Across logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{9,2,2, 13,2,2}, 
            	{8,2,6, 12,2,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{4,6,4, 15,6,4},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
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
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{4,4,1, 3}, {5,4,1, 3}, {6,4,1, 3}, {7,4,1, 3}, {8,4,1, 3}, {9,4,1, 3}, {10,4,1, 3}, {11,4,1, 3}, {12,4,1, 3}, {13,4,1, 3}, {14,4,1, 3}, {15,4,1, 3}, 
        		{4,5,2, 3}, {5,5,2, 3}, {6,5,2, 3}, {7,5,2, 3}, {8,5,2, 3}, {9,5,2, 3}, {10,5,2, 3}, {11,5,2, 3}, {12,5,2, 3}, {13,5,2, 3}, {14,5,2, 3}, {15,5,2, 3}, 
        		{4,6,3, 3}, {5,6,3, 3}, {6,6,3, 3}, {7,6,3, 3}, {8,6,3, 3}, {9,6,3, 3}, {10,6,3, 3}, {11,6,3, 3}, {12,6,3, 3}, {13,6,3, 3}, {14,6,3, 3}, {15,6,3, 3}, 
        		{4,6,5, 2}, {5,6,5, 2}, {6,6,5, 2}, {7,6,5, 2}, {8,6,5, 2}, {9,6,5, 2}, {10,6,5, 2}, {11,6,5, 2}, {12,6,5, 2}, {13,6,5, 2}, {14,6,5, 2}, {15,6,5, 2}, 
        		{4,5,6, 2}, {5,5,6, 2}, {6,5,6, 2}, {7,5,6, 2}, {8,5,6, 2}, {9,5,6, 2}, {10,5,6, 2}, {11,5,6, 2}, {12,5,6, 2}, {13,5,6, 2}, {14,5,6, 2}, {15,5,6, 2}, 
        		{4,4,7, 2}, {5,4,7, 2}, {6,4,7, 2}, {7,4,7, 2}, {8,4,7, 2}, {9,4,7, 2}, {10,4,7, 2}, {11,4,7, 2}, {12,4,7, 2}, {13,4,7, 2}, {14,4,7, 2}, {15,4,7, 2}, 
        		// Trim
        		{4,4,2, 6}, {4,5,3, 6}, {4,5,5, 7}, {4,4,6, 7}, 
        		{15,4,2, 6}, {15,5,3, 6}, {15,5,5, 7}, {15,4,6, 7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{5,3,3, 6}, {5,3,5, 7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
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
            
        	
            // Water trough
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
    
    
    
    // --- Terracotta Stable --- //
    
    public static class PlainsStable2 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsStable2() {}

        public PlainsStable2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsStable2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsStable2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Stained terracotta
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{6,1,1, 14,3,1}, 
            	// Lip
            	{5,4,2, 5,4,4}, 
            	// Back
            	{6,1,5, 14,3,5}, 
            	// Back wall
            	{15,1,2, 15,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, false);	// White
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
            	{4,5,3, 16,5,3}, 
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
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{15, 2, 3}, {10, 2, 5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		
        		// Roof
        		{4,3,0, 3}, {5,3,0, 3}, {6,3,0, 3}, {7,3,0, 3}, {8,3,0, 3}, {9,4,0, 3}, {10,4,0, 3}, {11,4,0, 3}, {12,3,0, 3}, {13,3,0, 3}, {14,3,0, 3}, {15,3,0, 3}, {16,3,0, 3}, 
        		{2,4,1, 3}, {3,4,1, 3}, {4,4,1, 3}, {5,4,1, 3}, {6,4,1, 3}, {7,4,1, 3}, {8,4,1, 3}, {12,4,1, 3}, {13,4,1, 3}, {14,4,1, 3}, {15,4,1, 3}, {16,4,1, 3}, 
        		{4,5,2, 3}, {5,5,2, 3}, {6,5,2, 3}, {7,5,2, 3}, {8,5,2, 3}, {9,5,2, 3}, {10,5,2, 3}, {11,5,2, 3}, {12,5,2, 3}, {13,5,2, 3}, {14,5,2, 3}, {15,5,2, 3}, {16,5,2, 3}, 
        		{4,5,4, 2}, {5,5,4, 2}, {6,5,4, 2}, {7,5,4, 2}, {8,5,4, 2}, {9,5,4, 2}, {10,5,4, 2}, {11,5,4, 2}, {12,5,4, 2}, {13,5,4, 2}, {14,5,4, 2}, {15,5,4, 2}, {16,5,4, 2}, 
        		{2,4,5, 2}, {3,4,5, 2}, {4,4,5, 2}, {5,4,5, 2}, {6,4,5, 2}, {7,4,5, 2}, {8,4,5, 2}, {12,4,5, 2}, {13,4,5, 2}, {14,4,5, 2}, {15,4,5, 2}, {16,4,5, 2}, 
        		{4,3,6, 2}, {5,3,6, 2}, {6,3,6, 2}, {7,3,6, 2}, {8,3,6, 2}, {9,4,6, 2}, {10,4,6, 2}, {11,4,6, 2}, {12,3,6, 2}, {13,3,6, 2}, {14,3,6, 2}, {15,3,6, 2}, {16,3,6, 2}, 
        		// Trim
        		{4,3,1, 6}, {4,3,5, 7}, 
        		{16,3,1, 6}, {16,3,5, 7}, {16,4,2, 6}, {16,4,4, 7}, 
        		{9,3,0, 5}, {11,3,0, 4}, {9,3,6, 5}, {11,3,6, 4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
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
    
    public static class PlainsTannery1 extends StructureVillageVN.VNComponent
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
    	
        public PlainsTannery1() {}

        public PlainsTannery1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsTannery1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsTannery1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,0,3, 6,3,3}, 
            	// Back
            	{2,0,6, 7,1,6}, {2,2,6, 2,2,6}, {4,2,6, 5,2,6}, {7,2,6, 7,2,6}, {2,3,6, 7,3,6}, 
            	// Left
            	{1,0,4, 1,4,5}, 
            	// Right
            	{8,0,3, 8,1,5}, {8,2,3, 8,2,3}, {8,2,5, 8,2,5}, {8,3,3, 8,4,5}, 
            	// Front door
            	{7,0,2, 7,0,2}, {7,3,2, 7,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{5,5,4, 9,5,4}, 
            	// Above door frame
            	{5,4,3, 8,4,3}, 
            	// Door awning
            	{7,4,1, 7,4,2}, 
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
            	{1,3,0, 5,3,1}, 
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
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		// Front
        		{0,3,2, 4,3,2, 3},
        		{0,4,3, 4,4,3, 3},
        		{0,5,4, 4,5,4, 3},
        		{9,4,2, 9,4,2, 3},
        		{5,5,3, 9,5,3, 3},
        		{5,3,1, 5,3,2, 0},
        		{6,4,1, 6,4,2, 0},
        		{8,4,1, 8,4,2, 1},
        		{9,3,1, 9,3,1, 1},
        		// Back
        		{0,3,7, 9,3,7, 2},
        		{0,4,6, 9,4,6, 2},
        		{0,5,5, 9,5,5, 2},
        		// Trims
        		{6,3,1, 6,3,1, 5},
        		{8,3,1, 8,3,1, 4},
        		
        		{0,3,6, 0,3,6, 7},
        		{0,4,5, 0,4,5, 7},
        		{0,4,4, 0,4,4, 6},
        		{0,3,3, 0,3,3, 6},
        		{9,4,5, 9,4,5, 7},
        		{9,3,6, 9,3,6, 7},
        		{9,4,3, 9,4,3, 6},
        		{9,3,2, 9,3,2, 6},
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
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
            
            
            // Vertical logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	{1,0,3, 1,3,3}, {1,0,6, 1,3,6}, 
            	{8,0,2, 8,3,2}, {8,0,6, 8,3,6}, 
            	{6,0,2, 6,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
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
    
    
    
    // --- Terracotta Temple --- //
    
    public static class PlainsTemple3 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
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
    	
        public PlainsTemple3() {}

        public PlainsTemple3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsTemple3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsTemple3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Terracotta
            for(int[] uvwuvw : new int[][]{
            	// Floor rim
            	{2,1,1, 4,4,1}, 
            	{2,1,9, 4,4,9}, 
            	{1,1,2, 1,4,4}, {1,1,6, 1,4,8}, 
            	{5,1,2, 5,4,4}, {5,1,6, 5,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, Blocks.stained_hardened_clay, GeneralConfig.useVillageColors? this.townColor:0, false);	// White
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,0,0}, {5,0,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
                this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,1,0, -1}, {5,1,0, -1}, 
            	{3,4,2, 0}, {3,4,8, 2}, {3,4,10, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Vertical logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	{1,0,1, 1,4,1}, {5,0,1, 5,4,1}, 
            	{1,0,5, 1,4,5}, {5,0,5, 5,4,5}, 
            	{1,0,9, 1,4,9}, {5,0,9, 5,4,9}, 
            	{2,4,1, 2,4,1}, {4,4,1, 4,4,1}, 
            	{2,4,9, 2,4,9}, {4,4,9, 4,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);
            }
            
            
            // Horizontal logs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{2,5,1, 4,5,1}, 
            	{2,5,8, 4,5,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            

            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Floor rim
            	{2,0,1, 4,0,1}, 
            	{1,0,2, 1,0,4}, {1,0,6, 1,0,8}, 
            	{5,0,2, 5,0,4}, {5,0,6, 5,0,8}, 
            	{2,0,9, 4,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,0,2, 4,0,8}, 
            	// Ceiling
            	{1,5,2, 1,5,4}, {1,5,6, 1,5,8}, {5,5,2, 5,5,4}, {5,5,6, 5,5,8}, 
            	{3,6,0, 3,6,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Windows
            // Primary color
        	for (int[] uvw : new int[][]{
        		{1, 2, 3}, {1, 2, 7}, {5, 2, 3}, {5, 2, 7}, {3, 2, 9}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, GeneralConfig.useVillageColors? this.townColor2:4, uvw[0], uvw[1], uvw[2], structureBB); // Yellow
            }
            // Secondary color
        	for (int[] uvw : new int[][]{
        		{1, 3, 3}, {1, 3, 7}, {5, 3, 3}, {5, 3, 7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane, GeneralConfig.useVillageColors? this.townColor:0, uvw[0], uvw[1], uvw[2], structureBB); // White
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{0,4,0, 0,4,1, 0}, {0,4,5, 0,4,5, 0}, {0,4,9, 0,4,10, 0}, 
        		{1,5,0, 1,5,1, 0}, {1,5,5, 1,5,5, 0}, {1,5,9, 1,5,10, 0}, 
        		{2,6,0, 2,6,10, 0}, 
        		{0,5,2, 0,5,2, 3}, {0,5,3, 0,5,3, 0}, {0,5,4, 0,5,4, 2}, {0,5,6, 0,5,6, 3}, {0,5,7, 0,5,7, 0}, {0,5,8, 0,5,8, 2}, 
        		{6,5,2, 6,5,2, 3}, {6,5,3, 6,5,3, 1}, {6,5,4, 6,5,4, 2}, {6,5,6, 6,5,6, 3}, {6,5,7, 6,5,7, 1}, {6,5,8, 6,5,8, 2}, 
        		{4,6,0, 4,6,10, 1}, 
        		{5,5,0, 5,5,1, 1}, {5,5,5, 5,5,5, 1}, {5,5,9, 5,5,10, 1}, 
        		{6,4,0, 6,4,1, 1}, {6,4,5, 6,4,5, 1}, {6,4,9, 6,4,10, 1}, 
        		// Trim
        		{1,4,0, 1,4,0, 5}, {2,5,0, 2,5,0, 5}, {4,5,0, 4,5,0, 4}, {5,4,0, 5,4,0, 4}, 
        		{1,4,10, 1,4,10, 5}, {2,5,10, 2,5,10, 5}, {4,5,10, 4,5,10, 4}, {5,4,10, 5,4,10, 4}, 
        		{0,4,2, 0,4,2, 6}, {0,4,4, 0,4,4, 7}, {0,4,6, 0,4,6, 6}, {0,4,8, 0,4,8, 7}, 
        		{6,4,2, 6,4,2, 6}, {6,4,4, 6,4,4, 7}, {6,4,6, 6,4,6, 6}, {6,4,8, 6,4,8, 7}, 
        		// Benches
        		{2,1,2, 2,1,5, 1}, {4,1,2, 4,1,5, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,0,0, 2,0,0, 0}, 
        		{3,0,0, 3,0,0, 3}, 
        		{4,0,0, 4,0,0, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
        	
            // Brewing stand
        	for (int[] uvw : new int[][]{
        		{3,1,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, ModObjects.chooseModBrewingStandBlock(), 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3,1,1, 2, 1, 0}, 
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
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3;
            	int v = 1;
            	int w = 7;
            	
            	while (u==3 && w==7)
            	{
                	u = 2 + random.nextInt(3);
                	v = 1;
                	w = 6 + random.nextInt(3);
            	}
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 2, 1, 0);
            	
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
    
    
    
    // --- Cobblestone Temple --- //
    
    public static class PlainsTemple4 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"  FFF  ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		" FFFFF ",
        		" FFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 12;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	private int averageGroundLevel = -1;
    	
        public PlainsTemple4() {}

        public PlainsTemple4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsTemple4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsTemple4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1,0,0, 1,0,0}, {5,0,0, 5,0,0}, 
            	// Front wall
            	{1,0,1, 1,3,1}, {2,0,1, 2,8,1}, {3,2,1, 3,2,1}, {3,5,1, 3,6,1}, {4,0,1, 4,8,1}, {1,9,1, 5,9,1}, {2,10,1, 4,10,1}, {3,11,1, 3,11,1}, 
            	// Left wall
            	{0,0,2, 0,4,2}, {0,0,3, 0,1,3}, {0,4,3, 0,4,3}, {0,0,4, 0,4,4},
            	{1,0,2, 1,8,2}, {1,0,3, 1,0,3}, {1,4,3, 1,6,3}, {1,0,4, 1,8,4}, {1,9,2, 1,9,5}, {1,10,2, 1,10,4}, {1,11,3, 1,11,3},
            	{1,0,5, 1,4,6}, {1,0,7, 1,1,7}, {1,4,7, 1,4,7}, {1,0,8, 1,4,8}, 
            	// Right wall
            	{6,0,2, 6,4,2}, {6,0,3, 6,1,3}, {6,4,3, 6,4,3}, {6,0,4, 6,4,4},
            	{5,0,2, 5,8,2}, {5,0,3, 5,0,3}, {5,4,3, 5,6,3}, {5,0,4, 5,8,4}, {5,9,2, 5,9,5}, {5,10,2, 5,10,4}, {5,11,3, 5,11,3},
            	{5,0,5, 5,4,6}, {5,0,7, 5,1,7}, {5,4,7, 5,4,7}, {5,0,8, 5,4,8}, 
            	// Back wall
            	{2,0,9, 2,4,9}, {3,0,9, 3,1,9}, {3,4,9, 3,4,9}, {4,0,9, 4,4,9}, 
            	{2,6,5, 4,6,5}, {2,7,5, 2,8,5}, {4,7,5, 4,8,5}, {2,9,5, 4,10,5}, {3,11,5, 3,11,5}, 
            	// Floor
            	{2,0,2, 2,0,3}, {2,0,4, 4,0,8}, {4,0,2, 4,0,3}, {2,1,7, 2,1,8}, {3,1,8, 3,1,8}, {4,1,7, 4,1,8}, 
            	// Lower ceiling
            	{2,5,2, 4,5,3}, {2,5,4, 3,5,4}, {2,5,5, 4,5,8}, 
            	// Upper ceiling
            	{2,9,2, 4,9,3}, {2,9,4, 3,9,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{1,1,0}, {5,1,0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
                this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Cobblestone slab
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_slab, 3, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneSlabBottomBlock = (Block)blockObject[0]; int biomeCobblestoneSlabBottomMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{0,5,3}, {6,5,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneSlabBottomBlock, biomeCobblestoneSlabBottomMeta, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
                this.coordsCobblestoneSlabBottom = FunctionsVN.addSingleCoordinate(biomeCobblestoneSlabBottomBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,2,0, -1}, {5,2,0, -1}, 
            	{3,2,2, 0}, 
            	{2,4,7, 1}, {3,4,8, 2}, {4,4,7, 3}, 
            	// Second floor
            	{2,7,2, 1}, {4,7,2, 3}, 
            	// Rooftop torches
            	{3,6,7, -1}, {3,10,3, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Cobblestone part 2
            // Used to touch up the remainder after torches were put in place
            for(int[] uvwuvw : new int[][]{
            	// Posts out front
            	{2,6,1, 4,10,1}, {3,11,1, 3,11,1}, 
            	{1,0,1, 1,3,2}, {5,0,1, 5,3,2}, 
            	{1,0,3, 1,3,2}, {5,0,3, 5,3,2}, 
            	{1,1,4, 1,3,4}, {5,1,4, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
                this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Stained Glass Windows
            for (int[] uvw : new int[][]{
            	// Front
            	{3,3,1}, {3,7,1}, 
            	// Left
            	{0,2,3}, {1,2,7}, {1,7,3}, 
            	// Right
            	{6,2,3}, {5,2,7}, {5,7,3}, 
            	// Back
            	{3,7,5}, {3,2,9}, 
        		})
            {
        		for (int i=0; i<2; i++)
        		{
        			this.placeBlockAtCurrentPosition(world, Blocks.stained_glass_pane,
        					i==0 ? (GeneralConfig.useVillageColors? this.townColor2:4) : (GeneralConfig.useVillageColors? this.townColor:0), // Yellow and white
        					uvw[0], uvw[1]+i, uvw[2], structureBB);
        		}
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof trim
        		{1,4,1, 1,4,1, 0}, {1,8,1, 1,8,1, 4}, {1,8,5, 1,8,5, 4}, 
        		{5,4,1, 5,4,1, 1}, {5,8,1, 5,8,1, 5}, {5,8,5, 5,8,5, 5}, 
        		{0,4,2, 0,4,2, 3}, {0,4,4, 0,4,4, 2}, 
        		{6,4,2, 6,4,2, 3}, {6,4,4, 6,4,4, 2}, 
        		// Interior
        		{3,0,3, 3,0,3, 3}, 
        		{1,1,3, 1,1,3, 1}, {5,1,3, 5,1,3, 0}, 
        		{2,2,8, 2,2,8, 1}, {4,2,8, 4,2,8, 0}, 
        		{2,1,6, 2,1,6, 3}, {3,1,7, 3,1,7, 3}, {4,1,6, 4,1,6, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
                this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);	
            }
            
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		// Roof trim
        		{4,1,4, 4,10,4, 3},  
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
            
            
            // Brewing stand
        	for (int[] uvw : new int[][]{
        		{2,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, ModObjects.chooseModBrewingStandBlock(), 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	{3,0,1, 2, 1, 0}, 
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
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 2;
            	int v = 1;
            	int w = 4;
            	
            	while (u==2 && w==4)
            	{
                	u = 2 + random.nextInt(3);
                	w = 2 + random.nextInt(7);
                	
                	if (u==3 && w==2) // At the entrance
                	{
                		v=0;
                	}
                	else if ( // On the split level
                			(u==2 || u==4) && (w==6 || w==7)
                			||
                			(u==3  && (w==7 || w==8)) 
                			)
                	{
                		v=2;
                	}
                	else if ((u==2 || u==4) && w==8) // At the very back
                	{
                		v=3;
                	}
                	else {v=1;}
            	}
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 2, 1, 0);
            	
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
    
    public static class PlainsToolSmith1 extends StructureVillageVN.VNComponent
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
        		"        FF  ",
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
    	
        public PlainsToolSmith1() {}

        public PlainsToolSmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsToolSmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsToolSmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            

            // Logs
            // Vertical
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,0,4, 1,3,4}, {1,0,7, 1,3,7}, 
            	{7,0,2, 7,3,2}, {10,0,2, 10,3,2}, 
            	{7,0,4, 7,3,4}, {10,0,7, 10,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            // Planks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back
            	{2,3,7, 9,3,7}, 
            	{2,2,7, 2,2,7}, {9,2,7, 9,2,7}, 
            	{2,1,7, 9,1,7}, 
            	// Top of entry
            	{8,4,3, 9,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            // Logs Across
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{3,2,4, 5,2,4}, 
            	{3,2,7, 8,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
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
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left
            	{1,1,5, 1,4,6}, 
            	// Right
            	{10,4,5, 10,4,6}, 
            	{10,1,3, 10,3,6}, 
            	// Front 
            	{2,3,4, 6,3,4}, 
            	{2,2,4, 2,2,4}, {6,2,4, 6,2,4}, 
            	{2,1,4, 6,1,4}, 
            	{7,1,3, 7,3,3}, 
            	{8,3,2, 9,4,2}, 
            	// Table
            	{2,1,5, 2,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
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
        		{0,3,3, 5,3,3, 3}, 
        		{0,4,4, 6,4,4, 3}, {11,4,4, 11,4,4, 3}, 
        		{0,5,5, 7,5,5, 3}, {10,5,5, 11,5,5, 3}, 
        		// Back roof
        		{0,5,6, 11,5,6, 2}, 
        		{0,4,7, 11,4,7, 2}, 
        		{0,3,8, 11,3,8, 2}, 
        		// Left roof
        		{6,3,1, 6,3,3, 0}, 
        		{7,4,1, 7,4,4, 0}, 
        		{8,5,1, 8,5,5, 0}, 
        		// Right roof
        		{9,5,1, 9,5,5, 1}, 
        		{10,4,1, 10,4,4, 1}, 
        		{11,3,1, 11,3,3, 1}, 
        		// Trim
        		{0,3,4, 0,3,4, 6}, {0,4,5, 0,4,5, 6}, {0,4,6, 0,4,6, 7}, {0,3,7, 0,3,7, 7}, 
        		{11,3,4, 11,3,4, 6}, {11,4,5, 11,4,5, 6}, {11,4,6, 11,4,6, 7}, {11,3,7, 11,3,7, 7}, 
        		{7,3,1, 7,3,1, 5}, {8,4,1, 8,4,1, 5}, {9,4,1, 9,4,1, 4}, {10,3,1, 10,3,1, 4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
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
    
    public static class PlainsWeaponsmith1 extends StructureVillageVN.VNComponent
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
    	
        public PlainsWeaponsmith1() {}

        public PlainsWeaponsmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static PlainsWeaponsmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsWeaponsmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,1,2, 6,3,3}, 
            	{7,1,1, 8,3,1}, {7,5,1, 8,6,1}, 
            	{7,1,7, 8,3,7}, {7,5,7, 8,6,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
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
            
            
            // Planks part 2 so that we can place torch
            for(int[] uvwuvw : new int[][]{
            	{6,5,2, 6,5,6}, {9,5,2, 9,5,6}, 
            	{9,1,2, 9,3,6}, 
            	// Table
            	{8,1,6, 8,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(1, this.coordBaseMode), 10, 2, 4, structureBB);
            
            
            // Logs
            // Vertical
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,0,1, 6,5,1}, {9,0,1, 9,5,1}, 
            	{6,0,7, 6,5,7}, {9,0,7, 9,5,7}, 
            	{5,1,4, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            // Along
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for(int[] uvwuvw : new int[][]{
            	{9,4,2, 9,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            // Across
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{3,2,7, 5,2,7}, 
            	{7,4,1, 8,4,1}, 
            	{7,4,7, 8,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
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
        		{5,5,0, 5,5,8, 0}, 
        		{6,6,0, 6,6,8, 0}, 
        		{7,7,0, 7,7,8, 0}, 
        		{8,7,0, 8,7,8, 1}, 
        		{9,6,0, 9,6,8, 1}, 
        		{10,5,0, 10,5,8, 1}, 
        		// Roof trim
        		{6,5,0, 6,5,0, 5}, {9,5,0, 9,5,0, 4}, {7,6,0, 7,6,0, 5}, {8,6,0, 8,6,0, 4}, 
        		{6,5,8, 6,5,8, 5}, {9,5,8, 9,5,8, 4}, {7,6,8, 7,6,8, 5}, {8,6,8, 8,6,8, 4}, 
        		// Chairs
        		{7,1,6, 7,1,6, 3}, {8,1,5, 8,1,5, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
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
            	{6,1,2, 3, 1, 0}, 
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
    
    
    
    // ------------------ //
    // --- Road Decor --- //
    // ------------------ //
    
    
    // --- Road Decor --- //
    
    public static class PlainsStreetDecor1 extends StructureVillageVN.VNComponent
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
    	
        public PlainsStreetDecor1() {}

        public PlainsStreetDecor1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            this.isDecoration = true;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static PlainsStreetDecor1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new PlainsStreetDecor1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            			Reference.plainsDecorWeights,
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
		LAMP, OAK_TREE, FLOWER_PATCH, HAY_PILE, NOTHING;
	}
    
	/**
	 * Returns a list of blocks and coordinates used to construct a decor piece
	 */
	public static ArrayList<BlueprintData> getRandomPlainsDecorBlueprint(MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random, boolean allowPiles)
	{
		DecorType decor = (DecorType) FunctionsVN.weightedRandom(
    			new DecorType[] {DecorType.LAMP, DecorType.OAK_TREE, DecorType.FLOWER_PATCH, DecorType.HAY_PILE, DecorType.NOTHING},
    			new double[] {
    					2, // Plains Lamp 1 - Stripped log post with four torches
    					1, // Oak tree
    					1, // Plains flower patch
    					allowPiles ? 1 : 0, // Pile of hay
    					2  // Nothing
    					},
    			random);
		
		return getPlainsDecorBlueprint(decor, materialType, disallowModSubs, biome, coordBaseMode, random);
	}
	public static ArrayList<BlueprintData> getPlainsDecorBlueprint(DecorType decorType, MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random)
	{
		ArrayList<BlueprintData> blueprint = new ArrayList<BlueprintData>(); // The blueprint to export

		
		// Generate per-material blocks
		
		Object[] blockObject;
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, materialType, biome, disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, materialType, biome, disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (biome!=null && biome.topBlock!=null) {biomeTopBlock=biome.topBlock; biomeTopMeta=0;}
		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, materialType, biome, disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (biome!=null && biome.fillerBlock!=null) {biomeFillerBlock=biome.fillerBlock; biomeFillerMeta=0;}
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, materialType, biome, disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
		
    	
    	// For stripped wood specifically
    	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, materialType, 0, true);
    	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
    	
    	// For pile generation
    	List<int[]>[] pileUVWCoords;
    	
    	
        switch (decorType)
        {
    	case LAMP: // Plains Lamp 1 - Stripped log post with four torches

            BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
        	BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
    		BlueprintData.addFillWithBlocks(blueprint, 0, 0, 0, 0, 2, 0, biomeFenceBlock, biomeFenceMeta);
    		BlueprintData.addPlaceBlock(blueprint, 0, 3, 0, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta);
    		for (int[] lamp_uwm : new int[][]{
    			{-1,0,3},
    			{1,0,1},
    			{0,-1,2},
    			{0,1,0}
    			}) {
    			BlueprintData.addPlaceBlock(blueprint, lamp_uwm[0], 3, lamp_uwm[1], Blocks.torch, StructureVillageVN.getTorchRotationMeta(lamp_uwm[2], coordBaseMode));
    		}
    		
    		break;
    	
    	case OAK_TREE: // Oak tree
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
