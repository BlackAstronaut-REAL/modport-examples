package xol.lostinfinity.util.math;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Rotations;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.util.vector.Quaternion;

public class LMath {
   public static final float DEG2RAD = ((float)Math.PI / 180F);
   public static final float RAD2DEG = 57.29578F;
   public static final float PI = (float)Math.PI;

   public static float fastSqrt(float value) {
      return (float)((double)1.0F / MathHelper.func_181161_i((double)value));
   }

   public static double fastSqrt(double value) {
      return (double)1.0F / MathHelper.func_181161_i(value);
   }

   public static Vec3d getCenter(AxisAlignedBB boundingBox) {
      return new Vec3d(boundingBox.field_72340_a + (boundingBox.field_72336_d - boundingBox.field_72340_a) * (double)0.5F, boundingBox.field_72338_b + (boundingBox.field_72337_e - boundingBox.field_72338_b) * (double)0.5F, boundingBox.field_72339_c + (boundingBox.field_72334_f - boundingBox.field_72339_c) * (double)0.5F);
   }

   public static double getDistanceSquaredToAABB(Vec3d start, AxisAlignedBB boundingBox) {
      Vec3d delta = start.func_178788_d(getCenter(boundingBox));
      double sizeX = boundingBox.field_72336_d - boundingBox.field_72340_a;
      double sizeY = boundingBox.field_72337_e - boundingBox.field_72338_b;
      double sizeZ = boundingBox.field_72334_f - boundingBox.field_72339_c;
      Vec3d q = new Vec3d(Math.max(Math.abs(delta.field_72450_a) - sizeX / (double)2.0F, (double)0.0F), Math.max(Math.abs(delta.field_72448_b) - sizeY / (double)2.0F, (double)0.0F), Math.max(Math.abs(delta.field_72449_c) - sizeZ / (double)2.0F, (double)0.0F));
      return q.func_189985_c();
   }

   public static boolean isAABBWithinDistance(Vec3d start, AxisAlignedBB boundingBox, double maxDistance) {
      return getDistanceSquaredToAABB(start, boundingBox) < maxDistance * maxDistance;
   }

