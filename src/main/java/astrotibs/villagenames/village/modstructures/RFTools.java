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
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.config.Configuration;

/** Village versions of the dimlet trader's house of RFTools */
public class RFTools
{
	public static final String MOD_ID = "rftools";
	public static final String CATEGORY = "rftools";
	
	private static final int LIBRARIAN = 1;
	private static final int MODE_IDLE = 0, MODE_LOOP = 2; // Idle waits for a redstone signal
	
	private static int sequencerDelay = 5;
	
	public static final List<Building> BUILDINGS = Arrays.asList(
			new Building(MOD_ID, CATEGORY, "Dimlet Trader's House", "mcjty.rftools.village.VillagePiece", "4, 0, 1, 0, 1")
				.with(VillageType.PLAINS, "RFPlDimlt", PlainsDimletHouse::new)
				.with(VillageType.DESERT, "RFDeDimlt", DesertDimletHouse::new)
				.with(VillageType.TAIGA, "RFTaDimlt", TaigaDimletHouse::new)
				.with(VillageType.SAVANNA, "RFSaDimlt", SavannaDimletHouse::new)
				.with(VillageType.SNOWY, "RFSnDimlt", SnowyDimletHouse::new)
				.with(VillageType.JUNGLE, "RFJuDimlt", JungleDimletHouse::new)
				.with(VillageType.SWAMP, "RFSwDimlt", SwampDimletHouse::new)
				.with(VillageType.GROVE, "RFGrDimlt", GroveDimletHouse::new)
			);
	
	public static void loadConfig(Configuration config)
	{
		sequencerDelay = config.getInt("Sequencer delay", CATEGORY, 5, 0, 1200, "Ticks between the steps of the sequencers that blink the lamps in the dimlet trader's house. At 0 they wait for a redstone signal.");
	}
	
	/** The profession that RFTools gives its dimlet trader, or a librarian if that is turned off */
	private static int dimletTrader()
	{
		try
		{
			int id = Class.forName("mcjty.rftools.GeneralConfiguration").getField("villagerId").getInt(null);
			if (VillagerRegistry.getRegisteredVillagers().contains(id)) {return id;}
		}
		catch (Exception e) {LogHelper.warn("Couldn't find the villager of RFTools: " + e);}
		return LIBRARIAN;
	}
	
	
	// --- Dimlet Trader's House --- //
	
	private abstract static class DimletHouse extends BlueprintComponent
	{
		@Override protected int villagerProfession() {return dimletTrader();}
		
		@Override
		protected void placeSpecial(World world, Token token, int x, int y, int z)
		{
			if (!token.args[0].equals("sequencer")) {super.placeSpecial(world, token, x, y, z); return;}
			
			Block sequencer = GameRegistry.findBlock(MOD_ID, "sequencerBlock");
			if (sequencer == null) {return;}
			// The metadata counts the sides from north, and holds the input, across from the output
			int input = this.side(token.args[1]) ^ 1;
			world.setBlock(x, y, z, sequencer, input-2, 2);
			TileEntity tileEntity = world.getTileEntity(x, y, z);
			if (tileEntity == null) {return;}
			
			NBTTagCompound tag = new NBTTagCompound();
			tileEntity.writeToNBT(tag);
			tag.setLong("bits", this.randomAt(world, x, y, z).nextLong());
			tag.setInteger("mode", sequencerDelay > 0 ? MODE_LOOP : MODE_IDLE);
			tag.setInteger("delay", Math.max(sequencerDelay, 1));
			tileEntity.readFromNBT(tag);
			tileEntity.markDirty();
		}
	}
	
	public static class PlainsDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/plains_dimlet_house";}}
	public static class DesertDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/desert_dimlet_house";}}
	public static class TaigaDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/taiga_dimlet_house";}}
	public static class SavannaDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/savanna_dimlet_house";}}
	public static class SnowyDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/snowy_dimlet_house";}}
	public static class JungleDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/jungle_dimlet_house";}}
	public static class SwampDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/swamp_dimlet_house";}}
	public static class GroveDimletHouse extends DimletHouse {@Override protected String blueprintName() {return "rftools/grove_dimlet_house";}}
}
