package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityGalaxyBomb extends EntityBaseThrowable {
   private float grav = 0.030000001F;
   private static final DataParameter<Byte> TYPE;

   public EntityGalaxyBomb(World par1World) {
      super(par1World);
   }

   public EntityGalaxyBomb(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityGalaxyBomb(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(TYPE, (byte)0);
   }

   public void setGravity(Float g) {
      this.grav = g;
   }

   public byte getForm() {
      return (Byte)this.field_70180_af.func_187225_a(TYPE);
   }

   public void setForm(byte f) {
      this.field_70180_af.func_187227_b(TYPE, f);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("WepType", this.getForm());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setForm(tag.func_74771_c("WepType"));
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_85052_h() != null) {
            EntityLivingBase attacker = this.func_85052_h();
            this.field_70170_p.func_72876_a((Entity)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0F, false);

            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F))) {
               switch (this.getForm()) {
                  case 0:
                     if (attacker.func_110143_aJ() >= 4.0F * (attacker.func_110138_aP() / 5.0F)) {
                        IMaxAttack.dealMaxHealth(this, target, 20, 3.0F);
                     }
                     break;
                  case 1:
                     if (target.func_110143_aJ() <= target.func_110138_aP() / 2.0F) {
                        IMaxAttack.dealMaxHealth(this, target, 10);
                     }
                     break;
                  case 2:
                     if (target.func_110143_aJ() >= target.func_110138_aP() / 2.0F) {
                        IMaxAttack.dealMaxHealth(this, target, 10);
                     }
                     break;
                  case 3:
                     if (attacker.func_110143_aJ() <= attacker.func_110138_aP() / 5.0F) {
                        IMaxAttack.dealMaxHealth(this, target, 5);
                     }
               }
            }
         }

         this.func_70106_y();
      }

      this.circle();
   }

   protected float func_70185_h() {
      return this.grav;
   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         EnumParticleTypes particle = EnumParticleTypes.SMOKE_LARGE;
         switch (this.getForm()) {
            case 0:
               particle = EnumParticleTypes.WATER_WAKE;
               break;
            case 1:
               particle = EnumParticleTypes.SPELL_WITCH;
               break;
            case 2:
               particle = EnumParticleTypes.TOTEM;
               break;
            case 3:
               particle = EnumParticleTypes.DRIP_LAVA;
         }

         for(int par = 0; par < 5; ++par) {
            this.field_70170_p.func_175688_a(particle, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   private void circle() {
      if (this.field_70170_p.field_72995_K && this.field_70173_aa > 5) {
         for(double i = (double)0.0F; i <= (Math.PI * 2D); i += (Math.PI / 10D)) {
            for(double a = (double)0.0F; a <= (double)360.0F; a += (Math.PI / 10D)) {
               double r = (double)2.0F;
               double x = r * Math.cos(a) * Math.sin(i);
               double y = r * Math.cos(i);
               double z = r * Math.sin(a) * Math.sin(i);
               double newX = this.func_174791_d().field_72450_a + x;
               double newY = this.func_174791_d().field_72448_b - y;
               double newZ = this.func_174791_d().field_72449_c + z;
               Vec3d newVec = (new Vec3d(newX, newY, newZ)).func_178788_d(this.func_174791_d()).func_186678_a((double)0.5F);
               this.field_70170_p.func_190523_a(EnumParticleTypes.FLAME.func_179348_c(), newX, newY, newZ, newVec.field_72450_a, newVec.field_72448_b, newVec.field_72449_c, new int[0]);
            }
         }
      }

   }

   static {
      TYPE = EntityDataManager.func_187226_a(EntityGalaxyBomb.class, DataSerializers.field_187191_a);
   }
}
