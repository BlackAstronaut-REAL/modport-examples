package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.misc.EntityDroid;

public class EntityDroidZapper extends EntityBaseThrowable {
   private boolean make_aggro = true;

   public EntityDroidZapper(World par1World) {
      super(par1World);
   }

   public EntityDroidZapper(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public void setAttacking(boolean aggro) {
      this.make_aggro = aggro;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         for(EntityDroid droid : this.field_70170_p.func_72872_a(EntityDroid.class, this.func_174813_aQ().func_72314_b((double)30.0F, (double)30.0F, (double)30.0F))) {
            droid.func_70634_a(this.field_70165_t - (double)1.0F + this.field_70146_Z.nextDouble() * (double)2.0F, this.field_70163_u + (double)0.5F, this.field_70161_v - (double)1.0F + this.field_70146_Z.nextDouble() * (double)2.0F);
            droid.setAggressive(this.make_aggro);
         }

         this.func_70106_y();
      }

      this.func_184185_a(SoundInit.LARGE_TELEPORT, 1.0F, 1.0F);
   }

   protected float func_70185_h() {
      return 0.05F;
   }
}
