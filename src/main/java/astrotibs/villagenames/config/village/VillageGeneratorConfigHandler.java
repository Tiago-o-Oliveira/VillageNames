package astrotibs.villagenames.config.village;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import astrotibs.villagenames.banner.BannerGenerator;
import astrotibs.villagenames.config.ConfigurationVN;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.config.Configuration;

public class VillageGeneratorConfigHandler
{
	public static ConfigurationVN config;
	
	public static final String
	NEWLINE = "\n",
	Class_COLON = "Class: ",
	BAR_PLAINS = "|plains",
	BAR_DESERT = "|desert",
	BAR_TAIGA = "|taiga",
	BAR_SAVANNA = "|savanna",
	BAR_SNOWY = "|snowy",
	BAR_JUNGLE = "|jungle",
	BAR_SWAMP = "|swamp",
	BAR_GROVE = "|grove",
	SPACE_GROVE = " grove",
    VN_BUILDING_CLASSPATH_STUB = "astrotibs.villagenames.village.biomestructures.",
    PLAINS_BUILDING_STUB =  "PlainsStructures$Plains",
    DESERT_BUILDING_STUB =  "DesertStructures$Desert",
    TAIGA_BUILDING_STUB =   "TaigaStructures$Taiga",
    SAVANNA_BUILDING_STUB = "SavannaStructures$Savanna",
    SNOWY_BUILDING_STUB =   "SnowyStructures$Snowy",
    JUNGLE_BUILDING_STUB =   "JungleStructures$Jungle",
    SWAMP_BUILDING_STUB =   "SwampStructures$Swamp",
    GROVE_BUILDING_STUB =   "GroveStructures$Grove",
	componentLegacy = "Component: Legacy ",
	componentModern = "Component: Modern ",
	plainsSpace = "Plains ",
	desertSpace = "Desert ",
	taigaSpace = "Taiga ",
	savannaSpace = "Savanna ",
	snowySpace = "Snowy ",
	jungleSpace = "Jungle ",
	swampSpace = "Swamp ",
	groveSpace = "Grove ",
	townCenter = "Town Center - ",
	generationStatsForL = "Generation stats for this component in all villages. Vanilla weight is "
	;
	
	// --- Villages --- //
	public static boolean newVillageGenerator;
	
	public static float newVillageSizeMaximum;
	public static float newVillageSizeMinimum;
	public static float newVillageSizeMode;
	public static int newVillageSizeNormalOrder;
	
	public static int newVillageSpacingMedian;
	public static int newVillageSpacingSpread;
	public static String[] spawnBiomesNames;
	public static String[] disallowBlockSubsFromBiomeTag;
	public static int noVillagesRadius;
	
	// Legacy Village buildings
	public static String componentLegacyHouse4Garden_string; public static ArrayList<Double> componentLegacyHouse4Garden_vals;
	public static String componentLegacyChurch_string; public static ArrayList<Double> componentLegacyChurch_vals;
	public static String componentLegacyHouse1_string; public static ArrayList<Double> componentLegacyHouse1_vals;
	public static String componentLegacyWoodHut_string; public static ArrayList<Double> componentLegacyWoodHut_vals;
	public static String componentLegacyHall_string; public static ArrayList<Double> componentLegacyHall_vals;
	public static String componentLegacyField1_string; public static ArrayList<Double> componentLegacyField1_vals;
	public static String componentLegacyField2_string; public static ArrayList<Double> componentLegacyField2_vals;
	public static String componentLegacyHouse2_string; public static ArrayList<Double> componentLegacyHouse2_vals;
	public static String componentLegacyHouse3_string; public static ArrayList<Double> componentLegacyHouse3_vals;
	
	// Modern Village buildings
	
	// Town centers
	public static int 
	componentModernPlainsFountain, componentModernPlainsWell, componentModernPlainsMarket, componentModernPlainsOakTree,
	componentModernDesertFountain, componentModernDesertWell, componentModernDesertMarket, 
	componentModernTaigaSquare, componentModernTaigaWell,
	componentModernSavannaMarket, componentModernSavannaFountain, componentModernSavannaDoubleWell, componentModernSavannaWell, 
	componentModernSnowyIceSpire, componentModernSnowyFountain, componentModernSnowyPavilion, 
	componentModernJungleStatue, componentModernJungleCocoaTree, componentModernJungleGarden, componentModernJungleVilla, 
	componentModernSwampWillow, componentModernSwampStatue, componentModernSwampPavilion, componentModernSwampMonolith,
	componentModernGroveTree, componentModernGroveStatue, componentModernGroveFountain; 
	
	public static String componentModernPlainsAccessory1_string; public static ArrayList<Double> componentModernPlainsAccessory1_vals;
	public static String componentModernPlainsAnimalPen1_string; public static ArrayList<Double> componentModernPlainsAnimalPen1_vals;
	public static String componentModernPlainsAnimalPen2_string; public static ArrayList<Double> componentModernPlainsAnimalPen2_vals;
	public static String componentModernPlainsAnimalPen3_string; public static ArrayList<Double> componentModernPlainsAnimalPen3_vals;
	public static String componentModernPlainsArmorerHouse1_string; public static ArrayList<Double> componentModernPlainsArmorerHouse1_vals;
	public static String componentModernPlainsBigHouse1_string; public static ArrayList<Double> componentModernPlainsBigHouse1_vals;
	public static String componentModernPlainsButcherShop1_string; public static ArrayList<Double> componentModernPlainsButcherShop1_vals;
	public static String componentModernPlainsButcherShop2_string; public static ArrayList<Double> componentModernPlainsButcherShop2_vals;
	public static String componentModernPlainsCartographer1_string; public static ArrayList<Double> componentModernPlainsCartographer1_vals;
	public static String componentModernPlainsFisherCottage1_string; public static ArrayList<Double> componentModernPlainsFisherCottage1_vals;
	public static String componentModernPlainsFletcherHouse1_string; public static ArrayList<Double> componentModernPlainsFletcherHouse1_vals;
	public static String componentModernPlainsLargeFarm1_string; public static ArrayList<Double> componentModernPlainsLargeFarm1_vals;
	public static String componentModernPlainsLibrary1_string; public static ArrayList<Double> componentModernPlainsLibrary1_vals;
	public static String componentModernPlainsLibrary2_string; public static ArrayList<Double> componentModernPlainsLibrary2_vals;
	public static String componentModernPlainsMansion_string; public static ArrayList<Double> componentModernPlainsMansion_vals;
	public static String componentModernPlainsMasonsHouse1_string; public static ArrayList<Double> componentModernPlainsMasonsHouse1_vals;
	public static String componentModernPlainsMediumHouse1_string; public static ArrayList<Double> componentModernPlainsMediumHouse1_vals;
	public static String componentModernPlainsMediumHouse2_string; public static ArrayList<Double> componentModernPlainsMediumHouse2_vals;
	public static String componentModernPlainsMeetingPoint4_string; public static ArrayList<Double> componentModernPlainsMeetingPoint4_vals;
	public static String componentModernPlainsMeetingPoint5_string; public static ArrayList<Double> componentModernPlainsMeetingPoint5_vals;
	public static String componentModernPlainsShepherdsHouse1_string; public static ArrayList<Double> componentModernPlainsShepherdsHouse1_vals;
	public static String componentModernPlainsSmallFarm1_string; public static ArrayList<Double> componentModernPlainsSmallFarm1_vals;
	public static String componentModernPlainsSmallHouse1_string; public static ArrayList<Double> componentModernPlainsSmallHouse1_vals;
	public static String componentModernPlainsSmallHouse2_string; public static ArrayList<Double> componentModernPlainsSmallHouse2_vals;
	public static String componentModernPlainsSmallHouse3_string; public static ArrayList<Double> componentModernPlainsSmallHouse3_vals;
	public static String componentModernPlainsSmallHouse4_string; public static ArrayList<Double> componentModernPlainsSmallHouse4_vals;
	public static String componentModernPlainsSmallHouse5_string; public static ArrayList<Double> componentModernPlainsSmallHouse5_vals;
	public static String componentModernPlainsSmallHouse6_string; public static ArrayList<Double> componentModernPlainsSmallHouse6_vals;
	public static String componentModernPlainsSmallHouse7_string; public static ArrayList<Double> componentModernPlainsSmallHouse7_vals;
	public static String componentModernPlainsSmallHouse8_string; public static ArrayList<Double> componentModernPlainsSmallHouse8_vals;
	public static String componentModernPlainsStable1_string; public static ArrayList<Double> componentModernPlainsStable1_vals;
	public static String componentModernPlainsStable2_string; public static ArrayList<Double> componentModernPlainsStable2_vals;
	public static String componentModernPlainsTannery1_string; public static ArrayList<Double> componentModernPlainsTannery1_vals;
	public static String componentModernPlainsTemple3_string; public static ArrayList<Double> componentModernPlainsTemple3_vals;
	public static String componentModernPlainsTemple4_string; public static ArrayList<Double> componentModernPlainsTemple4_vals;
	public static String componentModernPlainsToolSmith1_string; public static ArrayList<Double> componentModernPlainsToolSmith1_vals;
	public static String componentModernPlainsWeaponsmith1_string; public static ArrayList<Double> componentModernPlainsWeaponsmith1_vals;
	public static String componentModernPlainsStreetDecor1_string; public static ArrayList<Double> componentModernPlainsStreetDecor1_vals;
	
	public static String componentModernDesertAnimalPen1_string; public static ArrayList<Double> componentModernDesertAnimalPen1_vals;
	public static String componentModernDesertAnimalPen2_string; public static ArrayList<Double> componentModernDesertAnimalPen2_vals;
	public static String componentModernDesertArmorer1_string; public static ArrayList<Double> componentModernDesertArmorer1_vals;
	public static String componentModernDesertButcherShop1_string; public static ArrayList<Double> componentModernDesertButcherShop1_vals;
	public static String componentModernDesertCartographerHouse1_string; public static ArrayList<Double> componentModernDesertCartographerHouse1_vals;
	public static String componentModernDesertFarm1_string; public static ArrayList<Double> componentModernDesertFarm1_vals;
	public static String componentModernDesertFarm2_string; public static ArrayList<Double> componentModernDesertFarm2_vals;
	public static String componentModernDesertFisher1_string; public static ArrayList<Double> componentModernDesertFisher1_vals;
	public static String componentModernDesertFletcherHouse1_string; public static ArrayList<Double> componentModernDesertFletcherHouse1_vals;
	public static String componentModernDesertLargeFarm1_string; public static ArrayList<Double> componentModernDesertLargeFarm1_vals;
	public static String componentModernDesertLibrary1_string; public static ArrayList<Double> componentModernDesertLibrary1_vals;
	public static String componentModernDesertMansion_string; public static ArrayList<Double> componentModernDesertMansion_vals;
	public static String componentModernDesertMason1_string; public static ArrayList<Double> componentModernDesertMason1_vals;
	public static String componentModernDesertMediumHouse1_string; public static ArrayList<Double> componentModernDesertMediumHouse1_vals;
	public static String componentModernDesertMediumHouse2_string; public static ArrayList<Double> componentModernDesertMediumHouse2_vals;
	public static String componentModernDesertShepherdHouse1_string; public static ArrayList<Double> componentModernDesertShepherdHouse1_vals;
	public static String componentModernDesertSmallHouse1_string; public static ArrayList<Double> componentModernDesertSmallHouse1_vals;
	public static String componentModernDesertSmallHouse2_string; public static ArrayList<Double> componentModernDesertSmallHouse2_vals;
	public static String componentModernDesertSmallHouse3_string; public static ArrayList<Double> componentModernDesertSmallHouse3_vals;
	public static String componentModernDesertSmallHouse4_string; public static ArrayList<Double> componentModernDesertSmallHouse4_vals;
	public static String componentModernDesertSmallHouse5_string; public static ArrayList<Double> componentModernDesertSmallHouse5_vals;
	public static String componentModernDesertSmallHouse6_string; public static ArrayList<Double> componentModernDesertSmallHouse6_vals;
	public static String componentModernDesertSmallHouse7_string; public static ArrayList<Double> componentModernDesertSmallHouse7_vals;
	public static String componentModernDesertSmallHouse8_string; public static ArrayList<Double> componentModernDesertSmallHouse8_vals;
	public static String componentModernDesertTannery1_string; public static ArrayList<Double> componentModernDesertTannery1_vals;
	public static String componentModernDesertTemple1_string; public static ArrayList<Double> componentModernDesertTemple1_vals;
	public static String componentModernDesertTemple2_string; public static ArrayList<Double> componentModernDesertTemple2_vals;
	public static String componentModernDesertToolSmith1_string; public static ArrayList<Double> componentModernDesertToolSmith1_vals;
	public static String componentModernDesertWeaponsmith1_string; public static ArrayList<Double> componentModernDesertWeaponsmith1_vals;
	public static String componentModernDesertStreetDecor1_string; public static ArrayList<Double> componentModernDesertStreetDecor1_vals;
	public static String componentModernDesertStreetSubstitute1_string; public static ArrayList<Double> componentModernDesertStreetSubstitute1_vals;
	public static String componentModernDesertStreetSubstitute2_string; public static ArrayList<Double> componentModernDesertStreetSubstitute2_vals;
	public static String componentModernDesertStreetSubstitute3_string; public static ArrayList<Double> componentModernDesertStreetSubstitute3_vals;
	
	public static String componentModernTaigaAnimalPen1_string; public static ArrayList<Double> componentModernTaigaAnimalPen1_vals;
	public static String componentModernTaigaArmorer2_string; public static ArrayList<Double> componentModernTaigaArmorer2_vals;
	public static String componentModernTaigaArmorerHouse1_string; public static ArrayList<Double> componentModernTaigaArmorerHouse1_vals;
	public static String componentModernTaigaButcherShop1_string; public static ArrayList<Double> componentModernTaigaButcherShop1_vals;
	public static String componentModernTaigaCartographerHouse1_string; public static ArrayList<Double> componentModernTaigaCartographerHouse1_vals;
	public static String componentModernTaigaFisherCottage1_string; public static ArrayList<Double> componentModernTaigaFisherCottage1_vals;
	public static String componentModernTaigaFletcherHouse1_string; public static ArrayList<Double> componentModernTaigaFletcherHouse1_vals;
	public static String componentModernTaigaLargeFarm1_string; public static ArrayList<Double> componentModernTaigaLargeFarm1_vals;
	public static String componentModernTaigaLargeFarm2_string; public static ArrayList<Double> componentModernTaigaLargeFarm2_vals;
	public static String componentModernTaigaLibrary1_string; public static ArrayList<Double> componentModernTaigaLibrary1_vals;
	public static String componentModernTaigaMansion_string; public static ArrayList<Double> componentModernTaigaMansion_vals;
	public static String componentModernTaigaMasonsHouse1_string; public static ArrayList<Double> componentModernTaigaMasonsHouse1_vals;
	public static String componentModernTaigaMediumHouse1_string; public static ArrayList<Double> componentModernTaigaMediumHouse1_vals;
	public static String componentModernTaigaMediumHouse2_string; public static ArrayList<Double> componentModernTaigaMediumHouse2_vals;
	public static String componentModernTaigaMediumHouse3_string; public static ArrayList<Double> componentModernTaigaMediumHouse3_vals;
	public static String componentModernTaigaMediumHouse4_string; public static ArrayList<Double> componentModernTaigaMediumHouse4_vals;
	public static String componentModernTaigaShepherdsHouse1_string; public static ArrayList<Double> componentModernTaigaShepherdsHouse1_vals;
	public static String componentModernTaigaSmallFarm1_string; public static ArrayList<Double> componentModernTaigaSmallFarm1_vals;
	public static String componentModernTaigaSmallHouse1_string; public static ArrayList<Double> componentModernTaigaSmallHouse1_vals;
	public static String componentModernTaigaSmallHouse2_string; public static ArrayList<Double> componentModernTaigaSmallHouse2_vals;
	public static String componentModernTaigaSmallHouse3_string; public static ArrayList<Double> componentModernTaigaSmallHouse3_vals;
	public static String componentModernTaigaSmallHouse4_string; public static ArrayList<Double> componentModernTaigaSmallHouse4_vals;
	public static String componentModernTaigaSmallHouse5_string; public static ArrayList<Double> componentModernTaigaSmallHouse5_vals;
	public static String componentModernTaigaTannery1_string; public static ArrayList<Double> componentModernTaigaTannery1_vals;
	public static String componentModernTaigaTemple1_string; public static ArrayList<Double> componentModernTaigaTemple1_vals;
	public static String componentModernTaigaToolSmith1_string; public static ArrayList<Double> componentModernTaigaToolSmith1_vals;
	public static String componentModernTaigaWeaponsmith1_string; public static ArrayList<Double> componentModernTaigaWeaponsmith1_vals;
	public static String componentModernTaigaWeaponsmith2_string; public static ArrayList<Double> componentModernTaigaWeaponsmith2_vals;
	public static String componentModernTaigaStreetDecor1_string; public static ArrayList<Double> componentModernTaigaStreetDecor1_vals;

	public static String componentModernSavannaAnimalPen1_string; public static ArrayList<Double> componentModernSavannaAnimalPen1_vals;
	public static String componentModernSavannaAnimalPen2_string; public static ArrayList<Double> componentModernSavannaAnimalPen2_vals;
	public static String componentModernSavannaAnimalPen3_string; public static ArrayList<Double> componentModernSavannaAnimalPen3_vals;
	public static String componentModernSavannaArmorer1_string; public static ArrayList<Double> componentModernSavannaArmorer1_vals;
	public static String componentModernSavannaButchersShop1_string; public static ArrayList<Double> componentModernSavannaButchersShop1_vals;
	public static String componentModernSavannaButchersShop2_string; public static ArrayList<Double> componentModernSavannaButchersShop2_vals;
	public static String componentModernSavannaCartographer1_string; public static ArrayList<Double> componentModernSavannaCartographer1_vals;
	public static String componentModernSavannaFisherCottage1_string; public static ArrayList<Double> componentModernSavannaFisherCottage1_vals;
	public static String componentModernSavannaFletcherHouse1_string; public static ArrayList<Double> componentModernSavannaFletcherHouse1_vals;
	public static String componentModernSavannaLargeFarm1_string; public static ArrayList<Double> componentModernSavannaLargeFarm1_vals;
	public static String componentModernSavannaLargeFarm2_string; public static ArrayList<Double> componentModernSavannaLargeFarm2_vals;
	public static String componentModernSavannaLibrary1_string; public static ArrayList<Double> componentModernSavannaLibrary1_vals;
	public static String componentModernSavannaMansion_string; public static ArrayList<Double> componentModernSavannaMansion_vals;
	public static String componentModernSavannaMason1_string; public static ArrayList<Double> componentModernSavannaMason1_vals;
	public static String componentModernSavannaMediumHouse1_string; public static ArrayList<Double> componentModernSavannaMediumHouse1_vals;
	public static String componentModernSavannaMediumHouse2_string; public static ArrayList<Double> componentModernSavannaMediumHouse2_vals;
	public static String componentModernSavannaShepherd1_string; public static ArrayList<Double> componentModernSavannaShepherd1_vals;
	public static String componentModernSavannaSmallFarm_string; public static ArrayList<Double> componentModernSavannaSmallFarm_vals;
	public static String componentModernSavannaSmallHouse1_string; public static ArrayList<Double> componentModernSavannaSmallHouse1_vals;
	public static String componentModernSavannaSmallHouse2_string; public static ArrayList<Double> componentModernSavannaSmallHouse2_vals;
	public static String componentModernSavannaSmallHouse3_string; public static ArrayList<Double> componentModernSavannaSmallHouse3_vals;
	public static String componentModernSavannaSmallHouse4_string; public static ArrayList<Double> componentModernSavannaSmallHouse4_vals;
	public static String componentModernSavannaSmallHouse5_string; public static ArrayList<Double> componentModernSavannaSmallHouse5_vals;
	public static String componentModernSavannaSmallHouse6_string; public static ArrayList<Double> componentModernSavannaSmallHouse6_vals;
	public static String componentModernSavannaSmallHouse7_string; public static ArrayList<Double> componentModernSavannaSmallHouse7_vals;
	public static String componentModernSavannaSmallHouse8_string; public static ArrayList<Double> componentModernSavannaSmallHouse8_vals;
	public static String componentModernSavannaTannery1_string; public static ArrayList<Double> componentModernSavannaTannery1_vals;
	public static String componentModernSavannaTemple1_string; public static ArrayList<Double> componentModernSavannaTemple1_vals;
	public static String componentModernSavannaTemple2_string; public static ArrayList<Double> componentModernSavannaTemple2_vals;
	public static String componentModernSavannaToolSmith1_string; public static ArrayList<Double> componentModernSavannaToolSmith1_vals;
	public static String componentModernSavannaWeaponsmith1_string; public static ArrayList<Double> componentModernSavannaWeaponsmith1_vals;
	public static String componentModernSavannaWeaponsmith2_string; public static ArrayList<Double> componentModernSavannaWeaponsmith2_vals;
	public static String componentModernSavannaStreetDecor1_string; public static ArrayList<Double> componentModernSavannaStreetDecor1_vals;
	public static String componentModernSavannaStreetSubstitute1_string; public static ArrayList<Double> componentModernSavannaStreetSubstitute1_vals;
	public static String componentModernSavannaStreetSubstitute2_string; public static ArrayList<Double> componentModernSavannaStreetSubstitute2_vals;
	public static String componentModernSavannaStreetSubstitute3_string; public static ArrayList<Double> componentModernSavannaStreetSubstitute3_vals;
	public static String componentModernSavannaStreetSubstitute4_string; public static ArrayList<Double> componentModernSavannaStreetSubstitute4_vals;
	
