package xol.lostinfinity.mob.entity.classify;

import net.minecraft.entity.Entity;

public interface IRelay<T extends Entity> {
   T getRelay();

   void setId(int var1);

   int getId();

   void setPos(double var1, double var3, double var5, float var7, float var8);

   double getX();

   double getY();

   double getZ();

   float getYaw();

   float getPitch();
}
