package astrotibs.villagenames.name;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

import org.apache.commons.lang3.ArrayUtils;

import astrotibs.villagenames.config.ConfigurationVN;
import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.pieces.AlienConfigHandler;
import astrotibs.villagenames.config.pieces.AlienVillageConfigHandler;
import astrotibs.villagenames.config.pieces.AngelConfigHandler;
import astrotibs.villagenames.config.pieces.CustomConfigHandler;
import astrotibs.villagenames.config.pieces.DemonConfigHandler;
import astrotibs.villagenames.config.pieces.DragonConfigHandler;
import astrotibs.villagenames.config.pieces.EndCityConfigHandler;
import astrotibs.villagenames.config.pieces.FortressConfigHandler;
import astrotibs.villagenames.config.pieces.GoblinConfigHandler;
import astrotibs.villagenames.config.pieces.GolemConfigHandler;
import astrotibs.villagenames.config.pieces.MansionConfigHandler;
import astrotibs.villagenames.config.pieces.MineshaftConfigHandler;
import astrotibs.villagenames.config.pieces.MonumentConfigHandler;
import astrotibs.villagenames.config.pieces.PetConfigHandler;
import astrotibs.villagenames.config.pieces.StrongholdConfigHandler;
import astrotibs.villagenames.config.pieces.TempleConfigHandler;
import astrotibs.villagenames.config.pieces.VillageConfigHandler;
import astrotibs.villagenames.config.pieces.VillagerConfigHandler;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;

//The whole point of this thing is to be a separate class that generates the names.

public class NameGenerator {
	
	/**
	 * Enter in a name type to generate (e.g. Reference.KEY_village), and this will return a string list containing:
	 * [0] a header tag (for village colors; unused so far)
	 * [1] prefix
	 * [2] root name -- this is the CORE NAME of interest
	 * [3] suffix
	 */
	
	private static LinkedHashMap<String, Double> master_prefix_weight_map = new LinkedHashMap<String, Double>();
	private static LinkedHashMap<String, Double> master_root_initial_weight_map = new LinkedHashMap<String, Double>();
	private static LinkedHashMap<String, double[]> master_root_middle_weight_per_position_map = new LinkedHashMap<String, double[]>();
    private static LinkedHashMap<String, Double> master_root_middle_weight_map_position_agnostic = new LinkedHashMap<String, Double>();
    private static LinkedHashMap<String, double[]> master_root_terminal_weight_per_position_map = new LinkedHashMap<String, double[]>();
	private static LinkedHashMap<String, Double> master_root_terminal_weight_map_position_agnostic = new LinkedHashMap<String, Double>();
	private static LinkedHashMap<String, Double> master_suffix_weight_map = new LinkedHashMap<String, Double>();
	private static LinkedHashMap<Integer, Double> master_middle_syllable_count_weight_map = new LinkedHashMap<Integer, Double>();
	
	private static float master_prefix_chance_weighted_sum = 0F;
	private static float master_suffix_chance_weighted_sum = 0F;
	private static float master_root_initial_sum_of_weights = 0F;
	
	public static void prepareSyllablePool(
			LinkedHashMap<String, Double> prefix_weight_map,
			LinkedHashMap<String, Double> root_initial_weight_map,
			LinkedHashMap<String, double[]> root_middle_weight_per_position_map,
			LinkedHashMap<String, double[]> root_terminal_weight_per_position_map,
			LinkedHashMap<String, Double> suffix_weight_map,
			float prefix_chance,
			float suffix_chance,
			double[] syllable_count_weighting
			)
	{
	    // Re-usable worker variables
		double weight = 0;
		double[] weight_array_6 = new double[6];
		double[] weight_array_7 = new double[7];
		
		// Add syllables to the master maps
		for (String entry : prefix_weight_map.keySet())
		{
			weight = prefix_weight_map.get(entry);
			master_prefix_weight_map.put(entry, weight + (master_prefix_weight_map.keySet().contains(entry) ? master_prefix_weight_map.get(entry) : 0));
		}

        float root_initial_sum_of_weights = 0;
		for (String entry : root_initial_weight_map.keySet())
		{
            weight = root_initial_weight_map.get(entry);
            master_root_initial_weight_map.put(entry, weight + (master_root_initial_weight_map.keySet().contains(entry) ? master_root_initial_weight_map.get(entry) : 0));
            root_initial_sum_of_weights += weight;
		}
        master_prefix_chance_weighted_sum += root_initial_sum_of_weights * prefix_chance;
        master_suffix_chance_weighted_sum += root_initial_sum_of_weights * suffix_chance;
        master_root_initial_sum_of_weights += root_initial_sum_of_weights;
		
        // Middle syllables on a per-position basis
		for (String entry : root_middle_weight_per_position_map.keySet())
		{
		    weight_array_6 = root_middle_weight_per_position_map.get(entry);
            master_root_middle_weight_per_position_map.put(entry, FunctionsVN.sumTwoArraysElementWise(weight_array_6, master_root_middle_weight_per_position_map.keySet().contains(entry) ? master_root_middle_weight_per_position_map.get(entry) : new double[6]));
            // Middle syllables when ignoring position. Used as a fallback in case a position's total weighting is zero.
            master_root_middle_weight_map_position_agnostic.put(entry, FunctionsVN.sumArray(weight_array_6) + (master_root_middle_weight_map_position_agnostic.keySet().contains(entry) ? master_root_middle_weight_map_position_agnostic.get(entry) : 0));
		}
		
		// Terminal pieces on a per-position basis
		for (String entry : root_terminal_weight_per_position_map.keySet())
		{
            weight_array_7 = root_terminal_weight_per_position_map.get(entry);
            
            master_root_terminal_weight_per_position_map.put(entry, FunctionsVN.sumTwoArraysElementWise(weight_array_7, master_root_terminal_weight_per_position_map.keySet().contains(entry) ? master_root_terminal_weight_per_position_map.get(entry) : new double[7]));
            // Terminal pieces when ignoring position. Used as a fallback in case a position's total weighting is zero.
            master_root_terminal_weight_map_position_agnostic.put(entry, FunctionsVN.sumArray(weight_array_7) + (master_root_terminal_weight_map_position_agnostic.keySet().contains(entry) ? master_root_terminal_weight_map_position_agnostic.get(entry) : 0));
        }
		
		for (String entry : suffix_weight_map.keySet())
		{
            weight = suffix_weight_map.get(entry);
            master_suffix_weight_map.put(entry, weight + (master_suffix_weight_map.keySet().contains(entry) ? master_suffix_weight_map.get(entry) : 0));
        }
		
		// Update the distribution of syllables
		for (int i=0; i < syllable_count_weighting.length; i++)
		{
			double syllableWeight = syllable_count_weighting[i];// * root_initial_sum_of_weights[i];
			master_middle_syllable_count_weight_map.put(i, syllableWeight + (master_middle_syllable_count_weight_map.keySet().contains(i) ? master_middle_syllable_count_weight_map.get(i) : 0));
		}
	}
	
