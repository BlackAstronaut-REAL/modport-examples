package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityFeralMerchant extends EntityMultipleLives implements IMaxAttack, IBasicAI {
   private int mode = 0;

   public EntityFeralMerchant(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.2F, 2.2F);
   }

   public int getMode() {
      return this.mode;
   }

   public void setMode(int b) {
      this.mode = b;
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74768_a("FindState", this.getMode());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setMode(tag.func_74762_e("FindState"));
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % (80 - 15 * this.getMode()) == 0 && this.func_70638_az() != null) {
         this.func_70634_a(this.func_70638_az().field_70165_t, this.func_70638_az().field_70163_u, this.func_70638_az().field_70161_v);
         this.func_184185_a(SoundInit.BIG_WARP, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F);
      }

   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3, (float)(1 + this.getMode()));
         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.FERAL_MERCHANT_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.FERAL_MERCHANT_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.FERAL_MERCHANT_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected int numberOfLives() {
      return 4 + 4 * this.getMode();
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.getMode() == 2) {
            this.func_145779_a(ItemInit.warpedDisc, 1);
         } else {
            ItemStack newCorrelator = new ItemStack(ItemInit.geocorrelator);
            newCorrelator.func_77982_d(new NBTTagCompound());
            newCorrelator.func_77978_p().func_74768_a("GameState", this.getMode() + 2);
            this.doTeleport(newCorrelator);
            EntityItem itemEntity = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, newCorrelator);
            itemEntity.field_70159_w = (double)0.0F;
            itemEntity.field_70181_x = (double)0.0F;
            itemEntity.field_70179_y = (double)0.0F;
            this.field_70170_p.func_72838_d(itemEntity);
         }
      }

   }

   private BlockPos findTeleport() {
      double d0 = this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)400.0F;
      double d2 = this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)400.0F;
      double d1 = (double)(5 + this.field_70146_Z.nextInt(95));
      return new BlockPos(d0, d1, d2);
   }

   private void doTeleport(ItemStack held) {
      BlockPos telepos = this.findTeleport();
      held.func_77978_p().func_74780_a("FindX", (double)telepos.func_177958_n());
      held.func_77978_p().func_74780_a("FindY", (double)telepos.func_177956_o());
      held.func_77978_p().func_74780_a("FindZ", (double)telepos.func_177952_p());
   }
}
