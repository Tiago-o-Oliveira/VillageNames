package astrotibs.villagenames.village;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import astrotibs.villagenames.banner.BannerGenerator;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.ModComponentConfigHandler;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.ieep.ExtendedVillager;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.name.NameGenerator;
import astrotibs.villagenames.nbt.VNWorldDataStructure;
import astrotibs.villagenames.utility.CropAndSoilBlockstates;
import astrotibs.villagenames.utility.CropAndSoilBlockstates;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.MaterialType;
import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.biomestructures.BlueprintData;
import astrotibs.villagenames.village.biomestructures.DesertStructures;
import astrotibs.villagenames.village.biomestructures.GroveStructures;
import astrotibs.villagenames.village.biomestructures.JungleStructures;
import astrotibs.villagenames.village.biomestructures.PlainsStructures;
import astrotibs.villagenames.village.biomestructures.SavannaStructures;
import astrotibs.villagenames.village.biomestructures.SnowyStructures;
import astrotibs.villagenames.village.biomestructures.SwampStructures;
import astrotibs.villagenames.village.biomestructures.TaigaStructures;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.DecorType;
import cpw.mods.fml.common.eventhandler.Event.Result;
import cpw.mods.fml.common.registry.VillagerRegistry;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Direction;
import net.minecraft.util.Facing;
import net.minecraft.util.MathHelper;
import net.minecraft.village.Village;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraft.world.gen.structure.StructureVillagePieces.PieceWeight;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.BiomeDictionary.Type;
import net.minecraftforge.event.terraingen.BiomeEvent;

/**
 * This class gives me better control over deactivating legacy buildings
 * @author AstroTibs
 */
public class StructureVillageVN
{
	public static final int VILLAGE_RADIUS_BUFFER = 112;
	public static final int X = 0; // Dummy value
	
	// Default values used to restrict modern vanilla components to specific village biome types
	// This gets populated when the configs load
	public static ArrayList<String> MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS = new ArrayList();
	
