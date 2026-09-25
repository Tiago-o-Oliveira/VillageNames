package astrotibs.villagenames.utility;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumChatFormatting;

public class Reference
{
	// Contains common constants for the mod
	public static final String MOD_ID = "VillageNames";
	public static final String MOD_NAME = "Village Names";
	public static final String MOD_NAME_COLORIZED = EnumChatFormatting.GOLD + MOD_NAME;
	public static final String VERSION = "@VERSION@";
	public static final String URL = "https://modrinth.com/mod/village-names";
	public static final String VERSION_CHECKER_URL = "https://gitgud.io/AstroTibs/VillageNames/-/raw/1.7.10/CURRENT_VERSION";
	public static final String MOD_CHANNEL = "vnChannel";
	public static final String CLIENT_PROXY = "astrotibs.villagenames.proxy.ClientProxy";
	public static final String SERVER_PROXY = "astrotibs.villagenames.proxy.ServerProxy";
	public static final String COMMON_PROXY = "astrotibs.villagenames.proxy.CommonProxy";
	public static final String GUI_FACTORY = "astrotibs.villagenames.config.gui.VNGuiFactory";
    
	// Mod variables
	public static final String
	MORE_FUN_QUICKSAND_MOD_MODID = "MFQM",
	ANTIQUE_ATLAS_MODID = "antiqueatlas",
    NAME_TIBS = "tibs",
    NAME_ASTROTIBS = "astrotibs",
    NAME_TIBS_OPENP = "tibs (",
    NAME_ASTROTIBS_OPENP = "astrotibs (";
	
    // Elder Guardian class path: prior to 1.11, the Elder is just a normal Guardian with an "Elder" flag turned on.
    // This helps distinguish the two via hard-coding a faux class path
    public static final String ELDER_GUARDIAN_CLASS = "astrotibs.villagenames.prismarine.guardian.entity.monster.EntityElderGuardian";
    public static final String VILLAGER_CLASS = "net.minecraft.entity.passive.EntityVillager";
    public static final int STREET_WIDTH = 3;
    public static final int ROUNDED_AVERAGE_BUILDING_OFFSET_FROM_LEFT_DESERT = 4;
    public static final int ROUNDED_AVERAGE_BUILDING_OFFSET_FROM_LEFT_TAIGA = 4;
    public static final int ROUNDED_AVERAGE_BUILDING_OFFSET_FROM_LEFT_SAVANNA = 4;
    public static final double DECOR_PILE_RADIUS_STANDARD_DEVIATION = 1;
    public static final double DECOR_PILE_STACK_HEIGHT_LIMIT = 2;
	public static final double SPAWN_BLOCK_OFFSET = 0.5D; // If you obtained the spawn x,y,z as ints, add this offset to x and z to ensure it's in the center of the block.
	public static final String MOB_GUARDIAN_VN = "Guardian";
	public static final String ELDER_GEN = "ElderGen"; // The old version of Elder generation for when Guardians were first introduced
	public static final String ELDER_GEN_VN4 = "ElderGen_VN4"; // Regenerating Elder Guardians to account for new entity registry in Village Names 4
	
	// Vanilla village component class paths
	public static final String
	House4Garden_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$House4Garden",
	Church_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$Church",
	House1_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$House1",
	WoodHut_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$WoodHut",
	Hall_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$Hall",
	Field1_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$Field1",
	Field2_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$Field2",
	House2_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$House2",
	House3_CLASS = "net.minecraft.world.gen.structure.StructureVillagePieces$House3",
	
    // Config values
    FOLDER_NAMEPIECES = "namepieces",
	FOLDER_NEWVILLAGES = "newvillages",
    
	// Main config
	CATEGORY_VILLAGER_PROFESSIONS = "villager professions",
	CATEGORY_WELL_KILL_SWITCH = "well kill switch",
	CATEGORY_WORLD_OF_COLOR = "world of color",
	CATEGORY_VILLAGER_SKIN_TONES = "villager skin tones",
	CATEGORY_MISCELLANEOUS = "miscellaneous",
	CATEGORY_NAMING = "naming",
	CATEGORY_MOD_INTEGRATION = "mod integration",
	CATEGORY_ZOMBIE_CONVERSION = "zombie conversion",
	
	// Mods
	DETECTED_MOD = "Detected mod: ",
	CATEGORY_MOD_GROWTHCRAFT = "growthcraft",
	CATEGORY_MOD_DRAGONQUESTRESPECTMOD = "dragonquest respect mod",
	CATEGORY_MOD_IMMERSIVE_ENGINEERING = "immersive engineering",
	CATEGORY_MOD_THAUMCRAFT = "thaumcraft",
	
	// Syllable pools
	SYL_SUF = " name components",
	CATEGORY_VILLAGER_SYLLABLE_POOL = Reference.KEY_villager+SYL_SUF,
	CATEGORY_VILLAGE_SYLLABLE_POOL = Reference.KEY_village+SYL_SUF,
	CATEGORY_TEMPLE_SYLLABLE_POOL = Reference.KEY_temple+SYL_SUF,
	CATEGORY_MINESHAFT_SYLLABLE_POOL = Reference.KEY_mineshaft+SYL_SUF,
	CATEGORY_FORTRESS_SYLLABLE_POOL = Reference.KEY_fortress+SYL_SUF,
	CATEGORY_STRONGHOLD_SYLLABLE_POOL = Reference.KEY_stronghold+SYL_SUF,
	CATEGORY_MONUMENT_SYLLABLE_POOL = Reference.KEY_monument+SYL_SUF,
	CATEGORY_END_CITY_SYLLABLE_POOL = "end city"+SYL_SUF,
	CATEGORY_MANSION_SYLLABLE_POOL = Reference.KEY_mansion+SYL_SUF,
	CATEGORY_GOLEM_SYLLABLE_POOL = Reference.KEY_golem+SYL_SUF,
	CATEGORY_PET_SYLLABLE_POOL = Reference.KEY_pet+SYL_SUF,
	CATEGORY_DRAGON_SYLLABLE_POOL = Reference.KEY_dragon+SYL_SUF,
	CATEGORY_ANGEL_SYLLABLE_POOL = Reference.KEY_angel+SYL_SUF,
	CATEGORY_DEMON_SYLLABLE_POOL = Reference.KEY_demon+SYL_SUF,
	CATEGORY_GOBLIN_SYLLABLE_POOL = Reference.KEY_goblin+SYL_SUF,
	CATEGORY_ALIEN_SYLLABLE_POOL = Reference.KEY_alien+SYL_SUF,
	CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL = "alien village"+SYL_SUF,
	CATEGORY_CUSTOM_SYLLABLE_POOL = Reference.KEY_custom+SYL_SUF,
	
