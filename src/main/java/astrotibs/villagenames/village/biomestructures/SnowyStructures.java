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

public class SnowyStructures
{
	// -------------------- //
    // --- Start Pieces --- //
	// -------------------- //
	
	// --- Ice Spire --- //
    
    public static class SnowyMeetingPoint1 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"FFPPPFFFFFFF",
            	"PPPPPPPPPPPP",
            	"PPFPPFFFFPPP",
            	"PPPPPFFFFPPP",
            	"FPPPPFFFFPPF",
            	"FFPPPFFFFPPF",
            	"FFFPPPPPPPPF",
            	"FFFFFFFFPPPF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
	    public SnowyMeetingPoint1() {}
		
		@SuppressWarnings("rawtypes")
		public SnowyMeetingPoint1(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (new int[]{8,1,2,4})[this.coordBaseMode], this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + (new int[]{4,8,1,2})[this.coordBaseMode], 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (new int[]{2,1,8,4})[this.coordBaseMode], this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + (new int[]{4,2,1,8})[this.coordBaseMode], 1, this.getComponentType());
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
        	
        	// Stripped wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), true);
        	Block biomeStrippedWoodOrLogOrLogHorAlongBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogHorAlongMeta = blockMetaPair.getMeta();
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2!=0? 1:0), true);
        	Block biomeStrippedWoodOrLogOrLogHorAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogHorAcrossMeta = blockMetaPair.getMeta();
        	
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
        			this.getXWithOffset(2, 5),
        			this.getYWithOffset(2),
        			this.getZWithOffset(2, 5));
        	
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
        	
    		
            // Decor
            int[][] decorUVW = new int[][]{
            	{1, 1, 1},
            	{9, 1, 7},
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
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 3,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
        	
        	// Set grass
        	this.fillWithMetadataBlocks(world, structureBB, 0, 0, 7, 1, 0, 7, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 0, 0, 0, 0, 0, 3, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 1, 0, 0, 1, 0, 2, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 2, 0, 0, 2, 0, 1, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 3, 0, 0, 7, 0, 0, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 5, 0, 7, 11, 0, 7, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 11, 0, 0, 11, 0, 3, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	// Set dirt
        	this.fillWithMetadataBlocks(world, structureBB, 5, 0, 2, 8, 0, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 2, 0, 5, structureBB);
        	
        	// Place the "stripped wood" rim around the "art"
        	this.fillWithMetadataBlocks(world, structureBB, 5, 1, 2, 7, 1, 2, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 5, 1, 3, 5, 1, 5, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 6, 1, 5, 8, 1, 5, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 8, 1, 2, 8, 1, 4, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, false);
        	
        	// Set snow layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, 0, 0, 1, 7, structureBB);
	        	this.fillWithMetadataBlocks(world, structureBB, 0, 1, 1, 0, 1, 3, biomeSnowLayerBlock, 0, biomeSnowLayerBlock, 0, false);
	        	this.fillWithMetadataBlocks(world, structureBB, 0, 1, 0, 5, 1, 0, biomeSnowLayerBlock, 0, biomeSnowLayerBlock, 0, false);
	        	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, 0, 8, 1, 7, structureBB);
	        	this.fillWithMetadataBlocks(world, structureBB, 10, 1, 7, 11, 1, 7, biomeSnowLayerBlock, 0, biomeSnowLayerBlock, 0, false);
	        	this.fillWithMetadataBlocks(world, structureBB, 11, 1, 0, 11, 1, 3, biomeSnowLayerBlock, 0, biomeSnowLayerBlock, 0, false);
	        	this.fillWithMetadataBlocks(world, structureBB, 5, 2, 2, 8, 2, 5, biomeSnowLayerBlock, 0, biomeSnowLayerBlock, 0, false);
            }
        	
        	
        	// Ice spire
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];
        	for(int[] uvwuvw : new int[][]{
            	{6,1,3, 7,2,4}, 
            	{6,3,4, 6,7,4}, 
            	{7,3,3, 7,5,3}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePackedIceBlock, biomePackedIceMeta, biomePackedIceBlock, biomePackedIceMeta, false);
        		this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Place the sign base. Concrete if requested/allowed, ice otherwise
        	if (GeneralConfig.useVillageColors)
        	{
        		Object[] tryConcrete = ModObjects.chooseModConcrete(townColor);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
            	
            	this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, 2, 1, 5, structureBB);
        	}
        	else
        	{
        		this.placeBlockAtCurrentPosition(world, biomePackedIceBlock, biomePackedIceMeta, 2, 1, 5, structureBB);
        		this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {2,1,5});
        	}
        	
        	
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 2;
    			int signYBB = 2;
    			int signZBB = 5;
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
                    int bannerXBB = 10;
        			int bannerZBB = 2;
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
	        			{3, 1, 3, -1, 0},
	        			{10, 1, 4, -1, 0},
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
    
    
    
	// --- Frozen Fountain --- //
    
    public static class SnowyMeetingPoint2 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"    PPP    ",
            	"  PPPPPPP  ",
            	" PPPFFFPPP ",
            	"PPPFFFFFPPP",
            	"PPPFFFFFPFP",
            	"PPPFFFFFPPP",
            	" PPPFFFPPPF",
            	"  PPPPPPP  ",
            	"    PPP F  ",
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
    	
	    public SnowyMeetingPoint2() {}
		
		@SuppressWarnings("rawtypes")
		public SnowyMeetingPoint2(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode%2==0?4:3), this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode%2==0?3:4), 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode%2==0?4:3), this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode%2==0?3:4), 1, this.getComponentType());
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.standing_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStandingSignBlock = (Block)blockObject[0];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodenStairsBlock = (Block)blockObject[0];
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
        			this.getXWithOffset(9, 4),
        			this.getYWithOffset(1),
        			this.getZWithOffset(9, 4));
        	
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
        	
        	// Set grass
        	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 8, 0, 0, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 10, 0, 2, structureBB);
        	this.fillWithMetadataBlocks(world, structureBB, 4, 0, 2, 6, 0, 6, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 3, 0, 3, 3, 0, 5, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 7, 0, 3, 7, 0, 5, biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
        	// Set dirt
        	this.fillWithMetadataBlocks(world, structureBB, 5, 0, 2, 8, 0, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 2, 0, 5, structureBB);
        	this.fillWithMetadataBlocks(world, structureBB, 5, 0, 3, 5, 0, 5, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 4, 0, 4, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 6, 0, 4, structureBB);
        	// Stone brick for some reason
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stonebrick, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeStoneBrickBlock = (Block)blockObject[0]; int biomeStoneBrickMeta = (Integer)blockObject[1];
        	this.placeBlockAtCurrentPosition(world, biomeStoneBrickBlock, biomeStoneBrickMeta, 6, 0, 3, structureBB);
        	this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(biomeStoneBrickBlock, Blocks.stonebrick, null, this.coordsStoneBrick, new int[] {6, 0, 3});
        	
        	// Ice fountain
        	
        	// Ice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];

            for(int[] uvwuvw : new int[][]{
            	{5,1,3, 5,2,5}, 
            	{4,1,4, 4,2,4}, 
            	{6,1,4, 6,2,4}, 
            	{5,3,4, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePackedIceBlock, biomePackedIceMeta, biomePackedIceBlock, biomePackedIceMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	// Torch
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{5,4,4, -1},
        	})
        	{
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        	}
        	
        	// Rim
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{2,1,3,0})[this.coordBaseMode], 6, 1, 2, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{2,1,3,0})[this.coordBaseMode], 5, 1, 2, structureBB); // Front-center
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?0:2,              4, 1, 2, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{2,1,3,0})[this.coordBaseMode], 4, 1, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?0:2,              3, 1, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?0:2,              3, 1, 4, structureBB); // Left-center
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{3,0,2,1})[this.coordBaseMode], 3, 1, 5, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?0:2,              4, 1, 5, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{3,0,2,1})[this.coordBaseMode], 4, 1, 6, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{3,0,2,1})[this.coordBaseMode], 5, 1, 6, structureBB); // Back-center
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?1:3,              6, 1, 6, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{3,0,2,1})[this.coordBaseMode], 6, 1, 5, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?1:3,              7, 1, 5, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?1:3,              7, 1, 4, structureBB); // Right-center
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, (new int[]{2,1,3,0})[this.coordBaseMode], 7, 1, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeWoodenStairsBlock, this.coordBaseMode%2==0?1:3,              6, 1, 3, structureBB);
        	        	
        	
        	// Place the sign base. Concrete if requested/allowed, ice otherwise
        	if (GeneralConfig.useVillageColors)
        	{
        		Object[] tryConcrete = ModObjects.chooseModConcrete(townColor);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
            	
            	this.placeBlockAtCurrentPosition(world, concreteBlock, concreteMeta, 9, 0, 4, structureBB);
        	}
        	else
        	{
        		this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 9, 0, 4, structureBB);
        	}
        	
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 9;
    			int signYBB = 1;
    			int signZBB = 4;
                int signX = this.getXWithOffset(signXBB, signZBB);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeStandingSignBlock, StructureVillageVN.getSignRotationMeta(4, this.coordBaseMode, false), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX, signY, signZ, signContents);
            }
            
    		
    		
			// Banner    		
    		if (GeneralConfig.villageBanners)
    		{
    			Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
        		if (testForBanner!=null)
    			{
                    int bannerXBB = 8;
        			int bannerZBB = 7;
        			int bannerYBB = 1;
        			
        			int bannerX = this.getXWithOffset(bannerXBB, bannerZBB);
        			int bannerY = this.getYWithOffset(bannerYBB);
                    int bannerZ = this.getZWithOffset(bannerXBB, bannerZBB);
                    
                    // Place a plank foundation
                    this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, bannerXBB, bannerYBB-1, bannerZBB, structureBB);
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
	        			{7, 1, 1, -1, 0},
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
    
    
	// --- Snowy Pavilion --- //
    
    public static class SnowyMeetingPoint3 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"F PPP  ",
            	" PPPPP ",
            	"PPFPFPP",
            	"PPPPPPP",
            	"PPFPFPP",
            	" PPPPPF",
            	"  PPPF ",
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
    	
	    public SnowyMeetingPoint3() {}
		
		@SuppressWarnings("rawtypes")
		public SnowyMeetingPoint3(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 2, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 2, 3, this.getComponentType());
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 2, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 2, 1, this.getComponentType());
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeLanternMeta = (Integer)blockObject[1];
        	
        	// Stripped Wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), true);
        	Block biomeStrippedWoodOrLogOrLogHorAlongBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogHorAlongMeta = blockMetaPair.getMeta();
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2!=0? 1:0), true);
        	Block biomeStrippedWoodOrLogOrLogHorAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogHorAcrossMeta = blockMetaPair.getMeta();
        	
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
        			this.getXWithOffset(3, 3),
        			this.getYWithOffset(3),
        			this.getZWithOffset(3, 3));
        	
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
        	
        	// Set grass
        	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 2, 0, 2, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 2, 0, 4, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 4, 0, 4, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 4, 0, 2, structureBB);
        	// Set these grass blocks into ground level
    		for (int[] uw: new int[][]{
    			{0, 6},
    			{5, 0},
    			{6, 1},
    		})
    		{
    			int k = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(uw[0], uw[1]), this.getZWithOffset(uw[0], uw[1])) - 1;
        		
                if (k > -1) {this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uw[0], k+1-this.boundingBox.minY, uw[1], structureBB);}
    		}
        	
            // Pavilion
            
            // Posts
            this.fillWithMetadataBlocks(world, structureBB, 2, 1, 2, 2, 3, 2, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 2, 1, 4, 2, 3, 4, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 4, 1, 4, 4, 3, 4, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            this.fillWithMetadataBlocks(world, structureBB, 4, 1, 2, 4, 3, 2, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            
        	// Place the "stripped wood" roof
        	this.fillWithMetadataBlocks(world, structureBB, 2, 4, 2, 3, 4, 2, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 2, 4, 3, 2, 4, 4, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 3, 4, 4, 4, 4, 4, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, biomeStrippedWoodOrLogOrLogHorAcrossBlock, biomeStrippedWoodOrLogOrLogHorAcrossMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 4, 4, 2, 4, 4, 3, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, biomeStrippedWoodOrLogOrLogHorAlongBlock, biomeStrippedWoodOrLogOrLogHorAlongMeta, false);
        	
        	// Add torches
        	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, 1, 4, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeLanternMeta, 1, 3, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, 5, 4, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeLanternMeta, 5, 3, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, 3, 4, 1, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeLanternMeta, 3, 3, 1, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, 3, 4, 5, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeLanternMeta, 3, 3, 5, structureBB);
        	
        	
        	// Place the sign base. Concrete if requested/allowed
        	if (GeneralConfig.useVillageColors)
        	{
        		Object[] tryConcrete = ModObjects.chooseModConcrete(townColor);
            	Block concreteBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
            	if (tryConcrete != null) {concreteBlock = (Block) tryConcrete[0]; concreteMeta = (Integer) tryConcrete[1];}
            	
            	this.fillWithMetadataBlocks(world, structureBB, 3, 3, 3, 3, 5, 3, concreteBlock, concreteMeta, concreteBlock, concreteMeta, false);
        	}
        	else
        	{
        		this.fillWithMetadataBlocks(world, structureBB, 3, 3, 3, 3, 5, 3, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);
        	}
        	
        	
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 2;
    			int signYBB = 3;
    			int signZBB = 3;
                int signX = this.getXWithOffset(signXBB, signZBB);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(3, this.coordBaseMode, true), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX, signY, signZ, signContents);
        		
                int signXBB2 = 4;
                int signX2 = this.getXWithOffset(signXBB2, signZBB);
                int signZ2 = this.getZWithOffset(signXBB2, signZBB);
                
                // I need to make a duplicate TileEntity because the first one gets consumed when applied to the first sign
        		TileEntitySign signContents2 = new TileEntitySign();
        		for (int i=0; i<4; i++) {signContents2.signText[i] = signContents.signText[i];}
                
    			world.setBlock(signX2, signY, signZ2, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(1, this.coordBaseMode, true), 2); // 2 is "send change to clients without block update notification"
        		world.setTileEntity(signX2, signY, signZ2, signContents2);
            }
            
    		
    		
    		
			// Banner    		
    		if (GeneralConfig.villageBanners)
    		{
    			Block testForBanner = ModObjects.chooseModBannerBlock(); // Checks to see if supported mod banners are available. Will be null if there aren't any.
        		if (testForBanner!=null)
    			{
                    int bannerXBB = 5;
        			int bannerZBB = 0;
        			int bannerYBB = 1;
        			/*
        			if (this.bannerY==0)
        			{
        				this.bannerY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(bannerXBB, bannerZBB), this.getZWithOffset(bannerXBB, bannerZBB))-this.boundingBox.minY +1;
        				bannerYBB = this.bannerY;
        			}
        			else {bannerYBB = this.bannerY;}
        			*/
        			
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
	        			{5, 1, 1, -1, 0},
	        			{5, 1, 5, -1, 0},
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
    
    
    // --- Animal Pen 1 --- //
    
    public static class SnowyAnimalPen1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFF ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 2;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyAnimalPen1() {}

        public SnowyAnimalPen1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyAnimalPen1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyAnimalPen1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,1,1, 8,1,1}, 
            	{2,1,7, 8,1,7}, 
            	{2,1,2, 2,1,6}, 
            	{8,1,2, 8,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }

            
        	// Grass
        	for(int[] uvwuvw : new int[][]{
            	{3,1,2, 7,1,6},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Surrounding
            	// Front
            	{2,2,1, 3,2,1}, {7,2,1, 8,2,1}, 
            	// Back
            	{2,2,7, 8,2,7}, 
            	// Left
            	{2,2,2, 2,2,6}, 
            	// Right
            	{8,2,2, 8,2,6}, 
            	// Torch posts
            	{4,2,1, 4,3,1}, {6,2,1, 6,3,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{5,2,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,4,1, -1}, {6,4,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Trough
            	{4,2,3, 6,2,3}, 
            	{4,2,4, 4,2,4}, 
            	{4,2,5, 6,2,5}, 
            	{6,2,4, 6,2,4}, 
            	// Trough Bottom
            	{5,1,4, 5,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{5,2,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front
        		{4,1,0, 0}, {5,1,0, 3}, {6,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside of pen
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 5}, {0,1,5, 3}, {0,1,6, 0}, {0,1,7, 0}, 
	            	{1,1,0, 0}, {1,1,1, 0}, {1,1,2, 4}, {1,2,5, 2}, {1,1,6, 4}, {1,1,7, 0}, 
	            	{2,1,0, 0}, 
	            	{3,1,0, 4}, 
	            	{7,1,0, 4}, 
	            	// Inside of pen
	            	{3,2,2, 0}, {3,2,3, 0}, {3,2,4, 0}, {3,2,5, 0}, {3,2,6, 0}, 
	            	{4,2,2, 0}, {4,2,6, 0}, 
	            	{5,2,6, 0}, 
	            	{6,2,2, 0}, {6,2,6, 0}, 
	            	{7,2,2, 0}, {7,2,3, 0}, {7,2,4, 0}, {7,2,5, 0}, {7,2,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Snow Block
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwm : new int[][]{
            	{0,1,4}, 
            	{1,1,3}, {1,1,4}, {1,2,4}, {1,1,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeSnowBlock, biomeSnowMeta, uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }
    		
            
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
        	
        	
            // Animals
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{5,2,2}, 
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
    
    
    // --- Animal Pen 2 --- //
    
    public static class SnowyAnimalPen2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		"FFFFFFFFF",
        		" FFFFFFFF",
        		" FFFF    ",
        		" FFFF    ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 3;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyAnimalPen2() {}

        public SnowyAnimalPen2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyAnimalPen2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyAnimalPen2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Surrounding
            	{4,1,0, 4,1,2}, 
            	{5,1,2, 8,1,2}, 
            	{8,1,3, 8,1,7}, 
            	{0,1,7, 7,1,7}, 
            	{0,1,3, 0,1,6}, 
            	{1,1,0, 1,1,3}, 
            	{2,1,0, 2,1,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{3,1,0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lantern
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,2,7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{1,0,5}, {1,0,6}, {2,0,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            }

            
        	// Grass pit in the ground
        	for(int[] uvw : new int[][]{
            	{2,0,3},  
            	})
            {
            	this.clearCurrentPositionBlocksUpwards(world, uvw[0], uvw[1], uvw[2], structureBB); 
            	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uvw[0], uvw[1]-1, uvw[2], structureBB); 
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{2,1,4, 0}, 
	            	{3,1,2, 0}, {3,1,3, 0}, {3,1,4, 0}, {3,1,5, 3}, 
	            	{4,1,3, 0}, {4,1,6, 0}, 
	            	{5,1,3, 0}, {5,1,4, 2}, {5,1,6, 0}, 
	            	{6,1,3, 0}, {6,1,5, 0}, {6,1,6, 0}, 
	            	{7,1,4, 0}, {7,1,5, 0}, {7,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Snow Block
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwm : new int[][]{
            	{4,1,4}, 
            	{4,1,5}, 
            	{4,2,5}, 
            	{5,1,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeSnowBlock, biomeSnowMeta, uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }
    		
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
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
        	
        	
            // Animals
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{2,0,3}, 
	        			{6,1,4}, 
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
    
    
    // --- Armorer House 1 --- //
    
    public static class SnowyArmorerHouse1 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyArmorerHouse1() {}

        public SnowyArmorerHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyArmorerHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyArmorerHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{1,1,1, 5,1,3}, 
            	{1,1,4, 1,1,5}, {5,1,4, 5,1,5}, 
            	// Front wall
            	{1,2,1, 1,3,1}, {5,2,1, 5,3,1}, 
            	{2,4,1, 2,5,1}, {4,4,1, 4,5,1}, 
            	{3,5,1, 3,6,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }

        	            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,2,5, -1}, {5,2,5, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject();
        	Block dioriteStairsBlock = ModObjects.chooseModDioriteStairsBlock();
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject();
        	if (dioriteBlockObject==null || dioriteStairsBlock==null || dioriteWallObject==null)
        	{
            	dioriteBlockObject = new Object[]{Blocks.cobblestone, 0};
            	dioriteStairsBlock = Blocks.stone_stairs;
            	dioriteWallObject = new Object[]{Blocks.cobblestone_wall, 0};
        	}
        	Block dioriteBlock=(Block)dioriteBlockObject[0]; int dioriteMeta=(Integer)dioriteBlockObject[1];
        	Block dioriteWallBlock=(Block)dioriteWallObject[0]; int dioriteWallMeta=(Integer)dioriteWallObject[1];
        	
        	// Diorite block
        	for(int[] uvwuvw : new int[][]{
            	// Furnace base
        		{2,1,4, 4,1,5}, 
        		// Body
        		{2,2,5, 2,2,5}, {4,2,5, 4,2,5}, 
        		// Chimney
        		{3,3,5, 3,7,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	// Diorite stairs
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,3,5, 0}, {4,3,5, 1}, 
        		})
            {
                this.placeBlockAtCurrentPosition(world, dioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(dioriteStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	// Diorite wall
        	for(int[] uvwuvw : new int[][]{
            	{3,8,5, 3,8,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{3,2,5, 2}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }

        	            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Individual vertical stripped log placements easier for the back wall
            for(int[] uvw : new int[][]{
            	{1,2,6}, 
            	{2,1,6}, {2,3,6}, {2,5,6}, 
            	{3,2,6}, {3,4,6}, {3,6,6}, 
            	{4,1,6}, {4,3,6}, {4,5,6}, 
            	{5,2,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvw : new int[][]{
            	// Front wall
            	{2,2,1}, {2,3,1}, 
            	{3,4,1}, 
            	{4,2,1}, {4,3,1}, 
            	// Back wall
            	{1,1,6}, {1,3,6}, 
            	{2,2,6}, {2,4,6}, 
            	{3,1,6}, {3,3,6}, {3,5,6}, 
            	{4,2,6}, {4,4,6}, 
            	{5,1,6}, {5,3,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,2,0, 0,3,7}, 
            	{1,4,0, 1,5,7}, 
            	{2,6,0, 2,6,7}, 
            	{3,7,0, 3,7,4}, {3,7,6, 3,7,7}, 
            	{4,6,0, 4,6,7}, 
            	{5,4,0, 5,5,7}, 
            	{6,2,0, 6,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Lantern post
            	{3,5,0, 3,6,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,4,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Tall Grass
            for (int[] uvwg : new int[][]{ // g is grass type
            	{5,1,0, 0}, 
            })
            {
    			if (uvwg[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvwg[0], uvwg[1], uvwg[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvwg[0], uvwg[1], uvwg[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvwg[0], uvwg[1]+1, uvwg[2], structureBB);
    			}
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,7, 0}, 
	            	{1,1,0, 0}, {1,1,7, 0}, 
	            	{2,1,0, 0}, {2,1,7, 0}, 
	            	{3,1,7, 0}, 
	            	{4,1,0, 0}, {4,1,7, 0}, 
	            	{5,1,7, 0}, 
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, {6,1,7, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{3,1,0, 3}, 
        		// Surrounding the chimney
        		{2,7,4, 3}, {4,7,4, 3}, 
        		{2,7,5, 0}, 
        		{2,7,6, 2}, {4,7,6, 2}, 
        		{4,7,5, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 5;
        	int chestV = 2;
        	int chestW = 2;
        	int chestO = 3; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_ARMORER);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 0}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 5;
            	int v = 2;
            	int w = 2;
            	
            	while (u==5 && w==2)
            	{
                	u = 1+random.nextInt(5);
                	w = 2+random.nextInt(3);
            	}
            	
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
    
    
    // --- Armorer House 2 --- //
    
    public static class SnowyArmorerHouse2 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyArmorerHouse2() {}

        public SnowyArmorerHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyArmorerHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyArmorerHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
        	
        	
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 2,3,1}, {4,1,1, 5,3,1}, 
            	{2,4,1, 4,5,1}, 
            	{3,6,1, 3,6,1}, 
            	// Back wall
            	{1,1,5, 5,3,5}, 
            	{2,4,5, 4,5,5}, 
            	{3,6,5, 3,6,5}, 
            	// Left wall
            	{1,1,2, 1,3,4}, 
            	// Right wall
            	{5,1,2, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Below front door
            	{3,1,1, 3,1,1},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,2,1, 0,2,1}, {0,2,3, 0,2,3}, {0,2,5, 0,2,5}, 
            	{0,3,0, 0,3,6}, 
            	{1,4,0, 1,5,6}, 
            	{2,6,0, 2,6,6}, 
            	{3,7,0, 3,7,6}, {3,6,0, 3,6,0}, 
            	{4,6,0, 4,6,6}, 
            	{5,4,0, 5,5,6}, 
            	{6,3,0, 6,3,6}, 
            	{6,2,1, 6,2,1}, {6,2,3, 6,2,3}, {6,2,5, 6,2,5}, 
            	// Floor
            	{2,1,2, 4,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,2,0}, {0,2,2}, {0,2,4}, {0,2,6}, 
            	{2,5,0}, {2,5,6}, 
            	{3,6,6}, 
            	{4,5,0}, {4,5,6}, 
            	{6,2,0}, {6,2,2}, {6,2,4}, {6,2,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,4,0}, {0,4,2}, {0,4,4}, {0,4,6}, 
            	{1,6,3}, 
            	{5,6,3}, 
            	{6,4,0}, {6,4,2}, {6,4,4}, {6,4,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Lantern post
            	{3,6,2, 3,6,2}, 
            	{3,6,4, 3,6,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,0}, 
            	{3,5,2}, 
            	{3,5,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, 
	            	{1,1,0, 0}, {1,1,6, 0}, 
	            	{2,1,6, 0}, 
	            	{3,1,6, 0}, 
	            	{4,1,6, 0}, 
	            	{5,1,0, 0}, {5,1,6, 0}, 
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, 
	            	// Roof
	            	{0,4,1, 0}, {0,4,3, 0}, {0,4,5, 0}, 
	            	{1,6,0, 0}, {1,6,1, 0}, {1,6,2, 0}, {1,6,5, 0}, {1,6,6, 0}, 
	            	{2,7,0, 0}, {2,7,1, 0}, {2,7,2, 0}, {2,7,3, 0}, {2,7,5, 0}, {2,7,6, 0}, 
	            	{3,8,0, 0}, {3,8,1, 0}, {3,8,2, 0}, {3,8,3, 0}, {3,8,4, 0}, {3,8,5, 0}, {3,8,6, 0}, 
	            	{4,7,0, 0}, {4,7,1, 0}, {4,7,2, 0}, {4,7,3, 0}, {4,7,4, 0}, {4,7,5, 0}, {4,7,6, 0}, 
	            	{5,6,0, 0}, {5,6,1, 0}, {5,6,2, 0}, {5,6,4, 0}, {5,6,5, 0}, {5,6,6, 0}, 
	            	{6,4,1, 0}, {6,4,3, 0}, {6,4,5, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 0}, {3,1,0, 3}, {4,1,0, 1}, 
        		// Interior
        		{4,2,2, 2}, {4,2,4, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,1,3, 2,1,3}, 
            	// Ceiling
            	{2,6,4, 2,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{2,2,4, 2}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Lower chimney
            	{2,3,4, 2,5,4}, 
            	// Upper chimney
            	{2,7,4, 2,8,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{1,4,3}, 
        		{3,4,5}, 
        		{5,4,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 0, 1}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 2;
            	int v = 2;
            	int w = 4;
            	
            	while (u==2 && w==4)
            	{
                	u = 2+random.nextInt(2);
                	w = 2+random.nextInt(3);
            	}
            	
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
    
    
    // --- Butcher House --- //
    
    public static class SnowyButchersShop1 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyButchersShop1() {}

        public SnowyButchersShop1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyButchersShop1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyButchersShop1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// For Stripped wood specifically
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = biomeLogVertBlock; int biomeStrippedWoodOrLogOrLogVerticMeta = biomeLogVertMeta;
        	
        	// Try to see if stripped wood exists
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 2,3,1}, {4,1,1, 5,3,1}, 
            	{2,4,1, 4,5,1}, 
            	{3,6,1, 3,6,1}, 
            	// Back wall
            	{1,1,5, 5,3,5}, 
            	{2,4,5, 4,5,5}, 
            	{3,6,5, 3,6,5}, 
            	// Left wall
            	{1,1,2, 1,3,4}, 
            	// Right wall
            	{5,1,2, 5,3,4}, 
            	// Back yard rim
            	{1,1,6, 1,1,8}, 
            	{2,1,8, 4,1,8}, 
            	{5,1,6, 5,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Below front door
            	{3,1,1, 3,1,1},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }

            
        	// Grass
        	for(int[] uvwuvw : new int[][]{
            	{2,1,6, 4,1,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,2,1, 0,2,1}, {0,2,3, 0,2,3}, {0,2,5, 0,2,5}, 
            	{0,3,0, 0,3,6}, 
            	{1,4,0, 1,5,6}, 
            	{2,6,0, 2,6,6}, 
            	{3,7,0, 3,7,6}, {3,6,0, 3,6,0}, 
            	{4,6,0, 4,6,6}, 
            	{5,4,0, 5,5,6}, 
            	{6,3,0, 6,3,6}, 
            	{6,2,1, 6,2,1}, {6,2,3, 6,2,3}, {6,2,5, 6,2,5}, 
            	// Floor
            	{2,1,2, 2,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,2,0}, {0,2,2}, {0,2,4}, {0,2,6}, 
            	{2,5,0}, {2,5,6}, 
            	{3,6,6}, 
            	{4,5,0}, {4,5,6}, 
            	{6,2,0}, {6,2,2}, {6,2,4}, {6,2,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,4,0}, {0,4,2}, {0,4,4}, {0,4,6}, 
            	{1,6,3}, 
            	{5,6,3}, 
            	{6,4,0}, {6,4,2}, {6,4,4}, {6,4,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Lantern post
            	{3,6,2, 3,6,2}, 
            	{3,6,4, 3,6,4}, 
            	{3,5,6, 3,5,7}, 
            	// Back yard fence
            	{1,2,6, 1,2,8}, 
            	{2,2,8, 4,2,8}, 
            	{5,2,6, 5,2,8}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,0}, 
            	{3,5,2}, 
            	{3,5,4}, 
            	{3,4,7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, {0,1,8, 0}, 
	            	{1,1,0, 0},  
	            	{5,1,0, 0},  
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, {6,1,7, 0}, {6,1,8, 0}, 
	            	// Roof
	            	{0,4,1, 0}, {0,4,3, 0}, {0,4,5, 0}, 
	            	{1,6,0, 0}, {1,6,1, 0}, {1,6,2, 0}, {1,6,5, 0}, {1,6,6, 0}, 
	            	{2,7,0, 0}, {2,7,1, 0}, {2,7,2, 0}, {2,7,3, 0}, {2,7,5, 0}, {2,7,6, 0}, 
	            	{3,8,0, 0}, {3,8,1, 0}, {3,8,2, 0}, {3,8,3, 0}, {3,8,4, 0}, {3,8,5, 0}, {3,8,6, 0}, 
	            	{4,7,0, 0}, {4,7,1, 0}, {4,7,2, 0}, {4,7,3, 0}, {4,7,4, 0}, {4,7,5, 0}, {4,7,6, 0}, 
	            	{5,6,0, 0}, {5,6,1, 0}, {5,6,2, 0}, {5,6,4, 0}, {5,6,5, 0}, {5,6,6, 0}, 
	            	{6,4,1, 0}, {6,4,3, 0}, {6,4,5, 0}, 
	            	// Backyard
	            	{2,2,6, 0}, 
	            	{4,2,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 0}, {3,1,0, 3}, {4,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,1,3, 2,1,3}, 
            	// Ceiling
            	{2,6,4, 2,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Smoker
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,4, 2}
            	})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Lower chimney
            	{2,3,4, 2,5,4}, 
            	// Upper chimney
            	{2,7,4, 2,8,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
        	// Smooth Stone Block
        	blockObject = ModObjects.chooseModSmoothStoneBlockObject(); Block smoothStoneBlock = (Block)blockObject[0]; int smoothStoneMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	{4,2,3, 4,2,3},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], smoothStoneBlock, smoothStoneMeta, smoothStoneBlock, smoothStoneMeta, false);
            }
            
            
            // Smooth Stone Slab (Upper)
            for(int[] uvwuvw : new int[][]{
            	// In front of counter
            	{3,1,2, 4,1,2}, 
            	{3,1,3, 3,1,3}, 
            	{3,1,4, 4,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.stone_slab, 8, Blocks.stone_slab, 8, false);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{1,4,3}, 
        		{5,4,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 1}, 
            	{3,2,5, 0, 1, 0}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{2, 2, 7},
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
            	int u = 2;
            	int v = 2;
            	int w = 4;
            	
            	while (
            			(u==2 && w==4)
            			|| (u==4 && w==3)
            			)
            	{
                	u = 2+random.nextInt(3);
                	w = 2+random.nextInt(3);
            	}
            	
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
    
    
    // --- Butcher Igloo --- //
    
    public static class SnowyButchersShop2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFF", // Added so that the yard fence can be pushed back to prevent animal escaping off the back of the smoker
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyButchersShop2() {}

        public SnowyButchersShop2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyButchersShop2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyButchersShop2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Interior table
            	{1,1,1, 1,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Interior post
            	{3,1,3, 3,1,3}, 
            	// Back yard fence
            	//{0,1,4, 0,1,8}, 
            	//{4,1,4, 4,1,8}, 
            	//{1,1,8, 3,1,8}, 
            	// Pushed back to prevent animals from escaping off the back of the smoker
            	{0,1,4, 0,1,9}, 
            	{4,1,4, 4,1,9}, 
            	{1,1,9, 3,1,9}, 
            	// Hanging yard post
            	{4,2,6, 4,3,6}, {3,4,6, 4,4,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }

        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,2,3, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,0, 3,3,0}, 
            	// Back wall
            	{1,1,4, 3,3,4}, 
            	// Left
            	{0,1,1, 0,2,3}, 
            	// Right
            	{4,1,1, 4,2,3}, 
            	// Roof
            	{1,3,1, 1,3,3}, 
            	{2,4,1, 2,4,3}, 
            	{3,3,1, 3,3,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Front
	            	{0,1,0, 0}, 
	            	{4,1,0, 0}, 
	            	// Interior
	            	{2,1,1, 0}, {2,1,2, 0}, {3,1,1, 0}, 
	            	// Yard
	            	{1,1,5, 0}, {1,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Interior chair
        		{1,1,3, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Smoker
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,7, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,1,0, 0, 1, 0}, 
            	{2,1,4, 2, 1, 1}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{2, 1, 5}, 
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
            	int u = 3;
            	int v = 1;
            	int w = 3;
            	
            	while ((u==3 && w==3))
            	{
                	u = 2+random.nextInt(2);
                	w = 1+random.nextInt(3);
            	}
            	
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
    
    public static class SnowyCartographerHouse1 extends StructureVillageVN.VNComponent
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
    	
        public SnowyCartographerHouse1() {}

        public SnowyCartographerHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyCartographerHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyCartographerHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical), part 1
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	// Center
            	{4,1,2, 4,4,2}, {5,5,2, 5,5,2}, {6,1,2, 6,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }

        	            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,3,1, 2}, 
            	{6,3,1, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Stripped Log (Vertical), part 2
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	// Left wing
            	{1,1,1, 1,5,1}, {2,1,1, 2,1,1}, {2,5,1, 2,6,1}, {3,1,1, 3,5,1}, 
            	// Center
            	{4,1,2, 4,4,2}, {5,5,2, 5,5,2}, {6,1,2, 6,4,2}, 
            	// Right wing
            	{7,1,1, 7,5,1}, {8,1,1, 8,1,1}, {8,5,1, 8,6,1}, {9,1,1, 9,5,1}, 
            	// Back wall
            	{1,1,5, 1,5,5}, {2,1,5, 2,1,5}, {2,5,5, 2,6,5}, {3,1,5, 3,5,5}, 
            	{4,1,5, 4,4,5}, {5,1,5, 5,1,5}, {5,5,5, 5,5,5}, {6,1,5, 6,4,5}, 
            	{7,1,5, 7,5,5}, {8,1,5, 8,1,5}, {8,5,5, 8,6,5}, {9,1,5, 9,5,5}, 
            	// Left wall
            	{1,2,2, 1,2,2}, 
            	{1,1,3, 1,1,3}, {1,3,3, 1,3,3}, 
            	{1,2,4, 1,2,4}, 
            	// Right wall
            	{9,2,2, 9,2,2}, 
            	{9,1,3, 9,1,3}, {9,3,3, 9,3,3}, 
            	{9,2,4, 9,2,4}, 
            	// Floor
            	{2,1,2, 2,1,3}, {5,1,2, 5,1,3}, {8,1,2, 8,1,3}, 
            	{2,1,4, 8,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front Windows
            	{2,2,1, 2,2,1}, {2,4,1, 2,4,1}, 
            	{8,2,1, 8,2,1}, {8,4,1, 8,4,1}, 
            	// Above the front door
            	{5,4,2, 5,4,2}, 
            	// Back Windows
            	{2,2,5, 2,2,5}, {2,4,5, 2,4,5}, 
            	{5,2,5, 5,2,5}, {5,4,5, 5,4,5}, 
            	{8,2,5, 8,2,5}, {8,4,5, 8,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,1,2, 1,1,2}, {1,3,2, 1,3,2}, 
            	{1,2,3, 1,2,3}, 
            	{1,1,4, 1,1,4}, {1,3,4, 1,3,4}, 
            	{1,4,2, 1,5,4}, 
            	// Right wall
            	{9,1,2, 9,1,2}, {9,3,2, 9,3,2}, 
            	{9,2,3, 9,2,3}, 
            	{9,1,4, 9,1,4}, {9,3,4, 9,3,4}, 
            	{9,4,2, 9,5,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }

        	            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,5,3, 1}, 
            	{5,4,4, 2}, 
            	{8,5,3, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,4,0, 0,5,6}, 
            	{1,6,0, 1,6,6}, 
            	{2,7,0, 2,7,6}, 
            	{3,6,0, 3,6,6}, 
            	{4,5,0, 4,5,6}, 
            	{5,6,0, 5,6,6}, 
            	{6,5,0, 6,5,6}, 
            	{7,6,0, 7,6,6}, 
            	{8,7,0, 8,7,6}, 
            	{9,6,0, 9,6,6}, 
            	{10,4,0, 10,5,6}, 
            	// Front porch
            	{4,1,1, 6,1,1}, 
            	// Floor
            	{3,1,2, 3,1,3}, {4,1,3, 4,1,3}, 
            	{7,1,2, 7,1,3}, {6,1,3, 6,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	// Front
            	{1,5,0}, {2,6,0}, {3,5,0}, {4,4,0}, {5,5,0}, {6,4,0}, {7,5,0}, {8,6,0}, {9,5,0}, 
            	// Back
            	{1,5,6}, {2,6,6}, {3,5,6}, {4,4,6}, {5,5,6}, {6,4,6}, {7,5,6}, {8,6,6}, {9,5,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	// Front
            	{4,6,0}, {6,6,0}, 
            	// Back
            	{4,6,6}, {6,6,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{0,1,0, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	// Front Windows
            	{2,3,1}, 
            	{8,3,1}, 
            	// Back Windows
            	{2,3,5}, 
            	{5,3,5}, 
            	{8,3,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{3,1,0, 0}, {4,1,0, 3}, {5,1,0, 3}, {6,1,0, 3}, {7,1,0, 1}, 
        		// Bench
        		{7,2,2, 2}, {8,2,2, 2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
        	// Cartography Table
        	blockObject = ModObjects.chooseModCartographyTable(this.materialType.woodMeta); Block cartographyTableBlock = (Block) blockObject[0]; int cartographyTableMeta = (Integer) blockObject[1];
            for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{2,2,2}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, cartographyTableBlock, cartographyTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 3;
        	int chestV = 2;
        	int chestW = 2;
        	int chestO = 0; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,2,2, 2, 1, 0}, 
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
        		{2, GROUND_LEVEL, -1}, 
        		{3, GROUND_LEVEL, -1}, 
        		{4, GROUND_LEVEL, -1}, 
        		{5, GROUND_LEVEL, -1}, 
        		{6, GROUND_LEVEL, -1}, 
        		{7, GROUND_LEVEL, -1}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Villager
            	int u = 2+random.nextInt(7);
            	int v = 2;
            	int w = 3+random.nextInt(2);
            	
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
    
    
    // --- Square Farm --- //
    
    public static class SnowyFarm1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyFarm1() {}

        public SnowyFarm1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyFarm1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyFarm1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical), part 1
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Corners
            	{0,0,0, 0,0,0}, {6,0,0, 6,0,0}, 
            	{0,0,5, 0,0,5}, {6,0,5, 6,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }            
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{0,0,1, 0,0,4}, 
            	{6,0,1, 6,0,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{1,0,0, 1,0,0}, {5,0,0, 5,0,0}, 
            	{1,0,5, 5,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Fence post
            	{3,1,5, 3,4,5}, {3,4,3, 3,4,4}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,0,0, 3}, {3,0,0, 3}, {4,0,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, add nothing
            Block compostBin = ModObjects.chooseModComposterBlock();
            for(int[] uvw : new int[][]{
            	{5,1,5}, 
            	})
            {
            	if (compostBin != null) {this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);}
            }
            
            
            // Moist Farmland with crop above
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
            	{1,0,4, 1}, {2,0,4, 1}, {3,0,4, 0}, {4,0,4, 0}, {5,0,4, 0}, 
            	{1,0,3, 0}, {2,0,3, 0}, {4,0,3, 0}, {5,0,3, 1}, 
            	{1,0,2, 0}, {2,0,2, 0}, {4,0,2, 0}, {5,0,2, 0}, 
            	{1,0,1, 0}, {2,0,1, 1}, {3,0,1, 0}, {4,0,1, 0}, {5,0,1, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, uvwm[0], uvwm[1], uvwm[2], structureBB); 
            	CropAndSoilBlockstates cropstate = StructureVillageVN.chooseRandomCrop(this.villageType, uvwm[3], cropRandomFromXYZ);
                // If this crop must be planted on something other than farmland, place it now
                if (cropstate.getSoilBlock() != null) {this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), 0, uvwm[0], uvwm[1], uvwm[2], structureBB);}
                // Place the crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvwm[0], uvwm[1]+1, uvwm[2], structureBB);
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{3,0,2}, {3,0,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            }
    		
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{2, GROUND_LEVEL, -1}, 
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
            	
            	
            	// Villager
            	int u = 3;
            	int v = 1;
            	int w = 3;
            	
            	while (
            			(u==3 && w==3)
            			|| (u==3 && w==2)
            			)
            	{
                	u = 1+random.nextInt(5);
                	w = 1+random.nextInt(4);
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
    
    
    // --- Patch Farm --- //
    
    public static class SnowyFarm2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyFarm2() {}

        public SnowyFarm2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyFarm2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyFarm2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,3, 0,1,3}, 
            	{1,1,2, 1,1,5}, {1,2,3, 1,2,3}, 
            	{2,1,5, 2,1,6}, 
            	{3,1,0, 3,1,0}, 
            	{3,1,6, 5,1,6}, 
            	{4,1,0, 4,1,0}, {4,1,3, 4,1,3}, 
            	{5,1,1, 5,1,1}, 
            	{6,1,0, 6,1,0}, {6,1,1, 6,2,1}, {6,1,5, 6,2,5}, 
            	{7,1,3, 7,1,5}, {7,2,4, 7,2,4}, 
            	{8,1,1, 8,1,3}, {8,2,3, 8,2,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, 
	            	{1,1,0, 0}, {1,1,1, 4}, {1,2,2, 2}, {1,1,6, 0}, 
	            	{2,1,6, 2}, 
	            	{5,1,0, 3}, 
	            	{6,2,0, 0}, {6,1,6, 3}, 
	            	{7,1,0, 0}, {7,1,1, 3}, {7,1,6, 0}, 
	            	{8,1,0, 0}, {8,1,4, 4}, {8,1,5, 0}, {8,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Farmland with crop above
            Random cropRandomFromXYZ = new Random();
        	cropRandomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(
							this.getBoundingBox().minX,
							this.getBoundingBox().minY,
							this.getBoundingBox().minZ
							)
        			);
            for (int[] uvwmm : new int[][]{
            	// u, v, w, crop meta, farmland meta
            	{2,1,1, 0, 7}, {2,1,2, 0, 7}, {2,1,3, 0, 7}, {2,1,4, 0, 0}, 
            	{3,1,1, 0, 7}, {3,1,2, 0, 0}, {3,1,4, 0, 7}, {3,1,5, 0, 0}, 
            	{4,1,1, 0, 0}, {4,1,2, 0, 7}, {4,1,4, 0, 7}, {4,1,5, 0, 7}, 
            	{5,1,2, 0, 7}, {5,1,4, 0, 7}, {5,1,5, 0, 0}, 
            	{6,1,2, 0, 7}, {6,1,3, 0, 7}, {6,1,4, 0, 7}, 
            	{7,1,2, 0, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, uvwmm[4], uvwmm[0], uvwmm[1], uvwmm[2], structureBB); 
            	CropAndSoilBlockstates cropstate = StructureVillageVN.chooseRandomCrop(this.villageType, uvwmm[3], cropRandomFromXYZ);
                // If this crop must be planted on something other than farmland, place it now
                if (cropstate.getSoilBlock() != null) {this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), 0, uvwmm[0], uvwmm[1], uvwmm[2], structureBB);}
                // Place the crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvwmm[0], uvwmm[1]+1, uvwmm[2], structureBB);
            }
            
            
            // Water with grass underneath
            for(int[] uvw : new int[][]{
            	{3,1,3}, {5,1,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uvw[0], uvw[1]-1, uvw[2], structureBB); 
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,2,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, add nothing
            Block compostBin = ModObjects.chooseModComposterBlock();
            for(int[] uvw : new int[][]{
            	{7,2,3}, 
            	})
            {
            	if (compostBin != null) {this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);}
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Villager
            	int u = 3;
            	int v = 2;
            	int w = 2;
            	
            	int s = random.nextInt(4+4+4+3+3+1);
            	
            	if (s<=3) {u=2; w=s+1;}
            	else if (s<=5) {u=3; w=s-3;}
            	else if (s<=7) {u=3; w=s-2;}
            	else if (s<=9) {u=4; w=s-7;}
            	else if (s<=11) {u=4; w=s-6;}
            	else if (s==12) {u=5; w=2;}
            	else if (s<=14) {u=5; w=s-9;}
            	else if (s<=17) {u=6; w=s-13;}
            	else if (s==18) {u=7; w=2;}
            	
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
    
    
    // --- Fisher Cottage --- //
    
    public static class SnowyFisherCottage extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 4;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyFisherCottage() {}

        public SnowyFisherCottage(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyFisherCottage buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyFisherCottage(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical), part 1
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{4,1,1, 4,3,5}, {4,4,2, 4,4,4}, {4,5,3, 4,5,3}, 
            	// Back wall
            	{7,1,1, 7,3,1}, 
            	{7,1,2, 7,2,2}, {7,4,2, 7,4,2}, 
            	{7,1,3, 7,1,3}, {7,5,3, 7,5,3}, 
            	{7,1,4, 7,2,4}, {7,4,4, 7,4,4}, 
            	{7,1,5, 7,3,5}, 
            	// Right wall
            	{5,1,1, 6,3,1}, 
            	// Left wall
            	{5,1,5, 6,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{4,4,3, 4,4,3}, 
            	// Back wall
            	{7,4,3, 7,4,3}, {7,2,3, 7,2,3}, 
            	{7,3,2, 7,3,2}, {7,3,4, 7,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,3,0, 8,3,0}, 
            	{3,4,1, 8,4,1}, 
            	{3,5,2, 8,5,2}, 
            	{3,6,3, 8,6,3}, 
            	{3,5,4, 8,5,4}, 
            	{3,4,5, 8,4,5}, 
            	{3,3,6, 8,3,6}, 
            	// Floor
            	{5,1,2, 6,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{3,2,0}, {5,2,0}, {6,2,0}, {8,2,0}, 
            	{3,2,6}, {5,2,6}, {6,2,6}, {8,2,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{3,4,0}, {5,4,0}, {6,4,0}, {8,4,0}, 
            	{3,5,1}, {5,5,1}, {6,5,1}, {8,5,1}, 
            	{3,6,2}, {5,6,2}, {6,6,2}, {8,6,2}, 
            	{3,7,3}, {5,7,3}, {6,7,3}, {8,7,3}, 
            	{3,6,4}, {5,6,4}, {6,6,4}, {8,6,4}, 
            	{3,5,5}, {5,5,5}, {6,5,5}, {8,5,5}, 
            	{3,4,6}, {5,4,6}, {6,4,6}, {8,4,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Fence post
            	{0,2,2, 0,3,2}, {0,2,5, 0,3,5}, 
            	{0,4,2, 0,4,5}, {1,4,5, 2,4,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,3,4}, {1,3,5}, 
            	{6,5,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{7,3,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{1,1,1, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
        	// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoo : new int[][]{
    			// u, v, w, orientationIfChest, orientationIfUTDBarrel
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfUTDBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
            	
    			// Exterior
    			{5,2,4, 2,-1}, 
    			{6,2,4, 2,-1}, 
    			{6,3,4, 2,2}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType) {barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];}
    			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoo[0], uvwoo[2]), this.getYWithOffset(uvwoo[1]), this.getZWithOffset(uvwoo[0], uvwoo[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoo[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoo[4], this.coordBaseMode), 2);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,3, 3, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
        	// Grass
            for(int[] uvwuvw : new int[][]{
            	{0,1,2, 0,1,5}, {1,1,5, 3,1,5}, {3,1,4, 3,1,4}, 
            	// To be converted to path
            	{3,1,3, 3,1,3}, 
            	{1,1,2, 3,1,2}, 
            	{1,0,0, 1,0,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
            
            
        	// Set path-specific block
            for(int[] uvw : new int[][]{
            	{3,1,3}, 
            	{1,1,2}, {2,1,2}, {3,1,2}, 
            	{1,0,0}, 
            	})
            {
            	int posX = this.getXWithOffset(uvw[0], uvw[2]);
                int posY = this.getYWithOffset(uvw[1]);
                int posZ = this.getZWithOffset(uvw[0], uvw[2]);
        		
            	StructureVillageVN.setPathSpecificBlock(world, materialType, biome, disallowModSubs, posX, posY, posZ, false);
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	{1,1,3, 2,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{0,1,0, 0}, {2,1,0, 0}, {3,1,0, 0}, {4,1,0, 0}, {5,1,0, 0}, {6,1,0, 0}, {7,1,0, 0}, {8,1,0, 0}, 
	            	{0,1,1, 0}, {2,1,1, 0}, {3,1,1, 0}, {8,1,1, 0}, 
	            	{8,1,2, 0}, 
	            	{8,1,3, 0}, 
	            	{8,1,4, 0}, 
	            	{8,1,5, 0}, 
	            	{0,1,6, 0}, {2,1,6, 0}, {3,1,6, 0}, {4,1,6, 0}, {5,1,6, 0}, {6,1,6, 0}, {6,1,6, 0}, {8,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
    		
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{1, GROUND_LEVEL, -1}, 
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
            	int u = 5+random.nextInt(2);
            	int v = 2;
            	int w = 2+random.nextInt(2);
            	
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
    
    
    // --- Fletcher House --- //
    
    public static class SnowyFletcherHouse1 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyFletcherHouse1() {}

        public SnowyFletcherHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyFletcherHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyFletcherHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical), part 1
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 1,3,1}, {2,5,1, 2,5,1}, 
            	{5,1,1, 5,3,1}, {4,5,1, 4,5,1}, 
            	// Back wall
            	{1,1,7, 1,3,7}, {2,1,7, 2,2,7}, {2,5,7, 2,5,7}, 
            	{3,1,7, 3,1,7}, {3,6,7, 3,6,7}, 
            	{5,1,7, 5,3,7}, {4,1,7, 4,2,7}, {4,5,7, 4,5,7}, 
            	// Left wall
            	{1,1,2, 1,1,6}, 
            	{1,2,3, 1,2,3}, {1,2,5, 1,2,5}, 
            	{1,3,2, 1,3,2}, {1,3,4, 1,3,4}, {1,3,6, 1,3,6}, 
            	// Right wall
            	{5,1,2, 5,1,6}, 
            	{5,2,3, 5,2,3}, {5,2,5, 5,2,5}, 
            	{5,3,2, 5,3,2}, {5,3,4, 5,3,4}, {5,3,6, 5,3,6}, 
            	// Floor
            	{3,1,2, 3,1,2}, 
            	{2,1,3, 2,1,3}, {4,1,3, 4,1,3}, 
            	{3,1,4, 3,1,4}, 
            	{2,1,5, 2,1,5}, {4,1,5, 4,1,5}, 
            	{3,1,6, 3,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Below front door
            	{3,1,1, 3,1,1}, 
            	// Left wall
            	{1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,2,6, 1,2,6}, 
            	{1,3,3, 1,3,3}, {1,3,5, 1,3,5}, 
            	// Right wall
            	{5,2,2, 5,2,2}, {5,2,4, 5,2,4}, {5,2,6, 5,2,6}, 
            	{5,3,3, 5,3,3}, {5,3,5, 5,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }        
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{2,1,1, 2,4,1}, 
            	{3,4,1, 3,6,1}, 
            	{4,1,1, 4,4,1}, 
            	// Back
            	{3,2,7, 3,2,7}, 
            	{2,3,7, 2,4,7}, {4,3,7, 4,4,7}, 
            	{3,5,7, 3,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,0, 0,3,8}, 
            	{1,4,0, 1,5,8}, 
            	{2,6,0, 2,6,8}, 
            	{3,7,0, 3,7,8}, 
            	{4,6,0, 4,6,8}, 
            	{5,4,0, 5,5,8}, 
            	{6,3,0, 6,3,8}, 
            	// Floor
            	{2,1,2, 2,1,2}, {4,1,2, 4,1,2}, 
            	{3,1,3, 3,1,3}, 
            	{2,1,4, 2,1,4}, {4,1,4, 4,1,4}, 
            	{3,1,5, 3,1,5}, 
            	{2,1,6, 2,1,6}, {4,1,6, 4,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Table
            	{2,2,3, 2,2,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Carpet
        	for(int[] uvwm : new int[][]{
        		// Table top
        		{2,3,3, (GeneralConfig.useVillageColors ? this.townColor  : 11)}, // 11 is Blue
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.carpet, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }

        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,2, 0}, 
            	{3,5,6, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{3,4,7}, {3,3,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 0}, {3,1,0, 3}, {4,1,0, 1}, 
        		// Chairs
        		{2,2,2, 2}, {2,2,4, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Fletching Table
        	blockObject = ModObjects.chooseModFletchingTable(this.materialType.woodMeta); Block fletchingTableBlock = (Block) blockObject[0]; int fletchingTableMeta = (Integer) blockObject[1];
        	this.placeBlockAtCurrentPosition(world, fletchingTableBlock, fletchingTableMeta, 3, 2, 6, structureBB);
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 1}, 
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
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, {0,1,8, 0}, 
	            	{1,1,0, 0}, {1,1,8, 0}, 
	            	{2,1,8, 0}, 
	            	{3,1,8, 0}, 
	            	{4,1,8, 0}, 
	            	{5,1,0, 0}, {5,1,8, 0}, 
	            	{6,1,0, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,5, 0}, {6,1,6, 0}, {6,1,7, 0}, {6,1,8, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
    		
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{1, GROUND_LEVEL, -1}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Villager
            	int u = 3+random.nextInt(2);
            	int v = 2;
            	int w = 2+random.nextInt(4);
            	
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
    
    
    // --- Library --- //
    
    public static class SnowyLibrary1 extends StructureVillageVN.VNComponent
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
    	
        public SnowyLibrary1() {}

        public SnowyLibrary1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyLibrary1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyLibrary1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Roof
            	{0,4,1, 0,5,11}, 
            	{1,6,1, 1,7,11}, 
            	{2,8,1, 2,8,11}, 
            	{3,9,1, 3,9,11}, 
            	{4,8,1, 4,8,11}, 
            	{5,6,1, 5,7,11}, 
            	{6,4,1, 6,5,11}, 
            	// Floor
            	{2,1,3, 4,1,9}, 
            	// Ceiling
            	{2,7,6, 2,7,6}, 
            	// Desks
            	{2,2,9, 2,2,9}, {4,2,9, 4,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,3,9}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Entry posts
            	{2,2,3, 2,2,3}, {4,2,3, 4,2,3}, 
            	// Ceiling rafters
            	{2,6,3, 2,6,4}, {2,6,6, 2,6,9}, 
            	// Ceiling lantern support
            	{3,7,6, 3,8,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }

        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,3,3, -1}, 
            	{4,3,3, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,2, 5,5,2}, {2,6,2, 4,7,2}, {3,8,2, 3,8,2}, 
            	// Back wall
            	{1,1,10, 5,5,10}, {2,6,10, 4,7,10}, {3,8,10, 3,8,10}, 
            	// Left wall
            	{1,1,3, 1,5,9}, 
            	// Right wall
            	{5,1,3, 5,5,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Below front door
            	{3,1,2, 3,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{1,2,4}, {1,3,4}, 
            	{1,2,6}, {1,3,6}, 
            	{1,2,8}, {1,3,8}, 
            	{3,2,10}, {3,3,10}, 
            	{3,5,10}, {3,6,10}, 
            	{5,2,4}, {5,3,4}, 
            	{5,2,6}, {5,3,6}, 
            	{5,2,8}, {5,3,8}, 
            	{3,5,2}, {3,6,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{3,1,1, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Lecterns
        	/*
        	blockObject = ModObjects.chooseModLectern(); Block lecternBlock = (Block) blockObject[0]; int lecternMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, lecternBlock, lecternMeta, 2, 3, 5, structureBB);
            */
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,2,7, 2},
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
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{2,2,5, 2,6,5}, 
        		{2,7,3, 2,7,5}, {2,7,7, 2,7,9}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,6,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,2, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{1,1,1, 2,1,1}, {2,2,1, 2,2,1}, {4,1,1, 5,1,1}, 
            	// Back side
            	{1,1,11, 3,1,11}, {2,2,11, 2,2,11}, 
            	// Left side
            	{0,1,6, 0,1,6}, 
            	// Right side
            	{6,1,4, 6,2,4}, {6,1,5, 6,1,5}, {6,1,10, 6,1,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	// Left
	            	{0,1,0, 0}, {0,1,1, 3}, {0,1,2, 3}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 3}, {0,2,6, 2}, {0,1,7, 4}, {0,1,8, 3}, {0,1,9, 0}, {0,1,10, 0}, {0,1,11, 1}, {0,1,12, 0}, 
	            	// Right
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 4}, {6,1,6, 2}, {6,1,7, 0}, {6,1,8, 0}, {6,1,9, 3}, {6,2,10, 1}, {6,1,12, 0}, 
	            	// Front
	            	{1,1,0, 3}, {2,1,0, 5}, {4,1,0, 2}, {5,1,0, 0}, 
	            	{4,2,1, 2}, 
	            	// Back
	            	{1,2,11, 3}, {2,3,11, 0}, {3,2,11, 2}, {4,1,11, 0}, {5,1,11, 4}, 
	            	{1,1,12, 4}, {2,1,12, 0}, {3,1,12, 4}, {4,1,12, 0}, {5,1,12, 0}, 
	            	// Roof
	            	{0,6,1, 3}, {0,6,2, 7}, {0,6,3, 3}, {0,6,4, 0}, {0,6,5, 0}, {0,6,6, 0}, {0,6,7, 0}, {0,6,8, 0}, {0,6,9, 0}, {0,6,10, 0}, {0,6,11, 0}, 
	            	{1,8,1, 0}, {1,8,2, 0}, {1,8,3, 0}, {1,8,4, 0}, {1,8,5, 0}, {1,8,6, 0}, {1,8,7, 0}, {1,8,8, 0}, {1,8,9, 0}, {1,8,10, 0}, {1,8,11, 0}, 
	            	{2,9,1, 0}, {2,9,2, 0}, {2,9,3, 1}, {2,9,4, 0}, {2,9,5, 0}, {2,9,6, 2}, {2,9,7, 1}, {2,9,8, 0}, {2,9,9, 2}, {2,9,10, 0}, {2,9,11, 0}, 
	            	{3,10,1, 0}, {3,10,2, 0}, {3,10,3, 1}, {3,10,4, 2}, {3,10,5, 3}, {3,10,6, 0}, {3,10,7, 0}, {3,10,8, 2}, {3,10,9, 0}, {3,10,10, 0}, {3,10,11, 0}, 
	            	{4,9,1, 0}, {4,9,2, 0}, {4,9,3, 0}, {4,9,4, 0}, {4,9,5, 0}, {4,9,6, 0}, {4,9,7, 0}, {4,9,8, 0}, {4,9,9, 0}, {4,9,10, 0}, {4,9,11, 0}, 
	            	{5,8,1, 1}, {5,8,2, 4}, {5,8,3, 2}, {5,8,4, 1}, {5,8,5, 0}, {5,8,6, 0}, {5,8,7, 0}, {5,8,8, 0}, {5,8,9, 0}, {5,8,10, 0}, {5,8,11, 0}, 
	            	{6,6,2, 0}, {6,6,3, 1}, {6,6,4, 2}, {6,6,5, 0}, {6,6,6, 0}, {6,6,7, 0}, {6,6,8, 0}, {6,6,9, 0}, {6,6,10, 0}, {6,6,11, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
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

            	
            	// Villager
            	int u = 3;
            	int v = 2;
            	int w = 7;
            	
            	while (
            			(u==2 && w==5)
            			|| (u==3 && w==7)
            			|| (u==2 && w==9)
            			|| (u==4 && w==9)
            			)
            	{
                	u = 2+random.nextInt(3);
                	w = 4+random.nextInt(6);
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
    
	
	
	// --- Snowy Mansion --- //
	// designed by THASSELHOFF and AstroTibs

	public static class SnowyMansion extends StructureVillageVN.VNComponent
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
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFFFFFFFFF",
    			"FFFFFPPPFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 13;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1+4; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 5;
    	
		public SnowyMansion() {}

		public SnowyMansion(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static SnowyMansion buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new SnowyMansion(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject();
        	if (dioriteBlockObject==null) {dioriteBlockObject = new Object[]{Blocks.cobblestone, 0};}
        	Block dioriteBlock=(Block)dioriteBlockObject[0]; int dioriteMeta=(Integer)dioriteBlockObject[1];
        	for(int[] uvwuvw : new int[][]{
            	{3,1,16, 9,1,16}, 
            	{2,1,13, 7,1,15}, {10,1,12, 10,1,15}, 
            	{2,1,12, 8,1,12}, 
            	{2,1,11, 10,1,11}, 
            	{2,1,8, 4,1,10}, {8,1,8, 10,1,10}, 
            	{2,1,7, 10,1,7}, 
            	{2,1,6, 8,1,6}, 
            	{2,1,3, 7,1,5}, 
            	{3,1,2, 9,1,2}, {10,1,3, 10,1,6}, 
            	{5,0,8, 7,0,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Diorite slabs lower
        	blockObject = ModObjects.chooseModDioriteSlabBlock(false);
        	if (ModObjects.chooseModDioriteSlabBlock(false)==null) {blockObject = new Object[]{Blocks.stone_slab, 4};} // Set to cobblestone slab
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blockObject[0], (Integer)blockObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeDioriteSlabLowerBlock = (Block)blockObject[0]; int biomeDioriteSlabLowerMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		{5,1,17, 7,1,17}, 
        		{5,1,1, 7,1,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeDioriteSlabLowerBlock, biomeDioriteSlabLowerMeta, biomeDioriteSlabLowerBlock, biomeDioriteSlabLowerMeta, false);	
        		this.coordsCobblestoneSlabBottom = FunctionsVN.addRangeOfCoordinates(biomeDioriteSlabLowerBlock, Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, uvwuvw);
            }
        	
        	
        	// Diorite stairs
        	Block dioriteStairsBlock = ModObjects.chooseModDioriteStairsBlock();
        	if (dioriteStairsBlock==null) {dioriteStairsBlock = Blocks.stone_stairs;}
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{5,1,10, 3}, {6,1,10, 3}, {7,1,10, 3}, 
        		{5,1,9, 1},             {7,1,9, 0}, 
        		{5,1,8, 2}, {6,1,8, 2}, {7,1,8, 2}, 
        		})
            {
                this.placeBlockAtCurrentPosition(world, dioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(dioriteStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
            
            
            // Wool
            Block woolBlock = Blocks.wool; int woolMeta = GeneralConfig.useVillageColors ? this.townColor4 : 8; // Light gray
            for (int[] uvwuvw : new int[][]{
            	{8,1,13, 9,1,15}, 
            	{9,1,12, 9,1,12}, 
            	{9,1,6, 9,1,6}, 
            	{8,1,3, 9,1,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], woolBlock, woolMeta, woolBlock, woolMeta, false);
            }
    		
    		
    		// Stripped logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
    		for (int[] uvwuvw : new int[][]{
    			// Supports
    			{2,1,16, 2,5,16}, {4,2,16, 4,7,16}, {8,2,16, 8,7,16}, {10,1,16, 10,5,16}, 
    			{4,8,12, 4,9,12}, {8,8,12, 8,9,12}, 
    			{4,2,12, 4,6,12}, {8,2,12, 8,6,12}, 
    			{4,8,6, 4,9,6}, {8,8,6, 8,9,6}, 
    			{4,2,6, 4,6,6}, {8,2,6, 8,6,6}, 
    			{2,1,2, 2,5,2}, {4,2,2, 4,7,2}, {8,2,2, 8,7,2}, {10,1,2, 10,5,2}, 
    			// Windows
    			{2,2,11, 2,3,11}, 
    			{2,2,7, 2,3,7}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);
    		}
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{10,5,3, 10,5,15}, 
            	{8,7,3, 8,7,5}, {8,7,7, 8,7,11}, {8,7,13, 8,7,15}, 
            	{6,9,0, 6,9,18}, 
            	{4,7,3, 4,7,5}, {4,7,7, 4,7,11}, {4,7,13, 4,7,15}, 
            	{2,5,3, 2,5,15}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{5,5,16, 7,5,16}, 
            	{5,8,16, 7,8,16}, 
            	{4,7,12, 8,7,12}, 
            	{4,7,6, 8,7,6}, 
            	{5,8,2, 7,8,2}, 
            	{5,5,2, 7,5,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front face
            	{5,7,2, 7,7,2}, 
            	{3,4,2, 3,6,2}, {9,4,2, 9,6,2}, 
            	{3,2,2, 3,2,2}, {9,2,2, 9,2,2}, 
            	// Left wall
            	{2,2,12, 2,4,15}, 
            	{2,2,8, 2,2,10}, {2,4,7, 2,4,11}, 
            	{2,2,3, 2,4,6}, 
            	// Right wall
            	{10,2,3, 10,4,15}, 
            	// Back face
            	{5,7,16, 7,7,16}, 
            	{3,4,16, 3,6,16}, {9,4,16, 9,6,16}, 
            	{3,2,16, 3,2,16}, {9,2,16, 9,2,16}, 
            	// Roof
            	{6,10,15, 6,10,15}, 
            	{6,12,13, 6,12,13}, 
            	{6,12,11, 6,12,11}, 
            	{6,12,9, 6,12,9}, 
            	{6,12,7, 6,12,7}, 
            	{6,12,5, 6,12,5}, 
            	{6,10,3, 6,10,3}, 
            	{5,9,12, 5,10,12}, {6,10,12, 6,11,12}, {7,9,12, 7,10,12}, 
            	{4,9,7, 4,9,11}, {8,9,7, 8,9,11}, 
            	{5,9,6, 5,10,6}, {6,10,6, 6,11,6}, {7,9,6, 7,10,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		// Left side
            	{9,2,11, 9,4,11}, 
            	{9,2,10, 9,2,10}, 
            	{9,4,8, 9,4,10}, 
            	{9,2,8, 9,2,8}, 
            	{9,2,7, 9,4,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
        	
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,4,17}, 
            	{6,4,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,10,17}, 
            	{6,10,16}, 
            	{6,10,14}, 
            	{6,10,13}, 
            	{6,12,12}, 
            	{6,12,10}, 
            	{6,12,8}, 
            	{6,12,6}, 
            	{6,10,5}, 
            	{6,10,4}, 
            	{6,10,2}, 
            	{6,10,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Outside supports
            	{0,1,18, 0,2,18}, {2,1,18, 2,2,18}, {4,1,18, 4,2,18}, {8,1,18, 8,2,18}, {10,1,18, 10,2,18}, {12,1,18, 12,2,18}, 
            	{0,1,16, 0,2,16},                                                                   {12,1,16, 12,2,16}, 
            	{0,1,14, 0,2,14},                                                                   {12,1,14, 12,2,14}, 
            	{0,1,12, 0,2,12},                                                                   {12,1,12, 12,2,12}, 
            	{0,1,10, 0,2,10},                                                                   {12,1,10, 12,2,10}, 
            	{0,1,8, 0,2,8},                                                                   {12,1,8, 12,2,8}, 
            	{0,1,6, 0,2,6},                                                                   {12,1,6, 12,2,6}, 
            	{0,1,4, 0,2,4},                                                                   {12,1,4, 12,2,4}, 
            	{0,1,2, 0,2,2},                                                                   {12,1,2, 12,2,2}, 
            	{0,1,0, 0,2,0}, {2,1,0, 2,2,0}, {4,1,0, 4,2,0}, {8,1,0, 8,2,0}, {10,1,0, 10,2,0}, {12,1,0, 12,2,0}, 
            	// Cauldron posts
            	{5,2,10, 5,2,10}, {7,2,10, 7,2,10}, 
            	{5,2,8, 5,2,8}, {7,2,8, 7,2,8}, 
            	// Lantern posts
            	{4,5,15, 4,5,15}, {8,5,15, 8,5,15}, 
            	{4,5,3, 4,5,3}, {8,5,3, 8,5,3}, 
            	// Windows
            	{3,3,16, 3,3,16}, {9,3,16, 9,3,16}, 
            	{5,6,16, 7,6,16}, 
            	{4,8,7, 4,8,11}, {8,8,7, 8,8,11}, 
            	{2,3,8, 2,3,10}, 
            	{5,6,2, 7,6,2}, 
            	{3,3,2, 3,3,2}, {9,3,2, 9,3,2}, 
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
        		
        		// Cauldron
        		{6,2,10, 2, 1}, 
        		{6,2,8, 0, 1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getFenceGateOrientationMeta(uvwoo[3], this.coordBaseMode, uvwoo[4]==1), uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, 
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// isUpper
            	// isVertical
            	
            	// Back planters
            	{2,1,17, 3, 0, 1}, {3,1,18, 0, 0, 1}, {4,1,17, 1, 0, 1}, {8,1,17, 3, 0, 1}, {9,1,18, 0, 0, 1}, {10,1,17, 1, 0, 1}, 
            	// Back door
            	{5,4,16, 0, 0, 1}, {6,4,16, 0, 0, 1}, {7,4,16, 0, 0, 1}, 
            	{5,3,16, 0, 0, 1},                    {7,3,16, 0, 0, 1}, 
            	{5,2,16, 0, 0, 1},                    {7,2,16, 0, 0, 1}, 
            	// Front door
            	{5,4,2, 2, 0, 1}, {6,4,2, 2, 0, 1}, {7,4,2, 2, 0, 1}, 
            	{5,3,2, 2, 0, 1},                   {7,3,2, 2, 0, 1}, 
            	{5,2,2, 2, 0, 1},                   {7,2,2, 2, 0, 1}, 
            	// Front planters
            	{2,1,1, 3, 0, 1}, {3,1,0, 2, 0, 1}, {4,1,1, 1, 0, 1}, {8,1,1, 3, 0, 1}, {9,1,0, 2, 0, 1}, {10,1,1, 1, 0, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwomv[3], this.coordBaseMode, uvwomv[4]==1, uvwomv[5]==1), uvwomv[0], uvwomv[1], uvwomv[2], structureBB);
            }
            
            
            // Podzol
            for(int[] uvw : new int[][]{
            	{3,1,17}, {9,1,17}, 
            	{3,1,1}, {9,1,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.dirt, 2, uvw[0], uvw[1], uvw[2], structureBB);
            }
    		
            
            // Leaves
        	for (int[] uvwm : new int[][]{
        		// Spruce
        		{3,2,17, 1}, {9,2,17, 1}, 
            	{3,2,1, 1}, {9,2,1, 1}, 
        		})
            {
        		Block leafBlock = uvwm[3] <= 3 ? Blocks.leaves : Blocks.leaves2;
        		int leafMeta = uvwm[3]%4 + 4; // +4 for sheared
        		this.placeBlockAtCurrentPosition(world, leafBlock, leafMeta, uvwm[0], uvwm[1], uvwm[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Upper roof
        		{6,11,13, 6,11,13, 2+4}, 
        		{6,11,5, 6,11,5, 3+4}, 
        		
        		{5,11,5, 5,11,13, 0}, {7,11,5, 7,11,13, 1}, 
        		
        		{4,10,5, 4,10,13, 0}, {8,10,5, 8,10,13, 1}, 
        		{5,10,13, 5,10,13, 1+4}, {7,10,13, 7,10,13, 0+4}, 
        		{5,10,5, 5,10,5, 1+4}, {7,10,5, 7,10,5, 0+4}, 
        		
        		{3,9,5, 3,9,13, 0}, {9,9,5, 9,9,13, 1}, 
        		{4,9,13, 4,9,13, 1+4}, {8,9,13, 8,9,13, 0+4}, 
        		{4,9,5, 4,9,5, 1+4}, {8,9,5, 8,9,5, 0+4}, 
        		
        		
        		// Lower roof
        		{5,10,17, 5,10,17, 0+4}, {7,10,17, 7,10,17, 1+4}, 
        		{5,10,1, 5,10,1, 0+4}, {7,10,1, 7,10,1, 1+4}, 
        		
        		{5,9,13, 5,9,17, 0}, {7,9,13, 7,9,17, 1}, 
        		{5,9,1, 5,9,5, 0}, {7,9,1, 7,9,5, 1}, 
        		{6,9,17, 6,9,17, 1+4}, {6,9,17, 6,9,17, 0+4}, 
        		{6,9,1, 6,9,1, 1+4}, {6,9,1, 6,9,1, 0+4}, 
        		
        		{4,8,13, 4,8,17, 0}, {8,8,13, 8,8,17, 1}, 
        		{4,8,1, 4,8,5, 0}, {8,8,1, 8,8,5, 1}, 
        		{5,8,17, 5,8,17, 1+4}, {7,8,17, 7,8,17, 0+4}, 
        		{5,8,1, 5,8,1, 1+4}, {7,8,1, 7,8,1, 0+4}, 
        		
        		{3,7,1, 3,7,17, 0}, {9,7,1, 9,7,17, 1}, 
        		{4,7,17, 4,7,17, 1+4}, {8,7,17, 8,7,17, 0+4}, 
        		{4,7,1, 4,7,1, 1+4}, {8,7,1, 8,7,1, 0+4}, 

        		{2,6,1, 2,6,17, 0}, {10,6,1, 10,6,17, 1}, 
        		{3,6,17, 3,6,17, 1+4}, {9,6,17, 9,6,17, 0+4}, 
        		{3,6,1, 3,6,1, 1+4}, {9,6,1, 9,6,1, 0+4}, 
        		
        		// Roof skirt
        		{5,4,17, 5,4,17, 0}, {7,4,17, 7,4,17, 1}, 
        		{1,4,17, 4,4,17, 2}, {8,4,17, 11,4,17, 2}, 
        		{1,4,2, 1,4,16, 0}, {11,4,2, 11,4,16, 1}, 
        		{5,4,1, 5,4,1, 0}, {7,4,1, 7,4,1, 1}, 
        		{1,4,1, 4,4,1, 3}, {8,4,1, 11,4,1, 3}, 
        		
        		{0,3,18, 4,3,18, 2}, {8,3,18, 12,3,18, 2}, 
        		{0,3,1, 0,3,17, 0}, {12,3,1, 12,3,17, 1}, 
        		{0,3,0, 4,3,0, 3}, {8,3,0, 12,3,0, 3}, 
        		
        		// Seats
        		{3,2,15, 3,2,15, 3}, 
        		{3,2,13, 3,2,13, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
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
        		{3,2,14, 1}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvws[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvws[0], uvws[1]+1-i, uvws[2], structureBB);
        		}
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{
            	// u, v, w of foot
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Color meta
            	{9,2,14, 2, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
            	{9,2,4, 0, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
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
        	
        	
        	// Lanterns and chains - substitute chain with fence if unavailable, or if it can't support the lantern of choice
        	blockObject = ModObjects.chooseModLanternBlock(true); Block chainedHangingLanternBlock = (Block)blockObject[0]; int chainedHangingLanternMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModChainObject(chainedHangingLanternBlock);
        	Block biomeChainVerticalBlock = biomeFenceBlock; int biomeChainVerticalMeta = biomeFenceMeta;
        	if (blockObject != null) {biomeChainVerticalBlock = (Block)blockObject[0]; biomeChainVerticalMeta = (Integer)blockObject[1];}
        	// Chains
        	for(int[] uvwuvw : new int[][]{
        		// Back
        		{6,8,18, 6,8,18}, 
        		// Interior
        		{4,6,9, 4,6,9}, {8,6,9, 8,6,9}, 
            	// Front
        		{6,8,0, 6,8,0}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeChainVerticalBlock, biomeChainVerticalMeta, biomeChainVerticalBlock, biomeChainVerticalMeta, false);
            }
        	// Lanterns
        	for(int[] uvw : new int[][]{
        		// Back
        		{6,7,18}, 
        		// Interior
        		{4,5,9}, {8,5,9}, 
        		// Front
        		{6,7,0}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, chainedHangingLanternBlock, chainedHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Hanging Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(true); Block hangingLanternBlock = (Block)blockObject[0]; int hangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	{4,4,15}, {8,4,15}, 
            	{4,4,3}, {8,4,3}, 
            	// On the crossbeam
            	{6,10,9}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, hangingLanternBlock, hangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{9,2,12, 0}, 
            	{9,2,6, 2}, 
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
        	
        	
        	// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoor : new int[][]{
    			// u, v, w, 
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
    			// removeIfChest (to prevent triples)
            	{3,3,4, 1, 1, 0}, 
            	{3,2,4, 1, 1, 0}, 
            	{3,2,3, 1, 1, 0}, 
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
            
        	
            // Cauldron
        	for (int[] uvwuvw : new int[][]{
        		{6,2,9}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, 3, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{6,1,9}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,8, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }

            
            // Fletching Table
        	blockObject = ModObjects.chooseModFletchingTable(this.materialType.woodMeta); Block fletchingTableBlock = (Block) blockObject[0]; int fletchingTableMeta = (Integer) blockObject[1];
        	for (int[] uvw : new int[][]{
        		{3,2,9}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, fletchingTableBlock, fletchingTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Lecterns
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{9,2,9, 3},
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
            int[] flowerPotContents = new int[] {
//            		0,  // Nothing
//            		1,  // Poppy
//            		2,  // Dandelion
            		3,  // Oak Sapling
            		4,  // Spruce Sapling
            		5,  // Birch Sapling
            		6,  // Jungle Sapling
            		7,  // Red Mushroom
            		8,  // Brown Mushroom
//            		9,  // Cactus
            		10, // Dead Bush
            		11, // Fern
//            		12, // Acacia Sapling
            		13  // Dark Oak Sapling
            };
        	for(int[] uvwm : new int[][]{
        		// On counter
        		{9,3,10, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
        	
        	
        	// Sitting Lanterns
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{9,3,8}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Cartography Table
        	blockObject = ModObjects.chooseModCartographyTable(this.materialType.woodMeta); Block cartographyTableBlock = (Block) blockObject[0]; int cartographyTableMeta = (Integer) blockObject[1];
            for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{3,2,10}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, cartographyTableBlock, cartographyTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), 
            	// hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	{6,2,16, 2, 1, 1}, 
            	{6,2,2, 0, 1, 1}, 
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
    			for (int[] uvwohc : new int[][]{ // u, v, w, 
    				// orientation
    				// isHanging
    				// color
    				// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
    				{4,6,17, 0, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
    				{6,8,17, 0, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
    				{8,6,17, 0, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
    				{4,6,1, 2, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
    				{6,8,1, 2, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
    				{8,6,1, 2, 1, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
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
            	
            	// Entity positions
            	int[][] villager_pos = new int[][] {
            		          {4,2,15}, {5,2,15}, {6,2,15}, {7,2,15}, {8,2,15}, 
            		          {4,2,14}, {5,2,14}, {6,2,14}, {7,2,14}, {8,2,14}, 
            		          {4,2,13}, {5,2,13}, {6,2,13}, {7,2,13}, {8,2,13}, {9,2,13}, 
            		{3,2,12},           {5,2,12}, {6,2,12}, {7,2,12}, 
            		{3,2,11}, {4,2,11}, {5,2,11}, {6,2,11}, {7,2,11}, {8,2,11}, 
            		          {4,2,10},                               {8,2,10}, 
            		          {4,2,9},  {5,2,9},            {7,2,9},  {8,2,9},  
            		          {4,2,8},                                {8,2,8},  
            		{3,2,7},  {4,2,7},  {5,2,7},  {6,2,7},  {7,2,7},  {8,2,7},  
            		{3,2,6},            {5,2,6},  {6,2,6},  {7,2,6},  
            		{3,2,5},  {4,2,5},  {5,2,5},  {6,2,5},  {7,2,5},  {8,2,5},  {9,2,5},  
            		          {4,2,4},  {5,2,4},  {6,2,4},  {7,2,4},  {8,2,4},  
            		          {4,2,3},  {5,2,3},  {6,2,3},  {7,2,3},  {8,2,3},  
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
                
            	
            	// Painting (1x1)
        		int paintingWidth = 1;
        		EntityPainting.EnumArt[] a_1x1_paintings = new EntityPainting.EnumArt[]{
            			EntityPainting.EnumArt.Kebab,
            			EntityPainting.EnumArt.Aztec,
            			EntityPainting.EnumArt.Alban,
            			EntityPainting.EnumArt.Aztec2,
            			EntityPainting.EnumArt.Bomb,
            			EntityPainting.EnumArt.Plant,
            			EntityPainting.EnumArt.Wasteland,
            	};
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{2,4,14, 1},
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
                		painting.art = a_1x1_paintings[random.nextInt(a_1x1_paintings.length)];
                    	
                    	world.spawnEntityInWorld(painting);
                	}
                }
                
            	
            	// Painting (2x1)
        		paintingWidth = 2;
        		EntityPainting.EnumArt[] a_2x1_paintings = new EntityPainting.EnumArt[]{
            			EntityPainting.EnumArt.Pool,
            			EntityPainting.EnumArt.Courbet,
            			EntityPainting.EnumArt.Sea,
            			EntityPainting.EnumArt.Sunset,
            			EntityPainting.EnumArt.Creebet,
            	};
                for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
                	{10,3,4, 3},
                	{10,3,15, 3},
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
    
    
    // --- Mason House 1 --- //
    
    public static class SnowyMasonsHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyMasonsHouse1() {}

        public SnowyMasonsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyMasonsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyMasonsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// For Stripped wood specifically
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,2, 3,3,2}, {6,1,2, 7,3,2}, {3,4,2, 6,5,2}, {4,6,2, 5,6,2}, 
            	{4,1,2, 5,1,2}, 
            	// Back wall
            	{2,1,6, 7,3,6}, {3,4,6, 6,5,6}, {4,6,6, 5,6,6}, 
            	// Under floor
            	{3,1,3, 6,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }      
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Under front door
            	{4,2,2, 5,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,2,1, 1,3,7}, 
            	{2,4,1, 2,5,7}, 
            	{3,6,1, 3,6,7}, 
            	{4,7,1, 5,7,7}, 
            	{6,6,1, 6,6,7}, 
            	{7,4,1, 7,5,7}, 
            	{8,2,1, 8,3,7}, 
            	// Floor
            	{2,2,3, 7,2,5}, 
            	// Desks
            	{6,3,3, 6,3,3}, {6,3,5, 6,3,5}, 
            	{7,3,3, 7,3,5}, 
            	// Under front entrance
            	{4,1,1, 5,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{4,4,6}, {5,4,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{4,1,0, 3}, {5,1,0, 3}, 
        		{4,2,1, 3}, {5,2,1, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
        	// Carpet
        	for(int[] uvwm : new int[][]{
        		{4,3,3, (GeneralConfig.useVillageColors ? this.townColor  : 11)}, // Blue
        		{5,3,3, (GeneralConfig.useVillageColors ? this.townColor3 : 14)}, // Red
        		{4,3,4, (GeneralConfig.useVillageColors ? this.townColor3 : 14)}, // Red
        		{5,3,4, (GeneralConfig.useVillageColors ? this.townColor  : 11)}, // Blue
        		{4,3,5, (GeneralConfig.useVillageColors ? this.townColor  : 11)}, // Blue
        		{5,3,5, (GeneralConfig.useVillageColors ? this.townColor3 : 14)}, // Red
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.carpet, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }
        	
        	
            // Stone Cutter
        	// Orientation:0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	blockObject = ModObjects.chooseModStonecutter(0, this.coordBaseMode, this.materialType.woodMeta); Block stonecutterBlock = (Block) blockObject[0]; int stonecutterMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, stonecutterBlock, stonecutterMeta, 6, 3, 4, structureBB);
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,3,3, 1}, 
            	{2,3,4, 1}, 
            	{2,3,5, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,4}, 
            	{6,5,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,3,2, 2, 1, 1}, 
            	{5,3,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{1,1,0, 2,1,0}, {2,1,1, 3,1,1}, {3,2,1, 3,2,1}, 
            	{6,1,1, 8,1,1}, {7,2,1, 7,2,1}, {7,1,0, 8,1,0}, 
            	// Back side
            	{2,1,7, 2,2,7}, {3,1,7, 6,1,7}, {8,1,7, 8,1,7}, {7,2,7, 7,2,7}, 
            	{3,1,8, 3,1,8}, {6,1,8, 6,1,8}, {8,1,8, 8,2,8}, 
            	// Left side
            	{0,1,1, 0,2,1}, {0,1,3, 0,1,3}, 
            	{1,1,1, 1,1,3}, 
            	// Right side
            	{8,1,6, 9,1,6}, {9,2,6, 9,2,6}, {9,1,7, 9,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 2}, {0,1,2, 1}, {0,2,3, 0}, {0,1,4, 2}, {0,1,5, 1}, {0,1,6, 0}, {0,1,7, 1}, {0,1,8, 1}, 
	            	{1,2,0, 4}, {1,1,3, 0}, {1,1,4, 0}, {1,1,5, 0}, {1,1,6, 0}, {1,1,7, 3}, {1,1,8, 1}, 
	            	{2,2,0, 0}, {2,2,1, 0}, {2,1,8, 0}, 
	            	{3,1,0, 0}, {3,2,7, 0}, {3,2,8, 0}, 
	            	{4,1,8, 0}, 
	            	{5,1,8, 0}, 
	            	{6,1,0, 0}, 
	            	{7,1,7, 0}, {7,1,8, 0}, 
	            	{8,2,0, 0}, {8,1,2, 0}, {8,1,3, 0}, {8,1,4, 0}, {8,1,5, 0}, {8,3,8, 0}, 
	            	{9,1,0, 0}, {9,1,1, 0}, {9,1,2, 0}, {9,1,3, 0}, {9,1,4, 0}, {9,1,5, 0}, {9,3,7, 7}, {9,4,7, 0}, {9,1,8, 0}, 
	            	// Roof
	            	{1,4,1, 0}, {1,4,2, 7}, {1,5,2, 7}, {1,6,2, 0}, {1,4,3, 0}, {1,4,4, 0}, {1,4,5, 0}, {1,4,6, 0}, {1,4,7, 0}, 
	            	{2,6,1, 0}, {2,6,2, 7}, {2,7,2, 0}, {2,6,3, 0}, {2,6,4, 0}, {2,6,5, 0}, {2,6,6, 0}, {2,6,7, 0}, 
	            	{3,7,1, 0}, {3,7,2, 0}, {3,7,3, 0}, {3,7,4, 0}, {3,7,5, 0}, {3,7,6, 0}, {3,7,7, 0}, 
	            	{4,8,1, 0}, {4,8,2, 0}, {4,8,3, 0}, {4,8,4, 0}, {4,8,5, 0}, {4,8,6, 0}, {4,8,7, 0}, 
	            	{5,8,1, 0}, {5,8,2, 0}, {5,8,3, 0}, {5,8,4, 0}, {5,8,5, 0}, {5,8,6, 0}, {5,8,7, 0}, 
	            	{6,7,1, 0}, {6,7,2, 0}, {6,7,3, 0}, {6,7,4, 0}, {6,7,5, 0}, {6,7,6, 0}, {6,7,7, 0}, 
	            	{7,6,1, 0}, {7,6,2, 0}, {7,6,3, 0}, {7,6,4, 0}, {7,6,5, 0}, {7,6,6, 0}, {7,6,7, 0}, 
	            	{8,4,1, 0}, {8,4,2, 7}, {8,5,2, 0}, {8,4,3, 0}, {8,4,5, 0}, {8,4,6, 0}, {8,4,7, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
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
            	
            	// Villager
            	int u = 3 + random.nextInt(3);
            	int v = 3;
            	int w = 3 + random.nextInt(3);
            	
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
    
    
    // --- Mason House 2 --- //
    
    public static class SnowyMasonsHouse2 extends StructureVillageVN.VNComponent
    {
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
    	
        public SnowyMasonsHouse2() {}

        public SnowyMasonsHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyMasonsHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyMasonsHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            

        	// For Stripped wood specifically
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{3,1,2, 3,4,2}, {4,5,2, 4,5,2}, {5,1,2, 5,4,2}, 
            	{1,1,3, 2,4,3}, {6,1,3, 7,4,3}, 
            	{2,5,3, 2,5,3}, {6,5,3, 6,5,3}, 
            	{3,6,3, 3,6,3}, {5,6,3, 5,6,3}, 
            	// Back wall
            	{1,1,6, 2,4,6}, {6,1,6, 7,4,6}, 
            	{2,5,6, 2,5,6}, {6,5,6, 6,5,6}, 
            	// Left wall
            	{1,1,4, 1,3,5}, {7,1,4, 7,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Below front door
            	{3,1,1, 5,1,1}, {4,1,2, 4,1,2}, 
            	// Inside front door
            	{3,5,3, 5,5,3}, {4,7,3, 4,7,3}, 
            	// Left and right walls
            	{1,4,4, 1,4,5}, {7,4,4, 7,4,5}, 
            	// Chimney wall
            	{3,5,6, 3,6,6}, {5,5,6, 5,6,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front door
            	{4,4,2, 4,4,2}, 
            	{4,6,3, 4,6,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,2, 0,4,8}, 
            	{1,5,2, 1,6,8}, 
            	{2,6,2, 2,7,8}, 
            	{3,7,2, 3,8,8}, 
            	{4,8,2, 4,9,8}, 
            	{5,7,2, 5,8,8}, 
            	{6,6,2, 6,7,8}, 
            	{7,5,2, 7,6,8}, 
            	{8,3,2, 8,4,8}, 
            	// Front awning
            	{2,3,0, 2,4,2}, 
            	{3,5,0, 3,5,2}, 
            	{4,6,0, 4,6,2}, 
            	{5,5,0, 5,5,2}, 
            	{6,3,0, 6,4,2}, 
            	// Floor
            	{3,1,3, 5,1,4}, 
            	{2,1,4, 2,1,5}, {6,1,4, 6,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	// Roof
            	{0,5,2}, {0,5,3}, {0,5,4}, {0,5,5}, {0,5,6}, {0,5,7}, {0,5,8}, 
            	{2,8,2}, {2,8,3}, {2,8,4}, {2,8,5}, {2,8,6}, {2,8,7}, {2,8,8}, 
            	{3,9,2}, {3,9,3}, {3,9,4}, {3,9,5}, {3,9,6}, {3,9,7}, {3,9,8}, 
            	{5,9,2}, {5,9,3}, {5,9,4}, {5,9,5}, {5,9,6}, {5,9,7}, {5,9,8}, 
            	{6,8,2}, {6,8,3}, {6,8,4}, {6,8,5}, {6,8,6}, {6,8,7}, {6,8,8}, 
            	{8,5,2}, {8,5,3}, {8,5,4}, {8,5,5}, {8,5,6}, {8,5,7}, {8,5,8}, 
            	// Front awning
            	{2,5,0}, {2,5,1}, {2,5,2}, // Mistake: official left out the "2"
            	{3,6,0}, {3,6,1}, {3,6,2}, 
            	{5,6,0}, {5,6,1}, {5,6,2}, 
            	{6,5,0}, {6,5,1}, {6,5,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{3,1,0, 3}, {4,1,0, 3}, {5,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject();
        	Block dioriteStairsBlock = ModObjects.chooseModDioriteStairsBlock();
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject();
        	if (dioriteBlockObject==null || dioriteStairsBlock==null || dioriteWallObject==null)
        	{
            	dioriteBlockObject = new Object[]{Blocks.cobblestone, 0};
            	dioriteStairsBlock = Blocks.stone_stairs;
            	dioriteWallObject = new Object[]{Blocks.cobblestone_wall, 0};
        	}
        	Block dioriteBlock=(Block)dioriteBlockObject[0]; int dioriteMeta=(Integer)dioriteBlockObject[1];
        	Block dioriteWallBlock=(Block)dioriteWallObject[0]; int dioriteWallMeta=(Integer)dioriteWallObject[1];
        	
        	// Diorite block
        	for(int[] uvwuvw : new int[][]{
            	// Furnace base
        		{3,1,5, 5,1,7}, 
        		// Furnace casing
        		{3,2,6, 3,2,6}, {5,2,6, 5,2,6}, 
        		{3,2,7, 5,4,7}, 
        		// Chimney
        		{4,5,6, 4,7,7}, {4,8,6, 4,9,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	// Diorite stairs
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Seats
        		{2,2,5, 1}, 
        		{6,2,5, 0}, {6,2,4, 0}, 
        		// Exterior chimney
        		{3,5,7, 0}, {5,5,7, 1}, 
        		})
            {
                this.placeBlockAtCurrentPosition(world, dioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(dioriteStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	// Diorite wall
        	for(int[] uvwuvw : new int[][]{
            	// Chimney
        		{4,3,6, 4,4,6}, 
            	{4,10,6, 4,10,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,6, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
        	
            // Stone Cutter
        	// Orientation:0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	blockObject = ModObjects.chooseModStonecutter(3, this.coordBaseMode, this.materialType.woodMeta); Block stonecutterBlock = (Block) blockObject[0]; int stonecutterMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, stonecutterBlock, stonecutterMeta, 2, 2, 4, structureBB);
        	
        	
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{3,4,0}, {5,4,0}, 
            	// Back entrance
            	{4,7,8}, 
            	// Interior
            	{4,7,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5,3,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,2, 2, 1, 0}, 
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
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, {0,1,8, 0}, 
	            	{1,1,0, 0}, {1,1,1, 0}, {1,1,2, 0}, {1,1,7, 0}, {1,1,8, 0}, 
	            	{2,1,0, 0}, {2,1,1, 0}, {2,1,2, 0}, {2,1,7, 0}, {2,1,8, 0}, 
	            	{3,1,8, 0}, 
	            	{4,1,8, 0}, 
	            	{5,1,8, 0}, 
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,7, 0}, {6,1,8, 0}, 
	            	{7,1,0, 0}, {7,1,1, 0}, {7,1,2, 0}, {7,1,7, 0}, {7,1,8, 0}, 
	            	{8,1,0, 0}, {8,1,1, 0}, {8,1,2, 0}, {8,1,3, 0}, {8,1,4, 0}, {8,1,5, 0}, {8,1,6, 0}, {8,1,7, 0}, {8,1,8, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3 + random.nextInt(3);
            	int v = 2;
            	int w = 3 + random.nextInt(3);
            	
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
    
    
    // --- Medium House 1 --- //
    
    public static class SnowyMediumHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyMediumHouse1() {}

        public SnowyMediumHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyMediumHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyMediumHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{3,1,0, 5,3,0}, 
            	// Back side
            	{3,1,6, 5,3,6}, 
            	// Left side
            	{1,1,2, 1,2,4}, 
            	{2,1,1, 2,3,1}, {2,1,5, 2,3,5}, {2,3,2, 2,3,4}, 
            	// Right side
            	{7,1,2, 7,2,4}, 
            	{6,1,1, 6,3,1}, {6,1,5, 6,3,5}, {6,3,2, 6,3,4}, 
            	// Roof
            	{3,4,1, 5,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, 
	            	{1,1,0, 0}, {1,1,1, 0}, {1,3,4, 0}, {1,1,5, 0}, {1,1,6, 0}, 
	            	{2,1,0, 0}, {2,4,4, 0}, {2,4,5, 0}, {2,1,6, 0}, 
	            	{3,5,2, 0}, {3,5,3, 0}, {3,5,4, 0}, {3,5,5, 0}, {3,4,6, 0}, 
	            	{4,4,0, 0}, {4,5,1, 0}, {4,5,2, 0}, {4,5,3, 0}, {4,5,4, 0}, {4,5,5, 0}, {4,4,6, 0}, 
	            	{5,5,1, 0}, {5,5,2, 0}, {5,5,3, 0}, {5,5,4, 0}, {5,5,5, 0}, {5,4,6, 0}, 
	            	{6,1,0, 0}, {6,4,1, 0}, {6,4,2, 0}, {6,4,3, 0}, {6,4,4, 0}, {6,4,5, 0}, {6,1,6, 0}, 
	            	{7,1,0, 0}, {7,1,1, 0}, {7,3,2, 0}, {7,3,3, 0}, {7,3,4, 0}, {7,1,5, 0}, {7,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
        	            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{4,3,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,4, 2, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
            	{5,1,4, 2, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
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
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,1,0, 0, 1, 0}, 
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
	            	int[][] villagerPositions = new int[][]{
	        			{3,1,3, -1, 0},
	        			{5,1,3, -1, 0},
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
    
    
    // --- Medium House 2 --- //
    
    public static class SnowyMediumHouse2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		" FFFFFFFFFFFFF",
        		"FFFFFFFFFFFFFF",
        		" FFFFFFFFFFFFF",
        		"FFFFFFFFFFFFFF",
        		" FFFFFFFFFFFFF",
        		"FFFFFFFFFFFFFF",
        		" FFFFFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyMediumHouse2() {}

        public SnowyMediumHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyMediumHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyMediumHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            

        	// Stripped Wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 3,3,1}, {5,1,1, 7,3,1}, {9,1,1, 10,3,1}, 
            	{2,4,1, 10,5,1}, 
            	// Back wall
            	{2,1,4, 10,5,4}, 
            	// Left wall
            	{2,1,2, 2,7,3}, 
            	// Right wall
            	{10,1,2, 10,7,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }

        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Bottom floor
            	{6,3,3, 2}, 
            	{8,3,3, 2}, 
            	// Top floor
            	{3,6,3, 1}, {3,6,2, 1}, 
            	{9,6,3, 3}, {9,6,2, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front door
            	{4,1,1, 4,1,1}, 
            	{8,1,1, 8,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,5,0, 11,5,0}, 
            	{2,4,0, 2,4,0}, {4,4,0, 4,4,0}, {6,4,0, 6,4,0}, {8,4,0, 8,4,0}, {10,4,0, 10,4,0}, 
            	{1,6,1, 11,7,1}, 
            	{1,8,2, 11,8,3}, 
            	{1,6,4, 11,7,4}, 
            	{2,4,5, 2,4,5}, {4,4,5, 4,4,5}, {6,4,5, 6,4,5}, {8,4,5, 8,4,5}, {10,4,5, 10,4,5}, 
            	{1,5,5, 11,5,5}, 
            	// Floor
            	{3,1,2, 9,1,3}, 
            	// Stairs
            	{5,2,2, 5,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	// Roof
            	{1,4,0}, {3,4,0}, {5,4,0}, {7,4,0}, {9,4,0}, {11,4,0}, 
            	{1,4,5}, {3,4,5}, {5,4,5}, {7,4,5}, {9,4,5}, {11,4,5}, 
            	// Roof side trims
            	{1,5,1}, {1,7,2}, {1,7,3}, {1,5,4}, 
            	{11,5,1}, {11,7,2}, {11,7,3}, {11,5,4}, 
            	// Floor
            	{3,4,3}, {4,4,3}, {5,4,3}, {6,4,3}, {7,4,3}, {8,4,3}, {9,4,3}, 
            	{3,4,2}, {8,4,2}, {9,4,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{2,6,0}, {4,6,0}, {5,6,0}, {7,6,0}, {8,6,0}, {10,6,0}, 
            	{3,8,1}, {6,8,1}, {9,8,1}, 
            	{3,8,4}, {6,8,4}, {9,8,4}, 
            	{2,6,5}, {4,6,5}, {5,6,5}, {7,6,5}, {8,6,5}, {10,6,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{4,1,0, 3}, {8,1,0, 3}, 
        		// Stairwell
        		{6,2,2, 1}, {5,3,2, 1}, {4,4,2, 1}, 
        		// Bench
        		{9,5,2, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		// Bottom floor
            	{3,3,4}, {5,3,4}, {7,3,4}, {9,3,4}, 
            	// Top floor
            	{3,6,1}, {6,6,1}, {9,6,1}, 
            	{3,6,4}, {6,6,4}, {9,6,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{9,5,3, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{6,1,0, 6,1,0}, {10,1,0, 10,1,0}, 
            	// Back side
            	{5,1,5, 6,1,5}, {6,2,5, 6,2,5}, 
            	// Left side
            	{0,1,1, 0,1,1}, {0,1,3, 0,1,3}, {0,1,5, 0,1,5}, 
            	{1,1,0, 1,1,4}, {1,2,3, 1,2,3}, 
            	// Right side
            	{11,1,1, 11,1,4}, 
            	{11,2,2, 11,2,2}, 
            	{12,1,1, 12,1,1}, {12,1,3, 12,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,2,3, 3}, {0,2,5, 0}, 
	            	{1,2,0, 0}, {1,2,1, 3}, {1,2,2, 4}, {1,2,4, 0}, {1,1,5, 3}, {1,1,6, 1}, 
	            	{2,1,0, 3}, {2,1,5, 1}, {2,1,6, 0}, 
	            	{3,1,0, 1}, {3,1,5, 0}, {3,1,6, 1}, 
	            	{4,1,5, 4}, {4,1,6, 1}, 
	            	{5,1,0, 1}, {5,2,5, 1}, {5,1,6, 3}, 
	            	{6,1,6, 0}, 
	            	{7,1,0, 3}, {7,1,5, 5}, {7,1,6, 2}, 
	            	{8,1,5, 2}, {8,1,6, 0}, 
	            	{9,1,0, 3}, {9,1,5, 0}, {9,1,6, 0}, 
	            	{10,1,5, 5}, {10,1,6, 0}, 
	            	{11,1,0, 3}, {11,2,1, 1}, {11,2,3, 1}, {11,2,4, 3}, {11,1,5, 1}, {11,1,6, 0}, 
	            	{12,1,0, 2}, {12,1,2, 3}, {12,2,3, 0}, {12,1,4, 0}, {12,1,5, 3}, {12,1,6, 0}, 
	            	{13,1,0, 0}, {13,1,1, 0}, {13,1,2, 0}, {13,1,3, 4}, {13,1,4, 0}, {13,1,5, 0}, {13,1,6, 0}, 
	            	// Roof
	            	{1,6,0, 0}, {1,8,1, 0}, {1,9,2, 0}, {1,9,3, 0}, {1,8,4, 0}, {1,6,5, 0}, 
	            	{2,8,1, 0}, {2,9,2, 0}, {2,9,3, 0}, {2,8,4, 0},  
	            	{3,6,0, 0}, {3,9,2, 0}, {3,9,3, 0}, 
	            	{4,8,1, 0}, {4,9,2, 0}, {4,9,3, 0}, {4,8,4, 0}, 
	            	{5,8,1, 0}, {5,9,2, 0}, {5,9,3, 0}, {5,8,4, 0}, 
	            	{6,6,0, 0}, {6,9,2, 0}, {6,9,3, 0}, {6,6,5, 0}, 
	            	{7,8,1, 0}, {7,9,2, 0}, {7,9,3, 0}, {7,8,4, 0}, 
	            	{8,8,1, 0}, {8,9,2, 0}, {8,9,3, 0}, {8,8,4, 1}, 
	            	{9,6,0, 0}, {9,9,2, 0}, {9,9,3, 0}, {9,6,5, 0}, 
	            	{10,8,1, 0}, {10,9,2, 0}, {10,9,3, 0}, {10,8,4, 1}, 
	            	{11,6,0, 0}, {11,8,1, 1}, {11,9,2, 0}, {11,9,3, 0}, {11,8,4, 0}, {11,6,5, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,2,2, 2, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
            	{9,2,2, 2, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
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
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,1, 2, 1, 0}, 
            	{8,2,1, 2, 1, 1}, 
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
        		{4, GROUND_LEVEL, -1}, 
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
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{4,2,3, -1, 0},
	        			{9,2,3, -1, 0},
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
    
    
    // --- Medium House 3 --- //
    
    public static class SnowyMediumHouse3 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyMediumHouse3() {}

        public SnowyMediumHouse3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyMediumHouse3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyMediumHouse3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Packed Ice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{2,1,0, 2,3,0}, {3,3,0, 3,3,0}, {4,1,0, 4,3,0}, 
            	// Back side
            	{2,1,4, 4,3,4}, 
            	// Left side
            	{0,1,2, 0,3,2}, {1,3,2, 1,3,2}, 
            	// Right side
            	{6,1,2, 6,3,2}, {5,3,2, 5,3,2}, 
            	// Ceiling
            	{2,3,1, 2,3,3}, {4,3,1, 4,3,3}, 
            	{3,4,2, 3,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePackedIceBlock, biomePackedIceMeta, biomePackedIceBlock, biomePackedIceMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Blue Ice
            Object[] blueIceObject = ModObjects.chooseModBlueIceBlock();
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blueIceObject[0], (Integer)blueIceObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeBlueIceBlock = (Block)blockObject[0]; int biomeBlueIceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{1,1,0, 1,2,0}, {5,1,0, 5,2,0}, 
            	// Back side
            	{1,1,4, 1,2,4}, {5,1,4, 5,2,4}, 
            	// Left side
            	{0,1,1, 0,2,1}, {0,1,3, 0,2,3}, 
            	// Right side
            	{6,1,1, 6,2,1}, {6,1,3, 6,2,3}, 
            	// Ceiling
            	{1,3,1, 1,3,1}, {1,3,3, 1,3,3}, 
            	{5,3,1, 5,3,1}, {5,3,3, 5,3,3}, 
            	{2,4,2, 2,4,2}, {4,4,2, 4,4,2}, 
            	{3,4,1, 3,4,1}, {3,4,3, 3,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBlueIceBlock, biomeBlueIceMeta, biomeBlueIceBlock, biomeBlueIceMeta, false);	
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,4, 0}, 
	            	{6,1,0, 0}, {6,1,4, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            

        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,2,2, 1}, 
            	{5,2,2, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{1,1,2, 2, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
            	{5,1,2, 2, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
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
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,3, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,0, 0, 1, 0}, 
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
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{2,1,2, -1, 0},
	        			{4,1,2, -1, 0},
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
    
    
    // --- Shepherd House --- //
    
    public static class SnowyShepherdsHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 5;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyShepherdsHouse1() {}

        public SnowyShepherdsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyShepherdsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyShepherdsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Yard
            	{0,1,0, 5,1,0}, {0,1,0, 0,1,3}, 
            	// Front wall
            	{6,1,1, 6,3,3}, {7,1,1, 7,1,1}, {8,1,1, 8,3,3}, 
            	{1,1,4, 5,3,4}, 
            	// Back wall
            	{1,1,7, 8,3,7}, 
            	{7,4,7, 7,4,7}, 
            	// Left wall
            	{1,1,5, 1,4,6}, 
            	// Right wall
            	{8,1,2, 8,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Above front door
            	{7,4,1, 7,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{5,2,0, 5,3,0}, 
            	{6,4,0, 6,4,8}, 
            	{7,5,0, 7,5,8}, 
            	{8,4,0, 8,4,8}, 
            	{9,2,0, 9,3,8}, 
            	// Left roof
            	{0,2,3, 0,3,3}, 
            	{0,4,4, 5,4,4}, 
            	{0,5,5, 6,5,6}, 
            	{0,4,7, 5,4,7}, 
            	{0,2,8, 5,3,8}, 
            	// Floor
            	{2,1,5, 7,1,6}, 
            	{6,1,4, 7,1,4}, 
            	{7,1,2, 7,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{5,4,0}, {5,4,1}, {5,4,2}, {5,4,3}, {4,4,3}, {3,4,3}, {2,4,3}, {1,4,3}, {0,4,3}, 
            	{6,5,0}, {8,5,0}, 
            	{6,5,8}, {8,5,8}, 
            	{9,4,0}, 
            	{5,4,8}, {9,4,8}, 
            	{0,5,4}, {0,5,7}, {0,4,8}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{7,1,0, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Yard
            	{0,2,0, 0,2,2}, {1,2,0, 4,2,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
        	// Grass
            for(int[] uvwuvw : new int[][]{
            	{1,1,1, 5,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{8,1,0, 0}, 
	            	{9,1,0, 0}, {9,1,1, 0}, {9,1,2, 0}, {9,1,3, 0}, {9,1,4, 0}, {9,1,5, 0}, {9,1,6, 0}, {9,1,7, 0}, {9,1,8, 0}, 
	            	{0,1,8, 0}, {1,1,8, 0}, {2,1,8, 0}, {3,1,8, 0}, {4,1,8, 0}, {5,1,8, 0}, {6,1,8, 0}, {7,1,8, 0}, 
	            	{0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
        	
            // Tall Grass
            for (int[] uvwg : new int[][]{ // g is grass type
            	{8,1,8, 0}, 
            })
            {
    			if (uvwg[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvwg[0], uvwg[1], uvwg[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvwg[0], uvwg[1], uvwg[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvwg[0], uvwg[1]+1, uvwg[2], structureBB);
    			}
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{7,3,5, 3}, 
            	{3,3,6, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{7,4,0}, 
            	// Yard
            	{5,3,2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{0,3,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 7;
        	int chestV = 2;
        	int chestW = 6;
        	int chestO = 2; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_SHEPHERD);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
        	
        	
            // Loom
        	blockObject = ModObjects.chooseModLoom(1, this.coordBaseMode, this.materialType.woodMeta); Block loomBlock = (Block) blockObject[0]; int loomMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,5}, {2,2,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, loomBlock, loomMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,4, 2, 1, 0}, 
            	{7,2,1, 2, 1, 1}, 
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
        		{6, GROUND_LEVEL, -1}, 
        		{7, GROUND_LEVEL, -1}, 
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3;
            	int v = 2;
            	int w = 6;
            	
            	int s = random.nextInt(4+5+2+2);
            	
            	if (s<=3) {u=s+3; w=6;}
            	else if (s<=8) {u=s-1; w=5;}
            	else if (s<=10) {u=s-3; w=4;}
            	else if (s<=12) {u=7; w=s-9;}
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 3, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	                // Sheep in the yard
	            	for (int[] uvw : new int[][]{
	        			{2, 3, 1},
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
    
    public static class SnowySmallHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse1() {}

        public SnowySmallHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{2,1,4, 2,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,2,4, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Packed Ice
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{2,1,1, 2,3,1}, {3,3,1, 3,3,1}, {4,1,1, 4,3,1}, 
            	// Back side
            	{2,1,5, 4,3,5}, 
            	// Left side
            	{1,1,2, 1,3,2}, {1,1,3, 1,1,3}, {1,3,3, 1,3,3}, {1,1,4, 1,3,4}, 
            	// Right side
            	{5,1,2, 5,3,2}, {5,1,3, 5,1,3}, {5,3,3, 5,3,3}, {5,1,4, 5,3,4}, 
            	// Ceiling
            	{2,4,2, 4,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePackedIceBlock, biomePackedIceMeta, biomePackedIceBlock, biomePackedIceMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomePackedIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{5,1,1, 5,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,1, 2}, {0,1,2, 4}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, 
	            	{1,1,0, 0}, {1,1,1, 4}, {1,1,5, 0}, 
	            	{2,1,0, 1}, 
	            	{4,1,0, 5}, 
	            	{5,1,0, 2}, {5,2,1, 1}, {5,1,5, 0}, 
	            	{6,1,0, 0}, {6,1,1, 4}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
        	
            // Tall Grass
            for (int[] uvwg : new int[][]{ // g is grass type
            	{0,1,0, 0}, 
            })
            {
    			if (uvwg[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvwg[0], uvwg[1], uvwg[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvwg[0], uvwg[1], uvwg[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvwg[0], uvwg[1]+1, uvwg[2], structureBB);
    			}
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,1,4, 1, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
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
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{1,2,3}, {5,2,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 0, 1, 1}, 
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
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{3,1,3, -1, 0},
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
    
    
    // --- Small House 2 --- //
    
    public static class SnowySmallHouse2 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse2() {}

        public SnowySmallHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 2,3,1}, {4,1,1, 5,3,1}, 
            	{2,4,1, 4,5,1}, 
            	{3,6,1, 3,6,1}, 
            	// Back wall
            	{1,1,5, 5,3,5}, 
            	{2,4,5, 4,5,5}, 
            	{3,6,5, 3,6,5}, 
            	// Left wall
            	{1,1,2, 1,3,4}, 
            	// Right wall
            	{5,1,2, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Below front door
            	{3,1,1, 3,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{3,4,0, 2}, 
            	// Interior
            	{3,5,2, 0}, 
            	{3,5,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,0, 0,3,6}, 
            	{0,2,1, 0,2,1}, {0,2,3, 0,2,3}, {0,2,5, 0,2,5}, 
            	{1,4,0, 1,5,6}, 
            	{2,6,0, 2,6,3}, {2,6,5, 2,6,6}, 
            	{3,7,0, 3,7,6}, 
            	{4,6,0, 4,6,6}, 
            	{5,4,0, 5,5,6}, 
            	{6,2,1, 6,2,1}, {6,2,3, 6,2,3}, {6,2,5, 6,2,5}, 
            	{6,3,0, 6,3,6}, 
            	// Floor
            	{2,1,2, 4,1,4}, 
           	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,4,0}, {0,4,2}, {0,4,4}, {0,4,6}, 
            	{1,6,3}, 
            	{5,6,3}, 
            	{6,4,0}, {6,4,2}, {6,4,4}, {6,4,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,2,0}, {0,2,2}, {0,2,4}, {0,2,6}, 
            	{6,2,0}, {6,2,2}, {6,2,4}, {6,2,6}, 
            	// Roof trim
            	{2,5,0}, {3,6,0}, {4,5,0}, 
            	{2,5,6}, {3,6,6}, {4,5,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 0}, 
        		{3,1,0, 3}, 
        		{4,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, 
	            	{1,1,0, 0}, {1,1,6, 0}, 
	            	{2,1,6, 0}, 
	            	{3,1,6, 0}, 
	            	{4,1,6, 0}, 
	            	{5,1,0, 0}, {5,1,6, 0}, 
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, 
	            	// Roof
	            	{0,4,1, 0}, {0,4,3, 0}, {0,4,5, 0}, 
	            	{1,6,0, 0}, {1,6,1, 0}, {1,6,2, 0}, {1,6,5, 0}, {1,6,6, 0}, 
	            	{2,7,0, 0}, {2,7,1, 0}, {2,7,2, 0}, {2,7,3, 0}, {2,7,5, 0}, {2,7,6, 0}, 
	            	{3,8,0, 0}, {3,8,1, 0}, {3,8,2, 0}, {3,8,3, 0}, {3,8,4, 0}, {3,8,5, 0}, {3,8,6, 0}, 
	            	{4,7,0, 0}, {4,7,1, 0}, {4,7,2, 0}, {4,7,3, 0}, {4,7,4, 0}, {4,7,5, 0}, {4,7,6, 0}, 
	            	{5,6,0, 0}, {5,6,1, 0}, {5,6,2, 0}, {5,6,4, 0}, {5,6,5, 0}, {5,6,6, 0}, 
	            	{6,4,1, 0}, {6,4,3, 0}, {6,4,5, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,2,3, 2, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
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
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{1,4,3}, 
        		{3,4,5}, 
        		{5,4,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,1,3, 2,1,3}, 
            	// Ceiling
            	{2,6,4, 2,6,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,4, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Lower chimney
            	{2,3,4, 2,5,4}, 
            	// Upper chimney
            	{2,7,4, 2,8,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 1}, 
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
        		{2, GROUND_LEVEL, -1}, 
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
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{3,2,3, -1, 0},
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
    
    public static class SnowySmallHouse3 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse3() {}

        public SnowySmallHouse3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,2, 1,3,2}, {4,1,2, 4,3,2}, {2,4,2, 3,5,2}, 
            	// Back wall
            	{1,1,5, 4,2,5}, {2,3,5, 3,4,5}, 
            	// Left wall
            	// Right wall
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front door
            	{2,1,2, 3,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{2,4,3, 0}, 
            	{3,4,3, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,1,1, 0,2,6}, 
            	{1,4,1, 1,4,6}, 
            	{2,5,3, 3,5,6}, 
            	{4,4,1, 4,4,6}, 
            	{5,1,1, 5,2,6}, 
            	// Interior walls
            	{1,1,3, 1,3,4}, {1,3,5, 1,3,6}, 
            	{4,1,3, 4,1,4}, {4,3,3, 4,3,4}, {4,3,5, 4,3,6}, 
            	// Floor
            	{2,1,3, 3,1,4}, 
           	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{2,6,1}, {2,6,2}, {2,6,3}, {2,6,4}, {2,6,5}, {2,6,6}, 
            	{3,6,1}, {3,6,2}, {3,6,3}, {3,6,4}, {3,6,5}, {3,6,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,1, 3}, {3,1,1, 3}, 
        		// Roof trim
        		{0,3,1, 0}, {1,3,1, 5}, 
        		{1,5,1, 0}, {2,5,1, 5}, 
        		{3,5,1, 4}, {4,5,1, 1}, 
        		{4,3,1, 4}, {5,3,1, 1}, 
        		{0,3,2, 0}, 
        		{1,5,2, 0}, 
        		{4,5,2, 1}, 
        		{5,3,2, 1}, 
        		{0,3,5, 0}, 
        		{1,5,5, 0}, 
        		{4,5,5, 1}, 
        		{5,3,5, 1}, 
        		{0,3,6, 0}, 
        		{1,5,6, 0}, {2,5,6, 5}, 
        		{3,5,6, 4}, {4,5,6, 1}, 
        		{5,3,6, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Front Entrance
            	{1,4,0, 1,4,0}, 
            	{4,4,0, 4,4,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{1,3,0}, 
            	{4,3,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{5,1,0, 5,1,0}, 
            	{4,1,1, 6,1,1}, 
            	{6,1,2, 6,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{4,2,1, 3}, 
	            	{5,2,0, 3}, 
	            	{6,2,1, 0}, {6,3,2, 0}, 
	            	// Roof
	            	{0,3,3, 0}, {0,3,4, 0}, 
	            	{1,5,3, 0}, {1,5,4, 0}, 
	            	{4,5,3, 0}, {4,5,4, 3}, 
	            	{5,3,3, 3}, {5,3,4, 1}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,3, 2, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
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
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,3, 3}, 
            	{4,2,4, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,2, 2, 1, 1}, 
            	{3,2,2, 2, 1, 0}, 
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
	            	int[][] villagerPositions = new int[][]{
	        			{3,2,4, -1, 0},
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
    
    
    // --- Small House 4 --- //
    
    public static class SnowySmallHouse4 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse4() {}

        public SnowySmallHouse4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Snow Blocks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{1,1,2, 1,1,2}, 
            	{2,1,1, 4,3,1}, 
            	{5,1,2, 5,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{2,2,2, 0}, 
            	{4,2,2, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{3,2,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Blocks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Back side
            	{2,1,7, 3,1,7}, {3,2,7, 3,2,7}, 
            	// Left side
            	{2,3,2, 2,3,4}, 
            	{2,1,5, 2,2,6}, 
            	{1,1,2, 1,2,4}, 
            	{0,1,3, 0,1,3}, 
            	// Right side
            	{4,3,2, 4,3,4}, 
            	{4,1,5, 4,2,6}, 
            	{5,1,1, 5,2,4}, 
            	// Roof
            	{3,3,1, 3,3,1}, {3,3,2, 3,4,4}, 
            	{3,3,5, 3,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 5}, {0,1,4, 4}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, 
	            	{1,1,0, 0}, {1,1,5, 6}, {1,1,6, 3}, {1,1,7, 0}, 
	            	{2,1,0, 3}, {2,4,3, 2}, {2,4,4, 0}, {2,3,5, 0}, {2,3,6, 0}, 
	            	{3,4,6, 0}, {3,3,7, 0}, 
	            	{4,4,1, 0}, {4,3,5, 0}, {4,3,6, 0}, {4,1,7, 0}, 
	            	{5,1,0, 0}, {5,2,1, 1}, {5,3,2, 0}, {5,3,3, 0}, {5,3,4, 0}, {5,1,5, 0}, {5,1,6, 5}, {5,1,7, 0}, 
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 4}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, {6,1,7, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Interior
        		{4,1,2, 0}, 
        		{4,1,4, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,1,3, 3}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3, 2, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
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
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 0, 1, 0}, 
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
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{3,1,4, -1, 0},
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
    
    
    // --- Small House 5 --- //
    
    public static class SnowySmallHouse5 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse5() {}

        public SnowySmallHouse5(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse5 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse5(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{2,3,0, 2,3,0}, 
            	// Back side
            	{2,3,5, 2,3,5}, 
            	// Left side
            	{0,1,1, 0,2,4}, {0,3,2, 0,3,3}, 
            	// Right side
            	{4,1,1, 4,2,4}, {4,3,2, 4,3,3}, 
            	// Roof
            	{2,4,4, 2,4,4}, 
            	{1,4,2, 3,4,3}, 
            	{2,4,1, 2,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Blue Ice, part 1
            Object[] blueIceObject = ModObjects.chooseModBlueIceBlock();
            blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blueIceObject[0], (Integer)blueIceObject[1], this.materialType, this.biome, this.disallowModSubs); Block biomeBlueIceBlock = (Block)blockObject[0]; int biomeBlueIceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{2,1,6, 2,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBlueIceBlock, biomeBlueIceMeta, biomeBlueIceBlock, biomeBlueIceMeta, false);	
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{2,3,1, 0}, 
            	{2,2,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Blue Ice, part 2
            for(int[] uvwuvw : new int[][]{
            	{1,1,0, 1,2,0}, {1,3,1, 1,3,1}, 
            	{3,1,0, 3,2,0}, {3,3,1, 3,3,1}, 
            	{1,1,5, 1,2,5}, {1,3,4, 1,3,4}, 
            	{3,1,5, 3,2,5}, {3,3,4, 3,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBlueIceBlock, biomeBlueIceMeta, biomeBlueIceBlock, biomeBlueIceMeta, false);	
            	this.coordsStoneBrick = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.stonebrick, null, this.coordsStoneBrick, uvwuvw);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeBlueIceBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	{0,1,5, 0}, {0,1,6, 0}, {1,1,6, 0}, 
	            	{4,1,5, 0}, {4,1,6, 0}, {3,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{1,1,3, 2, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // Red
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
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 3;
        	int chestV = 1;
        	int chestW = 4;
        	int chestO = 2; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,1,0, 0, 1, 0}, 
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
        		{2, GROUND_LEVEL, -1}, 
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
	        			{2,1,2, -1, 0},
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
    
    
    // --- Small House 6 --- //
    
    public static class SnowySmallHouse6 extends StructureVillageVN.VNComponent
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
    	
        public SnowySmallHouse6() {}

        public SnowySmallHouse6(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse6 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse6(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 1,3,2}, 
            	{2,5,1, 2,5,1}, 
            	{3,6,1, 3,6,1}, 
            	{4,5,1, 4,5,1}, 
            	{5,1,1, 5,3,2}, 
            	// Back wall
            	{1,1,4, 1,3,5}, 
            	{2,1,5, 2,2,5}, {2,4,5, 2,5,5}, 
            	{3,1,5, 3,1,5}, {3,6,5, 3,6,5}, 
            	{4,1,5, 4,2,5}, {4,4,5, 4,5,5}, 
            	{5,1,4, 5,3,5}, 
            	// Floor
            	{3,1,1, 3,1,2}, 
            	{1,1,3, 2,1,3}, {4,1,3, 5,1,3}, 
            	{3,1,4, 3,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Interior walls
            	{1,2,3, 1,3,3}, 
            	{5,2,3, 5,3,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 2,4,1}, {3,4,1, 3,5,1}, {4,1,1, 4,4,1}, 
            	// Back wall
            	{3,2,5, 3,2,5}, {2,3,5, 2,3,5}, {4,3,5, 4,3,5}, {3,4,5, 3,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{3,5,2, 0}, 
            	{3,5,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{3,6,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,2,0, 0,3,6}, 
            	{1,4,0, 1,5,6}, 
            	{2,6,0, 2,6,1}, {2,6,3, 2,6,6}, 
            	{3,7,0, 3,7,6}, 
            	{4,6,0, 4,6,6}, 
            	{5,4,0, 5,5,6}, 
            	{6,2,0, 6,3,6}, 
            	// Floor
            	{2,1,2, 2,1,2}, {2,1,4, 2,1,4}, 
            	{3,1,3, 3,1,3}, 
            	{4,1,2, 4,1,2}, {4,1,4, 4,1,4}, 
           	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 0}, 
        		{3,1,0, 3}, 
        		{4,1,0, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, 
	            	{1,1,0, 0}, {1,1,6, 0}, 
	            	{2,1,6, 0}, 
	            	{4,1,6, 0}, 
	            	{5,1,0, 0}, {5,1,6, 0}, 
	            	{6,1,0, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
        	
            // Tall Grass
            for (int[] uvwg : new int[][]{ // g is grass type
            	{3,1,6, 0}, 
            	{6,1,1, 0}, 
            })
            {
    			if (uvwg[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvwg[0], uvwg[1], uvwg[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvwg[0], uvwg[1], uvwg[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvwg[0], uvwg[1]+1, uvwg[2], structureBB);
    			}
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,2,3, 2, GeneralConfig.useVillageColors ? this.townColor  : 11}, // Blue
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
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 2;
        	int chestV = 2;
        	int chestW = 4;
        	int chestO = 2; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{3,3,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{2,6,2, 2,6,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            	
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,2, 1}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Lower chimney
            	{2,3,2, 2,5,2}, 
            	// Upper chimney
            	{2,7,2, 2,8,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 1}, 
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
        		{2, GROUND_LEVEL, -1}, 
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
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{3,2,3, -1, 0}, 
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
    
    
    // --- Small House 7 --- //
    
    public static class SnowySmallHouse7 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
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
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse7() {}

        public SnowySmallHouse7(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse7 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse7(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 2,3,1}, 
            	{3,1,1, 3,1,1}, 
            	{4,1,1, 5,3,1}, 
            	{2,4,1, 4,4,1}, {3,5,1, 3,5,1}, 
            	// Back wall
            	{1,1,4, 1,3,4}, 
            	{2,1,4, 2,2,4}, {2,4,4, 2,4,4}, 
            	{3,1,4, 3,1,4}, {3,5,4, 3,5,4}, 
            	{4,1,4, 4,2,4}, {4,4,4, 4,4,4}, 
            	{5,1,4, 5,3,4}, 
            	// Left side
            	{1,1,2, 1,3,3}, 
            	// Right side
            	{5,1,2, 5,3,3}, 
            	// Floor
            	{2,1,2, 4,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Back wall
            	{3,2,4, 3,2,4}, {2,3,4, 2,3,4}, {4,3,4, 4,3,4}, {3,4,4, 3,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{3,5,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Front Entrance
            	{1,1,0, 1,1,0}, 
            	{5,1,0, 5,1,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{1,2,0}, {5,2,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,0, 0,3,5}, 
            	{1,4,0, 1,4,5}, 
            	{2,5,0, 2,5,5}, 
            	{3,6,0, 3,6,5}, 
            	{4,5,0, 4,5,5}, 
            	{5,4,0, 5,4,5}, 
            	{6,3,0, 6,3,5}, 
           	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,4,0}, {0,4,2}, {0,4,3}, {0,4,5}, 
            	{1,5,0}, {1,5,2}, {1,5,3}, {1,5,5}, 
            	{2,6,0}, {2,6,2}, {2,6,3}, {2,6,5}, 
            	{3,7,0}, {3,7,2}, {3,7,3}, {3,7,5}, 
            	{4,6,0}, {4,6,2}, {4,6,3}, {4,6,5}, 
            	{5,5,0}, {5,5,2}, {5,5,3}, {5,5,5}, 
            	{6,4,0}, {6,4,2}, {6,4,3}, {6,4,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,2,0}, {0,2,2}, {0,2,3}, {0,2,5}, 
            	{6,2,0}, {6,2,2}, {6,2,3}, {6,2,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{2,1,0, 0}, 
        		{3,1,0, 3}, 
        		{4,1,0, 1}, 
        		// Bench
        		{4,2,2, 0}, 
        		{4,2,3, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, 
	            	{1,1,5, 0}, 
	            	{2,1,5, 0}, 
	            	{4,1,5, 0}, 
	            	{5,1,5, 0}, 
	            	{6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,2, 2, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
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
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
        		{3,3,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 1}, 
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
        		{2, GROUND_LEVEL, -1}, 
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
        	
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{3,2,2, -1, 0}, 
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
    
    
    // --- Small House 8 --- //
    
    public static class SnowySmallHouse8 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        		"FFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowySmallHouse8() {}

        public SnowySmallHouse8(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowySmallHouse8 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowySmallHouse8(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	// Wool
        	for(int[] uvwm : new int[][]{
        		{2,0,0}, 
        		{1,0,1}, {2,0,1}, {3,0,1}, 
        		{1,0,2}, {2,0,2}, {3,0,2}, 
        		{1,0,3}, {2,0,3}, {3,0,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.wool, 
        				(GeneralConfig.useVillageColors ? this.townColor4 : 8), // Light Gray
        				uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Table
            	{1,1,2, 1,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{1,2,2, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{1,1,0, 3,3,0}, 
            	// Back side
            	{1,1,4, 3,3,4}, {2,3,4, 2,3,4}, {2,1,5, 2,2,5}, 
            	// Left wall
            	{0,1,1, 0,2,3}, 
            	// Right wall
            	{4,1,1, 4,2,3}, 
            	// Ceiling
            	{1,3,1, 3,3,3}, {2,4,1, 2,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chairs
        		{1,1,1, 2}, 
        		{1,1,3, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,1,2, 2, GeneralConfig.useVillageColors ? this.townColor2 : 0}, // White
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
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,1,0, 2, 1, 0}, 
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
        		{2, GROUND_LEVEL, -1}, 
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
	        			{2,1,2, -1, 0},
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
    
    
    // --- Tannery --- //
    
    public static class SnowyTannery1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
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
    	
        public SnowyTannery1() {}

        public SnowyTannery1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyTannery1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyTannery1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,2,1, 1,3,1}, 
            	{2,1,1, 2,1,1}, {2,3,1, 2,5,1}, 
            	{3,1,1, 3,2,1}, {3,5,1, 3,5,1}, 
            	{4,1,1, 4,1,1}, 
            	{5,1,1, 5,2,1}, {5,5,1, 5,5,1}, 
            	{6,1,1, 6,1,1}, {6,3,1, 6,5,1}, 
            	{7,2,1, 7,3,1}, 
            	// Back wall
            	{1,1,6, 1,3,6}, 
            	{2,1,6, 2,3,6}, {2,5,6, 2,5,6}, 
            	{3,1,6, 3,2,6}, {3,6,6, 3,6,6}, 
            	{4,1,6, 4,3,6}, {4,5,6, 4,7,6}, 
            	{5,1,6, 5,2,6}, {5,6,6, 5,6,6}, 
            	{6,1,6, 6,3,6}, {6,5,6, 6,5,6}, 
            	{7,1,6, 7,3,6}, 
            	// Left wall
            	{1,1,2, 1,3,5}, 
            	// Right wall
            	{7,1,2, 7,3,5}, 
            	// Floor
            	{2,1,2, 2,1,5}, 
            	{3,1,2, 5,1,2}, 
            	{6,1,2, 6,1,5}, 
            	// Behind the furnace
            	{4,2,5, 4,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }      
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 1,1,1}, 
            	{2,2,1, 2,2,1}, 
            	{3,3,1, 3,3,1}, 
            	{3,4,1, 5,4,1}, 
            	{4,5,1, 4,5,1}, 
            	{3,6,1, 5,6,1}, 
            	{4,7,1, 4,7,1}, 
            	{5,3,1, 5,3,1}, 
            	{6,2,1, 6,2,1}, 
            	{7,1,1, 7,1,1}, 
            	// Back wall
            	{3,3,6, 3,3,6}, {5,3,6, 5,3,6}, 
            	{2,4,6, 2,4,6}, {4,4,6, 4,4,6}, {6,4,6, 6,4,6}, 
            	{3,5,6, 3,5,6}, {5,5,6, 5,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,2,1, 0,2,2}, {0,2,5, 0,2,6}, 
            	{0,3,0, 0,3,7}, 
            	{1,4,0, 1,5,7}, 
            	{2,6,0, 2,6,7}, 
            	{3,7,0, 3,7,7}, 
            	{4,8,0, 4,8,7}, 
            	{5,7,0, 5,7,7}, 
            	{6,6,0, 6,6,7}, 
            	{7,4,0, 7,5,7}, 
            	{8,3,0, 8,3,7}, 
            	{8,2,1, 8,2,2}, {8,2,5, 8,2,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	// Front edge
            	{0,4,0}, {2,7,0}, {3,8,0}, {5,8,0}, {6,7,0}, {8,4,0}, 
            	// Back edge
            	{0,4,7}, {2,7,7}, {3,8,7}, {5,8,7}, {6,7,7}, {8,4,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,2,0}, {0,2,3}, {0,2,4}, {0,2,7}, 
            	{2,5,0}, 
            	{6,5,0}, 
            	{8,2,0}, {8,2,3}, {8,2,4}, {8,2,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Glass Panes
        	for (int[] uvw : new int[][]{
            	{3,4,6}, {5,4,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{4,1,0, 3}, 
        		// Bench
        		{2,2,4, 1}, {2,2,5, 1}, 
        		// Chimney trim
        		{3,8,3, 3}, {3,8,4, 0}, {3,8,5, 2}, 
        		{5,8,3, 3}, {5,8,4, 1}, {5,8,5, 2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{4,5,2, 0}, 
            	{4,5,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject();
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject();
        	if (dioriteBlockObject==null || dioriteWallObject==null)
        	{
            	dioriteBlockObject = new Object[]{Blocks.cobblestone, 0};
            	dioriteWallObject = new Object[]{Blocks.cobblestone_wall, 0};
        	}
        	Block dioriteBlock=(Block)dioriteBlockObject[0]; int dioriteMeta=(Integer)dioriteBlockObject[1];
        	Block dioriteWallBlock=(Block)dioriteWallObject[0]; int dioriteWallMeta=(Integer)dioriteWallObject[1];
        	
        	// Diorite block
        	for(int[] uvwuvw : new int[][]{
            	// Furnace base
        		{3,1,3, 5,1,5}, 
        		// Chimney
        		{4,8,4, 4,8,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	// Diorite wall
        	for(int[] uvwuvw : new int[][]{
            	// Chimney
        		{4,3,4, 4,7,4}, {4,9,4, 4,9,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,4, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Lantern post
            	{4,5,0, 4,5,0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,4,0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 6;
        	int chestV = 2;
        	int chestW = 5;
        	int chestO = 2; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
            
        	
            // Cauldron
        	for (int[] uvwuvw : new int[][]{
        		{2,2,2}, {6,2,2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, 3, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,1, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{0,1,0, 0,1,0}, 
            	{0,1,4, 0,1,4}, 
            	{5,1,0, 5,1,0}, 
            	{6,1,0, 6,2,0}, 
            	// Back side
            	// Left side
            	// Right side
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,1, 4}, {0,1,2, 0}, {0,1,3, 3}, {0,1,5, 3}, {0,1,6, 0}, {0,1,7, 0}, 
	            	{1,1,0, 4}, {1,1,7, 0}, 
	            	{2,1,0, 0}, {2,1,7, 0}, 
	            	{3,1,0, 4}, 
	            	{5,1,7, 0}, 
	            	{6,1,7, 0}, 
	            	{7,1,0, 5}, {7,1,7, 0}, 
	            	{8,1,0, 0}, {8,1,1, 0}, {8,1,2, 0}, {8,1,3, 0}, {8,1,4, 0}, {8,1,5, 0}, {8,1,6, 0}, {8,1,7, 0}, 
	            	// Roof
	            	{0,4,1, 7}, {0,4,2, 0}, {0,4,4, 3}, 
	            	{1,6,0, 2}, 
	            	{2,7,2, 3}, 
	            	{7,6,1, 3}, {7,6,2, 7}, {7,6,3, 1}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
            
        	
            // Tall Grass
            for (int[] uvwg : new int[][]{ // g is grass type
            	{3,1,7, 0}, 
            	{4,1,7, 0}, 
            })
            {
    			if (uvwg[3]==0) // Short grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.tallgrass, 1, uvwg[0], uvwg[1], uvwg[2], structureBB);
    			}
    			else // Tall grass
    			{
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 2, uvwg[0], uvwg[1], uvwg[2], structureBB);
    				this.placeBlockAtCurrentPosition(world, Blocks.double_plant, 11, uvwg[0], uvwg[1]+1, uvwg[2], structureBB);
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
        	
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 4;
            	int v = 2;
            	int w = 4;
            	
            	while (u==4 && (w==4 || w==5))
            	{
            		u = 3 + random.nextInt(3);
            		w = 2 + random.nextInt(4);
            	}
            	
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
    
    
    // --- Temple --- //
    
    public static class SnowyTemple1 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 15;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyTemple1() {}

        public SnowyTemple1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyTemple1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyTemple1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            

        	// Stripped Wood
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, true);
        	Block biomeStrippedWoodOrLogOrLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedWoodOrLogOrLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 1,3,1}, 
            	{2,1,1, 2,5,1}, 
            	{3,4,1, 3,6,1}, 
            	{4,1,1, 4,5,1}, 
            	{5,1,1, 5,3,1}, 
            	// Back wall
            	{1,1,7, 1,3,7}, 
            	{2,1,7, 4,5,7}, 
            	{3,6,7, 3,6,7}, 
            	{5,1,7, 5,3,7}, 
            	// Left wall
            	{1,1,2, 1,1,6}, 
            	// Right wall
            	{5,1,2, 5,1,6}, 
            	// Spire
            	{2,6,3, 2,11,3}, {4,6,3, 4,11,3}, 
            	{2,6,5, 2,11,5}, {4,6,5, 4,11,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, biomeStrippedWoodOrLogOrLogVerticBlock, biomeStrippedWoodOrLogOrLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	{3,1,1, 3,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,2,0, 0,3,8}, 
            	{1,4,0, 1,5,8}, 
            	{2,6,0, 2,6,2}, {2,6,4, 2,6,4}, {2,6,6, 2,6,8}, 
            	{3,7,0, 3,7,8}, 
            	{4,6,0, 4,6,2}, {4,6,4, 4,6,4}, {4,6,6, 4,6,8}, 
            	{5,4,0, 5,5,8}, 
            	{6,2,0, 6,3,8}, 
            	// Belltower pavilion
            	{1,11,2, 5,11,2}, 
            	{1,11,3, 1,11,5}, {5,11,3, 5,11,5}, 
            	{1,11,6, 5,11,6}, 
            	{2,12,3, 4,12,5}, 
            	{3,13,4, 3,13,4}, 
            	// Floor
            	{2,1,2, 4,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entrance
        		{3,1,0, 3},
        		// Bench
        		{1,2,2, 1}, {1,2,3, 1}, {1,2,4, 1}, {1,2,5, 1}, {1,2,6, 1}, 
        		{5,2,2, 0}, {5,2,3, 0}, {5,2,4, 0}, {5,2,5, 0}, {5,2,6, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{3,4,0, 2}, 
            	// Roof
            	{3,8,4, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
            	// Lantern post
            	{3,6,2, 3,6,2}, 
            	{3,6,6, 3,6,6}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,2}, 
            	{3,5,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Brewing Stand
        	for (int[] uvw : new int[][]{
        		{3,2,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, ModObjects.chooseModBrewingStandBlock(), 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,1, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Snow Blocks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front side
            	{2,1,0, 2,1,0}, 
            	{5,1,0, 5,1,0}, 
            	// Back side
            	{1,1,9, 2,1,9}, 
            	{2,1,8, 4,2,8}, {3,3,8, 3,3,8}, 
            	{4,1,9, 4,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSnowBlock, biomeSnowMeta, biomeSnowBlock, biomeSnowMeta, false);	
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 2}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, {0,1,8, 0}, {0,1,9, 0}, 
	            	{1,1,0, 4}, {1,1,8, 6}, {1,2,9, 0}, 
	            	{2,2,0, 4}, {2,3,8, 0}, {2,2,9, 1}, 
	            	{3,1,9, 3}, 
	            	{4,1,0, 5}, {4,2,9, 0}, 
	            	{5,1,8, 5}, {5,1,9, 1}, 
	            	{6,1,0, 4}, {6,1,1, 3}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,8, 3}, {6,1,9, 0}, 
	            	// Roof
	            	{0,4,0, 2}, {0,4,1, 0}, {0,4,2, 0}, {0,4,3, 0}, {0,4,4, 0}, {0,4,5, 0}, {0,4,6, 0}, {0,4,7, 0}, {0,4,8, 0}, 
	            	{1,6,0, 0}, {1,6,1, 2}, {1,6,5, 2}, {1,6,6, 2}, {1,6,7, 2}, {1,6,8, 2}, 
	            	{2,7,0, 1}, {2,7,1, 4}, {2,7,2, 2}, {2,7,7, 0}, {2,7,8, 0}, 
	            	{3,8,0, 1}, {3,8,1, 0}, 
	            	{4,7,0, 0}, {4,7,1, 1}, {4,7,2, 0}, {4,7,7, 3}, {4,7,8, 1}, 
	            	{5,6,0, 0}, {5,6,1, 0}, {5,6,3, 0}, {5,6,4, 2}, {5,6,7, 1}, {5,6,8, 2}, 
	            	{6,4,0, 0}, {6,4,1, 0}, {6,4,2, 0}, {6,4,3, 0}, {6,4,4, 0}, {6,4,5, 3}, {6,4,6, 1}, {6,4,7, 0}, {6,4,8, 0}, 
	            	// Pavilion
	            	{1,12,2, 0}, {1,12,3, 0}, {1,12,4, 0}, {1,12,5, 0}, {1,12,6, 0}, 
	            	{2,12,2, 0}, {2,13,3, 0}, {2,13,4, 0}, {2,13,5, 0}, {2,12,6, 0}, 
	            	{3,12,2, 0}, {3,13,3, 0}, {3,14,4, 0}, {3,13,5, 0}, {3,12,6, 0}, 
	            	{4,12,2, 0}, {4,13,3, 0}, {4,13,4, 0}, {4,13,5, 0}, {4,12,6, 0}, 
	            	{5,12,2, 0}, {5,12,3, 0}, {5,12,4, 0}, {5,12,5, 0}, {5,12,6, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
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

            	// Villager
            	int u = 3;
            	int v = 2;
            	int w = 6;
            	
            	while (u==4 && (w==3 || w==6))
            	{
            		u = 2 + random.nextInt(3);
            		w = 2 + random.nextInt(5);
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
    
    
    // --- Tool Smith --- //
    
    public static class SnowyToolSmith1 extends StructureVillageVN.VNComponent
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
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 9;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyToolSmith1() {}

        public SnowyToolSmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyToolSmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyToolSmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Roof
            	{0,3,0, 0,4,7}, 
            	{1,5,0, 1,6,7}, 
            	{2,7,0, 2,7,7}, 
            	{3,7,4, 4,7,5}, {4,7,6, 4,7,7}, 
            	{3,8,5, 3,8,7}, 
            	{3,5,0, 3,6,3}, {4,5,3, 5,6,3}, 
            	{5,5,4, 5,6,7}, 
            	{4,3,0, 4,4,2}, {5,3,2, 6,4,2}, {6,3,3, 6,4,7}, 
            	// Floor
            	{2,1,2, 2,1,3}, {2,1,4, 4,1,5}, {4,2,4, 4,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,5,0}, {0,5,1}, {0,5,2}, {0,5,3}, {0,5,4}, {0,5,5}, {0,5,6}, {0,5,7}, 
            	{1,7,0}, {1,7,1}, {1,7,2}, {1,7,3}, {1,7,4}, {1,7,5}, {1,7,6}, {1,7,7}, 
            	{3,7,0}, {3,7,1}, {5,7,3}, {5,7,4}, {5,7,5}, {5,7,6}, {5,7,7}, 
            	{4,5,0}, {6,5,2}, {6,5,3}, {6,5,4}, {6,5,5}, {6,5,6}, {6,5,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{3,7,7},  
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front entry
        		{1,1,0, 0}, {2,1,0, 3}, {3,1,0, 1}, 
        		// Roof
        		{3,7,2, 1}, {3,7,3, 1}, {4,7,3, 3}, 
        		{4,5,1, 1}, {4,5,2, 1}, {5,5,2, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,6,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Lantern (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{4,3,4}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
        	BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 1,4,1}, {2,1,1, 2,1,1}, {2,5,1, 2,6,1}, {3,1,1, 3,4,1}, 
            	// Back wall
            	{2,1,6, 4,3,6}, {5,1,6, 5,4,6}, {1,1,6, 1,4,6}, 
            	{2,5,6, 4,6,6}, 
            	{3,7,6, 3,7,6}, 
            	// Left wall
            	{1,1,2, 1,3,5}, 
            	// Right wall
            	{3,1,2, 3,3,3}, 
            	{4,1,3, 5,3,3}, 
            	{5,1,4, 5,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{4,4,3, 4,4,3}, 
            	// Left wall
            	{1,4,2, 1,4,2}, {1,4,4, 1,4,4}, 
            	// Right wall
            	{3,4,2, 3,4,2}, {5,4,4, 5,4,4}, 
            	// Back wall
            	{3,4,6, 3,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,4,1, 2,4,1}, 
            	// Back wall
            	{2,4,6, 2,4,6}, {4,4,6, 4,4,6}, 
            	// Left wall
            	{1,4,3, 1,4,3}, {1,4,5, 1,4,5}, 
            	// Right wall
            	{3,4,3, 3,4,3}, {5,4,5, 5,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
        	
            
            // Smithing table
        	blockObject = ModObjects.chooseModSmithingTable(this.materialType.woodMeta); Block smithingTableBlock = (Block) blockObject[0]; int smithingTableMeta = (Integer) blockObject[1];
        	for (int[] uvw : new int[][]{
        		{4,2,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, smithingTableBlock, smithingTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{2,2,1, 2, 1, 0}, 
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
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, 
	            	{1,1,7, 0}, 
	            	{2,1,7, 0}, 
	            	{3,1,7, 0}, 
	            	{4,1,1, 0}, {4,1,2, 0}, 
	            	{5,1,0, 0}, {5,1,1, 0}, {5,1,2, 0}, {5,1,7, 0}, 
	            	{6,1,0, 0}, {6,1,1, 0}, {6,1,2, 0}, {6,1,3, 0}, {6,1,4, 0}, {6,1,5, 0}, {6,1,6, 0}, {6,1,7, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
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
            	int u = 2;
            	int v = 2;
            	int w = 5;
            	
            	int s = random.nextInt(6);
            	
            	if (s<=3) {u=2; w=s+2;}
            	else {u=3; w=s;}
            	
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
    
    
    // --- Weapon Smith --- //
    
    public static class SnowyWeaponSmith1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 6;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyWeaponSmith1() {}

        public SnowyWeaponSmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static SnowyWeaponSmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyWeaponSmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	Object[] dioriteBlockObject = ModObjects.chooseModDioriteObject();
        	Block dioriteStairsBlock = ModObjects.chooseModDioriteStairsBlock();
        	Object[] dioriteWallObject = ModObjects.chooseModDioriteWallObject();
        	if (dioriteBlockObject==null || dioriteStairsBlock==null || dioriteWallObject==null)
        	{
            	dioriteBlockObject = new Object[]{Blocks.cobblestone, 0};
            	dioriteStairsBlock = Blocks.stone_stairs;
            	dioriteWallObject = new Object[]{Blocks.cobblestone_wall, 0};
        	}
        	Block dioriteBlock=(Block)dioriteBlockObject[0]; int dioriteMeta=(Integer)dioriteBlockObject[1];
        	Block dioriteWallBlock=(Block)dioriteWallObject[0]; int dioriteWallMeta=(Integer)dioriteWallObject[1];
        	
        	// Diorite block
        	for(int[] uvwuvw : new int[][]{
            	// Entrance
        		{6,1,1, 9,1,2}, 
            	// Basin
        		{6,1,3, 9,2,3}, 
        		{6,3,3, 7,3,3}, 
        		{6,2,4, 6,3,4}, 
        		{6,4,3, 6,4,4}, 
        		{9,2,4, 9,2,4}, 
        		{6,1,4, 9,1,4}, 
        		{5,2,4, 5,5,5}, 
        		{6,1,5, 9,4,5}, 
        		// Under grindstone
        		{2,1,4, 4,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteBlock, dioriteMeta, dioriteBlock, dioriteMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(dioriteBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	// Diorite stairs
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entrance
        		{7,1,0, 3}, {8,1,0, 3}, 
        		// Basin rims
        		{7,4,3, 1}, 
        		{6,5,3, 1}, {6,5,4, 1}, 
        		})
            {
                this.placeBlockAtCurrentPosition(world, dioriteStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(dioriteStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwo, 0, 3), this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4);
            }
        	// Diorite wall
        	for(int[] uvwuvw : new int[][]{
        		{6,1,0, 6,1,0}, {9,1,0, 9,1,0}, 
        		{9,2,0, 9,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], dioriteWallBlock, dioriteWallMeta, dioriteWallBlock, dioriteWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(dioriteWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
        	
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{9,3,0, -1}, 
            	{6,2,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            
        	// Stripped Log (Vertical)
    		BlockMetaPair blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 0, false);
        	Block biomeStrippedLogVerticBlock = blockMetaPair.getBlock(); int biomeStrippedLogVerticMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 5,3,1}, 
            	// Back wall
            	{1,1,6, 8,3,6}, 
            	// Left wall
            	{1,1,2, 1,1,5}, 
            	{1,3,2, 1,3,5}, 
            	{1,5,2, 1,5,5}, 
            	{1,6,3, 1,6,4}, 
            	// Right wall
            	{5,1,2, 5,5,3}, {5,6,3, 5,6,4}, 
            	// Floor
            	{2,1,3, 2,1,3}, {3,1,2, 3,1,2}, {4,1,3, 4,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, biomeStrippedLogVerticBlock, biomeStrippedLogVerticMeta, false);	
            }
            
            
        	// Stripped Log (Across)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 0:1), false);
        	Block biomeStrippedLogHorizAcrossBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAcrossMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,2,2, 1,2,5}, {1,4,2, 1,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, biomeStrippedLogHorizAcrossBlock, biomeStrippedLogHorizAcrossMeta, false);	
            }
            
            
        	// Stripped Log (Along)
        	blockMetaPair = ModObjects.selectStrippedBlockWithOrientation(biomeLogVertBlock, biomeLogVertMeta, this.materialType, 1+(this.coordBaseMode%2==0? 1:0), false);
        	Block biomeStrippedLogHorizAlongBlock = blockMetaPair.getBlock(); int biomeStrippedLogHorizAlongMeta = blockMetaPair.getMeta();
            for(int[] uvwuvw : new int[][]{
            	// Basin
            	{6,5,5, 7,5,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, biomeStrippedLogHorizAlongBlock, biomeStrippedLogHorizAlongMeta, false);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{0,3,0, 6,3,0}, {0,2,0, 0,2,0}, {2,2,0, 2,2,0}, {4,2,0, 4,2,0}, {6,2,0, 6,2,0}, 
            	{0,4,1, 6,5,1}, 
            	{0,6,2, 6,6,2}, 
            	{0,7,3, 6,7,4}, 
            	{0,6,5, 6,6,5}, 
            	{0,5,6, 7,5,6}, {0,4,6, 9,4,6}, 
            	{0,3,7, 9,3,7}, {0,2,7, 0,2,7}, {2,2,7, 2,2,7}, {4,2,7, 4,2,7}, {6,2,7, 6,2,7}, {8,2,7, 8,2,7}, 
            	// Floor
            	{2,1,2, 2,1,2}, {3,1,3, 3,1,3}, {4,1,2, 4,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Wooden slabs (Bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{0,4,0}, {2,4,0}, {4,4,0}, {6,4,0}, 
            	{0,4,7}, {2,4,7}, {4,4,7}, {6,4,7}, {8,4,7}, 
            	{7,6,5}, 
            	{9,5,5}, {9,5,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Wooden slabs (Top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwo : new int[][]{
            	{1,2,0}, {3,2,0}, {5,2,0}, 
            	{1,2,7}, {3,2,7}, {5,2,7}, {7,2,7}, {9,2,7}, 
            	{9,3,6}, 
            	{6,5,2}, {6,6,3}, {6,6,4}, 
            	{0,5,2}, {0,6,3}, {0,6,4}, {0,5,5}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{8,5,5, 1}, {8,5,6, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
            
            // Lantern (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,2}, {3,5,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Grindstones
        	for (int[] uvwoh : new int[][]{
        		// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{8,2,1, 2, 0}, 
        		{3,2,5, 2, 0}, 
        		})
            {
        		// Generate the blockObject here so that we have the correct meta on hand
        		blockObject = ModObjects.chooseModGrindstone(uvwoh[3], this.coordBaseMode, uvwoh[4]==1); Block biomeGrindstoneBlock = (Block)blockObject[0]; int biomeGrindstoneMeta = (Integer)blockObject[1];
            	
        		this.placeBlockAtCurrentPosition(world, biomeGrindstoneBlock, biomeGrindstoneMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 2;
        	int chestV = 2;
        	int chestW = 2;
        	int chestO = 1; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,2,2, 1, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
        	
        	// Lava
            for(int[] uvwuvw : new int[][]{
            	{7,2,4, 8,2,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.lava, 0, Blocks.lava, 0, false);
            }
            
            
            // Iron bars
            for(int[] uvwuvw : new int[][]{
            	{9,3,2, 9,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.iron_bars, 0, Blocks.iron_bars, 0, false);
            }
            
            
            // Snow Layer
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow_layer, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSnowLayerBlock = (Block)blockObject[0];
            if (biomeSnowLayerBlock!=Blocks.air)
            {
	        	for(int[] uvwm : new int[][]{
	            	// Outside ground
	            	{0,1,0, 0}, {0,1,1, 0}, {0,1,2, 0}, {0,1,3, 0}, {0,1,4, 0}, {0,1,5, 0}, {0,1,6, 0}, {0,1,7, 0}, {0,1,8, 0}, 
	            	{1,1,0, 0}, {1,1,7, 0}, {1,1,8, 0}, 
	            	{2,1,0, 0}, {2,1,7, 0}, {2,1,8, 0}, 
	            	{3,1,0, 0}, {3,1,7, 0}, {3,1,8, 0}, 
	            	{4,1,7, 0}, {4,1,8, 0}, 
	            	{5,1,0, 0}, {5,1,7, 0}, {5,1,8, 0}, 
	            	{6,1,7, 0}, {6,1,8, 0}, 
	            	{7,1,7, 0}, {7,1,8, 0}, 
	            	{8,1,7, 0}, {8,1,8, 0}, 
	            	{9,1,6, 0}, {9,1,7, 0}, {9,1,8, 0}, 
	            	})
	            {
	            	this.placeBlockAtCurrentPosition(world, biomeSnowLayerBlock, biomeSnowLayerBlock==Blocks.snow_layer ? uvwm[3] : 0, uvwm[0], uvwm[1], uvwm[2], structureBB); 
	            }
            }
            
    		
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{7, GROUND_LEVEL, -1}, 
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
            	int u = 3;
            	int v = 2;
            	int w = 4;
            	
            	int s = random.nextInt(3+3+4+3+2);
            	
            	if (s<=2) {u=2; w=s+3;}
            	else if (s<=5) {u=3; w=s-1;}
            	else if (s<=9) {u=4; w=s-4;}
            	else if (s<=12) {u=s-4; w=2;}
            	else if (s<=14) {u=s-7; w=1;}
            	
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
    
    public static class SnowyStreetDecor1 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = 3;
    	public static final int STRUCTURE_DEPTH = 7;
    	public static final int STRUCTURE_HEIGHT = 4;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public SnowyStreetDecor1() {}

        public SnowyStreetDecor1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            this.isDecoration = true;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static SnowyStreetDecor1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new SnowyStreetDecor1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            			Reference.snowyDecorWeights,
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
            	
            	// Check surrounding and see if it's air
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
		POST_1_LANTERN, POST_2_LANTERNS, POST_4_LANTERNS, SPRUCE_TREE, SNOW_PILE, ICE_PILE, NOTHING;
	}
    
	/**
	 * Returns a list of blocks and coordinates used to construct a decor piece
	 */
    public static ArrayList<BlueprintData> getRandomSnowyDecorBlueprint(MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random, boolean allowPiles)
	{
    	DecorType decor = (DecorType) FunctionsVN.weightedRandom(
    			new DecorType[] {DecorType.POST_1_LANTERN, DecorType.POST_2_LANTERNS, DecorType.POST_4_LANTERNS, DecorType.SPRUCE_TREE, DecorType.SNOW_PILE, DecorType.ICE_PILE, DecorType.NOTHING},
    			new double[] {
    					4, // Single lantern
    					4, // Second lantern opposite
    					1, // Four lanterns
    					4, // Spruce tree
    					allowPiles ? 4 : 0, // Pile of snow
						allowPiles ? 1 : 0, // Pile of ice
    					9  // Nothing
    					},
    			random);
		
		return getSnowyDecorBlueprint(decor, materialType, disallowModSubs, biome, coordBaseMode, random);
	}
	public static ArrayList<BlueprintData> getSnowyDecorBlueprint(DecorType decorType, MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random)
	{
		ArrayList<BlueprintData> blueprint = new ArrayList<BlueprintData>(); // The blueprint to export
		
		
		// Generate per-material blocks
		
		Object[] blockObject;
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
    	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeLanternMeta = (Integer)blockObject[1];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, materialType, biome, disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (biome!=null && biome.topBlock!=null) {biomeTopBlock=biome.topBlock; biomeTopMeta=0;}
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.snow, 0, materialType, biome, disallowModSubs); Block biomeSnowBlock = (Block)blockObject[0]; int biomeSnowMeta = (Integer)blockObject[1];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.packed_ice, 0, materialType, biome, disallowModSubs); Block biomePackedIceBlock = (Block)blockObject[0]; int biomePackedIceMeta = (Integer)blockObject[1];
    	Object[] blueIceObject = ModObjects.chooseModBlueIceBlock();
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject((Block)blueIceObject[0], (Integer)blueIceObject[1], materialType, biome, disallowModSubs); Block biomeBlueIceBlock = (Block)blockObject[0]; int biomeBlueIceMeta = (Integer)blockObject[1];
		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, materialType, biome, disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
		Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (biome!=null && biome.fillerBlock!=null) {biomeFillerBlock=biome.fillerBlock; biomeFillerMeta=0;}
        
    	// For pile generation
    	List<int[]>[] pileUVWCoords;
    	
    	int lanternX; int lanternZ;
    	
    	int decorOrientation = random.nextInt(4);
    	
        BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, biomeFillerBlock, biomeFillerMeta);
        
    	// Make lantern base
    	switch (decorType)
    	{
    	case POST_4_LANTERNS: // Lateral lanterns
    		lanternX =  decorOrientation==3 ? -1 : decorOrientation==1 ? 1 : 0;
    		lanternZ =  decorOrientation==0 ? -1 : decorOrientation==2 ? 1 : 0;
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 3, lanternZ, biomeFenceBlock, biomeFenceMeta);
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 2, lanternZ, biomeHangingLanternBlock, biomeLanternMeta);
    		
    		lanternX =  decorOrientation==3 ? 1 : decorOrientation==1 ? -1 : 0;
    		lanternZ =  decorOrientation==0 ? 1 : decorOrientation==2 ? -1 : 0;
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 3, lanternZ, biomeFenceBlock, biomeFenceMeta);
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 2, lanternZ, biomeHangingLanternBlock, biomeLanternMeta);
    		
    	case POST_2_LANTERNS: // Second lantern opposite
    		lanternX =  decorOrientation==0 ? -1 : decorOrientation==2 ? 1 : 0;
    		lanternZ =  decorOrientation==3 ? -1 : decorOrientation==1 ? 1 : 0;
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 3, lanternZ, biomeFenceBlock, biomeFenceMeta);
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 2, lanternZ, biomeHangingLanternBlock, biomeLanternMeta);
    		
    	case POST_1_LANTERN: // Single lantern
    		lanternX =  decorOrientation==0 ? 1 : decorOrientation==2 ? -1 : 0;
    		lanternZ =  decorOrientation==3 ? 1 : decorOrientation==1 ? -1 : 0;
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 3, lanternZ, biomeFenceBlock, biomeFenceMeta);
    		BlueprintData.addPlaceBlock(blueprint, lanternX, 2, lanternZ, biomeHangingLanternBlock, biomeLanternMeta);
    		
    		// Base post
    		BlueprintData.addFillWithBlocks(blueprint, 0, 0, 0, 0, 3, 0, biomeFenceBlock, biomeFenceMeta);
    		BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, biomeTopBlock, biomeTopMeta);
    		break;

    	case SPRUCE_TREE: // Spruce tree
    		break;
    	
    	case SNOW_PILE: // Snow pile
    		
    		pileUVWCoords = FunctionsVN.generatePileCoords(random);
    		// Make foundation
    		for (int[] foundationUVWCoord : pileUVWCoords[1])
    		{
    			BlueprintData.addFillBelowTo(blueprint, foundationUVWCoord[0], foundationUVWCoord[1], foundationUVWCoord[2], biomeFillerBlock, biomeFillerMeta);
    		}
    		// Make pile
    		for (int[] pileUVWCoord : pileUVWCoords[0])
    		{
    			BlueprintData.addPlaceBlockAtGroundLevel(blueprint, pileUVWCoord[0], pileUVWCoord[1], pileUVWCoord[2], biomeSnowBlock, biomeSnowMeta, new Block[] {biomeSnowBlock});
    		}
    		
    		break;
        	
    	case ICE_PILE: // Ice pile
    		
    		pileUVWCoords = FunctionsVN.generatePileCoords(random);
    		// Make foundation
    		for (int[] foundationUVWCoord : pileUVWCoords[1])
    		{
    			BlueprintData.addFillBelowTo(blueprint, foundationUVWCoord[0], foundationUVWCoord[1], foundationUVWCoord[2], biomeFillerBlock, biomeFillerMeta);
    		}
    		// Make pile
    		for (int[] pileUVWCoord : pileUVWCoords[0])
    		{
    			boolean useBlueIce = random.nextInt(6)==0;
    			BlueprintData.addPlaceBlockAtGroundLevel(blueprint, pileUVWCoord[0], pileUVWCoord[1], pileUVWCoord[2], useBlueIce ? biomeBlueIceBlock : biomePackedIceBlock, useBlueIce ? biomeBlueIceMeta : biomePackedIceMeta, new Block[] {biomePackedIceBlock, biomeBlueIceBlock});
    		}
    		
    		break;
    		
    	case NOTHING: // Nothing
    		break;
    	}
    	
        
        // Return the decor blueprint
        return blueprint;
	}
}
