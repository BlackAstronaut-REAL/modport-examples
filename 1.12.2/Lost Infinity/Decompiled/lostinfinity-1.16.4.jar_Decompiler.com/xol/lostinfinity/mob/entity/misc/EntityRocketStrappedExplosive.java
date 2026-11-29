package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;

public class EntityRocketStrappedExplosive extends Entity {
   private EntityPlayer owner = null;
   private int timer = 140;
   private double speed = 0.01;

   public EntityRocketStrappedExplosive(World worldIn) {
      super(worldIn);
      this.func_184224_h(true);
   }

   public void setOwner(EntityPlayer play) {
      this.owner = play;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.owner != null && !this.owner.field_70128_L) {
            if (this.timer % 10 == 0) {
               this.func_184185_a(SoundEvents.field_191244_bn, 2.0F, 0.5F + this.field_70146_Z.nextFloat());
            }

            this.speed *= 1.04;
            this.owner.func_189654_d(true);
            this.owner.field_70181_x = this.speed;
            this.owner.field_70133_I = true;
            this.func_70634_a(this.owner.field_70165_t, this.owner.field_70163_u + (double)1.5F, this.owner.field_70161_v);
            --this.timer;
            if (this.timer == 0) {
               this.owner.func_70606_j(0.0F);
               this.owner.func_189654_d(false);
               this.func_145779_a(ItemInit.velocitizedFemur, 1);
               this.func_70106_y();
            }
         } else {
            this.func_70106_y();
         }
      }

   }

   protected void func_70088_a() {
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }
}