	NAME_PREFIXES = "Prefixes",
	NAME_ROOT_INITIAL_PIECES = "Root: Initial Pieces",
	NAME_ROOT_MIDDLE_PIECES = "Root: Middle Pieces",
	NAME_ROOT_TERMINAL_PIECES = "Root: Terminal Pieces",
	NAME_SUFFIXES = "Suffixes",
	NAME_SYLLABLE_NUMBER_WEIGHTING = "Syllable Count Weighting",
	NAME_PREFIX_CHANCE = "Prefix Chance",
	NAME_SUFFIX_CHANCE = "Suffix Chance",
	
	DESCRIPTION_NEWLINE_BAR_WEIGHTING_INSTRUCTIONS = "\nEntries have a weight of 1 unless a bar and number is added specifying a different weight (e.g. | 1.4)",
	DESCRIPTION_PREFIXES = "Prefixes that can occur before the core name."+DESCRIPTION_NEWLINE_BAR_WEIGHTING_INSTRUCTIONS,
	DESCRIPTION_ROOT_INITIAL = "Core names begin with one of these half-syllables. Use _ to represent a space."+DESCRIPTION_NEWLINE_BAR_WEIGHTING_INSTRUCTIONS,
	DESCRIPTION_ROOT_SYLLABLES = "Core names insert zero or more of these elements to build to their target lengths. Use _ to represent a space, and ^ for a blank entry."
	        + "\nWeighting depends on whether a bar and numbers are included after the element:"
	        + "\nnhi - has a weighting of 1 for the first possible position, and 0 for all later positions."
	        + "\nsca | 2 - has a weighting of 2 for the first possible position, and 0 for all later positions."
	        + "\nya | 5 0 1 - has a weighting of 5 for the first position, 0 for the second, 1 for the third, and 0 for all later positions."
	        + "\nIf a position has 0 for all elements, one will be chosen weighted-randomly from all possible positions.",
	DESCRIPTION_ROOT_TERMINAL = "Core names end with one of these half-syllables. Use _ to represent a space, and ^ for a blank entry.\nThe raw number of ^ entries will be used to determine how frequently a name ends in a vowel sound. Modify with care."+DESCRIPTION_NEWLINE_BAR_WEIGHTING_INSTRUCTIONS,
	DESCRIPTION_SUFFIXES = "Suffixes that can occur after the core name."+DESCRIPTION_NEWLINE_BAR_WEIGHTING_INSTRUCTIONS,
	DESCRIPTION_SYLLABLE_COUNT_WEIGHTING = "How often core names of various lengths are generated. The number in the Nth row is the weighting for N-syllable names.",
	DESCRIPTION_PREFIX_CHANCE = "The fraction of names that include a prefix.",
	DESCRIPTION_SUFFIX_CHANCE = "The fraction of names that include a suffix.",
	
	// Village generator
	CATEGORY_VILLAGE_GENERATOR = "village generator",
	
    // Chest loot
    VN_DESERT_HOUSE = "vn_desert_house",
	VN_PLAINS_HOUSE = "vn_plains_house",
	VN_SAVANNA_HOUSE = "vn_savanna_house",
	VN_SNOWY_HOUSE = "vn_snowy_house",
	VN_TAIGA_HOUSE = "vn_taiga_house",
    VN_GROVE_HOUSE = "vn_grove_house",
	VN_JUNGLE_HOUSE = "vn_jungle_house",
	VN_SWAMP_HOUSE = "vn_swamp_house",
	VN_ARMORER = "vn_armorer",
	VN_BUTCHER = "vn_butcher",
	VN_CARTOGRAPHER = "vn_cartographer",
	VN_FARM = "vn_farm",
	VN_FISHER = "vn_fisher",
	VN_FLETCHER = "vn_fletcher",
	VN_LIBRARY = "vn_library",
	VN_MASON = "vn_mason",
	VN_SHEPHERD = "vn_shepherd",
	VN_TANNERY = "vn_tannery",
	VN_TEMPLE = "vn_temple",
	VN_TOOLSMITH = "vn_toolsmith",
//  VN_WEAPONSMITH = "vn_weaponsmith" // This is just the vanilla blacksmith chest
	DQRM_PAWN_SHOP = "dqrm_pawn_shop", 
	GC_APIARIST = "gc_apiarist",
	IE_CRATE = "ieVillageCrates",
	RATS_PLAGUE_DOCTOR_HOUSE = "rats_plague_doctor_house",
	THC_WIZARD_TOWER = "thc_wizard_tower",
	THC_WIZARD_TOWER_MIS_HOP = "thc_wizard_tower_mis_hop",
	THC_BANK = "thc_bank",
	WY_APOTHECARY = "wy_apothecary",
	WY_BOOK_STORE = "wy_book_store",
	WY_KEEP = "wy_keep", 
	WY_WITCH_SHACK = "wy_witch_shack", // Supposed to be used for random field houses but can be repurposed for villages

