package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockReed;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class BlockCrystalPlant extends BlockReed {
   protected BlockCrystalPlant(int par1) {
      float var3 = 0.375F;
      this.func_149676_a(0.5F - var3, 0.0F, 0.5F - var3, 0.5F + var3, 1.0F, 0.5F + var3);
      this.func_149675_a(true);
      this.func_149647_a(CreativeTabs.field_78031_c);
   }

   public boolean func_149742_c(World par1World, int par2, int par3, int par4) {
      Block bid = par1World.func_147439_a(par2, par3 - 1, par4);
      if (bid == Blocks.field_150350_a) {
         return false;
      } else {
         return bid == Blocks.field_150349_c || bid == Blocks.field_150346_d || bid == Blocks.field_150458_ak || bid == OreSpawnMain.CrystalGrass;
      }
   }

   public void func_149734_b(World par1World, int par2, int par3, int par4, Random par5Random) {
      if (par1World.field_73012_v.nextInt(30) == 1) {
         for(int j1 = 0; j1 < 10; ++j1) {
            par1World.func_72869_a("happyVillager", (double)((float)par2 + par1World.field_73012_v.nextFloat()), (double)par3 + (double)par1World.field_73012_v.nextFloat(), (double)((float)par4 + par1World.field_73012_v.nextFloat()), (double)0.0F, (double)0.0F, (double)0.0F);
         }

      }
   }

   public void func_149674_a(World par1World, int par2, int par3, int par4, Random par5Random) {
      if (!par1World.field_72995_K) {
         if (par1World.field_73012_v.nextInt(5) == 1) {
            par1World.func_147465_d(par2, par3, par4, Blocks.field_150350_a, 0, 2);
            if (this == OreSpawnMain.MyCrystalPlant) {
               this.TallCrystalTree(par1World, par2, par3, par4);
            }

            if (this == OreSpawnMain.MyCrystalPlant2) {
               this.ScragglyCrystalTreeWithBranches(par1World, par2, par3, par4);
            }

            if (this == OreSpawnMain.MyCrystalPlant3) {
               this.TallCrystalTreeBlue(par1World, par2, par3, par4);
            }

         }
      }
   }

   public Item func_149650_a(int par1, Random par2Random, int par3) {
      if (this == OreSpawnMain.MyCrystalPlant) {
         return Item.func_150898_a(OreSpawnMain.MyCrystalPlant);
      } else {
         if (this == OreSpawnMain.MyCrystalPlant2) {
            Item.func_150898_a(OreSpawnMain.MyCrystalPlant2);
         }

         return Item.func_150898_a(OreSpawnMain.MyCrystalPlant3);
      }
   }

   public int func_149745_a(Random par1Random) {
      return 1;
   }

   public int idPicked(World par1World, int par2, int par3, int par4) {
      return 0;
   }

   protected int getSeedItem() {
      return 0;
   }

   protected int getCropItem() {
      return 0;
   }

   public void TallCrystalTree(World world, int x, int y, int z) {
      int i = 10 + world.field_73012_v.nextInt(12);
      int j = i + world.field_73012_v.nextInt(18);

      for(int k = 0; k < i; ++k) {
         Block bid = world.func_147439_a(x, y + k, z);
         if (k >= 1 && bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves) {
            return;
         }

         OreSpawnMain.setBlockFast(world, x, y + k, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);
      }

      y += i - 1;

      for(int var14 = i; var14 < j; ++var14) {
         ++y;
         Block bid = world.func_147439_a(x, y, z);
         if (bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves) {
            break;
         }

         OreSpawnMain.setBlockFast(world, x, y, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         if (var14 % 4 == 0) {
            for(int m = -1; m < 2; ++m) {
               for(int n = -1; n < 2; ++n) {
                  if (world.field_73012_v.nextInt(2) == 1) {
                     bid = world.func_147439_a(x + m, y, z + n);
                     if (bid == Blocks.field_150350_a) {
                        OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyCrystalLeaves, 0, 2);
                     }
                  }
               }
            }
         }
      }

      ++y;

      for(int m = -1; m < 2; ++m) {
         for(int n = -1; n < 2; ++n) {
            if (world.field_73012_v.nextInt(2) == 1) {
               Block bid = world.func_147439_a(x + m, y, z + n);
               if (bid == Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyCrystalTreeLog, 0, 2);
               }
            }
         }
      }

      for(int var16 = -3; var16 < 4; ++var16) {
         for(int n = -3; n < 4; ++n) {
            Block bid = world.func_147439_a(x + var16, y, z + n);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x + var16, y, z + n, OreSpawnMain.MyCrystalLeaves, 0, 2);
            }
         }
      }

      ++y;

      for(int var17 = -1; var17 < 2; ++var17) {
         for(int n = -1; n < 2; ++n) {
            Block bid = world.func_147439_a(x + var17, y, z + n);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x + var17, y, z + n, OreSpawnMain.MyCrystalLeaves, 0, 2);
            }
         }
      }

   }

   public void makeScragglyCrystalBranch(World world, int x, int y, int z, int len, int biasx, int biasz) {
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
         if (bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves2) {
            return;
         }

         OreSpawnMain.setBlockFast(world, x, y, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);

         for(int m = -1; m < 2; ++m) {
            for(int n = -1; n < 2; ++n) {
               if (world.field_73012_v.nextInt(2) == 1) {
                  bid = world.func_147439_a(x + m, y, z + n);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyCrystalLeaves2, 0, 2);
                  }
               }
            }
         }

         if (world.field_73012_v.nextInt(2) == 1) {
            bid = world.func_147439_a(x, y + 1, z);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x, y + 1, z, OreSpawnMain.MyCrystalLeaves2, 0, 2);
            }
         }
      }

   }

   public void ScragglyCrystalTreeWithBranches(World world, int x, int y, int z) {
      int i = 1 + world.field_73012_v.nextInt(2);
      int j = i + world.field_73012_v.nextInt(8);

      for(int k = 0; k < i; ++k) {
         Block bid = world.func_147439_a(x, y + k, z);
         if (k >= 1 && bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves2) {
            return;
         }

         OreSpawnMain.setBlockFast(world, x, y + k, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);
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
         if (bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves2) {
            break;
         }

         OreSpawnMain.setBlockFast(world, x, y, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         if (world.field_73012_v.nextInt(4) == 1) {
            this.makeScragglyCrystalBranch(world, x, y, z, world.field_73012_v.nextInt(1 + j - var15), world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2), world.field_73012_v.nextInt(2) - world.field_73012_v.nextInt(2));
         }

         for(int m = -1; m < 2; ++m) {
            for(int n = -1; n < 2; ++n) {
               if (world.field_73012_v.nextInt(2) == 1) {
                  bid = world.func_147439_a(x + m, y, z + n);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyCrystalLeaves2, 0, 2);
                  }
               }
            }
         }

         if (world.field_73012_v.nextInt(2) == 1) {
            bid = world.func_147439_a(x, y + 1, z);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x, y + 1, z, OreSpawnMain.MyCrystalLeaves2, 0, 2);
            }
         }
      }

   }

   public void TallCrystalTreeBlue(World world, int x, int y, int z) {
      int i = 5 + world.field_73012_v.nextInt(6);
      int j = 2 + i + world.field_73012_v.nextInt(12);

      for(int k = 0; k < i; ++k) {
         Block bid = world.func_147439_a(x, y + k, z);
         if (k >= 1 && bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves3) {
            return;
         }

         OreSpawnMain.setBlockFast(world, x, y + k, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);
      }

      y += i - 1;

      for(int var14 = i; var14 < j; ++var14) {
         ++y;
         Block bid = world.func_147439_a(x, y, z);
         if (bid != Blocks.field_150350_a && bid != OreSpawnMain.MyCrystalTreeLog && bid != OreSpawnMain.MyCrystalLeaves3) {
            break;
         }

         OreSpawnMain.setBlockFast(world, x, y, z, OreSpawnMain.MyCrystalTreeLog, 0, 2);
         if (var14 % 3 == 0) {
            for(int m = -1; m < 2; ++m) {
               for(int n = -1; n < 2; ++n) {
                  if (world.field_73012_v.nextInt(2) == 1) {
                     bid = world.func_147439_a(x + m, y, z + n);
                     if (bid == Blocks.field_150350_a) {
                        OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyCrystalLeaves3, 0, 2);
                     }
                  }
               }
            }
         }
      }

      ++y;

      for(int m = -1; m < 2; ++m) {
         for(int n = -1; n < 2; ++n) {
            if (world.field_73012_v.nextInt(2) == 1) {
               Block bid = world.func_147439_a(x + m, y, z + n);
               if (bid == Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, x + m, y, z + n, OreSpawnMain.MyCrystalTreeLog, 0, 2);
               }
            }
         }
      }

      for(int var16 = -3; var16 < 4; ++var16) {
         for(int n = -3; n < 4; ++n) {
            Block bid = world.func_147439_a(x + var16, y, z + n);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x + var16, y, z + n, OreSpawnMain.MyCrystalLeaves3, 0, 2);
            }
         }
      }

      ++y;

      for(int var17 = -1; var17 < 2; ++var17) {
         for(int n = -1; n < 2; ++n) {
            Block bid = world.func_147439_a(x + var17, y, z + n);
            if (bid == Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, x + var17, y, z + n, OreSpawnMain.MyCrystalLeaves3, 0, 2);
            }
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister iconRegister) {
      this.field_149761_L = iconRegister.func_94245_a("OreSpawn:" + this.func_149739_a().substring(5));
   }
}
