package astrotibs.villagenames.banner;

import java.util.List;

import com.google.common.collect.Lists;

import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.prismarine.EnumColour;
import astrotibs.villagenames.utility.Reference;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

/**
 * Copied over practically wholesale from Et Futurum, with minimal changes:
 * https://github.com/ganymedes01/Et-Futurum/blob/master/src/main/java/ganymedes01/etfuturum/tileentities/TileEntityBanner.java
 */
public class TileEntityBanner extends TileEntity {
	
	private int baseColor;
	private NBTTagList patterns;
	private boolean field_175119_g;
	private List<EnumBannerPattern> patternList;
	private List<EnumColour> colorList;
	private String field_175121_j;
	public boolean isStanding;

	public void setItemValues(ItemStack stack) {
		patterns = null;

		if (stack.hasTagCompound() && stack.getTagCompound().hasKey(Reference.KEY_BlockEntityTag, 10)) {
			NBTTagCompound nbttagcompound = stack.getTagCompound().getCompoundTag(Reference.KEY_BlockEntityTag);

			if (nbttagcompound.hasKey(Reference.KEY_Patterns))
				patterns = (NBTTagList) nbttagcompound.getTagList(Reference.KEY_Patterns, 10).copy();

			if (nbttagcompound.hasKey(Reference.KEY_Base, 99))
				baseColor = nbttagcompound.getInteger(Reference.KEY_Base);
			else
				baseColor = stack.getItemDamage() & 15;
		} else
			baseColor = stack.getItemDamage() & 15;

		patternList = null;
		colorList = null;
		field_175121_j = Reference.EMPTYSTRING;
		field_175119_g = true;
	}
	
	@Override
	public void writeToNBT(NBTTagCompound nbt) {
		super.writeToNBT(nbt);
		nbt.setInteger(Reference.KEY_Base, baseColor);
		nbt.setBoolean(Reference.KEY_IsStanding, isStanding);

		if (patterns != null)
			nbt.setTag(Reference.KEY_Patterns, patterns);
	}

	@Override
	public void readFromNBT(NBTTagCompound nbt) {
		super.readFromNBT(nbt);
		baseColor = nbt.getInteger(Reference.KEY_Base);
		isStanding = nbt.getBoolean(Reference.KEY_IsStanding);
		patterns = nbt.getTagList(Reference.KEY_Patterns, 10);
		patternList = null;
		colorList = null;
		field_175121_j = null;
		field_175119_g = true;
	}
	
	@Override
	public Packet getDescriptionPacket() {
		NBTTagCompound nbttagcompound = new NBTTagCompound();
		writeToNBT(nbttagcompound);
		return new S35PacketUpdateTileEntity(xCoord, yCoord, zCoord, 0, nbttagcompound);
	}

