package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTorch;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class CreeperRepellent extends BlockTorch {
   public CreeperRepellent(int par1) {
      this.func_149647_a(CreativeTabs.field_78028_d);
   }

   @SideOnly(Side.CLIENT)
   public void func_149734_b(World par1World, int par2, int par3, int par4, Random par5Random) {
      int var6 = par1World.func_72805_g(par2, par3, par4);
      double var7 = (double)((float)par2 + 0.5F);
      double var9 = (double)((float)par3 + 0.7F);
      double var11 = (double)((float)par4 + 0.5F);
      double var13 = 0.413;
      double var15 = 0.271;
      if (var6 == 1) {
         par1World.func_72869_a("smoke", var7 - var15, var9 + var13, var11, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("flame", var7 - var15, var9 + var13, var11, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("reddust", var7 - var15, var9 + var13, var11, (double)0.0F, (double)0.0F, (double)0.0F);
      } else if (var6 == 2) {
         par1World.func_72869_a("smoke", var7 + var15, var9 + var13, var11, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("flame", var7 + var15, var9 + var13, var11, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("reddust", var7 + var15, var9 + var13, var11, (double)0.0F, (double)0.0F, (double)0.0F);
      } else if (var6 == 3) {
         par1World.func_72869_a("smoke", var7, var9 + var13, var11 - var15, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("flame", var7, var9 + var13, var11 - var15, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("reddust", var7, var9 + var13, var11 - var15, (double)0.0F, (double)0.0F, (double)0.0F);
      } else if (var6 == 4) {
         par1World.func_72869_a("smoke", var7, var9 + var13, var11 + var15, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("flame", var7, var9 + var13, var11 + var15, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("reddust", var7, var9 + var13, var11 + var15, (double)0.0F, (double)0.0F, (double)0.0F);
      } else {
         par1World.func_72869_a("smoke", var7, var9 + 0.21, var11, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("flame", var7, var9 + 0.21, var11, (double)0.0F, (double)0.0F, (double)0.0F);
         par1World.func_72869_a("reddust", var7, var9 + 0.21, var11, (double)0.0F, (double)0.0F, (double)0.0F);
      }

   }

   public int func_149738_a(World par1World) {
      return 10;
   }

   public void func_149674_a(World par1World, int par2, int par3, int par4, Random par5Random) {
      if (!par1World.field_72995_K) {
         this.findSomethingToRepell(par1World, par2, par3, par4);
         par1World.func_147464_a(par2, par3, par4, this, this.func_149738_a(par1World));
      }

   }

   public void func_149726_b(World world, int x, int y, int z) {
      world.func_147464_a(x, y, z, this, this.func_149738_a(world));
   }

   public void func_149695_a(World world, int x, int y, int z, Block blockId) {
      world.func_147464_a(x, y, z, this, this.func_149738_a(world));
   }

   public boolean func_149742_c(World par1World, int par2, int par3, int par4) {
      return super.func_149742_c(par1World, par2, par3, par4);
   }

   private void findSomethingToRepell(World par1World, int par2, int par3, int par4) {
      AxisAlignedBB bb = AxisAlignedBB.func_72330_a((double)par2 - (double)20.0F, (double)par3 - (double)10.0F, (double)par4 - (double)20.0F, (double)par2 + (double)20.0F, (double)par3 + (double)10.0F, (double)par4 + (double)20.0F);
      List var5 = par1World.func_72872_a(EntityLivingBase.class, bb);
      Iterator var2 = var5.iterator();
      EntityLivingBase var3 = null;

      while(var2.hasNext()) {
         var3 = (EntityLivingBase)var2.next();
         if (var3 != null && var3 instanceof EntityCreeper) {
            double d1 = var3.field_70165_t - (double)par2;
            double d2 = var3.field_70163_u - (double)par3;
            double d3 = var3.field_70161_v - (double)par4;
            double f = d1 * d1 + d2 * d2 + d3 * d3;
            f = Math.sqrt(f);
            f = (double)20.0F - f;
            if (f > (double)20.0F) {
               f = (double)20.0F;
            }

            if (f < (double)0.0F) {
               f = (double)0.0F;
            }

            f *= 0.4;
            double d = (double)((float)Math.atan2(var3.field_70165_t - (double)par2, var3.field_70161_v - (double)par4));
            var3.field_70159_w += f * Math.sin(d);
            var3.field_70179_y += f * Math.cos(d);
         }

         if (var3 != null && var3 instanceof EntityAnt) {
            double d1 = var3.field_70165_t - (double)par2;
            double d2 = var3.field_70163_u - (double)par3;
            double d3 = var3.field_70161_v - (double)par4;
            double f = d1 * d1 + d2 * d2 + d3 * d3;
            f = Math.sqrt(f);
            f = (double)20.0F - f;
            if (f > (double)20.0F) {
               f = (double)20.0F;
            }

            if (f < (double)0.0F) {
               f = (double)0.0F;
            }

            f *= 0.4;
            double d = (double)((float)Math.atan2(var3.field_70165_t - (double)par2, var3.field_70161_v - (double)par4));
            var3.field_70159_w += f * Math.sin(d);
            var3.field_70179_y += f * Math.cos(d);
         }

         if (var3 != null && var3 instanceof PurplePower) {
            PurplePower p = (PurplePower)var3;
            if (p.getPurpleType() == 10) {
               return;
            }

            double d1 = var3.field_70165_t - (double)par2;
            double d2 = var3.field_70163_u - (double)par3;
            double d3 = var3.field_70161_v - (double)par4;
            double f = d1 * d1 + d2 * d2 + d3 * d3;
            f = Math.sqrt(f);
            f = (double)20.0F - f;
            if (f > (double)20.0F) {
               f = (double)20.0F;
            }

            if (f < (double)0.0F) {
               f = (double)0.0F;
            }

            f *= 0.4;
            double d = (double)((float)Math.atan2(var3.field_70165_t - (double)par2, var3.field_70161_v - (double)par4));
            var3.field_70159_w += f * Math.sin(d);
            var3.field_70179_y += f * Math.cos(d);
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister iconRegister) {
      this.field_149761_L = iconRegister.func_94245_a("OreSpawn:" + this.func_149739_a().substring(5));
   }
}
