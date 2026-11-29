package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class ItemMagicApple extends Item {
   public int tree_radius = 6;
   public boolean no_critters = false;
   Random rand;
   private final WeightedRandomChestContent[] chestContentsList;

   public ItemMagicApple(int i) {
      this.rand = OreSpawnMain.OreSpawnRand;
      this.chestContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151079_bi, 0, 1, 2, 3), new WeightedRandomChestContent(Items.field_151045_i, 0, 1, 5, 15), new WeightedRandomChestContent(Items.field_151072_bj, 0, 1, 3, 10), new WeightedRandomChestContent(OreSpawnMain.CageEmpty, 0, 1, 10, 7), new WeightedRandomChestContent(OreSpawnMain.CagedGirlfriend, 0, 1, 2, 6), new WeightedRandomChestContent(Items.field_151042_j, 0, 1, 10, 16), new WeightedRandomChestContent(Items.field_151043_k, 0, 1, 6, 16), new WeightedRandomChestContent(OreSpawnMain.UraniumNugget, 0, 1, 6, 6), new WeightedRandomChestContent(OreSpawnMain.TitaniumNugget, 0, 1, 4, 6), new WeightedRandomChestContent(Items.field_151025_P, 0, 1, 8, 20), new WeightedRandomChestContent(Items.field_151034_e, 0, 1, 8, 20), new WeightedRandomChestContent(Items.field_151106_aX, 0, 1, 16, 20), new WeightedRandomChestContent(Items.field_151083_be, 0, 1, 8, 20), new WeightedRandomChestContent(Items.field_151077_bg, 0, 1, 8, 20), new WeightedRandomChestContent(Items.field_151101_aQ, 0, 1, 8, 20), new WeightedRandomChestContent(Items.field_151157_am, 0, 1, 8, 20), new WeightedRandomChestContent(Items.field_151158_bO, 0, 1, 4, 20), new WeightedRandomChestContent(Items.field_151172_bF, 0, 1, 16, 20), new WeightedRandomChestContent(Items.field_151174_bG, 0, 1, 16, 20), new WeightedRandomChestContent(OreSpawnMain.MySunFish, 0, 1, 4, 6), new WeightedRandomChestContent(OreSpawnMain.MyFireFish, 0, 1, 8, 6), new WeightedRandomChestContent(OreSpawnMain.MyPopcornBag, 0, 1, 4, 16), new WeightedRandomChestContent(Items.field_151035_b, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151040_l, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151046_w, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151048_u, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151031_f, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151032_g, 0, 1, 64, 20), new WeightedRandomChestContent(OreSpawnMain.MyUltimatePickaxe, 0, 1, 1, 2), new WeightedRandomChestContent(OreSpawnMain.MyUltimateSword, 0, 1, 1, 1), new WeightedRandomChestContent(OreSpawnMain.MyUltimateFishingRod, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151030_Z, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151028_Y, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151165_aa, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151167_ab, 0, 1, 1, 20), new WeightedRandomChestContent(Items.field_151163_ad, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151161_ac, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151173_ae, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151175_af, 0, 1, 1, 5), new WeightedRandomChestContent(Items.field_151153_ao, 0, 1, 1, 5)};
      this.field_77777_bU = 1;
      this.func_77637_a(CreativeTabs.field_78031_c);
   }

   public void func_77622_d(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer) {
      par1ItemStack.func_77966_a(Enchantment.field_77346_s, 2);
   }

   private Entity spawnCreature(World par0World, int par1, double par2, double par4, double par6) {
      Entity var8 = null;
      var8 = EntityList.func_75616_a(par1, par0World);
      if (var8 != null) {
         var8.func_70012_b(par2, par4, par6, par0World.field_73012_v.nextFloat() * 360.0F, 0.0F);
         par0World.func_72838_d(var8);
         ((EntityLiving)var8).func_70642_aH();
      }

      return var8;
   }

   public void onUsingTick(ItemStack stack, EntityPlayer player, int count) {
      int lvl = EnchantmentHelper.func_77506_a(Enchantment.field_77346_s.field_77352_x, stack);
      if (lvl <= 0) {
         stack.func_77966_a(Enchantment.field_77346_s, 2);
      }

   }

   public void func_77663_a(ItemStack stack, World par2World, Entity par3Entity, int par4, boolean par5) {
      this.onUsingTick(stack, (EntityPlayer)null, 0);
   }

   private Boolean isBoringBlock(World world, int x, int y, int z) {
      Block var1 = world.func_147439_a(x, y, z);
      if (var1 == Blocks.field_150329_H) {
         return true;
      } else if (var1 == Blocks.field_150434_aF) {
         return true;
      } else if (var1 == Blocks.field_150328_O) {
         return true;
      } else if (var1 == Blocks.field_150327_N) {
         return true;
      } else if (var1 == Blocks.field_150362_t) {
         return true;
      } else if (var1 == Blocks.field_150433_aE) {
         return true;
      } else if (var1 == OreSpawnMain.MyStrawberryPlant) {
         return true;
      } else if (var1 == OreSpawnMain.MyAppleLeaves) {
         return true;
      } else if (world.func_147437_c(x, y, z)) {
         return true;
      } else {
         return var1 == null ? true : false;
      }
   }

   private Boolean isBoringBaseBlock(World world, int x, int y, int z) {
      if (world.func_147437_c(x, y, z)) {
         return true;
      } else {
         Block var1 = world.func_147439_a(x, y, z);
         if (var1 == Blocks.field_150348_b) {
            return false;
         } else {
            return var1 == Blocks.field_150357_h ? false : true;
         }
      }
   }

   private void growVines(World world, int par2, int par3, int par4, int par5, int par6, Chunk chunk) {
      if (world.func_147439_a(par2, par3, par4) == Blocks.field_150350_a) {
         this.FastSetBlock(world, par2, par3, par4, Blocks.field_150395_bd, par5, 2, chunk);

         while(par6 > 0) {
            --par3;
            if (world.func_147439_a(par2, par3, par4) != Blocks.field_150350_a) {
               return;
            }

            this.FastSetBlock(world, par2, par3, par4, Blocks.field_150395_bd, par5, 2, chunk);
            --par6;
         }

      }
   }

   private void make_branch(World world, int x, int y, int z, int this_width, int dirx, int dirz, Block ID, Block leafID, int tree_type, int t_radius, boolean bad_critters, Chunk chunk) {
      int current_width = this_width;
      int last_branch = 0;
      int branch_side = 1;
      int leaf_depth = 0;
      int leaf_width = 0;
      int xaccum = dirx;
      int zaccum = dirz;
      if (this.rand.nextInt(2) == 0) {
         branch_side = -1;
      }

      while(current_width >= 0) {
         int length = this_width * 3 + this.rand.nextInt(this_width + 3);

         for(int i = 0; i < length; ++i) {
            for(int j = -current_width; j <= current_width; ++j) {
               int realx = x + j * dirz + xaccum;
               int realz = z + j * dirx + zaccum;
               if (this.isBoringBlock(world, realx, y, realz)) {
                  if (tree_type >= 0) {
                     this.FastSetBlock(world, realx, y, realz, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, realx, y, realz, ID, 0, 2, chunk);
                  }
               }

               if (i > 0 && j == 0 && current_width >= 3) {
                  if (tree_type >= 0 && this.rand.nextInt(75) == 0 || tree_type < 0 && this.rand.nextInt(50) == 0) {
                     if (!bad_critters && world.func_147437_c(realx, y + 1, realz)) {
                        this.FastSetBlock(world, realx, y + 1, realz, Blocks.field_150486_ae, 0, 2, chunk);
                        TileEntityChest chest = (TileEntityChest)world.func_147438_o(realx, y + 1, realz);
                        if (chest != null) {
                           WeightedRandomChestContent.func_76293_a(this.rand, this.chestContentsList, chest, 1 + this.rand.nextInt(8));
                        }
                     }
                  } else if (this.rand.nextInt(50) == 0 && !bad_critters && world.func_147437_c(realx, y + 1, realz) && world.func_147437_c(realx, y + 2, realz) && world.func_147437_c(realx, y + 3, realz)) {
                     Entity ent = null;
                     this.spawnCreature(world, 99, (double)realx + (double)0.5F, (double)y + 1.01, (double)realz + (double)0.5F);
                  }
               }
            }

            if (current_width < 3 || this_width <= 1) {
               leaf_depth = 2 + this.rand.nextInt(2);
               leaf_width = 2 + this.rand.nextInt(3);

               for(int n = 0; n < leaf_depth; ++n) {
                  int lw = current_width + leaf_width - n;
                  if (current_width == 0 && length - i <= 2 && lw >= length - i) {
                     lw = length - i - 1;
                  }

                  if (lw < 0) {
                     lw = 0;
                  }

                  for(int var34 = -lw; var34 <= lw; ++var34) {
                     int realx = x + var34 * Math.abs(dirz) + xaccum + dirx;
                     int realz = z + var34 * Math.abs(dirx) + zaccum + dirz;
                     if (this.isBoringBlock(world, realx, y + n, realz)) {
                        if (tree_type >= 0) {
                           this.FastSetBlock(world, realx, y + n, realz, leafID, tree_type, 2, chunk);
                           if (n == 0 && tree_type == 3 && lw != 0 && (var34 == lw || var34 == -lw) && this.rand.nextInt(5) == 0) {
                              if (dirx == 0) {
                                 if (var34 == lw) {
                                    this.growVines(world, realx + 1, y, realz, 2, this.rand.nextInt(10), chunk);
                                 } else {
                                    this.growVines(world, realx - 1, y, realz, 8, this.rand.nextInt(10), chunk);
                                 }
                              } else if (var34 == lw) {
                                 this.growVines(world, realx, y, realz + 1, 4, this.rand.nextInt(10), chunk);
                              } else {
                                 this.growVines(world, realx, y, realz - 1, 1, this.rand.nextInt(10), chunk);
                              }
                           }
                        } else {
                           Block local_leaf_type = leafID;
                           if (this.rand.nextInt(20) == 1) {
                              if (this.rand.nextInt(3) != 0) {
                                 local_leaf_type = Blocks.field_150451_bX;
                              } else {
                                 int ilt = this.rand.nextInt(4);
                                 if (ilt == 0) {
                                    local_leaf_type = OreSpawnMain.MyBlockUraniumBlock;
                                 }

                                 if (ilt == 1) {
                                    local_leaf_type = OreSpawnMain.MyBlockTitaniumBlock;
                                 }

                                 if (ilt == 2) {
                                    local_leaf_type = OreSpawnMain.MyBlockRubyBlock;
                                 }

                                 if (ilt == 3) {
                                    local_leaf_type = OreSpawnMain.MyBlockAmethystBlock;
                                 }
                              }
                           }

                           this.FastSetBlock(world, realx, y + n, realz, local_leaf_type, 0, 2, chunk);
                        }
                     }
                  }
               }
            }

            if (current_width > 0 && last_branch > current_width && current_width != this_width && this.rand.nextInt(current_width + 1) == 0) {
               int subdirx = branch_side;
               int subdirz = 0;
               if (dirx != 0) {
                  subdirx = 0;
                  subdirz = branch_side;
               }

               this.make_branch(world, x + xaccum + current_width * subdirx, y, z + zaccum + current_width * subdirz, current_width - 1, subdirx, subdirz, ID, leafID, tree_type, t_radius, bad_critters, chunk);
               last_branch = 0;
               if (branch_side < 0) {
                  branch_side = 1;
               } else {
                  branch_side = -1;
               }
            }

            xaccum += dirx;
            zaccum += dirz;
            ++last_branch;
         }

         --current_width;
      }

   }

   public void MakeBigSquareTree(World world, int x, int y, int z, Block ID, Block leafID, Block stepID, int tree_type, int t_radius, boolean bad_critters, Chunk chunk) {
      int this_height = t_radius + this.rand.nextInt(t_radius);
      int this_width = t_radius;
      int base_height = t_radius * 3;
      int spiral = 0;
      int current_y = 0;
      int branch = 0;
      int do_floor = 0;
      int platform_looper = 1;
      int last = -1;
      int last_last = -1;

      for(int i = -t_radius; i <= t_radius; ++i) {
         if (this.isBoringBaseBlock(world, x + i, y, z - t_radius)) {
            for(int j = 0; j < 20; ++j) {
               if (y - j > 0) {
                  if (!this.isBoringBaseBlock(world, x + i, y - j, z - t_radius)) {
                     break;
                  }

                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + i, y - j, z - t_radius, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + i, y - j, z - t_radius, ID, 0, 2, chunk);
                  }
               }
            }
         }

         if (this.isBoringBaseBlock(world, x + i, y, z + t_radius)) {
            for(int j = 0; j < 20; ++j) {
               if (y - j > 0) {
                  if (!this.isBoringBaseBlock(world, x + i, y - j, z + t_radius)) {
                     break;
                  }

                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + i, y - j, z + t_radius, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + i, y - j, z + t_radius, ID, 0, 2, chunk);
                  }
               }
            }
         }

         if (this.isBoringBaseBlock(world, x - t_radius, y, z + i)) {
            for(int j = 0; j < 20; ++j) {
               if (y - j > 0) {
                  if (!this.isBoringBaseBlock(world, x - t_radius, y - j, z + i)) {
                     break;
                  }

                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x - t_radius, y - j, z + i, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x - t_radius, y - j, z + i, ID, 0, 2, chunk);
                  }
               }
            }
         }

         if (this.isBoringBaseBlock(world, x + t_radius, y, z + i)) {
            for(int j = 0; j < 20; ++j) {
               if (y - j > 0) {
                  if (!this.isBoringBaseBlock(world, x + t_radius, y - j, z + i)) {
                     break;
                  }

                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + t_radius, y - j, z + i, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + t_radius, y - j, z + i, ID, 0, 2, chunk);
                  }
               }
            }
         }
      }

      current_y = y;
      do_floor = 0;

      for(int var34 = -t_radius; this_width >= 0; this_height += this.rand.nextInt(t_radius)) {
         if (this_width != t_radius) {
            base_height = 0;
         }

         for(int j = 0; j < this_height + base_height; ++j) {
            do_floor = 0;

            for(int var29 = -this_width; var29 <= this_width; ++var29) {
               if (this.isBoringBaseBlock(world, x + var29, current_y, z - this_width)) {
                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + var29, current_y, z - this_width, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + var29, current_y, z - this_width, ID, 0, 2, chunk);
                  }
               }

               if (this.isBoringBaseBlock(world, x + var29, current_y, z + this_width)) {
                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + var29, current_y, z + this_width, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + var29, current_y, z + this_width, ID, 0, 2, chunk);
                  }
               }

               if (this.isBoringBaseBlock(world, x - this_width, current_y, z + var29)) {
                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x - this_width, current_y, z + var29, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x - this_width, current_y, z + var29, ID, 0, 2, chunk);
                  }
               }

               if (this.isBoringBaseBlock(world, x + this_width, current_y, z + var29)) {
                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + this_width, current_y, z + var29, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + this_width, current_y, z + var29, ID, 0, 2, chunk);
                  }
               }
            }

            if (this_width != 0 || j < this_height / 2) {
               platform_looper = 1;
               if (var34 == 0 && this_width >= 2 || var34 == this_width || var34 == this_width - 1 && j == this_height + base_height - 1) {
                  ++platform_looper;
                  if (var34 != 0 && this_width >= 3) {
                     ++platform_looper;
                  }

                  if (var34 == 0) {
                     do_floor = 1;
                  }
               }

               for(int k = 0; k < platform_looper; ++k) {
                  if (this.isBoringBlock(world, x - var34, current_y, z - this_width - 1)) {
                     this.FastSetBlock(world, x - var34, current_y, z - this_width - 1, stepID, 0, 2, chunk);
                  }

                  if (this.isBoringBlock(world, x + var34, current_y, z + this_width + 1)) {
                     this.FastSetBlock(world, x + var34, current_y, z + this_width + 1, stepID, 0, 2, chunk);
                  }

                  if (this.isBoringBlock(world, x - this_width - 1, current_y, z + var34)) {
                     this.FastSetBlock(world, x - this_width - 1, current_y, z + var34, stepID, 0, 2, chunk);
                  }

                  if (this.isBoringBlock(world, x + this_width + 1, current_y, z - var34)) {
                     this.FastSetBlock(world, x + this_width + 1, current_y, z - var34, stepID, 0, 2, chunk);
                  }

                  if (this_width >= 3) {
                     if (this.isBoringBlock(world, x - var34, current_y, z - this_width - 2)) {
                        this.FastSetBlock(world, x - var34, current_y, z - this_width - 2, stepID, 0, 2, chunk);
                     }

                     if (this.isBoringBlock(world, x + var34, current_y, z + this_width + 2)) {
                        this.FastSetBlock(world, x + var34, current_y, z + this_width + 2, stepID, 0, 2, chunk);
                     }

                     if (this.isBoringBlock(world, x - this_width - 2, current_y, z + var34)) {
                        this.FastSetBlock(world, x - this_width - 2, current_y, z + var34, stepID, 0, 2, chunk);
                     }

                     if (this.isBoringBlock(world, x + this_width + 2, current_y, z - var34)) {
                        this.FastSetBlock(world, x + this_width + 2, current_y, z - var34, stepID, 0, 2, chunk);
                     }
                  }

                  if (platform_looper != 1) {
                     ++var34;
                  }
               }

               if (do_floor) {
                  for(int m = -this_width; m <= this_width; ++m) {
                     for(int n = -this_width; n <= this_width; ++n) {
                        if (this.isBoringBlock(world, x + m, current_y, z + n)) {
                           if (tree_type >= 0) {
                              this.FastSetBlock(world, x + m, current_y, z + n, ID, tree_type, 2, chunk);
                           } else {
                              this.FastSetBlock(world, x + m, current_y, z + n, ID, 0, 2, chunk);
                           }

                           if (m == 0 && n == 0 && this.rand.nextInt(2) == 0 && !bad_critters && world.func_147437_c(x, current_y + 1, z)) {
                              this.FastSetBlock(world, x, current_y + 1, z, Blocks.field_150486_ae, 0, 2, chunk);
                              TileEntityChest chest = (TileEntityChest)world.func_147438_o(x, current_y + 1, z);
                              if (chest != null) {
                                 WeightedRandomChestContent.func_76293_a(this.rand, this.chestContentsList, chest, t_radius - this_width + this.rand.nextInt(10));
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (this_width != t_radius) {
               int next;
               for(next = this.rand.nextInt(4 + this_width); next == last || next == last_last; next = this.rand.nextInt(4 + this_width)) {
               }

               if (next < 4) {
                  last_last = last;
                  last = next;
               }

               switch (next) {
                  case 0:
                     this.make_branch(world, x + this_width, current_y, z, this_width, 1, 0, ID, leafID, tree_type, t_radius, bad_critters, chunk);
                     break;
                  case 1:
                     this.make_branch(world, x - this_width, current_y, z, this_width, -1, 0, ID, leafID, tree_type, t_radius, bad_critters, chunk);
                     break;
                  case 2:
                     this.make_branch(world, x, current_y, z + this_width, this_width, 0, 1, ID, leafID, tree_type, t_radius, bad_critters, chunk);
                     break;
                  case 3:
                     this.make_branch(world, x, current_y, z - this_width, this_width, 0, -1, ID, leafID, tree_type, t_radius, bad_critters, chunk);
               }
            }

            ++current_y;
            if (!do_floor) {
               ++var34;
            }

            if (var34 > this_width) {
               var34 = -this_width;
            }
         }

         --this_width;
         if (Math.abs(var34) > this_width) {
            var34 = -this_width;
         }
      }

      if (this.isBoringBaseBlock(world, x, current_y, z)) {
         this.FastSetBlock(world, x, current_y, z, Blocks.field_150475_bE, 0, 2, chunk);
         this.FastSetBlock(world, x, current_y + 1, z, Blocks.field_150475_bE, 0, 2, chunk);
         if (stepID == Blocks.field_150484_ah) {
            Entity var8 = null;
            var8 = EntityList.func_75620_a("The King", world);
            if (var8 != null) {
               var8.func_70012_b((double)x, (double)(current_y + 4), (double)z, world.field_73012_v.nextFloat() * 360.0F, 0.0F);
               world.func_72838_d(var8);
               ((EntityLiving)var8).func_70642_aH();
               ((TheKing)var8).setGuardMode(1);
            }
         }

         if (stepID == OreSpawnMain.MyBlockAmethystBlock) {
            Entity var8 = null;
            var8 = EntityList.func_75620_a("The Queen", world);
            if (var8 != null) {
               var8.func_70012_b((double)x, (double)(current_y + 4), (double)z, world.field_73012_v.nextFloat() * 360.0F, 0.0F);
               world.func_72838_d(var8);
               ((EntityLiving)var8).func_70642_aH();
               ((TheQueen)var8).setGuardMode(1);
               ((TheQueen)var8).setBadMood(1);
            }
         }
      }

   }

   private void MakeCirclularBranch(World world, int iangle, int branchlen, int width, int startx, int starty, int startz, int twist, Block ID, Block leafID, int tree_type, Chunk chunk) {
      double curlen = (double)0.0F;
      int curangle = iangle;
      double curx = (double)startx;
      double curz = (double)startz;

      for(double var30 = (double)0.0F; var30 < (double)branchlen; var30 += (double)0.5F) {
         curx += (double)0.5F * Math.sin(Math.toRadians((double)curangle));
         curz += (double)0.5F * Math.cos(Math.toRadians((double)curangle));
         double tw = (double)width - (double)width * var30 / (double)branchlen;

         for(double wd = (double)0.0F; wd <= tw; wd += (double)0.5F) {
            Block id = leafID;
            if (wd < tw / (double)2.0F) {
               id = ID;
            }

            if (tw < 0.9) {
               id = leafID;
            }

            int ta = curangle + 90;
            if (ta > 360) {
               ta -= 360;
            }

            double wx = curx + wd * Math.sin(Math.toRadians((double)ta));
            double wz = curz + wd * Math.cos(Math.toRadians((double)ta));
            if (this.isBoringBlock(world, (int)wx, starty, (int)wz)) {
               if (tree_type >= 0) {
                  this.FastSetBlock(world, (int)wx, starty, (int)wz, id, tree_type, 2, chunk);
               } else {
                  this.FastSetBlock(world, (int)wx, starty, (int)wz, id, 0, 2, chunk);
               }
            }

            if (id == ID && this.isBoringBlock(world, (int)wx, starty + 1, (int)wz)) {
               if (tree_type >= 0) {
                  this.FastSetBlock(world, (int)wx, starty + 1, (int)wz, leafID, tree_type, 2, chunk);
               } else {
                  this.FastSetBlock(world, (int)wx, starty + 1, (int)wz, leafID, 0, 2, chunk);
               }
            }

            ta = curangle - 90;
            if (ta < 0) {
               ta += 360;
            }

            wx = curx + wd * Math.sin(Math.toRadians((double)ta));
            wz = curz + wd * Math.cos(Math.toRadians((double)ta));
            if (this.isBoringBlock(world, (int)wx, starty, (int)wz)) {
               if (tree_type >= 0) {
                  this.FastSetBlock(world, (int)wx, starty, (int)wz, id, tree_type, 2, chunk);
               } else {
                  this.FastSetBlock(world, (int)wx, starty, (int)wz, id, 0, 2, chunk);
               }
            }

            if (id == ID && this.isBoringBlock(world, (int)wx, starty + 1, (int)wz)) {
               if (tree_type >= 0) {
                  this.FastSetBlock(world, (int)wx, starty + 1, (int)wz, leafID, tree_type, 2, chunk);
               } else {
                  this.FastSetBlock(world, (int)wx, starty + 1, (int)wz, leafID, 0, 2, chunk);
               }
            }
         }

         curangle += twist;
         if (curangle < 0) {
            curangle += 360;
         }

         if (curangle >= 360) {
            curangle -= 360;
         }
      }

   }

   public void MakeBigCircularTree(World world, int x, int y, int z, Block ID, Block leafID, Block stepID, int tree_type, int t_radius, boolean bad_critters, Chunk chunk) {
      double rad = (double)t_radius;
      int curx = 0;
      int cury = 0;
      int curz = 0;
      int stepindex = this.rand.nextInt(360);
      int ibranch = 0;
      cury = y;

      for(int i = 0; i < 360; ++i) {
         double dt = rad * Math.sin(Math.toRadians((double)i)) + (double)0.5F;
         curx = (int)dt;
         dt = rad * Math.cos(Math.toRadians((double)i)) + (double)0.5F;
         curz = (int)dt;
         if (this.isBoringBaseBlock(world, x + curx, cury, z + curz)) {
            for(int j = 0; j < 20; ++j) {
               if (cury - j > 0) {
                  if (!this.isBoringBaseBlock(world, x + curx, cury - j, z + curz)) {
                     break;
                  }

                  if (tree_type >= 0) {
                     this.FastSetBlock(world, x + curx, cury - j, z + curz, ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, x + curx, cury - j, z + curz, ID, 0, 2, chunk);
                  }
               }
            }
         }
      }

      cury = 1;

      while(rad > (double)0.0F) {
         for(int var29 = 0; var29 < 360; ++var29) {
            double dt = rad * Math.sin(Math.toRadians((double)var29)) + (double)0.5F;
            curx = (int)dt;
            dt = rad * Math.cos(Math.toRadians((double)var29)) + (double)0.5F;
            curz = (int)dt;
            if (this.isBoringBaseBlock(world, x + curx, y + cury, z + curz)) {
               if (tree_type >= 0) {
                  this.FastSetBlock(world, x + curx, y + cury, z + curz, ID, tree_type, 2, chunk);
               } else {
                  this.FastSetBlock(world, x + curx, y + cury, z + curz, ID, 0, 2, chunk);
               }
            }

            if (var29 >= stepindex - 1 && var29 <= stepindex + 1 && rad > (double)1.0F) {
               dt = (rad + 1.9) * Math.sin(Math.toRadians((double)var29)) + (double)0.5F;
               curx = (int)dt;
               dt = (rad + 1.9) * Math.cos(Math.toRadians((double)var29)) + (double)0.5F;
               curz = (int)dt;

               for(int m = -1; m <= 1; ++m) {
                  for(int n = -1; n <= 1; ++n) {
                     if (this.isBoringBaseBlock(world, x + curx + m, y + cury, z + curz + n)) {
                        this.FastSetBlock(world, x + curx + m, y + cury, z + curz + n, stepID, 0, 2, chunk);
                     }
                  }
               }
            }
         }

         if (cury > (int)rad) {
            ibranch += 80 + this.rand.nextInt(80);
            if (ibranch > 360) {
               ibranch -= 360;
            }

            int ibranchlen = (int)(rad * (double)5.0F) + this.rand.nextInt((int)rad + 2);
            double dt = rad * Math.sin(Math.toRadians((double)ibranch)) + (double)0.5F;
            curx = (int)dt;
            dt = rad * Math.cos(Math.toRadians((double)ibranch)) + (double)0.5F;
            curz = (int)dt;
            this.MakeCirclularBranch(world, ibranch, ibranchlen, (int)rad + 1, x + curx, y + cury, z + curz, this.rand.nextInt(2) * (this.rand.nextInt(2) == 0 ? -1 : 1), ID, leafID, tree_type, chunk);
         }

         if (cury % 6 == 0 && rad > (double)3.0F) {
            for(double dr = rad - (double)0.25F; dr > (double)0.0F; dr -= (double)0.25F) {
               for(int var30 = 0; var30 < 360; ++var30) {
                  double dt = dr * Math.sin(Math.toRadians((double)var30)) + (double)0.5F;
                  curx = (int)dt;
                  dt = dr * Math.cos(Math.toRadians((double)var30)) + (double)0.5F;
                  curz = (int)dt;
                  if (this.isBoringBaseBlock(world, x + curx, y + cury, z + curz)) {
                     if (tree_type >= 0) {
                        this.FastSetBlock(world, x + curx, y + cury, z + curz, ID, tree_type, 2, chunk);
                     } else {
                        this.FastSetBlock(world, x + curx, y + cury, z + curz, ID, 0, 2, chunk);
                     }
                  }
               }
            }

            if (this.rand.nextInt(2) == 0 && !bad_critters && world.func_147437_c(x, y + cury + 1, z)) {
               this.FastSetBlock(world, x, y + cury + 1, z, Blocks.field_150486_ae, 0, 2, chunk);
               TileEntityChest chest = (TileEntityChest)world.func_147438_o(x, y + cury + 1, z);
               if (chest != null) {
                  WeightedRandomChestContent.func_76293_a(this.rand, this.chestContentsList, chest, t_radius - (int)rad + this.rand.nextInt(10));
               }
            }
         }

         stepindex += 15 + (int)(((double)t_radius - rad) * (double)3.0F);
         if (stepindex > 360) {
            stepindex -= 360;
         }

         ++cury;
         rad -= 0.01 * (double)this.rand.nextInt(15);
         if (rad <= (double)0.0F && this.isBoringBaseBlock(world, x, y + cury, z)) {
            this.FastSetBlock(world, x, y + cury, z, Blocks.field_150484_ah, 0, 2, chunk);
         }
      }

   }

   public void MakeBigRoundTree(World world, int inx, int y, int inz, Block ID, Block leafID, Block stepID, int tree_type, int t_radius, Chunk chunk) {
      double rad = (double)t_radius;
      int cury = 0;
      int ibranch = 0;
      float fx = (float)inx;
      fx += 0.5F;
      float fz = (float)inz;
      fz += 0.5F;
      cury = y;

      for(int i = 0; i < 360; ++i) {
         double dt = rad * Math.sin(Math.toRadians((double)i));
         float fcurx = (float)dt;
         dt = rad * Math.cos(Math.toRadians((double)i));
         float fcurz = (float)dt;
         if (this.isBoringBaseBlock(world, (int)(fx + fcurx), cury, (int)(fz + fcurz))) {
            for(int j = 0; j < 20; ++j) {
               if (cury - j > 0) {
                  if (!this.isBoringBaseBlock(world, (int)(fx + fcurx), cury - j, (int)(fz + fcurz))) {
                     break;
                  }

                  if (tree_type >= 0) {
                     this.FastSetBlock(world, (int)(fx + fcurx), cury - j, (int)(fz + fcurz), ID, tree_type, 2, chunk);
                  } else {
                     this.FastSetBlock(world, (int)(fx + fcurx), cury - j, (int)(fz + fcurz), ID, 0, 2, chunk);
                  }
               }
            }
         }
      }

      cury = 1;

      while(rad > (double)0.0F) {
         for(int var28 = 0; var28 < 360; ++var28) {
            double dt = rad * Math.sin(Math.toRadians((double)var28));
            float fcurx = (float)dt;
            dt = rad * Math.cos(Math.toRadians((double)var28));
            float fcurz = (float)dt;
            if (this.isBoringBaseBlock(world, (int)(fx + fcurx), y + cury, (int)(fz + fcurz))) {
               if (tree_type >= 0) {
                  this.FastSetBlock(world, (int)(fx + fcurx), y + cury, (int)(fz + fcurz), ID, tree_type, 2, chunk);
               } else {
                  this.FastSetBlock(world, (int)(fx + fcurx), y + cury, (int)(fz + fcurz), ID, 0, 2, chunk);
               }
            }
         }

         if (cury > (int)rad) {
            ibranch += 80 + world.field_73012_v.nextInt(80);
            if (ibranch > 360) {
               ibranch -= 360;
            }

            int ibranchlen = (int)(rad * (double)5.0F) + world.field_73012_v.nextInt((int)rad + 2);
            double dt = rad * Math.sin(Math.toRadians((double)ibranch));
            float fcurx = (float)dt;
            dt = rad * Math.cos(Math.toRadians((double)ibranch));
            float fcurz = (float)dt;
            this.MakeRoundBranch(world, ibranch, ibranchlen, (int)rad + 1, fx + fcurx, y + cury, fz + fcurz, ID, leafID, tree_type, chunk);
         }

         if (cury % 6 == 0 && rad > (double)3.0F) {
            for(double dr = rad - (double)0.25F; dr > (double)0.0F; dr -= (double)0.25F) {
               for(int var29 = 0; var29 < 360; ++var29) {
                  double dt = dr * Math.sin(Math.toRadians((double)var29));
                  float fcurx = (float)dt;
                  dt = dr * Math.cos(Math.toRadians((double)var29));
                  float fcurz = (float)dt;
                  if (this.isBoringBaseBlock(world, (int)(fx + fcurx), y + cury, (int)(fz + fcurz))) {
                     if (tree_type >= 0) {
                        this.FastSetBlock(world, (int)(fx + fcurx), y + cury, (int)(fz + fcurz), ID, tree_type, 2, chunk);
                     } else {
                        this.FastSetBlock(world, (int)(fx + fcurx), y + cury, (int)(fz + fcurz), ID, 0, 2, chunk);
                     }
                  }
               }
            }
         }

         ++cury;
         rad -= 0.01 * (double)world.field_73012_v.nextInt(15);
         if (rad <= (double)0.0F && this.isBoringBaseBlock(world, (int)fx, y + cury, (int)fz)) {
            this.FastSetBlock(world, (int)fx, y + cury, (int)fz, Blocks.field_150484_ah, 0, 2, chunk);
         }
      }

   }

   private void MakeRoundBranch(World world, int iangle, int branchlen, int width, float startx, int starty, float startz, Block ID, Block leafID, int tree_type, Chunk chunk) {
      double deltadir = 0.06283185200000001;
      double deltamag = (double)0.35F;
      int ixlast = 0;
      int izlast = 0;
      int xoff = 0;
      int zoff = 0;
      int radius = branchlen / 2;
      float centerx = (float)((double)startx + (double)radius * Math.sin(Math.toRadians((double)iangle)));
      float centerz = (float)((double)startz + (double)radius * Math.cos(Math.toRadians((double)iangle)));
      izlast = 0;
      ixlast = 0;

      for(double curdir = -3.1415926; curdir < 3.1415926; curdir += deltadir) {
         for(double h = (double)0.75F; h < (double)radius; h += deltamag) {
            int ix = (int)((double)centerx + Math.cos(curdir) * h);
            int iz = (int)((double)centerz + Math.sin(curdir) * h);
            if (ix != ixlast || iz != izlast) {
               ixlast = ix;
               izlast = iz;
               Block id = ID;
               if ((double)radius - h < (double)2.0F) {
                  id = leafID;
               }

               if (this.isBoringBlock(world, ix, starty, iz)) {
                  this.FastSetBlock(world, ix, starty, iz, id, tree_type, 2, chunk);
               }
            }
         }
      }

   }

   public void FastSetBlock(World world, int ix, int iy, int iz, Block id, int im, int iflg, Chunk chunk) {
      OreSpawnMain.setBlockSuperFast(world, ix, iy, iz, id, im, 2, chunk);
   }

   public boolean func_77648_a(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World world, int clickedX, int clickedY, int clickedZ, int par7, float par8, float par9, float par10) {
      Block var1 = world.func_147439_a(clickedX, clickedY, clickedZ);
      if (var1 != Blocks.field_150349_c && var1 != Blocks.field_150458_ak && var1 != Blocks.field_150346_d) {
         return false;
      } else {
         int tree_type = this.rand.nextInt(4);
         Block leaf_type = Blocks.field_150362_t;
         this.no_critters = true;
         if (this.rand.nextInt(2) == 1) {
            this.no_critters = false;
         }

         if (!world.field_72995_K) {
            world.func_147465_d(clickedX, clickedY, clickedZ, Blocks.field_150340_R, 0, 2);
         }

         for(int var3 = 0; var3 < 6; ++var3) {
            par2EntityPlayer.field_70170_p.func_72869_a("largesmoke", (double)((float)clickedX + 0.5F), (double)((float)(clickedY + 1) + 0.25F), (double)((float)clickedZ + 0.5F), (double)0.0F, (double)0.0F, (double)0.0F);
            par2EntityPlayer.field_70170_p.func_72869_a("largeexplode", (double)((float)clickedX + 0.5F), (double)((float)(clickedY + 1) + 0.25F), (double)((float)clickedZ + 0.5F), (double)0.0F, (double)0.0F, (double)0.0F);
            par2EntityPlayer.field_70170_p.func_72869_a("reddust", (double)((float)clickedX + 0.5F), (double)((float)(clickedY + 1) + 0.25F), (double)((float)clickedZ + 0.5F), (double)0.0F, (double)0.0F, (double)0.0F);
         }

         par2EntityPlayer.field_70170_p.func_72956_a(par2EntityPlayer, "random.explode", 2.8F, 1.5F);
         if (!world.field_72995_K) {
            int rand_treetype = this.rand.nextInt(100);
            if (rand_treetype >= 20) {
               if (rand_treetype >= 40) {
                  if (tree_type != 3 && this.rand.nextInt(10) == 1) {
                     leaf_type = OreSpawnMain.MyAppleLeaves;
                  }

                  this.MakeBigSquareTree(world, clickedX, clickedY, clickedZ, Blocks.field_150364_r, leaf_type, Blocks.field_150341_Y, tree_type, this.tree_radius, this.no_critters, (Chunk)null);
               } else {
                  this.MakeBigRoundTree(world, clickedX, clickedY, clickedZ, Blocks.field_150364_r, leaf_type, Blocks.field_150341_Y, tree_type, this.tree_radius, (Chunk)null);
               }
            } else if (rand_treetype == 1) {
               if (OreSpawnMain.GinormousEmeraldTreeEnable != 0) {
                  if (this.rand.nextInt(2) == 0) {
                     this.MakeBigSquareTree(world, clickedX, clickedY, clickedZ, Blocks.field_150340_R, Blocks.field_150475_bE, Blocks.field_150484_ah, -1, this.tree_radius, true, (Chunk)null);
                  } else {
                     this.MakeBigSquareTree(world, clickedX, clickedY, clickedZ, Blocks.field_150343_Z, OreSpawnMain.MyBlockRubyBlock, OreSpawnMain.MyBlockAmethystBlock, -1, this.tree_radius, true, (Chunk)null);
                  }
               } else {
                  this.MakeBigSquareTree(world, clickedX, clickedY, clickedZ, Blocks.field_150364_r, leaf_type, Blocks.field_150366_p, tree_type, this.tree_radius, this.no_critters, (Chunk)null);
               }
            } else {
               this.MakeBigCircularTree(world, clickedX, clickedY, clickedZ, Blocks.field_150364_r, leaf_type, Blocks.field_150341_Y, tree_type, this.tree_radius, this.no_critters, (Chunk)null);
            }
         }

         if (!par2EntityPlayer.field_71075_bZ.field_75098_d) {
            --par1ItemStack.field_77994_a;
         }

         return true;
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister iconRegister) {
      this.field_77791_bV = iconRegister.func_94245_a("OreSpawn:" + this.func_77658_a().substring(5));
   }
}
