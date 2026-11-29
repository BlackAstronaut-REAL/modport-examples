package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIOwnerHurtByTarget;
import net.minecraft.entity.ai.EntityAIOwnerHurtTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultiLivesTameable;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityPickleMan extends EntityMultiLivesTameable implements IMaxAttack {
   private static final DataParameter<Float> SCALE;
   private int myLives = 5;
   private float currentStepScale = 1.0F;
   private float addedTrueDamage = 0.0F;

   public EntityPickleMan(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.2F, 2.5F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(SCALE, 1.0F);
   }

   public float getMyScale() {
      return (Float)this.field_70180_af.func_187225_a(SCALE);
   }

   public void setMyScale(float f) {
      if (f > this.getMyScale()) {
         this.field_70180_af.func_187227_b(SCALE, f);
      }

   }

   public float getMyStepScale() {
      return this.currentStepScale;
   }

   public void addExtraLives(int lifeSet) {
      this.myLives += lifeSet;
   }

   public void addTrueDamageToAttacks(float damage) {
      this.addedTrueDamage += damage;
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(1, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(3, new EntityAILeapAtTarget(this, 0.4F));
      this.field_70714_bg.func_75776_a(4, new EntityAIAttackMelee(this, (double)1.0F, true));
      this.field_70714_bg.func_75776_a(7, new EntityAIWanderAvoidWater(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(9, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(9, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIOwnerHurtByTarget(this));
      this.field_70715_bh.func_75776_a(2, new EntityAIOwnerHurtTarget(this));
      this.field_70715_bh.func_75776_a(3, new EntityAIHurtByTarget(this, true, new Class[0]));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.45);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)2500.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         if (this.addedTrueDamage > 0.0F) {
            IMaxAttack.dealTrueDamage(this, this.func_70638_az(), this.func_70638_az().func_110138_aP() * this.addedTrueDamage);
         }

         if (this.func_70638_az().func_110143_aJ() > 0.0F && this.func_70638_az() != null) {
            IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2);
         }

         ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, this.field_70165_t, this.field_70163_u + (double)1.5F, this.field_70161_v, 2, (double)-0.5F + this.field_70146_Z.nextDouble(), 0.3 * ((double)-0.5F + this.field_70146_Z.nextDouble()), (double)-0.5F + this.field_70146_Z.nextDouble(), (double)0.15F, new int[0]);
         this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WHACK, SoundCategory.HOSTILE, 1.0F, 0.7F + 0.6F * this.field_70146_Z.nextFloat());
      }

      return false;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.field_70173_aa > 20 && this.currentStepScale < this.getMyScale()) {
         this.currentStepScale += 0.1F;
         this.func_70105_a(1.2F * this.currentStepScale, 2.5F * this.currentStepScale);
      }

      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.func_70106_y();
         }

         if (this.field_70173_aa % 30 == 0) {
            float lowest = 100000.0F;

            for(EntityLivingBase li : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)12.0F, (double)12.0F, (double)12.0F))) {
               if (!li.func_110124_au().equals(this.func_184753_b()) && !(li instanceof EntityPickleMan)) {
                  float newdist = this.func_70032_d(li);
                  if (newdist < lowest) {
                     this.func_70624_b(li);
                     lowest = newdist;
                  }
               }
            }
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187943_hq;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187944_hr;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected boolean func_70692_ba() {
      return this.func_70902_q() == null;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   public EntityAgeable func_90011_a(EntityAgeable ageable) {
      return null;
   }

   protected int numberOfLives() {
      return this.myLives;
   }

   static {
      SCALE = EntityDataManager.func_187226_a(EntityPickleMan.class, DataSerializers.field_187193_c);
   }
}
