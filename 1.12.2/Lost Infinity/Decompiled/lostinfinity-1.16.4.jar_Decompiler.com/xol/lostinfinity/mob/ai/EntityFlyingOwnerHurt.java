package xol.lostinfinity.mob.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITarget;
import xol.lostinfinity.mob.entity.base.EntityFloatingTameable;

public class EntityFlyingOwnerHurt extends EntityAITarget {
   EntityFloatingTameable tameable;
   EntityLivingBase attacker;
   private int timestamp;

   public EntityFlyingOwnerHurt(EntityFloatingTameable theDefendingTameableIn) {
      super(theDefendingTameableIn, false);
      this.tameable = theDefendingTameableIn;
      this.func_75248_a(1);
   }

   public boolean func_75250_a() {
      if (!this.tameable.isTamed()) {
         return false;
      } else {
         EntityLivingBase entitylivingbase = this.tameable.getOwner();
         if (entitylivingbase == null) {
            return false;
         } else {
            this.attacker = entitylivingbase.func_70643_av();
            int i = entitylivingbase.func_142015_aE();
            return i != this.timestamp && this.func_75296_a(this.attacker, false) && this.tameable.shouldAttackEntity(this.attacker, entitylivingbase);
         }
      }
   }

   public void func_75249_e() {
      this.field_75299_d.func_70624_b(this.attacker);
      EntityLivingBase entitylivingbase = this.tameable.getOwner();
      if (entitylivingbase != null) {
         this.timestamp = entitylivingbase.func_142015_aE();
      }

      super.func_75249_e();
   }
}
