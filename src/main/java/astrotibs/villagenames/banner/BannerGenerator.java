package astrotibs.villagenames.banner;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import javax.annotation.Nullable;

import astrotibs.villagenames.handler.EntityInteractHandler;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.name.NameGenerator;
import astrotibs.villagenames.nbt.VNWorldDataStructure;
import astrotibs.villagenames.utility.FunctionsVN;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.village.Village;

public class BannerGenerator
{
	// Array of color metas and corresponding weights
	public static final int[] COLOR_METAS = new int[]{
			0, // Black
			1, // Red
			2, // Green
			3, // Brown
			4, // Blue
			5, // Purple
			6, // Cyan
			7, // Light Gray
			8, // Gray
			9, // Pink
			10, // Lime
			11, // Yellow
			12, // Light Blue
			13, // Magenta
			14, // Orange
			15 // White
			};
	
	public static final double[] COLOR_WEIGHTS = new double[]{
			// Essentially, the number of times these occur on each world flag. Colors that don't occur are assigned 1/2.
			// Then divided by total to normalize sum to 1.
			121D/3 / 656.75, // Black
			335D/2 / 656.75, // Red
			81D / 656.75, // Green
			3D / 656.75, // Brown
			953D/12 / 656.75, // Blue
			1D / 656.75, // Purple
			10D / 656.75, // Cyan
			1D / 656.75, // Light Gray
			1D / 656.75, // Gray
			1D/2 / 656.75, // Pink
			15D / 656.75, // Lime
			229D/3 / 656.75, // Yellow
			33D / 656.75, // Light Blue
			1D/2 / 656.75, // Magenta
			65/6D / 656.75, // Orange
			409D/3 / 656.75 // White
	};
	
	// Average number of structures expected per village, including the center
	public static final int STRUCTURES_EXPECTATION_NUMBER = 15;
	public static final double CENTER_WEIGHT_NORMALIZED = (double)1/STRUCTURES_EXPECTATION_NUMBER;
	public static final double NONCENTERS_WEIGHT_NORMALIZED = (double)(STRUCTURES_EXPECTATION_NUMBER-1)/STRUCTURES_EXPECTATION_NUMBER;
	
	// WEIGHTED number of structures that include an element with this color
	// Centers
	public static final int PLAINS_CENTER_GREEN = 0;
	public static final int PLAINS_CENTER_YELLOW = 1;
	public static final int PLAINS_CENTER_WHITE = 1;
	public static final int PLAINS_CENTER_COLORS_TOTAL = PLAINS_CENTER_GREEN + PLAINS_CENTER_YELLOW + PLAINS_CENTER_WHITE; // Literal sum of above
	public static final int PLAINS_CENTER_WITH_ANY_COLORS_TOTAL = 1; // Weighted total of any center structures WITH color, which is distinct from the above
	public static final int PLAINS_CENTER_NONCOLORED_TOTAL = 3;
	// Non-centers
	public static final int PLAINS_NONCENTER_GREEN = 2;
	public static final int PLAINS_NONCENTER_YELLOW = 21;
	public static final int PLAINS_NONCENTER_WHITE = 33;
	public static final int PLAINS_NONCENTER_COLORS_TOTAL = PLAINS_NONCENTER_GREEN + PLAINS_NONCENTER_YELLOW + PLAINS_NONCENTER_WHITE; // Literal sum of above
	public static final int PLAINS_NONCENTER_WITH_ANY_COLORS_TOTAL = 39; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int PLAINS_NONCENTER_NONCOLORED_TOTAL = 38;
	
	// Centers
	public static final int DESERT_CENTER_GREEN = 0;
	public static final int DESERT_CENTER_CYAN = 0;
	public static final int DESERT_CENTER_LIME = 0;
	public static final int DESERT_CENTER_LIGHTBLUE = 0;
	public static final int DESERT_CENTER_WHITE = 1;
	public static final int DESERT_CENTER_COLORS_TOTAL = DESERT_CENTER_GREEN + DESERT_CENTER_CYAN + DESERT_CENTER_LIME + DESERT_CENTER_LIGHTBLUE + DESERT_CENTER_WHITE; // Literal sum of above
	public static final int DESERT_CENTER_WITH_ANY_COLORS_TOTAL = 1; // Weighted total of any structures WITH color, which is distinct from the above
	public static final int DESERT_CENTER_NONCOLORED_TOTAL = 3;
	// Non-centers
	public static final int DESERT_NONCENTER_GREEN = 7;
	public static final int DESERT_NONCENTER_CYAN = 4;
	public static final int DESERT_NONCENTER_LIME = 16;
	public static final int DESERT_NONCENTER_LIGHTBLUE = 2;
	public static final int DESERT_NONCENTER_WHITE = 6;
	public static final int DESERT_NONCENTER_COLORS_TOTAL = DESERT_NONCENTER_GREEN + DESERT_NONCENTER_CYAN + DESERT_NONCENTER_LIME + DESERT_NONCENTER_LIGHTBLUE + DESERT_NONCENTER_WHITE; // Literal sum of above
	public static final int DESERT_NONCENTER_WITH_ANY_COLORS_TOTAL = 29; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int DESERT_NONCENTER_NONCOLORED_TOTAL = 38;
	
	// Centers
	public static final int TAIGA_CENTER_RED = 0;
	public static final int TAIGA_CENTER_BLUE = 0;
	public static final int TAIGA_CENTER_PURPLE = 0;
	public static final int TAIGA_CENTER_WHITE = 0;
	public static final int TAIGA_CENTER_COLORS_TOTAL = TAIGA_CENTER_RED + TAIGA_CENTER_BLUE + TAIGA_CENTER_PURPLE + TAIGA_CENTER_WHITE; // Literal sum of above
	public static final int TAIGA_CENTER_WITH_ANY_COLORS_TOTAL = 0; // Weighted total of any structures WITH color, which is distinct from the above
	public static final int TAIGA_CENTER_NONCOLORED_TOTAL = 2;
	// Non-centers
	public static final int TAIGA_NONCENTER_RED = 2;
	public static final int TAIGA_NONCENTER_BLUE = 14;
	public static final int TAIGA_NONCENTER_PURPLE = 26;
	public static final int TAIGA_NONCENTER_WHITE = 2;
	public static final int TAIGA_NONCENTER_COLORS_TOTAL = TAIGA_NONCENTER_RED + TAIGA_NONCENTER_BLUE + TAIGA_NONCENTER_PURPLE + TAIGA_NONCENTER_WHITE; // Literal sum of above
	public static final int TAIGA_NONCENTER_WITH_ANY_COLORS_TOTAL = 36; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int TAIGA_NONCENTER_NONCOLORED_TOTAL = 34;
	
	// Centers
	public static final int SAVANNA_CENTER_RED = 0;
	public static final int SAVANNA_CENTER_BROWN = 3;
	public static final int SAVANNA_CENTER_YELLOW = 1;
	public static final int SAVANNA_CENTER_ORANGE = 1;
	public static final int SAVANNA_CENTER_WHITE = 0;
	public static final int SAVANNA_CENTER_COLORS_TOTAL = SAVANNA_CENTER_RED + SAVANNA_CENTER_BROWN + SAVANNA_CENTER_YELLOW + SAVANNA_CENTER_ORANGE + SAVANNA_CENTER_WHITE; // Literal sum of above
	public static final int SAVANNA_CENTER_WITH_ANY_COLORS_TOTAL = 3; // Weighted total of any structures WITH color, which is distinct from the above
	public static final int SAVANNA_CENTER_NONCOLORED_TOTAL = 6;
	// Non-centers
	public static final int SAVANNA_NONCENTER_RED = 9;
	public static final int SAVANNA_NONCENTER_BROWN = 14;
	public static final int SAVANNA_NONCENTER_YELLOW = 19;
	public static final int SAVANNA_NONCENTER_ORANGE = 25;
	public static final int SAVANNA_NONCENTER_WHITE = 4;
	public static final int SAVANNA_NONCENTER_COLORS_TOTAL = SAVANNA_NONCENTER_RED + SAVANNA_NONCENTER_BROWN + SAVANNA_NONCENTER_YELLOW + SAVANNA_NONCENTER_ORANGE + SAVANNA_NONCENTER_WHITE; // Literal sum of above
	public static final int SAVANNA_NONCENTER_WITH_ANY_COLORS_TOTAL = 42; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int SAVANNA_NONCENTER_NONCOLORED_TOTAL = 34;
	
	// Centers
	public static final int SNOWY_CENTER_RED = 0;
	public static final int SNOWY_CENTER_BLUE = 0;
	public static final int SNOWY_CENTER_LIGHTGRAY = 0;
	public static final int SNOWY_CENTER_WHITE = 0;
	public static final int SNOWY_CENTER_COLORS_TOTAL = SNOWY_CENTER_RED + SNOWY_CENTER_BLUE + SNOWY_CENTER_LIGHTGRAY + SNOWY_CENTER_WHITE; // Literal sum of above
	public static final int SNOWY_CENTER_WITH_ANY_COLORS_TOTAL = 0; // Weighted total of any structures WITH color, which is distinct from the above
	public static final int SNOWY_CENTER_NONCOLORED_TOTAL = 6;
	// Non-centers
	public static final int SNOWY_NONCENTER_RED = 6;
	public static final int SNOWY_NONCENTER_BLUE = 16;
	public static final int SNOWY_NONCENTER_LIGHTGRAY = 2;
	public static final int SNOWY_NONCENTER_WHITE = 9;
	public static final int SNOWY_NONCENTER_COLORS_TOTAL = SNOWY_NONCENTER_RED + SNOWY_NONCENTER_BLUE + SNOWY_NONCENTER_LIGHTGRAY + SNOWY_NONCENTER_WHITE; // Literal sum of above
	public static final int SNOWY_NONCENTER_WITH_ANY_COLORS_TOTAL = 27; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int SNOWY_NONCENTER_NONCOLORED_TOTAL = 35;
	