	// Professions
	PROFESSION_Armorer = "Armorer",
	PROFESSION_Blacksmith = "Blacksmith",
	PROFESSION_Butcher = "Butcher",
	PROFESSION_Cartographer = "Cartographer",
	PROFESSION_Cleric = "Cleric",
	PROFESSION_Farmer = "Farmer",
	PROFESSION_Fisherman = "Fisherman",
	PROFESSION_Fletcher = "Fletcher",
	PROFESSION_Leatherworker = "Leatherworker",
	PROFESSION_Librarian = "Librarian",
	PROFESSION_Mason = "Mason",
	PROFESSION_Medic = "Medic",
	PROFESSION_Priest = "Priest",
	PROFESSION_Shepherd = "Shepherd",
	PROFESSION_Toolsmith = "Toolsmith",
	PROFESSION_Weaponsmith = "Weaponsmith",
	
	// Keys
	KEY__fromcodex = "_fromcodex",
	KEY__fromvillager = "_fromvillager",
	KEY__nosign = "_nosign",
	KEY_AbandonedBases = "AbandonedBases",
	KEY_active = "active",
	KEY_alien = "alien",
	KEY_alienvillage = "alienvillage",
	KEY_all = "all",
	KEY_angel = "angel",
	KEY_any = "any",
	KEY_Aspects = "Aspects",
	KEY_Amount = "Amount",
	KEY_Base = "Base",
	KEY_base = "base",
	KEY_BB = "BB",
	KEY_biomeName = "biomeName",
	KEY_BiomeNames = "BiomeNames",
	KEY_BlockEntityTag = "BlockEntityTag",
	KEY_Children = "Children",
	KEY_ChunkX = "ChunkX",
	KEY_ChunkZ = "ChunkZ",
	KEY_ClassPaths = "ClassPaths",
	KEY_Color = "Color",
	KEY_color = "color",
	KEY_custom = "custom",
	KEY_demon = "demon",
	KEY_DisallowBlockSubs = "DisallowModSubs",
	KEY_dragon = "dragon",
	KEY_DUMMY = "DUMMY",
	KEY_dummy = "dummy",
	KEY_dummyOffset = "dummyOffset",
	KEY_Empty = "Empty",
	KEY_EndCities = "EndCities",
	KEY_EndCity = "EndCity",
	KEY_endcity = "endcity",
	KEY_facing = "facing",
	KEY_FluidName = "FluidName",
	KEY_formed = "formed",
	KEY_Fortress = "Fortress",
	KEY_fortress = "fortress",
	KEY_Fortresses = "Fortresses",
	KEY_fromCodex = "fromCodex",
	KEY_fromEntity = "fromEntity",
	KEY_FronosVillage = "FronosVillage",
	KEY_FronosVillages = "FronosVillages",
	KEY_GC_AbandonedBase = "GC_AbandonedBase",
	KEY_goblin = "goblin",
	KEY_golem = "golem",
	KEY_hardcoreenderdragon_EndIsland = "hardcoreenderdragon_EndIsland",
	KEY_hardcoreenderdragon_EndTower = "hardcoreenderdragon_EndTower",
	KEY_Heat = "Heat",
	KEY_id = "id",
	KEY_inventory = "inventory",
	KEY_isColony = "isColony",
	KEY_ImmersiveEngineering_Lantern = "ImmersiveEngineering:Lantern",
	KEY_ImmersiveEngineering_ModWorkbench = "ImmersiveEngineering:ModWorkbench",
	KEY_IsStanding = "IsStanding",
	KEY_KoentusVillage = "KoentusVillage",
	KEY_KoentusVillages = "KoentusVillages",
	KEY_Length = "Length",
	KEY_Mansion = "Mansion",
	KEY_mansion = "mansion",
	KEY_Mansions = "Mansions",
	KEY_materialType = "materialType",
	KEY_MaterialTypes = "MaterialTypes",
	KEY_Mineshaft = "Mineshaft",
	KEY_mineshaft = "mineshaft",
	KEY_Mineshafts = "Mineshafts",
	KEY_mirrored = "mirrored",
	KEY_Monument = "Monument",
	KEY_monument = "monument",
	KEY_Monuments = "Monuments",
	KEY_MoonVillage = "MoonVillage",
	KEY_MoonVillages = "MoonVillages",
	KEY_NamedStructures = "NamedStructures",
	KEY_namePrefix = "namePrefix",
	KEY_nameRoot = "nameRoot",
	KEY_nameSuffix = "nameSuffix",
	KEY_NibiruVillage = "NibiruVillage",
	KEY_NibiruVillages = "NibiruVillages",
	KEY_none = "none",
	KEY_nosub = "nosub",
	KEY_null = "null",
	KEY_offset = "offset",
	KEY_OTGTemple = "OTGTemple",
	KEY_OTGVillage = "OTGVillage",
	KEY_Pattern = "Pattern",
	KEY_Patterns = "Patterns",
	KEY_pet = "pet",
	KEY_pos = "pos",
	KEY_Powered = "Powered",
	KEY_preVN = "preVN",
	KEY_process = "process",
	KEY_processMax = "processMax",
	KEY_Professions = "Professions",
	KEY_RitualTicks = "RitualTicks",
	KEY_Rot = "Rot",
	KEY_sign0 = "sign0",
	KEY_sign1 = "sign1",
	KEY_sign2 = "sign2",
	KEY_sign3 = "sign3",
	KEY_signX = "signX",
	KEY_signY = "signY",
	KEY_signZ = "signZ",
	KEY_Skull = "Skull",
	KEY_SkullType = "SkullType",
	KEY_SPLIT_BY_COMMA_AND_REMOVE_LEADING_AND_TRAILING_SPACES = "\\s*,\\s*",
	KEY_SPLIT_BY_HYPHEN_AND_REMOVE_LEADING_AND_TRAILING_SPACES = "\\s*-\\s*",
	KEY_Stronghold = "Stronghold",
	KEY_stronghold = "stronghold",
	KEY_Strongholds = "Strongholds",
	KEY_tank = "tank",
	KEY_TeDP = "TeDP",
	KEY_Temple = "Temple",
	KEY_temple = "temple",
	KEY_Temples = "Temples",
	KEY_TileCrucible = "TileCrucible",
	KEY_TicksHeated = "TicksHeated",
	KEY_town = "town",
	KEY_Town = "Town",
	KEY_townColor = "townColor",
	KEY_townColor2 = "townColor2",
	KEY_townColor3 = "townColor3",
	KEY_townColor4 = "townColor4",
	KEY_townColor5 = "townColor5",
	KEY_townColor6 = "townColor6",
	KEY_townColor7 = "townColor7",
	KEY_village = "village",
	KEY_Village = "Village",
	KEY_villagenames = "villagenames",
	KEY_villagenames_ = "villagenames_",
	KEY_villagenames_DUMMY = "villagenames_DUMMY",
	KEY_villagenames_ec = "villagenames_ec",
	KEY_villagenames_fo = "villagenames_fo",
	KEY_villagenames_gcab = "villagenames_gcab",
	KEY_villagenames_gcmv = "villagenames_gcmv",
	KEY_villagenames_heei = "villagenames_heei",
	KEY_villagenames_heet = "villagenames_heet",
	KEY_villagenames_ma = "villagenames_ma",
	KEY_villagenames_mi = "villagenames_mi",
	KEY_villagenames_mo = "villagenames_mo",
	KEY_villagenames_mpfv = "villagenames_mpfv",
	KEY_villagenames_mpkv = "villagenames_mpkv",
	KEY_villagenames_mpnv = "villagenames_mpnv",
	KEY_villagenames_st = "villagenames_st",
	KEY_villagenames_te = "villagenames_te",
	KEY_villagenames_Village = "villagenames_Village",
	KEY_villager = "villager",
	KEY_Villages = "Villages",
	KEY_villageType = "villageType",
	KEY_VillageTypes = "VillageTypes",
	KEY_water = "water",
	KEY_VNWoolReplaced = "VNWoolReplaced",
	KEY_x = "x",
	KEY_y = "y",
	KEY_z = "z",
	
