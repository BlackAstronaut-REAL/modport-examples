package xol.lostinfinity.mob.entity.labyrinth;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityLabWarrior extends EntityMultipleLives implements IMaxAttack {
   public EntityLabWarrior(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 2.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)200.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 5);
         return true;
      } else {
         return false;
      }
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.LAB_CREATURE_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.LAB_CREATURE_HIT;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected int numberOfLives() {
      return 3;
   }

   protected ResourceLocation func_184647_J() {
      return this.field_70146_Z.nextInt(7) == 0 ? LootTableRegistry.LABYRINTH_TOP : null;
   }
}
