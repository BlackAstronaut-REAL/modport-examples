package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.misc.EntityPickleMan;

public class EntityPicklePortal extends Entity {
   private float growth = 0.0F;
   private float rotation = 0.0F;
   float angle = 0.0F;
   private EntityPlayer creator = null;

   public float getGrowth() {
      return this.growth;
   }

   public float getRotation() {
      return this.rotation;
   }

   public void setCreator(EntityPlayer play) {
      this.creator = play;
   }

   public EntityPicklePortal(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 0.5F);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70173_aa < 40) {
         this.growth += 0.1F;
      }

      this.rotation += 0.2F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa >= 140) {
            this.func_70106_y();
         }

         if (this.field_70173_aa >= 48 && this.field_70173_aa <= 120 && this.field_70173_aa % 8 == 0 && this.creator != null) {
            EntityPickleMan pickle = new EntityPickleMan(this.field_70170_p);
            pickle.func_70107_b(this.field_70165_t - (double)0.5F + this.field_70146_Z.nextDouble(), this.field_70163_u, this.field_70161_v - (double)0.5F + this.field_70146_Z.nextDouble());
            pickle.func_70024_g((double)0.0F, this.field_70146_Z.nextDouble() * (double)1.5F - (double)0.75F, this.field_70146_Z.nextDouble() * (double)1.0F + (double)1.0F);
            pickle.field_70133_I = true;
            pickle.func_193101_c(this.creator);
            this.field_70170_p.func_72838_d(pickle);
            this.func_184185_a(SoundInit.CARTOON_APPEAR, 1.5F, 0.7F + 0.6F * this.field_70146_Z.nextFloat());
         }
      } else {
         for(int i = 0; i < 1; ++i) {
            float growthDist = this.growth * 1.06F;
            this.angle += 0.3F;
            double velocity_x = (double)growthDist * Math.cos((double)this.angle);
            double velocity_y = (double)growthDist * Math.sin((double)this.angle);
            this.field_70170_p.func_175688_a(ParticleInit.NATURE_DOT, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u + velocity_y / (double)2.0F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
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
