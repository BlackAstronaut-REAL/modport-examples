package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class RTPBlock extends Block {
   public RTPBlock(int i) {
      super(Material.field_151576_e);
      this.func_149647_a(CreativeTabs.field_78030_b);
   }

   public void func_149724_b(World world, int par2, int par3, int par4, Entity par5Entity) {
      if (par5Entity instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par5Entity;
         EntityPlayerMP mp = null;
         if (par5Entity instanceof EntityPlayerMP) {
            mp = (EntityPlayerMP)par5Entity;
         }

         int x = par2;
         int y = par3;
         int z = par4;
         int found = 0;

         for(int tries = 0; tries < 1000 && found == 0; ++tries) {
            if (world.field_73012_v.nextInt(2) == 0) {
               x = par2 + 16 + world.field_73012_v.nextInt(8) - world.field_73012_v.nextInt(8);
            } else {
               x = par2 - 16 + world.field_73012_v.nextInt(8) - world.field_73012_v.nextInt(8);
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               z = par4 + 16 + world.field_73012_v.nextInt(8) - world.field_73012_v.nextInt(8);
            } else {
               z = par4 - 16 + world.field_73012_v.nextInt(8) - world.field_73012_v.nextInt(8);
            }

            for(y = par3 - 4; y <= par3 + 4; ++y) {
               if (world.func_147439_a(x, y - 1, z).func_149688_o().func_76220_a() && world.func_147439_a(x, y, z) == Blocks.field_150350_a && world.func_147439_a(x, y + 1, z) == Blocks.field_150350_a) {
                  found = 1;
                  break;
               }
            }
         }

         if (found != 0) {
            if (mp != null) {
               mp.field_71135_a.func_147364_a((double)((float)x + 0.5F), (double)((float)y), (double)((float)z + 0.5F), p.field_70177_z, 0.0F);
            } else {
               p.func_70012_b((double)((float)x + 0.5F), (double)((float)y), (double)((float)z + 0.5F), p.field_70177_z, 0.0F);
            }

            for(int var3 = 0; var3 < 6; ++var3) {
               world.func_72869_a("smoke", (double)((float)x + 0.5F), (double)((float)y + 2.25F), (double)((float)z + 0.5F), (double)0.0F, (double)0.0F, (double)0.0F);
               world.func_72869_a("explode", (double)((float)x + 0.5F), (double)((float)y + 2.25F), (double)((float)z + 0.5F), (double)0.0F, (double)0.0F, (double)0.0F);
               world.func_72869_a("reddust", (double)((float)x + 0.5F), (double)((float)y + 2.25F), (double)((float)z + 0.5F), (double)0.0F, (double)0.0F, (double)0.0F);
            }

            p.field_70170_p.func_72956_a(p, "random.explode", 1.0F, 1.5F);
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister iconRegister) {
      this.field_149761_L = iconRegister.func_94245_a("OreSpawn:" + this.func_149739_a().substring(5));
   }
}
