package astrotibs.villagenames.config.village;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

import astrotibs.villagenames.config.ConfigurationVN;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;

public class ModComponentConfigHandler
{
	public static ConfigurationVN config;
	
	public static final String
	VN_BUILDING_CLASSPATH_STUB = "astrotibs.villagenames.village.modstructures.",

	DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB = "DragonQuestRespectMod",
	GROWTHCRAFT_BUILDING_STUB = "Growthcraft",
	IMMERSIVE_ENGINEERING_BUILDING_STUB = "ImmersiveEngineering",
	IMMERSIVE_ENGINEERING_MOD_NAME = "Immersive Engineering",
	RATS_BUILDING_STUB = "Rats",
	THAUMCRAFT_BUILDING_STUB = "Thaumcraft",
	WITCHERY_BUILDING_STUB = "Witchery",
	
	PLAINS_BUILDING_STUB =  "$Plains",
    DESERT_BUILDING_STUB =  "$Desert",
    TAIGA_BUILDING_STUB =   "$Taiga",
    SAVANNA_BUILDING_STUB = "$Savanna",
    SNOWY_BUILDING_STUB =   "$Snowy",
    JUNGLE_BUILDING_STUB =  "$Jungle",
    SWAMP_BUILDING_STUB =   "$Swamp",
    GROVE_BUILDING_STUB =   "$Grove",
    
    SPAWN_STATS = "Spawn stats: ",
    ALWAYS_ALLOW = "Always allow ",
    SPAWN_ = "Spawn ",
    s = "s",
    WITHOUT_HAVING_ = " without having ",
    INSTALLED = " installed",
    DISALLOW_ORIGINAL = "Disallow original ",
    DISALLOW_ORIGINAL_VERSION = "Disallow the original version of ",
    FROM_SPAWNING = " from spawning",
    NEWLINE_ORIGINAL_MOD_SPAWN_STATS = "\nOriginal mod spawn stats, if you want to match the original spawning rate: ",
	NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS = "\nOriginal mod spawn stats for village sizes above 3: "
	;
	
	public static HashSet<String> disallowedModComponents = new HashSet<String>();
	
	// DragonQuest Respect Mod
	public static boolean dragonQuestRespectModAlwaysAllowMiniMedalWell;
	public static float dragonQuestRespectModMiniMedalWellChanceAsTownCenter;
	public static float dragonQuestRespectModMiniMedalWellChanceForKing;
	
	public static boolean dragonQuestRespectModAlwaysAllowArmory;
	public static String dragonQuestRespectModPlainsArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModPlainsArmoryStats_vals;
	public static String dragonQuestRespectModDesertArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModDesertArmoryStats_vals;
	public static String dragonQuestRespectModTaigaArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModTaigaArmoryStats_vals;
	public static String dragonQuestRespectModSavannaArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModSavannaArmoryStats_vals;
	public static String dragonQuestRespectModSnowyArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModSnowyArmoryStats_vals;
	public static String dragonQuestRespectModJungleArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModJungleArmoryStats_vals;
	public static String dragonQuestRespectModSwampArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModSwampArmoryStats_vals;
    public static String dragonQuestRespectModGroveArmoryStats_string; public static ArrayList<Double> dragonQuestRespectModGroveArmoryStats_vals;
	
	public static boolean dragonQuestRespectModAlwaysAllowBank;
	public static String dragonQuestRespectModPlainsBankStats_string; public static ArrayList<Double> dragonQuestRespectModPlainsBankStats_vals;
	public static String dragonQuestRespectModDesertBankStats_string; public static ArrayList<Double> dragonQuestRespectModDesertBankStats_vals;
	public static String dragonQuestRespectModTaigaBankStats_string; public static ArrayList<Double> dragonQuestRespectModTaigaBankStats_vals;
	public static String dragonQuestRespectModSavannaBankStats_string; public static ArrayList<Double> dragonQuestRespectModSavannaBankStats_vals;
	public static String dragonQuestRespectModSnowyBankStats_string; public static ArrayList<Double> dragonQuestRespectModSnowyBankStats_vals;
	public static String dragonQuestRespectModJungleBankStats_string; public static ArrayList<Double> dragonQuestRespectModJungleBankStats_vals;
	public static String dragonQuestRespectModSwampBankStats_string; public static ArrayList<Double> dragonQuestRespectModSwampBankStats_vals;
	public static String dragonQuestRespectModGroveBankStats_string; public static ArrayList<Double> dragonQuestRespectModGroveBankStats_vals;
	
	public static boolean dragonQuestRespectModAlwaysAllowInn;
	public static String dragonQuestRespectModPlainsInnStats_string; public static ArrayList<Double> dragonQuestRespectModPlainsInnStats_vals;
	public static String dragonQuestRespectModDesertInnStats_string; public static ArrayList<Double> dragonQuestRespectModDesertInnStats_vals;
	public static String dragonQuestRespectModTaigaInnStats_string; public static ArrayList<Double> dragonQuestRespectModTaigaInnStats_vals;
	public static String dragonQuestRespectModSavannaInnStats_string; public static ArrayList<Double> dragonQuestRespectModSavannaInnStats_vals;
	public static String dragonQuestRespectModSnowyInnStats_string; public static ArrayList<Double> dragonQuestRespectModSnowyInnStats_vals;
	public static String dragonQuestRespectModJungleInnStats_string; public static ArrayList<Double> dragonQuestRespectModJungleInnStats_vals;
    public static String dragonQuestRespectModSwampInnStats_string; public static ArrayList<Double> dragonQuestRespectModSwampInnStats_vals;
    public static String dragonQuestRespectModGroveInnStats_string; public static ArrayList<Double> dragonQuestRespectModGroveInnStats_vals;

