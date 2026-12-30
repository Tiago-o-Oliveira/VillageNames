package astrotibs.villagenames.handler;

import java.util.ArrayList;

import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.ModComponentConfigHandler;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModConfigs;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.item.ModItems;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.Reference;
import cpw.mods.fml.common.Loader;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraftforge.common.ChestGenHooks;

public class ChestLootHandler {
	
	// These values are defaults for loot population: they are assumed when not explicitly listed in the 1.14+ json loot tables.
	private static final int
	DEFAULT_LOOT_STACK_MINIMUM = 1,
	DEFAULT_LOOT_STACK_MAXIMUM = 1,
	DEFAULT_LOOT_STACK_WEIGHT = 1,
	DUMMY_STACK_SIZE = 1
	;

	private static final Object[][]
	ARMORER_CHEST_LOOT_ARRAY = new Object[][]{
		{new ItemStack(Items.iron_ingot), 1, 3, 2},
		{new ItemStack(Items.bread), 1, 4, 4},
		{new ItemStack(Items.iron_helmet), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
		{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
	},
	TOOLSMITHY_CHEST_LOOT_ARRAY = new Object[][]{
		{new ItemStack(Items.diamond), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
		{new ItemStack(Items.iron_ingot), 1, 5, 5},
		{new ItemStack(Items.gold_ingot), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
		{new ItemStack(Items.bread), 1, 3, 15},
		{new ItemStack(Items.iron_pickaxe), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
		{new ItemStack(Items.coal), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
		{new ItemStack(Items.stick), 1, 3, 20},
		{new ItemStack(Items.iron_shovel), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//	},
//	WEAPONSMITH_CHEST_LOOT_ARRAY = new Object[][]{
//		{new ItemStack(Items.diamond), 1, 3, 3},
//		{new ItemStack(Items.iron_ingot), 1, 5, 10},
//		{new ItemStack(Items.gold_ingot), 1, 3, 5},
//		{new ItemStack(Items.bread), 1, 3, 15},
//		{new ItemStack(Items.apple), 1, 3, 15},
//		{new ItemStack(Items.iron_pickaxe), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//		{new ItemStack(Items.iron_sword), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//		{new ItemStack(Items.iron_chestplate), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//		{new ItemStack(Items.iron_helmet), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//		{new ItemStack(Items.iron_leggings), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//		{new ItemStack(Items.iron_boots), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
//		{new ItemStack(Blocks.obsidian), 3, 7, 5},
//		{new ItemStack(Blocks.sapling, 1, 0), 3, 7, 5}, // Oak Sapling
//		{new ItemStack(Items.saddle), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 3},
//		{new ItemStack(Items.iron_horse_armor), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
//		{new ItemStack(Items.golden_horse_armor), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
//		{new ItemStack(Items.diamond_horse_armor), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
	};
	
	public static ArrayList<ItemStack> witcheryBookStoreItemFrameList = new ArrayList<ItemStack>();
	
	public static void init()
	{
		// Bonus chest
		ChestGenHooks.addItem("bonusChest", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 1));
		
		// Village blacksmiths
		ChestGenHooks.addItem("villageBlacksmith", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 3));
		
		// Mineshafts
		ChestGenHooks.addItem("mineshaftCorridor", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 2));
		
		// Temples
		ChestGenHooks.addItem("pyramidDesertyChest", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 12));
		ChestGenHooks.addItem("pyramidJungleChest", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 10));
		
		// Strongholds
		ChestGenHooks.addItem("strongholdCorridor", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 4));
		ChestGenHooks.addItem("strongholdCrossing", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 15));
		ChestGenHooks.addItem("strongholdLibrary", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 3, 20));
		