	@Override
	public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity pkt) {
		if (pkt.func_148853_f() == 0)
			readFromNBT(pkt.func_148857_g());
	}

	public int getBaseColor() {
		return baseColor;
	}

	public static int getBaseColor(ItemStack stack) {
		NBTTagCompound nbttagcompound = getSubTag(stack, "BlockEntityTag", false);
		return nbttagcompound != null && nbttagcompound.hasKey(Reference.KEY_Base) ? nbttagcompound.getInteger(Reference.KEY_Base) : stack.getItemDamage();
	}

	public static int getPatterns(ItemStack stack) {
		NBTTagCompound nbttagcompound = getSubTag(stack, "BlockEntityTag", false);
		return nbttagcompound != null && nbttagcompound.hasKey(Reference.KEY_Patterns) ? nbttagcompound.getTagList(Reference.KEY_Patterns, 10).tagCount() : 0;
	}
	
	// Copied from ItemBanner
	public static NBTTagCompound getSubTag(ItemStack stack, String key, boolean create) {
		if (stack.stackTagCompound != null && stack.stackTagCompound.hasKey(key, 10))
			return stack.stackTagCompound.getCompoundTag(key);
		else if (create) {
			NBTTagCompound nbttagcompound = new NBTTagCompound();
			stack.setTagInfo(key, nbttagcompound);
			return nbttagcompound;
		} else
			return null;
	}
	
	@SideOnly(Side.CLIENT)
	public List<EnumBannerPattern> getPatternList() {
		initializeBannerData();
		return patternList;
	}

	@SideOnly(Side.CLIENT)
	public List<EnumColour> getColorList() {
		initializeBannerData();
		return colorList;
	}

	@SideOnly(Side.CLIENT)
	public String func_175116_e() {
		initializeBannerData();
		return field_175121_j;
	}

	public static void removeBannerData(ItemStack stack) {
		NBTTagCompound nbttagcompound = getSubTag(stack, "BlockEntityTag", false);

		if (nbttagcompound != null && nbttagcompound.hasKey(Reference.KEY_Patterns, 9)) {
			NBTTagList nbttaglist = nbttagcompound.getTagList(Reference.KEY_Patterns, 10);

			if (nbttaglist.tagCount() > 0) {
				nbttaglist.removeTag(nbttaglist.tagCount() - 1);

				if (nbttaglist.tagCount() == 0) {
					stack.getTagCompound().removeTag(Reference.KEY_BlockEntityTag);

					if (stack.getTagCompound().hasNoTags())
						stack.setTagCompound((NBTTagCompound) null);
				}
			}
		}
	}
	
	@SideOnly(Side.CLIENT)
	private void initializeBannerData() {
		if (patternList == null || colorList == null || field_175121_j == null)
			if (!field_175119_g)
				field_175121_j = Reference.EMPTYSTRING;
			else {
				patternList = Lists.newArrayList();
				colorList = Lists.newArrayList();
				patternList.add(TileEntityBanner.EnumBannerPattern.BASE);
				colorList.add(EnumColour.fromDamage(baseColor));
				field_175121_j = "b" + baseColor;

				if (patterns != null)
					for (int i = 0; i < patterns.tagCount(); i++) {
						NBTTagCompound nbttagcompound = patterns.getCompoundTagAt(i);
						EnumBannerPattern pattern = EnumBannerPattern.getPatternByID(nbttagcompound.getString(Reference.KEY_Pattern));

						if (pattern != null) {
							patternList.add(pattern);
							int j = nbttagcompound.getInteger(Reference.KEY_Color);
							colorList.add(EnumColour.fromDamage(j));
							field_175121_j = field_175121_j + pattern.getPatternID() + j;
						}
					}
			}
	}
	
	public ItemStack createStack() {
		ItemStack stack = ModObjects.chooseModBannerItem();//new ItemStack(ModBlocks.banner, 1, getBaseColor());
		NBTTagCompound nbt = new NBTTagCompound();
		writeToNBT(nbt);
		nbt.removeTag("x");
		nbt.removeTag("y");
		nbt.removeTag("z");
		nbt.removeTag(Reference.KEY_id);
		stack.setTagInfo(Reference.KEY_BlockEntityTag, nbt);
		return stack;
	}
	
	public static final String ___ = "   ";
	public static final String O__ = "#  ";
	public static final String __O = "  #";
	public static final String OOO = "###";
	public static final String _O_ = " # ";
	public static final String O_O = "# #";
	public static final String OO_ = "## ";
	public static final String _OO = " ##";
	
	public static enum EnumBannerPattern {
		BASE(Reference.KEY_base, "b"),
		SQUARE_BOTTOM_LEFT("square_bottom_left", Reference.BASE_DEXTER_CANTON, ___, ___, O__),
		SQUARE_BOTTOM_RIGHT("square_bottom_right", Reference.BASE_SINISTER_CANTON, ___, ___, __O),
		SQUARE_TOP_LEFT("square_top_left", Reference.CHIEF_DEXTER_CANTON, O__, ___, ___),
		SQUARE_TOP_RIGHT("square_top_right", Reference.CHIEF_SINISTER_CANTON, __O, ___, ___),
		STRIPE_BOTTOM("stripe_bottom", Reference.BASE, ___, ___, OOO),
		STRIPE_TOP("stripe_top", Reference.CHIEF, OOO, ___, ___),
		STRIPE_LEFT("stripe_left", Reference.PALE_DEXTER, O__, O__, O__),
		STRIPE_RIGHT("stripe_right", Reference.PALE_SINISTER, __O, __O, __O),
		STRIPE_CENTER("stripe_center", Reference.PALE, _O_, _O_, _O_),
		STRIPE_MIDDLE("stripe_middle", Reference.FESS, ___, OOO, ___),
		STRIPE_DOWNRIGHT("stripe_downright", Reference.BEND, O__, _O_, __O),
		STRIPE_DOWNLEFT("stripe_downleft", Reference.BEND_SINISTER, __O, _O_, O__),
		STRIPE_SMALL("small_stripes", Reference.PALY, O_O, O_O, ___),
		CROSS("cross", Reference.SALTIRE, O_O, _O_, O_O),
		STRAIGHT_CROSS("straight_cross", Reference.CROSS, _O_, OOO, _O_),
		TRIANGLE_BOTTOM("triangle_bottom", Reference.CHEVRON, ___, _O_, O_O),
		TRIANGLE_TOP("triangle_top", Reference.INVERTED_CHEVRON, O_O, _O_, ___),
		TRIANGLES_BOTTOM("triangles_bottom", Reference.BASE_INDENTED, ___, O_O, _O_),
		TRIANGLES_TOP("triangles_top", Reference.CHIEF_INDENTED, _O_, O_O, ___),
		DIAGONAL_LEFT("diagonal_left", Reference.PER_BEND_SINISTER, OO_, O__, ___),
		DIAGONAL_RIGHT("diagonal_up_right", Reference.PER_BEND_SINISTER_INVERTED, ___, __O, _OO),
		DIAGONAL_LEFT_MIRROR("diagonal_up_left", Reference.PER_BEND_INVERTED, ___, O__, OO_),
		DIAGONAL_RIGHT_MIRROR("diagonal_right", Reference.PER_BEND, _OO, __O, ___),
		CIRCLE_MIDDLE("circle", Reference.ROUNDEL, ___, _O_, ___),
		RHOMBUS_MIDDLE("rhombus", Reference.LOZENGE, _O_, O_O, _O_),
		HALF_VERTICAL("half_vertical", Reference.PER_PALE, OO_, OO_, OO_),
		HALF_HORIZONTAL("half_horizontal", Reference.PER_FESS, OOO, OOO, ___),
		HALF_VERTICAL_MIRROR("half_vertical_right", Reference.PER_PALE_INVERTED, _OO, _OO, _OO),
		HALF_HORIZONTAL_MIRROR("half_horizontal_bottom", Reference.PER_FESS_INVERTED, ___, OOO, OOO),
		BORDER("border", Reference.BORDURE, OOO, O_O, OOO),
		CURLY_BORDER("curly_border", Reference.DYED_BORDURE_INDENTED, new ItemStack(Blocks.vine)),
		CREEPER("creeper", Reference.DYED_CREEPER_CHARGE, new ItemStack(Items.skull, 1, 4)),
		GRADIENT("gradient", Reference.GRADIENT, O_O, _O_, _O_),
		GRADIENT_UP("gradient_up", Reference.BASE_GRADIENT, _O_, _O_, O_O),
		BRICKS("bricks", Reference.DYED_FIELD_MASONED, new ItemStack(Blocks.brick_block)),
		SKULL("skull", Reference.DYED_SKULL_CHARGE, new ItemStack(Items.skull, 1, 1)),
		FLOWER("flower", Reference.DYED_FLOWER_CHARGE, new ItemStack(Blocks.red_flower, 1, 8)),
		MOJANG("mojang", Reference.DYED_THING, new ItemStack(Items.golden_apple, 1, 1));

		private final String patternName;
		private final String patternID;
		private final String[] craftingLayers;
		private ItemStack patternCraftingStack;

		private EnumBannerPattern(String name, String id) {
			craftingLayers = new String[3];
			patternName = name;
			patternID = id;
			patternCraftingStack = null;
		}

		private EnumBannerPattern(String name, String id, ItemStack craftingItem) {
			this(name, id);
			patternCraftingStack = craftingItem;
		}

		private EnumBannerPattern(String name, String id, String craftingTop, String craftingMid, String craftingBot) {
			this(name, id);
			craftingLayers[0] = craftingTop;
			craftingLayers[1] = craftingMid;
			craftingLayers[2] = craftingBot;
		}

		@SideOnly(Side.CLIENT)
		public String getPatternName() {
			return patternName;
		}

		public String getPatternID() {
			return patternID;
		}

		public String[] getCraftingLayers() {
			return craftingLayers;
		}

		public boolean hasValidCrafting() {
			return patternCraftingStack != null || craftingLayers[0] != null;
		}

		public boolean hasCraftingStack() {
			return patternCraftingStack != null;
		}

		public ItemStack getCraftingStack() {
			return patternCraftingStack;
		}

		@SideOnly(Side.CLIENT)
		public static EnumBannerPattern getPatternByID(String id) {
			for (EnumBannerPattern pattern : EnumBannerPattern.values())
				if (pattern.patternID.equals(id))
					return pattern;
			return null;
		}
	}
}
