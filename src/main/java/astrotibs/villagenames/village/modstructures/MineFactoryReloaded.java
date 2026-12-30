package astrotibs.villagenames.village.modstructures;

import java.util.Arrays;
import java.util.List;

import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.village.modstructures.blueprint.Blueprint.Token;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintBuildings.Building;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintComponent;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

/** Village versions of the zoologist's house of MineFactory Reloaded */
public class MineFactoryReloaded
{
	public static final String MOD_ID = "MineFactoryReloaded";
	public static final String CATEGORY = "minefactory reloaded";
	
	private static final int FARMER = 0;
	private static final int RAW_MEAT_BLOCK = 12; // Metadata
	
	private static float meatBenchChance = 0.1F;
	
	public static final List<Building> BUILDINGS = Arrays.asList(
			new Building(MOD_ID, CATEGORY, "Zoologist's House", "powercrystals.minefactoryreloaded.setup.village.ComponentZoologistHouse", "20, 1, 0, 1, 0")
				.with(VillageType.PLAINS, "MFPlZooHs", PlainsZoologistHouse::new)
				.with(VillageType.DESERT, "MFDeZooHs", DesertZoologistHouse::new)
				.with(VillageType.TAIGA, "MFTaZooHs", TaigaZoologistHouse::new)
				.with(VillageType.SAVANNA, "MFSaZooHs", SavannaZoologistHouse::new)
				.with(VillageType.SNOWY, "MFSnZooHs", SnowyZoologistHouse::new)
				.with(VillageType.JUNGLE, "MFJuZooHs", JungleZoologistHouse::new)
				.with(VillageType.SWAMP, "MFSwZooHs", SwampZoologistHouse::new)
				.with(VillageType.GROVE, "MFGrZooHs", GroveZoologistHouse::new)
			);
	
	public static void loadConfig(Configuration config)
	{
		meatBenchChance = config.getFloat("Meat bench chance", CATEGORY, 0.1F, 0F, 1F, "How often the zoologist has a block of raw meat in place of a crafting table.");
	}
	
	/** The profession that MineFactory Reloaded gives its zoologist, or a farmer if there is none */
	private static int zoologist()
	{
		try
		{
			Property id = (Property)Class.forName("powercrystals.minefactoryreloaded.setup.MFRConfig").getField("zoolologistEntityId").get(null);
			if (VillagerRegistry.getRegisteredVillagers().contains(id.getInt())) {return id.getInt();}
		}
		catch (Exception e) {LogHelper.warn("Couldn't find the zoologist of MineFactory Reloaded: " + e);}
		return FARMER;
	}
	
	
	// --- Zoologist's House --- //
	
	private abstract static class ZoologistHouse extends BlueprintComponent
	{
		@Override protected int villagerProfession() {return zoologist();}
		
		@Override
		protected void placeSpecial(World world, Token token, int x, int y, int z)
		{
			if (!token.args[0].equals("bench")) {super.placeSpecial(world, token, x, y, z); return;}
			
			Block brick = GameRegistry.findBlock(MOD_ID, "brick");
			if (brick != null && this.randomAt(world, x, y, z).nextFloat() < meatBenchChance) {world.setBlock(x, y, z, brick, RAW_MEAT_BLOCK, 2);}
			else {this.setBiomeBlock(world, Blocks.crafting_table, 0, x, y, z);}
		}
	}
	
	public static class PlainsZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/plains_zoologist_house";}}
	public static class DesertZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/desert_zoologist_house";}}
	public static class TaigaZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/taiga_zoologist_house";}}
	public static class SavannaZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/savanna_zoologist_house";}}
	public static class SnowyZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/snowy_zoologist_house";}}
	public static class JungleZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/jungle_zoologist_house";}}
	public static class SwampZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/swamp_zoologist_house";}}
	public static class GroveZoologistHouse extends ZoologistHouse {@Override protected String blueprintName() {return "minefactoryreloaded/grove_zoologist_house";}}
}
