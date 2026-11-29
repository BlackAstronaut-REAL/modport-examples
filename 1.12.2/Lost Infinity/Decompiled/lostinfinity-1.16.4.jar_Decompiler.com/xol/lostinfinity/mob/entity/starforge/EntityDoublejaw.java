package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDoublejaw extends EntityMultipleLives implements IMaxAttack {
   private static final DataParameter<Float> GMOVE_X;
   private static final DataParameter<Float> GMOVE_Y;
   private static final DataParameter<Float> GMOVE_Z;

   public EntityDoublejaw(World worldIn) {
      super(worldIn);
      this.func_70105_a(4.25F, 4.25F);
      this.func_189654_d(true);
   }

   protected void func_184651_r() {
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(GMOVE_X, 0.0F);
      this.field_70180_af.func_187214_a(GMOVE_Y, 0.0F);
      this.field_70180_af.func_187214_a(GMOVE_Z, 0.0F);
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

   private void randomizeMovement() {
      float xrand = (-1.0F + 2.0F * this.field_70146_Z.nextFloat()) * 0.1F;
      float yrand = (-1.0F + 2.0F * this.field_70146_Z.nextFloat()) * 0.1F;
      float zrand = (-1.0F + 2.0F * this.field_70146_Z.nextFloat()) * 0.1F;
      this.field_70180_af.func_187227_b(GMOVE_X, xrand);
      this.field_70180_af.func_187227_b(GMOVE_Y, yrand);
      this.field_70180_af.func_187227_b(GMOVE_Z, zrand);
   }

   protected void func_82167_n(Entity entityIn) {
      if (entityIn instanceof EntityPlayer && this.field_70173_aa % 5 == 0) {
         EntityPlayer play = (EntityPlayer)entityIn;
         if (!play.func_184812_l_() && IMaxAttack.dealMaxHealth(this, play, 3).didSuccessfulHit()) {
            play.func_70690_d(new PotionEffect(PotionInit.BLIGHTED, 200));
         }
      }

      entityIn.func_70108_f(this);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 80 == 3) {
         this.randomizeMovement();
      }

      this.field_70159_w = (double)this.getXMovement();
      this.field_70181_x = (double)this.getYMovement();
      this.field_70179_y = (double)this.getZMovement();
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.DOUBLEJAW_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.DOUBLEJAW_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.DOUBLEJAW_AMBIENT;
   }

   protected int numberOfLives() {
      return 12;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_DOUBLEJAW;
   }

   static {
      GMOVE_X = EntityDataManager.func_187226_a(EntityDoublejaw.class, DataSerializers.field_187193_c);
      GMOVE_Y = EntityDataManager.func_187226_a(EntityDoublejaw.class, DataSerializers.field_187193_c);
      GMOVE_Z = EntityDataManager.func_187226_a(EntityDoublejaw.class, DataSerializers.field_187193_c);
   }
}
