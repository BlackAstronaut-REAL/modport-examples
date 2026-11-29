package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityBeeAttack extends EntityBaseThrowable {
   public EntityBeeAttack(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityBeeAttack(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityBeeAttack(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null) {
            if (result.field_72308_g instanceof EntityPlayer) {
               ItemStack stack = ((EntityPlayer)((EntityPlayer)result.field_72308_g)).func_184614_ca();
               Item item = stack.func_77973_b();
               if (item.equals(ItemInit.honeyJarEmpty)) {
                  stack.func_190918_g(1);
                  this.func_145779_a(ItemInit.honeyJar, 1);
                  return;
               }
            }

            if (!result.field_72308_g.equals(this.func_85052_h()) && result.field_72308_g instanceof EntityLivingBase && IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 5).didSuccessfulHit()) {
               int level = 0;
               if (((EntityLivingBase)result.field_72308_g).func_70644_a(PotionInit.VULNERABILITY)) {
                  level = ((EntityLivingBase)result.field_72308_g).func_70660_b(PotionInit.VULNERABILITY).func_76458_c();
               }

               ((EntityLivingBase)result.field_72308_g).func_70690_d(new PotionEffect(PotionInit.VULNERABILITY, 150, level));
            }
         }

         this.func_70106_y();
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int k = 0; k < 2; ++k) {
            this.field_70170_p.func_175688_a(ParticleInit.HONEY_BUBBLE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