   public static boolean isAABBWithinDistance(Vec3d start, Vec3d direction, AxisAlignedBB boundingBox, double maxDistance) {
      double startX = start.field_72450_a;
      double startY = start.field_72448_b;
      double startZ = start.field_72449_c;
      Vec3d dir = fastNormalize(direction);
      double dirX = dir.field_72450_a;
      double dirY = dir.field_72448_b;
      double dirZ = dir.field_72449_c;
      double divX = (double)1.0F / dirX;
      double divY = (double)1.0F / dirY;
      double divZ = (double)1.0F / dirZ;
      double tMin;
      double tMax;
      if (dirX >= (double)0.0F) {
         tMin = (boundingBox.field_72340_a - startX) * divX;
         tMax = (boundingBox.field_72336_d - startX) * divX;
      } else {
         tMin = (boundingBox.field_72336_d - startX) * divX;
         tMax = (boundingBox.field_72340_a - startX) * divX;
      }

      double tyMin;
      double tyMax;
      if (dirY >= (double)0.0F) {
         tyMin = (boundingBox.field_72338_b - startY) * divY;
         tyMax = (boundingBox.field_72337_e - startY) * divY;
      } else {
         tyMin = (boundingBox.field_72337_e - startY) * divY;
         tyMax = (boundingBox.field_72338_b - startY) * divY;
      }

      if (!(tMin > tyMax) && !(tMax < tyMin)) {
         if (tyMin > tMin) {
            tMin = tyMin;
         }

         if (tyMax < tMax) {
            tMax = tyMax;
         }

         double tzMin;
         double tzMax;
         if (dirZ >= (double)0.0F) {
            tzMin = (boundingBox.field_72339_c - startZ) * divZ;
            tzMax = (boundingBox.field_72334_f - startZ) * divZ;
         } else {
            tzMin = (boundingBox.field_72334_f - startZ) * divZ;
            tzMax = (boundingBox.field_72339_c - startZ) * divZ;
         }

         if (!(tMin > tzMax) && !(tMax < tzMin)) {
            if (tzMin > tMin) {
               tMin = tzMin;
            }

            if (tzMax < tMax) {
               tMax = tzMax;
            }

            if (tMax < (double)0.0F) {
               return false;
            } else {
               return !(tMin > maxDistance);
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static float degreeDifference(float a, float b) {
      return MathHelper.func_76142_g(b - a);
   }

   public static Quaternion fromRotations(Rotations rotations) {
      return fromEulerRadian(rotations.func_179415_b() * ((float)Math.PI / 180F), rotations.func_179416_c() * ((float)Math.PI / 180F), rotations.func_179413_d() * ((float)Math.PI / 180F));
   }

   public static Quaternion fromEulerDegree(float x, float y, float z) {
      return fromEulerRadian(x * ((float)Math.PI / 180F), y * ((float)Math.PI / 180F), z * ((float)Math.PI / 180F));
   }

   public static Quaternion fromEulerRadian(float rX, float rY, float rZ) {
      float sX = MathHelper.func_76126_a(0.5F * -rX);
      float cX = MathHelper.func_76134_b(0.5F * -rX);
      float sY = MathHelper.func_76126_a(0.5F * rY);
      float cY = MathHelper.func_76134_b(0.5F * rY);
      float sZ = MathHelper.func_76126_a(0.5F * rZ);
      float cZ = MathHelper.func_76134_b(0.5F * rZ);
      return new Quaternion(sX * cY * cZ + cX * sY * sZ, cX * sY * cZ - sX * cY * sZ, sX * sY * cZ + cX * cY * sZ, cX * cY * cZ - sX * sY * sZ);
   }

   public static Rotations toEulerAngle(Quaternion quaternion) {
      double x2 = (double)(quaternion.x + quaternion.x);
      double y2 = (double)(quaternion.y + quaternion.y);
      double z2 = (double)(quaternion.z + quaternion.z);
      double xx = (double)quaternion.x * x2;
      double xy = (double)quaternion.x * y2;
      double xz = (double)quaternion.x * z2;
      double yy = (double)quaternion.y * y2;
      double yz = (double)quaternion.y * z2;
      double zz = (double)quaternion.z * z2;
      double wx = (double)quaternion.w * x2;
      double wy = (double)quaternion.w * y2;
      double wz = (double)quaternion.w * z2;
      double m11 = (double)1.0F - (yy + zz);
      double m12 = xy + wz;
      double m21 = xy - wz;
      double m22 = (double)1.0F - (xx + zz);
      double m31 = xz + wy;
      double m32 = yz - wx;
      double m33 = (double)1.0F - (xx + yy);
      double y = Math.asin(-MathHelper.func_151237_a(m31, (double)-1.0F, (double)1.0F));
      double x;
      double z;
      if (Math.abs(m31) < 0.9999999) {
         x = MathHelper.func_181159_b(m32, m33);
         z = MathHelper.func_181159_b(m21, m11);
      } else {
         x = (double)0.0F;
         z = MathHelper.func_181159_b(-m12, m22);
      }

      return new Rotations((float)x * 57.29578F, (float)y * 57.29578F, (float)z * 57.29578F);
   }

   public static Quaternion globalRotate(Quaternion origin, Quaternion delta) {
      return Quaternion.mul(origin, delta, (Quaternion)null);
   }

   public static Quaternion localRotate(Quaternion origin, Quaternion delta) {
      return Quaternion.mul(delta, origin, (Quaternion)null);
   }

   public static Rotations toPitchYaw(Vec3d dir) {
      double hMagnitude = fastSqrt(dir.field_72450_a * dir.field_72450_a + dir.field_72449_c * dir.field_72449_c);
      float pitch = (float)MathHelper.func_181159_b(-dir.field_72448_b, hMagnitude) * 57.29578F;
      float yaw = (float)MathHelper.func_181159_b(-dir.field_72450_a, dir.field_72449_c) * 57.29578F;
      return new Rotations(pitch, yaw, 0.0F);
   }

   public static Vec3d toLookVec(float pitch, float yaw) {
      float f = MathHelper.func_76134_b(-yaw * ((float)Math.PI / 180F) - (float)Math.PI);
      float f1 = MathHelper.func_76126_a(-yaw * ((float)Math.PI / 180F) - (float)Math.PI);
      float f2 = -MathHelper.func_76134_b(-pitch * ((float)Math.PI / 180F));
      float f3 = MathHelper.func_76126_a(-pitch * ((float)Math.PI / 180F));
      return new Vec3d((double)(f1 * f2), (double)f3, (double)(f * f2));
   }

   public static byte rotToByte(float rot) {
      return (byte)((int)(rot * 0.7111111F));
   }

   public static float byteToRot(byte rot) {
      return (float)rot * 1.40625F;
   }

   public static float degreeLerp(float start, float end, double ratio) {
      return (float)((double)start + (double)degreeDifference(start, end) * ratio);
   }

   public static Vec3d lerp(Vec3d start, Vec3d end, double ratio) {
      return new Vec3d(MathHelper.func_151238_b(start.field_72450_a, end.field_72450_a, ratio), MathHelper.func_151238_b(start.field_72448_b, end.field_72448_b, ratio), MathHelper.func_151238_b(start.field_72449_c, end.field_72449_c, ratio));
   }

   public static Rotations lerp(Rotations a, Rotations b, double t) {
      return new Rotations(degreeLerp(a.func_179415_b(), b.func_179415_b(), t), degreeLerp(a.func_179416_c(), b.func_179416_c(), t), degreeLerp(a.func_179413_d(), b.func_179413_d(), t));
   }

   public static float lerp(float a, float b, double aT, double bT) {
      return (float)(aT * (double)a + bT * (double)b);
   }

   public static Quaternion lerp(Quaternion a, Quaternion b, double aT, double bT) {
      return (new Quaternion(lerp(a.x, b.x, aT, bT), lerp(a.y, b.y, aT, bT), lerp(a.z, b.z, aT, bT), lerp(a.w, b.w, aT, bT))).normalise((Quaternion)null);
   }

   public static Quaternion onlerp(Quaternion a, Quaternion b, double t) {
      float ca = Quaternion.dot(a, b);
      t = (double)aprox(ca, (float)t);
      return lerp(a, b, (double)1.0F - t, ca > 0.0F ? t : -t);
   }

   public static Rotations slerp(Rotations a, Rotations b, double t) {
      return toEulerAngle(onlerp(fromRotations(a), fromRotations(b), t));
   }

   public static String toString(Rotations angle) {
      return String.format("[%s, %s, %s]", angle.func_179415_b(), angle.func_179416_c(), angle.func_179413_d());
   }

   public static double fastLength(Vec3d vector) {
      double lSqr = vector.func_189985_c();
      return lSqr * MathHelper.func_181161_i(lSqr);
   }

   public static double fastLength(double x, double y, double z) {
      double lSqr = x * x + y * y + z * z;
      return lSqr * MathHelper.func_181161_i(lSqr);
   }

   public static Vec3d fastNormalize(Vec3d vector) {
      return vector.func_186678_a(MathHelper.func_181161_i(vector.func_189985_c()));
   }

   public static Vec3d getEntityMiddle(Entity entity) {
      return new Vec3d(entity.field_70165_t, entity.field_70163_u + (double)(entity.field_70131_O / 2.0F), entity.field_70161_v);
   }

   public static double trig01(double value) {
      return (value + (double)1.0F) * (double)0.5F;
   }

   private static float aprox(float ca, float r) {
      float diff = Math.abs(ca);
      float a = 1.0904F + diff * (-3.2452F + diff * (3.55645F - diff * 1.43519F));
      float b = 0.848013F + diff * (-1.06021F + diff * 0.215638F);
      float k = a * (r - 0.5F) * (r - 0.5F) + b;
      return r + r * (r - 0.5F) * (r - 1.0F) * k;
   }
}
