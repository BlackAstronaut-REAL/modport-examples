package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantSlimeStrider extends EntityDeviantMob implements IMaxAttack {
   public EntityDeviantSlimeStrider(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.5F, 0.5F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.378);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)200.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3);
         return true;
      } else {
         return false;
      }
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187874_fm;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187880_fp;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187886_fs;
   }

   public boolean func_70814_o() {
      return true;
   }

   protected Item playerInput() {
      return ItemInit.deviantMilk;
   }

   protected Item mutantOutput() {
      return ItemInit.superStimulant;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -0.5F;
      float scl = 1.8F + 0.5F * MathHelper.func_76126_a((float)this.field_70173_aa * 0.05F);
      this.func_70105_a(1.1F + scl, 0.2F + scl);
      if (this.field_70171_ac && this.func_70638_az() != null) {
         if (this.func_70638_az().field_70163_u > this.field_70163_u) {
            this.field_70181_x = (double)0.25F;
            this.field_70133_I = true;
         }

         float motionCap = 1.5F + (float)this.getMutation() * 0.4F;
         if (this.field_70159_w > (double)(-motionCap) && this.field_70159_w < (double)motionCap) {
            this.field_70159_w *= (double)1.3F;
            this.field_70133_I = true;
         }

         if (this.field_70179_y > (double)(-motionCap) && this.field_70179_y < (double)motionCap) {
            this.field_70179_y *= (double)1.3F;
            this.field_70133_I = true;
         }
      }

   }

   public boolean func_70648_aU() {
      return true;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTSLIMESTRIDER;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_SLIMESTRIDER;
   }
}
