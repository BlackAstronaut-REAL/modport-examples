package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityXSonicAttack extends EntityBaseThrowable {
   public EntityXSonicAttack(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntityXSonicAttack(World worldIn, EntityLivingBase entityIn) {
      super(worldIn, entityIn);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntityXSonicAttack(World worldIn, double x, double y, double z) {
      super(worldIn, x, y, z);
      this.func_70105_a(1.0F, 1.0F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K && result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g != this.getSecondaryThrower() && result.field_72308_g instanceof EntityLivingBase) {
         IMaxAttack.dealTrueDamage(this, (EntityLivingBase)result.field_72308_g, ((EntityLivingBase)result.field_72308_g).func_110138_aP());
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
