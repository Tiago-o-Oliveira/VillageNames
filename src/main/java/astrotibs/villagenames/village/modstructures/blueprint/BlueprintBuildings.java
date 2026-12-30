package astrotibs.villagenames.village.modstructures.blueprint;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

import astrotibs.villagenames.VillageNames;
import astrotibs.villagenames.config.village.ModComponentConfigHandler;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.utility.FunctionsVN.VillageType;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import astrotibs.villagenames.village.StructureVillageVN;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.modstructures.Forestry;
import astrotibs.villagenames.village.modstructures.MineFactoryReloaded;
import astrotibs.villagenames.village.modstructures.RFTools;
import astrotibs.villagenames.village.modstructures.Railcraft;
import astrotibs.villagenames.village.modstructures.TinkersConstruct;
import astrotibs.villagenames.village.modstructures.WitchingGadgets;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.VillagerRegistry.IVillageCreationHandler;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces.PieceWeight;
import net.minecraft.world.gen.structure.StructureVillagePieces.Start;
import net.minecraftforge.common.config.Configuration;

/**
 * The mod buildings that are made from blueprints: their config options and their registration.
 * To add one, give it a {@link Building} with a class and a blueprint per village type, and add it to {@link #ALL}.
 */
public class BlueprintBuildings
{
	/** One building of another mod, in a version for each village type */
	public static class Building
	{
		public final String modId, category, title;
		final String originalClass;
		final String originalStats;
		final List<Variant> variants = new ArrayList<Variant>();
		public boolean replaceOriginal = true;
		
		/**
		 * @param originalClass the mod's own building, which these replace
		 * @param originalStats the original's weight, and its smallest and largest number per village as "weight, a, b, c, d" for a*size+b to c*size+d
		 */
		public Building(String modId, String category, String title, String originalClass, String originalStats)
		{
			this.modId = modId;
			this.category = category;
			this.title = title;
			this.originalClass = originalClass;
			this.originalStats = originalStats;
		}
		
		/** @param structureId the name in saved worlds. It must be unique and must never change. */
		public Building with(VillageType villageType, String structureId, Supplier<? extends BlueprintComponent> constructor)
		{
			this.variants.add(new Variant(villageType, structureId, constructor));
			return this;
		}
		
		public List<Variant> variants() {return this.variants;}
		
		void loadConfig(Configuration config)
		{
			this.replaceOriginal = config.getBoolean("Replace original " + this.title, this.category, true,
					"Replace the mod's own " + this.title + " with one that suits each village type. Set to false to get the original back.");
			if (this.replaceOriginal) {ModComponentConfigHandler.disallowedModComponents.add(this.originalClass);}
			
			ArrayList<Double> defaults = new ArrayList<Double>();
			for (String value : this.originalStats.split(Reference.COMMA)) {defaults.add(Double.parseDouble(value.trim()));}
			
			for (Variant variant : this.variants)
			{
				String className = variant.componentClass.getName();
				String typeName = variant.villageType.toString().toLowerCase();
				StructureVillageVN.MODERN_VANILLA_COMPONENT_VILLAGE_TYPE_DEFAULTS.add(className + "|" + typeName);
				String stats = config.getString(ModComponentConfigHandler.SPAWN_STATS + typeName.substring(0, 1).toUpperCase() + typeName.substring(1) + " " + this.title, this.category,
						VillageGeneratorConfigHandler.convertDoubleArrayToString(defaults),
						VillageGeneratorConfigHandler.Class_COLON + className
						+ ModComponentConfigHandler.NEWLINE_ORIGINAL_MOD_SPAWN_STATS + this.originalStats + VillageGeneratorConfigHandler.NEWLINE);
				variant.stats = VillageGeneratorConfigHandler.parseDoubleArray(stats, defaults);
			}
		}
	}
	
	/** A building's version for one village type */
	public static class Variant implements IVillageCreationHandler
	{
		public final VillageType villageType;
		public final String structureId;
		private final Supplier<? extends BlueprintComponent> constructor;
		private final Class<? extends BlueprintComponent> componentClass;
		private List<Double> stats;
		
