package xol.lostinfinity.mob.entity.minion.andromeda;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.common.events.EventsClientRender;
import xol.lostinfinity.common.packets.LostInfinityPacketHandler;
import xol.lostinfinity.common.packets.clientbound.PacketSyncParts;
import xol.lostinfinity.mob.entity.classify.IKnockbackImmunity;
import xol.lostinfinity.mob.entity.classify.IRelay;
import xol.lostinfinity.mob.entity.minion.EntityMinion;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.math.LMath;

public class EntityAndromedaSegment extends EntityMinion implements IKnockbackImmunity, IRelay<EntityAndromedaController> {
   protected EntityAndromedaController controller;
   protected EntityAndromedaSegment parentSegment;
   protected int id;
   protected float dWidth;
   protected float dHeight;
   protected float dSocketOffset;
   protected float dOriginDistance;
   protected int size = 1;
   protected float socketOffset;
   protected float originDistance;
   protected float segmentMaxPitch;
   protected float segmentMaxYaw;
   protected boolean hasSyncedOnce = false;
   protected boolean awaitSync;
   protected double syncX;
   protected double syncY;
   protected double syncZ;
   protected float syncYaw;
   protected float syncPitch;

   public EntityAndromedaSegment(World worldIn, EntityAndromedaController controller, EntityAndromedaSegment parentSegment) {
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
      this.field_70158_ak = true;
      this.field_70145_X = true;
      if (worldIn.field_72995_K) {
         EventsClientRender.renderForce.put(this.func_145782_y(), this);
      }

   }

   public float getKnockbackResistance(CustomDamageResult damageResult) {
      return 1.0F;
   }

   protected void updatePosition() {
      if (this.id <= 0 || this.parentSegment != null) {
         if (this.awaitSync) {
            this.awaitSync = false;
            this.func_70080_a(this.syncX, this.syncY, this.syncZ, this.syncYaw, this.syncPitch);
            this.hasSyncedOnce = true;
         } else {
            this.move(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         }

         if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 3 == 0) {
            PacketSyncParts syncParts = new PacketSyncParts(this);
            LostInfinityPacketHandler.INSTANCE.sendToAllTracking(syncParts, this.controller);
         }

      }
   }

   protected void move(double x, double y, double z) {
      Vec3d parentPos = this.parentSegment.getSocketPosition();
      Vec3d dir = LMath.fastNormalize(parentPos.func_178786_a(x, y, z));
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

   protected Vec3d getSocketPosition() {
      return this.func_174791_d().func_178787_e(this.func_70040_Z().func_186678_a((double)(-this.socketOffset)));
   }

   protected void cleanUp() {
      this.controller = null;
      this.parentSegment = null;
   }

   public boolean func_70072_I() {
      return false;
   }

   public boolean func_180799_ab() {
      return false;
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
      return this.field_70131_O;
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

   public boolean func_70112_a(double distance) {
      return distance < (double)65536.0F;
   }

   public void func_70636_d() {
   }

   public boolean shouldRender() {
      return this.hasSyncedOnce;
   }

   public EntityAndromedaController getRelay() {
      return this.controller;
   }

   public void setId(int id) {
      this.id = id;
   }

   public int getId() {
      return this.id;
   }

   public void setPos(double x, double y, double z, float yaw, float pitch) {
      this.syncX = x;
      this.syncY = y;
      this.syncZ = z;
      this.syncYaw = yaw;
      this.syncPitch = pitch;
      this.awaitSync = true;
   }

   public double getX() {
      return this.field_70165_t;
   }

   public double getY() {
      return this.field_70163_u;
   }

   public double getZ() {
      return this.field_70161_v;
   }

   public float getYaw() {
      return this.field_70177_z;
   }

   public float getPitch() {
      return this.field_70125_A;
   }

   public EntityAndromedaController getController() {
      return this.controller;
   }

   public static class Head extends EntityAndromedaSegment {
      public Head(World worldIn, EntityAndromedaController controller) {
         super(worldIn, controller, (EntityAndromedaSegment)null);
      }

      protected void move(double x, double y, double z) {
         Vec3d parentPos = this.controller.func_174791_d();
         Vec3d dir = LMath.fastNormalize(parentPos.func_178786_a(x, y, z));
         double hMagnitude = LMath.fastSqrt(dir.field_72450_a * dir.field_72450_a + dir.field_72449_c * dir.field_72449_c);
         float pitch = (float)MathHelper.func_181159_b(-dir.field_72448_b, hMagnitude) * 57.29578F;
         float yaw = (float)MathHelper.func_181159_b(-dir.field_72450_a, dir.field_72449_c) * 57.29578F;
         dir = dir.func_186678_a((double)(-this.originDistance));
         this.func_70080_a(parentPos.field_72450_a + dir.field_72450_a, parentPos.field_72448_b + dir.field_72448_b, parentPos.field_72449_c + dir.field_72449_c, yaw, pitch);
      }
   }

   public static class Tail extends EntityAndromedaSegment {
      public Tail(World worldIn, EntityAndromedaController controller, EntityAndromedaSegment parentSegment) {
         super(worldIn, controller, parentSegment);
      }
   }
}