	RESOURCE__NON = "_non",
	RESOURCE_DOTPNG = ".png",
	RESOURCE_TIBS_LOWERCASE = "tibs",
	RESOURCE_VILLAGER = "villager/",
	
	// Characters
	EMPTYSTRING = "",
	UNDERSCORE = "_",
	SPACE_1 = " ",
	DOLLARSIGN = "$",
	LETTER_F = "F",
	LETTER_P = "P",
	ESCAPED_OPEN_PARENTHESIS = "\\(",
	ESCAPED_CLOSE_PARENTHESIS = "\\)",
	ESCAPED_PIPE = "\\|",
	ESCAPED_CARET = "\\^",
	CARET = "^",
	COLON = ":",
	COMMA = ",",
	
	// Banner
	BASE = "bs",                       // bottom third colored
	CHIEF = "ts",                      // top third colored
	PALE_DEXTER = "ls",                // left third colored
	PALE_SINISTER = "rs",              // right third colored
	PALE = "cs",                       // center vertical line
	FESS = "ms",                       // center horizontal line
	BEND = "drs",                      // line from upper-left to lower-right
	BEND_SINISTER = "dls",             // line from upper-right to lower-left
	PALY = "ss",                       // vertical pinstripes
	SALTIRE = "cr",                    // 'X' shape
	CROSS = "sc",                      // '+' shape
	PER_BEND_SINISTER = "ld",          // upper-left half colored
	PER_BEND = "rud",                  // upper-right half colored
	PER_BEND_INVERTED = "lud",         // lower-left half colored
	PER_BEND_SINISTER_INVERTED = "rd", // lower-right half colored
	PER_PALE = "vh",                   // left half colored
	PER_PALE_INVERTED = "vhr",         // right half colored
	PER_FESS = "hh",                   // top half colored
	PER_FESS_INVERTED = "hhb",         // bottom half colored
	BASE_DEXTER_CANTON = "bl",         // square in lower-left corner
	BASE_SINISTER_CANTON = "br",       // square in lower-right corner
	CHIEF_DEXTER_CANTON = "tl",        // square in upper-left corner
	CHIEF_SINISTER_CANTON = "tr",      // square in upper-right corner
	CHEVRON = "bt",                    // triangle at bottom
	INVERTED_CHEVRON = "tt",           // triangle at top
	BASE_INDENTED = "bts",             // scallop shapes at bottom
	CHIEF_INDENTED = "tts",            // scallop shapes at top
	ROUNDEL = "mc",                    // circle in center
	LOZENGE = "mr",                    // rhombus in center
	BORDURE = "bo",                    // border
	DYED_BORDURE_INDENTED = "cbo",     // fancy border
	DYED_FIELD_MASONED = "bri",        // brick pattern
	GRADIENT = "gra",                  // color at top
	BASE_GRADIENT = "gru",             // color at bottom
	DYED_CREEPER_CHARGE = "cre",       // creeper face
	DYED_SKULL_CHARGE = "sku",         // skull and crossbones
	DYED_FLOWER_CHARGE = "flo",        // flower icon
	DYED_THING = "moj",                // Mojang logo
	FORCE_ACCENT = "FORCEACCENT", // Forces a banner to have a random accent decoration
	BEHIND = "BEHIND", // Forces a banner accent to fall behind the main pattern, as opposed to being on top
	
