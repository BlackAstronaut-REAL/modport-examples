package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class OreBasicStone extends Block {
   public OreBasicStone(int par1, float f1, float f2) {
      super(Material.field_151576_e);
      this.func_149711_c(f1);
      this.func_149752_b(f2);
      this.func_149647_a(CreativeTabs.field_78030_b);
      this.func_149675_a(false);
   }

   public void func_149664_b(World par1World, int par2, int par3, int par4, int par5) {
      if (!par1World.field_72995_K && this == OreSpawnMain.CrystalRat) {
         int num = 1 + par1World.field_73012_v.nextInt(10);

         for(int i = 0; i < num; ++i) {
            spawnCreature(par1World, 0, "Rat", (double)par2 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2, (double)par3 + 0.01, (double)par4 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2);
         }
      }

      if (!par1World.field_72995_K && this == OreSpawnMain.CrystalFairy) {
         int num = 1 + par1World.field_73012_v.nextInt(6);

         for(int i = 0; i < num; ++i) {
            spawnCreature(par1World, 0, "Fairy", (double)par2 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2, (double)par3 + 0.01, (double)par4 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2);
         }
      }

      if (!par1World.field_72995_K && this == OreSpawnMain.RedAntTroll) {
         int num = 15 + par1World.field_73012_v.nextInt(6);

         for(int i = 0; i < num; ++i) {
            spawnCreature(par1World, 0, "Red Ant", (double)par2 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2, (double)par3 + 0.01, (double)par4 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2);
         }
      }

      if (!par1World.field_72995_K && this == OreSpawnMain.TermiteTroll) {
         int num = 15 + par1World.field_73012_v.nextInt(6);

         for(int i = 0; i < num; ++i) {
            spawnCreature(par1World, 0, "Termite", (double)par2 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2, (double)par3 + 0.01, (double)par4 + (double)0.5F + (double)(par1World.field_73012_v.nextFloat() - par1World.field_73012_v.nextFloat()) * 0.2);
         }
      }

      super.func_149664_b(par1World, par2, par3, par4, par5);
   }

   public boolean isBlockSolidOnSide(World world, int x, int y, int z, ForgeDirection side) {
      return true;
   }

   public boolean func_149662_c() {
      return OreSpawnMain.current_dimension == OreSpawnMain.DimensionID5;
   }

   public boolean func_149686_d() {
      return OreSpawnMain.current_dimension == OreSpawnMain.DimensionID5;
   }

   public static Entity spawnCreature(World par0World, int par1, String name, double par2, double par4, double par6) {
      Entity var8 = null;
      if (name == null) {
         var8 = EntityList.func_75616_a(par1, par0World);
      } else {
         var8 = EntityList.func_75620_a(name, par0World);
      }

      if (var8 != null) {
         var8.func_70012_b(par2, par4, par6, par0World.field_73012_v.nextFloat() * 360.0F, 0.0F);
         par0World.func_72838_d(var8);
         ((EntityLiving)var8).func_70642_aH();
      }

      return var8;
   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister iconRegister) {
      this.field_149761_L = iconRegister.func_94245_a("OreSpawn:" + this.func_149739_a().substring(5));
   }
}