	public static String[] newRandomName(String nameType, Random random)
	{
		// Unpack nameType into multiple possible name pools
		
		// Split input string by hyphen
		String[] nameType_raw = nameType.trim().split(Reference.KEY_SPLIT_BY_HYPHEN_AND_REMOVE_LEADING_AND_TRAILING_SPACES); // Using regular expression \s* to optional remove leading and tailing spaces
		
		// Cast all elements as lowercase for easier comparison
		String[] nameType_a = new String[nameType_raw.length];
		for (int input_i=0; input_i < nameType_raw.length; input_i++) {nameType_a[input_i] = nameType_raw[input_i].toLowerCase().trim();}
		
		// Step 0: initialize empty syllable pools, into which will be added specific source pools
		master_prefix_weight_map.clear();
		master_root_initial_weight_map.clear();
		master_root_middle_weight_per_position_map.clear();
		master_root_terminal_weight_per_position_map.clear();
		master_suffix_weight_map.clear();
		master_middle_syllable_count_weight_map.clear();
		
		master_prefix_chance_weighted_sum = 0F;
		master_suffix_chance_weighted_sum = 0F;
		master_root_initial_sum_of_weights = 0F;
		
	    // Load in syllable pieces

		if (Arrays.asList(nameType_a).contains(Reference.KEY_village))
		{
			prepareSyllablePool(
					VillageConfigHandler.prefix_weight_map,
					VillageConfigHandler.root_initial_weight_map,
					VillageConfigHandler.root_middle_weight_map,
					VillageConfigHandler.root_terminal_weight_map,
					VillageConfigHandler.suffix_weight_map,
					VillageConfigHandler.prefix_chance,
					VillageConfigHandler.suffix_chance,
					VillageConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_temple))
		{
			prepareSyllablePool(
					TempleConfigHandler.prefix_weight_map,
					TempleConfigHandler.root_initial_weight_map,
					TempleConfigHandler.root_middle_weight_map,
					TempleConfigHandler.root_terminal_weight_map,
					TempleConfigHandler.suffix_weight_map,
					TempleConfigHandler.prefix_chance,
					TempleConfigHandler.suffix_chance,
					TempleConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_mineshaft))
		{
			prepareSyllablePool(
					MineshaftConfigHandler.prefix_weight_map,
					MineshaftConfigHandler.root_initial_weight_map,
					MineshaftConfigHandler.root_middle_weight_map,
					MineshaftConfigHandler.root_terminal_weight_map,
					MineshaftConfigHandler.suffix_weight_map,
					MineshaftConfigHandler.prefix_chance,
					MineshaftConfigHandler.suffix_chance,
					MineshaftConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_fortress))
		{
			prepareSyllablePool(
					FortressConfigHandler.prefix_weight_map,
					FortressConfigHandler.root_initial_weight_map,
					FortressConfigHandler.root_middle_weight_map,
					FortressConfigHandler.root_terminal_weight_map,
					FortressConfigHandler.suffix_weight_map,
					FortressConfigHandler.prefix_chance,
					FortressConfigHandler.suffix_chance,
					FortressConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_stronghold))
		{
			prepareSyllablePool(
					StrongholdConfigHandler.prefix_weight_map,
					StrongholdConfigHandler.root_initial_weight_map,
					StrongholdConfigHandler.root_middle_weight_map,
					StrongholdConfigHandler.root_terminal_weight_map,
					StrongholdConfigHandler.suffix_weight_map,
					StrongholdConfigHandler.prefix_chance,
					StrongholdConfigHandler.suffix_chance,
					StrongholdConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_monument))
		{
			prepareSyllablePool(
					MonumentConfigHandler.prefix_weight_map,
					MonumentConfigHandler.root_initial_weight_map,
					MonumentConfigHandler.root_middle_weight_map,
					MonumentConfigHandler.root_terminal_weight_map,
					MonumentConfigHandler.suffix_weight_map,
					MonumentConfigHandler.prefix_chance,
					MonumentConfigHandler.suffix_chance,
					MonumentConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_endcity))
		{
			prepareSyllablePool(
					EndCityConfigHandler.prefix_weight_map,
					EndCityConfigHandler.root_initial_weight_map,
					EndCityConfigHandler.root_middle_weight_map,
					EndCityConfigHandler.root_terminal_weight_map,
					EndCityConfigHandler.suffix_weight_map,
					EndCityConfigHandler.prefix_chance,
					EndCityConfigHandler.suffix_chance,
					EndCityConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_mansion))
		{
			prepareSyllablePool(
					MansionConfigHandler.prefix_weight_map,
					MansionConfigHandler.root_initial_weight_map,
					MansionConfigHandler.root_middle_weight_map,
					MansionConfigHandler.root_terminal_weight_map,
					MansionConfigHandler.suffix_weight_map,
					MansionConfigHandler.prefix_chance,
					MansionConfigHandler.suffix_chance,
					MansionConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_alien))
		{
			prepareSyllablePool(
					AlienConfigHandler.prefix_weight_map,
					AlienConfigHandler.root_initial_weight_map,
					AlienConfigHandler.root_middle_weight_map,
					AlienConfigHandler.root_terminal_weight_map,
					AlienConfigHandler.suffix_weight_map,
					AlienConfigHandler.prefix_chance,
					AlienConfigHandler.suffix_chance,
					AlienConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_alienvillage))
		{
			prepareSyllablePool(
					AlienVillageConfigHandler.prefix_weight_map,
					AlienVillageConfigHandler.root_initial_weight_map,
					AlienVillageConfigHandler.root_middle_weight_map,
					AlienVillageConfigHandler.root_terminal_weight_map,
					AlienVillageConfigHandler.suffix_weight_map,
					AlienVillageConfigHandler.prefix_chance,
					AlienVillageConfigHandler.suffix_chance,
					AlienVillageConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_goblin))
		{
			prepareSyllablePool(
					GoblinConfigHandler.prefix_weight_map,
					GoblinConfigHandler.root_initial_weight_map,
					GoblinConfigHandler.root_middle_weight_map,
					GoblinConfigHandler.root_terminal_weight_map,
					GoblinConfigHandler.suffix_weight_map,
					GoblinConfigHandler.prefix_chance,
					GoblinConfigHandler.suffix_chance,
					GoblinConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_golem))
		{
			prepareSyllablePool(
					GolemConfigHandler.prefix_weight_map,
					GolemConfigHandler.root_initial_weight_map,
					GolemConfigHandler.root_middle_weight_map,
					GolemConfigHandler.root_terminal_weight_map,
					GolemConfigHandler.suffix_weight_map,
					GolemConfigHandler.prefix_chance,
					GolemConfigHandler.suffix_chance,
					GolemConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_demon))
		{
			prepareSyllablePool(
					DemonConfigHandler.prefix_weight_map,
					DemonConfigHandler.root_initial_weight_map,
					DemonConfigHandler.root_middle_weight_map,
					DemonConfigHandler.root_terminal_weight_map,
					DemonConfigHandler.suffix_weight_map,
					DemonConfigHandler.prefix_chance,
					DemonConfigHandler.suffix_chance,
					DemonConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_angel))
		{
			prepareSyllablePool(
					AngelConfigHandler.prefix_weight_map,
					AngelConfigHandler.root_initial_weight_map,
					AngelConfigHandler.root_middle_weight_map,
					AngelConfigHandler.root_terminal_weight_map,
					AngelConfigHandler.suffix_weight_map,
					AngelConfigHandler.prefix_chance,
					AngelConfigHandler.suffix_chance,
					AngelConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_dragon))
		{
			prepareSyllablePool(
					DragonConfigHandler.prefix_weight_map,
					DragonConfigHandler.root_initial_weight_map,
					DragonConfigHandler.root_middle_weight_map,
					DragonConfigHandler.root_terminal_weight_map,
					DragonConfigHandler.suffix_weight_map,
					DragonConfigHandler.prefix_chance,
					DragonConfigHandler.suffix_chance,
					DragonConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_pet))
		{
			prepareSyllablePool(
					PetConfigHandler.prefix_weight_map,
					PetConfigHandler.root_initial_weight_map,
					PetConfigHandler.root_middle_weight_map,
					PetConfigHandler.root_terminal_weight_map,
					PetConfigHandler.suffix_weight_map,
					PetConfigHandler.prefix_chance,
					PetConfigHandler.suffix_chance,
					PetConfigHandler.syllable_count_weighting
					);
		}
		if (Arrays.asList(nameType_a).contains(Reference.KEY_custom))
		{
			prepareSyllablePool(
					CustomConfigHandler.prefix_weight_map,
					CustomConfigHandler.root_initial_weight_map,
					CustomConfigHandler.root_middle_weight_map,
					CustomConfigHandler.root_terminal_weight_map,
					CustomConfigHandler.suffix_weight_map,
					CustomConfigHandler.prefix_chance,
					CustomConfigHandler.suffix_chance,
					CustomConfigHandler.syllable_count_weighting
					);
		}
		// It's possible the player made a mistake and no name pieces were correctly entered. If so, default to Reference.KEY_villager
		if ( 
				Arrays.asList(nameType_a).contains(Reference.KEY_villager) // OR, the user deliberately chose Reference.KEY_villager
				|| master_root_initial_sum_of_weights <= 0  // No previous entries were chosen
				)
		{
			prepareSyllablePool(
					VillagerConfigHandler.prefix_weight_map,
					VillagerConfigHandler.root_initial_weight_map,
					VillagerConfigHandler.root_middle_weight_map,
					VillagerConfigHandler.root_terminal_weight_map,
					VillagerConfigHandler.suffix_weight_map,
					VillagerConfigHandler.prefix_chance,
					VillagerConfigHandler.suffix_chance,
					VillagerConfigHandler.syllable_count_weighting
					);
		}

//		// Normalize prefix/suffix probabilities based on the pools provided
//		if (normalization > 0)
//		{
//			prefix_chance /= normalization;
//			suffix_chance /= normalization;
//		}
		
		float prefix_chance = master_prefix_chance_weighted_sum / master_root_initial_sum_of_weights;
		float suffix_chance = master_suffix_chance_weighted_sum / master_root_initial_sum_of_weights;
		
		double master_prefix_weight_map_total = 0D;                                  for (double d : master_prefix_weight_map.values()) {master_prefix_weight_map_total += d;}
		double master_root_initial_weight_map_total = 0D;                            for (double d : master_root_initial_weight_map.values()) {master_root_initial_weight_map_total += d;}
        double[] master_root_middle_weight_map_per_position_total = new double[6];   for (double[] da : master_root_middle_weight_per_position_map.values()) {master_root_middle_weight_map_per_position_total = FunctionsVN.sumTwoArraysElementWise(master_root_middle_weight_map_per_position_total, da);}
        double master_root_middle_weight_map_total_pos_agn = 0D;                     for (double d : master_root_middle_weight_map_position_agnostic.values()) {master_root_middle_weight_map_total_pos_agn += d;}
        double[] master_root_terminal_weight_map_per_position_total = new double[7]; for (double[] da : master_root_terminal_weight_per_position_map.values()) {master_root_terminal_weight_map_per_position_total = FunctionsVN.sumTwoArraysElementWise(master_root_terminal_weight_map_per_position_total, da);}
		double master_root_terminal_weight_map_total_pos_agn = 0D;                   for (double d : master_root_terminal_weight_map_position_agnostic.values()) {master_root_terminal_weight_map_total_pos_agn += d;}
		double master_suffix_weight_map_total = 0D;                                  for (double d : master_suffix_weight_map.values()) {master_suffix_weight_map_total += d;}
		double master_middle_syllable_count_weight_map_total = 0D;                   for (double d : master_middle_syllable_count_weight_map.values()) {master_middle_syllable_count_weight_map_total += d;}
		

		// Convert the linked hashmaps into weight double[]s for use in the weighted random selector
		
		int master_prefix_weight_map_size = master_prefix_weight_map.keySet().size();
		String[] master_prefix_keyset = new String[master_prefix_weight_map_size];
		double[] master_prefix_weights = new double[master_prefix_weight_map_size];
		for (int i=0; i<master_prefix_weight_map_size; i++)
		{
			master_prefix_keyset[i] = (String) master_prefix_weight_map.keySet().toArray()[i];
			master_prefix_weights[i] = master_prefix_weight_map.get(master_prefix_keyset[i]);
		}

		int master_root_initial_weight_map_size = master_root_initial_weight_map.keySet().size();
		String[] master_root_initial_keyset = new String[master_root_initial_weight_map_size];
		double[] master_root_initial_weights = new double[master_root_initial_weight_map_size];
		for (int i=0; i<master_root_initial_weight_map_size; i++)
		{
			master_root_initial_keyset[i] = (String) master_root_initial_weight_map.keySet().toArray()[i];
			master_root_initial_weights[i] = master_root_initial_weight_map.get(master_root_initial_keyset[i]);
		}

		int master_root_middle_weight_map_size = master_root_middle_weight_per_position_map.keySet().size();
		String[] master_root_middle_keyset = new String[master_root_middle_weight_map_size];
		ArrayList<double[]> master_root_middle_per_position_weights = new ArrayList<double[]>();
		double[] master_root_middle_weights_position_agnostic = new double[master_root_middle_weight_map_size];
		for (int i=0; i<master_root_middle_weight_map_size; i++)
		{
			master_root_middle_keyset[i] = (String) master_root_middle_weight_per_position_map.keySet().toArray()[i];
			master_root_middle_per_position_weights.add(i, master_root_middle_weight_per_position_map.get(master_root_middle_keyset[i]));
			master_root_middle_weights_position_agnostic[i] = master_root_middle_weight_map_position_agnostic.get(master_root_middle_keyset[i]);
		}

        int master_root_terminal_weight_map_size = master_root_terminal_weight_per_position_map.keySet().size();
        String[] master_root_terminal_keyset = new String[master_root_terminal_weight_map_size];
        ArrayList<double[]> master_root_terminal_per_position_weights = new ArrayList<double[]>();
        double[] master_root_terminal_weights_position_agnostic = new double[master_root_terminal_weight_map_size];
        for (int i=0; i<master_root_terminal_weight_map_size; i++)
        {
            master_root_terminal_keyset[i] = (String) master_root_terminal_weight_per_position_map.keySet().toArray()[i];
            master_root_terminal_per_position_weights.add(i, master_root_terminal_weight_per_position_map.get(master_root_terminal_keyset[i]));
            master_root_terminal_weights_position_agnostic[i] = master_root_terminal_weight_map_position_agnostic.get(master_root_terminal_keyset[i]);
        }
		
		int master_suffix_weight_map_size = master_suffix_weight_map.keySet().size();
		String[] master_suffix_keyset = new String[master_suffix_weight_map_size];
		double[] master_suffix_weights = new double[master_suffix_weight_map_size];
		for (int i=0; i<master_suffix_weight_map_size; i++)
		{
			master_suffix_keyset[i] = (String) master_suffix_weight_map.keySet().toArray()[i];
			master_suffix_weights[i] = master_suffix_weight_map.get(master_suffix_keyset[i]);
		}
		
		int master_middle_syllable_count_weight_map_size = master_middle_syllable_count_weight_map.keySet().size();
		int[] master_middle_syllable_count_keyset = new int[master_middle_syllable_count_weight_map_size];
		double[] master_middle_syllable_count_weights = new double[master_middle_syllable_count_weight_map_size];
		for (int i=0; i<master_middle_syllable_count_weight_map_size; i++)
		{
			master_middle_syllable_count_keyset[i] = (Integer) master_middle_syllable_count_weight_map.keySet().toArray()[i];
			master_middle_syllable_count_weights[i] = master_middle_syllable_count_weight_map.get(master_middle_syllable_count_keyset[i]);
		}
		
		
		// The three pieces of interest
		String r_prefix = Reference.EMPTYSTRING;
		String r_suffix = Reference.EMPTYSTRING;
		String rootName = Reference.EMPTYSTRING;
		StringBuilder sb = new StringBuilder();
		
		int rootname_syllable_inserts = 1; // How many syllables are inserted between the name's starting and ending half-syllables
		
		// These integers will get iterated over every time a root generation fails.
		// An exception is thrown if one gets to 50--pretty generous, if I say so.
		// Someone has to have REALLY bungled up syllable pools to have done this.
		int tooManyFailures = 50;
		int blankRoot = 0;
		int sizeOverflow = 0;
		int sizeUnderflow = 0;
		int repeatedChar = 0;
		int filterFail = 0;
		int prefixsuffixFail = 0;
		
		while (true)
		{
			// Step 1: Generate a prefix.
			r_prefix=Reference.EMPTYSTRING;
			if (
					random.nextFloat() < prefix_chance
					&& master_prefix_weight_map_total > 0
					)
			{
				r_prefix = ((String)FunctionsVN.weightedRandom(master_prefix_keyset, master_prefix_weights, random)).trim();
			}
			
			// Step 3: Generate a suffix.
			r_suffix=Reference.EMPTYSTRING;
			if (
					random.nextFloat() < suffix_chance
					&& master_suffix_weight_map_total > 0
					)
			{
				r_suffix = ((String)FunctionsVN.weightedRandom(master_suffix_keyset, master_suffix_weights, random)).trim();
			}
			
			if (
					r_prefix.equals(Reference.EMPTYSTRING)
					|| r_suffix.equals(Reference.EMPTYSTRING)
					|| !r_prefix.equals(r_suffix)
					)
			{
				break;
			}
			else
			{
				if (++prefixsuffixFail >= tooManyFailures)
				{
					String errorMessage = "Name type " + nameType + " Matched too many prefixes and suffixes! Check your syllable configs.";
					LogHelper.fatal(errorMessage);
					throw new RuntimeException(errorMessage);
				}
			}
		}
		
		
		// Step 2: Generate a proper (root) name.
		if (master_middle_syllable_count_weight_map_total <= 0)
		{
			String errorMessage = "Name type " + nameType + " total middle syllable weighting was non-positive! Check your configs.";
			LogHelper.fatal(errorMessage);
			throw new RuntimeException(errorMessage);
		}
				
		// The while loop continues until a valid name is generated or an exception is thrown
		while (true)
		{
			// Determine how long this name will be
			rootname_syllable_inserts = (Integer) FunctionsVN.weightedRandom(master_middle_syllable_count_keyset, master_middle_syllable_count_weights, random);
			
    		// Step 2.1: Generate the beginning sound of the name
			if (master_root_initial_weight_map_total > 0)
			{
			    sb.delete(0, sb.length());
                sb.append(((String)FunctionsVN.weightedRandom(master_root_initial_keyset, master_root_initial_weights, random)).trim());
			}
			else
			{
			    String errorMessage = "Name type " + nameType + " has no root-initial entries! No name can be constructed!";
                LogHelper.fatal(errorMessage);
                throw new RuntimeException(errorMessage);
			}
			
			// Step 2.2: Generate some number of inserted syllables
			for (int internal_syllable_i=0; internal_syllable_i<rootname_syllable_inserts; internal_syllable_i++)
			{
				if (master_root_middle_weight_map_per_position_total[internal_syllable_i] > 0)
				{
				    sb.append(((String)FunctionsVN.weightedRandom(master_root_middle_keyset, FunctionsVN.extractColumn(master_root_middle_per_position_weights, internal_syllable_i), random)).trim());
				}
				else if (master_root_middle_weight_map_total_pos_agn > 0) // There are no candidates for this syllable position. Try instead to select over ALL syllables.
                {
                    sb.append(((String)FunctionsVN.weightedRandom(master_root_middle_keyset, master_root_middle_weights_position_agnostic, random)).trim());
                }
                else
                {
                    LogHelper.error("Name type " + nameType + " has no root-middle entries! You need at least one, even if it's the blank entry character: ^");
                    sb.append(Reference.CARET);                        
                }
			}
			
			// Step 2.3: Generate the ending sound of the name, if any
			if (master_root_terminal_weight_map_per_position_total[rootname_syllable_inserts] > 0)
            {
                sb.append(((String)FunctionsVN.weightedRandom(master_root_terminal_keyset, FunctionsVN.extractColumn(master_root_terminal_per_position_weights, rootname_syllable_inserts), random)).trim());
            }
            else if (master_root_terminal_weight_map_total_pos_agn > 0) // There are no candidates for this syllable position. Try instead to select over ALL syllables.
            {
                sb.append(((String)FunctionsVN.weightedRandom(master_root_terminal_keyset, master_root_terminal_weights_position_agnostic, random)).trim());
            }
			else
			{
                LogHelper.error("Name type " + nameType + " has no root-terminal entries! You need at least one, even if it's the blank entry character: ^");
                sb.append(Reference.CARET);
			}
			
			
			// Step 2V: clean up for validation
			
			rootName = sb.toString().trim();
						
			// Remove any spaces
			rootName = rootName.replace(Reference.SPACE_1, Reference.EMPTYSTRING);
			// Replace underscores here with INTENTIONAL spaces.
			rootName = rootName.replaceAll("\\_", Reference.SPACE_1);
			// Replace carots with nothing, because they were used as blank placeholders
			rootName = rootName.replace(Reference.CARET, Reference.EMPTYSTRING);
			
			// I have to reject this (root) name if it's not within the allotted size threshold.
			// Also I should ensure the last three characters are not all the same.
			
			if ( rootName.length() <= 15 )
			{
				// Make sure a six-letter name isn't the same two letters three times
				if ( rootName.length() >= 6 )
				{
					// Now, make sure the same characters don't appear in the name three times in a row
					char[] nameRootArray = rootName.toLowerCase().toCharArray();
					int consecutives = 0;
					for(int ci = 0; ci <= nameRootArray.length-6; ci++)
					{
						if (
								nameRootArray[ci] == nameRootArray[ci+2] && nameRootArray[ci] == nameRootArray[ci+4]
								&& nameRootArray[ci+1] == nameRootArray[ci+3] && nameRootArray[ci+1] == nameRootArray[ci+5]
										)
						{
							consecutives++;
							break;
						}
					}
					if (consecutives>0) 
					{
						repeatedChar++; // Detected three of the same letter in a row.
					}
				}
				
				if ( rootName.length() >= 3 )
				{
					// Now, make sure the same characters don't appear in the name three times in a row
					char[] nameRootArray = rootName.toLowerCase().toCharArray();
					int consecutives = 0;
					for(int ci = 0; ci < nameRootArray.length-2; ci++)
					{
						if (nameRootArray[ci] == nameRootArray[ci+1] && nameRootArray[ci] == nameRootArray[ci+2])
						{
							consecutives++;
						}
					}
					if (consecutives == 0)
					{
						// Do a content scan
						if ( !contentScan(rootName) )
						{
							// Passes all the checks! Accept the name!
							break;
						}
						// Something caught the attention of the filter 
						filterFail++;
					}
					else
					{
						repeatedChar++; // Detected three of the same letter in a row.
					}
					
				}
				// Now ensure that a two-letter name isn't the same letter twice.
				else if (rootName.length() == 2)
				{
					if ( rootName.toLowerCase().charAt(0) != rootName.toLowerCase().charAt(1) )
					{
						// Do a content scan
						if ( !contentScan(rootName) )
						{
							// Passes all the checks! Accept the name!
							break;
						}
						// Something caught the attention of the filter 
						filterFail++;
					}
				}
				else if (rootName.length() > 0)
				{
					sizeUnderflow++; // Root name is too short.
				}
				else
				{
					blankRoot++; // Root name is blank.
				}
			}
			else
			{ // Root name is too long.
				sizeOverflow++;
			}
			
			// Step 2X: The Graveyard
			// If we counted too many invalid name attempts, throw an exception
			if (sizeOverflow>=tooManyFailures)
			{
				String errorMessage = "Name type " + nameType +" names are too long! Check your syllable lengths.";
				LogHelper.fatal(errorMessage);
				throw new RuntimeException(errorMessage);
			}
			if (sizeUnderflow>=tooManyFailures)
			{
				String errorMessage = "Name type " + nameType +" names are too short! Check your syllables configs.";
				LogHelper.fatal(errorMessage);
				throw new RuntimeException(errorMessage);
			}
			if (blankRoot>=tooManyFailures)
			{
				String errorMessage = "Name type " + nameType +" Produced blank names! Check your syllable configs.";
				LogHelper.fatal(errorMessage);
				throw new RuntimeException(errorMessage);
			}
			if (repeatedChar>=tooManyFailures)
			{
				String errorMessage = "Name type " + nameType +" has too many consecutive repeated letters or pairs of letters! Check your syllable configs.";
				LogHelper.fatal(errorMessage);
				throw new RuntimeException(errorMessage);
			}
			if (filterFail>=tooManyFailures)
			{
				String errorMessage = "Name type " + nameType +" has tripped the content filter too many times. Are you being naughty?";
				LogHelper.fatal(errorMessage);
				throw new RuntimeException(errorMessage);
			}
		}
		
		// Step 4: Grab a header tag.
		String headerTags = GeneralConfig.headerTags.trim(); // Just in case some idiot added spaces
		
		String[] nameStringArray = {headerTags, r_prefix, rootName, r_suffix};
		
		return nameStringArray;
	}
	
	
	/**
	 * Generate a profession tag to append to their name
	 * @param villagerProfession: integer to represent profession (0 to 5)
	 * @param villagerCareer: integer to represent career (0 before 1.8; 1+ otherwise)
	 * @param nitwitProfession: name to assign to a nitwit (profession 5)
	 * @return
	 */
	public static String getCareerTag(String entityClasspath, int villagerProfession, int villagerCareer)
	{
		StringBuilder careerTag = (new StringBuilder()).append("(");
		
		// The entity is identified in the "clickable" or "automatic" config entry
		if ( GeneralConfig.modNameMappingClickable_map.get(Reference.KEY_ClassPaths).contains(entityClasspath) ) {
			careerTag.append(((String) ((GeneralConfig.modNameMappingClickable_map.get(Reference.KEY_Professions)).get( GeneralConfig.modNameMappingClickable_map.get(Reference.KEY_ClassPaths).indexOf(entityClasspath) ))).trim());
		}
		else if ( GeneralConfig.modNameMappingAutomatic_map.get(Reference.KEY_ClassPaths).contains(entityClasspath) ) {
			careerTag.append(((String) ((GeneralConfig.modNameMappingAutomatic_map.get(Reference.KEY_Professions)).get( GeneralConfig.modNameMappingAutomatic_map.get(Reference.KEY_ClassPaths).indexOf(entityClasspath) ))).trim());
		}
		
		// Handle More Planets's Nibiru Villager
		else if (entityClasspath.equals(ModObjects.MPNibiruVillagerClass) // 1.7 version
				|| entityClasspath.equals(ModObjects.MPNibiruVillagerClassModern) // 1.10 version
				) {
			switch (villagerProfession%3) {
			case 0: // Farmer profession
				careerTag.append(Reference.PROFESSION_Farmer);
				break;
			case 1: // Librarian profession
				careerTag.append(Reference.PROFESSION_Librarian);
				break;
			case 2: // Priest profession
				careerTag.append(Reference.PROFESSION_Medic);
				break;
			}
		}
		
		// Unfortunately, the I18n is client-side only, and this method is only called server-side.
		// I have to plug in the English versions for BOTH sides.
		
		else { // Ordinary vanilla-style villager, even it's using non-vanilla profession and career IDs
			
			switch (villagerProfession)
			{
				case 0: // Farmer profession
					switch(villagerCareer) {
					case 1:
						careerTag.append(Reference.PROFESSION_Farmer);
						break;
					case 2:
						careerTag.append(Reference.PROFESSION_Fisherman);
						break;
					case 3:
						careerTag.append(Reference.PROFESSION_Shepherd);
						break;
					case 4:
						careerTag.append(Reference.PROFESSION_Fletcher);
						break;
					default:
						careerTag.append(Reference.PROFESSION_Farmer);
						break;
					}
					break;
				case 1: // Librarian profession
					switch(villagerCareer) {
					case 1:
						careerTag.append(Reference.PROFESSION_Librarian);
						break;
					case 2:
						careerTag.append(Reference.PROFESSION_Cartographer);
						break;
					default:
						careerTag.append(Reference.PROFESSION_Librarian);
						break;
					}
					break;
				case 2: // Priest profession
					switch(villagerCareer) {
					case 1:
						careerTag.append(Reference.PROFESSION_Cleric);
						break;
					default:
						careerTag.append(Reference.PROFESSION_Priest);
						break;
					}
					break;
				case 3: // Blacksmith profession
					switch(villagerCareer) {
					case 1:
						careerTag.append(Reference.PROFESSION_Armorer);
						break;
					case 2:
						careerTag.append(Reference.PROFESSION_Weaponsmith);
						break;
					case 3:
						careerTag.append(Reference.PROFESSION_Toolsmith);
						break;
					case 4:
						careerTag.append(Reference.PROFESSION_Mason);
						break;
					default:
						careerTag.append(Reference.PROFESSION_Blacksmith);
						break;
					}
					break;
				case 4: // Butcher profession
					switch(villagerCareer) {
					case 1:
						careerTag.append(Reference.PROFESSION_Butcher);
						break;
					case 2:
						careerTag.append(Reference.PROFESSION_Leatherworker);
						break;
					default:
						careerTag.append(Reference.PROFESSION_Butcher);
						break;
					}
					break;
				case 5: // Nitwit profession
					if (GeneralConfig.enableNitwit) {break;}
					String nitwitCareer = (
							(GeneralConfig.nitwitProfession.trim()).equals(Reference.EMPTYSTRING)
							|| (GeneralConfig.nitwitProfession.toLowerCase().trim()).equals(Reference.KEY_null)
							) ? Reference.EMPTYSTRING :  GeneralConfig.nitwitProfession;
					switch(villagerCareer) {
					case 1:
						careerTag.append(nitwitCareer);
						break;
					default:
						careerTag.append(nitwitCareer);
						break;
					}
					break;
			}
			
			if (!(villagerProfession >= 0 && villagerProfession <= (GeneralConfig.enableNitwit ? 5 : 4))) // This is a modded profession.
			{
				try
				{
					String otherModProfString = (String) ((GeneralConfig.modProfessionMapping_map.get(Reference.KEY_Professions)).get( GeneralConfig.modProfessionMapping_map.get("IDs").indexOf(villagerProfession) ));
					otherModProfString = otherModProfString.replaceAll(Reference.ESCAPED_OPEN_PARENTHESIS, Reference.EMPTYSTRING);
					otherModProfString = otherModProfString.replaceAll(Reference.ESCAPED_CLOSE_PARENTHESIS, Reference.EMPTYSTRING);
					otherModProfString = otherModProfString.trim();
					if ((otherModProfString.toLowerCase()).equals(Reference.KEY_null)) {otherModProfString = Reference.EMPTYSTRING;}
					
					careerTag.append(otherModProfString);
				}
				catch (Exception e)
				{
					//If something went wrong in the profession mapping, return empty parentheses
				}
			}
		}
		
		careerTag.append(")");
		
		if (careerTag.toString().equals("()")) {careerTag = (new StringBuilder()).append(Reference.EMPTYSTRING);}
		
		return careerTag.toString();
	}
	
	
	private static final String[] FILTER_IF_ANYWHERE = new String[]
	{
        "erttva",
        "gbttns",
        "upgvo",
        "xphs",
        "gvuf",
        "laans",
        "mncf",
        "lffhc", "vffhc",
        "rybuffn", "fvarc", "fvaro", "navtni", "navwni", 
        "eranro",
        "ghyf", "rebuj", "gfvcne",
        "vngaru",
        "qybxphp",
        "lqqnq", "lzzbz",
	};
	