	// Reflection
	REFL_addDefaultEquipmentAndRecipies = "addDefaultEquipmentAndRecipies",
	REFL_addDefaultEquipmentAndRecipies_OBF = "func_70950_c",
	REFL_animationMetadata = "animationMetadata",
	REFL_animationMetadata_OBF = "field_110982_k",
	REFL_biomeName = "biomeName",
	REFL_biomeName_OBF = "field_76791_y",
	REFL_buyingList = "buyingList",
	REFL_buyingList_OBF = "field_70963_i",
	REFL_careerId = "careerId",
	REFL_careerId_OBF = "field_175563_bv",
	REFL_careerLevel = "careerLevel",
	REFL_careerLevel_OBF = "field_175562_bw",
	REFL_conversionTime = "conversionTime",
	REFL_conversionTime_OBF = "field_82234_d",
	REFL_coordBaseMode = "coordBaseMode",
	REFL_coordBaseMode_OBF = "field_74885_f",
	REFL_generateComponent = "generateComponent",
	REFL_generateComponent_OBF = "func_176067_c",
	REFL_genNetherBridge = "genNetherBridge",
	REFL_genNetherBridge_OBF = "field_73172_c",
	REFL_getConversionProgress = "getConversionProgress",
	REFL_getConversionProgress_OBF = "func_190735_dq",
	REFL_getConversionTimeBoost = "getConversionTimeBoost",
	REFL_getConversionTimeBoost_OBF = "func_82233_q",
	REFL_getNextVillageComponent = "getNextVillageComponent",
	REFL_getNextVillageComponent_OBF = "func_75081_c",
	REFL_mineshaftGenerator = "mineshaftGenerator",
	REFL_mineshaftGenerator_OBF = "field_73223_w",
	REFL_oceanMonumentGenerator = "oceanMonumentGenerator",
	REFL_oceanMonumentGenerator_OBF = "field_177474_A",
	REFL_populateBuyingList = "populateBuyingList",
	REFL_populateBuyingList_OBF = "func_175554_cu",
	REFL_register = "register",
	REFL_register_OBF = "func_192118_a",
	REFL_scatteredFeatureGenerator = "scatteredFeatureGenerator",
	REFL_scatteredFeatureGenerator_OBF = "field_73233_x",
	REFL_startPiece = "startPiece",
	REFL_strongholdGenerator = "strongholdGenerator",
	REFL_strongholdGenerator_OBF = "field_73225_u",
	REFL_structureGenerators = "structureGenerators",
	REFL_structureGenerators_OBF = "field_82696_f",
	REFL_villageGenerator = "villageGenerator",
	REFL_villageGenerator_OBF = "field_73224_v",
	
