package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntitySkullShot extends EntityBaseThrowable {
   private int denom = 4;

   public EntitySkullShot(World par1World) {
      super(par1World);
   }

   public EntitySkullShot(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntitySkullShot(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   public EntitySkullShot(World par1World, double par2, double par4, double par6, float size) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(size, size);
      this.denom = 2;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null) {
            if (result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase) {
               IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, this.denom);
            }
         } else if (result.field_72313_a == Type.BLOCK && this.field_70170_p.func_180495_p(result.func_178782_a()).func_177230_c().equals(Blocks.field_150412_bA)) {
            this.field_70170_p.func_175698_g(result.func_178782_a());
            EntityItem cursemerald = new EntityItem(this.field_70170_p, (double)result.func_178782_a().func_177958_n(), (double)result.func_178782_a().func_177956_o(), (double)result.func_178782_a().func_177952_p(), new ItemStack(ItemInit.cursedEmerald));
            cursemerald.field_70159_w = (double)0.0F;
            cursemerald.field_70181_x = (double)0.0F;
            cursemerald.field_70179_y = (double)0.0F;
            this.field_70170_p.func_72838_d(cursemerald);
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.05F;
   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_INSTANT, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
      }

   }
}
