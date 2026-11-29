package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntitySightwalker extends EntityMultipleLives implements IMaxAttack, IBasicAI {
   private static final DataParameter<Float> INDIV_SCALE;

   public EntitySightwalker(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 2.25F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(INDIV_SCALE, 0.0F);
   }

   public float getMyScale() {
      return (Float)this.field_70180_af.func_187225_a(INDIV_SCALE);
   }

   private void setAScale() {
      float myscl = 1.0F + this.field_70146_Z.nextFloat() * 3.0F;
      this.field_70180_af.func_187227_b(INDIV_SCALE, myscl);
      this.func_70105_a(0.75F * myscl, 2.25F * myscl);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         if (IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 1).didSuccessfulHit()) {
            this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.BLIGHTED, 200));
         }

         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)3000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa <= 2 && this.getMyScale() == 0.0F) {
            this.setAScale();
         }
      } else if (this.field_70130_N == 0.5F) {
         float myscl = this.getMyScale();
         if (myscl != 0.0F) {
            this.func_70105_a(0.75F * myscl, 2.25F * myscl);
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.SIGHTWALKER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.SIGHTWALKER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.SIGHTWALKER_AMBIENT;
   }

   protected int numberOfLives() {
      return 4;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_SIGHTWALKER;
   }

   static {
      INDIV_SCALE = EntityDataManager.func_187226_a(EntitySightwalker.class, DataSerializers.field_187193_c);
   }
}
