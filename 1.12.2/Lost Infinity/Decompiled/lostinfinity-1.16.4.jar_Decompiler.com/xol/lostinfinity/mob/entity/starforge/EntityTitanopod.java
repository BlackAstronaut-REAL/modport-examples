package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.projectile.entity.EntityEchoOfGravity;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityTitanopod extends EntityFloatingBase implements IMaxAttack {
   public EntityTitanopod(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.0F, 16.5F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 1);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.func_70638_az() != null) {
         EntityLivingBase target = this.func_70638_az();
         this.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, (double)1.0F);
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.TITANOPOD_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.TITANOPOD_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.TITANOPOD_AMBIENT;
   }

   protected int numberOfLives() {
      return 30;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_TITANOPOD;
   }

   protected EntityAIFloatAttack createShootAI() {
      return new EntityAIFloatAttack(this, (world1, parent, x, y, z, fireballStrength) -> new EntityEchoOfGravity(this.field_70170_p, parent, x, y, z, 5.0F), SoundEvents.field_187527_aQ, 20);
   }
}