	public static String componentModernSnowyAnimalPen1_string; public static ArrayList<Double> componentModernSnowyAnimalPen1_vals;
	public static String componentModernSnowyAnimalPen2_string; public static ArrayList<Double> componentModernSnowyAnimalPen2_vals;
	public static String componentModernSnowyArmorerHouse1_string; public static ArrayList<Double> componentModernSnowyArmorerHouse1_vals;
	public static String componentModernSnowyArmorerHouse2_string; public static ArrayList<Double> componentModernSnowyArmorerHouse2_vals;
	public static String componentModernSnowyButchersShop1_string; public static ArrayList<Double> componentModernSnowyButchersShop1_vals;
	public static String componentModernSnowyButchersShop2_string; public static ArrayList<Double> componentModernSnowyButchersShop2_vals;
	public static String componentModernSnowyCartographerHouse1_string; public static ArrayList<Double> componentModernSnowyCartographerHouse1_vals;
	public static String componentModernSnowyFarm1_string; public static ArrayList<Double> componentModernSnowyFarm1_vals;
	public static String componentModernSnowyFarm2_string; public static ArrayList<Double> componentModernSnowyFarm2_vals;
	public static String componentModernSnowyFisherCottage_string; public static ArrayList<Double> componentModernSnowyFisherCottage_vals;
	public static String componentModernSnowyFletcherHouse1_string; public static ArrayList<Double> componentModernSnowyFletcherHouse1_vals;
	public static String componentModernSnowyLibrary1_string; public static ArrayList<Double> componentModernSnowyLibrary1_vals;
	public static String componentModernSnowyMansion_string; public static ArrayList<Double> componentModernSnowyMansion_vals;
	public static String componentModernSnowyMasonsHouse1_string; public static ArrayList<Double> componentModernSnowyMasonsHouse1_vals;
	public static String componentModernSnowyMasonsHouse2_string; public static ArrayList<Double> componentModernSnowyMasonsHouse2_vals;
	public static String componentModernSnowyMediumHouse1_string; public static ArrayList<Double> componentModernSnowyMediumHouse1_vals;
	public static String componentModernSnowyMediumHouse2_string; public static ArrayList<Double> componentModernSnowyMediumHouse2_vals;
	public static String componentModernSnowyMediumHouse3_string; public static ArrayList<Double> componentModernSnowyMediumHouse3_vals;
	public static String componentModernSnowyShepherdsHouse1_string; public static ArrayList<Double> componentModernSnowyShepherdsHouse1_vals;
	public static String componentModernSnowySmallHouse1_string; public static ArrayList<Double> componentModernSnowySmallHouse1_vals;
	public static String componentModernSnowySmallHouse2_string; public static ArrayList<Double> componentModernSnowySmallHouse2_vals;
	public static String componentModernSnowySmallHouse3_string; public static ArrayList<Double> componentModernSnowySmallHouse3_vals;
	public static String componentModernSnowySmallHouse4_string; public static ArrayList<Double> componentModernSnowySmallHouse4_vals;
	public static String componentModernSnowySmallHouse5_string; public static ArrayList<Double> componentModernSnowySmallHouse5_vals;
	public static String componentModernSnowySmallHouse6_string; public static ArrayList<Double> componentModernSnowySmallHouse6_vals;
	public static String componentModernSnowySmallHouse7_string; public static ArrayList<Double> componentModernSnowySmallHouse7_vals;
	public static String componentModernSnowySmallHouse8_string; public static ArrayList<Double> componentModernSnowySmallHouse8_vals;
	public static String componentModernSnowyTannery1_string; public static ArrayList<Double> componentModernSnowyTannery1_vals;
	public static String componentModernSnowyTemple1_string; public static ArrayList<Double> componentModernSnowyTemple1_vals;
	public static String componentModernSnowyToolSmith1_string; public static ArrayList<Double> componentModernSnowyToolSmith1_vals;
	public static String componentModernSnowyWeaponSmith1_string; public static ArrayList<Double> componentModernSnowyWeaponSmith1_vals;
	public static String componentModernSnowyStreetDecor1_string; public static ArrayList<Double> componentModernSnowyStreetDecor1_vals;
	
	public static String componentModernJungleArmorerHouse_string; public static ArrayList<Double> componentModernJungleArmorerHouse_vals;
	public static String componentModernJungleButcherShop_string; public static ArrayList<Double> componentModernJungleButcherShop_vals;
	public static String componentModernJungleCartographerHouse1_string; public static ArrayList<Double> componentModernJungleCartographerHouse1_vals;
	public static String componentModernJungleCartographerHouse2_string; public static ArrayList<Double> componentModernJungleCartographerHouse2_vals;
	public static String componentModernJungleFisherCottage_string; public static ArrayList<Double> componentModernJungleFisherCottage_vals;
	public static String componentModernJungleFletcherHouse1_string; public static ArrayList<Double> componentModernJungleFletcherHouse1_vals;
	public static String componentModernJungleFletcherHouse2_string; public static ArrayList<Double> componentModernJungleFletcherHouse2_vals;
	public static String componentModernJungleLargeHouse_string; public static ArrayList<Double> componentModernJungleLargeHouse_vals;
	public static String componentModernJungleLibrary_string; public static ArrayList<Double> componentModernJungleLibrary_vals;
	public static String componentModernJungleMansion_string; public static ArrayList<Double> componentModernJungleMansion_vals;
	public static String componentModernJungleMasonHouse_string; public static ArrayList<Double> componentModernJungleMasonHouse_vals;
	public static String componentModernJungleMediumHouse1_string; public static ArrayList<Double> componentModernJungleMediumHouse1_vals;
	public static String componentModernJungleMediumHouse2_string; public static ArrayList<Double> componentModernJungleMediumHouse2_vals;
	public static String componentModernJungleMediumHouse3_string; public static ArrayList<Double> componentModernJungleMediumHouse3_vals;
	public static String componentModernJungleMediumHouse4_string; public static ArrayList<Double> componentModernJungleMediumHouse4_vals;
	public static String componentModernJungleSmallHouse1_string; public static ArrayList<Double> componentModernJungleSmallHouse1_vals;
	public static String componentModernJungleSmallHouse2_string; public static ArrayList<Double> componentModernJungleSmallHouse2_vals;
	public static String componentModernJungleSmallHouse3_string; public static ArrayList<Double> componentModernJungleSmallHouse3_vals;
	public static String componentModernJungleSmallHouse4_string; public static ArrayList<Double> componentModernJungleSmallHouse4_vals;
	public static String componentModernJungleSmallHouse5_string; public static ArrayList<Double> componentModernJungleSmallHouse5_vals;
	public static String componentModernJungleSmallHouse6_string; public static ArrayList<Double> componentModernJungleSmallHouse6_vals;
	public static String componentModernJungleSmallHouse7_string; public static ArrayList<Double> componentModernJungleSmallHouse7_vals;
	public static String componentModernJungleSmallHouse8_string; public static ArrayList<Double> componentModernJungleSmallHouse8_vals;
	public static String componentModernJungleShepherdHouse_string; public static ArrayList<Double> componentModernJungleShepherdHouse_vals;
	public static String componentModernJungleStable_string; public static ArrayList<Double> componentModernJungleStable_vals;
	public static String componentModernJungleSteppedFarm_string; public static ArrayList<Double> componentModernJungleSteppedFarm_vals;
	public static String componentModernJungleStoneAnimalPen_string; public static ArrayList<Double> componentModernJungleStoneAnimalPen_vals;
	public static String componentModernJungleTamedFarm_string; public static ArrayList<Double> componentModernJungleTamedFarm_vals;
	public static String componentModernJungleTannery1_string; public static ArrayList<Double> componentModernJungleTannery1_vals;
	public static String componentModernJungleTannery2_string; public static ArrayList<Double> componentModernJungleTannery2_vals;
	public static String componentModernJungleTemple_string; public static ArrayList<Double> componentModernJungleTemple_vals;
	public static String componentModernJungleToolSmithy1_string; public static ArrayList<Double> componentModernJungleToolSmithy1_vals;
	public static String componentModernJungleToolSmithy2_string; public static ArrayList<Double> componentModernJungleToolSmithy2_vals;
	public static String componentModernJungleWeaponSmithy_string; public static ArrayList<Double> componentModernJungleWeaponSmithy_vals;
	public static String componentModernJungleWildFarm_string; public static ArrayList<Double> componentModernJungleWildFarm_vals;
	public static String componentModernJungleWoodAnimalPen_string; public static ArrayList<Double> componentModernJungleWoodAnimalPen_vals;
	public static String componentModernJungleStreetDecor_string; public static ArrayList<Double> componentModernJungleStreetDecor_vals;
	public static String componentModernJungleRoadAccent1_string; public static ArrayList<Double> componentModernJungleRoadAccent1_vals;
//	public static String componentModernJungleRoadAccent2_string; public static ArrayList<Double> componentModernJungleRoadAccent2_vals;
	
	public static String componentModernSwampAnimalPen1_string; public static ArrayList<Double> componentModernSwampAnimalPen1_vals;
	public static String componentModernSwampAnimalPen2_string; public static ArrayList<Double> componentModernSwampAnimalPen2_vals;
	public static String componentModernSwampArmorerHouse_string; public static ArrayList<Double> componentModernSwampArmorerHouse_vals;
	public static String componentModernSwampButcherShop_string; public static ArrayList<Double> componentModernSwampButcherShop_vals;
	public static String componentModernSwampCartographerHouse_string; public static ArrayList<Double> componentModernSwampCartographerHouse_vals;
	public static String componentModernSwampFisherCottage1_string; public static ArrayList<Double> componentModernSwampFisherCottage1_vals;
	public static String componentModernSwampFisherCottage2_string; public static ArrayList<Double> componentModernSwampFisherCottage2_vals;
	public static String componentModernSwampFletcherHouse_string; public static ArrayList<Double> componentModernSwampFletcherHouse_vals;
	public static String componentModernSwampHutFarm_string; public static ArrayList<Double> componentModernSwampHutFarm_vals;
	public static String componentModernSwampLargeHouse_string; public static ArrayList<Double> componentModernSwampLargeHouse_vals;
	public static String componentModernSwampHorribleSecret_string; public static ArrayList<Double> componentModernSwampHorribleSecret_vals;
	public static String componentModernSwampLibrary_string; public static ArrayList<Double> componentModernSwampLibrary_vals;
	public static String componentModernSwampMansion_string; public static ArrayList<Double> componentModernSwampMansion_vals;
	public static String componentModernSwampMasonHouse_string; public static ArrayList<Double> componentModernSwampMasonHouse_vals;
	public static String componentModernSwampMediumHouse1_string; public static ArrayList<Double> componentModernSwampMediumHouse1_vals;
	public static String componentModernSwampMediumHouse2_string; public static ArrayList<Double> componentModernSwampMediumHouse2_vals;
	public static String componentModernSwampShepherdHouse1_string; public static ArrayList<Double> componentModernSwampShepherdHouse1_vals;
	public static String componentModernSwampShepherdHouse2_string; public static ArrayList<Double> componentModernSwampShepherdHouse2_vals;
	public static String componentModernSwampSmallHouse1_string; public static ArrayList<Double> componentModernSwampSmallHouse1_vals;
	public static String componentModernSwampSmallHouse2_string; public static ArrayList<Double> componentModernSwampSmallHouse2_vals;
	public static String componentModernSwampSmallHouse3_string; public static ArrayList<Double> componentModernSwampSmallHouse3_vals;
	public static String componentModernSwampSmallHouse4_string; public static ArrayList<Double> componentModernSwampSmallHouse4_vals;
	public static String componentModernSwampSmallHouse5_string; public static ArrayList<Double> componentModernSwampSmallHouse5_vals;
	public static String componentModernSwampStable_string; public static ArrayList<Double> componentModernSwampStable_vals;
	public static String componentModernSwampTannery_string; public static ArrayList<Double> componentModernSwampTannery_vals;
	public static String componentModernSwampTemple_string; public static ArrayList<Double> componentModernSwampTemple_vals;
	public static String componentModernSwampToolSmithy_string; public static ArrayList<Double> componentModernSwampToolSmithy_vals;
	public static String componentModernSwampWeaponSmithy_string; public static ArrayList<Double> componentModernSwampWeaponSmithy_vals;
	public static String componentModernSwampWildFarm_string; public static ArrayList<Double> componentModernSwampWildFarm_vals;
	public static String componentModernSwampStreetDecor_string; public static ArrayList<Double> componentModernSwampStreetDecor_vals;
//	public static String componentModernSwampRoadAccent_string; public static ArrayList<Double> componentModernSwampRoadAccent_vals;
	
	public static String componentModernGroveAnimalCoop_string; public static ArrayList<Double> componentModernGroveAnimalCoop_vals;
	public static String componentModernGroveArmorerHouse1_string; public static ArrayList<Double> componentModernGroveArmorerHouse1_vals;
//	public static String componentModernGroveBigHouse1_string; public static ArrayList<Double> componentModernGroveBigHouse1_vals;
	public static String componentModernGroveButcherShop1_string; public static ArrayList<Double> componentModernGroveButcherShop1_vals;
	public static String componentModernGroveButcherShop2_string; public static ArrayList<Double> componentModernGroveButcherShop2_vals;
	public static String componentModernGroveCartographer1_string; public static ArrayList<Double> componentModernGroveCartographer1_vals;
	public static String componentModernGroveFisherCottage1_string; public static ArrayList<Double> componentModernGroveFisherCottage1_vals;
	public static String componentModernGroveFletcherHouse1_string; public static ArrayList<Double> componentModernGroveFletcherHouse1_vals;
	public static String componentModernGroveLibrary1_string; public static ArrayList<Double> componentModernGroveLibrary1_vals;
	public static String componentModernGroveLibrary2_string; public static ArrayList<Double> componentModernGroveLibrary2_vals;
	public static String componentModernGroveMansion_string; public static ArrayList<Double> componentModernGroveMansion_vals;
	public static String componentModernGroveMasonsHouse1_string; public static ArrayList<Double> componentModernGroveMasonsHouse1_vals;
	public static String componentModernGroveMediumHouse1_string; public static ArrayList<Double> componentModernGroveMediumHouse1_vals;
	public static String componentModernGroveMediumHouse2_string; public static ArrayList<Double> componentModernGroveMediumHouse2_vals;
//	public static String componentModernGroveMeetingPoint4_string; public static ArrayList<Double> componentModernGroveMeetingPoint4_vals;
//	public static String componentModernGroveMeetingPoint5_string; public static ArrayList<Double> componentModernGroveMeetingPoint5_vals;
	public static String componentModernGroveShepherdsHouse1_string; public static ArrayList<Double> componentModernGroveShepherdsHouse1_vals;
//	public static String componentModernGroveSmallFarm1_string; public static ArrayList<Double> componentModernGroveSmallFarm1_vals;
	public static String componentModernGroveSmallHouse1_string; public static ArrayList<Double> componentModernGroveSmallHouse1_vals;
	public static String componentModernGroveSmallHouse2_string; public static ArrayList<Double> componentModernGroveSmallHouse2_vals;
	public static String componentModernGroveSmallHouse3_string; public static ArrayList<Double> componentModernGroveSmallHouse3_vals;
	public static String componentModernGroveSmallHouse4_string; public static ArrayList<Double> componentModernGroveSmallHouse4_vals;
	public static String componentModernGroveSmallHouse5_string; public static ArrayList<Double> componentModernGroveSmallHouse5_vals;
	public static String componentModernGroveSmallHouse6_string; public static ArrayList<Double> componentModernGroveSmallHouse6_vals;
	public static String componentModernGroveSmallHouse7_string; public static ArrayList<Double> componentModernGroveSmallHouse7_vals;
	public static String componentModernGroveSmallHouse8_string; public static ArrayList<Double> componentModernGroveSmallHouse8_vals;
	public static String componentModernGroveStable1_string; public static ArrayList<Double> componentModernGroveStable1_vals;
	public static String componentModernGroveStable2_string; public static ArrayList<Double> componentModernGroveStable2_vals;
	public static String componentModernGroveTannery1_string; public static ArrayList<Double> componentModernGroveTannery1_vals;
	public static String componentModernGroveTemple1_string; public static ArrayList<Double> componentModernGroveTemple1_vals;
	public static String componentModernGroveTemple2_string; public static ArrayList<Double> componentModernGroveTemple2_vals;
	public static String componentModernGroveToolSmith1_string; public static ArrayList<Double> componentModernGroveToolSmith1_vals;
	public static String componentModernGroveWeaponsmith1_string; public static ArrayList<Double> componentModernGroveWeaponsmith1_vals;
	public static String componentModernGroveStreetDecor1_string; public static ArrayList<Double> componentModernGroveStreetDecor1_vals;
//	public static String componentModernGroveRoadAccent_string; public static ArrayList<Double> componentModernGroveRoadAccent_vals;

	// Decor
	public static boolean allowTaigaTroughs;
	public static boolean fillTroughsWithWater;
	public static boolean restrictTaigaTroughs;
	public static int villagePileRestrictionLevel;
/*	public static boolean decorPlainsLamp1; // Four torches on elevated stripped wood
	
	public static boolean decorDesertLamp1; // Torch on terracotta atop cut sandstone column
	
	public static boolean decorTaigaDecoration1; // Trough
	public static boolean decorTaigaDecoration2; // Large Boulder
	public static boolean decorTaigaDecoration3; // Small Boulder
	public static boolean decorTaigaDecoration4; // Medium Boulder
	public static boolean decorTaigaDecoration5; // Campfire
	public static boolean decorTaigaDecoration6; // Campfire over hay bin
	public static boolean decorTaigaDecoration7; // Torch on cobblestone wall
	
	public static boolean decorSavannaLampPost01; // Torch on a fence
	
	public static boolean decorSnowyLampPost1; // Two lanterns
	public static boolean decorSnowyLampPost02; // One lantern
	public static boolean decorSnowyLampPost03; // Four lanterns*/	
	
