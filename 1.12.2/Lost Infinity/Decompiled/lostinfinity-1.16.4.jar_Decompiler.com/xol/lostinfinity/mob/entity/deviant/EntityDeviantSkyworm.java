package xol.lostinfinity.mob.entity.deviant;

import javax.annotation.Nullable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingDeviant;
import xol.lostinfinity.projectile.entity.EntityDeviantFireball;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantSkyworm extends EntityFloatingDeviant {
   public EntityDeviantSkyworm(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 2.8F);
      this.func_184644_a(PathNodeType.WATER, -1.0F);
   }

   public float func_70047_e() {
      return 0.5F;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)200.0F);
   }

   public void updateSupermutationAI() {
      for(EntityAITasks.EntityAITaskEntry task : this.field_70714_bg.field_75782_a) {
         EntityAIBase ai = task.field_75733_a;
         if (ai instanceof EntityAIFloatAttack) {
            ((EntityAIFloatAttack)ai).updateDelay(10 - 2 * this.getMutation());
         }
      }

   }

   @Nullable
   protected EntityAIFloatAttack createShootAI() {
      return new EntityAIFloatAttack(this, (world1, parent, x, y, z, fireballStrength) -> new EntityDeviantFireball(this.field_70170_p, parent, x, y, z, 3, 0.0F), SoundEvents.field_187527_aQ, 20);
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187525_aO;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187526_aP;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187521_aK;
   }

   protected Item playerInput() {
      return ItemInit.celestialDiamond;
   }

   protected Item mutantOutput() {
      return ItemInit.moltenDiamond;
   }

   public boolean func_70601_bi() {
      return this.field_70146_Z.nextInt(5) == 0 && this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL && this.field_70170_p.field_73011_w.getDimension() == 0;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTSKYWORM;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_SKYWORM;
   }
}
