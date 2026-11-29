package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelGammaMetroid extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer Shell3;
   ModelRenderer Shell4;
   ModelRenderer Head;
   ModelRenderer BeakUpper;
   ModelRenderer BeakLower;
   ModelRenderer LeftTusk;
   ModelRenderer MiddleTusk;
   ModelRenderer RightTusk;
   ModelRenderer LeftFrontUpperLeg;
   ModelRenderer LeftFrontLowerLeg;
   ModelRenderer LeftRearUpperLeg;
   ModelRenderer LeftRearLowerLeg;
   ModelRenderer RightFrontUpperLeg;
   ModelRenderer RightFrontLowerLeg;
   ModelRenderer RightRearUpperLeg;
   ModelRenderer RightRearLowerLeg;
   ModelRenderer Core;
   ModelRenderer Bellyinside;
   ModelRenderer Bellyoutside;
   ModelRenderer Shell1;
   ModelRenderer Shell2;

   public ModelGammaMetroid(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 256;
      this.field_78089_u = 64;
      this.Shell3 = new ModelRenderer(this, 128, 0);
      this.Shell3.func_78789_a(-6.0F, -6.0F, 0.0F, 12, 12, 7);
      this.Shell3.func_78793_a(0.0F, 7.0F, 10.0F);
      this.Shell3.func_78787_b(256, 64);
      this.Shell3.field_78809_i = true;
      this.setRotation(this.Shell3, -0.9599311F, 0.6283185F, ((float)Math.PI / 6F));
      this.Shell4 = new ModelRenderer(this, 48, 34);
      this.Shell4.func_78789_a(0.0F, 0.0F, 0.0F, 6, 6, 8);
      this.Shell4.func_78793_a(-3.0F, 9.0F, 13.0F);
      this.Shell4.func_78787_b(256, 64);
      this.Shell4.field_78809_i = true;
      this.setRotation(this.Shell4, -0.2792527F, 0.0F, 0.0F);
      this.Head = new ModelRenderer(this, 48, 48);
      this.Head.func_78789_a(0.0F, 0.0F, 0.0F, 16, 8, 6);
      this.Head.func_78793_a(-8.0F, -1.0F, -11.0F);
      this.Head.func_78787_b(256, 64);
      this.Head.field_78809_i = true;
      this.setRotation(this.Head, 0.0F, 0.0F, 0.0F);
      this.BeakUpper = new ModelRenderer(this, 114, 44);
      this.BeakUpper.func_78789_a(-3.0F, 0.0F, -3.0F, 6, 4, 6);
      this.BeakUpper.func_78793_a(0.0F, 5.0F, -11.0F);
      this.BeakUpper.func_78787_b(256, 64);
      this.BeakUpper.field_78809_i = true;
      this.setRotation(this.BeakUpper, 0.1047198F, ((float)Math.PI / 4F), 0.1047198F);
      this.BeakLower = new ModelRenderer(this, 120, 54);
      this.BeakLower.func_78789_a(-1.5F, 0.0F, -1.5F, 3, 6, 3);
      this.BeakLower.func_78793_a(0.0F, 9.0F, -12.0F);
      this.BeakLower.func_78787_b(256, 64);
      this.BeakLower.field_78809_i = true;
      this.setRotation(this.BeakLower, 0.1396263F, ((float)Math.PI / 4F), 0.1396263F);
      this.LeftTusk = new ModelRenderer(this, 76, 50);
      this.LeftTusk.func_78789_a(0.0F, 0.0F, -12.0F, 2, 2, 12);
      this.LeftTusk.func_78793_a(5.0F, 6.0F, -10.0F);
      this.LeftTusk.func_78787_b(256, 64);
      this.LeftTusk.field_78809_i = true;
      this.setRotation(this.LeftTusk, 0.1047198F, 0.0872665F, 0.0F);
      this.MiddleTusk = new ModelRenderer(this, 76, 50);
      this.MiddleTusk.func_78789_a(-1.0F, 0.0F, -12.0F, 2, 2, 12);
      this.MiddleTusk.func_78793_a(0.0F, -2.0F, -10.0F);
      this.MiddleTusk.func_78787_b(256, 64);
      this.MiddleTusk.field_78809_i = true;
      this.setRotation(this.MiddleTusk, 0.122173F, 0.0F, 0.0F);
      this.RightTusk = new ModelRenderer(this, 76, 50);
      this.RightTusk.func_78789_a(-2.0F, 0.0F, -12.0F, 2, 2, 12);
      this.RightTusk.func_78793_a(-5.0F, 6.0F, -10.0F);
      this.RightTusk.func_78787_b(256, 64);
      this.RightTusk.field_78809_i = true;
      this.setRotation(this.RightTusk, 0.1047198F, -0.0872665F, 0.0F);
      this.LeftFrontUpperLeg = new ModelRenderer(this, 64, 0);
      this.LeftFrontUpperLeg.func_78789_a(0.0F, 0.0F, -1.5F, 3, 8, 3);
      this.LeftFrontUpperLeg.func_78793_a(8.0F, 8.0F, -2.0F);
      this.LeftFrontUpperLeg.func_78787_b(256, 64);
      this.LeftFrontUpperLeg.field_78809_i = true;
      this.setRotation(this.LeftFrontUpperLeg, -0.1745329F, 0.0F, -0.6632251F);
      this.LeftFrontLowerLeg = new ModelRenderer(this, 48, 0);
      this.LeftFrontLowerLeg.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 11, 2);
      this.LeftFrontLowerLeg.func_78793_a(14.0F, 13.0F, -3.5F);
      this.LeftFrontLowerLeg.func_78787_b(256, 64);
      this.LeftFrontLowerLeg.field_78809_i = true;
      this.setRotation(this.LeftFrontLowerLeg, -0.2617994F, 0.1396263F, 0.0F);
      this.LeftRearUpperLeg = new ModelRenderer(this, 64, 0);
      this.LeftRearUpperLeg.func_78789_a(-1.0F, 0.0F, -1.5F, 3, 8, 3);
      this.LeftRearUpperLeg.func_78793_a(8.0F, 9.0F, 7.0F);
      this.LeftRearUpperLeg.func_78787_b(256, 64);
      this.LeftRearUpperLeg.field_78809_i = true;
      this.setRotation(this.LeftRearUpperLeg, 0.1745329F, 0.0F, -0.8203047F);
      this.LeftRearLowerLeg = new ModelRenderer(this, 48, 0);
      this.LeftRearLowerLeg.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 11, 2);
      this.LeftRearLowerLeg.func_78793_a(14.0F, 14.0F, 8.5F);
      this.LeftRearLowerLeg.func_78787_b(256, 64);
      this.LeftRearLowerLeg.field_78809_i = true;
      this.setRotation(this.LeftRearLowerLeg, 0.3141593F, -0.1570796F, -0.2792527F);
      this.RightFrontUpperLeg = new ModelRenderer(this, 64, 0);
      this.RightFrontUpperLeg.func_78789_a(-3.0F, 0.0F, -1.5F, 3, 8, 3);
      this.RightFrontUpperLeg.func_78793_a(-8.0F, 8.0F, -2.0F);
      this.RightFrontUpperLeg.func_78787_b(256, 64);
      this.RightFrontUpperLeg.field_78809_i = true;
      this.setRotation(this.RightFrontUpperLeg, -0.1745329F, 0.0F, 0.6632251F);
      this.RightFrontLowerLeg = new ModelRenderer(this, 48, 0);
      this.RightFrontLowerLeg.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 11, 2);
      this.RightFrontLowerLeg.func_78793_a(-14.0F, 13.0F, -3.5F);
      this.RightFrontLowerLeg.func_78787_b(256, 64);
      this.RightFrontLowerLeg.field_78809_i = true;
      this.setRotation(this.RightFrontLowerLeg, -0.2617994F, -0.1396263F, 0.0F);
      this.RightRearUpperLeg = new ModelRenderer(this, 64, 0);
      this.RightRearUpperLeg.func_78789_a(-2.0F, 0.0F, -1.5F, 3, 8, 3);
      this.RightRearUpperLeg.func_78793_a(-8.0F, 9.0F, 7.0F);
      this.RightRearUpperLeg.func_78787_b(256, 64);
      this.RightRearUpperLeg.field_78809_i = true;
      this.setRotation(this.RightRearUpperLeg, 0.1745329F, 0.0F, 0.8203047F);
      this.RightRearLowerLeg = new ModelRenderer(this, 48, 0);
      this.RightRearLowerLeg.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 11, 2);
      this.RightRearLowerLeg.func_78793_a(-14.0F, 14.0F, 8.5F);
      this.RightRearLowerLeg.func_78787_b(256, 64);
      this.RightRearLowerLeg.field_78809_i = true;
      this.setRotation(this.RightRearLowerLeg, 0.3141593F, 0.1570796F, 0.2792527F);
      this.Core = new ModelRenderer(this, 82, 33);
      this.Core.func_78789_a(-3.0F, 0.0F, -3.0F, 6, 6, 6);
      this.Core.func_78793_a(0.0F, 8.0F, 3.0F);
      this.Core.func_78787_b(256, 64);
      this.Core.field_78809_i = true;
      this.setRotation(this.Core, -0.122173F, 0.0F, 0.0F);
      this.Bellyinside = new ModelRenderer(this, 150, 3);
      this.Bellyinside.func_78789_a(-8.0F, -1.0F, -8.0F, 16, 1, 16);
      this.Bellyinside.func_78793_a(0.0F, 8.0F, 2.0F);
      this.Bellyinside.func_78787_b(256, 64);
      this.Bellyinside.field_78809_i = true;
      this.setRotation(this.Bellyinside, -0.122173F, 0.0F, 0.0F);
      this.Bellyoutside = new ModelRenderer(this, 0, 0);
      this.Bellyoutside.func_78789_a(-8.0F, -6.0F, -8.0F, 16, 14, 16);
      this.Bellyoutside.func_78793_a(0.0F, 8.0F, 2.0F);
      this.Bellyoutside.func_78787_b(256, 64);
      this.Bellyoutside.field_78809_i = true;
      this.setRotation(this.Bellyoutside, -0.122173F, 0.0F, 0.0F);
      this.Shell1 = new ModelRenderer(this, 64, 0);
      this.Shell1.func_78789_a(-10.0F, -10.0F, 2.0F, 19, 19, 12);
      this.Shell1.func_78793_a(0.0F, 4.0F, -7.0F);
      this.Shell1.func_78787_b(256, 64);
      this.Shell1.field_78809_i = true;
      this.setRotation(this.Shell1, 0.0F, 0.0F, ((float)Math.PI / 4F));
      this.Shell2 = new ModelRenderer(this, 0, 30);
      this.Shell2.func_78789_a(-9.0F, -9.0F, 0.0F, 16, 16, 8);
      this.Shell2.func_78793_a(0.0F, 4.5F, 5.0F);
      this.Shell2.func_78787_b(256, 64);
      this.Shell2.field_78809_i = true;
      this.setRotation(this.Shell2, (-(float)Math.PI / 6F), 0.3665191F, 0.715585F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GammaMetroid e = (GammaMetroid)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      newangle = MathHelper.func_76134_b(f2 * 0.81F * this.wingspeed) * (float)Math.PI * 0.08F;
      this.LeftTusk.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.87F * this.wingspeed) * (float)Math.PI * 0.08F;
      this.RightTusk.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.99F * this.wingspeed) * (float)Math.PI * 0.08F;
      this.MiddleTusk.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 1.11F * this.wingspeed) * (float)Math.PI * 0.08F;
      this.LeftTusk.field_78796_g = newangle;
      newangle = MathHelper.func_76134_b(f2 * 1.17F * this.wingspeed) * (float)Math.PI * 0.08F;
      this.RightTusk.field_78796_g = newangle;
      newangle = MathHelper.func_76134_b(f2 * 1.25F * this.wingspeed) * (float)Math.PI * 0.08F;
      this.MiddleTusk.field_78796_g = newangle;
      float nextangle = 0.0F;
      float upangle = 0.0F;
      newangle = MathHelper.func_76134_b(f2 * 2.0F * this.wingspeed) * (float)Math.PI * 0.12F * f1;
      nextangle = MathHelper.func_76134_b((f2 + 0.1F) * 2.0F * this.wingspeed) * (float)Math.PI * 0.12F * f1;
      upangle = 0.0F;
      if (nextangle > newangle) {
         upangle = 0.47F * f1 - Math.abs(newangle);
      }

      this.doLeftFLeg(this.LeftFrontUpperLeg, this.LeftFrontLowerLeg, newangle, upangle);
      this.doRightFLeg(this.RightFrontUpperLeg, this.RightFrontLowerLeg, -newangle, upangle);
      this.doLeftRLeg(this.LeftRearUpperLeg, this.LeftRearLowerLeg, -newangle, upangle);
      this.doRightRLeg(this.RightRearUpperLeg, this.RightRearLowerLeg, newangle, upangle);
      newangle = MathHelper.func_76134_b(f2 * 0.4F * this.wingspeed) * (float)Math.PI * 0.05F;
      if (e.func_70906_o()) {
         newangle = 0.0F;
      }

      this.Shell1.field_78795_f = newangle / 4.0F;
      this.Shell1.field_78796_g = -(newangle / 4.0F);
      this.Shell2.field_78795_f = newangle - 0.49F;
      this.Shell2.field_78796_g = -newangle + 0.33F;
      this.Shell3.field_78795_f = newangle - 0.96F;
      this.Shell3.field_78796_g = -newangle + 0.63F;
      this.Shell4.field_78795_f = newangle - 0.28F;
      newangle = MathHelper.func_76134_b(f2 * 0.75F * this.wingspeed) * (float)Math.PI * 0.1F;
      newangle = Math.abs(newangle);
      this.BeakLower.field_78795_f = newangle + 0.14F;
      this.BeakLower.field_78808_h = newangle + 0.14F;
      GL11.glEnable(2977);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      this.Core.func_78785_a(f5);
      this.Shell3.func_78785_a(f5);
      this.Shell4.func_78785_a(f5);
      this.Head.func_78785_a(f5);
      this.BeakUpper.func_78785_a(f5);
      this.BeakLower.func_78785_a(f5);
      this.LeftTusk.func_78785_a(f5);
      this.MiddleTusk.func_78785_a(f5);
      this.RightTusk.func_78785_a(f5);
      this.LeftFrontUpperLeg.func_78785_a(f5);
      this.LeftFrontLowerLeg.func_78785_a(f5);
      this.LeftRearUpperLeg.func_78785_a(f5);
      this.LeftRearLowerLeg.func_78785_a(f5);
      this.RightFrontUpperLeg.func_78785_a(f5);
      this.RightFrontLowerLeg.func_78785_a(f5);
      this.RightRearUpperLeg.func_78785_a(f5);
      this.RightRearLowerLeg.func_78785_a(f5);
      this.Bellyinside.func_78785_a(f5);
      this.Shell1.func_78785_a(f5);
      this.Shell2.func_78785_a(f5);
      this.Bellyoutside.func_78785_a(f5);
      GL11.glDisable(3042);
   }

   private void setRotation(ModelRenderer model, float x, float y, float z) {
      model.field_78795_f = x;
      model.field_78796_g = y;
      model.field_78808_h = z;
   }

   public void func_78087_a(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
      super.func_78087_a(par1, par2, par3, par4, par5, par6, par7Entity);
   }

   private void doLeftFLeg(ModelRenderer seg2, ModelRenderer seg3, float angle, float upangle) {
      seg2.field_78795_f = angle - 0.17F;
      seg3.field_78795_f = angle - 0.26F;
      seg3.field_78798_e = (float)((double)seg2.field_78798_e + Math.sin((double)seg2.field_78795_f) * (double)7.0F) - 0.5F;
      seg2.field_78808_h = -upangle - 0.66F;
      seg3.field_78808_h = -upangle;
      seg3.field_78797_d = seg2.field_78797_d + (float)((double)5.0F * Math.cos((double)seg2.field_78795_f));
      seg3.field_78800_c = (float)((double)seg2.field_78800_c + Math.abs(Math.sin((double)seg2.field_78808_h) * (double)7.0F) + (double)1.0F);
   }

   private void doLeftRLeg(ModelRenderer seg2, ModelRenderer seg3, float angle, float upangle) {
      seg2.field_78795_f = angle + 0.17F;
      seg3.field_78795_f = angle + 0.31F;
      seg3.field_78798_e = (float)((double)seg2.field_78798_e + Math.sin((double)seg2.field_78795_f) * (double)7.0F) - 0.5F;
      seg2.field_78808_h = -upangle - 0.82F;
      seg3.field_78808_h = -upangle;
      seg3.field_78797_d = seg2.field_78797_d + (float)((double)5.0F * Math.cos((double)seg2.field_78795_f));
      seg3.field_78800_c = (float)((double)seg2.field_78800_c + Math.abs(Math.sin((double)seg2.field_78808_h) * (double)7.0F) + (double)1.5F);
   }

   private void doRightFLeg(ModelRenderer seg2, ModelRenderer seg3, float angle, float upangle) {
      seg2.field_78795_f = angle - 0.17F;
      seg3.field_78795_f = angle - 0.26F;
      seg3.field_78798_e = (float)((double)seg2.field_78798_e + Math.sin((double)seg2.field_78795_f) * (double)7.0F) - 0.5F;
      seg2.field_78808_h = -upangle + 0.34F;
      seg3.field_78808_h = -upangle;
      seg3.field_78797_d = seg2.field_78797_d + (float)((double)5.0F * Math.cos((double)seg2.field_78795_f));
      seg3.field_78800_c = (float)((double)seg2.field_78800_c - Math.abs(Math.sin((double)seg2.field_78808_h) * (double)7.0F) - (double)1.0F);
   }

   private void doRightRLeg(ModelRenderer seg2, ModelRenderer seg3, float angle, float upangle) {
      seg2.field_78795_f = angle + 0.17F;
      seg3.field_78795_f = angle + 0.31F;
      seg3.field_78798_e = (float)((double)seg2.field_78798_e + Math.sin((double)seg2.field_78795_f) * (double)7.0F) - 0.5F;
      seg2.field_78808_h = -upangle + 0.82F;
      seg3.field_78808_h = -upangle;
      seg3.field_78797_d = seg2.field_78797_d + (float)((double)5.0F * Math.cos((double)seg2.field_78795_f));
      seg3.field_78800_c = (float)((double)seg2.field_78800_c - Math.abs(Math.sin((double)seg2.field_78808_h) * (double)7.0F) - (double)1.5F);
   }
}