	// UUIDs and skull texture values
	AstroTibs_UUID = "f08e25bc-411c-48f5-a623-634c2c213387",
	AstroTibs_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDg4Nzk3NDI1OCwKICAicHJvZmlsZUlkIiA6ICJmMDhlMjViYzQxMWM0OGY1YTYyMzYzNGMyYzIxMzM4NyIsCiAgInByb2ZpbGVOYW1lIiA6ICJBc3Ryb1RpYnMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTI0MjQ3ZDgxYTc0ZmU4ZDc1MWVjMzBmZTNkZGJiYTQ3Y2YwNGJlZDQ5MmE0NGMwMDdjZmJjYjkxNzYyZGQwNyIKICAgIH0KICB9Cn0=",
	BluSunrize_UUID = "f34afdfb-996b-4020-b8a2-b740e2937b29",
	BluSunrize_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDk2NzYxNjU5MCwKICAicHJvZmlsZUlkIiA6ICJmMzRhZmRmYjk5NmI0MDIwYjhhMmI3NDBlMjkzN2IyOSIsCiAgInByb2ZpbGVOYW1lIiA6ICJCbHVTdW5yaXplIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzkyMWVlZjAzM2M4MTUwMjE3ZGE0NmRlN2I0NTA4YWNlYzlhNzg4NTI4ZDAzNjY5Nzk0OGFiNDBhZGMwNjUwZWUiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==",
	Dakotah2468_UUID = "d01dca03-42ba-4052-a1e7-d5ee8bf25ed6",
	Dakotah2468_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1Mjg2MzI0MTc0MSwKICAicHJvZmlsZUlkIiA6ICJkMDFkY2EwMzQyYmE0MDUyYTFlN2Q1ZWU4YmYyNWVkNiIsCiAgInByb2ZpbGVOYW1lIiA6ICJEYWtvdGFoMjQ2OCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83ZTc1YjMyZGMzODU4ZDI5YzUwMTViMGRmYmQzM2NjN2Y0ZmM2MThlYzU3ZDQ2NDVkOWU5NmU4Mzk0YTJjZmJjIgogICAgfQogIH0KfQ==",
	DelirusCrux_UUID = "560b25b5-1ad0-4495-9f4a-f39cae83d0c9",
	DelirusCrux_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDg5NTQ4NDY2OSwKICAicHJvZmlsZUlkIiA6ICI1NjBiMjViNTFhZDA0NDk1OWY0YWYzOWNhZTgzZDBjOSIsCiAgInByb2ZpbGVOYW1lIiA6ICJEZWxpcnVzQ3J1eCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9kY2NmYzU5YWY5OTY3MWM4ZDMwYzkzYmYyNzMyNzJjYjM0YzU4Zjg0OGE1ZTE1OWE4ODM5Nzc5Zjc0Yjc3OWEwIgogICAgfQogIH0KfQ==",
	Emoniph_UUID = "9004a217-117a-4fca-9aae-df52436b6eb7",
	Emoniph_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDk2ODA1MDE4NywKICAicHJvZmlsZUlkIiA6ICI5MDA0YTIxNzExN2E0ZmNhOWFhZWRmNTI0MzZiNmViNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJFbW9uaXBoIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzU1YjcwM2I2ZWVhMjMyZWY4NjQxZDliMTRmOTAwMTA0NGNhZWM4YTdhZDE4MjY4ZTE4N2U2ZmIwN2NmNzVmMzciCiAgICB9CiAgfQp9",
	HazelBiter_UUID = "206f1496-ac01-40b9-a6a3-d74a6915d7e0",
	HazelBiter_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDg5NTk2ODMzNSwKICAicHJvZmlsZUlkIiA6ICIyMDZmMTQ5NmFjMDE0MGI5YTZhM2Q3NGE2OTE1ZDdlMCIsCiAgInByb2ZpbGVOYW1lIiA6ICJIYXplbEJpdGVyIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzI3MTRhYmZjZmY3MWJmZGZjNjViYWUzMmEzODFmZDM1N2M2YWExZDlhYTQ0NmVlZTUyZDhlM2M4NDJkNjVmYjAiCiAgICB9CiAgfQp9",
	jss2a98aj_UUID = "3ccedf3f-9288-4690-8776-453b8ab35531",
	jss2a98aj_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzY1MjY1NywKICAicHJvZmlsZUlkIiA6ICIzY2NlZGYzZjkyODg0NjkwODc3NjQ1M2I4YWIzNTUzMSIsCiAgInByb2ZpbGVOYW1lIiA6ICJqc3MyYTk4YWoiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDgwMzQzNDMzNDliMzI4OThkN2EwM2YzYmMyYmNjYTFhMDViMDlhNzY3ZjVkODIwNDgwNmUyMjA3ZDc2NTE5OSIKICAgIH0KICB9Cn0=",
	KibaTheBarbarian_UUID = "b338285d-d650-403e-b0a6-db2ab1ac53be",
	KibaTheBarbarian_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzY4ODMyMiwKICAicHJvZmlsZUlkIiA6ICJiMzM4Mjg1ZGQ2NTA0MDNlYjBhNmRiMmFiMWFjNTNiZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJLaWJhVGhlQmFyYmFyaWFuIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2JkZmI3NWRkMmZhODc5NzMwMDc1M2Q5NTE2ODA5NjI2Mjk0MmVhODI2NjE1YTc4NDU3MjQ2MTg1NWYyZjM0NjIiCiAgICB9CiAgfQp9",
	Lonemind_UUID = "32a58e30-67bd-4777-8c24-863b68bb2a6a",
	Lonemind_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzcyODQwOCwKICAicHJvZmlsZUlkIiA6ICIzMmE1OGUzMDY3YmQ0Nzc3OGMyNDg2M2I2OGJiMmE2YSIsCiAgInByb2ZpbGVOYW1lIiA6ICJMb25lbWluZCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS81MjAxZTMxYWFiMDM3M2ZkYjQ4NTM3NDhhNGYxZWIwM2Y4Y2M4OGE0MWIzM2EzNWIxNzlmYWEzMDBmNDczMWJkIgogICAgfQogIH0KfQ==",
	Overjay_UUID = "14b20ec5-74ee-4aff-9931-f6b34af2985d",
	Overjay_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzc1OTUzMiwKICAicHJvZmlsZUlkIiA6ICIxNGIyMGVjNTc0ZWU0YWZmOTkzMWY2YjM0YWYyOTg1ZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJPdmVyamF5IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzQ5ZGU4Yzk3NWMxMzVhOTExMjkzMWY2YTg1ZDc3OTliNThkYzVjMmU2NmE3Mjg4MDNlNmJiOTI4YzgwNWFmMTgiCiAgICB9CiAgfQp9",
	Roadhog360_UUID = "390d0a39-5541-4e8e-8f07-115bb41684c4",
	Roadhog360_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDg5NDg3MTM5MywKICAicHJvZmlsZUlkIiA6ICIzOTBkMGEzOTU1NDE0ZThlOGYwNzExNWJiNDE2ODRjNCIsCiAgInByb2ZpbGVOYW1lIiA6ICJSb2FkaG9nMzYwIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzYxZjg1MGJkMzg5ZWY3M2JlMGEyYjRhYjJiZDc4ZGI2MDQ3Y2IyNjg1YjVmMmE1ZDUwZTE1NmY1ZTJhZGU5ZGQiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfSwKICAgICJDQVBFIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lN2RmZWExNmRjODNjOTdkZjAxYTEyZmFiYmQxMjE2MzU5YzBjZDBlYTQyZjk5OTliNmU5N2M1ODQ5NjNlOTgwIgogICAgfQogIH0KfQ==",
	THASSELHOFF_UUID = "a2db56b6-005b-48af-80e7-7c1a745a68b8",
	THASSELHOFF_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzgwMTczMSwKICAicHJvZmlsZUlkIiA6ICJhMmRiNTZiNjAwNWI0OGFmODBlNzdjMWE3NDVhNjhiOCIsCiAgInByb2ZpbGVOYW1lIiA6ICJUSEFTU0VMSE9GRiIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9kYjdkZDdhNGI1M2JjNjk2YjA1ZDViYmY1MWI4OGEwMWIzZDcxMGZjZmRjZTQwNWY5ZTdkYmYxNGY4YjQ3ZDQ5IgogICAgfQogIH0KfQ==",
	Unspoken1807_UUID = "3f236591-f79b-4f0f-813d-ae59e616284f",
	Unspoken1807_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzgzMDk2MSwKICAicHJvZmlsZUlkIiA6ICIzZjIzNjU5MWY3OWI0ZjBmODEzZGFlNTllNjE2Mjg0ZiIsCiAgInByb2ZpbGVOYW1lIiA6ICJVbnNwb2tlbjE4MDciLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmU0YzQxZjViNjFjNjY2OWE3YTQ4YTQzYzNkOGYzMjNhZGY0MGVhZGI0M2NjNDMyMDMwYThlN2Y3ZDUxNjU3YSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9",
	WhatsUpMoe2_UUID = "2bd2f7f0-8df5-4b1b-aac4-febffb77af9d",
	WhatsUpMoe2_SKULLVALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDkxNzg3MDE1MywKICAicHJvZmlsZUlkIiA6ICIyYmQyZjdmMDhkZjU0YjFiYWFjNGZlYmZmYjc3YWY5ZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJXaGF0c1VwTW9lMiIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9jMWEwOTZmZjJlNjkxNzkyOGRhY2I3NjE0NGRmYzRkOTU4YmQxNDMyN2QwYzNhNjUwMmQ3Yzk4M2FjZDkxOTE4IgogICAgfQogIH0KfQ=="
	;
	public static HashMap<String, String> UUID_to_SkullValue = new HashMap<String, String>();
	static {
		UUID_to_SkullValue.put(AstroTibs_UUID, AstroTibs_SKULLVALUE);
		UUID_to_SkullValue.put(BluSunrize_UUID, BluSunrize_SKULLVALUE);
		UUID_to_SkullValue.put(Dakotah2468_UUID, Dakotah2468_SKULLVALUE);
		UUID_to_SkullValue.put(DelirusCrux_UUID, DelirusCrux_SKULLVALUE);
		UUID_to_SkullValue.put(Emoniph_UUID, Emoniph_SKULLVALUE);
		UUID_to_SkullValue.put(HazelBiter_UUID, HazelBiter_SKULLVALUE);
		UUID_to_SkullValue.put(jss2a98aj_UUID, jss2a98aj_SKULLVALUE);
		UUID_to_SkullValue.put(KibaTheBarbarian_UUID, KibaTheBarbarian_SKULLVALUE);
		UUID_to_SkullValue.put(Lonemind_UUID, Lonemind_SKULLVALUE);
		UUID_to_SkullValue.put(Overjay_UUID, Overjay_SKULLVALUE);
		UUID_to_SkullValue.put(Roadhog360_UUID, Roadhog360_SKULLVALUE);
		UUID_to_SkullValue.put(THASSELHOFF_UUID, THASSELHOFF_SKULLVALUE);
		UUID_to_SkullValue.put(Unspoken1807_UUID, Unspoken1807_SKULLVALUE);
		UUID_to_SkullValue.put(WhatsUpMoe2_UUID, WhatsUpMoe2_SKULLVALUE);
	}
	public static String[] skull_UUIDs = new String[] {
			KEY_none,
			AstroTibs_UUID,
			BluSunrize_UUID,
			Dakotah2468_UUID,
			DelirusCrux_UUID,
			Emoniph_UUID,
			HazelBiter_UUID,
			jss2a98aj_UUID,
			KibaTheBarbarian_UUID,
			Lonemind_UUID,
			Overjay_UUID,
			Roadhog360_UUID,
			THASSELHOFF_UUID,
			Unspoken1807_UUID,
			WhatsUpMoe2_UUID,
	};
	public static double[] skull_weightings = new double[] {
			// Number of single building contributions times 6,
			// two-person contributions times 3,
			// and three-person contributions times 2.
			(41 + 35 + 30 + 40 + 34) * 6, // Vanilla Plains, Desert, Taiga, Savanna, and Snowy structures (times six, see above)
			506, // AstroTibs
			2, // BluSunrize
			2, // DelirusCrux
			9, // Dakotah2468
			9, // Emoniph
			9, // HazelBiter
			90, // jss2a98aj
			20, // KibaTheBarbarian
			42, // Lonemind
			6, // Overjay
			6, // Roadhog360
			599, // THASSELHOFF
			59, // Unspoken1807
			48, // WhatsUpMoe2
	};
	
