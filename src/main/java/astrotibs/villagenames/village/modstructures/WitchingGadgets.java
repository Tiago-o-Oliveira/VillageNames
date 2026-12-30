package astrotibs.villagenames.village.modstructures;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintBuildings.Building;
import astrotibs.villagenames.village.modstructures.blueprint.BlueprintComponent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

/** Village versions of the photographer's workshop of Witching Gadgets */
public class WitchingGadgets
{
	public static final String MOD_ID = "WitchingGadgets";
	public static final String CATEGORY = "witching gadgets";
	private static final String ORIGINAL_CLASS = "witchinggadgets.common.world.VillageComponentPhotoshop";
	private static final int DEVELOPED_PHOTO = 10;
	
	public static final List<Building> BUILDINGS = Arrays.asList(
			new Building(MOD_ID, CATEGORY, "Photographer's Workshop", ORIGINAL_CLASS, "15, 1, 0, 1, 1")
				.with(VillageType.PLAINS, "WGPlPhoto", PlainsPhotoWorkshop::new)
				.with(VillageType.DESERT, "WGDePhoto", DesertPhotoWorkshop::new)
				.with(VillageType.TAIGA, "WGTaPhoto", TaigaPhotoWorkshop::new)
				.with(VillageType.SAVANNA, "WGSaPhoto", SavannaPhotoWorkshop::new)
				.with(VillageType.SNOWY, "WGSnPhoto", SnowyPhotoWorkshop::new)
				.with(VillageType.JUNGLE, "WGJuPhoto", JunglePhotoWorkshop::new)
				.with(VillageType.SWAMP, "WGSwPhoto", SwampPhotoWorkshop::new)
				.with(VillageType.GROVE, "WGGrPhoto", GrovePhotoWorkshop::new)
			);
	
	
	// --- Photographer's Workshop --- //
	
	private abstract static class PhotoWorkshop extends BlueprintComponent
	{
		/** A photograph of a creature, taken from the same draw as the original building's */
		@Override
		protected ItemStack framedItem(World world, Random random)
		{
			Item material = GameRegistry.findItem(MOD_ID, "item.WG_Material");
			if (material == null) {return null;}
			ItemStack photo = new ItemStack(material, 1, DEVELOPED_PHOTO);
			NBTTagCompound tag = new NBTTagCompound();
			try
			{
				Class<?> original = Class.forName(ORIGINAL_CLASS);
				Object scan = original.getMethod("getRandomScan", World.class, Random.class).invoke(original.newInstance(), world, random);
				if (scan != null)
				{
					Method toNBT = Class.forName("witchinggadgets.common.util.Utilities").getMethod("writeScanResultToNBT", scan.getClass());
					tag.setTag("scanResult", (NBTTagCompound)toNBT.invoke(null, scan));
				}
			}
			catch (Exception e) {LogHelper.warn("Couldn't develop a photograph for the photographer's workshop: " + e);}
			photo.setTagCompound(tag);
			return photo;
		}
	}
	
	public static class PlainsPhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/plains_photo_workshop";}}
	public static class DesertPhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/desert_photo_workshop";}}
	public static class TaigaPhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/taiga_photo_workshop";}}
	public static class SavannaPhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/savanna_photo_workshop";}}
	public static class SnowyPhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/snowy_photo_workshop";}}
	public static class JunglePhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/jungle_photo_workshop";}}
	public static class SwampPhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/swamp_photo_workshop";}}
	public static class GrovePhotoWorkshop extends PhotoWorkshop {@Override protected String blueprintName() {return "witchinggadgets/grove_photo_workshop";}}
}