	// Indexed by [orientation][horizIndex]
	// 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	public static final int[][] HANGING_META_ARRAY = new int[][]{
		{0,1,2,3}, // Fore-facing (away from you)
		{3,0,3,0}, // Right-facing
		{2,3,0,1}, // Back-facing (toward you)
		{1,2,1,2}, // Left-facing
	//   N E S W
	};

	// Indexed by [orientation][horizIndex]
	public static final int[][] VINE_META_ARRAY = new int[][]{
		{4,8,1,2}, // Forward
		{2,4,2,4}, // Right
		{1,2,4,8}, // Back
		{8,1,8,1}, // Left
	   //N E S W
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] FURNACE_META_ARRAY = new int[][]{
		{3,4,2,5},
		{5,3,5,3},
		{2,5,3,4},
		{4,2,4,2},
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] STAIRS_META_ARRAY = new int[][]{
		{0,2,0,2}, // left
		{1,3,1,3}, // right
		{3,0,2,1}, // forward
		{2,1,3,0}, // back
	//	 N E S W
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] STONECUTTER_META_ARRAY = new int[][]{
		{1,2,0,3},
		{3,1,3,1},
		{0,3,1,2},
		{2,0,2,0},
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] MMM_LECTERN_META_ARRAY = new int[][]{
		{2,3,4,5},
		{5,2,5,2},
		{4,5,2,3},
		{3,4,3,4},
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] BED_META_ARRAY = new int[][]{
		{2,3,0,1}, // Forward
		{1,2,1,2}, // Right
		{0,1,2,3}, // Back
		{3,0,3,0}, // Left
	   //N E S W
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] BUTTON_META_ARRAY = new int[][]{
		{3,2,4,1},
		{1,3,1,3},
		{4,1,3,2},
		{2,4,2,4},
	};
	
	// Indexed by [orientation][horizIndex]
	public static final int[][] ANVIL_META_ARRAY = new int[][]{
		{1,2,3,0},
		{0,1,0,1},
		{3,0,1,2},
		{2,3,2,3},
	};
	
	// Indexed by [isLower][isRightHanded][isShut][orientation][horizIndex]
	public static final int[][][][][] DOOR_META_ARRAY = new int[][][][][]
	{
		// --- UPPER HALF --- //
		// Left-hand
		{{{ // Open
		{8,8,9,9},
		{8,8,9,9},
		{8,8,9,9},
		{8,8,9,9}
		},
		{ // Shut
		{8,8,9,9},
		{8,8,9,9},
		{8,8,9,9},
		{8,8,9,9}
		}},
		
		// Right-hand
		{{ // Open
		{9,9,8,8},
		{9,9,8,8},
		{9,9,8,8},
		{9,9,8,8}
		},
		{ // Shut
		{9,9,8,8},
		{9,9,8,8},
		{9,9,8,8},
		{9,9,8,8}
		}}},
		
		// --- LOWER HALF --- //
		// Left-hand
		{{{ // Open
		{7,4,5,6},
		{6,7,6,7},
		{5,6,7,4},
		{4,5,4,5}
		},
		{ // Shut
		{3,0,1,2},
		{2,3,2,3},
		{1,2,3,0},
		{0,1,0,1}
		}},
		
		// Right-hand
		{{ // Open
		{7,4,5,6},
		{6,7,6,7},
		{5,6,7,4},
		{4,5,4,5}
		},
		{ // Shut
		{3,0,1,2},
		{2,3,2,3},
		{1,2,3,0},
		{0,1,0,1}
		}}}
	};
	
	
    public static List getStructureVillageWeightedPieceList(Random random, float villageSize, FunctionsVN.VillageType villageType)
    {
    	ArrayList arraylist = new ArrayList();
    	
    	// Legacy structures
        if (VillageGeneratorConfigHandler.componentLegacyHouse4Garden_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyHouse4Garden_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.House4Garden.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyChurch_vals.get(0)>0)
        {
    		ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyChurch_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.Church.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyHouse1_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyHouse1_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.House1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyWoodHut_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyWoodHut_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.WoodHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyHall_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyHall_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.Hall.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyField1_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyField1_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.Field1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyField2_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyField2_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.Field2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyHouse2_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyHouse2_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.House2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        if (VillageGeneratorConfigHandler.componentLegacyHouse3_vals.get(0)>0)
        {
        	ArrayList<Double> ald = VillageGeneratorConfigHandler.componentLegacyHouse3_vals;
	    	double weightDouble = ald.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ald.get(1) + ald.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ald.get(3) + ald.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	arraylist.add(new StructureVillagePieces.PieceWeight(StructureVillagePieces.House3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic)));
        }
        
        VillagerRegistry.addExtraVillageComponents(arraylist, random, Math.floor(villageSize)+villageSize%1<random.nextFloat()?1:0); // Round to integer stochastically
        
        
        // keys: Reference.KEY_ClassPaths, Reference.KEY_VillageTypes
		Map<String, ArrayList> mappedComponentVillageTypes = VillageGeneratorConfigHandler.unpackComponentVillageTypes(VillageGeneratorConfigHandler.componentVillageTypes);
		Map<String, ArrayList> mappedComponentVillageTypesNonModDefaults = VillageGeneratorConfigHandler.unpackComponentVillageTypes(MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.toArray(new String[0]));
        
        Iterator iterator = arraylist.iterator();
        
        String villageTypeToCompare = villageType.toString().toLowerCase();
        
        while (iterator.hasNext())
        {
        	PieceWeight pw = (StructureVillagePieces.PieceWeight)iterator.next();
        	String componentClassPath = pw.villagePieceClass.toString().substring(6);
        	
        	// Remove all buildings that rolled 0 for number or which have a weight of 0
            if (pw.villagePiecesLimit == 0 || pw.villagePieceWeight <=0) {iterator.remove(); continue;}
            
            // Remove vanilla buildings re-added by other mods (?)
            if (VillageGeneratorConfigHandler.componentLegacyHouse4Garden_vals.get(0)<=0 && componentClassPath.equals(Reference.House4Garden_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyChurch_vals.get(0)<=0 && componentClassPath.equals(Reference.Church_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyHouse1_vals.get(0)<=0 && componentClassPath.equals(Reference.House1_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyWoodHut_vals.get(0)<=0 && componentClassPath.equals(Reference.WoodHut_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyHall_vals.get(0)<=0 && componentClassPath.equals(Reference.Hall_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyField1_vals.get(0)<=0 && componentClassPath.equals(Reference.Field1_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyField2_vals.get(0)<=0 && componentClassPath.equals(Reference.Field2_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyHouse2_vals.get(0)<=0 && componentClassPath.equals(Reference.House2_CLASS)) {iterator.remove(); continue;}
            if (VillageGeneratorConfigHandler.componentLegacyHouse3_vals.get(0)<=0 && componentClassPath.equals(Reference.House3_CLASS)) {iterator.remove(); continue;}
            
            // Remove buildings that aren't appropriate for the current biome
			int classPathListIndex = mappedComponentVillageTypes.get(Reference.KEY_ClassPaths).indexOf(componentClassPath);
			
			// Remove mod buildings explicitly excluded in the mod_components config by "Disallow original ..."
			if (ModComponentConfigHandler.disallowedModComponents.contains(componentClassPath)) {iterator.remove(); continue;}
			
			if (classPathListIndex==-1) // It's not in the "Component Village Types" config entries
			{
				int classPathListIndexNonModDefaults = mappedComponentVillageTypesNonModDefaults.get(Reference.KEY_ClassPaths).indexOf(componentClassPath);
				
				if (classPathListIndexNonModDefaults!=-1) // It is in the "Component Village Types" default values
				{
					if (shouldComponentBeRemoved(mappedComponentVillageTypesNonModDefaults, classPathListIndexNonModDefaults, villageTypeToCompare))
					{
						iterator.remove(); continue;
					}
				}
			}
			else if (shouldComponentBeRemoved(mappedComponentVillageTypes, classPathListIndex, villageTypeToCompare))
            {
            	iterator.remove(); continue;
            }
        }
        
        return arraylist;
    }
    
    
    public static boolean shouldComponentBeRemoved(Map<String, ArrayList> mappedComponentVillageTypes, int classPathListIndex, String villageTypeToCompare)
    {
    	return !((String) ((mappedComponentVillageTypes.get(Reference.KEY_VillageTypes)).get(classPathListIndex))).trim().toLowerCase().equals(Reference.KEY_any)
		&& !((String) ((mappedComponentVillageTypes.get(Reference.KEY_VillageTypes)).get(classPathListIndex))).trim().toLowerCase().equals(Reference.KEY_all)
		&& (!((String) ((mappedComponentVillageTypes.get(Reference.KEY_VillageTypes)).get(classPathListIndex))).trim().toLowerCase().contains(villageTypeToCompare)
		|| ((String) ((mappedComponentVillageTypes.get(Reference.KEY_VillageTypes)).get(classPathListIndex))).trim().toLowerCase().equals(Reference.EMPTYSTRING));
    }
    
    
    // Pasted in from StructureVillagePieces so that I can access it, particularly to expand the allowed village biomes
    // This prepares a new path component to build upon
    public static StructureComponent getNextVillageStructureComponent(StartVN start, List components, Random random, int x, int y, int z, int coordBaseMode, int componentType)
    {
        if (componentType > 50)
        {
            return null;
        }
        else if (Math.abs(x - start.getBoundingBox().minX) <= 112 && Math.abs(z - start.getBoundingBox().minZ) <= 112)
        {
			// Attach another structure
			Method getNextVillageComponent_reflected = ReflectionHelper.findMethod(
					StructureVillagePieces.class, null, new String[]{Reference.REFL_getNextVillageComponent, Reference.REFL_getNextVillageComponent_OBF},
					StructureVillagePieces.Start.class, List.class, Random.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE
					);
			
			//StructureVillagePieces.Village structurecomponent = StructureVillagePieces.getNextVillageComponent(start, components, random, x, y, z, coordBaseMode, componentType + 1);
			StructureVillagePieces.Village structurecomponent = null;
			try {structurecomponent = (StructureVillagePieces.Village)getNextVillageComponent_reflected.invoke(start, (StructureVillagePieces.Start)start, components, random, x, y, z, coordBaseMode, componentType + 1);}
    		catch (Exception e) {if (GeneralConfig.debugMessages) LogHelper.warn("Could not invoke StructureVillagePieces.getNextVillageComponent method");}
			
            if (structurecomponent != null)
            {
            	// Substitute old torch with the new one
            	if (structurecomponent instanceof StructureVillagePieces.Torch)
            	{
            		StructureBoundingBox decorTorchBB = StructureVillageVN.DecorTorch.findPieceBox(start, components, random, x, y, z, coordBaseMode);
            		if (decorTorchBB==null) {return null;}
            		structurecomponent = new StructureVillageVN.DecorTorch(start, componentType, random, decorTorchBB, coordBaseMode);
            	}
            	
                int medianX = (structurecomponent.getBoundingBox().minX + structurecomponent.getBoundingBox().maxX) / 2;
                int medianZ = (structurecomponent.getBoundingBox().minZ + structurecomponent.getBoundingBox().maxZ) / 2;
                int rangeX = structurecomponent.getBoundingBox().maxX - structurecomponent.getBoundingBox().minX;
                int rangeZ = structurecomponent.getBoundingBox().maxZ - structurecomponent.getBoundingBox().minZ;
                int bboxWidth = rangeX > rangeZ ? rangeX : rangeZ;
                
                // Replaces the ordinary "areBiomesViable" method with one that uses the VN biome config list
                BiomeGenBase biome = start.getWorldChunkManager().getBiomeGenAt(medianX, medianZ);
            	
            	if (VillageGeneratorConfigHandler.spawnBiomesNames != null) // Biome list is not empty
        		{
            		Map<String, ArrayList<String>> mappedBiomes = VillageGeneratorConfigHandler.unpackBiomes(VillageGeneratorConfigHandler.spawnBiomesNames);
            		
        			for (int i = 0; i < mappedBiomes.get(Reference.KEY_BiomeNames).size(); i++)
        			{
        				if (mappedBiomes.get(Reference.KEY_BiomeNames).get(i).equals(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)))
        				{
        					BiomeManager.addVillageBiome(biome, true); // Set biome to be able to spawn villages
        					
        					components.add(structurecomponent);
                            start.field_74932_i.add(structurecomponent);
                            return structurecomponent;
        				}
        			}
        		}
            	/*
                if (start.getWorldChunkManager().areBiomesViable(medianX, medianZ, bboxWidth / 2 + 4, MapGenVillage.villageSpawnBiomes))
                {
                    components.add(village);
                    start.field_74932_i.add(village);
                    return village;
                }
                */
            }

            return null;
        }
        else
        {
            return null;
        }
    }
    
    
    /**
     * Pasted in from StructureVillagePieces.Path findPieceBox so that I can access it
     */
    public static StructureBoundingBox findPieceBox(StructureVillagePieces.Start start, List<StructureComponent> components, Random random, int x, int y, int z, int horizIndex)
    {
    	// Select a length for the road. Start with a random length of 21, 28, or 35,
    	// and then decrement 7 blocks at a time until the road doesn't intersect with any generated components
        for (int i = 7 * MathHelper.getRandomIntegerInRange(random, 3, 5); i >= 7; i -= 7)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(
            		x, y, z, // Structure coordinates
            		0, 0, 0, // u, v, w offset. The u and w offsets are positive for horizIndex <=1 and negative for horizIndex >=2
            		3, 3, i, // width, height, depth
            		horizIndex);
            
            if (StructureComponent.findIntersecting(components, structureboundingbox) == null)
            {
                return structureboundingbox;
            }
        }
        
        return null;
    }
    
    
    // Pasted in from StructureVillagePieces so that I can access it
    // This prepares a new path component to build upon
    public static StructureComponent generateAndAddRoadPiece(StructureVillagePieces.Start start, List components, Random random, int x, int y, int z, int horizIndex, int componentType)
    {
        if (componentType > 3 + start.terrainType) {return null;} // Idk what this is
        else if (Math.abs(x - start.getBoundingBox().minX) <= 112 && Math.abs(z - start.getBoundingBox().minZ) <= 112) // Village bb can't be larger than 112x112
        {
        	StructureBoundingBox structureboundingbox = findPieceBox(start, components, random, x, y, z, horizIndex);
        	
            if (structureboundingbox != null && structureboundingbox.minY > 10)
            {
                StructureVillageVN.PathVN path = new StructureVillageVN.PathVN(start, componentType, random, structureboundingbox, horizIndex);
                int medianX = (path.getBoundingBox().minX + path.getBoundingBox().maxX) / 2;
                int medianZ = (path.getBoundingBox().minZ + path.getBoundingBox().maxZ) / 2;
                int rangeX = path.getBoundingBox().maxX - path.getBoundingBox().minX;
                int rangeZ = path.getBoundingBox().maxZ - path.getBoundingBox().minZ;
                int bboxWidth = rangeX > rangeZ ? rangeX : rangeZ;
                
                // Replaces the ordinary "areBiomesViable" method with one that uses the VN biome config list
                BiomeGenBase biome = start.getWorldChunkManager().getBiomeGenAt(medianX, medianZ);
            	
            	if (VillageGeneratorConfigHandler.spawnBiomesNames != null) // Biome list is not empty
        		{
            		Map<String, ArrayList<String>> mappedBiomes = VillageGeneratorConfigHandler.unpackBiomes(VillageGeneratorConfigHandler.spawnBiomesNames);
            		
        			for (int i = 0; i < mappedBiomes.get(Reference.KEY_BiomeNames).size(); i++)
        			{
        				if (mappedBiomes.get(Reference.KEY_BiomeNames).get(i).equals(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)))
        				{
        					BiomeManager.addVillageBiome(biome, true); // Set biome to be able to spawn villages
        					
        					components.add(path);
                            start.field_74930_j.add(path);
                            return path;
        				}
        			}
        		}
            	
            }
            
            return null;
        }
        else
        {
            return null;
        }
    }
    
    
    /**
     * Returns the space above the topmost block that is solid or liquid. Does not count leaves or other foliage
     */
    public static int getAboveTopmostSolidOrLiquidBlockVN(World world, int posX, int posZ)
    {
    	return getAboveTopmostSolidOrLiquidBlockVN(world, posX, posZ, null);
    }
    public static int getAboveTopmostSolidOrLiquidBlockVN(World world, int posX, int posZ, Block[] groundLevelIgnoreList)
    {
        Chunk chunk = world.getChunkFromBlockCoords(posX, posZ);
        int posXwithinChunk = posX & 15;
        int posZwithinChunk = posZ & 15;
        
        for (int y=chunk.getTopFilledSegment() + 15; y > 5; --y)
        {
        	Block block = chunk.getBlock(posXwithinChunk, y, posZwithinChunk);
        	Material material = block.getMaterial();
        	
        	// Stop and return position above the current block if it...
        	if (
        			// ... is liquid
        			material.isLiquid()
        			|| ( // or
        					material.blocksMovement() // ... blocks movement
        					&& !material.isReplaceable() // isn't "replaceable" (e.g. you can place blocks into an replace tall grass)
        					&& !block.isLeaves(world, posX, y, posZ) // isn't leaves
        					&& !block.isFoliage(world, posX, y, posZ) // isn't foliage
        					&& !block.isWood(world, posX, y, posZ) // isn't a log
        					)
        			)
        	{
        		if (groundLevelIgnoreList != null)
				{
					boolean matchedBlockOnList = false;
					for (Block ignorableBlock : groundLevelIgnoreList)
					{
						if (block == ignorableBlock)
						{
							matchedBlockOnList = true;
						}
						else if (block == Blocks.bedrock)
						{
							return -1;
						} 
					}
					if (!matchedBlockOnList)
					{
						return y + 1;
					}
					else
					{
						continue;
					}
				}
        		
                return y + 1;
            }
        }
        
        return -1;
    }
    
    
    /**
     * Discover the y coordinate that will serve as the ground level of the supplied BoundingBox.
     * (An ACTUAL median of all the levels in the BB's horizontal rectangle).
     * 
     * Use outlineOnly if you'd like to tally only the boundary values.
     * 
     * If outlineOnly is true, use sideFlag to specify which boundaries:
     * +1: front
     * +2: left (wrt coordbase 0 or 1)
     * +4: back
     * +8: right (wrt coordbase 0 or 1)
     * 
     * horizIndex is the integer that represents the orientation of the structure.
     */
    public static int getMedianGroundLevel(World world, StructureBoundingBox boundingBox, boolean outlineOnly, byte sideFlag, int horizIndex)
    {
    	return getMedianGroundLevel(world, boundingBox, outlineOnly, sideFlag, horizIndex, 1);
    }
    public static int getMedianGroundLevel(World world, StructureBoundingBox boundingBox, boolean outlineOnly, byte sideFlag, int horizIndex, int expandBBOutward)
    {
    	if (expandBBOutward != 0)
    	{
    		boundingBox = new StructureBoundingBox(boundingBox.minX-expandBBOutward, boundingBox.minZ-expandBBOutward, boundingBox.maxX+expandBBOutward, boundingBox.maxZ+expandBBOutward);
    	}
    	
    	ArrayList<Integer> i = new ArrayList<Integer>();
    	
        for (int k = boundingBox.minZ; k <= boundingBox.maxZ; ++k)
        {
            for (int l = boundingBox.minX; l <= boundingBox.maxX; ++l)
            {
                if (boundingBox.isVecInside(l, 64, k))
                {
                	if (!outlineOnly || (outlineOnly &&
                			(
                					(k==boundingBox.minZ && (sideFlag&(new int[]{1,2,4,2}[horizIndex]))>0) ||
                					(k==boundingBox.maxZ && (sideFlag&(new int[]{4,8,1,8}[horizIndex]))>0) ||
                					(l==boundingBox.minX && (sideFlag&(new int[]{2,4,2,1}[horizIndex]))>0) ||
                					(l==boundingBox.maxX && (sideFlag&(new int[]{8,1,8,4}[horizIndex]))>0) ||
                					false
                					)
                			))
                	{
                		int aboveTopLevel = getAboveTopmostSolidOrLiquidBlockVN(world, l, k);
                		if (aboveTopLevel != -1) {i.add(aboveTopLevel);}
                	}
                }
            }
        }
        
        return FunctionsVN.medianIntArray(i, true);
    }
    
    
    /**
     * Biome-specific block replacement
     */
    public static Object[] getBiomeSpecificBlockObject(Block block, int meta, MaterialType materialType, BiomeGenBase biome, boolean disallowModSubs)
    {
    	if (materialType==null || biome==null) {return new Object[]{block, meta};}
    	int woodMeta = materialType.woodMeta;
    	Object[] modobject;
    	
    	switch (materialType)
    	{
    	default:
    	case OAK:
    		if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves; meta=0; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	// Other stuff
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
    		if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
        	                                                   {block=Blocks.oak_stairs; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
        	                                                   {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
        	                                                   {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
        	                                                   {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
    	case SPRUCE:
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves; meta=1; break;}
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=Blocks.spruce_stairs; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.spruce_stairs; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
        	                                                   {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	// No snow conversion because snow is okay in spruce biomes
        	if (block == Blocks.ice)                           {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case BIRCH:
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves; meta=2; break;}
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=Blocks.birch_stairs; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.birch_stairs; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case JUNGLE:
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves; meta=3; break;}
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=Blocks.jungle_stairs; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab && (meta==1||meta==9)) {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;} // Sandstone slab into stone brick slab
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.jungle_stairs; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; meta=1; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case ACACIA:
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log2; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves2; meta=0; break;}
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=Blocks.acacia_stairs; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.acacia_stairs; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case DARK_OAK:
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log2; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves2; meta=1; break;}
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=Blocks.dark_oak_stairs; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.dark_oak_stairs; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case SAND:
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves; meta=3; break;}
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.sandstone; meta=2; break;} // Cut sandstone
        	if (block == Blocks.stonebrick && meta==3)        {block=Blocks.sandstone; meta=1; break;} // Chiseled stone into chiseled sandstone
        	if (block == Blocks.stonebrick)                    {block=Blocks.sandstone; meta=2; break;} // Stone brick into cut sandstone
        	if (block == Blocks.cobblestone)                   {block=Blocks.sandstone; meta=0; break;} // Regular sandstone
        	if (block == Blocks.stone && meta == 0)            {block=Blocks.sandstone; meta=0; break;} // Regular stone into regular sandstone
        	if (block == Blocks.mossy_cobblestone)             {block=Blocks.sandstone; meta=0; break;} // Regular sandstone
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;} // Jungle planks
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;} // Jungle fence
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;} // Jungle fence gate
        	if (block == Blocks.oak_stairs)                    {block=Blocks.jungle_stairs; break;}
        	if (block == Blocks.stone_stairs)                  {block=Blocks.sandstone_stairs; break;}
        	if (block == Blocks.cobblestone_wall || 
        			(ModObjects.chooseModStoneBrickWallBlock() != null && block == (Block)(ModObjects.chooseModStoneBrickWallBlock()[0])))
        													   {
        															modobject = ModObjects.chooseModSandstoneWall(false);
													        		if (modobject!=null) {block=(Block)modobject[0]; meta = (Integer)modobject[1];}
													        		break;
															   } // Sandstone wall
        	if (block == Blocks.gravel)                        {block=Blocks.sandstone; meta=0; break;}
        	if (block == Blocks.dirt)                          {block=Blocks.sand; meta=0; break;}
        	if (block == Blocks.grass)                         {block=Blocks.sand; meta=0; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;} // Jungle slab
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;} // Jungle door
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;} // Jungle trapdoor
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==3? 1: meta==11? 9 : meta; break;} // Sandstone slab
        	//if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=4; break;} // Brick double slab
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sapling)                       {block=Blocks.deadbush; meta=0; break;}
        	if (block == Blocks.snow)                          {block=Blocks.sand; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.sandstone; meta=0; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.sandstone; meta=2; break;} // Cut sandstone
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.sandstone; meta=1; break;} // Chiseled sandstone
        	
        	break;
        	
        case MESA:
        	if (block == Blocks.cobblestone)                   {block=Blocks.hardened_clay; meta=0; break;}
        	if (block == Blocks.stone && meta==0)              {block=Blocks.hardened_clay; meta=0; break;} // Regular stone into terracotta
        	if (block == Blocks.mossy_cobblestone)             {block=Blocks.hardened_clay; meta=0; break;}
        	if (block == Blocks.stonebrick)                    {block=Blocks.brick_block; meta=0; break;} // Stone brick into adobe brick
        	if (block == Blocks.stone_stairs)                  {block=Blocks.brick_stairs; break;}
        	if (block == Blocks.gravel)                        {block=Blocks.hardened_clay; meta=0; break;}
        	if (block == Blocks.stone_slab && (meta==3 || meta==11))
        	                                                   {block=Blocks.stone_slab; meta=meta==3? 4: meta==11? 12 : meta; break;} // Stone brick slab into adobe brick
        	if (block == Blocks.sand)                          {block=Blocks.sand; meta=1; break;} // Red Sand
        	if (block == Blocks.cobblestone_wall
        			|| block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]))
        	                                                   {
																	modobject = ModObjects.chooseModSandstoneWall(true);
													        		if (modobject!=null) {block=(Block)modobject[0]; meta = (Integer)modobject[1];}
													        		break;
															   } // Brick wall
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;} // Jungle door
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.sandstone)                     {
        															block = ModObjects.chooseModRedSandstone();
        															if (block == null) {block=Blocks.sandstone; break;}
        															else {meta=0; break;}
												        	   }
        	if (block == Blocks.stone_slab)                    {
																	modobject = ModObjects.chooseModRedSandstoneSlab(meta>=8);
																	if (modobject == null) {block=Blocks.stone_slab; meta=meta<8? 1: 9;}
																	else {block=(Block)modobject[0]; meta = (Integer)modobject[1];}
																	break;
											        		   }
        	if (block == Blocks.sandstone_stairs)              {
																	block = ModObjects.chooseModRedSandstoneStairs();
																	if (block == null) {block=Blocks.sandstone_stairs; break;}
																	else {break;}
													    	   }
        	if (block != null && ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false))
													           {
																	block = ModObjects.chooseModSmoothSandstoneStairs(true);
																	if (block == null) {
																		block = ModObjects.chooseModRedSandstoneStairs();
																		if (block == null) {
																			block = Blocks.sandstone_stairs;
																		}
																		break;}
																	else {break;}
													    	   }
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                									           {
																	modobject = ModObjects.chooseModSmoothSandstoneSlab(meta>=8, true);
																	block=(Block)modobject[0]; meta = (Integer)modobject[1];
																	break;
													    	   }
        	if (block != null && block == Block.getBlockFromName(ModObjects.smoothSandstoneUTD)) {
																					        		modobject=ModObjects.chooseModSmoothSandstoneBlock(true);
																					        		block=(Block)modobject[0]; meta=(Integer)modobject[1];
																					        		}
        	if (block == Blocks.sapling)                       {block=Blocks.tallgrass; meta=0; break;} // Shrub
        	if (block == Blocks.snow)                          {block=Blocks.sand; meta=1; break;} // Red Sand
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.hardened_clay; meta=0; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.hardened_clay; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.hardened_clay; meta=0; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case SNOW:
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.leaves; meta=1; break;}
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.log; meta=(meta/4)*4 + woodMeta%4; break;}
        	if (block == Blocks.planks)                        {block=Blocks.planks; meta=woodMeta; break;}
        	if (block == Blocks.fence)                         {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModFenceGate(woodMeta); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=Blocks.spruce_stairs; break;}
        	if (block == Blocks.wooden_slab)                   {block=Blocks.wooden_slab; meta=meta==0? 0 +woodMeta: meta==8? 8 +woodMeta : meta; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseWoodenDoor(woodMeta); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseWoodenButton(woodMeta); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModPressurePlate(woodMeta); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModWoodenTrapdoor(woodMeta); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModLadderBlock(woodMeta); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCraftingTable(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBookshelf(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModChest(woodMeta); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.mossy_cobblestone)             {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stonebrick && meta==1)         {meta=0;} // Mossy stone brick to regular
        	if (block != null && block == ModObjects.chooseModMossyCobblestoneStairsBlock()) {block = Blocks.stone_stairs; break; } // Mossy cobblestone stairs
			if (block != null && block == ModObjects.chooseModMossyStoneBrickStairsBlock()) {block = Blocks.stone_brick_stairs; break;} // Mossy stone brick stairs
        	if (block == Blocks.cobblestone_wall && meta==1)   {meta=0;} // Mossy cobblestone wall to regular
        	if (block != null && ModObjects.chooseModMossyStoneBrickWallBlock() != null && block == (Block)ModObjects.chooseModMossyStoneBrickWallBlock()[0])
			   												   {
        															modobject = ModObjects.chooseModStoneBrickWallBlock();
																	if (modobject!=null) {block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
			   												   }
        	if (block != null && block == ModObjects.chooseModMossyCobblestoneStairsBlock()) {block = Blocks.stone_stairs; break;} // Mossy cobblestone stairs
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModWoodenSignBlock(woodMeta, true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModWoodenSignBlock(woodMeta, false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}        	
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block!=null && ModObjects.chooseModMossyStoneBrickSlabBlockObject(true)!=null && block == (Block)ModObjects.chooseModMossyStoneBrickSlabBlockObject(true)[0]) // Mossy stone brick slab into stone brick slab
															   {block = Blocks.stone_slab;
        														meta = meta==(Integer)ModObjects.chooseModMossyStoneBrickSlabBlockObject(true)[1]?13:5;
																break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.planks; meta=woodMeta; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.spruce_stairs; break;}
        	if (block != null && block == Block.getBlockFromName(ModObjects.smoothSandstoneSlabUTD)) {block=Blocks.wooden_slab; meta=meta+woodMeta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject = ModObjects.chooseModFence(woodMeta); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.sapling; meta=woodMeta; break;}
        	
        	break;
        	
    	case MUSHROOM:
        	if (block == Blocks.log || block == Blocks.log2)   {block=Blocks.brown_mushroom_block; meta=15; break;} // Stem on all six sides
        	if (block == Blocks.leaves || block == Blocks.leaves2) {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block == Blocks.cobblestone)                   {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block == Blocks.mossy_cobblestone)             {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block == Blocks.planks)                        {block=Blocks.brown_mushroom_block; meta=0; break;} // Pores on all six sides
        	if (block == Blocks.stonebrick && meta==3)        {block=Blocks.brown_mushroom_block; meta=14; break;} // Chiseled stone brick into cap on all sides
        	if (block == Blocks.stonebrick)                    {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.brown_mushroom_block; meta=14; break;} // Chiseled sandstone into cap on all sides
        	if (block == Blocks.sandstone)                     {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {block=Blocks.brown_mushroom_block; meta=0; break;} // Smooth sandstone into pores on all six sides
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs || block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=Blocks.stone_stairs; break;}
        	if (block != null && block == Block.getBlockFromName(ModObjects.smoothSandstoneSlabUTD)) {block=Blocks.stone_slab; meta=meta==8 ? 11: meta==0? 3:meta; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
			                                                   {block=Blocks.planks; meta=woodMeta; break;}
        	if (block != null && block == Block.getBlockFromName(ModObjects.smoothSandstoneUTD)) {block=Blocks.brown_mushroom_block; meta=0; break;}
        	if (block != null && block == Block.getBlockFromName(ModObjects.sandstoneWallUTD)) {block=Blocks.cobblestone_wall; meta=0; break;}
        	if (block != null && block == Block.getBlockFromName(ModObjects.wallRC) && meta==11) {block=Blocks.cobblestone_wall; meta=0; break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {block=Blocks.stone_slab; meta=meta<8? 3 : 11; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {block=Blocks.brown_mushroom; meta=0; break;}
        	if (block == Blocks.grass)                         {block=Blocks.mycelium; meta=0; break;}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {block=Blocks.brown_mushroom_block; meta=0; break;} // Pores on all six sides
        	if (block == Blocks.packed_ice)                    {block=Blocks.brown_mushroom_block; meta=14; break;} // Cap on all six sides
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.brown_mushroom_block; meta=14; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case BAMBOO:
        	if (block == Blocks.log || block == Blocks.log2)   {modobject=ModObjects.chooseModBambooLog(meta=(meta/4)*4, false); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {modobject=ModObjects.chooseModBambooLeaves(true); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.planks)                        {modobject=ModObjects.chooseModBambooPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence)                         {modobject=ModObjects.chooseModBambooFence(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModBambooFenceGate(); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=ModObjects.chooseModBambooStairs(); meta=0; break;}
        	if (block == Blocks.wooden_slab)                   {modobject=ModObjects.chooseModBambooSlab(meta>=8); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseModBambooDoor(); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseModBambooButton(); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModBambooPressurePlate(); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModBambooTrapdoor(); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModBambooLadderBlock(); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModBambooCraftingTable(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModBambooBookshelf(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModBambooChest(); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModBambooSignBlock(true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModBambooSignBlock(false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {modobject=ModObjects.chooseModBambooPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=ModObjects.chooseModBambooStairs(); break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {modobject=ModObjects.chooseModBambooSlab(meta>=8); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {modobject=ModObjects.chooseModBambooPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject=ModObjects.chooseModBambooFence(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {ItemStack moditemstack=ModObjects.chooseModBambooSapling();
        														if (moditemstack!=null) {block=Block.getBlockFromItem(moditemstack.getItem()); meta=moditemstack.getItemDamage(); break;}}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {modobject=ModObjects.chooseModBambooPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
        	
        case CHERRY:
        	if (block == Blocks.log || block == Blocks.log2)   {modobject=ModObjects.chooseModCherryLog(meta=(meta/4)*4, false); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.leaves || block == Blocks.leaves2) {modobject=ModObjects.chooseModCherryLeaves(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.planks)                        {modobject=ModObjects.chooseModCherryPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence)                         {modobject=ModObjects.chooseModCherryFence(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.fence_gate)                    {block=ModObjects.chooseModCherryFenceGate(); meta=0; break;}
        	if (block == Blocks.oak_stairs)                    {block=ModObjects.chooseModCherryStairs(); meta=0; break;}
        	if (block == Blocks.wooden_slab)                   {modobject=ModObjects.chooseModCherrySlab(meta>=8); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.wooden_door)                   {block=ModObjects.chooseModCherryDoor(); break;}
        	if (block == Blocks.wooden_button)                 {block=ModObjects.chooseModCherryButton(); break;}
        	if (block == Blocks.wooden_pressure_plate)         {block=ModObjects.chooseModCherryPressurePlate(); meta=0; break;}
        	if (block == Blocks.trapdoor)                      {block=ModObjects.chooseModCherryTrapdoor(); break;}
        	if (block == Blocks.ladder)                        {block=ModObjects.chooseModCherryLadderBlock(); break;}
        	if (block == Blocks.crafting_table)                {modobject = ModObjects.chooseModCherryCraftingTable(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.bookshelf)                     {modobject = ModObjects.chooseModCherryBookshelf(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.chest)                         {block=ModObjects.chooseModCherryChest(); meta=0; break;}
        	if (block == Blocks.trapped_chest)                 {block=ModObjects.chooseModTrappedChest(woodMeta); meta=0; break;}
        	if (block == Blocks.standing_sign)                 {block=ModObjects.chooseModCherrySignBlock(true); meta=meta/4; break;}
        	if (block == Blocks.wall_sign)                     {block=ModObjects.chooseModCherrySignBlock(false); break;}
        	if (block == Blocks.sandstone && meta==2)          {block=Blocks.stonebrick; meta=0; break;} // Cut sandstone into stone brick
        	if (block == Blocks.sandstone && meta==1)          {block=Blocks.stonebrick; meta=3; break;} // Chiseled sandstone into chiseled stone
        	if (block == Blocks.sandstone)                     {block=Blocks.cobblestone; meta=0; break;}
        	if (block == Blocks.stone_slab)                    {block=Blocks.stone_slab; meta=meta==1? 3: meta==9? 11 : meta; break;}
        	if (block == Blocks.double_stone_slab && meta==9)  {modobject=ModObjects.chooseModCherryPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;} // Smooth sandstone into planks
        	if (block == Blocks.double_stone_slab)             {block=Blocks.double_stone_slab; meta=meta==1? 0 : meta; break;}
        	if (block == Blocks.sandstone_stairs)              {block=Blocks.stone_stairs; break;}
        	if (block != null && (ModObjects.chooseModSmoothSandstoneStairs(false) != null && block == ModObjects.chooseModSmoothSandstoneStairs(false)))
                                                               {block=ModObjects.chooseModCherryStairs(); break;}
        	if (block != null && block == (Block)(ModObjects.chooseModSmoothSandstoneSlab(false, false)[0]))
                                                               {modobject=ModObjects.chooseModCherrySlab(meta>=8); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && ModObjects.chooseModSmoothSandstoneBlock(false) != null && block == (Block)(ModObjects.chooseModSmoothSandstoneBlock(false)[0]))
        													   {modobject=ModObjects.chooseModCherryPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && ModObjects.chooseModSandstoneWall(false) != null && block == (Block)(ModObjects.chooseModSandstoneWall(false)[0]) && meta == (Integer)(ModObjects.chooseModSandstoneWall(false)[1]))
                                                               {modobject=ModObjects.chooseModCherryFence(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block != null && (ModObjects.chooseModCutSandstoneSlab(false, false) != null && block == (Block)(ModObjects.chooseModCutSandstoneSlab(false, false)[0])))
                                                               {block=Blocks.stone_slab; meta=meta>=8 ? 13 : 5;}
        	if (block == Blocks.sapling)                       {ItemStack moditemstack=ModObjects.chooseModCherrySapling();
																if (moditemstack!=null) {block=Block.getBlockFromItem(moditemstack.getItem()); meta=moditemstack.getItemDamage(); break;}}
        	if (block == Blocks.snow)                          {block=Blocks.dirt; meta=0; break;}
        	if (block == Blocks.snow_layer)                    {block=Blocks.air; meta=0; break;}
        	if (block == Blocks.ice)                           {modobject=ModObjects.chooseModCherryPlank(); block=(Block)modobject[0]; meta=(Integer)modobject[1]; break;}
        	if (block == Blocks.packed_ice)                    {block=Blocks.cobblestone; meta=0; break;}
        	if (block != null && block == (Block)ModObjects.chooseModBlueIceBlock()[0]) {block = Blocks.stonebrick; break;} // Have to place below packed_ice because this defaults to packed_ice
        	
        	break;
    	}
    	
    	// Post Forge event
    	if (!disallowModSubs)
    	{
    		BiomeEvent.GetVillageBlockID villageBlockEvent = new BiomeEvent.GetVillageBlockID(biome == null ? null : biome, block, meta);
            MinecraftForge.TERRAIN_GEN_BUS.post(villageBlockEvent);
            BiomeEvent.GetVillageBlockMeta villageMetaEvent = new BiomeEvent.GetVillageBlockMeta(biome == null ? null : biome, block, meta);
            MinecraftForge.TERRAIN_GEN_BUS.post(villageMetaEvent);
            
            if (villageBlockEvent.getResult() == Result.DENY && villageBlockEvent.replacement!=null) {block = villageBlockEvent.replacement;}
            if (villageMetaEvent.getResult() == Result.DENY && villageMetaEvent.replacement>=0) {meta = villageMetaEvent.replacement;}
    	}
    	
        return new Object[]{block, meta};
    }
    
    /**
     * Give this method the orientation of a sign or banner and the base mode of the structure it's in,
     * and it'll give you back the required meta value for construction.
     * For relative orientations, use:
     * 
     * HANGING:
     * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
     *   
     * STANDING:
     * 0=fore-facing (away from you); 4=right-facing; 8=back-facing (toward you); 12=left-facing
     */
    public static int getSignRotationMeta(int relativeOrientation, int coordBaseMode, boolean isHangingOnWall)
    {
    	if(isHangingOnWall)
    	{
    		switch (relativeOrientation)
    		{
    		case 0: // Facing away
    			return new int[]{3,4,2,5}[coordBaseMode];
    		case 1: // Facing right
    			return new int[]{5,3,5,3}[coordBaseMode];
    		case 2: // Facing you
    			return new int[]{2,5,3,4}[coordBaseMode];
    		case 3: // Facing left
    			return new int[]{4,2,4,2}[coordBaseMode];
    		}
    	}
    	else
    	{
    		return coordBaseMode <=1 ? ((coordBaseMode==1 ? 24 : 16)-(relativeOrientation+coordBaseMode*4))%16 : (relativeOrientation+coordBaseMode*4)%16;
    	}
    	return 0;
    }
    
    /**
     * Give this method the orientation of a hanging torch and the base mode of the structure it's in,
     * and it'll give you back the required meta value for construction.
     * For relative orientations, use:
     * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
     */
    public static int getTorchRotationMeta(int relativeOrientation, int coordBaseMode)
    {
		switch (relativeOrientation)
		{
		case 0: // Facing away
			return new int[]{3,2,4,1}[coordBaseMode];
		case 1: // Facing right
			return new int[]{1,3,1,3}[coordBaseMode];
		case 2: // Facing you
			return new int[]{4,1,3,2}[coordBaseMode];
		case 3: // Facing left
			return new int[]{2,4,2,4}[coordBaseMode];
		default: // Torch will be standing upright, hopefully
			return 0;
		}
    }
    
    public static int seaLevel = 63;
	
    /**
     * Sets the path-specific block into the world
     * The block will get set at the ground height or posY, whichever is higher.
     * Returns the height at which the block was placed
     */
    public static int setPathSpecificBlock(World world, MaterialType materialType, BiomeGenBase biome, boolean disallowModSubs, int posX, int posY, int posZ, boolean searchDownward)
    {
    	return setPathSpecificBlock(world, materialType, biome, disallowModSubs, posX, posY, posZ, searchDownward, true);
    }
    public static int setPathSpecificBlock(World world, MaterialType materialType, BiomeGenBase biome, boolean disallowModSubs, int posX, int posY, int posZ, boolean searchDownward, boolean allowGrassPath)
    {
    	// Regenerate these if null
    	if (materialType==null) {materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(world, posX, posZ);}
    	if (biome==null) {biome = world.getBiomeGenForCoords(posX, posZ);}
    	
    	// Top block level
    	int surfaceY = searchDownward ? StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, posX, posZ)-1 : posY;
    	
    	// Raise Y to be at least below sea level
    	if (surfaceY < seaLevel) {surfaceY = seaLevel-1;}
    	
    	do
    	{
    		Block surfaceBlock = world.getBlock(posX, surfaceY, posZ);
    		String targetBlockRegistryName = Block.blockRegistry.getNameForObject(surfaceBlock);
    		
    		// Replace grass with grass path
    		if ((surfaceBlock instanceof BlockGrass || surfaceBlock instanceof BlockDirt
    				|| (surfaceBlock.getMaterial() == Material.grass && surfaceBlock.getMaterial().blocksMovement() && surfaceBlock.renderAsNormalBlock())
    				) && world.isAirBlock(posX, surfaceY+1, posZ)
    				&& allowGrassPath)
    		{
    	    	Object[] grassPath = getBiomeSpecificBlockObject(ModObjects.chooseModPathBlock(), 0, materialType, biome, disallowModSubs);
    			world.setBlock(posX, surfaceY, posZ, (Block)grassPath[0], (Integer)grassPath[1], 2);
				
    			// Check if below block is also grass path, and replace it to prevent path-on-path stacks
				int yDownScan = surfaceY;
				for (int i=1; i<=4; i++)
				{
					if (surfaceY-i > 0 && world.getBlock(posX, surfaceY-i, posZ) == ModObjects.chooseModPathBlock() && (world.getBlock(posX, surfaceY-i, posZ) != Blocks.gravel))
					{
						world.setBlock(posX, surfaceY-i, posZ, Blocks.dirt, 0, 2);
					}
				}
				
				return surfaceY;
    		}
    		
    		// Replace sand with gravel supported by cobblestone
    		if (surfaceBlock instanceof BlockSand)
    		{
    	    	Object[] gravel = getBiomeSpecificBlockObject(Blocks.gravel, 0, materialType, biome, disallowModSubs);
    	    	Object[] cobblestone = getBiomeSpecificBlockObject(Blocks.cobblestone, 0, materialType, biome, disallowModSubs);
    			world.setBlock(posX, surfaceY, posZ, (Block)gravel[0], (Integer)gravel[1], 2);
    			world.setBlock(posX, surfaceY-1, posZ, (Block)cobblestone[0], (Integer)cobblestone[1], 2);
    			return surfaceY;
    		}
    		
    		// Replace lava with two-layer cobblestone
    		if (surfaceBlock==Blocks.lava || surfaceBlock==Blocks.flowing_lava
					|| targetBlockRegistryName.contains("streams:river/tile.lava")
					)
    		{
    	    	Object[] cobblestone = getBiomeSpecificBlockObject(Blocks.cobblestone, 0, materialType, biome, disallowModSubs);
    			world.setBlock(posX, surfaceY, posZ, (Block)cobblestone[0], (Integer)cobblestone[1], 2);
    			
    			// Add cobblestone supports
    			int yDownScan = surfaceY;
    			if (MathHelper.abs_int(posX)%2==0 && MathHelper.abs_int(posZ)%2==0)
    			{
    				while(yDownScan > 0 && world.getBlock(posX, --yDownScan, posZ).getMaterial().isLiquid())
    				{
    					world.setBlock(posX, yDownScan, posZ, (Block)cobblestone[0], (Integer)cobblestone[1], 2);
    				}
    			}
    			
    			return surfaceY;
    		}
    		
    		// Replace other liquid or ice with planks
    		if (surfaceBlock.getMaterial().isLiquid() || surfaceBlock instanceof BlockIce || surfaceBlock instanceof BlockPackedIce 
					|| targetBlockRegistryName.equals(ModObjects.mudBOP)
					|| targetBlockRegistryName.equals(ModObjects.mudEF)
					|| targetBlockRegistryName.contains("MFQM:")
					|| targetBlockRegistryName.contains("streams:river/tile.water")
    				)
    		{
    	    	Object[] planks = getBiomeSpecificBlockObject(Blocks.planks, 0, materialType, biome, disallowModSubs);
    			world.setBlock(posX, surfaceY, posZ, (Block)planks[0], (Integer)planks[1], 2);
    			
    			// Clear space above just in case it's a lilypad
    			world.setBlockToAir(posX, surfaceY+1, posZ);
    			
    			// Add log support
    			int yDownScan = surfaceY;
    			if (MathHelper.abs_int(posX)%2==0 && MathHelper.abs_int(posZ)%2==0)
    			{
    		    	Object[] logVert = getBiomeSpecificBlockObject(Blocks.log, 0, materialType, biome, disallowModSubs);
    				while(yDownScan > 0 && world.getBlock(posX, --yDownScan, posZ).getMaterial().isLiquid())
    				{
    					world.setBlock(posX, yDownScan, posZ, (Block)logVert[0], (Integer)logVert[1], 2);
    				}
    			}
    			
    			return surfaceY;
    		}
    		
    		surfaceY -=1;
    	}
    	while(surfaceY >= seaLevel-1);
    	
		return -1;
    }
    
    /**
     * Contracts bounding box by amount specified in X, Y, Z
     */
    public static StructureBoundingBox contractBB(StructureBoundingBox structureBoundingBox, int xAmount, int yAmount, int zAmount)
    {
    	return new StructureBoundingBox(
    			structureBoundingBox.minX+MathHelper.abs_int(xAmount),
    			structureBoundingBox.minY+MathHelper.abs_int(yAmount),
    			structureBoundingBox.minZ+MathHelper.abs_int(zAmount),
    			structureBoundingBox.maxX-MathHelper.abs_int(xAmount),
    			structureBoundingBox.maxY-MathHelper.abs_int(yAmount),
    			structureBoundingBox.maxZ-MathHelper.abs_int(zAmount)
    			);
    }
    
    /**
     * Contracts bounding box by specified X, Z amount
     */
    public static StructureBoundingBox contractBB(StructureBoundingBox structureBoundingBox, int xAmount, int zAmount)
    {
    	return contractBB(structureBoundingBox, xAmount, 0, zAmount);
    }
    
    /**
     * Contracts bounding box by specified amount in all dimensions
     */
    public static StructureBoundingBox contractBB(StructureBoundingBox structureBoundingBox, int amount)
    {
    	return contractBB(structureBoundingBox, amount, amount, amount);
    }
    
    /**
     * This method checks to see if VN info exists for this village (name, banner, color, etc.)
     * If that information does not exist, it instead makes it.
     */
    public static NBTTagCompound getOrMakeVNInfo(World world, int posX, int posY, int posZ)
    {
    	int townColorMeta;
    	
    	String townSignEntry=Reference.EMPTYSTRING;
    	String namePrefix; String nameRoot; String nameSuffix;
    	NBTTagCompound bannerNBT;
        int townX; int townY; int townZ;
		NBTTagCompound villagetagcompound = new NBTTagCompound();
		FunctionsVN.VillageType villageType;
		
    	// Set random seed
    	Random randomFromXYZ = new Random();
    	randomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(posX, posY, posZ)
    			);
		
    	BiomeGenBase biome = world.getBiomeGenForCoords(posX, posZ);
    	
		// First, search through all previously generated VN villages and see if this is inside
    	// the bounding box of one of them.
    	
		
		// --- TRY 1: See if the village already exists in the vanilla collection object and try to match it to this village --- //
		
		try
		{
			Village villageNearTarget = world.villageCollectionObj.findNearestVillage(posX, posY, posZ, VILLAGE_RADIUS_BUFFER);
			
			if (villageNearTarget != null) // There is a town.
			{
				int villageRadius = villageNearTarget.getVillageRadius();
				int popSize = villageNearTarget.getNumVillagers();
				int centerX = villageNearTarget.getCenter().posX; // Village X position
				int centerY = villageNearTarget.getCenter().posY; // Village Y position
				int centerZ = villageNearTarget.getCenter().posZ; // Village Z position
				
				// Let's see if we can find a sign near that located village center!
				VNWorldDataStructure data = VNWorldDataStructure.forWorld(world, Reference.KEY_villagenames_Village, Reference.KEY_NamedStructures);
				// .getTagList() will return all the entries under the specific village name.
				NBTTagCompound tagCompound = data.getData();
				Set tagmapKeyset = tagCompound.func_150296_c(); // Gets the town key list: "coordinates"

				Iterator itr = tagmapKeyset.iterator();
				
				//Placeholders for villagenames.dat tags
				boolean signLocated = false; //Use this to record whether or not a sign was found
				boolean isColony = false; //Use this to record whether or not the village was naturally generated
				
				while(itr.hasNext()) // Going through the list of VN villages
				{
					Object element = itr.next();
					townSignEntry = element.toString(); //Text name of village header (e.g. "x535y80z39")
					//The only index that has data is 0:
					NBTTagList nbttaglist = tagCompound.getTagList(townSignEntry, tagCompound.getId());
		            villagetagcompound = nbttaglist.getCompoundTagAt(0);
					
					// Retrieve the "sign" coordinates
					townColorMeta = villagetagcompound.getInteger(Reference.KEY_townColor);
					townX = villagetagcompound.getInteger(Reference.KEY_signX);
					townY = villagetagcompound.getInteger(Reference.KEY_signY);
					townZ = villagetagcompound.getInteger(Reference.KEY_signZ);
					namePrefix = villagetagcompound.getString(Reference.KEY_namePrefix);
					nameRoot = villagetagcompound.getString(Reference.KEY_nameRoot);
					nameSuffix = villagetagcompound.getString(Reference.KEY_nameSuffix);
					villageType = villagetagcompound.hasKey(Reference.KEY_villageType) ? FunctionsVN.VillageType.getVillageTypeFromName(villagetagcompound.getString(Reference.KEY_villageType), VillageType.PLAINS) : FunctionsVN.VillageType.getVillageTypeFromBiome(world, townX, townZ);
			        villageType = FunctionsVN.VillageType.changeVillageTypeToNullIfDefaultedPlains(villageType, world, townX, townZ); // Resets to default color pool if this is a "default" Plains type
					
					double[] colorWeightsPlusVillageTypeWeighting = BannerGenerator.getColorWeightsBasedOnVillageType(villageType);
					
					// Obtain the array of banner colors from the banner tag, if there is one
					boolean updateTownNBT=false;
					int[] townColorArray = new int[]{townColorMeta,-1,-1,-1,-1,-1,-1};
					if (villagetagcompound.hasKey(Reference.KEY_BlockEntityTag, 10))
	        		{
	        			bannerNBT = villagetagcompound.getCompoundTag(Reference.KEY_BlockEntityTag);
	        			if (bannerNBT.hasKey(Reference.KEY_Patterns, 9)) // 9 is Tag List
	        	        {
	        				NBTTagList nbttaglistPattern = bannerNBT.getTagList(Reference.KEY_Patterns, 9);
	        				
	        				// The banner color array has repeat values. Create a version that does not. 
	        				ArrayList<Integer> colorSet = new ArrayList();
	        				// Add the first element straight away
	        				colorSet.add(townColorMeta);
	        				// Go through the colors in the array and add them only if they're unique
	        				for (int i=0; i < nbttaglistPattern.tagCount(); i++)
	        				{
	        					NBTTagCompound patterntag = nbttaglistPattern.getCompoundTagAt(i);
	        					if (patterntag.hasKey(Reference.KEY_Color))
	        					{
	        						int candidateColor = patterntag.getInteger(Reference.KEY_Color);
	        						
	        						boolean matchFound = false;
	            					// Go through colors already in the set and seee if this matches any of them
	            					for (int j=0; j<colorSet.size(); j++) {if (candidateColor==colorSet.get(j)) {matchFound=true; break;}}
	            					// Color is unique!
	            					if (!matchFound) {colorSet.add(candidateColor);}
	        					}
	        				}
	        				// Assign the new unique colors to the town color array 
	        				for (int i=1; i<colorSet.size(); i++)
	        				{
	        					townColorArray[i] = 15-colorSet.get(i);
	        				}
	        				// List<Integer> integerList = new ArrayList<Integer>(); for (int i = 0; i < townColorArray.length; i++) {integerList.add(townColorArray[i]);} LogHelper.info("townColorArray (Diagnostic A): " + integerList);
	        	        }
	        		}
					// Change each entry that's -1 to a unique color
					for (int c=1; c<(townColorArray.length); c++)
					{
						// The color
		        		if (villagetagcompound.hasKey(Reference.KEY_townColor+(c+1))) {townColorArray[c] = villagetagcompound.getInteger(Reference.KEY_townColor+(c+1));} // is already registered as its own NBT flag
		        		else if (townColorArray[c]==-1) // must be generated
		        		{
		        			while(true)
		        			{
		        				townColorArray[c] = 15 - (Integer) FunctionsVN.weightedRandom(BannerGenerator.COLOR_METAS, colorWeightsPlusVillageTypeWeighting, randomFromXYZ);
		        				// Compare to all previous colors to ensure it's unique
		        				boolean isRedundant=false;
		        				for (int i=0; i<c; i++) {if (townColorArray[c]==townColorArray[i]) {isRedundant=true; break;}}
		        				if (!isRedundant) {break;} // Keep this color and move on to the next one
		        			}
		        		}
		        		
		        		// Now that the townColorArray is populated, assign the colors to the town
						if (!villagetagcompound.hasKey(Reference.KEY_townColor+(c+1))) {updateTownNBT=true; villagetagcompound.setInteger(Reference.KEY_townColor+(c+1), townColorArray[c]);}
					}
					// List<Integer> integerList = new ArrayList<Integer>(); for (int i = 0; i < townColorArray.length; i++) {integerList.add(townColorArray[i]);} LogHelper.info("townColorArray (Diagnostic B): " + integerList);
					
					// Add tags for village and biome types
					if (!villagetagcompound.hasKey(Reference.KEY_villageType)) {villagetagcompound.setString(Reference.KEY_villageType, FunctionsVN.VillageType.getVillageTypeFromBiome(world, posX, posZ).toString());}
					if (!villagetagcompound.hasKey(Reference.KEY_materialType)) {villagetagcompound.setString(Reference.KEY_materialType, FunctionsVN.MaterialType.getMaterialTemplateForBiome(world, posX, posZ).toString());}
					if (!villagetagcompound.hasKey(Reference.KEY_biomeName)) {villagetagcompound.setString(Reference.KEY_biomeName, FunctionsVN.lowercaseAlphanumericString(biome.biomeName));}
					
					// Replace the old tag
					if (updateTownNBT)
					{
		        		nbttaglist.func_150304_a(0, villagetagcompound);
		        		tagCompound.setTag(townSignEntry, nbttaglist);
		        		data.markDirty();
					}
	        		
					// Now find the nearest Village to that sign's coordinate, within villageRadiusBuffer blocks outside the radius.
					Village villageNearSign = world.villageCollectionObj.findNearestVillage(townX, townY, townZ, VILLAGE_RADIUS_BUFFER);
					
					isColony = villagetagcompound.getBoolean(Reference.KEY_isColony);
					
					if (villageNearSign == villageNearTarget) // There is a match between the nearest village to this villager and the nearest village to the sign
					{
						signLocated = true;
						
						return villagetagcompound;
					}
				}
			}
		}
		catch (Exception e) {}
		
		
		
		// --- TRY 2: compare this sign position with stored VN sign positions and see if you're within range of one of them --- // 
		
		VNWorldDataStructure data = VNWorldDataStructure.forWorld(world, Reference.KEY_villagenames_Village, Reference.KEY_NamedStructures);
		NBTTagCompound tagCompound = data.getData();
		Set tagmapKeyset = tagCompound.func_150296_c(); //Gets the town key list: "coordinates"
		//Iterator itr = tagmapKeyset.iterator();
		NBTTagList nbttaglist = null;
		villagetagcompound = null;
		
        // Initialize village to be returned as null
		NBTTagCompound villageToCompare = null;
        // Initialize f at max value
        float bestSquareDistance = Float.MAX_VALUE;
        // Establish iterator
        Iterator itr = tagmapKeyset.iterator();
        
        // Go through iterated values
        while (itr.hasNext())
        {
        	// Obtain next village to check
			Object element = itr.next();
			townSignEntry = element.toString(); //Text name of village header (e.g. "Kupei, x191 y73 z187")
			//The only index that has data is 0:
			nbttaglist = tagCompound.getTagList(townSignEntry, tagCompound.getId());
			villageToCompare = nbttaglist.getCompoundTagAt(0);
            
			townX = villageToCompare.hasKey(Reference.KEY_signX) ? villageToCompare.getInteger(Reference.KEY_signX) : 0;
			townY = villageToCompare.hasKey(Reference.KEY_signY) ? villageToCompare.getInteger(Reference.KEY_signY) : 0;
			townZ = villageToCompare.hasKey(Reference.KEY_signZ) ? villageToCompare.getInteger(Reference.KEY_signZ) : 0;
			
            // Set f1 to distance squared between this position and the well sign position
            float squareDistanceToVNVillage = ((posX-townX)*(posX-townX)) + ((posY-townY)*(posY-townY)) + ((posZ-townZ)*(posZ-townZ));
            
            // In this case, we're closer than the closest recorded village so far
            if (squareDistanceToVNVillage < bestSquareDistance)
            {
                // And we're closer than the prescribed buffer from that village, so hold on to it
                if (squareDistanceToVNVillage <= VILLAGE_RADIUS_BUFFER * VILLAGE_RADIUS_BUFFER)
                {
                	villagetagcompound = villageToCompare;
                    bestSquareDistance = squareDistanceToVNVillage;
                }
            }
        }
        // At this point, villagetagcompound should be the best candidate of the lot.
		if (villagetagcompound!=null)
		{
			// This village already has a name.
			townColorMeta = villagetagcompound.getInteger(Reference.KEY_townColor);
			namePrefix = villagetagcompound.getString(Reference.KEY_namePrefix);
			nameRoot = villagetagcompound.getString(Reference.KEY_nameRoot);
			nameSuffix = villagetagcompound.getString(Reference.KEY_nameSuffix);
			villageType = villagetagcompound.hasKey(Reference.KEY_villageType) ? FunctionsVN.VillageType.getVillageTypeFromName(villagetagcompound.getString(Reference.KEY_villageType), VillageType.PLAINS) :
				FunctionsVN.VillageType.getVillageTypeFromBiome(
						world,
						villageToCompare.hasKey(Reference.KEY_signX) ? villageToCompare.getInteger(Reference.KEY_signX) : posX,
						villageToCompare.hasKey(Reference.KEY_signZ) ? villageToCompare.getInteger(Reference.KEY_signZ) : posZ);
			villageType = FunctionsVN.VillageType.changeVillageTypeToNullIfDefaultedPlains(
					villageType,
					world,
					villageToCompare.hasKey(Reference.KEY_signX) ? villageToCompare.getInteger(Reference.KEY_signX) : posX,
					villageToCompare.hasKey(Reference.KEY_signZ) ? villageToCompare.getInteger(Reference.KEY_signZ) : posZ); // Resets to default color pool if this is a "default" Plains type
			
			double[] colorWeightsPlusVillageTypeWeighting = BannerGenerator.getColorWeightsBasedOnVillageType(villageType);
			
			// Obtain the array of banner colors from the banner tag, if there is one
			boolean updateTownNBT=false;
			int[] townColorArray = new int[]{townColorMeta,-1,-1,-1,-1,-1,-1};
			if (villagetagcompound.hasKey(Reference.KEY_BlockEntityTag, 10))
    		{
    			bannerNBT = villagetagcompound.getCompoundTag(Reference.KEY_BlockEntityTag);
    			if (bannerNBT.hasKey(Reference.KEY_Patterns, 9)) // 9 is Tag List
    	        {
    				NBTTagList nbttaglistPattern = bannerNBT.getTagList(Reference.KEY_Patterns, 9);
    				
    				// The banner color array has repeat values. Create a version that does not. 
    				ArrayList<Integer> colorSet = new ArrayList();
    				// Add the first element straight away
    				colorSet.add(townColorMeta);
    				// Go through the colors in the array and add them only if they're unique
    				for (int i=0; i < nbttaglistPattern.tagCount(); i++)
    				{
    					NBTTagCompound patterntag = nbttaglistPattern.getCompoundTagAt(i);
    					if (patterntag.hasKey(Reference.KEY_Color))
    					{
    						int candidateColor = patterntag.getInteger(Reference.KEY_Color);
    						
    						boolean matchFound = false;
        					// Go through colors already in the set and seee if this matches any of them
        					for (int j=0; j<colorSet.size(); j++) {if (candidateColor==colorSet.get(j)) {matchFound=true; break;}}
        					// Color is unique!
        					if (!matchFound) {colorSet.add(candidateColor);}
    					}
    				}
    				// Assign the new unique colors to the town color array 
    				for (int i=1; i<colorSet.size(); i++)
    				{
    					townColorArray[i] = 15-colorSet.get(i);
    				}
    				// List<Integer> integerList = new ArrayList<Integer>(); for (int i = 0; i < townColorArray.length; i++) {integerList.add(townColorArray[i]);} LogHelper.info("townColorArray (Diagnostic C): " + integerList);
    	        }
    		}
			// Change each entry that's -1 to a unique color
			for (int c=1; c<(townColorArray.length); c++)
			{
				// The color
        		if (villagetagcompound.hasKey(Reference.KEY_townColor+(c+1))) {townColorArray[c] = villagetagcompound.getInteger(Reference.KEY_townColor+(c+1));} // is already registered as its own NBT flag
        		else if (townColorArray[c]==-1) // must be generated
        		{
        			while(true)
        			{
        				townColorArray[c] = 15 - (Integer) FunctionsVN.weightedRandom(BannerGenerator.COLOR_METAS, colorWeightsPlusVillageTypeWeighting, randomFromXYZ);
        				// Compare to all previous colors to ensure it's unique
        				boolean isRedundant=false;
        				for (int i=0; i<c; i++) {if (townColorArray[c]==townColorArray[i]) {isRedundant=true; break;}}
        				if (!isRedundant) {break;} // Keep this color and move on to the next one
        			}
        		}
        		
        		// Now that the townColorArray is populated, assign the colors to the town
				if (!villagetagcompound.hasKey(Reference.KEY_townColor+(c+1))) {updateTownNBT=true; villagetagcompound.setInteger(Reference.KEY_townColor+(c+1), townColorArray[c]);}
			}
			// List<Integer> integerList = new ArrayList<Integer>(); for (int i = 0; i < townColorArray.length; i++) {integerList.add(townColorArray[i]);} LogHelper.info("townColorArray (Diagnostic D): " + integerList);
			// Add tags for village and biome types
			if (!villagetagcompound.hasKey(Reference.KEY_villageType)) {villagetagcompound.setString(Reference.KEY_villageType, FunctionsVN.VillageType.getVillageTypeFromBiome(world, posX, posZ).toString());}
			if (!villagetagcompound.hasKey(Reference.KEY_materialType)) {villagetagcompound.setString(Reference.KEY_materialType, FunctionsVN.MaterialType.getMaterialTemplateForBiome(world, posX, posZ).toString());}
			if (!villagetagcompound.hasKey(Reference.KEY_biomeName)) {villagetagcompound.setString(Reference.KEY_biomeName, FunctionsVN.lowercaseAlphanumericString(biome.biomeName));}

			// Replace the old tag
			if (updateTownNBT)
			{
        		nbttaglist.func_150304_a(0, villagetagcompound);
        		tagCompound.setTag(townSignEntry, nbttaglist);
        		data.markDirty();
			}
    		
			return villagetagcompound;
		}
		
		
		
		// --- TRY 3: just make a new VN entry --- //
		
    	
    	villagetagcompound = new NBTTagCompound();
    	
		MapGenStructureData structureData;
		NBTTagCompound nbttagcompound = null;
		int villageArea = -1; // If a village area value is not ascertained, this will remain as -1.
		
		try
		{
			structureData = (MapGenStructureData)world.perWorldStorage.loadData(MapGenStructureData.class, Reference.KEY_Village);
			nbttagcompound = structureData.func_143041_a();
		}
		catch (Exception e) // Village.dat does not exist
		{
			try // Open Terrain Generation version
    		{
    			structureData = (MapGenStructureData)world.perWorldStorage.loadData(MapGenStructureData.class, Reference.KEY_OTGVillage);
    			nbttagcompound = structureData.func_143041_a();
    		}
    		catch (Exception e1) {} // OTGVillage.dat does not exist
		}
		
		
		int topLineRand = randomFromXYZ.nextInt(4);
		
		// Call the name generator here
		String[] newVillageName = NameGenerator.newRandomName(Reference.KEY_Village, randomFromXYZ);
		String headerTags = newVillageName[0];
		namePrefix = newVillageName[1];
		nameRoot = newVillageName[2];
		nameSuffix = newVillageName[3];
		
        villagetagcompound.setString(Reference.KEY_namePrefix, namePrefix);
        villagetagcompound.setString(Reference.KEY_nameRoot, nameRoot);
        villagetagcompound.setString(Reference.KEY_nameSuffix, nameSuffix);
        
		// Generate banner info, regardless of if we make a banner.
        villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(world.getWorldChunkManager(), posX, posZ);
        villageType = FunctionsVN.VillageType.changeVillageTypeToNullIfDefaultedPlains(villageType, world, posX, posZ); // Resets to default color pool if this is a "default" Plains type
        
		double[] colorWeightsPlusVillageTypeWeighting = BannerGenerator.getColorWeightsBasedOnVillageType(villageType);
		
		Object[] newRandomBanner = BannerGenerator.randomBannerArrays(randomFromXYZ, villageType, -1, -1);
		ArrayList<String> patternArray = (ArrayList<String>) newRandomBanner[0];
		ArrayList<Integer> colorArray = (ArrayList<Integer>) newRandomBanner[1];
		ItemStack villageBanner = BannerGenerator.makeBanner(patternArray, colorArray);
		townColorMeta = 15-colorArray.get(0);

        villagetagcompound.setInteger(Reference.KEY_signX, posX);
        villagetagcompound.setInteger(Reference.KEY_signY, posY);
        villagetagcompound.setInteger(Reference.KEY_signZ, posZ);
        villagetagcompound.setInteger(Reference.KEY_townColor, townColorMeta); //In case we want to make clay, carpet, wool, glass, etc
        
		boolean updateTownNBT=false;
		int[] townColorArray = new int[]{townColorMeta,-1,-1,-1,-1,-1,-1};
		// The banner color array has repeat values. Create a version that does not. 
		ArrayList<Integer> colorSet = new ArrayList();
		// Add the first element straight away
		colorSet.add(colorArray.get(0));
		// Go through the colors in the array and add them only if they're unique
		for (int i=1; i<colorArray.size(); i++)
		{
			int candidateColor = colorArray.get(i);
			boolean matchFound = false;
			// Go through colors already in the set and seee if this matches any of them
			for (int j=0; j<colorSet.size(); j++) {if (candidateColor==colorSet.get(j)) {matchFound=true; break;}}
			// Color is unique!
			if (!matchFound) {colorSet.add(candidateColor);}
		}
		// Assign the new unique colors to the town color array 
		for (int i=1; i<colorSet.size(); i++)
		{
			townColorArray[i] = 15-colorSet.get(i);
		}
		// List<Integer> integerList = new ArrayList<Integer>(); for (int i = 0; i < townColorArray.length; i++) {integerList.add(townColorArray[i]);} LogHelper.info("townColorArray (Diagnostic E): " + integerList);
		// Change each entry that's -1 to a unique color
		for (int c=1; c<(townColorArray.length); c++)
		{
			// The color
    		if (villagetagcompound.hasKey(Reference.KEY_townColor+(c+1))) {townColorArray[c] = villagetagcompound.getInteger(Reference.KEY_townColor+(c+1));} // is already registered as its own NBT flag
    		else if (townColorArray[c]==-1) // must be generated
    		{
    			while(true)
    			{
    				townColorArray[c] = 15 - (Integer) FunctionsVN.weightedRandom(BannerGenerator.COLOR_METAS, colorWeightsPlusVillageTypeWeighting, randomFromXYZ);
    				// Compare to all previous colors to ensure it's unique
    				boolean isRedundant=false;
    				for (int i=0; i<c; i++) {if (townColorArray[c]==townColorArray[i]) {isRedundant=true; break;}}
    				if (!isRedundant) {break;} // Keep this color and move on to the next one
    			}
    		}
    		
    		// Now that the townColorArray is populated, assign the colors to the town
			if (!villagetagcompound.hasKey(Reference.KEY_townColor+(c+1))) {updateTownNBT=true; villagetagcompound.setInteger(Reference.KEY_townColor+(c+1), townColorArray[c]);}
		}
		// integerList = new ArrayList<Integer>(); for (int i = 0; i < townColorArray.length; i++) {integerList.add(townColorArray[i]);} LogHelper.info("townColorArray (Diagnostic F): " + integerList);
		// Add tags for village and biome types
		villagetagcompound.setString(Reference.KEY_villageType, FunctionsVN.VillageType.getVillageTypeFromBiome(world, posX, posZ).toString());
		villagetagcompound.setString(Reference.KEY_materialType, FunctionsVN.MaterialType.getMaterialTemplateForBiome(world, posX, posZ).toString());
		villagetagcompound.setString(Reference.KEY_biomeName, FunctionsVN.lowercaseAlphanumericString(biome.biomeName));
		
		// Make the data bundle to save to NBT
		nbttaglist = new NBTTagList();
		
        // Form and append banner info
        // If you don't have a mod banner, this will not be added (bc crash). It will be generated once you do.
        if (villageBanner!=null) {villagetagcompound.setTag(Reference.KEY_BlockEntityTag, BannerGenerator.getNBTFromBanner(villageBanner));}

        nbttaglist.appendTag(villagetagcompound);
        
        // Save the data under a Reference.KEY_Villages entry with unique name based on sign coords
        data.getData().setTag((namePrefix + Reference.SPACE_1 + nameRoot + Reference.SPACE_1 + nameSuffix).trim() + ", x" + posX + " y" + posY + " z" + posZ, nbttaglist);
		data.markDirty();
		
		return villagetagcompound;
    }
        
    /**
     * Generates stuff for the sign that will be placed at the village meeting point
     * @return 
     */
    public static TileEntitySign generateSignContents(String namePrefix, String nameRoot, String nameSuffix)
    {
    	Random random = new Random();
    	
    	TileEntitySign signContents = new TileEntitySign();
		
    	String[] villageOrTown = new String[]{Reference.KEY_Village+(random.nextBoolean()?" of":":"), Reference.KEY_Town+(random.nextBoolean()?" of":":")};
    	if (namePrefix.toLowerCase().trim().contains(Reference.KEY_village) || nameSuffix.toLowerCase().trim().contains(Reference.KEY_village)) {villageOrTown[0]=Reference.KEY_Town+(random.nextBoolean()?" of":":");}
    	if (namePrefix.toLowerCase().trim().contains(Reference.KEY_town) || nameSuffix.toLowerCase().trim().contains(Reference.KEY_town)) {villageOrTown[0]=Reference.KEY_Village+(random.nextBoolean()?" of":":");}
    	if (villageOrTown[0].toLowerCase().trim().contains(Reference.KEY_town) && villageOrTown[1].toLowerCase().trim().contains(Reference.KEY_village)) {villageOrTown[0]=Reference.EMPTYSTRING; villageOrTown[1]=Reference.EMPTYSTRING;}
    	String topLine = random.nextBoolean() ? "Welcome to" : villageOrTown[random.nextInt(2)];
		topLine = topLine.trim();
		
		if ( (namePrefix.length() + 1 + nameRoot.length()) > 15 )
		{
			// Prefix+Root is too long, so move prefix to line 1
			signContents.signText[0] = GeneralConfig.headerTags.trim() + topLine.trim();
			signContents.signText[1] = namePrefix.trim();
			if ( (nameRoot.length() + 1 + nameSuffix.length()) > 15 )
			{
				// Root+Suffix is too long, so move suffix to line 3
				signContents.signText[2] = nameRoot.trim();
				signContents.signText[3] = nameSuffix.trim();
			}
			else
			{
				// Fit Root+Suffix onto line 2
				signContents.signText[2] = (nameRoot+Reference.SPACE_1+nameSuffix).trim();
			}
		}
		else if ( (namePrefix.length() + 1 + nameRoot.length() + 1 + nameSuffix.length()) <= 15 )
		{
			// Whole name fits on one line! Put it all on line 2.
			signContents.signText[1] = GeneralConfig.headerTags.trim() + topLine;
			signContents.signText[2] = (namePrefix+Reference.SPACE_1+nameRoot+Reference.SPACE_1+nameSuffix).trim();
		}
		else
		{
			// Only Prefix and Root can fit together on line 2.
			signContents.signText[1] = GeneralConfig.headerTags.trim() + topLine.trim();
			signContents.signText[2] = (namePrefix+Reference.SPACE_1+nameRoot).trim();
			signContents.signText[3] = nameSuffix.trim();
		}
		// If top line is blank, roll everything up one line:
		if (topLine.equals(Reference.EMPTYSTRING))
		{
			for (int isign=0; isign <3; isign++)
			{
				signContents.signText[isign] = signContents.signText[isign+1];	
			}
			signContents.signText[3] = Reference.EMPTYSTRING;
		}
		
		return signContents;
    }
    
    /**
     * Creates a villager of the specified profession/career/age.
     * A profession of -1 means return a random one. Whether this is vanilla only or from all registered will be determined by the configs.
     * Any career greater than 0 requires the career system to be true.
     */
    public static EntityVillager makeVillagerWithProfession(World world, Random random, int profession, int career, int age)
    {
		EntityVillager entityvillager = new EntityVillager(world);
		
		// Set profession
		if (profession==-1)
		{
			if (VillageGeneratorConfigHandler.spawnModdedVillagers)
			{
				VillagerRegistry.applyRandomTrade(entityvillager, random);
			}
			else
			{
				entityvillager.setProfession(GeneralConfig.enableNitwit ? random.nextInt(6) : random.nextInt(5));
			}
			
			// Equally weight career subdivisions
			if (entityvillager.getProfession()>=0 && entityvillager.getProfession()<=4 && GeneralConfig.villagerCareers)
			{
				ExtendedVillager ieep = ExtendedVillager.get(entityvillager);
				
				switch(random.nextInt(GeneralConfig.modernVillagerTrades ? 13 : 12))
				{
					default:
					case 0: // Farmer | Farmer
						profession = 0; career = 1; break;
					case 1: // Farmer | Fisherman
						profession = 0; career = 2; break;
					case 2: // Farmer | Shepherd
						profession = 0; career = 3; break;
					case 3: // Farmer | Fletcher
						profession = 0; career = 4; break;
					case 4: // Librarian | Librarian
						profession = 1; career = 1; break;
					case 5: // Librarian | Cartographer
						profession = 1; career = 2; break;
					case 6: // Priest | Cleric
						profession = 2; career = 1; break;
					case 7: // Blacksmith | Armorer
						profession = 3; career = 1; break;
					case 8: // Blacksmith | Weaponsmith
						profession = 3; career = 2; break;
					case 9: // Blacksmith | Toolsmith
						profession = 3; career = 3; break;
					case 10: // Butcher | Butcher
						profession = 4; career = 1; break;
					case 11: // Butcher | Leatherworker
						profession = 4; career = 2; break;
					case 12: // Blacksmith | Mason
						profession = 3; career = 4; break;
				}
				entityvillager.setProfession(profession);
				ieep.setCareer(career);
			}
		}
		else
		{
			entityvillager.setProfession(profession);
			
			// Set career
			if (career > 0 && GeneralConfig.villagerCareers)
			{
				ExtendedVillager ieep = ExtendedVillager.get(entityvillager);
				ieep.setCareer(career);
			}
		}
		
		// Set age
		entityvillager.setGrowingAge(age);
		
		return entityvillager;
    }
    
    
    
    // -------------------------- //    
    // --- General components --- //
    // -------------------------- //
    
    // --- Start --- //
    
    public static class StartVN extends StructureVillagePieces.Start
    {
    	// These values are shared by all components in a village.
    	// If a world is loaded and a village has to regenerate, the start piece will be null and so these will be inaccessible.
    	public FunctionsVN.VillageType villageType=null;
    	public FunctionsVN.MaterialType materialType=null;
    	public boolean disallowModSubs=false;
    	public int townColor=-1;
    	public int townColor2=-1;
    	public int townColor3=-1;
    	public int townColor4=-1;
    	public int townColor5=-1;
    	public int townColor6=-1;
    	public int townColor7=-1;
    	public String namePrefix=Reference.EMPTYSTRING;
    	public String nameRoot=Reference.EMPTYSTRING;
    	public String nameSuffix=Reference.EMPTYSTRING;
    	
    	// For use with the town center only. These should not be needed on a partial world load.
    	public boolean villagersGenerated = false;
    	public int bannerY = 0;
    	public ArrayList<Integer> decorHeightY = new ArrayList<Integer>();
    	// Convertible blocks
    	public List<int[]> coordsCobblestone = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneStairs = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneSlabTop = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneSlabBottom = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneWall = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrick = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickStairs = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickSlabTop = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickSlabBottom = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickWall = new ArrayList<int[]>();
    	
        public StartVN() {}

        public StartVN(WorldChunkManager chunkManager, int componentType, Random random, int posX, int posZ, List components, float villageSize)
        {
            super(chunkManager, componentType, random, posX, posZ, components, villageSize%1<random.nextFloat()?1:0);
//            LogHelper.info(posX + " " + posZ + " this.inDesert: " + this.inDesert);
            this.biome = chunkManager.getBiomeGenAt(posX, posZ);
			Map<String, ArrayList<String>> mappedBiomes = VillageGeneratorConfigHandler.unpackBiomes(VillageGeneratorConfigHandler.spawnBiomesNames);
            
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
			
			try {
            	String mappeddisallowModSubs = (String) (mappedBiomes.get(Reference.KEY_DisallowBlockSubs)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
            	if (mappeddisallowModSubs.toLowerCase().trim().equals(Reference.KEY_nosub)) {this.disallowModSubs = true;}
            	else {this.disallowModSubs = false;}
            	}
			catch (Exception e) {this.disallowModSubs = false;}
        }
    	
        // StructureBB's y coordinates range from 0 to 512, so it always clears to the sky.
        @Deprecated
    	public void clearSpaceAbove(World world, StructureBoundingBox structureBB, int STRUCTURE_WIDTH, int STRUCTURE_DEPTH, int GROUND_LEVEL) {
    		this.fillWithAir(world, structureBB, 0, GROUND_LEVEL, 0, STRUCTURE_WIDTH-1, 511, STRUCTURE_DEPTH-1);
    	}
    	public void clearSpaceAbove(World world, StructureBoundingBox structureBB, int STRUCTURE_WIDTH, int STRUCTURE_HEIGHT, int STRUCTURE_DEPTH, int GROUND_LEVEL) {
    		this.fillWithAir(world, structureBB, 0, GROUND_LEVEL, 0, STRUCTURE_WIDTH-1, STRUCTURE_HEIGHT-1, STRUCTURE_DEPTH-1);
    	}
		
		/**
    	 * Polymorphism because SignPosts can't have you land on a non-full cube block (grass path) for some stupid reason
    	 */
		public void establishFoundation(World world, StructureBoundingBox structureBB, String[] foundationPattern, int GROUND_LEVEL, MaterialType materialType, boolean disallowModSubs,
				BiomeGenBase biome, Block biomeTopBlock, int biomeTopMeta, Block biomeFillerBlock, int biomeFillerMeta) {
			establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, materialType, disallowModSubs, biome, biomeTopBlock, biomeTopMeta, biomeFillerBlock, biomeFillerMeta, true);
		}
		public void establishFoundation(World world, StructureBoundingBox structureBB, String[] foundationPattern, int GROUND_LEVEL, MaterialType materialType, boolean disallowModSubs,
				BiomeGenBase biome, Block biomeTopBlock, int biomeTopMeta, Block biomeFillerBlock, int biomeFillerMeta, boolean allowGrassPath) {
				for (int w=0; w < foundationPattern.length; w++) {for (int u=0; u < foundationPattern[0].length(); u++)
				{
	        		
	        		String unitLetter = foundationPattern[foundationPattern.length-1-w].substring(u, u+1).toUpperCase();
	    			int posX = this.getXWithOffset(u, w);
	    			int posY = this.getYWithOffset(GROUND_LEVEL-1);
	    			int posZ = this.getZWithOffset(u, w);
	    					
	        		if (unitLetter.equals(Reference.LETTER_F))
	        		{
	        			// If marked with F: fill with dirt foundation
	        			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB);
	        		}
	        		else if (unitLetter.equals(Reference.LETTER_P))
	        		{
	        			// If marked with P: fill with dirt foundation and top with block-and-biome-appropriate path
	        			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1+(world.isAirBlock(posX, posY, posZ)?0:-1), w, structureBB);
	        			StructureVillageVN.setPathSpecificBlock(world, materialType, biome, disallowModSubs, posX, posY, posZ, false, allowGrassPath);
	        		}
	        		else if (
	        				world.getBlock(posX, posY, posZ)==biomeFillerBlock
	        				|| world.getBlock(posX, posY, posZ)==biomeTopBlock
	        				)
	        		{
	        			// If the space is blank and the block itself is top or filler, add dirt foundation
	        			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-2, w, structureBB);
	        		}
	        		
	        		// Then, if the top is dirt with a non-full cube above it, make it grass
	        		if (world.getBlock(posX, posY, posZ)==biomeFillerBlock && !world.getBlock(posX, posY+1, posZ).isNormalCube())
	        		{
	        			// If the space is blank and the block itself is dirt, add dirt foundation and then cap with grass:
	        			this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u, GROUND_LEVEL-1, w, structureBB);
	        		}
	            }
			}
		}
		
		// There is also a copy in VNComponent
		public void generateDecor(World world, StructureBoundingBox structureBB, Random randomFromXYZ, int[] uvw, int decorHeightY, ArrayList<BlueprintData> decorBlueprint)
		{
			for (BlueprintData b : decorBlueprint)
	    	{
            	int V;
            	
				// Place at ground level if flagged
				if ((b.getfillFlag()&4)!=0)
				{
					// Determine ground level
					int posx = this.getXWithOffset(uvw[0]+b.getUPos(), uvw[2]+b.getWPos());
					int posz = this.getZWithOffset(uvw[0]+b.getUPos(), uvw[2]+b.getWPos());
					int groundY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, posx, posz, b.getGroundLevelIgnoreList())-1;
					// Scan downward until you find a block that's not in the skip list
//					if (b.getGroundLevelIgnoreList() != null)
//					{
//						boolean emergencySkip = false; 
//						while (groundY > 5)
//						{
//							Block worldBlock = world.getBlock(posx, groundY, posz);
//							boolean matchedBlockOnList = false;
//							for (Block ignorableBlock : b.getGroundLevelIgnoreList())
//							{
//								if (worldBlock == Blocks.bedrock)
//								{
//									emergencySkip = true;
//									break;
//								}
//								else if (ignorableBlock==worldBlock)
//								{
//									matchedBlockOnList = true;
//								}
//							}
//							if (emergencySkip) {break;}
//							if (!matchedBlockOnList) // The searched block is not skippable, so this is good to represent ground level.
//							{
//								break;
//							}
//							groundY--;
//						}
//						if (emergencySkip || groundY <= 1) {continue;}
//					}
					
	            	V = groundY-this.boundingBox.minY+b.getVPos();
				}
				else
				{
					V = decorHeightY+b.getVPos();
				}
				
	    		// Place block indicated by blueprint
	    		this.placeBlockAtCurrentPosition(world, b.getBlock(), b.getMeta(), uvw[0]+b.getUPos(), V, uvw[2]+b.getWPos(), structureBB);

	    		// Detect all possible mossifiable replacements
				int meta = b.getMeta();
				int[] placement_uvw = new int[] {uvw[0]+b.getUPos(), V, uvw[2]+b.getWPos()};
	    		this.coordsCobblestone = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, placement_uvw);
	    		this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_stairs, null, this.coordsCobblestoneStairs, placement_uvw, meta);
	    		if (meta==11) {this.coordsCobblestoneSlabTop = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, placement_uvw);}
	    		else if (meta==3) {this.coordsCobblestoneSlabBottom = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, placement_uvw);}
	    		this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, placement_uvw);
	    		this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stonebrick, null, this.coordsStoneBrick, placement_uvw);
	    		this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, placement_uvw, meta);
	    		if (meta==13) {this.coordsStoneBrickSlabTop = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsStoneBrickSlabTop, placement_uvw);}
	    		else if (meta==5) {this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, placement_uvw);}
//	    		this.coordsStoneBrickWall = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_brick_wall, null, this.coordsStoneBrickWall, placement_uvw);
	    		
	    		// Fill below if flagged
	    		if ((b.getfillFlag()&1)!=0)
	    		{
	    			this.func_151554_b(world, b.getBlock(), b.getMeta(), uvw[0]+b.getUPos(), V-1, uvw[2]+b.getWPos(), structureBB);
	    		}
	    		
	    		// Clear above if flagged
	    		if ((b.getfillFlag()&2)!=0)
	    		{
	    			this.clearCurrentPositionBlocksUpwards(world, uvw[0]+b.getUPos(), V+1, uvw[2]+b.getWPos(), structureBB);
	    		}            		
	    	}
		}

		// There is also a copy in StartVN
		public void mossify(World world, double fraction, StructureBoundingBox structureBB)
		{
			if (fraction==0) {return;} // Do no mossification
			
			// Set random seed
        	Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(structureBB.minX, structureBB.minY, structureBB.minZ)
        			);
			
			Object[] modobject;
			
			// Cobblestone into Mossy Cobblestone
			for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestone, fraction, randomFromXYZ))
			{
				this.placeBlockAtCurrentPosition(world, Blocks.mossy_cobblestone, uvw[3], uvw[0], uvw[1], uvw[2], structureBB);
			}
			this.coordsCobblestone.clear();
			// Cobblestone Stairs into Mossy Cobblestone Stairs
			Block mossyCobblestoneStairsBlock = ModObjects.chooseModMossyCobblestoneStairsBlock();
			if (mossyCobblestoneStairsBlock!=null)
			{
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneStairs, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyCobblestoneStairsBlock, uvw[3], uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsCobblestoneStairs.clear();
			// Cobblestone Slab into Mossy Cobblestone Slab (Top)
			modobject = ModObjects.chooseModMossyCobblestoneSlabBlock(true);
			if (modobject!=null)
			{
				Block mossyCobblestoneSlabTopBlock = (Block)modobject[0]; int mossyCobblestoneSlabTopMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneSlabTop, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyCobblestoneSlabTopBlock, mossyCobblestoneSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsCobblestoneSlabTop.clear();
			// Cobblestone Slab into Mossy Cobblestone Slab (Bottom)
			modobject = ModObjects.chooseModMossyCobblestoneSlabBlock(false);
			if (modobject!=null)
			{
				Block mossyCobblestoneSlabBottomBlock = (Block)modobject[0]; int mossyCobblestoneSlabBottomMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneSlabBottom, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyCobblestoneSlabBottomBlock, mossyCobblestoneSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsCobblestoneSlabBottom.clear();
			// Cobblestone Wall into Mossy Cobblestone Wall
			for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneWall, fraction, randomFromXYZ))
			{
				this.placeBlockAtCurrentPosition(world, Blocks.cobblestone_wall, 1, uvw[0], uvw[1], uvw[2], structureBB);
			}
			this.coordsCobblestoneWall.clear();

			// Stone Brick into Mossy Stone Brick
			for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrick, fraction, randomFromXYZ))
			{
				this.placeBlockAtCurrentPosition(world, Blocks.stonebrick, 1, uvw[0], uvw[1], uvw[2], structureBB);
			}
			this.coordsStoneBrick.clear();
			// Stone Brick Stairs into Mossy Stone Brick Stairs
			Block mossyStoneBrickStairsBlock = ModObjects.chooseModMossyStoneBrickStairsBlock();
			if (mossyStoneBrickStairsBlock!=null)
			{
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickStairs, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickStairsBlock, uvw[3], uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickStairs.clear();
			// Stone Brick Slab into Mossy Stone Brick Slab (Top)
			modobject = ModObjects.chooseModMossyStoneBrickSlabBlockObject(true);
			if (modobject!=null)
			{
				Block mossyStoneBrickSlabTopBlock = (Block)modobject[0]; int mossyStoneBrickSlabTopMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickSlabTop, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickSlabTopBlock, mossyStoneBrickSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickSlabTop.clear();
			// Stone Brick Slab into Mossy Stone Brick Slab (Bottom)
			modobject = ModObjects.chooseModMossyStoneBrickSlabBlockObject(false);
			if (modobject!=null)
			{
				Block mossyStoneBrickSlabBottomBlock = (Block)modobject[0]; int mossyStoneBrickSlabBottomMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickSlabBottom, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickSlabBottomBlock, mossyStoneBrickSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickSlabBottom.clear();
			// Stone Brick Wall into Mossy Stone Brick Wall
			Object[] mossyStoneBrickWallObject = ModObjects.chooseModMossyStoneBrickWallBlock();
			if (mossyStoneBrickWallObject!=null)
			{
				Block mossyStoneBrickWallBlock = (Block)mossyStoneBrickWallObject[0]; int mossyStoneBrickWallMeta = (Integer)mossyStoneBrickWallObject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickWall, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickWallBlock, mossyStoneBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickWall.clear();
		}
		
		public void mossify_low(World world)
		{
			mossify(world, 
    				(this.villageType == FunctionsVN.VillageType.PLAINS
    				|| this.villageType == FunctionsVN.VillageType.TAIGA
    				|| this.villageType == FunctionsVN.VillageType.GROVE) ? 0.1 :
        			this.villageType == FunctionsVN.VillageType.SWAMP ? 0.3 :
    				this.villageType == FunctionsVN.VillageType.JUNGLE ? 0.5 : 
        			0.0,
        			this.boundingBox);
		}
		
		public void mossify_high(World world)
		{
			mossify(world, 
    				(this.villageType == FunctionsVN.VillageType.PLAINS
    				|| this.villageType == FunctionsVN.VillageType.TAIGA
    				|| this.villageType == FunctionsVN.VillageType.GROVE) ? 0.7 :
        			this.villageType == FunctionsVN.VillageType.SWAMP ? 0.75 :
    				this.villageType == FunctionsVN.VillageType.JUNGLE ? 0.85 : 
        			0.0,
        			this.boundingBox);
		}
    }
    

    // --- General Component --- //
    
	public static class VNComponent extends StructureVillagePieces.Village
	{
		public static boolean checkVillagerSpawningLegality = true;
		
		// Stuff to be used in the construction
    	public boolean entitiesGenerated = false;
    	public boolean decorGenerated = false;
    	public ArrayList<Integer> decorHeightY = new ArrayList<Integer>();
    	public FunctionsVN.VillageType villageType=null;
    	public FunctionsVN.MaterialType materialType=null;
    	public boolean disallowModSubs=false;
    	public int townColor=-1;
    	public int townColor2=-1;
    	public int townColor3=-1;
    	public int townColor4=-1;
    	public int townColor5=-1;
    	public int townColor6=-1;
    	public int townColor7=-1;
    	public String namePrefix=Reference.EMPTYSTRING;
    	public String nameRoot=Reference.EMPTYSTRING;
    	public String nameSuffix=Reference.EMPTYSTRING;
    	public BiomeGenBase biome=null;
    	public boolean isDecoration=false;
    	public int averageGroundLevel = -1;
    	// Convertible blocks
    	public List<int[]> coordsCobblestone = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneStairs = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneSlabTop = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneSlabBottom = new ArrayList<int[]>();
    	public List<int[]> coordsCobblestoneWall = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrick = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickStairs = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickSlabTop = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickSlabBottom = new ArrayList<int[]>();
    	public List<int[]> coordsStoneBrickWall = new ArrayList<int[]>();
    	
		@Override
		public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB) {
			return false;
		}
    		
        // StructureBB's y coordinates range from 0 to 512, so it always clears to the sky.
        @Deprecated
    	public void clearSpaceAbove(World world, StructureBoundingBox structureBB, int STRUCTURE_WIDTH, int STRUCTURE_DEPTH, int GROUND_LEVEL) {
    		this.fillWithAir(world, structureBB, 0, GROUND_LEVEL, 0, STRUCTURE_WIDTH-1, 511, STRUCTURE_DEPTH-1);
    	}
    	public void clearSpaceAbove(World world, StructureBoundingBox structureBB, int STRUCTURE_WIDTH, int STRUCTURE_HEIGHT, int STRUCTURE_DEPTH, int GROUND_LEVEL) {
    		this.fillWithAir(world, structureBB, 0, GROUND_LEVEL, 0, STRUCTURE_WIDTH-1, STRUCTURE_HEIGHT-1, STRUCTURE_DEPTH-1);
    	}
		
		/**
    	 * Polymorphism because SignPosts can't have you land on a non-full cube block (grass path) for some stupid reason
    	 */
		public void establishFoundation(World world, StructureBoundingBox structureBB, String[] foundationPattern, int GROUND_LEVEL, MaterialType materialType, boolean disallowModSubs,
				BiomeGenBase biome, Block biomeTopBlock, int biomeTopMeta, Block biomeFillerBlock, int biomeFillerMeta) {
			establishFoundation(world, structureBB, foundationPattern, GROUND_LEVEL, materialType, disallowModSubs, biome, biomeTopBlock, biomeTopMeta, biomeFillerBlock, biomeFillerMeta, true);
		}
		public void establishFoundation(World world, StructureBoundingBox structureBB, String[] foundationPattern, int GROUND_LEVEL, MaterialType materialType, boolean disallowModSubs,
				BiomeGenBase biome, Block biomeTopBlock, int biomeTopMeta, Block biomeFillerBlock, int biomeFillerMeta, boolean allowGrassPath) {
				for (int w=0; w < foundationPattern.length; w++) {for (int u=0; u < foundationPattern[0].length(); u++) {
        		
        		String unitLetter = foundationPattern[foundationPattern.length-1-w].substring(u, u+1).toUpperCase();
    			int posX = this.getXWithOffset(u, w);
    			int posY = this.getYWithOffset(GROUND_LEVEL-1);
    			int posZ = this.getZWithOffset(u, w);
    			
        		if (unitLetter.equals(Reference.LETTER_F))
        		{
        			// If marked with F: fill with dirt foundation
        			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1, w, structureBB);
        		}
        		else if (unitLetter.equals(Reference.LETTER_P))
        		{
        			// If marked with P: fill with dirt foundation and top with block-and-biome-appropriate path
        			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-1+(world.isAirBlock(posX, posY, posZ)?0:-1), w, structureBB);
        			StructureVillageVN.setPathSpecificBlock(world, materialType, biome, disallowModSubs, posX, posY, posZ, false, allowGrassPath);
        		}
        		else if (
        				world.getBlock(posX, posY, posZ)==biomeFillerBlock // TODO - net.minecraft.util.ReportedException: Exception getting block type in world
        				|| world.getBlock(posX, posY, posZ)==biomeTopBlock
        				)
        		{
        			// If the space is blank and the block itself is top or filler, add dirt foundation
        			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, u, GROUND_LEVEL-2, w, structureBB);
        		}
        		
        		// Then, if the top is dirt with a non-full cube above it, make it grass
        		if (world.getBlock(posX, posY, posZ)==biomeFillerBlock && !world.getBlock(posX, posY+1, posZ).isNormalCube())
        		{
        			// If the space is blank and the block itself is dirt, add dirt foundation and then cap with grass:
        			this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, u, GROUND_LEVEL-1, w, structureBB);
        		}
            }}
		}
		
		public void ascertainVillageStatsFromStartPiece(StartVN start) {
			if (start!=null)
            {
            	this.villageType=start.villageType;
            	this.materialType=start.materialType;
            	this.disallowModSubs=start.disallowModSubs;
            	this.townColor=start.townColor;
            	this.townColor2=start.townColor2;
            	this.townColor3=start.townColor3;
            	this.townColor4=start.townColor4;
            	this.townColor5=start.townColor5;
            	this.townColor6=start.townColor6;
            	this.townColor7=start.townColor7;
            	this.namePrefix=start.namePrefix;
            	this.nameRoot=start.nameRoot;
            	this.nameSuffix=start.nameSuffix;
            	this.biome=start.biome;
            }
        	
        	if (this.biome==null) {this.biome = start.getWorldChunkManager().getBiomeGenAt((boundingBox.minX + boundingBox.maxX)/2, (boundingBox.minZ + boundingBox.maxZ)/2);}
        	if (this.materialType==null) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(this.biome);}
        	if (this.villageType==null) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(this.biome);}
		}
		
		public void populateVillageFields(World world) {
			if (
                	this.villageType==null
                	|| this.materialType==null
                	|| this.townColor==-1
                	|| this.townColor2==-1
                	|| this.townColor3==-1
                	|| this.townColor4==-1
                	|| this.townColor5==-1
                	|| this.townColor6==-1
                	|| this.townColor7==-1
                	|| this.nameRoot.equals(Reference.EMPTYSTRING)
            		)
            {
            	NBTTagCompound villageNBTtag = StructureVillageVN.getOrMakeVNInfo(world, 
            			(this.boundingBox.minX+this.boundingBox.maxX)/2,
            			(this.boundingBox.minY+this.boundingBox.maxY)/2,
            			(this.boundingBox.minZ+this.boundingBox.maxZ)/2);
            	
            	// Load the values of interest into memory
            	this.townColor = villageNBTtag.getInteger(Reference.KEY_townColor);
            	this.townColor2 = villageNBTtag.getInteger(Reference.KEY_townColor2);
            	this.townColor3 = villageNBTtag.getInteger(Reference.KEY_townColor3);
            	this.townColor4 = villageNBTtag.getInteger(Reference.KEY_townColor4);
            	this.townColor5 = villageNBTtag.getInteger(Reference.KEY_townColor5);
            	this.townColor6 = villageNBTtag.getInteger(Reference.KEY_townColor6);
            	this.townColor7 = villageNBTtag.getInteger(Reference.KEY_townColor7);
            	this.namePrefix = villageNBTtag.getString(Reference.KEY_namePrefix);
            	this.nameRoot = villageNBTtag.getString(Reference.KEY_nameRoot);
            	this.nameSuffix = villageNBTtag.getString(Reference.KEY_nameSuffix);
            }
            
        	WorldChunkManager chunkManager= world.getWorldChunkManager();
        	int bbCenterX = (this.boundingBox.minX+this.boundingBox.maxX)/2; int bbCenterZ = (this.boundingBox.minZ+this.boundingBox.maxZ)/2;
            BiomeGenBase biome = chunkManager.getBiomeGenAt(bbCenterX, bbCenterZ);
			Map<String, ArrayList<String>> mappedBiomes = VillageGeneratorConfigHandler.unpackBiomes(VillageGeneratorConfigHandler.spawnBiomesNames);
            
			if (this.villageType==null)
			{
    			try {
                	String mappedVillageType = (String) (mappedBiomes.get(Reference.KEY_VillageTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
                	if (mappedVillageType.equals(Reference.EMPTYSTRING)) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, bbCenterX, bbCenterZ);}
                	else {this.villageType = FunctionsVN.VillageType.getVillageTypeFromName(mappedVillageType, FunctionsVN.VillageType.PLAINS);}
                	}
    			catch (Exception e) {this.villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(chunkManager, bbCenterX, bbCenterZ);}
			}
			
			if (this.materialType==null)
			{
    			try {
                	String mappedMaterialType = (String) (mappedBiomes.get(Reference.KEY_MaterialTypes)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
                	if (mappedMaterialType.equals(Reference.EMPTYSTRING)) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, bbCenterX, bbCenterZ);}
                	else {this.materialType = FunctionsVN.MaterialType.getMaterialTypeFromName(mappedMaterialType, FunctionsVN.MaterialType.OAK);}
                	}
    			catch (Exception e) {this.materialType = FunctionsVN.MaterialType.getMaterialTemplateForBiome(chunkManager, bbCenterX, bbCenterZ);}
			}
			
			// Check if this biome was specified as "noSub" via "Spawn Biome Names" config entry
			if (!this.disallowModSubs)
			{
    			try {
                	String mappedBlockModSubs = (String) (mappedBiomes.get(Reference.KEY_DisallowBlockSubs)).get(mappedBiomes.get(Reference.KEY_BiomeNames).indexOf(FunctionsVN.lowercaseAlphanumericString(biome.biomeName)));
                	if (mappedBlockModSubs.toLowerCase().trim().equals(Reference.KEY_nosub)) {this.disallowModSubs = true;}
                	else {this.disallowModSubs = false;}
                	}
    			catch (Exception e) {this.disallowModSubs = false;}
			}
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
			
        	// Reestablish biome if start was null or something
            if (this.biome==null) {this.biome = world.getBiomeGenForCoords((this.boundingBox.minX+this.boundingBox.maxX)/2, (this.boundingBox.minZ+this.boundingBox.maxZ)/2);}
		}
		
		// There is also a copy in StartVN
		public enum PillarOrientation
		{
			VERTICAL,
			ALONG,
			ACROSS;
			
			public int getValue(VNComponent component)
			{
				switch(this)
				{
				case VERTICAL: return 0;
				case ALONG:    return 1+(component.coordBaseMode%2==0? 1:0);
				case ACROSS:   return 1+(component.coordBaseMode%2==0? 0:1);
				}
				
				return component.coordBaseMode;
			}
		}
		
		// There is also a copy in StartVN
		public void generateDecor(World world, StructureBoundingBox structureBB, Random randomFromXYZ, int[] uvw, int decorHeightY, ArrayList<BlueprintData> decorBlueprint)
		{
			for (BlueprintData b : decorBlueprint)
	    	{
            	int V;
            	
				// Place at ground level if flagged
				if ((b.getfillFlag()&4)!=0)
				{
					// Determine ground level
					int posx = this.getXWithOffset(uvw[0]+b.getUPos(), uvw[2]+b.getWPos());
					int posz = this.getZWithOffset(uvw[0]+b.getUPos(), uvw[2]+b.getWPos());
					int groundY = StructureVillageVN.getAboveTopmostSolidOrLiquidBlockVN(world, posx, posz, b.getGroundLevelIgnoreList())-1;
					// Scan downward until you find a block that's not in the skip list
//					if (b.getGroundLevelIgnoreList() != null)
//					{
//						boolean emergencySkip = false; 
//						while (groundY > 5)
//						{
//							Block worldBlock = world.getBlock(posx, groundY, posz);
//							boolean matchedBlockOnList = false;
//							for (Block ignorableBlock : b.getGroundLevelIgnoreList())
//							{
//								if (worldBlock == Blocks.bedrock)
//								{
//									emergencySkip = true;
//									break;
//								}
//								else if (ignorableBlock==worldBlock)
//								{
//									matchedBlockOnList = true;
//								}
//							}
//							if (emergencySkip) {break;}
//							if (!matchedBlockOnList) // The searched block is not skippable, so this is good to represent ground level.
//							{
//								break;
//							}
//							groundY--;
//						}
//						if (emergencySkip || groundY <= 1) {continue;}
//					}
					
	            	V = groundY-this.boundingBox.minY+b.getVPos();
				}
				else
				{
					V = decorHeightY+b.getVPos();
				}

	    		// Place block indicated by blueprint
	    		this.placeBlockAtCurrentPosition(world, b.getBlock(), b.getMeta(), uvw[0]+b.getUPos(), V, uvw[2]+b.getWPos(), structureBB);

	    		// Detect all possible mossifiable replacements
				int meta = b.getMeta();
				int[] placement_uvw = new int[] {uvw[0]+b.getUPos(), V, uvw[2]+b.getWPos()};
				this.coordsCobblestone = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.cobblestone, Blocks.mossy_cobblestone, this.coordsCobblestone, placement_uvw);
	    		this.coordsCobblestoneStairs = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_stairs, null, this.coordsCobblestoneStairs, placement_uvw, meta);
	    		if (meta==11) {this.coordsCobblestoneSlabTop = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsCobblestoneSlabTop, placement_uvw);}
	    		else if (meta==3) {this.coordsCobblestoneSlabBottom = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsCobblestoneSlabBottom, placement_uvw);}
	    		this.coordsCobblestoneWall = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.cobblestone_wall, null, this.coordsCobblestoneWall, placement_uvw);
	    		this.coordsStoneBrick = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stonebrick, null, this.coordsStoneBrick, placement_uvw);
	    		this.coordsStoneBrickStairs = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_brick_stairs, null, this.coordsStoneBrickStairs, placement_uvw, meta);
	    		if (meta==13) {this.coordsStoneBrickSlabTop = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsStoneBrickSlabTop, placement_uvw);}
	    		else if (meta==5) {this.coordsStoneBrickSlabBottom = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_slab, null, this.coordsStoneBrickSlabBottom, placement_uvw);}
