package danger.orespawn;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class MyEntityAIJealousy extends MyEntityAINearestAttackableTarget {
   private EntityTameable theTameable;

   public MyEntityAIJealousy(EntityTameable par1EntityTameable, Class par2Class, float par3, int par4, boolean par5) {
      super(par1EntityTameable, par2Class, par3, par4, par5);
      this.theTameable = par1EntityTameable;
   }

   public boolean func_75250_a() {
      EntityTameable te = (EntityTameable)this.taskOwner;
      Girlfriend gf = null;
      Boyfriend bf = null;
      EntityLivingBase ep = null;
      if (te == null) {
         return false;
      } else if (!te.func_70909_n()) {
         return false;
      } else if (te.func_70906_o()) {
         return false;
      } else if (!super.func_75250_a()) {
         return false;
      } else {
         Entity victim = this.targetEntity;
         if (victim == null) {
            return false;
         } else {
            if (te instanceof Girlfriend) {
               if (victim instanceof Girlfriend) {
                  gf = (Girlfriend)victim;
                  if (gf.func_70909_n()) {
                     return false;
                  }
               }
            } else if (victim instanceof Boyfriend) {
               bf = (Boyfriend)victim;
               if (bf.func_70909_n()) {
                  return false;
               }
            }

            ep = te.func_70902_q();
            return ep != null;
         }
      }
   }
}
