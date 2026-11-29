package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class EntityCarrierProjectile extends EntityBaseThrowable {
   private static final DataParameter<Byte> TYPE;
   private static final DataParameter<Byte> LIFETICKS;

   public EntityCarrierProjectile(World par1World) {
      super(par1World);
   }

   public EntityCarrierProjectile(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(TYPE, (byte)0);
      this.field_70180_af.func_187214_a(LIFETICKS, (byte)0);
   }

   public byte getForm() {
      return (Byte)this.field_70180_af.func_187225_a(TYPE);
   }

   public void setForm(byte f) {
      this.field_70180_af.func_187227_b(TYPE, f);
   }

   public byte getRemainingLife() {
      return (Byte)this.field_70180_af.func_187225_a(LIFETICKS);
   }

   public void setRemainingLife(byte f) {
      this.field_70180_af.func_187227_b(LIFETICKS, f);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("WepType", this.getForm());
      tag.func_74774_a("LifeTicks", this.getRemainingLife());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setForm(tag.func_74771_c("WepType"));
      this.setRemainingLife(tag.func_74771_c("LifeTicks"));
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         int life = this.getRemainingLife() - 1;
         if (life == 0) {
            if (this.getForm() == 0) {
               EntityFallingStar star = new EntityFallingStar(this.field_70170_p);
               star.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               star.setStartLoc(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               star.func_70186_c((this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, -0.1, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, 0.4F, 0.0F);
               star.setThrower(this.func_85052_h());
               this.field_70170_p.func_72838_d(star);
            } else if (this.getForm() == 1) {
               EntityComet comet = new EntityComet(this.field_70170_p);
               comet.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               comet.setStartLoc(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               comet.func_70186_c((this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, -0.1, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, 0.4F, 0.0F);
               comet.setThrower(this.func_85052_h());
               ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.LAVA, comet.field_70165_t, comet.field_70163_u, comet.field_70161_v, 2, this.field_70146_Z.nextDouble() * (double)3.0F, 0.3, this.field_70146_Z.nextDouble() * (double)3.0F, (double)0.15F, new int[0]);
               this.field_70170_p.func_72838_d(comet);
            }

            this.func_70106_y();
         } else {
            this.setRemainingLife((byte)life);
         }
      } else {
         for(int k = 0; k < 4; ++k) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_INSTANT, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   protected float func_70185_h() {
      return 0.020000001F;
   }

   protected void func_70184_a(RayTraceResult result) {
      this.setRemainingLife((byte)1);
   }

   static {
      TYPE = EntityDataManager.func_187226_a(EntityCarrierProjectile.class, DataSerializers.field_187191_a);
      LIFETICKS = EntityDataManager.func_187226_a(EntityCarrierProjectile.class, DataSerializers.field_187191_a);
   }
}