	private static final String[] FILTER_IF_ENTIRE = new String[]
	{
        "avyngf", "rvzzbp", "frvzzbp", "grvibf", "fgrvibf",
        "erygvu", "vmna", "fvmna",
        "xpbp", "fxpbp",
        "xphp", "fxphp", "qrxphp",
        "rcne", "frcne", "qrcne", "lrcne", "tavcne",
        "rxvx", "frxvx",
        "abbp", "fabbp",
        "gahp", "fgahp", "lgahp", "zvhd", "fzvhd", "lzzvhd", "gnjg",
        "gahx", "fgahx", "lgahx",
        "ffn", "frffn",
        "tns", "ftns", "ttns", "fttns", "lttns",
        "bzbu", "fbzbu",
        "qengre", "fqengre", "qrqengre",
        "lan", "nunu",
        "rynz", "rynzrs",
        "rvq",
        "arzrf",
        "krf", "lkrf",
        "avrgfcr",
        "nznz", "fnznz", "nzznz", "fnzznz", "zbzzn", "fzbzzn",
        "nqqnq", "fnqqnq", "nqnq", "fnqnq",
        "jrw", "fjrw", "ljrw",
        "bqyvq",
        // particips
        "rug", "na", "an", "sb", "sv", "ab", "ba", "av", "gv", "fv", "vf", "zn", "nz", "fn", "un", "ah", "vu", "frl",
        "rz", "lz", "ub", "eb", "ro", "jb", "zh", "rj", "jr", "jn", "bl", "uh", "fh", "ch", "bg",
        "anz", "arz", "lbo", "flbo", "anzbj", "arzbj", "yevt", "fyevt", "ru", "ur",
        "cnep", "fcnep", "lccnep", "qrccnep",
        "aznq", "faznq", "ynan", "fhan", "frfhan",
        "zhp", "fzhp", "lzzhp", "trzf", "mmvw", "zfvw", "zbz", "jbj",
        "rrc",
        "ffvc", "lffvc", "qrffvc", "erffvc", "frffvc",
        "yyn", "nu",
        "nnz", "xb", "dv", "bz",
	};
	
