package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantZombie extends EntityDeviantMob implements IMaxAttack {
   private boolean isSummoner = true;

   public EntityDeviantZombie(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 3.0F);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.43200000000000005);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)400.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 7 - this.getMutation());
         return true;
      } else {
         return false;
      }
   }

   protected Item playerInput() {
      return Items.field_151055_y;
   }

   protected Item mutantOutput() {
      return ItemInit.pluckedEye;
   }

   public void setNotSummoner() {
      this.isSummoner = false;
   }

   public boolean isSummoner() {
      return this.isSummoner;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % (40 - this.getMutation() * 6) == 0 && this.isSummoner && this.func_70638_az() != null) {
         EntityDeviantZombie zombie = new EntityDeviantZombie(this.field_70170_p);
         zombie.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         zombie.field_70181_x = 0.3;
         zombie.setNotSummoner();
         zombie.setMutation(this.getMutation());
         this.field_70170_p.func_72838_d(zombie);
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187930_hd;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187934_hh;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187899_gZ;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTZOMBIE;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_ZOMBIE;
   }
}
