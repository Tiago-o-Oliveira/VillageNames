package astrotibs.villagenames.config.pieces;

import java.io.File;
import java.util.LinkedHashMap;

import astrotibs.villagenames.config.ConfigurationVN;
import astrotibs.villagenames.name.NamePieces;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.Reference;
import net.minecraft.util.MathHelper;

public class AlienVillageConfigHandler
{
	public static ConfigurationVN config;

    public static LinkedHashMap<String, Double> prefix_weight_map = new LinkedHashMap<String, Double>();
    public static LinkedHashMap<String, Double> root_initial_weight_map = new LinkedHashMap<String, Double>();
    public static LinkedHashMap<String, double[]> root_middle_weight_map = new LinkedHashMap<String, double[]>();
    public static LinkedHashMap<String, double[]> root_terminal_weight_map = new LinkedHashMap<String, double[]>();
    public static LinkedHashMap<String, Double> suffix_weight_map = new LinkedHashMap<String, Double>();
    
    public static float prefix_chance;
    public static float suffix_chance;
    public static double[] syllable_count_weighting;
	
	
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
		prefix_weight_map = FunctionsVN.parseStringListWithBarWeightsIntoMap(
				config.getStringListWithoutDefaultsInComment(Reference.NAME_PREFIXES, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL, NamePieces.ALIEN_VILLAGE_PREFIX_DEFAULT, Reference.DESCRIPTION_PREFIXES)
				);
		
		root_initial_weight_map = FunctionsVN.parseStringListWithBarWeightsIntoMap(
				config.getStringListWithoutDefaultsInComment(Reference.NAME_ROOT_INITIAL_PIECES, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL, NamePieces.ALIEN_VILLAGE_ROOT_INITIAL_DEFAULT, Reference.DESCRIPTION_ROOT_INITIAL)
				);
		
		root_middle_weight_map = FunctionsVN.parseStringListWithBarWeightsIntoListMap(
				config.getStringListWithoutDefaultsInComment(Reference.NAME_ROOT_MIDDLE_PIECES, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL, NamePieces.ALIEN_VILLAGE_ROOT_SYLLABLES_DEFAULT, Reference.DESCRIPTION_ROOT_SYLLABLES), 6
				);
		
		root_terminal_weight_map = FunctionsVN.parseStringListWithBarWeightsIntoListMap(
				config.getStringListWithoutDefaultsInComment(Reference.NAME_ROOT_TERMINAL_PIECES, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL, NamePieces.ALIEN_VILLAGE_ROOT_TERMINAL_DEFAULT, Reference.DESCRIPTION_ROOT_TERMINAL), 7
				);
		
		suffix_weight_map = FunctionsVN.parseStringListWithBarWeightsIntoMap(
				config.getStringListWithoutDefaultsInComment("Suffixes", Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL, NamePieces.ALIEN_VILLAGE_SUFFIX_DEFAULT, Reference.DESCRIPTION_SUFFIXES)
				);
		
		String [] syllable_count_weighting_unparsed = config.getStringListWithoutDefaultsInComment(Reference.NAME_SYLLABLE_NUMBER_WEIGHTING, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL, NamePieces.ALIEN_VILLAGE_SYLLABLE_COUNT_WEIGHTS, Reference.DESCRIPTION_SYLLABLE_COUNT_WEIGHTING);
		syllable_count_weighting = new double[syllable_count_weighting_unparsed.length];
		for (int i=0; i<syllable_count_weighting_unparsed.length; i++) {syllable_count_weighting[i] = Math.max(0, Float.parseFloat(syllable_count_weighting_unparsed[i].trim()));}
		
		double root_initial_weights_total = 0;
		for (double weight : root_initial_weight_map.values()) {root_initial_weights_total += weight;}
		
		double prefix_weights_total = 0; 
		for (double weight : prefix_weight_map.values()) {prefix_weights_total += weight;}
		
		prefix_chance = config.getFloat(Reference.NAME_PREFIX_CHANCE, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL,
				MathHelper.clamp_float((float) (root_initial_weights_total <= 0 ? 0 : (float) prefix_weights_total / root_initial_weights_total), 0F, 1F), 0.0F, 1.0F,
				Reference.DESCRIPTION_PREFIX_CHANCE);
		
		double suffix_weights_total = 0; 
		for (double weight : suffix_weight_map.values()) {suffix_weights_total += weight;}
		
		suffix_chance = config.getFloat(Reference.NAME_SUFFIX_CHANCE, Reference.CATEGORY_ALIEN_VILLAGE_SYLLABLE_POOL,
				MathHelper.clamp_float((float) (root_initial_weights_total <= 0 ? 0 : (float) suffix_weights_total / root_initial_weights_total), 0F, 1F), 0.0F, 1.0F,
				Reference.DESCRIPTION_SUFFIX_CHANCE);
		
		if (config.hasChanged()) config.save();
	}
}