	public static boolean dragonQuestRespectModAlwaysAllowPawnShop;
	public static String dragonQuestRespectModPlainsPawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModPlainsPawnShopStats_vals;
	public static String dragonQuestRespectModDesertPawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModDesertPawnShopStats_vals;
	public static String dragonQuestRespectModTaigaPawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModTaigaPawnShopStats_vals;
	public static String dragonQuestRespectModSavannaPawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModSavannaPawnShopStats_vals;
	public static String dragonQuestRespectModSnowyPawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModSnowyPawnShopStats_vals;
	public static String dragonQuestRespectModJunglePawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModJunglePawnShopStats_vals;
	public static String dragonQuestRespectModSwampPawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModSwampPawnShopStats_vals;
	public static String dragonQuestRespectModGrovePawnShopStats_string; public static ArrayList<Double> dragonQuestRespectModGrovePawnShopStats_vals;
	
	// Growthcraft
	public static boolean growthcraftAlwaysAllowApiary;
	public static String growthcraftPlainsApiaryStats_string; public static ArrayList<Double> growthcraftPlainsApiaryStats_vals;
	public static String growthcraftDesertApiaryStats_string; public static ArrayList<Double> growthcraftDesertApiaryStats_vals;
	public static String growthcraftTaigaApiaryStats_string; public static ArrayList<Double> growthcraftTaigaApiaryStats_vals;
	public static String growthcraftSavannaApiaryStats_string; public static ArrayList<Double> growthcraftSavannaApiaryStats_vals;
	public static String growthcraftSnowyApiaryStats_string; public static ArrayList<Double> growthcraftSnowyApiaryStats_vals;
	public static String growthcraftJungleApiaryStats_string; public static ArrayList<Double> growthcraftJungleApiaryStats_vals;
	public static String growthcraftSwampApiaryStats_string; public static ArrayList<Double> growthcraftSwampApiaryStats_vals;
	public static String growthcraftGroveApiaryStats_string; public static ArrayList<Double> growthcraftGroveApiaryStats_vals;

	public static boolean growthcraftAlwaysAllowGrapeVineyard;
	public static String growthcraftPlainsGrapeVineyardStats_string; public static ArrayList<Double> growthcraftPlainsGrapeVineyardStats_vals;
	public static String growthcraftDesertGrapeVineyardStats_string; public static ArrayList<Double> growthcraftDesertGrapeVineyardStats_vals;
	public static String growthcraftTaigaGrapeVineyardStats_string; public static ArrayList<Double> growthcraftTaigaGrapeVineyardStats_vals;
	public static String growthcraftSavannaGrapeVineyardStats_string; public static ArrayList<Double> growthcraftSavannaGrapeVineyardStats_vals;
	public static String growthcraftSnowyGrapeVineyardStats_string; public static ArrayList<Double> growthcraftSnowyGrapeVineyardStats_vals;
	public static String growthcraftJungleGrapeVineyardStats_string; public static ArrayList<Double> growthcraftJungleGrapeVineyardStats_vals;
	public static String growthcraftSwampGrapeVineyardStats_string; public static ArrayList<Double> growthcraftSwampGrapeVineyardStats_vals;

	public static boolean growthcraftAlwaysAllowHopVineyard;
	public static String growthcraftPlainsHopVineyardStats_string; public static ArrayList<Double> growthcraftPlainsHopVineyardStats_vals;
	public static String growthcraftDesertHopVineyardStats_string; public static ArrayList<Double> growthcraftDesertHopVineyardStats_vals;
	public static String growthcraftTaigaHopVineyardStats_string; public static ArrayList<Double> growthcraftTaigaHopVineyardStats_vals;
	public static String growthcraftSavannaHopVineyardStats_string; public static ArrayList<Double> growthcraftSavannaHopVineyardStats_vals;
	public static String growthcraftSnowyHopVineyardStats_string; public static ArrayList<Double> growthcraftSnowyHopVineyardStats_vals;
	public static String growthcraftJungleHopVineyardStats_string; public static ArrayList<Double> growthcraftJungleHopVineyardStats_vals;
	public static String growthcraftSwampHopVineyardStats_string; public static ArrayList<Double> growthcraftSwampHopVineyardStats_vals;
	
	public static boolean growthcraftAlwaysAllowRiceField;
	public static String growthcraftPlainsRiceFieldStats_string; public static ArrayList<Double> growthcraftPlainsRiceFieldStats_vals;
	public static String growthcraftDesertRiceFieldStats_string; public static ArrayList<Double> growthcraftDesertRiceFieldStats_vals;
	public static String growthcraftTaigaRiceFieldStats_string; public static ArrayList<Double> growthcraftTaigaRiceFieldStats_vals;
	public static String growthcraftSavannaRiceFieldStats_string; public static ArrayList<Double> growthcraftSavannaRiceFieldStats_vals;
	public static String growthcraftSnowyRiceFieldStats_string; public static ArrayList<Double> growthcraftSnowyRiceFieldStats_vals;
	public static String growthcraftJungleRiceFieldStats_string; public static ArrayList<Double> growthcraftJungleRiceFieldStats_vals;
	public static String growthcraftSwampRiceFieldStats_string; public static ArrayList<Double> growthcraftSwampRiceFieldStats_vals;
	public static String growthcraftGroveRiceFieldStats_string; public static ArrayList<Double> growthcraftGroveRiceFieldStats_vals;
	
