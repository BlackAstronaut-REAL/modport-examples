package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingDeviant;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantVex extends EntityFloatingDeviant implements IMaxAttack {
   public EntityDeviantVex(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.3F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)800.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 4 - this.getMutation());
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

   protected Item playerInput() {
      return ItemInit.masterForgedIngot;
   }

   protected Item mutantOutput() {
      return ItemInit.hauntedIngot;
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_191266_he;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_191267_hf;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_191264_hc;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTVEX;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_VEX;
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }
}
