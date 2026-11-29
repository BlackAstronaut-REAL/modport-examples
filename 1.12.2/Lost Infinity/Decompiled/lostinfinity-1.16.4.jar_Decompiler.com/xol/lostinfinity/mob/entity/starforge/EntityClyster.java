package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityClyster extends EntityMultipleLives implements IMaxAttack {
   private static final DataParameter<Boolean> ATTACKING;
   private static final DataParameter<Boolean> ENLARGED;
   private float ultrascale = 1.0F;

   public EntityClyster(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.2F, 3.5F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(ATTACKING, false);
      this.field_70180_af.func_187214_a(ENLARGED, false);
   }

   public boolean getAngry() {
      return (Boolean)this.field_70180_af.func_187225_a(ATTACKING);
   }

   public void setAngry(boolean f) {
      this.field_70180_af.func_187227_b(ATTACKING, f);
   }

   public void setEnlarged(boolean f) {
      this.field_70180_af.func_187227_b(ENLARGED, f);
   }

   public boolean isEnlarged() {
      return (Boolean)this.field_70180_af.func_187225_a(ENLARGED);
   }

   public float getUltraScl() {
      return this.ultrascale;
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74757_a("EnlargedState", this.isEnlarged());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setEnlarged(tag.func_74767_n("EnlargedState"));
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3, 2.0F);
         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)2500.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.isEnlarged() && this.ultrascale < 2.0F) {
         this.ultrascale += 0.02F;
         this.func_70105_a(2.2F * this.ultrascale, 3.5F * this.ultrascale);
      }

      if (!this.field_70170_p.field_72995_K) {
         this.setAngry(this.func_70638_az() != null);
      }

      if (this.func_70638_az() != null) {
         Entity near_pl = this.func_70638_az();
         double moveSpeed = this.isEnlarged() ? 0.035 : 0.02;
         near_pl.func_70024_g(Math.signum(this.field_70165_t - near_pl.field_70165_t) * moveSpeed, (double)0.0F, Math.signum(this.field_70161_v - near_pl.field_70161_v) * moveSpeed);
         near_pl.field_70133_I = true;
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.STARFORGE_CLYSTER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.STARFORGE_CLYSTER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.STARFORGE_CLYSTER_AMBIENT;
   }

   protected ResourceLocation func_184647_J() {
      return this.isEnlarged() ? LootTableRegistry.ENTITIES_STARFORGE_BLUE_CLYSTER : LootTableRegistry.ENTITIES_STARFORGE_CLYSTER;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public boolean func_70814_o() {
      return true;
   }

   public int func_70641_bl() {
      return 1;
   }

   protected int numberOfLives() {
      return this.isEnlarged() ? 8 : 2;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   static {
      ATTACKING = EntityDataManager.func_187226_a(EntityClyster.class, DataSerializers.field_187198_h);
      ENLARGED = EntityDataManager.func_187226_a(EntityClyster.class, DataSerializers.field_187198_h);
   }
}
