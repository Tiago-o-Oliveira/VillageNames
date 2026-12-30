package astrotibs.villagenames.village.modstructures;

import java.util.Arrays;
import java.util.List;

import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.village.modstructures.blueprint.Blueprint.Token;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintBuildings.Building;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintComponent;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraftforge.common.config.Configuration;

/** Village versions of the tool workshop and the smeltery of Tinkers' Construct */
public class TinkersConstruct
{
	public static final String MOD_ID = "TConstruct";
	public static final String CATEGORY = "tinkers construct";
	
	private static final int TINKER_VILLAGER = 78943; // Fixed in Tinkers' Construct
	private static final int BLACKSMITH = 3, TOOLSMITH = 3;
	
	private static boolean smelteryController = true;
	private static boolean smelteryVillager = true;
	
	public static final List<Building> BUILDINGS = Arrays.asList(
			new Building(MOD_ID, CATEGORY, "Tool Workshop", "tconstruct.world.village.ComponentToolWorkshop", "30, 1, 0, 1, 3")
				.with(VillageType.PLAINS, "TCPlToolW", PlainsToolWorkshop::new)
				.with(VillageType.DESERT, "TCDeToolW", DesertToolWorkshop::new)
				.with(VillageType.TAIGA, "TCTaToolW", TaigaToolWorkshop::new)
				.with(VillageType.SAVANNA, "TCSaToolW", SavannaToolWorkshop::new)
				.with(VillageType.SNOWY, "TCSnToolW", SnowyToolWorkshop::new)
				.with(VillageType.JUNGLE, "TCJuToolW", JungleToolWorkshop::new)
				.with(VillageType.SWAMP, "TCSwToolW", SwampToolWorkshop::new)
				.with(VillageType.GROVE, "TCGrToolW", GroveToolWorkshop::new),
			new Building(MOD_ID, CATEGORY, "Smeltery", "tconstruct.world.village.ComponentSmeltery", "9, 0, 1, 0, 1")
				.with(VillageType.PLAINS, "TCPlSmelt", PlainsSmeltery::new)
				.with(VillageType.DESERT, "TCDeSmelt", DesertSmeltery::new)
				.with(VillageType.TAIGA, "TCTaSmelt", TaigaSmeltery::new)
				.with(VillageType.SAVANNA, "TCSaSmelt", SavannaSmeltery::new)
				.with(VillageType.SNOWY, "TCSnSmelt", SnowySmeltery::new)
				.with(VillageType.JUNGLE, "TCJuSmelt", JungleSmeltery::new)
				.with(VillageType.SWAMP, "TCSwSmelt", SwampSmeltery::new)
				.with(VillageType.GROVE, "TCGrSmelt", GroveSmeltery::new)
			);
	
	public static void loadConfig(Configuration config)
	{
		smelteryController = config.getBoolean("Smeltery controller", CATEGORY, true,
				"Build the village smeltery with its controller and seared tank, so that it only needs fuel. Set to false for the bare basin that Tinkers' Construct builds.");
		smelteryVillager = config.getBoolean("Smeltery villager", CATEGORY, true, "A villager works at the smeltery.");
	}
	
	/** The tinker, or a toolsmith if Tinkers' Construct doesn't add its villager */
	private static int tinker() {return isTinkerRegistered() ? TINKER_VILLAGER : BLACKSMITH;}
	private static int tinkerCareer() {return isTinkerRegistered() ? 0 : TOOLSMITH;}
	private static boolean isTinkerRegistered() {return VillagerRegistry.getRegisteredVillagers().contains(TINKER_VILLAGER);}
	
	
	// --- Tool Workshop --- //
	
	private abstract static class ToolWorkshop extends BlueprintComponent
	{
		@Override protected int villagerProfession() {return tinker();}
		@Override protected int villagerCareer() {return tinkerCareer();}
	}
	
	public static class PlainsToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/plains_tool_workshop";}}
	public static class DesertToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/desert_tool_workshop";}}
	public static class TaigaToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/taiga_tool_workshop";}}
	public static class SavannaToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/savanna_tool_workshop";}}
	public static class SnowyToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/snowy_tool_workshop";}}
	public static class JungleToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/jungle_tool_workshop";}}
	public static class SwampToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/swamp_tool_workshop";}}
	public static class GroveToolWorkshop extends ToolWorkshop {@Override protected String blueprintName() {return "tinkersconstruct/grove_tool_workshop";}}
	
	
	// --- Smeltery --- //
	
	private abstract static class Smeltery extends BlueprintComponent
	{
		private static final Token SEARED_BRICKS = new Token("mod:TConstruct.Smeltery:2");
		
		@Override protected int villagerProfession() {return smelteryVillager ? tinker() : -1;}
		@Override protected int villagerCareer() {return tinkerCareer();}
		
		@Override
		protected Token adjustToken(Token token)
		{
			if (smelteryController) {return token;}
			boolean isController = token.kind.equals("modfacing") && token.args[0].equals("TConstruct.Smeltery") && token.args[1].equals("0");
			boolean isTank = token.kind.equals("mod") && token.args[0].equals("TConstruct.LavaTank");
			return isController || isTank ? SEARED_BRICKS : token;
		}
	}
	
	public static class PlainsSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/plains_smeltery";}}
	public static class DesertSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/desert_smeltery";}}
	public static class TaigaSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/taiga_smeltery";}}
	public static class SavannaSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/savanna_smeltery";}}
	public static class SnowySmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/snowy_smeltery";}}
	public static class JungleSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/jungle_smeltery";}}
	public static class SwampSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/swamp_smeltery";}}
	public static class GroveSmeltery extends Smeltery {@Override protected String blueprintName() {return "tinkersconstruct/grove_smeltery";}}
}
