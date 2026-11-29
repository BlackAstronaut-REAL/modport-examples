package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelAlosaurus extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer Shape18;
   ModelRenderer Shape19;
   ModelRenderer Shape20;
   ModelRenderer Shape21;
   ModelRenderer Shape1;
   ModelRenderer Shape2;
   ModelRenderer Shape3;
   ModelRenderer Shape4;
   ModelRenderer Shape5;
   ModelRenderer Shape6;
   ModelRenderer jaw;
   ModelRenderer leftleg;
   ModelRenderer leftleg2;
   ModelRenderer leftleg3;
   ModelRenderer Shape11;
   ModelRenderer rightleg;
   ModelRenderer rightleg2;
   ModelRenderer rightleg3;
   ModelRenderer leftleg4;
   ModelRenderer rightleg4;
   ModelRenderer Shape17;

   public ModelAlosaurus(float f1) {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.wingspeed = f1;
      this.Shape18 = new ModelRenderer(this, 91, 114);
      this.Shape18.func_78789_a(0.0F, 0.0F, 0.0F, 2, 4, 5);
      this.Shape18.func_78793_a(3.3F, -25.0F, -27.0F);
      this.Shape18.func_78787_b(128, 128);
      this.Shape18.field_78809_i = true;
      this.setRotation(this.Shape18, 0.5759587F, 0.0F, 0.5585054F);
      this.Shape19 = new ModelRenderer(this, 71, 114);
      this.Shape19.func_78789_a(0.0F, 0.0F, 0.0F, 2, 4, 5);
      this.Shape19.func_78793_a(-4.0F, -24.0F, -28.0F);
      this.Shape19.func_78787_b(128, 128);
      this.Shape19.field_78809_i = true;
      this.setRotation(this.Shape19, 0.5759587F, 0.0F, -0.5585054F);
      this.Shape20 = new ModelRenderer(this, 91, 30);
      this.Shape20.func_78789_a(0.0F, 0.0F, 0.0F, 2, 7, 5);
      this.Shape20.func_78793_a(5.0F, -8.0F, -6.0F);
      this.Shape20.func_78787_b(128, 128);
      this.Shape20.field_78809_i = true;
      this.setRotation(this.Shape20, 0.3839724F, 0.0F, 0.0F);
      this.Shape21 = new ModelRenderer(this, 93, 46);
      this.Shape21.func_78789_a(-2.0F, 0.0F, 0.0F, 2, 7, 5);
      this.Shape21.func_78793_a(-4.0F, -8.0F, -6.0F);
      this.Shape21.func_78787_b(128, 128);
      this.Shape21.field_78809_i = true;
      this.setRotation(this.Shape21, 0.3839724F, 0.0F, 0.0F);
      this.Shape1 = new ModelRenderer(this, 0, 0);
      this.Shape1.func_78789_a(-7.0F, 0.0F, 0.0F, 10, 18, 31);
      this.Shape1.func_78793_a(2.5F, -19.0F, -8.0F);
      this.Shape1.func_78787_b(128, 128);
      this.Shape1.field_78809_i = true;
      this.setRotation(this.Shape1, 0.0F, 0.0F, 0.0F);
      this.Shape2 = new ModelRenderer(this, 62, 0);
      this.Shape2.func_78789_a(-5.0F, 0.0F, 0.0F, 10, 11, 11);
      this.Shape2.func_78793_a(0.5F, -19.0F, 23.0F);
      this.Shape2.func_78787_b(128, 128);
      this.Shape2.field_78809_i = true;
      this.setRotation(this.Shape2, 0.0F, 0.0F, 0.0F);
      this.Shape3 = new ModelRenderer(this, 10, 54);
      this.Shape3.func_78789_a(-3.0F, 0.0F, 0.0F, 7, 7, 25);
      this.Shape3.func_78793_a(0.0F, -19.0F, 34.0F);
      this.Shape3.func_78787_b(128, 128);
      this.Shape3.field_78809_i = true;
      this.setRotation(this.Shape3, 0.0F, 0.0F, 0.0F);
      this.Shape4 = new ModelRenderer(this, 68, 88);
      this.Shape4.func_78789_a(-5.0F, 0.0F, 0.0F, 8, 9, 16);
      this.Shape4.func_78793_a(1.5F, -25.0F, -16.0F);
      this.Shape4.func_78787_b(128, 128);
      this.Shape4.field_78809_i = true;
      this.setRotation(this.Shape4, -0.4014257F, 0.0F, 0.0F);
      this.Shape5 = new ModelRenderer(this, 75, 65);
      this.Shape5.func_78789_a(0.0F, 0.0F, 0.0F, 9, 9, 12);
      this.Shape5.func_78793_a(-4.0F, -25.0F, -27.0F);
      this.Shape5.func_78787_b(128, 128);
      this.Shape5.field_78809_i = true;
      this.setRotation(this.Shape5, 0.0F, 0.0F, 0.0F);
      this.Shape6 = new ModelRenderer(this, 0, 50);
      this.Shape6.func_78789_a(0.0F, 0.0F, 0.0F, 7, 9, 9);
      this.Shape6.func_78793_a(-3.0F, -25.0F, -36.0F);
      this.Shape6.func_78787_b(128, 128);
      this.Shape6.field_78809_i = true;
      this.setRotation(this.Shape6, 0.0F, 0.0F, 0.0F);
      this.jaw = new ModelRenderer(this, 0, 86);
      this.jaw.func_78789_a(-5.0F, 0.0F, -10.0F, 7, 1, 13);
      this.jaw.func_78793_a(2.0F, -15.0F, -24.0F);
      this.jaw.func_78787_b(128, 128);
      this.jaw.field_78809_i = true;
      this.setRotation(this.jaw, 0.5201081F, 0.0F, 0.0F);
      this.leftleg = new ModelRenderer(this, 0, 0);
      this.leftleg.func_78789_a(-1.0F, 0.0F, 0.0F, 3, 16, 10);
      this.leftleg.func_78793_a(6.0F, -10.0F, 11.0F);
      this.leftleg.func_78787_b(128, 128);
      this.leftleg.field_78809_i = true;
      this.setRotation(this.leftleg, -0.1745329F, 0.0F, 0.0F);
      this.leftleg2 = new ModelRenderer(this, 0, 106);
      this.leftleg2.func_78789_a(-1.0F, 12.0F, -8.0F, 3, 15, 5);
      this.leftleg2.func_78793_a(6.0F, -10.0F, 11.0F);
      this.leftleg2.func_78787_b(128, 128);
      this.leftleg2.field_78809_i = true;
      this.setRotation(this.leftleg2, 0.5061455F, 0.0F, 0.0F);
      this.leftleg3 = new ModelRenderer(this, 112, 89);
      this.leftleg3.func_78789_a(-1.0F, 19.0F, 16.0F, 3, 9, 3);
      this.leftleg3.func_78793_a(6.0F, -10.0F, 11.0F);
      this.leftleg3.func_78787_b(128, 128);
      this.leftleg3.field_78809_i = true;
      this.setRotation(this.leftleg3, -0.4014257F, 0.0F, 0.0F);
      this.Shape11 = new ModelRenderer(this, 0, 72);
      this.Shape11.func_78789_a(0.0F, 0.0F, 0.0F, 2, 10, 2);
      this.Shape11.func_78793_a(5.0F, -5.0F, -3.0F);
      this.Shape11.func_78787_b(128, 128);
      this.Shape11.field_78809_i = true;
      this.setRotation(this.Shape11, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.rightleg = new ModelRenderer(this, 54, 51);
      this.rightleg.func_78789_a(0.0F, 0.0F, 0.0F, 3, 16, 10);
      this.rightleg.func_78793_a(-7.0F, -10.0F, 11.0F);
      this.rightleg.func_78787_b(128, 128);
      this.rightleg.field_78809_i = true;
      this.setRotation(this.rightleg, -0.1745329F, 0.0F, 0.0F);
      this.rightleg2 = new ModelRenderer(this, 23, 106);
      this.rightleg2.func_78789_a(0.0F, 12.0F, -8.0F, 3, 15, 5);
      this.rightleg2.func_78793_a(-7.0F, -10.0F, 11.0F);
      this.rightleg2.func_78787_b(128, 128);
      this.rightleg2.field_78809_i = true;
      this.setRotation(this.rightleg2, 0.5061455F, 0.0F, 0.0F);
      this.rightleg3 = new ModelRenderer(this, 70, 90);
      this.rightleg3.func_78789_a(0.0F, 19.0F, 16.0F, 3, 9, 3);
      this.rightleg3.func_78793_a(-7.0F, -10.0F, 11.0F);
      this.rightleg3.func_78787_b(128, 128);
      this.rightleg3.field_78809_i = true;
      this.setRotation(this.rightleg3, -0.4014257F, 0.0F, 0.0F);
      this.leftleg4 = new ModelRenderer(this, 42, 113);
      this.leftleg4.func_78789_a(-1.0F, 31.0F, -1.0F, 3, 3, 8);
      this.leftleg4.func_78793_a(6.0F, -10.0F, 11.0F);
      this.leftleg4.func_78787_b(128, 128);
      this.leftleg4.field_78809_i = true;
      this.setRotation(this.leftleg4, 0.0F, 0.0F, 0.0F);
      this.rightleg4 = new ModelRenderer(this, 44, 93);
      this.rightleg4.func_78789_a(0.0F, 31.0F, -1.0F, 3, 3, 8);
      this.rightleg4.func_78793_a(-7.0F, -10.0F, 11.0F);
      this.rightleg4.func_78787_b(128, 128);
      this.rightleg4.field_78809_i = true;
      this.setRotation(this.rightleg4, 0.0F, 0.0F, 0.0F);
      this.Shape17 = new ModelRenderer(this, 112, 60);
      this.Shape17.func_78789_a(-2.0F, 0.0F, 0.0F, 2, 10, 2);
      this.Shape17.func_78793_a(-4.0F, -3.533333F, -3.0F);
      this.Shape17.func_78787_b(128, 128);
      this.Shape17.field_78809_i = true;
      this.setRotation(this.Shape17, (-(float)Math.PI / 6F), 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Alosaurus e = (Alosaurus)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.25F * f1;
      } else {
         newangle = 0.0F;
      }

      this.rightleg.field_78795_f = -0.174F + newangle;
      this.rightleg2.field_78795_f = 0.506F + newangle;
      this.rightleg3.field_78795_f = -0.401F + newangle;
      this.rightleg4.field_78795_f = newangle;
      this.leftleg.field_78795_f = -0.174F - newangle;
      this.leftleg2.field_78795_f = 0.506F - newangle;
      this.leftleg3.field_78795_f = -0.401F - newangle;
      this.leftleg4.field_78795_f = -newangle;
      if (e.getAttacking() != 0) {
         this.jaw.field_78795_f = 0.52F + MathHelper.func_76134_b(f2 * 0.45F) * (float)Math.PI * 0.18F;
      } else {
         this.jaw.field_78795_f = 0.1F;
      }

      this.Shape17.field_78795_f = -0.523F + MathHelper.func_76134_b(f2 * 0.1F) * (float)Math.PI * 0.05F;
      this.Shape11.field_78795_f = -0.523F + MathHelper.func_76134_b(f2 * 0.1F) * (float)Math.PI * 0.05F;
      this.Shape18.func_78785_a(f5);
      this.Shape19.func_78785_a(f5);
      this.Shape20.func_78785_a(f5);
      this.Shape21.func_78785_a(f5);
      this.Shape1.func_78785_a(f5);
      this.Shape2.func_78785_a(f5);
      this.Shape3.func_78785_a(f5);
      this.Shape4.func_78785_a(f5);
      this.Shape5.func_78785_a(f5);
      this.Shape6.func_78785_a(f5);
      this.jaw.func_78785_a(f5);
      this.leftleg.func_78785_a(f5);
      this.leftleg2.func_78785_a(f5);
      this.leftleg3.func_78785_a(f5);
      this.Shape11.func_78785_a(f5);
      this.rightleg.func_78785_a(f5);
      this.rightleg2.func_78785_a(f5);
      this.rightleg3.func_78785_a(f5);
      this.leftleg4.func_78785_a(f5);
      this.rightleg4.func_78785_a(f5);
      this.Shape17.func_78785_a(f5);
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
