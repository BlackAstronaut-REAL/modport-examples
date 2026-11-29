package xol.lostinfinity.projectile.entity;

import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityAstralShot extends EntityBaseThrowable {
   private double speed = 0.1;
   private EntityLivingBase target = null;
   private static final int homingRadius = 20;

   public EntityAstralShot(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityAstralShot(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityAstralShot(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_85052_h() != null) {
            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)3.0F))) {
               if (!target.func_110124_au().equals(this.func_85052_h().func_110124_au()) && IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP(), Arrays.asList("Darkborn")).didSuccessfulHit()) {
                  target.func_70690_d(new PotionEffect(PotionInit.DISTORTION, 300));
               }
            }
         }

         CustomParticleConfig config = new CustomParticleConfig();
         config.setCount(5);
         config.createInstance().setParticle(ParticleInit.PRISMATIC_EXPLOSION_TYPE1).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setIgnoreRange(true);
         config.createInstance().setParticle(ParticleInit.PRISMATIC_EXPLOSION_TYPE2).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setIgnoreRange(true);
         config.createInstance().setParticle(ParticleInit.PRISMATIC_EXPLOSION_TYPE3).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_6, SoundCategory.PLAYERS, 1.5F, 0.6F + 0.4F * this.field_70146_Z.nextFloat());
         this.func_70106_y();
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa > 2) {
            if (this.target == null || this.target.field_70128_L) {
               EntityLivingBase closest = null;
               double minDist = (double)9999.0F;

               for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, new AxisAlignedBB(this.func_180425_c().func_177982_a(-20, -20, -20), this.func_180425_c().func_177982_a(20, 20, 20)))) {
                  if (this.func_85052_h() == null || !this.func_85052_h().func_110124_au().equals(entity.func_110124_au())) {
                     double dist = (double)this.func_70032_d(entity);
                     if (dist < minDist) {
                        minDist = dist;
                        closest = entity;
                     }
                  }
               }

               this.target = closest;
            }

            if (this.target != null) {
               Vec3d dir = this.target.func_174791_d().func_178787_e(new Vec3d((double)0.0F, (double)this.target.field_70131_O / (double)1.5F, (double)0.0F)).func_178788_d(this.func_174791_d());
               dir = dir.func_72432_b();
               Vec3d motionVec = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
               motionVec = motionVec.func_72432_b();
               Vec3d diff = dir.func_178788_d(motionVec);
               this.field_70159_w += diff.field_72450_a * this.speed;
               this.field_70181_x += diff.field_72448_b * this.speed;
               this.field_70179_y += diff.field_72449_c * this.speed;
               this.field_70133_I = true;
            }

            if (this.field_70173_aa > 100) {
               this.func_70106_y();
            }
         }
      } else {
         for(int i = 0; i < 3; ++i) {
            switch (MathHelper.func_76141_d((float)(this.field_70173_aa % 30 / 3))) {
               case 0:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_ACID, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 1:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_GREEN, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 2:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_AQUA, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 3:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_BLUE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 4:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_PURPLE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 5:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_PINK, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 6:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_RED, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 7:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_TANGERINE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 8:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_ORANGE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 9:
                  this.field_70170_p.func_175682_a(ParticleInit.GENERIC_DOT_YELLOW, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }
         }
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
