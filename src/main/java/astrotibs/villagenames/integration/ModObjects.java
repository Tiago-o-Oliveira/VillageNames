package astrotibs.villagenames.integration;

import java.util.Random;

import astrotibs.villagenames.VillageNames;
import astrotibs.villagenames.block.ModBlocksVN;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.FunctionsVN.BlockMetaPair;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.StructureVillageVN.VNComponent;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureVillagePieces;

/**
 * A holder for string names for various mod items/blocks/etc for easy access
 */
public class ModObjects {
	
	// Wood metas:
	// 0: Oak
	// 1: Spruce
	// 2: Birch
	// 3: Jungle
	// 4: Acacia
	// 5: Dark Oak
	// 6: Crimson
	// 7: Warped
	// 8: Mangrove
	// 9: Bamboo
	// 10: Cherry
	
	// Defaults for when bamboo or cherry are not supported
	public static final int
	BAMBOO_DEFAULT_TO_META = FunctionsVN.MaterialType.JUNGLE.woodMeta,
	CHERRY_DEFAULT_TO_META = FunctionsVN.MaterialType.OAK.woodMeta;
	
	// Constantly referenced domain names
	public static final String
	DOM_ANTIQUITIES = "antiquities",
	DOM_BIOMESOPLENTY = "BiomesOPlenty",
	DOM_BOTANIA = "Botania",
	DOM_CHISEL = "chisel",
	DOM_DOORSOPLENTY = "doorsoplenty",
	DOM_DQR3 = "DQMIIINext",
	DOM_ETFUTURUM = "etfuturum",
	DOM_EXTRABIOMESXL = "ExtrabiomesXL",
//	DOM_FORESTRY = "Forestry",
	DOM_GANYSSURFACE = "ganyssurface",
	DOM_GROWTHCRAFT = "Growthcraft",
	DOM_GROWTHCRAFT_BEES = "Growthcraft|Bees",
	DOM_GROWTHCRAFT_BAMBOO = "Growthcraft|Bamboo",
	DOM_GROWTHCRAFT_CELLAR = "Growthcraft|Cellar",
	DOM_GROWTHCRAFT_GRAPES = "Growthcraft|Grapes",
	DOM_GROWTHCRAFT_HOPS = "Growthcraft|Hops",
	DOM_GROWTHCRAFT_RICE = "Growthcraft|Rice",
	DOM_HARVESTCRAFT = "harvestcraft",
	DOM_IMMERSIVEENGINEERING = "ImmersiveEngineering",
	DOM_MALISISDOORS = "malisisdoors",
	DOM_MANAMETAL = "manametalmod",
	DOM_MRCRAYFISHSFURNITUREMOD = "cfm",
	DOM_NATURA = "Natura",
	DOM_NETHERLICIOUS = "netherlicious",
	DOM_RATS = "rats",
	DOM_RECHESTS = "rechests",
	DOM_RUSTIC = "rustic",
	DOM_SIGNPOSTS = "signposts",
	DOM_THAUMCRAFT = "Thaumcraft",
	DOM_TROPICRAFT = "tropicraft",
	DOM_UPTODATE = "uptodate",
	DOM_WITCHERY = "witchery",
	DOM_WOODSTUFF = "woodstuff",
	MFQM_CLASS_ROOT = "MoreFunQuicksandMod.main",
	
	// Keys used in "Mod priority" in the configs
	MOD_KEY_BETTERVANILLA = "bettervanilla",
	MOD_KEY_BETWEENLANDS = "betweenlands",
	MOD_KEY_BIBLIOCRAFT = "bibliocraft",
	MOD_KEY_BIOMESOPLENTY = "biomesoplenty",
	MOD_KEY_BIOMESOPLENTY_VIA_BIBLIOWOODS = "biomesoplenty_via_bibliowoods",
	MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF = "biomesoplenty_via_woodstuff",
	MOD_KEY_BOTANIA = "botania",
	MOD_KEY_BUGTORCH = "bugtorch",
	MOD_KEY_CAMPFIREBACKPORT = "campfirebackport",
	MOD_KEY_CARPENTERSBLOCKS = "carpentersblocks",
	MOD_KEY_CEMENT = "cement",
	MOD_KEY_ENVIROMINE = "enviromine",
	MOD_KEY_ETFUTURUM_VIA_WOODSTUFF = "etfuturum_via_woodstuff",
	MOD_KEY_EXTRABIOMESXL = "extrabiomesxl",
	MOD_KEY_EXTRABIOMESXL_VIA_BIBLIOWOODS = "extrabiomesxl_via_bibliowoods",
	MOD_KEY_EXTRABIOMESXL_VIA_WOODSTUFF = "extrabiomesxl_via_woodstuff",
//	MOD_KEY_FORESTRY = "forestry",
//	MOD_KEY_FORESTRY_VIA_BIBLIOWOODS = "forestry_via_bibiowoods",
//	MOD_KEY_FORESTRY_VIA_WOODSTUFF = "forestry_via_woodstuff",
	MOD_KEY_GANYSNETHER = "ganysnether",
	MOD_KEY_GARDENSTUFF = "gardenstuff",
	MOD_KEY_GREGTECH = "gregtech",
	MOD_KEY_GROWTHCRAFT = "growthcraft",
	MOD_KEY_IMMERSIVEENGINEERING = "immersiveengineering",
	MOD_KEY_MANAMETAL = "manametal",
	MOD_KEY_MANAMETAL_VIA_WOODSTUFF = "manametal_via_woodstuff",
	MOD_KEY_MARICULTURE = "mariculture",
	MOD_KEY_MINECRAFT = "minecraft",
	MOD_KEY_MRCRAYFISHSFURNITUREMOD = "mrcrayfishsfurnituremod",
	MOD_KEY_NATURA = "natura",
	MOD_KEY_NATURA_VIA_BIBLIOWOODS = "natura_via_bibliowoods",
	MOD_KEY_NATURA_VIA_WOODSTUFF = "natura_via_woodstuff",
	MOD_KEY_NETHERITEPLUS = "netheriteplus",
	MOD_KEY_RAILCRAFT = "railcraft",
	MOD_KEY_SMITHINGINTHE90S = "smithinginthe90s",
	MOD_KEY_THAUMCRAFT = "thaumcraft",
	MOD_KEY_THERMALFOUNDATION = "thermalfoundation",
	MOD_KEY_TINKERSCONSTRUCT = "tinkersconstruct",
	MOD_KEY_TROPICRAFT_VIA_WOODSTUFF = "tropicraft_via_woodstuff",
	MOD_KEY_ZOOCRAFTDISCOVERIES = "zoocraftdiscoveries",
	
    // ---------------- //
	// --- Entities --- //
    // ---------------- //
    
	DQRM_collector_entity = "DQMIIINext.NPCKaitoriya",
	DQRM_equipment_dealer_entity = "DQMIIINext.NPCBukiya",
	DQRM_repair_smith_entity = "DQMIIINext.NPCSyuuri",
	DQRM_banker_entity = "DQMIIINext.NPCBank",
	DQRM_vocation_cleric_entity = "DQMIIINext.NPCSinkan",
	DQRM_attribute_cleric_entity = "DQMIIINext.NPCSinkan2",
	DQRM_combat_cleric_entity = "DQMIIINext.NPCSinkan3",
	DQRM_mini_medal_king = "DQMIIINext.NPCMedalking",
	
	//public static final String GCAlienVillagerClass = "micdoodle8.mods.galacticraft.core.entities.EntityAlienVillager";
	MPKoentusVillagerClass = "stevekung.mods.moreplanets.moons.koentus.entities.EntityKoentusianVillager",
	MPKoentusVillagerClassModern = "stevekung.mods.moreplanets.module.moons.koentus.entities.EntityKoentusianVillager",
	MPFronosVillagerClass = "stevekung.mods.moreplanets.planets.fronos.entities.EntityFronosVillager",
	MPFronosVillagerClassModern = "stevekung.mods.moreplanets.module.planets.fronos.entities.EntityFronosVillager",
	
	// Nibiru villager
	MPNibiruVillagerClass = "stevekung.mods.moreplanets.planets.nibiru.entity.EntityNibiruVillager",
	MPNibiruVillagerClassModern = "stevekung.mods.moreplanets.module.planets.nibiru.entity.EntityNibiruVillager",
	
	WitcheryGuardClass = "com.emoniph.witchery.entity.EntityVillageGuard",
	//public static final String WitcheryVampireClass = "com.emoniph.witchery.entity.EntityVampire";
	//public static final String WitcheryHobgoblinClass = "com.emoniph.witchery.entity.EntityGoblin";
	//public static final String WitcheryHunterClass = "com.emoniph.witchery.entity.EntityWitchHunter";
	
	// Primitive Mobs class paths
	PMTravelingMerchantClass = "net.daveyx0.primitivemobs.entity.passive.EntityTravelingMerchant", //Counts as a Villager
	PMLostMinerClass = "net.daveyx0.primitivemobs.entity.passive.EntityLostMiner", //Counts as a Villager
	PMSheepmanClass = "net.daveyx0.primitivemobs.entity.passive.EntitySheepman", //Counts as a Villager
	PMSheepmanSmithClass = "net.daveyx0.primitivemobs.entity.passive.EntitySheepmanSmith",
	// Primitive Mobs unlocalized names
	PMTravelingMerchantUnlocalized = "entity.primitivemobs.TravelingMerchant.name",
	PMTravelingMerchantUnlocalizedModern = "entity.primitivemobs.traveling_merchant.name",
	PMLostMinerUnlocalized = "entity.primitivemobs.LostMiner.name",
	PMLostMinerUnlocalizedModern = "entity.primitivemobs.lost_miner.name",
	PMSheepmanUnlocalized = "entity.primitivemobs.Sheepman.name",
	PMSheepmanUnlocalizedModern = "entity.primitivemobs.sheepman.name",
	PMSheepmanSmithUnlocalized = "entity.primitivemobs.SheepmanSmith.name",
	
	// Rats
    plagueDoctor_Rats = (new StringBuilder()).append(DOM_RATS).append(":plague_doctor").toString(),
	
	// Witchery
	Wtc_guard_entity = "witchery.villageguard",
	
	
	// ------------------------------------------------------------ //
	// --- Blocks and items reference for trades and generation --- //
	// ------------------------------------------------------------ //
	
	// --- Bamboo --- //
	// Bee Box
	bambooBeeBox_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.BeeBox.Bamboo").toString(),
	// Boat (Raft)
	bambooRaft_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_raft").toString(),
	bambooRaft_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooRaft").toString(),
	// Bookshelf
	bambooBookshelf_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.planks_10").toString(),
	bambooBookshelf_EF = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.etfuturum.crimson_planks_4").toString(),
	bambooBookshelf_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.treeplanks_Bamboo_0").toString(),
	bambooBookshelf_TrC = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.tropicraft.bambooBundle_0").toString(),
	// Button
	bambooButton_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.planks_10").toString(),
	bambooButton_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_button").toString(),
	bambooButton_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.treeplanks_Bamboo_0").toString(),
	bambooButton_TrC = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.tropicraft.bambooBundle_0").toString(),
	// Chest
	bambooChest_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.planks_10").toString(),
	bambooChest_EF = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.etfuturum.crimson_planks_4").toString(),
	bambooChest_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.treeplanks_Bamboo_0").toString(),
	bambooChest_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.bambooChest").toString(),
	// Crafting Table
	bambooCraftingTable_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.planks_10").toString(),
	bambooCraftingTable_EF = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.etfuturum.crimson_planks_4").toString(),
	bambooCraftingTable_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.treeplanks_Bamboo_0").toString(),
	bambooCraftingTable_TrC = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.tropicraft.bambooBundle_0").toString(),
	// Door
	bambooDoor_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_door").toString(),
	bambooDoorBlock_DoP = (new StringBuilder()).append(DOM_DOORSOPLENTY).append(":bamboo_door").toString(),
//	bambooDoorItem_DoP = (new StringBuilder()).append(DOM_DOORSOPLENTY).append(":door_bamboo").toString(),
	bambooDoorBlock_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooDoor").toString(),
//	bambooDoorItem_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooDoorItem").toString(),
	bambooDoorBlock_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.bambooDoor").toString(),
//	bambooDoorItem_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":bambooDoor").toString(),
	// Fence
	bambooFence_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.planks_10").toString(),
	bambooFence_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooFence").toString(), 
	bambooFence_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.treeplanks_Bamboo_0").toString(),
	bambooFence_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.bambooFence").toString(),
	// Fence Gate
	bambooFenceGate_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.planks_10").toString(),
	bambooFenceGate_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_fence_gate").toString(), // Meta 4
	bambooFenceGate_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooFenceGate").toString(), 
	bambooFenceGate_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.treeplanks_Bamboo_0").toString(),
	bambooFenceGate_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.bambooFenceGate").toString(),
	// Fence with Rope
	bambooFenceWithRope_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooFenceRope").toString(),
	// Leaves
	bambooLeaves_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":leaves1").toString(), // Meta 1
	bambooLeaves_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooLeaves").toString(),
	// Log
	bambooLogOrStripped_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_block").toString(), // 0 for regular, 1 for stripped
	// Plank
	bambooPlank_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood_planks").toString(), // Meta 4
	bambooPlank_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooBlock").toString(),
	bambooPlank_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.bambooBundle").toString(),
	// Pressure Plate
	bambooPressurePlate_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.planks_10").toString(),
	bambooPressurePlate_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_pressure_plate").toString(),
	bambooPressurePlate_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.treeplanks_Bamboo_0").toString(),
	bambooPressurePlate_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":pressure_plate_tile.tropicraft.bambooBundle_0").toString(),
	// Sapling
	
	bambooShoot_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooShoot").toString(),
	bambooCrop_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bamboo_cropBlock").toString(),
	// Sign
	bambooSignStandingAndItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_sign").toString(), 
	bambooSignWall_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_wall_sign").toString(),
	// Stalks (Blocks)
	bambooStalk_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":bamboo").toString(),
	bambooStalk_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo").toString(),
	bambooStalk_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooStalk").toString(), // 0 for verdant, 1 for dead
	bambooStalk_TrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":tile.bambooChute").toString(), 
	// Slab
	bambooSlab_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood_slab").toString(), // Meta 4 & 12
	bambooSlab_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooSingleSlab").toString(), // 0 & 8
	bambooSlab_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":bamboo_salb_Bamboo").toString(), // 0 & 1
	bambooSlab_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.singleSlabs").toString(), // 0 & 8
	// Stairs
	bambooStairs_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_stairs").toString(), 
	bambooStairs_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooStairs").toString(), 
	bambooStairs_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":bamboo_stairs_Bamboo").toString(),
	bambooStairs_TrC = (new StringBuilder()).append(DOM_TROPICRAFT).append(":tile.bambooStairs").toString(),
	// Trapdoor
	bambooTrapdoor_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bamboo_trapdoor").toString(),
	// Wall
//	bambooWall_GrC = (new StringBuilder()).append(DOM_GROWTHCRAFT_BAMBOO).append(":grc.bambooWall").toString(),
	
	// --- Bamboo or Cherry --- //
	bambooCherryBeeBox_BoP = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.BeeBox.BiomesOPlenty").toString(), // 10 for Bamboo, 1 for Cherry
	bambooCherryFence_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood_fence").toString(), // 4 for Bamboo, 3 for Cherry
	bambooCherryPlank_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":planks").toString(), // 10 for Bamboo, 1 for Cherry
	bambooCherrySapling_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":saplings").toString(), // 2 for Bamboo, 10 for Cherry
	
	// Banner
	bannerEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":banner").toString(),
	bannerGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":banner").toString(),
	
	// Bark
	barkEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bark").toString(),
	bark2EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":bark2").toString(),
	
	// Barrel
	barrelUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":barrel").toString(),
	barrelEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":barrel").toString(),

	// Bed
	bed_white_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":white_bed").toString(),
	bed_orange_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":orange_bed").toString(),
	bed_magenta_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":magenta_bed").toString(),
	bed_light_blue_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":light_blue_bed").toString(),
	bed_yellow_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":yellow_bed").toString(),
	bed_lime_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":lime_bed").toString(),
	bed_pink_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pink_bed").toString(),
	bed_gray_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":gray_bed").toString(),
	bed_light_gray_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":light_gray_bed").toString(),
	bed_cyan_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cyan_bed").toString(),
	bed_purple_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":purple_bed").toString(),
	bed_blue_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":blue_bed").toString(),
	bed_brown_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":brown_bed").toString(),
	bed_green_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":green_bed").toString(),
	bed_black_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":black_bed").toString(),
	
	coloredBedBlockBV = "bettervanilla:bettervanilla_colored_bed_block",
	bed_black_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Black").toString(),
	bed_green_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Green").toString(),
	bed_brown_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Brown").toString(),
	bed_blue_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Blue").toString(),
	bed_cyan_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Cyan").toString(),
	bed_lightGray_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_LightGray").toString(),
	bed_pink_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Pink").toString(),
	bed_magenta_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Magenta").toString(),
	bed_red_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Red").toString(),
	bed_purple_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Purple").toString(),
	bed_yellow_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Yellow").toString(),
	bed_orange_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Orange").toString(),
	bed_gray_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Gray").toString(),
	bed_lime_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_Lime").toString(),
	bed_lightBlue_MM_block = (new StringBuilder()).append(DOM_MANAMETAL).append(":Bed_LightBlue").toString(),
	
	coloredBedItemBV = "bettervanilla:bettervanilla_colored_bed",
	bedCB = "CarpentersBlocks:itemCarpentersBed",
	bed_black_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Black").toString(),
	bed_green_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Green").toString(),
	bed_brown_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Brown").toString(),
	bed_blue_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Blue").toString(),
	bed_cyan_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Cyan").toString(),
	bed_lightGray_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_LightGray").toString(),
	bed_pink_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Pink").toString(),
	bed_magenta_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Magenta").toString(),
	bed_red_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Red").toString(),
	bed_purple_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Purple").toString(),
	bed_yellow_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Yellow").toString(),
	bed_orange_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Orange").toString(),
	bed_gray_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Gray").toString(),
	bed_lime_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_Lime").toString(),
	bed_lightBlue_MM_item = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemBed_LightBlue").toString(),

	
	// Beetroot
	beetrootItemEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":beetroot").toString(),
	beetrootItemGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":beetroot").toString(),
	beetrootCropEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":beetroots").toString(),
	beetrootCropGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":beetrootBlock").toString(),
	// Beetroot Seeds
	beetrootSeedsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":beetroot_seeds").toString(),
	beetrootSeedsGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":beetrootSeeds").toString(),
	// Beetroot Soup
	beetrootSoupEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":beetroot_soup").toString(),
	beetrootSoupGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":beetrootSoup").toString(),
	
	// Blast Furnace
	blastFurnace_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":blast_furnace").toString(),
	
	// Blue Ice
	blueIce_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":blue_ice").toString(),
	
	// Boats
	boatBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":item_boat_birch").toString(),
	boatSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":item_boat_spruce").toString(),
	boatDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":item_boat_dark_oak").toString(),
	boatJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":item_boat_jungle").toString(),
	boatAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":item_boat_acacia").toString(),
	
	// Bookshelf
	bookshelfCem = "cement:wood_bookshelf",
	bookshelfGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":bookshelf").toString(),
	bookshelfOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.wood_0").toString(),
	bookshelfSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.wood_1").toString(),
	bookshelfBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.wood_2").toString(),
	bookshelfJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.wood_3").toString(),
	bookshelfAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.wood_4").toString(),
	bookshelfDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.wood_5").toString(),
	
	// Bountiful stone
	andesiteC2 = (new StringBuilder()).append(DOM_CHISEL).append(":andesite").toString(),
	dioriteC2 = (new StringBuilder()).append(DOM_CHISEL).append(":diorite").toString(),
	graniteC2 = (new StringBuilder()).append(DOM_CHISEL).append(":granite").toString(), // Polished is 1
	stoneBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone").toString(), // Polished granite is 7
	stoneEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stone").toString(), // Polished granite is 2
	stoneGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":18Stones").toString(), // Polished granite is 2
	stoneUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stone").toString(), // Polished granite is 2
	// Slabs
	andesiteSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_andesite").toString(),
	dioriteSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_diorite").toString(),
	polishedAndesiteSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_polished_andesite").toString(),
	polishedDioriteSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_polished_diorite").toString(),
	graniteSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_granite").toString(),
	andesiteSlabBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone0Slab").toString(),
	dioriteSlabBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone2Slab").toString(),
	graniteSlabBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone3Slab").toString(),
	// Stairs
	andesiteStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":andesite_stairs").toString(),
	dioriteStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":diorite_stairs").toString(),
	graniteStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":granite_stairs").toString(),
	andesiteStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_andesite").toString(),
	dioriteStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_diorite").toString(),
	graniteStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_granite").toString(),
	andesiteStairsBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone0Stairs").toString(),
	dioriteStairsBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone2Stairs").toString(),
	graniteStairsBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone3Stairs").toString(),
	// Polished Stairs
	polishedAndesiteStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":polished_andesite_stairs").toString(),
	polishedAndesiteStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_polished_andesite").toString(),
	polishedDioriteStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":polished_diorite_stairs").toString(),
	polishedDioriteStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_polished_diorite").toString(),
	polishedGraniteStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":polished_granite_stairs").toString(),
	polishedGraniteStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_polished_granite").toString(),
	
	// Brewing Stand
	brewingStandEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":brewing_stand").toString(),
	
	// Buttons
	buttonSpruceEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":button_spruce").toString(),
	buttonBirchEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":button_birch").toString(),
	buttonJungleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":button_jungle").toString(),
	buttonAcaciaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":button_acacia").toString(),
	buttonDarkOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":button_dark_oak").toString(),
	
	buttonSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":button1").toString(),
	buttonBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":button2").toString(),
	buttonJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":button3").toString(),
	buttonAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":button4").toString(),
	buttonDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":button5").toString(),
	
	buttonSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":button_spruce").toString(),
	buttonBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":button_birch").toString(),
	buttonJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":button_jungle").toString(),
	buttonAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":button_acacia").toString(),
	buttonDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":button_dark_oak").toString(),
	
	buttonOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.wood_0").toString(),
	buttonSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.wood_1").toString(),
	buttonBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.wood_2").toString(),
	buttonJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.wood_3").toString(),
	buttonAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.wood_4").toString(),
	buttonDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.wood_5").toString(),
	
	polishedBlackstoneButton_NL = (new StringBuilder()).append(DOM_NETHERLICIOUS).append(":blackstoneButton").toString(),
	
	// Campfire
	campfire_CB = "campfirebackport:campfire",
	campfire_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":campfire").toString(),
	
	// Candle
	candle_white_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco1").toString(),
	candle_orange_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco2").toString(),
	candle_magenta_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco3").toString(),
	candle_light_blue_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco4").toString(),
	candle_yellow_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco5").toString(),
	candle_lime_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco6").toString(),
	candle_pink_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco7").toString(),
	candle_dark_gray_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco8").toString(),
	candle_light_gray_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco9").toString(),
	candle_cyan_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco10").toString(),
	candle_purple_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco11").toString(),
	candle_blue_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco12").toString(),
	candle_brown_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco13").toString(),
	candle_green_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco14").toString(),
	candle_red_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco15").toString(),
	candle_black_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleDeco16").toString(),
	tallowCandle_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":blockCandle").toString(),
	
	// Cartography Table
	cartographyTable_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cartography_table").toString(),
	
	// Chain
	chain_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":chain").toString(), // Meta 0 is vertical
	chain_NL = (new StringBuilder()).append(DOM_NETHERLICIOUS).append(":Chain").toString(),
	chain_MMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockChain1").toString(), // Meta 2 is Iron Chain
	chain_GS = "GardenStuff:light_chain", // Meta 4 is Light Wrought Iron
	
	// --- Cherry --- //
	// Cherry Bark
	cherryBarkLogOrStrippedOrWood_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_log").toString(), // 0 for Log, 1 for Bark, 2 for Stripped Log, 3 for Stripped Wood
	// Bee Box
	cherryBeeBox_For = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.BeeBox.Forestry.1.Normal").toString(), // Meta 0
	cherryBeeBox_Nat = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.BeeBox.Natura").toString(), // Meta 1
	// Boat
	cherryBoat_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_boat").toString(), 
	// Bookshelf
	cherryBookshelf_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.planks_1").toString(),
	cherryBookshelf_EF = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.etfuturum.crimson_planks_3").toString(),
	cherryBookshelf_EBXL = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.extrabiomes.planks_8").toString(),
	cherryBookshelf_For = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.for.planks_15").toString(),
	cherryBookshelf_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":bookshelf_tile.treeplanks_cherry_0").toString(),
	// Button
	cherryButton_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.planks_1").toString(),
	cherryButton_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_button").toString(),
	cherryButton_EBXL = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.extrabiomes.planks_8").toString(),
	cherryButton_For = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.for.planks_15").toString(),
	cherryButton_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":button_tile.treeplanks_cherry_0").toString(),
	cherryButton_Nat = (new StringBuilder()).append(DOM_NATURA).append(":button.sakura").toString(),
	// Chest
	cherryChest_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.planks_1").toString(),
	cherryChest_EF = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.etfuturum.crimson_planks_3").toString(),
	cherryChest_EBXL = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.extrabiomes.planks_8").toString(),
	cherryChest_For = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.for.planks_15").toString(),
	cherryChest_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.treeplanks_cherry_0").toString(),
	cherryChest_Nat = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.natura.planks_1").toString(),
	// Crafting Table
	cherryCraftingTable_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.planks_1").toString(),
	cherryCraftingTable_EF = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.etfuturum.crimson_planks_3").toString(),
	cherryCraftingTable_EBXL = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.extrabiomes.planks_8").toString(),
	cherryCraftingTable_For = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.for.planks_15").toString(),
	cherryCraftingTable_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.treeplanks_cherry_0").toString(),
	cherryCraftingTable_Nat = (new StringBuilder()).append(DOM_NATURA).append(":Natura.workbench").toString(), // Meta 1
	// Desk
	cherryDesk_BoP = "BiblioWoodsBoP:BiblioWooddesk", // Meta 1
	cherryDesk_EBXL = "BiblioWoodsEBXL:BiblioWooddesk", // Meta 8
