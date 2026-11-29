package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityGorger extends EntityMultipleLives implements IMaxAttack {
   private static final DataParameter<Float> GMOVE_X;
   private static final DataParameter<Float> GMOVE_Y;
   private static final DataParameter<Float> GMOVE_Z;
   private static final DataParameter<Float> INDIV_SCALE;

   public EntityGorger(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 0.5F);
      this.func_189654_d(true);
   }

   protected void func_184651_r() {
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(GMOVE_X, 0.0F);
      this.field_70180_af.func_187214_a(GMOVE_Y, 0.0F);
      this.field_70180_af.func_187214_a(GMOVE_Z, 0.0F);
      this.field_70180_af.func_187214_a(INDIV_SCALE, 0.0F);
   }

   public float getXMovement() {
      return (Float)this.field_70180_af.func_187225_a(GMOVE_X);
   }

   public float getYMovement() {
      return (Float)this.field_70180_af.func_187225_a(GMOVE_Y);
   }

   public float getZMovement() {
      return (Float)this.field_70180_af.func_187225_a(GMOVE_Z);
   }

   public float getMyScale() {
      return (Float)this.field_70180_af.func_187225_a(INDIV_SCALE);
   }

   private void randomizeMovement() {
      float xrand = (-1.0F + 2.0F * this.field_70146_Z.nextFloat()) * 0.1F;
      float yrand = (-1.0F + 2.0F * this.field_70146_Z.nextFloat()) * 0.1F;
      float zrand = (-1.0F + 2.0F * this.field_70146_Z.nextFloat()) * 0.1F;
      this.field_70180_af.func_187227_b(GMOVE_X, xrand);
      this.field_70180_af.func_187227_b(GMOVE_Y, yrand);
      this.field_70180_af.func_187227_b(GMOVE_Z, zrand);
   }

   private void setAScale() {
      float myscl = 0.5F + this.field_70146_Z.nextFloat() * 4.0F;
      this.field_70180_af.func_187227_b(INDIV_SCALE, myscl);
      this.func_70105_a(1.5F * myscl, 1.5F * myscl);
   }

   protected void func_82167_n(Entity entityIn) {
      if (entityIn instanceof EntityPlayer) {
         EntityPlayer play = (EntityPlayer)entityIn;
         if (!play.func_184812_l_()) {
            IMaxAttack.dealMaxHealth(this, play, 1);
         }
      }

      entityIn.func_70108_f(this);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa <= 2 && this.getMyScale() == 0.0F) {
            this.setAScale();
         }

         if (this.field_70173_aa % 80 == 3) {
            this.randomizeMovement();
         }
      } else if (this.field_70130_N == 0.5F) {
         float myscl = this.getMyScale();
         if (myscl != 0.0F) {
            this.func_70105_a(1.5F * myscl, 1.5F * myscl);
         }
      }

      this.field_70159_w = (double)this.getXMovement();
      this.field_70181_x = (double)this.getYMovement();
      this.field_70179_y = (double)this.getZMovement();
   }

   protected int numberOfLives() {
      return 4;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GORGER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GORGER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.GORGER_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_GORGER;
   }

   static {
      GMOVE_X = EntityDataManager.func_187226_a(EntityGorger.class, DataSerializers.field_187193_c);
      GMOVE_Y = EntityDataManager.func_187226_a(EntityGorger.class, DataSerializers.field_187193_c);
      GMOVE_Z = EntityDataManager.func_187226_a(EntityGorger.class, DataSerializers.field_187193_c);
      INDIV_SCALE = EntityDataManager.func_187226_a(EntityGorger.class, DataSerializers.field_187193_c);
   }
}
