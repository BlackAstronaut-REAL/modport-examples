package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityPiercingShot extends EntityBaseThrowable {
   private List<EntityLivingBase> hitCreatures = new ArrayList();

   public EntityPiercingShot(World par1World) {
      super(par1World);
   }

   public EntityPiercingShot(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K && result.field_72313_a == Type.BLOCK) {
         System.out.println(this.hitCreatures.size());

         for(EntityLivingBase hit : this.hitCreatures) {
            if (hit != null) {
               IMaxAttack.dealMaxHealth(this, hit, 10, (float)(6 + 3 * (this.hitCreatures.size() - 1)));
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.02F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(ParticleInit.LASER_FIZZLE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      } else {
         for(EntityLivingBase near_creature : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)0.5F))) {
            if (!this.hitCreatures.contains(near_creature)) {
               this.hitCreatures.add(near_creature);
            }
         }
      }

   }
}