//	cherryDesk_For = "BiblioWoodsForestry:BiblioWoodFstdesk", // Meta 3
	cherryDesk_Nat = "BiblioWoodsNatura:BiblioWooddesk", // Meta 10
	// Door
	cherryDoorBlock_DoP = (new StringBuilder()).append(DOM_DOORSOPLENTY).append(":cherry_door").toString(),
//	cherryDoorItem_DoP = (new StringBuilder()).append(DOM_DOORSOPLENTY).append(":door_cherry").toString(),
	cherryDoor_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_door").toString(),
	cherryDoor_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":door_sakura").toString(),
	cherryDoorBlock_Nat = (new StringBuilder()).append(DOM_NATURA).append(":door.sakura").toString(),
//	cherryDoorItem_Nat = (new StringBuilder()).append(DOM_NATURA).append(":redwoodDoorItem").toString(), // Meta 3
	// Fence
	cherryFence_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.planks_1").toString(),
	cherryFence_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":fence").toString(), // Meta 8
	cherryFence_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.treeplanks_cherry_0").toString(),
	cherryFence_Nat = (new StringBuilder()).append(DOM_NATURA).append(":Natura.fence").toString(), // Meta 1
	cherryFence_Nat_via_WS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.natura.planks_1").toString(),
//	cherryFence_For = (new StringBuilder()).append(DOM_FORESTRY).append(":fences").toString(), // DEFINED VIA NBT
	// Fence Gate
	cherryFenceGate_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.planks_1").toString(),
	cherryFenceGate_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_fence_gate").toString(),
	cherryFenceGate_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":fencegate_sakura").toString(),
	cherryFenceGate_For = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.for.planks_15").toString(),
	cherryFenceGate_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.treeplanks_cherry_0").toString(),
	cherryFenceGate_Nat = (new StringBuilder()).append(DOM_NATURA).append(":fenceGate.sakura").toString(),
	// Jar
	cherryJar_Ant = (new StringBuilder()).append(DOM_ANTIQUITIES).append(":jar_bop").toString(), // Cherry is 1
	// Leaves
	cherryLeaves_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":leaves3").toString(), // Meta 1
	cherryLeaves_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":leaves").toString(), // Meta 1
	cherryLeaves_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":leaves_3").toString(),
//	cherryLeaves_For = (new StringBuilder()).append(DOM_FORESTRY).append(":leaves").toString(), // DEFINED VIA NBT
	cherryLeaves_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":LeaveCherryMana").toString(),
	cherryLeaves_Nat = (new StringBuilder()).append(DOM_NATURA).append(":floraleavesnocolor").toString(),
	// Logs
	cherryLog_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":logs1").toString(), // Meta 1
//	cherryLog_For = (new StringBuilder()).append(DOM_FORESTRY).append(":logs").toString(), // Meta 15 TILE ENTITY
	cherryLog_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_log_cherry").toString(),
	cherryLogStripped_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_log_break_cherry").toString(),
	cherryLog_Nat = (new StringBuilder()).append(DOM_NATURA).append(":tree").toString(), // Meta 1
	// Plank
	cherryPlank_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood_planks").toString(), // Meta 3
	cherryPlank_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":planks").toString(), // Meta 8
//	cherryPlank_For = (new StringBuilder()).append(DOM_FORESTRY).append(":planks").toString(), // Meta 15
	cherryPlank_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_plank_cherry").toString(),
	cherryPlank_Nat = (new StringBuilder()).append(DOM_NATURA).append(":planks").toString(), // Meta 1
	// Pressure Plate
	cherryPressurePlate_BoP = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.planks_1").toString(),
	cherryPressurePlate_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_pressure_plate").toString(), 
	cherryPressurePlate_EBXL = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.extrabiomes.planks_8").toString(),
	cherryPressurePlate_For = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.for.planks_15").toString(), 
	cherryPressurePlate_MM = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.treeplanks_cherry_0").toString(),
	cherryPressurePlate_Nat = (new StringBuilder()).append(DOM_NATURA).append(":pressureplate.sakura").toString(), 
	// Sapling
	cherrySapling_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sapling").toString(), // Meta 1
	cherrySapling_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":saplings_2").toString(), // Meta 4
	cherrySapling_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_sapling_cherry").toString(),
	cherrySapling_Nat = (new StringBuilder()).append(DOM_NATURA).append(":florasapling").toString(), // Meta 3
	// Sign
	cherrySignStandingAndItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_sign").toString(),
	cherrySignWall_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_wall_sign").toString(),
	// Slab
	cherrySlab_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":woodenSingleSlab1").toString(), // Meta 1 & 9
	cherrySlab_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood_slab").toString(), // Meta 3 & 11
	cherrySlab_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":woodslab2").toString(), 
//	cherrySlab_For = (new StringBuilder()).append(DOM_FORESTRY).append(":slabs").toString(), // Meta 0 & 8 // DEFINED VIA NBT
	cherrySlab_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_salb_cherry").toString(),
	cherrySlab_Nat = (new StringBuilder()).append(DOM_NATURA).append(":plankSlab1").toString(), // Meta 1 & 9
	// Stairs
	cherryStairs_BoP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":cherryStairs").toString(), 
	cherryStairs_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_stairs").toString(), 
	cherryStairs_EBXL = (new StringBuilder()).append(DOM_EXTRABIOMESXL).append(":stairs.sakurablossom").toString(),
//	cherryStairs_For = (new StringBuilder()).append(DOM_FORESTRY).append(":stairs").toString(), // Meta 15 // DEFINED VIA NBT
	cherryStairs_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_stairs_cherry").toString(),
	cherryStairs_Nat = (new StringBuilder()).append(DOM_NATURA).append(":stair.sakura").toString(), 
	// Table
	cherryTable_Ant = (new StringBuilder()).append(DOM_ANTIQUITIES).append(":table_bop").toString(),
	cherryTable_BoP = "BiblioWoodsBoP:BiblioWoodtable", // Meta 1
	cherryTable_EBXL = "BiblioWoodsEBXL:BiblioWoodtable", // Meta 8
	cherryTable_For = "BiblioWoodsForestry:BiblioWoodFsttable", // Meta 3
	cherryTable_Nat = "BiblioWoodsNatura:BiblioWoodtable", // Meta 10
	// Trapdoor
	cherryTrapdoor_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cherry_trapdoor").toString(), 
	cherryTrapdoor_Nat = (new StringBuilder()).append(DOM_NATURA).append(":trapdoor.sakura").toString(), 
	
	// Chests
	chestOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":chest0").toString(),
	chestSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":chest1").toString(),
	chestBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":chest2").toString(),
	chestJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":chest3").toString(),
	chestAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":chest4").toString(),
	chestDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":chest5").toString(),
	
	chestOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.wood_0").toString(),
	chestSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.wood_1").toString(),
	chestBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.wood_2").toString(),
	chestJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.wood_3").toString(),
	chestAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.wood_4").toString(),
	chestDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":chest_tile.wood_5").toString(),
			
	chestOakRC = (new StringBuilder()).append(DOM_RECHESTS).append(":oak_chest").toString(),
	chestSpruceRC = (new StringBuilder()).append(DOM_RECHESTS).append(":spruce_chest").toString(),
	chestBirchRC = (new StringBuilder()).append(DOM_RECHESTS).append(":birch_chest").toString(),
	chestJungleRC = (new StringBuilder()).append(DOM_RECHESTS).append(":jungle_chest").toString(),
	chestAcaciaRC = (new StringBuilder()).append(DOM_RECHESTS).append(":acacia_chest").toString(),
	chestDarkOakRC = (new StringBuilder()).append(DOM_RECHESTS).append(":dark_oak_chest").toString(),
			
	trappedChestOakRC = (new StringBuilder()).append(DOM_RECHESTS).append(":trapped_oak_chest").toString(),
	trappedChestSpruceRC = (new StringBuilder()).append(DOM_RECHESTS).append(":trapped_spruce_chest").toString(),
	trappedChestBirchRC = (new StringBuilder()).append(DOM_RECHESTS).append(":trapped_birch_chest").toString(),
	trappedChestJungleRC = (new StringBuilder()).append(DOM_RECHESTS).append(":trapped_jungle_chest").toString(),
	trappedChestAcaciaRC = (new StringBuilder()).append(DOM_RECHESTS).append(":trapped_acacia_chest").toString(),
	trappedChestDarkOakRC = (new StringBuilder()).append(DOM_RECHESTS).append(":trapped_dark_oak_chest").toString(),
	
	// Composter
	composter_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":composter").toString(),
	compostBin_GaC = "GardenCore:compost_bin",
	
	// Concrete
	concreteUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":concrete").toString(),
	concreteWhiteEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_white").toString(),
	concreteOrangeEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_orange").toString(),
	concreteMagentaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_magenta").toString(),
	concreteLightBlueEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_lightBlue").toString(),
	concreteYellowEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_yellow").toString(),
	concreteLimeEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_lime").toString(),
	concretePinkEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_pink").toString(),
	concreteGrayEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_gray").toString(),
	concreteLightGrayEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_silver").toString(),
	concreteCyanEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_cyan").toString(),
	concretePurpleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_purple").toString(),
	concreteBlueEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_blue").toString(),
	concreteBrownEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_brown").toString(),
	concreteGreenEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_green").toString(),
	concreteRedEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_red").toString(),
	concreteBlackEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete_black").toString(),
	concrete_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":concrete").toString(),
	concrete_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":concrete").toString(),
	
	// Crafting Table
	craftingTableWoodCem = "cement:wood_crafting_table", 
	craftingTableOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.wood_0").toString(), 
	craftingTableSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.wood_1").toString(), 
	craftingTableBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.wood_2").toString(), 
	craftingTableJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.wood_3").toString(), 
	craftingTableAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.wood_4").toString(), 
	craftingTableDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":crafting_table_tile.wood_5").toString(),
	
	// Crops
	cropGysahlGardenCCP = "chococraft:gysahlStemBlock",
	
	cropHerbDRQ = (new StringBuilder()).append(DOM_DQR3).append(":blockYakusouSeed1").toString(),
	cropAntidoteHerbDRQ = (new StringBuilder()).append(DOM_DQR3).append(":blockDokukesisouSeed1").toString(),
	cropStrengthSeedDRQ = (new StringBuilder()).append(DOM_DQR3).append(":blockTikaraSeed1").toString(),
	cropDefenceSeedDRQ = (new StringBuilder()).append(DOM_DQR3).append(":blockMamoriSeed1").toString(),
	cropAgilitySeedDRQ = (new StringBuilder()).append(DOM_DQR3).append(":blockSubayasaSeed1").toString(),
	
	cropArtichokeHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamartichokeCrop").toString(),
	cropAsparagusHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamasparagusCrop").toString(),
	cropBambooHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambambooshootCrop").toString(),
	cropBarleyHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambarleyCrop").toString(),
	cropBeanHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambeanCrop").toString(),
	cropBeetHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambeetCrop").toString(),
	cropBellpepperHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambellpepperCrop").toString(),
	cropBlackberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamblackberryCrop").toString(),
	cropBlueberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamblueberryCrop").toString(),
	cropBroccoliHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambroccoliCrop").toString(),
	cropBrusselsproutHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pambrusselsproutCrop").toString(),
	cropCabbageHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcabbageCrop").toString(),
	cropCactusfruitHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcactusfruitCrop").toString(), // Planted on sand
	cropCandleberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcandleberryCrop").toString(),
	cropCantaloupeHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcantaloupeCrop").toString(),
	cropCauliflowerHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcauliflowerCrop").toString(),
	cropCeleryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamceleryCrop").toString(),
	cropChilipepperHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamchilipepperCrop").toString(),
	cropCoffeebeanHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcoffeebeanCrop").toString(),
	cropCornHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcornCrop").toString(),
	cropCottonHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcottonCrop").toString(),
	cropCranberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcranberryCrop").toString(), // Planted on water
	cropCucumberHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcucumberCrop").toString(),
	cropCurryleafHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcurryleafCrop").toString(),
	cropEggplantHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pameggplantCrop").toString(),
	cropGarlicHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamgarlicCrop").toString(),
	cropGingerHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamgingerCrop").toString(),
	cropGrapeHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamgrapeCrop").toString(),
	cropKiwiHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamkiwiCrop").toString(),
	cropLeekHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamleekCrop").toString(),
	cropLettuceHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamlettuceCrop").toString(),
	cropMustardseedHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pammustardseedsCrop").toString(),
	cropOatsHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamoatsCrop").toString(),
	cropOkraHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamokraCrop").toString(),
	cropOnionHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamonionCrop").toString(),
	cropParsnipHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamparsnipCrop").toString(),
	cropPeanutHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pampeanutCrop").toString(),
	cropPeasHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pampeasCrop").toString(),
	cropPineappleHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pampineappleCrop").toString(),
	cropRadishHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamradishCrop").toString(),
	cropRaspberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamraspberryCrop").toString(),
	cropRhubarbHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamrhubarbCrop").toString(),
	cropRiceHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamriceCrop").toString(), // Planted on water
	cropRutabegaHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamrutabagaCrop").toString(),
	cropRyeHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamryeCrop").toString(),
	cropScallionHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamscallionCrop").toString(),
	cropSeaweedHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamseaweedCrop").toString(), // Planted on water
	cropSesameseedHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamsesameseedsCrop").toString(),
	cropSoybeanHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamsoybeanCrop").toString(),
	cropSpiceleafHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamspiceleafCrop").toString(),
	cropSpinachHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamspinachCrop").toString(),
	cropStrawberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamstrawberryCrop").toString(),
	cropSweetpotatoHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamsweetpotatoCrop").toString(),
	cropTealeafHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamtealeafCrop").toString(),
	cropTomatoHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamtomatoCrop").toString(),
	cropTurnipHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamturnipCrop").toString(),
	cropWaterchestnutHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamwaterchestnutCrop").toString(), // Planted on water
	cropWhitemushroomHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamwhitemushroomCrop").toString(), // Planted on log
	cropWintersquashHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamwintersquashCrop").toString(),
	cropZucchiniHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamzucchiniCrop").toString(),
	cropKaleJAFFA = "jaffa:kaleCrop",
    // The following were added to Harvestcraft in 1.12
    cropAgaveHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamagaveCrop").toString(),
    cropAmaranthHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamamaranthCrop").toString(),
    cropArrowrootHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamarrowrootCrop").toString(),
    cropCassavaHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamcassavaCrop").toString(),
    cropChickpeaHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamchickpeaCrop").toString(),
    cropElderberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamelderberryCrop").toString(),
    cropFlaxHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamflaxCrop").toString(),
    cropGigapickleHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamgigapickleCrop").toString(),
    cropGreengrapeHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamgreengrapeCrop").toString(),
    cropHuckleberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamhuckleberryCrop").toString(),
    cropJicamaHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamjicamaCrop").toString(),
    cropJuniperHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamjuniperberryCrop").toString(),
    cropJuteHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamjuteCrop").toString(),
    cropKaleHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamkaleCrop").toString(),
    cropKenafHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamkenafCrop").toString(),
    cropKohlrabiHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamkohlrabiCrop").toString(),
    cropLentilHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamlentilCrop").toString(),
    cropMilletHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pammilletCrop").toString(),
    cropMulberryHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pammulberryCrop").toString(),
    cropQuinoaHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamquinoaCrop").toString(),
    cropSisalHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamsisalCrop").toString(),
    cropTaroHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamtaroCrop").toString(),
    cropTomatilloHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":pamtomatilloCrop").toString(),
	
    cropArtichoke_Wi = (new StringBuilder()).append(DOM_WITCHERY).append(":artichoke").toString(),
    cropBelladonna_Wi = (new StringBuilder()).append(DOM_WITCHERY).append(":belladonna").toString(),
    cropGarlic_Wi = (new StringBuilder()).append(DOM_WITCHERY).append(":garlicplant").toString(),
//    cropMandrake_Wi = (new StringBuilder()).append(MOD_KEY_WITCHERY).append(":mandrake").toString(),
    cropSnowbell_Wi = (new StringBuilder()).append(DOM_WITCHERY).append(":snowbell").toString(),
    cropWolfsbane_Wi = (new StringBuilder()).append(DOM_WITCHERY).append(":wolfsbane").toString(),
	
	// Desk
	deskBC = "BiblioCraft:BiblioDesk",
	
	// Door
	doorSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":doorSpruce").toString(),
	doorBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":doorBirch").toString(),
	doorJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":doorJungle").toString(),
	doorAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":doorAcacia").toString(),
	doorDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":doorDark_oak").toString(), // lol wtf Ganymedes
	doorSpruceEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":door_spruce").toString(),
	doorBirchEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":door_birch").toString(),
	doorJungleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":door_jungle").toString(),
	doorAcaciaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":door_acacia").toString(),
	doorDarkOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":door_dark_oak").toString(),
	doorSpruceMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":door_spruce").toString(),
	doorBirchMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":door_birch").toString(),
	doorJungleMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":door_jungle").toString(),
	doorAcaciaMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":door_acacia").toString(),
	doorDarkOakMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":door_dark_oak").toString(),
	doorSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":door_spruce").toString(),
	doorBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":door_birch").toString(),
	doorJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":door_jungle").toString(),
	doorAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":door_acacia").toString(),
	doorDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":door_dark_oak").toString(),
	doorSpruceMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":sprucedoor").toString(),
	doorBirchMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":birchdoor").toString(),
	doorJungleMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":jungledoor").toString(),
	doorAcaciaMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":acaciadoor").toString(),
	doorDarkOakMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":dark_oakdoor").toString(),
	
	// Dusty Book
	dustyBook_LB = "LostBooks:randomBook",
	
	// Dyes
	miscBOP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":misc").toString(), // Usually used for dyes
	materialsMC = "Mariculture:materials", // Usually used for dyes
	dyeUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":dye").toString(),
	dye_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":dye").toString(),
	
	// Fence
	fenceOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_oak").toString(),
	fenceSpruceEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_spruce").toString(),
	fenceBirchEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_birch").toString(),
	fenceJungleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_jungle").toString(),
	fenceAcaciaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_acacia").toString(),
	fenceDarkOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_dark_oak").toString(),
	
	fenceOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_0").toString(),
	fenceSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_1").toString(),
	fenceBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_2").toString(),
	fenceJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_3").toString(),
	fenceAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_4").toString(),
	fenceDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_5").toString(),
	
	fenceSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_spruce").toString(),
	fenceBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_birch").toString(),
	fenceJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_jungle").toString(),
	fenceAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_acacia").toString(),
	fenceDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_dark_oak").toString(),
	
	fenceOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.wood_0").toString(),
	fenceSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.wood_1").toString(),
	fenceBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.wood_2").toString(),
	fenceJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.wood_3").toString(),
	fenceAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.wood_4").toString(),
	fenceDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_tile.wood_5").toString(),
	
	fenceSpruceMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":fence_spruce").toString(),
	fenceBirchMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":fence_birch").toString(),
	fenceJungleMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":fence_jungle").toString(),
	fenceAcaciaMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":fence_acacia").toString(),
	fenceDarkOakMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":fence_big_oak").toString(),
		
	// Fence Gate
	fenceGateSpruceEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_gate_spruce").toString(),
	fenceGateBirchEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_gate_birch").toString(),
	fenceGateJungleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_gate_jungle").toString(),
	fenceGateAcaciaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_gate_acacia").toString(),
	fenceGateDarkOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fence_gate_dark_oak").toString(),
	
	fenceGateOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_gate_0").toString(),
	fenceGateSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_gate_1").toString(),
	fenceGateBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_gate_2").toString(),
	fenceGateJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_gate_3").toString(),
	fenceGateAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_gate_4").toString(),
	fenceGateDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":fence_gate_5").toString(),
	
	fenceGateSpruceMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":spruceFenceGate").toString(),
	fenceGateBirchMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":birchFenceGate").toString(),
	fenceGateJungleMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":jungleFenceGate").toString(),
	fenceGateAcaciaMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":acaciaFenceGate").toString(),
	fenceGateDarkOakMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":darkOakFenceGate").toString(),
	
	fenceGateSpruceMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_gate_base1").toString(),
	fenceGateBirchMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_gate_base2").toString(),
	fenceGateJungleMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_gate_base3").toString(),
	fenceGateAcaciaMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_gate_base4").toString(),
	fenceGateDarkOakMM = (new StringBuilder()).append(DOM_MANAMETAL).append(":wood_gate_base5").toString(),
	
	fenceGateSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_gate_spruce").toString(),
	fenceGateBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_gate_birch").toString(),
	fenceGateJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_gate_jungle").toString(),
	fenceGateAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_gate_acacia").toString(),
	fenceGateDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":fence_gate_dark_oak").toString(),
	
	fenceGateOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.wood_0").toString(),
	fenceGateSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.wood_1").toString(),
	fenceGateBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.wood_2").toString(),
	fenceGateJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.wood_3").toString(),
	fenceGateAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.wood_4").toString(),
	fenceGateDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":fence_gate_tile.wood_5").toString(),
	
	// Fletching Table
	fletchingTable_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":fletching_table").toString(),
	
	// Flowers
	flowerUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":flower").toString(),
	flowerCornflowerEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cornflower").toString(),
	flowerLilyOfTheValleyEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":lily_of_the_valley").toString(),
	
	// Frog
	frog_TBL = "thebetweenlands.frog", // The Betweenlands
	frog_ZCD = "ZoocraftDiscoveries.ZD_DartFrog", // Poison Dart Frog
	toad_Wtc = "witchery.toad", // Witchery toad
	// Raw Frog item
	frogRaw_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":frograwItem").toString(),
	
	// Glazed Terracotta
	glazedTerracottaWhiteEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":white_glazed_terracotta").toString(),
	glazedTerracottaOrangeEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":orange_glazed_terracotta").toString(),
	glazedTerracottaMagentaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":magenta_glazed_terracotta").toString(),
	glazedTerracottaLightBlueEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":light_blue_glazed_terracotta").toString(),
	glazedTerracottaYellowEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":yellow_glazed_terracotta").toString(),
	glazedTerracottaLimeEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":lime_glazed_terracotta").toString(),
	glazedTerracottaPinkEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pink_glazed_terracotta").toString(),
	glazedTerracottaGrayEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":gray_glazed_terracotta").toString(),
	glazedTerracottaLightGrayEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":light_gray_glazed_terracotta").toString(),
	glazedTerracottaCyanEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":cyan_glazed_terracotta").toString(),
	glazedTerracottaPurpleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":purple_glazed_terracotta").toString(),
	glazedTerracottaBlueEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":blue_glazed_terracotta").toString(),
	glazedTerracottaBrownEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":brown_glazed_terracotta").toString(),
	glazedTerracottaGreenEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":green_glazed_terracotta").toString(),
	glazedTerracottaRedEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":red_glazed_terracotta").toString(),
	glazedTerracottaBlackEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":black_glazed_terracotta").toString(),
	glazedTerracottaWhiteUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_white").toString(),
	glazedTerracottaOrangeUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_orange").toString(),
	glazedTerracottaMagentaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_magenta").toString(),
	glazedTerracottaLightBlueUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_light_blue").toString(),
	glazedTerracottaYellowUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_yellow").toString(),
	glazedTerracottaLimeUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_lime").toString(),
	glazedTerracottaPinkUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_pink").toString(),
	glazedTerracottaGrayUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_gray").toString(),
	glazedTerracottaLightGrayUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_light_gray").toString(),
	glazedTerracottaCyanUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_cyan").toString(),
	glazedTerracottaPurpleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_purple").toString(),
	glazedTerracottaBlueUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_blue").toString(),
	glazedTerracottaBrownUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_brown").toString(),
	glazedTerracottaGreenUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_green").toString(),
	glazedTerracottaRedUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_red").toString(),
	glazedTerracottaBlackUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":glazed_terracotta_black").toString(),
	glazedTerracotta_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":glazed_terracotta").toString(),
	
	// Grass Path
	grassPathEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":grass_path").toString(),
	grassPathGTNH = "gregtech:gt.block.paths",
	grassPath_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockGrassPaths").toString(),
	grassPathUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":grass_path").toString(),
	
	// Iron Nuggets
	// Mariculture nugget is Mariculture:materials:33
	nuggetRC = "Railcraft:nugget", // Iron Nugget is 0
	materialsTC = "TConstruct:materials", // Iron Nugget is 19 
	materialsTF = "ThermalFoundation:material", // Iron Nugget is 8
	metalIE = "ImmersiveEngineering:metal", // Iron Nugget is 21
	ironNuggetUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":iron_nugget").toString(),
	ironNuggetEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":nugget_iron").toString(),
	nuggetNL = (new StringBuilder()).append(DOM_NETHERLICIOUS).append(":Nugget").toString(), // Iron Nugget is 0
	nuggetGN = (new StringBuilder()).append(MOD_KEY_GANYSNETHER).append(":ironNugget").toString(),
	ironNugget_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":nuggetIron").toString(),
	
	// Iron Trapdoors
	ironTrapdoor_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":iron_trapdoor").toString(),
	ironTrapdoor_GS = (new StringBuilder()).append(MOD_KEY_GANYSNETHER).append(":iron_trapdoor").toString(),
	ironTrapdoor_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":trap_door_iron").toString(),
	
	// Jar
	jar_Ant = (new StringBuilder()).append(DOM_ANTIQUITIES).append(":jar").toString(),
	
	// Kelp and Kelp Accessories
	kelpDriedMC = "Mariculture:plant_static", // Use meta 1
	kelpWrapMC = "Mariculture:food", // Use meta 8
	kelpDriedBOP = (new StringBuilder()).append(DOM_BIOMESOPLENTY).append(":coral1").toString(), // Use meta 11 
	
	// Ladders
	ladderSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":ladder1").toString(),
	ladderBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":ladder2").toString(),
	ladderJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":ladder3").toString(),
	ladderAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":ladder4").toString(),
	ladderDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":ladder5").toString(),
	
	// Lanterns / Lamps
	davyLampEM = "enviromine:davy_lamp",
	lanternEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":lantern").toString(),
	lanternNL = (new StringBuilder()).append(DOM_NETHERLICIOUS).append(":Lantern").toString(),
	lanternUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":lantern").toString(),
	ironLantern_sitting_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockLanterns").toString(),
	ironLantern_hanging_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockLanternsUP").toString(),
	
	
	// Lectern
	lectern_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockLecternM3").toString(),
	
	// Loom
	loom_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":loom").toString(),
	
	// Mossy Stone
	mossyCobblestoneStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":mossy_cobblestone_stairs").toString(),
	mossyCobblestoneStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_mossy_cobblestone").toString(),
	mossyStoneBrickStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":mossy_stone_brick_stairs").toString(),
	mossyStoneBrickStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_mossy_stone_bricks").toString(),
	stoneSlabEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stone_slab").toString(), // 2 and 10 are mossy stone brick
	stoneSlab2EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stone_slab_2").toString(), // 3 and 11 are polished diorite
	mossyCobblestoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_mossy_cobblestone").toString(),
	mossyStoneBrickSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_mossy_stone_bricks").toString(),
	
	// Mutton
	muttonRawEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":mutton_raw").toString(),
	muttonCookedEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":mutton_cooked").toString(),
	muttonRawGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":mutton_raw").toString(),
	muttonCookedGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":mutton_cooked").toString(),
	muttonRawHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":muttonrawItem").toString(),
	muttonCookedHC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":muttoncookedItem").toString(),
	muttonRawUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":raw_mutton").toString(),
	muttonCookedUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":cooked_mutton").toString(),

	// Mud
	mudEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":mud").toString(),
	mudBOP = "BiomesOPlenty:mud",
