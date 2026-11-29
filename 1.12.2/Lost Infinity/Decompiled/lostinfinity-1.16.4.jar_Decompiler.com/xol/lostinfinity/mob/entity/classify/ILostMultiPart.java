package xol.lostinfinity.mob.entity.classify;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.util.DamageSource;

public interface ILostMultiPart extends IEntityMultiPart {
   default boolean func_70965_a(MultiPartEntityPart dragonPart, DamageSource source, float damage) {
      return false;
   }

   boolean attackEntityFromPart(EntityLivingBase var1, DamageSource var2, float var3);
}
