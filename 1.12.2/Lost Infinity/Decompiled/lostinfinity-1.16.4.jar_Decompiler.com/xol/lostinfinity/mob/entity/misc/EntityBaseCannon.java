package xol.lostinfinity.mob.entity.misc;

import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;

public class EntityBaseCannon extends EntityImmaterial {
   private static final DataParameter<Integer> ROTATION;
   private UUID ownerID = null;
   private EntityPlayer owner = null;
   private Vec3d homePos = null;

   public EntityBaseCannon(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.75F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.func_184224_h(true);
      this.field_70765_h = null;
      this.field_70767_i = null;
      this.field_70180_af.func_187214_a(ROTATION, -1);
   }

   public void setHomePos(Vec3d homePos) {
      this.homePos = homePos;
   }

   protected void func_184651_r() {
   }

   public int getRotationMulti() {
      return (Integer)this.field_70180_af.func_187225_a(ROTATION);
   }

   public float getRotation() {
      return (float)((double)(Integer)this.field_70180_af.func_187225_a(ROTATION) * Math.PI / (double)8.0F);
   }

   public void setRotation(int i) {
      this.field_70180_af.func_187227_b(ROTATION, i);
   }

   public void setOwner(EntityPlayer play) {
      this.owner = play;
   }

   public EntityPlayer getOwner() {
      return this.owner;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      this.field_70177_z = 0.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.homePos != null && !this.func_174791_d().equals(this.homePos)) {
            this.func_70634_a(this.homePos.field_72450_a, this.homePos.field_72448_b, this.homePos.field_72449_c);
         }

         if (this.owner == null && this.ownerID != null) {
            EntityPlayer player = this.field_70170_p.func_152378_a(this.ownerID);
            if (player != null) {
               this.owner = player;
            }
         }

         if (this.field_70173_aa >= 900) {
            this.func_70106_y();
         }
      }

   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      if (this.owner != null) {
         compound.func_186854_a("ownerID", this.owner.func_110124_au());
      }

      if (this.homePos != null) {
         compound.func_74780_a("homeX", this.homePos.field_72450_a);
         compound.func_74780_a("homeY", this.homePos.field_72448_b);
         compound.func_74780_a("homeZ", this.homePos.field_72449_c);
      }

   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_186855_b("ownerID")) {
         this.ownerID = compound.func_186857_a("ownerID");
      }

      if (compound.func_74764_b("homeX")) {
         this.homePos = new Vec3d(compound.func_74769_h("homeX"), compound.func_74769_h("homeY"), compound.func_74769_h("homeZ"));
      } else {
         this.homePos = this.func_174791_d();
      }

   }

   protected boolean func_184645_a(EntityPlayer player, EnumHand hand) {
      if (!this.field_70170_p.field_72995_K && this.owner != null && player.func_110124_au().equals(this.owner.func_110124_au())) {
         if (player.func_70093_af()) {
            this.func_70106_y();
         } else {
            int rotation = this.getRotationMulti();
            ++rotation;
            if (rotation == 16) {
               rotation = 0;
            }

            this.setRotation(rotation);
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GEAR_MACHINE, SoundCategory.PLAYERS, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
         }
      }

      return true;
   }

   public boolean func_70067_L() {
      return true;
   }

   static {
      ROTATION = EntityDataManager.func_187226_a(EntityBaseCannon.class, DataSerializers.field_187192_b);
   }
}