//	mudBOP_classPath = "biomesoplenty.common.blocks.BlockMud",
//	softSnowMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockSoftSnow").toString(),
//	jungleQuicksandMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockJungleQuicksand").toString(),
//	moorMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockMorass").toString(),
//	dryQuicksandMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockSand").toString(),
//	liquidMireMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockStableLiquidMire").toString(),
//	liquidChocolateMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockChocolate").toString(),
//	sinkingClayMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockSinkingClay").toString(),
//	wetPeatMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockWetPeat").toString(),
//	mudMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockMud").toString(),
//	softQuicksandMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockSoftQuicksand").toString(),
//	bogMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockBog").toString(),
//	softGravelMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockSoftGravel").toString(),
//	mireMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockMire").toString(),
//	sinkingSlimeMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockSlime").toString(),
//	slurryMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockSlurry").toString(),
//	quicksandMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockQuicksand").toString(),
//	brownClayMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockBrownClay").toString(),
//	denseWebbingMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".blocks.BlockDenseWeb").toString(),
//	tarMFQM_classPath = (new StringBuilder()).append(MFQM_CLASS_ROOT).append(".liquids.BlockTar").toString(),
	
	// Prismarine
	prismarine_VN = (new StringBuilder()).append(Reference.MOD_ID).append(":prismarine").toString(),    // Meta - 0:regular, 1:bricks, 2:dark
	prismarine_Bo = (new StringBuilder()).append(DOM_BOTANIA).append(":prismarine").toString(),         // Meta - 0:regular, 1:bricks, 2:dark
	prismarine_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":prismarine_block").toString(), // Meta - 0:regular, 1:bricks, 2:dark
	prismarine_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":prismarine_block").toString(),
	// Prismarine Bricks
	prismarineBricks_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":prismarine_brick").toString(),
	// Dark Prismarine
	darkPrismarine_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":dark_prismarine_block").toString(),
	// Prismarine Stairs
	prismarineStairs_Bo = (new StringBuilder()).append(DOM_BOTANIA).append(":prismarine0Stairs").toString(),
	prismarineStairs_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":prismarine_stairs").toString(),
	prismarineStairs_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_prismarine").toString(),
	// Prismarine Slab
	prismarineSlab_Bo = (new StringBuilder()).append(DOM_BOTANIA).append(":prismarine0Slab").toString(),
	prismarineSlab_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":prismarine_slab").toString(),
	// Prismarine Wall
	prismarineWall_Bo = (new StringBuilder()).append(DOM_BOTANIA).append(":prismarine0Wall").toString(),
	prismarineWall_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":prismarine_wall").toString(),
	prismarineWall_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_prismarine").toString(),
		
	// Prismarine
	prismarineShard_VN = (new StringBuilder()).append(Reference.MOD_ID).append(":prismarine_shard").toString(),
	manaResource_Bo = (new StringBuilder()).append(DOM_BOTANIA).append(":manaResource").toString(), // meta 10
	prismarineShard_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":prismarine_shard").toString(),
	prismarineShard_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":prismarine_shard").toString(),
	// Prismarine Crystals
	prismarineCrystal_VN = (new StringBuilder()).append(Reference.MOD_ID).append(":prismarine_crystals").toString(),
	prismarineCrystal_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":prismarine_crystals").toString(),
	prismarineCrystal_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":prismarine_crystals").toString(),
	
	// Rabbit
	rabbitHideEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":rabbit_hide").toString(),
	rabbitFootEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":rabbit_foot").toString(),
	rabbitRawEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":rabbit_raw").toString(),
	rabbitCookedEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":rabbit_cooked").toString(),
	rabbitStewEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":rabbit_stew").toString(),
	
	// Red Sandstone - regular is meta 0, chiseled is 1, cut is 2
	redSandstoneEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":red_sandstone").toString(),
	redSandstoneGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":red_sandstone").toString(),
	redSandstoneUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":red_sandstone").toString(),
	
	// Red Sandstone slab
	redSandstoneSlabEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":red_sandstone_slab").toString(),
	redSandstoneSlabGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":red_sandstone_slab").toString(),
	redSandstoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_red_sandstone").toString(),
	cutRedSandstoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_cut_red_sandstone").toString(),
	doubleRedSandstoneSlabEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":double_red_sandstone_slab").toString(),
	doubleRedSandstoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":double_slab_red_sandstone").toString(),
	
	// Cut Sandstone Slab
	cutSandstoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_cut_sandstone").toString(),
	
	// Red Sandstone Stairs
	redSandstoneStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":red_sandstone_stairs").toString(),
	redSandstoneStairsGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":red_sandstone_stairs").toString(),
	redSandstoneStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_red_sandstone").toString(),
	
	// Sea Lantern
	seaLantern_VN = (new StringBuilder()).append(Reference.MOD_ID).append(":sea_lantern").toString(),
	seaLantern_Bo = (new StringBuilder()).append(DOM_BOTANIA).append(":seaLamp").toString(),
	seaLantern_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sea_lantern").toString(),
	seaLantern_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":sea_lantern").toString(),
	seaLantern_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":sea_lantern").toString(),
	
	// Sign Post
	signPost_SP = "signposts:signPost",
	
	// Slate Roof
	slateRoofBlock_Rus = (new StringBuilder()).append(DOM_RUSTIC).append(":slate_roof").toString(),
	slateRoofStairs_Rus = (new StringBuilder()).append(DOM_RUSTIC).append(":stairs_slate_roof").toString(),
	slateRoofSlab_Rus = (new StringBuilder()).append(DOM_RUSTIC).append(":slate_roof_slab").toString(),
	
	// Smithing Table
	smithingTable_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smithing_table").toString(),
	smithingTable_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockCastingWeldings").toString(),
	smithingTable_NP = "netheriteplus:SmithingTable",
	smithingTable_Sit90s = "smithing:smithing_table",
	
	// Smoker
	smoker_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smoker").toString(),
	
	// Smooth Stone
	smoothStoneUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":smooth_stone").toString(),
	smoothStoneEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_stone").toString(),
	
	// Smooth Sandstone
	smoothSandstoneC2 = (new StringBuilder()).append(DOM_CHISEL).append(":sandstone").toString(), // Meta 8
	smoothSandstoneEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_sandstone").toString(),
	smoothSandstoneUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":smooth_sandstone").toString(),
	smoothRedSandstoneEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_red_sandstone").toString(),
	
	// Smooth Sandstone Stairs
	smoothSandstoneStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_smooth_sandstone").toString(),
	smoothSandstoneStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_sandstone_stairs").toString(),
	smoothRedSandstoneStairsUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stairs_smooth_red_sandstone").toString(),
	smoothRedSandstoneStairsEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_red_sandstone_stairs").toString(),
	
	// Smooth Sandstone Slab
	smoothSandstoneSlab_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_sandstone_slab").toString(),
	smoothRedSandstoneSlab_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":smooth_red_sandstone_slab").toString(),
	smoothSandstoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_smooth_sandstone").toString(),
	smoothRedSandstoneSlabUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":slab_smooth_red_sandstone").toString(),
	
	// Sponge
	sponge_VN = (new StringBuilder()).append(Reference.MOD_ID).append(":sponge").toString(),
	sponge_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sponge").toString(),
	sponge_UTD = (new StringBuilder()).append(DOM_UPTODATE).append(":sponge").toString(),
	
	// Stone (Generic)
	rock_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":RockBlockNewMinecraft").toString(),

	// Stone Slab (Generic)
//	stoneSlab_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stone_slab").toString(),
	
	// Stonecutter
	stonecutter_EFR = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stonecutter").toString(),
	
	
	// Stripped log
	strippedLog1EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":log_stripped").toString(),
	strippedLog2EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":log2_stripped").toString(),
	strippedLogOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stripped_log_oak").toString(),
	strippedLogSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stripped_log_spruce").toString(),
	strippedLogBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stripped_log_birch").toString(),
	strippedLogJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stripped_log_jungle").toString(),
	strippedLogAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stripped_log_acacia").toString(),
	strippedLogDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":stripped_log_dark_oak").toString(),
	strippedLog1_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockLogMC1break").toString(),
	strippedLog2_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":BlockLogMC2break").toString(),
	
	// Stripped wood
	strippedWood1EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood_stripped").toString(),
	strippedWood2EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wood2_stripped").toString(),
	// stripped wood for UTD is just log with meta value of 12
	
	// Suspicious Stew
	suspiciousStewEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":suspicious_stew").toString(),
	suspiciousStewUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":suspicious_stew").toString(),

	// Sweet Berries
	sweetBerriesEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sweet_berries").toString(),
	sweetBerriesUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":sweet_berries").toString(),
	sweetBerries_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":SweetBerrie_crop").toString(),
	
	// Tipped arrows
	tippedArrowEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":tipped_arrow").toString(),
	
	// Treasure maps
	fishingMap_MM = (new StringBuilder()).append(DOM_MANAMETAL).append(":ItemFishingMaps").toString(), // 0: bottled; 1: full, 2: map fragment
	
	// Walls
	stoneWallEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stone_wall").toString(), // 0: stone bricks; 1: mossy stone bricks; 2: sandstone, 3: bricks
	bountifulWallEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":stone_wall_2").toString(), // 0: granite; 1: diorite, 2: andesite
	redSandstoneWall_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":red_sandstone_wall").toString(),
	sandstoneWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_sandstone").toString(),
	redSandstoneWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_red_sandstone").toString(),
	brickWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_bricks").toString(),
	stonebrickWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_stone_bricks").toString(),
	mossystonebrickWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_mossy_stone_bricks").toString(),
	andesiteWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_andesite").toString(),
	dioriteWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_diorite").toString(),
	graniteWallUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wall_granite").toString(),
	bountifulWallBo = (new StringBuilder()).append(DOM_BOTANIA).append(":stone0Wall").toString(), // Meta 0:Andesite, 2:Diorite, 3:Granite
	wallRC = "Railcraft:wall.alpha", // Meta 10:Brick, 11:Sandstone
	
	// Wind Bell
	windBell_Sa = "sakura:windbell",
	
	// Wood block
	woodBlockUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":wood").toString(),
	
	// Wooden Pressure Plate
	pressurePlateSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":pressurePlate1").toString(),
	pressurePlateBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":pressurePlate2").toString(),
	pressurePlateJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":pressurePlate3").toString(),
	pressurePlateAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":pressurePlate4").toString(),
	pressurePlateDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":pressurePlate5").toString(),
	
	pressurePlateSpruceEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pressure_plate_spruce").toString(),
	pressurePlateBirchEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pressure_plate_birch").toString(),
	pressurePlateJungleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pressure_plate_jungle").toString(),
	pressurePlateAcaciaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pressure_plate_acacia").toString(),
	pressurePlateDarkOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":pressure_plate_dark_oak").toString(),
	
	pressurePlateSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":pressure_plate_spruce").toString(),
	pressurePlateBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":pressure_plate_birch").toString(),
	pressurePlateJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":pressure_plate_jungle").toString(),
	pressurePlateAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":pressure_plate_acacia").toString(),
	pressurePlateDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":pressure_plate_dark_oak").toString(),
	
	pressurePlateOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.wood_0").toString(),
	pressurePlateSpruceWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.wood_1").toString(),
	pressurePlateBirchWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.wood_2").toString(),
	pressurePlateJungleWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.wood_3").toString(),
	pressurePlateAcaciaWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.wood_4").toString(),
	pressurePlateDarkOakWS = (new StringBuilder()).append(DOM_WOODSTUFF).append(":pressure_plate_tile.wood_5").toString(),
	
	// Wooden Sign
	signSpruce_GS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":sign1").toString(),
	signBirch_GS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":sign2").toString(),
	signJungle_GS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":sign3").toString(),
	signAcacia_GS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":sign4").toString(),
	signDarkOak_GS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":sign5").toString(),
	standingSignSpruceBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sign_spruce").toString(),
	standingSignBirchBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sign_birch").toString(),
	standingSignJungleBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sign_jungle").toString(),
	standingSignAcaciaBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sign_acacia").toString(),
	standingSignDarkOakBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":sign_dark_oak").toString(),
	wallSignSpruceBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wall_sign_spruce").toString(),
	wallSignBirchBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wall_sign_birch").toString(),
	wallSignJungleBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wall_sign_jungle").toString(),
	wallSignAcaciaBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wall_sign_acacia").toString(),
	wallSignDarkOakBlock_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":wall_sign_dark_oak").toString(),
	
	signSpruceItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":item_sign_spruce").toString(),
	signBirchItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append("item_sign_birch").toString(),
	signJungleItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":item_sign_jungle").toString(),
	signAcaciaItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":item_sign_acacia").toString(),
	signDarkOakItem_EF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":item_sign_dark_oak").toString(),
	
	// Wooden Table
	
	table_Ant = (new StringBuilder()).append(DOM_ANTIQUITIES).append(":table").toString(),
	table_BC = "BiblioCraft:BiblioTable",
	tablewood_CFM = (new StringBuilder()).append(DOM_MRCRAYFISHSFURNITUREMOD).append(":tablewood").toString(),
	
	// Wooden Trapdoor
	trapdoorSpruceEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":trapdoor_spruce").toString(),
	trapdoorBirchEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":trapdoor_birch").toString(),
	trapdoorJungleEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":trapdoor_jungle").toString(),
	trapdoorAcaciaEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":trapdoor_acacia").toString(),
	trapdoorDarkOakEF = (new StringBuilder()).append(DOM_ETFUTURUM).append(":trapdoor_dark_oak").toString(),
	trapdoorSpruceGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":trapdoor1").toString(),
	trapdoorBirchGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":trapdoor2").toString(),
	trapdoorJungleGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":trapdoor3").toString(),
	trapdoorAcaciaGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":trapdoor4").toString(),
	trapdoorDarkOakGS = (new StringBuilder()).append(DOM_GANYSSURFACE).append(":trapdoor5").toString(),
	//public static final String trapdoorSpruceMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":trapdoor_spruce").toString();
	trapdoorBirchMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":trapdoor_birch").toString(),
	trapdoorJungleMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":trapdoor_jungle").toString(),
	trapdoorAcaciaMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":trapdoor_acacia").toString(),
	trapdoorDarkOakMD = (new StringBuilder()).append(DOM_MALISISDOORS).append(":trapdoor_dark_oak").toString(),
	trapdoorSpruceUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":trap_door_spruce").toString(),
	trapdoorBirchUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":trap_door_birch").toString(),
	trapdoorJungleUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":trap_door_jungle").toString(),
	trapdoorAcaciaUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":trap_door_acacia").toString(),
	trapdoorDarkOakUTD = (new StringBuilder()).append(DOM_UPTODATE).append(":trap_door_dark_oak").toString(),
	
	
	// === Mod-specific === //
	
	// Dragon Quest Respect Mod
	barrelDecorative_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockTaruK ").toString(),
	bedRed_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockDqmbed2").toString(),
	boxLightBrown_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockHakoK").toString(),
	brickChimney_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockEntotu ").toString(),
	candleStand_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockTaimatu2 ").toString(),
	firewood_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockMaki ").toString(),
	hypeOfHepaitos_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockHepaitosu ").toString(),
	miniMedal_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":ItemLittlemedal").toString(),
	potDecorative_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockTuboK ").toString(),
	signArmorShop_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockBouguya ").toString(),
	signBank_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockBank").toString(),
	signCollector_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockDouguya ").toString(),
	signInn_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockYadoya ").toString(),
	signRepairShop_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockSyuuriya").toString(),
	signWeaponShop_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockBukiya ").toString(),
	smallChair_DQRM = (new StringBuilder()).append(DOM_DQR3).append(":DqmBlockIsu ").toString(),
	
	
	// Growthcraft
	bee_Grc_Be = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.bee").toString(),
	beeBox_Grc_Be = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.beeBox").toString(),
	beeHive_Grc_Be = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.beeHive").toString(),
	emptyHoneycomb_Grc_Be = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.honeyCombEmpty").toString(),
	fermentationBarrel_Grc_Ce = (new StringBuilder()).append(DOM_GROWTHCRAFT_CELLAR).append(":grc.fermentBarrel").toString(),
	fenceWithRope_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.fenceRope").toString(),
	fenceWithRopeSpruce_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.etfuturum_fence_rope_spruce").toString(),
	fenceWithRopeBirch_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.etfuturum_fence_rope_birch").toString(),
	fenceWithRopeJungle_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.etfuturum_fence_rope_jungle").toString(),
	fenceWithRopeAcacia_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.etfuturum_fence_rope_acacia").toString(),
	fenceWithRopeDarkOak_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.etfuturum_fence_rope_dark_oak").toString(),
	grapeBlock_Grc_Gr = (new StringBuilder()).append(DOM_GROWTHCRAFT_GRAPES).append(":grc.grapeBlock").toString(),
	grapeLeaves_Grc_Gr = (new StringBuilder()).append(DOM_GROWTHCRAFT_GRAPES).append(":grc.grapeLeaves").toString(),
	grapeTrunk_Grc_Gr = (new StringBuilder()).append(DOM_GROWTHCRAFT_GRAPES).append(":grc.grapeVine1").toString(),
	honeycomb_Grc_Be = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.honeyCombFilled").toString(),
	honeyJar_Grc_Be = (new StringBuilder()).append(DOM_GROWTHCRAFT_BEES).append(":grc.honeyJar").toString(),
	hopBlock_Grc_Ho = (new StringBuilder()).append(DOM_GROWTHCRAFT_HOPS).append(":grc.hopVine").toString(),
	riceBlock_Grc_Ri = (new StringBuilder()).append(DOM_GROWTHCRAFT_RICE).append(":grc.riceBlock").toString(),
	// 7 = fully matured
	ricePaddy_Grc_Ri = (new StringBuilder()).append(DOM_GROWTHCRAFT_RICE).append(":grc.paddyField").toString(),
	// 0 = Dry paddy
	// 1 = Moist paddy
	// 2-7 = Increasing water levels
	// 8+ = Outside normal gameplay range
	ropeBlock_Grc = (new StringBuilder()).append(DOM_GROWTHCRAFT).append(":grc.ropeBlock").toString(),
	
    // Harvestcraft
    riceCake_HC = (new StringBuilder()).append(DOM_HARVESTCRAFT).append(":ricecakeItem").toString(),
    
	// Immersive Engineering
	metalDecoration_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":metalDecoration").toString(),
	// 2 = Lantern
	lantern_TileEntity_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":Lantern").toString(),
	treatedWood_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":treatedWood").toString(),
	// 0 = Treated Wood Planks (Horizontal Planks)
	// 1 = Treated Wood Planks (Vertical Planks)
	// 2 = Treated Wood Planks (Packaged Planks)
	stoneDecoration_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":stoneDecoration").toString(),
	// 1 = Coke Brick
	tool_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":tool").toString(),
	// 0 = Engineer's Hammer
	woodenDecoration_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":woodenDecoration").toString(),
	// 1 = Treated Wood Fence
	// 2 = Treated Wood Slab (lower)
	// 3 = Treated Wood Slab (upper)
	// 4 = Treated Wood Slab (double)
	// 5 = Treated Wood Scaffolding
	woodenDevice_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":woodenDevice").toString(),
	// 4 = Wooden Storage Crate
	// 5 = Engineer's Workbench
	modWorkbench_TileEntity_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":ModWorkbench").toString(),
	woodenStairs_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":woodenStairs").toString(), // Horizontal Planks
