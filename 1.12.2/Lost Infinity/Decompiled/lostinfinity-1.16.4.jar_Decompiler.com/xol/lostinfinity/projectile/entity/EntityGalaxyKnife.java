package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityGalaxyKnife extends EntityBaseThrowable {
   private float grav = 0.030000001F;
   private boolean doubleDamage = false;
   private static final DataParameter<Byte> TYPE;

   public EntityGalaxyKnife(World par1World) {
      super(par1World);
   }

   public EntityGalaxyKnife(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityGalaxyKnife(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(TYPE, (byte)0);
   }

   public void setGravity(Float g) {
      this.grav = g;
   }

   public void setDouble() {
      this.doubleDamage = true;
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
         if (result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase) {
            EntityLivingBase attacker = this.func_85052_h();
            EntityLivingBase target = (EntityLivingBase)result.field_72308_g;
            int multi = this.doubleDamage ? 2 : 1;
            switch (this.getForm()) {
               case 0:
                  if (attacker.func_110143_aJ() >= 4.0F * (attacker.func_110138_aP() / 5.0F)) {
                     IMaxAttack.dealMaxHealth(this, target, 5, (float)multi);
                  }
                  break;
               case 1:
                  if (target.func_110143_aJ() <= target.func_110138_aP() / 2.0F) {
                     IMaxAttack.dealMaxHealth(this, target, 20, (float)(3 * multi));
                  }
                  break;
               case 2:
                  if (target.func_110143_aJ() >= target.func_110138_aP() / 2.0F) {
                     IMaxAttack.dealMaxHealth(this, target, 20, (float)(3 * multi));
                  }
                  break;
               case 3:
                  if (attacker.func_110143_aJ() <= attacker.func_110138_aP() / 5.0F) {
                     IMaxAttack.dealMaxHealth(this, target, 4, (float)multi);
                  }
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return this.grav;
   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         switch (this.getForm()) {
            case 0:
               this.field_70170_p.func_175688_a(ParticleInit.GALAXY_BLUE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               break;
            case 1:
               this.field_70170_p.func_175688_a(ParticleInit.GALAXY_PURPLE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               break;
            case 2:
               this.field_70170_p.func_175688_a(ParticleInit.GALAXY_GREEN, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               break;
            case 3:
               this.field_70170_p.func_175688_a(ParticleInit.GALAXY_YELLOW, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      }

   }

   static {
      TYPE = EntityDataManager.func_187226_a(EntityGalaxyKnife.class, DataSerializers.field_187191_a);
   }
}