	public static boolean growthcraftAlwaysAllowTavern;
	public static String growthcraftPlainsTavernStats_string; public static ArrayList<Double> growthcraftPlainsTavernStats_vals;
	public static String growthcraftDesertTavernStats_string; public static ArrayList<Double> growthcraftDesertTavernStats_vals;
	public static String growthcraftTaigaTavernStats_string; public static ArrayList<Double> growthcraftTaigaTavernStats_vals;
	public static String growthcraftSavannaTavernStats_string; public static ArrayList<Double> growthcraftSavannaTavernStats_vals;
	public static String growthcraftSnowyTavernStats_string; public static ArrayList<Double> growthcraftSnowyTavernStats_vals;
	public static String growthcraftJungleTavernStats_string; public static ArrayList<Double> growthcraftJungleTavernStats_vals;
	public static String growthcraftSwampTavernStats_string; public static ArrayList<Double> growthcraftSwampTavernStats_vals;
	public static String growthcraftGroveTavernStats_string; public static ArrayList<Double> growthcraftGroveTavernStats_vals;
	
	
	// Immersive Engineering
	public static boolean immersiveEngineeringAlwaysAllowEngineersHouse;
	public static String immersiveEngineeringPlainsEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringPlainsEngineersHouseStats_vals;
	public static String immersiveEngineeringDesertEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringDesertEngineersHouseStats_vals;
	public static String immersiveEngineeringTaigaEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringTaigaEngineersHouseStats_vals;
	public static String immersiveEngineeringSavannaEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringSavannaEngineersHouseStats_vals;
	public static String immersiveEngineeringSnowyEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringSnowyEngineersHouseStats_vals;
	public static String immersiveEngineeringJungleEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringJungleEngineersHouseStats_vals;
	public static String immersiveEngineeringSwampEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringSwampEngineersHouseStats_vals;
	public static String immersiveEngineeringGroveEngineersHouseStats_string; public static ArrayList<Double> immersiveEngineeringGroveEngineersHouseStats_vals;
	
	
	// Rats
	public static boolean ratsAlwaysAllowPlagueDoctorHouse;
	public static String ratsPlainsPlagueDoctorHouseStats_string; public static ArrayList<Double> ratsPlainsPlagueDoctorHouseStats_vals;
	public static String ratsDesertPlagueDoctorHouseStats_string; public static ArrayList<Double> ratsDesertPlagueDoctorHouseStats_vals;
	public static String ratsTaigaPlagueDoctorHouseStats_string; public static ArrayList<Double> ratsTaigaPlagueDoctorHouseStats_vals;
	public static String ratsSavannaPlagueDoctorHouseStats_string; public static ArrayList<Double> ratsSavannaPlagueDoctorHouseStats_vals;
	public static String ratsSnowyPlagueDoctorHouseStats_string; public static ArrayList<Double> ratsSnowyPlagueDoctorHouseStats_vals;
	public static String ratsJunglePlagueDoctorHouseStats_string; public static ArrayList<Double> ratsJunglePlagueDoctorHouseStats_vals;
	public static String ratsSwampPlagueDoctorHouseStats_string; public static ArrayList<Double> ratsSwampPlagueDoctorHouseStats_vals;
	public static String ratsGrovePlagueDoctorHouseStats_string; public static ArrayList<Double> ratsGrovePlagueDoctorHouseStats_vals;
	
	
	// Thaumcraft
	public static boolean thaumcraftAlwaysAllowWizardTower;
	public static String thaumcraftPlainsWizardTowerStats_string; public static ArrayList<Double> thaumcraftPlainsWizardTowerStats_vals;
	public static String thaumcraftDesertWizardTowerStats_string; public static ArrayList<Double> thaumcraftDesertWizardTowerStats_vals;
	public static String thaumcraftTaigaWizardTowerStats_string; public static ArrayList<Double> thaumcraftTaigaWizardTowerStats_vals;
	public static String thaumcraftSavannaWizardTowerStats_string; public static ArrayList<Double> thaumcraftSavannaWizardTowerStats_vals;
	public static String thaumcraftSnowyWizardTowerStats_string; public static ArrayList<Double> thaumcraftSnowyWizardTowerStats_vals;
	public static String thaumcraftJungleWizardTowerStats_string; public static ArrayList<Double> thaumcraftJungleWizardTowerStats_vals;
	public static String thaumcraftSwampWizardTowerStats_string; public static ArrayList<Double> thaumcraftSwampWizardTowerStats_vals;
	public static String thaumcraftGroveWizardTowerStats_string; public static ArrayList<Double> thaumcraftGroveWizardTowerStats_vals;
	
	public static boolean thaumcraftAlwaysAllowBank;
	public static String thaumcraftPlainsBankStats_string; public static ArrayList<Double> thaumcraftPlainsBankStats_vals;
	public static String thaumcraftDesertBankStats_string; public static ArrayList<Double> thaumcraftDesertBankStats_vals;
	public static String thaumcraftTaigaBankStats_string; public static ArrayList<Double> thaumcraftTaigaBankStats_vals;
	public static String thaumcraftSavannaBankStats_string; public static ArrayList<Double> thaumcraftSavannaBankStats_vals;
	public static String thaumcraftSnowyBankStats_string; public static ArrayList<Double> thaumcraftSnowyBankStats_vals;
	public static String thaumcraftJungleBankStats_string; public static ArrayList<Double> thaumcraftJungleBankStats_vals;
	public static String thaumcraftSwampBankStats_string; public static ArrayList<Double> thaumcraftSwampBankStats_vals;
	public static String thaumcraftGroveBankStats_string; public static ArrayList<Double> thaumcraftGroveBankStats_vals;
	
	
	// Witchery
	public static boolean witcheryAlwaysAllowWitchHut;
	public static String witcheryPlainsWitchHutStats_string; public static ArrayList<Double> witcheryPlainsWitchHutStats_vals;
	public static String witcheryDesertWitchHutStats_string; public static ArrayList<Double> witcheryDesertWitchHutStats_vals;
	public static String witcheryTaigaWitchHutStats_string; public static ArrayList<Double> witcheryTaigaWitchHutStats_vals;
	public static String witcherySavannaWitchHutStats_string; public static ArrayList<Double> witcherySavannaWitchHutStats_vals;
	public static String witcherySnowyWitchHutStats_string; public static ArrayList<Double> witcherySnowyWitchHutStats_vals;
	public static String witcheryJungleWitchHutStats_string; public static ArrayList<Double> witcheryJungleWitchHutStats_vals;
	public static String witcherySwampWitchHutStats_string; public static ArrayList<Double> witcherySwampWitchHutStats_vals;
	public static String witcheryGroveWitchHutStats_string; public static ArrayList<Double> witcheryGroveWitchHutStats_vals;
	
