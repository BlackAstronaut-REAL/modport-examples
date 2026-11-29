package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantWitherSkeleton extends EntityDeviantMob implements IConditionalDamage {
   public EntityDeviantWitherSkeleton(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 4.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)2500.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         if (IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 10, (float)(8 + 1 * this.getMutation())).didSuccessfulHit()) {
            this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.NULLIFIED, 100 + this.getMutation() * 200));
         }

         return true;
      } else {
         return false;
      }
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187856_fd;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187864_fh;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187854_fc;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTWITHERSKELETON;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_WITHERSKELETON;
   }

   public boolean canBeDamaged(Entity attacker) {
      if (attacker instanceof EntityPlayer) {
         return this.func_70032_d(attacker) < 3.0F;
      } else {
         return false;
      }
   }
}
