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
import astrotibs.villagenames.utility.BlockPos;
import astrotibs.villagenames.utility.CropAndSoilBlockstates;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFlowerPot;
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

public class TaigaStructures
{
	// -------------------- //
    // --- Start Pieces --- //
	// -------------------- //
	
	// --- Simple grass patch with two structures --- //
	
    public static class TaigaMeetingPoint1 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"PPFPPPPPPPF ",
            	"PPPFPFPPFPF ",
            	"PPFPPPPPPPPP",
            	"PFFFPPFPFPFP",
            	"FPFPPFPPPFPP",
            	"PPFFPPPPFPP ",
            	"    PPP     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 3;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public TaigaMeetingPoint1() {}
    	
    	@SuppressWarnings("rawtypes")
		public TaigaMeetingPoint1(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
    		
			// Southward
			if (this.coordBaseMode!=0) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + (this.coordBaseMode%2==1 ? 2 : 4), this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());}
			// Westward
			if (this.coordBaseMode==3) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 4, 1, this.getComponentType());}
			// Northward
			if (this.coordBaseMode==0) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 4, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());}
			// Eastward
			if (this.coordBaseMode!=3) {StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + (this.coordBaseMode%2==0 ? 2 : 4), 3, this.getComponentType());}
			
			
			/*
			 * Attach non-road structures
			 */
			
			// Structure 1, left-hand side, near the bell
			int structureX = this.boundingBox.minX;
			int structureY = this.boundingBox.minY;
			int structureZ = this.boundingBox.minZ;
			int structureHorizIndex = this.coordBaseMode;
			int sideOffset = (3 + random.nextInt(4) - Reference.ROUNDED_AVERAGE_BUILDING_OFFSET_FROM_LEFT_TAIGA);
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
			
			// Structure 2, back side, along the longer side
			sideOffset = (4 + random.nextInt(6) - Reference.ROUNDED_AVERAGE_BUILDING_OFFSET_FROM_LEFT_TAIGA);
			switch(this.coordBaseMode) {
			case 0:
				structureX = this.boundingBox.minX + sideOffset;
				structureZ = this.boundingBox.maxZ + (1);
				structureHorizIndex = 0;
				break;
			case 1:
				structureX = this.boundingBox.minX + (-1);
				structureZ = this.boundingBox.minZ + sideOffset;
				structureHorizIndex = 1;
				break;
			case 2:
				structureX = this.boundingBox.minX + sideOffset;
				structureZ = this.boundingBox.minZ + (-1);
				structureHorizIndex = 2;
				break;
			case 3:
				structureX = this.boundingBox.maxX + (1);
				structureZ = this.boundingBox.minZ + sideOffset;
				structureHorizIndex = 3;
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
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
        	
        	// Single wood platform for the "bell"
        	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, 2, 0, 3, structureBB);
        	if (GeneralConfig.useVillageColors)
        	{
            	Block stainedTerracottaBlock = Blocks.stained_hardened_clay; int concreteMeta = townColor;
            	this.placeBlockAtCurrentPosition(world, stainedTerracottaBlock, concreteMeta, 2, 1, 3, structureBB);
        	}
        	else
        	{
        		this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 2, 1, 3, structureBB);
        	}
        	// Wood trapdoor hatching
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 6 : 4, 1, 1, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, this.coordBaseMode%2==0 ? 7 : 5, 3, 1, 3, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[this.coordBaseMode], 2, 1, 2, structureBB);
        	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[this.coordBaseMode], 2, 1, 4, structureBB);
        	
            // Sign
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 2;
    			int signYBB = 2;
    			int signZBB = 3;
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
                    int bannerXBB = 5;
        			int bannerZBB = 4;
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
	        			{2, 1, 5, -1, 0},
	        			{4, 1, 2, -1, 0},
	        			{9, 1, 4, -1, 0},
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
    
    
    
	// --- Taiga Well --- //
	
	public static class TaigaMeetingPoint2 extends StructureVillageVN.StartVN
    {
        // Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
            	"   PPP   ",
            	" PPPPPPP ",
            	" PFFFFFPF",
            	"PPFFFFFPP",
            	"PPFFFFFPP",
            	"PPFFFFFPP",
            	" PFFFFFP ",
            	" PPPPPPP ",
            	"   PPPF  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	public static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
    	public TaigaMeetingPoint2() {}
    	
    	@SuppressWarnings("rawtypes")
		public TaigaMeetingPoint2(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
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
    		
			// Southward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 3, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
			// Westward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 3, 1, this.getComponentType());
			// Northward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX + 3, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
			// Eastward
			StructureVillageVN.generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 3, 3, this.getComponentType());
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
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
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
        			this.getXWithOffset(8, 1),
        			this.getYWithOffset(GROUND_LEVEL),
        			this.getZWithOffset(8, 1));
        	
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
            	{0, GROUND_LEVEL, 7},
            	{8, GROUND_LEVEL, 0},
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
            			VillageGeneratorConfigHandler.allowTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
        	
        	// Well bottom is dirt with inset mossy cobblestone blocks
        	this.fillWithMetadataBlocks(world, structureBB, 2, 0, 2, 6, 0, 6, biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 3, 0, 3, 5, 0, 5, biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
        	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, new int[] {3, 0, 3, 5, 0, 5});
            
            // Mossify at a higher rate for the well bottom
    		this.mossify_high(world);
            
        	// Well rim
            for(int[] uvwuvw : new int[][]{
            	{2,1,2, 6,2,2},
            	{2,1,3, 2,2,5}, {6,1,3, 6,2,5},
            	{2,1,6, 6,2,6},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw [1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            	
            }
        	
        	// Fill basin with water
        	this.fillWithBlocks(world, structureBB, 3, 1, 3, 5, 2, 5, Blocks.water, Blocks.water, false);
        	
        	// Add fence posts
        	this.fillWithMetadataBlocks(world, structureBB, 2, 3, 2, 6, 5, 6, biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
        	this.fillWithAir(world, structureBB, 2, 3, 3, 6, 4, 5);
        	this.fillWithAir(world, structureBB, 3, 3, 2, 5, 4, 6);
        	this.fillWithAir(world, structureBB, 3, 5, 3, 5, 5, 5);
        	// Add log roof
        	this.fillWithMetadataBlocks(world, structureBB, 3, 6, 2, 5, 6, 6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 2, 5, 2, 2, 5, 6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
        	this.fillWithMetadataBlocks(world, structureBB, 6, 5, 2, 6, 5, 6, biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
        	// Add torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{2, 5, 1, 2},
        		{6, 5, 1, 2},
        		// Banner side
        		{2, 5, 7, 0},
        		{6, 5, 7, 0},
        	})
        	{
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
        	}
        	
            
            // Colored block where bell used to be
            if (GeneralConfig.useVillageColors)
            {
            	int metaBase = ((int)world.getSeed()%4+this.coordBaseMode)%4; // Procedural based on world seed and base mode
            	
            	BlockPos uvw = new BlockPos(4, 5, 4); // Starting position of the block cluster. Use lowest X, Z.
            	int metaCycle = (metaBase+Math.abs(this.getXWithOffset(uvw.getX(), uvw.getZ())%2 - (this.getZWithOffset(uvw.getX(), uvw.getZ())%2)*3) + uvw.getY())%4; // Procedural based on block X, Y, Z 
            	Object[] tryGlazedTerracotta = ModObjects.chooseModGlazedTerracotta(townColor, metaCycle);
            	
            	if (tryGlazedTerracotta != null)
            	{
            		this.placeBlockAtCurrentPosition(world, (Block)tryGlazedTerracotta[0], (Integer)tryGlazedTerracotta[1], uvw.getX(), uvw.getY(), uvw.getZ(), structureBB);
            	}
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.stained_hardened_clay, townColor, 4, 5, 4, structureBB);
            	}
            }
            else
            {
            	this.placeBlockAtCurrentPosition(world, biomePlankBlock, biomePlankMeta, 4, 5, 4, structureBB);
            }
            
            // Signs
            if (GeneralConfig.nameSign)
            {
            	int signXBB = 4;
    			int signYBB = 5;
    			int signZBB = 5;
    			int signZBB2 = 3;
                int signX = this.getXWithOffset(signXBB, signZBB);
                int signX2 = this.getXWithOffset(signXBB, signZBB2);
                int signY = this.getYWithOffset(signYBB);
                int signZ = this.getZWithOffset(signXBB, signZBB);
                int signZ2 = this.getZWithOffset(signXBB, signZBB2);
        		
        		TileEntitySign signContents = StructureVillageVN.generateSignContents(namePrefix, nameRoot, nameSuffix);
        		
    			world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(0, this.coordBaseMode, true), 2); // Facing away from you
    			world.setTileEntity(signX, signY, signZ, signContents);
        		
                // I need to make a duplicate TileEntity because the first one gets consumed when applied to the first sign
        		TileEntitySign signContents2 = new TileEntitySign();
        		for (int i=0; i<4; i++) {signContents2.signText[i] = signContents.signText[i];}
    			
    			world.setBlock(signX2, signY, signZ2, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(2, this.coordBaseMode, true), 2); // Facing toward you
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
        			int bannerYBB = 2;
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
                    
                    // Place a foundation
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
    		else
    		{
				int k = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, this.getXWithOffset(7, 8), this.getZWithOffset(7, 8)) - 1;
				if (k > -1)
				{
					this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, 7, k-1-this.boundingBox.minY, 8, structureBB);
				    this.clearCurrentPositionBlocksUpwards(world, 7, k-this.boundingBox.minY, 8, structureBB);
				}
    		}
    		
    		// Villagers
            if (!this.villagersGenerated)
            {
            	this.villagersGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInTownCenters)
            	{
	        		for (int[] ia : new int[][]{
	        			{7, 2, 1, -1, 0},
	        			{8, 2, 3, -1, 0},
	        			{0, 2, 5, -1, 0},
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
    
    
    // --- Animal Pen --- //
    
    public static class TaigaAnimalPen1 extends StructureVillageVN.VNComponent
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
        		"      F      ",
        };
    	// Here are values to assign to the bounding box
    	private static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	private static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 5;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaAnimalPen1() {}

        public TaigaAnimalPen1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaAnimalPen1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaAnimalPen1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (this.biome!=null && this.biome.fillerBlock!=null) {biomeFillerBlock=this.biome.fillerBlock; biomeFillerMeta=this.biome.field_76754_C!=5169201?this.biome.field_76754_C:0;}
        	
        	// Clear space above
        	this.clearSpaceAbove(world, structureBB, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, GROUND_LEVEL);
            
        	for (int w=0; w < foundationPattern.length; w++) {for (int u=0; u < foundationPattern[0].length(); u++) {
        		
            		if (
            				(foundationPattern[foundationPattern.length-1-w].substring(u, u+1).toUpperCase().equals("F"))
            				|| (world.getBlock(this.getXWithOffset(u, w), this.getYWithOffset(GROUND_LEVEL-1), this.getZWithOffset(u, w))==biomeDirtBlock)
            				)
            		{
            			// If marked with F or if this is biome-style dirt: fill with dirt foundation
            			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB);
                    	// Top with grass
                    	this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, u, GROUND_LEVEL-1, w, structureBB);
            		}
                }
            }
            
        	// Grass
        	for(int[] uvwuvw : new int[][]{
            	{1,0,1, 11,0,6},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);	
            }
        	
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,1,1, 5,1,1}, {7,1,1, 11,1,1},
            	{1,1,6, 11,1,6}, 
            	{1,1,1, 1,1,6}, {11,1,1, 11,1,6}, 
            	// Posts
            	{1,2,1, 1,2,1}, {1,2,6, 1,2,6}, {11,2,1, 11,2,1}, {11,2,6, 11,2,6}, 
            	{5,2,1, 5,3,1}, {7,2,1, 7,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }
            
            
        	// Fence Gate
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence_gate, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceGateBlock = (Block)blockObject[0]; int biomeFenceGateMeta = (Integer)blockObject[1];
        	for(int[] uvw : new int[][]{
            	{6,1,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceGateBlock, StructureVillageVN.getMetadataWithOffset(biomeFenceGateBlock, biomeFenceGateMeta, this.coordBaseMode), uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,3,1, 6,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{6,4,1, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Rim
            	{1,0,0, 5,0,0, 2}, {7,0,0, 11,0,0, 2}, 
            	{1,0,7, 11,0,7, 0}, 
            	{0,0,1, 0,0,6, 3}, 
            	{12,0,1, 12,0,6, 1},
            	// Trough
            	{3,1,3, 4,1,3, 2}, 
            	{2,1,4, 2,1,4, 3}, 
            	{3,1,5, 4,1,5, 0}, 
            	{5,1,4, 5,1,4, 1}, 
            	// Entrance
            	{6,3,0, 6,3,0, 2}, 
            	{6,3,2, 6,3,2, 0}, 
            	
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), false);	
            }
            // Water in the trough
            this.fillWithBlocks(world, structureBB, 3, 1, 4, 4, 1, 4, Blocks.water, Blocks.water, false);
        	
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Roof
        		{6,0,0, 6,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }

            
            // Animals
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{6, 1, 3}, 
	        			{8, 1, 4}, 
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
    
    
    // --- Armorer Station --- //
    
    public static class TaigaArmorer2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"  FPFFP",
        		" PFFFP ",
        		"FFFFFF ",
        		"FPFFFPF",
        		"PFFFFPP",
        		" PPPPF ",
        		"  PPP P",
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
    	
        public TaigaArmorer2() {}

        public TaigaArmorer2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaArmorer2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaArmorer2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{0, 1, 0},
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
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
        	
        	
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	blockObject = ModObjects.chooseModBlastFurnaceBlock(2, this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
        	for (int[] uvw : new int[][]{
        		{3,1,4}
        		})
            {
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
        	
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,1,3, 0,3,3}, 
            	{3,2,4, 3,3,4}, {3,5,4, 3,7,4}, 
            	{6,1,3, 6,3,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	{1,4,2, 5,4,2}, 
            	{0,4,3, 6,4,3}, 
            	{1,4,4, 5,4,4}, 
            	{1,5,3, 5,5,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
        	
        	// Cobblestone
        	for(int[] uvw : new int[][]{
            	{2,0,2}, 
            	{3,0,2}, {3,0,3}, 
            	{4,0,2}, 
            	// Chimney
            	{3,4,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeCobblestoneBlock, biomeCobblestoneMeta, uvw[0], uvw[1], uvw[2], structureBB);
        		this.coordsCobblestone = FunctionsVN.addSingleCoordinate(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,4,1, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{5,1,1}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,1,3, 2,1,3, 3}, {4,1,3, 4,1,3, 3}, 
        		{2,1,4, 2,1,4, 0}, {4,1,4, 4,1,4, 1}, 
        		{2,1,5, 4,1,5, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,1,4, 1}, 
            	{2,1,6, 1}, 
            	{5,1,6, 0}, 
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
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 2+random.nextInt(3);
            	int v = 1;
            	int w = 0+random.nextInt(3);
            	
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
    
    
    // --- Armorer House --- //
    
    public static class TaigaArmorerHouse1 extends StructureVillageVN.VNComponent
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
        		" F P  F",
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
    	
        public TaigaArmorerHouse1() {}

        public TaigaArmorerHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaArmorerHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaArmorerHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{3,0,2, 4,0,2}, 
            	{3,0,7, 4,0,7}, 
            	{2,0,2, 2,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,1,1, 1,2,8}, 
            	// Right wall
            	{5,1,1, 5,2,8}, 
            	// Front wall
            	{2,1,1, 2,3,1}, {3,3,1, 3,4,1}, {4,1,1, 4,3,1}, 
            	// Back wall
            	{2,1,8, 2,3,8}, {3,1,8, 3,1,8}, {3,3,8, 3,4,8}, {4,1,8, 4,3,8}, 
            	// Front entrance
            	{3,0,1, 3,0,1}, 
            	// Floor
            	{3,0,3, 3,0,6}, 
            	// Furnace
            	{4,1,3, 4,1,3}, {4,1,6, 4,1,6}, {4,2,4, 4,3,5}, {4,4,5, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Blast Furnace - this is a TileEntity and needs to have its meta assigned manually
        	for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
        		{4,1,4, 3}, 
        		{4,1,5, 3}, 
        		})
            {
        		blockObject = ModObjects.chooseModBlastFurnaceBlock(uvw[3], this.coordBaseMode); Block blastFurnaceBlock = (Block) blockObject[0]; int blastFurnaceMeta = (Integer) blockObject[1];
                this.placeBlockAtCurrentPosition(world, blastFurnaceBlock, 0, uvw[0], uvw[1], uvw[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvw[0], uvw[2]), this.getYWithOffset(uvw[1]), this.getZWithOffset(uvw[0], uvw[2]), blastFurnaceMeta, 2);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,5,5, 4,6,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,2,0, 0,2,9}, 
            	{1,3,0, 1,3,9}, 
            	{2,4,0, 2,4,9}, 
            	{3,5,0, 3,5,9}, 
            	{4,4,0, 4,4,9}, 
            	{5,3,0, 5,3,9}, 
            	{6,2,0, 6,2,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,3,0, 2}, {3,3,2, 0}, 
            	{3,3,7, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{4,2,3, 4,2,3, 3}, 
        		{4,2,6, 4,2,6, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Trapdoor (Top Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,9, 2,2,9, 0}, 
            	{4,2,9, 4,2,9, 0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, true), false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{3, 2, 8},  
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 2, 1, 0},  
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{1, 1, 0}, 
        		{6, 1, 0}, 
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
            	int u = 2+random.nextInt(2);
            	int v = 1;
            	int w = 2+random.nextInt(6);
            	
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
    
    
    // --- Butcher Shop --- //
    
    public static class TaigaButcherShop1 extends StructureVillageVN.VNComponent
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
    	
        public TaigaButcherShop1() {}

        public TaigaButcherShop1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaButcherShop1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaButcherShop1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Chimney
            	{5,3,6, 5,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{5,5,6}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Front steps
            	{2,1,1, 4,1,1}, 
            	// Front wall
            	{1,1,2, 5,1,2}, {1,2,2, 2,3,2}, {4,2,2, 5,3,2}, {1,4,2, 5,4,2}, {2,5,2, 4,5,2}, {3,6,2, 3,6,2}, 
            	// Back wall, left side
            	{1,1,7, 5,2,7}, {1,3,7, 2,3,7}, {4,3,7, 5,3,7}, {1,4,7, 5,4,7}, 
            	// Far right wall
            	{9,1,4, 9,4,7}, {9,5,5, 9,5,6}, 
            	// Floor under barrel
            	{2,1,6, 2,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Grass
            for(int[] uvwuvw : new int[][]{
            	{6,1,1, 9,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);	
            }
        	
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{6,2,1, 6,2,2}, 
            	{7,2,1, 9,2,1}, 
            	{9,2,2, 9,2,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);	
            }

            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{3,5,1, 2}, 
            	{3,4,3, 0}, {3,4,6, 2}, 
            	// Back area
            	{8,4,6, 3}, {8,4,5, 3}, 
            	// Yard
            	{9,3,2, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,1,2, 1,2,6}, {1,3,2, 1,3,4}, {1,4,2, 1,4,6}, {1,5,5, 1,5,6}, 
            	// Middle right wall
            	{5,1,3, 5,4,4}, 
            	// Back wall, right side
            	{6,1,7, 9,2,7}, {6,3,7, 6,3,7}, {8,3,7, 9,3,7}, {6,4,7, 9,4,7}, 
            	// Wall to the yard
            	{6,1,4, 6,4,4}, {7,1,4, 7,1,4}, {7,4,4, 7,4,4}, {8,1,4, 8,4,4}, 
            	// Ceiling
            	{5,5,5, 8,5,5}, {6,5,6, 8,5,6}, 
            	// Chimney
            	{5,6,5, 6,6,5}, {4,6,6, 4,6,6}, {6,6,6, 6,6,6}, {5,6,7, 5,6,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	// Left roof
            	{0,4,1, 0,4,2}, 
            	{1,5,1, 1,5,4}, 
            	{2,6,1, 2,6,4}, 
            	{3,7,1, 3,7,4}, 
            	{4,6,1, 4,6,4}, 
            	{5,5,1, 5,5,4}, 
            	{6,4,1, 6,4,3}, 
            	// Back roof
            	{0,4,8, 10,4,8}, 
            	{0,5,7, 10,5,7}, 
            	{0,6,6, 3,6,6}, {6,6,6, 10,6,6}, 
            	{0,6,5, 4,6,5}, {7,6,5, 10,6,5},
            	{0,5,4, 0,5,4}, {6,5,4, 10,5,4}, 
            	{7,4,3, 10,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left roof
            	{0,4,1, 0,4,3}, 
            	{1,5,1, 1,5,4}, 
            	{2,6,1, 2,6,4}, 
            	{3,7,1, 3,7,4}, 
            	{4,6,1, 4,6,4}, 
            	{5,5,1, 5,5,4}, 
            	{6,4,1, 6,4,3}, 
            	// Sub roof
            	{3,6,3, 3,6,3}, 
            	{2,5,3, 4,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,6,3, 3,6,3}, 
            	// Interior floor
            	{2,1,3, 2,1,5}, {3,1,3, 4,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Smooth Stone Double Slab
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{7,1,6}, 
            	{8,2,6}, {8,2,5}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.double_stone_slab, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Smooth Stone Slab upper
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{5,1,5}, {6,1,5}, {7,1,5}, {8,1,5}, 
            	{5,1,6}, {6,1,6}, {8,1,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 8, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Smoker
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,2,6, 2}
            	})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Cobblestone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Walkway
        		{2,1,0, 4,1,0, 3}, 
        		// Roof
        		{4,7,5, 6,7,5, 3}, 
        		{4,7,7, 6,7,7, 2}, 
        		{4,7,6, 4,7,6, 0}, 
        		{6,7,6, 6,7,6, 1}, 
        		{4,6,7, 4,6,7, 4}, 
        		{6,6,7, 6,6,7, 5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Trapdoor (Bottom Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Yard frame
            	{6,1,0, 9,1,0, 2}, 
            	{5,1,1, 5,1,1, 3}, 
            	{10,1,1, 10,1,3, 1},
            	// Barrel
            	{2,2,5, 2,2,5, 2}, {3,2,6, 3,2,6, 1},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), false);	
            }
            // Water in the trough
            this.placeBlockAtCurrentPosition(world, Blocks.water, 0, 2, 2, 6, structureBB);
            
            
            // Trapdoor (Top Vertical)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{0,3,4, 0,3,4, 3}, {0,3,7, 0,3,7, 3}, 
            	{2,3,8, 2,3,8, 0}, {4,3,8, 4,3,8, 0}, {6,3,8, 6,3,8, 0}, {8,3,8, 8,3,8, 0}, 
            	// Chimney
            	{5,4,5, 5,4,5, 2}, {6,4,6, 6,4,6, 1}, {4,4,6, 4,4,6, 3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, true), false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		{1, 3, 5}, {1, 3, 6}, 
        		{3, 3, 7}, {7, 3, 7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,2, 2, 1, 1}, 
            	{7,2,4, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{1, 1, 0}, 
        		{0, 1, 6}, 
        		{4, 1, 8}, {5, 1, 8}, 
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,1,3, 1}, 
            	{1,1,1, 1}, 
            	{5,1,0, 1}, 
            	{10,1,4, 1}, 
            	{10,1,5, 0}, 
            	{10,1,6, 1}, 
            	{3,1,8, 0}, 
            	{8,1,8, 0}, 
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
            	
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	            	// Animals
	            	for (int[] uvw : new int[][]{
	        			{7, 2, 2},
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
            	int u = 2+random.nextInt(6);
            	int v = 2;
            	int w = 5;
            	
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
    
    public static class TaigaCartographerHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"  FPF  ",
        		"  FPF  ",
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
    	
        public TaigaCartographerHouse1() {}

        public TaigaCartographerHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaCartographerHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaCartographerHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{6, 1, 0},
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
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
            
            
            // Cobblestone: everything but the front wall
            for(int[] uvwuvw : new int[][]{
            	// Under front door
            	{3,0,2, 3,0,2}, 
            	// Left
            	{1,1,2, 1,1,6}, {1,2,2, 1,2,3}, {1,2,5, 1,2,6}, {1,3,2, 1,3,6}, 
            	// Right wall
            	{5,1,2, 5,1,6}, {5,2,2, 5,2,3}, {5,2,5, 5,2,6}, {5,3,2, 5,3,6}, 
            	// Floor
            	{2,0,3, 4,0,5}, 
            	// Back wall
            	{2,1,6, 4,1,6}, {2,2,6, 2,2,6}, {4,2,6, 4,2,6}, {2,3,6, 4,3,6}, 
            	// Ceiling
            	{2,3,3, 4,3,4}, {2,3,5, 3,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{2,1,0, 2,1,0}, 
            	{4,1,0, 4,1,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,4,2, 1,6,2}, 
            	{1,4,4, 1,4,4}, {1,6,4, 1,6,4}, 
            	{1,4,6, 1,6,6}, 
            	// Right wall
            	{5,4,2, 5,6,2}, 
            	{5,4,4, 5,4,4}, {5,6,4, 5,6,4}, 
            	{5,4,6, 5,6,6}, 
            	// Front wall
            	{3,4,2, 3,4,2}, {3,6,2, 3,6,2}, {3,8,2, 3,8,2}, 
            	// Back wall
            	{3,4,6, 3,4,6}, {3,6,6, 3,8,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Vertical), part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,4,3, 1,6,3}, {1,4,5, 1,6,5}, 
            	// Right wall
            	{5,4,3, 5,6,3}, {5,4,5, 5,6,5}, 
            	// Back wall
            	{2,4,6, 2,7,6}, {4,4,6, 4,7,6}, 
            	// Front wall, 2nd floor
            	{2,4,2, 2,7,2}, {4,4,2, 4,7,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }

            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front posts
            	{2,2,0, -1}, {4,2,0, -1}, 
            	// Front wall
            	{3,8,1, 2}, 
            	// First floor
            	{2,2,3, 1}, {4,2,3, 3}, 
            	// Second floor
            	{3,6,3, 0}, {3,6,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Vertical), part 2
            for(int[] uvwuvw : new int[][]{
            	// Front columns
            	{2,1,1, 2,7,1}, {4,1,1, 4,7,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{0,6,0, 0,6,7}, 
            	{1,7,0, 1,7,7}, 
            	{2,8,0, 2,8,7}, 
            	{3,9,0, 3,9,7}, 
            	{4,8,0, 4,8,7}, 
            	{5,7,0, 5,7,7},
            	{6,6,0, 6,6,7},  
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Cobblestone, front wall
            for(int[] uvwuvw : new int[][]{
            	{2,1,2, 2,3,2}, {3,3,2, 3,3,2}, {4,1,2, 4,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{2,4,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chairs
        		{2,4,3, 2,4,3, 1}, {2,4,5, 2,4,5, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Front planter
            	{3,4,0, 3,4,0, 2}, 
            	//
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), false);	
            }
            
            
            // Trapdoor (Top Upright)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{0,2,3, 0,2,3, 3}, {0,2,5, 0,2,5, 3}, 
            	{6,2,3, 6,2,3, 1}, {6,2,5, 6,2,5, 1}, 
            	{2,2,7, 2,2,7, 0}, {4,2,7, 4,2,7, 0}, 
            	//
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, true), false);	
            }
            
            
            // Trapdoor (Top Horizontal)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{3,3,1, 3,3,1, 2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, false), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, true, false), false);	
            }
            
            
            // Trapdoor (Bottom Horizontal)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{2,5,4, 2,5,4, 1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, false), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, false), false);	
            }
            
            
            // Windows
        	for (int[] uvw : new int[][]{
        		// Right wall
        		{1, 2, 4}, {1, 5, 4}, 
        		// Left wall
        		{5, 2, 4}, {5, 5, 4}, 
        		// Back wall
        		{3, 2, 6}, {3, 5, 6}, 
        		// Front wall
        		{3, 5, 2}, {3, 7, 2}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
        	// Cartography Table
        	blockObject = ModObjects.chooseModCartographyTable(this.materialType.woodMeta); Block cartographyTableBlock = (Block) blockObject[0]; int cartographyTableMeta = (Integer) blockObject[1];
            for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{2,1,5}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, cartographyTableBlock, cartographyTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{4,2,5, 4,3,5, 2},  
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 4;
        	int chestV = 4;
        	int chestW = 3;
        	int chestO = 0;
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
            
            
            // Planter grass
            this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, 3,4,1, structureBB);
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{3, 5, 1}, 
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
            	int u = 2;
            	int v = 1;
            	int w = 5;
            	
            	while (u==2 && w==5)
            	{
                	u = 2+random.nextInt(3);
                	w = 3+random.nextInt(3);
            	}
            	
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
    
    public static class TaigaFisherCottage1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		" FFFFFFFFF",
        		" FFFFFFFFF",
        		"FFFFFFFFFF",
        		"FFFFFFFFFF",
        		" FFFFFFFFF",
        		"FFFFFFFFFF",
        		"F FFFFFFFF",
        		"  FFFFFFFF",
        		"F FFFFF   ",
        		" FFFFFFF  ",
        		" FFFP F   ",
        		"    PFF   ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 2; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 1;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaFisherCottage1() {}

        public TaigaFisherCottage1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaFisherCottage1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaFisherCottage1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{9, 2, 0},
            	{0, 2, 11},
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
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 2,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Under front door
            	{4,1,2, 4,1,2}, 
            	// Front wall
            	{3,2,2, 3,5,2}, {4,1,2, 4,1,2}, {4,4,2, 4,4,2}, {4,6,2, 4,6,2}, {5,2,2, 5,5,2}, 
            	// Back wall
            	{3,1,6, 3,5,6}, {4,1,6, 4,1,6}, {4,4,6, 4,6,6}, {5,1,6, 5,5,6}, 
            	// Floor
            	{3,1,3, 5,1,3}, {3,1,5, 5,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);

            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{3,3,1, 2}, {5,3,1, 2}, 
            	// Back wall
            	{3,3,7, 0}, {5,3,7, 0}, 
            	// Interior
            	{3,3,3, 0}, {5,3,3, 0}, {4,5,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{2,2,3, 2,4,5}, 
            	// Right wall
            	{6,2,3, 6,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,1,4, 5,1,4}, 
            	{4,1,7, 4,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front beams
            	{2,2,1, 2,4,1}, {6,2,1, 6,4,1}, 
            	// Left beams
            	{1,2,2, 1,3,2}, {1,1,6, 1,3,6}, 
            	// Right beams
            	{7,2,2, 7,3,2}, {7,1,6, 7,3,6}, 
            	// Back beams
            	{2,1,7, 2,4,7}, {6,1,7, 6,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{1,4,0, 1,4,8}, 
            	{2,5,0, 2,5,8}, 
            	{3,6,0, 3,6,8}, 
            	{4,7,0, 4,7,8}, 
            	{5,6,0, 5,6,8}, 
            	{6,5,0, 6,5,8}, 
            	{7,4,0, 7,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{3,5,7, 5,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvw : new int[][]{
            	{4,5,2}, 
            	{3,2,5}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Interior basin
            	{4,2,3, 4,2,5, 3}, 
            	// Back railing
            	{3,2,7, 3,2,7, 3}, {5,2,7, 5,2,7, 1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, true), false);	
            }
            
            
            // Trapdoor (Bottom Horizontal)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{3,3,5, 3,3,5, 1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, false), biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[6], this.coordBaseMode, false, false), false);	
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,2,2, 2, 1, 0}, 
            	{4,2,6, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
            
            // Grass or dirt placed one block below surface.
            // This way, the surface block can be air, but if it is, the block below it will not be.
            for(int[] uvwb : new int[][]{
            	{0,1,0, 1}, {0,1,1, 1}, {0,1,2, 1}, {0,1,4, 1}, {0,1,7, 1}, {0,1,10, 1}, 
            	{1,1,0, 1}, {1,1,3, 1}, {1,1,4, 0}, {1,1,5, 0}, 
            	{2,1,0, 1}, 
            	{3,1,0, 1}, 
            	{5,1,1, 1}, 
            	{7,1,0, 1}, {7,1,1, 1}, {7,1,3, 1}, 
            	{8,1,0, 1}, {8,1,1, 1}, {8,1,2, 1}, {8,1,3, 1}, 
            	{9,1,1, 1}, {9,1,2, 1}, {9,1,3, 1}, 
            	})
            {
            	//this.placeBlockAtCurrentPosition(world, Blocks.air, 0, uvwb[0], uvwb[1], uvwb[2], structureBB);
            	this.placeBlockAtCurrentPosition(world, uvwb[0]==0?biomeDirtBlock:biomeGrassBlock, 0, uvwb[0], uvwb[1]-1, uvwb[2], structureBB);
            }
            
            
            // Dirt
            for(int[] uvwuvw : new int[][]{
            	{1,1,2, 3,1,2}, 
            	{1,1,6, 1,1,6}, 
            	{2,1,1, 2,1,1}, 
            	{2,1,2, 2,1,6}, {6,1,2, 6,1,6}, 
            	{1,0,4, 1,0,6}, 
            	// Pond bottom
            	{1,0,7, 3,0,9}, {1,0,10, 2,0,10}, {5,0,7, 5,0,7}, 
            	{7,1,10, 8,1,10}, {9,1,7, 9,1,7}, 
            	{6,1,1, 6,1,1}, 
            	{5,1,2, 7,1,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeDirtBlock, biomeDirtMeta, biomeDirtBlock, biomeDirtMeta, false);	
            }
            
            
            // Foundation
            // Sand
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.sand, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeSandBlock = (Block)blockObject[0]; int biomeSandMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,0,11, 5,0,11}, 
            	{7,0,7, 7,0,7}, 
            	{9,0,5, 9,0,10}, {8,0,5, 8,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeSandBlock, biomeSandMeta, biomeSandBlock, biomeSandMeta, false);	
            }
            // Gravel
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.gravel, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeGravelBlock = (Block)blockObject[0]; int biomeGravelMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{3,0,10, 3,0,10}, 
            	{4,0,8, 8,0,10}, 
            	{6,0,11, 8,0,11}, {9,0,10, 9,0,10}, {6,0,7, 6,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeGravelBlock, biomeGravelMeta, biomeGravelBlock, biomeGravelMeta, false);	
            }
            // Clay
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.clay, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeClayBlock = (Block)blockObject[0]; int biomeClayMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{5,0,5, 5,0,5}, {6,0,4, 6,0,5}, {7,0,3, 7,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeClayBlock, biomeClayMeta, biomeClayBlock, biomeClayMeta, false);	
            }
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{3, 2, 1}, 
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,2,3, 0},
            	{0,2,5, 1}, 
            	{1,2,10, 1}, 
            	{1,2,1, 1}, 
            	{6,2,0, 1}, 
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
        	
        	
        	// Barrels
    		Block barrelBlock = ModObjects.chooseModBarrelBlock();
    		boolean isChestType=(barrelBlock==null);
    		for (int[] uvwoo : new int[][]{
    			// u, v, w, orientationIfChest, orientationIfUTDBarrel
    			// orientationIfChest:  0=foreward (away from you),  1=rightward,  2=backward (toward you),  3=leftward
    			// orientationIfUTDBarrel: -1=vertical,  0=forward,  1=rightward,  2=backward (toward you),  3=leftward
            	
    			// Exterior
    			{8,2,10, 3,-1}, {9,2,7, 0,-1}, 
            })
            {
    			// Set the barrel, or a chest if it's not supported
    			if (isChestType) {barrelBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];}
    			this.placeBlockAtCurrentPosition(world, barrelBlock, 0, uvwoo[0], uvwoo[1], uvwoo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwoo[0], uvwoo[2]), this.getYWithOffset(uvwoo[1]), this.getZWithOffset(uvwoo[0], uvwoo[2]), isChestType?StructureVillageVN.chooseFurnaceMeta(uvwoo[3], this.coordBaseMode):StructureVillageVN.chooseFurnaceMeta(uvwoo[4], this.coordBaseMode), 2);
            }
            
            
            // Water
            for(int[] uvwuvw : new int[][]{
            	// Interior
            	{5,2,3, 5,2,5}, 
            	// Back pond
            	{1,1,8, 3,1,9}, 
            	{3,1,7, 3,1,7}, 
            	{2,1,10, 6,1,10}, 
            	{5,1,8, 7,1,9}, 
            	{5,1,7, 5,1,7}, 
            	{7,1,7, 7,1,7}, 
            	{7,1,5, 7,1,5}, 
            	{8,1,5, 8,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.water, 0, Blocks.water, 0, false);	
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
            	int w = 2+random.nextInt(8);
            	
            	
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
    
    public static class TaigaFletcherHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"           ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		"    FFF    ",
        		"    FFF    ",
        		"    FFF    ",
        		"   FFFFF   ",
        		"    FFF    ",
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
    	
        public TaigaFletcherHouse1() {}

        public TaigaFletcherHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaFletcherHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaFletcherHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{4,0,3, 4,3,3}, {5,0,3, 5,0,3}, {5,3,3, 5,4,3}, {6,0,3, 6,3,3}, 
            	// Left wall
            	{1,0,5, 1,3,8}, {1,4,6, 1,4,7}, 
            	// Right wall
            	{9,0,5, 9,3,8}, {9,4,6, 9,4,7}, 
            	// Back wall
            	{2,0,8, 8,1,8}, {2,2,8, 2,2,8}, {4,2,8, 4,2,8}, {6,2,8, 6,2,8}, {8,2,8, 8,2,8}, {2,3,8, 8,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{4,2,2, 2}, {6,2,2, 2}, 
            	// Over front door
            	{5,3,4, 0}, 
            	// Back wall
            	{3,3,7, 2}, {7,3,7, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left wing
            	{2,0,5, 3,1,5}, {3,2,5, 3,2,5}, {2,3,5, 3,3,5}, {4,0,4, 4,3,4}, 
            	// Right wing
            	{7,0,5, 8,1,5}, {7,2,5, 7,2,5}, {7,3,5, 8,3,5}, {6,0,4, 6,3,4}, 
            	// Above entryway
            	{5,4,4, 5,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{4,0,5, 4,0,5}, {2,0,6, 3,0,7}, 
            	{6,0,5, 6,0,5}, {7,0,6, 8,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{3,3,2, 3,3,4}, 
            	{4,4,2, 4,4,4}, 
            	{5,5,2, 5,5,5}, 
            	{6,4,2, 6,4,4}, 
            	{7,3,2, 7,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{0,3,4, 2,3,4}, {8,3,4, 10,3,4}, 
            	{0,4,5, 10,4,5}, 
            	{0,5,6, 10,5,6}, 
            	{0,5,7, 10,5,7}, 
            	{0,4,8, 10,4,8}, 
            	{0,3,9, 10,3,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Ceiling
            	{5,0,4, 5,0,5}, {4,0,6, 6,0,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,1,6, 1}, {2,1,7, 1}, 
        		{8,1,6, 0}, {8,1,7, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Walkway
        		{5,0,2, 5,0,2, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Planter grass
            for (int[] uvw : new int[][]{
        		{3, 0, 1}, 
        		{7, 0, 1}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.grass, 0, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		{4, 1, 7}, 
        		{6, 1, 7}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
            
            // Carpet
            for (int[] uvwuvw : new int[][]{
        		{4,2,7, 4,2,7}, 
        		{6,2,7, 6,2,7}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, GeneralConfig.useVillageColors ? this.townColor : 10, Blocks.carpet, GeneralConfig.useVillageColors ? this.townColor : 10, false); // 10 is purple
            }
            
            
            // Fletching Table
        	blockObject = ModObjects.chooseModFletchingTable(this.materialType.woodMeta); Block fletchingTableBlock = (Block) blockObject[0]; int fletchingTableMeta = (Integer) blockObject[1];
        	this.placeBlockAtCurrentPosition(world, fletchingTableBlock, fletchingTableMeta, 5, 1, 7, structureBB);
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Left wing
        		{2, 2, 5}, 
        		// Right wing
        		{8, 2, 5}, 
        		// Back wall
        		{3, 2, 8}, {5, 2, 8}, {7, 2, 8}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Left planter
            	{3,0,0, 2}, {4,0,1, 1}, {3,0,2, 0}, {2,0,1, 3}, 
            	// Right planter
            	{7,0,0, 2}, {8,0,1, 1}, {7,0,2, 0}, {6,0,1, 3}, 
            	// Left wing
            	{1,2,4, 2}, {3,2,4, 2}, 
            	// Right wing
            	{7,2,4, 2}, {9,2,4, 2}, 
            	// Back wall
            	{2,2,9, 0}, {4,2,9, 0}, {6,2,9, 0}, {8,2,9, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{3, 1, 1}, 
        		{7, 1, 1}, 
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
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,1,3, 2, 1, 1}, 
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
            int chestU = 4;
        	int chestV = 1;
        	int chestW = 5;
        	int chestO = 0; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_FLETCHER);
				// Only add loot if the chest hasn't had loot added before
				if (FunctionsVN.isIInventoryEmpty((IInventory) te) && chestGenHook.getItems(random).length > 0)
				{
					WeightedRandomChestContent.generateChestContents(random, chestGenHook.getItems(random), (IInventory)te, chestGenHook.getCount(random));
				}
        	}
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3+random.nextInt(5);
            	int v = 1;
            	int w = 6;
            	
            	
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
    
    public static class TaigaLargeFarm1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"  F   P   ",
        		" FFFFFPFFF",
        		"F  FFPPFF ",
        		"  FFFPFFF ",
        		" FFFFPFFF ",
        		" FFFPPFFFF",
        		" FFFPPFF  ",
        		" FFFPFFF  ",
        		" FFPPFFFF ",
        		"   PF  F  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 7;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 2;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaLargeFarm1() {}

        public TaigaLargeFarm1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaLargeFarm1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaLargeFarm1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{8,1,1, 8,3,1}, 
            	{2,1,8, 2,3,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{8,4,1, -1}, {2,4,8, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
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
            	{8,1,6, 7}, {8,1,7, 5}, {8,1,8, 7}, 
            	{7,1,2, 3}, {7,1,3, 5}, {7,1,4, 7}, {7,1,5, 3}, {7,1,7, 7}, 
            	{6,1,1, 1}, {6,1,3, 7}, {6,1,4, 3}, {6,1,6, 4}, 
            	{5,1,1, 7}, {5,1,2, 7}, {5,1,8, 7}, 
            	{4,1,5, 7}, {4,1,6, 7}, {4,1,7, 7}, {4,1,8, 7}, 
            	{3,1,3, 1}, {3,1,5, 6}, {3,1,7, 5}, 
            	{2,1,1, 7}, {2,1,2, 5}, {2,1,4, 7}, {2,1,5, 5}, {2,1,6, 4}, 
            	{1,1,2, 4}, {1,1,3, 7}, {1,1,4, 5}, {1,1,5, 7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, uvwm[0], uvwm[1], uvwm[2], structureBB); 
            	CropAndSoilBlockstates cropstate = StructureVillageVN.chooseRandomCrop(this.villageType, uvwm[3], cropRandomFromXYZ);
                // If this crop must be planted on something other than farmland, place it now
                if (cropstate.getSoilBlock() != null) {this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), 0, uvwm[0], uvwm[1], uvwm[2], structureBB);}
                // Place the crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvwm[0], uvwm[1]+1, uvwm[2], structureBB);
            }
            
            
            // Pumpkin with dirt underneath
            for(int[] uvw : new int[][]{
            	{1,2,1}, 
            	{4,1,0}, 
            	{7,1,0}, 
            	{9,1,4}, 
            	{7,2,8}, 
            	{2,1,9}, 
            	{0,1,7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.pumpkin, random.nextInt(3), uvw[0], uvw[1], uvw[2], structureBB); // Random pumpkin orientation
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1]-1, uvw[2], structureBB); 
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, place a pumpkin instead.
            Block compostBin = ModObjects.chooseModComposterBlock();
            for(int[] uvw : new int[][]{
            	{3,1,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
            	if (compostBin != null)
                {
                	this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.pumpkin, random.nextInt(3), uvw[0], uvw[1], uvw[2], structureBB);
            	}
            }
            
            
            // Dirt
            for(int[] uvw : new int[][]{
            	{3,0,2}, 
            	{3,0,6}, 
            	{6,0,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{2,1,3}, 
            	{3,1,6}, 
            	{7,1,6}, 
            	{6,1,2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Walkway
        		{3,1,4, 3,1,4, 1}, 
        		{6,1,5, 6,1,5, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Back facing
            	{1,1,0, 2}, {2,1,0, 2}, {5,1,0, 2}, {6,1,0, 2},
            	// Right facing
            	{7,1,1, 1}, {8,1,2, 1}, {8,1,3, 1}, {8,1,4, 1}, {8,1,5, 1}, {9,1,6, 1}, {9,1,7, 1}, {9,1,8, 1}, 
            	// Forward facing
            	{8,1,9, 0}, {7,1,9, 0}, {5,1,9, 0}, {4,1,9, 0}, 
            	// Left facing
            	{0,1,1, 3}, {0,1,2, 3}, {0,1,3, 3}, {0,1,4, 3}, {0,1,5, 3}, {1,1,6, 3}, {2,1,7, 3}, {3,1,8, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Villager
            	int u = 4;
            	int v = 1;
            	int w = 4;
            	
            	int s = random.nextInt(12);
            	
            	if (s==0) {u=3; w=1;}
            	else if (s<=4) {u=4; w=s;}
            	else if (s<=9) {u=5; w=s-2;}
            	else if (s<=11) {u=6; w=s-3;}
            	
            	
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
    
        
    // --- Medium Farm --- //
    
    public static class TaigaLargeFarm2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		" FF  F  ",
        		"FFFFFFF ",
        		" FFFFF F",
        		" FFFFF  ",
        		"PPFFFF  ",
        		"FPPFFF F",
        		"FFPPFF  ",
        		"F FPPPPP",
        		"   PFFF ",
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
    	
        public TaigaLargeFarm2() {}

        public TaigaLargeFarm2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaLargeFarm2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaLargeFarm2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{7, 1, 2},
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
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{6,1,0, 6,2,0}, 
            	{1,1,2, 1,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{6,3,0, -1}, {1,3,2, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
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
            	{5,1,2, 0}, {5,1,3, 0}, {5,1,4, 7}, {5,1,5, 7},
            	{4,1,2, 7}, {4,1,4, 7}, {4,1,5, 7}, {4,1,6, 0},
            	{3,1,3, 7}, {3,1,4, 0}, {3,1,5, 1}, {3,1,7, 7},
            	{2,1,5, 7}, {2,1,6, 7}, {2,1,7, 3},
            	{1,1,5, 7}, {1,1,6, 7}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, uvwm[0], uvwm[1], uvwm[2], structureBB); 
            	CropAndSoilBlockstates cropstate = StructureVillageVN.chooseRandomCrop(this.villageType, uvwm[3], cropRandomFromXYZ);
                // If this crop must be planted on something other than farmland, place it now
                if (cropstate.getSoilBlock() != null) {this.placeBlockAtCurrentPosition(world, cropstate.getSoilBlock(), 0, uvwm[0], uvwm[1], uvwm[2], structureBB);}
                // Place the crop
                this.placeBlockAtCurrentPosition(world, cropstate.getCropBlock(), cropstate.getCropMeta(), uvwm[0], uvwm[1]+1, uvwm[2], structureBB);
            }
            
            
            // Pumpkin with dirt underneath
            for(int[] uvw : new int[][]{
            	
            	{0,1,3}, 
            	{0,1,7},
            	{2,1,1},
            	{5,1,8},
            	{7,1,6},
            	
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.pumpkin, random.nextInt(3), uvw[0], uvw[1], uvw[2], structureBB); // Random pumpkin orientation
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1]-1, uvw[2], structureBB); 
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, place a pumpkin instead.
            Block compostBin = ModObjects.chooseModComposterBlock();
            for(int[] uvw : new int[][]{
            	{5,1,0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
            	if (compostBin != null)
                {
                	this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.pumpkin, random.nextInt(3), uvw[0], uvw[1], uvw[2], structureBB);
            	}
            }
            
            
            // Dirt
            for(int[] uvw : new int[][]{
            	{3,0,6}, 
            	{4,0,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{3,1,6}, 
            	{4,1,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Walkway
        		{2,1,4, 2,1,4, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Right facing
            	{6,1,2, 1}, {6,1,3, 1}, {6,1,4, 1}, {6,1,4, 1}, {5,1,6, 1}, {4,1,7, 1}, 
            	// Forward facing
            	{2,1,8, 0}, {3,1,8, 0}, 
            	// Left facing
            	{0,1,5, 3}, {0,1,6, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,1,1, 1},
            	{1,1,8, 1}, 
            	{4,1,0, 1}, 
            	{6,1,7, 1}, 
            	{7,1,3, 0}, 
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
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Villager
            	int u = 3;
            	int v = 1;
            	int w = 1;
            	
            	int s = random.nextInt(9);
            	
            	if (s==0) {u=1; w=4;}
            	else if (s<=2) {u=s; w=3;}
            	else if (s<=4) {u=s-1; w=2;}
            	else if (s<=8) {u=s-2; w=1;}
            	
            	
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
    
    
    // --- Library --- //
    
    public static class TaigaLibrary1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"  F    F F ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFPFFFF ",
        		" FFFFPFFFF ",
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
    	
        public TaigaLibrary1() {}

        public TaigaLibrary1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaLibrary1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaLibrary1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{10, 1, 0},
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
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Under door
            	{5,0,2, 5,0,2}, 
            	// Front wall
            	{1,1,2, 4,1,2}, {6,1,2, 9,1,2}, {1,2,2, 4,1,2}, {6,1,2, 9,1,2}, 
            	{1,2,2, 2,2,2}, {4,2,2, 4,2,2}, {6,2,2, 6,2,2}, {8,2,2, 9,2,2}, 
            	{1,3,2, 9,4,2}, {2,5,2, 3,5,2}, {5,5,2, 5,5,2}, {7,5,2, 8,5,2}, 
            	{3,6,2, 7,6,2}, {4,7,2, 6,7,2}, {5,8,2, 5,8,2}, 
            	// Back wall
            	{1,1,6, 9,1,6}, 
            	{1,2,6, 2,2,6}, {4,2,6, 4,2,6}, {6,2,6, 6,2,6}, {8,2,6, 9,2,6}, 
            	{1,3,6, 9,4,6}, 
            	{2,5,6, 2,5,6}, {4,5,6, 4,5,6}, {6,5,6, 6,5,6}, {8,5,6, 8,5,6}, 
            	{3,6,6, 7,6,6}, 
            	{4,7,6, 6,7,6}, 
            	{5,8,6, 5,8,6}, 
            	// Floor
            	{2,0,3, 8,0,5}, 
            	// Stairs
            	{5,1,4, 5,2,4}, {6,1,4, 6,1,4}, 
            	// Floor 2
            	{2,3,3, 8,3,3}, {2,3,4, 4,3,4}, {2,3,5, 8,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{4,1,0, 4,1,0}, {6,1,0, 6,1,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,4,1, 0,4,7}, 
            	{1,5,1, 1,5,7}, 
            	{2,6,1, 2,6,7}, 
            	{3,7,1, 3,7,7}, 
            	{4,8,1, 4,8,7}, 
            	{5,9,1, 5,9,7}, 
            	{6,8,1, 6,8,7}, 
            	{7,7,1, 7,7,7}, 
            	{8,6,1, 8,6,7}, 
            	{9,5,1, 9,5,7}, 
            	{10,4,1, 10,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front entrance
            	{4,2,0, -1}, {6,2,0, -1}, 
            	// Front wall
            	{5,7,1, 2}, 
            	// Back wall
            	{5,7,7, 0}, 
            	// First floor
            	{4,2,3, 0}, {4,2,5, 2}, {8,2,5, 2}, 
            	// Second floor
            	{3,6,4, 1}, {7,6,4, 3}, 
            	{5,7,3, 0}, {5,7,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,1,3, 1,1,5}, {1,2,3, 1,2,3}, {1,2,5, 1,2,5}, {1,3,3, 1,3,5}, 
            	// Right wall
            	{9,1,3, 9,1,5}, {9,2,3, 9,2,3}, {9,2,5, 9,2,5}, {9,3,3, 9,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Walkway
        		{5,3,4, 5,3,4, 1}, {6,2,4, 6,2,4, 1}, {7,1,4, 7,1,4, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Planter grass
            for (int[] uvwuvw : new int[][]{
        		{1,1,1, 3,1,1}, 
        		{7,1,1, 9,1,1}, 
        		{4,4,1, 6,4,1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.grass, 0, Blocks.grass, 0, false);
            }
            
            
            // Carpet
            for (int[] uvwuvw : new int[][]{
            	// Downstairs
        		{3,1,3, 3,1,5, GeneralConfig.useVillageColors ? this.townColor3 : 14}, // 14 is red
        		// Upstairs
        		{3,4,3, 4,4,5, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);
            }
            
        	
            // Lecterns
            /*
        	blockObject = ModObjects.chooseModLectern(); Block lecternBlock = (Block) blockObject[0]; int lecternMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, lecternBlock, lecternMeta, 2, 1, 5, structureBB);
        	*/
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,5, 1},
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
        		{2,4,3, 2,5,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		{2,1,3, 1}, {2,1,4, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Front wall
        		{3, 2, 2}, {7, 2, 2}, {4, 5, 2}, {6, 5, 2}, 
        		// Left wall
        		{1, 2, 4}, 
        		// Right wall
        		{9, 2, 4}, 
        		// Back wall
        		{3, 2, 6}, {5, 2, 6}, {7, 2, 6}, 
        		{3, 5, 6}, {5, 5, 6}, {7, 5, 6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Left planter
            	{0,1,1, 3}, {1,1,0, 2}, {2,1,0, 2}, {3,1,0, 2}, {4,1,1, 1}, 
            	// Right planter
            	{6,1,1, 3}, {7,1,0, 2}, {8,1,0, 2}, {9,1,0, 2}, {10,1,1, 1},  
            	// Top planter
            	{3,4,1, 3}, {4,4,0, 2}, {5,4,0, 2}, {6,4,0, 2}, {7,4,1, 1},  
            	
            	// Front shutters
            	{2,2,1, 2}, {3,5,1, 2}, {5,5,1, 2}, {7,5,1, 2}, {8,2,1, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{6, 5, 1}, 
        		{3, 2, 1}, 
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{1,2,1, 1},
            	{9,2,1, 1}, 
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
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{5,1,2, 2, 1, 0}, 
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
            	int v = random.nextBoolean()? 1:4;
            	int w = 3+random.nextInt(3);
            	
            	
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
    
	
	
	// --- Taiga Mansion --- //
	// designed by THASSELHOFF and AstroTibs

	public static class TaigaMansion extends StructureVillageVN.VNComponent
	{
		// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
		private static final String[] foundationPattern = new String[]{
    			"             FFF  ",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			"FFFFFFFFFFFFFFFFFF",
    			" FFFFF FFFF FFFFF ",
    			"       PPPP       ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 10;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	public static final byte MEDIAN_BORDERS = 1; // Sides of the bounding box to count toward ground level median. +1: front; +2: left; +4: back; +8: right;
    	private static final int INCREASE_MIN_U = 7;
    	private static final int DECREASE_MAX_U = 7;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
		public TaigaMansion() {}

		public TaigaMansion(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
		{
			super();
			this.coordBaseMode = coordBaseMode;
			this.boundingBox = boundingBox;
			// Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
		}
		
        public static TaigaMansion buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
		{
			StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
			
			return (canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null) ? new TaigaMansion(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Entry arch
            	{8,4,3, 1+4}, {9,4,3, 0+4}, 
            	// Right wall
            	{0,3,7, 3+4}, {0,3,5, 2+4}, 
            	{0,2,7, 3}, {0,2,5, 2}, 
            	// Back wall
            	{4,3,10, 0+4}, {2,3,10, 1+4}, 
            	{4,2,10, 0}, {2,2,10, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeStoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4, uvwm[0], uvwm[1], uvwm[2], structureBB);
                this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(biomeStoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, new int[] {uvwm[0], uvwm[1], uvwm[2]}, this.getMetadataWithOffset(Blocks.stone_stairs, uvwm[3]%4)+(uvwm[3]/4)*4);
            }
        	
        	
        	// Cobblestone wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
        	for (int[] uvwuvw : new int[][]{
        		// Right wall
            	{17,2,4, 17,3,4}, {17,2,6, 17,3,6}, {17,2,8, 17,3,8}, 
            	// Chimney
            	{2,8,3, 2,9,3}, 
            	{2,2,3, 2,3,3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Logs (Vertical)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front
            	{0,0,2, 0,4,2}, {2,0,2, 2,4,2}, {4,0,2, 4,4,2}, {6,0,2, 6,4,2}, 
            	{7,0,4, 7,4,4}, {10,0,4, 10,4,4}, 
            	{11,0,2, 11,4,2}, {13,0,2, 13,4,2}, {15,0,2, 15,4,2}, {17,0,2, 17,4,2}, 
            	// Back
            	{0,0,10, 0,4,10}, {6,0,10, 6,4,10}, {11,0,10, 11,4,10}, {17,0,10, 17,4,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Roof
            	{17,5,1, 17,5,11}, 
            	{16,6,1, 16,6,11}, 
            	{15,7,1, 15,7,11}, 
            	{14,8,1, 14,8,9}, {14,8,11, 14,8,11}, 
            	{13,7,1, 13,7,11}, 
            	{12,6,1, 12,6,4}, {12,6,10, 12,6,11}, 
            	{11,5,1, 11,5,2}, {11,5,10, 11,5,11}, 

            	{6,5,1, 6,5,2}, {6,5,10, 6,5,11}, 
            	{5,6,1, 5,6,4}, {5,6,10, 5,6,11}, 
            	{4,7,1, 4,7,11}, 
            	{3,8,1, 3,8,11}, 
            	{2,7,1, 2,7,2}, {2,7,4, 2,7,11}, 
            	{1,6,1, 1,6,11}, 
            	{0,5,1, 0,5,11}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);	
            }
    		
    		
    		// Logs (Across)
    		blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1];
    		for(int[] uvwuvw : new int[][]{
    			// Roof
    			{5,7,9, 12,7,9}, 
    			{5,7,5, 12,7,5}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);	
    		}
            
            
            // Planks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Recessed entry walls
            	{8,5,5, 9,6,5}, 
            	{8,3,5, 9,3,5}, 
            	{7,1,5, 7,4,5}, {10,1,5, 10,4,5}, 
            	{6,1,3, 6,5,5}, {11,1,3, 11,5,5}, 
            	// Floor
            	{1,0,9, 4,0,9}, {6,0,9, 11,0,9}, {16,0,9, 16,0,9}, 
            	{1,0,6, 16,0,8}, 
            	{1,0,3, 6,0,5}, {11,0,3, 16,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fence
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0];  int biomeFenceMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entry lantern posts
            	{7,5,3, 10,5,3}, 
            	{7,4,2, 7,4,2}, {10,4,2, 10,4,2}, 
            	// Stairwell poles
            	{7,2,8, 7,4,8}, {10,2,8, 10,4,8}, 
            	// Top of stairwell
            	{7,5,7, 7,5,7}, {10,5,7, 10,5,7}, 
            	// Back table
//            	{3,1,8, 3,1,8}, 
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeFenceBlock, biomeFenceMeta, biomeFenceBlock, biomeFenceMeta, false);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
        		// Front-left
        		{2,1,1, 0}, {3,1,1, 3}, {4,1,1, 1}, 
        		// Front-right
        		{13,1,1, 0}, {14,1,1, 3}, {15,1,1, 1}, 
        		// Kitchen seats
        		{2,1,8, 1}, {4,1,8, 0}, 
        		// Downstairs archway tops
        		{6,3,6, 2+4}, {11,3,6, 2+4}, 
            	// Stairwell
        		{6,4,7, 2}, {11,4,7, 2}, 
        		{6,3,8, 3+4}, {11,3,8, 3+4}, 
        		{7,2,9, 1}, {10,2,9, 0}, 
        		{8,1,8, 3}, {9,1,8, 3}, 
        		// Back wall
        		{6,6,10, 2}, {7,6,10, 2}, {8,6,10, 2}, {9,6,10, 2}, {10,6,10, 2}, {11,6,10, 2}, 
        		{7,6,8, 3}, {8,6,8, 3}, {9,6,8, 3}, {10,6,8, 3}, 
        		// Roof
        		{6,6,4, 0}, {11,6,4, 1}, 
        		{6,6,3, 0}, {11,6,3, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Wood slab (top)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabBottomBlock = (Block)blockObject[0]; int biomeWoodSlabBottomMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Bedroom
            	{2,6,9, 4,6,9}, 
            	{2,4,7, 4,4,8}, 
            	{2,4,6, 2,4,6}, {4,4,6, 4,4,6}, 
            	{2,4,4, 4,4,5}, 
            	{3,4,3, 4,4,3}, 
            	// Upstairs hall
            	{7,5,9, 10,5,9}, 
            	{7,4,6, 10,4,7}, 
            	{8,4,4, 9,4,4}, 
            	// Study
            	{13,4,3, 15,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, biomeWoodSlabBottomBlock, biomeWoodSlabBottomMeta, false);	
            }
            
            
            // Wood slab (bottom)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Kitchen
            	{2,4,1, 2,4,1}, {4,4,1, 4,4,1}, 
            	{5,2,3, 5,3,3}, 
            	// Living Room
            	{13,4,1, 13,4,1}, {15,4,1, 15,4,1}, 
            	// Front awning
            	{7,7,3, 10,7,4}, 
            	// Stairwell
            	{6,3,9, 6,3,9}, {11,3,9, 11,3,9}, 
            	// Couch
            	{13,1,4, 13,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Trapdoor
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0];
            for(int[] uvwomv : new int[][]{
            	// u, v, w, 
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward 
            	// isUpper, 
            	// isVertical
            	
            	// Front wall
            	{2,6,1, 2, 1, 1}, {4,6,1, 2, 1, 1}, 
            	{3,5,1, 2, 0, 0}, 
            	{3,4,0, 2, 1, 1}, 
            	{2,3,1, 3, 0, 1}, {4,3,1, 1, 0, 1}, 
            	{2,2,1, 3, 0, 1}, {4,2,1, 1, 0, 1}, 
            	
            	{13,6,1, 2, 1, 1}, {15,6,1, 2, 1, 1}, 
            	{14,5,1, 2, 0, 0}, 
            	{14,4,0, 2, 1, 1}, 
            	{13,3,1, 3, 0, 1}, {15,3,1, 1, 0, 1}, 
            	{13,2,1, 3, 0, 1}, {15,2,1, 1, 0, 1}, 
            	// Kitchen
            	{5,1,7, 2, 0, 1}, {6,1,8, 1, 0, 1}, 
//            	{3,2,8, 2, 0, 0}, 
            	{3,1,7, 0, 0, 1}, 
            	{2,1,6, 3, 0, 1}, {4,1,6, 1, 0, 1}, 
            	{3,1,5, 2, 0, 1}, 
            	{4,3,3, 3, 0, 1}, 
            	{4,2,3, 3, 0, 1}, 
            	// Potted plant
            	{11,1,8, 3, 0, 1}, {12,1,7, 2, 0, 1}, {13,1,8, 1, 0, 1}, 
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
    			// 2 = forward facing, away from you
    			// 3 = back facing, towards you
            	{3,1,8, -2}, 
        		})
            {
            	Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwo[0], uvwo[1]+1-i, uvwo[2], structureBB);
        		}
            }
            
            
            // Bookshelves, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
        		// Bedroom
            	{3,5,3}, 
            	// Study
            	{13,5,8}, 
            	{13,6,5}, 
            	{13,5,5}, 
            	{14,5,3}, 
            	// Living room
            	{14,1,3}, {15,1,3}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Stained Glass Panes
        	for(int[] uvwuvwm : new int[][]{
        		// Front
        		{3,2,2, 3,3,2, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		{3,6,2, 3,6,2, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		{8,4,5, 9,4,5, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		{14,2,2, 14,3,2, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		{14,6,2, 14,6,2, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		// Left
        		{1,2,5, 1,3,7, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		// Right
        		{16,2,7, 16,3,7, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		{16,2,5, 16,3,5, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		// Back
        		{2,2,9, 4,3,9, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass_pane, uvwuvwm[6], Blocks.stained_glass_pane, uvwuvwm[6], false);
            }
            
            
            // Stained Glass Blocks
        	for(int[] uvwuvwm : new int[][]{
        		// Left
        		{6,7,6, 7,7,8, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
        		{10,7,6, 11,7,8, GeneralConfig.useVillageColors? this.townColor4 : 0}, // White
            	})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwm[0], uvwuvwm[1], uvwuvwm[2], uvwuvwm[3], uvwuvwm[4], uvwuvwm[5], Blocks.stained_glass, uvwuvwm[6], Blocks.stained_glass, uvwuvwm[6], false);
            }
    		
    		
    		// Brick Blocks - not biome adjusted
        	for(int[] uvwuvw : new int[][]{
        		{14,4,10, 14,8,10}, 
        		{13,3,10, 15,3,10}, 
        		{13,2,10, 13,2,11}, {14,1,11, 14,3,11}, {15,2,10, 15,2,11}, 
        		{13,1,9, 13,1,11}, {15,1,9, 15,1,11}, 
        		{13,0,9, 15,0,11}, 
    			})
    		{
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.brick_block, 0, Blocks.brick_block, 0, false);	
    		}
    		
        	
    		// Brick Slab (upper) - not biome adjusted
    		for(int[] uvw : new int[][]{
    			{14,2,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 4+8, uvw[0], uvw[1], uvw[2], structureBB);
    		}
    		
    		
    		// Brick Slab (lower) - not biome adjusted
    		for(int[] uvw : new int[][]{
    			{14,4,11}, 
    			{14,3,9}, 
    			{14,1,9}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.stone_slab, 4, uvw[0], uvw[1], uvw[2], structureBB);
    		}
    		
    		
    		// Brick stairs - not biome adjusted
    		for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 2:forward, 3:backward
    			{13,3,11, 0}, {15,3,11, 1}, 
    			{13,2,9, 0}, {15,2,9, 1}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, Blocks.brick_stairs, this.getMetadataWithOffset(Blocks.stone_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);
    		}
    		
    		
    		// Brick walls - not biome adjusted
    		Block biomeBrickWallBlock = Blocks.cobblestone_wall; int biomeBrickWallMeta = 0;
    		blockObject = ModObjects.chooseModBrickWall();
    		if (blockObject != null) {biomeBrickWallBlock = (Block) blockObject[0]; biomeBrickWallMeta = (Integer) blockObject[1];}
        	for(int[] uvw : new int[][]{
    			{14,9,10}, 
    			})
    		{
    			this.placeBlockAtCurrentPosition(world, biomeBrickWallBlock, biomeBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
    		}
            
            
        	// Wool (Blue)
        	for(int[] uvwm : new int[][]{
        		// Back-left
        		{3,5,9}, {4,5,9}, 
        		{12,1,4}, {13,1,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.wool, GeneralConfig.useVillageColors ? this.townColor2 : 11, uvwm[0], uvwm[1], uvwm[2], structureBB); 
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
        		{5,2,8, flowerPotContents[random.nextInt(flowerPotContents.length)]}, 
        		// To be used as the base of the fake decorative trees
        		{12,1,8, 10}, 
        	})
        	{
        		this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB);
        	}
            
        	
            // Cauldron
        	for (int[] uvwuvw : new int[][]{
        		{4,1,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, 3, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// Kitchen
            	{3,1,3, 0}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{14,1,10}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Cartography Table
        	blockObject = ModObjects.chooseModCartographyTable(this.materialType.woodMeta); Block cartographyTableBlock = (Block) blockObject[0]; int cartographyTableMeta = (Integer) blockObject[1];
            for (int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
        		{14,5,8}, 
           		})
        	{
            	this.placeBlockAtCurrentPosition(world, cartographyTableBlock, cartographyTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
            // Lecterns
            for (int[] uvwo : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{14,5,4, 0},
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
        	blockObject = ModObjects.chooseModSmokerBlock(3, this.coordBaseMode); Block smokerBlock = (Block) blockObject[0];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,1,3, 0}
            	})
            {
                this.placeBlockAtCurrentPosition(world, smokerBlock, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{3,5,7, 2, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // Blue
            	{4,5,7, 2, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // Blue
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
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Entrance
            	{7,3,6, 0}, {10,3,6, 0}, 
            	// Stairwell
            	{6,6,7, -1}, {11,6,7, -1}, 
            	{6,5,9, 2}, {11,5,9, 2}, 
            	// Bedroom
            	{3,6,3, -1}, 
            	// Study
            	{14,6,3, -1}, {13,6,8, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Walkway
            	{7,0,5, 10,0,5}, 
            	{8,0,4, 9,0,4}, 
            	{7,0,1, 10,0,3}, 
            	// Front wall
            	{1,0,2, 1,4,2}, {5,0,2, 5,4,2}, {7,1,3, 7,4,3}, {10,1,3, 10,4,3}, {12,0,2, 12,4,2}, {16,0,2, 16,4,2}, 
            	{3,0,2, 3,0,2}, {14,0,2, 14,0,2}, 
            	// Left wall
            	{0,4,3, 0,4,9}, 
            	{0,2,8, 0,3,9}, {0,2,3, 0,3,4}, 
            	{0,0,3, 0,1,9}, 
            	// Right wall
            	{17,4,3, 17,4,9},
            	{17,2,3, 17,3,3}, {17,2,9, 17,3,9}, 
            	{17,0,3, 17,1,9}, 
            	// Back wall
            	{1,4,10, 5,4,10}, 
            	{1,2,10, 1,3,10}, {5,2,10, 5,3,10}, 
            	{1,0,10, 5,1,10}, 
            	{5,0,9, 5,6,9}, 
            	{13,4,10, 13,4,10}, {15,4,10, 15,4,10}, 
            	{12,5,9, 12,6,9}, 
            	{12,0,9, 12,4,10}, {16,0,10, 16,4,10}, 
            	{7,0,10, 10,0,10}, 
            	// Chimney
            	{2,4,3, 2,7,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{1,5,2, 1,5,10}, 
            	{1,4,3, 1,4,9}, 
            	{1,2,3, 1,3,4}, {1,2,8, 1,3,9}, 
            	{1,0,3, 1,1,9}, 
            	// Right wall
            	{16,5,2, 16,5,10}, 
            	{16,4,3, 16,4,9}, 
            	{16,2,3, 16,3,4}, {16,2,6, 16,3,6}, {16,2,8, 16,3,9}, 
            	{16,0,3, 16,1,9}, 
            	// Roof
            	{3,7,2, 3,7,10}, 
            	{2,5,2, 2,6,2}, {2,5,4, 2,6,10}, 
            	{5,7,6, 5,7,8}, {8,7,6, 9,7,8}, {12,7,6, 12,7,8}, 
            	{15,7,2, 15,7,9}, 
            	{16,5,2, 16,6,10}, 
            	// Back wall
            	{3,5,10, 3,6,10},
            	{4,6,10, 5,6,10}, 
            	{4,5,10, 6,5,10}, 
            	{7,1,10, 10,5,10}, 
            	{13,6,10, 13,6,10}, 
            	{12,5,10, 13,5,10}, 
            	// Front wall
            	{3,4,2, 3,5,2}, {14,4,2, 14,5,2}, 
            	{3,4,1, 3,4,1}, {14,4,1, 14,4,1}, 
            	{3,1,2, 3,1,2}, {14,1,2, 14,1,2}, 
            	// Barrel table
            	{3,1,6, 3,1,6}, 
            	// Back table
            	{5,1,8, 5,1,8}, 
            	{2,1,9, 4,1,9}, 
            	// Stairwell
            	{6,4,6, 6,4,6}, {11,4,6, 11,4,6}, 
            	{7,6,9, 10,6,9}, 
            	{7,5,8, 10,5,8}, 
            	{6,2,9, 6,2,9}, {11,2,9, 11,2,9}, 
            	{6,1,9, 11,1,9}, 
            	{7,1,8, 7,1,8}, {10,1,8, 10,1,8}, 
            	// Kitchen light fixture
            	{3,4,6, 3,4,6}, 
            	// Bedroom wing
            	{5,5,7, 5,6,8}, 
            	{5,5,5, 5,6,5}, {6,6,5, 6,6,5}, 
            	{4,5,2, 4,6,4}, {5,5,2, 5,5,4}, 
            	{5,4,3, 5,4,8}, 
            	// Study wing
            	{11,6,5, 11,6,5}, 
            	{12,5,7, 12,6,8}, 
            	{12,5,2, 12,5,5}, {12,6,5, 12,6,5}, 
            	{13,5,2, 13,6,4}, 
            	{12,4,3, 12,4,8}, 
            	{15,5,2, 15,6,10}, 
            	{14,7,2, 14,7,9}, 
            	// Living room column
            	{12,1,3, 12,3,3}, 
            	// Kitchin back wall
            	{2,4,9, 4,4,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Bookshelves, part 2
            for (int[] uvw : new int[][]{
            	// Study
            	{13,6,9}, {14,6,9}, 
            	{13,5,9}, {14,5,9}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeBookshelfBlock, biomeBookshelfMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Carpet
        	for(int[] uvwuvw : new int[][]{
        		// Entry
        		{7,1,6, 7,1,7, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
        		{8,1,6, 9,1,7, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		{10,1,6, 10,1,7, GeneralConfig.useVillageColors ? this.townColor4 : 0}, // White
        		// Living
        		{13,1,5, 15,1,7, GeneralConfig.useVillageColors ? this.townColor : 10}, // Purple
        		})
            {
    			this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.carpet, uvwuvw[6], Blocks.carpet, uvwuvw[6], false);	
            }
            
            
            // Lanterns (Hanging)
        	blockObject = ModObjects.chooseModLanternBlock(true); Block biomeHangingLanternBlock = (Block)blockObject[0]; int biomeHangingLanternMeta = (Integer)blockObject[1];
        	for (int[] uvw : new int[][]{
            	// Walkway
        		{7,3,2}, {10,3,2}, 
        		// Kitchen
        		{3,3,6}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeHangingLanternBlock, biomeHangingLanternMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
            
            // Lanterns (Sitting)
        	blockObject = ModObjects.chooseModLanternBlock(false); Block biomeSittingLanternBlock = (Block)blockObject[0]; int biomeSittingLanternMeta = (Integer)blockObject[1];
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Living room
            	{15,2,3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, biomeSittingLanternBlock, biomeSittingLanternMeta, uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Leaves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.leaves, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLeavesBlock = (Block)blockObject[0]; int biomeLeavesMeta = (Integer)blockObject[1];
        	// Make them sheared
        	biomeLeavesMeta += 4;
            for(int[] uvwuvw : new int[][]{
            	{12,2,8, 12,2,8}, 
            	{1,1,1, 1,2,1}, {5,1,1, 5,2,1}, {12,1,1, 12,2,1}, {16,1,1, 16,2,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLeavesBlock, biomeLeavesMeta, biomeLeavesBlock, biomeLeavesMeta, false);	
            }
        	
            
            // Chests
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            ChestGenHooks chestGenHook = ChestGenHooks.getInfo(ChestLootHandler.getGenericLootForVillageType(this.villageType));
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{5,1,3, 0}, 
            	{4,5,5, 0}, 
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
            	// u, v, w
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	// isShut (1/0 for true/false), hingeOnLeftWhenClosed (1/0 for true/false)
            	
            	// Front
            	{7,5,5, 2, 1, 1}, {10,5,5, 2, 1, 0}, 
            	{8,1,5, 0, 1, 0}, {9,1,5, 0, 1, 1}, 
            	// Pantry
            	{5,1,4, 2, 1, 0}, 
            	// Bedroom doors
            	{5,5,6, 3, 0, 0}, {12,5,6, 1, 0, 0}, 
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
            		// Upstairs
            		                                                      {8,5,7}, {9,5,7},                               {13,5,7}, {14,5,7}, 
            		         {3,5,6}, {4,5,6}, {5,5,6}, {6,5,6}, {7,5,6}, {8,5,6}, {9,5,6}, {10,5,6}, {11,5,6}, {12,5,6}, {13,5,6}, {14,5,6}, 
            		         {3,5,5},                            {7,5,6},                   {10,5,5},                               {14,5,5}, 
            		         {3,5,4},                                                                           
            		// Balcony
            		                                             {7,5,6}, {8,5,6}, {9,5,6}, {10,5,6}, 
            		// Stairs
            		                                    {6,4,9}, {7,3,9}, {8,2,9}, {9,2,9}, {10,3,9}, {11,4,9}, 
            		                                    {6,4,8},          {8,2,8}, {9,2,8},           {11,4,8}, 
            		                                    {6,5,7},                                      {11,5,7}, 
            		// Downstairs
            		                                    {6,1,8},                                      {11,1,8},           {12,1,8}, {13,1,8}, {14,1,8}, 
            		{2,1,7}, {3,1,7}, {4,1,7}, {5,1,7}, {6,1,7}, {7,1,7}, {8,1,7}, {9,1,7}, {10,1,7}, {11,1,7}, {12,1,7}, {13,1,7}, {14,1,7}, {15,1,7}, 
            		{2,1,6},          {4,1,6}, {5,1,6}, {6,1,6}, {7,1,6}, {8,1,6}, {9,1,6}, {10,1,6}, {11,1,6}, {12,1,6}, {13,1,6}, {14,1,6}, {15,1,6}, 
            		{2,1,5}, {3,1,5}, {4,1,5}, {5,1,5},                                                         {12,1,5}, {13,1,5}, {14,1,5}, {15,1,5}, 
            		{2,1,4}, {3,1,4}, {4,1,4}, {5,1,4},                                                                             {14,1,4}, {15,1,4}, 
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
    
    
    // --- Mason House --- //
    
    public static class TaigaMasonsHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"F       F",
        		" FFFFFFFF",
        		" FFFFFFFF",
        		" FFFFFFFF",
        		" FFFFFFFF",
        		" FFFFFFFF",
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
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaMasonsHouse1() {}

        public TaigaMasonsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaMasonsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaMasonsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Entrance
            	{3,1,2, 3,4,2}, {4,1,2, 4,1,2}, {4,4,2, 4,5,2}, {5,1,2, 5,4,2}, 
            	// Front wall
            	{1,1,3, 2,2,3}, {2,3,3, 2,3,3}, {6,1,3, 7,2,3}, {6,3,3, 6,3,3}, 
            	// Back wall
            	{1,1,6, 7,2,6}, {2,3,6, 3,3,6}, {5,3,6, 6,3,6}, {3,4,6, 5,4,6}, {4,5,6, 4,5,6}, 
            	// Right wall
            	{1,1,4, 1,1,5}, 
            	// Left wall
            	{7,1,4, 7,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,2,1, 0,2,7}, 
            	{1,3,1, 1,3,7}, 
            	{2,4,1, 2,4,7}, 
            	{3,5,1, 3,5,7}, 
            	{4,6,1, 4,6,7}, 
            	{5,5,1, 5,5,7}, 
            	{6,4,1, 6,4,7}, 
            	{7,3,1, 7,3,7}, 
            	{8,2,1, 8,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front wall
            	{3,3,1, 2}, {5,3,1, 2}, 
            	// Interior
            	{4,4,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,1,3, 5,1,3}, {2,1,4, 6,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Posts
            	{0,1,1}, {8,1,1}, 
            	{0,1,7}, {8,1,7}, 
            	// Interior
            	// Right wall
            	{1,2,4}, {1,2,5}, 
            	// Left wall
            	{7,2,4}, {7,2,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entrance
        		{4,1,1, 4,1,1, 3}, 
        		// interior
        		{5,2,3, 5,2,3, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
        	
            // Stone Cutter
        	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	blockObject = ModObjects.chooseModStonecutter(3, this.coordBaseMode, this.materialType.woodMeta); Block stonecutterBlock = (Block) blockObject[0]; int stonecutterMeta = (Integer) blockObject[1];
            this.placeBlockAtCurrentPosition(world, stonecutterBlock, stonecutterMeta, 4, 2, 5, structureBB);
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		{4, 3, 6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Left planter
            	{2,1,0, 2}, {3,1,1, 1}, {2,1,2, 0}, {1,1,1, 3}, 
            	// Right planter
            	{6,1,0, 2}, {7,1,1, 1}, {6,1,2, 0}, {5,1,1, 3}, 
            	// Back shutter
            	{3,3,7, 0}, {5,3,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Spruce sapling in a flower pot
            int flowerPotU = 3;
            int flowerPotV = 2;
            int flowerPotW = 3;
            int xWithOffset = this.getXWithOffset(flowerPotU, flowerPotW);
            int yWithOffset = this.getYWithOffset(flowerPotV);
            int zWithOffset = this.getZWithOffset(flowerPotU, flowerPotW);
            this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, 0, flowerPotU, flowerPotV, flowerPotW, structureBB);
            
            // This is here just in case a flower pot can't be placed at the given position
            TileEntityFlowerPot tileentityflowerpot = (TileEntityFlowerPot)world.getTileEntity(xWithOffset, yWithOffset, zWithOffset);
            
            if (tileentityflowerpot != null)
            {
            	// Sets the flower pot's item and meta
                tileentityflowerpot.func_145964_a(Item.getItemFromBlock(Blocks.sapling), 1);
                tileentityflowerpot.markDirty();
                
                if (!world.setBlockMetadataWithNotify(xWithOffset, yWithOffset, zWithOffset, (new ItemStack(Blocks.sapling, 1, 1)).getItemDamage(), 2))
                {
                	world.markBlockForUpdate(xWithOffset, yWithOffset, zWithOffset);
                }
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
            
            /*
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
        	*/
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 4;
            	int v = 2;
            	int w = 5;
            	
            	while (u==4 && w==5)
            	{
                	u = 2+random.nextInt(5);
                	w = 4+random.nextInt(2);
            	}
            	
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
    
    public static class TaigaMediumHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"  FFFFFP",
        		"  FFF  P",
        		"  FFF PP",
        		"  FFF PF",
        		" FFFFFP ",
        		" F   FPF",
        		"     FP ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 11;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 3; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaMediumHouse1() {}

        public TaigaMediumHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaMediumHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaMediumHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Dirt with dirt foundation and four air blocks above
            for(int[] uvw : new int[][]{
            	{6,2,6}, 
            	})
            {
    			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
    			this.fillWithAir(world, structureBB, uvw[0], uvw[1]+1, uvw[2], uvw[0], uvw[1]+4, uvw[2]);
    			this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1], uvw[2], structureBB);
    			
            }
            
        	
        	// Grass with dirt foundation
            for(int[] uvw : new int[][]{
            	{0,1,0}, {0,1,1}, {0,1,2}, {0,1,3}, {0,1,4}, {0,1,5}, {0,1,6}, 
            	{1,1,0}, {1,1,3}, {1,1,4}, {1,1,5}, {1,1,6}, 
            	{2,0,0}, {2,0,1}, 
            	{3,0,0}, {3,0,1}, 
            	{4,0,1}, 
            	{5,1,3}, {5,1,4}, {5,1,5}, 
            	{6,1,5}, 
            	{7,1,0}, {7,1,2}, 
            	})
            {
    			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
    			this.fillWithAir(world, structureBB, uvw[0], uvw[1]+1, uvw[2], uvw[0], uvw[1]+4, uvw[2]);
    			this.placeBlockAtCurrentPosition(world, biomeGrassBlock, biomeGrassMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Line the basement to make sure it isn't over a huge ravine
            for(int[] uvw : new int[][]{
            	{2,-1,6}, {3,-1,6}, {4,-1,6}, 
            	{2,-1,5}, {3,-1,5}, {4,-1,5}, 
            	{2,-1,4}, {3,-1,4}, {4,-1,4}, 
            	// Back wall
            	{2,1,7}, {3,1,7}, {4,1,7},
            	})
            {
    			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Air
            for(int[] uvwuvw : new int[][]{
            	// Above stair
            	{4,2,0, 4,2,0}, 
            	// Basement
            	{2,1,4, 4,1,6}, {3,0,5, 3,0,6}, {3,0,4, 4,0,4}, 
            	// Basement entrance
            	{3,2,3, 3,2,4}, 
            	{3,1,3, 3,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], Blocks.air, 0, Blocks.air, 0, false);	
            }
            
        	
        	// Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Below lower door
            	{3,0,2, 3,0,2},
            	// Front wall
            	{2,1,2, 2,4,2}, {3,3,2, 3,4,2}, {4,1,2, 4,4,2}, 
            	// Back wall
            	{2,3,4, 4,4,4}, 
            	// Left wall
            	{2,0,3, 2,4,3}, 
            	// Right wall
            	{4,0,3, 4,4,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
        	
            // Wooden stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Basement bench
        		{2,0,5, 1}, {2,0,6, 1}, 
        		// Walkway up to loft
        		{6,3,6, 1}, 
        		{5,4,6, 1}, 
        		{4,5,6, 1}, 
        		// Loft bottom rim
        		{1,5,1, 7}, {2,5,1, 7}, {3,5,1, 7}, {4,5,1, 7}, {5,5,1, 7}, 
        		{1,5,5, 6}, {2,5,5, 6}, {3,5,5, 6}, {4,5,5, 6}, {5,5,5, 6}, 
        		{1,5,2, 4}, {1,5,3, 4}, {1,5,4, 4}, 
        		{5,5,2, 5}, {5,5,3, 5}, {5,5,4, 5}, 
        		// Loft chairs
        		{4,6,2, 2}, {4,6,4, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,6,1, 4,8,1}, {3,9,1, 3,9,1}, 
            	// Back wall
            	{2,6,5, 4,8,5}, {3,9,5, 3,9,5}, 
            	// Left wall
            	{1,6,2, 1,7,4}, 
            	// Right wall
            	{5,6,2, 5,7,4}, 
            	// Floor
            	{2,5,2, 4,5,4}, {3,5,5, 3,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }

            
            // Top wood slab
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_slab, 8, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodSlabTopBlock = (Block)blockObject[0]; int biomeWoodSlabTopMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back stairs
            	{5,3,6, 5,3,6}, {4,4,6, 4,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, biomeWoodSlabTopBlock, biomeWoodSlabTopMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Posts
            	{3,3,6}, {3,4,6},
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
        	
        	
            // Table
        	for (int[] uvwuvwo : new int[][]{
        		{4,6,3, -2},
        		})
            {
                Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,6,1, 1,7,1}, {5,6,1, 5,7,1}, 
            	{1,6,5, 1,7,5}, {5,6,5, 5,7,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,7,0, 0,7,6}, 
            	{1,8,0, 1,8,6}, 
            	{2,9,0, 2,9,6}, 
            	{3,10,0, 3,10,6}, 
            	{4,9,0, 4,9,6}, 
            	{5,8,0, 5,8,6}, 
            	{6,7,0, 6,7,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Basement exterior
            	{3,3,1, 2}, 
            	// Basement interior
            	{3,3,3, 0}, 
            	// Left exterior
            	{1,4,3, 3}, 
            	// Right exterior
            	{5,4,3, 1}, 
            	// Back exterior
            	{3,8,6, 0}, 
            	// Interior
            	{3,8,2, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entrance
        		{4,1,0, 4,1,0, 0}, {5,2,0, 5,2,0, 0}, 
        		// Basement
        		{3,0,3, 3,0,3, 2}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		{3, 7, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{2,7,0, 2}, {4,7,0, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,2, 2, 1, 1}, 
            	{3,6,5, 0, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{1,3,1, 1},
            	{1,3,2, 1}, 
            	{5,3,2, 1}, 
            	{5,3,1, 0}, 
            	{7,3,1, 0}, 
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{4,0,5, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
            	{2,6,3, 0, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // 11 is blue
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
        	int chestV = 0;
        	int chestW = 4;
        	int chestO = 1; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
	        			{2,6,4, -1, 0},
	        			{3,6,3, -1, 0},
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
    
    public static class TaigaMediumHouse2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"FFFFF  ",
        		"FFFFF  ",
        		"PFFP   ",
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
    	
        public TaigaMediumHouse2() {}

        public TaigaMediumHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaMediumHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaMediumHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Below lower door
            	{3,0,3, 3,0,3}, 
            	// Front wall
            	{1,1,3, 2,5,3}, {3,3,3, 3,5,3}, {4,1,3, 5,5,3}, {1,6,3, 1,6,3}, {3,6,3, 3,6,3}, {5,6,3, 5,6,3}, {1,7,3, 5,8,3}, 
            	// Back wall
            	{1,1,6, 5,1,6}, {1,2,6, 1,2,6}, {3,2,6, 3,2,6}, {5,2,6, 5,2,6}, {1,3,6, 5,5,6}, {1,6,6, 1,6,6}, {3,6,6, 3,6,6}, {5,6,6, 5,6,6}, {1,7,6, 5,8,6}, 
            	// Left wall
            	{1,1,4, 1,4,5}, {1,5,4, 1,6,4}, {1,7,4, 1,9,5}, 
            	// Right wall
            	{5,1,4, 5,9,5}, 
            	// Floor
            	{2,0,4, 4,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Lower antechamber
            	{3,3,2, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left wall
            	{2,1,1, 2,2,2}, 
            	// Right wall
            	{4,1,1, 4,2,2}, 
            	// Floor
            	{3,0,1, 3,0,2}, 
            	// Above door
            	{3,3,1, 3,3,1}, 
            	// Top of stairs
            	{0,4,5, 0,4,5}, 
            	// Loft floor
            	{2,4,4, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Lower level exterior
            	{3,3,0, 2}, 
            	// Lower level interior
            	{3,3,4, 0}, 
            	// Floor 2 entrance
            	{0,6,4, 3}, 
            	// Floor 2 interior
            	{2,9,4, 1}, {2,9,5, 1}, {4,9,4, 3}, {4,9,5, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Stairway
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Basement bench
        		{0,1,1, 3}, {0,1,2, 6}, 
        		{0,2,2, 3}, {0,2,3, 6}, 
        		{0,3,3, 3}, {0,3,4, 6}, 
        		{0,4,4, 3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{1,2,0, 1,2,2}, 
            	{2,3,0, 2,3,2}, 
            	{3,4,0, 3,4,2}, 
            	{4,3,0, 4,3,2}, 
            	{5,2,0, 5,2,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{0,8,2, 6,8,2}, 
            	{0,9,3, 6,9,3}, 
            	{0,10,4, 6,10,4}, 
            	{0,10,5, 6,10,5}, 
            	{0,9,6, 6,9,6}, 
            	{0,8,7, 6,8,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		{2,6,3}, {4,6,3}, 
        		{2,6,6}, {4,6,6}, 
        		{2,2,6}, {4,2,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{1,6,2, 2}, {3,6,2, 2}, {5,6,2, 2}, 
            	{1,6,7, 0}, {3,6,7, 0}, {5,6,7, 0}, 
            	{1,2,7, 0}, {3,2,7, 0}, {5,2,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 2, 1, 0}, 
            	{3,1,3, 2, 1, 0}, 
            	{1,5,5, 3, 1, 0}, 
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
            	{3,1,5, 1, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // 11 is blue
            	{3,5,4, 3, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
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
            
            
            // Crafting Table
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCraftingTableBlock = (Block)blockObject[0]; int biomeCraftingTableMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeCraftingTableBlock, biomeCraftingTableMeta, 4,1,5, structureBB);
            
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 2;
        	int chestV = 5;
        	int chestW = 4;
        	int chestO = 0; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
        		{0, GROUND_LEVEL, -1}, 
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
	        			{4,1,4, -1, 0},
	        			{3,5,5, -1, 0},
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
    
    public static class TaigaMediumHouse3 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"             ",
        		"FFFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		" FFFFFFFFFFF ",
        		"  FFF   FFF  ",
        		"  FFF   FFF  ",
        		"   P     P   ",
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
    	
        public TaigaMediumHouse3() {}

        public TaigaMediumHouse3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaMediumHouse3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaMediumHouse3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{6, 1, 1},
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
            	// Left wall
            	{1,1,3, 1,3,6}, {1,4,4, 1,4,5}, 
            	// Right wall
            	{11,1,3, 11,3,6}, {11,4,4, 11,4,5}, 
            	// Front wall
            	{5,1,3, 7,1,3}, {5,2,3, 5,2,3}, {7,2,3, 7,2,3}, {5,3,3, 7,3,3}, 
            	// Back wall
            	{2,1,6, 10,1,6}, {2,2,6, 2,2,6}, {4,2,6, 5,2,6}, {7,2,6, 8,2,6}, {10,2,6, 10,2,6}, {2,3,6, 10,3,6}, 
            	// Left entrance
            	{3,0,1, 3,0,2}, 
            	// Right entrance
            	{9,0,1, 9,0,2}, 
            	// Floor
            	{2,0,3, 4,0,5}, {5,0,4, 7,0,5}, {8,0,3, 10,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks, part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left front wall
            	{2,1,1, 4,3,1}, {3,4,1, 3,4,2}, 
            	// Rigth front wall
            	{8,1,1, 10,3,1}, {9,4,1, 9,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Left front
            	{3,3,0, 2}, 
            	// Right front
            	{9,3,0, 2}, 
            	// Interior
            	{3,3,2, 0}, {6,3,4, 0}, {9,3,2, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Left entrance
            	{2,1,2, 2,3,2}, {4,1,2, 4,3,2}, 
            	// Right entrance
            	{8,1,2, 8,3,2}, {10,1,2, 10,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chairs
        		{5,1,5, 1}, {7,1,5, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Left awning
            	{1,3,0, 1,3,2}, 
            	{2,4,0, 2,4,2}, 
            	{3,5,0, 3,5,3}, 
            	{4,4,0, 4,4,2}, 
            	{5,3,0, 5,3,2}, 
            	// Right awning
            	{7,3,0, 7,3,2}, 
            	{8,4,0, 8,4,2}, 
            	{9,5,0, 9,5,3}, 
            	{10,4,0, 10,4,2}, 
            	{11,3,0, 11,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	{0,3,2, 0,3,2}, {12,3,2, 12,3,2}, 
            	{0,4,3, 12,4,3}, 
            	{0,5,4, 12,5,4}, 
            	{0,5,5, 12,5,5}, 
            	{0,4,6, 12,4,6}, 
            	{0,3,7, 12,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{3,2,6}, {6,2,6}, {9,2,6}, 
        		// Front window
        		{6,2,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Front Shutters
            	{5,2,2, 2}, {7,2,2, 2}, 
            	// Back Shutters
            	{2,2,7, 0}, 
            	{4,2,7, 0}, 
            	{5,2,7, 0}, 
            	{7,2,7, 0}, 
            	{8,2,7, 0}, 
            	{10,2,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Tables
            	{3,1,5}, 
            	{6,1,5}, 
            	{9,1,5}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Flat)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Tables
            	{3,2,5, 1}, 
            	{6,2,5, 2}, 
            	{9,2,5, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, false), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 2, 1, 1}, 
            	{9,1,1, 2, 1, 0}, 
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
            	{2,1,4, 2, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // 11 is blue
            	{10,1,4, 2, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // 11 is blue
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
            
            
            // Crafting Table
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCraftingTableBlock = (Block)blockObject[0]; int biomeCraftingTableMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeCraftingTableBlock, biomeCraftingTableMeta, 10,1,3, structureBB);
            
            
            // Bookshelves
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.bookshelf, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeBookshelfBlock = (Block)blockObject[0]; int biomeBookshelfMeta = (Integer)blockObject[1];
            for (int[] uvwuvw : new int[][]{
        		{2,4,4, 2,4,5}, 
        		{10,4,4, 10,4,5}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeBookshelfBlock, biomeBookshelfMeta, biomeBookshelfBlock, biomeBookshelfMeta, false);
            }
            
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 2;
        	int chestV = 1;
        	int chestW = 3;
        	int chestO = 1; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,1,6, 1},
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
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{3, GROUND_LEVEL, -1}, 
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
            	
            	if (VillageGeneratorConfigHandler.spawnVillagersInResidences)
            	{
	            	int[][] villagerPositions = new int[][]{
	        			{4,1,4, -1, 0},
	        			{8,1,4, -1, 0},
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
    
    
    // --- Medium House 4 --- //
    
    public static class TaigaMediumHouse4 extends StructureVillageVN.VNComponent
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
        		"    P    ",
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
    	
        public TaigaMediumHouse4() {}

        public TaigaMediumHouse4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaMediumHouse4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaMediumHouse4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Chimney
            	{4,2,4, 4,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
            // Campfire
        	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), this.coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{
            	{4,4,4}, 
            	})
            {
        		this.placeBlockAtCurrentPosition(world, campfireBlock, campfireMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Front door entrance
            	{4,0,1, 4,0,1}, 
            	// Front wall
            	{2,1,1, 3,2,1}, {3,3,1, 5,3,1}, {5,1,1, 6,2,1}, 
            	// Back wall
            	{2,1,7, 6,1,7}, {2,2,7, 2,2,7}, {4,2,7, 4,2,7}, {6,2,7, 6,2,7}, {3,3,7, 5,3,7}, 
            	// Left wall
            	{1,1,2, 1,2,6}, 
            	// Right wall
            	{7,1,2, 7,2,6}, 
            	// Floor
            	{4,0,3, 4,0,3}, 
            	// Chimney
            	{3,5,3, 5,5,3}, {3,5,5, 5,5,5}, {3,5,4, 3,5,4}, {5,5,4, 5,5,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{4,0,2, 4,0,2}, 
            	{2,0,2, 3,0,6}, 
            	{5,0,2, 6,0,6}, 
            	{4,0,5, 4,0,6}, 
            	{4,1,6, 4,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,1,1, 1,2,1}, {7,1,1, 7,2,1}, 
            	{1,1,7, 1,2,7}, {7,1,7, 7,2,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,2,0, 0,2,8}, 
            	{1,3,0, 1,3,8}, 
            	{2,4,0, 2,4,8}, 
            	{3,5,0, 3,5,2}, {3,5,6, 3,5,8}, 
            	{4,5,0, 4,5,2}, {4,5,6, 4,5,8}, 
            	{5,5,0, 5,5,2}, {5,5,6, 5,5,8}, 
            	{6,4,0, 6,4,8}, 
            	{7,3,0, 7,3,8}, 
            	{8,2,0, 8,2,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	// Front
            	{3,4,1, 5,4,1}, 
            	{2,3,1, 2,3,1}, {6,3,1, 6,3,1}, 
            	// Back
            	{3,4,7, 5,4,7}, 
            	{2,3,7, 2,3,7}, {6,3,7, 6,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{4,4,0, 2}, 
            	// Back
            	{4,4,8, 0}, 
            	// Chimney
            	{4,2,3, 2}, {3,2,4, 3}, {5,2,4, 1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chairs
        		{2,1,2, 1}, {2,1,3, 1}, 
        		{6,1,2, 0}, {6,1,3, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chimney bottom
        		{3,4,3, 5,4,3, 7}, {3,4,5, 5,4,5, 6}, {3,4,4, 3,4,4, 4}, {5,4,4, 5,4,4, 5}, 
        		// Chimney top
        		{3,6,3, 5,6,3, 3}, {3,6,5, 5,6,5, 2}, {3,6,4, 3,6,4, 0}, {5,6,4, 5,6,4, 1}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{3,2,7}, {5,2,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Back Shutters
            	{2,2,8, 0}, 
            	{4,2,8, 0}, 
            	{6,2,8, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
        	
        	// Furnaces
            for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,1,4, 2}, 
            	})
            {
                this.placeBlockAtCurrentPosition(world, Blocks.furnace, 0, uvwo[0], uvwo[1], uvwo[2], structureBB);
                world.setBlockMetadataWithNotify(this.getXWithOffset(uvwo[0], uvwo[2]), this.getYWithOffset(uvwo[1]), this.getZWithOffset(uvwo[0], uvwo[2]), StructureVillageVN.chooseFurnaceMeta(uvwo[3], this.coordBaseMode), 2);
            }
            
            
            // Trapdoor (Bottom Upright)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Furnace
            	{3,1,4, 3}, 
            	{4,1,5, 0}, 
            	{5,1,4, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{4,1,1, 2, 1, 0}, 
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
            	{3,1,6, 1, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
            	{5,1,6, 3, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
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
	        			{3,1,2, -1, 0},
	        			{6,1,4, -1, 0},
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
    
    public static class TaigaShepherdsHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"  FFFFFFF  ",
        		"  FFFFFFF  ",
        		"  FFFFFFF  ",
        		"  FFFFFFF  ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" F F F F F ",
        		"   P   P   ",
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
    	
        public TaigaShepherdsHouse1() {}

        public TaigaShepherdsHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaShepherdsHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaShepherdsHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{0,1,8},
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
            			VillageGeneratorConfigHandler.villagePileRestrictionLevel < 1,
            			VillageGeneratorConfigHandler.allowTaigaTroughs && !VillageGeneratorConfigHandler.restrictTaigaTroughs);
            	this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);
            }
        	
        	
        	// Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,2, 9,1,2}, {1,2,2, 2,2,2}, {4,2,2, 6,2,2}, {8,2,2, 9,2,2}, 
            	// Back wall
            	{1,1,5, 9,1,5}, {1,2,5, 4,2,5}, {6,2,5, 9,2,5}, 
            	// Left wall
            	{1,1,3, 1,2,4}, 
            	// Right wall
            	{9,1,3, 9,2,4}, 
            	// Pen
            	{2,1,6, 2,1,9}, {3,1,9, 7,1,9}, {8,1,6, 8,1,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Front left wall
            	{2,3,2, 3,4,2}, {3,5,2, 3,5,2}, 
            	// Between
            	{5,3,2, 5,3,2}, 
            	// Front right wall
            	{7,3,2, 8,4,2}, {7,5,2, 7,5,2}, 
            	// Back left wall
            	{2,3,5, 4,4,5}, {3,5,5, 3,5,5}, 
            	// Back right wall
            	{6,3,5, 8,4,5}, {7,5,5, 7,5,5}, 
            	// Leftmost wall
            	{1,3,2, 1,4,5}, 
            	// Rightmost wall
            	{9,3,2, 9,4,5}, 
            	// Floor
            	{2,1,3, 8,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Pen
            	{2,2,6}, {2,2,7}, {2,2,8}, {2,2,9}, 
            	{3,2,9}, {4,2,9}, {5,2,9}, {6,2,9}, {7,2,9}, 
            	{8,2,6}, {8,2,7}, {8,2,8}, {8,2,9}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
            
            // Logs (Along), part 1
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Center roof beam
            	{5,4,0, 5,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Left Front
            	{3,5,1, 2}, 
            	// Right Front
            	{7,5,1, 2}, 
            	// Interior
            	{4,4,3, 3}, {6,4,3, 1}, 
            	// Yard
            	{2,3,9, -1}, {8,3,9, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Planks, part 2
            for(int[] uvwuvw : new int[][]{
            	// Front left wall
            	{4,3,2, 4,4,2}, 
            	// Front right wall
            	{6,3,2, 6,4,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Posts
            	{1,1,1, 1,3,1}, {5,1,1, 5,3,1}, {9,1,1, 9,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along), part 2
            for (int[] uw : new int[][]{
            	// Roof
            	{0,3,0, 0,3,6}, 
            	{1,4,0, 1,4,6}, 
            	{2,5,0, 2,5,6}, 
            	{3,6,0, 3,6,6}, 
            	{4,5,0, 4,5,6}, 
            	{6,5,0, 6,5,6}, 
            	{7,6,0, 7,6,6}, 
            	{8,5,0, 8,5,6}, 
            	{9,4,0, 9,4,6}, 
            	{10,3,0, 10,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	// Front
            	{2,4,1, 4,4,1}, {6,4,1, 8,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Entrance
        		{3,1,1, 3,1,1, 3}, {7,1,1, 7,1,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);	
            }
        	
        	
        	// Grass
            for (int[] uw : new int[][]{
            	// Front
            	{3,1,6, 7,1,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
            
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{3,3,5}, {7,3,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Back Shutters
            	{2,3,6, 0}, 
            	{4,3,6, 0}, 
            	{6,3,6, 0}, 
            	{8,3,6, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwo[3], this.coordBaseMode, true, true), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
        	
            // Table
        	for (int[] uvwuvwo : new int[][]{
        		{8,2,3, 0}, 
        		{8,2,4, 0}, 
        		})
            {
                Object[][] tableComponentObjects = ModObjects.chooseModWoodenTable(this.materialType.woodMeta, uvwuvwo[3], this.coordBaseMode);
        		for (int i=1; i>=0; i--)
        		{
        			this.placeBlockAtCurrentPosition(world, (Block)tableComponentObjects[i][0], (Integer)tableComponentObjects[i][1], uvwuvwo[0], uvwuvwo[1]+1-i, uvwuvwo[2], structureBB);
        		}
            }
        	
        	
            // Loom
        	blockObject = ModObjects.chooseModLoom(1, this.coordBaseMode, this.materialType.woodMeta); Block loomBlock = (Block) blockObject[0]; int loomMeta = (Integer) blockObject[1];
            for(int[] uvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Back Shutters
            	{2,2,3}, 
            	{2,2,4}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, loomBlock, loomMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
        	// Carpet
        	for(int[] uvwm : new int[][]{
        		{4,2,3, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{5,2,4, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{6,2,3, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{4,2,4, (GeneralConfig.useVillageColors ? this.townColor4 : 0)}, // 0 is white
        		{5,2,3, (GeneralConfig.useVillageColors ? this.townColor4 : 0)}, // 0 is white
        		{6,2,4, (GeneralConfig.useVillageColors ? this.townColor4 : 0)}, // 0 is white
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.carpet, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,2, 2, 1, 1}, 
            	{7,2,2, 2, 1, 0}, 
            	{5,2,5, 0, 1, 0}, 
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
        	
        	
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 3+random.nextInt(5);
            	int v = 2;
            	int w = 3+random.nextInt(2);
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 3, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
                
            	if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<1)
            	{
	                // Sheep in the yard
	            	for (int[] uvw : new int[][]{
	        			{6, 2, 8},
	        			})
	        		{
	            		EntityLiving animal = new EntitySheep(world);
	            		
	                    animal.setLocationAndAngles((double)this.getXWithOffset(uvw[0], uvw[2]) + 0.5D, (double)this.getYWithOffset(uvw[1]) + 0.5D, (double)this.getZWithOffset(uvw[0], uvw[2]) + 0.5D, random.nextFloat()*360F, 0.0F);
	                    world.spawnEntityInWorld(animal);
	                    
	                    // Dirt block underneath
	                    //this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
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
    
    public static class TaigaSmallFarm1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFF FF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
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
    	
        public TaigaSmallFarm1() {}

        public TaigaSmallFarm1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaSmallFarm1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaSmallFarm1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Rim
            	{0,1,0, 2,1,0}, {4,1,0, 6,1,0}, 
            	{0,1,1, 0,1,6}, {6,1,1, 6,1,6}, 
            	{0,1,7, 6,1,7}, 
            	// Insets
            	{1,1,5, 1,1,5}, {2,1,3, 2,1,3}, {3,1,1, 3,1,1}, {5,1,5, 5,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
            
            // Dirt
            for(int[] uvw : new int[][]{
            	{1,0,1}, {1,1,3}, {1,0,6}, 
            	{2,1,6}, 
            	{3,0,3}, 
            	{4,1,3}, 
            	{5,0,1}, {5,1,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{2,2,0, 2,2,0}, 
            	{4,2,0, 4,2,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	{2,3,0, -1}, {4,3,0, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
                        
            // Moist Farmland
            for(int[] uvw : new int[][]{
            	{1,1,2, 7}, 
            	{1,1,4, 7}, 
            	{2,1,1, 7}, 
            	{2,1,2, 7}, 
            	{2,1,4, 7}, 
            	{2,1,5, 7}, 
            	{3,1,2, 7}, 
            	{3,1,4, 7}, 
            	{3,1,5, 7}, 
            	{3,1,6, 7}, 
            	{4,1,1, 7}, 
            	{4,1,2, 7}, 
            	{4,1,4, 7}, 
            	{4,1,6, 7}, 
            	{5,1,2, 7}, 
            	{5,1,4, 7}, 
            	{5,1,6, 7}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.wheat, uvw[3], uvw[0], uvw[1]+1, uvw[2], structureBB); 
            	this.placeBlockAtCurrentPosition(world, Blocks.farmland, 7, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
            // Pumpkin 
            for(int[] uvw : new int[][]{
            	{1,2,3}, 
            	{2,2,6}, 
            	{4,2,3}, 
            	{5,2,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.pumpkin, random.nextInt(3), uvw[0], uvw[1], uvw[2], structureBB); // Random pumpkin orientation
            }
            
            
            // Pumpkin stem
            for(int[] uvw : new int[][]{
            	{1,2,2}, {1,2,4}, 
            	{2,2,1}, {2,2,2}, {2,2,4}, {2,2,5}, 
            	{3,2,2}, {3,2,4}, {3,2,5}, {3,2,6}, 
            	{4,2,1}, {4,2,2}, {4,2,4}, {4,2,6}, 
            	{5,2,2}, {5,2,4}, {5,2,6}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.pumpkin_stem, 7, uvw[0], uvw[1], uvw[2], structureBB); // Random pumpkin orientation
            }
            
            
            // Water
            for(int[] uvw : new int[][]{
            	{1,1,1}, 
            	{1,1,6}, 
            	{3,1,3}, 
            	{4,1,5}, 
            	{5,1,1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, Blocks.water, 0, uvw[0], uvw[1], uvw[2], structureBB); 
            }
            
            
            // Attempt to add GardenCore Compost Bins. If this fails, place a pumpkin instead.
            Block compostBin = ModObjects.chooseModComposterBlock();
            for(int[] uvw : new int[][]{
            	{2,2,3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeDirtBlock, biomeDirtMeta, uvw[0], uvw[1]-1, uvw[2], structureBB);
            	if (compostBin != null)
                {
                	this.placeBlockAtCurrentPosition(world, compostBin, 0, uvw[0], uvw[1], uvw[2], structureBB);
                }
            	else
            	{
            		this.placeBlockAtCurrentPosition(world, Blocks.pumpkin, random.nextInt(3), uvw[0], uvw[1], uvw[2], structureBB);
            	}
            }
            
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Walkway
        		{3,1,0, 3,1,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
    		// Entities
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	
            	// Villager
            	int u = 1+random.nextInt(5);
            	int v = 2;
            	int w = random.nextBoolean() ? 2:4;
            	
            	EntityVillager entityvillager = StructureVillageVN.makeVillagerWithProfession(world, random, 0, 1, 0);
    			
    			entityvillager.setLocationAndAngles((double)this.getXWithOffset(u, w) + 0.5D, (double)this.getYWithOffset(v) + 0.5D, (double)this.getZWithOffset(u, w) + 0.5D, random.nextFloat()*360F, 0.0F);
                world.spawnEntityInWorld(entityvillager);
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
    
    
    // --- Small House 1 --- //
    
    public static class TaigaSmallHouse1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" F   F ",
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
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaSmallHouse1() {}

        public TaigaSmallHouse1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaSmallHouse1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaSmallHouse1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,1,3, 4,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	// Front
            	{2,5,1, 4,5,2}, 
            	// Back
            	{2,5,6, 4,5,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{2,1,1, 2,1,1}, {4,1,1, 4,1,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front posts
            	{2,2,1, -1}, {4,2,1, -1}, 
            	// Interior
            	{3,5,3, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,2, 2,4,2}, {3,1,2, 3,1,2}, {3,4,2, 3,4,2}, {3,6,2, 3,6,2}, {4,1,2, 4,4,2}, 
            	// Back wall
            	{2,1,6, 4,2,6}, {2,3,6, 2,3,6}, {4,3,6, 4,3,6}, {2,4,6, 4,4,6}, {3,6,6, 3,6,6}, 
            	// Left wall
            	{1,1,3, 1,2,5}, {1,3,3, 1,3,3}, {1,3,5, 1,3,5}, {1,4,3, 1,4,5}, 
            	// Right wall
            	{5,1,3, 5,2,5}, {5,3,3, 5,3,3}, {5,3,5, 5,3,5}, {5,4,3, 5,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	{1,1,1, 1,4,2}, {5,1,1, 5,4,2}, 
            	{1,1,6, 1,4,7}, {5,1,6, 5,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,4,0, 0,4,8}, 
            	{1,5,0, 1,5,8}, 
            	{2,6,0, 2,6,8}, 
            	{3,7,0, 3,7,8}, 
            	{4,6,0, 4,6,8}, 
            	{5,5,0, 5,5,8}, 
            	{6,4,0, 6,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chair
        		{2,2,4, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
        	
        	// Hanging Sign (Blank)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wall_sign, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWallSignBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		// Chair arm rests
        		{2,2,3, 2}, {2,2,5, 0}, 
        		})
            {
                int signX = this.getXWithOffset(uvwo[0], uvwo[2]);
                int signY = this.getYWithOffset(uvwo[1]);
                int signZ = this.getZWithOffset(uvwo[0], uvwo[2]);
                
            	world.setBlock(signX, signY, signZ, biomeWallSignBlock, StructureVillageVN.getSignRotationMeta(uvwo[3], this.coordBaseMode, true), 2); // Facing away from you
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stairs
        		{3,1,1, 3,1,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{1,3,4}, {3,3,6}, {5,3,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{0,3,3, 3}, {0,3,5, 3}, 
            	{6,3,3, 1}, {6,3,5, 1}, 
            	{2,3,7, 0}, {4,3,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,2,2, 2, 1, 0}, 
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
            	{4,2,4, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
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
	        			{4,2,3, -1, 0},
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
    
    public static class TaigaSmallHouse2 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaSmallHouse2() {}

        public TaigaSmallHouse2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaSmallHouse2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaSmallHouse2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{3,1,2, 3,1,4}, {2,1,3, 2,1,3}, {4,1,3, 4,2,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{2,1,0, 2,1,0}, {4,1,0, 4,1,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front posts
            	{2,2,0, -1}, {4,2,0, -1}, 
            	// Interior
            	{4,3,3, -1}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,1, 1,4,1}, {2,1,1, 2,5,1}, {3,1,1, 3,1,1}, {3,4,1, 3,6,1}, {4,1,1, 4,5,1}, {5,1,1, 5,4,1}, 
            	// Back wall
            	{1,1,5, 1,4,5}, {2,1,5, 2,5,5}, {3,1,5, 3,2,5}, {3,4,5, 3,6,5}, {4,1,5, 4,5,5}, {5,1,5, 5,4,5}, 
            	// Left wall
            	{1,1,2, 1,2,4}, {1,3,2, 1,3,2}, {1,3,4, 1,3,4}, {1,4,2, 1,4,4},
            	// Right wall
            	{5,1,2, 5,2,4}, {5,3,2, 5,3,2}, {5,3,4, 5,3,4}, {5,4,2, 5,4,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floors
            	{2,1,2, 2,1,2}, {4,1,2, 4,1,2}, 
            	{2,1,4, 2,1,4}, {4,1,4, 4,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,4,0, 0,4,6}, 
            	{1,5,0, 1,5,6}, 
            	{2,6,0, 2,6,6}, 
            	{3,7,0, 3,7,6}, 
            	{4,6,0, 4,6,6}, 
            	{5,5,0, 5,5,6}, 
            	{6,4,0, 6,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Chair
        		{4,2,2, 0}, {4,2,4, 0}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stairs
        		{3,1,0, 3,1,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{1,3,3}, {3,3,5}, {5,3,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{0,3,2, 3}, {0,3,4, 3}, 
            	{6,3,2, 1}, {6,3,4, 1}, 
            	{2,3,6, 0}, {4,3,6, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,3, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{1,1,0, 1},
            	{5,1,0, 0},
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
    
    public static class TaigaSmallHouse3 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"  FFF  ",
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
    	
        public TaigaSmallHouse3() {}

        public TaigaSmallHouse3(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaSmallHouse3 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaSmallHouse3(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	// Floors
            	{1,0,1, 1,3,1}, {5,0,1, 5,3,1}, 
            	{1,0,5, 1,3,5}, {5,0,5, 5,3,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,3,1, 4,4,1}, {3,5,1, 3,5,1}, 
            	// Back wall
            	{2,3,5, 4,4,5}, {3,5,5, 3,5,5}, 
            	// Left wall
            	{1,0,2, 1,1,4}, {1,2,2, 1,2,2}, {1,2,4, 1,2,4}, {1,3,2, 1,3,4}, 
            	// Right wall
            	{5,0,2, 5,1,4}, {5,2,2, 5,2,2}, {5,2,4, 5,2,4}, {5,3,2, 5,3,4}, 
            	// Floor
            	{2,0,1, 4,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,3,0, 0,3,6}, 
            	{1,4,0, 1,4,6}, 
            	{2,5,0, 2,5,6}, 
            	{3,6,0, 3,6,6}, 
            	{4,5,0, 4,5,6}, 
            	{5,4,0, 5,4,6}, 
            	{6,3,0, 6,3,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{2,0,0, 2,1,0}, {4,0,0, 4,1,0}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front posts
            	{2,2,0, -1}, {4,2,0, -1}, 
            	// Interior
            	{3,4,2, 0}, {3,4,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{2,1,1, 2,2,1}, {4,1,1, 4,2,1},
            	// Back wall
            	{2,1,5, 4,1,5}, {2,2,5, 2,2,5}, {4,2,5, 4,2,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Bench
        		{2,1,3, 1}, {2,1,4, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stairs
        		{3,0,0, 3,0,0, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{1,2,3}, {3,2,5}, {5,2,3}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{0,2,2, 3}, {0,2,4, 3}, 
            	{6,2,2, 1}, {6,2,4, 1}, 
            	{2,2,6, 0}, {4,2,6, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 2, 1, 1}, 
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
            	{4,1,3, 2, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // 11 is blue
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
            
            
            // Crafting Table
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCraftingTableBlock = (Block)blockObject[0]; int biomeCraftingTableMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeCraftingTableBlock, biomeCraftingTableMeta, 2,1,2, structureBB);
            
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 4;
        	int chestV = 1;
        	int chestW = 2;
        	int chestO = 3; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
    
    
    // --- Small House 4 --- //
    
    public static class TaigaSmallHouse4 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"       ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		" FFFFF ",
        		"  FFF  ",
        		"  FFF  ",
        		"   P   ",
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
    	
        public TaigaSmallHouse4() {}

        public TaigaSmallHouse4(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaSmallHouse4 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaSmallHouse4(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Cobblestone
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,1,3, 2,3,3}, {3,0,3, 3,0,3}, {4,1,3, 5,3,3}, 
            	// Back wall
            	{1,1,6, 5,1,6}, {1,2,6, 1,2,6}, {3,2,6, 3,2,6}, {5,2,6, 5,2,6}, {1,3,6, 5,3,6}, 
            	// Left wall
            	{1,1,4, 1,4,5}, 
            	// Right wall
            	{5,1,4, 5,4,5}, 
            	// Floor
            	{2,0,4, 4,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{3,0,1, 3,0,2},
            	// Left wall
            	{2,1,1, 2,3,2}, 
            	// Right wall
            	{4,1,1, 4,3,2}, 
            	// Ceiling
            	{3,3,1, 3,4,2},
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{1,3,0, 1,3,2}, 
            	{2,4,0, 2,4,2}, 
            	{3,5,0, 3,5,3}, {3,4,3, 3,4,3}, 
            	{4,4,0, 4,4,2}, 
            	{5,3,0, 5,3,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,3,2, 0,3,2}, {6,3,2, 6,3,2}, 
            	{0,4,3, 2,4,3}, {4,4,3, 6,4,3}, 
            	{0,5,4, 6,5,5}, 
            	{0,4,6, 6,4,6}, 
            	{0,3,7, 6,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{3,3,0, 2}, 
            	// Interior
            	{3,4,4, 0}, 
            	{3,4,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Windows
        	for (int[] uw : new int[][]{
        		// Back windows
        		{2,2,6}, {4,2,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Shutters
            	{1,2,7, 0}, {3,2,7, 0}, {5,2,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,1, 2, 1, 0}, 
            	{3,1,3, 2, 1, 0}, 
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
            	{4,1,4, 2, GeneralConfig.useVillageColors ? this.townColor2 : 11}, // 11 is blue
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
            
            
            // Crafting Table
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.crafting_table, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCraftingTableBlock = (Block)blockObject[0]; int biomeCraftingTableMeta = (Integer)blockObject[1];
            this.placeBlockAtCurrentPosition(world, biomeCraftingTableBlock, biomeCraftingTableMeta, 2,1,5, structureBB);
            
            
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
	        			{2,1,4, -1, 0},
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
    
    public static class TaigaSmallHouse5 extends StructureVillageVN.VNComponent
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
    	public static final int STRUCTURE_HEIGHT = 8;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaSmallHouse5() {}

        public TaigaSmallHouse5(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaSmallHouse5 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaSmallHouse5(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{2,1,2, 2,5,2}, {3,1,2, 3,1,2}, {3,4,2, 3,6,2}, {4,1,2, 4,5,2}, 
            	// Back wall
            	{2,1,6, 2,5,6}, {3,1,6, 3,2,6}, {3,4,6, 3,6,6}, {4,1,6, 4,5,6}, 
            	// Left wall
            	{1,1,2, 1,4,3}, {1,1,4, 1,2,4}, {1,4,4, 1,4,4}, {1,1,5, 1,4,6}, 
            	// Right wall
            	{5,1,2, 5,4,3}, {5,1,4, 5,2,4}, {5,4,4, 5,4,4}, {5,1,5, 5,4,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floor
            	{2,1,3, 4,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            

            // Logs (Vertical)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Floors
            	{1,1,1, 1,4,1}, {5,1,1, 5,4,1}, 
            	// Floors
            	{1,1,7, 1,4,7}, {5,1,7, 5,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeLogVertBlock, biomeLogVertMeta, biomeLogVertBlock, biomeLogVertMeta, false);	
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,4,0, 0,4,8}, 
            	{1,5,0, 1,5,8}, 
            	{2,6,0, 2,6,8}, 
            	{3,7,0, 3,7,8}, 
            	{4,6,0, 4,6,8}, 
            	{5,5,0, 5,5,8}, 
            	{6,4,0, 6,4,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{3,4,1, 2}, 
            	// Interior
            	{3,4,3, 0}, 
            	{3,4,5, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Back windows
        		{1,3,4}, 
        		{3,3,6}, 
        		{5,3,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Left shutters
            	{0,3,3, 3}, {0,3,5, 3}, 
            	// Right shutters
            	{6,3,3, 1}, {6,3,5, 1}, 
            	// Back shutters
            	{2,3,7, 0}, {4,3,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stairs
        		{4,2,5, 4,2,5, 3}, 
        		{3,1,1, 3,1,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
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
            
            
            // Beds
            for (int[] uvwoc : new int[][]{ // u, v, w, orientation, color meta
            	// Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	{2,2,4, 2, GeneralConfig.useVillageColors ? this.townColor : 10}, // 10 is purple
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
        	int chestW = 3;
        	int chestO = 1; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{2,1,1, 1},
            	{4,1,1, 1},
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
    
    
    // --- Tannery --- //
    
    public static class TaigaTannery1 extends StructureVillageVN.VNComponent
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
        		"      F  ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 6;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 4;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaTannery1() {}

        public TaigaTannery1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaTannery1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaTannery1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Front posts
            	{5,0,1, 5,0,1}, {7,0,1, 7,0,1}, 
            	// Left wall
            	{1,0,3, 1,2,6}, 
            	// Right wall
            	{7,0,3, 7,2,6}, 
            	// Floor
            	{2,0,3, 6,0,6}, 
            	// Ceiling
            	{4,4,4, 4,4,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,2,1, 0,2,8}, 
            	{1,3,1, 1,3,8}, 
            	{2,4,1, 2,4,8}, 
            	{3,5,1, 5,5,8}, 
            	{6,4,1, 6,4,8}, 
            	{7,3,1, 7,3,8}, 
            	{8,2,1, 8,2,8}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Front
            	{5,1,1, -1}, {7,1,1, -1}, 
            	// Interior
            	{4,4,3, 2}, 
            	{4,4,6, 0}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Front wall
            	{1,0,2, 7,0,2}, {1,1,2, 5,1,2}, {7,1,2, 7,1,2}, {1,2,2, 2,2,2}, {4,2,2, 5,2,2}, {7,2,2, 7,2,2}, {2,3,2, 6,3,2}, {3,4,2, 5,4,2}, 
            	// Back wall
            	{1,0,7, 7,1,7}, {1,2,7, 2,2,7}, {4,2,7, 4,2,7}, {6,2,7, 7,2,7}, {2,3,7, 6,3,7}, {3,4,7, 5,4,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
        	
        	
        	// Grass
            for (int[] uw : new int[][]{
            	// Planter
            	{1,0,1, 4,0,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{3,2,2}, 
        		// Back windows
        		{3,2,7}, {5,2,7}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Front shutters
            	{2,2,1, 2}, {4,2,1, 2}, 
            	// Back shutters
            	{2,2,8, 0}, {4,2,8, 0}, {6,2,8, 0}, 
            	// Planter
            	{0,0,1, 3}, {1,0,0, 2}, {2,0,0, 2}, {3,0,0, 2}, {4,0,0, 2}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 2;
        	int chestV = 1;
        	int chestW = 6;
        	int chestO = 1; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
            
            
            // Trapdoor (Bottom Upright)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Trough
            	{3,1,3, 2}, {4,1,4, 1}, {4,1,5, 1}, 
            	{3,1,6, 0}, {2,1,4, 3}, {2,1,5, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            // Water in the trough
            this.fillWithBlocks(world, structureBB, 3, 1, 4, 3, 1, 5, Blocks.water, Blocks.water, false);
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Front stairs
        		{6,0,1, 6,0,1, 3}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{6,1,2, 2, 1, 1}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
            // Cauldron
        	for (int[] uvwuvw : new int[][]{
        		{6,1,5}, 
        		{6,1,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.cauldron, 3, uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{1,1,1, 1},
            	{3,1,1, 1},
            	{4,1,1, 0},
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
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{2,1,1}, 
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
            
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u = 4+random.nextInt(2);
            	int v = 1;
            	int w = 3+random.nextInt(4);
            	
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
    
    public static class TaigaTemple1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"        F FFF",
        		"        FFFFF",
        		"    FFFFFFFFF",
        		"    FFFFFFFFF",
        		" FFFFFFFFFFFF",
        		" FFFFFFFFFFFF",
        		" FFFFFFFFFF  ",
        		" FFFFFFFFF   ",
        		" FFFFFFFFF   ",
        		"FFFFFFP      ",
        		"FFFFFPPP     ",
        };
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = foundationPattern[0].length();
    	public static final int STRUCTURE_DEPTH = foundationPattern.length;
    	public static final int STRUCTURE_HEIGHT = 14;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 1; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 5;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaTemple1() {}

        public TaigaTemple1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaTemple1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaTemple1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            
        	
        	// Cobblestone, part 1
            for(int[] uvwuvw : new int[][]{
            	// Under entry door
            	{6,0,2, 6,0,2}, 
            	// Front wall
            	{1,1,2, 2,2,2}, {3,1,2, 3,1,2}, {4,1,2, 5,2,2}, {7,1,2, 7,2,2}, {1,3,2, 7,3,2}, 
            	// Left wall
            	{1,1,3, 1,1,5}, {1,2,3, 1,2,3}, {1,2,5, 1,2,5}, {1,3,3, 1,4,5}, 
            	// Back wall
            	{1,1,6, 6,1,6}, {1,2,6, 1,2,6}, {3,2,6, 3,2,6}, {5,2,6, 6,2,6}, {1,3,6, 6,3,6}, 
            	// Ceiling block
            	{6,3,5, 6,3,5}, 
            	// Place for a torch
            	{7,4,4, 7,4,4}, 
            	// Left Floor
            	{2,0,3, 6,0,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }

            // Mossify once so that moss placed later won't rotate a hanging torch
    		this.mossify_low(world);
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{2,4,4, 1}, 
            	{7,3,5, 1}, 
            	{6,4,4, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Cobblestone, part 2
            for(int[] uvwuvw : new int[][]{
            	// Front right wall
            	{7,0,3, 7,3,4}, 
            	// Left section ceiling
            	{2,4,3, 7,4,3}, 
            	{1,5,4, 6,5,4}, 
            	{2,4,5, 6,4,5}, 
            	// Front section left wall
//            	{7,1,4, 7,3,4}, 
            	// Tower section
            	// Front wall
            	{8,1,4, 9,4,4}, {7,5,4, 9,6,4}, {7,7,4, 7,7,4}, {9,7,4, 9,7,4}, {7,8,4, 9,8,4}, {7,9,4, 7,9,4}, {9,9,4, 9,9,4}, {7,10,4, 9,10,4}, 
            	// Left wall
            	{6,1,7, 6,3,7}, {6,4,5, 6,6,7}, {6,7,5, 6,7,5}, {6,7,7, 6,7,7}, {6,8,5, 6,8,7}, {6,9,5, 6,9,5}, {6,9,7, 6,9,7}, {6,10,5, 6,10,7}, 
            	// Back wall
            	{7,1,8, 9,6,8}, {7,7,8, 7,7,8}, {9,7,8, 9,7,8}, {7,8,8, 9,8,8}, {7,9,8, 7,9,8}, {9,9,8, 9,9,8}, {7,10,8, 9,10,8}, 
            	// Right wall
            	{10,1,5, 10,6,7}, {10,7,5, 10,7,5}, {10,7,7, 10,7,7}, {10,8,5, 10,8,7}, {10,9,5, 10,9,5}, {10,9,7, 10,9,7}, {10,10,5, 10,10,7}, 
            	// Tower floor
            	{7,0,5, 9,0,7}, 
            	// Tower second floor
            	{7,5,5, 9,5,6}, {8,5,7, 9,5,7}, 
            	// Right torch spire
            	{11,1,6, 11,1,6}, {12,1,6, 12,2,6}, 
            	// Back torch spire
            	{8,1,9, 8,2,10}, 
            	// Flower pot stand
            	{9,1,6, 9,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Torch posts
            	{0,1,0, 0,1,0}, 
            	{12,3,6, 12,3,6}, 
            	{8,3,10, 8,3,10}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Torches, part 2
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior posts
            	{0,2,0, -1}, 
            	{12,4,6, -1}, 
            	{8,4,10, -1}, 
            	// Tower
            	{7,10,6, 1}, 
            	{9,10,6, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
        	
        	// Grass
            for (int[] uw : new int[][]{
            	// Planters
            	{2,1,1, 4,1,1}, 
            	{8,1,2, 8,1,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{3,2,2}, 
        		// Back windows
        		{2,2,6}, {4,2,6}, 
        		// Left windows
        		{1,2,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Back trough
            	{11,0,9, 11,0,9}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
        	
            
            // Ladder
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.ladder, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLadderBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 3:leftward, 1:rightward, 2:backward, 0:forward
        		{7,2,7, 7,5,7, 2},  
        		})
            {
        		this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), biomeLadderBlock, StructureVillageVN.chooseLadderMeta(uvwuvwo[6], this.coordBaseMode), false);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{8,2,3, 1}, 
            	{10,1,4, 1}, 
            	{12,1,5, 1}, 
            	{10,1,8, 1}, 
            	{12,1,10, 1}, 
            	{4,1,8, 1}, 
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
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Front shutters
            	{2,2,1, 2}, {4,2,1, 2}, 
            	// Left shutters
            	{0,2,3, 3}, {0,2,5, 3}, 
            	// Back shutters
            	{1,2,7, 0}, {3,2,7, 0}, {5,2,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom Upright)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Front planter
            	{2,1,0, 2}, {3,1,0, 2}, {4,1,0, 2}, 
            	{1,1,1, 3}, 
            	{5,1,1, 1}, 
            	// Right planter
            	{8,1,1, 2}, 
            	{9,1,2, 1}, {9,1,3, 1}, 
            	// Backyard trough
            	{11,1,8, 2}, 
            	{10,1,9, 3}, 
            	{12,1,9, 1}, 
            	{11,1,10, 0}, 
            	// Tower shutters
            	// Front
            	{7,7,3, 2}, {9,7,3, 2}, {7,9,3, 2}, {9,9,3, 2}, 
            	// Back
            	{7,7,9, 0}, {9,7,9, 0}, {7,9,9, 0}, {9,9,9, 0}, 
            	// Left
            	{5,7,5, 3}, {5,7,7, 3}, {5,9,5, 3}, {5,9,7, 3}, 
            	// Right
            	{11,7,5, 1}, {11,7,7, 1}, {11,9,5, 1}, {11,9,7, 1}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            // Water in the trough
//            this.placeBlockAtCurrentPosition(world, Blocks.water, 0, 11, 1, 9, structureBB);
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Interior
        		{2,1,3, 2,1,3, 1}, {2,1,5, 2,1,5, 1}, 
        		// Torch wing
        		{11,2,6, 11,2,6, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Tower windows
            	{8,7,4}, {6,7,6}, {8,7,8}, {10,7,6}, 
            	{8,9,4}, {6,9,6}, {8,9,8}, {10,9,6}, 
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
            
            // Wood with bark on all sides
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeLogVertBlock = (Block)blockObject[0]; int biomeLogVertMeta = (Integer)blockObject[1];
        	blockObject = ModObjects.chooseModBarkBlock(biomeLogVertBlock, biomeLogVertMeta); Block biomeWoodBlock = (Block)blockObject[0]; int biomeWoodMeta = (Integer)blockObject[1];
            for (int[] uw : new int[][]{
            	// Tower roof
            	{6,11,3, 10,11,4}, 
            	{6,11,8, 10,11,9}, 
            	{6,11,5, 6,11,7}, {5,11,4, 5,11,8}, 
            	{10,11,5, 10,11,7}, {11,11,4, 11,11,8}, 
            	
            	{6,12,4, 10,12,5}, 
            	{6,12,7, 10,12,8}, 
            	{6,12,6, 7,12,6}, {9,12,6, 10,12,6}, 
            	
            	{7,13,5, 9,13,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeWoodBlock, biomeWoodMeta, biomeWoodBlock, biomeWoodMeta, false);
            }
            
            
        	// Carpet
        	for(int[] uvwm : new int[][]{
        		{8,1,5, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{8,1,6, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{8,1,7, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{9,1,7, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		{9,1,5, (GeneralConfig.useVillageColors ? this.townColor : 10)}, // 10 is purple
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.carpet, uvwm[3], uvwm[0], uvwm[1], uvwm[2], structureBB); 
            }
        	
        	// Flower pot on table
        	// 0: nuffin
            // 1: poppy
            // 2: dandelion
            int flowernumber = random.nextInt(2)+1;
            this.placeBlockAtCurrentPosition(world, Blocks.flower_pot, flowernumber, 9, 2, 6, structureBB);
        	
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{6,1,2, 2, 1, 0}, 
            })
            {
            	for (int height=0; height<=1; height++)
            	{
            		this.placeBlockAtCurrentPosition(world, biomeWoodDoorBlock, StructureVillageVN.getDoorMetas(uvwoor[3], this.coordBaseMode, uvwoor[4]==1, uvwoor[5]==1)[height],
            				uvwoor[0], uvwoor[1]+height, uvwoor[2], structureBB);
            	}
            }
            
        	
            // Brewing Stand
        	for (int[] uvw : new int[][]{
        		{2,1,4}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, ModObjects.chooseModBrewingStandBlock(), 0, uvw[0], uvw[1], uvw[2], structureBB);
            }
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{3,2,1}, 
        		{8,2,2}, 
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
            
            
            // Clear path for easier entry
            for (int[] uvw : new int[][]{
        		{5, GROUND_LEVEL, -1}, 
        		{6, GROUND_LEVEL, -1}, 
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
            	int u=0;
            	int v=1;
            	int w=0;
            	
            	// Brewing stand side
            	if (random.nextInt(18) < 12)
            	{
            		u = 3+random.nextInt(4);
            		w = 3+random.nextInt(3);
            	}
            	else // Flower pot side
            	{
            		u = 7+random.nextInt(2);
            		w = 5+random.nextInt(3);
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
    
    public static class TaigaToolSmith1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"           ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		" FFFFFFFFF ",
        		"    FFF    ",
        		"    FFF    ",
        		"     P     ",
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
    	
        public TaigaToolSmith1() {}

        public TaigaToolSmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaToolSmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaToolSmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{1,1,0},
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
            	// Under entry door
            	{5,0,3, 5,0,3}, 
            	// Front wall
            	{1,1,3, 4,1,3}, {6,1,3, 9,1,3}, {1,2,3, 1,2,3}, {3,2,3, 4,2,3}, {6,2,3, 7,2,3}, {9,2,3, 9,2,3}, {1,3,3, 9,3,3}, 
            	// Back wall
            	{1,1,6, 9,1,6}, {1,2,6, 2,2,6}, {4,2,6, 4,2,6}, {6,2,6, 6,2,6}, {8,2,6, 9,2,6}, 
            	// Left wall
            	{1,1,4, 1,4,5}, 
            	// Right wall
            	{9,1,4, 9,4,5}, 
            	// Floor
            	{2,0,4, 8,0,5}, 
            	// Counter
            	{2,1,4, 2,1,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Entryway front
            	{4,1,1, 6,3,1}, 
            	// Entryway left
            	{4,1,2, 4,3,2}, 
            	// Entryway right
            	{6,1,2, 6,3,2}, 
            	// Entryway ceiling
            	{5,4,1, 5,4,2}, 
            	// Entryway floor
            	{5,0,1, 5,0,2}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches, part 1
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Interior
            	{5,3,0, 2}, 
            	{5,3,4, 0}, 
            	{2,4,4, 1}, {2,4,5, 1}, 
            	{8,4,4, 3}, {8,4,5, 3}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{3,3,0, 3,3,1}, 
            	{4,4,0, 4,4,3}, 
            	{5,5,0, 5,5,3}, 
            	{6,4,0, 6,4,3}, 
            	{7,3,0, 7,3,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,3,2, 3,3,2}, {7,3,2, 10,3,2}, 
            	{0,4,3, 3,4,3}, {5,4,3, 5,4,3}, {7,4,3, 10,4,3}, 
            	{0,5,4, 10,5,4}, 
            	{0,5,5, 10,5,5}, 
            	{0,4,6, 10,4,6}, 
            	{0,3,7, 10,3,7}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{2,2,3}, {8,2,3}, 
        		// Back windows
        		{3,2,6}, {5,2,6}, {7,2,6}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Front shutters
            	{1,2,2, 2}, {3,2,2, 2}, {7,2,2, 2}, {9,2,2, 2}, 
            	// Back shutters
            	{2,2,7, 0}, {4,2,7, 0}, {6,2,7, 0}, {8,2,7, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
        	
        	
            // Stone stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneStairsBlock = (Block)blockObject[0];
        	for (int[] uvwuvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Interior benches
        		{8,1,4, 8,1,5, 0}, 
        		})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvwo[0], uvwuvwo[1], uvwuvwo[2], uvwuvwo[3], uvwuvwo[4], uvwuvwo[5], biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, biomeCobblestoneStairsBlock, this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4, false);
            	this.coordsCobblestoneStairs = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneStairsBlock, Blocks.stone_stairs, null, this.coordsCobblestoneStairs, Arrays.copyOfRange(uvwuvwo, 0, 6), this.getMetadataWithOffset(Blocks.stone_stairs, uvwuvwo[6]%4)+(uvwuvwo[6]/4)*4);
            }
        	
            
            // Smithing table
        	blockObject = ModObjects.chooseModSmithingTable(this.materialType.woodMeta); Block smithingTableBlock = (Block) blockObject[0]; int smithingTableMeta = (Integer) blockObject[1];
        	for (int[] uvw : new int[][]{
        		{2,1,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, smithingTableBlock, smithingTableMeta, uvw[0], uvw[1], uvw[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 6;
        	int chestV = 1;
        	int chestW = 4;
        	int chestO = 0; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        	Block biomeChestBlock = (Block)StructureVillageVN.getBiomeSpecificBlockObject(Blocks.chest, 0, this.materialType, this.biome, this.disallowModSubs)[0];
        	this.placeBlockAtCurrentPosition(world, biomeChestBlock, 0, chestU, chestV, chestW, structureBB);
            world.setBlockMetadataWithNotify(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW), StructureVillageVN.chooseFurnaceMeta(chestO, this.coordBaseMode), 2);
        	TileEntity te = world.getTileEntity(this.getXWithOffset(chestU, chestW), this.getYWithOffset(chestV), this.getZWithOffset(chestU, chestW));
        	if (te instanceof IInventory)
        	{
            	ChestGenHooks chestGenHook = ChestGenHooks.getInfo(Reference.VN_TOOLSMITH);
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
            	{5,1,3, 2, 1, 0}, 
            	{5,1,1, 2, 1, 0}, 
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
            	int u=6;
            	int v=1;
            	int w=4;
            	
            	while (u==6 && w==4)
            	{
            		u = 3 + random.nextInt(5);
            		w = 4 + random.nextInt(2);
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
    
    
    // --- Weapon Smith House --- //
    
    public static class TaigaWeaponsmith1 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FFFFFFF",
        		"FPFPFPF",
        		"FPPPPPF",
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
    	
        public TaigaWeaponsmith1() {}

        public TaigaWeaponsmith1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaWeaponsmith1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaWeaponsmith1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            	{1,1,2, 2,3,2}, {3,3,2, 3,3,2}, {4,1,2, 5,3,2}, 
            	// Back wall
            	{1,1,5, 5,1,5}, {1,2,5, 1,2,5}, {3,2,5, 3,2,5}, {5,2,5, 5,2,5}, {1,3,5, 5,3,5}, 
            	// Left wall
            	{1,1,3, 1,3,4}, 
            	// Right wall
            	{5,1,3, 5,3,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);	
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Planks
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, this.materialType, this.biome, this.disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Under entry door
            	{3,0,2, 3,0,2}, 
            	// Floor
            	{2,0,3, 4,0,4}, 
            	// Front wall
            	{1,4,2, 5,5,2}, {2,6,2, 4,6,2}, {3,7,2, 3,7,2}, 
            	// Back wall
            	{1,4,5, 5,5,5}, {2,6,5, 4,6,5}, {3,7,5, 3,7,5}, 
            	// Left wall
            	{1,4,3, 1,5,4}, 
            	// Right wall
            	{5,4,3, 5,5,4}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomePlankBlock, biomePlankMeta, biomePlankBlock, biomePlankMeta, false);	
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Exterior
            	{3,3,1, 2}, {3,6,1, 2}, 
            	// Interior
            	{3,5,4, 2}, 
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Logs (Along)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 4:0), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAlongBlock = (Block)blockObject[0]; int biomeLogHorAlongMeta = (Integer)blockObject[1]; // Toward you
            for (int[] uw : new int[][]{
            	// Roof
            	{0,5,1, 0,5,6}, 
            	{1,6,1, 1,6,6}, 
            	{2,7,1, 2,7,6}, 
            	{3,8,1, 3,8,6}, 
            	{4,7,1, 4,7,6}, 
            	{5,6,1, 5,6,6}, 
            	{6,5,1, 6,5,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAlongBlock, biomeLogHorAlongMeta, biomeLogHorAlongBlock, biomeLogHorAlongMeta, false);
            }
        	
            
            // Glass Panes
        	for (int[] uw : new int[][]{
        		// Front windows
        		{2,5,2}, {4,5,2}, 
        		// Back windows
        		{2,2,5}, {4,2,5}, 
        		{2,5,5}, {4,5,5}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, Blocks.glass_pane, 0, uw[0], uw[1], uw[2], structureBB);
            }
        	
        	
        	// Grass
            for (int[] uw : new int[][]{
            	// Planters
            	{1,4,1, 5,4,1}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeGrassBlock, biomeGrassMeta, biomeGrassBlock, biomeGrassMeta, false);
            }
            
            
            // Trapdoor (Top Upright)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Balcony planter
            	{0,4,1, 3}, {1,4,0, 2}, {2,4,0, 2}, {3,4,0, 2}, {4,4,0, 2}, {5,4,0, 2}, {6,4,1, 1}, 
            	// Back shutters
            	{1,2,6, 0}, {3,2,6, 0}, {5,2,6, 0}, 
            	{1,5,6, 0}, {3,5,6, 0}, {5,5,6, 0}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, true, true), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
            
            // Fences
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.fence, 0, materialType, biome, disallowModSubs); Block biomeFenceBlock = (Block)blockObject[0]; int biomeFenceMeta = (Integer)blockObject[1];
            for (int[] uvw : new int[][]{
            	// Table
            	{4,1,4},  
        		})
            {
            	this.placeBlockAtCurrentPosition(world, biomeFenceBlock, biomeFenceMeta, uvw[0],uvw[1],uvw[2], structureBB);
            }
            
            
            // Trapdoor (Bottom flat)
            for(int[] uvwuvw : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward
            	// Table
            	{4,2,4, 3}, 
            	})
            {
            	this.placeBlockAtCurrentPosition(world, biomeTrapdoorBlock, StructureVillageVN.getTrapdoorMeta(uvwuvw[3], this.coordBaseMode, false, false), uvwuvw[0], uvwuvw[1], uvwuvw[2], structureBB);
            }
            
        	
            // Wood stairs
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.oak_stairs, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodStairsBlock = (Block)blockObject[0];
        	for (int[] uvwo : new int[][]{ // Orientation - 0: leftward, 1: rightward, 3:backward, 2:forward
        		// Bench
        		{2,1,3, 1}, {2,1,4, 1}, 
        		})
            {
        		this.placeBlockAtCurrentPosition(world, biomeWoodStairsBlock, this.getMetadataWithOffset(Blocks.oak_stairs, uvwo[3]%4)+(uvwo[3]/4)*4, uvwo[0], uvwo[1], uvwo[2], structureBB);	
            }
            
            
            // Grindstone
        	for (int[] uvwoh : new int[][]{
        		{2,1,1, 2, 0}, // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		{4,1,1, 2, 0}, 
        		})
            {
        		// Generate the blockObject here so that we have the correct meta on hand
        		blockObject = ModObjects.chooseModGrindstone(uvwoh[3], this.coordBaseMode, uvwoh[4]==1); Block biomeGrindstoneBlock = (Block)blockObject[0]; int biomeGrindstoneMeta = (Integer)blockObject[1];
            	
        		this.placeBlockAtCurrentPosition(world, biomeGrindstoneBlock, biomeGrindstoneMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
            }
        	
        	
            // Chest
        	// https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
            int chestU = 4;
        	int chestV = 1;
        	int chestW = 3;
        	int chestO = 3; // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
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
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,1,0, 0},
            	{6,1,2, 0},
            	{1,5,1, 0},
            	{3,5,1, 0},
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
            
            
            // Flowers
            for (int[] uvw : new int[][]{
        		{2,5,1}, 
        		{5,5,1}, 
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
            
            
            // Doors
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.wooden_door, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeWoodDoorBlock = (Block)blockObject[0];
            for (int[] uvwoor : new int[][]{ // u, v, w, orientation, isShut (1/0 for true/false), isRightHanded (1/0 for true/false)
            	// orientation: 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
            	{3,1,2, 2, 1, 1}, 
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
            	
            	// Villager
            	int u=3;
            	int v=1;
            	int w=3;
            	
            	int s=random.nextInt(11);
            	
            	if (s>=8) // Inside the house
            	{
            		u=3;
            		w=2+random.nextInt(3);
            	}
            	else if (s>2) // Directly out front
            	{
            		u=0; w=s-2;
            	}
            	else // Three notches next to or between the grindstones
            	{
            		u=1; w=2*s+1;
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
    
    
    // --- Weapon Smith Station --- //
    
    public static class TaigaWeaponsmith2 extends StructureVillageVN.VNComponent
    {
    	// Make foundation with blanks as empty air, F as foundation spaces, and P as path spaces
        private static final String[] foundationPattern = new String[]{
        		" FFFFF",
        		" FFFFF",
        		" FFFFF",
        		" FPFPF",
        		" FPPPF",
        		"FFPPFF",
        		" PPPPF",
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
    	
        public TaigaWeaponsmith2() {}

        public TaigaWeaponsmith2(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static TaigaWeaponsmith2 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaWeaponsmith2(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            int[][] decorUVW = new int[][]{
            	{0,1,2},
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
            	// Under the grindstone
            	{3,0,3, 3,0,3}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneBlock, biomeCobblestoneMeta, biomeCobblestoneBlock, biomeCobblestoneMeta, false);
            	this.coordsCobblestone = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneBlock, Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, uvwuvw);
            }
            
            
            // Cobblestone Wall
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone_wall, 0, this.materialType, this.biome, this.disallowModSubs); Block biomeCobblestoneWallBlock = (Block)blockObject[0]; int biomeCobblestoneWallMeta = (Integer)blockObject[1];
            for(int[] uvwuvw : new int[][]{
            	// Left beam
            	{1,1,1, 1,1,3}, {1,2,3, 1,3,3},
            	// Right beam
            	{5,1,1, 5,1,3}, {5,2,3, 5,3,3},
            	// Rear beams
            	{1,1,5, 1,1,5}, {3,1,5, 3,1,5}, {5,1,5, 5,1,5}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uvwuvw[0], uvwuvw[1], uvwuvw[2], uvwuvw[3], uvwuvw[4], uvwuvw[5], biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, biomeCobblestoneWallBlock, biomeCobblestoneWallMeta, false);	
            	this.coordsCobblestoneWall = FunctionsVN.addRangeOfCoordinates(biomeCobblestoneWallBlock, Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, uvwuvw);
            }
            
            
            // Logs (Across)
        	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.log, 4+(this.coordBaseMode%2==0? 0:4), this.materialType, this.biome, this.disallowModSubs); Block biomeLogHorAcrossBlock = (Block)blockObject[0]; int biomeLogHorAcrossMeta = (Integer)blockObject[1]; // Perpendicular to you
            for (int[] uw : new int[][]{
            	// Roof
            	{1,4,3, 5,4,3}, 
            	{1,3,4, 5,3,4}, 
            	{1,2,5, 5,2,5}, 
            	{1,1,6, 5,1,6}, 
            	})
            {
            	this.fillWithMetadataBlocks(world, structureBB, uw[0], uw[1], uw[2], uw[3], uw[4], uw[5], biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, biomeLogHorAcrossBlock, biomeLogHorAcrossMeta, false);
            }
            
            
            // Torches
            for (int[] uvwo : new int[][]{ // Orientation - 0:forward, 1:rightward, 2:backward (toward you), 3:leftward, -1:upright;
            	// Posts
            	{1,2,1, -1}, {5,2,1, -1},  
            	}) {
            	this.placeBlockAtCurrentPosition(world, Blocks.torch, StructureVillageVN.getTorchRotationMeta(uvwo[3], this.coordBaseMode), uvwo[0], uvwo[1], uvwo[2], structureBB);
            }
            
            
            // Grindstone
        	for (int[] uvwoh : new int[][]{
        		{3,1,3, 2, 0}, // 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
        		})
            {
        		// Generate the blockObject here so that we have the correct meta on hand
        		blockObject = ModObjects.chooseModGrindstone(uvwoh[3], this.coordBaseMode, uvwoh[4]==1); Block biomeGrindstoneBlock = (Block)blockObject[0]; int biomeGrindstoneMeta = (Integer)blockObject[1];
            	
        		this.placeBlockAtCurrentPosition(world, biomeGrindstoneBlock, biomeGrindstoneMeta, uvwoh[0], uvwoh[1], uvwoh[2], structureBB);
            }
        	

            // Ferns
            for (int[] uwg : new int[][]{ // g is grass type
            	{0,1,1, 1},
            	{1,1,4, 0},
            	{2,1,4, 1},
            	{4,1,4, 0},
            	{4,1,5, 0},
            	{5,1,0, 0},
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
            
            
    		// Villagers
            if (!this.entitiesGenerated)
            {
            	this.entitiesGenerated=true;
            	
            	// Villager
            	int u=3;
            	int v=1;
            	int w=3;
            	
            	while (u==3 && w==3)
            	{
            		u = 2 + random.nextInt(3);
            		w = 0 + random.nextInt(4);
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
    
    public static class TaigaStreetDecor1 extends StructureVillageVN.VNComponent
    {
    	// Here are values to assign to the bounding box
    	public static final int STRUCTURE_WIDTH = 3;
    	public static final int STRUCTURE_DEPTH = 9;
    	public static final int STRUCTURE_HEIGHT = 2;
    	// Values for lining things up
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	private static final int INCREASE_MIN_U = 0;
    	private static final int DECREASE_MAX_U = 0;
    	private static final int INCREASE_MIN_W = 0;
    	private static final int DECREASE_MAX_W = 0;
    	
        public TaigaStreetDecor1() {}

        public TaigaStreetDecor1(StartVN start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super();
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            this.isDecoration = true;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }

        public static TaigaStreetDecor1 buildComponent(StartVN villagePiece, List<?> pieces, Random random, int x, int y, int z, int coordBaseMode, int componentType)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, STRUCTURE_WIDTH, STRUCTURE_HEIGHT, STRUCTURE_DEPTH, coordBaseMode);
            
            return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new TaigaStreetDecor1(villagePiece, componentType, random, structureboundingbox, coordBaseMode) : null;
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
            			Reference.taigaDecorWeights,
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
            			VillageGeneratorConfigHandler.allowTaigaTroughs);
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
		TROUGH, LARGE_BOULDER, SMALL_SPIKE_BOULDER, SMALL_BOULDER, CAMPFIRE, CAMPFIRE_OVER_HAY, TORCH_POST,
		SPRUCE_TREE, PINE_TREE, PUMPKIN_PILE, GRASS_PATCH, BERRY_BUSH_PATCH, NOTHING;
	}
    
	/**
	 * Returns a list of blocks and coordinates used to construct a decor piece
	 */
	public static ArrayList<BlueprintData> getRandomTaigaDecorBlueprint(MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random, boolean allowPiles, boolean allowTaigaTroughs)
	{
		DecorType decor = (DecorType) FunctionsVN.weightedRandom(
    			new DecorType[] {DecorType.TROUGH, DecorType.LARGE_BOULDER, DecorType.SMALL_SPIKE_BOULDER, DecorType.SMALL_BOULDER,
    					DecorType.CAMPFIRE, DecorType.CAMPFIRE_OVER_HAY, DecorType.TORCH_POST, DecorType.SPRUCE_TREE, DecorType.PINE_TREE,
    					DecorType.PUMPKIN_PILE, DecorType.GRASS_PATCH, DecorType.BERRY_BUSH_PATCH, DecorType.NOTHING},
    			new double[] {
    					allowTaigaTroughs ? 4 : 0,  // Wood trough
    					1,  // Large boulder
    					1,  // Small boulder with spike
    					1,  // Small boulder without spike
    					2,  // Campfire
    					1,  // Campfire over hay in bin
    					10, // Torch on a cobblestone wall
    					4,  // Spruce tree
    					4,  // Pine tree
    					allowPiles ? 2 : 0,  // Pile of pumpkin
    					4,  // Patch of taiga grass
    					1,  // Patch of berry bushes
    					4   // Nothing
    					},
    			random);
		
		return getTaigaDecorBlueprint(decor, materialType, disallowModSubs, biome, coordBaseMode, random);
	}
	public static ArrayList<BlueprintData> getTaigaDecorBlueprint(DecorType decorType, MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int coordBaseMode, Random random)
	{
		ArrayList<BlueprintData> blueprint = new ArrayList<BlueprintData>(); // The blueprint to export
		
		// Generate per-material blocks
		
		Object[] blockObject;
		
		// Establish top and filler blocks, substituting Grass and Dirt if they're null
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.dirt, 0, materialType, biome, disallowModSubs); Block biomeDirtBlock = (Block)blockObject[0]; int biomeDirtMeta = (Integer)blockObject[1];
    	Block biomeFillerBlock=biomeDirtBlock; int biomeFillerMeta=biomeDirtMeta; if (biome!=null && biome.fillerBlock!=null) {biomeFillerBlock=biome.fillerBlock; biomeFillerMeta=0;}
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.grass, 0, materialType, biome, disallowModSubs); Block biomeGrassBlock = (Block)blockObject[0]; int biomeGrassMeta = (Integer)blockObject[1];
    	Block biomeTopBlock=biomeGrassBlock; int biomeTopMeta=biomeGrassMeta; if (biome!=null && biome.topBlock!=null) {biomeTopBlock=biome.topBlock; biomeTopMeta=0;}
    	
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.stone_stairs, 0, materialType, biome, disallowModSubs); Block biomeStoneStairsBlock = (Block)blockObject[0];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.planks, 0, materialType, biome, disallowModSubs); Block biomePlankBlock = (Block)blockObject[0]; int biomePlankMeta = (Integer)blockObject[1];
    	blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.trapdoor, 0, materialType, biome, disallowModSubs); Block biomeTrapdoorBlock = (Block)blockObject[0]; 
    	blockObject = ModObjects.chooseModCampfireBlock(random.nextInt(4), coordBaseMode); Block campfireBlock = (Block) blockObject[0]; int campfireMeta = (Integer) blockObject[1];
        blockObject = StructureVillageVN.getBiomeSpecificBlockObject(Blocks.cobblestone, 0, materialType, biome, disallowModSubs); Block biomeCobblestoneBlock = (Block)blockObject[0]; int biomeCobblestoneMeta = (Integer)blockObject[1];
    	
    	// For pile generation
    	List<int[]>[] pileUVWCoords;
    	    	
		boolean genericBoolean=false;
    	
        switch (decorType)
        {
    	case TROUGH: // Wood trough
    		boolean shift=random.nextBoolean();
    		switch (random.nextInt(2))
    		{
    		case 0:
    			
    			// Base and foundation
    			for (int i=-2 ; i<=1; i++)
    			{
    				BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, -1, i+(shift?1:0), biomePlankBlock, biomePlankMeta);
    				BlueprintData.addFillBelowTo(blueprint, 0, -2, i+(shift?1:0), biomeFillerBlock, biomeFillerMeta);
    			}
    			if (VillageGeneratorConfigHandler.fillTroughsWithWater)
    			{
    				BlueprintData.addFillWithBlocks(blueprint, 0, 0, -2+(shift?1:0), 0, 0, 1+(shift?1:0), Blocks.water, 0);
    			}
    			
    			// Left
    			BlueprintData.addFillWithBlocks(blueprint, -1, 0, -2+(shift?1:0), -1, 0, 1+(shift?1:0), biomeTrapdoorBlock, coordBaseMode%2==0 ? 6 : 4);
                BlueprintData.addFillWithBlocks(blueprint, -1, -1, -2+(shift?1:0), -1, -1, 1+(shift?1:0), biomeTopBlock, biomeTopMeta);
    			// Right
    			BlueprintData.addFillWithBlocks(blueprint, 1, 0, -2+(shift?1:0), 1, 0, 1+(shift?1:0), biomeTrapdoorBlock, coordBaseMode%2==0 ? 7 : 5);
    			BlueprintData.addFillWithBlocks(blueprint, 1, -1, -2+(shift?1:0), 1, -1, 1+(shift?1:0), biomeTopBlock, biomeTopMeta);
    			// Front
    			BlueprintData.addFillWithBlocks(blueprint, 0, 0, -3+(shift?1:0), 0, 0, -3+(shift?1:0), biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[coordBaseMode]);
    			BlueprintData.addFillWithBlocks(blueprint, 0, -1, -3+(shift?1:0), 0, -1, -3+(shift?1:0), biomeTopBlock, biomeTopMeta);
    			// Back
    			BlueprintData.addFillWithBlocks(blueprint, 0, 0, 2+(shift?1:0), 0, 0, 2+(shift?1:0), biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[coordBaseMode]);
    			BlueprintData.addFillWithBlocks(blueprint, 0, -1, 2+(shift?1:0), 0, -1, 2+(shift?1:0), biomeTopBlock, biomeTopMeta);
    			
    			break;
    			
    		case 1:
    			
    			// Base and foundation
    			for (int i=-2 ; i<=1; i++)
    			{
    				BlueprintData.addPlaceBlockAndClearAbove(blueprint, i+(shift?1:0), -1, 0, biomePlankBlock, biomePlankMeta);
    				BlueprintData.addFillBelowTo(blueprint, i+(shift?1:0), -2, 0, biomeFillerBlock, biomeFillerMeta);
    			}
    			if (VillageGeneratorConfigHandler.fillTroughsWithWater)
    			{
    				BlueprintData.addFillWithBlocks(blueprint, -2+(shift?1:0), 0, 0, 1+(shift?1:0), 0, 0, Blocks.water, 0);
    			}
    			
//    			// Base
//    			BlueprintData.addFillWithBlocks(blueprint, -2+(shift?1:0), -1, 0, 1+(shift?1:0), -1, 0, biomePlankBlock, biomePlankMeta);
//    			// Foundation
//    			for (int i=-2 ; i<=1; i++) {BlueprintData.addPlaceBlock(blueprint, i+(shift?1:0), -2, 0, biomeFillerBlock, biomeFillerMeta);}
    			
    			// Left
    			BlueprintData.addFillWithBlocks(blueprint, -3+(shift?1:0), 0, 0, -3+(shift?1:0), 0, 0, biomeTrapdoorBlock, coordBaseMode%2==0 ? 6 : 4);
    			BlueprintData.addFillWithBlocks(blueprint, -3+(shift?1:0), -1, 0, -3+(shift?1:0), -1, 0, biomeTopBlock, biomeTopMeta);
    			// Right
    			BlueprintData.addFillWithBlocks(blueprint, 2+(shift?1:0), 0, 0, 2+(shift?1:0), 0, 0, biomeTrapdoorBlock, coordBaseMode%2==0 ? 7 : 5);
    			BlueprintData.addFillWithBlocks(blueprint, 2+(shift?1:0), -1, 0, 2+(shift?1:0), -1, 0, biomeTopBlock, biomeTopMeta);
    			// Front
    			BlueprintData.addFillWithBlocks(blueprint, -2+(shift?1:0), 0, -1, 1+(shift?1:0), 0, -1, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[coordBaseMode]);
    			BlueprintData.addFillWithBlocks(blueprint, -2+(shift?1:0), -1, -1, 1+(shift?1:0), -1, -1, biomeTopBlock, biomeTopMeta);
    			// Back
    			BlueprintData.addFillWithBlocks(blueprint, -2+(shift?1:0), 0, 1, 1+(shift?1:0), 0, 1, biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[coordBaseMode]);
    			BlueprintData.addFillWithBlocks(blueprint, -2+(shift?1:0), -1, 1, 1+(shift?1:0), -1, 1, biomeTopBlock, biomeTopMeta);
    			break;
    		}
    		break;
    		
    	case LARGE_BOULDER: // Large boulder
    		// Central boulder is in the same place
    		BlueprintData.addPlaceBlock(blueprint, 0, 0, 0, biomeCobblestoneBlock, biomeCobblestoneMeta);
    		BlueprintData.addFillBelowTo(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    		
    		switch (random.nextInt(4))
    		{
    		case 0: // Facing you
    			BlueprintData.addPlaceBlock(blueprint, 0, 0, 1, biomeCobblestoneBlock, biomeCobblestoneMeta);
    			BlueprintData.addFillBelowTo(blueprint, 0, -1, 1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 0, 0, -1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 3, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 0, -1, -1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 0, 1, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 3, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, 0, 1, 1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 2, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, 1, 0, 1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 1, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 1, -1, 1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			break;
    		case 1: // Facing left
    			BlueprintData.addPlaceBlock(blueprint, 1, 0, 0, biomeCobblestoneBlock, biomeCobblestoneMeta);
    			BlueprintData.addFillBelowTo(blueprint, 1, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, -1, 0, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 0, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, -1, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 0, 1, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 0, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, 1, 1, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 1, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, 1, 0, -1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 3, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 1, -1, -1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			break;
    		case 2: // Facing away
    			BlueprintData.addPlaceBlock(blueprint, 0, 0, -1, biomeCobblestoneBlock, biomeCobblestoneMeta);
    			BlueprintData.addFillBelowTo(blueprint, 0, -1, -1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 0, 0, 1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 2, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 0, -1, 1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 0, 1, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 2, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, 0, 1, -1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 3, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, -1, 0, -1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 0, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, -1, -1, 1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			break;
    		case 3: // Facing right
    			BlueprintData.addPlaceBlock(blueprint, -1, 0, 0, biomeCobblestoneBlock, biomeCobblestoneMeta);
    			BlueprintData.addFillBelowTo(blueprint, -1, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 1, 0, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 1, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 1, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			BlueprintData.addPlaceBlock(blueprint, 0, 1, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 1, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, -1, 1, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 0, coordBaseMode));
    			BlueprintData.addPlaceBlock(blueprint, -1, 0, 1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 2, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, -1, -1, 1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    			break;
    		}
    		break;
    	
    	case SMALL_SPIKE_BOULDER: // Small boulder with spike
    		genericBoolean=true;
    	case SMALL_BOULDER: // Small boulder without spike
    		// Central boulder is in the same place
    		BlueprintData.addPlaceBlock(blueprint, 0, 0, 0, biomeCobblestoneBlock, biomeCobblestoneMeta);
    		BlueprintData.addFillBelowTo(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta); // Foundation
    		
    		Block boulderTopperBlock; int boulderTopperMeta;
    		int boulderOrientation = random.nextInt(4);
    		
    		if (genericBoolean)
    		{
    			// Put a spike on top of the boulder
    			
    			boulderTopperBlock = Blocks.cobblestone_wall; boulderTopperMeta = 0;
        		
        		// Test the spike here by seeing if cobblestone remains as cobblestone.
        		if (biomeCobblestoneBlock==Blocks.mossy_cobblestone)
        		{
        			// Try to make mossy cobblestone wall
        			boulderTopperMeta = 1;
        		}
        		else if (biomeCobblestoneBlock==Blocks.sandstone)
        		{
        			// Try a sandstone wall--use a block otherwise
        			blockObject = ModObjects.chooseModSandstoneWall(materialType==MaterialType.MESA);
        			if (blockObject==null) {boulderTopperBlock = Blocks.sandstone;}
        			else {boulderTopperBlock = (Block)blockObject[0]; boulderTopperMeta = (Integer)blockObject[1];}
        		}
        		else if (biomeCobblestoneBlock!=Blocks.cobblestone)
        		{
        			boulderTopperBlock = biomeCobblestoneBlock;
        		}
    		}
    		else
    		{
    			// Put stairs on top of the boulder
    			boulderTopperBlock = biomeStoneStairsBlock;
    			boulderTopperMeta = StructureVillageVN.getMetadataWithOffset(boulderTopperBlock, (new int[]{3,0,2,1})[boulderOrientation], coordBaseMode);
    		}
    		
    		BlueprintData.addPlaceBlock(blueprint, 0, 1, 0, boulderTopperBlock, boulderTopperMeta);
    		
    		switch(boulderOrientation)
    		{
    		case 0:
    			BlueprintData.addPlaceBlock(blueprint, 0, 0, 1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 2, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 0, -1, 1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
    			break;
    		case 1:
    			BlueprintData.addPlaceBlock(blueprint, 1, 0, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 1, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 1, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
    			break;
    		case 2:
    			BlueprintData.addPlaceBlock(blueprint, 0, 0, -1, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 3, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, 0, -1, -1, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
    			break;
    		case 3:
    			BlueprintData.addPlaceBlock(blueprint, -1, 0, 0, biomeStoneStairsBlock, StructureVillageVN.getMetadataWithOffset(biomeStoneStairsBlock, 0, coordBaseMode));
    			BlueprintData.addFillBelowTo(blueprint, -1, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
    			break;
    		}
    		break;
    		
    	case CAMPFIRE: // Campfire
    		
    		BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, 0, 0, campfireBlock, campfireMeta);
    		BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, biomeTopBlock, biomeTopMeta);
    		
    		break;
    		
    	case CAMPFIRE_OVER_HAY: // Campfire over hay in bin
    		
			// Left
			BlueprintData.addPlaceBlockAndClearAbove(blueprint, -1, 0, 0, biomeTrapdoorBlock, coordBaseMode%2==0 ? 6 : 4);
			// Right
			BlueprintData.addPlaceBlockAndClearAbove(blueprint, 1, 0, 0, biomeTrapdoorBlock, coordBaseMode%2==0 ? 7 : 5);
			// Front
			BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, 0, -1, biomeTrapdoorBlock, (new int[]{4, 7, 5, 6})[coordBaseMode]);
			// Back
			BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, 0, 1, biomeTrapdoorBlock, (new int[]{5, 6, 4, 7})[coordBaseMode]);
    		
			BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, 0, 0, Blocks.hay_block, 0);
			
			// Campfire
			BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, 1, 0, campfireBlock, campfireMeta);
			
    		break;
    		
    	case TORCH_POST: // Torch on a cobblestone wall
    		
    		boulderTopperBlock=Blocks.cobblestone_wall; boulderTopperMeta=0;
    		if (biomeCobblestoneBlock==Blocks.mossy_cobblestone)
    		{
    			// Try to make mossy cobblestone wall
    			boulderTopperMeta = 1;
    		}
    		else if (biomeCobblestoneBlock==Blocks.sandstone)
    		{
    			// Try a sandstone wall--use a block otherwise
    			blockObject = ModObjects.chooseModSandstoneWall(materialType==MaterialType.MESA);
    			if (blockObject==null) {boulderTopperBlock = Blocks.sandstone;}
    			else {boulderTopperBlock = (Block)blockObject[0]; boulderTopperMeta = (Integer)blockObject[1];}
    		}
    		else if (biomeCobblestoneBlock!=Blocks.cobblestone)
    		{
    			boulderTopperBlock = biomeCobblestoneBlock;
    		}
    		
    		BlueprintData.addPlaceBlock(blueprint, 0, 0, 0, boulderTopperBlock, boulderTopperMeta);
    		BlueprintData.addPlaceBlockAndClearAbove(blueprint, 0, 1, 0, Blocks.torch, 0);
    		BlueprintData.addFillBelowTo(blueprint, 0, -2, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeFillerBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeFillerMeta);
    		BlueprintData.addPlaceBlock(blueprint, 0, -1, 0, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneBlock : biomeTopBlock, FunctionsVN.shouldUseCobblestoneFoundation(biome) ? biomeCobblestoneMeta : biomeTopMeta);
    		
    		break;
    		
    	case SPRUCE_TREE: // Spruce tree
    		break;

    	case PINE_TREE: // Pine tree
    		break;
    	
    	case PUMPKIN_PILE: // Pumpkin pile
    		
    		pileUVWCoords = FunctionsVN.generatePileCoords(random);
    		// Make foundation
    		for (int[] foundationUVWCoord : pileUVWCoords[1])
    		{
    			BlueprintData.addFillBelowTo(blueprint, foundationUVWCoord[0], foundationUVWCoord[1], foundationUVWCoord[2], biomeFillerBlock, biomeFillerMeta);
    		}
    		// Make pile
    		for (int[] pileUVWCoord : pileUVWCoords[0])
    		{
    			BlueprintData.addPlaceBlockAtGroundLevel(blueprint, pileUVWCoord[0], pileUVWCoord[1], pileUVWCoord[2], random.nextInt(20)==0 ? Blocks.lit_pumpkin : Blocks.pumpkin, random.nextInt(4), new Block[] {Blocks.pumpkin, Blocks.lit_pumpkin});
    		}
    		
    		break;

    	case GRASS_PATCH: // Patch of taiga grass
    		break;

    	case BERRY_BUSH_PATCH: // Patch of berry bushes
    		break;
    	
    	case NOTHING: // Nothing
    		break;
        }
        
        // Return the decor blueprint
        return blueprint;
	}
}
