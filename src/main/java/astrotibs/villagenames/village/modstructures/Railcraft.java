package astrotibs.villagenames.village.modstructures;

import java.util.Arrays;
import java.util.List;

import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.village.modstructures.blueprint.Blueprint.Token;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintBuildings.Building;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintComponent;
import cpw.mods.fml.common.registry.VillagerRegistry;
import mods.railcraft.api.tracks.ITrackReversable;
import mods.railcraft.common.blocks.RailcraftBlocks;
import mods.railcraft.common.blocks.machine.alpha.EnumMachineAlpha;
import mods.railcraft.common.blocks.machine.beta.EnumMachineBeta;
import mods.railcraft.common.blocks.tracks.EnumTrack;
import mods.railcraft.common.blocks.tracks.TileTrack;
import mods.railcraft.common.blocks.tracks.TrackTools;
import mods.railcraft.common.core.RailcraftConfig;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.FluidContainerRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidHandler;

/** Village versions of the train workshop of Railcraft */
public class Railcraft
{
	public static final String MOD_ID = "Railcraft";
	public static final String CATEGORY = "railcraft";
	
	private static final int BLACKSMITH = 3, TOOLSMITH = 3;
	
	public static final List<Building> BUILDINGS = Arrays.asList(
			new Building(MOD_ID, CATEGORY, "Train Workshop", "mods.railcraft.common.worldgen.ComponentWorkshop", "3, 0, 1, 0, 1")
				.with(VillageType.PLAINS, "RCPlTrain", PlainsTrainWorkshop::new)
				.with(VillageType.DESERT, "RCDeTrain", DesertTrainWorkshop::new)
				.with(VillageType.TAIGA, "RCTaTrain", TaigaTrainWorkshop::new)
				.with(VillageType.SAVANNA, "RCSaTrain", SavannaTrainWorkshop::new)
				.with(VillageType.SNOWY, "RCSnTrain", SnowyTrainWorkshop::new)
				.with(VillageType.JUNGLE, "RCJuTrain", JungleTrainWorkshop::new)
				.with(VillageType.SWAMP, "RCSwTrain", SwampTrainWorkshop::new)
				.with(VillageType.GROVE, "RCGrTrain", GroveTrainWorkshop::new)
			);
	
	
	// --- Train Workshop --- //
	
	private abstract static class TrainWorkshop extends BlueprintComponent
	{
		// The trackman, or a toolsmith if Railcraft's village content is off and its villager isn't registered
		@Override protected int villagerProfession() {return isTrackmanRegistered() ? Machines.trackman() : BLACKSMITH;}
		@Override protected int villagerCareer() {return isTrackmanRegistered() ? 0 : TOOLSMITH;}
		private static boolean isTrackmanRegistered() {return VillagerRegistry.getRegisteredVillagers().contains(Machines.trackman());}
		
		@Override
		protected void placeSpecial(World world, Token token, int x, int y, int z)
		{
			switch (token.args[0])
			{
				case "buffer":         Machines.placeBufferStop(world, this.side(token.args[1]), x, y, z); return;
				case "rollingmachine": Machines.placeRollingMachine(world, x, y, z); return;
				case "engine":         Machines.placeEngine(world, this.side(token.args[1]), x, y, z); return;
				default:               super.placeSpecial(world, token, x, y, z);
			}
		}
	}
	
	/** Kept apart, so that Railcraft's classes only load when Railcraft is there */
	private static class Machines
	{
		static int trackman() {return RailcraftConfig.villagerID();}
		
		/** @param outward the world side that the end of the track faces */
		static void placeBufferStop(World world, int outward, int x, int y, int z)
		{
			int meta = outward < 4 ? 0 : 1; // Along z, or along x
			if (!EnumTrack.BUFFER_STOP.isEnabled())
			{
				world.setBlock(x, y, z, Blocks.rail, meta, 2);
				return;
			}
			TileTrack track = TrackTools.placeTrack(EnumTrack.BUFFER_STOP.getTrackSpec(), world, x, y, z, meta);
			((ITrackReversable)track.getTrackInstance()).setReversed(outward == 3 || outward == 4);
		}
		
		static void placeRollingMachine(World world, int x, int y, int z)
		{
			if (EnumMachineAlpha.ROLLING_MACHINE.isAvaliable()) {place(world, RailcraftBlocks.getBlockMachineAlpha(), EnumMachineAlpha.ROLLING_MACHINE.ordinal(), x, y, z);}
			else {world.setBlock(x, y, z, Blocks.crafting_table, 0, 2);}
		}
		
		/** A hobby steam engine with some water, next to the rolling machine that it powers */
		static void placeEngine(World world, int machineSide, int x, int y, int z)
		{
			boolean isNeeded = RailcraftConfig.machinesRequirePower() && EnumMachineAlpha.ROLLING_MACHINE.isAvaliable();
			if (!isNeeded || !EnumMachineBeta.ENGINE_STEAM_HOBBY.isAvaliable()) {return;}
			
			TileEntity engine = place(world, RailcraftBlocks.getBlockMachineBeta(), EnumMachineBeta.ENGINE_STEAM_HOBBY.ordinal(), x, y, z);
			if (engine == null) {return;}
			// The engine can't look for the machine by itself: that may stand in a chunk that has yet to be built
			NBTTagCompound tag = new NBTTagCompound();
			engine.writeToNBT(tag);
			tag.setByte("direction", (byte)machineSide);
			engine.readFromNBT(tag);
			((IFluidHandler)engine).fill(ForgeDirection.UP, new FluidStack(FluidRegistry.WATER, 4*FluidContainerRegistry.BUCKET_VOLUME), true);
			engine.markDirty();
		}
		
		private static TileEntity place(World world, Block block, int meta, int x, int y, int z)
		{
			world.setBlock(x, y, z, block, meta, 2);
			return world.getTileEntity(x, y, z);
		}
	}
	
	public static class PlainsTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/plains_train_workshop";}}
	public static class DesertTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/desert_train_workshop";}}
	public static class TaigaTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/taiga_train_workshop";}}
	public static class SavannaTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/savanna_train_workshop";}}
	public static class SnowyTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/snowy_train_workshop";}}
	public static class JungleTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/jungle_train_workshop";}}
	public static class SwampTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/swamp_train_workshop";}}
	public static class GroveTrainWorkshop extends TrainWorkshop {@Override protected String blueprintName() {return "railcraft/grove_train_workshop";}}
}
