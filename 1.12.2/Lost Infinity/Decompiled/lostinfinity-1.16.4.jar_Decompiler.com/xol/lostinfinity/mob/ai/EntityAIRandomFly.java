package xol.lostinfinity.mob.ai;

import java.util.Random;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityMoveHelper;

public class EntityAIRandomFly extends EntityAIBase {
   private final EntityLiving parentEntity;

   public EntityAIRandomFly(EntityLiving ghast) {
      this.parentEntity = ghast;
      this.func_75248_a(1);
   }

   public boolean func_75250_a() {
      EntityMoveHelper entitymovehelper = this.parentEntity.func_70605_aq();
      if (!entitymovehelper.func_75640_a()) {
         return true;
      } else {
         double d0 = entitymovehelper.func_179917_d() - this.parentEntity.field_70165_t;
         double d1 = entitymovehelper.func_179919_e() - this.parentEntity.field_70163_u;
         double d2 = entitymovehelper.func_179918_f() - this.parentEntity.field_70161_v;
         double d3 = d0 * d0 + d1 * d1 + d2 * d2;
         return d3 < (double)1.0F || d3 > (double)3600.0F;
      }
   }

   public boolean func_75253_b() {
      return false;
   }

   public void func_75249_e() {
      Random random = this.parentEntity.func_70681_au();
      double d0 = this.parentEntity.field_70165_t + (double)((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
      double d1 = this.parentEntity.field_70163_u + (double)((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
      double d2 = this.parentEntity.field_70161_v + (double)((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
      this.parentEntity.func_70605_aq().func_75642_a(d0, d1, d2, (double)1.0F);
   }
}