//	woodenStairs1_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":woodenStairs1").toString(), // Vertical Planks
//	woodenStairs2_IE = (new StringBuilder()).append(DOM_IMMERSIVEENGINEERING).append(":woodenStairs2").toString(), // Packaged Planks
	
	// Rats
	bundleOfSweetSmellingHerbs_Rats = (new StringBuilder()).append(DOM_RATS).append(":herb_bundle").toString(),
	cauldronOfCheese_Rats = (new StringBuilder()).append(DOM_RATS).append(":cauldron_cheese").toString(),
	cheese_Rats = (new StringBuilder()).append(DOM_RATS).append(":cheese").toString(),
	contaminatedFood_Rats = (new StringBuilder()).append(DOM_RATS).append(":contaminated_food").toString(),
	oldTreacle_Rats = (new StringBuilder()).append(DOM_RATS).append(":treacle").toString(),
	plagueStew_Rats = (new StringBuilder()).append(DOM_RATS).append(":plague_stew").toString(),
	plagueLeech_Rats = (new StringBuilder()).append(DOM_RATS).append(":plague_leech").toString(),
	purifyingLiquid_Rats = (new StringBuilder()).append(DOM_RATS).append(":purifying_liquid").toString(),
	ratCage_Rats = (new StringBuilder()).append(DOM_RATS).append(":rat_cage").toString(),
	ratPelt_Rats = (new StringBuilder()).append(DOM_RATS).append(":rat_pelt").toString(),
	ratTrap_Rats = (new StringBuilder()).append(DOM_RATS).append(":rattrap").toString(),

    // Serene Seasons
    greenhouseGlass_SS = "sereneseasons:greenhouse_glass",
    
	// Thaumcraft
	blockCosmeticSolid_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":blockCosmeticSolid").toString(),
	// 6 = Arcane Stone Block
	// 7 = Arcane Stone Bricks
	blockJar_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":blockJar").toString(),
	// 0 = Warded jar
	blockMetalDevice_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":blockMetalDevice").toString(),
	// 0 = Crucible
	blockStoneDevice_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":blockStoneDevice").toString(),
	// 1 = Arcane Pedestal
	blockTable_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":blockTable").toString(),
	// 15 = Arcane Worktable
	ItemBaubleBlanks_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":ItemBaubleBlanks").toString(),
	// 1 = Mundane Ring
	// 2 = Mundane Belt
	ItemNugget_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":ItemNugget").toString(),
	// 0 = Iron nugget
	// 1 = Copper nugget
	// 5 = Quicksilver droplet
	// 6 = Thaumium nugget
	ItemResource_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":ItemResource").toString(),
	// 0 = Alumentum
	// 1 = Nitor
	// 2 = Thaumium Ingot
	// 3 = Quicksilver
	// 4 = Magic Tallow
	// 9 = Knowledge Fragment
	// 18 = Gold Coin
	ItemShard_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":ItemShard").toString(),
	// 0 = Air shard
	// 1 = Fire shard
	// 2 = Water shard
	// 3 = Earth shard
	// 4 = Order shard
	// 5 = Entropy shard
	ItemThaumonomicon_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":ItemThaumonomicon").toString(),
	WandCap_Thc = (new StringBuilder()).append(DOM_THAUMCRAFT).append(":WandCap").toString(),
	// 0 = Iron cap
	
	// Witchery
	cauldron_Wy = (new StringBuilder()).append(DOM_WITCHERY).append(":cauldron").toString(),
	covenWitch_Wy = (new StringBuilder()).append(DOM_WITCHERY).append(".covenwitch").toString(),
	ingredient_Wy = (new StringBuilder()).append(DOM_WITCHERY).append(":ingredient").toString(),
	// 14 = Mutandis
	// 24 = Wool of Bat
	// 25 = Tongue of Dog
	// 63 = Rowan Berries
	// 66 = Spectral Dust
	// 160 = Torn Page
	poppet_Wy = (new StringBuilder()).append(DOM_WITCHERY).append(":poppet").toString(),
	// 3 = Fire Protection Poppet
	// 8 = Voodoo Poppet
	vampirebook_Wy = (new StringBuilder()).append(DOM_WITCHERY).append(":vampirebook").toString(),
	waterDiviner_Wy = (new StringBuilder()).append(DOM_WITCHERY).append(":divinerwater").toString(),
	witchlog_Wt = (new StringBuilder()).append(DOM_WITCHERY).append(":witchlog").toString();
	// 0, 4, 8 = Rowan Wood
	// 1, 5, 9 = Alder Wood
	// 2, 5, 10 = Hawthorn Wood
	
	
	// --------------------------- //
	// --- Generator Functions --- //
	// --------------------------- //
	
	
	// Andesite
	public static Object[] chooseModAndesiteObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteC2);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneUTD);
				if (modblock != null) {return new Object[]{modblock, 5};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneEF);
				if (modblock != null) {return new Object[]{modblock, 5};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneGS);
				if (modblock != null) {return new Object[]{modblock, 5};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneBo);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 5};}
			}
		}
		return null;
	}
	public static ItemStack chooseModAndesiteItem()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.andesiteC2));
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneUTD));
				if (moditem != null) {return new ItemStack(moditem, 1, 5);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneEF));
				if (moditem != null) {return new ItemStack(moditem, 1, 5);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneGS));
				if (moditem != null) {return new ItemStack(moditem, 1, 5);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneBo));
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.rock_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 5);}
			}
		}
		return null;
	}
	public static ItemStack chooseModPolishedAndesiteItem()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.andesiteC2));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneUTD));
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneEF));
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneGS));
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneBo));
				if (moditem != null) {return new ItemStack(moditem, 1, 4);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.rock_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
		}
		return null;
	}
	public static Object[] chooseModPolishedAndesiteObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteC2);
				if (modblock != null) {return new Object[]{modblock, new Integer(1)};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneUTD);
				if (modblock != null) {return new Object[]{modblock, new Integer(6)};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneEF);
				if (modblock != null) {return new Object[]{modblock, new Integer(6)};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneGS);
				if (modblock != null) {return new Object[]{modblock, new Integer(6)};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneBo);
				if (modblock != null) {return new Object[]{modblock, new Integer(4)};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 6};}
			}
		}
		return null;
	}
	/**
	 * Select an andesite slab block from a mod; returns null otherwise
	 */
	public static Block chooseModAndesiteSlabBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteSlabUTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteSlabBo);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	/**
	 * Select an andesite stairs block from a mod; returns null otherwise
	 */
	public static Block chooseModAndesiteStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteStairsUTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteStairsBo);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	public static Block chooseModPolishedAndesiteStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedAndesiteStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedAndesiteStairsUTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	public static Object[] chooseModAndesiteWallBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bountifulWallEF);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.andesiteWallUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.bountifulWallBo);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		return null;
	}
	public static Object[] chooseModPolishedAndesiteSlabObject(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneSlab2EF);
				if (modblock != null) {return new Object[]{modblock, upper ? 13:5};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedAndesiteSlabUTD);
				if (modblock != null) {return new Object[]{modblock, upper ? 8:0};}
			}
		}
		return null;
	}
	
	
	// Bamboo Bark
	public static Object[] chooseModBambooBarkBlock(boolean isStripped)
	{
		Object[] modobject = chooseModBambooLog(0, isStripped);
		Block modblock = (Block)modobject[0];
		int modmeta = (Integer)modobject[1];
		
		return new Object[]{modblock, modmeta+12};
	}
	// Bamboo Bee Box
	public static Object[] chooseModBambooBeeBoxBlockObject()
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCherryBeeBox_BoP);
				if (modblock != null) {return new Object[]{modblock, 10};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooBeeBox_GrC);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		
		return chooseModBeeBoxBlockObject(BAMBOO_DEFAULT_TO_META);
	}
    // Bamboo Boat Itemstack
    public static ItemStack chooseModBambooBoatItemStack()
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooRaft_EF));
				if (moditem != null) {return new ItemStack(moditem);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooRaft_GrC));
				if (moditem != null) {return new ItemStack(moditem);}
			}
		}
		
		return chooseModBoatItemStack(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Bookshelf
	public static Object[] chooseModBambooBookshelf()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooBookshelf_BoP);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_ETFUTURUM_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooBookshelf_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooBookshelf_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_TROPICRAFT_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooBookshelf_TrC);
			}
			
			if (modblock!=null) {return new Object[]{modblock, 0};}
		}
		
		return chooseModBookshelf(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Button
	public static Block chooseModBambooButton()
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooButton_BoP);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooButton_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_TROPICRAFT_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooButton_TrC);
			}
			else if (mod.toLowerCase().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooButton_EF); 
				if (modblock != null) {return modblock;}
			}
		}
		
		return chooseWoodenButton(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Chest
	public static Block chooseModBambooChest()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooChest_BoP);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_ETFUTURUM_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooChest_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooChest_MM);
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooChest_TrC);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseModChest(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Crafting Table
	public static Object[] chooseModBambooCraftingTable()
	{
		Block modblock=null; int meta=0;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCraftingTable_BoP); meta=0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_ETFUTURUM_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCraftingTable_EF); meta=0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCraftingTable_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_TROPICRAFT_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCraftingTable_TrC); meta=0;
			}
			
			if (modblock!=null) {return new Object[]{modblock, meta};}
		}
		
		return chooseModCraftingTable(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Door
	public static Block chooseModBambooDoor()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooDoor_EF);
			}
			else if (mod.toLowerCase().trim().equals(DOM_DOORSOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooDoorBlock_DoP);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooDoorBlock_GrC);
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooDoorBlock_TrC);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseWoodenDoor(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Fence
	public static Object[] chooseModBambooFence()
	{
		Block modblock=null;
		int meta = 0;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFence_BoP);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCherryFence_EF);
				meta = 4;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFence_GrC);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFence_MM);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFence_TrC);
				meta = 0;
			}
			
			if (modblock!=null) {return new Object[]{modblock, meta};}
		}
		
		return chooseModFence(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Fence With Rope
	public static Block chooseModBambooFenceWithRope()
	{
		Block tryBlock = Block.getBlockFromName(bambooFenceWithRope_GrC); 
		if (tryBlock==null) {tryBlock = chooseGrowthcraftFenceWithRope(BAMBOO_DEFAULT_TO_META);}
		return tryBlock;
	}
	// Bamboo Fence Gate
	public static Block chooseModBambooFenceGate()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFenceGate_BoP);
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFenceGate_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFenceGate_GrC);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFenceGate_MM);
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooFenceGate_TrC);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseModFenceGate(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Ladder
	public static Block chooseModBambooLadderBlock()
	{
		return chooseModLadderBlock(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Leaves
	public static Object[] chooseModBambooLeaves(boolean defaultToVanilla)
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooLeaves_BoP);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooLeaves_GrC);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
//				return null;
			}
		}
		
		if (defaultToVanilla) {return new Object[]{Blocks.leaves, BAMBOO_DEFAULT_TO_META};}
		else {return null;}
	}
	// Bamboo Log
	public static Object[] chooseModBambooLog(int orientation, boolean isStripped)
	{
		// Et Futurum
		Block modblock = Block.getBlockFromName(ModObjects.bambooLogOrStripped_EF);
		if (modblock != null) {return new Object[]{modblock, (isStripped ? 1 : 0) + orientation};}
		
		if (isStripped) {return chooseModStrippedLog(BAMBOO_DEFAULT_TO_META, orientation);}
		
		return new Object[]{BAMBOO_DEFAULT_TO_META > 3 ? Blocks.log2 : Blocks.log, BAMBOO_DEFAULT_TO_META%4 + orientation};
	}
	// Bamboo Plank
	public static Object[] chooseModBambooPlank()
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCherryPlank_BoP);
				if (modblock != null) {return new Object[]{modblock, 10};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPlank_EF);
				if (modblock != null) {return new Object[]{modblock, 4};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPlank_GrC);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPlank_TrC);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		
		return new Object[]{Blocks.planks, BAMBOO_DEFAULT_TO_META};
	}
	// Bamboo Pressure Plate
	public static Block chooseModBambooPressurePlate()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPressurePlate_BoP);
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPressurePlate_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPressurePlate_MM);
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooPressurePlate_TrC);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseModPressurePlate(BAMBOO_DEFAULT_TO_META);
	}
	// Bamboo Sapling
	public static ItemStack chooseModBambooSapling()
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooCherrySapling_BoP));
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooShoot_GrC));
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooCrop_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
		}
		
		return null;
	}
	// Bamboo Sign
	public static ItemStack chooseModBambooSignItem()
	{
		Item moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooSignStandingAndItem_EF));
		
		if (moditem != null) {return new ItemStack(moditem);}
		
		return chooseModWoodenSignItem(BAMBOO_DEFAULT_TO_META);
	}
	public static Block chooseModBambooSignBlock(boolean standing)
	{
		Block modblock = Block.getBlockFromName(standing? ModObjects.bambooSignStandingAndItem_EF : ModObjects.bambooSignWall_EF);
		
		if (modblock != null) {return modblock;}

		return chooseModWoodenSignBlock(BAMBOO_DEFAULT_TO_META, standing);
	}
	// Bamboo Slab
	public static Object[] chooseModBambooSlab(boolean isUpper)
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooSlab_EF);
				if (modblock != null) {return new Object[]{modblock, isUpper ? 12 : 4};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooSlab_GrC);
				if (modblock != null) {return new Object[]{modblock, isUpper ? 8 : 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooSlab_MM);
				if (modblock != null) {return new Object[]{modblock, isUpper ? 1 : 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooSlab_TrC);
				if (modblock != null) {return new Object[]{modblock, isUpper ? 8 : 0};}
			}
		}
		
		return new Object[]{Blocks.wooden_slab, BAMBOO_DEFAULT_TO_META + (isUpper ? 8 : 0)};
	}
	// Bamboo Stairs
	public static Block chooseModBambooStairs()
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStairs_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStairs_GrC);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStairs_MM);
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStairs_TrC);
			}
			
			if (modblock != null) {return modblock;}
		}
		
		return Blocks.jungle_stairs;
	}
	// Bamboo Stalk
	public static Object[] chooseModBambooStalk(int state)
	{
		String[] modprioritylist = GeneralConfig.modBamboo;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStalk_EF);
				// Meta guide
				// 0: bamboo sprout
				// 1: bamboo shoot
				// 2: thick stalk without leaves
				// 3: thick stalk with leaves
				// 4: thick stalk with many leaves

				int ef_to_vanilla = 0;
				
				switch (state)
				{
				default:
				case 0: // thin stalk without leaves
					ef_to_vanilla = 0; break;
				case 1: // thin stalk with leaves
					ef_to_vanilla = 2; break;
				case 2: // thin stalk with many leaves
					ef_to_vanilla = 4; break;
				case 3: // thick stalk without leaves
					ef_to_vanilla = 1; break;
				case 4: // thick stalk with leaves
					ef_to_vanilla = 3; break;
				case 5: // thick stalk with many leaves
					ef_to_vanilla = 5; break;
				case 11: // terminating thick stalk with many leaves
					ef_to_vanilla = 13; break;
				}
				
				if (modblock != null) {return new Object[]{modblock, ef_to_vanilla};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStalk_BoP);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GROWTHCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooStalk_GrC);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCrop_MM);
				
				int mm_to_vanilla = 0;
				
				// MM meta guide
				// 0: bamboo sprout
				// 1: bamboo shoot
				// 2: thick stalk without leaves
				// 3: thick stalk with leaves
				// 4: thick stalk with many leaves
				
				switch (state)
				{
				default:
				case 0: // thin stalk without leaves
					mm_to_vanilla = 2; break;
				case 1: // thin stalk with leaves
					mm_to_vanilla = 3; break;
				case 2: // thin stalk with many leaves
					mm_to_vanilla = 4; break;
				case 3: // thick stalk without leaves
					mm_to_vanilla = 2; break;
				case 4: // thick stalk with leaves
					mm_to_vanilla = 3; break;
				case 5: // thick stalk with many leaves
					mm_to_vanilla = 4; break;
				case 11: // terminating thick stalk with many leaves
					mm_to_vanilla = 4; break;
				}
				
				if (modblock != null) {return new Object[]{modblock, mm_to_vanilla};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				int meta = Math.min(state, 4);
				modblock = Block.getBlockFromName(ModObjects.bambooStalk_TrC);
				if (modblock != null) {return new Object[]{modblock, meta};}
			}
		}
		return null;
	}
	// Bamboo Trapdoor
	public static Block chooseModBambooTrapdoor()
	{
		Block modblock = Block.getBlockFromName(ModObjects.bambooTrapdoor_EF);
		if (modblock != null) {return modblock;}
		
		return chooseModWoodenTrapdoor(BAMBOO_DEFAULT_TO_META);
	}
	
	
	// Banner
	public static ItemStack chooseModBannerItem()
	{
		String[] modprioritylist = GeneralConfig.modBanner;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bannerEF));
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bannerGS));
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
		}
		return null;
	}
	
	public static Block chooseModBannerBlock()
	{
		String[] modprioritylist = GeneralConfig.modBanner;
		
		for (String mod : modprioritylist)
		{
			Block moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Block.getBlockFromName(ModObjects.bannerEF);
				if (moditem != null) {return moditem;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = Block.getBlockFromName(ModObjects.bannerGS);
				if (moditem != null) {return moditem;}
			}
		}
		return null;
	}
	
	
	// Barrel
	public static ItemStack chooseModBarrelItem()
	{
		String[] modprioritylist = GeneralConfig.modBarrel;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.barrelEF));
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.barrelUTD));
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
		}
		return null;
	}
	// Uses furnace metas. 1 is vertical, and horizontal are 2, 3, 4, 5. 0 is inverted
	public static Block chooseModBarrelBlock()
	{
		String[] modprioritylist = GeneralConfig.modBarrel;
		
		for (String mod : modprioritylist)
		{
			Block moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Block.getBlockFromName(ModObjects.barrelEF);
				if (moditem != null) {return moditem;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Block.getBlockFromName(ModObjects.barrelUTD);
				if (moditem != null) {return moditem;}
			}
		}
		return null;
	}
	
	// Bark block
	public static Object[] chooseModBarkBlock(Block block, int meta)
	{
		if (block==Blocks.log)
		{
			Block tryBark = Block.getBlockFromName(ModObjects.barkEF);
			
			if (tryBark != null) // EF bark exists
			{
				return new Object[]{tryBark, meta%4};
			}
			else return new Object[]{block, meta+12};
		}
		else if (block==Blocks.log2)
		{
			Block tryBark = Block.getBlockFromName(ModObjects.bark2EF);
			
			if (tryBark != null) // EF bark exists
			{
				return new Object[]{tryBark, meta%4};
			}
			else return new Object[]{block, meta+12};
		}
		else 
		{
			Object[] modobject;
			Block modblock;
			
			// Bamboo
			modobject = chooseModBambooLog(0, false);
			modblock = (Block)modobject[0];
			if (block==modblock)
			{
				return chooseModBambooBarkBlock(false);
			}
			
			// Cherry
			modobject = chooseModCherryLog(0, false);
			modblock = (Block)modobject[0];
			if (block==modblock)
			{
				return chooseModCherryBarkBlock(false);
			}
		}
		
		return new Object[]{block, meta};
	}
	
	// Bed
	public static void setModBedBlock(World world, int x, int y, int z, int orientationMeta, int colorMeta)
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modBed;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (colorMeta)
				{
				case 0: modblock = Block.getBlockFromName(ModObjects.bed_white_EFR); break;
				case 1: modblock = Block.getBlockFromName(ModObjects.bed_orange_EFR); break;
				case 2: modblock = Block.getBlockFromName(ModObjects.bed_magenta_EFR); break;
				case 3: modblock = Block.getBlockFromName(ModObjects.bed_light_blue_EFR); break;
				case 4: modblock = Block.getBlockFromName(ModObjects.bed_yellow_EFR); break;
				case 5: modblock = Block.getBlockFromName(ModObjects.bed_lime_EFR); break;
				case 6: modblock = Block.getBlockFromName(ModObjects.bed_pink_EFR); break;
				case 7: modblock = Block.getBlockFromName(ModObjects.bed_gray_EFR); break;
				case 8: modblock = Block.getBlockFromName(ModObjects.bed_light_gray_EFR); break;
				case 9: modblock = Block.getBlockFromName(ModObjects.bed_cyan_EFR); break;
				case 10: modblock = Block.getBlockFromName(ModObjects.bed_purple_EFR); break;
				case 11: modblock = Block.getBlockFromName(ModObjects.bed_blue_EFR); break;
				case 12: modblock = Block.getBlockFromName(ModObjects.bed_brown_EFR); break;
				case 13: modblock = Block.getBlockFromName(ModObjects.bed_green_EFR); break;
				case 14: modblock = Blocks.bed; break;
				case 15: modblock = Block.getBlockFromName(ModObjects.bed_black_EFR); break;
				}
				
				if (modblock != null) {break;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BETTERVANILLA))
			{
				modblock = Block.getBlockFromName(ModObjects.coloredBedBlockBV);
				if (modblock != null)
				{
					// Set the bed block and metadata here
					world.setBlock(x, y, z, modblock);
					world.setBlockMetadataWithNotify(x, y, z, orientationMeta, 2);
					
					// Set the tile entity so that you can assign the color via NBT 
					NBTTagCompound bedNBT = new NBTTagCompound();
		        	TileEntity tileentity = world.getTileEntity(x, y, z);
		        	tileentity.writeToNBT(bedNBT);
		        	bedNBT.setInteger("_color", colorMeta);
		        	tileentity.readFromNBT(bedNBT);
		        	world.setTileEntity(x, y, z, tileentity);
		        	
		        	return;
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				switch (colorMeta)
				{
				default:
				case 0: 
					// Check if MM's beds are available before returning the vanilla one
					if (FunctionsVN.getItemFromName(ModObjects.bed_black_MM_item) != null)
					{
						modblock = Blocks.bed; break; // Equivalent to "white" bed
					}
					else {continue;}
				case 1: modblock = Block.getBlockFromName(ModObjects.bed_orange_MM_block); break;
				case 2: modblock = Block.getBlockFromName(ModObjects.bed_magenta_MM_block); break;
				case 3: modblock = Block.getBlockFromName(ModObjects.bed_lightBlue_MM_block); break;
				case 4: modblock = Block.getBlockFromName(ModObjects.bed_yellow_MM_block); break;
				case 5: modblock = Block.getBlockFromName(ModObjects.bed_lime_MM_block); break;
				case 6: modblock = Block.getBlockFromName(ModObjects.bed_pink_MM_block); break;
				case 7: modblock = Block.getBlockFromName(ModObjects.bed_gray_MM_block); break;
				case 8: modblock = Block.getBlockFromName(ModObjects.bed_lightGray_MM_block); break;
				case 9: modblock = Block.getBlockFromName(ModObjects.bed_cyan_MM_block); break;
				case 10: modblock = Block.getBlockFromName(ModObjects.bed_purple_MM_block); break;
				case 11: modblock = Block.getBlockFromName(ModObjects.bed_blue_MM_block); break;
				case 12: modblock = Block.getBlockFromName(ModObjects.bed_brown_MM_block); break;
				case 13: modblock = Block.getBlockFromName(ModObjects.bed_green_MM_block); break;
				case 14: modblock = Block.getBlockFromName(ModObjects.bed_red_MM_block); break;
				case 15: modblock = Block.getBlockFromName(ModObjects.bed_black_MM_block); break;
				}
				
				if (modblock != null) {break;}
			}
		}
		// Use vanilla bed if all else fails
		if (modblock == null) {modblock = Blocks.bed;}
		// Set the bed block and metadata here
		world.setBlock(x, y, z, modblock);
		world.setBlockMetadataWithNotify(x, y, z, orientationMeta, 2);
	}
	
	
	public static ItemStack chooseModBedItemStack(int colorMeta)
	{
		Item moditem=null;
		
		String[] modprioritylist = GeneralConfig.modBed;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (colorMeta)
				{
				case 0: moditem = FunctionsVN.getItemFromName(ModObjects.bed_white_EFR); break;
				case 1: moditem = FunctionsVN.getItemFromName(ModObjects.bed_orange_EFR); break;
				case 2: moditem = FunctionsVN.getItemFromName(ModObjects.bed_magenta_EFR); break;
				case 3: moditem = FunctionsVN.getItemFromName(ModObjects.bed_light_blue_EFR); break;
				case 4: moditem = FunctionsVN.getItemFromName(ModObjects.bed_yellow_EFR); break;
				case 5: moditem = FunctionsVN.getItemFromName(ModObjects.bed_lime_EFR); break;
				case 6: moditem = FunctionsVN.getItemFromName(ModObjects.bed_pink_EFR); break;
				case 7: moditem = FunctionsVN.getItemFromName(ModObjects.bed_gray_EFR); break;
				case 8: moditem = FunctionsVN.getItemFromName(ModObjects.bed_light_gray_EFR); break;
				case 9: moditem = FunctionsVN.getItemFromName(ModObjects.bed_cyan_EFR); break;
				case 10: moditem = FunctionsVN.getItemFromName(ModObjects.bed_purple_EFR); break;
				case 11: moditem = FunctionsVN.getItemFromName(ModObjects.bed_blue_EFR); break;
				case 12: moditem = FunctionsVN.getItemFromName(ModObjects.bed_brown_EFR); break;
				case 13: moditem = FunctionsVN.getItemFromName(ModObjects.bed_green_EFR); break;
				case 14: moditem = Items.bed; break;
				case 15: moditem = FunctionsVN.getItemFromName(ModObjects.bed_black_EFR); break;
				}
				
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				switch (colorMeta)
				{
				default:
				case 0: 
					// Check if MM's beds are available before returning the vanilla one
					if (FunctionsVN.getItemFromName(ModObjects.bed_black_MM_item) != null)
					{
						moditem = Items.bed; break; // Equivalent to "white" bed
					}
					else {continue;}
				case 1: moditem = FunctionsVN.getItemFromName(ModObjects.bed_orange_MM_item); break;
				case 2: moditem = FunctionsVN.getItemFromName(ModObjects.bed_magenta_MM_item); break;
				case 3: moditem = FunctionsVN.getItemFromName(ModObjects.bed_lightBlue_MM_item); break;
				case 4: moditem = FunctionsVN.getItemFromName(ModObjects.bed_yellow_MM_item); break;
				case 5: moditem = FunctionsVN.getItemFromName(ModObjects.bed_lime_MM_item); break;
				case 6: moditem = FunctionsVN.getItemFromName(ModObjects.bed_pink_MM_item); break;
				case 7: moditem = FunctionsVN.getItemFromName(ModObjects.bed_gray_MM_item); break;
				case 8: moditem = FunctionsVN.getItemFromName(ModObjects.bed_lightGray_MM_item); break;
				case 9: moditem = FunctionsVN.getItemFromName(ModObjects.bed_cyan_MM_item); break;
				case 10: moditem = FunctionsVN.getItemFromName(ModObjects.bed_purple_MM_item); break;
				case 11: moditem = FunctionsVN.getItemFromName(ModObjects.bed_blue_MM_item); break;
				case 12: moditem = FunctionsVN.getItemFromName(ModObjects.bed_brown_MM_item); break;
				case 13: moditem = FunctionsVN.getItemFromName(ModObjects.bed_green_MM_item); break;
				case 14: moditem = FunctionsVN.getItemFromName(ModObjects.bed_red_MM_item); break;
				case 15: moditem = FunctionsVN.getItemFromName(ModObjects.bed_black_MM_item); break;
				}
				
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BETTERVANILLA))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.coloredBedItemBV);
				if (moditem != null) {return new ItemStack(moditem, 1, colorMeta);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_CARPENTERSBLOCKS))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.bedCB);
				if (moditem != null) {return new ItemStack(moditem, 1, colorMeta);}
			}
		}
		
		// Use vanilla bed if all else fails
		if (moditem == null) {moditem = Items.bed;}
		return new ItemStack(moditem, 1, 0);
	}
	
	// Bee Box
	public static Object[] chooseModBeeBoxBlockObject(int woodMeta)
	{
		Block modblock = null;
		int meta = 0;
		
		if (woodMeta <=5)
		{
			modblock = Block.getBlockFromName(ModObjects.beeBox_Grc_Be);
			meta = woodMeta;
		}
		
		if (modblock != null) {return new Object[]{modblock, meta};}
		
		return null;
	}
	
	
	// Beetroot
	public static ItemStack chooseModBeetrootItem()
	{
		String[] modprioritylist = GeneralConfig.modBeetroot;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.beetrootItemEF);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.beetrootItemGS);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}

		}
		return null;
	}
	public static Block chooseModBeetrootCrop()
	{
		String[] modprioritylist = GeneralConfig.modBeetroot;
		
		for (String mod : modprioritylist)
		{
			Block modblock = null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.beetrootCropEF); 
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.beetrootCropGS);
				if (modblock != null) {return modblock;}
			}

		}
		return null;
	}
	
	
	
	// Beetroot Seeds
	public static ItemStack chooseModBeetrootSeeds()
	{
		String[] modprioritylist = GeneralConfig.modBeetroot;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.beetrootSeedsEF);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.beetrootSeedsGS);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}

		}
		return null;
	}
	
	
	
	// Beetroot Soup
	public static ItemStack chooseModBeetrootSoup()
	{
		String[] modprioritylist = GeneralConfig.modBeetroot;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.beetrootSoupEF);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.beetrootSoupGS);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}

		}
		return null;
	}
	
	
	// Bell
	/**
	 * bellOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static Object[] chooseModBellObject(int bellOrientation, int horizIndex, boolean isHanging)
	{
		return null;
	}
	
	
	// Blast Furnace
	/**
	 * furnaceOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static Object[] chooseModBlastFurnaceBlock(int furnaceOrientation, int horizIndex)
	{
		int meta = StructureVillageVN.chooseFurnaceMeta(furnaceOrientation, horizIndex);
		
		Block modblock = Block.getBlockFromName(blastFurnace_EF);
		if (modblock == null) {modblock = Blocks.furnace;}
		
		return new Object[]{modblock, meta};
	}
	
	
	// Blue Ice
    public static Object[] chooseModBlueIceBlock()
    {
    	// None are found, so return ordinary packed ice
    	Block modblock = Block.getBlockFromName(blueIce_EF);
		if (modblock == null) {modblock = Blocks.packed_ice;}
		
    	return new Object[]{modblock, 0};
    }
	public static ItemStack chooseModBoatItemStack(int woodMeta)
	{
		Item modobject=null;
		
		switch (woodMeta)
		{
		case 1: // Spruce
			modobject = FunctionsVN.getItemFromName(ModObjects.boatSpruceUTD);
			break;
		case 2: // Birch
			modobject = FunctionsVN.getItemFromName(ModObjects.boatBirchUTD);
			break;
		case 3: // Jungle
			modobject = FunctionsVN.getItemFromName(ModObjects.boatJungleUTD);
			break;
		case 4: // Acacia
			modobject = FunctionsVN.getItemFromName(ModObjects.boatAcaciaUTD);
			break;
		case 5: // Dark Oak
			modobject = FunctionsVN.getItemFromName(ModObjects.boatDarkOakUTD);
			break;
		default:
		}
		if (modobject==null) {modobject=Items.boat;}
		
		return new ItemStack(modobject);
	}
	
	// Bookshelves
	public static Object[] chooseModBookshelf(int woodMeta)
	{
		String[] modprioritylist = GeneralConfig.modBookshelf;
		
		Block modblock=null; int meta=0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.bookshelfOakWS); meta=0; break;
					case 1: modblock = Block.getBlockFromName(ModObjects.bookshelfSpruceWS); meta=0; break;
					case 2: modblock = Block.getBlockFromName(ModObjects.bookshelfBirchWS); meta=0; break;
					case 3: modblock = Block.getBlockFromName(ModObjects.bookshelfJungleWS); meta=0; break;
					case 4: modblock = Block.getBlockFromName(ModObjects.bookshelfAcaciaWS); meta=0; break;
					case 5: modblock = Block.getBlockFromName(ModObjects.bookshelfDarkOakWS); meta=0; break;
				}
				if (modblock!=null) {return new Object[]{modblock, meta};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				if (woodMeta>0 && woodMeta<=5)
				{
					modblock = Block.getBlockFromName(ModObjects.bookshelfGS);
				}
				if (modblock!=null) {return new Object[]{modblock, woodMeta-1};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_CEMENT))
			{
				if (woodMeta>0 && woodMeta<=5)
				{
					modblock = Block.getBlockFromName(ModObjects.bookshelfCem);
				}
				if (modblock!=null) {return new Object[]{modblock, woodMeta-1};}
			}
		}
		
		return new Object[]{Blocks.bookshelf, 0};
	}
	
	
	// Brewing Stand - returns 1.7 vanilla if not found
    public static Block chooseModBrewingStandBlock()
    {
    	Block modblock = Block.getBlockFromName(ModObjects.brewingStandEF);
    	if (modblock == null) {modblock = Blocks.brewing_stand;}
    	
    	return modblock;
    }
	
	
	// Brick Wall
	public static Object[] chooseModBrickWall()
	{
		String[] modprioritylist = GeneralConfig.modWall;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneWallEF);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.brickWallUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_RAILCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.wallRC);
				if (modblock != null) {return new Object[]{modblock, 10};}
			}
		}
		
		return null;
	}
	
	
	// Campfire
	/**
     * Give this method the orientation of the campfire and the base mode of the structure it's in,
     * and it'll give you back the required meta value for construction.
     * For relative orientations, use:
     * 
     * HANGING:
     * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
     *   
     * STANDING:
     * 0=fore-facing (away from you); 4=right-facing; 8=back-facing (toward you); 12=left-facing
     */
	public static Object[] chooseModCampfireBlock(int relativeOrientation, int coordBaseMode)
	{
		String[] modprioritylist = GeneralConfig.modCampfire;
		
		Block modblock=null;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_CAMPFIREBACKPORT))
			{
				modblock = Block.getBlockFromName(ModObjects.campfire_CB);
				if (modblock != null)
				{
					return new Object[]{modblock, StructureVillageVN.getSignRotationMeta(relativeOrientation, coordBaseMode, true)};
				}
			}
			if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.campfire_MM);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
		}
		
		// Return a torch if nothing else counts
		return new Object[]{Blocks.torch, 0};
	}
	
	
	// Candle
	public static BlockMetaPair getModCandleorTorchToSitAtopFence(int colorMeta)
	{
	    Block testBlock = null;
        
        switch (colorMeta)
        {
        case 0: testBlock = Block.getBlockFromName(ModObjects.candle_white_HC); break;
        case 1: testBlock = Block.getBlockFromName(ModObjects.candle_orange_HC); break;
        case 2: testBlock = Block.getBlockFromName(ModObjects.candle_magenta_HC); break;
        case 3: testBlock = Block.getBlockFromName(ModObjects.candle_light_blue_HC); break;
        case 4: testBlock = Block.getBlockFromName(ModObjects.candle_yellow_HC); break;
        case 5: testBlock = Block.getBlockFromName(ModObjects.candle_lime_HC); break;
        case 6: testBlock = Block.getBlockFromName(ModObjects.candle_pink_HC); break;
        case 7: testBlock = Block.getBlockFromName(ModObjects.candle_dark_gray_HC); break;
        case 8: testBlock = Block.getBlockFromName(ModObjects.candle_light_gray_HC); break;
        case 9: testBlock = Block.getBlockFromName(ModObjects.candle_cyan_HC); break;
        case 10: testBlock = Block.getBlockFromName(ModObjects.candle_purple_HC); break;
        case 11: testBlock = Block.getBlockFromName(ModObjects.candle_blue_HC); break;
        case 12: testBlock = Block.getBlockFromName(ModObjects.candle_brown_HC); break;
        case 13: testBlock = Block.getBlockFromName(ModObjects.candle_green_HC); break;
        case 14: testBlock = Block.getBlockFromName(ModObjects.candle_red_HC); break;
        case 15: testBlock = Block.getBlockFromName(ModObjects.candle_black_HC); break;
        }
        if (testBlock != null) {return new BlockMetaPair(testBlock, 0);}
	    
	    // Unfortunately, Et Futurum fences can't support Thaumcraft candles at this time
		
		return new BlockMetaPair(Blocks.torch, 0);
	}
	
	public static Block getThaumcraftTallowCandle()
	{
		Block testBlock = null;
		
		testBlock = Block.getBlockFromName(ModObjects.tallowCandle_Thc);
		if (testBlock != null) {return testBlock;}
		
		return null;
	}
	
	
	// Cartography Table
	/**
	 * furnaceOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static Object[] chooseModCartographyTable(int woodMeta)
	{
		Block modblock=null;
		
		modblock = Block.getBlockFromName(ModObjects.cartographyTable_EFR);
		if (modblock != null) {return new Object[]{modblock, 0};}
		
		// Return crafting table by default
		return chooseModCraftingTable(woodMeta);
	}
	
	
	// Chain
	/*
	 * This takes in a lantern block (or null if not relevant),
	 * and returns null if given a lantern that can't hang from the selected chain.
	 */
	public static Object[] chooseModChainObject()
    {
	    return chooseModChainObject(null);
    }
	public static Object[] chooseModChainObject(Block lanternBlock)
	{
		String[] modprioritylist = GeneralConfig.modChain;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.chain_EFR);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_NETHERLICIOUS))
			{
				modblock = Block.getBlockFromName(ModObjects.chain_NL);
				if (lanternBlock != null && lanternBlock == Block.getBlockFromName(ModObjects.lanternEF)) {return null;} // Et Futurum Lanterns currently can only hang from EFR chains
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.chain_MMM);
				if (lanternBlock != null && lanternBlock == Block.getBlockFromName(ModObjects.lanternEF)) {return null;} // Et Futurum Lanterns currently can only hang from EFR chains
				if (modblock != null) {return new Object[]{modblock, 2};} // Iron
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GARDENSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.chain_GS);
				if (lanternBlock != null && lanternBlock == Block.getBlockFromName(ModObjects.lanternEF)) {return null;} // Et Futurum Lanterns currently can only hang from EFR chains
				if (modblock != null) {return new Object[]{modblock, 4};} // Light Wrought Iron
			}
		}
		return null;
	}
	
	
	// Cherry Bark
	public static Object[] chooseModCherryBarkBlock(boolean isStripped)
	{
		Block tryBark = Block.getBlockFromName(ModObjects.cherryBarkLogOrStrippedOrWood_EF);
		
		if (tryBark != null) {return new Object[]{tryBark, isStripped ? 3 : 1};}
		
		Object[] modobject = chooseModCherryLog(0, isStripped);
		Block modblock = (Block)modobject[0];
		int modmeta = (Integer)modobject[1];
		
		return new Object[]{modblock, modmeta+12};
	}
	// Cherry Bee Box
	public static Object[] chooseModCherryBeeBoxBlockObject()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCherryBeeBox_BoP);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryBeeBox_For);