	public static boolean witcheryAlwaysAllowApothecary;
	public static String witcheryPlainsApothecaryStats_string; public static ArrayList<Double> witcheryPlainsApothecaryStats_vals;
	public static String witcheryDesertApothecaryStats_string; public static ArrayList<Double> witcheryDesertApothecaryStats_vals;
	public static String witcheryTaigaApothecaryStats_string; public static ArrayList<Double> witcheryTaigaApothecaryStats_vals;
	public static String witcherySavannaApothecaryStats_string; public static ArrayList<Double> witcherySavannaApothecaryStats_vals;
	public static String witcherySnowyApothecaryStats_string; public static ArrayList<Double> witcherySnowyApothecaryStats_vals;
	public static String witcheryJungleApothecaryStats_string; public static ArrayList<Double> witcheryJungleApothecaryStats_vals;
	public static String witcherySwampApothecaryStats_string; public static ArrayList<Double> witcherySwampApothecaryStats_vals;
	public static String witcheryGroveApothecaryStats_string; public static ArrayList<Double> witcheryGroveApothecaryStats_vals;
	
	public static boolean witcheryAlwaysAllowBookShop;
	public static boolean witcherySuppressVampireBook;
	public static String witcheryPlainsBookShopStats_string; public static ArrayList<Double> witcheryPlainsBookShopStats_vals;
	public static String witcheryDesertBookShopStats_string; public static ArrayList<Double> witcheryDesertBookShopStats_vals;
	public static String witcheryTaigaBookShopStats_string; public static ArrayList<Double> witcheryTaigaBookShopStats_vals;
	public static String witcherySavannaBookShopStats_string; public static ArrayList<Double> witcherySavannaBookShopStats_vals;
	public static String witcherySnowyBookShopStats_string; public static ArrayList<Double> witcherySnowyBookShopStats_vals;
	public static String witcheryJungleBookShopStats_string; public static ArrayList<Double> witcheryJungleBookShopStats_vals;
	public static String witcherySwampBookShopStats_string; public static ArrayList<Double> witcherySwampBookShopStats_vals;
	public static String witcheryGroveBookShopStats_string; public static ArrayList<Double> witcheryGroveBookShopStats_vals;

	public static boolean witcheryAlwaysAllowGuardTower;
	public static String witcheryPlainsGuardTowerStats_string; public static ArrayList<Double> witcheryPlainsGuardTowerStats_vals;
	public static String witcheryDesertGuardTowerStats_string; public static ArrayList<Double> witcheryDesertGuardTowerStats_vals;
	public static String witcheryTaigaGuardTowerStats_string; public static ArrayList<Double> witcheryTaigaGuardTowerStats_vals;
	public static String witcherySavannaGuardTowerStats_string; public static ArrayList<Double> witcherySavannaGuardTowerStats_vals;
	public static String witcherySnowyGuardTowerStats_string; public static ArrayList<Double> witcherySnowyGuardTowerStats_vals;
	public static String witcheryJungleGuardTowerStats_string; public static ArrayList<Double> witcheryJungleGuardTowerStats_vals;
    public static String witcherySwampGuardTowerStats_string; public static ArrayList<Double> witcherySwampGuardTowerStats_vals;
    public static String witcheryGroveGuardTowerStats_string; public static ArrayList<Double> witcheryGroveGuardTowerStats_vals;
	
	public static boolean witcheryAlwaysAllowKeep;
	public static String witcheryPlainsKeepStats_string; public static ArrayList<Double> witcheryPlainsKeepStats_vals;
	public static String witcheryDesertKeepStats_string; public static ArrayList<Double> witcheryDesertKeepStats_vals;
	public static String witcheryTaigaKeepStats_string; public static ArrayList<Double> witcheryTaigaKeepStats_vals;
	public static String witcherySavannaKeepStats_string; public static ArrayList<Double> witcherySavannaKeepStats_vals;
	public static String witcherySnowyKeepStats_string; public static ArrayList<Double> witcherySnowyKeepStats_vals;
	public static String witcheryJungleKeepStats_string; public static ArrayList<Double> witcheryJungleKeepStats_vals;
    public static String witcherySwampKeepStats_string; public static ArrayList<Double> witcherySwampKeepStats_vals;
    public static String witcheryGroveKeepStats_string; public static ArrayList<Double> witcheryGroveKeepStats_vals;
	
	
	public static void init(File configFile)
	{
		if (config == null)
		{
			config = new ConfigurationVN(configFile);
			loadConfiguration();
		}
	}
	
	public static void loadConfiguration()
	{
		// Dummy variable used to set all structure frequencies by copying in and modifying village type-based canonical values
		String componentName, generalClassStub, originalModSpawnStats;
		int originalWeight;
		double originalWeightDouble;
		ArrayList<Double> modifiedDefaults;
		String modernModComponentVillageType;

		
		// === DragonQuest Respect Mod === //
		componentName = "Mini Medal Well";
		dragonQuestRespectModMiniMedalWellChanceAsTownCenter = config.getFloat((new StringBuilder()).append(componentName).append(": chance to be town center").toString(),
				Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, 0.25F, 0, 1,
				(new StringBuilder()).append("Probability that the town center will be a Mini Medal Well instead of an ordinary ").append(Reference.MOD_NAME).append(" town center").toString()
				);
		dragonQuestRespectModMiniMedalWellChanceForKing = config.getFloat((new StringBuilder()).append(componentName).append(": chance for Mini Medal King").toString(), 
				Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, 0.5F, 0, 1,
				"Probability that the Mini Medal Well will have a secret chamber with a Mini Medal King. All other times, there will be a chest at the bottom of the well instead."
				);
		
		dragonQuestRespectModAlwaysAllowMiniMedalWell = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(INSTALLED).toString());
		