	// Misc new village stuff
	public static String[] componentVillageTypes;
	public static boolean replaceAnvils;
	public static boolean useModdedWoodenDoors;
	public static boolean spawnModdedVillagers;
	public static boolean spawnVillagersInResidences;
	public static boolean spawnVillagersInTownCenters;
	public static boolean nameVillageHorses;
	public static boolean cleanDroppedItems;
	public static int villageAnimalRestrictionLevel;
	
	
	// =================================================== //
	// === Variables used to set structure frequencies === //
	// =================================================== //
	
	// These are the average values of the weightings for these structures in 1.19.
	// The default structure weight should be multiplied by the 1.19 weight divided by this average
	public static final float plainsAverageStructureWeight = 77F/36; // 2.139
	public static final float desertAverageStructureWeight = 67F/28; // 2.393
	public static final float taigaAverageStructureWeight = 70F/27; // 2.593
	public static final float savannaAverageStructureWeight = 76F/31; // 2.452
	public static final float snowyAverageStructureWeight = 62F/30; // 2.067
	public static final float jungleAverageStructureWeight = 71F/37; // 1.919
	public static final float swampAverageStructureWeight = 68F/29; // 2.345
	public static final float groveAverageStructureWeight = plainsAverageStructureWeight;
	
	// Statistics derived from the street structures and their attachments
	
	public static final int plainsStreets = 49; // 16 individual streets
	public static final int desertStreets = 35; // 11 individual streets
	public static final int taigaStreets = 49; // 16 individual streets
	public static final int savannaStreets = 56; // 19 individual streets
	public static final int snowyStreets = 47; // 16 individual streets
	public static final int jungleStreets = 49; // Median of vanilla
	public static final int swampStreets = 47; // Mean of vanilla
	public static final int groveStreets = plainsStreets;

	public static final int plainsEndcaps = 4;
	public static final int desertEndcaps = 2;
	public static final int taigaEndcaps = 4; // 0 Taiga-specific endcaps
	public static final int savannaEndcaps = 5; // 1 Savanna-specific endcap
	public static final int snowyEndcaps = 4; // 0 Snowy-specific endcaps
	public static final int jungleEndcaps = 4; // Median of vanilla
	public static final int swampEndcaps = 4; // Mean of vanilla
	public static final int groveEndcaps = plainsEndcaps;
	
	//==========================

	public static final int plainsNewStreetAttachments = 
			  (2-1)*2 // corner_01
			+ (2-1)*2 // corner_02
			+ (2-1)*2 // corner_03
			+ (3-1)*2 // crossroad_01
			+ (4-1)*1 // crossroad_02
			+ (4-1)*2 // crossroad_03
			+ (3-1)*2 // crossroad_04
			+ (4-1)*2 // crossroad_05
			+ (4-1)*2 // crossroad_06
			+ (2-1)*4 // straight_01
			+ (2-1)*4 // straight_02
			+ (2-1)*7 // straight_03
			+ (2-1)*7 // straight_04
			+ (2-1)*3 // straight_05
			+ (2-1)*4 // straight_06
			+ (2-1)*3 // turn_01
			+ (1-1)*1 // terminator_01
			+ (1-1)*1 // terminator_02
			+ (1-1)*1 // terminator_03
			+ (1-1)*1 // terminator_04
			; // 67
	public static final int desertNewStreetAttachments = 
			  (2-1)*3 // corner_01
			+ (2-1)*3 // corner_02
			+ (3-1)*3 // crossroad_01
			+ (4-1)*3 // crossroad_02
			+ (4-1)*3 // crossroad_03
			+ (2-1)*4 // square_01
			+ (1-1)*4 // square_02
			+ (2-1)*3 // straight_01
			+ (2-1)*3 // straight_02
			+ (2-1)*3 // straight_03
			+ (2-1)*3 // turn_01
			+ (1-1)*1 // terminator_01
			+ (1-1)*1 // terminator_02
			; // 46
	public static final int taigaNewStreetAttachments = 
			  (2-1)*2 // corner_01
			+ (2-1)*2 // corner_02
			+ (2-1)*2 // corner_03
			+ (3-1)*1 // crossroad_01
			+ (4-1)*1 // crossroad_02
			+ (4-1)*2 // crossroad_03
			+ (3-1)*2 // crossroad_04
			+ (4-1)*2 // crossroad_05
			+ (4-1)*2 // crossroad_06
			+ (2-1)*4 // straight_01
			+ (2-1)*4 // straight_02
			+ (2-1)*4 // straight_03
			+ (2-1)*7 // straight_04
			+ (2-1)*7 // straight_05
			+ (2-1)*4 // straight_06
			+ (2-1)*3 // turn_01
			+ (1-1)*1 // terminator_01 (uses Plains version)
			+ (1-1)*1 // terminator_02 (uses Plains version)
			+ (1-1)*1 // terminator_03 (uses Plains version)
			+ (1-1)*1 // terminator_04 (uses Plains version)
			; // 66
	public static final int savannaNewStreetAttachments = 
			  (2-1)*2 // corner_01
			+ (2-1)*2 // corner_03
			+ (4-1)*1 // crossroad_02
			+ (4-1)*2 // crossroad_03
			+ (3-1)*2 // crossroad_04
			+ (4-1)*2 // crossroad_05
			+ (4-1)*2 // crossroad_06
			+ (4-1)*2 // crossroad_07
			+ (3-1)*2 // split_01
			+ (3-1)*2 // split_02
			+ (2-1)*4 // straight_02
			+ (2-1)*7 // straight_04
			+ (2-1)*3 // straight_05
			+ (2-1)*4 // straight_06
			+ (2-1)*4 // straight_08
			+ (2-1)*4 // straight_09
			+ (2-1)*4 // straight_10
			+ (2-1)*4 // straight_11
			+ (2-1)*3 // turn_01
			+ (1-1)*1 // terminator_01 (uses Plains version)
			+ (1-1)*1 // terminator_02 (uses Plains version)
			+ (1-1)*1 // terminator_03 (uses Plains version)
			+ (1-1)*1 // terminator_04 (uses Plains version)
			+ (1-1)*1 // terminator_05
			; // 80
	public static final int snowyNewStreetAttachments = 
			  (2-1)*2 // corner_01
			+ (2-1)*2 // corner_02
			+ (2-1)*2 // corner_03
			+ (3-1)*0 // crossroad_01
			+ (4-1)*1 // crossroad_02
			+ (4-1)*2 // crossroad_03
			+ (3-1)*2 // crossroad_04
			+ (4-1)*2 // crossroad_05
			+ (4-1)*2 // crossroad_06
			+ (1-1)*2 // square_01
			+ (2-1)*4 // straight_01
			+ (2-1)*4 // straight_02
			+ (2-1)*4 // straight_03
			+ (2-1)*7 // straight_04
			+ (2-1)*4 // straight_06
			+ (2-1)*4 // straight_08
			+ (2-1)*3 // turn_01
			+ (1-1)*1 // terminator_01 (uses Plains version)
			+ (1-1)*1 // terminator_02 (uses Plains version)
			+ (1-1)*1 // terminator_03 (uses Plains version)
			+ (1-1)*1 // terminator_04 (uses Plains version)
			; // 61
	public static final int jungleNewStreetAttachments = 66; // Median of vanilla
	public static final int swampNewStreetAttachments = 64; // Mean of vanilla
	public static final int groveNewStreetAttachments = plainsNewStreetAttachments;
			
	public static final int plainsTotalStreetWeight = 
			  2*2 // corner_01
			+ 2*2 // corner_02
			+ 2*2 // corner_03
			+ 3*2 // crossroad_01
			+ 4*1 // crossroad_02
			+ 4*2 // crossroad_03
			+ 3*2 // crossroad_04
			+ 4*2 // crossroad_05
			+ 4*2 // crossroad_06
			+ 2*4 // straight_01
			+ 2*4 // straight_02
			+ 2*7 // straight_03
			+ 2*7 // straight_04
			+ 2*3 // straight_05
			+ 2*4 // straight_06
			+ 2*3 // turn_01
			+ 1*1 // terminator_01
			+ 1*1 // terminator_02
			+ 1*1 // terminator_03
			+ 1*1 // terminator_04
			; // 120
	public static final int desertTotalStreetWeight = 
			  2*3 // corner_01
			+ 2*3 // corner_02
			+ 3*3 // crossroad_01
			+ 4*3 // crossroad_02
			+ 4*3 // crossroad_03
			+ 2*4 // square_01
			+ 1*4 // square_02
			+ 2*3 // straight_01
			+ 2*3 // straight_02
			+ 2*3 // straight_03
			+ 2*3 // turn_01
			+ 1*1 // terminator_01
			+ 1*1 // terminator_02
			; // 83
	public static final int taigaTotalStreetWeight = 
			  2*2 // corner_01
			+ 2*2 // corner_02
			+ 2*2 // corner_03
			+ 3*1 // crossroad_01
			+ 4*1 // crossroad_02
			+ 4*2 // crossroad_03
			+ 3*2 // crossroad_04
			+ 4*2 // crossroad_05
			+ 4*2 // crossroad_06
			+ 2*4 // straight_01
			+ 2*4 // straight_02
			+ 2*4 // straight_03
			+ 2*7 // straight_04
			+ 2*7 // straight_05
			+ 2*4 // straight_06
			+ 2*3 // turn_01
			+ 1*1 // terminator_01 (uses Plains version)
			+ 1*1 // terminator_02 (uses Plains version)
			+ 1*1 // terminator_03 (uses Plains version)
			+ 1*1 // terminator_04 (uses Plains version)
			; // 119
	public static final int savannaTotalStreetWeight = 
			  2*2 // corner_01
			+ 2*2 // corner_03
			+ 4*1 // crossroad_02
			+ 4*2 // crossroad_03
			+ 3*2 // crossroad_04
			+ 4*2 // crossroad_05
			+ 4*2 // crossroad_06
			+ 4*2 // crossroad_07
			+ 3*2 // split_01
			+ 3*2 // split_02
			+ 2*4 // straight_02
			+ 2*7 // straight_04
			+ 2*3 // straight_05
			+ 2*4 // straight_06
			+ 2*4 // straight_08
			+ 2*4 // straight_09
			+ 2*4 // straight_10
			+ 2*4 // straight_11
			+ 2*3 // turn_01
			+ 1*1 // terminator_01 (uses Plains version)
			+ 1*1 // terminator_02 (uses Plains version)
			+ 1*1 // terminator_03 (uses Plains version)
			+ 1*1 // terminator_04 (uses Plains version)
			+ 1*1 // terminator_05
			; // 141
	public static final int snowyTotalStreetWeight = 
			  2*2 // corner_01
			+ 2*2 // corner_02
			+ 2*2 // corner_03
			+ 3*0 // crossroad_01
			+ 4*1 // crossroad_02
			+ 4*2 // crossroad_03
			+ 3*2 // crossroad_04
			+ 4*2 // crossroad_05
			+ 4*2 // crossroad_06
			+ 1*2 // square_01
			+ 2*4 // straight_01
			+ 2*4 // straight_02
			+ 2*4 // straight_03
			+ 2*7 // straight_04
			+ 2*4 // straight_06
			+ 2*4 // straight_08
			+ 2*3 // turn_01
			+ 1*1 // terminator_01 (uses Plains version)
			+ 1*1 // terminator_02 (uses Plains version)
			+ 1*1 // terminator_03 (uses Plains version)
			+ 1*1 // terminator_04 (uses Plains version)
			; // 112
	public static final int jungleTotalStreetWeight = 119; // Median of vanilla
	public static final int swampTotalStreetWeight = 115; // Mean of vanilla
	public static final int groveTotalStreetWeight = plainsTotalStreetWeight;
	
	public static final int plainsHouseAttachments = 
			  1*2 // corner_01
			+ 1*2 // corner_02
			+ 0*2 // corner_03
			+ 3*2 // crossroad_01
			+ 0*1 // crossroad_02
			+ 1*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 0*2 // crossroad_06
			+ 0*4 // straight_01
			+ 1*4 // straight_02
			+ 1*7 // straight_03
			+ 1*7 // straight_04
			+ 1*3 // straight_05
			+ 1*4 // straight_06
			+ 2*3 // turn_01
			+ 0*1 // terminator_01
			+ 0*1 // terminator_02
			+ 0*1 // terminator_03
			+ 0*1 // terminator_04
			; // 43
	public static final int desertHouseAttachments = 
			  1*3 // corner_01
			+ 0*3 // corner_02
			+ 4*3 // crossroad_01
			+ 0*3 // crossroad_02
			+ 0*3 // crossroad_03
			+ 3*3 // square_01
			+ 3*3 // square_02
			+ 3*4 // straight_01
			+ 3*4 // straight_02
			+ 0*3 // straight_03
			+ 0*3 // turn_01
			+ 0*1 // terminator_01
			+ 0*1 // terminator_02
			; // 57
	public static final int taigaHouseAttachments = 
			  1*2 // corner_01
			+ 1*2 // corner_02
			+ 0*2 // corner_03
			+ 3*1 // crossroad_01
			+ 0*1 // crossroad_02
			+ 1*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 0*2 // crossroad_06
			+ 0*4 // straight_01
			+ 1*4 // straight_02
			+ 1*4 // straight_03
			+ 1*7 // straight_04
			+ 1*7 // straight_05
			+ 6*4 // straight_06
			+ 2*3 // turn_01
			+ 0*1 // terminator_01 (uses Plains version)
			+ 0*1 // terminator_02 (uses Plains version)
			+ 0*1 // terminator_03 (uses Plains version)
			+ 0*1 // terminator_04 (uses Plains version)
			; // 61
	public static final int savannaHouseAttachments = 
			  2*2 // corner_01
			+ 0*2 // corner_03
			+ 0*1 // crossroad_02
			+ 1*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 0*2 // crossroad_06
			+ 1*2 // crossroad_07
			+ 0*2 // split_01
			+ 1*2 // split_02
			+ 2*4 // straight_02
			+ 1*7 // straight_04
			+ 1*3 // straight_05
			+ 0*4 // straight_06
			+ 0*4 // straight_08
			+ 4*4 // straight_09
			+ 0*4 // straight_10
			+ 1*4 // straight_11
			+ 2*3 // turn_01
			+ 0*1 // terminator_01 (uses Plains version)
			+ 0*1 // terminator_02 (uses Plains version)
			+ 0*1 // terminator_03 (uses Plains version)
			+ 0*1 // terminator_04 (uses Plains version)
			+ 1*1 // terminator_05
			; // 55
	public static final int snowyHouseAttachments = 
			  1*2 // corner_01
			+ 1*2 // corner_02
			+ 0*2 // corner_03
			+ 3*0 // crossroad_01
			+ 3*1 // crossroad_02
			+ 2*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 0*2 // crossroad_06
			+ 2*2 // square_01
			+ 0*4 // straight_01
			+ 1*4 // straight_02
			+ 1*4 // straight_03
			+ 1*7 // straight_04
			+ 6*4 // straight_06
			+ 1*4 // straight_08
			+ 2*3 // turn_01
			+ 0*1 // terminator_01 (uses Plains version)
			+ 0*1 // terminator_02 (uses Plains version)
			+ 0*1 // terminator_03 (uses Plains version)
			+ 0*1 // terminator_04 (uses Plains version)
			; // 64
	public static final int jungleHouseAttachments = 57; // Median of vanilla
	public static final int swampHouseAttachments = 56; // Mean of vanilla
	public static final int groveHouseAttachments = plainsHouseAttachments;
			
	public static final int plainsDecorPlacements = 
			  5*2 // corner_01
			+ 0*2 // corner_02
			+ 0*2 // corner_03
			+ 1*2 // crossroad_01
			+ 5*1 // crossroad_02
			+ 2*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 1*2 // crossroad_06
			+ 5*4 // straight_01
			+ 0*4 // straight_02
			+ 0*7 // straight_03
			+ 0*7 // straight_04
			+ 0*3 // straight_05
			+ 0*4 // straight_06
			+ 0*3 // turn_01
			+ 0*1 // terminator_01
			+ 0*1 // terminator_02
			+ 0*1 // terminator_03
			+ 0*1 // terminator_04
			; // 43
	public static final int desertDecorPlacements = 
			  1*3 // corner_01
			+ 1*3 // corner_02
			+ 2*3 // crossroad_01
//			+ 3*3 // crossroad_02
			+ 0*3 // crossroad_03
//			+ 2*3 // square_01
			+ 2*3 // square_02
			+ 2*4 // straight_01
			+ 2*4 // straight_02
			+ 0*3 // straight_03
			+ 1*3 // turn_01
			+ 0*1 // terminator_01
			+ 1*1 // terminator_02
			; // 38 (not counting the commented-out ones)
	public static final int taigaDecorPlacements = 
			  5*2 // corner_01
			+ 1*2 // corner_02
			+ 0*2 // corner_03
			+ 1*1 // crossroad_01
			+ 5*1 // crossroad_02
			+ 2*2 // crossroad_03
			+ 1*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 1*2 // crossroad_06
			+ 5*4 // straight_01
			+ 2*4 // straight_02
			+ 0*4 // straight_03
			+ 1*7 // straight_04
			+ 2*7 // straight_05
			+ 3*4 // straight_06
			+ 0*3 // turn_01
			+ 0*1 // terminator_01 (uses Plains version)
			+ 0*1 // terminator_02 (uses Plains version)
			+ 0*1 // terminator_03 (uses Plains version)
			+ 0*1 // terminator_04 (uses Plains version)
			; // 87
	public static final int savannaDecorPlacements = 
			  5*2 // corner_01
			+ 0*2 // corner_03
			+ 2*1 // crossroad_02
			+ 3*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 1*2 // crossroad_06
//			+ 3*2 // crossroad_07
			+ 1*2 // split_01
			+ 0*2 // split_02
			+ 0*4 // straight_02
			+ 0*7 // straight_04
			+ 0*3 // straight_05
//			+ 2*4 // straight_06
			+ 3*4 // straight_08
			+ 2*4 // straight_09
			+ 0*4 // straight_10
//			+ 0*4 // straight_11
			+ 0*3 // turn_01
			+ 0*1 // terminator_01 (uses Plains version)
			+ 0*1 // terminator_02 (uses Plains version)
			+ 0*1 // terminator_03 (uses Plains version)
			+ 0*1 // terminator_04 (uses Plains version)
			+ 3*1 // terminator_05
			; // 45 (not counting the commented-out ones)
	public static final int snowyDecorPlacements = 
			  6*2 // corner_01
			+ 0*2 // corner_02
			+ 0*2 // corner_03
			+ 1*1 // crossroad_01
			+ 8*2 // crossroad_02
			+ 4*2 // crossroad_03
			+ 0*2 // crossroad_04
			+ 0*2 // crossroad_05
			+ 1*2 // crossroad_06
			+ 2*2 // square_01
			+ 5*4 // straight_01
			+ 0*4 // straight_02
			+ 2*4 // straight_03
			+ 2*7 // straight_04
			+ 3*4 // straight_06
			+ 2*4 // straight_08
			+ 1*3 // turn_01
			+ 0*1 // terminator_01 (uses Plains version)
			+ 0*1 // terminator_02 (uses Plains version)
			+ 0*1 // terminator_03 (uses Plains version)
			+ 0*1 // terminator_04 (uses Plains version)
			; // 108
	public static final int jungleDecorPlacements = 45; // Median of vanilla
	public static final int swampDecorPlacements = 64; // Mean of vanilla
	public static final int groveDecorPlacements = plainsDecorPlacements;
			
