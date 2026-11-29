package xol.lostinfinity.mob.entity.base;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.MoverType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public abstract class EntityFlyingCustom extends EntityMultipleLives {
   protected float rawFlySpeed = 0.91F;

   public EntityFlyingCustom(World worldIn) {
      super(worldIn);
   }

   public void func_180430_e(float distance, float damageMultiplier) {
   }

   protected void func_184231_a(double y, boolean onGroundIn, IBlockState state, BlockPos pos) {
   }

   public void func_191986_a(float strafe, float vertical, float forward) {
      if (this.func_70090_H()) {
         this.func_191958_b(strafe, vertical, forward, 0.02F);
         this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
         this.field_70159_w *= (double)0.8F;
         this.field_70181_x *= (double)0.8F;
         this.field_70179_y *= (double)0.8F;
      } else if (this.func_180799_ab()) {
         this.func_191958_b(strafe, vertical, forward, 0.02F);
         this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
         this.field_70159_w *= (double)0.5F;
         this.field_70181_x *= (double)0.5F;
         this.field_70179_y *= (double)0.5F;
      } else {
         float f = this.rawFlySpeed;
         if (this.field_70122_E) {
            BlockPos underPos = new BlockPos(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.func_174813_aQ().field_72338_b) - 1, MathHelper.func_76128_c(this.field_70161_v));
            IBlockState underState = this.field_70170_p.func_180495_p(underPos);
            f = underState.func_177230_c().getSlipperiness(underState, this.field_70170_p, underPos, this) * 0.91F;
         }

         float f1 = 0.16277136F / (f * f * f);
         this.func_191958_b(strafe, vertical, forward, this.field_70122_E ? 0.1F * f1 : 0.02F);
         f = this.rawFlySpeed;
         if (this.field_70122_E) {
            BlockPos underPos = new BlockPos(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.func_174813_aQ().field_72338_b) - 1, MathHelper.func_76128_c(this.field_70161_v));
            IBlockState underState = this.field_70170_p.func_180495_p(underPos);
            f = underState.func_177230_c().getSlipperiness(underState, this.field_70170_p, underPos, this) * 0.91F;
         }

         this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
         this.field_70159_w *= (double)f;
         this.field_70181_x *= (double)f;
         this.field_70179_y *= (double)f;
      }

      this.field_184618_aE = this.field_70721_aZ;
      double d1 = this.field_70165_t - this.field_70169_q;
      double d0 = this.field_70161_v - this.field_70166_s;
      float f2 = MathHelper.func_76133_a(d1 * d1 + d0 * d0) * 4.0F;
      if (f2 > 1.0F) {
         f2 = 1.0F;
      }

      this.field_70721_aZ += (f2 - this.field_70721_aZ) * 0.4F;
      this.field_184619_aG += this.field_70721_aZ;
   }

   public void func_191958_b(float strafe, float up, float forward, float friction) {
      float f = strafe * strafe + up * up + forward * forward;
      if (f >= 1.0E-4F) {
         f = MathHelper.func_76129_c(f);
         if (f < 1.0F) {
            f = 1.0F;
         }

         f = friction / f;
         strafe *= f;
         up *= f;
         forward *= f;
         if (this.func_70090_H() || this.func_180799_ab()) {
            strafe *= (float)this.func_110148_a(SWIM_SPEED).func_111126_e();
            up *= (float)this.func_110148_a(SWIM_SPEED).func_111126_e();
            forward *= (float)this.func_110148_a(SWIM_SPEED).func_111126_e();
         }

         float f1 = MathHelper.func_76126_a(this.field_70177_z * ((float)Math.PI / 180F));
         float f2 = MathHelper.func_76134_b(this.field_70177_z * ((float)Math.PI / 180F));
         this.field_70159_w += (double)(strafe * f2 - forward * f1);
         this.field_70181_x += (double)up;
         this.field_70179_y += (double)(forward * f2 + strafe * f1);
      }

   }

   public boolean func_70617_f_() {
      return false;
   }
}