    public static int[] decorDistances = new int[]{-2,-1, 0, 1, 2, 3, 4, 5}; // Distances from -2 (middle of the road) to 5
    public static double[] plainsDecorWeights = new double[8];
    public static double[] desertDecorWeights = new double[8];
    public static double[] taigaDecorWeights = new double[8];
    public static double[] savannaDecorWeights = new double[8];
    public static double[] snowyDecorWeights = new double[8];
    public static double[] jungleDecorWeights = new double[]{1, 2, 3, 8, 4, 2, 0, 0};
    public static double[] swampDecorWeights = new double[]{0, 1, 9, 5, 0, 0, 0, 0};
    public static double[] groveDecorWeights = new double[8];
    static {
    	// Decor distance distributions
    	
    	for (int[] streetEntry : new int[][] {
    	//  -2 -1  0  1  2  3  4  5   Weight
    		{0, 0, 0, 1, 1, 1, 1, 1,  2}, // corner_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // corner_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // corner_03
    		{0, 0, 0, 0, 1, 0, 0, 0,  2}, // crossroad_01
    		{0, 0, 0, 3, 1, 0, 0, 0,  1}, // crossroad_02
    		{0, 0, 0, 1, 0, 1, 0, 0,  2}, // crossroad_03
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_04
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_05
    		{1, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_06
    		{0, 0, 0, 1, 2, 2, 0, 0,  4}, // straight_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  7}, // straight_03
    		{0, 0, 0, 0, 0, 0, 0, 0,  7}, // straight_04
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // straight_05
    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_06
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // turn_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_03
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_04
    	})
    	{
    		// Get the first N-1 elements of each row and multiply by the Nth element (the weighting)
    		double[] streetEntryDistributionsTimesWeight = new double[streetEntry.length-1];
    		for (int i=0; i<streetEntryDistributionsTimesWeight.length; i++) {streetEntryDistributionsTimesWeight[i] = streetEntry[i] * streetEntry[streetEntry.length-1];}
    		// Add to the final array
    		plainsDecorWeights = FunctionsVN.sumTwoArraysElementWise(plainsDecorWeights, streetEntryDistributionsTimesWeight);
    	}
    	
    	for (int[] streetEntry : new int[][] {
       	//  -2 -1  0  1  2  3  4  5   Weight
    		{0, 0, 0, 1, 0, 0, 0, 0,  3}, // corner_01
    		{0, 0, 0, 1, 0, 0, 0, 0,  3}, // corner_02
    		{1, 0, 0, 1, 0, 0, 0, 0,  3}, // crossroad_01
//    		{1, 0, 0, 1, 1, 0, 0, 0,  3}, // crossroad_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // crossroad_03
//    		{1, 1, 0, 0, 0, 0, 0, 0,  3}, // square_01
    		{1, 0, 1, 0, 0, 0, 0, 0,  3}, // square_02
    		{0, 0, 2, 0, 0, 0, 0, 0,  4}, // straight_01
    		{0, 0, 1, 1, 0, 0, 0, 0,  4}, // straight_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // straight_03
    		{0, 0, 1, 0, 0, 0, 0, 0,  3}, // turn_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_01
    		{0, 0, 1, 0, 0, 0, 0, 0,  1}, // terminator_02
    	})
    	{
    		// Get the first N-1 elements of each row and multiply by the Nth element (the weighting)
    		double[] streetEntryDistributionsTimesWeight = new double[streetEntry.length-1];
    		for (int i=0; i<streetEntryDistributionsTimesWeight.length; i++) {streetEntryDistributionsTimesWeight[i] = streetEntry[i] * streetEntry[streetEntry.length-1];}
    		// Add to the final array
    		desertDecorWeights = FunctionsVN.sumTwoArraysElementWise(desertDecorWeights, streetEntryDistributionsTimesWeight);
    	}
    	
    	for (int[] streetEntry : new int[][] {
       	//  -2 -1  0  1  2  3  4  5   Weight
    		{0, 0, 0, 1, 1, 1, 1, 1,  2}, // corner_01
    		{1, 0, 1, 0, 0, 0, 0, 0,  2}, // corner_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // corner_03
    		{0, 0, 0, 0, 1, 0, 0, 0,  1}, // crossroad_01
    		{0, 0, 0, 3, 1, 0, 1, 0,  1}, // crossroad_02
    		{0, 0, 0, 1, 0, 1, 0, 0,  2}, // crossroad_03
    		{0, 1, 0, 0, 0, 0, 0, 0,  2}, // crossroad_04
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_05
    		{1, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_06
    		{0, 0, 0, 1, 2, 2, 0, 0,  4}, // straight_01
    		{2, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_03
    		{0, 1, 0, 0, 0, 0, 0, 0,  7}, // straight_04
    		{2, 0, 0, 0, 0, 0, 0, 0,  7}, // straight_05
    		{3, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_06
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // turn_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_01 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_02 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_03 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_04 (uses Plains version)
    	})
    	{
    		// Get the first N-1 elements of each row and multiply by the Nth element (the weighting)
    		double[] streetEntryDistributionsTimesWeight = new double[streetEntry.length-1];
    		for (int i=0; i<streetEntryDistributionsTimesWeight.length; i++) {streetEntryDistributionsTimesWeight[i] = streetEntry[i] * streetEntry[streetEntry.length-1];}
    		// Add to the final array
    		taigaDecorWeights = FunctionsVN.sumTwoArraysElementWise(taigaDecorWeights, streetEntryDistributionsTimesWeight);
    	}
    	
    	for (int[] streetEntry : new int[][] {
       	//  -2 -1  0  1  2  3  4  5   Weight
    		{0, 0, 0, 1, 1, 1, 1, 1,  2}, // corner_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // corner_03
    		{0, 0, 1, 1, 0, 0, 0, 0,  1}, // crossroad_02
    		{1, 0, 0, 1, 0, 1, 0, 0,  2}, // crossroad_03
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_04
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_05
    		{1, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_06
//    		{0, 0, 3, 0, 0, 0, 0, 0,  2}, // crossroad_07
    		{0, 0, 1, 0, 0, 0, 0, 0,  2}, // split_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // split_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  7}, // straight_04
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // straight_05
//    		{1, 0, 1, 0, 0, 0, 0, 0,  4}, // straight_06
    		{0, 0, 0, 0, 2, 0, 0, 0,  4}, // straight_08 (one of the 0-distances is used in a structure)
    		{0, 0, 2, 0, 0, 0, 0, 0,  4}, // straight_09
    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_10
//    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_11
    		{0, 0, 0, 0, 0, 0, 0, 0,  3}, // turn_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_01 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_02 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_03 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_04 (uses Plains version)
    		{0, 0, 0, 0, 0, 1, 1, 1,  1}, // terminator_05
    	})
    	{
    		// Get the first N-1 elements of each row and multiply by the Nth element (the weighting)
    		double[] streetEntryDistributionsTimesWeight = new double[streetEntry.length-1];
    		for (int i=0; i<streetEntryDistributionsTimesWeight.length; i++) {streetEntryDistributionsTimesWeight[i] = streetEntry[i] * streetEntry[streetEntry.length-1];}
    		// Add to the final array
    		savannaDecorWeights = FunctionsVN.sumTwoArraysElementWise(savannaDecorWeights, streetEntryDistributionsTimesWeight);
    	}
    	
    	for (int[] streetEntry : new int[][] {
       	//  -2 -1  0  1  2  3  4  5   Weight
    		{0, 0, 3, 1, 0, 1, 0, 1,  2}, // corner_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // corner_02
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // corner_03
    		{0, 0, 0, 0, 1, 0, 0, 0,  1}, // crossroad_01
    		{1, 0, 0, 5, 1, 0, 0, 0,  2}, // crossroad_02
    		{2, 0, 0, 1, 0, 1, 0, 0,  2}, // crossroad_03
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_04
    		{0, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_05
    		{1, 0, 0, 0, 0, 0, 0, 0,  2}, // crossroad_06
    		{1, 0, 1, 0, 0, 0, 0, 0,  2}, // square_01
    		{0, 0, 0, 1, 2, 2, 0, 0,  4}, // straight_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_02
    		{0, 2, 0, 0, 0, 0, 0, 0,  4}, // straight_03
    		{1, 1, 0, 0, 0, 0, 0, 0,  7}, // straight_04
    		{3, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_06
    		{2, 0, 0, 0, 0, 0, 0, 0,  4}, // straight_08
    		{1, 0, 0, 0, 0, 0, 0, 0,  3}, // turn_01
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_01 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_02 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_03 (uses Plains version)
    		{0, 0, 0, 0, 0, 0, 0, 0,  1}, // terminator_04 (uses Plains version)
    	})
    	{
    		// Get the first N-1 elements of each row and multiply by the Nth element (the weighting)
    		double[] streetEntryDistributionsTimesWeight = new double[streetEntry.length-1];
    		for (int i=0; i<streetEntryDistributionsTimesWeight.length; i++) {streetEntryDistributionsTimesWeight[i] = streetEntry[i] * streetEntry[streetEntry.length-1];}
    		// Add to the final array
    		snowyDecorWeights = FunctionsVN.sumTwoArraysElementWise(snowyDecorWeights, streetEntryDistributionsTimesWeight);
    	}
    	
        groveDecorWeights = plainsDecorWeights;
    }
}