	public static final double plainsStreetToHouseRatio = (double)(plainsNewStreetAttachments - (plainsStreets + plainsEndcaps))/plainsHouseAttachments;
	public static final double plainsDecorToHouseRatio = (double)plainsDecorPlacements/plainsHouseAttachments; // 43/43
	public static final double averagePlainsStreetWeight = 49D/16;
	
	public static final double desertStreetToHouseRatio = (double)(desertNewStreetAttachments - (desertStreets + desertEndcaps))/desertHouseAttachments; // 17 house attachments and 28 street attachments across 11 streets and 2 street endcaps = (28-(11+2))/17 = 15/17
	public static final double desertDecorToHouseRatio = (double)desertDecorPlacements/desertHouseAttachments; // 38/57
	public static final double averageDesertStreetWeight = 35D/11;
	
	public static final double taigaStreetToHouseRatio = (double)(taigaNewStreetAttachments - (taigaStreets + taigaEndcaps))/taigaHouseAttachments;
	public static final double taigaDecorToHouseRatio = (double)taigaDecorPlacements/taigaHouseAttachments; // 87/61
	public static final double averageTaigaStreetWeight = 49D/16;
	
	public static final double savannaStreetToHouseRatio = (double)(savannaNewStreetAttachments - (savannaStreets + savannaEndcaps))/savannaHouseAttachments; // 17 house attachments and 51 street attachments across 19 streets and 1 street endcaps = (51-(19+1))/17 = 31/17
	public static final double savannaDecorToHouseRatio = (double)savannaDecorPlacements/savannaHouseAttachments; // 45/55
	public static final double averageSavannaStreetWeight = 56D/19;
	
	public static final double snowyStreetToHouseRatio = (double)(snowyNewStreetAttachments - (snowyStreets + snowyEndcaps))/snowyHouseAttachments;
	public static final double snowyDecorToHouseRatio = (double)snowyDecorPlacements/snowyHouseAttachments; // 108/64 
	public static final double averageSnowyStreetWeight = 47D/16;
	
	public static final double jungleStreetToHouseRatio = (double)(jungleNewStreetAttachments - (jungleStreets + jungleEndcaps))/jungleHouseAttachments; // Arbitrary
	public static final double jungleDecorToHouseRatio = (double)jungleDecorPlacements/jungleHouseAttachments; // 45/57 // Arbitrary
	public static final double averageJungleStreetWeight = 49D/16; // Median of vanilla
	
	public static final double swampStreetToHouseRatio = (double)(swampNewStreetAttachments - (swampStreets + swampEndcaps))/swampHouseAttachments; // Arbitrary
	public static final double swampDecorToHouseRatio = (double)swampDecorPlacements/swampHouseAttachments; // 64/56 // Arbitrary
	public static final double averageSwampStreetWeight = 47.2D/15.6; // Mean of vanilla
	
	public static final double groveStreetToHouseRatio = (double)(groveNewStreetAttachments - (groveStreets + groveEndcaps))/groveHouseAttachments;
	public static final double groveDecorToHouseRatio = (double)groveDecorPlacements/groveHouseAttachments; 
	public static final double averageGroveStreetWeight = averagePlainsStreetWeight;
	
