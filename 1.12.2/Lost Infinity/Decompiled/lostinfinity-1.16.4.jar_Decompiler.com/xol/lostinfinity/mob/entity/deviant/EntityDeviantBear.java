package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantBear extends EntityDeviantMob implements IMaxAttack {
   public EntityDeviantBear(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 4.5F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.54);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)400.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 5 - this.getMutation() != 0 ? 3 : 0);
         return true;
      } else {
         return false;
      }
   }

   public void updateSupermutationAI() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.54 + 0.3 * (double)this.getMutation());
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_190028_et;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_190029_eu;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_190026_er;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTBEAR;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_BEAR;
   }
}