//				if (modblock != null) {return new Object[]{modblock, 0};}
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryBeeBox_Nat);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
		}
		
		return chooseModBeeBoxBlockObject(CHERRY_DEFAULT_TO_META);
	}
    // Cherry Boat Itemstack
    public static ItemStack chooseModCherryBoatItemStack()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.cherryBoat_EF));
			}
			
			if (moditem != null) {return new ItemStack(moditem);}
		}
		
		return chooseModBoatItemStack(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Bookshelf
	public static Object[] chooseModCherryBookshelf()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryBookshelf_BoP);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_ETFUTURUM_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryBookshelf_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryBookshelf_EBXL);
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY_VIA_WOODSTUFF)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryBookshelf_For);
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryBookshelf_MM);
			}
			
			if (modblock!=null) {return new Object[]{modblock, 0};}
		}
		
		return chooseModBookshelf(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Button
	public static Block chooseModCherryButton()
	{

		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryButton_BoP);
			}
			else if (mod.toLowerCase().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryButton_EF); 
				
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryButton_EBXL);
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY_VIA_WOODSTUFF)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryButton_For);
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryButton_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryButton_Nat);
			}
			
			if (modblock != null) {return modblock;}
		}
		
		return chooseWoodenButton(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Chest
	public static Block chooseModCherryChest()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryChest_BoP);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_ETFUTURUM_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryChest_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryChest_EBXL);
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY_VIA_WOODSTUFF)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryChest_For);
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryChest_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryChest_Nat);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseModChest(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Crafting Table
	public static Object[] chooseModCherryCraftingTable()
	{
		Block modblock=null; int meta=0;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryCraftingTable_BoP);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_ETFUTURUM_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryCraftingTable_EF);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryCraftingTable_EBXL);
				meta = 0;
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY_VIA_WOODSTUFF)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryCraftingTable_For);
//				meta = 0;
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryCraftingTable_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryCraftingTable_Nat);
				meta = 1;
			}
			
			if (modblock!=null) {return new Object[]{modblock, meta};}
		}
		
		return chooseModCraftingTable(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Desk
	// See setModLecternBlock()
	// Cherry Door
	public static Block chooseModCherryDoor()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{

			if (mod.toLowerCase().trim().equals(DOM_DOORSOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryDoorBlock_DoP);
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryDoor_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryDoor_EBXL);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryDoorBlock_Nat);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseWoodenDoor(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Fence
	public static Object[] chooseModCherryFence()
	{
		Block modblock=null;
		int meta = 0;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFence_BoP);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCherryFence_EF);
				meta = 3;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFence_EBXL);
				meta = 8;
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryFence_For);
//				meta = 15;
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFence_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFence_Nat);
				meta = 1;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFence_Nat_via_WS);
				meta = 0;
			}
			
			if (modblock!=null) {return new Object[]{modblock, meta};}
		}
		
		return chooseModFence(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Fence Gate
	public static Block chooseModCherryFenceGate()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFenceGate_BoP);
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFenceGate_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFenceGate_EBXL);
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY_VIA_WOODSTUFF)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryFenceGate_For);
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFenceGate_Nat);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryFenceGate_MM);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseModFenceGate(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Jar
	public static Object[] chooseModCherryJarBlock()
	{
		Block modblock = Block.getBlockFromName(cherryJar_Ant);
		int meta = 1;
		
		if (modblock != null) {return new Object[]{modblock, meta};}
		
		return null;
	}
	// Cherry Ladder
	public static Block chooseModCherryLadderBlock()
	{
		return chooseModLadderBlock(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Leaves
	public static Object[] chooseModCherryLeaves()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;

		Block modblock=null;
		int meta=0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLeaves_BoP);
				meta = 1;
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLeaves_EF);
				meta = 1;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLeaves_EBXL);
				meta = 0;
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryLeaves_For);
//				meta = 0;
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLeaves_MM);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLeaves_Nat);
				meta = 0;
			}
			
			if (modblock != null) {return new Object[]{modblock, meta};}
		}
		
		return new Object[]{Blocks.leaves, CHERRY_DEFAULT_TO_META};
	}
	// Cherry Log
	public static Object[] chooseModCherryLog(int orientation, boolean isStripped)
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		Block modblock = null;
		int meta = 0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLog_BoP);
				meta = 1;
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryBarkLogOrStrippedOrWood_EF);
				meta = isStripped ? 2 : 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(isStripped ? ModObjects.cherryLogStripped_MM : ModObjects.cherryLog_MM);
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryLog_Nat);
				meta = 1;
			}
			
			if (modblock != null) {return new Object[]{modblock, meta + orientation};}
		}
		
		if (isStripped) {return chooseModStrippedLog(CHERRY_DEFAULT_TO_META, orientation);}
		
		return new Object[]{CHERRY_DEFAULT_TO_META > 3 ? Blocks.log2 : Blocks.log, CHERRY_DEFAULT_TO_META%4 + orientation};
	}
	// Cherry Plank
	public static Object[] chooseModCherryPlank()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.bambooCherryPlank_BoP);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPlank_EF);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPlank_EBXL);
				if (modblock != null) {return new Object[]{modblock, 8};}
			}
