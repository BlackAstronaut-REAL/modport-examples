package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGrass;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class AntBlock extends BlockGrass {
   @SideOnly(Side.CLIENT)
   private IIcon[] field_94364_a;

   protected AntBlock(int par1) {
      this.func_149675_a(true);
      this.func_149647_a(CreativeTabs.field_78030_b);
   }

   @SideOnly(Side.CLIENT)
   public IIcon func_149691_a(int par1, int par2) {
      if (this.field_94364_a == null) {
         return null;
      } else {
         return par1 == 1 ? this.field_94364_a[0] : (par1 == 0 ? this.field_94364_a[1] : this.field_94364_a[2]);
      }
   }

   @SideOnly(Side.CLIENT)
   public IIcon func_149673_e(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
      if (this.field_94364_a == null) {
         return null;
      } else if (par5 == 1) {
         return this.field_94364_a[0];
      } else {
         return par5 == 0 ? this.field_94364_a[1] : this.field_94364_a[2];
      }
   }

   public void func_149674_a(World par1World, int par2, int par3, int par4, Random par5Random) {
      int howmany = 0;
      if (!par1World.field_72995_K) {
         if (par1World.func_72896_J()) {
            return;
         }

         Block bid = par1World.func_147439_a(par2, par3 + 1, par4);
         if (bid == Blocks.field_150350_a) {
            howmany = OreSpawnMain.OreSpawnRand.nextInt(6) + 2;

            for(int i = 0; i < howmany; ++i) {
               if (this == OreSpawnMain.MyAntBlock) {
                  if (OreSpawnMain.BlackAntEnable != 0) {
                     spawnCreature(par1World, "Ant", (double)par2 + (double)0.5F, (double)par3 + 1.01, (double)par4 + (double)0.5F);
                  }
               } else if (this == OreSpawnMain.MyRedAntBlock) {
                  if (OreSpawnMain.RedAntEnable != 0) {
                     spawnCreature(par1World, "Red Ant", (double)par2 + (double)0.5F, (double)par3 + 1.01, (double)par4 + (double)0.5F);
                  }
               } else if (this == OreSpawnMain.MyUnstableAntBlock) {
                  if (OreSpawnMain.UnstableAntEnable != 0) {
                     spawnCreature(par1World, "Unstable Ant", (double)par2 + (double)0.5F, (double)par3 + 1.01, (double)par4 + (double)0.5F);
                  }
               } else if (this == OreSpawnMain.TermiteBlock) {
                  if (OreSpawnMain.TermiteEnable != 0) {
                     spawnCreature(par1World, "Termite", (double)par2 + (double)0.5F, (double)par3 + 1.01, (double)par4 + (double)0.5F);
                  }
               } else if (OreSpawnMain.RainbowAntEnable != 0) {
                  spawnCreature(par1World, "Rainbow Ant", (double)par2 + (double)0.5F, (double)par3 + 1.01, (double)par4 + (double)0.5F);
               }
            }
         }
      }

   }

   public Item func_149650_a(int par1, Random par2Random, int par3) {
      return Item.func_150898_a(this);
   }

   public static Entity spawnCreature(World par0World, String par1, double par2, double par4, double par6) {
      Entity var8 = null;
      var8 = EntityList.func_75620_a(par1, par0World);
      if (var8 != null) {
         var8.func_70012_b(par2, par4, par6, par0World.field_73012_v.nextFloat() * 360.0F, 0.0F);
         par0World.func_72838_d(var8);
         ((EntityLiving)var8).func_70642_aH();
      }

      return var8;
   }

   @SideOnly(Side.CLIENT)
   public int func_149635_D() {
      double var1 = (double)0.5F;
      double var3 = (double)1.0F;
      return ColorizerGrass.func_77480_a(var1, var3);
   }

   @SideOnly(Side.CLIENT)
   public int func_149741_i(int par1) {
      return this.func_149635_D();
   }

   @SideOnly(Side.CLIENT)
   public int func_149720_d(IBlockAccess p_149720_1_, int p_149720_2_, int p_149720_3_, int p_149720_4_) {
      int l = 0;
      int i1 = 0;
      int j1 = 0;

      for(int k1 = -1; k1 <= 1; ++k1) {
         for(int l1 = -1; l1 <= 1; ++l1) {
            int i2 = p_149720_1_.func_72807_a(p_149720_2_ + l1, p_149720_4_ + k1).func_150558_b(p_149720_2_ + l1, p_149720_3_, p_149720_4_ + k1);
            l += (i2 & 16711680) >> 16;
            i1 += (i2 & '\uff00') >> 8;
            j1 += i2 & 255;
         }
      }

      return (l / 9 & 255) << 16 | (i1 / 9 & 255) << 8 | j1 / 9 & 255;
   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister par1IIconRegister) {
      this.field_94364_a = new IIcon[3];
      this.field_94364_a[0] = par1IIconRegister.func_94245_a("OreSpawn:antnest_top");
      this.field_94364_a[1] = par1IIconRegister.func_94245_a("OreSpawn:antnest_bottom");
      this.field_94364_a[2] = par1IIconRegister.func_94245_a("OreSpawn:antnest_side");
   }
}
