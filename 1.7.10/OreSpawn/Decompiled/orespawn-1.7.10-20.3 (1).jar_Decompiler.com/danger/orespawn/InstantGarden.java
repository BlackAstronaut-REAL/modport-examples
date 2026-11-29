package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class InstantGarden extends Item {
   public InstantGarden(int i) {
      this.field_77777_bU = 16;
      this.func_77637_a(CreativeTabs.field_78028_d);
   }

   public boolean func_77648_a(ItemStack par1ItemStack, EntityPlayer Player, World world, int cposx, int cposy, int cposz, int par7, float par8, float par9, float par10) {
      int deltax = 0;
      int deltaz = 0;
      int bid = 0;
      int dirx = 0;
      int dirz = 0;
      int height = 10;
      int width = 7;
      int length = 18;
      if (cposx < 0) {
         dirx = -1;
      }

      if (cposz < 0) {
         dirz = -1;
      }

      int pposx = (int)(Player.field_70165_t + 0.99 * (double)dirx);
      int pposy = (int)Player.field_70163_u;
      int pposz = (int)(Player.field_70161_v + 0.99 * (double)dirz);
      if (cposx - pposx != 0 && cposz - pposz != 0) {
         return false;
      } else {
         int x = cposx;
         int y = pposy;
         int z = cposz;
         if (cposx - pposx < 0) {
            deltax = -1;
         }

         if (cposx - pposx > 0) {
            deltax = 1;
         }

         if (cposz - pposz < 0) {
            deltaz = -1;
         }

         if (cposz - pposz > 0) {
            deltaz = 1;
         }

         if (deltax == 0 && deltaz == 0) {
            return false;
         } else if (deltax != 0 && deltaz != 0) {
            return false;
         } else {
            Player.field_70170_p.func_72956_a(Player, "random.explode", 1.0F, 1.5F);
            if (world.field_72995_K) {
               return true;
            } else {
               for(int i = 0; i < height; ++i) {
                  for(int k = 0; k < length; ++k) {
                     for(int j = -width; j <= width; ++j) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y + i, z + k * deltaz + j * deltax, Blocks.field_150350_a, 0, 2);
                        if (i == 0) {
                           world.func_147465_d(x + k * deltax + j * deltaz, y + i - 1, z + k * deltaz + j * deltax, Blocks.field_150349_c, 0, 2);
                        }
                     }
                  }
               }

               for(int k = 1; k < length - 1; ++k) {
                  int var28 = 0;

                  for(int j = -width; j <= width; ++j) {
                     if (var28 == 1) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, OreSpawnMain.MyRadishPlant, 0, 2);
                     }

                     if (var28 == 2) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, OreSpawnMain.MyLettucePlant1, 0, 2);
                     }

                     if (var28 == 3) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, Blocks.field_150459_bM, 0, 2);
                     }

                     if (var28 == 4) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150355_j, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 2, z + k * deltaz + j * deltax, Blocks.field_150347_e, 0, 2);
                     }

                     if (var28 == 5) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, Blocks.field_150469_bN, 0, 2);
                     }

                     if (var28 == 6) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, Blocks.field_150464_aj, 0, 2);
                     }

                     if (var28 == 7) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, OreSpawnMain.MyTomatoPlant1, 0, 2);
                     }

                     if (var28 == 8) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150355_j, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 2, z + k * deltaz + j * deltax, Blocks.field_150347_e, 0, 2);
                     }

                     if (var28 == 9) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, OreSpawnMain.MyCornPlant1, 0, 2);
                     }

                     if (var28 == 10) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, OreSpawnMain.MyStrawberryPlant, 0, 2);
                     }

                     if (var28 == 11) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 2, z + k * deltaz + j * deltax, Blocks.field_150347_e, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150354_m, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, Blocks.field_150436_aH, 0, 2);
                     }

                     if (var28 == 12) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150355_j, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 2, z + k * deltaz + j * deltax, Blocks.field_150347_e, 0, 2);
                     }

                     if (var28 == 13) {
                        world.func_147465_d(x + k * deltax + j * deltaz, y - 1, z + k * deltaz + j * deltax, Blocks.field_150458_ak, 0, 2);
                        world.func_147465_d(x + k * deltax + j * deltaz, y, z + k * deltaz + j * deltax, Blocks.field_150394_bc, 0, 2);
                     }

                     ++var28;
                  }
               }

               if (!Player.field_71075_bZ.field_75098_d) {
                  --par1ItemStack.field_77994_a;
               }

               return true;
            }
         }
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister iconRegister) {
      this.field_77791_bV = iconRegister.func_94245_a("OreSpawn:" + this.func_77658_a().substring(5));
   }
}
