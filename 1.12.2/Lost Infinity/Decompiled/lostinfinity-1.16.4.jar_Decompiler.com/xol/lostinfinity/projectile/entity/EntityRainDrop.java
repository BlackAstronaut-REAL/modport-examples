package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class EntityRainDrop extends EntityBaseThrowable {
   public EntityRainDrop(World par1World) {
      super(par1World);
      this.func_70105_a(0.95F, 0.95F);
   }

   public EntityRainDrop(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.95F, 0.95F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && result.field_72308_g instanceof EntityPlayer) {
            ItemStack stack = ((EntityPlayer)((EntityPlayer)result.field_72308_g)).func_184614_ca();
            Item item = stack.func_77973_b();
            this.field_70170_p.func_184133_a((EntityPlayer)null, result.field_72308_g.func_180425_c(), SoundInit.WATER_DROP, SoundCategory.PLAYERS, 1.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
            if (item.equals(ItemInit.rainfallCollector)) {
               if (!stack.func_77942_o()) {
                  stack.func_77982_d(new NBTTagCompound());
               }

               int progress = stack.func_77978_p().func_74762_e("Progress");
               stack.func_77978_p().func_74768_a("Progress", progress + 1);
               result.field_72308_g.func_145747_a(new TextComponentString(TextFmt.Dark_Aqua + "You catch a raindrop."));
               return;
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.02F;
   }
}
