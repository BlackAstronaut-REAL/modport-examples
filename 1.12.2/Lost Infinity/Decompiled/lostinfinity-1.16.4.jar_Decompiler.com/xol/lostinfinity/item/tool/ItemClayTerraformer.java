package xol.lostinfinity.item.tool;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.block.basic.BlockBasicBoolState;
import xol.lostinfinity.block.harvest.BlockSeaClay;
import xol.lostinfinity.block.misc.BlockMoldedSeaClay;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemBasic;
import xol.lostinfinity.item.classify.ICustomHoldPose;
import xol.lostinfinity.item.classify.ICustomRaytrace;
import xol.lostinfinity.item.classify.IHeldTick;
import xol.lostinfinity.item.classify.IModeSelect;
import xol.lostinfinity.item.classify.ISwitchModels;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class ItemClayTerraformer extends ItemBasic implements IModeSelect, ISwitchModels, ICustomRaytrace, IHeldTick, ICustomHoldPose {
   private static final TextComponentString FAILED_HARVEST;
   private static final TextComponentString FAILED_DEPLOY_INSUFFICIENT;
   private static final String STORED_CLAY_AMOUNT;

   public ItemClayTerraformer(String regName) {
      super(regName, TabsInit.TAB_AUXMATS);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      ItemStack heldItem = playerIn.func_184586_b(handIn);
      if (!worldIn.field_72995_K && worldIn.field_73011_w.func_186058_p() == DimensionInit.shadowSea) {
         if (heldItem.func_77978_p().func_74762_e("mode") == 0) {
            CustomRayTraceResult trace = this.simpleBlockTrace(worldIn, playerIn, 15);
            BlockPos startPos = playerIn.func_180425_c();
            if (trace != null) {
               BlockPos resultPos = new BlockPos(trace.getGrabbedVector());
               if (!(worldIn.func_180495_p(resultPos).func_177230_c() instanceof BlockSeaClay)) {
                  worldIn.func_184133_a((EntityPlayer)null, startPos, SoundInit.WEAPON_ERROR, SoundCategory.PLAYERS, 1.0F, worldIn.field_73012_v.nextFloat() * 0.2F + 0.9F);
                  playerIn.func_145747_a(FAILED_HARVEST);
                  return super.func_77659_a(worldIn, playerIn, handIn);
               }

               IBlockState state = worldIn.func_180495_p(resultPos);
               boolean active = (Boolean)state.func_177229_b(BlockBasicBoolState.ACTIVE);
               if (active) {
                  worldIn.func_175656_a(resultPos, BlockInit.seaClay.func_176203_a(0));
                  worldIn.func_184133_a((EntityPlayer)null, startPos, SoundInit.CLAY_SUCK, SoundCategory.PLAYERS, 1.0F, worldIn.field_73012_v.nextFloat() * 0.2F + 0.9F);
                  CustomParticleConfig config1 = new CustomParticleConfig();
                  config1.createInstance().setParticle(ParticleInit.CLAY_BUBBLE).setSpread((double)0.5F, (double)0.5F, (double)0.5F).setCount(5).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(worldIn, config1, (double)resultPos.func_177958_n(), (double)resultPos.func_177956_o(), (double)resultPos.func_177952_p());
                  int clayCount = heldItem.func_77978_p().func_74762_e("stored_clay");
                  clayCount += worldIn.field_73012_v.nextInt(5) + 4;
                  if (clayCount > 100) {
                     clayCount = 100;
                  }

                  heldItem.func_77978_p().func_74768_a("stored_clay", clayCount);
                  String storedClay = STORED_CLAY_AMOUNT;
                  storedClay = storedClay.replace("%d", String.valueOf(clayCount));
                  playerIn.func_145747_a(new TextComponentString(storedClay));
               }
            } else {
               playerIn.func_145747_a(FAILED_HARVEST);
            }
         } else if (heldItem.func_77978_p().func_74762_e("mode") == 1 && heldItem.func_77978_p().func_74764_b("PreviewX")) {
            BlockPos resultPos = new BlockPos(heldItem.func_77978_p().func_74769_h("PreviewX"), heldItem.func_77978_p().func_74769_h("PreviewY"), heldItem.func_77978_p().func_74769_h("PreviewZ"));
            int clayCount = heldItem.func_77978_p().func_74762_e("stored_clay");
            if (clayCount >= 4) {
               clayCount -= 4;
               heldItem.func_77978_p().func_74768_a("stored_clay", clayCount);
               worldIn.func_175656_a(resultPos, BlockInit.moldedSeaClay.func_176223_P());
               worldIn.func_184133_a((EntityPlayer)null, resultPos, SoundInit.CLAY_PLACE, SoundCategory.PLAYERS, 1.0F, worldIn.field_73012_v.nextFloat() * 0.2F + 0.9F);
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.CLAY_BLOCK).setSpread((double)2.0F, (double)2.0F, (double)2.0F).setCount(10).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(worldIn, config1, (double)resultPos.func_177958_n(), (double)resultPos.func_177956_o(), (double)resultPos.func_177952_p());
               this.checkForStructure(resultPos, worldIn, playerIn);
               String storedClay = STORED_CLAY_AMOUNT;
               storedClay = storedClay.replace("%d", String.valueOf(clayCount));
               playerIn.func_145747_a(new TextComponentString(storedClay));
            } else {
               playerIn.func_145747_a(FAILED_DEPLOY_INSUFFICIENT);
               worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.WEAPON_ERROR, SoundCategory.PLAYERS, 1.0F, worldIn.field_73012_v.nextFloat() * 0.2F + 0.9F);
            }
         }
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   private void checkForStructure(BlockPos block, World world, EntityPlayer player) {
      int range = 5;
      Iterable<BlockPos> structureBlocks = BlockPos.func_177980_a(block.func_177982_a(-range, -range, -range), block.func_177982_a(range, range, range));
      int clayCount = 0;
      boolean doContinue = false;

      for(BlockPos pos : structureBlocks) {
         if (world.func_180495_p(pos).func_177230_c() instanceof BlockMoldedSeaClay) {
            ++clayCount;
         }
      }

      for(BlockPos pos : structureBlocks) {
         doContinue = false;
         if (clayCount < 35) {
            break;
         }

         if (world.func_180495_p(pos).func_177230_c() instanceof BlockMoldedSeaClay) {
            for(int i = 1; i <= 4; ++i) {
               if (!(world.func_180495_p(pos.func_177982_a(i, 0, 0)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                  doContinue = true;
                  break;
               }
            }

            if (!doContinue) {
               for(int i = -1; i >= -4; --i) {
                  if (!(world.func_180495_p(pos.func_177982_a(0, 0, i)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                     doContinue = true;
                     break;
                  }
               }

               if (!doContinue) {
                  for(int i = 1; i <= 4; ++i) {
                     for(int j = -1; j >= -4; --j) {
                        if (!(world.func_180495_p(pos.func_177982_a(i, 0, j)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break;
                        }
                     }

                     if (doContinue) {
                        break;
                     }
                  }

                  for(int i = 1; i <= 3; ++i) {
                     if (!(world.func_180495_p(pos.func_177982_a(i, 1, -1)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                        doContinue = true;
                        break;
                     }
                  }

                  if (!doContinue) {
                     for(int i = -1; i >= -3; --i) {
                        if (!(world.func_180495_p(pos.func_177982_a(1, 1, i)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break;
                        }
                     }

                     if (!doContinue) {
                        for(int i = 1; i <= 3; ++i) {
                           for(int j = -1; j >= -3; --j) {
                              if (!(world.func_180495_p(pos.func_177982_a(i, 1, j)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                                 doContinue = true;
                                 break;
                              }
                           }

                           if (doContinue) {
                              break;
                           }
                        }

                        if (world.func_180495_p(pos.func_177982_a(2, 2, -2)).func_177230_c() instanceof BlockMoldedSeaClay) {
                           structureBlocks.forEach((pos1) -> {
                              if (world.func_180495_p(pos1).func_177230_c() instanceof BlockMoldedSeaClay) {
                                 world.func_175698_g(pos1);
                              }

                           });
                           EntityItem reward = new EntityItem(world, (double)block.func_177958_n(), (double)block.func_177956_o(), (double)block.func_177952_p(), new ItemStack(ItemInit.claySupportCap, 1));
                           reward.field_70159_w = (double)0.0F;
                           reward.field_70181_x = (double)0.0F;
                           reward.field_70179_y = (double)0.0F;
                           world.func_72838_d(reward);
                           world.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.CLAY_BUILD, SoundCategory.PLAYERS, 1.0F, world.field_73012_v.nextFloat() * 0.2F + 0.9F);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      for(BlockPos pos : structureBlocks) {
         doContinue = false;
         if (clayCount < 29) {
            break;
         }

         if (world.func_180495_p(pos).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(4, 0, 0)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(0, 0, -4)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(4, 0, -4)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(0, 1, 0)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(4, 1, 0)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(0, 1, -4)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(4, 1, -4)).func_177230_c() instanceof BlockMoldedSeaClay) {
            for(int i = 1; i <= 4; ++i) {
               if (!(world.func_180495_p(pos.func_177982_a(i, 2, 0)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                  doContinue = true;
                  break;
               }
            }

            if (!doContinue) {
               for(int i = -1; i >= -4; --i) {
                  if (!(world.func_180495_p(pos.func_177982_a(0, 2, i)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                     doContinue = true;
                     break;
                  }
               }

               if (!doContinue) {
                  for(int i = -1; i >= -4; --i) {
                     if (!(world.func_180495_p(pos.func_177982_a(4, 2, i)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                        doContinue = true;
                        break;
                     }
                  }

                  if (!doContinue) {
                     for(int i = -1; i >= -4; --i) {
                        if (!(world.func_180495_p(pos.func_177982_a(2, 2, i)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break;
                        }
                     }

                     if (!doContinue) {
                        for(int i = 1; i <= 3; ++i) {
                           if (i != 2) {
                              for(int j = -1; j >= -4; --j) {
                                 switch (j % 2) {
                                    case -1:
                                       if (!world.func_175623_d(pos.func_177982_a(i, 2, j))) {
                                          doContinue = true;
                                       }
                                       break;
                                    case 0:
                                       if (!(world.func_180495_p(pos.func_177982_a(i, 2, j)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                                          doContinue = true;
                                       }
                                 }
                              }

                              if (doContinue) {
                                 break;
                              }
                           }
                        }

                        if (!doContinue) {
                           structureBlocks.forEach((pos1) -> {
                              if (world.func_180495_p(pos1).func_177230_c() instanceof BlockMoldedSeaClay) {
                                 world.func_175698_g(pos1);
                              }

                           });
                           EntityItem reward = new EntityItem(world, (double)block.func_177958_n(), (double)block.func_177956_o(), (double)block.func_177952_p(), new ItemStack(ItemInit.claySupportBase, 1));
                           reward.field_70159_w = (double)0.0F;
                           reward.field_70181_x = (double)0.0F;
                           reward.field_70179_y = (double)0.0F;
                           world.func_72838_d(reward);
                           world.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.CLAY_BUILD, SoundCategory.PLAYERS, 1.0F, world.field_73012_v.nextFloat() * 0.2F + 0.9F);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      for(BlockPos pos : structureBlocks) {
         doContinue = false;
         if (clayCount < 33) {
            break;
         }

         if (world.func_175623_d(pos)) {
            for(int i = 1; i <= 5; ++i) {
               label257:
               switch (i) {
                  case 1:
                     for(int j = 1; j <= 4; ++j) {
                        if (!(world.func_180495_p(pos.func_177982_a(2, j, 0)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break label257;
                        }
                     }
                     break;
                  case 2:
                     for(int j = 1; j <= 4; ++j) {
                        if (!(world.func_180495_p(pos.func_177982_a(4, j, -2)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break label257;
                        }
                     }
                     break;
                  case 3:
                     for(int j = 1; j <= 4; ++j) {
                        if (!(world.func_180495_p(pos.func_177982_a(2, j, -4)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break label257;
                        }
                     }
                     break;
                  case 4:
                     for(int j = 1; j <= 4; ++j) {
                        if (!(world.func_180495_p(pos.func_177982_a(0, j, -2)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break label257;
                        }
                     }
                     break;
                  case 5:
                     for(int j = 1; j <= 4; ++j) {
                        if (!(world.func_180495_p(pos.func_177982_a(2, j, -2)).func_177230_c() instanceof BlockMoldedSeaClay)) {
                           doContinue = true;
                           break;
                        }
                     }
               }

               if (doContinue) {
                  break;
               }
            }

            if (!doContinue && world.func_180495_p(pos.func_177982_a(1, 2, -2)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(2, 2, -3)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(3, 2, -2)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(2, 2, -1)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(1, 4, -2)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(2, 4, -3)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(3, 4, -2)).func_177230_c() instanceof BlockMoldedSeaClay && world.func_180495_p(pos.func_177982_a(2, 4, -1)).func_177230_c() instanceof BlockMoldedSeaClay) {
               structureBlocks.forEach((pos1) -> {
                  if (world.func_180495_p(pos1).func_177230_c() instanceof BlockMoldedSeaClay) {
                     world.func_175698_g(pos1);
                  }

               });
               EntityItem reward = new EntityItem(world, (double)block.func_177958_n(), (double)block.func_177956_o(), (double)block.func_177952_p(), new ItemStack(ItemInit.clayReinforcement, 1));
               reward.field_70159_w = (double)0.0F;
               reward.field_70181_x = (double)0.0F;
               reward.field_70179_y = (double)0.0F;
               world.func_72838_d(reward);
               world.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.CLAY_BUILD, SoundCategory.PLAYERS, 1.0F, world.field_73012_v.nextFloat() * 0.2F + 0.9F);
               return;
            }
         }
      }

   }

   public void heldTick(EntityPlayer player, EnumHand hand, ItemStack stack) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      World world = player.field_70170_p;
      if (!player.field_70170_p.field_72995_K && player.field_70173_aa % 5 == 0) {
         if (stack.func_77978_p().func_74764_b("PreviewX")) {
            BlockPos pos = new BlockPos(stack.func_77978_p().func_74769_h("PreviewX"), stack.func_77978_p().func_74769_h("PreviewY"), stack.func_77978_p().func_74769_h("PreviewZ"));
            if (world.func_180495_p(pos).func_177230_c() == BlockInit.selectionPreview) {
               world.func_175698_g(pos);
            }

            stack.func_77978_p().func_82580_o("PreviewX");
            stack.func_77978_p().func_82580_o("PreviewY");
            stack.func_77978_p().func_82580_o("PreviewZ");
         }

         if (stack.func_77978_p().func_74762_e("mode") == 1) {
            CustomRayTraceResult trace = this.simpleBlockTrace(world, player, 15);
            if (trace != null) {
               BlockPos result = trace.getResultPos();
               world.func_175656_a(result, BlockInit.selectionPreview.func_176223_P());
               stack.func_77978_p().func_74780_a("PreviewX", (double)result.func_177958_n());
               stack.func_77978_p().func_74780_a("PreviewY", (double)result.func_177956_o());
               stack.func_77978_p().func_74780_a("PreviewZ", (double)result.func_177952_p());
            }
         }
      }

   }

   public void modeUpdate(ItemStack stack, EntityPlayer player) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187750_dc, SoundCategory.PLAYERS, 1.0F, 1.0F);
      int mode = stack.func_77978_p().func_74762_e("mode");
      if (mode == 0) {
         player.func_145747_a(new TextComponentString(TextFmt.Aqua + "Deploy mode active!"));
         stack.func_77978_p().func_74768_a("mode", 1);
      } else {
         player.func_145747_a(new TextComponentString(TextFmt.Red + "Harvest Mode active!"));
         stack.func_77978_p().func_74768_a("mode", 0);
      }

   }

   public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      tooltip.add(TextFmt.Red + "Harvest Mode: Collects clay from active sea clay nodes.");
      tooltip.add(TextFmt.Aqua + "Deploy Mode: Places sea clay at targeted location.");
      tooltip.add("");
      tooltip.add(TextFmt.Gold + "Right Click: Mode Action");
      tooltip.add(TextFmt.Gold + "Shift-Right Click: Change Mode");
      tooltip.add("");
      tooltip.add(TextFmt.Gray + "Stored Clay: " + stack.func_77978_p().func_74762_e("stored_clay"));
   }

   static {
      FAILED_HARVEST = new TextComponentString(TextFmt.Red + "You can't harvest anything here.");
      FAILED_DEPLOY_INSUFFICIENT = new TextComponentString(TextFmt.Red + "You don't have enough clay stored to form a molded block.");
      STORED_CLAY_AMOUNT = TextFmt.Green + "You have %d clay stored.";
   }
}
