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
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.projectile.entity.EntitySkullShot;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantStray extends EntityDeviantMob {
   public EntityDeviantStray(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 4.2F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)500.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 6);
         return true;
      } else {
         return false;
      }
   }

   protected Item playerInput() {
      return ItemInit.deviantGold;
   }

   protected Item mutantOutput() {
      return ItemInit.fracturedIngot;
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_190033_gv;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_190034_gw;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_190032_gu;
   }

   public void func_70636_d() {
      super.func_70636_d();
      EntityLivingBase target = this.func_70638_az();
      if (this.field_70173_aa % (18 - this.getMutation() * 4) == 0 && target != null) {
         if (!this.field_70170_p.field_72995_K) {
            for(int i = 0; i < 8 + this.field_70170_p.field_73012_v.nextInt(4); ++i) {
               EntitySkullShot shot = new EntitySkullShot(this.field_70170_p, target.field_70165_t - (double)4.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)8.0F, target.field_70163_u + (double)15.0F, target.field_70161_v - (double)4.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)8.0F, 1.0F);
               shot.setThrower(this);
               shot.func_70186_c((double)0.0F, -0.05, (double)0.0F, 0.7F, 0.0F);
               this.field_70170_p.func_72838_d(shot);
            }
         }

         this.func_184185_a(SoundEvents.field_193784_dd, 1.0F, 1.0F);
      }

   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTSTRAY;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_STRAY;
   }
}
