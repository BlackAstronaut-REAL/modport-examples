package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelUrchin extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer if1;
   ModelRenderer if2;
   ModelRenderer if3;
   ModelRenderer if4;
   ModelRenderer of1;
   ModelRenderer of2;
   ModelRenderer of3;
   ModelRenderer of4;
   ModelRenderer center;
   ModelRenderer tis1;
   ModelRenderer tis2;
   ModelRenderer tis3;
   ModelRenderer tis4;
   ModelRenderer tos1;
   ModelRenderer tos2;
   ModelRenderer tos3;
   ModelRenderer tos4;

   public ModelUrchin(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.if1 = new ModelRenderer(this, 0, 35);
      this.if1.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.if1.func_78793_a(0.0F, 16.0F, 0.0F);
      this.if1.func_78787_b(128, 128);
      this.if1.field_78809_i = true;
      this.setRotation(this.if1, 0.2617994F, 0.0F, 0.0F);
      this.if2 = new ModelRenderer(this, 5, 35);
      this.if2.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.if2.func_78793_a(0.0F, 16.0F, 0.0F);
      this.if2.func_78787_b(128, 128);
      this.if2.field_78809_i = true;
      this.setRotation(this.if2, -0.2617994F, 0.0F, 0.0F);
      this.if3 = new ModelRenderer(this, 10, 35);
      this.if3.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.if3.func_78793_a(0.0F, 16.0F, 0.0F);
      this.if3.func_78787_b(128, 128);
      this.if3.field_78809_i = true;
      this.setRotation(this.if3, 0.0F, 0.0F, 0.2617994F);
      this.if4 = new ModelRenderer(this, 15, 35);
      this.if4.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.if4.func_78793_a(0.0F, 16.0F, 0.0F);
      this.if4.func_78787_b(128, 128);
      this.if4.field_78809_i = true;
      this.setRotation(this.if4, 0.0F, 0.0F, -0.2617994F);
      this.of1 = new ModelRenderer(this, 0, 45);
      this.of1.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.of1.func_78793_a(2.0F, 16.0F, 0.0F);
      this.of1.func_78787_b(128, 128);
      this.of1.field_78809_i = true;
      this.setRotation(this.of1, 0.0F, 0.0F, (-(float)Math.PI / 6F));
      this.of2 = new ModelRenderer(this, 5, 45);
      this.of2.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.of2.func_78793_a(-2.0F, 16.0F, 0.0F);
      this.of2.func_78787_b(128, 128);
      this.of2.field_78809_i = true;
      this.setRotation(this.of2, 0.0F, 0.0F, ((float)Math.PI / 6F));
      this.of3 = new ModelRenderer(this, 10, 45);
      this.of3.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.of3.func_78793_a(0.0F, 16.0F, -2.0F);
      this.of3.func_78787_b(128, 128);
      this.of3.field_78809_i = true;
      this.setRotation(this.of3, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.of4 = new ModelRenderer(this, 15, 45);
      this.of4.func_78789_a(0.0F, 0.0F, 0.0F, 1, 8, 1);
      this.of4.func_78793_a(0.0F, 16.0F, 2.0F);
      this.of4.func_78787_b(128, 128);
      this.of4.field_78809_i = true;
      this.setRotation(this.of4, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.center = new ModelRenderer(this, 0, 0);
      this.center.func_78789_a(0.0F, -30.0F, 0.0F, 1, 30, 1);
      this.center.func_78793_a(0.0F, 16.0F, 0.0F);
      this.center.func_78787_b(128, 128);
      this.center.field_78809_i = true;
      this.setRotation(this.center, 0.0F, 0.0F, 0.0F);
      this.tis1 = new ModelRenderer(this, 25, 0);
      this.tis1.func_78789_a(0.0F, -25.0F, 0.0F, 1, 25, 1);
      this.tis1.func_78793_a(0.0F, 16.0F, 0.0F);
      this.tis1.func_78787_b(128, 128);
      this.tis1.field_78809_i = true;
      this.setRotation(this.tis1, 0.2617994F, 0.0F, 0.0F);
      this.tis2 = new ModelRenderer(this, 30, 0);
      this.tis2.func_78789_a(0.0F, -25.0F, 0.0F, 1, 25, 1);
      this.tis2.func_78793_a(0.0F, 16.0F, 0.0F);
      this.tis2.func_78787_b(128, 128);
      this.tis2.field_78809_i = true;
      this.setRotation(this.tis2, -0.2617994F, 0.0F, 0.0F);
      this.tis3 = new ModelRenderer(this, 35, 0);
      this.tis3.func_78789_a(0.0F, -25.0F, 0.0F, 1, 25, 1);
      this.tis3.func_78793_a(0.0F, 16.0F, 0.0F);
      this.tis3.func_78787_b(128, 128);
      this.tis3.field_78809_i = true;
      this.setRotation(this.tis3, 0.0F, 0.0F, 0.2617994F);
      this.tis4 = new ModelRenderer(this, 40, 0);
      this.tis4.func_78789_a(0.0F, -25.0F, 0.0F, 1, 25, 1);
      this.tis4.func_78793_a(0.0F, 16.0F, 0.0F);
      this.tis4.func_78787_b(128, 128);
      this.tis4.field_78809_i = true;
      this.setRotation(this.tis4, 0.0F, 0.0F, -0.2617994F);
      this.tos1 = new ModelRenderer(this, 5, 0);
      this.tos1.func_78789_a(0.0F, -20.0F, 0.0F, 1, 20, 1);
      this.tos1.func_78793_a(0.0F, 16.0F, 2.0F);
      this.tos1.func_78787_b(128, 128);
      this.tos1.field_78809_i = true;
      this.setRotation(this.tos1, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.tos2 = new ModelRenderer(this, 10, 0);
      this.tos2.func_78789_a(-2.0F, -20.0F, 0.0F, 1, 20, 1);
      this.tos2.func_78793_a(0.0F, 16.0F, 0.0F);
      this.tos2.func_78787_b(128, 128);
      this.tos2.field_78809_i = true;
      this.setRotation(this.tos2, 0.0F, 0.0F, (-(float)Math.PI / 6F));
      this.tos3 = new ModelRenderer(this, 15, 0);
      this.tos3.func_78789_a(0.0F, -20.0F, 0.0F, 1, 20, 1);
      this.tos3.func_78793_a(2.0F, 16.0F, 0.0F);
      this.tos3.func_78787_b(128, 128);
      this.tos3.field_78809_i = true;
      this.setRotation(this.tos3, 0.0F, 0.0F, ((float)Math.PI / 6F));
      this.tos4 = new ModelRenderer(this, 20, 0);
      this.tos4.func_78789_a(0.0F, -20.0F, 0.0F, 1, 20, 1);
      this.tos4.func_78793_a(0.0F, 16.0F, -2.0F);
      this.tos4.func_78787_b(128, 128);
      this.tos4.field_78809_i = true;
      this.setRotation(this.tos4, ((float)Math.PI / 6F), 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Urchin u = (Urchin)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle;
      float newangle1;
      float newangle2;
      float newangle3;
      float newangle4;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 0.7F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
         newangle1 = MathHelper.func_76134_b(f2 * 1.7F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
         newangle2 = MathHelper.func_76134_b(f2 * 1.65F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
         newangle3 = MathHelper.func_76134_b(f2 * 1.75F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
         newangle4 = MathHelper.func_76134_b(f2 * 1.8F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
      } else {
         newangle = 0.0F;
         newangle1 = 0.0F;
         newangle2 = 0.0F;
         newangle3 = 0.0F;
         newangle4 = 0.0F;
      }

      this.if1.field_78795_f = 0.261F + newangle1;
      this.if2.field_78795_f = -0.261F - newangle2;
      this.if3.field_78795_f = newangle3;
      this.if4.field_78795_f = -newangle4;
      this.of1.field_78808_h = -0.523F + newangle;
      this.of2.field_78808_h = 0.523F - newangle;
      this.of3.field_78795_f = -0.523F + newangle;
      this.of4.field_78795_f = 0.523F - newangle;
      float newangle5;
      float newangle6;
      float newangle7;
      float newangle8;
      if (u.getAttacking() != 0) {
         newangle = (float)((double)(f2 * 0.2F) % (Math.PI * 2D));
         newangle1 = MathHelper.func_76134_b(f2 * 0.7F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle2 = MathHelper.func_76134_b(f2 * 0.65F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle3 = MathHelper.func_76134_b(f2 * 0.75F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle4 = MathHelper.func_76134_b(f2 * 0.8F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle5 = MathHelper.func_76134_b(f2 * 0.55F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle6 = MathHelper.func_76134_b(f2 * 0.45F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle7 = MathHelper.func_76134_b(f2 * 0.35F * this.wingspeed) * (float)Math.PI * 0.06F;
         newangle8 = MathHelper.func_76134_b(f2 * 0.4F * this.wingspeed) * (float)Math.PI * 0.06F;
      } else {
         newangle = (float)((double)(f2 * 0.02F) % (Math.PI * 2D));
         newangle1 = MathHelper.func_76134_b(f2 * 0.07F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle2 = MathHelper.func_76134_b(f2 * 0.065F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle3 = MathHelper.func_76134_b(f2 * 0.075F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle4 = MathHelper.func_76134_b(f2 * 0.08F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle5 = MathHelper.func_76134_b(f2 * 0.055F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle6 = MathHelper.func_76134_b(f2 * 0.045F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle7 = MathHelper.func_76134_b(f2 * 0.035F * this.wingspeed) * (float)Math.PI * 0.02F;
         newangle8 = MathHelper.func_76134_b(f2 * 0.04F * this.wingspeed) * (float)Math.PI * 0.02F;
      }

      this.center.field_78796_g = newangle;
      this.tis1.field_78795_f = 0.261F + newangle1;
      this.tis2.field_78795_f = -0.261F + newangle2;
      this.tis3.field_78795_f = newangle3;
      this.tis4.field_78795_f = newangle4;
      this.tis1.field_78808_h = newangle5;
      this.tis2.field_78808_h = newangle6;
      this.tis3.field_78808_h = 0.261F + newangle7;
      this.tis4.field_78808_h = -0.261F + newangle8;
      this.tos1.field_78795_f = -0.532F + newangle1;
      this.tos2.field_78795_f = newangle7;
      this.tos3.field_78795_f = newangle3;
      this.tos4.field_78795_f = 0.532F + newangle5;
      this.tos1.field_78808_h = newangle4;
      this.tos2.field_78808_h = -0.523F + newangle6;
      this.tos3.field_78808_h = 0.523F + newangle2;
      this.tos4.field_78808_h = newangle8;
      this.if1.func_78785_a(f5);
      this.if2.func_78785_a(f5);
      this.if3.func_78785_a(f5);
      this.if4.func_78785_a(f5);
      this.of1.func_78785_a(f5);
      this.of2.func_78785_a(f5);
      this.of3.func_78785_a(f5);
      this.of4.func_78785_a(f5);
      this.center.func_78785_a(f5);
      this.tis1.func_78785_a(f5);
      this.tis2.func_78785_a(f5);
      this.tis3.func_78785_a(f5);
      this.tis4.func_78785_a(f5);
      this.tos1.func_78785_a(f5);
      this.tos2.func_78785_a(f5);
      this.tos3.func_78785_a(f5);
      this.tos4.func_78785_a(f5);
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
