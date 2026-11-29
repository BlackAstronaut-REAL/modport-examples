package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBrutalfly extends ModelBase {
   ModelRenderer body;
   ModelRenderer leftwing;
   ModelRenderer rightwing;
   ModelRenderer leftwing2;
   ModelRenderer rightwing2;
   ModelRenderer leftwing3;
   ModelRenderer rightwing3;
   ModelRenderer head;
   ModelRenderer leftwing4;
   ModelRenderer rightwing4;
   ModelRenderer leftwing5;
   ModelRenderer leftwing6;
   ModelRenderer rightwing5;
   ModelRenderer rightwing6;
   private float wingspeed = 1.0F;

   public ModelBrutalfly(float f1) {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.wingspeed = f1;
      this.body = new ModelRenderer(this, 21, 19);
      this.body.func_78789_a(0.0F, 0.0F, -4.0F, 1, 1, 8);
      this.body.func_78793_a(0.0F, 17.0F, 0.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.leftwing = new ModelRenderer(this, 43, 24);
      this.leftwing.func_78789_a(0.0F, 0.0F, -4.0F, 1, 1, 5);
      this.leftwing.func_78793_a(1.0F, 17.0F, 0.0F);
      this.leftwing.func_78787_b(64, 32);
      this.leftwing.field_78809_i = true;
      this.setRotation(this.leftwing, 0.0F, 0.0F, 0.0F);
      this.rightwing = new ModelRenderer(this, 43, 17);
      this.rightwing.func_78789_a(-1.0F, 0.0F, -4.0F, 1, 1, 5);
      this.rightwing.func_78793_a(0.0F, 17.0F, 0.0F);
      this.rightwing.func_78787_b(64, 32);
      this.rightwing.field_78809_i = true;
      this.setRotation(this.rightwing, 0.0F, 0.0F, 0.0F);
      this.leftwing2 = new ModelRenderer(this, 0, 0);
      this.leftwing2.func_78789_a(1.0F, 0.0F, -6.0F, 6, 1, 7);
      this.leftwing2.func_78793_a(1.0F, 17.0F, 0.0F);
      this.leftwing2.func_78787_b(64, 32);
      this.leftwing2.field_78809_i = true;
      this.setRotation(this.leftwing2, 0.0F, 0.0F, 0.0F);
      this.rightwing2 = new ModelRenderer(this, 29, 0);
      this.rightwing2.func_78789_a(-7.0F, 0.0F, -6.0F, 6, 1, 7);
      this.rightwing2.func_78793_a(0.0F, 17.0F, 0.0F);
      this.rightwing2.func_78787_b(64, 32);
      this.rightwing2.field_78809_i = true;
      this.setRotation(this.rightwing2, 0.0F, 0.0F, 0.0F);
      this.leftwing3 = new ModelRenderer(this, 0, 9);
      this.leftwing3.func_78789_a(0.0F, 0.0F, 1.0F, 5, 1, 5);
      this.leftwing3.func_78793_a(1.0F, 17.0F, 0.0F);
      this.leftwing3.func_78787_b(64, 32);
      this.leftwing3.field_78809_i = true;
      this.setRotation(this.leftwing3, 0.0F, 0.0F, 0.0F);
      this.rightwing3 = new ModelRenderer(this, 27, 9);
      this.rightwing3.func_78789_a(-5.0F, 0.0F, 1.0F, 5, 1, 5);
      this.rightwing3.func_78793_a(0.0F, 17.0F, 0.0F);
      this.rightwing3.func_78787_b(64, 32);
      this.rightwing3.field_78809_i = true;
      this.setRotation(this.rightwing3, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 21, 11);
      this.head.func_78789_a(0.0F, 0.0F, -6.0F, 1, 1, 1);
      this.head.func_78793_a(0.0F, 17.0F, 1.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.leftwing4 = new ModelRenderer(this, 2, 24);
      this.leftwing4.func_78789_a(0.0F, 0.0F, 6.0F, 2, 1, 7);
      this.leftwing4.func_78793_a(1.0F, 17.0F, 0.0F);
      this.leftwing4.func_78787_b(64, 32);
      this.leftwing4.field_78809_i = true;
      this.setRotation(this.leftwing4, 0.0F, 0.0F, 0.0F);
      this.rightwing4 = new ModelRenderer(this, 2, 16);
      this.rightwing4.func_78789_a(-2.0F, 0.0F, 6.0F, 2, 1, 7);
      this.rightwing4.func_78793_a(0.0F, 17.0F, 0.0F);
      this.rightwing4.func_78787_b(64, 32);
      this.rightwing4.field_78809_i = true;
      this.setRotation(this.rightwing4, 0.0F, 0.0F, 0.0F);
      this.leftwing5 = new ModelRenderer(this, 21, 16);
      this.leftwing5.func_78789_a(1.0F, 0.0F, -7.0F, 1, 1, 1);
      this.leftwing5.func_78793_a(1.0F, 17.0F, 0.0F);
      this.leftwing5.func_78787_b(64, 32);
      this.leftwing5.field_78809_i = true;
      this.setRotation(this.leftwing5, 0.0F, 0.0F, 0.0F);
      this.leftwing6 = new ModelRenderer(this, 50, 10);
      this.leftwing6.func_78789_a(7.0F, 0.0F, -6.0F, 2, 1, 1);
      this.leftwing6.func_78793_a(1.0F, 17.0F, 0.0F);
      this.leftwing6.func_78787_b(64, 32);
      this.leftwing6.field_78809_i = true;
      this.setRotation(this.leftwing6, 0.0F, 0.0F, 0.0F);
      this.rightwing5 = new ModelRenderer(this, 27, 16);
      this.rightwing5.func_78789_a(-2.0F, 0.0F, -7.0F, 1, 1, 1);
      this.rightwing5.func_78793_a(0.0F, 17.0F, 0.0F);
      this.rightwing5.func_78787_b(64, 32);
      this.rightwing5.field_78809_i = true;
      this.setRotation(this.rightwing5, 0.0F, 0.0F, 0.0F);
      this.rightwing6 = new ModelRenderer(this, 50, 13);
      this.rightwing6.func_78789_a(-9.0F, 0.0F, -6.0F, 2, 1, 1);
      this.rightwing6.func_78793_a(0.0F, 17.0F, 0.0F);
      this.rightwing6.func_78787_b(64, 32);
      this.rightwing6.field_78809_i = true;
      this.setRotation(this.rightwing6, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.rightwing.field_78808_h = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.25F;
      this.rightwing2.field_78808_h = this.rightwing.field_78808_h;
      this.rightwing3.field_78808_h = this.rightwing.field_78808_h;
      this.rightwing4.field_78808_h = this.rightwing.field_78808_h;
      this.rightwing5.field_78808_h = this.rightwing.field_78808_h;
      this.rightwing6.field_78808_h = this.rightwing.field_78808_h;
      this.leftwing.field_78808_h = -this.rightwing.field_78808_h;
      this.leftwing2.field_78808_h = -this.rightwing.field_78808_h;
      this.leftwing3.field_78808_h = -this.rightwing.field_78808_h;
      this.leftwing4.field_78808_h = -this.rightwing.field_78808_h;
      this.leftwing5.field_78808_h = -this.rightwing.field_78808_h;
      this.leftwing6.field_78808_h = -this.rightwing.field_78808_h;
      this.leftwing.func_78785_a(f5);
      this.rightwing.func_78785_a(f5);
      this.leftwing2.func_78785_a(f5);
      this.rightwing2.func_78785_a(f5);
      this.leftwing3.func_78785_a(f5);
      this.rightwing3.func_78785_a(f5);
      this.leftwing4.func_78785_a(f5);
      this.rightwing4.func_78785_a(f5);
      this.leftwing5.func_78785_a(f5);
      this.rightwing5.func_78785_a(f5);
      this.leftwing6.func_78785_a(f5);
      this.rightwing6.func_78785_a(f5);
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
