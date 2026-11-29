package danger.orespawn;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class Trees {
   public static final WeightedRandomChestContent[] CrystalChestContentsList;

   private void WindTreeBranch(World world, int x, int y, int z, int length, int dirx, int dirz) {
      for(int i = 1; i <= length; ++i) {
         OreSpawnMain.setBlockFast(world, x + i * dirx, y, z + i * dirz, Blocks.field_150364_r, 0, 2);
         if (Blocks.field_150350_a == world.func_147439_a(x + i * dirx, y + 1, z + i * dirz)) {
            OreSpawnMain.setBlockFast(world, x + i * dirx, y + 1, z + i * dirz, Blocks.field_150362_t, 0, 2);
         }

         if (i < length / 3 && Blocks.field_150350_a == world.func_147439_a(x + i * dirx, y + 2, z + i * dirz)) {
            OreSpawnMain.setBlockFast(world, x + i * dirx, y + 2, z + i * dirz, Blocks.field_150362_t, 0, 2);
         }

         if (i > length / 3) {
            if (Blocks.field_150350_a == world.func_147439_a(x + i * dirx + dirz, y, z + i * dirz + dirx)) {
               OreSpawnMain.setBlockFast(world, x + i * dirx + dirz, y, z + i * dirz + dirx, Blocks.field_150362_t, 0, 2);
            }

            if (Blocks.field_150350_a == world.func_147439_a(x + i * dirx - dirz, y, z + i * dirz - dirx)) {
               OreSpawnMain.setBlockFast(world, x + i * dirx - dirz, y, z + i * dirz - dirx, Blocks.field_150362_t, 0, 2);
            }
         }
      }

      if (Blocks.field_150350_a == world.func_147439_a(x + (length + 1) * dirx, y, z + (length + 1) * dirz)) {
         OreSpawnMain.setBlockFast(world, x + (length + 1) * dirx, y, z + (length + 1) * dirz, Blocks.field_150362_t, 0, 2);
      }

      if (Blocks.field_150350_a == world.func_147439_a(x + (length + 2) * dirx, y, z + (length + 2) * dirz)) {
         OreSpawnMain.setBlockFast(world, x + (length + 2) * dirx, y, z + (length + 2) * dirz, Blocks.field_150362_t, 0, 2);
      }

   }

   public void WindTree(World world, int x, int y, int z, int dir) {
      if (dir >= 0 && dir <= 3) {
         int dirx = 1;
         int dirz = 0;
         if (dir == 1) {
            dirx = -1;
            dirz = 0;
         }

         if (dir == 2) {
            dirx = 0;
            dirz = 1;
         }

         if (dir == 3) {
            dirx = 0;
            dirz = -1;
         }

         Block bid = world.func_147439_a(x, y, z);
         if (bid == Blocks.field_150349_c || bid == Blocks.field_150346_d) {
            int height = world.field_73012_v.nextInt(8) + 40;
            int width = world.field_73012_v.nextInt(4) + 8;

            for(int j = 0; j < height; ++j) {
               OreSpawnMain.setBlockFast(world, x, j + y, z, Blocks.field_150364_r, 0, 2);
               if (j > height / 5) {
                  OreSpawnMain.setBlockFast(world, x + dirx, j + y, z + dirz, Blocks.field_150362_t, 0, 2);
                  if (j > height / 4 && j % 4 == 0) {
                     this.WindTreeBranch(world, x, j + y, z, height - j, dirx, dirz);
                  }
               }
            }

            OreSpawnMain.setBlockFast(world, x, y + height, z, Blocks.field_150362_t, 0, 2);
         }
      }
   }

   private void SkyTreeBranch(World world, int x, int y, int z, int length, int dirx, int dirz) {
      for(int i = 1; i < length; ++i) {
         OreSpawnMain.setBlockFast(world, x + i * dirx, y, z + i * dirz, OreSpawnMain.MySkyTreeLog, 0, 2);
         if (Blocks.field_150350_a == world.func_147439_a(x + i * dirx, y + 1, z + i * dirz)) {
            OreSpawnMain.setBlockFast(world, x + i * dirx, y + 1, z + i * dirz, Blocks.field_150362_t, 0, 2);
         }

         if (Blocks.field_150350_a == world.func_147439_a(x + i * dirx + dirz, y, z + i * dirz + dirx)) {
            OreSpawnMain.setBlockFast(world, x + i * dirx + dirz, y, z + i * dirz + dirx, Blocks.field_150362_t, 0, 2);
         }

         if (Blocks.field_150350_a == world.func_147439_a(x + i * dirx - dirz, y, z + i * dirz - dirx)) {
            OreSpawnMain.setBlockFast(world, x + i * dirx - dirz, y, z + i * dirz - dirx, Blocks.field_150362_t, 0, 2);
         }
      }

      if (Blocks.field_150350_a == world.func_147439_a(x + length * dirx, y, z + length * dirz)) {
         OreSpawnMain.setBlockFast(world, x + length * dirx, y, z + length * dirz, Blocks.field_150362_t, 0, 2);
      }

   }

   public void SkyTree(World world, int x, int y, int z) {
      Block bid = world.func_147439_a(x, y, z);
      if (bid == Blocks.field_150349_c || bid == Blocks.field_150346_d) {
         int height = world.field_73012_v.nextInt(15) + 190;
         if (height - y >= 20) {
            int width = world.field_73012_v.nextInt(10) + 25;

            for(int j = y; j <= height; ++j) {
               OreSpawnMain.setBlockFast(world, x, j, z, OreSpawnMain.MySkyTreeLog, 0, 2);
            }

            OreSpawnMain.setBlockFast(world, x, height + 1, z, Blocks.field_150362_t, 0, 2);
            this.SkyTreeBranch(world, x, height, z, width, 1, 0);
            this.SkyTreeBranch(world, x, height, z, width, -1, 0);
            this.SkyTreeBranch(world, x, height, z, width, 0, 1);
            this.SkyTreeBranch(world, x, height, z, width, 0, -1);
            height -= 5;
            height -= world.field_73012_v.nextInt(4);
            width /= 3;
            this.SkyTreeBranch(world, x, height, z, width, 1, 0);
            this.SkyTreeBranch(world, x, height, z, width, -1, 0);
            this.SkyTreeBranch(world, x, height, z, width, 0, 1);
            this.SkyTreeBranch(world, x, height, z, width, 0, -1);
         }
      }
   }

   public void DuplicatorTree(World world, int x, int y, int z) {
      Block bid = world.func_147439_a(x, y - 1, z);
      if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150458_ak) {
         bid = world.func_147439_a(x, y - 2, z);
         if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150458_ak) {
            bid = world.func_147439_a(x, y - 3, z);
            if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150458_ak) {
               return;
            }

            int var18 = y - 3;
         } else {
            int var17 = y - 2;
         }

      } else {
         int realy = y - 1;
         bid = world.func_147439_a(x, realy + 1, z);
         if (bid != OreSpawnMain.MyDT) {
            OreSpawnMain.setBlockFast(world, x, realy + 1, z, OreSpawnMain.MyDT, 0, 2);
         } else {
            bid = world.func_147439_a(x, realy + 2, z);
            if (bid != OreSpawnMain.MyDT) {
               OreSpawnMain.setBlockFast(world, x, realy + 2, z, OreSpawnMain.MyDT, 0, 2);
            } else {
               bid = world.func_147439_a(x, realy + 3, z);
               if (bid != OreSpawnMain.MyDT) {
                  OreSpawnMain.setBlockFast(world, x, realy + 3, z, OreSpawnMain.MyDT, 0, 2);
               } else {
                  bid = world.func_147439_a(x, realy + 4, z);
                  if (bid != OreSpawnMain.MyAppleLeaves) {
                     OreSpawnMain.setBlockFast(world, x, realy + 4, z, OreSpawnMain.MyAppleLeaves, 0, 2);
                  } else {
                     for(int i = -1; i <= 1; ++i) {
                        for(int j = -1; j <= 1; ++j) {
                           if (j != 0 || i != 0) {
                              bid = world.func_147439_a(x + i, realy + 3, z + j);
                              if (bid != OreSpawnMain.MyAppleLeaves) {
                                 OreSpawnMain.setBlockFast(world, x + i, realy + 3, z + j, OreSpawnMain.MyAppleLeaves, 0, 2);
                                 return;
                              }
                           }
                        }
                     }

                     Block bidm = Blocks.field_150350_a;

                     for(int tries = 0; tries < 20 && (bidm == Blocks.field_150350_a || bidm == OreSpawnMain.MyDT); ++tries) {
                        int var13 = world.field_73012_v.nextInt(5) - 2;
                        int j = world.field_73012_v.nextInt(5) - 2;
                        bidm = world.func_147439_a(x + var13, realy + 1, z + j);
                        int meta = world.func_72805_g(x + var13, realy + 1, z + j);
                        if (bidm != Blocks.field_150350_a && bidm != OreSpawnMain.MyDT) {
                           for(int k = 0; k < 20; ++k) {
                              var13 = world.field_73012_v.nextInt(5) - 2;
                              j = world.field_73012_v.nextInt(5) - 2;
                              bid = world.func_147439_a(x + var13, realy + 1, z + j);
                              if (bid == Blocks.field_150350_a) {
                                 world.func_147465_d(x + var13, realy + 1, z + j, bidm, meta, 2);
                                 return;
                              }
                           }
                        }
                     }

                  }
               }
            }
         }
      }
   }

   private void make_leaves(World world, int x, int y, int z) {
      for(int l1 = -3; l1 <= 3; ++l1) {
         for(int l2 = -3; l2 <= 3; ++l2) {
            for(int l3 = 0; l3 <= 2; ++l3) {
               Block bid = world.func_147439_a(x + l1, y + l3, z + l2);
               if (bid == Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, x + l1, y + l3, z + l2, OreSpawnMain.MyExperienceLeaves, 0, 2);
               }
            }
         }
      }

   }

   private void grow_small_branch(World world, int x, int y, int z, int xdir, int zdir, int xxdir, int zzdir) {
      int i2 = 0;
      int k2 = 0;
      int j2 = 0;
      int i = x;
      int j = y;
      int k = z;
      int grow = 4 + world.field_73012_v.nextInt(2);

      for(int n = 0; n < grow; ++n) {
         OreSpawnMain.setBlockFast(world, i, j, k, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i, j, k);
         ++j;
         i += xdir;
         k += zdir;
         i2 = i;
         k2 = k;
      }

      grow = 4 + world.field_73012_v.nextInt(3);

      for(int var22 = 0; var22 < grow; ++var22) {
         OreSpawnMain.setBlockFast(world, i, j, k, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i, j, k);
         i += xdir;
         k += zdir;
      }

      grow = 4 + world.field_73012_v.nextInt(3);

      for(int var23 = 0; var23 < grow; ++var23) {
         OreSpawnMain.setBlockFast(world, i2, j, k2, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i2, j, k2);
         i2 += xxdir;
         k2 += zzdir;
      }

      --j;
      j2 = j;
      grow = 3 + world.field_73012_v.nextInt(3);

      for(int var24 = 0; var24 < grow; ++var24) {
         OreSpawnMain.setBlockFast(world, i, j, k, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i, j, k);
         i += xdir;
         k += zdir;
         --j;
      }

      grow = 3 + world.field_73012_v.nextInt(3);

      for(int var25 = 0; var25 < grow; ++var25) {
         OreSpawnMain.setBlockFast(world, i2, j2, k2, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i2, j2, k2);
         i2 += xxdir;
         k2 += zzdir;
         --j2;
      }

   }

   private void grow_branch(World world, int x, int y, int z, int xdir, int zdir, int xxdir, int zzdir) {
      int i2 = 0;
      int k2 = 0;
      int j2 = 0;
      int i = x;
      int j = y;
      int k = z;
      int grow = 5 + world.field_73012_v.nextInt(4);

      for(int n = 0; n < grow; ++n) {
         OreSpawnMain.setBlockFast(world, i, j, k, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i, j, k);
         ++j;
         i += xdir;
         k += zdir;
         i2 = i;
         k2 = k;
      }

      grow = 6 + world.field_73012_v.nextInt(5);

      for(int var22 = 0; var22 < grow; ++var22) {
         OreSpawnMain.setBlockFast(world, i, j, k, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i, j, k);
         i += xdir;
         k += zdir;
      }

      grow = 6 + world.field_73012_v.nextInt(5);

      for(int var23 = 0; var23 < grow; ++var23) {
         OreSpawnMain.setBlockFast(world, i2, j, k2, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i2, j, k2);
         i2 += xxdir;
         k2 += zzdir;
      }

      --j;
      j2 = j;
      grow = 4 + world.field_73012_v.nextInt(4);

      for(int var24 = 0; var24 < grow; ++var24) {
         OreSpawnMain.setBlockFast(world, i, j, k, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i, j, k);
         i += xdir;
         k += zdir;
         --j;
      }

      grow = 4 + world.field_73012_v.nextInt(4);

      for(int var25 = 0; var25 < grow; ++var25) {
         OreSpawnMain.setBlockFast(world, i2, j2, k2, Blocks.field_150364_r, 0, 2);
         this.make_leaves(world, i2, j2, k2);
         i2 += xxdir;
         k2 += zzdir;
         --j2;
      }

   }

   public void ExperienceTree(World world, int x, int y, int z) {
      Block bid = world.func_147439_a(x, y, z);
      if (bid == Blocks.field_150349_c || bid == Blocks.field_150346_d || bid == Blocks.field_150458_ak) {
         for(int j = 1; j < 6; ++j) {
            for(int i = 0; i < 2; ++i) {
               for(int k = 0; k < 2; ++k) {
                  OreSpawnMain.setBlockFast(world, x + i, y + j, z + k, Blocks.field_150364_r, 0, 2);
               }
            }
         }

         this.grow_branch(world, x, y + 6, z, 0, 1, 1, 1);
         this.grow_branch(world, x + 1, y + 6, z, 1, 0, 1, -1);
         this.grow_branch(world, x, y + 6, z + 1, -1, 0, -1, 1);
         this.grow_branch(world, x + 1, y + 6, z + 1, 0, -1, -1, -1);

         for(int var12 = 7; var12 < 19; ++var12) {
            for(int i = 0; i < 2; ++i) {
               for(int k = 0; k < 2; ++k) {
                  OreSpawnMain.setBlockFast(world, x + i, y + var12, z + k, Blocks.field_150364_r, 0, 2);
               }
            }
         }

         this.grow_small_branch(world, x, y + 19, z, 0, 1, -1, 1);
         this.grow_small_branch(world, x + 1, y + 19, z, 1, 0, 1, 1);
         this.grow_small_branch(world, x, y + 19, z + 1, -1, 0, -1, -1);
         this.grow_small_branch(world, x + 1, y + 19, z + 1, 0, -1, 1, -1);
         int grow = 5 + world.field_73012_v.nextInt(6);

         for(int var13 = 19; var13 < 19 + grow; ++var13) {
            for(int i = 0; i < 2; ++i) {
               for(int k = 0; k < 2; ++k) {
                  OreSpawnMain.setBlockFast(world, x + i, y + var13, z + k, Blocks.field_150364_r, 0, 2);
                  this.make_leaves(world, x + i, y + var13, z + k);
               }
            }
         }

      }
   }

   public void SmallTree(World world, int x, int y, int z) {
      Block bid = world.func_147439_a(x, y - 1, z);
      if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150458_ak) {
         bid = world.func_147439_a(x, y - 2, z);
         if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150458_ak) {
            bid = world.func_147439_a(x, y - 3, z);
            if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150458_ak) {
               OreSpawnMain.setBlockFast(world, x, y, z, Blocks.field_150350_a, 0, 2);
               return;
            }

            int var14 = y - 3;
         } else {
            int var13 = y - 2;
         }

      } else {
         int realy = y - 1;
         bid = world.func_147439_a(x, realy + 1, z);
         if (bid == Blocks.field_150350_a) {
            OreSpawnMain.setBlockFast(world, x, realy + 1, z, OreSpawnMain.MySkyTreeLog, 0, 2);
         }

         if (world.field_73012_v.nextInt(2) == 1) {
            bid = world.func_147439_a(x, realy + 2, z);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x, realy + 2, z, OreSpawnMain.MySkyTreeLog, 0, 2);
            }

            if (world.field_73012_v.nextInt(2) == 1) {
               bid = world.func_147439_a(x, realy + 3, z);
               if (bid == Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, x, realy + 3, z, OreSpawnMain.MySkyTreeLog, 0, 2);
               }
            } else {
               --realy;
            }
         } else {
            realy -= 2;
         }

         bid = world.func_147439_a(x, realy + 4, z);
         if (bid == Blocks.field_150350_a) {
            OreSpawnMain.setBlockFast(world, x, realy + 4, z, OreSpawnMain.MyAppleLeaves, 0, 2);
         }

         for(int i = -1; i <= 1; ++i) {
            for(int j = -1; j <= 1; ++j) {
               bid = world.func_147439_a(x + i, realy + 3, z + j);
               if (bid == Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, x + i, realy + 3, z + j, OreSpawnMain.MyAppleLeaves, 0, 2);
               }
            }
         }

      }
   }

   public void makeScragglyBranch(World world, int x, int y, int z, int len, int biasx, int biasz) {
      for(int k = 0; k < len; ++k) {
         int ix = world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2) + biasx;
         int iz = world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2) + biasz;
         if (ix > 1) {
            ix = 1;
         }

         if (ix < -1) {
            ix = -1;
         }

         if (iz > 1) {
            iz = 1;
         }

         if (iz < -1) {
            iz = -1;
         }

         int iy = world.field_73012_v.nextInt(3) > 0 ? 1 : 0;
         x += ix;
         z += iz;
         y += iy;
         Block bid = world.func_147439_a(x, y, z);
         if (bid != Blocks.field_150350_a && bid != Blocks.field_150364_r && bid != OreSpawnMain.MyAppleLeaves) {
            return;
         }

         OreSpawnMain.setBlockFast(world, x, y, z, Blocks.field_150364_r, 0, 2);

         for(int m = -1; m < 2; ++m) {
            for(int n = -1; n < 2; ++n) {
               if (world.field_73012_v.nextInt(2) == 1) {
                  bid = world.func_147439_a(x + m, y, z + n);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyAppleLeaves, 0, 2);
                  }
               }
            }
         }

         if (world.field_73012_v.nextInt(2) == 1) {
            bid = world.func_147439_a(x, y + 1, z);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x, y + 1, z, OreSpawnMain.MyAppleLeaves, 0, 2);
            }
         }
      }

   }

   public void ScragglyTreeWithBranches(World world, int x, int y, int z) {
      int i = 1 + world.field_73012_v.nextInt(3);
      int j = i + world.field_73012_v.nextInt(12);

      for(int k = 0; k < i; ++k) {
         Block bid = world.func_147439_a(x, y + k, z);
         if (k >= 1 && bid != Blocks.field_150350_a && bid != Blocks.field_150364_r && bid != OreSpawnMain.MyAppleLeaves) {
            return;
         }

         OreSpawnMain.setBlockFast(world, x, y + k, z, Blocks.field_150364_r, 0, 2);
      }

      y += i - 1;

      for(int var15 = i; var15 < j; ++var15) {
         int ix = world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2);
         int iz = world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2);
         int iy = world.field_73012_v.nextInt(4) > 0 ? 1 : 0;
         x += ix;
         z += iz;
         y += iy;
         Block bid = world.func_147439_a(x, y, z);
         if (bid != Blocks.field_150350_a && bid != Blocks.field_150364_r && bid != OreSpawnMain.MyAppleLeaves) {
            break;
         }

         OreSpawnMain.setBlockFast(world, x, y, z, Blocks.field_150364_r, 0, 2);
         if (world.field_73012_v.nextInt(4) == 1) {
            this.makeScragglyBranch(world, x, y, z, world.field_73012_v.nextInt(1 + j - var15), world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2), world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2));
         }

         for(int m = -1; m < 2; ++m) {
            for(int n = -1; n < 2; ++n) {
               if (world.field_73012_v.nextInt(2) == 1) {
                  bid = world.func_147439_a(x + m, y, z + n);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyAppleLeaves, 0, 2);
                  }
               }
            }
         }

         if (world.field_73012_v.nextInt(2) == 1) {
            bid = world.func_147439_a(x, y + 1, z);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x, y + 1, z, OreSpawnMain.MyAppleLeaves, 0, 2);
            }
         }
      }

   }

   public void FairyTree(World world, int x, int y, int z) {
      for(int j = 1; j < 6; ++j) {
         for(int i = 0; i < 2; ++i) {
            for(int k = 0; k < 2; ++k) {
               OreSpawnMain.setBlockFast(world, x + i, y + j, z + k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
            }
         }
      }

      this.grow_crystal_branch(world, x, y + 5, z, 0, 1, 1, 1, -1);
      this.grow_crystal_branch(world, x + 1, y + 5, z, 1, 0, 1, -1, -1);
      this.grow_crystal_branch(world, x, y + 5, z + 1, -1, 0, -1, 1, -1);
      this.grow_crystal_branch(world, x + 1, y + 5, z + 1, 0, -1, -1, -1, -1);
      this.grow_crystal_branch(world, x, y + 6, z, 0, 1, -1, 1, -1);
      this.grow_crystal_branch(world, x + 1, y + 6, z, 1, 0, 1, 1, -1);
      this.grow_crystal_branch(world, x, y + 6, z + 1, -1, 0, -1, -1, -1);
      this.grow_crystal_branch(world, x + 1, y + 6, z + 1, 0, -1, 1, -1, -1);
      int grow = 5 + world.field_73012_v.nextInt(5);

      for(int var13 = 6; var13 < 6 + grow; ++var13) {
         for(int i = 0; i < 2; ++i) {
            for(int k = 0; k < 2; ++k) {
               OreSpawnMain.setBlockFast(world, x + i, y + var13, z + k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
               this.make_crystal_leaves(world, x + i, y + var13, z + k);
            }
         }
      }

      world.func_147465_d(x - 1, y + 1, z, Blocks.field_150474_ac, 0, 2);
      TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)world.func_147438_o(x - 1, y + 1, z);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Fairy");
      }

      world.func_147465_d(x + 2, y + 1, z, Blocks.field_150486_ae, 0, 2);
      TileEntityChest chest = (TileEntityChest)world.func_147438_o(x + 2, y + 1, z);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, CrystalChestContentsList, chest, 1 + world.field_73012_v.nextInt(5));
      }

   }

   private void make_crystal_leaves(World world, int x, int y, int z) {
      for(int l1 = -2; l1 <= 2; ++l1) {
         for(int l2 = -2; l2 <= 2; ++l2) {
            for(int l3 = 0; l3 <= 1; ++l3) {
               Block bid = world.func_147439_a(x + l1, y + l3, z + l2);
               if (bid == Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, x + l1, y + l3, z + l2, OreSpawnMain.MyCrystalLeaves3, 0, 2);
               }
            }
         }
      }

   }

   private void make_crystal_castle_leaves(World world, int x, int y, int z) {
      for(int l1 = -1; l1 <= 1; ++l1) {
         for(int l2 = -1; l2 <= 1; ++l2) {
            for(int l3 = 0; l3 <= 1; ++l3) {
               Block bid = world.func_147439_a(x + l1, y + l3, z + l2);
               if (bid == Blocks.field_150350_a) {
                  if (l3 != 0) {
                     OreSpawnMain.setBlockFast(world, x + l1, y + l3, z + l2, OreSpawnMain.MyCrystalLeaves3, 0, 2);
                  } else {
                     OreSpawnMain.setBlockFast(world, x + l1, y + l3, z + l2, OreSpawnMain.MyCrystalLeaves2, 0, 2);
                  }
               }
            }
         }
      }

   }

   private void grow_crystal_branch(World world, int x, int y, int z, int xdir, int zdir, int xxdir, int zzdir, int ydir) {
      int i2 = 0;
      int k2 = 0;
      int j2 = 0;
      int i = x;
      int j = y;
      int k = z;
      int grow = 4 + world.field_73012_v.nextInt(4);
      if (OreSpawnMain.LessLag == 1) {
         --grow;
      }

      if (OreSpawnMain.LessLag == 2) {
         grow -= 2;
      }

      for(int n = 0; n < grow; ++n) {
         OreSpawnMain.setBlockFast(world, i, j, k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         this.make_crystal_leaves(world, i, j, k);
         ++j;
         i += xdir;
         k += zdir;
         i2 = i;
         k2 = k;
      }

      grow = 5 + world.field_73012_v.nextInt(5);
      if (OreSpawnMain.LessLag == 1) {
         --grow;
      }

      if (OreSpawnMain.LessLag == 2) {
         grow -= 2;
      }

      for(int var20 = 0; var20 < grow; ++var20) {
         OreSpawnMain.setBlockFast(world, i, j, k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         this.make_crystal_leaves(world, i, j, k);
         i += xdir;
         k += zdir;
      }

      grow = 5 + world.field_73012_v.nextInt(5);
      if (OreSpawnMain.LessLag == 1) {
         --grow;
      }

      if (OreSpawnMain.LessLag == 2) {
         grow -= 2;
      }

      for(int var21 = 0; var21 < grow; ++var21) {
         OreSpawnMain.setBlockFast(world, i2, j, k2, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         this.make_crystal_leaves(world, i2, j, k2);
         i2 += xxdir;
         k2 += zzdir;
      }

      --j;
      j2 = j;
      grow = 4 + world.field_73012_v.nextInt(4);
      if (OreSpawnMain.LessLag == 1) {
         --grow;
      }

      if (OreSpawnMain.LessLag == 2) {
         grow -= 2;
      }

      for(int var22 = 0; var22 < grow; ++var22) {
         OreSpawnMain.setBlockFast(world, i, j, k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         this.make_crystal_leaves(world, i, j, k);
         i += xdir;
         k += zdir;
         j += ydir;
      }

      grow = 4 + world.field_73012_v.nextInt(4);
      if (OreSpawnMain.LessLag == 1) {
         --grow;
      }

      if (OreSpawnMain.LessLag == 2) {
         grow -= 2;
      }

      for(int var23 = 0; var23 < grow; ++var23) {
         OreSpawnMain.setBlockFast(world, i2, j2, k2, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         this.make_crystal_leaves(world, i2, j2, k2);
         i2 += xxdir;
         k2 += zzdir;
         j2 += ydir;
      }

   }

   public void addSomething(World world, int x, int y, int z) {
      int i = world.field_73012_v.nextInt(3);
      if (i == 1) {
         world.func_147465_d(x, y + 1, z, Blocks.field_150474_ac, 0, 2);
         TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)world.func_147438_o(x, y + 1, z);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Fairy");
         }
      }

      if (i == 2) {
         world.func_147465_d(x, y + 1, z, Blocks.field_150486_ae, 0, 2);
         TileEntityChest chest = (TileEntityChest)world.func_147438_o(x, y + 1, z);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, CrystalChestContentsList, chest, 1 + world.field_73012_v.nextInt(5));
         }
      }

   }

   public void FairyCastleTree(World world, int x, int y, int z) {
      int nc = 6;
      if (OreSpawnMain.LessLag == 1) {
         --nc;
      }

      if (OreSpawnMain.LessLag == 2) {
         nc -= 2;
      }

      int j = 3 + world.field_73012_v.nextInt(3);
      int spread = 0;

      for(int iter = 0; iter < nc; ++iter) {
         int grow = 4 + world.field_73012_v.nextInt(3);
         int width = 1 + world.field_73012_v.nextInt(3);
         int randy = world.field_73012_v.nextInt(3) - 1;

         for(int i = -width; i <= width; ++i) {
            for(int k = -width; k <= width; ++k) {
               OreSpawnMain.setBlockFast(world, x + i + spread, y + j + randy, z + k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
               if (i == -width || i == width || k == -width || k == width) {
                  this.make_crystal_castle_leaves(world, x + i + spread, y + j + randy, z + k);
               }

               if (iter != 0 && i == 0 && k == 0) {
                  this.addSomething(world, x + i + spread, y + j + randy, z + k);
               }

               if (i == -width && (k == -width || k == width)) {
                  OreSpawnMain.setBlockFast(world, x + i + spread, y + j + randy + 1, z + k, OreSpawnMain.CrystalTorch, 0, 2);
               }

               if (i == width && (k == -width || k == width)) {
                  OreSpawnMain.setBlockFast(world, x + i + spread, y + j + randy + 1, z + k, OreSpawnMain.CrystalTorch, 0, 2);
               }
            }
         }

         if (iter != 0) {
            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var14 = -width; var14 <= width; ++var14) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var14 - spread, y + j + randy, z + k, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var14 == -width || var14 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var14 - spread, y + j + randy, z + k);
                  }

                  if (var14 == 0 && k == 0) {
                     this.addSomething(world, x + var14 - spread, y + j + randy, z + k);
                  }

                  if (var14 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var14 - spread, y + j + randy + 1, z + k, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var14 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var14 - spread, y + j + randy + 1, z + k, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }

            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var15 = -width; var15 <= width; ++var15) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var15, y + j + randy, z + k + spread, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var15 == -width || var15 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var15, y + j + randy, z + k + spread);
                  }

                  if (var15 == 0 && k == 0) {
                     this.addSomething(world, x + var15, y + j + randy, z + k + spread);
                  }

                  if (var15 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var15, y + j + randy + 1, z + k + spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var15 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var15, y + j + randy + 1, z + k + spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }

            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var16 = -width; var16 <= width; ++var16) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var16, y + j + randy, z + k - spread, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var16 == -width || var16 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var16, y + j + randy, z + k - spread);
                  }

                  if (var16 == 0 && k == 0) {
                     this.addSomething(world, x + var16, y + j + randy, z + k - spread);
                  }

                  if (var16 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var16, y + j + randy + 1, z + k - spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var16 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var16, y + j + randy + 1, z + k - spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }
         }

         if (iter >= 2) {
            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var17 = -width; var17 <= width; ++var17) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var17 + spread, y + j + randy, z + k + spread, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var17 == -width || var17 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var17 + spread, y + j + randy, z + k + spread);
                  }

                  if (var17 == 0 && k == 0) {
                     this.addSomething(world, x + var17 + spread, y + j + randy, z + k + spread);
                  }

                  if (var17 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var17 + spread, y + j + randy + 1, z + k + spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var17 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var17 + spread, y + j + randy + 1, z + k + spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }

            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var18 = -width; var18 <= width; ++var18) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var18 - spread, y + j + randy, z + k - spread, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var18 == -width || var18 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var18 - spread, y + j + randy, z + k - spread);
                  }

                  if (var18 == 0 && k == 0) {
                     this.addSomething(world, x + var18 - spread, y + j + randy, z + k - spread);
                  }

                  if (var18 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var18 - spread, y + j + randy + 1, z + k - spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var18 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var18 - spread, y + j + randy + 1, z + k - spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }

            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var19 = -width; var19 <= width; ++var19) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var19 - spread, y + j + randy, z + k + spread, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var19 == -width || var19 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var19 - spread, y + j + randy, z + k + spread);
                  }

                  if (var19 == 0 && k == 0) {
                     this.addSomething(world, x + var19 - spread, y + j + randy, z + k + spread);
                  }

                  if (var19 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var19 - spread, y + j + randy + 1, z + k + spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var19 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var19 - spread, y + j + randy + 1, z + k + spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }

            width = 1 + world.field_73012_v.nextInt(3 + iter);
            randy = world.field_73012_v.nextInt(3) - 1;

            for(int var20 = -width; var20 <= width; ++var20) {
               for(int k = -width; k <= width; ++k) {
                  OreSpawnMain.setBlockFast(world, x + var20 + spread, y + j + randy, z + k - spread, OreSpawnMain.MyCrystalTreeLog, 0, 2);
                  if (var20 == -width || var20 == width || k == -width || k == width) {
                     this.make_crystal_castle_leaves(world, x + var20 + spread, y + j + randy, z + k - spread);
                  }

                  if (var20 == 0 && k == 0) {
                     this.addSomething(world, x + var20 + spread, y + j + randy, z + k - spread);
                  }

                  if (var20 == -width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var20 + spread, y + j + randy + 1, z + k - spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }

                  if (var20 == width && (k == -width || k == width)) {
                     OreSpawnMain.setBlockFast(world, x + var20 + spread, y + j + randy + 1, z + k - spread, OreSpawnMain.CrystalTorch, 0, 2);
                  }
               }
            }
         }

         j += grow;
         if (iter == 0) {
            spread = 3;
         }

         spread += grow;
      }

   }

   static {
      CrystalChestContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalTermiteBlock), 0, 1, 5, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalFlowerRedBlock), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalFlowerBlueBlock), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalFlowerGreenBlock), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalFlowerYellowBlock), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalPlanksBlock), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalWorkbenchBlock), 0, 1, 1, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalFurnaceBlock), 0, 1, 1, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyTigersEyeBlock), 0, 1, 10, 5), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalStone), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalRat), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalFairy), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalCoal), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalGrass), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalCrystal), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalTorch), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyCrystalLeaves), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyCrystalLeaves2), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyCrystalLeaves3), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyCrystalTreeLog), 0, 1, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.TigersEye), 0, 1, 10, 5), new WeightedRandomChestContent(OreSpawnMain.MyCrystalWoodSword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalWoodAxe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalWoodShovel, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalWoodPickaxe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalWoodHoe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalPinkSword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalPinkAxe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalPinkShovel, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalPinkPickaxe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalPinkHoe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyeSword, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyeAxe, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyeShovel, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyePickaxe, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyeHoe, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyCrystalStoneSword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalStoneAxe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalStoneShovel, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalStonePickaxe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalStoneHoe, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyeIngot, 0, 1, 5, 5), new WeightedRandomChestContent(OreSpawnMain.MyCrystalPinkIngot, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.MyCrystalApple, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.MyPeacockFeather, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.MyPeacock, 0, 1, 10, 20), new WeightedRandomChestContent(OreSpawnMain.MyRawPeacock, 0, 1, 10, 20), new WeightedRandomChestContent(OreSpawnMain.MyRice, 0, 1, 10, 20), new WeightedRandomChestContent(OreSpawnMain.MyQuinoa, 0, 1, 10, 20), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeHelmet, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBody, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.TigersEyeLegs, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBoots, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.PeacockFeatherHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.PeacockFeatherBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.PeacockFeatherLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.PeacockFeatherBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.RotatorEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.VortexEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.PeacockEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.DungeonBeastEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.FairyEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.RatEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.FlounderEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.WhaleEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.IrukandjiEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.SkateEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.UrchinEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.GhostEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.GhostSkellyEgg, 0, 1, 5, 10), new WeightedRandomChestContent(OreSpawnMain.MySkateBow, 0, 1, 1, 2), new WeightedRandomChestContent(OreSpawnMain.MyIrukandjiArrow, 0, 5, 10, 2), new WeightedRandomChestContent(OreSpawnMain.MyIrukandji, 0, 2, 8, 5), new WeightedRandomChestContent(OreSpawnMain.MyUltimateBow, 0, 1, 1, 2), new WeightedRandomChestContent(OreSpawnMain.MyUltimateSword, 0, 1, 1, 2), new WeightedRandomChestContent(Items.field_151042_j, 0, 1, 4, 10), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150364_r), 0, 1, 4, 10), new WeightedRandomChestContent(Items.field_151153_ao, 0, 1, 5, 2)};
   }
}