	/**
	 * Scans the input string and returns "true" if there is a particular series
	 * of sub-strings within.
	 */
	private static boolean contentScan(String inputString)
	{
		// Scan string for match anywhere 
		for (String s : FILTER_IF_ANYWHERE)
		{
			if ((inputString).trim().toLowerCase().contains((new StringBuilder(rot13(s))).reverse().toString())) {return true;}
		}
		// Return true if entire string matches
		for (String s : FILTER_IF_ENTIRE)
		{
			if ((inputString).trim().toLowerCase().equals((new StringBuilder(rot13(s))).reverse().toString())) {return true;}
		}
		
		// No matches : return false
		return false;
	}
	
	
	/**
	 * Rot13 codec
	 * Adapted from: http://introcs.cs.princeton.edu/java/31datatype/Rot13.java.html
	 */
	private static final char
	a = 'a',
	m = 'm',
	A = 'A',
	M = 'M',
	n = 'n',
	z = 'z',
	N = 'N',
	Z = 'Z'
	;
	
	public static String rot13(String s)
	{
		StringBuilder out = new StringBuilder();
		
        for (int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if       (c >= a && c <= m) c += 13;
            else if  (c >= A && c <= M) c += 13;
            else if  (c >= n && c <= z) c -= 13;
            else if  (c >= N && c <= Z) c -= 13;
            
            out.append(c);
        }
        return out.toString();
    }
}