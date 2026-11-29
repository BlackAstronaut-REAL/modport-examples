package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityStarBlast extends EntityBaseThrowable {
   public EntityStarBlast(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityStarBlast(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_85052_h() != null) {
            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)14.0F))) {
               if (!target.func_110124_au().equals(this.func_85052_h().func_110124_au())) {
                  IMaxAttack.dealMaxHealth(this, target, 4, 3.0F);
               }
            }

            for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
               double velocity_x = (double)14.0F * Math.cos((double)angle);
               double velocity_z = (double)14.0F * Math.sin((double)angle);
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.FLAME_LARGE).setSpread((double)1.0F, (double)0.0F, (double)1.0F).setSpeed(0.3, (double)0.0F, 0.3).setVelSpread((double)1.0F, (double)0.0F, (double)1.0F).setCount(9).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u, this.field_70161_v + velocity_z / (double)2.0F);
            }

            this.func_184185_a(SoundInit.GENERIC_WEAPON_10, 1.0F, 1.0F);
         }

         this.func_70106_y();
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int k = 0; k < 3; ++k) {
            this.field_70170_p.func_175688_a(ParticleInit.GOLD_STAR, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }

         if (this.field_70128_L) {
         }
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