//			else if (mod.toLowerCase().trim().equals(MOD_KEY_FORESTRY)) // DEFINED VIA NBT
//			{
//				modblock = Block.getBlockFromName(ModObjects.cherryPlank_For);
//				if (modblock != null) {return new Object[]{modblock, 15};}
//			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPlank_MM);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPlank_Nat);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
		}
		
		return new Object[]{Blocks.planks, CHERRY_DEFAULT_TO_META};
	}
	// Cherry Pressure Plate
	public static Block chooseModCherryPressurePlate()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPressurePlate_BoP);
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPressurePlate_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPressurePlate_EBXL);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL_VIA_WOODSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPressurePlate_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryPressurePlate_Nat);
			}
			
			if (modblock!=null) {return modblock;}
		}
		
		return chooseModPressurePlate(CHERRY_DEFAULT_TO_META);
	}
	// Cherry Sapling
	public static ItemStack chooseModCherrySapling()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		Item moditem=null;
		int meta=0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.bambooCherrySapling_BoP));
				meta = 10;
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.cherrySapling_EF));
				meta = 1;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.cherrySapling_EBXL));
				meta = 4;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.cherrySapling_MM));
				meta = 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.cherrySapling_Nat));
				meta = 3;
			}
			
			if (moditem != null) {return new ItemStack(moditem, 1, meta);}
		}
		
		return null;
	}
	// Cherry Sign
	public static ItemStack chooseModCherrySignItem()
	{
		Item moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.cherrySignStandingAndItem_EF));
		
		if (moditem != null) {return new ItemStack(moditem);}
		
		return chooseModWoodenSignItem(CHERRY_DEFAULT_TO_META);
	}
	public static Block chooseModCherrySignBlock(boolean standing)
	{
		Block modblock = Block.getBlockFromName(standing? ModObjects.cherrySignStandingAndItem_EF : ModObjects.cherrySignWall_EF);
		
		if (modblock != null) {return modblock;}

		return chooseModWoodenSignBlock(CHERRY_DEFAULT_TO_META, standing);
	}
	// Cherry Slab
	public static Object[] chooseModCherrySlab(boolean isUpper)
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		Block modblock=null;
		int meta=0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.cherrySlab_BoP);
				meta = isUpper ? 9 : 1;
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherrySlab_EF);
				meta = isUpper ? 11 : 3;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherrySlab_EBXL);
				meta = isUpper ? 8 : 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherrySlab_MM);
				meta = isUpper ? 8 : 0;
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherrySlab_Nat);
				meta = isUpper ? 9 : 1;
			}
			
			if (modblock != null) {return new Object[]{modblock, meta};}
		}
		
		return new Object[]{Blocks.wooden_slab, CHERRY_DEFAULT_TO_META + (isUpper ? 8 : 0)};
	}
	// Cherry Stairs
	public static Block chooseModCherryStairs()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;

			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryStairs_BoP);
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryStairs_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryStairs_EBXL);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryStairs_MM);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryStairs_Nat);
			}
			
			if (modblock != null) {return modblock;}
		}
		
		return Blocks.oak_stairs;
	}
	// Cherry Table
	public static Object[][] chooseModCherryWoodenTable(int orientation, int horizIndex)
	{
		String[] modprioritylist = GeneralConfig.modWoodenTable;
		
		Block modblock = null;
		int meta=0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ANTIQUITIES))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryTable_Ant);
				meta = 1;
				if (modblock != null)
				{
					return new Object[][] {
							new Object[] {Blocks.air, 0},
							new Object[] {modblock, meta}
							};
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_BIBLIOWOODS))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryTable_BoP);
				meta = 1;
				if (modblock != null)
				{
					return new Object[][] {
							new Object[] {Blocks.air, 0},
							new Object[] {modblock, meta}
							};
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_BIBLIOWOODS))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryTable_EBXL);
				meta = 8;
				if (modblock != null)
				{
					return new Object[][] {
							new Object[] {Blocks.air, 0},
							new Object[] {modblock, meta}
							};
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA_VIA_BIBLIOWOODS))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryTable_Nat);
				meta = 10;
				if (modblock != null)
				{
					return new Object[][] {
							new Object[] {Blocks.air, 0},
							new Object[] {modblock, meta}
							};
				}
			}
		}
		
		// If all else fails, grab the vanilla version
		return chooseVanillaWoodenTable(CHERRY_DEFAULT_TO_META, orientation, horizIndex);
	}
	// Cherry Trapdoor
	public static Block chooseModCherryTrapdoor()
	{
		String[] modprioritylist = GeneralConfig.modCherryWood;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;

			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryTrapdoor_EF);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NATURA))
			{
				modblock = Block.getBlockFromName(ModObjects.cherryTrapdoor_Nat);
			}
			
			if (modblock != null) {return modblock;}
		}
		
		return ModObjects.chooseModWoodenTrapdoor(CHERRY_DEFAULT_TO_META);
	}
	
	
	// Chest
	public static Block chooseModChest(int woodMeta)
	{
		String[] modprioritylist = GeneralConfig.modChest;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.chestOakGS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.chestSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.chestBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.chestJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.chestAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.chestDarkOakGS); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.chestOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.chestSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.chestBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.chestJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.chestAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.chestDarkOakWS); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_RECHESTS))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.chestOakRC); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.chestSpruceRC); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.chestBirchRC); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.chestJungleRC); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.chestAcaciaRC); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.chestDarkOakRC); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_TROPICRAFT))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.chestOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.chestSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.chestBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.chestJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.chestAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.chestDarkOakWS); break;
				}
				if (modblock != null) {return modblock;}
			}
		}
		
		return Blocks.chest;
	}
	
	
	// Trapped Chest
	public static Block chooseModTrappedChest(int woodMeta)
	{
		Block modblock=null;
		
		switch (woodMeta)
		{
			case 0: modblock = Block.getBlockFromName(ModObjects.trappedChestOakRC); break;
			case 1: modblock = Block.getBlockFromName(ModObjects.trappedChestSpruceRC); break;
			case 2: modblock = Block.getBlockFromName(ModObjects.trappedChestBirchRC); break;
			case 3: modblock = Block.getBlockFromName(ModObjects.trappedChestJungleRC); break;
			case 4: modblock = Block.getBlockFromName(ModObjects.trappedChestAcaciaRC); break;
			case 5: modblock = Block.getBlockFromName(ModObjects.trappedChestDarkOakRC); break;
		}
		if (modblock != null) {return modblock;}
		
		return Blocks.trapped_chest;
	}
	
	
	// Composter
	public static Block chooseModComposterBlock()
	{
		String[] modprioritylist = GeneralConfig.modComposter;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.composter_EFR);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GARDENSTUFF))
			{
				modblock = Block.getBlockFromName(ModObjects.compostBin_GaC);
				if (modblock != null) {return modblock;}
			}
		}
		
		return null;
	}
	
	
	// Concrete
	public static Object[] chooseModConcrete(int meta)
	{
		String[] modprioritylist = GeneralConfig.modConcrete;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;

			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames) && GeneralConfig.addConcrete)
			{
				return new Object[]{ModBlocksVN.blockConcrete, new Integer(meta)};
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.concreteUTD);
				if (modblock != null) {return new Object[]{modblock, new Integer(meta)};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				// Try Et Futurum: Requiem entries
				modblock = Block.getBlockFromName(ModObjects.concrete_EFR);
				if (modblock != null) {return new Object[]{modblock, new Integer(meta)};}
				
				// Try original Et Futurum entries
				switch (meta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.concreteWhiteEF); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.concreteOrangeEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.concreteMagentaEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.concreteLightBlueEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.concreteYellowEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.concreteLimeEF); break;
					case 6: modblock = Block.getBlockFromName(ModObjects.concretePinkEF); break;
					case 7: modblock = Block.getBlockFromName(ModObjects.concreteGrayEF); break;
					case 8: modblock = Block.getBlockFromName(ModObjects.concreteLightGrayEF); break;
					case 9: modblock = Block.getBlockFromName(ModObjects.concreteCyanEF); break;
					case 10: modblock = Block.getBlockFromName(ModObjects.concretePurpleEF); break;
					case 11: modblock = Block.getBlockFromName(ModObjects.concreteBlueEF); break;
					case 12: modblock = Block.getBlockFromName(ModObjects.concreteBrownEF); break;
					case 13: modblock = Block.getBlockFromName(ModObjects.concreteGreenEF); break;
					case 14: modblock = Block.getBlockFromName(ModObjects.concreteRedEF); break;
					case 15: modblock = Block.getBlockFromName(ModObjects.concreteBlackEF); break;
				}
				if (modblock != null) {return new Object[]{modblock, new Integer(0)};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.concrete_MM);
				if (modblock != null) {return new Object[]{modblock, new Integer(meta)};}
			}
		}
		return null;
	}
	
	
	// Coral
	public static Object[] chooseGreenCoralOrPottedCactus()
	{
		return new Object[]{Blocks.flower_pot, 9};
	}
	
	
	// Crafting Table
	public static Object[] chooseModCraftingTable(int woodMeta)
	{
		String[] modprioritylist = GeneralConfig.modCraftingTable;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.craftingTableOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.craftingTableSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.craftingTableBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.craftingTableJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.craftingTableAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.craftingTableDarkOakWS); break;
				}
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_CEMENT))
			{
				if (woodMeta >= 1 && woodMeta <= 5)
				{
					modblock = Block.getBlockFromName(ModObjects.craftingTableWoodCem);
				}
				if (modblock != null) {return new Object[]{modblock, woodMeta-1};}
			}
		}
		
		return new Object[]{Blocks.crafting_table, 0};
	}
	
	
	// Diorite
	public static Object[] chooseModDioriteObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteC2);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneUTD);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneEF);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneGS);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneBo);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
		}
		return null;
	}
	public static Object[] chooseModPolishedDioriteObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteC2);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneUTD);
				if (modblock != null) {return new Object[]{modblock, 4};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneEF);
				if (modblock != null) {return new Object[]{modblock, 4};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneGS);
				if (modblock != null) {return new Object[]{modblock, 4};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneBo);
				if (modblock != null) {return new Object[]{modblock, 6};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 4};}
			}
		}
		return null;
	}
	
	public static ItemStack chooseModDioriteItem()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.dioriteC2));
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneUTD));
				if (moditem != null) {return new ItemStack(moditem, 1, 3);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneEF));
				if (moditem != null) {return new ItemStack(moditem, 1, 3);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneGS));
				if (moditem != null) {return new ItemStack(moditem, 1, 3);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneBo));
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.rock_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 5);}
			}
		}
		return null;
	}
	
	public static ItemStack chooseModPolishedDioriteItem()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.dioriteC2));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneUTD));
				if (moditem != null) {return new ItemStack(moditem, 1, 4);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneEF));
				if (moditem != null) {return new ItemStack(moditem, 1, 4);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneGS));
				if (moditem != null) {return new ItemStack(moditem, 1, 4);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneBo));
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.rock_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
		}
		return null;
	}
	/**
	 * Select a diorite slab block from a mod; returns null otherwise
	 */
	public static Object[] chooseModDioriteSlabBlock(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneSlab2EF);
				if (modblock != null) {return new Object[]{modblock, upper ? 10:2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteSlabUTD);
				if (modblock != null) {return new Object[]{modblock, upper ? 8:0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteSlabBo);
				if (modblock != null) {return new Object[]{modblock, upper ? 8:0};}
			}
		}
		return null;
	}
	public static Object[] chooseModPolishedDioriteSlabBlock(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneSlab2EF);
				if (modblock != null) {return new Object[]{modblock, upper ? 11:3};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedDioriteSlabUTD);
				if (modblock != null) {return new Object[]{modblock, upper ? 8:0};}
			}
		}
		return null;
	}
	/**
	 * Select a diorite stairs block from a mod; returns null otherwise
	 */
	public static Block chooseModDioriteStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteStairsUTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteStairsBo);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	public static Block chooseModPolishedDioriteStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedDioriteStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedDioriteStairsUTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	
	/**
	 * Select a diorite wall from a mod; returns null otherwise
	 */
	public static Object[] chooseModDioriteWallObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bountifulWallEF);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.dioriteWallUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.bountifulWallBo);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
		}
		return null;
	}
	
	
	// Dye
	public static ItemStack chooseModBlueDye()
	{
		String[] modprioritylist = GeneralConfig.modDye;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.miscBOP);
				if (moditem != null) {return new ItemStack(moditem, 1, 5);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MARICULTURE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.materialsMC);
				if (moditem != null) {return new ItemStack(moditem, 1, 28);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dyeUTD);
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dye_EFR);
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
		}
		return null;
	}
	public static ItemStack chooseModBlackDye()
	{
		String[] modprioritylist = GeneralConfig.modDye;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.miscBOP);
				if (moditem != null) {return new ItemStack(moditem, 1, 9);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dyeUTD);
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dye_EFR);
				if (moditem != null) {return new ItemStack(moditem, 1, 3);}
			}
		}
		return null;
	}
	public static ItemStack chooseModBrownDye()
	{
		String[] modprioritylist = GeneralConfig.modDye;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.miscBOP);
				if (moditem != null) {return new ItemStack(moditem, 1, 6);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MARICULTURE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.materialsMC);
				if (moditem != null) {return new ItemStack(moditem, 1, 32);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dyeUTD);
				if (moditem != null) {return new ItemStack(moditem, 1, 3);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dye_EFR);
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
		}
		return null;
	}
	public static ItemStack chooseModWhiteDye()
	{
		String[] modprioritylist = GeneralConfig.modDye;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.miscBOP);
				if (moditem != null) {return new ItemStack(moditem, 1, 8);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MARICULTURE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.materialsMC);
				if (moditem != null) {return new ItemStack(moditem, 1, 27);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dyeUTD);
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.dye_EFR);
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
		}
		return null;
	}
	
	// Fence
	public static Object[] chooseModFence(int woodMeta)
	{
		String[] modprioritylist = GeneralConfig.modFence;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceDarkOakUTD); break;
				}
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.fenceOakEF); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceSpruceEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceBirchEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceJungleEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceAcaciaEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceDarkOakEF); break;
				}
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.fenceOakGS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceDarkOakGS); break;
				}
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.fenceOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceDarkOakWS); break;
				}
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceSpruceMM); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceBirchMM); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceJungleMM); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceAcaciaMM); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceDarkOakMM); break;
				}
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		
		return new Object[] {Blocks.fence, 0};
	}
	
	
	// Fence Gate
	public static Block chooseModFenceGate(int woodMeta)
	{
		String[] modprioritylist = GeneralConfig.modFenceGate;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceGateSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceGateBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceGateJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceGateAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceGateDarkOakUTD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceGateSpruceEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceGateBirchEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceGateJungleEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceGateAcaciaEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceGateDarkOakEF); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.fenceGateOakGS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceGateSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceGateBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceGateJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceGateAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceGateDarkOakGS); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_MALISISDOORS))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceGateSpruceMD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceGateBirchMD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceGateJungleMD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceGateAcaciaMD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceGateDarkOakMD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceGateSpruceMM); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceGateBirchMM); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceGateJungleMM); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceGateAcaciaMM); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceGateDarkOakMM); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.fenceGateOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.fenceGateSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.fenceGateBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.fenceGateJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.fenceGateAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.fenceGateDarkOakWS); break;
				}
				if (modblock != null) {return modblock;}
			}
		}
		// If all else fails, grab the vanilla version
		return Blocks.fence_gate;
	}
	
	
	// Fence with Rope
	public static Block chooseGrowthcraftFenceWithRope(int woodMeta)
	{
		Block tryBlock = null;
		
		switch (woodMeta)
		{
		case 0: tryBlock = Block.getBlockFromName(fenceWithRope_Grc); break;
		case 1: tryBlock = Block.getBlockFromName(fenceWithRopeSpruce_Grc); break;
		case 2: tryBlock = Block.getBlockFromName(fenceWithRopeBirch_Grc); break;
		case 3: tryBlock = Block.getBlockFromName(fenceWithRopeJungle_Grc); break;
		case 4: tryBlock = Block.getBlockFromName(fenceWithRopeAcacia_Grc); break;
		case 5: tryBlock = Block.getBlockFromName(fenceWithRopeDarkOak_Grc); break;
		}
		
		return tryBlock;
	}
	
	
	// Fletching Table
	public static Object[] chooseModFletchingTable(int woodMeta)
	{
		Block modblock=null;
		
		modblock = Block.getBlockFromName(ModObjects.fletchingTable_EFR);
		if (modblock != null) {return new Object[]{modblock, 0};}
		
		// Return crafting table by default
		return chooseModCraftingTable(woodMeta);
	}
	
	
	// Flowers
	public static Object[] chooseModCornflower()
	{
		String[] modprioritylist = GeneralConfig.modFlower;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.flowerCornflowerEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.flowerUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		return null;
	}
	
	public static Object[] chooseModLilyOfTheValley()
	{
		String[] modprioritylist = GeneralConfig.modFlower;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.flowerLilyOfTheValleyEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.flowerUTD);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
		}
		return null;
	}
	
	
	// Glazed Terracotta
	public static Object[] chooseModGlazedTerracotta(int colorMeta, int orientationMeta)
	{
		String[] modprioritylist = GeneralConfig.modGlazedTerracotta;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;

			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames) && GeneralConfig.addConcrete)
			{
				switch (colorMeta/4)
				{
					case 0: modblock = ModBlocksVN.glazedTerracotta; break;
					case 1: modblock = ModBlocksVN.glazedTerracotta2; break;
					case 2: modblock = ModBlocksVN.glazedTerracotta3; break;
					case 3: modblock = ModBlocksVN.glazedTerracotta4; break;
				}
				
				// The Village Names schematic is:
				// blockType = colorMeta/4 (as seen above)
				// color metas increment by 1, but cycle every 4
				// Rotations increment by 4
				
				// Thus:
				int convolvedMeta = colorMeta%4 + 4*orientationMeta;
				
				if (modblock != null) {return new Object[]{modblock, new Integer(convolvedMeta)};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				// Try original Et Futurum entries
				switch (colorMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaWhiteEF); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaOrangeEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaMagentaEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaLightBlueEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaYellowEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaLimeEF); break;
					case 6: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaPinkEF); break;
					case 7: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaGrayEF); break;
					case 8: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaLightGrayEF); break;
					case 9: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaCyanEF); break;
					case 10: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaPurpleEF); break;
					case 11: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaBlueEF); break;
					case 12: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaBrownEF); break;
					case 13: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaGreenEF); break;
					case 14: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaRedEF); break;
					case 15: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaBlackEF); break;
				}
				if (modblock != null) {return new Object[]{modblock, new Integer(orientationMeta)};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				switch (colorMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaWhiteUTD); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaOrangeUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaMagentaUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaLightBlueUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaYellowUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaLimeUTD); break;
					case 6: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaPinkUTD); break;
					case 7: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaGrayUTD); break;
					case 8: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaLightGrayUTD); break;
					case 9: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaCyanUTD); break;
					case 10: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaPurpleUTD); break;
					case 11: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaBlueUTD); break;
					case 12: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaBrownUTD); break;
					case 13: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaGreenUTD); break;
					case 14: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaRedUTD); break;
					case 15: modblock = Block.getBlockFromName(ModObjects.glazedTerracottaBlackUTD); break;
				}
				if (modblock != null) {return new Object[]{modblock, new Integer(orientationMeta)};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.glazedTerracotta_MM);
				if (modblock != null) {return new Object[]{modblock, new Integer(colorMeta)};}
			}
		}
		return null;
	}
	
	
	// Granite
	public static Object[] chooseModGraniteObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteC2);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				modblock = Block.getBlockFromName(ModObjects.stoneUTD);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				modblock = Block.getBlockFromName(ModObjects.stoneEF);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				modblock = Block.getBlockFromName(ModObjects.stoneGS);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				modblock = Block.getBlockFromName(ModObjects.stoneBo);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
		}
		return null;
	}
	public static Object[] chooseModPolishedGraniteBlockObject()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteC2);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneUTD);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneEF);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneGS);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneBo);
				if (modblock != null) {return new Object[]{modblock, 7};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
		}
		return null;
	}
	public static ItemStack chooseModGraniteItem()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.graniteC2));
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneUTD));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneEF));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneGS));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneBo));
				if (moditem != null) {return new ItemStack(moditem, 1, 3);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.rock_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
		}
		return null;
	}
	
	public static ItemStack chooseModPolishedGraniteItem()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.graniteC2));
				if (moditem != null) {return new ItemStack(moditem, 1, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneUTD));
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneEF));
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneGS));
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.stoneBo));
				if (moditem != null) {return new ItemStack(moditem, 1, 7);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.rock_MM));
				if (moditem != null) {return new ItemStack(moditem, 1, 2);}
			}
		}
		return null;
	}
	/**
	 * Select a granite slab block from a mod; returns null otherwise
	 */
	public static Block chooseModGraniteSlabBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteSlabUTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteSlabBo);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	/**
	 * Select a granite stairs block from a mod; returns null otherwise
	 */
	public static Block chooseModGraniteStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteStairsUTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteStairsBo);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	public static Block chooseModPolishedGraniteStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedGraniteStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.polishedGraniteStairsUTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	/**
	 * Select a granite wall from a mod; returns null otherwise
	 */
	public static Object[] chooseModGraniteWallBlock()
	{
		String[] modprioritylist = GeneralConfig.modBountifulStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.bountifulWallEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.graniteWallUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.bountifulWallBo);
				if (modblock != null) {return new Object[]{modblock, 3};}
			}
		}
		return null;
	}
	
	
	
	// Selects a modded Grass Path block if able; returns Gravel otherwise.
	public static Block chooseModPathBlock()
	{
		String[] modprioritylist = GeneralConfig.modGrassPath;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.grassPathUTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.grassPathEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GREGTECH))
			{
				modblock = Block.getBlockFromName(ModObjects.grassPathGTNH);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.grassPath_MM);
				if (modblock != null) {return modblock;}
			}
		}
		return Blocks.gravel;
	}
	
	
	// Grindstone
	public static Object[] chooseModGrindstone(int orientation, int horizIndex, boolean isHanging)
	{
		Block modblock = VillageGeneratorConfigHandler.replaceAnvils ? Blocks.double_stone_slab : Blocks.anvil;
		int meta = VillageGeneratorConfigHandler.replaceAnvils ? 0 : StructureVillageVN.chooseAnvilMeta(orientation, horizIndex);
		
		return new Object[]{modblock, meta};
	}
	
	
	/**
	 * Selects and returns an data type containing one full block, one stair block, and two block-meta pairs
	 * which will be used to create roofs for Grove-style buildings.
	 * All four outputs will of the same style (mod).
	 * Failing that, they default to Nether Brick.
	 */
	public static FunctionsVN.GroveRoofSet chooseGroveRoofBlockSet()
	{
		Block groveRoofBlock;
    	Block groveRoofStairsBlock;
    	Block groveRoofSlabBlock;
    	
		String[] modprioritylist = new String[] {DOM_RUSTIC}; // TODO - in case other mods supply roof tiles
		
		for (String mod : modprioritylist)
		{
			// Reset to null so that you don't hold develop a mixed set
			groveRoofBlock=null;
	    	groveRoofStairsBlock=null;
	    	groveRoofSlabBlock=null;
	    	
			if (mod.toLowerCase().trim().equals(DOM_RUSTIC))
			{
				// Full block
				groveRoofBlock = Block.getBlockFromName(ModObjects.slateRoofBlock_Rus);
				if (groveRoofBlock==null) {continue;}
				// Stair 
				groveRoofStairsBlock = Block.getBlockFromName(ModObjects.slateRoofStairs_Rus);
				if (groveRoofStairsBlock==null) {continue;}
				// Slab
				groveRoofSlabBlock = Block.getBlockFromName(ModObjects.slateRoofSlab_Rus);
				if (groveRoofSlabBlock==null) {continue;}
			}
			
			// Getting to this point without continuing means you've got a full set
			if (groveRoofBlock != null && groveRoofStairsBlock != null && groveRoofSlabBlock != null)
			{
				return new FunctionsVN.GroveRoofSet(
						new FunctionsVN.BlockMetaPair(groveRoofBlock, 0),
						groveRoofStairsBlock,
						new FunctionsVN.BlockMetaPair(groveRoofSlabBlock, 1),
						new FunctionsVN.BlockMetaPair(groveRoofSlabBlock, 0)
					);
			}
		}
		
		// Default to Nether Brick
		return new FunctionsVN.GroveRoofSet(
				new FunctionsVN.BlockMetaPair(Blocks.nether_brick, 0),
				Blocks.nether_brick_stairs,
				new FunctionsVN.BlockMetaPair(Blocks.stone_slab, 14),
				new FunctionsVN.BlockMetaPair(Blocks.stone_slab, 6)
			);
	}
	
	
	// Iron Nugget
	public static ItemStack chooseModIronNugget()
	{
		String[] modprioritylist = GeneralConfig.modIronNugget;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.ironNuggetEF);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.ironNuggetUTD);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_TINKERSCONSTRUCT))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.materialsTC);
				if (moditem != null) {return new ItemStack(moditem, 1, 19);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_THAUMCRAFT))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.ItemNugget_Thc);
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_THERMALFOUNDATION))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.materialsTF);
				if (moditem != null) {return new ItemStack(moditem, 1, 8);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_RAILCRAFT))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.nuggetRC);
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MARICULTURE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.materialsMC);
				if (moditem != null) {return new ItemStack(moditem, 1, 33);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_NETHERLICIOUS))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.nuggetNL);
				if (moditem != null) {return new ItemStack(moditem, 1, 0);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_GANYSNETHER))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.nuggetGN);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.ironNugget_MM);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_IMMERSIVEENGINEERING))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.metalIE);
				if (moditem != null) {return new ItemStack(moditem, 1, 21);}
			}
			
		}
		return null;
	}
	
	
	// Iron Trapdoor
	public static Block chooseModIronTrapdoorBlock()
	{
		String[] modprioritylist = GeneralConfig.modIronTrapdoor;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.ironTrapdoor_EF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.ironTrapdoor_GS);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.ironTrapdoor_UTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	
	
	// Jar
	public static Object[] chooseModJarBlock(int woodMeta)
	{
		Block modblock = null;
		int meta = 0;
		
		if (woodMeta == 9) // Bamboo
		{
			woodMeta = BAMBOO_DEFAULT_TO_META;
		}
		else if (woodMeta == 10) // Cherry
		{
			return chooseModCherryJarBlock();
		}
		if (woodMeta <= 5) // Vanilla wood
		{
			modblock = Block.getBlockFromName(jar_Ant);
			meta = woodMeta;
		}
		
		if (modblock != null) {return new Object[]{modblock, meta};}
		
		return null;
	}
	
	
	// Lantern
    public static Object[] chooseModLanternBlock(boolean isHanging)
    {
    	String[] modprioritylist = GeneralConfig.modLantern;
    	
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				Block tryLantern = Block.getBlockFromName(ModObjects.lanternUTD);
		    	if (tryLantern!=null) {return new Object[]{tryLantern, isHanging? 1:0};} // 1 is hanging, 0 is sitting
			}
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				Block tryLantern = Block.getBlockFromName(ModObjects.lanternEF);
		    	if (tryLantern!=null) {return new Object[]{tryLantern, isHanging? 1:0};} // 1 is hanging, 0 is sitting
			}
			if (mod.toLowerCase().trim().equals(DOM_NETHERLICIOUS))
			{
				Block tryLantern = Block.getBlockFromName(ModObjects.lanternNL);
		    	if (tryLantern!=null) {return new Object[]{tryLantern, isHanging? 1:0};} // 1 is hanging, 0 is sitting
			}
			if (mod.toLowerCase().trim().equals(MOD_KEY_ENVIROMINE))
			{
				Block tryLantern = Block.getBlockFromName(ModObjects.davyLampEM);
		    	if (tryLantern!=null) {return new Object[]{tryLantern, 1};} // 1 is lit
			}
			if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL) && !isHanging) // No hanging version exists
			{
				Block tryLantern = Block.getBlockFromName(isHanging ? ModObjects.ironLantern_hanging_MM :ModObjects.ironLantern_sitting_MM);
		    	if (tryLantern!=null) {return new Object[]{tryLantern, 2};} // 2 is sitting and iron
			}
		}
		
    	// None are found, so return ordinary glowstone
    	return new Object[]{isHanging ? Blocks.glowstone : Blocks.torch, 0};
    }
	public static ItemStack chooseModLanternItem()
	{
		String[] modprioritylist = GeneralConfig.modLantern;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.lanternUTD));
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BIBLIOCRAFT))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.davyLampEM));
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.ironLantern_sitting_MM));
				if (moditem != null) {return new ItemStack(moditem, 2);} // 2 is iron
			}
		}
		return null;
	}
	
	
	// Lectern
	
	// Array of meta values for furnaces indexed by [orientation][horizIndex]
	// 1: north-facing
	// 2: east-facing
	// 3: south-facing
	// 0: west-facing
	/**
	 * orientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static int chooseBibliocraftDeskMeta(int orientation, int horizIndex)
	{
		return (StructureVillageVN.ANVIL_META_ARRAY[orientation][horizIndex]+2)%4;
	}
	
	
	// Lectern
	// Carpet color only applies to Bibliocraft writing desks. Set to -1 for no carpet.
	public static void setModLecternBlock(World world, int x, int y, int z, int orientation, int horizIndex, int woodMeta, int carpetColor)
	{
		String[] modprioritylist = GeneralConfig.modLectern;

		Block modblock=null; int metaOut=0;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(MOD_KEY_BIBLIOCRAFT))
			{
				if (woodMeta <= 5) // Vanilla woods
				{
					modblock = Block.getBlockFromName(ModObjects.deskBC);
					metaOut = woodMeta;
				}
				else if (woodMeta == 9) // Bamboo
				{
					modblock = Block.getBlockFromName(ModObjects.deskBC);
					metaOut = BAMBOO_DEFAULT_TO_META;
				}				
				else if (woodMeta == 10) // Cherry
				{
					String[] modprioritylistCherry = GeneralConfig.modCherryWood;
					
					for (String modCherry : modprioritylistCherry)
					{
						if (modCherry.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY_VIA_BIBLIOWOODS))
						{
							modblock = Block.getBlockFromName(ModObjects.cherryDesk_BoP);
							metaOut = 1;
						}
						else if (modCherry.toLowerCase().trim().equals(MOD_KEY_EXTRABIOMESXL_VIA_BIBLIOWOODS))
						{
							modblock = Block.getBlockFromName(ModObjects.cherryDesk_EBXL);
							metaOut = 8;
						}
//						else if (modCherry.toLowerCase().trim().equals(MOD_KEY_FORESTRY_VIA_BIBLIOWOODS)) // DEFINED VIA NBT
//						{
//							modblock = Block.getBlockFromName(ModObjects.cherryDesk_For);
//							metaOut = 3;
//						}
						else if (modCherry.toLowerCase().trim().equals(MOD_KEY_NATURA_VIA_BIBLIOWOODS))
						{
							modblock = Block.getBlockFromName(ModObjects.cherryDesk_Nat);
							metaOut = 10;
						}
						
						if (modblock!=null) {break;}
					}
					
					if (modblock == null)
					{
						modblock = Block.getBlockFromName(ModObjects.deskBC);
						metaOut = CHERRY_DEFAULT_TO_META;
					}
				}				
				
				if (modblock != null)
				{
					world.setBlock(x, y, z, modblock, 0, 2);
					
					world.setBlockMetadataWithNotify(x, y, z, metaOut, 2);
					
					// Set the tile entity so that you can assign the orientation via NBT 
					NBTTagCompound nbtCompound = new NBTTagCompound();
		        	TileEntity tileentity = world.getTileEntity(x, y, z);
		        	tileentity.writeToNBT(nbtCompound);
		        	nbtCompound.setInteger("deskAngle", chooseBibliocraftDeskMeta(orientation, horizIndex));
		        	
		        	// Add carpet
		        	if (carpetColor!=-1)
		        	{
		        		// Add carpet as an inventory item
		        		NBTTagCompound deskinvo = new NBTTagCompound();
		        		deskinvo.setByte("Count", (byte)1);
		        		deskinvo.setByte("Slot", (byte)9);
		        		deskinvo.setShort("Damage", (short)carpetColor);
		        		deskinvo.setShort(Reference.KEY_id, (short)171);
		        		NBTTagList taglist = new NBTTagList();
		        		taglist.appendTag(deskinvo);
		        		nbtCompound.setTag("Inventory", taglist);
		        		
		        		// Turn on flags to display the carpet
		        		nbtCompound.setInteger("carpetColor", carpetColor);
		        		nbtCompound.setByte("hasCarpet", (byte)1);
		        	}
		        	
		        	tileentity.readFromNBT(nbtCompound);
		        	world.setTileEntity(x, y, z, tileentity);
		        	
		        	return;
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.lectern_MM);
				
				if (modblock != null)
				{
					world.setBlock(x, y, z, modblock, StructureVillageVN.chooseMMLecternMeta(orientation, horizIndex), 2);
					
		        	return;
				}
			}
		}
		
		// If lectern fails, substitute a bookshelf
		Object modobject[] = ModObjects.chooseModBookshelf(woodMeta);
		modblock=(Block)modobject[0]; metaOut=(Integer)modobject[1];
		
		world.setBlock(x, y, z, modblock, metaOut, 2);
	}
	
	
	// Loom
	public static Object[] chooseModLoom(int orientation, int horizIndex, int woodMeta)
	{
		Block modblock = null;
		
		modblock = Block.getBlockFromName(ModObjects.loom_EFR);
		if (modblock != null) {return new Object[]{modblock, StructureVillageVN.chooseStonecutterMeta(orientation, horizIndex)};}
		
		return chooseModCraftingTable(woodMeta);
	}
	
	
	// Ladder
	/**
	 * Tries to convert to different wood ladder types.
	 * On a failure, return default vanilla ladder.
	 */
	public static Block chooseModLadderBlock(int woodMeta)
	{
		Block modblock=null;
		
		switch (woodMeta)
		{
		case 0: modblock = Blocks.ladder; break;
		case 1: modblock = Block.getBlockFromName(ModObjects.ladderSpruceGS); break;
		case 2: modblock = Block.getBlockFromName(ModObjects.ladderBirchGS); break;
		case 3: modblock = Block.getBlockFromName(ModObjects.ladderJungleGS); break;
		case 4: modblock = Block.getBlockFromName(ModObjects.ladderAcaciaGS); break;
		case 5: modblock = Block.getBlockFromName(ModObjects.ladderDarkOakGS); break;
		}
		if (modblock != null) {return modblock;}
		else {return Blocks.ladder;}
	}
	
	
	// Mossy
	public static Block chooseModMossyCobblestoneStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modMossyStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.mossyCobblestoneStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.mossyCobblestoneStairsUTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	public static Block chooseModMossyStoneBrickStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modMossyStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.mossyStoneBrickStairsEF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.mossyStoneBrickStairsUTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	public static Object[] chooseModMossyCobblestoneSlabBlock(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modMossyStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneSlabEF);
				if (modblock != null) {return new Object[]{modblock, upper? 9:1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.mossyCobblestoneSlabUTD);
				if (modblock != null) {return new Object[]{modblock, upper? 8:0};}
			}
		}
		return null;
	}
	public static Object[] chooseModMossyStoneBrickSlabBlockObject(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modMossyStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneSlabEF);
				if (modblock != null) {return new Object[]{modblock, upper? 10:2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.mossyStoneBrickSlabUTD);
				if (modblock != null) {return new Object[]{modblock, upper? 8:0};}
			}
		}
		return null;
	}
	public static Object[] chooseModMossyStoneBrickWallBlock()
	{
		String[] modprioritylist = GeneralConfig.modMossyStone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneWallEF);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.mossystonebrickWallUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		
		return null;
	}
	
	
	// Polished Blackstone Button
	public static Block chooseModPolishedBlackstoneButton()
	{
		Block modblock=null;
		
		modblock = Block.getBlockFromName(ModObjects.polishedBlackstoneButton_NL);
		if (modblock != null) {return modblock;}
		
		return null;
	}
	
	
	// Prismarine
	public static Object[] chooseModPrismarineBlockObject()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_VN);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_Bo);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_EF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_UTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 8};}
			}
		}
		return null;
	}
	// Prismarine Bricks
	public static Object[] chooseModPrismarineBricksObject()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_VN);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_Bo);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_EF);
				if (modblock != null) {return new Object[]{modblock, 1};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineBricks_UTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 9};}
			}
		}
		return null;
	}
	// Dark Prismarine
	public static Object[] chooseModDarkPrismarineObject()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_VN);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_Bo);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarine_EF);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.darkPrismarine_UTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 10};}
			}
		}
		return null;
	}
	public static Block chooseModPrismarineStairsBlock()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineStairs_Bo);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineStairs_EF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineStairs_UTD);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	// Prismarine Slab
	public static Object[] chooseModPrismarineSlab(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineSlab_Bo);
				if (modblock != null) {return new Object[]{modblock, upper?8:0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineSlab_EF);
				if (modblock != null) {return new Object[]{modblock, upper?8:0};}
			}
		}
		
		return null;
	}
	// Prismarine wall
	public static Block chooseModPrismarineWallBlock()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineWall_Bo);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineWall_EF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.prismarineWall_UTD);
				if (modblock != null) {return modblock;}
			}
		}
		
		return null;
	}
	
	
	// Prismarine Shard
	public static ItemStack chooseModPrismarineShardItemStack()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.prismarineShard_VN);
				if (moditem != null) {return new ItemStack(moditem);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.manaResource_Bo);
				if (moditem != null) {return new ItemStack(moditem, 1, 10);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.prismarineShard_EF);
				if (moditem != null) {return new ItemStack(moditem);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.prismarineShard_UTD);
				if (moditem != null) {return new ItemStack(moditem);}
			}
		}
		return null;
	}
	
	
	// Prismarine Crystals
	public static ItemStack chooseModPrismarineCrystalsItemStack()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.prismarineCrystal_VN);
				if (moditem != null) {return new ItemStack(moditem);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.prismarineCrystal_EF);
				if (moditem != null) {return new ItemStack(moditem);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.prismarineCrystal_UTD);
				if (moditem != null) {return new ItemStack(moditem);}
			}
		}
		return null;
	}
	
	
	// Sea Lantern
	public static Block chooseModSeaLanternBlock()
	{
		String[] modprioritylist = GeneralConfig.modPrismarine;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				modblock = Block.getBlockFromName(ModObjects.seaLantern_VN);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BOTANIA))
			{
				modblock = Block.getBlockFromName(ModObjects.seaLantern_Bo);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.seaLantern_EF);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.seaLantern_UTD);
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.seaLantern_MM);
				if (modblock != null) {return modblock;}
			}
		}
		return null;
	}
	
	
	// Sponge
	public static Object[] chooseModSpongeBlockObject(boolean isWet)
	{
		String[] modprioritylist = GeneralConfig.modSponge;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(Reference.KEY_villagenames))
			{
				modblock = Block.getBlockFromName(ModObjects.sponge_VN);
				if (modblock != null) {return new Object[]{modblock, isWet?1:0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.sponge_EF);
				if (modblock != null) {return new Object[]{modblock, isWet?1:0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.sponge_UTD);
				if (modblock != null) {return new Object[]{modblock, isWet?1:0};}
			}
		}
		return null;
	}
	
	// Sign
	public static ItemStack chooseModWoodenSignItem(int woodMeta)
	{
		Item moditem=null;
		
		String[] modprioritylist = GeneralConfig.modSign;
		
		for (String mod : modprioritylist)
		{
			moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 1: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signSpruceItem_EF)); break;
					case 2: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signBirchItem_EF)); break;
					case 3: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signJungleItem_EF)); break;
					case 4: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signAcaciaItem_EF)); break;
					case 5: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signDarkOakItem_EF)); break;
				}
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 1: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signSpruce_GS)); break;
					case 2: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signBirch_GS)); break;
					case 3: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signJungle_GS)); break;
					case 4: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signAcacia_GS)); break;
					case 5: moditem = Item.getItemFromBlock(Block.getBlockFromName(ModObjects.signDarkOak_GS)); break;
				}
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
		}
		
		// If all else fails, grab the vanilla version
		return new ItemStack(Items.sign, 1);
	}
	public static Block chooseModWoodenSignBlock(int woodMeta, boolean standing)
	{
		if (woodMeta==0) {return standing? Blocks.standing_sign : Blocks.wall_sign;} // Oak is just vanilla default
		
		Block modblock=null;
		
		switch (woodMeta)
		{
			case 1: modblock = Block.getBlockFromName(standing? ModObjects.standingSignSpruceBlock_EF : ModObjects.wallSignSpruceBlock_EF); break;
			case 2: modblock = Block.getBlockFromName(standing? ModObjects.standingSignBirchBlock_EF : ModObjects.wallSignBirchBlock_EF); break;
			case 3: modblock = Block.getBlockFromName(standing? ModObjects.standingSignJungleBlock_EF : ModObjects.wallSignJungleBlock_EF); break;
			case 4: modblock = Block.getBlockFromName(standing? ModObjects.standingSignAcaciaBlock_EF : ModObjects.wallSignAcaciaBlock_EF); break;
			case 5: modblock = Block.getBlockFromName(standing? ModObjects.standingSignDarkOakBlock_EF : ModObjects.wallSignDarkOakBlock_EF); break;
			
			// Gany's Surface uniquely uses boolean tile.isStanding in its tileentity which does not have a vanilla parallel.
			// GS standing signs won't work.
/*			case 1: modblock = Block.getBlockFromName(ModObjects.signSpruceGS); break;
			case 2: modblock = Block.getBlockFromName(ModObjects.signBirchGS); break;
			case 3: modblock = Block.getBlockFromName(ModObjects.signJungleGS); break;
			case 4: modblock = Block.getBlockFromName(ModObjects.signAcaciaGS); break;
			case 5: modblock = Block.getBlockFromName(ModObjects.signDarkOakGS); break;*/
		}
		if (modblock != null) {return modblock;}
		
		// If all else fails, grab the vanilla version
		return standing? Blocks.standing_sign : Blocks.wall_sign;
	}
		
	
	// Smithing Table
	public static Object[] chooseModSmithingTable(int woodMeta)
	{
		String[] modprioritylist = GeneralConfig.modSmithingTable;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.smithingTable_EFR);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.smithingTable_MM);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_NETHERITEPLUS))
			{
				modblock = Block.getBlockFromName(ModObjects.smithingTable_NP);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_SMITHINGINTHE90S))
			{
				modblock = Block.getBlockFromName(ModObjects.smithingTable_Sit90s);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		
		// Return crafting table by default
		return chooseModCraftingTable(woodMeta);
	}
	
	
	// Smoker
	/**
	 * furnaceOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static Object[] chooseModSmokerBlock(int furnaceOrientation, int horizIndex)
	{
		int meta = StructureVillageVN.chooseFurnaceMeta(furnaceOrientation, horizIndex);
		
		Block modblock = Block.getBlockFromName(smoker_EF);
		if (modblock == null) {modblock = Blocks.furnace;}
		
		return new Object[]{modblock, meta};
	}
	
	
	// Red Sandstone
	public static Block chooseModRedSandstone()
	{
		String[] modprioritylist = GeneralConfig.modRedSandstone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneUTD);
				if (modblock != null) {return modblock;}
			}
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneEF);
				if (modblock != null) {return modblock;}
			}
			if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneGS);
				if (modblock != null) {return modblock;}
			}
		}
		
		return null;
	}
	
	
	// Red Sandstone Slab
	public static Object[] chooseModRedSandstoneSlab(boolean upper)
	{
		String[] modprioritylist = GeneralConfig.modRedSandstone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneSlabUTD);
				if (modblock != null) {return new Object[]{modblock, upper?8:0};}
			}
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneSlabEF);
				if (modblock != null) {return new Object[]{modblock, upper?8:0};}
			}
			if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneSlabGS);
				if (modblock != null) {return new Object[]{modblock, upper?1:0};}
			}
		}
		
		return null;
	}
	
	
	// Red Sandstone Double Slab
	public static Object[] chooseModRedSandstoneDoubleSlab()
	{
		String[] modprioritylist = GeneralConfig.modRedSandstone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;

			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.doubleRedSandstoneSlabEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.doubleRedSandstoneSlabUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneSlabGS);
				if (modblock != null) {return new Object[]{modblock, 2};}
			}
		}
		
		return null;
	}
	
	
//	// Cut Red Sandstone Slab
//	public static Object[] chooseModCutRedSandstoneSlab(boolean upper)
//	{
//		String[] modprioritylist = GeneralConfig.modRedSandstone;
//		
//		for (String mod : modprioritylist)
//		{
//			Block modblock=null;
//			
//			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
//			{
//				modblock = Block.getBlockFromName(ModObjects.redSandstoneSlabEF);
//				if (modblock != null) {return new Object[]{modblock, upper?9:1};}
//			}
//			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
//			{
//				modblock = Block.getBlockFromName(ModObjects.cutRedSandstoneSlabUTD);
//				if (modblock != null) {return new Object[]{modblock, upper?8:0};}
//			}
//		}
//		
//		return null;
//	}
	
	
	// Red Sandstone Stairs
	public static Block chooseModRedSandstoneStairs()
	{
		String[] modprioritylist = GeneralConfig.modRedSandstone;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneStairsUTD);
				if (modblock != null) {return modblock;}
			}
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneStairsEF);
				if (modblock != null) {return modblock;}
			}
			if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				modblock = Block.getBlockFromName(ModObjects.redSandstoneStairsGS);
				if (modblock != null) {return modblock;}
			}
		}
		
		return null;
	}
	
	
	/**
	 * Returns non-smooth stair versions on failure; white sandstone stairs if red does not exist
	 */
	public static Block chooseModSmoothSandstoneStairs(boolean isRed)
	{
		Block modblock=null;
		
		if (isRed)
		{
			String[] modprioritylist = GeneralConfig.modRedSandstone;
			
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothRedSandstoneStairsEF);
					if (modblock != null) {return modblock;}
				}
				if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothRedSandstoneStairsUTD);
					if (modblock != null) {return modblock;}
				}
			}
		}
		else
		{
			String[] modprioritylist = GeneralConfig.modSmoothSandstone;
			
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothSandstoneStairsEF);
					if (modblock != null) {return modblock;}
				}
				if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothSandstoneStairsUTD);
					if (modblock != null) {return modblock;}
				}
			}
		}
		
		return isRed ? chooseModRedSandstoneStairs() : Blocks.sandstone_stairs;
	}
	
	
	// Sandstone Wall
	public static Object[] chooseModSandstoneWall(boolean isRed)
	{
		String[] modprioritylist = GeneralConfig.modWall;
		
		Block modblock=null;
		
		if (isRed)
		{
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					modblock = Block.getBlockFromName(ModObjects.redSandstoneWall_EF);
					if (modblock != null) {return new Object[]{modblock, 0};}
				}
				if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					modblock = Block.getBlockFromName(ModObjects.redSandstoneWallUTD);
					if (modblock != null) {return new Object[]{modblock, 0};}
				}
			}
		}
		else
		{
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					modblock = Block.getBlockFromName(ModObjects.stoneWallEF);
					if (modblock != null) {return new Object[]{modblock, 2};}
				}				
				else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					modblock = Block.getBlockFromName(ModObjects.sandstoneWallUTD);
					if (modblock != null) {return new Object[]{modblock, 0};}
				}
				else if (mod.toLowerCase().trim().equals(MOD_KEY_RAILCRAFT))
				{
					modblock = Block.getBlockFromName(ModObjects.wallRC);
					if (modblock != null) {return new Object[]{modblock, 11};}
				}
			}
		}
		
		return null;
	}
	
	
	// Cut Sandstone Slab
	public static Object[] chooseModCutSandstoneSlab(boolean upper, boolean isRed)
	{
		String[] modprioritylist = GeneralConfig.modCutSandstone;
		
		Block modblock=null;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				if (isRed)
				{
					modblock = Block.getBlockFromName(ModObjects.redSandstoneSlabEF);
					if (modblock != null) {return new Object[]{modblock, upper?9:1};}
					else {return chooseModRedSandstoneSlab(upper);}
				}
				else
				{
					modblock = Block.getBlockFromName(ModObjects.stoneSlabEF);
					if (modblock != null) {return new Object[]{modblock, upper?11:3};}
				}
			}				
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				if (isRed)
				{
					modblock = Block.getBlockFromName(ModObjects.cutRedSandstoneSlabUTD);
					if (modblock != null) {return new Object[]{modblock, upper?8:0};}
					else {return chooseModRedSandstoneSlab(upper);}
				}
				else
				{
					modblock = Block.getBlockFromName(ModObjects.cutSandstoneSlabUTD);
					if (modblock != null) {return new Object[]{modblock, upper?8:0};}
				}
			}
		}
		
		return new Object[]{Blocks.stone_slab, upper?9:1};
	}
	
	
	// Smooth Sandstone
	public static Object[] chooseModSmoothSandstoneBlock(boolean isRed)
	{
		String[] modprioritylist = GeneralConfig.modSmoothSandstone;
		
		Block modblock=null;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_CHISEL))
			{
				modblock = Block.getBlockFromName(ModObjects.smoothSandstoneC2);
				if (modblock != null && !isRed) {return new Object[]{modblock, 8};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(isRed ? ModObjects.smoothRedSandstoneEF : ModObjects.smoothSandstoneEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.smoothSandstoneUTD);
				if (modblock != null) {return new Object[]{modblock, isRed?3:0};}
			}
		}
		
		// Try an ordinary red sandstone
		if (isRed)
		{
			modblock = chooseModRedSandstone();
			if (modblock != null) {return new Object[]{modblock, 0};}
		}
		
		// Return vanilla white sandstone with cap on all sides
		return new Object[]{Blocks.double_stone_slab, 9};
	}
	
	
	// Smooth Sandstone Slab
	/**
	 * Returns regular sandstone slab on a failure
	 */
	public static Object[] chooseModSmoothSandstoneSlab(boolean upper, boolean isred)
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modSmoothSandstone;
		
		if (isred)
		{
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothRedSandstoneSlab_EF);
					if (modblock != null) {return new Object[]{modblock, upper?8:0};}
				}
				else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothRedSandstoneSlabUTD);
					if (modblock != null) {return new Object[]{modblock, upper?8:0};}
				}
				
				Object[] modobject = chooseModRedSandstoneSlab(upper);
				if (modobject != null) {return modobject;}
			}
		}
		else
		{
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothSandstoneSlab_EF);
					if (modblock != null) {return new Object[]{modblock, upper?8:0};}
				}
				else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					modblock = Block.getBlockFromName(ModObjects.smoothSandstoneSlabUTD);
					if (modblock != null) {return new Object[]{modblock, upper?8:0};}
				}
				
				// Sandstone slab
				return new Object[]{Blocks.stone_slab, upper?9:1};
			}
		}
		
		// Sandstone slab
		return new Object[]{Blocks.stone_slab, upper?9:1};
	}
	
	
	// Smooth Stone
	public static Object[] chooseModSmoothStoneBlockObject()
	{
		String[] modprioritylist = GeneralConfig.modSmoothStone;
		
		Block modblock=null;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.smoothStoneEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.smoothStoneUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				modblock = Block.getBlockFromName(ModObjects.rock_MM);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
		}
		
		// Return vanilla polished stone slab with top face on all sides
		return new Object[]{Blocks.double_stone_slab, 8};
	}
	
	
	// Stone brick wall
	public static Object[] chooseModStoneBrickWallBlock()
	{
		Block modblock=null;
		
		String[] modprioritylist = GeneralConfig.modWall;
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				modblock = Block.getBlockFromName(ModObjects.stoneWallEF);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				modblock = Block.getBlockFromName(ModObjects.stonebrickWallUTD);
				if (modblock != null) {return new Object[]{modblock, 0};}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_RAILCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.wallRC);
				if (modblock != null) {return new Object[]{modblock, 5};}
			}
		}
		
		return null;
	}
	
	
	// Stripped log
	/**
	 * Materials are: 0=oak, 1=spruce, 2=birch, 3=jungle, 4=acacia, 5=darkoak
	 * Orientations are: 0=vertical, 1=east-west, 2=north-south
	 */
	public static Object[] chooseModStrippedLog(int woodMeta, int orientation)
	{
		String[] modprioritylist = GeneralConfig.modStrippedLog;
		
		Block modblock=null;
		
		if (woodMeta<=5) // Vanilla woods
		{
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					int addMeta=0;
					
					switch (woodMeta)
					{
					case 0: modblock = Block.getBlockFromName(ModObjects.strippedLog1EF); addMeta=0; break;
					case 1: modblock = Block.getBlockFromName(ModObjects.strippedLog1EF); addMeta=1; break;
					case 2: modblock = Block.getBlockFromName(ModObjects.strippedLog1EF); addMeta=2; break;
					case 3: modblock = Block.getBlockFromName(ModObjects.strippedLog1EF); addMeta=3; break;
					case 4: modblock = Block.getBlockFromName(ModObjects.strippedLog2EF); addMeta=0; break;
					case 5: modblock = Block.getBlockFromName(ModObjects.strippedLog2EF); addMeta=1; break;
					}
					if (modblock != null) {return new Object[]{modblock, orientation*4+addMeta};}
				}
				else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					switch (woodMeta)
					{
					case 0: modblock = Block.getBlockFromName(ModObjects.strippedLogOakUTD); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.strippedLogSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.strippedLogBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.strippedLogJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.strippedLogAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.strippedLogDarkOakUTD); break;
					}
					if (modblock != null) {return new Object[]{modblock, orientation*4};}
				}
				else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
				{
					int addMeta=0;
					
					switch (woodMeta)
					{
					case 0: modblock = Block.getBlockFromName(ModObjects.strippedLog1_MM); addMeta=0; break;
					case 1: modblock = Block.getBlockFromName(ModObjects.strippedLog1_MM); addMeta=1; break;
					case 2: modblock = Block.getBlockFromName(ModObjects.strippedLog1_MM); addMeta=2; break;
					case 3: modblock = Block.getBlockFromName(ModObjects.strippedLog1_MM); addMeta=3; break;
					case 4: modblock = Block.getBlockFromName(ModObjects.strippedLog2_MM); addMeta=0; break;
					case 5: modblock = Block.getBlockFromName(ModObjects.strippedLog2_MM); addMeta=1; break;
					}
					if (modblock != null) {return new Object[]{modblock, orientation*4+addMeta};}
				}
			}
		}
		else if (woodMeta==9) // Bamboo
		{
			woodMeta=BAMBOO_DEFAULT_TO_META;
		}
		else if (woodMeta==10) // Cherry
		{
			modblock = Block.getBlockFromName(ModObjects.cherryBarkLogOrStrippedOrWood_EF);
			if (modblock!=null) {return new Object[]{modblock, orientation*4 + 2};} // +2 because that's EF's stripped log meta base value
			woodMeta=CHERRY_DEFAULT_TO_META;
		}
		
		// If all else fails, grab the vanilla version
		return new Object[]{woodMeta < 4 ? Blocks.log : Blocks.log2, orientation*4+woodMeta%4};
	}
	
	
	public static Object[] chooseModStrippedWood(int woodMeta, int orientation)
	{
		String[] modprioritylist = GeneralConfig.modStrippedLog;
		
		Block modblock=null;
		
		if (woodMeta <= 5)
		{
			for (String mod : modprioritylist)
			{
				if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
				{
					int meta=0;
					
					switch (woodMeta)
					{
						case 0: modblock = Block.getBlockFromName(ModObjects.strippedWood1EF); meta = 0+orientation*4; break;
						case 1: modblock = Block.getBlockFromName(ModObjects.strippedWood1EF); meta = 1+orientation*4; break;
						case 2: modblock = Block.getBlockFromName(ModObjects.strippedWood1EF); meta = 2+orientation*4; break;
						case 3: modblock = Block.getBlockFromName(ModObjects.strippedWood1EF); meta = 3+orientation*4; break;
						case 4: modblock = Block.getBlockFromName(ModObjects.strippedWood2EF); meta = 0+orientation*4; break;
						case 5: modblock = Block.getBlockFromName(ModObjects.strippedWood2EF); meta = 1+orientation*4; break;
					}
					if (modblock != null) {return new Object[]{modblock, meta};}
				}
				else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
				{
					switch (woodMeta)
					{
						case 0: modblock = Block.getBlockFromName(ModObjects.strippedLogOakUTD); break;
						case 1: modblock = Block.getBlockFromName(ModObjects.strippedLogSpruceUTD); break;
						case 2: modblock = Block.getBlockFromName(ModObjects.strippedLogBirchUTD); break;
						case 3: modblock = Block.getBlockFromName(ModObjects.strippedLogJungleUTD); break;
						case 4: modblock = Block.getBlockFromName(ModObjects.strippedLogAcaciaUTD); break;
						case 5: modblock = Block.getBlockFromName(ModObjects.strippedLogDarkOakUTD); break;
					}
					if (modblock != null) {return new Object[]{modblock, 12};}
				}
			}
		}
		else if (woodMeta==9) // Bamboo
		{
			woodMeta=BAMBOO_DEFAULT_TO_META;
		}
		else if (woodMeta==10) // Cherry
		{
			modblock = Block.getBlockFromName(ModObjects.cherryBarkLogOrStrippedOrWood_EF);
			if (modblock!=null) {return new Object[]{modblock, orientation*4 + 3};} // +3 because that's EF's stripped wood meta base value
			woodMeta=CHERRY_DEFAULT_TO_META;
		}
		
		return chooseModStrippedLog(woodMeta, orientation);
	}
	
	
	// Stonecutter
	/**
	 * Orientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static Object[] chooseModStonecutter(int orientation, int horizIndex, int woodMeta)
	{
		Block modblock = null;
		
		modblock = Block.getBlockFromName(ModObjects.stonecutter_EFR);
		if (modblock != null) {return new Object[]{modblock, StructureVillageVN.chooseStonecutterMeta(orientation, horizIndex)};}
		
		// Return a crafting table if nothing else lands
		return chooseModCraftingTable(woodMeta);
	}
	
	// Trap door
	public static Block chooseModWoodenTrapdoor(int woodMeta)
	{
		if (woodMeta==0) {return Blocks.trapdoor;}
		
		String[] modprioritylist = GeneralConfig.modWoodenTrapdoor;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.trapdoorSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.trapdoorBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.trapdoorJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.trapdoorAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.trapdoorDarkOakUTD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.trapdoorSpruceEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.trapdoorBirchEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.trapdoorJungleEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.trapdoorAcaciaEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.trapdoorDarkOakEF); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.trapdoorSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.trapdoorBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.trapdoorJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.trapdoorAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.trapdoorDarkOakGS); break;
				}
				if (modblock != null) {return modblock;}
			}
			// Malisis trapdoors automatically replace vanilla
			/*else if (mod.toLowerCase().trim().equals(DOM_MALISISDOORS))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.trapdoorSpruceMD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.trapdoorBirchMD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.trapdoorJungleMD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.trapdoorAcaciaMD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.trapdoorDarkOakMD); break;
				}
				if (modblock != null) {return modblock;}
			}*/
		}
		// If all else fails, grab the vanilla version
		return Blocks.trapdoor;
	}
	
	// Kelp
	public static ItemStack chooseModKelpBlock()
	{
		String[] modprioritylist = GeneralConfig.modKelp;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(MOD_KEY_MARICULTURE) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.kelpWrapMC);
				if (moditem != null) {return new ItemStack(moditem, 1, 8);}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BIOMESOPLENTY) & VillageNames.canVillagerTradesDistinguishMeta)
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.kelpDriedBOP);
				if (moditem != null) {return new ItemStack(moditem, 9, 11);} // Use nine because BoP doesn't have a way to consolidate them
			}
		}
		return null;
	}
	
	// Raw Mutton
	public static ItemStack chooseModRawMutton()
	{
		String[] modprioritylist = GeneralConfig.modMutton;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonRawUTD);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonRawEF);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonRawGS);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_HARVESTCRAFT))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonRawHC);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
		}
		return null;
	}
	
	// Cooked Mutton
	public static ItemStack chooseModCookedMutton()
	{
		String[] modprioritylist = GeneralConfig.modMutton;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonCookedUTD);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonCookedEF);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonCookedGS);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
			else if (mod.toLowerCase().trim().equals(DOM_HARVESTCRAFT))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.muttonCookedHC);
				if (moditem != null) {return new ItemStack(moditem, 1);}
			}
		}
		return null;
	}

	// Sweet Berries
	public static Item chooseModSweetBerriesItem()
	{
		String[] modprioritylist = GeneralConfig.modSweetBerries;
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.sweetBerriesEF);
				if (moditem != null) {return moditem;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.sweetBerriesUTD);
				if (moditem != null) {return moditem;}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MANAMETAL))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.sweetBerries_MM);
				if (moditem != null) {return moditem;}
			}
		}
		return null;
	}
	
	// Raw Rabbit
	
	// Cooked Rabbit
	
	// Rabbit Stew
	
	// Rabbit Hide
	
	// Rabbit Foot
	
	// Suspicious Stew
	public static ItemStack chooseModSuspiciousStewRandom(Random random)
	{
		String[] modprioritylist = GeneralConfig.modSuspiciousStew;
		
		// Only six potion effects are allowed
		int[][] potionEffects = new int[][]{
			//{Potion.fireResistance.id, 80}, // Allium
			{Potion.blindness.id, 160}, // Azure Bluet
			//{Potion.field_76443_y.id, 7}, // Blue Orchid (Saturation)
			{Potion.field_76443_y.id, 7}, // Dandelion (Saturation)
			//{Potion.regeneration.id, 160}, // Oxeye Daisy
			{Potion.nightVision.id, 100}, // Poppy
			//{Potion.weakness.id, 180}, // Red Tulip
			{Potion.weakness.id, 180}, // Orange Tulip
			//{Potion.weakness.id, 180}, // White Tulip
			//{Potion.weakness.id, 180}, // Pink Tulip
			{Potion.jump.id, 120}, // Lily of the Valley
			{Potion.poison.id, 240}, // Cornflower
			//{Potion.wither.id, 160}, // Wither Rose
		};
		
		for (String mod : modprioritylist)
		{
			Item moditem=null;
			
			if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.suspiciousStewEF);
			}
			else if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				moditem = FunctionsVN.getItemFromName(ModObjects.suspiciousStewUTD);
			}
			
			if (moditem == null) {continue;}
						
			// If you've reached this point, you have a viable stew item
			
			ItemStack moditemstack = new ItemStack(moditem, 1);
			
			// Taken from Et Futurum Requiem
			// https://github.com/jss2a98aj/Et-Futurum/blob/krypt/src/main/java/ganymedes01/etfuturum/recipes/ModRecipes.java
			moditemstack.stackTagCompound = new NBTTagCompound();
			NBTTagList effectsList = new NBTTagList();
			moditemstack.stackTagCompound.setTag("Effects", effectsList);
			NBTTagCompound potionEffect = new NBTTagCompound();
			
			int chosenPotionEffect = random.nextInt(6);			
			//PotionEffect effect = new PotionEffect(potionEffects[chosenPotionEffect][0], potionEffects[chosenPotionEffect][1], 0);
			
			potionEffect.setByte("EffectId", (byte)potionEffects[chosenPotionEffect][0]);
			potionEffect.setInteger("EffectDuration", potionEffects[chosenPotionEffect][1]);
			effectsList.appendTag(potionEffect);
			
			return moditemstack;
		}
    	
    	return null;
	}
	
	
	// Wind Bell
	/**
	 * bellOrientation:
	 * 0=fore-facing (away from you); 1=right-facing; 2=back-facing (toward you); 3=left-facing
	 */
	public static Object[] chooseModWindBellObject(int bellOrientation, int horizIndex)
	{
		Block modblock = Block.getBlockFromName(windBell_Sa);
		if (modblock != null)
		{
			return new Object[]{modblock, StructureVillageVN.chooseHangingMeta(bellOrientation, horizIndex)};
		}
		
		return null;
	}
	
	
	// Wooden Button
	public static Block chooseWoodenButton(int woodMeta)
	{
		if (woodMeta==0) {return Blocks.wooden_button;}
		
		String[] modprioritylist = GeneralConfig.modButton;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().equals(DOM_UPTODATE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.buttonSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.buttonBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.buttonJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.buttonAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.buttonDarkOakUTD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.buttonSpruceEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.buttonBirchEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.buttonJungleEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.buttonAcaciaEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.buttonDarkOakEF); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.buttonSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.buttonBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.buttonJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.buttonAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.buttonDarkOakGS); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.buttonOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.buttonSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.buttonBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.buttonJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.buttonAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.buttonDarkOakWS); break;
				}
				if (modblock != null) {return modblock;}
			}
		}
		// If all else fails, grab the vanilla version
		return Blocks.wooden_button;
	}

	// Wooden Door
	public static Block chooseWoodenDoor(int woodMeta)
	{
		if (!VillageGeneratorConfigHandler.useModdedWoodenDoors) {return Blocks.wooden_door;} // Returns the default oak door always
		
		if (woodMeta==0) {return Blocks.wooden_door;}
		
		String[] modprioritylist = GeneralConfig.modDoor;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().equals(DOM_UPTODATE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.doorSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.doorBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.doorJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.doorAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.doorDarkOakUTD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.doorSpruceEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.doorBirchEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.doorJungleEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.doorAcaciaEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.doorDarkOakEF); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.doorSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.doorBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.doorJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.doorAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.doorDarkOakGS); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(DOM_MALISISDOORS))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.doorSpruceMD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.doorBirchMD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.doorJungleMD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.doorAcaciaMD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.doorDarkOakMD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().equals(MOD_KEY_MANAMETAL))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.doorSpruceMM); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.doorBirchMM); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.doorJungleMM); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.doorAcaciaMM); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.doorDarkOakMM); break;
				}
				if (modblock != null) {return modblock;}
			}
		}
		// If all else fails, grab the vanilla version
		return Blocks.wooden_door;
	}
	
	
	// Wooden Pressure Plate
	public static Block chooseModPressurePlate(int woodMeta)
	{
		// All other wood types
		
		String[] modprioritylist = GeneralConfig.modPressurePlate;
		
		for (String mod : modprioritylist)
		{
			Block modblock=null;
			
			if (mod.toLowerCase().trim().equals(DOM_UPTODATE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.pressurePlateSpruceUTD); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.pressurePlateBirchUTD); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.pressurePlateJungleUTD); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.pressurePlateAcaciaUTD); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.pressurePlateDarkOakUTD); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_ETFUTURUM))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.pressurePlateSpruceEF); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.pressurePlateBirchEF); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.pressurePlateJungleEF); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.pressurePlateAcaciaEF); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.pressurePlateDarkOakEF); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_GANYSSURFACE))
			{
				switch (woodMeta)
				{
					case 1: modblock = Block.getBlockFromName(ModObjects.pressurePlateSpruceGS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.pressurePlateBirchGS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.pressurePlateJungleGS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.pressurePlateAcaciaGS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.pressurePlateDarkOakGS); break;
				}
				if (modblock != null) {return modblock;}
			}
			else if (mod.toLowerCase().trim().equals(DOM_WOODSTUFF))
			{
				switch (woodMeta)
				{
					case 0: modblock = Block.getBlockFromName(ModObjects.pressurePlateOakWS); break;
					case 1: modblock = Block.getBlockFromName(ModObjects.pressurePlateSpruceWS); break;
					case 2: modblock = Block.getBlockFromName(ModObjects.pressurePlateBirchWS); break;
					case 3: modblock = Block.getBlockFromName(ModObjects.pressurePlateJungleWS); break;
					case 4: modblock = Block.getBlockFromName(ModObjects.pressurePlateAcaciaWS); break;
					case 5: modblock = Block.getBlockFromName(ModObjects.pressurePlateDarkOakWS); break;
				}
				if (modblock != null) {return modblock;}
			}
		}
		// If all else fails, grab the vanilla version
		return Blocks.wooden_pressure_plate;
	}
	
	/**
	 * Mods that haven't updated Village Names 4.4.7+ as a dependency (e.g. Mine Trading Cards)
	 * are calling the old version of this method and will crash.
	 * This version operates as a placeholder for the old one.
	 */
	@Deprecated
	public static Object[][] chooseModWoodenTable(int woodMeta)
	{
		return chooseModWoodenTable(woodMeta, -2, 0);
	}
	
	// Wooden table (Vanilla is a fence with a pressure plate on top)
	public static Object[][] chooseModWoodenTable(int woodMeta, int orientation, int horizIndex) {
		String[] modprioritylist = GeneralConfig.modWoodenTable;
		
		Block modblock = null;
		
		if (woodMeta == 10) // Cherry
		{
			return chooseModCherryWoodenTable(orientation, horizIndex);
		}
		
		for (String mod : modprioritylist)
		{
			if (mod.toLowerCase().trim().equals(DOM_ANTIQUITIES))
			{
				if (woodMeta <= 5)
				{
					modblock = Block.getBlockFromName(ModObjects.table_Ant);
//					LogHelper.info("ANTIQUITIES TABLE PLACED " + ModObjects.table_Ant + " " + woodMeta);
					if (modblock != null)
					{
						return new Object[][] {
								new Object[] {Blocks.air, 0},
								new Object[] {modblock, woodMeta}
								};
					}
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MINECRAFT))
			{
				return chooseVanillaWoodenTable(woodMeta, orientation, horizIndex);
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_BIBLIOCRAFT))
			{
				modblock = Block.getBlockFromName(ModObjects.table_BC);
				
				if (modblock != null)
				{
					if (woodMeta==9) {woodMeta = BAMBOO_DEFAULT_TO_META;}
					
					return new Object[][] {
							new Object[] {Blocks.air, 0},
							new Object[] {modblock, woodMeta}
							};
				}
			}
			else if (mod.toLowerCase().trim().equals(MOD_KEY_MRCRAYFISHSFURNITUREMOD))
			{
				modblock = Block.getBlockFromName(ModObjects.tablewood_CFM);
				
				if (modblock != null)
				{
					return new Object[][] {
							new Object[] {Blocks.air, 0},
							new Object[] {modblock, 0}
							};
				}
			}
		}
		// If all else fails, grab the vanilla version
		return chooseVanillaWoodenTable(woodMeta, orientation, horizIndex);
	}
	public static Object[][] chooseVanillaWoodenTable(int woodMeta, int orientation, int horizIndex)
	{
		Block fenceBlock = (Block)(ModObjects.chooseModFence(woodMeta)[0]);
		
		if (Loader.isModLoaded(MOD_KEY_BUGTORCH)) {
			return new Object[][] {
				new Object[] {ModObjects.chooseModPressurePlate(woodMeta), 0},
				ModObjects.chooseModFence(woodMeta)
				};	
		}
		else
		{
			if (
					ModObjects.chooseModPressurePlate(woodMeta) == Blocks.wooden_pressure_plate
					&& (
							fenceBlock == Blocks.fence
							|| fenceBlock == Block.getBlockFromName(fenceOakGS)
							)
					)
			{
				// This is a vanilla, unmodded table. It is allowed to stay because
				// only modded fences and pressure plates have trouble keeping together as a table
				return new Object[][] {
					new Object[] {Blocks.wooden_pressure_plate, 0},
					new Object[] {fenceBlock, 0}
					};
			}
			
			if (orientation==-2)
			{
				// Put nothing here.
				return new Object[][] {
					new Object[] {Blocks.air, 0},
					new Object[] {Blocks.air, 0}
					};				
			}
			
			// orientation:
			// -2 = use nothing
			// -1 = use plank instead!
			// 0 = left-facing
			// 1 = right-facing
			// 2 = facing forward, away from you
			// 3 = facing back towards you
			Block tableBlock = Blocks.planks;
			boolean isAPlank = orientation==-1;
			
			if (!isAPlank)
			{
				switch (woodMeta)
				{
				default:
				case 0:
					tableBlock = Blocks.oak_stairs;
					break;
				case 1:
					tableBlock = Blocks.spruce_stairs;
					break;
				case 2:
					tableBlock = Blocks.birch_stairs;
					break;
				case 3:
					tableBlock = Blocks.jungle_stairs;
					break;
				case 4:
					tableBlock = Blocks.acacia_stairs;
					break;
				case 5:
					tableBlock = Blocks.dark_oak_stairs;
					break;
				}
			}
			
			int meta = StructureVillageVN.chooseStairsMeta(orientation, horizIndex);
			
			return new Object[][] {
				new Object[] {Blocks.air, 0},
				new Object[] {tableBlock, isAPlank ? woodMeta : meta+4}
				};
		}
	}
	
	// Woodland Explorer Map
	public static ItemStack chooseModWoodlandExplorerMap()
	{
		if (GeneralConfig.manaMetalCartographersSellMapFragments)
		{
			Item moditem = FunctionsVN.getItemFromName(ModObjects.fishingMap_MM);
			if (moditem != null) {return new ItemStack(moditem, 1, 2);} // Treasure Map Fragment
		}
		
		return null;
	}
	
	public static FunctionsVN.BlockMetaPair selectStrippedBlockWithOrientation(
			Block logBlock, int logMeta, 
			FunctionsVN.MaterialType materialType, int orientation, 
			boolean isWoodInsteadOfLog)
	{
    	Block outBlock = logBlock; int outMeta = logMeta;
    	Object[] blockObject;
    	
    	if (isWoodInsteadOfLog)
    	{
    		if (logBlock == Blocks.log)
        	{
        		blockObject = ModObjects.chooseModStrippedWood(logMeta, orientation);
        		outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
        	}
        	else if (logBlock == Blocks.log2)
        	{
        		blockObject = ModObjects.chooseModStrippedWood(logMeta+4, orientation);
        		outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
        	}
	    	else if (materialType!=null)
	    	{
	    		if (
	    				materialType == FunctionsVN.MaterialType.BAMBOO ||
	    				materialType == FunctionsVN.MaterialType.CHERRY
	    				)
	    		{
	    			blockObject = ModObjects.chooseModStrippedWood(materialType.woodMeta, orientation);
	    			outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
	    		}
	    	}
    	}
    	
    	// Try to see if stripped logs exist
    	if (outBlock==Blocks.log || outBlock==Blocks.log2)
    	{
        	if (logBlock == Blocks.log)
        	{
        		blockObject = ModObjects.chooseModStrippedLog(logMeta, orientation); 
        		outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
        	}
        	else if (logBlock == Blocks.log2)
        	{
        		blockObject = ModObjects.chooseModStrippedLog(logMeta+4, orientation); 
        		outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
        	}
    	}
    	else if (materialType!=null)
    	{
    		if (materialType == FunctionsVN.MaterialType.BAMBOO)
    		{
    			blockObject = ModObjects.chooseModBambooLog(orientation*4, true);
    			outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
    		}
    		else if (materialType == FunctionsVN.MaterialType.CHERRY)
    		{
    			blockObject = ModObjects.chooseModCherryLog(orientation*4, true);
    			outBlock = (Block)blockObject[0]; outMeta = (Integer)blockObject[1];
    		}
    	}
    	
		return new FunctionsVN.BlockMetaPair(outBlock, outMeta);
	}
}