		Variant(VillageType villageType, String structureId, Supplier<? extends BlueprintComponent> constructor)
		{
			this.villageType = villageType;
			this.structureId = structureId;
			this.constructor = constructor;
			this.componentClass = constructor.get().getClass();
		}
		
		public BlueprintComponent create() {return this.constructor.get();}
		
		@Override
		public Class<?> getComponentClass() {return this.componentClass;}
		
		@Override
		public PieceWeight getVillagePieceWeight(Random random, int villageSize)
		{
			int least = roundRandomly(villageSize*this.stats.get(1) + this.stats.get(2), random);
			int most = roundRandomly(villageSize*this.stats.get(3) + this.stats.get(4), random);
			return new PieceWeight(this.componentClass, roundRandomly(this.stats.get(0), random), MathHelper.getRandomIntegerInRange(random, least, most));
		}
		
		@SuppressWarnings("rawtypes")
		@Override
		public Object buildComponent(PieceWeight villagePiece, Start startPiece, List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
		{
			if (!(startPiece instanceof StartVN)) {return null;}
			BlueprintComponent component = this.create();
			Blueprint blueprint = component.blueprint();
			StructureBoundingBox box = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, 0, blueprint.width, blueprint.height, blueprint.depth, horizIndex);
			if (!BlueprintComponent.fits(box) || StructureComponent.findIntersecting(pieces, box) != null) {return null;}
			component.init((StartVN)startPiece, box, horizIndex);
			return component;
		}
		
		/** Rounds down or up, with the fraction as the chance of rounding up */
		private static int roundRandomly(double value, Random random)
		{
			return MathHelper.floor_double(value) + (random.nextDouble() < value%1 ? 1 : 0);
		}
	}
	
	public static final List<Building> ALL = new ArrayList<Building>();
	static
	{
		ALL.addAll(TinkersConstruct.BUILDINGS);
		ALL.addAll(WitchingGadgets.BUILDINGS);
		ALL.addAll(Railcraft.BUILDINGS);
		ALL.addAll(Forestry.BUILDINGS);
		ALL.addAll(MineFactoryReloaded.BUILDINGS);
		ALL.addAll(RFTools.BUILDINGS);
	}
	
	public static void loadConfig(Configuration config)
	{
		for (Building building : ALL) {building.loadConfig(config);}
		TinkersConstruct.loadConfig(config);
		Forestry.loadConfig(config);
		MineFactoryReloaded.loadConfig(config);
		RFTools.loadConfig(config);
	}
	
	/** The config category and the display name of each mod, for the config screen */
	public static List<String[]> configCategories()
	{
		List<String[]> categories = new ArrayList<String[]>();
		categories.add(new String[]{TinkersConstruct.CATEGORY, "Tinkers' Construct"});
		categories.add(new String[]{WitchingGadgets.CATEGORY, "Witching Gadgets"});
		categories.add(new String[]{Railcraft.CATEGORY, "Railcraft"});
		categories.add(new String[]{Forestry.CATEGORY, "Forestry"});
		categories.add(new String[]{MineFactoryReloaded.CATEGORY, "MineFactory Reloaded"});
		categories.add(new String[]{RFTools.CATEGORY, "RFTools"});
		return categories;
	}
	
	/** Registers the buildings of every mod that is loaded */
	public static void register()
	{
		for (Building building : ALL)
		{
			if (!building.replaceOriginal || !Loader.isModLoaded(building.modId)) {continue;}
			
			// Some mods fill the loot pool of their building when its class loads
			try {Class.forName(building.originalClass);}
			catch (Throwable t) {LogHelper.warn("Couldn't load " + building.originalClass + ", so the chests of the village " + building.title + " may stay empty: " + t);}
			
			for (Variant variant : building.variants)
			{
				// Reads the blueprint now, so that a broken one shows at startup and not in the middle of world generation
				variant.create().blueprint();
				VillageNames.registerVillageComponentBuilding(variant.componentClass, variant.structureId, variant);
			}
			LogHelper.info("Added village versions of " + building.title + " from " + building.modId);
		}
	}
}
