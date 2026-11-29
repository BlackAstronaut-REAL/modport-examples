package xol.lostinfinity.item.activate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemBasic;

public class ItemFossilFinder extends ItemBasic {
   public ItemFossilFinder(String regName) {
      super(regName, TabsInit.TAB_AUXMATS);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      ItemStack stack = playerIn.func_184586_b(handIn);
      if (!worldIn.field_72995_K && worldIn.field_73011_w.func_186058_p() == DimensionInit.shadowSea) {
         if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
         }

         int progress = stack.func_77978_p().func_74762_e("progress");
         if (!stack.func_77978_p().func_74764_b("trackLength")) {
            if (stack.func_77978_p().func_74764_b("avoidX")) {
               int avoidX = stack.func_77978_p().func_74762_e("avoidX");
               int avoidZ = stack.func_77978_p().func_74762_e("avoidZ");
               int xDiff = Math.abs((int)playerIn.field_70165_t - avoidX);
               int zDiff = Math.abs((int)playerIn.field_70161_v - avoidZ);
               if (xDiff < 20 || zDiff < 20) {
                  playerIn.func_145747_a(new TextComponentString("Too close to last sample, find a new location!"));
                  return super.func_77659_a(worldIn, playerIn, handIn);
               }
            }

            int randX = playerIn.func_180425_c().func_177958_n() + worldIn.field_73012_v.nextInt(15) + 18;
            int randZ = playerIn.func_180425_c().func_177952_p() + worldIn.field_73012_v.nextInt(15) + 18;
            int curX = playerIn.func_180425_c().func_177958_n();
            int curZ = playerIn.func_180425_c().func_177952_p();
            ArrayList<BlockPos> tracks = new ArrayList();

            BlockPos pos;
            for(pos = new BlockPos(curX, worldIn.func_189649_b(curX, curZ), curZ); !worldIn.func_175623_d(pos); pos = pos.func_177984_a()) {
            }

            tracks.add(pos);

            while(curX != randX || curZ != randZ) {
               int zDiff = randZ - curZ;
               int xDiff = randX - curX;
               if (xDiff == 0) {
                  curZ = (int)((float)curZ + Math.signum((float)zDiff));
               } else if (zDiff == 0) {
                  curX = (int)((float)curX + Math.signum((float)xDiff));
               } else if (worldIn.field_73012_v.nextBoolean()) {
                  curZ = (int)((float)curZ + Math.signum((float)zDiff));
               } else {
                  curX = (int)((float)curX + Math.signum((float)xDiff));
               }

               BlockPos trackPos;
               for(trackPos = new BlockPos(curX, worldIn.func_189649_b(curX, curZ), curZ); !worldIn.func_175623_d(trackPos); trackPos = trackPos.func_177984_a()) {
               }

               tracks.add(trackPos);
            }

            worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.GENERIC_UI_1, SoundCategory.PLAYERS, 1.0F, 0.7F + worldIn.field_73012_v.nextFloat() * 0.6F);
            worldIn.func_175656_a(pos, BlockInit.fossilTrack.func_176223_P());
            stack.func_77978_p().func_74768_a("trackLength", tracks.size());
            playerIn.func_145747_a(new TextComponentString("Discovered fossil evidence, follow the trail!"));

            for(int i = 0; i < tracks.size(); ++i) {
               stack.func_77978_p().func_74768_a("track" + i + "X", ((BlockPos)tracks.get(i)).func_177958_n());
               stack.func_77978_p().func_74768_a("track" + i + "Y", ((BlockPos)tracks.get(i)).func_177956_o());
               stack.func_77978_p().func_74768_a("track" + i + "Z", ((BlockPos)tracks.get(i)).func_177952_p());
            }
         } else if (!stack.func_77978_p().func_74764_b("finalX")) {
            int trackLength = stack.func_77978_p().func_74762_e("trackLength");
            ArrayList<BlockPos> tracks = new ArrayList();

            for(int i = 0; i < trackLength; ++i) {
               int x = stack.func_77978_p().func_74762_e("track" + i + "X");
               int y = stack.func_77978_p().func_74762_e("track" + i + "Y");
               int z = stack.func_77978_p().func_74762_e("track" + i + "Z");
               tracks.add(new BlockPos(x, y, z));
            }

            ArrayList<BlockPos> nearPlayerPositions = new ArrayList();

            for(BlockPos nearPlayerPos : BlockPos.func_177980_a(playerIn.func_180425_c().func_177982_a(-2, 0, -2), playerIn.func_180425_c().func_177982_a(2, 1, 2))) {
               nearPlayerPositions.add(nearPlayerPos);
            }

            for(BlockPos nearPos : nearPlayerPositions) {
               for(BlockPos track : tracks) {
                  if (track.func_177958_n() == nearPos.func_177958_n() && track.func_177952_p() == nearPos.func_177952_p()) {
                     IBlockState state = worldIn.func_180495_p(track);
                     if (state.func_177230_c() != BlockInit.fossilTrack) {
                        int lastRevealedIndex = 0;

                        for(int i = 0; i < tracks.size(); ++i) {
                           if (worldIn.func_180495_p((BlockPos)tracks.get(i)).func_177230_c() == BlockInit.fossilTrack) {
                              lastRevealedIndex = i;
                           }
                        }

                        int index = tracks.indexOf(track);
                        int numToReveal = 1;
                        if (index > lastRevealedIndex) {
                           int indDiff = index - lastRevealedIndex;
                           if (indDiff > 0) {
                              worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.WATER_MUD, SoundCategory.PLAYERS, 1.0F, 0.5F + worldIn.field_73012_v.nextFloat());
                           }

                           numToReveal = indDiff / 2 + 1;
                        }

                        int bound = index + numToReveal < tracks.size() ? index + numToReveal : tracks.size();

                        for(int i = 0; i < bound; ++i) {
                           worldIn.func_175656_a((BlockPos)tracks.get(i), BlockInit.fossilTrack.func_176223_P());
                        }

                        if (bound == tracks.size()) {
                           playerIn.func_145747_a(new TextComponentString("You have reached the end of the trail, search your surroundings for the fossil"));
                           int radius = 15;
                           ArrayList<BlockPos> positions = new ArrayList();

                           for(BlockPos position : BlockPos.func_177980_a(playerIn.func_180425_c().func_177982_a(-radius, 0, -radius), playerIn.func_180425_c().func_177982_a(radius, radius, radius))) {
                              positions.add(position);
                           }

                           Collections.shuffle(positions);

                           for(BlockPos pos : positions) {
                              if (!worldIn.func_175623_d(pos) && worldIn.func_175623_d(pos.func_177984_a())) {
                                 stack.func_77978_p().func_74768_a("finalX", pos.func_177958_n());
                                 stack.func_77978_p().func_74768_a("finalY", pos.func_177956_o());
                                 stack.func_77978_p().func_74768_a("finalZ", pos.func_177952_p());
                                 return super.func_77659_a(worldIn, playerIn, handIn);
                              }
                           }
                        }

                        return super.func_77659_a(worldIn, playerIn, handIn);
                     }
                     break;
                  }
               }
            }
         } else if (stack.func_77978_p().func_74764_b("finalX")) {
            int xDiff = Math.abs(playerIn.func_180425_c().func_177958_n() - stack.func_77978_p().func_74762_e("finalX"));
            int yDiff = Math.abs(playerIn.func_180425_c().func_177956_o() - stack.func_77978_p().func_74762_e("finalY"));
            int zDiff = Math.abs(playerIn.func_180425_c().func_177952_p() - stack.func_77978_p().func_74762_e("finalZ"));
            if (xDiff + yDiff + zDiff < 3) {
               stack.func_77978_p().func_82580_o("finalX");
               stack.func_77978_p().func_82580_o("finalY");
               stack.func_77978_p().func_82580_o("finalZ");
               int trackLength = stack.func_77978_p().func_74762_e("trackLength");

               for(int i = 0; i < trackLength; ++i) {
                  int x = stack.func_77978_p().func_74762_e("track" + i + "X");
                  int y = stack.func_77978_p().func_74762_e("track" + i + "Y");
                  int z = stack.func_77978_p().func_74762_e("track" + i + "Z");
                  worldIn.func_175698_g(new BlockPos(x, y, z));
               }

               stack.func_77982_d(new NBTTagCompound());
               playerIn.func_145747_a(new TextComponentString("Fossil found!"));
               EntityItem fossil = new EntityItem(worldIn, playerIn.field_70165_t, playerIn.field_70163_u + 0.4, playerIn.field_70161_v, new ItemStack(this.randomFossil(worldIn.field_73012_v)));
               fossil.field_70159_w = (double)0.0F;
               fossil.field_70181_x = (double)0.0F;
               fossil.field_70179_y = (double)0.0F;
               worldIn.func_72838_d(fossil);
               worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.WATER_REVEAL, SoundCategory.PLAYERS, 1.5F, 0.7F + worldIn.field_73012_v.nextFloat() * 0.6F);
            } else if (xDiff + yDiff + zDiff < 7) {
               playerIn.func_145747_a(new TextComponentString("You are very close to the fossil!"));
            } else if (xDiff + yDiff + zDiff < 15) {
               playerIn.func_145747_a(new TextComponentString("You are close to the fossil!"));
            } else if (xDiff + yDiff + zDiff < 45) {
               playerIn.func_145747_a(new TextComponentString("The fossil is in this area, but you aren't that close!"));
            } else {
               playerIn.func_145747_a(new TextComponentString("You are too far! Look in the area around the end of the track!"));
            }
         }
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   private Item randomFossil(Random rand) {
      switch (rand.nextInt(6)) {
         case 0:
            return ItemInit.fossilEelBotjaw;
         case 1:
            return ItemInit.fossilRibbedTail;
         case 2:
            return ItemInit.fossilEelTopjaw;
         case 3:
            return ItemInit.fossilSmallRibs;
         case 4:
            return ItemInit.fossilSmallRibs;
         case 5:
            return ItemInit.fossilRibbedTail;
         default:
            return ItemInit.fossilSmallRibs;
      }
   }
}
