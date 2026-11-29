package danger.orespawn;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ThunderBolt extends EntityThrowable {
   public ThunderBolt(World par1World) {
      super(par1World);
   }

   public ThunderBolt(World par1World, EntityLivingBase par3EntityPlayer) {
      super(par1World, par3EntityPlayer);
   }

   public ThunderBolt(World par1World, EntityLivingBase par2EntityLiving, int par3) {
      super(par1World, par2EntityLiving);
   }

   public ThunderBolt(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(MovingObjectPosition par1MovingObjectPosition) {
      if (par1MovingObjectPosition.field_72308_g != null) {
         float var2 = 40.0F;
         if (MyUtils.isRoyalty(par1MovingObjectPosition.field_72308_g)) {
            this.func_70106_y();
            return;
         }

         par1MovingObjectPosition.field_72308_g.func_70097_a(DamageSource.func_76356_a(this, this.func_85052_h()), var2 / 2.0F);
         par1MovingObjectPosition.field_72308_g.func_70097_a(DamageSource.func_76358_a(this.func_85052_h()), var2 / 2.0F);
         par1MovingObjectPosition.field_72308_g.func_70015_d(1);
      }

      int mx = 20;

      for(int var3 = 0; var3 < mx; ++var3) {
         this.field_70170_p.func_72869_a("smoke", this.field_70165_t + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), this.field_70163_u + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), this.field_70161_v + (double)this.field_70146_Z.nextFloat(), (double)0.0F, (double)0.0F, (double)0.0F);
         this.field_70170_p.func_72869_a("largesmoke", this.field_70165_t + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), this.field_70163_u + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), this.field_70161_v + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), (double)0.0F, (double)0.0F, (double)0.0F);
         this.field_70170_p.func_72869_a("fireworksSpark", this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70170_p.field_73012_v.nextGaussian(), this.field_70170_p.field_73012_v.nextGaussian(), this.field_70170_p.field_73012_v.nextGaussian());
      }

      this.func_85030_a("random.explode", 0.5F, 1.0F + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.5F);
      if (!this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 3.0F, this.field_70170_p.func_82736_K().func_82766_b("mobGriefing"));
      }

      this.field_70170_p.func_72942_c(new EntityLightningBolt(this.field_70170_p, this.field_70165_t, this.field_70163_u + (double)1.0F, this.field_70161_v));
      this.func_70106_y();
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      int mx = 4;

      for(int i = 0; i < mx; ++i) {
         this.field_70170_p.func_72869_a("fireworksSpark", this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70170_p.field_73012_v.nextGaussian() / (double)10.0F, this.field_70170_p.field_73012_v.nextGaussian() / (double)10.0F, this.field_70170_p.field_73012_v.nextGaussian() / (double)10.0F);
      }

   }
}
