package xol.lostinfinity.mob.entity.minion.old_andromeda;

import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.minion.EntityMinion;
import xol.lostinfinity.util.math.LMath;

public class OldAndromedaSegment extends EntityMinion {
   protected final OldAndromedaController controller;
   protected final OldAndromedaSegment parentSegment;
   protected float dWidth;
   protected float dHeight;
   protected float dSocketOffset;
   protected float dOriginDistance;
   protected int size = 1;
   protected float socketOffset;
   protected float originDistance;
   protected float segmentMaxPitch;
   protected float segmentMaxYaw;

   public OldAndromedaSegment(World worldIn, OldAndromedaController controller, OldAndromedaSegment parentSegment) {
      super(worldIn);
      this.controller = controller;
      this.parentSegment = parentSegment;
      this.func_70105_a(1.0F, 1.0F);
      this.dWidth = this.field_70130_N;
      this.dHeight = this.field_70131_O;
      this.dSocketOffset = 0.5F;
      this.socketOffset = this.dSocketOffset;
      this.dOriginDistance = 0.5F;
      this.originDistance = this.dOriginDistance;
      this.segmentMaxPitch = 60.0F;
      this.segmentMaxYaw = 60.0F;
   }

   protected void updatePosition() {
      if (this.parentSegment != null && !this.parentSegment.field_70128_L) {
         Vec3d parentPos = this.parentSegment.getSocketPosition();
         Vec3d dir = LMath.fastNormalize(parentPos.func_178786_a(this.field_70165_t, this.field_70163_u, this.field_70161_v));
         if (dir.func_189985_c() != (double)0.0F) {
            double hMagnitude = LMath.fastSqrt(dir.field_72450_a * dir.field_72450_a + dir.field_72449_c * dir.field_72449_c);
            float pitch = (float)MathHelper.func_181159_b(-dir.field_72448_b, hMagnitude) * 57.29578F;
            float parentPitch = this.parentSegment.field_70125_A;
            pitch = parentPitch + MathHelper.func_76131_a(LMath.degreeDifference(parentPitch, pitch), -this.segmentMaxPitch, this.segmentMaxPitch);
            pitch = (float)MathHelper.func_151238_b((double)pitch, (double)parentPitch, 0.02);
            float yaw = (float)MathHelper.func_181159_b(-dir.field_72450_a, dir.field_72449_c) * 57.29578F;
            float parentYaw = this.parentSegment.field_70177_z;
            yaw = parentYaw + MathHelper.func_76131_a(LMath.degreeDifference(parentYaw, yaw), -this.segmentMaxYaw, this.segmentMaxYaw);
            yaw = (float)MathHelper.func_151238_b((double)yaw, (double)parentYaw, 0.02);
            dir = Vec3d.func_189986_a(pitch, yaw).func_186678_a((double)(-this.originDistance));
            this.func_70080_a(parentPos.field_72450_a + dir.field_72450_a, parentPos.field_72448_b + dir.field_72448_b, parentPos.field_72449_c + dir.field_72449_c, yaw, pitch);
         }
      }
   }

   protected Vec3d getSocketPosition() {
      return this.func_174791_d().func_178787_e(this.func_70040_Z().func_186678_a((double)(-this.socketOffset)));
   }

   public void func_70080_a(double x, double y, double z, float yaw, float pitch) {
      this.field_70169_q = this.field_70165_t;
      this.field_70167_r = this.field_70163_u;
      this.field_70166_s = this.field_70161_v;
      this.field_70165_t = x;
      this.field_70163_u = y;
      this.field_70161_v = z;
      this.field_70126_B = this.field_70177_z;
      this.field_70127_C = this.field_70125_A;
      this.field_70758_at = this.field_70759_as;
      this.field_70760_ar = this.field_70761_aq;
      this.field_70177_z = yaw;
      this.field_70759_as = yaw;
      this.field_70761_aq = yaw;
      this.field_70125_A = pitch;
      if (!this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_72964_e((int)Math.floor(this.field_70165_t) >> 4, (int)Math.floor(this.field_70161_v) >> 4);
      }

      this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
      this.func_70101_b(yaw, pitch);
   }

   public float func_70047_e() {
      return this.field_70131_O / 2.0F;
   }

   public void setSize(int size) {
      this.size = size;
      this.func_70105_a(this.dWidth * (float)size, this.dHeight * (float)size);
      this.socketOffset = this.dSocketOffset * (float)size;
      this.originDistance = this.dOriginDistance * (float)size;
   }

   public float func_70603_bj() {
      return (float)this.size;
   }

   public void func_70636_d() {
   }

   public boolean shouldRender() {
      return this.controller == null || this.controller.isActive() || this.controller.getOwner() != Minecraft.func_71410_x().field_71439_g || Minecraft.func_71410_x().field_71474_y.field_74320_O != 0;
   }

   public static class Head extends OldAndromedaSegment {
      public Head(World worldIn, OldAndromedaController controller) {
         super(worldIn, controller, (OldAndromedaSegment)null);
         this.dSocketOffset = 0.4375F;
         this.dOriginDistance = 0.4375F;
      }

      protected void updatePosition() {
         Vec3d parentPos = this.controller.func_174791_d();
         Vec3d dir = LMath.fastNormalize(parentPos.func_178786_a(this.field_70165_t, this.field_70163_u, this.field_70161_v));
         double hMagnitude = LMath.fastSqrt(dir.field_72450_a * dir.field_72450_a + dir.field_72449_c * dir.field_72449_c);
         float pitch = (float)MathHelper.func_181159_b(-dir.field_72448_b, hMagnitude) * 57.29578F;
         float yaw = (float)MathHelper.func_181159_b(-dir.field_72450_a, dir.field_72449_c) * 57.29578F;
         dir = dir.func_186678_a((double)(-this.originDistance));
         this.func_70080_a(parentPos.field_72450_a + dir.field_72450_a, parentPos.field_72448_b + dir.field_72448_b, parentPos.field_72449_c + dir.field_72449_c, yaw, pitch);
      }
   }

   public static class Tail extends OldAndromedaSegment {
      public Tail(World worldIn, OldAndromedaController controller, OldAndromedaSegment parentSegment) {
         super(worldIn, controller, parentSegment);
         this.func_70105_a(1.375F, 1.0F);
         this.dSocketOffset = 0.9375F;
         this.dOriginDistance = 0.9375F;
      }
   }
}