		// Other mods
		if ( Loader.isModLoaded("Mariculture") ) ChestGenHooks.addItem("oceanFloorChest", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 20)); // Mariculture
		if ( Loader.isModLoaded("Artifacts") )   ChestGenHooks.addItem("A_WIZARD_DID_IT", new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 4, 20)); // Dragon Artifacts
		
		// Modern village buildings
		if (VillageGeneratorConfigHandler.newVillageGenerator)
		{
			ChestGenHooks.addItem(Reference.VN_CARTOGRAPHER, new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 2, 4));
			ChestGenHooks.addItem(Reference.VN_LIBRARY, new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 2, 4));
			ChestGenHooks.addItem(Reference.VN_MASON, new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 1));
			ChestGenHooks.addItem(Reference.VN_TOOLSMITH, new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 3));
			ChestGenHooks.addItem(Reference.THC_WIZARD_TOWER, new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 2, 3));
		}
	}
	
	
	public static void iglooChest()
	{
		// From https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/modification-development/1431724-forge-custom-chest-loot-generation
		
		ChestGenHooks iglooChestContents = ChestGenHooks.getInfo("iglooChest"); // create registered ChestGenHooks
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.apple), 1, 3, 15));
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.coal), 1, 4, 15));
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.gold_nugget), 1, 3, 10));
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.stone_axe), 1, 1, 2));
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.rotten_flesh), 1, 1, 10));
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.emerald), 1, 1, 1));
		iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.wheat), 2, 3, 10));
		if (GeneralConfig.codexChestLoot) iglooChestContents.addItem(new WeightedRandomChestContent(new ItemStack(ModItems.codex), 1, 1, 8));
		
		iglooChestContents.setMin(2); // inclusive
		iglooChestContents.setMax(9); // exclusive
		
		
		ChestGenHooks iglooRareChestContents = ChestGenHooks.getInfo("iglooChestGoldapple"); // create registered ChestGenHooks
		iglooRareChestContents.addItem(new WeightedRandomChestContent(new ItemStack(Items.golden_apple), 1, 1, 1));
		
		iglooRareChestContents.setMin(1); // inclusive
		iglooRareChestContents.setMax(1); // exclusive
	}
	
	
	public static void modernVillageChests()
	{
		// Changed with each chest entry
		ChestGenHooks chestGenHooks; int stacks_min; int stacks_max;
		
		
		
		// ------------------------------------- //
		// --- General biome-specific chests --- //
		// ------------------------------------- //
		
		
		
		// --- Desert House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_DESERT_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.clay_ball), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.dye, 1, 2), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.cactus), 1, 4, 10},
			{new ItemStack(Items.wheat), 1, 7, 10},
			{new ItemStack(Items.bread), 1, 4, 10},
			{new ItemStack(Items.book), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.deadbush), 1, 3, 2},
			{new ItemStack(Items.emerald), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Plains House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_PLAINS_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.gold_nugget), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.yellow_flower), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Blocks.red_flower), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.potato), 1, 7, 10},
			{new ItemStack(Items.bread), 1, 4, 10},
			{new ItemStack(Items.apple), 1, 5, 10},
			{new ItemStack(Items.book), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.feather), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.emerald), 1, 4, 2},
			{new ItemStack(Blocks.sapling), 1, 2, 5}, // Oak sapling
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Savanna House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_SAVANNA_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.gold_nugget), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.grass), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
			{new ItemStack(Blocks.double_plant, 1, 2), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5}, // Tall grass
			{new ItemStack(Items.bread), 1, 4, 10},
			{new ItemStack(Items.wheat_seeds), 1, 5, 10},
			{new ItemStack(Items.emerald), 1, 4, 2},
			{new ItemStack(Blocks.sapling, 1, 4), 1, 2, 10}, // Acacia
			{new ItemStack(Items.saddle), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.torch), 1, 2, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.bucket), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Snowy House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_SNOWY_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			//{new ItemStack(Blocks.BLUE_ICE), def_min, def_max, def_weight}, // TODO - Blue Ice
			{new ItemStack(Blocks.snow), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 4},
			{new ItemStack(Items.potato), 1, 7, 10},
			{new ItemStack(Items.bread), 1, 4, 10},
			{ModObjects.chooseModBeetrootSeeds(), 1, 5, 10},
			{ModObjects.chooseModBeetrootSoup(), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.furnace), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.emerald), 1, 4, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.snowball), 1, 7, 10},
			{new ItemStack(Items.coal), 1, 4, 5},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Taiga House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_TAIGA_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		Item sweetBerries = ModObjects.chooseModSweetBerriesItem();
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{ModObjects.chooseModIronNugget(), 1, 5, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.tallgrass, 1, 2), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2}, // Fern
			{new ItemStack(Blocks.double_plant, 1, 3), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2}, // Large Fern
			{new ItemStack(Items.potato), 1, 7, 10},
			{sweetBerries==null ? null : new ItemStack(sweetBerries), 1, 7 ,5},
			{new ItemStack(Items.bread), 1, 4, 10},
			{new ItemStack(Items.pumpkin_seeds), 1, 5, 5},
			{new ItemStack(Items.pumpkin_pie), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.emerald), 1, 4, 2},
			{new ItemStack(Blocks.sapling, 1, 1), 1, 5, 5}, // Spruce Sapling
			{ModObjects.chooseModWoodenSignItem(1), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT}, // Spruce Sign
			{new ItemStack(Blocks.log, 1, 1), 1, 5, 10}, // Spruce Log
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
                
        
        // --- Grove House --- //
        
        chestGenHooks = ChestGenHooks.getInfo(Reference.VN_GROVE_HOUSE);
        
        // Number of stacks in a chest
        stacks_min=3;
        stacks_max=8;
        
        chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
        
        // Register chest entries: ItemStack, stackMin, stackMax, weight
        
        Block riceCake_HC = Block.getBlockFromName(ModObjects.riceCake_HC);
        
        for (Object[] chestItemObject : new Object[][]{
            {new ItemStack(Items.gold_nugget), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
            {new ItemStack(Blocks.yellow_flower), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2}, // Dandelion
            {new ItemStack(Blocks.red_flower, 1, 8), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT}, // Oxeye Daisy
            {riceCake_HC==null ? null : new ItemStack(riceCake_HC), 1, 4, 10}, // Harvestcraft rice
            {new ItemStack(Items.carrot), 1, 3, 2},
            {new ItemStack(Items.fish, 1, 1), DEFAULT_LOOT_STACK_MINIMUM, 3, 3}, // Raw Salmon
            {new ItemStack(Items.apple), 1, 2, 2},
            {new ItemStack(Items.paper), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 3},
            {new ItemStack(Items.feather), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
            {new ItemStack(Items.emerald), 1, 4, 2},
            {ModObjects.chooseModCherrySapling(), 1, 2, 5},
            {new ItemStack(Items.fish, 1, 3), DEFAULT_LOOT_STACK_MINIMUM, 1, 1}, // Pufferfish
            {new ItemStack(Items.dye, 1, 0), DEFAULT_LOOT_STACK_MINIMUM, 1, 2}, // Ink sac
            {new ItemStack(Items.stick), 2, 2, 5},
        })
        {
            if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
        }
		
		
		// --- Jungle House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_JUNGLE_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.bread), DEFAULT_LOOT_STACK_MINIMUM, 4, 10},
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, 4, 2},
			{ModObjects.chooseModIronNugget(), DEFAULT_LOOT_STACK_MINIMUM, 5, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.sapling, 1, 3), DEFAULT_LOOT_STACK_MINIMUM, 5, 3}, // Jungle Sapling
			{new ItemStack(Blocks.log, 1, 3), DEFAULT_LOOT_STACK_MINIMUM, 5, 10}, // Jungle Log
			{ModObjects.chooseModWoodenSignItem(3), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT}, // Jungle Sign
			{new ItemStack(Blocks.vine), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
			{new ItemStack(Blocks.torch), DEFAULT_LOOT_STACK_MINIMUM, 2, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.feather), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.chicken), DEFAULT_LOOT_STACK_MINIMUM, 2, 3},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Swamp House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_SWAMP_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.bread), DEFAULT_LOOT_STACK_MINIMUM, 4, 10},
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, 4, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.book), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.vine), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
			{new ItemStack(Items.water_bucket), DEFAULT_LOOT_STACK_MINIMUM, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.coal), DEFAULT_LOOT_STACK_MINIMUM, 4, 5},
			{new ItemStack(Items.fish, 1, 0), DEFAULT_LOOT_STACK_MINIMUM, 2, DEFAULT_LOOT_STACK_WEIGHT}, // Raw Cod
			{new ItemStack(Blocks.fence), DEFAULT_LOOT_STACK_MINIMUM, 4, 2}, // Oak Fence
			{new ItemStack(Items.boat), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT}, // Oak Boat
			{ModObjects.chooseModPrismarineShardItemStack(), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		
		// ------------------------------ //
		// --- Specific career chests --- //
		// ------------------------------ //
		
		
		
		// --- Armorer --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_ARMORER);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : ARMORER_CHEST_LOOT_ARRAY)
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Butcher --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_BUTCHER);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.porkchop), 1, 3, 6},
			{new ItemStack(Items.wheat), 1, 3, 6},
			{new ItemStack(Items.beef), 1, 3, 6},
			{ModObjects.chooseModRawMutton(), 1, 3, 6},
			{new ItemStack(Items.coal), 1, 3, 3},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Cartographer --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_CARTOGRAPHER);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.map), 1, 3, 10},
			{new ItemStack(Items.paper), 1, 5, 15},
			{new ItemStack(Items.compass), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 5},
			{new ItemStack(Items.bread), 1, 4, 15},
			{new ItemStack(Items.stick), 1, 2, 5},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Farm --- //
		// Custom by AstroTibs
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_FARM);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.wheat_seeds), DEFAULT_LOOT_STACK_MINIMUM, 5, 5},
			{new ItemStack(Items.potato), DEFAULT_LOOT_STACK_MINIMUM, 5, 2},
			{new ItemStack(Items.carrot), DEFAULT_LOOT_STACK_MINIMUM, 5, 2},
			{ModObjects.chooseModBeetrootSeeds(), DEFAULT_LOOT_STACK_MINIMUM, 5, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.pumpkin_seeds), DEFAULT_LOOT_STACK_MINIMUM, 5, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.reeds), DEFAULT_LOOT_STACK_MINIMUM, 5, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.bucket), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Fisher Cottage --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_FISHER);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.fish), 1, 3, 2}, // Cod
			{new ItemStack(Items.fish, 1, 1), 1, 3, DEFAULT_LOOT_STACK_WEIGHT}, // Salmon
			{new ItemStack(Items.water_bucket), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{ModObjects.chooseModBarrelItem(), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.clay_ball), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.wheat_seeds), 1, 3, 3},
			{new ItemStack(Items.coal), 1, 3, 2},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Fletcher --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_FLETCHER);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.arrow), 1, 3, 2},
			{new ItemStack(Items.feather), 1, 3, 6},
			{new ItemStack(Items.egg), 1, 3, 2},
			{new ItemStack(Items.flint), 1, 3, 6},
			{new ItemStack(Items.stick), 1, 3, 6},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Library --- //
		// Custom by AstroTibs
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_LIBRARY);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		Item dustyBook_LB = FunctionsVN.getItemFromName(ModObjects.dustyBook_LB);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.paper), DEFAULT_LOOT_STACK_MINIMUM, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.dye, 1, 0), DEFAULT_LOOT_STACK_MINIMUM, 3, 6}, // Ink sac
			{new ItemStack(Items.feather), DEFAULT_LOOT_STACK_MINIMUM, 3, 6},
			{new ItemStack(Items.writable_book), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.book), DEFAULT_LOOT_STACK_MINIMUM, 3, 3},
			{new ItemStack(Items.apple), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 15},
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{dustyBook_LB==null ? null : new ItemStack(dustyBook_LB), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2}, // Lost Book
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Mason --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_MASON);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.clay_ball), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.flower_pot), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Blocks.stone), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Blocks.stonebrick), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Items.bread), 1, 4, 4},
			{new ItemStack(Items.dye, 1, 11), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT}, // Dandelion Yellow
			{new ItemStack((Block) ModObjects.chooseModSmoothStoneBlockObject()[0], 1, (Integer) ModObjects.chooseModSmoothStoneBlockObject()[1]), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// --- Shepherd --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_SHEPHERD);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Blocks.wool, 1, 0), 1, 8, 6}, // White
			{new ItemStack(Blocks.wool, 1, 15), 1, 3, 3}, // Black
			{new ItemStack(Blocks.wool, 1, 7), 1, 3, 2}, // Gray
			{new ItemStack(Blocks.wool, 1, 12), 1, 3, 2}, // Brown
			{new ItemStack(Blocks.wool, 1, 8), 1, 3, 2}, // Light Gray
			{new ItemStack(Items.emerald), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.shears), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.wheat), 1, 6, 6},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Tannery --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_TANNERY);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.leather), 1, 3, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.leather_chestplate), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Items.leather_boots), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Items.leather_helmet), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Items.bread), 1, 4, 5},
			{new ItemStack(Items.leather_leggings), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2},
			{new ItemStack(Items.saddle), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.emerald), 1, 4, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Temple --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_TEMPLE);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.redstone), 1, 4, 2},
			{new ItemStack(Items.bread), 1, 4, 7},
			{new ItemStack(Items.rotten_flesh), 1, 4, 7},
			{new ItemStack(Items.dye), 1, 11, DEFAULT_LOOT_STACK_WEIGHT}, // Lapis Lazuli
			{new ItemStack(Items.gold_ingot), 1, 4, DEFAULT_LOOT_STACK_WEIGHT},
			{new ItemStack(Items.emerald), 1, 4, DEFAULT_LOOT_STACK_WEIGHT},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Toolsmith --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.VN_TOOLSMITH);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : TOOLSMITHY_CHEST_LOOT_ARRAY)
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		
		// --- Weaponsmith --- //
		// Contents are identical to vanilla blacksmith chest!
		
		chestGenHooks = ChestGenHooks.getInfo(ChestGenHooks.VILLAGE_BLACKSMITH);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		
		
		// ------------------ //
		// --- Mod chests --- //
		// ------------------ //
		
		
		// === Dragon Quest Respect Mod === //
		
		
		// -- Pawn Shop -- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.DQRM_PAWN_SHOP);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
				
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		String[] pawnShopItemNames = new String[]{
			"ItemDounoturugi", // Copper Sword
			"ItemHeisinoken", // Soldier's Sword
			"ItemReipia", // Rapier
			"ItemHaganenoturugi", // Steel Broadsword
			"ItemMonosasizao", // Bamboo Pole
			"ItemTakenoyari", // Bamboo Lance
			"ItemTetunoyari", // Iron Lance
			"ItemKirapiasu", // Falcon Knife Earring
			"ItemKudamononaifu", // Paring Knife
			"ItemSeinarunaifu", // Divine Dagger
			"ItemTenbinbou", // Carrying Pole
			"ItemHaganenokon", // Steel Bar
			"ItemIsinotume", // Stone Claws
			"ItemMajuunotume", // Beast Claws
			"ItemTekkoukagi", // Razor Claws
			"ItemKonbou", // Oaken Club
			"ItemJaiantokurabu", // Ace of Clubs
			"ItemHaganenoono", // Steel Axe
			"ItemKinoono", // Gold Axe
			"ItemKawanomuti", // Leather Whip
			"ItemIbaranomuti", // Thorn Whip
			"ItemSyotobou", // Short Bow
			"ItemKaryuudonoyumi", // Potshot Bow
			"ItemBumeran", // Boomerang
			"ItemBattlefan", // War Fan
			"ItemTetunoougi", // Iron Fan
			"ItemHanenoougi", // Feather Fan
			"ItemMera", // Frizz Wand
			"ItemGira", // Sizz Wand
			"ItemHyado", // Crack Wand
			"ItemIo", // Bang Wand
			"ItemBagi", // Woosh Wand
			"ItemHoimi", // Heal Wand
			"ItemKiari", // Squelch Wand

			"ItemEmbCivilian", // Gadabout's Guide
			"ItemEmbWarrior", // Warrior's Workbook
			"ItemEmbFighter", // Martial Artist's Manual
			"ItemEmbMagician", // Mage's Manual
			"ItemEmbPriest", // Priest's Primer
			"ItemEmbMerchant", // Merchant's Measure
			"ItemEmbThief", // Thief's Theory
			"ItemEmbFunanori", // Sailor's Scroll
			"ItemEmbHituzikai", // Shepherd's Sheet

			"ItemMigakizuna", // Glass Frit
			"ItemTekkouseki", // Alloyed Iron
			"ItemYougansekinokakera", // Lava Lump
			"ItemAkaisango", // Crimson Coral
			"ItemGamanoabura", // Toad Oil
			"ItemHonehone", // Bone Chimer
			"ItemKimeranotubasa", // Chimera Wing
			"ItemKoumorinohane", // Wing of Bat
			"ItemMajuunokawa", // Magic Beast Hide
			"ItemMidorinokoke", // Emerald Moss
			"ItemNebanebazeri", // Wobbly Jelly
			"ItemNekozuna", // Kitty Litter
			"ItemTiisaitamasii", // Little Soul
			"ItemSiroikaigara", // Seashell
			"ItemSuraimuosyarebana", // Stylish Slime Flower
			"ItemSuraimuzeri", // Slimedrop
			"ItemTukemonoisi", // Flintstone
			"ItemTyounohane", // Butterfly Wing
			"ItemUsaginosippo", // Rabbit's Tail
			"ItemYawarakauru", // Lambswool

			"ItemBuilderDama1", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama2", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama3", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama4", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama5", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama6", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama7", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama8", // Vocation Temple Blueprint Fragment
			"ItemBuilderDama9", // Vocation Temple Blueprint Fragment
		};
		for (String pawnShopItemName : pawnShopItemNames)
		{
			Item pawnShopItem = FunctionsVN.getItemFromName((new StringBuilder()).append(ModObjects.DOM_DQR3).append(":").append(pawnShopItemName).toString());
			if (pawnShopItem != null)
			{
				chestGenHooks.addItem(new WeightedRandomChestContent(new ItemStack(pawnShopItem), 1, 1, 1));
			}
		}
		
		
		// === Growthcraft === //
				
		// --- Apiarist --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.GC_APIARIST);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item bee_Gc = FunctionsVN.getItemFromName(ModObjects.bee_Grc_Be);
		Item emptyHoneycomb_Gc = FunctionsVN.getItemFromName(ModObjects.emptyHoneycomb_Grc_Be);
		Item honeycomb_Gc = FunctionsVN.getItemFromName(ModObjects.honeycomb_Grc_Be);
		Item honey_Gc = FunctionsVN.getItemFromName(ModObjects.honeyJar_Grc_Be);
		Item beeBox_Gc = FunctionsVN.getItemFromName(ModObjects.beeBox_Grc_Be);
		
		for (Object[] chestItemObject : new Object[][]{
			{bee_Gc==null ? null : new ItemStack(bee_Gc), 1, 2, 3},
			{emptyHoneycomb_Gc==null ? null : new ItemStack(emptyHoneycomb_Gc), 1, 3, 5},
			{honeycomb_Gc==null ? null : new ItemStack(honeycomb_Gc), 1, 3, 5},
			{honey_Gc==null ? null : new ItemStack(honey_Gc), 1, 1, 10},
			{beeBox_Gc==null ? null : new ItemStack(beeBox_Gc), 1, 2, 5},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// === Rats === //
				
		// --- Plague Doctor House --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.RATS_PLAGUE_DOCTOR_HOUSE);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=10;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);

		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item rabbit = FunctionsVN.getItemFromName(ModObjects.rabbitRawEF);
		ItemStack mutton = ModObjects.chooseModRawMutton();
		Item contaminatedFood_Rats = FunctionsVN.getItemFromName(ModObjects.contaminatedFood_Rats);
		Block cheese_Rats = Block.getBlockFromName(ModObjects.cheese_Rats);
		Item ratPelt_Rats = FunctionsVN.getItemFromName(ModObjects.ratPelt_Rats);
		Item bundleOfSweetSmellingHerbs_Rats = FunctionsVN.getItemFromName(ModObjects.bundleOfSweetSmellingHerbs_Rats);
		Item oldTreacle_Rats = FunctionsVN.getItemFromName(ModObjects.oldTreacle_Rats);
		Block ratCage_Rats = Block.getBlockFromName(ModObjects.ratCage_Rats);
		Item plaugeLeech_Rats = FunctionsVN.getItemFromName(ModObjects.plagueLeech_Rats);
		Item plagueStew_Rats_Rats = FunctionsVN.getItemFromName(ModObjects.plagueStew_Rats);
		Item purifyingLiquid_Rats_Rats = FunctionsVN.getItemFromName(ModObjects.purifyingLiquid_Rats);
		
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.wheat_seeds), 1, 10, 45}, 
			{new ItemStack(Items.pumpkin_seeds), 1, 10, 35}, 
			{new ItemStack(Items.melon_seeds), 1, 10, 35}, 
			{new ItemStack(Items.feather), 1, 4, 20}, 
			{new ItemStack(Items.string), 1, 4, 20}, 
			{new ItemStack(Items.bone), 1, 4, 10}, 
			{new ItemStack(Items.egg), 1, 4, 5}, 
			{new ItemStack(Items.porkchop), 1, 4, 5}, 
			{new ItemStack(Items.beef), 1, 4, 5}, 
			{new ItemStack(Items.chicken), 1, 4, 5}, 
			{rabbit==null ? null : new ItemStack(rabbit), 1, 4, 5},
			{mutton==null ? null : mutton, 1, 4, 5},
			{new ItemStack(Items.sugar), 1, 2, 9}, 
			{new ItemStack(Items.sign), 1, 3, 10}, 
			{new ItemStack(Items.book), 1, 8, 30}, 
			{contaminatedFood_Rats==null ? null : new ItemStack(contaminatedFood_Rats), 1, 8, 60},
			{new ItemStack(Items.apple), 1, 2, 25},
			{new ItemStack(Blocks.hay_block), 1, 1, 5},
			{new ItemStack(Items.wheat), 1, 4, 45},
			{cheese_Rats==null ? null : new ItemStack(cheese_Rats), 1, 2, 5},
			{ratPelt_Rats==null ? null : new ItemStack(ratPelt_Rats), 1, 2, 15},
			{bundleOfSweetSmellingHerbs_Rats==null ? null : new ItemStack(bundleOfSweetSmellingHerbs_Rats), 1, 3, 60},
			{oldTreacle_Rats==null ? null : new ItemStack(oldTreacle_Rats), 1, 3, 50},
			{ratCage_Rats==null ? null : new ItemStack(ratCage_Rats), 1, 2, 5},
			{plaugeLeech_Rats==null ? null : new ItemStack(plaugeLeech_Rats), 1, 1, 50},
			{plagueStew_Rats_Rats==null ? null : new ItemStack(plagueStew_Rats_Rats), 1, 1, 25},
			{purifyingLiquid_Rats_Rats==null ? null : new ItemStack(purifyingLiquid_Rats_Rats), 1, 1, 15},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// === Thaumcraft === //
		
		// --- Wizard Tower --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER);
		
		// Number of stacks in a chest
		stacks_min=4;
		stacks_max=9;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item blockJar_Thc = FunctionsVN.getItemFromName(ModObjects.blockJar_Thc);
		Item nugget_Thc = FunctionsVN.getItemFromName(ModObjects.ItemNugget_Thc);
		Item resource_Thc = FunctionsVN.getItemFromName(ModObjects.ItemResource_Thc);
		Item shard_Thc = FunctionsVN.getItemFromName(ModObjects.ItemShard_Thc);
		Item thaumonomicon_Thc = FunctionsVN.getItemFromName(ModObjects.ItemThaumonomicon_Thc);
		Item wandcap_Thc = FunctionsVN.getItemFromName(ModObjects.WandCap_Thc);
		
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.glowstone_dust), 1, 3, 3},
			{new ItemStack(Items.glass_bottle), 1, 5, 10},
			{new ItemStack(Items.gold_nugget), 1, 3, 5},
			{new ItemStack(Items.fire_charge), 1, 1, 5},
			{new ItemStack(Items.skull), 1, 1, 3},
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 9), 1, 3, 20}, // 9 is Knowledge Fragment
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 0), 1, 1, 5}, // 0 is Alumentum
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 1), 1, 1, 5}, // 1 is Nitor
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 2), 1, 2, 5}, // 2 is Thaumium Ingot
			{thaumonomicon_Thc==null ? null : new ItemStack(thaumonomicon_Thc), 1, 1, 20}, // Thaumonomicon
			{nugget_Thc==null ? null : new ItemStack(nugget_Thc, DUMMY_STACK_SIZE, 5), 1, 1, 1}, // 5 is Quicksilver droplet
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 3), 1, 1, 1}, // 3 is Quicksilver
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 4), 1, 1, 4}, // 4 is Magic Tallow
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 6), 1, 3, 2}, // 6 is Amber
			{shard_Thc==null ? null : new ItemStack(shard_Thc, DUMMY_STACK_SIZE, 0), 1, 3, 2}, // 0 is Air Shard
			{shard_Thc==null ? null : new ItemStack(shard_Thc, DUMMY_STACK_SIZE, 1), 1, 3, 2}, // 1 is Fire Shard
			{shard_Thc==null ? null : new ItemStack(shard_Thc, DUMMY_STACK_SIZE, 2), 1, 3, 2}, // 2 is Water Shard
			{shard_Thc==null ? null : new ItemStack(shard_Thc, DUMMY_STACK_SIZE, 3), 1, 3, 2}, // 3 is Earth Shard
			{shard_Thc==null ? null : new ItemStack(shard_Thc, DUMMY_STACK_SIZE, 4), 1, 3, 2}, // 4 is Order Shard
			{shard_Thc==null ? null : new ItemStack(shard_Thc, DUMMY_STACK_SIZE, 5), 1, 3, 2}, // 5 is Entropy Shard
			{wandcap_Thc==null ? null : new ItemStack(wandcap_Thc, DUMMY_STACK_SIZE, 0), 2, 2, 10}, // 0 is Iron Cap
			{blockJar_Thc==null ? null : new ItemStack(blockJar_Thc, DUMMY_STACK_SIZE, 0), 1, 1, 3}, // 0 is Warded Jar
			{dustyBook_LB==null ? null : new ItemStack(dustyBook_LB), DEFAULT_LOOT_STACK_MINIMUM, DEFAULT_LOOT_STACK_MAXIMUM, 2}, // Lost Book
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		// --- Special frog --- //
		chestGenHooks = ChestGenHooks.getInfo(Reference.THC_WIZARD_TOWER_MIS_HOP);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=1;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item frogRawHC = FunctionsVN.getItemFromName(ModObjects.frogRaw_HC);
		
		for (Object[] chestItemObject : new Object[][]{
			{frogRawHC==null ? null : new ItemStack(frogRawHC), 1, 1, 1},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// --- Bank --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.THC_BANK);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item baubleBlanks_Thc = FunctionsVN.getItemFromName(ModObjects.ItemBaubleBlanks_Thc);
		
		for (Object[] chestItemObject : new Object[][]{
			{ModObjects.chooseModIronNugget(), 1, 2, 2}, 
			{new ItemStack(Items.iron_ingot), 1, 1, 4}, 
			{new ItemStack(Items.gold_nugget), 1, 3, 5}, 
			{new ItemStack(Items.gold_ingot), 1, 2, 6}, 
//			{new ItemStack(Items.golden_apple), 1, 1, 1}, 
//			{new ItemStack(Items.golden_carrot), 1, 1, 1}, 
			{new ItemStack(Items.emerald), 1, 3, 6}, 
			{new ItemStack(Items.diamond), 1, 1, 1}, 
			{resource_Thc==null ? null : new ItemStack(resource_Thc, DUMMY_STACK_SIZE, 18), 1, 3, 15}, // 18 is Gold Coin
			{nugget_Thc==null ? null : new ItemStack(nugget_Thc, DUMMY_STACK_SIZE, 6), 1, 2, 1}, // 6 is Thaumium Nugget
			{baubleBlanks_Thc==null ? null : new ItemStack(baubleBlanks_Thc, DUMMY_STACK_SIZE, 1), 1, 1, 2}, // 1 is Mundane Ring
//			{resource_Thc==null ? null : new ItemStack(baubleBlanks_Thc, DUMMY_STACK_SIZE, 2), 1, 1, 1}, // 2 is Mundane Belt
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// === Witchery === //
		
		// --- Witch Shack --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.WY_WITCH_SHACK);
		
		// Number of stacks in a chest
		stacks_min=1;
		stacks_max=3;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item ingredient_Wy = FunctionsVN.getItemFromName(ModObjects.ingredient_Wy);
		
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.glass_bottle), 1, 1, 10}, 
			{new ItemStack(Items.bread), 1, 3, 15},  
			{new ItemStack(Items.apple), 1, 3, 15},  
			{new ItemStack(Items.cooked_fished), 1, 3, 10},  
			{new ItemStack(Blocks.sapling, DUMMY_STACK_SIZE, 1), 1, 1, 15},  
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 63), 1, 3, 15}, // 63 is Rowan Berries
			{new ItemStack(Items.iron_shovel), 1, 1, 5},  
			{new ItemStack(Items.iron_pickaxe), 1, 1, 5},  
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// --- Apothecary --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.WY_APOTHECARY);
		
		// Number of stacks in a chest
		stacks_min=2;
		stacks_max=5;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		Item waterDiviner_Wy = FunctionsVN.getItemFromName(ModObjects.waterDiviner_Wy);
		Item poppet_Wy = FunctionsVN.getItemFromName(ModObjects.poppet_Wy);
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.diamond), 1, 2, 3},
			{new ItemStack(Items.glass_bottle), 1, 10, 10},
			{new ItemStack(Items.gold_ingot), 1, 3, 5},
			{new ItemStack(Items.bread), 1, 3, 15},
			{new ItemStack(Items.apple), 1, 3, 15},
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 14), 1, 5, 5}, // 14 is Mutandis
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 24), 1, 5, 5}, // 24 is Wool of Bat
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 25), 1, 5, 5}, // 25 is Tongue of Dog
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 63), 1, 5, 5}, // 63 is Rowan Berries
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 66), 1, 1, 3}, // 66 is Spectral Dust
			{new ItemStack(Items.clay_ball), 4, 10, 6},
			{new ItemStack(Items.skull), 1, 1, 1},
			{new ItemStack(Blocks.sapling, DUMMY_STACK_SIZE, 0), 3, 7, 5},
			{waterDiviner_Wy==null ? null : new ItemStack(waterDiviner_Wy, DUMMY_STACK_SIZE, 0), 1, 1, 1},
			{poppet_Wy==null ? null : new ItemStack(poppet_Wy, DUMMY_STACK_SIZE, 3), 1, 1, 1}, // 3 = Fire Protection Poppet
			{poppet_Wy==null ? null : new ItemStack(poppet_Wy, DUMMY_STACK_SIZE, 8), 1, 1, 1}, // 8 = Voodoo Poppet
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		
		// --- Book Store --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.WY_BOOK_STORE);
		
		// Number of stacks in a chest
		stacks_min=5;
		stacks_max=10;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
		
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.book), 1, 1, 1},
			{ingredient_Wy==null ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 160), 1, 1, 3}, // 160 is Torn Page
			// Suppress Torn Page if this option is on
			{ingredient_Wy==null || ModComponentConfigHandler.witcherySuppressVampireBook ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 160), 1, 1, 2}, // 160 is Torn Page
			{ingredient_Wy==null || ModComponentConfigHandler.witcherySuppressVampireBook ? null : new ItemStack(ingredient_Wy, DUMMY_STACK_SIZE, 160), 1, 1, 1}, // 160 is Torn Page
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
		
		// Now, add all books from the configs
		String[] townBooksStringList = ModConfigs.witcheryTownBooks;
		if (townBooksStringList!=null)
		{
			for(int i = 0; i < townBooksStringList.length; i++)
	        {
	        	String townBookString = townBooksStringList[i].trim();

				try
				{
					String parseBookString = townBookString;
					int meta = 0;
					
					// If there is a comma, interpret this as a separator for the meta value
					int comma_position = townBookString.lastIndexOf(44);
					if(comma_position >= 0)
					{
						parseBookString = townBookString.substring(0, comma_position);
						String item = townBookString.substring(comma_position + 1);
						meta = Integer.parseInt(item);
					}
					
					Item item = FunctionsVN.getItemFromName(parseBookString);
					if(item != null) {chestGenHooks.addItem(new WeightedRandomChestContent(item, meta, 1, 1, 1));}
				}
				catch (Throwable throwable) {}
	        }
		}
        
		
		// --- Keep --- //
		
		chestGenHooks = ChestGenHooks.getInfo(Reference.WY_KEEP);
		
		// Number of stacks in a chest
		stacks_min=3;
		stacks_max=8;
		
		chestGenHooks.setMin(stacks_min); chestGenHooks.setMax(stacks_max+1);
				
		// Register chest entries: ItemStack, stackMin, stackMax, weight
		for (Object[] chestItemObject : new Object[][]{
			{new ItemStack(Items.gold_ingot), 1, 6, 10}, 
			{new ItemStack(Items.gold_nugget), 1, 15, 20}, 
			{new ItemStack(Items.golden_axe), 1, 1, 5}, 
			{new ItemStack(Items.golden_sword), 1, 1, 5}, 
			{new ItemStack(Items.golden_chestplate), 1, 1, 5}, 
			{new ItemStack(Items.golden_helmet), 1, 1, 5}, 
			{new ItemStack(Items.golden_leggings), 1, 1, 5}, 
			{new ItemStack(Items.golden_boots), 1, 1, 5}, 
			{new ItemStack(Items.diamond_horse_armor), 1, 1, 1}, 
			{new ItemStack(Items.golden_horse_armor), 1, 1, 1},
		})
		{
			if (chestItemObject[0] != null) {chestGenHooks.addItem(new WeightedRandomChestContent((ItemStack)chestItemObject[0], (Integer)chestItemObject[1], (Integer)chestItemObject[2], (Integer)chestItemObject[3]));}
		}
	}
	
	public static String getGenericLootForVillageType(FunctionsVN.VillageType villageType)
	{
		switch (villageType)
		{
		default:
		case PLAINS:  return Reference.VN_PLAINS_HOUSE;
		case DESERT:  return Reference.VN_DESERT_HOUSE;
		case TAIGA:   return Reference.VN_TAIGA_HOUSE;
		case SAVANNA: return Reference.VN_SAVANNA_HOUSE;
		case SNOWY:   return Reference.VN_SNOWY_HOUSE;
		case JUNGLE:  return Reference.VN_JUNGLE_HOUSE;
		case SWAMP:   return Reference.VN_SWAMP_HOUSE;
        case GROVE:   return Reference.VN_GROVE_HOUSE;
		}
	}
}
