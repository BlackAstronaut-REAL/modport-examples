package xol.lostinfinity.mob.entity.deviant.prime;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.projectile.entity.EntityLivoraxBullet;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityLivorax extends EntityFloatingBase implements IMaxAttack {
   public EntityLivorax(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 2.5F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 1, 2.0F);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.LIVORAX_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.LIVORAX_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.LIVORAX_AMBIENT;
   }

   @Nullable
   protected EntityAIFloatAttack createShootAI() {
      return new EntityAIFloatAttack(this, (world1, parent, x, y, z, fireballStrength) -> new EntityLivoraxBullet(this.field_70170_p, parent, this.func_70638_az()), SoundInit.LIVORAX_ABILITY, 5);
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_LIVORAX;
   }

   protected int numberOfLives() {
      return 80;
   }
}
