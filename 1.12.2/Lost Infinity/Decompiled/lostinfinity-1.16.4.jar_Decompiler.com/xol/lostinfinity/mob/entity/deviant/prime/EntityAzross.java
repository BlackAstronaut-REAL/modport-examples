package xol.lostinfinity.mob.entity.deviant.prime;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantPrime;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityAzross extends EntityDeviantPrime implements IMaxAttack {
   private EntityLivingBase marked = null;
   private int markedTimer = 0;

   public EntityAzross(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.75F, 2.9F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)2000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         boolean killed = IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3).wasTargetKilled();
         Vec3d lookMulti = this.func_70040_Z();
         this.func_70638_az().func_70024_g(lookMulti.field_72450_a * (double)5.0F, (double)0.25F, lookMulti.field_72449_c * (double)5.0F);
         this.func_70638_az().field_70133_I = true;
         if (killed && this.func_70638_az() instanceof EntityPlayer) {
            this.func_70106_y();
         }

         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         EntityLivingBase target = this.func_70638_az();
         if (target != null && this.field_70173_aa % 60 == 0) {
            this.func_70024_g((target.field_70165_t - this.field_70165_t) * 0.145, (target.field_70163_u - this.field_70163_u) * 0.145, (target.field_70161_v - this.field_70161_v) * 0.145);
            this.field_70133_I = true;
            this.marked = target;
         }

         if (this.marked != null) {
            if (this.markedTimer == 15) {
               this.func_70634_a(this.marked.field_70165_t, this.marked.field_70163_u, this.marked.field_70161_v);
            } else {
               ++this.markedTimer;
            }
         } else {
            this.markedTimer = 0;
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GENERIC_STYLE1_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GENERIC_STYLE1_HURT;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected String primeName() {
      return "Azross";
   }

   protected Item primeDrop() {
      return ItemInit.deviantFragmentTR;
   }
}