	// Centers
	public static final int JUNGLE_CENTER_RED = 0;
	public static final int JUNGLE_CENTER_CYAN = 0;
	public static final int JUNGLE_CENTER_YELLOW = 2;
	public static final int JUNGLE_CENTER_ORANGE = 3;
	public static final int JUNGLE_CENTER_WHITE = 5;
	public static final int JUNGLE_CENTER_COLORS_TOTAL = JUNGLE_CENTER_RED + JUNGLE_CENTER_CYAN + JUNGLE_CENTER_YELLOW + JUNGLE_CENTER_ORANGE + JUNGLE_CENTER_WHITE; // Literal sum of above
	public static final int JUNGLE_CENTER_WITH_ANY_COLORS_TOTAL = 5; // Weighted total of any structures WITH color, which is distinct from the above
	public static final int JUNGLE_CENTER_NONCOLORED_TOTAL = 5;
	// Non-centers
	public static final int JUNGLE_NONCENTER_RED = 19;
	public static final int JUNGLE_NONCENTER_CYAN = 16;
	public static final int JUNGLE_NONCENTER_YELLOW = 8;
	public static final int JUNGLE_NONCENTER_ORANGE = 9;
	public static final int JUNGLE_NONCENTER_WHITE = 24;
	public static final int JUNGLE_NONCENTER_COLORS_TOTAL = JUNGLE_NONCENTER_RED + JUNGLE_NONCENTER_CYAN + JUNGLE_NONCENTER_YELLOW + JUNGLE_NONCENTER_ORANGE + JUNGLE_NONCENTER_WHITE; // Literal sum of above
	public static final int JUNGLE_NONCENTER_WITH_ANY_COLORS_TOTAL = 41; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int JUNGLE_NONCENTER_NONCOLORED_TOTAL = 29;
	
	// Centers
	public static final int SWAMP_CENTER_BLACK = 1;
	public static final int SWAMP_CENTER_RED = 0;
	public static final int SWAMP_CENTER_GREEN = 0;
	public static final int SWAMP_CENTER_PURPLE = 6;
	public static final int SWAMP_CENTER_COLORS_TOTAL = SWAMP_CENTER_BLACK + SWAMP_CENTER_RED + SWAMP_CENTER_GREEN + SWAMP_CENTER_PURPLE; // Literal sum of above
	public static final int SWAMP_CENTER_WITH_ANY_COLORS_TOTAL = 7; // Weighted total of any structures WITH color, which is distinct from the above
	public static final int SWAMP_CENTER_NONCOLORED_TOTAL = 7;
	// Non-centers
	public static final int SWAMP_NONCENTER_BLACK = 22;
	public static final int SWAMP_NONCENTER_RED = 14;
	public static final int SWAMP_NONCENTER_GREEN = 25;
	public static final int SWAMP_NONCENTER_PURPLE = 15;
	public static final int SWAMP_NONCENTER_COLORS_TOTAL = SWAMP_NONCENTER_BLACK + SWAMP_NONCENTER_RED + SWAMP_NONCENTER_GREEN + SWAMP_NONCENTER_PURPLE; // Literal sum of above
	public static final int SWAMP_NONCENTER_WITH_ANY_COLORS_TOTAL = 48; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int SWAMP_NONCENTER_NONCOLORED_TOTAL = 21;
	
	// Centers
	public static final int GROVE_CENTER_WHITE = 1;
	public static final int GROVE_CENTER_RED = 0;
	public static final int GROVE_CENTER_PINK = 0;
	public static final int GROVE_CENTER_YELLOW = 0;
	public static final int GROVE_CENTER_GRAY = 3;
	public static final int GROVE_CENTER_COLORS_TOTAL = GROVE_CENTER_GRAY + GROVE_CENTER_PINK + GROVE_CENTER_RED + GROVE_CENTER_YELLOW + GROVE_CENTER_WHITE; // Literal sum of above
	public static final int GROVE_CENTER_WITH_ANY_COLORS_TOTAL = 3+1; // Weighted total of any center structures WITH color, which is distinct from the above
	public static final int GROVE_CENTER_NONCOLORED_TOTAL = 2;
	// Non-centers
	public static final int GROVE_NONCENTER_WHITE = 3+1 + 2+1+1+1+2+2+1+2+2+2+2+2+2+2+2+1+2+3+1+2+2+2; // Plains copy buildings first, then modified grove versions
	public static final int GROVE_NONCENTER_RED = 3+1 + 1+2+2+2+2+2+2+2+1+3;
	public static final int GROVE_NONCENTER_PINK = 1+2+2+2+2+2+2;
	public static final int GROVE_NONCENTER_YELLOW = 2;
	public static final int GROVE_NONCENTER_GRAY = 0;
	public static final int GROVE_NONCENTER_COLORS_TOTAL = GROVE_NONCENTER_GRAY + GROVE_NONCENTER_PINK + GROVE_NONCENTER_RED + GROVE_NONCENTER_YELLOW + GROVE_NONCENTER_WHITE; // Literal sum of above
	public static final int GROVE_NONCENTER_WITH_ANY_COLORS_TOTAL = 3+1 + 2+1+1+1+2+2+1+2+2+2+2+2+2+2+2+2+1+2+3+1+2+2+2; // Weighted total of any non-center structures WITH color, which is distinct from the above
	public static final int GROVE_NONCENTER_NONCOLORED_TOTAL = 1+1+5+4+4 + 1+2+1+1+1;
	
	// Total count of NON-WEIGHTED non-town-center structures
	public static final int PLAINS_NONCENTER_STRUCTURES_NUMBER = 36;
	public static final int DESERT_NONCENTER_STRUCTURES_NUMBER = 28;
	public static final int TAIGA_NONCENTER_STRUCTURES_NUMBER = 27;
	public static final int SAVANNA_NONCENTER_STRUCTURES_NUMBER = 31;
	public static final int SNOWY_NONCENTER_STRUCTURES_NUMBER = 30;
	public static final int JUNGLE_NONCENTER_STRUCTURES_NUMBER = 36;
	public static final int SWAMP_NONCENTER_STRUCTURES_NUMBER = 28;
	public static final int GROVE_NONCENTER_STRUCTURES_NUMBER = 35; // Same as Plains without the Big House
	
	// Town center counts are multiplied by this value to increase their contribution to color weighting.
	// This is because a town center is typically 1/15 of village buildings, while each other building is one of a pool of more than 14. 
//	public static final double PLAINS_CENTER_SCALEUP = (double)PLAINS_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
//	public static final double DESERT_CENTER_SCALEUP = (double)DESERT_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
//	public static final double TAIGA_CENTER_SCALEUP = (double)TAIGA_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
//	public static final double SAVANNA_CENTER_SCALEUP = (double)SAVANNA_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
//	public static final double SNOWY_CENTER_SCALEUP = (double)SNOWY_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
//	public static final double JUNGLE_CENTER_SCALEUP = (double)JUNGLE_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
//	public static final double SWAMP_CENTER_SCALEUP = (double)SWAMP_NONCENTER_STRUCTURES_NUMBER/NON_CENTER_STRUCTURES_EXPECTATION_NUMBER;
		
	// How to interpret the formulas below:
	
	// PLAINS_CENTER_GREEN*center_normalized = Of the Plains center structures that use color, what fraction are green. Structures with multiple colors are counted multiple times.
	// PLAINS_NONCENTER_GREEN*noncenter_normalized = Of the Plains non-center structures that use color, what fraction are green. Structures with multiple colors are counted multiple times.
	// IMPORTANT: the sum of the above two, plus the equivalent for all other Plains colors, will be 1.0
	
	// village_type_scaleup = All the normalized values above are scaled by (colored total/noncolored total) so that when added element-wise to COLOR_WEIGHTS,
	//     the color distribution in COLOR_WEIGHTS will be selected proportional to the fraction of structures that don't use a color for this village type.
	// IMPORTANT: Once added element-wise, all the colors sum to something > 1.0
	
