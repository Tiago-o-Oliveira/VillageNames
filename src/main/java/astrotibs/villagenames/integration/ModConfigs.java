package astrotibs.villagenames.integration;

import java.io.File;

import astrotibs.villagenames.VillageNames;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.Configuration;

public class ModConfigs
{
	// === Growthcraft === //

	public static Configuration growthcraft_cellar_config;
	public static Configuration growthcraft_bees_config;
	public static int growthcraftBrewerID = -1;
	public static int growthcraftApiariastID = -1;

	public static void loadGrowthcraftBeesConfigs()
	{
		if (!VillageNames.growthcraftBeesLoaded) {return;}
		
		growthcraftApiariastID = growthcraft_bees_config.getInt("Apiarist ID", "villager", 7766, 5, Integer.MAX_VALUE, Reference.EMPTYSTRING);
	}
	public static void loadGrowthcraftCellarConfigs()
	{
		if (!VillageNames.growthcraftCellarLoaded) {return;}
		
		growthcraftBrewerID = growthcraft_cellar_config.getInt("Brewer ID", "villager", 6677, 5, Integer.MAX_VALUE, Reference.EMPTYSTRING);
	}
	
	// === Immersive Engineering === //
	
	public static Configuration immersiveengineering_config;
	public static int immersiveengineeringEngineerID = -1;

	public static void loadImmersiveEngineeringConfigs()
	{
		if (!VillageNames.immersiveEngineeringLoaded) {return;}
		
		immersiveengineeringEngineerID = immersiveengineering_config.getInt("Villager ID: Engineer", Configuration.CATEGORY_GENERAL, 512, 5, Integer.MAX_VALUE, Reference.EMPTYSTRING);
	}
	
	
	// === Thaumcraft === //
	
	public static Configuration thaumcraft_config;
	public static int thaumcraftWizardID = -1;
	public static int thaumcraftBankerID = -1;
	
	public static void loadThaumcraftConfigs()
	{
		if (!VillageNames.thaumcraftLoaded) {return;}
		
		thaumcraftWizardID = thaumcraft_config.getInt("thaumcraft_villager_id", Configuration.CATEGORY_GENERAL, 190, 5, Integer.MAX_VALUE, Reference.EMPTYSTRING);
		thaumcraftBankerID = thaumcraft_config.getInt("thaumcraft_banker_id", Configuration.CATEGORY_GENERAL, 191, 5, Integer.MAX_VALUE, Reference.EMPTYSTRING);
	}
	
	
	// === Witchery === //
	
	public static Configuration witchery_config;
	public static int witcheryApothecaryID = -1;
	public static String[] witcheryTownBooks;
	
	public static void loadWitcheryConfigs()
	{
		if (!VillageNames.witcheryLoaded) {return;}
		
		witcheryApothecaryID = witchery_config.getInt("ApothecaryVillagerID", Configuration.CATEGORY_GENERAL, 2435, 5, Integer.MAX_VALUE, Reference.EMPTYSTRING);
		witcheryTownBooks = witchery_config.getStringList("TownBookshopAllowedBooks", Reference.CATEGORY_VILLAGER_PROFESSIONS, new String[]{
				"book",
				"witchery:ingredient,46",
				"witchery:ingredient,47",
				"witchery:ingredient,48",
				"witchery:ingredient,49",
				"witchery:ingredient,81",
				"witchery:ingredient,106",
				"witchery:ingredient,107",
				"witchery:ingredient,127",
				"witchery:bookbiomes2",
				"witchery:cauldronbook",
				"Thaumcraft:ItemThaumonomicon",
				"TConstruct:manualBook",
				"TConstruct:manualBook,1",
				"TConstruct:manualBook,2",
				"TConstruct:manualBook,3"
	    		}, Reference.EMPTYSTRING);
	}
	
	
	// === Initialize and subscribe mod configs === //
	
	public static void init(File configDirectory)
	{
		if (growthcraft_bees_config == null)
		{
			File file = new File(configDirectory, "growthcraft" + File.separator + "bees.conf");
			if (Loader.isModLoaded(ModObjects.DOM_GROWTHCRAFT_BEES) && file.exists())
			{
				growthcraft_bees_config = new Configuration(file);
				loadGrowthcraftBeesConfigs();
			}
		}
		if (growthcraft_cellar_config == null)
		{
			File file = new File(configDirectory, "growthcraft" + File.separator + "cellar.conf");
			if (Loader.isModLoaded(ModObjects.DOM_GROWTHCRAFT_CELLAR) && file.exists())
			{
				growthcraft_cellar_config = new Configuration(file);
				loadGrowthcraftCellarConfigs();
			}
		}
		
		if (immersiveengineering_config == null)
		{
			File file = new File(configDirectory, "ImmersiveEngineering.cfg");
			if (Loader.isModLoaded(ModObjects.DOM_IMMERSIVEENGINEERING) && file.exists())
			{
				immersiveengineering_config = new Configuration(file);
				loadImmersiveEngineeringConfigs();
			}
		}
		
		if (thaumcraft_config == null)
		{
			File file = new File(configDirectory, "Thaumcraft.cfg");
			if (Loader.isModLoaded(ModObjects.DOM_THAUMCRAFT) && file.exists())
			{
				thaumcraft_config = new Configuration(file);
				loadThaumcraftConfigs();
			}
		}
		
		if (witchery_config == null)
		{
			File file = new File(configDirectory, "witchery.cfg");
			if (Loader.isModLoaded(ModObjects.MOD_KEY_WITCHERY) && file.exists())
			{
				witchery_config = new Configuration(file);
				loadWitcheryConfigs();
			}
		}
	}
	
	@SubscribeEvent
	public void onConfigurationChangedEvent(ConfigChangedEvent.OnConfigChangedEvent event)
	{
		if (event.modID.equalsIgnoreCase(ModObjects.DOM_GROWTHCRAFT_BEES)) {ModConfigs.loadGrowthcraftBeesConfigs();}
		if (event.modID.equalsIgnoreCase(ModObjects.DOM_GROWTHCRAFT_CELLAR)) {ModConfigs.loadGrowthcraftCellarConfigs();}
		if (event.modID.equalsIgnoreCase(ModObjects.DOM_IMMERSIVEENGINEERING)) {ModConfigs.loadImmersiveEngineeringConfigs();}
		if (event.modID.equalsIgnoreCase(ModObjects.DOM_THAUMCRAFT)) {ModConfigs.loadThaumcraftConfigs();}
		if (event.modID.equalsIgnoreCase(ModObjects.MOD_KEY_WITCHERY)) {ModConfigs.loadWitcheryConfigs();}
	}
}
