package xol.lostinfinity.mob.entity.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.minion.EntityMinion;
import xol.lostinfinity.projectile.entity.EntityBaseThrowable;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityEidolonMist extends EntityBaseThrowable {
   private double speed = 0.3;
   private EntityLivingBase target = null;
   private static final int homingRadius = 30;
   private ArrayList<UUID> hitEntities = new ArrayList();
   int chaseTime = 600;
   double accel = (double)0.0F;

   public EntityEidolonMist(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityEidolonMist(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityEidolonMist(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_145775_I() {
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_85052_h() != null) {
            boolean hit = false;

            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)3.0F))) {
               if (!this.hitEntities.contains(target.func_110124_au()) && !target.func_110124_au().equals(this.func_85052_h().func_110124_au()) && (!(target instanceof IEntityOwnable) || ((IEntityOwnable)target).func_184753_b() != this.func_85052_h().func_110124_au()) && (!(target instanceof EntityMinion) || ((EntityMinion)target).getOwner() != this.func_85052_h()) && IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 3.0F, Arrays.asList("Darkborn")).didSuccessfulHit()) {
                  this.hitEntities.add(target.func_110124_au());
                  hit = true;
               }
            }

            if (hit) {
               this.chaseTime = 600;
               this.accel = (double)0.0F;
               if (this.field_70146_Z.nextInt(6) == 0) {
                  int numNew = this.field_70146_Z.nextInt(3);

                  for(int i = 0; i < numNew; ++i) {
                     EntityEidolonMist newMist = new EntityEidolonMist(this.field_70170_p);
                     newMist.func_70634_a(this.target.field_70165_t, this.target.field_70163_u + (double)(this.target.field_70131_O / 2.0F), this.target.field_70161_v);
                     newMist.addInitialTarget(this.target);
                     newMist.setThrower(this.func_85052_h());
                     this.field_70170_p.func_72838_d(newMist);
                  }
               }
            }
         }

         this.target = null;
         this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GHOSTLY_CLOUDS, SoundCategory.PLAYERS, 1.5F, 0.6F + 0.4F * this.field_70146_Z.nextFloat());
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa > 2400) {
            this.func_70106_y();
         }

         if (this.field_70173_aa % 4 == 0 && this.func_85052_h() != null && this.func_85052_h() instanceof EntityPlayer) {
            EntityRisingPhantom phantom = new EntityRisingPhantom(this.field_70170_p, (EntityPlayer)this.func_85052_h());
            Vec3d loc = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            phantom.func_70080_a(loc.field_72450_a, loc.field_72448_b - (double)phantom.field_70131_O, loc.field_72449_c, this.field_70170_p.field_73012_v.nextFloat() * 360.0F, 0.0F);
            phantom.setVelocity((float)MathHelper.func_151238_b((double)0.1F, MathHelper.func_151238_b((double)0.1F, (double)0.5F, (double)this.field_70173_aa), (double)this.field_70170_p.field_73012_v.nextFloat()));
            phantom.setLivesTaken(MathHelper.func_76128_c(MathHelper.func_151238_b((double)0.0F, (double)10.0F, (double)this.field_70173_aa)));
            this.field_70170_p.func_72838_d(phantom);
         }

         --this.chaseTime;
         if (this.accel < (double)2.5F) {
            this.accel += 0.04;
         }

         if (this.chaseTime <= 0) {
            this.func_70106_y();
         }

         if (this.field_70173_aa % 20 == 0) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), this.randomWhisper(this.field_70146_Z.nextInt(5)), SoundCategory.PLAYERS, 1.25F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F);
         }

         if (this.field_70173_aa > 2) {
            if (this.target == null || this.target.field_70128_L) {
               EntityLivingBase closest = null;
               double minDist = (double)9999.0F;

               for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, new AxisAlignedBB(this.func_180425_c().func_177982_a(-30, -30, -30), this.func_180425_c().func_177982_a(30, 30, 30)))) {
                  if (!this.hitEntities.contains(entity.func_110124_au()) && (this.func_85052_h() == null || !this.func_85052_h().func_110124_au().equals(entity.func_110124_au())) && !(entity instanceof EntityRisingPhantom) && entity != null && this.func_85052_h() != null && (!(entity instanceof IEntityOwnable) || ((IEntityOwnable)entity).func_184753_b() != this.func_85052_h().func_110124_au()) && (!(entity instanceof EntityMinion) || ((EntityMinion)entity).getOwner() != this.func_85052_h())) {
                     double dist = (double)this.func_70032_d(entity);
                     if (dist < minDist) {
                        minDist = dist;
                        closest = entity;
                     }
                  }
               }

               if (closest == null) {
                  this.func_70106_y();
                  return;
               }

               this.target = closest;
            }

            if (this.target != null) {
               Vec3d dir = this.target.func_174791_d().func_178787_e(new Vec3d((double)0.0F, (double)this.target.field_70131_O / (double)3.0F, (double)0.0F)).func_178788_d(this.func_174791_d());
               dir = dir.func_72432_b();
               Vec3d motionVec = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
               motionVec = motionVec.func_72432_b();
               Vec3d diff = dir.func_178788_d(motionVec);
               this.field_70159_w += diff.field_72450_a * (this.speed + this.accel);
               this.field_70181_x += diff.field_72448_b * (this.speed + this.accel);
               this.field_70179_y += diff.field_72449_c * (this.speed + this.accel);
               this.field_70133_I = true;
            }
         }
      } else {
         for(int i = 0; i < 3; ++i) {
            this.field_70170_p.func_175682_a(ParticleInit.MURK, true, this.field_70165_t + this.field_70146_Z.nextDouble() * (double)2.0F - (double)1.0F, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)2.0F - (double)1.0F, this.field_70161_v + this.field_70146_Z.nextDouble() * (double)2.0F - (double)1.0F, this.field_70146_Z.nextDouble() * (double)0.25F - (double)0.125F, this.field_70146_Z.nextDouble() * (double)0.25F - (double)0.125F, this.field_70146_Z.nextDouble() * (double)0.25F - (double)0.125F, new int[0]);
            this.field_70170_p.func_175682_a(ParticleInit.MURKY_MIST, true, this.field_70165_t + this.field_70146_Z.nextDouble() * (double)1.0F - (double)0.5F, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)1.0F - (double)0.5F, this.field_70161_v + this.field_70146_Z.nextDouble() * (double)1.0F - (double)0.5F, this.field_70146_Z.nextDouble() * (double)0.25F - (double)0.125F, this.field_70146_Z.nextDouble() * (double)0.25F - (double)0.125F, this.field_70146_Z.nextDouble() * (double)0.25F - (double)0.125F, new int[0]);
         }
      }

   }

   private SoundEvent randomWhisper(int i) {
      switch (i) {
         case 0:
            return SoundInit.WHISPER_1;
         case 1:
            return SoundInit.WHISPER_2;
         case 2:
            return SoundInit.WHISPER_3;
         case 3:
            return SoundInit.WHISPER_4;
         case 4:
            return SoundInit.WHISPER_5;
         default:
            return SoundInit.WHISPER_5;
      }
   }

   protected float func_70185_h() {
      return 0.0F;
   }

   public void addInitialTarget(EntityLivingBase target) {
      if (target != null) {
         this.hitEntities.add(target.func_110124_au());
      }

   }
}
