package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.boss.EntityPuzzleMaster;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityPuzzleMasterArrow extends EntityBaseThrowable {
   public EntityPuzzleMasterArrow(World par1World) {
      super(par1World);
   }

   public EntityPuzzleMasterArrow(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase && !(result.field_72308_g instanceof EntityPuzzleMaster)) {
            IMaxAttack.dealTrueDamage(this, (EntityLivingBase)result.field_72308_g, ((EntityLivingBase)result.field_72308_g).func_110138_aP() * 0.95F);
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
