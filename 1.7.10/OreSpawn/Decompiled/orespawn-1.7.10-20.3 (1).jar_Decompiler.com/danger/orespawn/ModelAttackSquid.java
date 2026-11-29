package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelAttackSquid extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer tent1;
   ModelRenderer tent2;
   ModelRenderer tent3;
   ModelRenderer tent4;
   ModelRenderer tent5;
   ModelRenderer tent6;
   ModelRenderer tent7;
   ModelRenderer body;
   ModelRenderer tent8;

   public ModelAttackSquid(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.tent1 = new ModelRenderer(this, 0, 18);
      this.tent1.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 9, 2);
      this.tent1.func_78793_a(5.0F, 15.0F, -1.0F);
      this.tent1.func_78787_b(64, 32);
      this.tent1.field_78809_i = true;
      this.setRotation(this.tent1, -0.9250245F, -1.745329F, 0.0F);
      this.tent2 = new ModelRenderer(this, 0, 18);
      this.tent2.func_78789_a(-8.0F, -1.0F, -1.0F, 8, 2, 2);
      this.tent2.func_78793_a(-2.0F, 15.0F, -3.0F);
      this.tent2.func_78787_b(64, 32);
      this.tent2.field_78809_i = true;
      this.setRotation(this.tent2, -0.1745329F, -0.6632251F, -0.2443461F);
      this.tent3 = new ModelRenderer(this, 0, 18);
      this.tent3.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 10, 2);
      this.tent3.func_78793_a(1.0F, 15.0F, -4.0F);
      this.tent3.func_78787_b(64, 32);
      this.tent3.field_78809_i = true;
      this.setRotation(this.tent3, -1.134464F, 0.3316126F, 0.0F);
      this.tent4 = new ModelRenderer(this, 0, 18);
      this.tent4.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 10, 2);
      this.tent4.func_78793_a(-3.0F, 15.0F, -1.0F);
      this.tent4.func_78787_b(64, 32);
      this.tent4.field_78809_i = true;
      this.setRotation(this.tent4, 0.5585054F, -1.692969F, 0.0F);
      this.tent5 = new ModelRenderer(this, 0, 18);
      this.tent5.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 10, 2);
      this.tent5.func_78793_a(1.0F, 15.0F, 3.0F);
      this.tent5.func_78787_b(64, 32);
      this.tent5.field_78809_i = true;
      this.setRotation(this.tent5, 0.5410521F, 0.2268928F, 0.0F);
      this.tent6 = new ModelRenderer(this, 0, 18);
      this.tent6.func_78789_a(-1.0F, -1.0F, 0.0F, 2, 2, 8);
      this.tent6.func_78793_a(-2.0F, 15.0F, 2.0F);
      this.tent6.func_78787_b(64, 32);
      this.tent6.field_78809_i = true;
      this.setRotation(this.tent6, -0.418879F, -0.6806784F, 0.0F);
      this.tent7 = new ModelRenderer(this, 0, 18);
      this.tent7.func_78789_a(0.0F, -1.0F, -1.0F, 8, 2, 2);
      this.tent7.func_78793_a(3.0F, 15.0F, 1.0F);
      this.tent7.func_78787_b(64, 32);
      this.tent7.field_78809_i = true;
      this.setRotation(this.tent7, -0.1919862F, -0.6632251F, 0.418879F);
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78789_a(-4.0F, -10.0F, -4.0F, 8, 10, 8);
      this.body.func_78793_a(1.0F, 16.0F, -1.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, -0.1919862F, -0.6806784F, 0.0F);
      this.tent8 = new ModelRenderer(this, 0, 18);
      this.tent8.func_78789_a(-1.0F, -1.0F, -8.0F, 2, 2, 8);
      this.tent8.func_78793_a(3.0F, 15.0F, -4.0F);
      this.tent8.func_78787_b(64, 32);
      this.tent8.field_78809_i = true;
      this.setRotation(this.tent8, 0.1919862F, -0.6806784F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      AttackSquid e = (AttackSquid)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangleA = 0.0F;
      float newangleB = 0.0F;
      float newangle8 = 0.0F;
      float newangle1 = 0.0F;
      float newangle2 = 0.0F;
      float newangle3 = 0.0F;
      float newangle4 = 0.0F;
      float newangle5 = 0.0F;
      float newangle6 = 0.0F;
      float newangle7 = 0.0F;
      float pi4 = ((float)Math.PI / 4F);
      if ((double)f1 > 0.1) {
         newangleA = MathHelper.func_76134_b(f2 * 0.25F * this.wingspeed) * (float)Math.PI * 0.04F * f1;
         newangleB = MathHelper.func_76134_b(f2 * 0.39F * this.wingspeed) * (float)Math.PI * 0.04F * f1;
         newangle1 = MathHelper.func_76134_b(f2 * 1.2F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle2 = MathHelper.func_76134_b(f2 * 1.1F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle3 = MathHelper.func_76134_b(f2 * 1.0F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle4 = MathHelper.func_76134_b(f2 * 1.9F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle5 = MathHelper.func_76134_b(f2 * 1.8F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle6 = MathHelper.func_76134_b(f2 * 1.7F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle7 = MathHelper.func_76134_b(f2 * 1.6F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
         newangle8 = MathHelper.func_76134_b(f2 * 1.5F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
      } else {
         newangleA = MathHelper.func_76134_b(f2 * 0.25F * this.wingspeed) * (float)Math.PI * 0.01F;
         newangleB = MathHelper.func_76134_b(f2 * 0.39F * this.wingspeed) * (float)Math.PI * 0.01F;
         newangle1 = MathHelper.func_76134_b(f2 * 1.2F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle2 = MathHelper.func_76134_b(f2 * 1.1F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle3 = MathHelper.func_76134_b(f2 * 1.0F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle4 = MathHelper.func_76134_b(f2 * 1.9F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle5 = MathHelper.func_76134_b(f2 * 1.8F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle6 = MathHelper.func_76134_b(f2 * 1.7F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle7 = MathHelper.func_76134_b(f2 * 1.6F * this.wingspeed) * (float)Math.PI * 0.1F;
         newangle8 = MathHelper.func_76134_b(f2 * 1.5F * this.wingspeed) * (float)Math.PI * 0.1F;
      }

      this.tent1.field_78795_f = newangle1 - 1.03F;
      this.tent7.field_78808_h = newangle2 + 0.37F;
      this.tent5.field_78795_f = newangle3 + 0.6F;
      this.tent6.field_78795_f = newangle4 - 0.48F;
      this.tent4.field_78795_f = newangle5 + 0.63F;
      this.tent2.field_78808_h = newangle6 - 0.26F;
      this.tent3.field_78795_f = newangle7 - 1.03F;
      this.tent8.field_78795_f = newangle8 + 0.43F;
      this.body.field_78795_f = newangleA;
      this.body.field_78808_h = newangleB;
      newangleA = (float)Math.toRadians((double)f3) * 0.75F;
      this.body.field_78796_g = newangleA;
      this.tent1.func_78785_a(f5);
      this.tent2.func_78785_a(f5);
      this.tent3.func_78785_a(f5);
      this.tent4.func_78785_a(f5);
      this.tent5.func_78785_a(f5);
      this.tent6.func_78785_a(f5);
      this.tent7.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.tent8.func_78785_a(f5);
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
