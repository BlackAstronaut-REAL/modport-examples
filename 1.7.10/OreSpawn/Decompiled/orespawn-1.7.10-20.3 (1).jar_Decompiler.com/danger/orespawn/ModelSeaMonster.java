package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelSeaMonster extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer TailTip;
   ModelRenderer TailBase;
   ModelRenderer Tail2;
   ModelRenderer Tail3;
   ModelRenderer BodyBack;
   ModelRenderer Neck6;
   ModelRenderer BodyFront;
   ModelRenderer NeckBase;
   ModelRenderer Neck2;
   ModelRenderer Neck3;
   ModelRenderer Neck4;
   ModelRenderer Neck5;
   ModelRenderer BottomJaw;
   ModelRenderer FinBackRight;
   ModelRenderer FinBackLeft;
   ModelRenderer FinFrontLeft;
   ModelRenderer FinFrontRight;
   ModelRenderer Tail4;
   ModelRenderer Tail5;
   ModelRenderer Tail6;
   ModelRenderer TopJaw;
   ModelRenderer RightEye;
   ModelRenderer LeftEye;

   public ModelSeaMonster(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 256;
      this.field_78089_u = 128;
      this.TailTip = new ModelRenderer(this, 158, 36);
      this.TailTip.func_78789_a(-1.0F, -1.0F, 0.0F, 2, 2, 6);
      this.TailTip.func_78793_a(0.0F, 16.0F, 70.0F);
      this.TailTip.func_78787_b(256, 128);
      this.TailTip.field_78809_i = true;
      this.setRotation(this.TailTip, 0.0F, 0.0F, 0.0F);
      this.TailBase = new ModelRenderer(this, 68, 64);
      this.TailBase.func_78789_a(-7.0F, -7.0F, 0.0F, 14, 14, 12);
      this.TailBase.func_78793_a(0.0F, 16.0F, 26.0F);
      this.TailBase.func_78787_b(256, 128);
      this.TailBase.field_78809_i = true;
      this.setRotation(this.TailBase, 0.0F, 0.0F, 0.0F);
      this.Tail2 = new ModelRenderer(this, 74, 90);
      this.Tail2.func_78789_a(-6.0F, -6.0F, 0.0F, 12, 12, 8);
      this.Tail2.func_78793_a(0.0F, 16.0F, 38.0F);
      this.Tail2.func_78787_b(256, 128);
      this.Tail2.field_78809_i = true;
      this.setRotation(this.Tail2, 0.0F, 0.0F, 0.0F);
      this.Tail3 = new ModelRenderer(this, 78, 110);
      this.Tail3.func_78789_a(-5.0F, -5.0F, 0.0F, 10, 10, 6);
      this.Tail3.func_78793_a(0.0F, 16.0F, 46.0F);
      this.Tail3.func_78787_b(256, 128);
      this.Tail3.field_78809_i = true;
      this.setRotation(this.Tail3, 0.0F, 0.0F, 0.0F);
      this.BodyBack = new ModelRenderer(this, 62, 32);
      this.BodyBack.func_78789_a(-8.0F, -8.0F, 0.0F, 16, 16, 16);
      this.BodyBack.func_78793_a(0.0F, 16.0F, 10.0F);
      this.BodyBack.func_78787_b(256, 128);
      this.BodyBack.field_78809_i = true;
      this.setRotation(this.BodyBack, 0.0F, 0.0F, 0.0F);
      this.Neck6 = new ModelRenderer(this, 20, 28);
      this.Neck6.func_78789_a(-2.0F, -6.0F, -2.0F, 4, 6, 4);
      this.Neck6.func_78793_a(0.0F, -21.0F, -25.0F);
      this.Neck6.func_78787_b(256, 128);
      this.Neck6.field_78809_i = true;
      this.setRotation(this.Neck6, 1.22173F, 0.0F, 0.0F);
      this.BodyFront = new ModelRenderer(this, 62, 0);
      this.BodyFront.func_78789_a(-8.0F, -8.0F, -16.0F, 16, 16, 16);
      this.BodyFront.func_78793_a(0.0F, 16.0F, 10.0F);
      this.BodyFront.func_78787_b(256, 128);
      this.BodyFront.field_78809_i = true;
      this.setRotation(this.BodyFront, 0.0F, 0.0F, 0.0F);
      this.NeckBase = new ModelRenderer(this, 8, 96);
      this.NeckBase.func_78789_a(-5.0F, -10.0F, -5.0F, 10, 10, 10);
      this.NeckBase.func_78793_a(0.0F, 12.0F, -2.0F);
      this.NeckBase.func_78787_b(256, 128);
      this.NeckBase.field_78809_i = true;
      this.setRotation(this.NeckBase, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.Neck2 = new ModelRenderer(this, 14, 78);
      this.Neck2.func_78789_a(-3.0F, -10.0F, -4.0F, 6, 10, 8);
      this.Neck2.func_78793_a(0.0F, 6.0F, -9.0F);
      this.Neck2.func_78787_b(256, 128);
      this.Neck2.field_78809_i = true;
      this.setRotation(this.Neck2, 0.6981317F, 0.0F, 0.0F);
      this.Neck3 = new ModelRenderer(this, 16, 62);
      this.Neck3.func_78789_a(-3.0F, -10.0F, -3.0F, 6, 10, 6);
      this.Neck3.func_78793_a(0.0F, -1.0F, -15.0F);
      this.Neck3.func_78787_b(256, 128);
      this.Neck3.field_78809_i = true;
      this.setRotation(this.Neck3, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.Neck4 = new ModelRenderer(this, 20, 48);
      this.Neck4.func_78789_a(-2.0F, -10.0F, -2.0F, 4, 10, 4);
      this.Neck4.func_78793_a(0.0F, -9.0F, -20.0F);
      this.Neck4.func_78787_b(256, 128);
      this.Neck4.field_78809_i = true;
      this.setRotation(this.Neck4, 0.2617994F, 0.0F, 0.0F);
      this.Neck5 = new ModelRenderer(this, 20, 38);
      this.Neck5.func_78789_a(-2.0F, -6.0F, -2.0F, 4, 6, 4);
      this.Neck5.func_78793_a(0.0F, -17.6F, -22.0F);
      this.Neck5.func_78787_b(256, 128);
      this.Neck5.field_78809_i = true;
      this.setRotation(this.Neck5, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.BottomJaw = new ModelRenderer(this, 10, 0);
      this.BottomJaw.func_78789_a(-4.0F, 0.0F, -10.0F, 8, 3, 10);
      this.BottomJaw.func_78793_a(0.0F, -23.0F, -29.0F);
      this.BottomJaw.func_78787_b(256, 128);
      this.BottomJaw.field_78809_i = true;
      this.setRotation(this.BottomJaw, 0.1745329F, 0.0F, 0.0F);
      this.FinBackRight = new ModelRenderer(this, 132, 95);
      this.FinBackRight.func_78789_a(-8.0F, 0.0F, 0.0F, 8, 1, 16);
      this.FinBackRight.func_78793_a(-7.0F, 16.0F, 16.0F);
      this.FinBackRight.func_78787_b(256, 128);
      this.FinBackRight.field_78809_i = true;
      this.setRotation(this.FinBackRight, (-(float)Math.PI / 6F), -0.6981317F, 0.0F);
      this.FinBackLeft = new ModelRenderer(this, 132, 61);
      this.FinBackLeft.func_78789_a(0.0F, 0.0F, 0.0F, 8, 1, 16);
      this.FinBackLeft.func_78793_a(7.0F, 16.0F, 16.0F);
      this.FinBackLeft.func_78787_b(256, 128);
      this.FinBackLeft.field_78809_i = true;
      this.setRotation(this.FinBackLeft, (-(float)Math.PI / 6F), 0.6981317F, 0.0F);
      this.FinFrontLeft = new ModelRenderer(this, 132, 44);
      this.FinFrontLeft.func_78789_a(0.0F, 0.0F, 0.0F, 8, 1, 16);
      this.FinFrontLeft.func_78793_a(7.0F, 16.0F, -1.0F);
      this.FinFrontLeft.func_78787_b(256, 128);
      this.FinFrontLeft.field_78809_i = true;
      this.setRotation(this.FinFrontLeft, (-(float)Math.PI / 6F), 0.6981317F, 0.0F);
      this.FinFrontRight = new ModelRenderer(this, 132, 78);
      this.FinFrontRight.func_78789_a(-8.0F, 0.0F, 0.0F, 8, 1, 16);
      this.FinFrontRight.func_78793_a(-7.0F, 16.0F, -1.0F);
      this.FinFrontRight.func_78787_b(256, 128);
      this.FinFrontRight.field_78809_i = true;
      this.setRotation(this.FinFrontRight, (-(float)Math.PI / 6F), -0.6981317F, 0.0F);
      this.Tail4 = new ModelRenderer(this, 152, 0);
      this.Tail4.func_78789_a(-4.0F, -4.0F, 0.0F, 8, 8, 6);
      this.Tail4.func_78793_a(0.0F, 16.0F, 52.0F);
      this.Tail4.func_78787_b(256, 128);
      this.Tail4.field_78809_i = true;
      this.setRotation(this.Tail4, 0.0F, 0.0F, 0.0F);
      this.Tail5 = new ModelRenderer(this, 154, 14);
      this.Tail5.func_78789_a(-3.0F, -3.0F, 0.0F, 6, 6, 6);
      this.Tail5.func_78793_a(0.0F, 16.0F, 58.0F);
      this.Tail5.func_78787_b(256, 128);
      this.Tail5.field_78809_i = true;
      this.setRotation(this.Tail5, 0.0F, 0.0F, 0.0F);
      this.Tail6 = new ModelRenderer(this, 156, 26);
      this.Tail6.func_78789_a(-2.0F, -2.0F, 0.0F, 4, 4, 6);
      this.Tail6.func_78793_a(0.0F, 16.0F, 64.0F);
      this.Tail6.func_78787_b(256, 128);
      this.Tail6.field_78809_i = true;
      this.setRotation(this.Tail6, 0.0F, 0.0F, 0.0F);
      this.TopJaw = new ModelRenderer(this, 10, 13);
      this.TopJaw.func_78789_a(-4.0F, -4.0F, -10.0F, 8, 4, 10);
      this.TopJaw.func_78793_a(0.0F, -23.0F, -29.0F);
      this.TopJaw.func_78787_b(256, 128);
      this.TopJaw.field_78809_i = true;
      this.setRotation(this.TopJaw, 0.0F, 0.0F, 0.0F);
      this.RightEye = new ModelRenderer(this, 46, 16);
      this.RightEye.func_78789_a(-3.0F, -6.0F, -5.0F, 2, 2, 1);
      this.RightEye.func_78793_a(0.0F, -23.0F, -29.0F);
      this.RightEye.func_78787_b(256, 128);
      this.RightEye.field_78809_i = true;
      this.setRotation(this.RightEye, 0.0F, 0.0F, 0.0F);
      this.LeftEye = new ModelRenderer(this, 4, 16);
      this.LeftEye.func_78789_a(1.0F, -6.0F, -5.0F, 2, 2, 1);
      this.LeftEye.func_78793_a(0.0F, -23.0F, -29.0F);
      this.LeftEye.func_78787_b(256, 128);
      this.LeftEye.field_78809_i = true;
      this.setRotation(this.LeftEye, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      SeaMonster e = (SeaMonster)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      float pi4 = ((float)Math.PI / 4F);
      if (!((double)f1 > 0.1) && e.getAttacking() == 0) {
         newangle = 0.0F;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.2F * f1;
      }

      this.TailBase.field_78796_g = newangle / 7.0F;
      this.Tail2.field_78798_e = this.TailBase.field_78798_e + (float)Math.cos((double)this.TailBase.field_78796_g) * 10.0F;
      this.Tail2.field_78800_c = this.TailBase.field_78800_c + (float)Math.sin((double)this.TailBase.field_78796_g) * 10.0F;
      this.Tail2.field_78796_g = newangle / 6.0F;
      this.Tail3.field_78798_e = this.Tail2.field_78798_e + (float)Math.cos((double)this.Tail2.field_78796_g) * 7.0F;
      this.Tail3.field_78800_c = this.Tail2.field_78800_c + (float)Math.sin((double)this.Tail2.field_78796_g) * 7.0F;
      this.Tail3.field_78796_g = newangle / 5.0F;
      this.Tail4.field_78798_e = this.Tail3.field_78798_e + (float)Math.cos((double)this.Tail3.field_78796_g) * 5.0F;
      this.Tail4.field_78800_c = this.Tail3.field_78800_c + (float)Math.sin((double)this.Tail3.field_78796_g) * 5.0F;
      this.Tail4.field_78796_g = newangle / 4.0F;
      this.Tail5.field_78798_e = this.Tail4.field_78798_e + (float)Math.cos((double)this.Tail4.field_78796_g) * 5.0F;
      this.Tail5.field_78800_c = this.Tail4.field_78800_c + (float)Math.sin((double)this.Tail4.field_78796_g) * 5.0F;
      this.Tail5.field_78796_g = newangle / 3.0F;
      this.Tail6.field_78798_e = this.Tail5.field_78798_e + (float)Math.cos((double)this.Tail5.field_78796_g) * 5.0F;
      this.Tail6.field_78800_c = this.Tail5.field_78800_c + (float)Math.sin((double)this.Tail5.field_78796_g) * 5.0F;
      this.Tail6.field_78796_g = newangle / 2.0F;
      this.TailTip.field_78798_e = this.Tail6.field_78798_e + (float)Math.cos((double)this.Tail6.field_78796_g) * 5.0F;
      this.TailTip.field_78800_c = this.Tail6.field_78800_c + (float)Math.sin((double)this.Tail6.field_78796_g) * 5.0F;
      this.TailTip.field_78796_g = newangle;
      if (!((double)f1 > 0.1) && e.getAttacking() == 0) {
         newangle = MathHelper.func_76134_b(f2 * 1.2F * this.wingspeed) * (float)Math.PI * 0.02F;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 1.2F * this.wingspeed) * (float)Math.PI * 0.2F * f1;
      }

      this.FinFrontLeft.field_78795_f = newangle - 0.523F;
      this.FinFrontLeft.field_78796_g = newangle + 0.698F;
      this.FinBackLeft.field_78795_f = -newangle - 0.523F;
      this.FinBackLeft.field_78796_g = -newangle + 0.698F;
      this.FinFrontRight.field_78795_f = newangle - 0.523F;
      this.FinFrontRight.field_78796_g = newangle - 0.698F;
      this.FinBackRight.field_78795_f = -newangle - 0.523F;
      this.FinBackRight.field_78796_g = -newangle - 0.698F;
      if (!((double)f1 > 0.1) && e.getAttacking() == 0) {
         newangle = MathHelper.func_76134_b(f2 * 0.3F * this.wingspeed) * (float)Math.PI * 0.02F;
      } else {
         newangle = 0.455F * f1 + MathHelper.func_76134_b(f2 * 0.9F * this.wingspeed) * (float)Math.PI * 0.25F * f1;
      }

      this.NeckBase.field_78795_f = 0.455F + newangle / 5.0F;
      this.Neck2.field_78798_e = this.NeckBase.field_78798_e - (float)Math.sin((double)this.NeckBase.field_78795_f) * 9.0F;
      this.Neck2.field_78797_d = this.NeckBase.field_78797_d - (float)Math.cos((double)this.NeckBase.field_78795_f) * 9.0F;
      this.Neck2.field_78795_f = this.NeckBase.field_78795_f + newangle / 4.0F;
      this.Neck3.field_78798_e = this.Neck2.field_78798_e - (float)Math.sin((double)this.Neck2.field_78795_f) * 9.0F;
      this.Neck3.field_78797_d = this.Neck2.field_78797_d - (float)Math.cos((double)this.Neck2.field_78795_f) * 9.0F;
      this.Neck3.field_78795_f = this.Neck2.field_78795_f + newangle / 3.0F;
      this.Neck4.field_78798_e = this.Neck3.field_78798_e - (float)Math.sin((double)this.Neck3.field_78795_f) * 9.0F;
      this.Neck4.field_78797_d = this.Neck3.field_78797_d - (float)Math.cos((double)this.Neck3.field_78795_f) * 9.0F;
      this.Neck4.field_78795_f = this.Neck3.field_78795_f + newangle / 2.0F;
      this.Neck5.field_78798_e = this.Neck4.field_78798_e - (float)Math.sin((double)this.Neck4.field_78795_f) * 9.0F;
      this.Neck5.field_78797_d = this.Neck4.field_78797_d - (float)Math.cos((double)this.Neck4.field_78795_f) * 9.0F;
      this.Neck5.field_78795_f = this.Neck4.field_78795_f - newangle / 2.0F;
      this.Neck6.field_78798_e = this.Neck5.field_78798_e - (float)Math.sin((double)this.Neck5.field_78795_f) * 5.0F;
      this.Neck6.field_78797_d = this.Neck5.field_78797_d - (float)Math.cos((double)this.Neck5.field_78795_f) * 5.0F;
      this.Neck6.field_78795_f = this.Neck5.field_78795_f - newangle / 3.0F;
      this.BottomJaw.field_78798_e = this.LeftEye.field_78798_e = this.RightEye.field_78798_e = this.TopJaw.field_78798_e = this.Neck6.field_78798_e - (float)Math.sin((double)this.Neck6.field_78795_f) * 5.0F;
      this.BottomJaw.field_78797_d = this.LeftEye.field_78797_d = this.RightEye.field_78797_d = this.TopJaw.field_78797_d = this.Neck6.field_78797_d - (float)Math.cos((double)this.Neck6.field_78795_f) * 5.0F;
      newangle = (float)Math.toRadians((double)f3) * 0.5F;
      this.BottomJaw.field_78796_g = this.LeftEye.field_78796_g = this.RightEye.field_78796_g = this.TopJaw.field_78796_g = newangle;
      if (e.getAttacking() != 0) {
         newangle = MathHelper.func_76134_b(f2 * 1.7F * this.wingspeed) * (float)Math.PI * 0.17F;
         this.BottomJaw.field_78795_f = 0.45F + newangle;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 0.2F * this.wingspeed) * (float)Math.PI * 0.05F;
         this.BottomJaw.field_78795_f = 0.17F + newangle;
      }

      this.TailTip.func_78785_a(f5);
      this.TailBase.func_78785_a(f5);
      this.Tail2.func_78785_a(f5);
      this.Tail3.func_78785_a(f5);
      this.BodyBack.func_78785_a(f5);
      this.Neck6.func_78785_a(f5);
      this.BodyFront.func_78785_a(f5);
      this.NeckBase.func_78785_a(f5);
      this.Neck2.func_78785_a(f5);
      this.Neck3.func_78785_a(f5);
      this.Neck4.func_78785_a(f5);
      this.Neck5.func_78785_a(f5);
      this.BottomJaw.func_78785_a(f5);
      this.FinBackRight.func_78785_a(f5);
      this.FinBackLeft.func_78785_a(f5);
      this.FinFrontLeft.func_78785_a(f5);
      this.FinFrontRight.func_78785_a(f5);
      this.Tail4.func_78785_a(f5);
      this.Tail5.func_78785_a(f5);
      this.Tail6.func_78785_a(f5);
      this.TopJaw.func_78785_a(f5);
      this.RightEye.func_78785_a(f5);
      this.LeftEye.func_78785_a(f5);
   }

   private void setRotation(ModelRenderer model, float x, float y, float z) {
      model.field_78795_f = x;
      model.field_78796_g = y;
      model.field_78808_h = z;
   }

   public void func_78087_a(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
      super.func_78087_a(par1, par2, par3, par4, par5, par6, par7Entity);
   }
}
