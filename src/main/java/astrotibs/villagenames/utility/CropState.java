package astrotibs.villagenames.utility;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.util.MathHelper;

// Datatype for easy delivery of block and meta value. Similar to a blockstate.
public class CropState {
	private Block block;
	private int meta;
	
	// Call this if your crop grows up to meta = 7
	public CropState(Block block, int growthMeta)
	{
		this.block = block;
		this.meta = growthMeta;
	}
	
	// Call this if your crop grows up to some other value
	public CropState(Block block, int growthMeta, int growthCap, Random random)
	{
		this.block = block;
		float growthMetaScaled = (float)growthCap / 7F * growthMeta;
		this.meta = MathHelper.floor_float(growthMetaScaled) + (random.nextFloat() < growthMetaScaled%1 ? 1 : 0);
	}
	
	public Block getBlock() {return this.block;}
	public int getMeta() {return this.meta;}
}