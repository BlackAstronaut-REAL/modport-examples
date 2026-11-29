package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntitySkycrabAttack extends EntityBaseThrowable {
   private EntityPlayer crabOwner = null;

   public EntitySkycrabAttack(World par1World) {
      super(par1World);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntitySkycrabAttack(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntitySkycrabAttack(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(1.0F, 1.0F);
   }

   public void setThrower(EntityLivingBase throwset) {
      this.field_70192_c = throwset;
   }

   public void setCrabOwner(EntityPlayer player) {
      this.crabOwner = player;
   }

   private EntityPlayer getCrabOwner() {
      return this.crabOwner;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.getCrabOwner() != null && this.func_85052_h() != null) {
            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F))) {
               if (!target.func_110124_au().equals(this.crabOwner.func_110124_au()) && !target.func_110124_au().equals(this.func_85052_h().func_110124_au())) {
                  IMaxAttack.dealMaxHealth(this.func_85052_h(), target, 4, 2.0F);
               }
            }
         }

         CustomParticleConfig config1 = new CustomParticleConfig();
         config1.createInstance().setParticle(ParticleInit.EXPLOSION_RING).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setCount(3).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.func_184185_a(SoundInit.GENERIC_WEAPON_6, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return this.func_189652_ae() ? 0.0F : 0.0366F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(ParticleInit.LASER_FIZZLE_LARGE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      }

   }
}
