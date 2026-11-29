package xol.lostinfinity.projectile.entity;

import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityIonicChakram extends EntityBaseThrowable {
   public EntityIonicChakram(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityIonicChakram(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityIonicChakram(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null) {
            EntityLivingBase thrower = this.func_85052_h();
            if (result.field_72308_g instanceof EntityLivingBase && !result.field_72308_g.func_110124_au().equals(thrower.func_110124_au())) {
               IMaxAttack.dealTrueDamage(thrower, (EntityLivingBase)result.field_72308_g, ((EntityLivingBase)result.field_72308_g).func_110138_aP() * 0.33F, Arrays.asList("Darkborn"));
               this.split();
               return;
            }
         }

         if (this.field_70192_c == null) {
            this.func_70106_y();
         }

         if (result.field_72308_g != null || this.field_70170_p.func_180495_p(result.func_178782_a()).func_185904_a().func_76230_c()) {
            this.split();
         }
      }

   }

   private void split() {
      Vec3d dir = new Vec3d((double)1.0F, (double)0.0F, (double)1.0F);

      for(int i = 0; i < 8; ++i) {
         Vec3d rotated = this.rotVecAboutY(dir, Math.PI * (double)i / (double)4.0F);
         EntityMiniChakram shot = new EntityMiniChakram(this.field_70170_p, this.field_70192_c);
         shot.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         if (i == 0) {
            shot.setMaster();
         }

         shot.func_70186_c(rotated.field_72450_a, rotated.field_72448_b, rotated.field_72449_c, 0.9F, 0.0F);
         this.field_70170_p.func_72838_d(shot);
      }

      this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_19, SoundCategory.PLAYERS, 1.5F, 0.5F);
      this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_20, SoundCategory.PLAYERS, 1.5F, 1.0F);
      this.func_70106_y();
   }

   private Vec3d rotVecAboutY(Vec3d vec, double rad) {
      double x = vec.field_72450_a * Math.cos(rad) + vec.field_72449_c * Math.sin(rad);
      double y = vec.field_72448_b;
      double z = -vec.field_72450_a * Math.sin(rad) + vec.field_72449_c * Math.cos(rad);
      return new Vec3d(x, y, z);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         this.field_70159_w *= 0.96;
         this.field_70181_x *= 0.96;
         this.field_70179_y *= 0.96;
         this.field_70133_I = true;
         if (this.field_70173_aa > 40 && this.func_85052_h() != null) {
            this.split();
         }
      } else {
         this.field_70170_p.func_175688_a(ParticleInit.GENERIC_DOT_ORANGE, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.25F * ((double)-0.5F + this.field_70146_Z.nextDouble()), (double)0.0F, (double)0.25F * ((double)-0.5F + this.field_70146_Z.nextDouble()), new int[0]);
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
