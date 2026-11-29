package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.world.World;

public class InstantShelter extends Item {
   public InstantShelter(int i) {
      this.field_77777_bU = 16;
      this.func_77637_a(CreativeTabs.field_78028_d);
   }

   public boolean func_77648_a(ItemStack par1ItemStack, EntityPlayer Player, World world, int cposx, int cposy, int cposz, int par7, float par8, float par9, float par10) {
      int deltax = 0;
      int deltaz = 0;
      int bid = 0;
      int dirx = 0;
      int dirz = 0;
      int stuffdir = 0;
      int length = 3;
      int width = 3;
      int height = 3;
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
         int y = pposy - 1;
         if (cposx - pposx < 0) {
            deltax = -1;
            stuffdir = 3;
         }

         if (cposx - pposx > 0) {
            deltax = 1;
            stuffdir = 2;
         }

         if (cposz - pposz < 0) {
            deltaz = -1;
            stuffdir = 5;
         }

         if (cposz - pposz > 0) {
            deltaz = 1;
            stuffdir = 4;
         }

         if (deltax == 0 && deltaz == 0) {
            return false;
         } else if (deltax != 0 && deltaz != 0) {
            return false;
         } else {
            int x = pposx;
            int z = pposz;
            Player.field_70170_p.func_72956_a(Player, "random.explode", 1.0F, 1.5F);
            if (world.field_72995_K) {
               return true;
            } else {
               for(int i = -width; i <= width; ++i) {
                  for(int j = -length; j <= length; ++j) {
                     for(int k = 0; k <= height + 1; ++k) {
                        if (k == height + 1) {
                           world.func_147449_b(x + i, y + k, z + j, Blocks.field_150344_f);
                        } else if (k == 0) {
                           world.func_147449_b(x + i, y + k, z + j, Blocks.field_150347_e);
                        } else if (i != width && j != length && i != -width && j != -length) {
                           world.func_147449_b(x + i, y + k, z + j, Blocks.field_150350_a);
                        } else if (k == height) {
                           world.func_147449_b(x + i, y + k, z + j, Blocks.field_150359_w);
                        } else if ((k == 1 || k == 2) && i == deltax * width && j == deltaz * length) {
                           world.func_147449_b(x + i, y + k, z + j, Blocks.field_150350_a);
                        } else {
                           world.func_147449_b(x + i, y + k, z + j, Blocks.field_150344_f);
                        }
                     }
                  }
               }

               int var30 = 2;
               int k = 1;
               int j = length - 1;
               world.func_147449_b(x + var30 * deltax + j * deltaz, y + k, z + var30 * deltaz + j * deltax, Blocks.field_150460_al);
               world.func_72921_c(x + var30 * deltax + j * deltaz, y + k, z + var30 * deltaz + j * deltax, stuffdir, 3);
               var30 = 1;
               world.func_147449_b(x + var30 * deltax + j * deltaz, y + k, z + var30 * deltaz + j * deltax, Blocks.field_150462_ai);
               var30 = 0;
               world.func_147449_b(x + var30 * deltax + j * deltaz, y + k, z + var30 * deltaz + j * deltax, Blocks.field_150486_ae);
               world.func_72921_c(x + var30 * deltax + j * deltaz, y + k, z + var30 * deltaz + j * deltax, stuffdir, 3);
               TileEntityChest chest = (TileEntityChest)world.func_147438_o(x + var30 * deltax + j * deltaz, y + k, z + var30 * deltaz + j * deltax);
               if (chest != null) {
                  chest.func_70299_a(0, new ItemStack(Items.field_151111_aL));
                  chest.func_70299_a(1, new ItemStack(Items.field_151148_bJ));
                  chest.func_70299_a(2, new ItemStack(Items.field_151147_al, 8));
                  chest.func_70299_a(3, new ItemStack(Blocks.field_150478_aa, 32));
                  chest.func_70299_a(4, new ItemStack(Items.field_151044_h, 16));
                  chest.func_70299_a(5, new ItemStack(Items.field_151104_aV));
                  chest.func_70299_a(6, new ItemStack(Items.field_151104_aV));
                  chest.func_70299_a(7, new ItemStack(Items.field_151135_aq));
                  chest.func_70299_a(8, new ItemStack(Items.field_151035_b));
                  chest.func_70299_a(9, new ItemStack(Items.field_151040_l));
                  chest.func_70299_a(10, new ItemStack(Items.field_151036_c));
                  chest.func_70299_a(11, new ItemStack(Items.field_151133_ar));
                  chest.func_70299_a(12, new ItemStack(OreSpawnMain.MyOreSaltBlock, 4));
                  chest.func_70299_a(13, new ItemStack(Blocks.field_150486_ae));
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
