package astrotibs.villagenames.utility;

import java.util.Random;

import javax.annotation.Nullable;

import net.minecraft.block.Block;
import net.minecraft.util.MathHelper;

// Datatype for easy delivery of block and meta value. Similar to a blockstate.
public class CropAndSoilBlockstates {
    
    private Block cropBlock;
    @Nullable
    private int cropMeta;
    @Nullable
    private Block soilBlock;
    @Nullable
	private int soilMeta;
    
	// Call this if your crop grows up to meta = 7
	public CropAndSoilBlockstates(Block cropBlock, int cropMeta, @Nullable Block soilBlock, @Nullable int soilMeta)
	{
		this.cropBlock = cropBlock;
		this.cropMeta = cropMeta;
        this.soilBlock = soilBlock;
        this.soilMeta = soilMeta;
	}
	public CropAndSoilBlockstates(Block cropBlock, int cropMeta)
    {
        this(cropBlock, cropMeta, null, 0);
    }
    
    public CropAndSoilBlockstates(Block cropBlock)
    {
        this(cropBlock, 0, null, 0);
    }
    
    public CropAndSoilBlockstates(Block cropBlock, Block soilBlock)
    {
        this(cropBlock, 0, soilBlock, 0);
    }
    
    public CropAndSoilBlockstates(CropAndSoilBlockstates cropState, int growthMeta)
    {
        this(cropState.getCropBlock(), growthMeta, cropState.getSoilBlock(), cropState.getSoilMeta());
    }
	
	// Call this if your crop grows up to some other value
	public CropAndSoilBlockstates(Block cropBlock, int growthMeta, @Nullable Block soilBlock, @Nullable int soilMeta, int growthCap, Random random)
	{
		this.cropBlock = cropBlock;
		float growthMetaScaled = (float)growthCap / 7F * growthMeta;
		this.cropMeta = MathHelper.floor_float(growthMetaScaled) + (random.nextFloat() < growthMetaScaled%1 ? 1 : 0);
		this.soilBlock = soilBlock;
		this.soilMeta = soilMeta;
	}
    
    public CropAndSoilBlockstates(CropAndSoilBlockstates cropState, int growthMeta, int growthCap, Random random)
    {
        this(cropState.getCropBlock(), growthMeta, cropState.getSoilBlock(), cropState.getSoilMeta(), growthCap, random);
    }
    
    public Block getCropBlock() {return this.cropBlock;}
    public int getCropMeta() {return this.cropMeta;}
    public Block getSoilBlock() {return this.soilBlock;}
    public int getSoilMeta() {return this.soilMeta;}
}