	public static final ArrayList<Double> modernPlainsDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.PLAINS_NONCENTER_STRUCTURES_NUMBER), //= 0.2088 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains) 
			((23D/91) * 9D/BannerGenerator.PLAINS_NONCENTER_STRUCTURES_NUMBER), //= 0.0632 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains)
			((112D/91) * 9D/BannerGenerator.PLAINS_NONCENTER_STRUCTURES_NUMBER), //= 0.3077 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains)
			((184D/91) * 9D/BannerGenerator.PLAINS_NONCENTER_STRUCTURES_NUMBER) //= 0.5055 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains)
			)); // All modern buildings will default to these values
	
	public static final ArrayList<Double> modernDesertDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER), //= 0.2684 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern desert buildings (9 legacy / 28 desert) 
			((23D/91) * 9D/BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER), //= 0.0812 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern desert buildings (9 legacy / 28 desert)
			((112D/91) * 9D/BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER), //= 0.3956 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern desert buildings (9 legacy / 28 desert)
			((184D/91) * 9D/BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER) //= 0.6499 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern desert buildings (9 legacy / 28 desert)
			)); // All modern buildings will default to these values
	
	public static final ArrayList<Double> modernTaigaDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.TAIGA_NONCENTER_STRUCTURES_NUMBER), //= 0.2784 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern taiga buildings (9 legacy / 27 taiga) 
			((23D/91) * 9D/BannerGenerator.TAIGA_NONCENTER_STRUCTURES_NUMBER), //= 0.0842 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern taiga buildings (9 legacy / 27 taiga)
			((112D/91) * 9D/BannerGenerator.TAIGA_NONCENTER_STRUCTURES_NUMBER), //= 0.4103 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern taiga buildings (9 legacy / 27 taiga)
			((184D/91) * 9D/BannerGenerator.TAIGA_NONCENTER_STRUCTURES_NUMBER) //= 0.6740 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern taiga buildings (9 legacy / 27 taiga)
			)); // All modern buildings will default to these values
	
	public static final ArrayList<Double> modernSavannaDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER), //= 0.2425 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern savanna buildings (9 legacy / 31 savanna) 
			((23D/91) * 9D/BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER), //= 0.0734 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern savanna buildings (9 legacy / 31 savanna)
			((112D/91) * 9D/BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER), //= 0.3573 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern savanna buildings (9 legacy / 31 savanna)
			((184D/91) * 9D/BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER) //= 0.5870 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern savanna buildings (9 legacy / 31 savanna)
			)); // All modern buildings will default. to these values
	
	public static final ArrayList<Double> modernSnowyDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.SNOWY_NONCENTER_STRUCTURES_NUMBER), //= 0.2505 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern snowy buildings (9 legacy / 30 snowy) 
			((23D/91) * 9D/BannerGenerator.SNOWY_NONCENTER_STRUCTURES_NUMBER), //= 0.0758 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern snowy buildings (9 legacy / 30 snowy)
			((112D/91) * 9D/BannerGenerator.SNOWY_NONCENTER_STRUCTURES_NUMBER), //= 0.3692 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern snowy buildings (9 legacy / 30 snowy)
			((184D/91) * 9D/BannerGenerator.SNOWY_NONCENTER_STRUCTURES_NUMBER) //= 0.6066 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern snowy buildings (9 legacy / 30 snowy)
			)); // All modern buildings will default to these values
	
	public static final ArrayList<Double> modernJungleDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER), //= 0.2148 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern jungle buildings (9 legacy / 35 jungle) 
			((23D/91) * 9D/BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER), //= 0.0650 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern jungle buildings (9 legacy / 35 jungle)
			((112D/91) * 9D/BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER), //= 0.3165 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern jungle buildings (9 legacy / 35 jungle)
			((184D/91) * 9D/BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER) //= 0.5199 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern jungle buildings (9 legacy / 35 jungle)
			)); // All modern buildings will default to these values
	
	public static final ArrayList<Double> modernSwampDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.SWAMP_NONCENTER_STRUCTURES_NUMBER), //= 0.2684 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern swamp buildings (9 legacy / 28 swamp) 
			((23D/91) * 9D/BannerGenerator.SWAMP_NONCENTER_STRUCTURES_NUMBER), //= 0.0812 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern swamp buildings (9 legacy / 28 swamp)
			((112D/91) * 9D/BannerGenerator.SWAMP_NONCENTER_STRUCTURES_NUMBER), //= 0.3956 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern swamp buildings (9 legacy / 28 swamp)
			((184D/91) * 9D/BannerGenerator.SWAMP_NONCENTER_STRUCTURES_NUMBER) //= 0.6499 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern swamp buildings (9 legacy / 28 swamp)
			)); // All modern buildings will default to these values
	
	public static final ArrayList<Double> modernGroveDefaults = new ArrayList<Double>(Arrays.asList(
			(91D/9), //= 10.1111 - The averaged weight value (a) of the nine legacy vanilla buildings
			
			((76D/91) * 9D/BannerGenerator.GROVE_NONCENTER_STRUCTURES_NUMBER), //= 0.2148 - The average of vanilla building (b) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains) 
			((23D/91) * 9D/BannerGenerator.GROVE_NONCENTER_STRUCTURES_NUMBER), //= 0.0650 - The average of vanilla building (c) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains)
			((112D/91) * 9D/BannerGenerator.GROVE_NONCENTER_STRUCTURES_NUMBER), //= 0.3165 - The average of vanilla building (d) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains)
			((184D/91) * 9D/BannerGenerator.GROVE_NONCENTER_STRUCTURES_NUMBER) //= 0.5200 - The average of vanilla building (e) values, weighted by (a), then normalized by the average count of modern plains buildings (9 legacy / 36 plains)
			)); // All modern buildings will default to these values
	
	
	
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
		// --- New Villages --- //
		
		newVillageGenerator = config.getBoolean("Activate New Village Generator", Configuration.CATEGORY_GENERAL, true, "Use replacement village generation system. You may need to deactivate village generation from other mods. All other settings in this section require this to be true.");
		
		// --- Village Size stuff --- //
		newVillageSizeMinimum = config.getFloat("Village Size: Minimum", Configuration.CATEGORY_GENERAL, 1.0F, 1, 5, "Lower limit for the randomly-selected size of a village. Vanilla is 1.");
		newVillageSizeMaximum = config.getFloat("Village Size: Maximum", Configuration.CATEGORY_GENERAL, 1.0F, 1, 5, "Upper limit for the randomly-selected size of a village. Vanilla is 1.");
		
		// If someone was an idiot and made Minimum greater than Maximum, fix that
		if (newVillageSizeMinimum > newVillageSizeMaximum)
		{
			LogHelper.error("Minimum village size can't be higher than maximum! Swapping values.");
			float hanoi = newVillageSizeMinimum;
			newVillageSizeMinimum = newVillageSizeMaximum;
			newVillageSizeMaximum = hanoi;
		}
		
		newVillageSizeNormalOrder = config.getInt("Village Size: Normal Order", Configuration.CATEGORY_GENERAL, 1, 1, 5, "Village size is drawn from a convolution of this many uniform distributions."
				+ " \nA value of 1 is uniform: all values in the range are equally likely. A value of 2 is triangular."
				+ " \nIncreasing this more narrowly centers the distribution around the value entered for Mode.");
		newVillageSizeMode = config.getFloat("Village Size: Mode", Configuration.CATEGORY_GENERAL, 1.0F, 1, 10,
				"Peak of the distribution for the randomly-selected size of a village: the most probable village size. "
				+ "Irrelevant for Normal Order of 1 or when Maximum and Minimum are equal. "
				+ "Must be in the range of [Minimum, Maximum].");
		
		// If someone put Mode outside of the range, let them know
		if (newVillageSizeMode < newVillageSizeMinimum || newVillageSizeMode > newVillageSizeMaximum)
		{
			LogHelper.error("Village Size: Mode can't be outside of the range [minimum, maximum]. Setting to the midpoint between these.");
			newVillageSizeMode = (newVillageSizeMinimum + newVillageSizeMaximum)/2F;
		}
		
		newVillageSpacingMedian = config.getInt("Village Spacing: Median", Configuration.CATEGORY_GENERAL, 20, 1, 100, "Median distance between villages. Vanilla is 20.");
		newVillageSpacingSpread = config.getInt("Village Spacing: Range", Configuration.CATEGORY_GENERAL, 12, 1, 100, "Variation in distances between villages. Must be lower than Median value. Vanilla is 12.");
		noVillagesRadius = config.getInt("Village Spacing: Village-Free Radius", Configuration.CATEGORY_GENERAL, 0, 0, 100000, "No villages will spawn less than this many chunks from world origin (0, 0).");
		//farmPumpkins  = config.getBoolean("Pumpkin and Melon Crops", Configuration.CATEGORY_GENERAL, true, "Farms can have pumpkins and melons generate in them");
		
		
		ArrayList<Double> ald; // For setting default values as integer lists
		
		// Legacy Village components
		ald = new ArrayList<Double>(Arrays.asList(0D,1D,2D,2D,4D));
		componentLegacyHouse4Garden_string = config.getString((new StringBuilder()).append(componentLegacy).append("Small House").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"4.0");
		componentLegacyHouse4Garden_vals = parseDoubleArray(componentLegacyHouse4Garden_string, ald);
		
		ald = new ArrayList<Double>(Arrays.asList(0D,1D,0D,1D,1D));
		componentLegacyChurch_string = config.getString((new StringBuilder()).append(componentLegacy).append("Church").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"20.0");
		componentLegacyChurch_vals = parseDoubleArray(componentLegacyChurch_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,1D,0D,1D,2D));
		componentLegacyHouse1_string = config.getString((new StringBuilder()).append(componentLegacy).append("Library").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"20.0");
		componentLegacyHouse1_vals = parseDoubleArray(componentLegacyHouse1_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,1D,2D,3D,5D));
		componentLegacyWoodHut_string = config.getString((new StringBuilder()).append(componentLegacy).append("Hut").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"3.0");
		componentLegacyWoodHut_vals = parseDoubleArray(componentLegacyWoodHut_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,1D,0D,1D,2D));
		componentLegacyHall_string = config.getString((new StringBuilder()).append(componentLegacy).append("Butcher Shop").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"15.0");
		componentLegacyHall_vals = parseDoubleArray(componentLegacyHall_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,1D,1D,1D,4D));
		componentLegacyField1_string = config.getString((new StringBuilder()).append(componentLegacy).append("Large Farm").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"3.0");
		componentLegacyField1_vals = parseDoubleArray(componentLegacyField1_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,1D,2D,2D,4D));
		componentLegacyField2_string = config.getString((new StringBuilder()).append(componentLegacy).append("Small Farm").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"3.0");
		componentLegacyField2_vals = parseDoubleArray(componentLegacyField2_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,0D,0D,1D,1D));
		componentLegacyHouse2_string = config.getString((new StringBuilder()).append(componentLegacy).append("Smithy").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"15.0");
		componentLegacyHouse2_vals = parseDoubleArray(componentLegacyHouse2_string, ald);

		ald = new ArrayList<Double>(Arrays.asList(0D,1D,0D,2D,3D));
		componentLegacyHouse3_string = config.getString((new StringBuilder()).append(componentLegacy).append("Large House").toString(), Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(ald), generationStatsForL+"8.0");
		componentLegacyHouse3_vals = parseDoubleArray(componentLegacyHouse3_string, ald);
		
		// Modern Village components
		
		// Town centers
		componentModernPlainsFountain = config.getInt((new StringBuilder()).append(componentModern).append(plainsSpace).append(townCenter).append("Fountain").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Plains village's town center instead of other Plains town centers. Set to 0 to disable.");
		
		componentModernPlainsWell = config.getInt((new StringBuilder()).append(componentModern).append(plainsSpace).append(townCenter).append("Well").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Plains village's town center instead of other Plains town centers. Set to 0 to disable.");
		
		componentModernPlainsMarket = config.getInt((new StringBuilder()).append(componentModern).append(plainsSpace).append(townCenter).append("Market").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Plains village's town center instead of other Plains town centers. Set to 0 to disable.");
		
		componentModernPlainsOakTree = config.getInt((new StringBuilder()).append(componentModern).append(plainsSpace).append(townCenter).append("Oak Tree").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Plains village's town center instead of other Plains town centers. Set to 0 to disable.");
		
		componentModernDesertFountain = config.getInt((new StringBuilder()).append(componentModern).append(desertSpace).append(townCenter).append("Fountain").toString(), Configuration.CATEGORY_GENERAL, 2, 0, 10000,
				"Weighted chance to select this component as a Desert village's town center instead of other Desert town centers. Set to 0 to disable.");
		
		componentModernDesertWell = config.getInt((new StringBuilder()).append(componentModern).append(desertSpace).append(townCenter).append("Well").toString(), Configuration.CATEGORY_GENERAL, 2, 0, 10000,
				"Weighted chance to select this component as a Desert village's town center instead of other Desert town centers. Set to 0 to disable.");
		
		componentModernDesertMarket = config.getInt((new StringBuilder()).append(componentModern).append(desertSpace).append(townCenter).append("Market").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Desert village's town center instead of other Desert town centers. Set to 0 to disable.");
		
		componentModernTaigaSquare = config.getInt((new StringBuilder()).append(componentModern).append(taigaSpace).append(townCenter).append("Square").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Taiga village's town center instead of other Taiga town centers. Set to 0 to disable.");
		
		componentModernTaigaWell = config.getInt((new StringBuilder()).append(componentModern).append(taigaSpace).append(townCenter).append("Well").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Taiga village's town center instead of other Taiga town centers. Set to 0 to disable.");
		
		componentModernSavannaMarket = config.getInt((new StringBuilder()).append(componentModern).append(savannaSpace).append(townCenter).append("Market").toString(), Configuration.CATEGORY_GENERAL, 2, 0, 10000,
				"Weighted chance to select this component as a Savanna village's town center instead of other Savanna town centers. Set to 0 to disable.");
		
		componentModernSavannaFountain = config.getInt((new StringBuilder()).append(componentModern).append(savannaSpace).append(townCenter).append("Fountain").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Savanna village's town center instead of other Savanna town centers. Set to 0 to disable.");
		
		componentModernSavannaDoubleWell = config.getInt((new StringBuilder()).append(componentModern).append(savannaSpace).append(townCenter).append("Double Well").toString(), Configuration.CATEGORY_GENERAL, 3, 0, 10000,
				"Weighted chance to select this component as a Savanna village's town center instead of other Savanna town centers. Set to 0 to disable.");
		
		componentModernSavannaWell = config.getInt((new StringBuilder()).append(componentModern).append(savannaSpace).append(townCenter).append("Well").toString(), Configuration.CATEGORY_GENERAL, 3, 0, 10000,
				"Weighted chance to select this component as a Savanna village's town center instead of other Savanna town centers. Set to 0 to disable.");
		
		componentModernSnowyIceSpire = config.getInt((new StringBuilder()).append(componentModern).append(snowySpace).append(townCenter).append("Ice Spire").toString(), Configuration.CATEGORY_GENERAL, 2, 0, 10000,
				"Weighted chance to select this component as a Snowy village's town center instead of other Snowy town centers. Set to 0 to disable.");
		
		componentModernSnowyFountain = config.getInt((new StringBuilder()).append(componentModern).append(snowySpace).append(townCenter).append("Fountain").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Snowy village's town center instead of other Snowy town centers. Set to 0 to disable.");
		
		componentModernSnowyPavilion = config.getInt((new StringBuilder()).append(componentModern).append(snowySpace).append(townCenter).append("Pavilion").toString(), Configuration.CATEGORY_GENERAL, 3, 0, 10000,
				"Weighted chance to select this component as a Snowy village's town center instead of other Snowy town centers. Set to 0 to disable.");
		
		componentModernJungleStatue = config.getInt((new StringBuilder()).append(componentModern).append(jungleSpace).append(townCenter).append("Statue").toString(), Configuration.CATEGORY_GENERAL, 3, 0, 10000,
				"Weighted chance to select this component as a Jungle village's town center instead of other Jungle town centers. Set to 0 to disable.");
		
		componentModernJungleCocoaTree = config.getInt((new StringBuilder()).append(componentModern).append(jungleSpace).append(townCenter).append("Cocoa Tree").toString(), Configuration.CATEGORY_GENERAL, 4, 0, 10000,
				"Weighted chance to select this component as a Jungle village's town center instead of other Jungle town centers. Set to 0 to disable.");
		
		componentModernJungleGarden = config.getInt((new StringBuilder()).append(componentModern).append(jungleSpace).append(townCenter).append("Garden").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Jungle village's town center instead of other Jungle town centers. Set to 0 to disable.");
		
		componentModernJungleVilla = config.getInt((new StringBuilder()).append(componentModern).append(jungleSpace).append(townCenter).append("Villa").toString(), Configuration.CATEGORY_GENERAL, 2, 0, 10000,
				"Weighted chance to select this component as a Jungle village's town center instead of other Jungle town centers. Set to 0 to disable.");
		
		componentModernSwampWillow = config.getInt((new StringBuilder()).append(componentModern).append(swampSpace).append(townCenter).append("Willow").toString(), Configuration.CATEGORY_GENERAL, 6, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");
		
		componentModernSwampStatue = config.getInt((new StringBuilder()).append(componentModern).append(swampSpace).append(townCenter).append("Statue").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");
		
		componentModernSwampPavilion = config.getInt((new StringBuilder()).append(componentModern).append(swampSpace).append(townCenter).append("Pavilion").toString(), Configuration.CATEGORY_GENERAL, 6, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");
		
		componentModernSwampMonolith = config.getInt((new StringBuilder()).append(componentModern).append(swampSpace).append(townCenter).append("Monolith").toString(), Configuration.CATEGORY_GENERAL, 3, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");

		componentModernGroveTree = config.getInt((new StringBuilder()).append(componentModern).append(groveSpace).append(townCenter).append("Tree").toString(), Configuration.CATEGORY_GENERAL, 3, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");

		componentModernGroveStatue = config.getInt((new StringBuilder()).append(componentModern).append(groveSpace).append(townCenter).append("Statue").toString(), Configuration.CATEGORY_GENERAL, 1, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");

		componentModernGroveFountain = config.getInt((new StringBuilder()).append(componentModern).append(groveSpace).append(townCenter).append("Fountain").toString(), Configuration.CATEGORY_GENERAL, 2, 0, 10000,
				"Weighted chance to select this component as a Swamp village's town center instead of other Swamp town centers. Set to 0 to disable.");
		
		// Dummy variable used to set all structure frequencies by copying in and modifying village type-based canonical values
		ArrayList<Double> modifiedDefaults = new ArrayList<Double>(Arrays.asList(0D, 0D, 0D, 0D, 0D));
		String modernVanillaComponentVillageType;
		
		
		// ========================= //
		// === Plains components === //
		// ========================= //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Accessory1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsAccessory1_string = config.getString(componentModern+"Plains Flower Planter", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsAccessory1_vals = parseDoubleArray(componentModernPlainsAccessory1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsAnimalPen1_string = config.getString(componentModern+"Plains Small Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsAnimalPen1_vals = parseDoubleArray(componentModernPlainsAnimalPen1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("AnimalPen2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsAnimalPen2_string = config.getString(componentModern+"Plains Large Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsAnimalPen2_vals = parseDoubleArray(componentModernPlainsAnimalPen2_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 5);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("AnimalPen3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsAnimalPen3_string = config.getString(componentModern+"Plains Decorated Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsAnimalPen3_vals = parseDoubleArray(componentModernPlainsAnimalPen3_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("ArmorerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsArmorerHouse1_string = config.getString(componentModern+"Plains Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsArmorerHouse1_vals = parseDoubleArray(componentModernPlainsArmorerHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("BigHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsBigHouse1_string = config.getString(componentModern+"Plains Large House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsBigHouse1_vals = parseDoubleArray(componentModernPlainsBigHouse1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("ButcherShop1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsButcherShop1_string = config.getString(componentModern+"Plains Small Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsButcherShop1_vals = parseDoubleArray(componentModernPlainsButcherShop1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("ButcherShop2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsButcherShop2_string = config.getString(componentModern+"Plains Large Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsButcherShop2_vals = parseDoubleArray(componentModernPlainsButcherShop2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Cartographer1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsCartographer1_string = config.getString(componentModern+"Plains Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsCartographer1_vals = parseDoubleArray(componentModernPlainsCartographer1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("FisherCottage1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsFisherCottage1_string = config.getString(componentModern+"Plains Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsFisherCottage1_vals = parseDoubleArray(componentModernPlainsFisherCottage1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsFletcherHouse1_string = config.getString(componentModern+"Plains Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsFletcherHouse1_vals = parseDoubleArray(componentModernPlainsFletcherHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("LargeFarm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsLargeFarm1_string = config.getString(componentModern+"Plains Large Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsLargeFarm1_vals = parseDoubleArray(componentModernPlainsLargeFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 5);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Library1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsLibrary1_string = config.getString(componentModern+"Plains Large Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsLibrary1_vals = parseDoubleArray(componentModernPlainsLibrary1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Library2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsLibrary2_string = config.getString(componentModern+"Plains Small Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsLibrary2_vals = parseDoubleArray(componentModernPlainsLibrary2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsMansion_string = config.getString(componentModern+"Plains Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsMansion_vals = parseDoubleArray(componentModernPlainsMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("MasonsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsMasonsHouse1_string = config.getString(componentModern+"Plains Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsMasonsHouse1_vals = parseDoubleArray(componentModernPlainsMasonsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsMediumHouse1_string = config.getString(componentModern+"Plains Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsMediumHouse1_vals = parseDoubleArray(componentModernPlainsMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsMediumHouse2_string = config.getString(componentModern+"Plains Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsMediumHouse2_vals = parseDoubleArray(componentModernPlainsMediumHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("MeetingPoint4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsMeetingPoint4_string = config.getString(componentModern+"Plains Large Market", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsMeetingPoint4_vals = parseDoubleArray(componentModernPlainsMeetingPoint4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("MeetingPoint5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsMeetingPoint5_string = config.getString(componentModern+"Plains Small Market", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsMeetingPoint5_vals = parseDoubleArray(componentModernPlainsMeetingPoint5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("ShepherdsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsShepherdsHouse1_string = config.getString(componentModern+"Plains Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsShepherdsHouse1_vals = parseDoubleArray(componentModernPlainsShepherdsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallFarm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).append(SPACE_GROVE).toString());
		componentModernPlainsSmallFarm1_string = config.getString(componentModern+"Plains Small Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallFarm1_vals = parseDoubleArray(componentModernPlainsSmallFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse1_string = config.getString(componentModern+"Plains Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse1_vals = parseDoubleArray(componentModernPlainsSmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse2_string = config.getString(componentModern+"Plains Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse2_vals = parseDoubleArray(componentModernPlainsSmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse3_string = config.getString(componentModern+"Plains Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse3_vals = parseDoubleArray(componentModernPlainsSmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse4_string = config.getString(componentModern+"Plains Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse4_vals = parseDoubleArray(componentModernPlainsSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse5_string = config.getString(componentModern+"Plains Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse5_vals = parseDoubleArray(componentModernPlainsSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse6").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse6_string = config.getString(componentModern+"Plains Small House 6", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse6_vals = parseDoubleArray(componentModernPlainsSmallHouse6_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse7").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse7_string = config.getString(componentModern+"Plains Small House 7", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse7_vals = parseDoubleArray(componentModernPlainsSmallHouse7_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("SmallHouse8").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsSmallHouse8_string = config.getString(componentModern+"Plains Small House 8", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsSmallHouse8_vals = parseDoubleArray(componentModernPlainsSmallHouse8_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Stable1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsStable1_string = config.getString(componentModern+"Plains Cobblestone Stable", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsStable1_vals = parseDoubleArray(componentModernPlainsStable1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Stable2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsStable2_string = config.getString(componentModern+"Plains Terracotta Stable", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsStable2_vals = parseDoubleArray(componentModernPlainsStable2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsTannery1_string = config.getString(componentModern+"Plains Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsTannery1_vals = parseDoubleArray(componentModernPlainsTannery1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Temple3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsTemple3_string = config.getString(componentModern+"Plains Terracotta Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsTemple3_vals = parseDoubleArray(componentModernPlainsTemple3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Temple4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsTemple4_string = config.getString(componentModern+"Plains Cobblestone Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsTemple4_vals = parseDoubleArray(componentModernPlainsTemple4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("ToolSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsToolSmith1_string = config.getString(componentModern+"Plains Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsToolSmith1_vals = parseDoubleArray(componentModernPlainsToolSmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernPlainsDefaults, 0, modernPlainsDefaults.get(0)/plainsAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("Weaponsmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsWeaponsmith1_string = config.getString(componentModern+"Plains Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsWeaponsmith1_vals = parseDoubleArray(componentModernPlainsWeaponsmith1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernPlainsDefaults.get(0)*9D * plainsDecorToHouseRatio); 
		for (int i=1; i<modernPlainsDefaults.size(); i++) {modifiedDefaults.set(i, modernPlainsDefaults.get(i)*BannerGenerator.PLAINS_NONCENTER_STRUCTURES_NUMBER * plainsDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(PLAINS_BUILDING_STUB).append("StreetDecor1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_PLAINS).toString());
		componentModernPlainsStreetDecor1_string = config.getString(componentModern+"Plains Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernPlainsStreetDecor1_vals = parseDoubleArray(componentModernPlainsStreetDecor1_string, modifiedDefaults);

		
		// ========================= //
		// === Desert components === //
		// ========================= //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertAnimalPen1_string = config.getString(componentModern+"Desert Small Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertAnimalPen1_vals = parseDoubleArray(componentModernDesertAnimalPen1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("AnimalPen2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertAnimalPen2_string = config.getString(componentModern+"Desert Covered Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertAnimalPen2_vals = parseDoubleArray(componentModernDesertAnimalPen2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Armorer1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertArmorer1_string = config.getString(componentModern+"Desert Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertArmorer1_vals = parseDoubleArray(componentModernDesertArmorer1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("ButcherShop1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertButcherShop1_string = config.getString(componentModern+"Desert Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertButcherShop1_vals = parseDoubleArray(componentModernDesertButcherShop1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("CartographerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertCartographerHouse1_string = config.getString(componentModern+"Desert Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertCartographerHouse1_vals = parseDoubleArray(componentModernDesertCartographerHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Farm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertFarm1_string = config.getString(componentModern+"Desert Small Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertFarm1_vals = parseDoubleArray(componentModernDesertFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Farm2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertFarm2_string = config.getString(componentModern+"Desert Medium Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertFarm2_vals = parseDoubleArray(componentModernDesertFarm2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Fisher1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertFisher1_string = config.getString(componentModern+"Desert Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertFisher1_vals = parseDoubleArray(componentModernDesertFisher1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertFletcherHouse1_string = config.getString(componentModern+"Desert Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertFletcherHouse1_vals = parseDoubleArray(componentModernDesertFletcherHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 11);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("LargeFarm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertLargeFarm1_string = config.getString(componentModern+"Desert Large Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertLargeFarm1_vals = parseDoubleArray(componentModernDesertLargeFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Library1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertLibrary1_string = config.getString(componentModern+"Desert Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertLibrary1_vals = parseDoubleArray(componentModernDesertLibrary1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertMansion_string = config.getString(componentModern+"Desert Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertMansion_vals = parseDoubleArray(componentModernDesertMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Mason1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertMason1_string = config.getString(componentModern+"Desert Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertMason1_vals = parseDoubleArray(componentModernDesertMason1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertMediumHouse1_string = config.getString(componentModern+"Desert Medium House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertMediumHouse1_vals = parseDoubleArray(componentModernDesertMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertMediumHouse2_string = config.getString(componentModern+"Desert Large House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertMediumHouse2_vals = parseDoubleArray(componentModernDesertMediumHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("ShepherdHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertShepherdHouse1_string = config.getString(componentModern+"Desert Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertShepherdHouse1_vals = parseDoubleArray(componentModernDesertShepherdHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse1_string = config.getString(componentModern+"Desert Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse1_vals = parseDoubleArray(componentModernDesertSmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse2_string = config.getString(componentModern+"Desert Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse2_vals = parseDoubleArray(componentModernDesertSmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse3_string = config.getString(componentModern+"Desert Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse3_vals = parseDoubleArray(componentModernDesertSmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse4_string = config.getString(componentModern+"Desert Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse4_vals = parseDoubleArray(componentModernDesertSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse5_string = config.getString(componentModern+"Desert Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse5_vals = parseDoubleArray(componentModernDesertSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse6").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse6_string = config.getString(componentModern+"Desert Small House 6", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse6_vals = parseDoubleArray(componentModernDesertSmallHouse6_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse7").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse7_string = config.getString(componentModern+"Desert Small House 7", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse7_vals = parseDoubleArray(componentModernDesertSmallHouse7_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("SmallHouse8").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertSmallHouse8_string = config.getString(componentModern+"Desert Small House 8", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertSmallHouse8_vals = parseDoubleArray(componentModernDesertSmallHouse8_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertTannery1_string = config.getString(componentModern+"Desert Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertTannery1_vals = parseDoubleArray(componentModernDesertTannery1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Temple1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertTemple1_string = config.getString(componentModern+"Desert Temple 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertTemple1_vals = parseDoubleArray(componentModernDesertTemple1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Temple2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertTemple2_string = config.getString(componentModern+"Desert Temple 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertTemple2_vals = parseDoubleArray(componentModernDesertTemple2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("ToolSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertToolSmith1_string = config.getString(componentModern+"Desert Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertToolSmith1_vals = parseDoubleArray(componentModernDesertToolSmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernDesertDefaults, 0, modernDesertDefaults.get(0)/desertAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("Weaponsmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertWeaponsmith1_string = config.getString(componentModern+"Desert Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertWeaponsmith1_vals = parseDoubleArray(componentModernDesertWeaponsmith1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernDesertDefaults.get(0)*9D * desertDecorToHouseRatio); 
		for (int i=1; i<modernDesertDefaults.size(); i++) {modifiedDefaults.set(i, modernDesertDefaults.get(i)*BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER * desertDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("StreetDecor1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertStreetDecor1_string = config.getString(componentModern+"Desert Road Decor 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertStreetDecor1_vals = parseDoubleArray(componentModernDesertStreetDecor1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernDesertDefaults.get(0)*9D * desertStreetToHouseRatio * (3D/desertTotalStreetWeight)); 
		for (int i=1; i<modernDesertDefaults.size(); i++) {modifiedDefaults.set(i, modernDesertDefaults.get(i)*BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER * desertStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("StreetSubstitute1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertStreetSubstitute1_string = config.getString(componentModern+"Desert Road Terracotta Accent 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertStreetSubstitute1_vals = parseDoubleArray(componentModernDesertStreetSubstitute1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernDesertDefaults.get(0)*9D * desertStreetToHouseRatio * (3D/desertTotalStreetWeight));
		for (int i=1; i<modernDesertDefaults.size(); i++) {modifiedDefaults.set(i, modernDesertDefaults.get(i)*BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER * desertStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("StreetSubstitute2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertStreetSubstitute2_string = config.getString(componentModern+"Desert Road Terracotta Accent 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertStreetSubstitute2_vals = parseDoubleArray(componentModernDesertStreetSubstitute2_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernDesertDefaults.get(0)*9D * desertStreetToHouseRatio * (3D/desertTotalStreetWeight));
		for (int i=1; i<modernDesertDefaults.size(); i++) {modifiedDefaults.set(i, modernDesertDefaults.get(i)*BannerGenerator.DESERT_NONCENTER_STRUCTURES_NUMBER * desertStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(DESERT_BUILDING_STUB).append("StreetSubstitute3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_DESERT).toString());
		componentModernDesertStreetSubstitute3_string = config.getString(componentModern+"Desert Road Decor 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernDesertStreetSubstitute3_vals = parseDoubleArray(componentModernDesertStreetSubstitute3_string, modifiedDefaults);

		
		// ======================== //
		// === Taiga components === //
		// ======================== //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaAnimalPen1_string = config.getString(componentModern+"Taiga Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaAnimalPen1_vals = parseDoubleArray(componentModernTaigaAnimalPen1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("Armorer2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaArmorer2_string = config.getString(componentModern+"Taiga Armorer Station", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaArmorer2_vals = parseDoubleArray(componentModernTaigaArmorer2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("ArmorerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaArmorerHouse1_string = config.getString(componentModern+"Taiga Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaArmorerHouse1_vals = parseDoubleArray(componentModernTaigaArmorerHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("ButcherShop1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaButcherShop1_string = config.getString(componentModern+"Taiga Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaButcherShop1_vals = parseDoubleArray(componentModernTaigaButcherShop1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("CartographerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaCartographerHouse1_string = config.getString(componentModern+"Taiga Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaCartographerHouse1_vals = parseDoubleArray(componentModernTaigaCartographerHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("FisherCottage1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaFisherCottage1_string = config.getString(componentModern+"Taiga Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaFisherCottage1_vals = parseDoubleArray(componentModernTaigaFisherCottage1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaFletcherHouse1_string = config.getString(componentModern+"Taiga Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaFletcherHouse1_vals = parseDoubleArray(componentModernTaigaFletcherHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 6);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("LargeFarm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaLargeFarm1_string = config.getString(componentModern+"Taiga Large Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaLargeFarm1_vals = parseDoubleArray(componentModernTaigaLargeFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 6);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("LargeFarm2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaLargeFarm2_string = config.getString(componentModern+"Taiga Medium Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaLargeFarm2_vals = parseDoubleArray(componentModernTaigaLargeFarm2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("Library1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaLibrary1_string = config.getString(componentModern+"Taiga Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaLibrary1_vals = parseDoubleArray(componentModernTaigaLibrary1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaMansion_string = config.getString(componentModern+"Taiga Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaMansion_vals = parseDoubleArray(componentModernTaigaMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("MasonsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaMasonsHouse1_string = config.getString(componentModern+"Taiga Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaMasonsHouse1_vals = parseDoubleArray(componentModernTaigaMasonsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaMediumHouse1_string = config.getString(componentModern+"Taiga Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaMediumHouse1_vals = parseDoubleArray(componentModernTaigaMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaMediumHouse2_string = config.getString(componentModern+"Taiga Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaMediumHouse2_vals = parseDoubleArray(componentModernTaigaMediumHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("MediumHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaMediumHouse3_string = config.getString(componentModern+"Taiga Medium House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaMediumHouse3_vals = parseDoubleArray(componentModernTaigaMediumHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("MediumHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaMediumHouse4_string = config.getString(componentModern+"Taiga Medium House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaMediumHouse4_vals = parseDoubleArray(componentModernTaigaMediumHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("ShepherdsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaShepherdsHouse1_string = config.getString(componentModern+"Taiga Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaShepherdsHouse1_vals = parseDoubleArray(componentModernTaigaShepherdsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("SmallFarm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaSmallFarm1_string = config.getString(componentModern+"Taiga Small Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaSmallFarm1_vals = parseDoubleArray(componentModernTaigaSmallFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaSmallHouse1_string = config.getString(componentModern+"Taiga Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaSmallHouse1_vals = parseDoubleArray(componentModernTaigaSmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaSmallHouse2_string = config.getString(componentModern+"Taiga Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaSmallHouse2_vals = parseDoubleArray(componentModernTaigaSmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaSmallHouse3_string = config.getString(componentModern+"Taiga Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaSmallHouse3_vals = parseDoubleArray(componentModernTaigaSmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaSmallHouse4_string = config.getString(componentModern+"Taiga Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaSmallHouse4_vals = parseDoubleArray(componentModernTaigaSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaSmallHouse5_string = config.getString(componentModern+"Taiga Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaSmallHouse5_vals = parseDoubleArray(componentModernTaigaSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaTannery1_string = config.getString(componentModern+"Taiga Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaTannery1_vals = parseDoubleArray(componentModernTaigaTannery1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("Temple1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaTemple1_string = config.getString(componentModern+"Taiga Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaTemple1_vals = parseDoubleArray(componentModernTaigaTemple1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("ToolSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaToolSmith1_string = config.getString(componentModern+"Taiga Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaToolSmith1_vals = parseDoubleArray(componentModernTaigaToolSmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("Weaponsmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaWeaponsmith1_string = config.getString(componentModern+"Taiga Weapon Smith House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaWeaponsmith1_vals = parseDoubleArray(componentModernTaigaWeaponsmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernTaigaDefaults, 0, modernTaigaDefaults.get(0)/taigaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("Weaponsmith2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaWeaponsmith2_string = config.getString(componentModern+"Taiga Weapon Smith Station", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaWeaponsmith2_vals = parseDoubleArray(componentModernTaigaWeaponsmith2_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernTaigaDefaults.get(0)*9D * taigaDecorToHouseRatio); 
		for (int i=1; i<modernTaigaDefaults.size(); i++) {modifiedDefaults.set(i, modernTaigaDefaults.get(i)*BannerGenerator.TAIGA_NONCENTER_STRUCTURES_NUMBER * taigaDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(TAIGA_BUILDING_STUB).append("StreetDecor1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_TAIGA).toString());
		componentModernTaigaStreetDecor1_string = config.getString(componentModern+"Taiga Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernTaigaStreetDecor1_vals = parseDoubleArray(componentModernTaigaStreetDecor1_string, modifiedDefaults);

		
		// ========================== //
		// === Savanna components === //
		// ========================== //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaAnimalPen1_string = config.getString(componentModern+"Savanna Covered Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaAnimalPen1_vals = parseDoubleArray(componentModernSavannaAnimalPen1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("AnimalPen2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaAnimalPen2_string = config.getString(componentModern+"Savanna Large Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaAnimalPen2_vals = parseDoubleArray(componentModernSavannaAnimalPen2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("AnimalPen3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaAnimalPen3_string = config.getString(componentModern+"Savanna Medium Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaAnimalPen3_vals = parseDoubleArray(componentModernSavannaAnimalPen3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Armorer1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaArmorer1_string = config.getString(componentModern+"Savanna Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaArmorer1_vals = parseDoubleArray(componentModernSavannaArmorer1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("ButchersShop1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaButchersShop1_string = config.getString(componentModern+"Savanna Butcher Shop 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaButchersShop1_vals = parseDoubleArray(componentModernSavannaButchersShop1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("ButchersShop2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaButchersShop2_string = config.getString(componentModern+"Savanna Butcher Shop 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaButchersShop2_vals = parseDoubleArray(componentModernSavannaButchersShop2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Cartographer1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaCartographer1_string = config.getString(componentModern+"Savanna Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaCartographer1_vals = parseDoubleArray(componentModernSavannaCartographer1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("FisherCottage1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaFisherCottage1_string = config.getString(componentModern+"Savanna Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaFisherCottage1_vals = parseDoubleArray(componentModernSavannaFisherCottage1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaFletcherHouse1_string = config.getString(componentModern+"Savanna Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaFletcherHouse1_vals = parseDoubleArray(componentModernSavannaFletcherHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("LargeFarm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaLargeFarm1_string = config.getString(componentModern+"Savanna Methodical Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaLargeFarm1_vals = parseDoubleArray(componentModernSavannaLargeFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 6);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("LargeFarm2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaLargeFarm2_string = config.getString(componentModern+"Savanna Haphazard Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaLargeFarm2_vals = parseDoubleArray(componentModernSavannaLargeFarm2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Library1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaLibrary1_string = config.getString(componentModern+"Savanna Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaLibrary1_vals = parseDoubleArray(componentModernSavannaLibrary1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaMansion_string = config.getString(componentModern+"Savanna Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaMansion_vals = parseDoubleArray(componentModernSavannaMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Mason1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaMason1_string = config.getString(componentModern+"Savanna Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaMason1_vals = parseDoubleArray(componentModernSavannaMason1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaMediumHouse1_string = config.getString(componentModern+"Savanna Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaMediumHouse1_vals = parseDoubleArray(componentModernSavannaMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaMediumHouse2_string = config.getString(componentModern+"Savanna Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaMediumHouse2_vals = parseDoubleArray(componentModernSavannaMediumHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 7);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Shepherd1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaShepherd1_string = config.getString(componentModern+"Savanna Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaShepherd1_vals = parseDoubleArray(componentModernSavannaShepherd1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallFarm").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallFarm_string = config.getString(componentModern+"Savanna Small Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallFarm_vals = parseDoubleArray(componentModernSavannaSmallFarm_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse1_string = config.getString(componentModern+"Savanna Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse1_vals = parseDoubleArray(componentModernSavannaSmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse2_string = config.getString(componentModern+"Savanna Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse2_vals = parseDoubleArray(componentModernSavannaSmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse3_string = config.getString(componentModern+"Savanna Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse3_vals = parseDoubleArray(componentModernSavannaSmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse4_string = config.getString(componentModern+"Savanna Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse4_vals = parseDoubleArray(componentModernSavannaSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse5_string = config.getString(componentModern+"Savanna Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse5_vals = parseDoubleArray(componentModernSavannaSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse6").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse6_string = config.getString(componentModern+"Savanna Small House 6", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse6_vals = parseDoubleArray(componentModernSavannaSmallHouse6_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse7").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse7_string = config.getString(componentModern+"Savanna Small House 7", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse7_vals = parseDoubleArray(componentModernSavannaSmallHouse7_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("SmallHouse8").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaSmallHouse8_string = config.getString(componentModern+"Savanna Small House 8", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaSmallHouse8_vals = parseDoubleArray(componentModernSavannaSmallHouse8_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaTannery1_string = config.getString(componentModern+"Savanna Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaTannery1_vals = parseDoubleArray(componentModernSavannaTannery1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Temple1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaTemple1_string = config.getString(componentModern+"Savanna Temple 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaTemple1_vals = parseDoubleArray(componentModernSavannaTemple1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Temple2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaTemple2_string = config.getString(componentModern+"Savanna Temple 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaTemple2_vals = parseDoubleArray(componentModernSavannaTemple2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("ToolSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaToolSmith1_string = config.getString(componentModern+"Savanna Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaToolSmith1_vals = parseDoubleArray(componentModernSavannaToolSmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Weaponsmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaWeaponsmith1_string = config.getString(componentModern+"Savanna Small Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaWeaponsmith1_vals = parseDoubleArray(componentModernSavannaWeaponsmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSavannaDefaults, 0, modernSavannaDefaults.get(0)/savannaAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("Weaponsmith2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaWeaponsmith2_string = config.getString(componentModern+"Savanna Large Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaWeaponsmith2_vals = parseDoubleArray(componentModernSavannaWeaponsmith2_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSavannaDefaults.get(0)*9D * savannaDecorToHouseRatio); 
		for (int i=1; i<modernSavannaDefaults.size(); i++) {modifiedDefaults.set(i, modernSavannaDefaults.get(i)*BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER * savannaDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("StreetDecor1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaStreetDecor1_string = config.getString(componentModern+"Savanna Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaStreetDecor1_vals = parseDoubleArray(componentModernSavannaStreetDecor1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSavannaDefaults.get(0)*9D * savannaStreetToHouseRatio * (2D/savannaTotalStreetWeight));
		for (int i=1; i<modernSavannaDefaults.size(); i++) {modifiedDefaults.set(i, modernSavannaDefaults.get(i)*BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER * savannaStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("StreetSubstitute1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaStreetSubstitute1_string = config.getString(componentModern+"Savanna Roadside Farm 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaStreetSubstitute1_vals = parseDoubleArray(componentModernSavannaStreetSubstitute1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSavannaDefaults.get(0)*9D * savannaStreetToHouseRatio * (4D/savannaTotalStreetWeight));
		for (int i=1; i<modernSavannaDefaults.size(); i++) {modifiedDefaults.set(i, modernSavannaDefaults.get(i)*BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER * savannaStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("StreetSubstitute2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaStreetSubstitute2_string = config.getString(componentModern+"Savanna Roadside Farm 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaStreetSubstitute2_vals = parseDoubleArray(componentModernSavannaStreetSubstitute2_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSavannaDefaults.get(0)*9D * savannaStreetToHouseRatio * (4D/savannaTotalStreetWeight));
		for (int i=1; i<modernSavannaDefaults.size(); i++) {modifiedDefaults.set(i, modernSavannaDefaults.get(i)*BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER * savannaStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("StreetSubstitute3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaStreetSubstitute3_string = config.getString(componentModern+"Savanna Roadside Farm 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaStreetSubstitute3_vals = parseDoubleArray(componentModernSavannaStreetSubstitute3_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSavannaDefaults.get(0)*9D * savannaStreetToHouseRatio * (4D/savannaTotalStreetWeight));
		for (int i=1; i<modernSavannaDefaults.size(); i++) {modifiedDefaults.set(i, modernSavannaDefaults.get(i)*BannerGenerator.SAVANNA_NONCENTER_STRUCTURES_NUMBER * savannaStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SAVANNA_BUILDING_STUB).append("StreetSubstitute4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SAVANNA).toString());
		componentModernSavannaStreetSubstitute4_string = config.getString(componentModern+"Savanna Roadside Farm 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSavannaStreetSubstitute4_vals = parseDoubleArray(componentModernSavannaStreetSubstitute4_string, modifiedDefaults);

		
		// ======================== //
		// === Snowy components === //
		// ======================== //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyAnimalPen1_string = config.getString(componentModern+"Snowy Animal Pen 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyAnimalPen1_vals = parseDoubleArray(componentModernSnowyAnimalPen1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("AnimalPen2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyAnimalPen2_string = config.getString(componentModern+"Snowy Animal Pen 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyAnimalPen2_vals = parseDoubleArray(componentModernSnowyAnimalPen2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("ArmorerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyArmorerHouse1_string = config.getString(componentModern+"Snowy Armorer House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyArmorerHouse1_vals = parseDoubleArray(componentModernSnowyArmorerHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("ArmorerHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyArmorerHouse2_string = config.getString(componentModern+"Snowy Armorer House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyArmorerHouse2_vals = parseDoubleArray(componentModernSnowyArmorerHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("ButchersShop1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyButchersShop1_string = config.getString(componentModern+"Snowy Butcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyButchersShop1_vals = parseDoubleArray(componentModernSnowyButchersShop1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("ButchersShop2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyButchersShop2_string = config.getString(componentModern+"Snowy Butcher Igloo", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyButchersShop2_vals = parseDoubleArray(componentModernSnowyButchersShop2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("CartographerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyCartographerHouse1_string = config.getString(componentModern+"Snowy Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyCartographerHouse1_vals = parseDoubleArray(componentModernSnowyCartographerHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("Farm1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyFarm1_string = config.getString(componentModern+"Snowy Square Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyFarm1_vals = parseDoubleArray(componentModernSnowyFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("Farm2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyFarm2_string = config.getString(componentModern+"Snowy Patch Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyFarm2_vals = parseDoubleArray(componentModernSnowyFarm2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("FisherCottage").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyFisherCottage_string = config.getString(componentModern+"Snowy Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyFisherCottage_vals = parseDoubleArray(componentModernSnowyFisherCottage_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyFletcherHouse1_string = config.getString(componentModern+"Snowy Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyFletcherHouse1_vals = parseDoubleArray(componentModernSnowyFletcherHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("Library1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyLibrary1_string = config.getString(componentModern+"Snowy Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyLibrary1_vals = parseDoubleArray(componentModernSnowyLibrary1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyMansion_string = config.getString(componentModern+"Snowy Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyMansion_vals = parseDoubleArray(componentModernSnowyMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("MasonsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyMasonsHouse1_string = config.getString(componentModern+"Snowy Mason House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyMasonsHouse1_vals = parseDoubleArray(componentModernSnowyMasonsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("MasonsHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyMasonsHouse2_string = config.getString(componentModern+"Snowy Mason House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyMasonsHouse2_vals = parseDoubleArray(componentModernSnowyMasonsHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyMediumHouse1_string = config.getString(componentModern+"Snowy Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyMediumHouse1_vals = parseDoubleArray(componentModernSnowyMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyMediumHouse2_string = config.getString(componentModern+"Snowy Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyMediumHouse2_vals = parseDoubleArray(componentModernSnowyMediumHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("MediumHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyMediumHouse3_string = config.getString(componentModern+"Snowy Medium House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyMediumHouse3_vals = parseDoubleArray(componentModernSnowyMediumHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("ShepherdsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyShepherdsHouse1_string = config.getString(componentModern+"Snowy Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyShepherdsHouse1_vals = parseDoubleArray(componentModernSnowyShepherdsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse1_string = config.getString(componentModern+"Snowy Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse1_vals = parseDoubleArray(componentModernSnowySmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse2_string = config.getString(componentModern+"Snowy Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse2_vals = parseDoubleArray(componentModernSnowySmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse3_string = config.getString(componentModern+"Snowy Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse3_vals = parseDoubleArray(componentModernSnowySmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse4_string = config.getString(componentModern+"Snowy Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse4_vals = parseDoubleArray(componentModernSnowySmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse5_string = config.getString(componentModern+"Snowy Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse5_vals = parseDoubleArray(componentModernSnowySmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse6").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse6_string = config.getString(componentModern+"Snowy Small House 6", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse6_vals = parseDoubleArray(componentModernSnowySmallHouse6_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse7").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse7_string = config.getString(componentModern+"Snowy Small House 7", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse7_vals = parseDoubleArray(componentModernSnowySmallHouse7_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("SmallHouse8").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowySmallHouse8_string = config.getString(componentModern+"Snowy Small House 8", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowySmallHouse8_vals = parseDoubleArray(componentModernSnowySmallHouse8_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyTannery1_string = config.getString(componentModern+"Snowy Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyTannery1_vals = parseDoubleArray(componentModernSnowyTannery1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("Temple1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyTemple1_string = config.getString(componentModern+"Snowy Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyTemple1_vals = parseDoubleArray(componentModernSnowyTemple1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("ToolSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyToolSmith1_string = config.getString(componentModern+"Snowy Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyToolSmith1_vals = parseDoubleArray(componentModernSnowyToolSmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSnowyDefaults, 0, modernSnowyDefaults.get(0)/snowyAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("WeaponSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyWeaponSmith1_string = config.getString(componentModern+"Snowy Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyWeaponSmith1_vals = parseDoubleArray(componentModernSnowyWeaponSmith1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSnowyDefaults.get(0)*9D * snowyDecorToHouseRatio); 
		for (int i=1; i<modernSnowyDefaults.size(); i++) {modifiedDefaults.set(i, modernSnowyDefaults.get(i)*BannerGenerator.SNOWY_NONCENTER_STRUCTURES_NUMBER * snowyDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SNOWY_BUILDING_STUB).append("StreetDecor1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SNOWY).toString());
		componentModernSnowyStreetDecor1_string = config.getString(componentModern+"Snowy Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSnowyStreetDecor1_vals = parseDoubleArray(componentModernSnowyStreetDecor1_string, modifiedDefaults);

		
		// ========================= //
		// === Jungle components === //
		// ========================= //

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("ArmorerHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleArmorerHouse_string = config.getString(componentModern+"Jungle Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleArmorerHouse_vals = parseDoubleArray(componentModernJungleArmorerHouse_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("ButcherShop").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleButcherShop_string = config.getString(componentModern+"Jungle Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleButcherShop_vals = parseDoubleArray(componentModernJungleButcherShop_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("CartographerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleCartographerHouse1_string = config.getString(componentModern+"Jungle Cartographer House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleCartographerHouse1_vals = parseDoubleArray(componentModernJungleCartographerHouse1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("CartographerHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleCartographerHouse2_string = config.getString(componentModern+"Jungle Cartographer House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleCartographerHouse2_vals = parseDoubleArray(componentModernJungleCartographerHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("FisherCottage").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleFisherCottage_string = config.getString(componentModern+"Jungle Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleFisherCottage_vals = parseDoubleArray(componentModernJungleFisherCottage_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleFletcherHouse1_string = config.getString(componentModern+"Jungle Fletcher House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleFletcherHouse1_vals = parseDoubleArray(componentModernJungleFletcherHouse1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("FletcherHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleFletcherHouse2_string = config.getString(componentModern+"Jungle Fletcher House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleFletcherHouse2_vals = parseDoubleArray(componentModernJungleFletcherHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("LargeHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleLargeHouse_string = config.getString(componentModern+"Jungle Large House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleLargeHouse_vals = parseDoubleArray(componentModernJungleLargeHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("Library").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleLibrary_string = config.getString(componentModern+"Jungle Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleLibrary_vals = parseDoubleArray(componentModernJungleLibrary_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleMansion_string = config.getString(componentModern+"Jungle Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleMansion_vals = parseDoubleArray(componentModernJungleMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("MasonHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleMasonHouse_string = config.getString(componentModern+"Jungle Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleMasonHouse_vals = parseDoubleArray(componentModernJungleMasonHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleMediumHouse1_string = config.getString(componentModern+"Jungle Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleMediumHouse1_vals = parseDoubleArray(componentModernJungleMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleMediumHouse2_string = config.getString(componentModern+"Jungle Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleMediumHouse2_vals = parseDoubleArray(componentModernJungleMediumHouse2_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("MediumHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleMediumHouse3_string = config.getString(componentModern+"Jungle Medium House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleMediumHouse3_vals = parseDoubleArray(componentModernJungleMediumHouse3_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("MediumHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleMediumHouse4_string = config.getString(componentModern+"Jungle Medium House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleMediumHouse4_vals = parseDoubleArray(componentModernJungleMediumHouse4_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("ShepherdHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleShepherdHouse_string = config.getString(componentModern+"Jungle Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleShepherdHouse_vals = parseDoubleArray(componentModernJungleShepherdHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse1_string = config.getString(componentModern+"Jungle Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse1_vals = parseDoubleArray(componentModernJungleSmallHouse1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse2_string = config.getString(componentModern+"Jungle Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse2_vals = parseDoubleArray(componentModernJungleSmallHouse2_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse3_string = config.getString(componentModern+"Jungle Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse3_vals = parseDoubleArray(componentModernJungleSmallHouse3_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse4_string = config.getString(componentModern+"Jungle Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse4_vals = parseDoubleArray(componentModernJungleSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse5_string = config.getString(componentModern+"Jungle Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse5_vals = parseDoubleArray(componentModernJungleSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse6").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse6_string = config.getString(componentModern+"Jungle Small House 6", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse6_vals = parseDoubleArray(componentModernJungleSmallHouse6_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse7").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse7_string = config.getString(componentModern+"Jungle Small House 7", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse7_vals = parseDoubleArray(componentModernJungleSmallHouse7_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SmallHouse8").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSmallHouse8_string = config.getString(componentModern+"Jungle Small House 8", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSmallHouse8_vals = parseDoubleArray(componentModernJungleSmallHouse8_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("Stable").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleStable_string = config.getString(componentModern+"Jungle Stable", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleStable_vals = parseDoubleArray(componentModernJungleStable_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("SteppedFarm").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleSteppedFarm_string = config.getString(componentModern+"Jungle Stepped Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleSteppedFarm_vals = parseDoubleArray(componentModernJungleSteppedFarm_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("StoneAnimalPen").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleStoneAnimalPen_string = config.getString(componentModern+"Jungle Stone Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleStoneAnimalPen_vals = parseDoubleArray(componentModernJungleStoneAnimalPen_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("TamedFarm").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleTamedFarm_string = config.getString(componentModern+"Jungle Tamed Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleTamedFarm_vals = parseDoubleArray(componentModernJungleTamedFarm_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleTannery1_string = config.getString(componentModern+"Jungle Tannery 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleTannery1_vals = parseDoubleArray(componentModernJungleTannery1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("Tannery2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleTannery2_string = config.getString(componentModern+"Jungle Tannery 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleTannery2_vals = parseDoubleArray(componentModernJungleTannery2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("Temple").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleTemple_string = config.getString(componentModern+"Jungle Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleTemple_vals = parseDoubleArray(componentModernJungleTemple_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("ToolSmithy1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleToolSmithy1_string = config.getString(componentModern+"Jungle Tool Smithy 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleToolSmithy1_vals = parseDoubleArray(componentModernJungleToolSmithy1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("ToolSmithy2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleToolSmithy2_string = config.getString(componentModern+"Jungle Tool Smithy 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleToolSmithy2_vals = parseDoubleArray(componentModernJungleToolSmithy2_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("WeaponSmithy").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleWeaponSmithy_string = config.getString(componentModern+"Jungle Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleWeaponSmithy_vals = parseDoubleArray(componentModernJungleWeaponSmithy_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 6);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("WildFarm").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleWildFarm_string = config.getString(componentModern+"Jungle Wild Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleWildFarm_vals = parseDoubleArray(componentModernJungleWildFarm_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernJungleDefaults, 0, modernJungleDefaults.get(0)/jungleAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("WoodAnimalPen").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleWoodAnimalPen_string = config.getString(componentModern+"Jungle Wood Animal Pen", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleWoodAnimalPen_vals = parseDoubleArray(componentModernJungleWoodAnimalPen_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernJungleDefaults.get(0)*9D * jungleStreetToHouseRatio * (1D/jungleTotalStreetWeight));
		for (int i=1; i<modernJungleDefaults.size(); i++) {modifiedDefaults.set(i, modernJungleDefaults.get(i)*BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER * jungleStreetToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("RoadAccent1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleRoadAccent1_string = config.getString(componentModern+"Jungle Well", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleRoadAccent1_vals = parseDoubleArray(componentModernJungleRoadAccent1_string, modifiedDefaults);

//		modifiedDefaults.set(0, modernJungleDefaults.get(0)*9D * jungleStreetToHouseRatio * (1D/jungleTotalStreetWeight));
//		for (int i=1; i<modernJungleDefaults.size(); i++) {modifiedDefaults.set(i, modernJungleDefaults.get(i)*BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER * jungleStreetToHouseRatio);}
//		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("RoadAccent2").toString();
//		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
//		componentModernJungleRoadAccent2_string = config.getString(componentModern+"Jungle Treehouse", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
//		componentModernJungleRoadAccent2_vals = parseDoubleArray(componentModernJungleRoadAccent2_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernJungleDefaults.get(0)*9D * jungleDecorToHouseRatio); 
		for (int i=1; i<modernJungleDefaults.size(); i++) {modifiedDefaults.set(i, modernJungleDefaults.get(i)*BannerGenerator.JUNGLE_NONCENTER_STRUCTURES_NUMBER * jungleDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(JUNGLE_BUILDING_STUB).append("StreetDecor").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_JUNGLE).toString());
		componentModernJungleStreetDecor_string = config.getString(componentModern+"Jungle Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernJungleStreetDecor_vals = parseDoubleArray(componentModernJungleStreetDecor_string, modifiedDefaults);
		
		
		// ======================== //
		// === Swamp components === //
		// ======================== //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampAnimalPen1_string = config.getString(componentModern+"Swamp Animal Pen 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampAnimalPen1_vals = parseDoubleArray(componentModernSwampAnimalPen1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("AnimalPen2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampAnimalPen2_string = config.getString(componentModern+"Swamp Animal Pen 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampAnimalPen2_vals = parseDoubleArray(componentModernSwampAnimalPen2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("ArmorerHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampArmorerHouse_string = config.getString(componentModern+"Swamp Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampArmorerHouse_vals = parseDoubleArray(componentModernSwampArmorerHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("ButcherShop").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampButcherShop_string = config.getString(componentModern+"Swamp Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampButcherShop_vals = parseDoubleArray(componentModernSwampButcherShop_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("CartographerHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampCartographerHouse_string = config.getString(componentModern+"Swamp Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampCartographerHouse_vals = parseDoubleArray(componentModernSwampCartographerHouse_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("FisherCottage1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampFisherCottage1_string = config.getString(componentModern+"Swamp Fisher Cottage 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampFisherCottage1_vals = parseDoubleArray(componentModernSwampFisherCottage1_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("FisherCottage2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampFisherCottage2_string = config.getString(componentModern+"Swamp Fisher Cottage 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampFisherCottage2_vals = parseDoubleArray(componentModernSwampFisherCottage2_string, modifiedDefaults);

		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("FletcherHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampFletcherHouse_string = config.getString(componentModern+"Swamp Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampFletcherHouse_vals = parseDoubleArray(componentModernSwampFletcherHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("HorribleSecret").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampHorribleSecret_string = config.getString(componentModern+"Swamp Horrible Secret", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampHorribleSecret_vals = parseDoubleArray(componentModernSwampHorribleSecret_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 5);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("HutFarm").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampHutFarm_string = config.getString(componentModern+"Swamp Hut Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampHutFarm_vals = parseDoubleArray(componentModernSwampHutFarm_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("LargeHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampLargeHouse_string = config.getString(componentModern+"Swamp Large House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampLargeHouse_vals = parseDoubleArray(componentModernSwampLargeHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("Library").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampLibrary_string = config.getString(componentModern+"Swamp Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampLibrary_vals = parseDoubleArray(componentModernSwampLibrary_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampMansion_string = config.getString(componentModern+"Swamp Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampMansion_vals = parseDoubleArray(componentModernSwampMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("MasonHouse").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampMasonHouse_string = config.getString(componentModern+"Swamp Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampMasonHouse_vals = parseDoubleArray(componentModernSwampMasonHouse_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampMediumHouse1_string = config.getString(componentModern+"Swamp Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampMediumHouse1_vals = parseDoubleArray(componentModernSwampMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampMediumHouse2_string = config.getString(componentModern+"Swamp Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampMediumHouse2_vals = parseDoubleArray(componentModernSwampMediumHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("ShepherdHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampShepherdHouse1_string = config.getString(componentModern+"Swamp Shepherd House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampShepherdHouse1_vals = parseDoubleArray(componentModernSwampShepherdHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("ShepherdHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampShepherdHouse2_string = config.getString(componentModern+"Swamp Shepherd House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampShepherdHouse2_vals = parseDoubleArray(componentModernSwampShepherdHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampSmallHouse1_string = config.getString(componentModern+"Swamp Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampSmallHouse1_vals = parseDoubleArray(componentModernSwampSmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 4);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampSmallHouse2_string = config.getString(componentModern+"Swamp Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampSmallHouse2_vals = parseDoubleArray(componentModernSwampSmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampSmallHouse3_string = config.getString(componentModern+"Swamp Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampSmallHouse3_vals = parseDoubleArray(componentModernSwampSmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampSmallHouse4_string = config.getString(componentModern+"Swamp Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampSmallHouse4_vals = parseDoubleArray(componentModernSwampSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampSmallHouse5_string = config.getString(componentModern+"Swamp Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampSmallHouse5_vals = parseDoubleArray(componentModernSwampSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("Stable").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampStable_string = config.getString(componentModern+"Swamp Stable", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampStable_vals = parseDoubleArray(componentModernSwampStable_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("Tannery").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampTannery_string = config.getString(componentModern+"Swamp Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampTannery_vals = parseDoubleArray(componentModernSwampTannery_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("Temple").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampTemple_string = config.getString(componentModern+"Swamp Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampTemple_vals = parseDoubleArray(componentModernSwampTemple_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("ToolSmithy").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampToolSmithy_string = config.getString(componentModern+"Swamp Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampToolSmithy_vals = parseDoubleArray(componentModernSwampToolSmithy_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("WeaponSmithy").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampWeaponSmithy_string = config.getString(componentModern+"Swamp Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampWeaponSmithy_vals = parseDoubleArray(componentModernSwampWeaponSmithy_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernSwampDefaults, 0, modernSwampDefaults.get(0)/swampAverageStructureWeight * 7);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("WildFarm").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampWildFarm_string = config.getString(componentModern+"Swamp Wild Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampWildFarm_vals = parseDoubleArray(componentModernSwampWildFarm_string, modifiedDefaults);

//		modifiedDefaults.set(0, modernSwampDefaults.get(0)*9D * swampStreetToHouseRatio * (1D/swampTotalStreetWeight));
//		for (int i=1; i<modernSwampDefaults.size(); i++) {modifiedDefaults.set(i, modernSwampDefaults.get(i)*BannerGenerator.SWAMP_NONCENTER_STRUCTURES_NUMBER * swampStreetToHouseRatio);}
//		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("RoadAccent").toString();
//		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
//		componentModernSwampRoadAccent_string = config.getString(componentModern+"Swamp Arch", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
//		componentModernSwampRoadAccent_vals = parseDoubleArray(componentModernSwampRoadAccent_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernSwampDefaults.get(0)*9D * swampDecorToHouseRatio); 
		for (int i=1; i<modernSwampDefaults.size(); i++) {modifiedDefaults.set(i, modernSwampDefaults.get(i)*BannerGenerator.SWAMP_NONCENTER_STRUCTURES_NUMBER * swampDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(SWAMP_BUILDING_STUB).append("StreetDecor").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_SWAMP).toString());
		componentModernSwampStreetDecor_string = config.getString(componentModern+"Swamp Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernSwampStreetDecor_vals = parseDoubleArray(componentModernSwampStreetDecor_string, modifiedDefaults);
		
		
		// ======================== //
		// === Grove components === //
		// ======================== //
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("AnimalPen1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveAnimalCoop_string = config.getString(componentModern+"Grove Animal Pen 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveAnimalCoop_vals = parseDoubleArray(componentModernGroveAnimalCoop_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("ArmorerHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveArmorerHouse1_string = config.getString(componentModern+"Grove Armorer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveArmorerHouse1_vals = parseDoubleArray(componentModernGroveArmorerHouse1_string, modifiedDefaults);
		
//		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
//		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("BigHouse1").toString();
//		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
//		componentModernGroveBigHouse1_string = config.getString(componentModern+"Grove Large House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
//		componentModernGroveBigHouse1_vals = parseDoubleArray(componentModernGroveBigHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("ButcherShop1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveButcherShop1_string = config.getString(componentModern+"Grove Small Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveButcherShop1_vals = parseDoubleArray(componentModernGroveButcherShop1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("ButcherShop2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveButcherShop2_string = config.getString(componentModern+"Grove Large Butcher Shop", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveButcherShop2_vals = parseDoubleArray(componentModernGroveButcherShop2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Cartographer1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveCartographer1_string = config.getString(componentModern+"Grove Cartographer House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveCartographer1_vals = parseDoubleArray(componentModernGroveCartographer1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("FisherCottage1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveFisherCottage1_string = config.getString(componentModern+"Grove Fisher Cottage", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveFisherCottage1_vals = parseDoubleArray(componentModernGroveFisherCottage1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("FletcherHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveFletcherHouse1_string = config.getString(componentModern+"Grove Fletcher House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveFletcherHouse1_vals = parseDoubleArray(componentModernGroveFletcherHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Library1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveLibrary1_string = config.getString(componentModern+"Grove Large Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveLibrary1_vals = parseDoubleArray(componentModernGroveLibrary1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Library2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveLibrary2_string = config.getString(componentModern+"Grove Small Library", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveLibrary2_vals = parseDoubleArray(componentModernGroveLibrary2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 0.5);
		// Cut other weightings in half
		for (int i=1; i<=4; i++) {modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modifiedDefaults, i, modifiedDefaults.get(i) * 0.5);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append(Reference.KEY_Mansion).toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveMansion_string = config.getString(componentModern+"Grove Mansion", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveMansion_vals = parseDoubleArray(componentModernGroveMansion_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("MasonsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveMasonsHouse1_string = config.getString(componentModern+"Grove Mason House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveMasonsHouse1_vals = parseDoubleArray(componentModernGroveMasonsHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("MediumHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveMediumHouse1_string = config.getString(componentModern+"Grove Medium House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveMediumHouse1_vals = parseDoubleArray(componentModernGroveMediumHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("MediumHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveMediumHouse2_string = config.getString(componentModern+"Grove Medium House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveMediumHouse2_vals = parseDoubleArray(componentModernGroveMediumHouse2_string, modifiedDefaults);
//		
//		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 3);
//		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("MeetingPoint4").toString();
//		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
//		componentModernGroveMeetingPoint4_string = config.getString(componentModern+"Grove Large Market", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
//		componentModernGroveMeetingPoint4_vals = parseDoubleArray(componentModernGroveMeetingPoint4_string, modifiedDefaults);
//		
//		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
//		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("MeetingPoint5").toString();
//		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
//		componentModernGroveMeetingPoint5_string = config.getString(componentModern+"Grove Small Market", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
//		componentModernGroveMeetingPoint5_vals = parseDoubleArray(componentModernGroveMeetingPoint5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("ShepherdsHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveShepherdsHouse1_string = config.getString(componentModern+"Grove Shepherd House", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveShepherdsHouse1_vals = parseDoubleArray(componentModernGroveShepherdsHouse1_string, modifiedDefaults);
//		
//		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 4);
//		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallFarm1").toString();
//		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
//		componentModernGroveSmallFarm1_string = config.getString(componentModern+"Grove Small Farm", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
//		componentModernGroveSmallFarm1_vals = parseDoubleArray(componentModernGroveSmallFarm1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse1_string = config.getString(componentModern+"Grove Small House 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse1_vals = parseDoubleArray(componentModernGroveSmallHouse1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse2_string = config.getString(componentModern+"Grove Small House 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse2_vals = parseDoubleArray(componentModernGroveSmallHouse2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse3").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse3_string = config.getString(componentModern+"Grove Small House 3", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse3_vals = parseDoubleArray(componentModernGroveSmallHouse3_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse4").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse4_string = config.getString(componentModern+"Grove Small House 4", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse4_vals = parseDoubleArray(componentModernGroveSmallHouse4_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse5").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse5_string = config.getString(componentModern+"Grove Small House 5", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse5_vals = parseDoubleArray(componentModernGroveSmallHouse5_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse6").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse6_string = config.getString(componentModern+"Grove Small House 6", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse6_vals = parseDoubleArray(componentModernGroveSmallHouse6_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse7").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse7_string = config.getString(componentModern+"Grove Small House 7", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse7_vals = parseDoubleArray(componentModernGroveSmallHouse7_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 3);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("SmallHouse8").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveSmallHouse8_string = config.getString(componentModern+"Grove Small House 8", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveSmallHouse8_vals = parseDoubleArray(componentModernGroveSmallHouse8_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Stable1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveStable1_string = config.getString(componentModern+"Grove Stable 1", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveStable1_vals = parseDoubleArray(componentModernGroveStable1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Stable2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveStable2_string = config.getString(componentModern+"Grove Stable 2", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveStable2_vals = parseDoubleArray(componentModernGroveStable2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Tannery1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveTannery1_string = config.getString(componentModern+"Grove Tannery", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveTannery1_vals = parseDoubleArray(componentModernGroveTannery1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Temple1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveTemple1_string = config.getString(componentModern+"Grove Shrine", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveTemple1_vals = parseDoubleArray(componentModernGroveTemple1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 1);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Temple2").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveTemple2_string = config.getString(componentModern+"Grove Temple", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveTemple2_vals = parseDoubleArray(componentModernGroveTemple2_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("ToolSmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveToolSmith1_string = config.getString(componentModern+"Grove Tool Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveToolSmith1_vals = parseDoubleArray(componentModernGroveToolSmith1_string, modifiedDefaults);
		
		modifiedDefaults = FunctionsVN.copyDoubleArrayWithNthIndexChanged(modernGroveDefaults, 0, modernGroveDefaults.get(0)/groveAverageStructureWeight * 2);
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("Weaponsmith1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveWeaponsmith1_string = config.getString(componentModern+"Grove Weapon Smithy", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveWeaponsmith1_vals = parseDoubleArray(componentModernGroveWeaponsmith1_string, modifiedDefaults);
		
		modifiedDefaults.set(0, modernGroveDefaults.get(0)*9D * groveDecorToHouseRatio); 
		for (int i=1; i<modernGroveDefaults.size(); i++) {modifiedDefaults.set(i, modernGroveDefaults.get(i)*BannerGenerator.GROVE_NONCENTER_STRUCTURES_NUMBER * groveDecorToHouseRatio);}
		modernVanillaComponentVillageType = (new StringBuilder()).append(VN_BUILDING_CLASSPATH_STUB).append(GROVE_BUILDING_STUB).append("StreetDecor1").toString();
		StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add((new StringBuilder(modernVanillaComponentVillageType)).append(BAR_GROVE).toString());
		componentModernGroveStreetDecor1_string = config.getString(componentModern+"Grove Road Decor", Configuration.CATEGORY_GENERAL, convertDoubleArrayToString(modifiedDefaults), (new StringBuilder()).append(Class_COLON).append(modernVanillaComponentVillageType).append(NEWLINE).toString());
		componentModernGroveStreetDecor1_vals = parseDoubleArray(componentModernGroveStreetDecor1_string, modifiedDefaults);
		
		
		componentVillageTypes = config.getStringListWithoutDefaultsInComment("Component Village Types", Configuration.CATEGORY_GENERAL,
				new String[] {
						// Mod buildings
						"astrotibs.villagenames.integration.antiqueatlas.signposts.SignPost|all",
						
						"forestry.apiculture.worldgen.ComponentVillageBeeHouse|plains taiga savanna jungle swamp",
						
						"growthcraft.apples.common.village.ComponentVillageAppleFarm|plains taiga snowy jungle swamp",
						"growthcraft.bamboo.common.village.ComponentVillageBambooYard|plains taiga savanna snowy jungle swamp",
						"growthcraft.bees.common.village.ComponentVillageApiarist|plains taiga savanna jungle swamp",
						"growthcraft.grapes.common.village.ComponentVillageGrapeVineyard|plains taiga snowy swamp",
						"growthcraft.hops.common.village.ComponentVillageHopVineyard|plains taiga snowy swamp",
						"growthcraft.rice.common.village.ComponentVillageRiceField|plains taiga savanna snowy jungle swamp",
						},
				"List of village components that only appear in certain village types. Format is: classPaths|villageTypes\n"
				+ "classPaths: The class address to the specific structure component. If debugMessages is true, every time a village generates, a list of village components not yet specified on this list will be printed to the console.\n"
   				+ "villageTypes: list of the types this component can appear in. Multiple types can be separator with a delimiter of your choice, aside from | (pipe). Use the word \"all\" or \"any\" (no quotes) to allow them to spawn in any village type. Leave this blank, or enter something that doesn't include a village type, to prevent the component from spawning."
				);
		
		
		// --- Decor --- //
		allowTaigaTroughs = config.getBoolean("Decor: Allow Taiga Troughs", Configuration.CATEGORY_GENERAL, true, "Set to false to completely disallow the trough as decor in taiga villages");
		fillTroughsWithWater = config.getBoolean("Decor: Fill Troughs With Water", Configuration.CATEGORY_GENERAL, false, "Whether generated decor troughs are filled with water");
		restrictTaigaTroughs = config.getBoolean("Decor: Restrict Taiga Troughs", Configuration.CATEGORY_GENERAL, false, "Limit taiga troughs only to the well or as street decor. "
				+ "Setting this to false allows them in any flagged taiga decor location, at the risk of them cutting into the parent structure.");
		villagePileRestrictionLevel = config.getInt("Village Pile Restriction Level", Configuration.CATEGORY_GENERAL, 1, 0, 4, "Limits whether piles (hay, pumpkin, melon, snow, ice) can spawn as village decor."
				+ "\n0: No restriction"
				+ "\n1: Do not spawn piles as part of components with animals (to prevent the small chance of suffocation or escape)"
				+ "\n2: Do not spawn piles as part of components (town centers and roadside decor is still allowed)"
				+ "\n3: Do not spawn piles as part of structures (roadside decor is still allowed)"
				+ "\n4: Do not spawn piles"
				);
				
		
		// Misc
		replaceAnvils = config.getBoolean("Replace anvils with smooth stone slabs", Configuration.CATEGORY_GENERAL, false, "Set this to true to replace all instances of anvil generation in VN structures with smooth double stone slabs (like in classic vanilla blacksmiths).");
		useModdedWoodenDoors = config.getBoolean("Use modded wooden doors in mod structures", Configuration.CATEGORY_GENERAL, true, "Set this to false to use the vanilla 1.7 wooden doors, even if supported mod doors are found. Some villagers have trouble opening some modded doors.");
		spawnModdedVillagers = config.getBoolean("Spawn Extra Villagers with mod professions", Configuration.CATEGORY_GENERAL, false, "Villagers spawned in town centers or residential houses can have non-vanilla professions.");
		spawnVillagersInResidences = config.getBoolean("Spawn Extra Villagers in Residences", Configuration.CATEGORY_GENERAL, false, "Spawn villagers with random professions and ages in non-job-specific residential houses.");
		spawnVillagersInTownCenters = config.getBoolean("Spawn Extra Villagers in Town Centers", Configuration.CATEGORY_GENERAL, true, "Spawn villagers with random professions and ages in the town center.");
		nameVillageHorses = config.getBoolean("Name Village Horses", Configuration.CATEGORY_GENERAL, false, "Domesticated horses spawn with names generated from the \"pet\" syllable pool.");
		cleanDroppedItems = config.getBoolean("Clean Dropped Items", Configuration.CATEGORY_GENERAL, true, "Deletes most blocks and items accidentally broken and dropped onto the ground by village generation, such as torches, doors, beds, and chest contents.");
		villageAnimalRestrictionLevel = config.getInt("Village Livestock Restriction Level", Configuration.CATEGORY_GENERAL, 0, 0, 3, "Limits whether animals are spawned in VN village components."
				+ "\n0: No restriction"
				+ "\n1: Do not spawn vanilla animals in their respective components"
				+ "\n2: Do not spawn any animals in their respective components"
				+ "\n3: Do not spawn any village components that would have animals"
				);
		
spawnBiomesNames = config.getStringListWithoutDefaultsInComment("Spawn Biome Names", Configuration.CATEGORY_GENERAL,
				new String[] {
				        "Aspen Grove", // Project Vibrant Journeys
				        "Autumn Forest", // Highlands
				        "Autumn Woods", // ExtrabiomesXL
				        "Badlands", // Highlands
				        "Bamboo Forest", // Biomes o' Plenty, Growthcraft, Sakura
				        "Bamboo Grove", // Biomes o' Plenty
				        "Baobab Fields", // Project Vibrant Journeys
				        "Bayou", // Biomes o' Plenty
				        "Biome Apple Tree", // ManaMetal
				        "Biome Barley", // ManaMetal
				        "Biome Cedar Forest", // ManaMetal
				        "Biome Fertile Forest", // ManaMetal
				        "Biome Flower Pall", // ManaMetal
				        "Biome Flower", // ManaMetal
				        "Biome Forest FX", // ManaMetal
				        "Biome Lavender", // ManaMetal
				        "Biome Magic", // ManaMetal
				        "Biome Oasis", // ManaMetal
				        "Biome Pine Forest", // ManaMetal
				        "Biome Rich Forest", // ManaMetal
				        "Biome Snow Mountain", // ManaMetal
				        "Biome Tall Grass", // ManaMetal
				        "Birch Forest", // Minecraft
                        "Birch Forest M", // Minecraft
				        "Blossoming Fields", // Project Vibrant Journeys
				        "Bog", // Biomes o' Plenty
				        "Boreal Forest", // Biomes o' Plenty
				        "Brushland", // Biomes o' Plenty
				        "Chaparral", // Biomes o' Plenty
				        "Cherry Blossom Grove", // Biomes o' Plenty
				        "Cherry Forest", // Nanex's Cherry Biome
				        "Cherry Grove", // Sui Ke's Cherry
                        "Cold Taiga", // Minecraft
                        "Cold Taiga M", // Minecraft
				        "Coniferous Forest", // Biomes o' Plenty
				        "Deciduous Forest", // Biomes o' Plenty
				        "Dense Forest", // Biomes o' Plenty
				        "Desert", // Minecraft
                        "Desert M", // Minecraft
				        "Dryland", // Biomes o' Plenty
				        "Eucalyptus Forest", // Biomes o' Plenty
				        "Field", // Biomes o' Plenty
				        "Fir Forest", // Biomes o' Plenty
				        "Flower Field", // Biomes o' Plenty
				        "Flower Forest", // Minecraft
				        "Flower Island", // Biomes o' Plenty
				        "Forest", // Minecraft
				        "Forested Field", // Biomes o' Plenty
				        "Frost Forest", // Biomes o' Plenty
				        "Fungal Jungle", // Biomes o' Plenty
				        "Fungi Forest", // Biomes o' Plenty
				        "Garden", // Biomes o' Plenty
				        "Grassland", // Biomes o' Plenty
				        "Grove", // Biomes o' Plenty
				        "Heathland|savanna|oak", // Biomes o' Plenty
				        "Highlands", // Highlands
				        "Ice Plains", // Minecraft
				        "Jacaranda Glade", // Biomes o' Plenty
				        "Jungle Edge", // Minecraft
				        "Jungle Edge M", // Minecraft
                        "Jungle", // Minecraft
                        "Jungle M", // Minecraft
				        "Lavender Field", // Biomes o' Plenty
				        "Lavender Fields", // Biomes o' Plenty
				        "Lowlands", // Highlands
				        "Lush Desert", // Biomes o' Plenty
				        "Lush Redwoods", // ExtrabiomesXL
				        "Lush Savanna", // Biomes o' Plenty
				        "Lush Swamp", // Biomes o' Plenty
				        "Magical Forest", // Thaumcraft
                        "Maple Forest", // Sakura
				        "Maple Woods", // Biomes o' Plenty
                        "Meadow", // Biomes o' Plenty
				        "Meadow Forest", // Biomes o' Plenty
				        "Mediterranean Forest", // Biomes o' Plenty
				        "Mega Spruce Taiga", // Minecraft
				        "Mega Taiga", // Minecraft
				        "Mesa", // Minecraft
				        "Mini Jungle", // ExtrabiomesXL
                        "Mountain", // Biomes o' Plenty
				        "Mountain Foothills", // Biomes o' Plenty
                        "Mountain Taiga", // ExtrabiomesXL
				        "Mushroom Island", // Minecraft
				        "Mystic Grove", // Biomes o' Plenty
				        "Oasis", // Biomes o' Plenty
				        "Orchard", // Biomes o' Plenty
				        "Outback", // Biomes o' Plenty, Highlands
				        "Pasture", // Biomes o' Plenty
				        "Pine Forest", // ExtrabiomesXL
				        "Pinelands", // Highlands
				        "Plains", // Minecraft
				        "Prairie", // Biomes o' Plenty
				        "Pumpkin Patch", // Biomes o' Plenty
				        "Rainforest", // Biomes o' Plenty, ExtrabiomesXL
				        "Redwood Forest", // Biomes o' Plenty, ExtrabiomesXL
				        "Redwood Lush", // ExtrabiomesXL
				        "Redwoods", // Project Vibrant Journeys
				        "Rocky Shrubland", // Biomes o' Plenty
				        "Rocky Steppe", // Alternate Terrain Generation
                        "Roofed Forest", // Minecraft
                        "Roofed Forest M", // Minecraft
				        "Sacred Springs", // Biomes o' Plenty
				        "Sahel", // Highlands
                        "Savanna", // Minecraft
                        "Savanna M", // Minecraft
				        "Scrubland", // Biomes o' Plenty
				        "Seasonal Forest", // Biomes o' Plenty
                        "Seasonal Forest Clearing", // Biomes o' Plenty
				        "Shield", // Biomes o' Plenty
				        "Shrubland", // Biomes o' Plenty
				        "Snow Forest", // ExtrabiomesXL
				        "Snowblossom Grove", // Biomes o' Plenty
				        "Snowy Boreal Forest", // Project Vibrant Journeys
				        "Snowy Coniferous Forest", // Biomes o' Plenty
				        "Snowy Fir Clearing", // Biomes o' Plenty
				        "Snowy Forest", // ExtrabiomesXL
				        "Snowy Maple Woods", // Biomes o' Plenty
				        "Snowy Rainforest", // ExtrabiomesXL
				        "Spruce Woods", // Biomes o' Plenty
				        "Steppe", // Biomes o' Plenty
				        "SuikeCherry Cherry Grove", // Sui Ke's Cherry
				        "Sunflower Plains", // Minecraft
                        "Swampland", // Minecraft
                        "Swampland M", // Minecraft
                        "Taiga", // Minecraft
                        "Taiga M", // Minecraft
				        "Tall Pine Forest", // Highlands
				        "Temperate Rainforest", // Biomes o' Plenty
				        "Tropical Island", // Biomes o' Plenty
				        "Tropical Rainforest", // Biomes o' Plenty
				        "Tropics Rainforest Plains", // Tropicraft
				        "Tropics", // Biomes o' Plenty, Highlands, Tropicraft
				        "Tundra|||nosub", // Biomes o' Plenty
				        "Wetland", // Biomes o' Plenty
				        "Willow Swamp", // Project Vibrant Journeys
				        "Wooded Scrubland", // Biomes o' Plenty
				        "Woodland", // Biomes o' Plenty
				        "Woodlands", // ExtrabiomesXL
				        "Xeric Shrubland", // Biomes o' Plenty
						},
				"Names of biomes which can spawn villages. Only used with Village Generator, and only applies to Overworld. Note that this list is EXCLUSIVE: other mod configs won't override this. You have to paste all biome names here."
    					+ "\nFormat is: biomeName|villageType|materialType|disallowBlockSub OR simply: biomeName"
    					+ "\nbiomeName: the registered string name of the biome. Matching will be case-insensitive and only consider alphanumeric characters."
    					+ "\nvillageType: the type of component structures. Leave this blank to automatically determine. Options: plains, desert, taiga, savanna, snowy, jungle, swamp, grove"
    					+ "\nmaterialType: the building materials used to make the components. Leave this blank to automatically determine. Set as oak if you want to allow mods to override materials. Options: oak, spruce, birch, jungle, acacia, dark_oak, sand, mesa, snow, mushroom, bamboo, cherry"
    					+ "\ndisallowBlockSub: enter \"nosub\" in the last field if you want to disallow biomes from substituting blocks during village generation. Blank, or anything else, allows substitution. This only works for " + Reference.MOD_NAME + " buildings."
    					+ "\nPrinting just the biome name with no pipes is equivalent to biomeName||, which will automatically determine both villageType and materialType."
    				);
		
		StringBuilder biomeTagSB = new StringBuilder();
		for (BiomeDictionary.Type type : BiomeDictionary.Type.values())
		{
			if (biomeTagSB.length() > 0) {biomeTagSB.append(", ");}
			biomeTagSB.append(type.name());
		}
		disallowBlockSubsFromBiomeTag = config.getStringListWithoutDefaultsInComment("Disallow Block Subs From Biome Tag", Configuration.CATEGORY_GENERAL,
				new String[] {
						"SANDY",
						},
				"Biomes with these tags won't automatically substitute blocks in " + Reference.MOD_NAME + " buildings. Vanilla tags are:"
					+ "\n" + biomeTagSB.toString()
				);
		
		if (config.hasChanged()) config.save();
	}

	/**
	 * Used to convert the comma-separated-integer string in the config value into an array of integers
	 * Returns the given default array if the user screws up.
	 */
	public static ArrayList<Double> parseDoubleArray(String configvalue, ArrayList<Double> defaultValues)
	{
		try
		{
			String[] sMPA1_stringarray = configvalue.split(",");
			ArrayList<Double> doubleArrayListToReturn = new ArrayList<Double>();
			
			for (int i=0; i<sMPA1_stringarray.length; i++)
			{
				doubleArrayListToReturn.add(Double.parseDouble(sMPA1_stringarray[i].trim()));
			}

			// HALL OF SHAME
			
			// User entered wrong number of parameters
			if (sMPA1_stringarray.length!=5)
			{
				LogHelper.error("Config entry " + configvalue + " requires five values, not " + sMPA1_stringarray.length + ". Using default values " + convertDoubleArrayToString(defaultValues) + " until this is fixed.");
				return defaultValues;
			}
			
			// User entered a negative component weight
			if (doubleArrayListToReturn.get(0) < 0)
			{
				doubleArrayListToReturn.set(0, 0D);
				LogHelper.error("The first value of config entry " + configvalue + " is a weight and must not be less than zero. It will be set to 0 until this is fixed.");
			}
			
			// User's lower bound for number of structures is negative
			if ((doubleArrayListToReturn.get(1) * newVillageSizeMinimum + doubleArrayListToReturn.get(2)) < 0)
			{
				LogHelper.error("Values two and three of config entry " + configvalue + " can result in fewer than zero of this structure component. Using default values " + convertDoubleArrayToString(defaultValues) + " until this is fixed.");
				return defaultValues;
			}
			
			// User's upper bound for number of structures is negative
			if ((doubleArrayListToReturn.get(3) * newVillageSizeMinimum + doubleArrayListToReturn.get(4)) < 0)
			{
				LogHelper.error("Values four and five of config entry " + configvalue + " will result in fewer than zero of this structure component. Using default values " + convertDoubleArrayToString(defaultValues) + " until this is fixed.");
				return defaultValues;
			}
			
			// User's lower bound for number of structures is greater than their upper bound
			if ((doubleArrayListToReturn.get(1) * (newVillageSizeMinimum+newVillageSizeMaximum)/2F + doubleArrayListToReturn.get(2)) > (doubleArrayListToReturn.get(3) * (newVillageSizeMinimum+newVillageSizeMaximum)/2F + doubleArrayListToReturn.get(4)))
			{
				LogHelper.error("Values two through five of config entry " + configvalue + " result in a higher upper bound than a lower bound for this structure component. Using default values " + convertDoubleArrayToString(defaultValues) + " until this is fixed.");
				return defaultValues;
			}
			
			// This only happens if the user didn't cock up royally
			return doubleArrayListToReturn;
		}
		catch (Exception e) // Config entry was malformed
		{
			LogHelper.error("Config entry " + configvalue + " was malformed. Check that it is five comma-separated integers. Using default values " + convertDoubleArrayToString(defaultValues) + " until this is fixed.");
			return defaultValues;
		}
	}
	
	/**
	 * Converts a double arraylist back into a comma-separated string
	 */
	public static String convertDoubleArrayToString(ArrayList<Double> arraylist, int nDecimals)
	{
		//String s=arraylist.get(0).toString();
		String s=String.format("%1."+nDecimals+"f", arraylist.get(0));
		
		for (int i=1; i<arraylist.size(); i++) 
		{
			//s+=", "+arraylist.get(i).toString();
			s+=", "+String.format("%1."+nDecimals+"f", arraylist.get(i));
		}
		return s;
	}
	public static String convertDoubleArrayToString(ArrayList<Double> arraylist)
	{
		return convertDoubleArrayToString(arraylist, 4);
	}
	
	

	/**
	 * Loads the (classPath|villageType) string lists from newvillages/village_gen.cfg
	 * and assigns them to this instance's variables.
	 */
	public static Map<String, ArrayList> unpackComponentVillageTypes(String[] inputList)
	{
		ArrayList<String> componentClassPaths = new ArrayList<String>();
		ArrayList<String> componentVillageTypes = new ArrayList<String>();
		
		for (String entry : inputList)
		{
			// Remove parentheses
			entry.replaceAll(Reference.ESCAPED_CLOSE_PARENTHESIS, Reference.EMPTYSTRING);
			entry.replaceAll(Reference.ESCAPED_OPEN_PARENTHESIS, Reference.EMPTYSTRING);
			// Split by pipe
			String[] splitEntry = entry.split(Reference.ESCAPED_PIPE);
			
			// Initialize temp fields
			String componentClassPath=Reference.EMPTYSTRING;
			String componentVillageType=Reference.EMPTYSTRING;
			
			// Place entries into variables
			try {componentClassPath = splitEntry[0].trim();}   catch (Exception e) {componentClassPath="FAILSAFE";}
			try {componentVillageType = splitEntry[1].trim();} catch (Exception e) {componentVillageType=Reference.KEY_none;} // If the second field is blank, that implies "don't spawn"
			
			if( !componentClassPath.equals(Reference.EMPTYSTRING)) { // Something was actually assigned in the try block
				componentClassPaths.add(componentClassPath);
				componentVillageTypes.add(componentVillageType);
				}
		}

		Map<String,ArrayList> map =new HashMap();
		map.put(Reference.KEY_ClassPaths,componentClassPaths);
		map.put(Reference.KEY_VillageTypes,componentVillageTypes);
		
		return map;
	}
	

	/**
	 * Loads the (biomeName|villageType|materialType|modSubstitution) string lists from newvillages/village_gen.cfg
	 * and assigns them to this instance's variables.
	 */
	public static Map<String, ArrayList<String>> unpackBiomes(String[] inputList)
	{
		ArrayList<String> biomeNames = new ArrayList<String>();
		ArrayList<String> villageTypes = new ArrayList<String>();
		ArrayList<String> materialTypes = new ArrayList<String>();
		ArrayList<String> disallowModSubs = new ArrayList<String>();
		
		for (String entry : inputList)
		{
			// Remove parentheses
			entry.replaceAll(Reference.ESCAPED_CLOSE_PARENTHESIS, Reference.EMPTYSTRING);
			entry.replaceAll(Reference.ESCAPED_OPEN_PARENTHESIS, Reference.EMPTYSTRING);
			// Split by pipe
			String[] splitEntry = entry.split(Reference.ESCAPED_PIPE);
			
			// Initialize temp fields
			String biomeName=Reference.EMPTYSTRING;
			String villageType=Reference.EMPTYSTRING;
			String materialType=Reference.EMPTYSTRING;
			String disallowBlockSub=Reference.EMPTYSTRING;
			
			// Place entries into variables
			try {biomeName = FunctionsVN.lowercaseAlphanumericString(splitEntry[0].trim());} catch (Exception e) {biomeName=Reference.EMPTYSTRING;}
			try {villageType = splitEntry[1].trim();}                                        catch (Exception e) {villageType=Reference.EMPTYSTRING;}
			try {materialType = splitEntry[2].trim();}                                       catch (Exception e) {materialType=Reference.EMPTYSTRING;}
			try {disallowBlockSub = splitEntry[3].trim();}                                   catch (Exception e) {disallowBlockSub=Reference.EMPTYSTRING;}
			
			if( !biomeName.equals(Reference.EMPTYSTRING)) { // Something was actually assigned in the try block
				biomeNames.add(biomeName);
				villageTypes.add(villageType);
				materialTypes.add(materialType);
				disallowModSubs.add(disallowBlockSub);
				}
		}

		Map<String,ArrayList<String>> map =new HashMap();
		map.put(Reference.KEY_BiomeNames,biomeNames);
		map.put(Reference.KEY_VillageTypes,villageTypes);
		map.put(Reference.KEY_MaterialTypes,materialTypes);
		map.put(Reference.KEY_DisallowBlockSubs,disallowModSubs);
		
		return map;
	}
}