//	    		this.coordsStoneBrickWall = FunctionsVN.addSingleCoordinate(b.getBlock(), Blocks.stone_brick_wall, null, this.coordsStoneBrickWall, placement_uvw);
	    		
	    		// Fill below if flagged
	    		if ((b.getfillFlag()&1)!=0)
	    		{
	    			this.func_151554_b(world, b.getBlock(), b.getMeta(), uvw[0]+b.getUPos(), V-1, uvw[2]+b.getWPos(), structureBB);
	    		}
	    		
	    		// Clear above if flagged
	    		if ((b.getfillFlag()&2)!=0)
	    		{
	    			this.clearCurrentPositionBlocksUpwards(world, uvw[0]+b.getUPos(), V+1, uvw[2]+b.getWPos(), structureBB);
	    		}            		
	    	}
		}

		// There is also a copy in StartVN
		public void mossify(World world, double fraction, StructureBoundingBox structureBB)
		{
			if (fraction==0) {return;} // Do no mossification
			
			// Set random seed
        	Random randomFromXYZ = new Random();
        	randomFromXYZ.setSeed(
					world.getSeed() +
					FunctionsVN.getUniqueLongForXYZ(structureBB.minX, structureBB.minY, structureBB.minZ)
        			);
			
			Object[] modobject;
			
			// Cobblestone into Mossy Cobblestone
			for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestone, fraction, randomFromXYZ))
			{
				this.placeBlockAtCurrentPosition(world, Blocks.mossy_cobblestone, uvw[3], uvw[0], uvw[1], uvw[2], structureBB);
			}
			this.coordsCobblestone.clear();
			// Cobblestone Stairs into Mossy Cobblestone Stairs
			Block mossyCobblestoneStairsBlock = ModObjects.chooseModMossyCobblestoneStairsBlock();
			if (mossyCobblestoneStairsBlock!=null)
			{
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneStairs, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyCobblestoneStairsBlock, uvw[3], uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsCobblestoneStairs.clear();
			// Cobblestone Slab into Mossy Cobblestone Slab (Top)
			modobject = ModObjects.chooseModMossyCobblestoneSlabBlock(true);
			if (modobject!=null)
			{
				Block mossyCobblestoneSlabTopBlock = (Block)modobject[0]; int mossyCobblestoneSlabTopMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneSlabTop, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyCobblestoneSlabTopBlock, mossyCobblestoneSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsCobblestoneSlabTop.clear();
			// Cobblestone Slab into Mossy Cobblestone Slab (Bottom)
			modobject = ModObjects.chooseModMossyCobblestoneSlabBlock(false);
			if (modobject!=null)
			{
				Block mossyCobblestoneSlabBottomBlock = (Block)modobject[0]; int mossyCobblestoneSlabBottomMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneSlabBottom, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyCobblestoneSlabBottomBlock, mossyCobblestoneSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsCobblestoneSlabBottom.clear();
			// Cobblestone Wall into Mossy Cobblestone Wall
			for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsCobblestoneWall, fraction, randomFromXYZ))
			{
				this.placeBlockAtCurrentPosition(world, Blocks.cobblestone_wall, 1, uvw[0], uvw[1], uvw[2], structureBB);
			}
			this.coordsCobblestoneWall.clear();

			// Stone Brick into Mossy Stone Brick
			for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrick, fraction, randomFromXYZ))
			{
				this.placeBlockAtCurrentPosition(world, Blocks.stonebrick, 1, uvw[0], uvw[1], uvw[2], structureBB);
			}
			this.coordsStoneBrick.clear();
			// Stone Brick Stairs into Mossy Stone Brick Stairs
			Block mossyStoneBrickStairsBlock = ModObjects.chooseModMossyStoneBrickStairsBlock();
			if (mossyStoneBrickStairsBlock!=null)
			{
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickStairs, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickStairsBlock, uvw[3], uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickStairs.clear();
			// Stone Brick Slab into Mossy Stone Brick Slab (Top)
			modobject = ModObjects.chooseModMossyStoneBrickSlabBlockObject(true);
			if (modobject!=null)
			{
				Block mossyStoneBrickSlabTopBlock = (Block)modobject[0]; int mossyStoneBrickSlabTopMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickSlabTop, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickSlabTopBlock, mossyStoneBrickSlabTopMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickSlabTop.clear();
			// Stone Brick Slab into Mossy Stone Brick Slab (Bottom)
			modobject = ModObjects.chooseModMossyStoneBrickSlabBlockObject(false);
			if (modobject!=null)
			{
				Block mossyStoneBrickSlabBottomBlock = (Block)modobject[0]; int mossyStoneBrickSlabBottomMeta = (Integer)modobject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickSlabBottom, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickSlabBottomBlock, mossyStoneBrickSlabBottomMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickSlabBottom.clear();
			// Stone Brick Wall into Mossy Stone Brick Wall
			Object[] mossyStoneBrickWallObject = ModObjects.chooseModMossyStoneBrickWallBlock();
			if (mossyStoneBrickWallObject!=null)
			{
				Block mossyStoneBrickWallBlock = (Block)mossyStoneBrickWallObject[0]; int mossyStoneBrickWallMeta = (Integer)mossyStoneBrickWallObject[1];
				for (int[] uvw : FunctionsVN.shuffleListAndTakeSubset(this.coordsStoneBrickWall, fraction, randomFromXYZ))
				{
					this.placeBlockAtCurrentPosition(world, mossyStoneBrickWallBlock, mossyStoneBrickWallMeta, uvw[0], uvw[1], uvw[2], structureBB);
				}
			}
			this.coordsStoneBrickWall.clear();
		}
		
		public void mossify_low(World world)
		{
			mossify(world, 
    				(this.villageType == FunctionsVN.VillageType.PLAINS
    				|| this.villageType == FunctionsVN.VillageType.TAIGA
    				|| this.villageType == FunctionsVN.VillageType.GROVE) ? 0.1 :
        			this.villageType == FunctionsVN.VillageType.SWAMP ? 0.3 :
    				this.villageType == FunctionsVN.VillageType.JUNGLE ? 0.5 : 
        			0.0,
        			this.boundingBox);
		}
		
		public void mossify_high(World world)
		{
			mossify(world, 
    				(this.villageType == FunctionsVN.VillageType.PLAINS
    				|| this.villageType == FunctionsVN.VillageType.TAIGA
    				|| this.villageType == FunctionsVN.VillageType.GROVE) ? 0.7 :
        			this.villageType == FunctionsVN.VillageType.SWAMP ? 0.75 :
    				this.villageType == FunctionsVN.VillageType.JUNGLE ? 0.85 : 
        			0.0,
        			this.boundingBox);
		}
		
		/*
		 * Figure out if the villager (or equivalent) might spawn inside a problematic block
		 * and print it to console
		 */
		public void reportPotentialEntityLivingObstructions(int[][] entityLiving_pos, World world)
		{
			if (StructureVillageVN.VNComponent.checkVillagerSpawningLegality)
			{
				for (int[] pos : entityLiving_pos)
	        	{
	        		int x = this.getXWithOffset(pos[0], pos[2]);
	            	int y = this.getYWithOffset(pos[1]);
	            	int z = this.getZWithOffset(pos[0], pos[2]);
	            	
	            	for (int y1 = y; y1<=y+1; y1++)
	            	{
	            		Block block = world.getBlock(x, y1, z);
	                	if (block != null && block != Blocks.air && block.isBlockNormalCube())
	                	{
	                		LogHelper.warn(this + " villager might spawn inside " + block + " at (" + pos[0] + " " + pos[1] + " " + pos[2] + ") -> (" + x + " " + y1 + " " + z + ")");
	                	}
	            	}
	        	}
			}
		}
	}
    
    
    /**
     * Gets the next village component, with the bounding box shifted -1 in the X and Z direction.
     */
    protected static StructureComponent getNextComponentNN(StartVN start, List components, Random random, int yOffset, int lateralOffset, int horizIndex, int componentType, StructureBoundingBox boundingBox)
    {
        switch (horizIndex)
        {
            case 0: // South
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.minX - 1, boundingBox.minY + yOffset, boundingBox.minZ + lateralOffset, 1, componentType);
            case 1: // West
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.minX + lateralOffset, boundingBox.minY + yOffset, boundingBox.minZ - 1, 2, componentType);
            case 2: // North
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.minX - 1, boundingBox.minY + yOffset, boundingBox.minZ + lateralOffset, 1, componentType);
            case 3: // East
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.minX + lateralOffset, boundingBox.minY + yOffset, boundingBox.minZ - 1, 2, componentType);
            default:
                return null;
        }
    }

    /**
     * Gets the next village component, with the bounding box shifted +1 in the X and Z direction.
     */
    protected static StructureComponent getNextComponentPP(StartVN start, List components, Random random, int yOffset, int lateralOffset, int horizIndex, int componentType, StructureBoundingBox boundingBox)
    {
        switch (horizIndex)
        {
            case 0: // South
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.maxX + 1, boundingBox.minY + yOffset, boundingBox.minZ + lateralOffset, 3, componentType);
            case 1: // West
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.minX + lateralOffset, boundingBox.minY + yOffset, boundingBox.maxZ + 1, 0, componentType);
            case 2: // North
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.maxX + 1, boundingBox.minY + yOffset, boundingBox.minZ + lateralOffset, 3, componentType);
            case 3: // East
                return StructureVillageVN.getNextVillageStructureComponent(start, components, random, boundingBox.minX + lateralOffset, boundingBox.minY + yOffset, boundingBox.maxZ + 1, 0, componentType);
            default:
                return null;
        }
    }
    
    
    public static class DecorTorch extends StructureVillageVN.VNComponent
    {
    	private static final int GROUND_LEVEL = 0; // Spaces above the bottom of the structure considered to be "ground level"
    	
        public DecorTorch() {}
        
        public DecorTorch(StartVN start, int componentType, Random random, StructureBoundingBox structureBB, int horizIndex)
        {
//            super(start, componentType);
            this.coordBaseMode = horizIndex;
            this.boundingBox = structureBB;
            // Additional stuff to be used in the construction
            this.ascertainVillageStatsFromStartPiece(start);
        }
        
        public static StructureBoundingBox findPieceBox(StartVN start, List components, Random random, int x, int y, int z, int horizIndex)
        {
            StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(
            		x, y, z, // Structure coordinates
            		0, 0, 0, // u, v, w offset. The u and w offsets are positive for horizIndex <=1 and negative for horizIndex >=2
            		3, 4, 3, // width, height, depth
            		horizIndex);
            
            return StructureComponent.findIntersecting(components, structureboundingbox) != null ? null : structureboundingbox;
        }
        
        /**
         * second Part of Structure generating, this for example places Spiderwebs, Mob Spawners, it closes
         * Mineshafts at the end, it adds Fences...
         */
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	if (this.averageGroundLevel < 0)
            {
        		this.averageGroundLevel = StructureVillageVN.getMedianGroundLevel(world,
        				// Set the bounding box version as this bounding box but with Y going from 0 to 512
        				new StructureBoundingBox(
        						this.boundingBox.minX, this.boundingBox.minZ,
        						this.boundingBox.maxX, this.boundingBox.maxZ),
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
        	
        	// Make dirt foundation
			this.func_151554_b(world, biomeFillerBlock, biomeFillerMeta, 1, -2, 1, structureBB);
        	// Top with grass
        	this.placeBlockAtCurrentPosition(world, biomeTopBlock, biomeTopMeta, 1, -1, 1, structureBB);
            
        	// Decor
            int[][] decorUVW = new int[][]{
            	{1, 0, 1},
            };
            
            for (int j=0; j<decorUVW.length; j++)
            {
            	// Get coordinates
            	int[] uvw = decorUVW[j];
//            	LogHelper.info("DecorTorch spawned at " + this.getXWithOffset(uvw[0], uvw[2]) + Reference.SPACE_1 + this.getYWithOffset(uvw[1]) + Reference.SPACE_1 + this.getZWithOffset(uvw[0], uvw[2]));
            	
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
            	
            	// Generate lantern-like decor
            	ArrayList<BlueprintData> decorBlueprint = null;
            	
            	switch (this.villageType) {
            	case PLAINS:
            		decorBlueprint = PlainsStructures.getPlainsDecorBlueprint(PlainsStructures.DecorType.LAMP, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
            	case DESERT:
            		decorBlueprint = DesertStructures.getDesertDecorBlueprint(DesertStructures.DecorType.LAMP, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
            	case TAIGA:
            		decorBlueprint = TaigaStructures.getTaigaDecorBlueprint(TaigaStructures.DecorType.TORCH_POST, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
            	case SAVANNA:
            		decorBlueprint = SavannaStructures.getSavannaDecorBlueprint(SavannaStructures.DecorType.TORCH, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
            	case SNOWY:
            		decorBlueprint = SnowyStructures.getSnowyDecorBlueprint((SnowyStructures.DecorType) FunctionsVN.weightedRandom(
                			new SnowyStructures.DecorType[] {SnowyStructures.DecorType.POST_1_LANTERN, SnowyStructures.DecorType.POST_2_LANTERNS, SnowyStructures.DecorType.POST_4_LANTERNS},
                			new double[] {
                					4, // Single lantern
                					4, // Second lantern opposite
                					1 // Four lanterns
                					},
                			randomFromXYZ), this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
            	case JUNGLE:
            		decorBlueprint = JungleStructures.getJungleDecorBlueprint((JungleStructures.DecorType) FunctionsVN.weightedRandom(
                			new JungleStructures.DecorType[] {JungleStructures.DecorType.LANTERN_HANGING_FROM_WOOD, JungleStructures.DecorType.LANTERN_ON_STONE_POST, JungleStructures.DecorType.LANTERN_HANGING_FROM_STONE, JungleStructures.DecorType.LANTERN_ON_STUMP, JungleStructures.DecorType.LANTERN_ON_LOG, JungleStructures.DecorType.LANTERN_BETWEEN_POSTS},
                			new double[] {
                					6,  // Fence post hanging lantern on stone brick foundation by jss2a98aj
                					18, // Lantern on stone brick post by jss2a98aj
                					6,  // Stone post with lanterns hanging from walls by jss2a98aj
                					12, // Lantern on a stump by jss2a98aj
                					12, // Lantern on a log by jss2a98aj
                					6   // Lantern between two posts by jss2a98aj
                					},
                			randomFromXYZ), this.villageType, this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
            	case SWAMP:
            		decorBlueprint = SwampStructures.getSwampDecorBlueprint((SwampStructures.DecorType) FunctionsVN.weightedRandom(
                			new SwampStructures.DecorType[] {SwampStructures.DecorType.TALL_LAMP, SwampStructures.DecorType.MEDIUM_LAMP, SwampStructures.DecorType.SHORT_LAMP, SwampStructures.DecorType.TOPPLED_LAMP},
                			new double[] {
                					22490, // Tall lantern post by AstroTibs
                					44980, // Medium lantern post by AstroTibs
                					33735, // Short lantern post by AstroTibs
                					21420  // Toppled lantern post by AstroTibs
                					},
                			randomFromXYZ), this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
            		break;
                case GROVE:
                    decorBlueprint = GroveStructures.getGroveDecorBlueprint((GroveStructures.DecorType) FunctionsVN.weightedRandom(
                            new GroveStructures.DecorType[] {GroveStructures.DecorType.LAMP, GroveStructures.DecorType.HANGING_LAMP, GroveStructures.DecorType.LANTERN_ON_POST, GroveStructures.DecorType.LANTERN_ON_TAPERING_POST,},
                            new double[] {
                                    1, // Tall covered lamp on a fence by AstroTibs
                                    1, // Hanging covered lamp by AstroTibs
                                    1, // Lantern on cobblestone wall by AstroTibs
                                    1, // Lantern on cobblestone wall on cobblestone block by AstroTibs
                                    },
                            randomFromXYZ), this.materialType, this.disallowModSubs, this.biome, this.coordBaseMode, randomFromXYZ);
                    break;
            	}
            	
            	if (decorBlueprint != null) {this.generateDecor(world, structureBB, randomFromXYZ, uvw, decorHeightY, decorBlueprint);}
            }
            
            // Clean items
            if (VillageGeneratorConfigHandler.cleanDroppedItems) {StructureVillageVN.cleanEntityItems(world, this.boundingBox);}
            return true;
        }
    }
    
    
    // --- Path --- //
    
    public static class PathVN extends StructureVillagePieces.Road
    {
        private int length;
        
        public PathVN() {}

        public PathVN(StructureVillagePieces.Start start, int componentType, Random random, StructureBoundingBox boundingBox, int coordBaseMode)
        {
            super(start, componentType);
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
            this.length = Math.max(boundingBox.getXSize(), boundingBox.getZSize());
        }
        
        @Override
        protected void func_143012_a(NBTTagCompound tagCompound)
        {
            super.func_143012_a(tagCompound);
            tagCompound.setInteger(Reference.KEY_Length, this.length);
        }
        
        @Override
        protected void func_143011_b(NBTTagCompound tagCompound)
        {
            super.func_143011_b(tagCompound);
            this.length = tagCompound.getInteger(Reference.KEY_Length);
        }

        /**
         * Initiates construction of the Structure Component picked, at the current Location of StructGen
         */
        @Override
        public void buildComponent(StructureComponent start, List components, Random random)
        {
            boolean structureWasGenerated = false;
            int i;
            StructureComponent structurecomponent1;
            
            // Construct buildings on the -x/-z sides of roads
            for (i = random.nextInt(5); i < this.length - 8; i += 2 + random.nextInt(5))
            {
                structurecomponent1 = StructureVillageVN.getNextComponentNN((StartVN)start, components, random, 0, i, this.coordBaseMode, this.getComponentType(), this.getBoundingBox());
                
                if (structurecomponent1 != null)
                {
                	i += Math.max(structurecomponent1.getBoundingBox().getXSize(), structurecomponent1.getBoundingBox().getZSize());
                    structureWasGenerated = !(structurecomponent1 instanceof StructureVillageVN.VNComponent && ((StructureVillageVN.VNComponent)structurecomponent1).isDecoration);
                }
            }
            
            // Construct buildings on the +x/+z sides of roads
            for (i = random.nextInt(5); i < this.length - 8; i += 2 + random.nextInt(5))
            {
                structurecomponent1 = StructureVillageVN.getNextComponentPP((StartVN)start, components, random, 0, i, this.coordBaseMode, this.getComponentType(), this.getBoundingBox());
                
                if (structurecomponent1 != null)
                {
                    i += Math.max(structurecomponent1.getBoundingBox().getXSize(), structurecomponent1.getBoundingBox().getZSize());
                    structureWasGenerated = !(structurecomponent1 instanceof StructureVillageVN.VNComponent && ((StructureVillageVN.VNComponent)structurecomponent1).isDecoration);
                }
            }
            
            // If a building was generated, add a left-hand-turn street (for horizIndex>=2)
            if (structureWasGenerated && random.nextInt(3) > 0)
            {
            	switch (this.coordBaseMode)
                {
                    case 0: // South
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.maxZ - 2, 1, this.getComponentType());
                        break;
                    case 1: // West
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
                        break;
                    case 2: // North
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ, 1, this.getComponentType());
                        break;
                    case 3: // East
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX - 2, this.boundingBox.minY, this.boundingBox.minZ - 1, 2, this.getComponentType());
                        break;
                }
            }
            
            // If a building was generated, add a right-hand-turn street (for horizIndex>=2)
            if (structureWasGenerated && random.nextInt(3) > 0)
            {
            	switch (this.coordBaseMode)
                {
                    case 0: // South
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.maxZ - 2, 3, this.getComponentType());
                        break;
                    case 1: // West
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.minX, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
                        break;
                    case 2: // North
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ, 3, this.getComponentType());
                        break;
                    case 3: // East
                        generateAndAddRoadPiece((StructureVillagePieces.Start)start, components, random, this.boundingBox.maxX - 2, this.boundingBox.minY, this.boundingBox.maxZ + 1, 0, this.getComponentType());
                        break;
                }
            }
        }
        
        /**
         * second Part of Structure generating, this for example places Spiderwebs, Mob Spawners, it closes
         * Mineshafts at the end, it adds Fences...
         */
        @Override
        public boolean addComponentParts(World world, Random random, StructureBoundingBox structureBB)
        {
        	StructureVillagePieces.Start startPiece_reflected = ReflectionHelper.getPrivateValue(StructureVillagePieces.Village.class, this, Reference.REFL_startPiece, Reference.REFL_startPiece);
        	
        	// Scans X, Z inside bounding box and finds the ground layer
        	for (int u = 0; u <= (this.boundingBox.maxX-this.boundingBox.minX); ++u)
            {
        		for (int w = 0; w <= (this.boundingBox.maxZ-this.boundingBox.minZ); ++w)
                {
        			int x = this.boundingBox.minX + u;
        			int z = this.boundingBox.minZ + w;
        			
                    if (structureBB.isVecInside(x, 64, z))
                    {
                    	// Gets ground level, so long as it's not leaves or other foliage
                        int y = getAboveTopmostSolidOrLiquidBlockVN(world, x, z) - 1;
                        
                        if (startPiece_reflected==null)
                        {
                        	setPathSpecificBlock(world, FunctionsVN.MaterialType.getMaterialTemplateForBiome(world, x, z), world.getBiomeGenForCoords(x, z), false, x, y, z, true, true);
                        }
                        else
                        {
                        	setPathSpecificBlock(world, ((StartVN)startPiece_reflected).materialType, ((StartVN)startPiece_reflected).biome, ((StartVN)startPiece_reflected).disallowModSubs, x, y, z, true, true);
                        }
                    }
                }
            }
        	
            return true;
        }
    }
    
    
    /**
     * Returns the direction-shifted metadata for blocks that require orientation, e.g. doors, stairs, ladders.
     */
    public static int getMetadataWithOffset(Block blockIn, int metaIn, int coordBaseMode)
    {
    	// Rotate rails
        if (blockIn == Blocks.rail)
        {
            if (coordBaseMode == 1 || coordBaseMode == 3)
            {
                if (metaIn == 1) {return 0;}
                return 1;
            }
        }
        else if (blockIn != Blocks.wooden_door && blockIn != Blocks.iron_door)
        {
            if (blockIn != Blocks.stone_stairs && blockIn != Blocks.oak_stairs && blockIn != Blocks.nether_brick_stairs && blockIn != Blocks.stone_brick_stairs && blockIn != Blocks.sandstone_stairs)
            {
                if (blockIn == Blocks.ladder)
                {
                    if (coordBaseMode == 0)
                    {
                    	switch (metaIn)
                    	{
                    	case 2: return 3;
                    	case 3: return 2;
                    	default:
                    	}
                    }
                    else if (coordBaseMode == 1)
                    {
                    	switch (metaIn)
                    	{
                    	case 2: return 4;
                    	case 3: return 5;
                    	case 4: return 2;
                    	case 5: return 3;
                    	default:
                    	}
                    }
                    else if (coordBaseMode == 3)
                    {
                    	switch (metaIn)
                    	{
                    	case 2: return 5;
                    	case 3: return 4;
                    	case 4: return 2;
                    	case 5: return 3;
                    	default:
                    	}
                    }
                }
                else if (blockIn == Blocks.stone_button)
                {
                    if (coordBaseMode == 0)
                    {
                    	switch (metaIn)
                    	{
                    	case 3: return 4;
                    	case 4: return 3;
                    	default:
                    	}
                    }
                    else if (coordBaseMode == 1)
                    {
                    	switch (metaIn)
                    	{
                    	case 1: return 4;
                    	case 2: return 3;
                    	case 3: return 1;
                    	case 4: return 2;
                    	default:
                    	}
                    }
                    else if (coordBaseMode == 3)
                    {
                    	switch (metaIn)
                    	{
                    	case 1: return 4;
                    	case 2: return 3;
                    	case 3: return 2;
                    	case 4: return 1;
                    	default:
                    	}
                    }
                }
                else if (blockIn != Blocks.tripwire_hook && !(blockIn instanceof BlockDirectional))
                {
                    if (blockIn == Blocks.piston || blockIn == Blocks.sticky_piston || blockIn == Blocks.lever || blockIn == Blocks.dispenser)
                    {
                        if (coordBaseMode == 0)
                        {
                            if (metaIn == 2 || metaIn == 3)
                            {
                                return Facing.oppositeSide[metaIn];
                            }
                        }
                        else if (coordBaseMode == 1)
                        {
                        	switch (metaIn)
                        	{
                        	case 2: return 4;
                        	case 3: return 5;
                        	case 4: return 2;
                        	case 5: return 3;
                        	default:
                        	}
                        }
                        else if (coordBaseMode == 3)
                        {
                        	switch (metaIn)
                        	{
                        	case 2: return 5;
                        	case 3: return 4;
                        	case 4: return 2;
                        	case 5: return 3;
                        	default:
                        	}
                        }
                    }
                }
                else if (coordBaseMode == 0)
                {
                    if (metaIn == 0 || metaIn == 2)
                    {
                        return Direction.rotateOpposite[metaIn];
                    }
                }
                else if (coordBaseMode == 1)
                {
                	switch (metaIn)
                	{
                	case 0: return 3;
                	case 1: return 2;
                	case 2: return 1;
                	case 3: return 0;
                	default:
                	}
                }
                else if (coordBaseMode == 3)
                {
                	switch (metaIn)
                	{
                	case 0: return 1;
                	case 1: return 2;
                	case 2: return 3;
                	case 3: return 0;
                	default:
                	}
                }
            }
            else if (coordBaseMode == 0)
            {
            	switch (metaIn)
            	{
            	case 2: return 3;
            	case 3: return 2;
            	default:
            	}
            }
            else if (coordBaseMode == 1)
            {
            	switch (metaIn)
            	{
            	case 0: return 2;
            	case 1: return 3;
            	case 2: return 0;
            	case 3: return 1;
            	default:
            	}
            }
            else if (coordBaseMode == 3)
            {
            	switch (metaIn)
            	{
            	case 0: return 2;
            	case 1: return 3;
            	case 2: return 1;
            	case 3: return 0;
            	default:
            	}
            }
        }
        else if (coordBaseMode == 0)
        {
        	switch (metaIn)
        	{
        	case 0: return 2;
        	case 2: return 0;
        	default:
        	}
        }
        else
        {
        	switch (metaIn)
        	{
        	case 1: return metaIn + 1 & 3;
        	case 3: return metaIn + 3 & 3;
        	default:
        	}
        }

        return metaIn;
    }
    
    /**
	 * hangingOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * -X: returns the value X - used for things like upright barrels
	 */
	public static int chooseHangingMeta(int orientation, int horizIndex)
	{
		return HANGING_META_ARRAY[orientation][horizIndex];
	}
    
    /**
	 * hangingOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * -X: returns the value X - used for things like upright barrels
	 */
	public static int chooseBellMeta(int orientation, int horizIndex, boolean isHanging)
	{
		return BED_META_ARRAY[orientation][horizIndex] + (isHanging ? 4:0);
	}
	
    /**
	 * vineOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static int chooseVineMeta(int orientation, int horizIndex)
	{
		return VINE_META_ARRAY[orientation][horizIndex];
	}
    /**
	 * furnaceOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * -X: returns the value X - used for things like upright barrels
	 */
	public static int chooseLadderMeta(int orientation, int horizIndex) {return chooseFurnaceMeta(orientation, horizIndex);} // Same as Furnace in 1.7 and 1.8
	public static int chooseFurnaceMeta(int orientation, int horizIndex)
	{
		if (orientation<0) {return -orientation;}
		return FURNACE_META_ARRAY[orientation][horizIndex];
	}
	
	// Used for setting replacement "table" blocks
	public static int chooseStairsMeta(int orientation, int horizIndex)
	{
		if (orientation<0) {return -orientation;}
		return STAIRS_META_ARRAY[orientation][horizIndex];
	}
	
	public static int chooseStonecutterMeta(int orientation, int horizIndex)
	{
		if (orientation<0) {return -orientation;}
		return STONECUTTER_META_ARRAY[orientation][horizIndex];
	}
	
	// Lectern meta for ManaMetalMod
	public static int chooseMMLecternMeta(int orientation, int horizIndex)
	{
		return MMM_LECTERN_META_ARRAY[orientation][horizIndex];
	}
	
    /**
	 * buttonOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static int chooseButtonMeta(int orientation, int horizIndex)
	{
		return BUTTON_META_ARRAY[orientation][horizIndex];
	}
    /**
	 * anvilOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static int chooseAnvilMeta(int orientation, int horizIndex)
	{
		return ANVIL_META_ARRAY[orientation][horizIndex];
	}
    /**
	 * terracottaOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * 
	 * horizIndex:
	 * 0=north-facing; 1=east-facing; 2=south-facing; 3=west-facing
	 */
	public static int chooseGlazedTerracottaMeta(int orientation, int horizIndex)
	{
		return HANGING_META_ARRAY[orientation][horizIndex];
	}
	
    /**
     * Returns meta values for lower and upper halves of a door
     * 
	 * orientation - Direction the outside of the door faces when closed:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * 
	 * isShut - doors are "shut" by default when placed by a player
	 * rightHandRule - whether the door opens counterclockwise when viewed from above. This is default state when placed by a player
	 */
	public static int[] getDoorMetas(int orientation, int horizIndex, boolean isShut, boolean isRightHanded)
	{
		return new int[] {
				DOOR_META_ARRAY[1][isRightHanded?1:0][isShut?1:0][orientation][horizIndex],
				DOOR_META_ARRAY[0][isRightHanded?1:0][isShut?1:0][orientation][horizIndex]
						};
	}
	
	
	/**
	 * Returns a random animal from the /structures/village/common/animals folder, not including cats
	 */
	@Deprecated
	public static EntityLiving getVillageAnimal(World world, Random random, boolean includeHorses, boolean mooshroomsInsteadOfCows)
	{
		EntityLiving animal;
		int animalIndex = random.nextInt(4 + (includeHorses ? 5 : 0));
		
		if (animalIndex==0)      {animal = mooshroomsInsteadOfCows ? new EntityMooshroom(world) : new EntityCow(world);}
		else if (animalIndex==1) {animal = new EntityPig(world);}
		else if (animalIndex<=3) {animal = new EntitySheep(world);}
		else                     {animal = new EntityHorse(world);}
		
		IEntityLivingData ientitylivingdata = animal.onSpawnWithEgg(null); // To give the animal random spawning properties (horse pattern, sheep color, etc)
		
		return animal;
	}
	
	
	/**
	 * Returns an animal selected from the /structures/village/common/animals folder
	 */
    public static enum AnimalType {COW, PIG, HORSE, SHEEP, GOAT, CHICKEN, BISON, FROG, NOTHING;}
    public static EntityLiving getAnimalForVillage(World world, Random random, boolean isButcherAnimal, boolean mooshroomsInsteadOfCows)
    {
    	return getAnimalForVillage(world, random, null, isButcherAnimal, mooshroomsInsteadOfCows);
    }
    public static EntityLiving getAnimalForVillage(World world, Random random, AnimalType forceAnimal, boolean mooshroomsInsteadOfCows)
    {
    	return getAnimalForVillage(world, random, forceAnimal, false, mooshroomsInsteadOfCows);
    }
	public static EntityLiving getAnimalForVillage(World world, Random random, AnimalType forceAnimal, boolean isButcherAnimal, boolean mooshroomsInsteadOfCows)
	{
		EntityLiving animal = null;
		
		AnimalType animalType = forceAnimal!=null ? forceAnimal : (AnimalType) FunctionsVN.weightedRandom(
    			new AnimalType[] {
    					AnimalType.COW, 
    					AnimalType.PIG, 
    					AnimalType.HORSE, 
    					AnimalType.SHEEP, 
    					AnimalType.GOAT, 
    					AnimalType.CHICKEN, 
    					AnimalType.BISON, 
    					AnimalType.FROG, 
    					AnimalType.NOTHING
    					},
    			new double[] {
    					isButcherAnimal ? 3 : 7, // Cow
						isButcherAnimal ? 3 : 7, // Pig
						isButcherAnimal ? 0 : 5, // Horse
						isButcherAnimal ? 2 : 2, // Sheep
						isButcherAnimal ? 0 : 0, // Goat
						isButcherAnimal ? 0 : 0, // Chicken
						isButcherAnimal ? 0 : 0, // Bison
						isButcherAnimal ? 0 : 0, // Frog
						isButcherAnimal ? 0 : 5  // Nothing
    					},
    			random);
		
		if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel < 2) // Modded animals are allowed, but vanilla may not be
		{
			switch (animalType)
			{
			case COW:
				if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel < 1) {animal = mooshroomsInsteadOfCows ? new EntityMooshroom(world) : new EntityCow(world);}
				break;
				
			case PIG:
				if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel < 1) {animal = new EntityPig(world);}
				break;
				
			case HORSE:
				if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel < 1) {animal = new EntityHorse(world);}
				break;
				
			case SHEEP:
				if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel < 1) {animal = new EntitySheep(world);}
				break;
				
			case GOAT:
				break;
				
			case CHICKEN:
				if (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel < 1) {animal = new EntityChicken(world);}
				break;
				
			case BISON:
				break;

			case FROG:
				String[] modprioritylist = GeneralConfig.modFrog;
				for (String mod : modprioritylist)
				{
					EntityLiving testEntity = null;
					
					if (mod.toLowerCase().trim().equals(ModObjects.MOD_KEY_WITCHERY))
					{
						try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.toad_Wtc, world);}
		    			catch (Exception e) {}
		    			
		    			if (testEntity != null) {return testEntity;}
					}
					else if (mod.toLowerCase().trim().equals(ModObjects.MOD_KEY_BETWEENLANDS))
					{
						try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.frog_TBL, world);}
		    			catch (Exception e) {}
		    			
		    			if (testEntity != null) {return testEntity;}
					}
					else if (mod.toLowerCase().trim().equals(ModObjects.MOD_KEY_ZOOCRAFTDISCOVERIES))
					{
						try {testEntity = (EntityLiving)EntityList.createEntityByName(ModObjects.frog_ZCD, world);}
		    			catch (Exception e) {}
		    			
		    			if (testEntity != null) {return testEntity;}
					}
				}
				break;
				
			default:
			case NOTHING:
				break;
			}
		}
		
		if (animal!=null) {IEntityLivingData ientitylivingdata = animal.onSpawnWithEgg(null);} // To give the animal random spawning properties (horse pattern, sheep color, etc)
		
		return nameVillageAnimal(animal, animalType, random);
	}
	
	/*
	 * Takes in a village animal, and gives it a name under certain circumstances
	 */
	public static EntityLiving nameVillageAnimal(EntityLiving animal, AnimalType animalType, Random random)
	{
		if (animal!=null && VillageGeneratorConfigHandler.nameVillageHorses && GeneralConfig.nameEntities && animalType == AnimalType.HORSE)
    	{
    		String[] petname_a = NameGenerator.newRandomName(Reference.KEY_pet, random);
    		animal.setCustomNameTag(
    				(new StringBuilder()).append(petname_a[1]).append(Reference.SPACE_1).append(petname_a[2]).append(Reference.SPACE_1).append(petname_a[3]).toString().trim()
    				);
    	}
		
		return animal;
	}
	
	
	/**
	 * relativeOrientation
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static int getBedOrientationMeta(int relativeOrientation, int coordBaseMode, boolean isHead)
	{
		return BED_META_ARRAY[relativeOrientation][coordBaseMode] + (isHead ? 8:0);
	}
	
	
	/**
	 * relativeOrientation
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * stage is growth stage: 0-2. This results in an additional meta of +0/+4/+8
	 */
	public static int getCocoaPodOrientationMeta(int relativeOrientation, int coordBaseMode, int stage)
	{
		return BED_META_ARRAY[relativeOrientation][coordBaseMode] + (stage*4);
	}
	
	
	/**
	 * relativeOrientation
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 * stage is growth stage: 0-2. This results in an additional meta of +0/+4/+8
	 */
	public static int getFenceGateOrientationMeta(int relativeOrientation, int coordBaseMode, boolean isOpen)
	{
		return HANGING_META_ARRAY[relativeOrientation][coordBaseMode] + (isOpen ? 4 : 0);
	}
	
	
	/**
	 * relativeOrientation
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static int getTrapdoorMeta(int relativeOrientation, int coordBaseMode, boolean isTop, boolean isVertical)
	{
		int meta = 0;
		
		switch (relativeOrientation)
		{
		case 0: // Facing away
			meta = (new int[]{1, 2, 0, 3})[coordBaseMode]; break;
		case 1: // Facing right
			meta = coordBaseMode%2==0 ? 3 : 1; break;
		default:
		case 2: // Facing you
			meta = (new int[]{0, 3, 1, 2})[coordBaseMode]; break;
		case 3: // Facing left
			meta = coordBaseMode%2==0 ? 2 : 0; break;
		}
		
		meta += (isVertical?4:0);
		meta += (isTop?8:0);
		
		return meta;
	}
	

	@Deprecated
	public static Block chooseWoodenDoor(int woodMeta)
	{
		return ModObjects.chooseWoodenDoor(woodMeta);
	}
	@Deprecated
	public static Block chooseWoodenButton(int woodMeta)
	{
		return ModObjects.chooseWoodenButton(woodMeta);
	}
	
	
	public static ArrayList<CropAndSoilBlockstates> chocoCraftCrops = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> dragonQuestCrops = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_plains = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_desert = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_taiga = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_savanna = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_snowy = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_jungle = new ArrayList();
	public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_swamp = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> harvestcraftCrops_grove = new ArrayList();
	public static Block tryBeetroot = ModObjects.chooseModBeetrootCrop();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_plains = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_desert = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_taiga = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_savanna = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_snowy = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_jungle = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_swamp = new ArrayList();
    public static ArrayList<CropAndSoilBlockstates> witcheryCrops_grove = new ArrayList();
    
    public static void registerModCrops()
	{
		Block tryModCrop;
		
		// Add ChocoCraft crops
		tryModCrop = Block.getBlockFromName(ModObjects.cropGysahlGardenCCP); if (tryModCrop != null) {chocoCraftCrops.add(new CropAndSoilBlockstates(tryModCrop));}
		
		// Add Dragon Quest crops
		tryModCrop = Block.getBlockFromName(ModObjects.cropHerbDRQ); if (tryModCrop != null) {dragonQuestCrops.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropAntidoteHerbDRQ); if (tryModCrop != null) {dragonQuestCrops.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropStrengthSeedDRQ); if (tryModCrop != null) {dragonQuestCrops.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropDefenceSeedDRQ); if (tryModCrop != null) {dragonQuestCrops.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropAgilitySeedDRQ); if (tryModCrop != null) {dragonQuestCrops.add(new CropAndSoilBlockstates(tryModCrop));}
		
		// Add Harvestcraft crops
		tryModCrop = Block.getBlockFromName(ModObjects.cropArtichokeHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropAsparagusHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBambooHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBarleyHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBeanHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBeetHC); if (tryModCrop != null) {harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBellpepperHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBlackberryHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBlueberryHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBroccoliHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropBrusselsproutHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCabbageHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
        tryModCrop = Block.getBlockFromName(ModObjects.cropCandleberryHC); if (tryModCrop != null) {}
        tryModCrop = Block.getBlockFromName(ModObjects.cropCantaloupeHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCauliflowerHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCactusfruitHC); if (tryModCrop != null) {harvestcraftCrops_desert.add(new CropAndSoilBlockstates(tryModCrop, Blocks.sand)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop, Blocks.sand));} // These only grow on sand in 1.7
		tryModCrop = Block.getBlockFromName(ModObjects.cropCeleryHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropChilipepperHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCoffeebeanHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCornHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCottonHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCranberryHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water));} // These only grow on water in 1.7
		tryModCrop = Block.getBlockFromName(ModObjects.cropCucumberHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCurryleafHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropEggplantHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropGarlicHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropGingerHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropGrapeHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropKaleJAFFA); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropKiwiHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropLeekHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropLettuceHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropMustardseedHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropOatsHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropOkraHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropOnionHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropParsnipHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropPeanutHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropPeasHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropPineappleHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropRadishHC); if (tryModCrop != null) {harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropRaspberryHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropRhubarbHC); if (tryModCrop != null) {harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropRiceHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water));} // These only grow on water in 1.7
		tryModCrop = Block.getBlockFromName(ModObjects.cropRutabegaHC); if (tryModCrop != null) {harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropRyeHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropScallionHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropSeaweedHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water));} // These only grow on water in 1.7
		tryModCrop = Block.getBlockFromName(ModObjects.cropSesameseedHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropSoybeanHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropSpiceleafHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropSpinachHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropStrawberryHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropSweetpotatoHC); if (tryModCrop != null) {harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropTealeafHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropTomatoHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropTurnipHC); if (tryModCrop != null) {harvestcraftCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropWaterchestnutHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water));} // These only grow on water in 1.7
		tryModCrop = Block.getBlockFromName(ModObjects.cropWhitemushroomHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropWintersquashHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropZucchiniHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		// Unique to 1.12
		tryModCrop = Block.getBlockFromName(ModObjects.cropAgaveHC); if (tryModCrop != null) {harvestcraftCrops_desert.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropAmaranthHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropArrowrootHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropCassavaHC); if (tryModCrop != null) {harvestcraftCrops_desert.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropChickpeaHC); if (tryModCrop != null) {harvestcraftCrops_desert.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropElderberryHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropFlaxHC); if (tryModCrop != null) {harvestcraftCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropGigapickleHC); if (tryModCrop != null) {}
		tryModCrop = Block.getBlockFromName(ModObjects.cropGreengrapeHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropHuckleberryHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropJicamaHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropJuniperHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropJuteHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropKaleHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropKenafHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropKohlrabiHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropLentilHC); if (tryModCrop != null) {harvestcraftCrops_desert.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropMilletHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropMulberryHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropQuinoaHC); if (tryModCrop != null) {harvestcraftCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropSisalHC); if (tryModCrop != null) {harvestcraftCrops_desert.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropTaroHC); if (tryModCrop != null) {harvestcraftCrops_jungle.add(new CropAndSoilBlockstates(tryModCrop)); harvestcraftCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
		tryModCrop = Block.getBlockFromName(ModObjects.cropTomatilloHC); if (tryModCrop != null) {harvestcraftCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop));}
        
		// Add Witchery crops
		tryModCrop = Block.getBlockFromName(ModObjects.cropArtichoke_Wi); if (tryModCrop != null) {witcheryCrops_plains.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water)); witcheryCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water)); witcheryCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop, Blocks.water));}
        tryModCrop = Block.getBlockFromName(ModObjects.cropBelladonna_Wi); if (tryModCrop != null) {witcheryCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); witcheryCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); witcheryCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
        tryModCrop = Block.getBlockFromName(ModObjects.cropGarlic_Wi); if (tryModCrop != null) {witcheryCrops_swamp.add(new CropAndSoilBlockstates(tryModCrop)); witcheryCrops_grove.add(new CropAndSoilBlockstates(tryModCrop));}
        tryModCrop = Block.getBlockFromName(ModObjects.cropSnowbell_Wi); if (tryModCrop != null) {witcheryCrops_snowy.add(new CropAndSoilBlockstates(tryModCrop));}
        tryModCrop = Block.getBlockFromName(ModObjects.cropWolfsbane_Wi); if (tryModCrop != null) {witcheryCrops_plains.add(new CropAndSoilBlockstates(tryModCrop)); witcheryCrops_taiga.add(new CropAndSoilBlockstates(tryModCrop)); witcheryCrops_savanna.add(new CropAndSoilBlockstates(tryModCrop));}
		
		
        if (GeneralConfig.debugMessages)
        {
            Map<String, ArrayList<Block>> cropMap = new LinkedHashMap<String, ArrayList<Block>>();

            cropMap.put("Chococraft", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : chocoCraftCrops) add(cwsb.getCropBlock());}});
            cropMap.put("Dragon Quest Respect Mod", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : dragonQuestCrops) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Plains", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_plains) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Desert", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_desert) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Taiga", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_taiga) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Savanna", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_savanna) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Snowy", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_snowy) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Jungle", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_jungle) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Swamp", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_swamp) add(cwsb.getCropBlock());}});
            cropMap.put("Harvestcraft Grove", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : harvestcraftCrops_grove) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Plains", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_plains) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Desert", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_desert) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Taiga", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_taiga) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Savanna", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_savanna) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Snowy", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_snowy) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Jungle", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_jungle) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Swamp", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_swamp) add(cwsb.getCropBlock());}});
            cropMap.put("Witchery Grove", new ArrayList<Block>() {{for (CropAndSoilBlockstates cwsb : witcheryCrops_grove) add(cwsb.getCropBlock());}});
            
            for (String registeredCropSet : cropMap.keySet())
            {
                LogHelper.info("Registered " + registeredCropSet + " crops:");
                if (cropMap.get(registeredCropSet).size() > 0)
                {
                    for (Block block : cropMap.get(registeredCropSet)) {LogHelper.info("   " + block);}
                }
                else
                {
                    LogHelper.info("    (None)");
                }
            }
        }
	}
	
	
	public static enum CropType {
		MINECRAFT, CHOCOCRAFT, DRAGONQUEST, HARVESTCRAFT, WITCHERY
	}
		
	
	/**
	 * New crop selector, so that crops can be picked on a per-tile basis
	 */
	public static CropAndSoilBlockstates chooseRandomCrop(FunctionsVN.VillageType villageType, int growthMeta, Random random)
	{
		// First, determine what fraction of crops should be vanilla.
		float chocoCraftWeighting = chocoCraftCrops.size() > 0 ? GeneralConfig.chococraftCropFarmRate : 0;
		float dragonQuestWeighting = dragonQuestCrops.size() > 0 ? GeneralConfig.dragonQuestCropFarmRate : 0;
		float harvestcraftWeighting = harvestcraftCrops_plains.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
        float witcheryWeighting = witcheryCrops_plains.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
		switch (villageType)
		{
		case DESERT:
		    harvestcraftWeighting = harvestcraftCrops_desert.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
		    witcheryWeighting = witcheryCrops_desert.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
		case TAIGA:
		    harvestcraftWeighting = harvestcraftCrops_taiga.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
		    witcheryWeighting = witcheryCrops_taiga.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
		case SAVANNA:
		    harvestcraftWeighting = harvestcraftCrops_savanna.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
		    witcheryWeighting = witcheryCrops_savanna.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
		case SNOWY:
		    harvestcraftWeighting = harvestcraftCrops_snowy.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
		    witcheryWeighting = witcheryCrops_snowy.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
		case JUNGLE:
		    harvestcraftWeighting = harvestcraftCrops_jungle.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
		    witcheryWeighting = witcheryCrops_jungle.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
		case SWAMP:
		    harvestcraftWeighting = harvestcraftCrops_swamp.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
		    witcheryWeighting = witcheryCrops_swamp.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
        case GROVE:
            harvestcraftWeighting = harvestcraftCrops_grove.size() > 0 ? GeneralConfig.harvestcraftCropFarmRate : 0;
            witcheryWeighting = witcheryCrops_grove.size() > 0 ? GeneralConfig.witcheryCropFarmRate : 0;
            break;
		}
		float vanillaWeighting = Math.max(1 - (chocoCraftWeighting + dragonQuestWeighting + harvestcraftWeighting + witcheryWeighting), 0);
		
		// Then, choose which mod you're selecting the crop from
		CropType cropType = (CropType) FunctionsVN.weightedRandom(
				new CropType[] {CropType.MINECRAFT, CropType.CHOCOCRAFT, CropType.DRAGONQUEST, CropType.HARVESTCRAFT, CropType.WITCHERY},
				new double[] {vanillaWeighting, chocoCraftWeighting, dragonQuestWeighting, harvestcraftWeighting, witcheryWeighting},
				random);
		
		// Finally, actually select the crop and export it
		switch (cropType)
		{
		case MINECRAFT:
			// Pick vanilla crop based on biome type
			Block vanillaCrop = Blocks.wheat;
			switch (villageType)
			{
			case PLAINS:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.carrots, Blocks.potatoes, tryBeetroot==null ? Blocks.wheat : tryBeetroot},
						new double[] {0.4, 0.3, 0.2, tryBeetroot==null ? 0 : 0.1},
						random);
				break;
			
			case DESERT:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.melon_stem, tryBeetroot==null ? Blocks.wheat : tryBeetroot},
						new double[] {0.7, 0.1, tryBeetroot==null ? 0 : 0.2},
						random);
				break;
			
			case TAIGA:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.pumpkin_stem, Blocks.potatoes},
						new double[] {0.5, 0.3, 0.2},
						random);
				break;
			
			case SAVANNA:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.melon_stem},
						new double[] {0.9, 0.1},
						random);
				break;
			
			case SNOWY:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.carrots, Blocks.potatoes},
						new double[] {0.1, 0.1, 0.8},
						random);
				break;
			
			case JUNGLE:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.melon_stem},
						new double[] {0.9, 0.1},
						random);
				break;
			
			case SWAMP:
				vanillaCrop = (Block) FunctionsVN.weightedRandom(
						new Block[] {Blocks.wheat, Blocks.pumpkin_stem},
						new double[] {0.7, 0.3},
						random);
				break;
            
            case GROVE:
                vanillaCrop = (Block) FunctionsVN.weightedRandom(
                        new Block[] {Blocks.wheat, Blocks.carrots},
                        new double[] {0.6, 0.4},
                        random);
                break;
			}
			return new CropAndSoilBlockstates(vanillaCrop, growthMeta);
		
		case CHOCOCRAFT:
			return new CropAndSoilBlockstates(chocoCraftCrops.get(random.nextInt(chocoCraftCrops.size())), growthMeta, 5, random);
		
		case DRAGONQUEST:
			return new CropAndSoilBlockstates(dragonQuestCrops.get(random.nextInt(dragonQuestCrops.size())), growthMeta);
		
		case HARVESTCRAFT:
			switch (villageType) {
			case PLAINS:  return new CropAndSoilBlockstates(harvestcraftCrops_plains.get(random.nextInt(harvestcraftCrops_plains.size())), growthMeta);
			case DESERT:  return new CropAndSoilBlockstates(harvestcraftCrops_desert.get(random.nextInt(harvestcraftCrops_desert.size())), growthMeta);
			case TAIGA:   return new CropAndSoilBlockstates(harvestcraftCrops_taiga.get(random.nextInt(harvestcraftCrops_taiga.size())), growthMeta);
			case SAVANNA: return new CropAndSoilBlockstates(harvestcraftCrops_savanna.get(random.nextInt(harvestcraftCrops_savanna.size())), growthMeta);
			case SNOWY:   return new CropAndSoilBlockstates(harvestcraftCrops_snowy.get(random.nextInt(harvestcraftCrops_snowy.size())), growthMeta);
			case JUNGLE:  return new CropAndSoilBlockstates(harvestcraftCrops_jungle.get(random.nextInt(harvestcraftCrops_jungle.size())), growthMeta);
			case SWAMP:   return new CropAndSoilBlockstates(harvestcraftCrops_swamp.get(random.nextInt(harvestcraftCrops_swamp.size())), growthMeta);
            case GROVE:   return new CropAndSoilBlockstates(harvestcraftCrops_grove.get(random.nextInt(harvestcraftCrops_grove.size())), growthMeta);
			}
	        
        case WITCHERY:
            switch (villageType) {
            case PLAINS:  return new CropAndSoilBlockstates(witcheryCrops_plains.get(random.nextInt(witcheryCrops_plains.size())), growthMeta);
            case DESERT:  return new CropAndSoilBlockstates(witcheryCrops_desert.get(random.nextInt(witcheryCrops_desert.size())), growthMeta);
            case TAIGA:   return new CropAndSoilBlockstates(witcheryCrops_taiga.get(random.nextInt(witcheryCrops_taiga.size())), growthMeta);
            case SAVANNA: return new CropAndSoilBlockstates(witcheryCrops_savanna.get(random.nextInt(witcheryCrops_savanna.size())), growthMeta);
            case SNOWY:   return new CropAndSoilBlockstates(witcheryCrops_snowy.get(random.nextInt(witcheryCrops_snowy.size())), growthMeta);
            case JUNGLE:  return new CropAndSoilBlockstates(witcheryCrops_jungle.get(random.nextInt(witcheryCrops_jungle.size())), growthMeta);
            case SWAMP:   return new CropAndSoilBlockstates(witcheryCrops_swamp.get(random.nextInt(witcheryCrops_swamp.size())), growthMeta);
            case GROVE:   return new CropAndSoilBlockstates(witcheryCrops_grove.get(random.nextInt(witcheryCrops_grove.size())), growthMeta);
            }
		}
		
		// If all else fails, return good old reliable wheat
		return new CropAndSoilBlockstates(new CropAndSoilBlockstates(Blocks.wheat), growthMeta);
	}
	
	
	/**
	 * Pick a random decor component based off of village type
	 * The decor will be randomly selected based on the village type, except you can specify whether to allow troughs for Taiga types
	 */
	public static ArrayList<BlueprintData> getRandomDecorBlueprint(VillageType villageType, MaterialType materialType, boolean disallowModSubs, BiomeGenBase biome, int horizIndex, Random random, boolean allowPiles, boolean allowTaigaTroughs)
	{
		// Last-second null check and default assignment so that the switch doesn't fail
		if (villageType==null) {villageType=VillageType.PLAINS;}
		if (materialType==null) {materialType=MaterialType.OAK;}
		if (biome==null) {biome=BiomeGenBase.getBiome(1);}
		
		switch (villageType)
		{
		default:
		case PLAINS:
			return PlainsStructures.getRandomPlainsDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
		case DESERT:
			return DesertStructures.getRandomDesertDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
		case TAIGA:
			return TaigaStructures.getRandomTaigaDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles, allowTaigaTroughs);
		case SAVANNA:
			return SavannaStructures.getRandomSavannaDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
		case SNOWY:
			return SnowyStructures.getRandomSnowyDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
		case JUNGLE:
			return JungleStructures.getRandomJungleDecorBlueprint(villageType, materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
		case SWAMP:
			return SwampStructures.getRandomSwampDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
        case GROVE:
            return GroveStructures.getRandomGroveDecorBlueprint(materialType, disallowModSubs, biome, horizIndex, random, allowPiles);
		}
	}
	
	
	/**
	 * Deletes EntityItems within a given structure bounding box
	 */
	public static void cleanEntityItems(World world, StructureBoundingBox boundingBox)
	{
		// selectEntitiesWithinAABB is an AABB method
		AxisAlignedBB aabb = AxisAlignedBB.getBoundingBox(
				// Modified to center onto front of house
				boundingBox.minX, boundingBox.minY, boundingBox.minZ,
				boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ).expand(3, 8, 3);
        
        List<EntityItem> list = world.selectEntitiesWithinAABB(EntityItem.class, aabb, null);
        
		if (!list.isEmpty())
        {
			Iterator iterator = list.iterator();
					
			while (iterator.hasNext())
			{
				EntityItem entityitem = (EntityItem) iterator.next();
				entityitem.setDead();
			}
			
			if (GeneralConfig.debugMessages) {LogHelper.info("Cleaned "+list.size()+" Entity items within " + aabb.toString());}
        }
	}
	
	
    /**
     * Used to generate flower pots with contents that are tougher to access than just meta data alone
     */
    public static boolean generateStructureFlowerPot(World world, StructureBoundingBox box, Random random, int x, int y, int z, Block block, int meta)
    {
        if (box.isVecInside(x, y, z) && world.getBlock(x, y, z) != Blocks.flower_pot)
        {
            world.setBlock(x, y, z, Blocks.flower_pot, 0, 2);
            
            // This is here just in case a flower pot can't be placed at the given position
            TileEntityFlowerPot tileentityflowerpot = (TileEntityFlowerPot)world.getTileEntity(x, y, z);
            
            if (tileentityflowerpot != null)
            {
                if (!isNotPlaceableIntoPot(block, meta))
                {
                    return false;
                }
                else
                {
                	// Sets the flower pot's item and meta
                    tileentityflowerpot.func_145964_a(Item.getItemFromBlock(block), meta);
                    
                    tileentityflowerpot.markDirty();

                    if (!world.setBlockMetadataWithNotify(x, y, z, (new ItemStack(block)).getItemDamage(), 2))
                    {
                    	world.markBlockForUpdate(x, y, z);
                    }
                    
                    return true;
                }
            }
            return true;
        }
        else
        {
            return false;
        }
    }
    
	
    /**
     * Returns "true" if the block is not something that can be placed into a flower pot.
     */
    private static boolean isNotPlaceableIntoPot(Block block, int meta)
    {
    	Block flowerModded = null;
    	
    	// If the block is a modded flower, return "false"
//    	for (String modFlower : new String[]{
//    			ModObjects.flowerUTD,
//    			ModObjects.flowerCornflowerEF,
//    			ModObjects.flowerLilyOfTheValleyEF,
//    	})
//    	{
//    		flowerModded = Block.getBlockFromName(modFlower);
//    		if (flowerModded!=null && block==flowerModded) {return false;}
//    	}
    	
        return     block != Blocks.yellow_flower
        		&& block != Blocks.red_flower
        		&& block != Blocks.cactus
        		&& block != Blocks.brown_mushroom
        		&& block != Blocks.red_mushroom
        		&& block != Blocks.sapling
        		&& block != Blocks.deadbush ? block == Blocks.tallgrass && meta == 2 : true;
    }
}