	public static final double PLAINS_CENTER_NORMALIZED = PLAINS_CENTER_COLORS_TOTAL==0?0:(PLAINS_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/PLAINS_CENTER_COLORS_TOTAL;
	public static final double PLAINS_NONCENTER_NORMALIZED = PLAINS_NONCENTER_COLORS_TOTAL==0?0:(PLAINS_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/PLAINS_NONCENTER_COLORS_TOTAL;
	public static final int PLAINS_CENTER_WEIGHT_TOTAL = PLAINS_CENTER_WITH_ANY_COLORS_TOTAL + PLAINS_CENTER_NONCOLORED_TOTAL;
	public static final int PLAINS_NONCENTER_WEIGHT_TOTAL = PLAINS_NONCENTER_WITH_ANY_COLORS_TOTAL + PLAINS_NONCENTER_NONCOLORED_TOTAL;
	public static final double PLAINS_VILLAGE_SCALE = (
			PLAINS_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/PLAINS_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ PLAINS_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/PLAINS_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (PLAINS_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/PLAINS_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ PLAINS_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/PLAINS_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] PLAINS_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of plains buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			0, // Red
			(PLAINS_CENTER_GREEN*PLAINS_CENTER_NORMALIZED + PLAINS_NONCENTER_GREEN*PLAINS_NONCENTER_NORMALIZED) * PLAINS_VILLAGE_SCALE, // Green
			0, // Brown
			0, // Blue
			0, // Purple
			0, // Cyan
			0, // Light Gray
			0, // Gray
			0, // Pink
			0, // Lime
			(PLAINS_CENTER_YELLOW*PLAINS_CENTER_NORMALIZED + PLAINS_NONCENTER_YELLOW*PLAINS_NONCENTER_NORMALIZED) * PLAINS_VILLAGE_SCALE, // Yellow
			0, // Light Blue
			0, // Magenta
			0, // Orange
			(PLAINS_CENTER_WHITE*PLAINS_CENTER_NORMALIZED + PLAINS_NONCENTER_WHITE*PLAINS_NONCENTER_NORMALIZED) * PLAINS_VILLAGE_SCALE, // White
	};
	
	public static final double DESERT_CENTER_NORMALIZED = DESERT_CENTER_COLORS_TOTAL==0?0:(DESERT_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/DESERT_CENTER_COLORS_TOTAL;
	public static final double DESERT_NONCENTER_NORMALIZED = DESERT_NONCENTER_COLORS_TOTAL==0?0:(DESERT_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/DESERT_NONCENTER_COLORS_TOTAL;
	public static final int DESERT_CENTER_WEIGHT_TOTAL = DESERT_CENTER_WITH_ANY_COLORS_TOTAL + DESERT_CENTER_NONCOLORED_TOTAL;
	public static final int DESERT_NONCENTER_WEIGHT_TOTAL = DESERT_NONCENTER_WITH_ANY_COLORS_TOTAL + DESERT_NONCENTER_NONCOLORED_TOTAL;
	public static final double DESERT_VILLAGE_SCALE = (
			DESERT_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/DESERT_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ DESERT_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/DESERT_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (DESERT_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/DESERT_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ DESERT_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/DESERT_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] DESERT_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of desert buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			0, // Red
			(DESERT_CENTER_GREEN*DESERT_CENTER_NORMALIZED + DESERT_NONCENTER_GREEN*DESERT_NONCENTER_NORMALIZED) * DESERT_VILLAGE_SCALE, // Green
			0, // Brown
			0, // Blue
			0, // Purple
			(DESERT_CENTER_CYAN*DESERT_CENTER_NORMALIZED + DESERT_NONCENTER_CYAN*DESERT_NONCENTER_NORMALIZED) * DESERT_VILLAGE_SCALE, // Cyan
			0, // Light Gray
			0, // Gray
			0, // Pink
			(DESERT_CENTER_LIME*DESERT_CENTER_NORMALIZED + DESERT_NONCENTER_LIME*DESERT_NONCENTER_NORMALIZED) * DESERT_VILLAGE_SCALE, // Lime
			0, // Yellow
			(DESERT_CENTER_LIGHTBLUE*DESERT_CENTER_NORMALIZED + DESERT_NONCENTER_LIGHTBLUE*DESERT_NONCENTER_NORMALIZED) * DESERT_VILLAGE_SCALE, // Light Blue
			0, // Magenta
			0, // Orange
			(DESERT_CENTER_WHITE*DESERT_CENTER_NORMALIZED + DESERT_NONCENTER_WHITE*DESERT_NONCENTER_NORMALIZED) * DESERT_VILLAGE_SCALE, // White
	};
	
	public static final double TAIGA_CENTER_NORMALIZED = TAIGA_CENTER_COLORS_TOTAL==0?0:(TAIGA_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/TAIGA_CENTER_COLORS_TOTAL;
	public static final double TAIGA_NONCENTER_NORMALIZED = TAIGA_NONCENTER_COLORS_TOTAL==0?0:(TAIGA_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/TAIGA_NONCENTER_COLORS_TOTAL;
	public static final int TAIGA_CENTER_WEIGHT_TOTAL = TAIGA_CENTER_WITH_ANY_COLORS_TOTAL + TAIGA_CENTER_NONCOLORED_TOTAL;
	public static final int TAIGA_NONCENTER_WEIGHT_TOTAL = TAIGA_NONCENTER_WITH_ANY_COLORS_TOTAL + TAIGA_NONCENTER_NONCOLORED_TOTAL;
	public static final double TAIGA_VILLAGE_SCALE = (
			TAIGA_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/TAIGA_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ TAIGA_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/TAIGA_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (TAIGA_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/TAIGA_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ TAIGA_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/TAIGA_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] TAIGA_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of taiga buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			(TAIGA_CENTER_RED*TAIGA_CENTER_NORMALIZED + TAIGA_NONCENTER_RED*TAIGA_NONCENTER_NORMALIZED) * TAIGA_VILLAGE_SCALE, // Red
			0, // Green
			0, // Brown
			(TAIGA_CENTER_BLUE*TAIGA_CENTER_NORMALIZED + TAIGA_NONCENTER_BLUE*TAIGA_NONCENTER_NORMALIZED) * TAIGA_VILLAGE_SCALE, // Blue
			(TAIGA_CENTER_PURPLE*TAIGA_CENTER_NORMALIZED + TAIGA_NONCENTER_PURPLE*TAIGA_NONCENTER_NORMALIZED) * TAIGA_VILLAGE_SCALE, // Purple
			0, // Cyan
			0, // Light Gray
			0, // Gray
			0, // Pink
			0, // Lime
			0, // Yellow
			0, // Light Blue
			0, // Magenta
			0, // Orange
			(TAIGA_CENTER_WHITE*TAIGA_CENTER_NORMALIZED + TAIGA_NONCENTER_WHITE*TAIGA_NONCENTER_NORMALIZED) * TAIGA_VILLAGE_SCALE, // White
	};
	
	public static final double SAVANNA_CENTER_NORMALIZED = SAVANNA_CENTER_COLORS_TOTAL==0?0:(SAVANNA_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/SAVANNA_CENTER_COLORS_TOTAL;
	public static final double SAVANNA_NONCENTER_NORMALIZED = SAVANNA_NONCENTER_COLORS_TOTAL==0?0:(SAVANNA_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/SAVANNA_NONCENTER_COLORS_TOTAL;
	public static final int SAVANNA_CENTER_WEIGHT_TOTAL = SAVANNA_CENTER_WITH_ANY_COLORS_TOTAL + SAVANNA_CENTER_NONCOLORED_TOTAL;
	public static final int SAVANNA_NONCENTER_WEIGHT_TOTAL = SAVANNA_NONCENTER_WITH_ANY_COLORS_TOTAL + SAVANNA_NONCENTER_NONCOLORED_TOTAL;
	public static final double SAVANNA_VILLAGE_SCALE = (
			SAVANNA_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/SAVANNA_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ SAVANNA_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/SAVANNA_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (SAVANNA_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/SAVANNA_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ SAVANNA_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/SAVANNA_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] SAVANNA_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of savanna buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			(SAVANNA_CENTER_RED*SAVANNA_CENTER_NORMALIZED + SAVANNA_NONCENTER_RED*SAVANNA_NONCENTER_NORMALIZED) * SAVANNA_VILLAGE_SCALE, // Red
			0, // Green
			(SAVANNA_CENTER_BROWN*SAVANNA_CENTER_NORMALIZED + SAVANNA_NONCENTER_BROWN*SAVANNA_NONCENTER_NORMALIZED) * SAVANNA_VILLAGE_SCALE, // Brown
			0, // Blue
			0, // Purple
			0, // Cyan
			0, // Light Gray
			0, // Gray
			0, // Pink
			0, // Lime
			(SAVANNA_CENTER_YELLOW*SAVANNA_CENTER_NORMALIZED + SAVANNA_NONCENTER_YELLOW*SAVANNA_NONCENTER_NORMALIZED) * SAVANNA_VILLAGE_SCALE, // Yellow
			0, // Light Blue
			0, // Magenta
			(SAVANNA_CENTER_ORANGE*SAVANNA_CENTER_NORMALIZED + SAVANNA_NONCENTER_ORANGE*SAVANNA_NONCENTER_NORMALIZED) * SAVANNA_VILLAGE_SCALE, // Orange
			(SAVANNA_CENTER_WHITE*SAVANNA_CENTER_NORMALIZED + SAVANNA_NONCENTER_WHITE*SAVANNA_NONCENTER_NORMALIZED) * SAVANNA_VILLAGE_SCALE, // White
	};
	
	public static final double SNOWY_CENTER_NORMALIZED = SNOWY_CENTER_COLORS_TOTAL==0?0:(SNOWY_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/SNOWY_CENTER_COLORS_TOTAL;
	public static final double SNOWY_NONCENTER_NORMALIZED = SNOWY_NONCENTER_COLORS_TOTAL==0?0:(SNOWY_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/SNOWY_NONCENTER_COLORS_TOTAL;
	public static final int SNOWY_CENTER_WEIGHT_TOTAL = SNOWY_CENTER_WITH_ANY_COLORS_TOTAL + SNOWY_CENTER_NONCOLORED_TOTAL;
	public static final int SNOWY_NONCENTER_WEIGHT_TOTAL = SNOWY_NONCENTER_WITH_ANY_COLORS_TOTAL + SNOWY_NONCENTER_NONCOLORED_TOTAL;
	public static final double SNOWY_VILLAGE_SCALE = (
			SNOWY_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/SNOWY_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ SNOWY_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/SNOWY_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (SNOWY_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/SNOWY_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ SNOWY_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/SNOWY_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] SNOWY_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of snowy buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			(SNOWY_CENTER_RED*SNOWY_CENTER_NORMALIZED + SNOWY_NONCENTER_RED*SNOWY_NONCENTER_NORMALIZED) * SNOWY_VILLAGE_SCALE, // Red
			0, // Green
			0, // Brown
			(SNOWY_CENTER_BLUE*SNOWY_CENTER_NORMALIZED + SNOWY_NONCENTER_BLUE*SNOWY_NONCENTER_NORMALIZED) * SNOWY_VILLAGE_SCALE, // Blue
			0, // Purple
			0, // Cyan
			(SNOWY_CENTER_LIGHTGRAY*SNOWY_CENTER_NORMALIZED + SNOWY_NONCENTER_LIGHTGRAY*SNOWY_NONCENTER_NORMALIZED) * SNOWY_VILLAGE_SCALE, // Light Gray
			0, // Gray
			0, // Pink
			0, // Lime
			0, // Yellow
			0, // Light Blue
			0, // Magenta
			0, // Orange
			(SNOWY_CENTER_WHITE*SNOWY_CENTER_NORMALIZED + SNOWY_NONCENTER_WHITE*SNOWY_NONCENTER_NORMALIZED) * SNOWY_VILLAGE_SCALE, // White
	};
	
	public static final double JUNGLE_CENTER_NORMALIZED = JUNGLE_CENTER_COLORS_TOTAL==0?0:(JUNGLE_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/JUNGLE_CENTER_COLORS_TOTAL;
	public static final double JUNGLE_NONCENTER_NORMALIZED = JUNGLE_NONCENTER_COLORS_TOTAL==0?0:(JUNGLE_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/JUNGLE_NONCENTER_COLORS_TOTAL;
	public static final int JUNGLE_CENTER_WEIGHT_TOTAL = JUNGLE_CENTER_WITH_ANY_COLORS_TOTAL + JUNGLE_CENTER_NONCOLORED_TOTAL;
	public static final int JUNGLE_NONCENTER_WEIGHT_TOTAL = JUNGLE_NONCENTER_WITH_ANY_COLORS_TOTAL + JUNGLE_NONCENTER_NONCOLORED_TOTAL;
	public static final double JUNGLE_VILLAGE_SCALE = (
			JUNGLE_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/JUNGLE_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ JUNGLE_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/JUNGLE_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (JUNGLE_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/JUNGLE_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ JUNGLE_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/JUNGLE_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] JUNGLE_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of jungle buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			(JUNGLE_CENTER_RED*JUNGLE_CENTER_NORMALIZED + JUNGLE_NONCENTER_RED*JUNGLE_NONCENTER_NORMALIZED) * JUNGLE_VILLAGE_SCALE, // Red
			0, // Green
			0, // Brown
			0, // Blue
			0, // Purple
			(JUNGLE_CENTER_CYAN*JUNGLE_CENTER_NORMALIZED + JUNGLE_NONCENTER_CYAN*JUNGLE_NONCENTER_NORMALIZED) * JUNGLE_VILLAGE_SCALE, // Cyan
			0, // Light Gray
			0, // Gray
			0, // Pink
			0, // Lime
			(JUNGLE_CENTER_YELLOW*JUNGLE_CENTER_NORMALIZED + JUNGLE_NONCENTER_YELLOW*JUNGLE_NONCENTER_NORMALIZED) * JUNGLE_VILLAGE_SCALE, // Yellow
			0, // Light Blue
			0, // Magenta
			(JUNGLE_CENTER_ORANGE*JUNGLE_CENTER_NORMALIZED + JUNGLE_NONCENTER_ORANGE*JUNGLE_NONCENTER_NORMALIZED) * JUNGLE_VILLAGE_SCALE, // Orange
			(JUNGLE_CENTER_WHITE*JUNGLE_CENTER_NORMALIZED + JUNGLE_NONCENTER_WHITE*JUNGLE_NONCENTER_NORMALIZED) * JUNGLE_VILLAGE_SCALE, // White
	};
	
	public static final double SWAMP_CENTER_NORMALIZED = SWAMP_CENTER_COLORS_TOTAL==0?0:(SWAMP_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/SWAMP_CENTER_COLORS_TOTAL;
	public static final double SWAMP_NONCENTER_NORMALIZED = SWAMP_NONCENTER_COLORS_TOTAL==0?0:(SWAMP_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/SWAMP_NONCENTER_COLORS_TOTAL;
	public static final int SWAMP_CENTER_WEIGHT_TOTAL = SWAMP_CENTER_WITH_ANY_COLORS_TOTAL + SWAMP_CENTER_NONCOLORED_TOTAL;
	public static final int SWAMP_NONCENTER_WEIGHT_TOTAL = SWAMP_NONCENTER_WITH_ANY_COLORS_TOTAL + SWAMP_NONCENTER_NONCOLORED_TOTAL;
	public static final double SWAMP_VILLAGE_SCALE = (
			SWAMP_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/SWAMP_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ SWAMP_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/SWAMP_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (SWAMP_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/SWAMP_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ SWAMP_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/SWAMP_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] SWAMP_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of swamp buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			(SWAMP_CENTER_BLACK*SWAMP_CENTER_NORMALIZED + SWAMP_NONCENTER_BLACK*SWAMP_NONCENTER_NORMALIZED) * SWAMP_VILLAGE_SCALE, // Black
			(SWAMP_CENTER_RED*SWAMP_CENTER_NORMALIZED + SWAMP_NONCENTER_RED*SWAMP_NONCENTER_NORMALIZED) * SWAMP_VILLAGE_SCALE, // Red
			(SWAMP_CENTER_GREEN*SWAMP_CENTER_NORMALIZED + SWAMP_NONCENTER_GREEN*SWAMP_NONCENTER_NORMALIZED) * SWAMP_VILLAGE_SCALE, // Green
			0, // Brown
			0, // Blue
			(SWAMP_CENTER_PURPLE*SWAMP_CENTER_NORMALIZED + SWAMP_NONCENTER_PURPLE*SWAMP_NONCENTER_NORMALIZED) * SWAMP_VILLAGE_SCALE, // Purple
			0, // Cyan
			0, // Light Gray
			0, // Gray
			0, // Pink
			0, // Lime
			0, // Yellow
			0, // Light Blue
			0, // Magenta
			0, // Orange
			0 // White
	};
	
	public static final double GROVE_CENTER_NORMALIZED = GROVE_CENTER_COLORS_TOTAL==0?0:(GROVE_NONCENTER_COLORS_TOTAL==0?1:CENTER_WEIGHT_NORMALIZED)/GROVE_CENTER_COLORS_TOTAL;
	public static final double GROVE_NONCENTER_NORMALIZED = GROVE_NONCENTER_COLORS_TOTAL==0?0:(GROVE_CENTER_COLORS_TOTAL==0?1:NONCENTERS_WEIGHT_NORMALIZED)/GROVE_NONCENTER_COLORS_TOTAL;
	public static final int GROVE_CENTER_WEIGHT_TOTAL = GROVE_CENTER_WITH_ANY_COLORS_TOTAL + GROVE_CENTER_NONCOLORED_TOTAL;
	public static final int GROVE_NONCENTER_WEIGHT_TOTAL = GROVE_NONCENTER_WITH_ANY_COLORS_TOTAL + GROVE_NONCENTER_NONCOLORED_TOTAL;
	public static final double GROVE_VILLAGE_SCALE = (
			GROVE_CENTER_WITH_ANY_COLORS_TOTAL*CENTER_WEIGHT_NORMALIZED/GROVE_CENTER_WEIGHT_TOTAL // Fraction of centers that are colored, then weighted by frequency of centers vs non-centers
			+ GROVE_NONCENTER_WITH_ANY_COLORS_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/GROVE_NONCENTER_WEIGHT_TOTAL) // Fraction of non-centers that are colored, then weighted by frequency of non-centers vs centers
			/ (GROVE_CENTER_NONCOLORED_TOTAL*CENTER_WEIGHT_NORMALIZED/GROVE_CENTER_WEIGHT_TOTAL // Fraction of centers that are not colored, then weighted by frequency of centers vs non-centers
			+ GROVE_NONCENTER_NONCOLORED_TOTAL*NONCENTERS_WEIGHT_NORMALIZED/GROVE_NONCENTER_WEIGHT_TOTAL); // Fraction of non-centers that are not colored, then weighted by frequency of non-centers vs centers
	public static final double[] GROVE_COLOR_WEIGHTS_APPENDABLE = new double[]{
			// If S is the frequency of grove buildings without any colorized blocks, then normalized such that
			// when you add these values element-wise to COLOR_WEIGHTS, then one of these colors will be picked
			// at a rate of 1-S, and COLOR_WEIGHTS will be picked at a rate of S.
			0, // Black
			(GROVE_CENTER_RED*GROVE_CENTER_NORMALIZED + GROVE_NONCENTER_RED*GROVE_NONCENTER_NORMALIZED) * GROVE_VILLAGE_SCALE, // Red
			0, // Green
			0, // Brown
			0, // Blue
			0, // Purple
			0, // Cyan
			0, // Light Gray
			(GROVE_CENTER_GRAY*GROVE_CENTER_NORMALIZED + GROVE_NONCENTER_GRAY*GROVE_NONCENTER_NORMALIZED) * GROVE_VILLAGE_SCALE, // Gray
			(GROVE_CENTER_PINK*GROVE_CENTER_NORMALIZED + GROVE_NONCENTER_PINK*GROVE_NONCENTER_NORMALIZED) * GROVE_VILLAGE_SCALE, // Pink
			0, // Lime
			(GROVE_CENTER_YELLOW*GROVE_CENTER_NORMALIZED + GROVE_NONCENTER_YELLOW*GROVE_NONCENTER_NORMALIZED) * GROVE_VILLAGE_SCALE, // Yellow
			0, // Light Blue
			0, // Magenta
			0, // Orange
			(GROVE_CENTER_WHITE*GROVE_CENTER_NORMALIZED + GROVE_NONCENTER_WHITE*GROVE_NONCENTER_NORMALIZED) * GROVE_VILLAGE_SCALE, // White
	};
	
	public static double[] getColorWeightsBasedOnVillageType(FunctionsVN.VillageType villageType) {
		if (villageType != null) {
			// Change color weighting based on village type
			switch(villageType) {
			case PLAINS: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, PLAINS_COLOR_WEIGHTS_APPENDABLE);
			case DESERT: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, DESERT_COLOR_WEIGHTS_APPENDABLE);
			case TAIGA: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, TAIGA_COLOR_WEIGHTS_APPENDABLE);
			case SAVANNA: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, SAVANNA_COLOR_WEIGHTS_APPENDABLE);
			case SNOWY: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, SNOWY_COLOR_WEIGHTS_APPENDABLE);
			case JUNGLE: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, JUNGLE_COLOR_WEIGHTS_APPENDABLE);
			case SWAMP: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, SWAMP_COLOR_WEIGHTS_APPENDABLE);
			case GROVE: return FunctionsVN.sumTwoArraysElementWise(COLOR_WEIGHTS, GROVE_COLOR_WEIGHTS_APPENDABLE);
			default: break;
			}
		}
		
		return BannerGenerator.COLOR_WEIGHTS;
	}
	
//	// Print out color weightings for plotting in python
//	static {
//		String[] colorNames = new String[] {"black", "red", "green", "brown", "blue", "purple", "cyan", "light gray", "gray", "pink", "lime", "yellow", "light blue", "magenta", "orange", "white"};
//		
//		LogHelper.info("\nColor defaults:");
//		for (int i=0; i<COLOR_WEIGHTS.length; i++)
//		{
//			LogHelper.info("    " + COLOR_WEIGHTS[i] + ", # " + colorNames[i]);
//		}
//		
//		for (FunctionsVN.VillageType villageType : FunctionsVN.VillageType.values())
//		{
//			LogHelper.info("\n"+villageType);
//			for (int i=0; i<COLOR_WEIGHTS.length; i++)
//			{
//				LogHelper.info("    " + getColorWeightsBasedOnVillageType(villageType)[i] + ", # " + colorNames[i]);
//			}
//		}
//	}
	
	/**
	 * Generates a random banner pattern based on internal Markovian values
	 * for how flag pieces come together in real life.
	 * 
	 * forceBannerColor forces a specific meta value for the base color.
	 * This is intended for backward compatibility with villages that have a previously generated "village color."
	 * Enter a value below 0 to ignore this and draw a random value for the banner.
	 */
	public static Object[] randomBannerArrays(Random random, FunctionsVN.VillageType villageType, int forceBannerColor, int forceBannerColor2)
	{
		int chosencountry;
		String[] baseTemplate;
		int[] baseColors;
		String[] accentTemplate;
		int[] accentColors;
		
		while (true)
		{
			// Select the base template to use.
			
			// Set random booleans to decide all possible pattern mirrorings
			boolean b1 = random.nextBoolean();
			boolean b1a = random.nextBoolean();
			boolean b2 = random.nextBoolean();
			boolean b2a = random.nextBoolean();
			boolean b3 = random.nextBoolean();
			boolean b4 = random.nextBoolean();
			boolean ba1 = random.nextBoolean();
			boolean ba1a = random.nextBoolean();
			boolean bac1 = random.nextBoolean();
			int bac2 = random.nextInt(3);
			
			// The symbol to fill in for a random "sigil"
			String sigil = Reference.DYED_THING;
			switch(random.nextInt(6))
			{
				case 0:
					sigil = ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON); // Canton
					break;
				case 1:
					sigil = Reference.LOZENGE; // Lozenge
					break;
				case 2:
					sigil = Reference.ROUNDEL; // Roundel
					break;
				case 3:
					sigil = Reference.DYED_FLOWER_CHARGE; // Flower Charge
					break;
				case 4:
					sigil = Reference.DYED_CREEPER_CHARGE; // Creeper Charge
					break;
			}
			
			// Because rarer colors become more common the more you draw, the best solution is
			// to only draw and shuffle the colors AFTER you know how many you need.
			int colorcount = 0;
			
			
			/**
			 * 2D object containing the pattern data.
			 * Each row is a decomposed template from a country's flag.
			 * 
			 * Column 0 is a String array with ordered instructions to assemble a base pattern. It could be empty.
			 * Column 1 is a corresponding int array instructing the generator whether any colors should be re-used in the pattern.
			 * Column 2 is a String array with ordered instructions to assemble an accent pattern. It could be empty.
			 * Column 3 is a corresponding int array instructing the generator whether any base colors should be re-used in the accent.
			 * 
			 * Essentially you'll choose a random row and take column 0 and 1 for the base pattern, and then choose another random row
			 * (it could possibly be the same) and take column 2 and 3 for the accent pattern.
			 */
			Object[][] nationBaseTemplates = {
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Afghanistan
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_CREEPER_CHARGE}, new int[]{-2} }, // Albania
					{ new String[]{b1 ? Reference.PER_FESS : Reference.PER_FESS_INVERTED}, new int[]{-2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Algeria
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Andorra
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Angola
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.BEHIND, Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Antigua and Barbuda
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Argentina
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Armenia
					{ new String[]{}, new int[]{}, new String[]{}, new int[]{} }, // Australia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{}, new int[]{} }, // Austria
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Azerbaijan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, 1, -2}, new String[]{}, new int[]{} }, // Bahamas
					{ new String[]{b1 ? Reference.BASE_INDENTED : Reference.CHIEF_INDENTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Bahrain
					{ new String[]{}, new int[]{}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Bangladesh
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, 1}, new String[]{sigil}, new int[]{1} }, // Barbados
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b2 ? Reference.BASE_INDENTED : Reference.CHIEF_INDENTED}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Belarus
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Belgium
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Belize
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Benin
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED)}, new int[]{-2}, new String[]{Reference.DYED_CREEPER_CHARGE}, new int[]{-2} }, // Bhutan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{bac1 ? 1 : 2} }, // Bolivia
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED), b1==b1a ? Reference.CHIEF : Reference.BASE}, new int[]{-2, 1}, new String[]{}, new int[]{} }, // Bosnia and Herzegovina
					{ new String[]{Reference.PALY, b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2, 2}, new String[]{}, new int[]{} }, // Botswana
					{ new String[]{}, new int[]{}, new String[]{Reference.LOZENGE, Reference.ROUNDEL}, new int[]{-2} }, // Brazil
					{ new String[]{b1 ? Reference.BEND : Reference.BEND_SINISTER, b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED)}, new int[]{-2, -2}, new String[]{sigil}, new int[]{-2} }, // Brunei
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Bulgaria
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Burkina Faso
					{ new String[]{b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON, !b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, 1}, new String[]{Reference.SALTIRE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Burundi
					{ new String[]{Reference.PALY, b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2, 2}, new String[]{}, new int[]{} }, // Cabo Verde
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.LOZENGE}, new int[]{-2} }, // Cambodia
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Cameroon
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, 1}, new String[]{sigil}, new int[]{1} }, // Canada
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, Reference.FESS}, new int[]{-2, -2, -2, -2}, new String[]{}, new int[]{} }, // Central African Republic
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Chad
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Chile
					{ new String[]{}, new int[]{}, new String[]{}, new int[]{} }, // China
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Colombia
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b4 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2, -2}, new String[]{}, new int[]{} }, // Comoros
					{ new String[]{b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2}, new String[]{}, new int[]{} }, // Congo, DR
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED), b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Congo, R
					{ new String[]{Reference.PALY, Reference.PALE}, new int[]{-2, -2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Costa Rica
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Cote d'Ivoire
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_CREEPER_CHARGE}, new int[]{bac1 ? 0 : 1} }, // Croatia
					{ new String[]{Reference.PALY, b2 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Cuba
					{ new String[]{}, new int[]{}, new String[]{sigil}, new int[]{-2} }, // Cyprus
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Czechia
					{ new String[]{Reference.CROSS}, new int[]{-2}, new String[]{}, new int[]{} }, // Denmark
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Djibouti
					{ new String[]{Reference.PALE, Reference.FESS, Reference.CROSS}, new int[]{-2, -2, -2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Dominica
					{ new String[]{b1 ? (b1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (b1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON), !b1 ? (!b1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (!b1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON), b1 ? (!b1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (!b1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON), !b1 ? (b1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (b1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON), Reference.PALE}, new int[]{-2, 1, -2, 3, 0}, new String[]{Reference.ROUNDEL}, new int[]{bac1 ? 1 : 2} }, // Dominican Republic
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{bac2} }, // Ecuador
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{-2} }, // Egypt
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // El Salvador
					{ new String[]{Reference.CROSS}, new int[]{-2}, new String[]{}, new int[]{} }, // England
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Equatorial Guinea
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Eritrea
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Estonia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, Reference.PALE}, new int[]{-2, 1, -2}, new String[]{Reference.LOZENGE}, new int[]{-2} }, // Eswatini
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Ethiopia
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Fiji
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.PER_FESS_INVERTED : Reference.PER_FESS, Reference.PALE}, new int[]{-2, 1, 0}, new String[]{}, new int[]{} }, // Finland
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // France
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Gabon
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, Reference.PALE}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Gambia
					{ new String[]{Reference.CROSS}, new int[]{-2}, new String[]{}, new int[]{} }, // Georgia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Germany
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Ghana
					{ new String[]{Reference.PALY}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{0} }, // Greece
					{ new String[]{b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON, !b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, 1}, new String[]{Reference.BORDURE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Grenada
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, 1}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Guatemala
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Guinea
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Guinea-Bissau
					{ new String[]{b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2}, new String[]{}, new int[]{} }, // Guyana
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{Reference.DYED_CREEPER_CHARGE}, new int[]{-2} }, // Haiti
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{}, new int[]{} }, // Honduras
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Hungary
					{ new String[]{Reference.FESS, Reference.PALE, Reference.CROSS}, new int[]{-2, 1, -2}, new String[]{}, new int[]{} }, // Iceland
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // India
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Indonesia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_THING}, new int[]{bac1 ? 1 : 2} }, // Iran
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{-2} }, // Iraq
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Ireland
					{ new String[]{Reference.PALY, Reference.PALE}, new int[]{-2, 0}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{1} }, // Israel
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Italy
					{ new String[]{b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON, !b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON, Reference.SALTIRE}, new int[]{-2, 1, -2}, new String[]{}, new int[]{} }, // Jamaica
					{ new String[]{}, new int[]{}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Japan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Jordan
					{ new String[]{}, new int[]{}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Kazakhstan
					{ new String[]{Reference.PALY, b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2, -2}, new String[]{Reference.ROUNDEL}, new int[]{0} }, // Kenya
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.BEHIND, Reference.ROUNDEL}, new int[]{-2} }, // Kiribati
					{ new String[]{}, new int[]{}, new String[]{sigil}, new int[]{-2} }, // Kosovo
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Kuwait
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Kyrgyzstan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Laos
					{ new String[]{Reference.PALE}, new int[]{-2}, new String[]{}, new int[]{} }, // Lativa
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{sigil}, new int[]{-2} }, // Lebanon
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{-2} }, // Lethoso
					{ new String[]{Reference.PALY}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Liberia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Libya
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Liechtenstein
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Lithuania
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Luxembourg
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Madagascar
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, Reference.DYED_FLOWER_CHARGE, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 0, -2}, new String[]{}, new int[]{} }, // Malawi
					{ new String[]{Reference.PALY}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Malaysia
					{ new String[]{Reference.BORDURE}, new int[]{-2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Maldives
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Mali
					{ new String[]{b1 ? Reference.PER_FESS : Reference.PER_FESS_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Malta
					{ new String[]{b1 ? Reference.BEND : Reference.BEND_SINISTER, b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED)}, new int[]{-2, 0}, new String[]{}, new int[]{} }, // Marshall Islands
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Mauritania
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b2 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Mauritius
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{sigil}, new int[]{-2} }, // Mexico
					{ new String[]{}, new int[]{}, new String[]{Reference.LOZENGE}, new int[]{-2} }, // Micronesia
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{sigil}, new int[]{-2} }, // Moldova
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Monaco
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, 1}, new String[]{}, new int[]{} }, // Mongolia
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_CREEPER_CHARGE, Reference.BORDURE}, new int[]{-1} }, // Montenegro
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Morocco
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Mozambique
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Myanmar
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED), b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Namibia
					{ new String[]{Reference.PALE}, new int[]{-2}, new String[]{}, new int[]{} }, // Nauru
					//{ new String[]{}, new int[]{}, new String[]{}, new int[]{} }, // Nepal
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Netherlands
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // New Zealand
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Nicaragua
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.ROUNDEL}, new int[]{bac1 ? 1 : 2} }, // Niger
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, 1}, new String[]{}, new int[]{} }, // Nigeria
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // North Korea
					{ new String[]{Reference.CROSS, Reference.SALTIRE}, new int[]{-2, 1}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{0, 1} }, // North Macedonia
					{ new String[]{Reference.FESS, Reference.PALE, Reference.CROSS}, new int[]{-2, 1, -2}, new String[]{}, new int[]{} }, // Norway
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Oman
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Pakistan
					{ new String[]{}, new int[]{}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Palau
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Palestine
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? (b2a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (b2a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON), !b2 ? (!b2a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (!b2a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2, -2, -2, 2}, new String[]{}, new int[]{} }, // Panama
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED)}, new int[]{-2}, new String[]{}, new int[]{} }, // Papua New Guinea
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Paraguay
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, 1}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Peru
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b2 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Philippines
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Poland
					{ new String[]{b1 ? Reference.PER_FESS : Reference.PER_FESS_INVERTED}, new int[]{-2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Portugal
					{ new String[]{b1 ? Reference.BASE_INDENTED : Reference.CHIEF_INDENTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Qatar
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Romania
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Russia
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Rwanda
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED), b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Saint Kitts and Nevis
					{ new String[]{}, new int[]{}, new String[]{sigil}, new int[]{-2} }, // Saint Lucia
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{sigil}, new int[]{bac1 ? 1 : 2} }, // Saint Vincent and the Grenadines
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Samoa
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // San Marino
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, 1, -2}, new String[]{}, new int[]{} }, // Sao Tome and Principe
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_CREEPER_CHARGE}, new int[]{-2} }, // Saudi Arabia
					{ new String[]{Reference.SALTIRE}, new int[]{-2}, new String[]{}, new int[]{} }, // Scotland
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{bac1 ? 1 : 2, -1} }, // Senegal
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{bac1 ? 1 : 2} }, // Serbia
					//{ new String[]{}, new int[]{}, new String[]{}, new int[]{} }, // Seychelles
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Sierra Leone
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Singapore
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{bac2} }, // Slovakia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{sigil}, new int[]{bac2} }, // Slovenia
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED), b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Solomon Islands
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-1} }, // Somalia
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // South Africa
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2} }, // South Korea
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, Reference.PALE, b4 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2, -2}, new String[]{}, new int[]{} }, // South Sudan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, 1}, new String[]{sigil}, new int[]{1} }, // Spain
					{ new String[]{b1 ? Reference.PER_FESS : Reference.PER_FESS_INVERTED, b1 ? Reference.CHIEF : Reference.BASE}, new int[]{-2, -2}, new String[]{Reference.BORDURE}, new int[]{-2} }, // Sri Lanka
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Sudan
					{ new String[]{Reference.PALY, Reference.PALE}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-2, -1} }, // Suriname
					{ new String[]{b1 ? Reference.BASE : Reference.CHIEF, !b1 ? Reference.PER_FESS_INVERTED : Reference.PER_FESS, Reference.PALE}, new int[]{-2, 1, 0}, new String[]{}, new int[]{} }, // Sweden
					{ new String[]{Reference.FESS, Reference.PALE, Reference.BASE, Reference.CHIEF, Reference.BORDURE}, new int[]{-2, 1, 0, 0, 0}, new String[]{}, new int[]{} }, // Switzerland
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Syria
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Taiwan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{Reference.DYED_FLOWER_CHARGE}, new int[]{-2} }, // Tajikistan
					{ new String[]{b1 ? (b1a ? Reference.PER_BEND_INVERTED : Reference.PER_BEND) : (b1a ? Reference.PER_BEND_SINISTER : Reference.PER_BEND_SINISTER_INVERTED), b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Tanzania
					{ new String[]{Reference.PALY, Reference.PALE}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Thailand
					{ new String[]{b1 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2}, new String[]{}, new int[]{} }, // Timor-Leste
					{ new String[]{Reference.PALY}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Togo
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Tonga
					{ new String[]{b1 ? Reference.BEND : Reference.BEND_SINISTER}, new int[]{-2}, new String[]{}, new int[]{} }, // Trinidad and Tobago
					{ new String[]{}, new int[]{}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Tunisia
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_THING}, new int[]{-2} }, // Turkey
					{ new String[]{b1 ? Reference.BASE_INDENTED : Reference.CHIEF_INDENTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Turkmenistan
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Tuvalu
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED, Reference.PALY}, new int[]{-2, -2}, new String[]{Reference.ROUNDEL}, new int[]{-2} }, // Uganda
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Ukraine
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.BASE : Reference.CHIEF}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // United Arab Emirates
					{ new String[]{b1 ? Reference.BEND : Reference.BEND_SINISTER, !b1 ? Reference.BEND : Reference.BEND_SINISTER, Reference.SALTIRE, Reference.FESS, Reference.PALE, Reference.CROSS}, new int[]{-2, 1, -2, 1, 1, 3}, new String[]{}, new int[]{} }, // United Kingdom
					{ new String[]{Reference.PALY}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // United States
					{ new String[]{Reference.PALY}, new int[]{-2}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Uruguay
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Uzbekistan
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, 0}, new String[]{}, new int[]{} }, // Vanuatu
					{ new String[]{b1 ? Reference.PER_FESS : Reference.PER_FESS_INVERTED}, new int[]{-2}, new String[]{}, new int[]{} }, // Vatican City
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Venezuela
					{ new String[]{}, new int[]{}, new String[]{Reference.DYED_FLOWER_CHARGE, Reference.ROUNDEL}, new int[]{-1} }, // Vietnam
					{ new String[]{b1 ? Reference.PER_PALE : Reference.PER_PALE_INVERTED}, new int[]{-2}, new String[]{Reference.DYED_CREEPER_CHARGE}, new int[]{-2} }, // Wales
					{ new String[]{b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER, !b1 ? Reference.PALE_DEXTER : Reference.PALE_SINISTER}, new int[]{-2, -2}, new String[]{}, new int[]{} }, // Yemen
					{ new String[]{}, new int[]{}, new String[]{ba1 ? (ba1a ? Reference.CHIEF_DEXTER_CANTON : Reference.CHIEF_SINISTER_CANTON) : (ba1a ? Reference.BASE_DEXTER_CANTON : Reference.BASE_SINISTER_CANTON)}, new int[]{-2} }, // Zambia
					{ new String[]{Reference.PALY, Reference.PALE, b3 ? Reference.CHEVRON : Reference.INVERTED_CHEVRON}, new int[]{-2, -2, -2}, new String[]{}, new int[]{} }, // Zimbabwe
					// Custom flaggy stuff that's otherwise unused patterns
					{ new String[]{Reference.FORCE_ACCENT, b1 ? Reference.DYED_FIELD_MASONED : (b1a ? Reference.GRADIENT : Reference.BASE_GRADIENT)}, new int[]{-2}, new String[]{ ba1 ? Reference.DYED_BORDURE_INDENTED : Reference.DYED_SKULL_CHARGE }, new int[]{-2} },
			};
			
			// Choose the base
			chosencountry = random.nextInt(nationBaseTemplates.length);
			baseTemplate = (String[]) nationBaseTemplates[chosencountry][0];
			baseColors = (int[]) nationBaseTemplates[chosencountry][1];
			
			// Choose the accent
			// Force an accent if the base template contains the FORCEACCENT key in slot 0
			while (true)
			{
				chosencountry = random.nextInt(nationBaseTemplates.length);
				accentTemplate = (String[]) nationBaseTemplates[chosencountry][2];
				accentColors = (int[]) nationBaseTemplates[chosencountry][3];
				
				if (baseTemplate.length > 0 && baseTemplate[0].equals(Reference.FORCE_ACCENT) && accentTemplate.length == 0) {continue;} // Not valid. Try again.
				break;
			}
			
			// Simplifies calculations below
			int baseTemplateLengthWithoutTriggers = baseTemplate.length - ((baseTemplate.length > 0 && baseTemplate[0].equals(Reference.FORCE_ACCENT)) ? 1 : 0);
			int accentTemplateLengthWithoutTriggers = accentTemplate.length - ((accentTemplate.length > 0 && accentTemplate[0].equals(Reference.BEHIND)) ? 1 : 0);
			
			// Do a bunch of checks. If passed, break out.
			boolean illegalcolors = false;
			
			// Check to see if the accent references an index outside baseColors
			for (int cmeta : accentColors)
			{
				if(cmeta>=baseColors.length)
				{
					illegalcolors = true;
					break;
				}
			}
			if (
					baseTemplateLengthWithoutTriggers == 0 && // There is no base pattern, and... 
					((accentColors.length  == 1 && accentColors[0] != -2) // ...the single accent pattern doesn't add any new colors
					|| (accentColors.length == 2 &&
					(accentColors[0] != -2 && accentColors[1] != -2) // ...the double accent pattern doesn't add any new colors
					))
					|| illegalcolors
					) 
			{
				continue;
			}
			
			
			
			if(
					baseTemplateLengthWithoutTriggers == baseColors.length
					&& (accentTemplate.length - ((accentTemplate.length > 0 && accentTemplate[0].equals(Reference.BEHIND)) ? 1 : 0)) == accentColors.length
					&& (baseTemplateLengthWithoutTriggers + accentTemplate.length - (accentTemplate.length > 0 && accentTemplate[0].equals(Reference.BEHIND) ? 1 : 0)) <= 6 // You are limited to six layers in survival
					&& (baseTemplateLengthWithoutTriggers + accentTemplate.length - (accentTemplate.length > 0 && accentTemplate[0].equals(Reference.BEHIND) ? 1 : 0)) > 0 // I'd rather not have completely blank banners
					)
			{
				break;
			}
			
		}
		
		
		// Populate the color palette that will be applied to the banner
		
		// Count how many colors are needed
		int colorcount=1; // Starts at 1 because you need one for the banner
		for (int color : baseColors)
		{
			if (color==-2) {colorcount++;}
		}
		for (int color : accentColors)
		{
			if (color==-2) {colorcount++;}
		}
		
		double[] colorWeightsPlusVillageTypeWeighting = BannerGenerator.getColorWeightsBasedOnVillageType(villageType);
		
		ArrayList<Integer> bannerColors = new ArrayList<Integer>();
		
		while (bannerColors.size() < colorcount)
		{
			if (forceBannerColor>=0 && bannerColors.size()==0) {bannerColors.add(forceBannerColor);} // In case you're backporting a banner for a previously created village
			if (forceBannerColor2>=0 && bannerColors.size()==1)  {bannerColors.add(forceBannerColor2);}
			
			int newpotentialcolor = (Integer) FunctionsVN.weightedRandom(COLOR_METAS, colorWeightsPlusVillageTypeWeighting, random);
			// Search through the already-collected numbers and see if this new one is unique
			boolean flag = true;
			if (bannerColors.size() > 0)
			{
				for (int i : bannerColors)
				{
					if (
							i==newpotentialcolor // Color is already in the set, so reject it.
							// Reject the color if it should not be paired with certain other colors
//							|| ((i==2 && newpotentialcolor==10) || (i==10 && newpotentialcolor==2)) // Lime and Green
//							|| ((i==5 && newpotentialcolor==13) || (i==13 && newpotentialcolor==5)) // Magenta and Purple
//							|| ((i==6 && newpotentialcolor==12) || (i==12 && newpotentialcolor==6)) // Light Blue and Cyan
							)
					{flag = false; break;}
				}
			}
			if (flag) {bannerColors.add(newpotentialcolor);}
		}
		// DON'T shuffle the set, or else the forced banner color is no longer the base color!
		
		// Now that you have your patterns and colors, construct the arrays that will be passed to the makeBanner function
		
		ArrayList<String> patternArray = new ArrayList<String>();
		ArrayList<Integer> colorArray = new ArrayList<Integer>();
		colorArray.add(bannerColors.get(0)); // Add the base banner color
		
		// Add in the base template and colors
		int colorint = 1;
		boolean isAccentForced = (baseTemplate.length > 0 && baseTemplate[0].equals(Reference.FORCE_ACCENT));
		
		for (int i=0; i < baseTemplate.length - (isAccentForced ? 1 : 0); i++)
		{
			// Add pattern piece
			patternArray.add(baseTemplate[i+(isAccentForced ? 1 : 0)]);
			
			// Add color value
			if (baseColors[i]==-2) // -2 indicates "draw a new color"
			{
				colorArray.add(bannerColors.get(colorint++));
			}
			else if (baseColors[i]==-1) // -1 indicates "duplicate the color in the previous index"; used for accents
			{
				colorArray.add(colorArray.get(colorArray.size()-1));
			}
			else // Otherwise, the value is a reference to a specific layer's color
			{
				colorArray.add(colorArray.get(baseColors[i]));
			}
		}
		
		// Add in the accent template and colors
		boolean isAccentBackground = accentTemplate.length > 0 && accentTemplate[0].equals(Reference.BEHIND); // This switches on if the accent is intended to fall between the starting banner and the base pattern
		
		for (int i=0; i<accentColors.length; i++)
		{
			// Add pattern piece
			if (isAccentBackground)
			{
				// Add behind base pattern
				patternArray.add(i, accentTemplate[i+1]);
			}
			else
			{
				// Add as topmost layer
				patternArray.add(accentTemplate[i]);
			}
			
			
			// Add color value
			if (accentColors[i]==-2) // -2 indicates "draw a new color"
			{
				if (isAccentBackground)
				{
					colorArray.add(i+1, bannerColors.get(colorint++));
				}
				else
				{
					colorArray.add(bannerColors.get(colorint++));
				}
			}
			else if (accentColors[i]==-1) // -1 indicates "duplicate the color in the previous index"; used for accents
			{
				if (isAccentBackground)
				{
					colorArray.add(i+1, colorArray.get(i));
				}
				else
				{
					colorArray.add(colorArray.get(colorArray.size()-1));
				}
				
			}
			else // Otherwise, the value is a reference to a specific layer's color
			{
				if (isAccentBackground)
				{
					colorArray.add(i+1, colorArray.get(accentColors[i]+i));
				}
				else
				{
					colorArray.add(colorArray.get(accentColors[i]));
				}
				
			}
			
		}
		// Okay so now at this stage, we should have a length N pattern array and length N+1 color array.
		
		return new Object[]{patternArray, colorArray}; // Return the bundle, to be re-packaged via makeBanner in order to actually make the banner.
				
	}
	
	
    /**
     * Creates a new banner design.
     * Inputs two arrays specifying the patterns and their colors to overlay onto the base.
     * patternColors must be one element longer than patterns, because element 0 is the banner base color.
     */
    public static ItemStack makeBanner(@Nullable ArrayList<String> patterns, @Nullable ArrayList<Integer> patternColors)
    {
		ItemStack bannerstack = ModObjects.chooseModBannerItem();
		
		if (bannerstack==null) {return null;} // Not using a supported mod with banners
		
        NBTTagCompound nbttagcompound1 = new NBTTagCompound();
        
        // Method copied over from 1.10's ItemStack$getSubCompound, which allows you to create the sub compound if one does not exist.
        if (bannerstack.getTagCompound() != null && bannerstack.getTagCompound().hasKey(Reference.KEY_BlockEntityTag, 10))
        {
        	nbttagcompound1 = bannerstack.getTagCompound().getCompoundTag(Reference.KEY_BlockEntityTag);
        }
        else
        {
            NBTTagCompound nbttagcompound = new NBTTagCompound();
            bannerstack.setTagInfo(Reference.KEY_BlockEntityTag, nbttagcompound);
            nbttagcompound1 = nbttagcompound;
        }
        
        // TODO - Et Futurum and Gany's Surface use reverse order for dye color meta, which is normal order for block color meta.
        // This will need to change to accommodate mods that use normal dye meta order.
        nbttagcompound1.setInteger(Reference.KEY_Base, 15-(patternColors.get(0) & 15));
        
        NBTTagList nbttaglist = null;

        if (nbttagcompound1.hasKey(Reference.KEY_Patterns, 9))
        {
            nbttaglist = nbttagcompound1.getTagList(Reference.KEY_Patterns, 10);
        }
        else
        {
            nbttaglist = new NBTTagList();
            nbttagcompound1.setTag(Reference.KEY_Patterns, nbttaglist);
        }
        
        // Set the overlay patterns here
        NBTTagCompound patterntag;
        
        if (patterns!=null && patternColors!= null
        		&& (patterns.size() == patternColors.size()-1)
        		)
        for (int i=0; i < patterns.size(); i++)
        {
        	patterntag = new NBTTagCompound();
            patterntag.setString(Reference.KEY_Pattern, patterns.get(i));
            // TODO - Et Futurum and Gany's Surface use reverse order for dye color meta, which is normal order for block color meta.
            // This will need to change to accommodate mods that use normal dye meta order.
            patterntag.setInteger(Reference.KEY_Color, 15-(patternColors.get(i+1) & 15));
            nbttaglist.appendTag(patterntag);
        }
        
        return bannerstack;
    }
	
    /**
     * Creates a new banner design.
     * Inputs an NBTTagCompound containing the banner pattern and color: specifically, BlockEntityTag
     */
    public static ItemStack makeBanner(NBTTagCompound bannertagcompound)
    {
    	ItemStack bannerstack = ModObjects.chooseModBannerItem();
		
		if (bannerstack==null) {return null;} // Not using a supported mod with banners
    	
    	bannerstack.setTagInfo(Reference.KEY_BlockEntityTag, bannertagcompound);
    	
    	return bannerstack;
    }
    
    
	/**
	 * Inputs a banner stack and returns an NBTTagCompound.
	 * Element 0 is the integer representing the base color.
	 * Element 1 is a tag list containing all of the applied pattern info, in order.
	 */
	public static NBTTagCompound getNBTFromBanner(ItemStack bannerstack)
	{
		NBTTagCompound topcompound = bannerstack.getTagCompound();
		NBTTagCompound nbttagcompound1 = topcompound.getCompoundTag(Reference.KEY_BlockEntityTag);
        return nbttagcompound1;
	}
	
	
	/**
	 * This method gets and returns the NBTTagCompound containing the village banner data, 
	 * creating it if necessary. It also returns the village's name.
	 * ONLY run this with !world.isRemote
	 */
	public static Object[] getVillageBannerData(EntityLivingBase entity)
	{
		NBTTagCompound bannerNBT = new NBTTagCompound(); // The thing we're after
		String locationFullName = Reference.EMPTYSTRING; // Also returned, in case it's useful.
		
		if (!entity.worldObj.isRemote)
		{
			// Generate banner info, regardless of if we make a banner.
			FunctionsVN.VillageType villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(entity.worldObj.getWorldChunkManager(), (int)entity.posX, (int)entity.posZ);
			villageType = FunctionsVN.VillageType.changeVillageTypeToNullIfDefaultedPlains(villageType, entity.worldObj, (int)entity.posX, (int)entity.posZ); // Resets to default color pool if this is a "default" Plains type
	        
    		Object[] newRandomBanner = BannerGenerator.randomBannerArrays(entity.worldObj.rand, villageType, -1, -1);
			ArrayList<String> patternArray = (ArrayList<String>) newRandomBanner[0];
			ArrayList<Integer> colorArray = (ArrayList<Integer>) newRandomBanner[1];
			ItemStack villageBanner = BannerGenerator.makeBanner(patternArray, colorArray);
			
			if (villageBanner==null) {return null;} // Not using a supported mod with banners
			
    		int townColorMeta = 15-colorArray.get(0); // This is properly supposed to be reverse dye meta color, because this is block meta color.
    		int townColorMeta2 = colorArray.size()==1 ? townColorMeta : 15-colorArray.get(1);
			
			Village villageNearTarget = entity.worldObj.villageCollectionObj.findNearestVillage((int)entity.posX, (int)entity.posY, (int)entity.posZ, EntityInteractHandler.villageRadiusBuffer);
	        
			if (villageNearTarget != null)
			{
				int centerX = villageNearTarget.getCenter().posX; // Village X position
				int centerY = villageNearTarget.getCenter().posY; // Village Y position
				int centerZ = villageNearTarget.getCenter().posZ; // Village Z position
				
				// Let's see if we can find a sign near that located village center!
				VNWorldDataStructure data = VNWorldDataStructure.forWorld(entity.worldObj, Reference.KEY_villagenames_Village, Reference.KEY_NamedStructures);
				NBTTagCompound tagCompound = data.getData();
				Set tagmapKeyset = tagCompound.func_150296_c(); //Gets the town key list: "coordinates"
				
				Iterator itr = tagmapKeyset.iterator();
				String townSignEntry;
				
				boolean signLocated = false; //Use this to record whether or not a sign was found
		        boolean isColony = false; //Use this to record whether or not the village was naturally generated
		        
		        while(itr.hasNext()) { // Going through the list of VN villages
					
					Object element = itr.next();
					townSignEntry = element.toString(); //Text name of village header (e.g. "Kupei, x191 y73 z187")
					
					//The only index that has data is 0:
					NBTTagList nbttaglist = tagCompound.getTagList(townSignEntry, tagCompound.getId());
		            NBTTagCompound villagetagcompound = nbttaglist.getCompoundTagAt(0);
		            
		            // Retrieve the "sign" coordinates
		            int townX = villagetagcompound.getInteger(Reference.KEY_signX);
		            int townY = villagetagcompound.getInteger(Reference.KEY_signY);
		            int townZ = villagetagcompound.getInteger(Reference.KEY_signZ);
		            
		            String namePrefix = villagetagcompound.getString(Reference.KEY_namePrefix);
		            String nameRoot = villagetagcompound.getString(Reference.KEY_nameRoot);
		            String nameSuffix = villagetagcompound.getString(Reference.KEY_nameSuffix);
		            
		            
		            // Now find the nearest Village to that sign's coordinate, within villageRadiusBuffer blocks outside the radius.
		            Village villageNearSign = entity.worldObj.villageCollectionObj.findNearestVillage(townX, townY, townZ, EntityInteractHandler.villageRadiusBuffer);
		            
		            
		            if (villageNearSign == villageNearTarget) { // There is a match between the nearest village to this villager and the nearest village to the sign
		            	
		            	signLocated = true;
		            	
		            	
		            	// Re-Generate banner info so that we can use the pre-generated village color
			    		int previousTownColor = villagetagcompound.getInteger(Reference.KEY_townColor);
			    		int previousTownColor2 = -1;
			    		if (villagetagcompound.hasKey(Reference.KEY_townColor2)) {previousTownColor2 = villagetagcompound.getInteger(Reference.KEY_townColor2);}
			    		Random deterministic = new Random(); deterministic.setSeed(entity.worldObj.getSeed() + FunctionsVN.getUniqueLongForXYZ(townX, townY, townZ));
			    		villageType = FunctionsVN.VillageType.getVillageTypeFromBiome(entity.worldObj.getWorldChunkManager(), townX, townZ);
						villageType = FunctionsVN.VillageType.changeVillageTypeToNullIfDefaultedPlains(villageType, entity.worldObj, townX, townZ); // Resets to default color pool if this is a "default" Plains type
		            	newRandomBanner = BannerGenerator.randomBannerArrays(deterministic, villageType, 15-previousTownColor, 15-previousTownColor2); // This is properly supposed to be reverse dye meta color, because this is block meta color.
						patternArray = (ArrayList<String>) newRandomBanner[0];
						colorArray = (ArrayList<Integer>) newRandomBanner[1];
						villageBanner = BannerGenerator.makeBanner(patternArray, colorArray);
						
						if (villageBanner==null) {return null;}
			            
		            	
		            	// Retrieve the banner info
			            locationFullName = (namePrefix + Reference.SPACE_1 + nameRoot + Reference.SPACE_1 + nameSuffix).trim();
			            
		            	if (villagetagcompound.hasKey(Reference.KEY_BlockEntityTag))
		            	{
		            		bannerNBT = villagetagcompound.getCompoundTag(Reference.KEY_BlockEntityTag);
		            	}
		            	// If there is no banner info, make some
		            	else
		            	{
	        				bannerNBT = BannerGenerator.getNBTFromBanner(villageBanner);
	        				
		            		villagetagcompound.setTag(Reference.KEY_BlockEntityTag, bannerNBT);
		            		//summon Villager ~ ~ ~ {Profession:1}
		            		// Replace the old tag
		            		nbttaglist.func_150304_a(0, villagetagcompound);
		            		//nbttaglist.removeTag(0);
		            		//nbttaglist.appendTag(villagetagcompound);
		            		tagCompound.setTag(townSignEntry, nbttaglist);
		            		data.markDirty();
		            	}
		            	
		            	break; // No need to keep comparing villages.
		            }
		            
				}
				
		        if (!signLocated) {
		        	
		        	// No well sign was found that matched the villager's village.
		        	// We can assume this is a village WITHOUT a sign. So let's at least give it a name!
		        	
		        	Random deterministic = new Random(); deterministic.setSeed(entity.worldObj.getSeed() + FunctionsVN.getUniqueLongForXYZ(centerX, centerY, centerZ));
		        	String[] newVillageName = NameGenerator.newRandomName(Reference.KEY_Village, deterministic);
		        	String headerTags = newVillageName[0];
		    		String namePrefix = newVillageName[1];
		    		String nameRoot = newVillageName[2];
		    		String nameSuffix = newVillageName[3];
		    		
		    		locationFullName = (namePrefix + Reference.SPACE_1 + nameRoot + Reference.SPACE_1 + nameSuffix).trim();
		    		
		    		// Make the data bundle to save to NBT
		    		NBTTagList nbttaglist = new NBTTagList();
		    		
		    		NBTTagCompound nbttagcompound1 = new NBTTagCompound();
		            nbttagcompound1.setInteger(Reference.KEY_signX, centerX);
		            nbttagcompound1.setInteger(Reference.KEY_signY, centerY);
		            nbttagcompound1.setInteger(Reference.KEY_signZ, centerZ);
		            nbttagcompound1.setInteger(Reference.KEY_townColor, townColorMeta); //In case we want to make clay, carpet, wool, glass, etc
		            nbttagcompound1.setInteger(Reference.KEY_townColor2, townColorMeta2);
		            nbttagcompound1.setString(Reference.KEY_namePrefix, namePrefix);
		            nbttagcompound1.setString(Reference.KEY_nameRoot, nameRoot);
		            nbttagcompound1.setString(Reference.KEY_nameSuffix, nameSuffix);
		            nbttagcompound1.setBoolean(Reference.KEY_fromEntity, true); // Record whether this name was generated from interaction with an entity
		            
		            // Form and append banner info
		            bannerNBT = BannerGenerator.getNBTFromBanner(villageBanner);
		            nbttagcompound1.setTag(Reference.KEY_BlockEntityTag, bannerNBT);
		            
		            nbttaglist.appendTag(nbttagcompound1);
		            
		            // Save the data under a Reference.KEY_Villages entry with unique name based on sign coords
		            data.getData().setTag((namePrefix + Reference.SPACE_1 + nameRoot + Reference.SPACE_1 + nameSuffix).trim() + ", x" + centerX + " y" + centerY + " z" + centerZ, nbttaglist);
		            
		            data.markDirty();
		    		
		        }
			}
			else return null;
			
		}
		
        // Finally, return the banner NBT and village name.
        return new Object[] {bannerNBT, locationFullName};
	}
	
}