		componentName = "Armory";
		generalClassStub = "Armory";
		originalModSpawnStats = "18.5, 1, 0, 1, 1";
		originalWeightDouble = Double.parseDouble(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		dragonQuestRespectModAlwaysAllowArmory = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, false, (new StringBuilder()).append(SPAWN_).append("Armories").append(WITHOUT_HAVING_).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append("Armory and Repair Shop").append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("dqr.world.genVillage.ComponentVillageBukiyaHouse");
			disallowedModComponents.add("dqr.world.genVillage.ComponentVillageSyuriyaHouse");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		dragonQuestRespectModPlainsArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModPlainsArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModPlainsArmoryStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		dragonQuestRespectModDesertArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModDesertArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModDesertArmoryStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		dragonQuestRespectModTaigaArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModTaigaArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModTaigaArmoryStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		dragonQuestRespectModSavannaArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSavannaArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSavannaArmoryStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		dragonQuestRespectModSnowyArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSnowyArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSnowyArmoryStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		dragonQuestRespectModJungleArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModJungleArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModJungleArmoryStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		dragonQuestRespectModSwampArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSwampArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSwampArmoryStats_string, modifiedDefaults);
        
        // Grove
        modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeightDouble);
        modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
        StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
        dragonQuestRespectModGroveArmoryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
        dragonQuestRespectModGroveArmoryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModGroveArmoryStats_string, modifiedDefaults);
        
		
		componentName = "Bank";
		generalClassStub = "Bank";
		originalModSpawnStats = "19, 1, 0, 1, 1";
		originalWeightDouble = Double.parseDouble(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		dragonQuestRespectModAlwaysAllowBank = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("dqr.world.genVillage.ComponentVillageBankHouse");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		dragonQuestRespectModPlainsBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModPlainsBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModPlainsBankStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		dragonQuestRespectModDesertBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModDesertBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModDesertBankStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		dragonQuestRespectModTaigaBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModTaigaBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModTaigaBankStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		dragonQuestRespectModSavannaBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSavannaBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSavannaBankStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		dragonQuestRespectModSnowyBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSnowyBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSnowyBankStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		dragonQuestRespectModJungleBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModJungleBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModJungleBankStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		dragonQuestRespectModSwampBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSwampBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSwampBankStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		dragonQuestRespectModGroveBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModGroveBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModGroveBankStats_string, modifiedDefaults);
		
		
		componentName = "Inn";
		generalClassStub = "Inn";
		originalModSpawnStats = "18.5, 1, 0, 1, 1";
		originalWeightDouble = Double.parseDouble(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		dragonQuestRespectModAlwaysAllowInn = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(INSTALLED).toString());
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		dragonQuestRespectModPlainsInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModPlainsInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModPlainsInnStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		dragonQuestRespectModDesertInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModDesertInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModDesertInnStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		dragonQuestRespectModTaigaInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModTaigaInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModTaigaInnStats_string, modifiedDefaults);

		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		dragonQuestRespectModSavannaInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSavannaInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSavannaInnStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		dragonQuestRespectModSnowyInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSnowyInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSnowyInnStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		dragonQuestRespectModJungleInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModJungleInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModJungleInnStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		dragonQuestRespectModSwampInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSwampInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSwampInnStats_string, modifiedDefaults);
        
        // Grove
        modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeightDouble);
        modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
        StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
        dragonQuestRespectModGroveInnStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(VillageGeneratorConfigHandler.NEWLINE).toString());
        dragonQuestRespectModGroveInnStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModGroveInnStats_string, modifiedDefaults);
        
		
		componentName = "Pawn Shop";
		generalClassStub = "PawnShop";
		originalModSpawnStats = "18, 1, 0, 1, 1";
		originalWeightDouble = Double.parseDouble(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		dragonQuestRespectModAlwaysAllowPawnShop = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("dqr.world.genVillage.ComponentVillageKaitoriyaHouse");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		dragonQuestRespectModPlainsPawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModPlainsPawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModPlainsPawnShopStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		dragonQuestRespectModDesertPawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModDesertPawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModDesertPawnShopStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		dragonQuestRespectModTaigaPawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModTaigaPawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModTaigaPawnShopStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		dragonQuestRespectModSavannaPawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSavannaPawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSavannaPawnShopStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		dragonQuestRespectModSnowyPawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSnowyPawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSnowyPawnShopStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		dragonQuestRespectModJunglePawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModJunglePawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModJunglePawnShopStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		dragonQuestRespectModSwampPawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModSwampPawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModSwampPawnShopStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeightDouble);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DRAGON_QUEST_RESPECT_MOD_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		dragonQuestRespectModGrovePawnShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_DRAGONQUESTRESPECTMOD, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		dragonQuestRespectModGrovePawnShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(dragonQuestRespectModGrovePawnShopStats_string, modifiedDefaults);
		
		
		// === Growthcraft === //
				
		componentName = "Apiary";
		generalClassStub = "Apiary";
		originalModSpawnStats = "21, 1, 0, 1, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		growthcraftAlwaysAllowApiary = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(GROWTHCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("growthcraft.bees.common.village.ComponentVillageApiarist");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		growthcraftPlainsApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftPlainsApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftPlainsApiaryStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		growthcraftDesertApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftDesertApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftDesertApiaryStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		growthcraftTaigaApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftTaigaApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftTaigaApiaryStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		growthcraftSavannaApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSavannaApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSavannaApiaryStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		growthcraftSnowyApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSnowyApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSnowyApiaryStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		growthcraftJungleApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftJungleApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftJungleApiaryStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		growthcraftSwampApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSwampApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSwampApiaryStats_string, modifiedDefaults);

		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		growthcraftGroveApiaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftGroveApiaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftGroveApiaryStats_string, modifiedDefaults);
		
		
		componentName = "Grape Vineyard";
		generalClassStub = "GrapeVineyard";
		originalModSpawnStats = "21, 1, 0, 1, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		growthcraftAlwaysAllowGrapeVineyard = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(GROWTHCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("growthcraft.grapes.common.village.ComponentVillageGrapeVineyard");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).append(VillageGeneratorConfigHandler.SPACE_GROVE).toString());
		growthcraftPlainsGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftPlainsGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftPlainsGrapeVineyardStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		growthcraftDesertGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftDesertGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftDesertGrapeVineyardStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		growthcraftTaigaGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftTaigaGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftTaigaGrapeVineyardStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		growthcraftSavannaGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSavannaGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSavannaGrapeVineyardStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		growthcraftSnowyGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSnowyGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSnowyGrapeVineyardStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		growthcraftJungleGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftJungleGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftJungleGrapeVineyardStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		growthcraftSwampGrapeVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSwampGrapeVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSwampGrapeVineyardStats_string, modifiedDefaults);
		

		componentName = "Hop Vineyard";
		generalClassStub = "HopVineyard";
		originalModSpawnStats = "21, 1, 0, 1, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		growthcraftAlwaysAllowHopVineyard = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(GROWTHCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("growthcraft.hops.common.village.ComponentVillageHopVineyard");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).append(VillageGeneratorConfigHandler.SPACE_GROVE).toString());
		growthcraftPlainsHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftPlainsHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftPlainsHopVineyardStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		growthcraftDesertHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftDesertHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftDesertHopVineyardStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		growthcraftTaigaHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftTaigaHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftTaigaHopVineyardStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		growthcraftSavannaHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSavannaHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSavannaHopVineyardStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		growthcraftSnowyHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSnowyHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSnowyHopVineyardStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		growthcraftJungleHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftJungleHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftJungleHopVineyardStats_string, modifiedDefaults);

		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		growthcraftSwampHopVineyardStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSwampHopVineyardStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSwampHopVineyardStats_string, modifiedDefaults);
		
		
		componentName = "Rice Field";
		generalClassStub = "RiceField";
		originalModSpawnStats = "21, 1, 0, 1, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		growthcraftAlwaysAllowRiceField = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(GROWTHCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("growthcraft.rice.common.village.ComponentVillageRiceField");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		growthcraftPlainsRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftPlainsRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftPlainsRiceFieldStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		growthcraftDesertRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftDesertRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftDesertRiceFieldStats_string, modifiedDefaults);

		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		growthcraftTaigaRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftTaigaRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftTaigaRiceFieldStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		growthcraftSavannaRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSavannaRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSavannaRiceFieldStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		growthcraftSnowyRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSnowyRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSnowyRiceFieldStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		growthcraftJungleRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftJungleRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftJungleRiceFieldStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		growthcraftSwampRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSwampRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSwampRiceFieldStats_string, modifiedDefaults);

		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		growthcraftGroveRiceFieldStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftGroveRiceFieldStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftGroveRiceFieldStats_string, modifiedDefaults);
		
		
		componentName = "Tavern";
		generalClassStub = "Tavern";
		originalModSpawnStats = "18, 1, 0, 1, 2";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		growthcraftAlwaysAllowTavern = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(GROWTHCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("growthcraft.cellar.common.village.ComponentVillageTavern");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		growthcraftPlainsTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftPlainsTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftPlainsTavernStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		growthcraftDesertTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftDesertTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftDesertTavernStats_string, modifiedDefaults);

		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		growthcraftTaigaTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftTaigaTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftTaigaTavernStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		growthcraftSavannaTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSavannaTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSavannaTavernStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		growthcraftSnowyTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSnowyTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSnowyTavernStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		growthcraftJungleTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftJungleTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftJungleTavernStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		growthcraftSwampTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftSwampTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftSwampTavernStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROWTHCRAFT_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		growthcraftGroveTavernStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_GROWTHCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		growthcraftGroveTavernStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(growthcraftGroveTavernStats_string, modifiedDefaults);
		
		
		// === Immersive Engineering === //
		
		componentName = "Engineer's House";
		generalClassStub = "EngineersHouse";
		originalModSpawnStats = "15, 1, 0, 1, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		immersiveEngineeringAlwaysAllowEngineersHouse = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(IMMERSIVE_ENGINEERING_MOD_NAME).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("blusunrize.immersiveengineering.common.world.VillageEngineersHouse");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		immersiveEngineeringPlainsEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringPlainsEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringPlainsEngineersHouseStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		immersiveEngineeringDesertEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringDesertEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringDesertEngineersHouseStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		immersiveEngineeringTaigaEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringTaigaEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringTaigaEngineersHouseStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		immersiveEngineeringSavannaEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringSavannaEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringSavannaEngineersHouseStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		immersiveEngineeringSnowyEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringSnowyEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringSnowyEngineersHouseStats_string, modifiedDefaults);

		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		immersiveEngineeringJungleEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringJungleEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringJungleEngineersHouseStats_string, modifiedDefaults);

		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		immersiveEngineeringSwampEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringSwampEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringSwampEngineersHouseStats_string, modifiedDefaults);

		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(IMMERSIVE_ENGINEERING_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		immersiveEngineeringGroveEngineersHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_IMMERSIVE_ENGINEERING, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		immersiveEngineeringGroveEngineersHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(immersiveEngineeringGroveEngineersHouseStats_string, modifiedDefaults);
		
		
		// === Rats === //
		
		componentName = "Plague Doctor House";
		generalClassStub = "PlagueDoctorHouse";
		originalModSpawnStats = "30, 0, 2, 0, 2";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		ratsAlwaysAllowPlagueDoctorHouse = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), ModObjects.DOM_RATS, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(IMMERSIVE_ENGINEERING_MOD_NAME).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), ModObjects.DOM_RATS, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("com.github.alexthe666.rats.server.world.village.VillageComponentPlagueDoctor");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		ratsPlainsPlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsPlainsPlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsPlainsPlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		ratsDesertPlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsDesertPlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsDesertPlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		ratsTaigaPlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsTaigaPlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsTaigaPlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		ratsSavannaPlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsSavannaPlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsSavannaPlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		ratsSnowyPlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsSnowyPlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsSnowyPlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		ratsJunglePlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsJunglePlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsJunglePlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		ratsSwampPlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsSwampPlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsSwampPlagueDoctorHouseStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(RATS_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		ratsGrovePlagueDoctorHouseStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), ModObjects.DOM_RATS, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		ratsGrovePlagueDoctorHouseStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(ratsGrovePlagueDoctorHouseStats_string, modifiedDefaults);
		
		
		// === Thaumcraft === //
		
		componentName = "Wizard Tower";
		generalClassStub = "WizardTower";
		originalModSpawnStats = "15, 1, 0, 1, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		thaumcraftAlwaysAllowWizardTower = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(THAUMCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("thaumcraft.common.lib.world.ComponentWizardTower");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		thaumcraftPlainsWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftPlainsWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftPlainsWizardTowerStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		thaumcraftDesertWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftDesertWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftDesertWizardTowerStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		thaumcraftTaigaWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftTaigaWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftTaigaWizardTowerStats_string, modifiedDefaults);

		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		thaumcraftSavannaWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftSavannaWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftSavannaWizardTowerStats_string, modifiedDefaults);

		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		thaumcraftSnowyWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftSnowyWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftSnowyWizardTowerStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		thaumcraftJungleWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftJungleWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftJungleWizardTowerStats_string, modifiedDefaults);

		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		thaumcraftSwampWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftSwampWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftSwampWizardTowerStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		thaumcraftGroveWizardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftGroveWizardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftGroveWizardTowerStats_string, modifiedDefaults);
		
		
		componentName = "Bank";
		generalClassStub = "Bank";
		originalModSpawnStats = "25, 1, 0, 1, 1";
		int modifiedWeight = 15;
		
		thaumcraftAlwaysAllowBank = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(THAUMCRAFT_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("thaumcraft.common.lib.world.ComponentBankerHome");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		thaumcraftPlainsBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftPlainsBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftPlainsBankStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		thaumcraftDesertBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftDesertBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftDesertBankStats_string, modifiedDefaults);

		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		thaumcraftTaigaBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftTaigaBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftTaigaBankStats_string, modifiedDefaults);

		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		thaumcraftSavannaBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftSavannaBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftSavannaBankStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		thaumcraftSnowyBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftSnowyBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftSnowyBankStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		thaumcraftJungleBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftJungleBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftJungleBankStats_string, modifiedDefaults);

		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		thaumcraftSwampBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftSwampBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftSwampBankStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, modifiedWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(THAUMCRAFT_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		thaumcraftGroveBankStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), Reference.CATEGORY_MOD_THAUMCRAFT, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		thaumcraftGroveBankStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(thaumcraftGroveBankStats_string, modifiedDefaults);
		
		
		// === Thaumcraft === //
		
		componentName = "Witch Hut";
		generalClassStub = "WitchHut";
		originalModSpawnStats = "10, 0, 0, 0, 2";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		witcheryAlwaysAllowWitchHut = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(WITCHERY_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("com.emoniph.witchery.worldgen.ComponentVillageWitchHut");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		witcheryPlainsWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryPlainsWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryPlainsWitchHutStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		witcheryDesertWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryDesertWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryDesertWitchHutStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		witcheryTaigaWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryTaigaWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryTaigaWitchHutStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		witcherySavannaWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySavannaWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySavannaWitchHutStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		witcherySnowyWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySnowyWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySnowyWitchHutStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		witcheryJungleWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryJungleWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryJungleWitchHutStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		witcherySwampWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySwampWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySwampWitchHutStats_string, modifiedDefaults);
		
		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		witcheryGroveWitchHutStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryGroveWitchHutStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryGroveWitchHutStats_string, modifiedDefaults);
		
		
		componentName = "Apothecary";
		generalClassStub = "Apothecary";
		originalModSpawnStats = "15, 0, 1, 0, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		witcheryAlwaysAllowApothecary = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(WITCHERY_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("com.emoniph.witchery.worldgen.ComponentVillageApothecary");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		witcheryPlainsApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryPlainsApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryPlainsApothecaryStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		witcheryDesertApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryDesertApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryDesertApothecaryStats_string, modifiedDefaults);

		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		witcheryTaigaApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryTaigaApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryTaigaApothecaryStats_string, modifiedDefaults);

		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		witcherySavannaApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySavannaApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySavannaApothecaryStats_string, modifiedDefaults);

		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		witcherySnowyApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySnowyApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySnowyApothecaryStats_string, modifiedDefaults);

		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		witcheryJungleApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryJungleApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryJungleApothecaryStats_string, modifiedDefaults);

		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		witcherySwampApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySwampApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySwampApothecaryStats_string, modifiedDefaults);

		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		witcheryGroveApothecaryStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryGroveApothecaryStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryGroveApothecaryStats_string, modifiedDefaults);
		
		
		componentName = "Book Shop";
		generalClassStub = "BookShop";
		originalModSpawnStats = "15, 0, 1, 0, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		witcheryAlwaysAllowBookShop = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(WITCHERY_BUILDING_STUB).append(INSTALLED).toString());
		witcherySuppressVampireBook = config.getBoolean("Suppress Vampire Book", ModObjects.MOD_KEY_WITCHERY, false, "Prevents \"Observations of an Immortal\" and reduces Torn Pages from appearing in Book Shops");
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("com.emoniph.witchery.worldgen.ComponentVillageBookShop");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		witcheryPlainsBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryPlainsBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryPlainsBookShopStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		witcheryDesertBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryDesertBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryDesertBookShopStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		witcheryTaigaBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryTaigaBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryTaigaBookShopStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		witcherySavannaBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySavannaBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySavannaBookShopStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		witcherySnowyBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySnowyBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySnowyBookShopStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		witcheryJungleBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryJungleBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryJungleBookShopStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		witcherySwampBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySwampBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySwampBookShopStats_string, modifiedDefaults);

		// Grove
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
		witcheryGroveBookShopStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryGroveBookShopStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryGroveBookShopStats_string, modifiedDefaults);
		
				
		componentName = "Guard Tower";
		generalClassStub = "GuardTower";
		originalModSpawnStats = "20, 0, 0, 0, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		witcheryAlwaysAllowGuardTower = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(WITCHERY_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("com.emoniph.witchery.worldgen.ComponentVillageWatchTower");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		witcheryPlainsGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryPlainsGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryPlainsGuardTowerStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		witcheryDesertGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryDesertGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryDesertGuardTowerStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		witcheryTaigaGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryTaigaGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryTaigaGuardTowerStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		witcherySavannaGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySavannaGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySavannaGuardTowerStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		witcherySnowyGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySnowyGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySnowyGuardTowerStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		witcheryJungleGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryJungleGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryJungleGuardTowerStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		witcherySwampGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySwampGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySwampGuardTowerStats_string, modifiedDefaults);
		
        // Swamp
        modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
        modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
        StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
        witcheryGroveGuardTowerStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
        witcheryGroveGuardTowerStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryGroveGuardTowerStats_string, modifiedDefaults);

		
		componentName = "Keep";
		generalClassStub = "Keep";
		originalModSpawnStats = "100, 0, 0, 0, 1";
		originalWeight = Integer.parseInt(originalModSpawnStats.split(Reference.COMMA)[0].trim());
		
		witcheryAlwaysAllowKeep = config.getBoolean((new StringBuilder()).append(ALWAYS_ALLOW).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, false, (new StringBuilder()).append(SPAWN_).append(componentName).append(s).append(WITHOUT_HAVING_).append(WITCHERY_BUILDING_STUB).append(INSTALLED).toString());
		if (config.getBoolean((new StringBuilder()).append(DISALLOW_ORIGINAL).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, true, (new StringBuilder()).append(DISALLOW_ORIGINAL_VERSION).append(componentName).append(FROM_SPAWNING).toString()))
		{
			disallowedModComponents.add("com.emoniph.witchery.worldgen.ComponentVillageKeep");
		}
		
		// Plains
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernPlainsDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(PLAINS_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_PLAINS).toString());
		witcheryPlainsKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.plainsSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryPlainsKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryPlainsKeepStats_string, modifiedDefaults);
		
		// Desert
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernDesertDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(DESERT_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_DESERT).toString());
		witcheryDesertKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.desertSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryDesertKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryDesertKeepStats_string, modifiedDefaults);
		
		// Taiga
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernTaigaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(TAIGA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_TAIGA).toString());
		witcheryTaigaKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.taigaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryTaigaKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryTaigaKeepStats_string, modifiedDefaults);
		
		// Savanna
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSavannaDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SAVANNA_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SAVANNA).toString());
		witcherySavannaKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.savannaSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySavannaKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySavannaKeepStats_string, modifiedDefaults);
		
		// Snowy
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSnowyDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SNOWY_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SNOWY).toString());
		witcherySnowyKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.snowySpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySnowyKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySnowyKeepStats_string, modifiedDefaults);
		
		// Jungle
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernJungleDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(JUNGLE_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_JUNGLE).toString());
		witcheryJungleKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.jungleSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcheryJungleKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryJungleKeepStats_string, modifiedDefaults);
		
		// Swamp
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernSwampDefaults, 0, originalWeight);
		modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(SWAMP_BUILDING_STUB).append(generalClassStub).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_SWAMP).toString());
		witcherySwampKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.swampSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
		witcherySwampKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcherySwampKeepStats_string, modifiedDefaults);
        
        // Grove
        modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(VillageGeneratorConfigHandler.modernGroveDefaults, 0, originalWeight);
        modernModComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(WITCHERY_BUILDING_STUB).append(GROVE_BUILDING_STUB).append(generalClassStub).toString();
        StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernModComponentVillageType)).append(VillageGeneratorConfigHandler.BAR_GROVE).toString());
        witcheryGroveKeepStats_string = config.getString((new StringBuilder()).append(SPAWN_STATS).append(VillageGeneratorConfigHandler.groveSpace).append(componentName).toString(), ModObjects.MOD_KEY_WITCHERY, VillageGeneratorConfigHandler.convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(VillageGeneratorConfigHandler.Class_COLON).append(modernModComponentVillageType).append(NEWLINE_ORIGINAL_MOD_SPAWN_STATS).append(originalModSpawnStats).append(NEWLINE_WITCHERY_AUXILIARY_SPAWN_STATS).append("15, 0, 1, 0, 3").append(VillageGeneratorConfigHandler.NEWLINE).toString());
        witcheryGroveKeepStats_vals = VillageGeneratorConfigHandler.parseDoubleArray(witcheryGroveKeepStats_string, modifiedDefaults);
		
		
		if (config.hasChanged()) config.save();
	}
}
