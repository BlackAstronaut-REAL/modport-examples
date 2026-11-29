package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityComet extends EntityBaseThrowable {
   private int count = 0;
   private BlockPos starting;

   public EntityComet(World par1World) {
      super(par1World);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntityComet(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntityComet(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(1.0F, 1.0F);
   }

   public void setThrower(EntityLivingBase throwset) {
      this.field_70192_c = throwset;
   }

   public void setCount(int newc) {
      this.count = newc;
   }

   public void setStartLoc(double sx, double sy, double sz) {
      this.starting = new BlockPos(sx, sy, sz);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F))) {
            int multi = 2;
            if (target instanceof EntityPlayer) {
               multi = 3;
            }

            IMaxAttack.dealMaxHealth(this, target, 4, (float)multi);
         }

         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0F, false);
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return this.func_189652_ae() ? 0.0F : 0.0366F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(ParticleInit.COMET_BLUE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         this.field_70170_p.func_175688_a(ParticleInit.COMET_WHITE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      } else if (this.field_70173_aa == 10 && this.count < 19 && this.starting != null) {
         EntityComet star = new EntityComet(this.field_70170_p);
         star.func_70107_b((double)this.starting.func_177958_n(), (double)this.starting.func_177956_o(), (double)this.starting.func_177952_p());
         star.setStartLoc((double)this.starting.func_177958_n(), (double)this.starting.func_177956_o(), (double)this.starting.func_177952_p());
         star.setCount(this.count + 1);
         star.func_70186_c((this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, -0.1, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, 0.4F, 0.0F);
         star.setThrower(this.func_85052_h());
         this.field_70170_p.func_72838_d(star);
         ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.LAVA, star.field_70165_t, star.field_70163_u, star.field_70161_v, 2, this.field_70146_Z.nextDouble() * (double)3.0F, 0.3, this.field_70146_Z.nextDouble() * (double)3.0F, (double)0.15F, new int[0]);
      }

   }
}
