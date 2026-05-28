package astrotibs.villagenames.nbt;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.utility.LogHelper;
import astrotibs.villagenames.utility.Reference;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraftforge.event.world.WorldEvent;

public class NBTUpdater {
	
	private static final String KEY_villagenames3_ = "villagenames3_";
	
	/**
	 * The point of this event is to update the old villagenames.nbt files to the new format
	 * so that they will be compatible with the new config which allows users to enter in
	 * their own structure types so that VN will identify and name them.
	 * 
	 * This should only fire once on each world load.
	 */
	@SubscribeEvent(receiveCanceled=true)
	public void updateNBT(WorldEvent.Load event) {
		
		World world = event.world;
		
		if(!world.isRemote) {
			
			boolean warnPlayer = false;
			
		    /* 
		     * STRUCTURE		key					toptag
		     * 
		     * Villages:		villagenames		Villages
		     * Temples:			villagenames_te		Temples
		     * Mineshafts:		villagenames_mi		Mineshafts
		     * Strongholds:		villagenames_st		Strongholds
		     * Monuments:		villagenames_mo		Monuments
		     * Mansions:		villagenames_ma		Mansions
		     * Fortress:		villagenames_fo		Fortresses
		     * End City:		villagenames_ec		EndCities
		     * 
		     * Abandoned Base:	villagenames_gcab	AbandonedBases
		     * End Islands:		villagenames_heei	hardcoreenderdragon_EndIsland
		     * End Towers:		villagenames_heet	hardcoreenderdragon_EndTower
		     * Fronos Villages:	villagenames_mpfv	FronosVillages
		     * Koentus Vill:	villagenames_mpkv	KoentusVillages
		     * Moon Villages:	villagenames_gcmv	MoonVillages
		     * Nibiru Villages:	villagenames_mpnv	NibiruVillages
		     */
			
			String[] new_titleTags = new String[]{
					Reference.KEY_Village,
					Reference.KEY_Temple,
					Reference.KEY_Mineshaft,
					Reference.KEY_Stronghold,
					Reference.KEY_Monument,
					Reference.KEY_Mansion,
					Reference.KEY_Fortress,
					Reference.KEY_EndCity,
					Reference.KEY_GC_AbandonedBase,
					Reference.KEY_hardcoreenderdragon_EndIsland,
					Reference.KEY_hardcoreenderdragon_EndTower,
					Reference.KEY_FronosVillage,
					Reference.KEY_KoentusVillage,
					Reference.KEY_MoonVillage,
					Reference.KEY_NibiruVillage,
					Reference.KEY_DUMMY,
					// Updated as of VN5
					Reference.KEY_Village,
					Reference.KEY_Temple,
					Reference.KEY_Mineshaft,
					Reference.KEY_Stronghold,
					Reference.KEY_Monument,
					Reference.KEY_Mansion,
					Reference.KEY_Fortress,
					Reference.KEY_EndCity,
					Reference.KEY_GC_AbandonedBase,
					Reference.KEY_hardcoreenderdragon_EndIsland,
					Reference.KEY_hardcoreenderdragon_EndTower,
					Reference.KEY_FronosVillage,
					Reference.KEY_KoentusVillage,
					Reference.KEY_MoonVillage,
					Reference.KEY_NibiruVillage,
					Reference.KEY_DUMMY,
					};
			
			String[] old_topTags = new String[]{
					Reference.KEY_Villages,
					Reference.KEY_Temples,
					Reference.KEY_Mineshafts,
					Reference.KEY_Strongholds,
					Reference.KEY_Monuments,
					Reference.KEY_Mansions,
					Reference.KEY_Fortresses,
					Reference.KEY_EndCities,
					Reference.KEY_AbandonedBases,
					Reference.KEY_hardcoreenderdragon_EndIsland,
					Reference.KEY_hardcoreenderdragon_EndTower,
					Reference.KEY_FronosVillages,
					Reference.KEY_KoentusVillages,
					Reference.KEY_MoonVillages,
					Reference.KEY_NibiruVillages,
					Reference.KEY_NamedStructures,
					// Updated as of VN5
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					Reference.KEY_NamedStructures,
					};
			String[] old_filenames = new String[]{
					Reference.KEY_villagenames,
					Reference.KEY_villagenames_te,
					Reference.KEY_villagenames_mi,
					Reference.KEY_villagenames_st,
					Reference.KEY_villagenames_mo,
					Reference.KEY_villagenames_ma,
					Reference.KEY_villagenames_fo,
					Reference.KEY_villagenames_ec,
					Reference.KEY_villagenames_gcab,
					Reference.KEY_villagenames_heei,
					Reference.KEY_villagenames_heet,
					Reference.KEY_villagenames_mpfv,
					Reference.KEY_villagenames_mpkv,
					Reference.KEY_villagenames_gcmv,
					Reference.KEY_villagenames_mpnv,
					Reference.KEY_villagenames_DUMMY,
					// Updated as of VN5
					KEY_villagenames3_ + Reference.KEY_Village,
					KEY_villagenames3_ + Reference.KEY_Temple,
					KEY_villagenames3_ + Reference.KEY_Mineshaft,
					KEY_villagenames3_ + Reference.KEY_Stronghold,
					KEY_villagenames3_ + Reference.KEY_Monument,
					KEY_villagenames3_ + Reference.KEY_Mansion,
					KEY_villagenames3_ + Reference.KEY_Fortress,
					KEY_villagenames3_ + Reference.KEY_EndCity,
					KEY_villagenames3_ + Reference.KEY_GC_AbandonedBase,
					KEY_villagenames3_ + Reference.KEY_hardcoreenderdragon_EndIsland,
					KEY_villagenames3_ + Reference.KEY_hardcoreenderdragon_EndTower,
					KEY_villagenames3_ + Reference.KEY_FronosVillage,
					KEY_villagenames3_ + Reference.KEY_KoentusVillage,
					KEY_villagenames3_ + Reference.KEY_MoonVillage,
					KEY_villagenames3_ + Reference.KEY_NibiruVillage,
					KEY_villagenames3_ + Reference.KEY_DUMMY,
					};
			
			for (int i=0 ; i < old_filenames.length ; i++) {
				
				// Load village data
    			VNWorldDataStructure data_old = VNWorldDataStructure.forWorld(world, old_filenames[i], old_topTags[i]);
    			NBTTagCompound tagCompound_old = data_old.getData();
    			Set tagmapKeyset_old = tagCompound_old.func_150296_c(); //Gets the town key list: "coordinates"
				
    			VNWorldDataStructure data_new = VNWorldDataStructure.forWorld(world, Reference.KEY_villagenames_ + new_titleTags[i], Reference.KEY_NamedStructures);
    			NBTTagCompound tagCompound_new = data_new.getData();
				Set tagmapKeyset_new = tagCompound_new.func_150296_c(); //Gets the town key list: "coordinates"
				
				
				if (tagmapKeyset_new.size() <= 0 ) { // The new version of the nbt file has not yet been made.
					if ( tagmapKeyset_old.size() >0 ) { // Re-create the already generated data and make new nbt files!
						
						warnPlayer = true;
						
						Iterator itr = tagmapKeyset_old.iterator();
						String townSignEntry_old;
				        
						LogHelper.warn("ATTENTION! The old data file " + old_filenames[i] + ".nat will no longer be used. "
								+ "Its data has been moved into the new file " + Reference.KEY_villagenames_ + new_titleTags[i] + ".dat");
						
						while(itr.hasNext()) { // Going through the list of VN villages
				        	Object element = itr.next();
				        	townSignEntry_old = element.toString(); //Text name of village header (e.g. "x535y80z39")
				        	
				        	
				        	//The only index that has data is 0:
				            NBTTagCompound tagList_old = tagCompound_old.getTagList(townSignEntry_old, tagCompound_old.getId()).getCompoundTagAt(0);
				            
				            
				            // Make the data bundle to save to NBT
	                		NBTTagList nbttaglist_new = new NBTTagList();
	                		
	                		NBTTagCompound nbttagcompound1 = tagList_old;//new NBTTagCompound();
	                        
	                		// Check to see if certain entry tag strings exist
	                		if (townSignEntry_old.indexOf(Reference.KEY__nosign)!=-1) { nbttagcompound1.setBoolean(Reference.KEY_preVN, true); }
	                		if (townSignEntry_old.indexOf(Reference.KEY__fromvillager)!=-1) { nbttagcompound1.setBoolean(Reference.KEY_fromEntity, true); }
	                		if (townSignEntry_old.indexOf(Reference.KEY__fromcodex)!=-1) { nbttagcompound1.setBoolean(Reference.KEY_fromCodex, true); }
	                		
	                        nbttaglist_new.appendTag(nbttagcompound1);
				            
				            // Retrieve the structure name
				            String namePrefix = tagList_old.getString(Reference.KEY_namePrefix);
				            String nameRoot = tagList_old.getString(Reference.KEY_nameRoot);
				            String nameSuffix = tagList_old.getString(Reference.KEY_nameSuffix);
				            String signX = tagList_old.getString(Reference.KEY_signX);
				            String signY = tagList_old.getString(Reference.KEY_signY);
				            String signZ = tagList_old.getString(Reference.KEY_signZ);
				            
				            data_new.getData().setTag((namePrefix + Reference.SPACE_1 + nameRoot + Reference.SPACE_1 + nameSuffix).trim() + ", x" + signX + " y" + signY + " z" + signZ, nbttaglist_new);
				        }
						data_new.markDirty();
					}
				}
				else { // The new version of the NBT file has been made.
					if (tagmapKeyset_old.size() > tagmapKeyset_new.size() ) {
						// There are entries in the new VN file, which implies that this has already run once.
						// However, there are MORE entries in the old file, which implies either the player
						// has temporarily reverted to a previous version of VN and has discovered new structures,
						// or else I have done something wrong. Either way, notify the player.
						LogHelper.error("ATTENTION! The new data file" + new_titleTags[i] + ".dat has entries, but the old " + old_filenames[i] + ".dat" + "has MORE entries.");
						LogHelper.error("This could happen if you switched to an older version of "+Reference.MOD_NAME+" after running a newer one. Either way, those newer generated names will be ignored.");
					}
				}
			}
			
			
			
			
			// Piggybacking the wool updater
			
			if (
					GeneralConfig.pyramidTerracotta
					&& world.provider.dimensionId==0
					) { // Player is in the Overworld
				
				MapGenStructureData structureData = null;
				try {
					
	        		NBTTagCompound nbttagcompound = null;

	        		try
	        		{
	        			structureData = (MapGenStructureData)event.world.perWorldStorage.loadData(MapGenStructureData.class, Reference.KEY_Temple);
	        			nbttagcompound = structureData.func_143041_a();
	        		}
	        		catch (Exception e)
	        		{
	        			try
	            		{
	            			structureData = (MapGenStructureData)event.world.perWorldStorage.loadData(MapGenStructureData.class, Reference.KEY_OTGTemple);
	            			nbttagcompound = structureData.func_143041_a();
	            		}
	            		catch (Exception e1) {}
	        		}
					
	        		
					Iterator itr = nbttagcompound.func_150296_c().iterator();
					
					while (itr.hasNext()) { // Go through list of already-generated Desert Pyramids
						Object element = itr.next();
						
						try {
							NBTBase nbtbase = nbttagcompound.getTag(element.toString());
							if (nbtbase.getId() == 10) { //10 is NBT tag compound, I think
								NBTTagCompound nbttagcompound2 = (NBTTagCompound)nbtbase;
								
								int[] boundingBoxIA = nbttagcompound2.getIntArray(Reference.KEY_BB);
								StructureBoundingBox boundingBox = new StructureBoundingBox(boundingBoxIA);
								
								
								
								boolean hasHadWoolReplaced = nbttagcompound2.getBoolean(Reference.KEY_VNWoolReplaced);
								
								String templeType = nbttagcompound2.getTagList(Reference.KEY_Children, 10).getCompoundTagAt(0).getString(Reference.KEY_id);
								
								if (templeType.equals(Reference.KEY_TeDP) && !hasHadWoolReplaced) { //This Pyramid was generated before the 2.1 update, so here's our chance to shove some clay into it
									
									int ChunkX = nbttagcompound2.getInteger(Reference.KEY_ChunkX);
									int ChunkZ = nbttagcompound2.getInteger(Reference.KEY_ChunkZ);
									
							        //Calculate the center position of the pyramid
							        double pyramidXCenter = (boundingBox.maxX+boundingBox.minX)/2.0D;
							        double pyramidZCenter = (boundingBox.maxZ+boundingBox.minZ)/2.0D;
							        
							        // Replace wool
									Block blocktoscan;
									int woolmeta;
									
									for (int k = 50; k <= 80; k++) {
										for (int i=-16; i < 16; i++) {
											for (int j=-16; j < 16; j++) {
												
												blocktoscan = event.world.getBlock( (ChunkX << 4)+i, k, (ChunkZ << 4)+j );
												
												if (blocktoscan == Blocks.wool) {
													
													woolmeta = event.world.getBlockMetadata( (ChunkX << 4)+i, k, (ChunkZ << 4)+j );
													
													if (woolmeta == 1 || woolmeta == 11 ) { // This is blue wool at y=64
														
														// Replace the wool block
														event.world.setBlock((ChunkX << 4)+i, k, (ChunkZ << 4)+j, Blocks.stained_hardened_clay, woolmeta, 2);
														
														
													}
												}
											}
										}
									}
									
									if (GeneralConfig.debugMessages) LogHelper.info("Replacing desert pyramid wool at " + (int)pyramidXCenter + Reference.SPACE_1 + (int)pyramidZCenter);
									
									// Set a new temple tag to indicate that the wool has been replaced
									
									nbttagcompound2.setBoolean(Reference.KEY_VNWoolReplaced, true);
									structureData.setDirty(true);
								}
							}
						} catch (Exception e) {
							LogHelper.warn("Failed to evaluate wool status of Desert Pyramid");
						}
						
					}
				}
				catch (Exception e) { // This fails when the Temple list is empty (i.e. none have been generated).
					if (GeneralConfig.debugMessages) {LogHelper.warn("Failed to load Temple list, or none exists.");}
				}
			}
			
			
			
			
		}
	}
	
}
