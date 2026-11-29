package xol.lostinfinity.projectile.entity;

import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityScreamerBlast extends EntityBaseThrowable {
   private boolean redirected = false;

   public EntityScreamerBlast(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityScreamerBlast(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase) {
            IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 10, Arrays.asList("Darkborn", "Aquatic"));
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(this.field_70173_aa >= 26 ? ParticleInit.EXPLOSION_BLUE : ParticleInit.GLOOM_SPELL, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
      } else if (this.field_70173_aa > 30) {
         if (!this.redirected) {
            EntityPlayer player = this.field_70170_p.func_72890_a(this, (double)70.0F);
            if (player != null) {
               double d2 = player.field_70165_t - this.field_70165_t;
               double d3 = player.func_174813_aQ().field_72338_b + (double)(player.field_70131_O / 2.0F) - this.field_70163_u;
               double d4 = player.field_70161_v - this.field_70161_v;
               this.func_70186_c(d2, d3, d4, 1.7F, 0.0F);
               this.field_70133_I = true;
               this.redirected = true;

               for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)25.0F))) {
                  this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), SoundInit.LASER_WEAPON_2, SoundCategory.HOSTILE, 0.6F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
               }
            } else {
               this.func_70106_y();
            }
         }
      } else {
         this.field_70181_x *= (double)0.97F;
         this.field_70133_I = true;
      }

   }
}
