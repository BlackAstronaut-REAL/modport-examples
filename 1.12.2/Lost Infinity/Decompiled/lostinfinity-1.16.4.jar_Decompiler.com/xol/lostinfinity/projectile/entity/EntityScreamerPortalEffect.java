package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;

public class EntityScreamerPortalEffect extends Entity {
   private float growth = 0.0F;
   private float rotation = 0.0F;
   float angle = 0.0F;

   public float getGrowth() {
      return this.growth;
   }

   public float getRotation() {
      return this.rotation;
   }

   public EntityScreamerPortalEffect(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 0.5F);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70173_aa < 70) {
         this.growth += 0.2F;
      }

      this.rotation += 0.2F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa >= 200) {
            this.func_70106_y();
         }
      } else {
         for(int i = 0; i < 4; ++i) {
            float growthDist = this.growth * 1.06F;
            this.angle += 0.15F;
            double velocity_x = (double)growthDist * Math.cos((double)this.angle);
            double velocity_z = (double)growthDist * Math.sin((double)this.angle);
            this.field_70170_p.func_175688_a(ParticleInit.GLOOM_SPELL, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u, this.field_70161_v + velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      }

   }

   protected void func_70088_a() {
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }
}
