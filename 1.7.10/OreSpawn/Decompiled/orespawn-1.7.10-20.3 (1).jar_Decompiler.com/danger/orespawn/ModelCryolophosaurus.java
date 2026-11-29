package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelCryolophosaurus extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer Shape1;
   ModelRenderer Shape2;
   ModelRenderer Shape3;
   ModelRenderer jaw;
   ModelRenderer Shape5;
   ModelRenderer Shape6;
   ModelRenderer Shape7;
   ModelRenderer Shape8;
   ModelRenderer Shape9;
   ModelRenderer rightleg;
   ModelRenderer Shape11;
   ModelRenderer rightleg2;
   ModelRenderer rightleg3;
   ModelRenderer rightleg4;
   ModelRenderer leftleg;
   ModelRenderer Shape16;
   ModelRenderer Shape17;
   ModelRenderer leftleg2;
   ModelRenderer leftleg3;
   ModelRenderer leftleg4;

   public ModelCryolophosaurus(float f1) {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.wingspeed = f1;
      this.Shape1 = new ModelRenderer(this, 0, 0);
      this.Shape1.func_78789_a(0.0F, 0.0F, 0.0F, 8, 9, 18);
      this.Shape1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Shape1.func_78787_b(128, 128);
      this.Shape1.field_78809_i = true;
      this.setRotation(this.Shape1, 0.0F, 0.0F, 0.0F);
      this.Shape2 = new ModelRenderer(this, 53, 0);
      this.Shape2.func_78789_a(0.0F, 0.0F, 0.0F, 6, 4, 11);
      this.Shape2.func_78793_a(1.0F, -2.0F, -7.0F);
      this.Shape2.func_78787_b(128, 128);
      this.Shape2.field_78809_i = true;
      this.setRotation(this.Shape2, -0.2268928F, 0.0F, 0.0F);
      this.Shape3 = new ModelRenderer(this, 0, 41);
      this.Shape3.func_78789_a(0.0F, 0.0F, 0.0F, 6, 4, 10);
      this.Shape3.func_78793_a(1.0F, -2.0F, -15.0F);
      this.Shape3.func_78787_b(128, 128);
      this.Shape3.field_78809_i = true;
      this.setRotation(this.Shape3, 0.0F, 0.0F, 0.0F);
      this.jaw = new ModelRenderer(this, 0, 30);
      this.jaw.func_78789_a(0.0F, 0.0F, 0.0F, 4, 9, 1);
      this.jaw.func_78793_a(2.0F, 1.0F, -8.0F);
      this.jaw.func_78787_b(128, 128);
      this.jaw.field_78809_i = true;
      this.setRotation(this.jaw, -1.256637F, 0.0F, 0.0F);
      this.Shape5 = new ModelRenderer(this, 91, 0);
      this.Shape5.func_78789_a(0.0F, 0.0F, 0.0F, 6, 6, 7);
      this.Shape5.func_78793_a(1.0F, 0.0F, 18.0F);
      this.Shape5.func_78787_b(128, 128);
      this.Shape5.field_78809_i = true;
      this.setRotation(this.Shape5, 0.0F, 0.0F, 0.0F);
      this.Shape6 = new ModelRenderer(this, 36, 31);
      this.Shape6.func_78789_a(0.0F, 0.0F, 0.0F, 4, 4, 14);
      this.Shape6.func_78793_a(2.0F, 0.0F, 25.0F);
      this.Shape6.func_78787_b(128, 128);
      this.Shape6.field_78809_i = true;
      this.setRotation(this.Shape6, 0.0F, 0.0F, 0.0F);
      this.Shape7 = new ModelRenderer(this, 43, 8);
      this.Shape7.func_78789_a(0.0F, 0.0F, 0.0F, 1, 4, 2);
      this.Shape7.func_78793_a(-1.0F, 8.0F, 0.0F);
      this.Shape7.func_78787_b(128, 128);
      this.Shape7.field_78809_i = true;
      this.setRotation(this.Shape7, 0.1919862F, 0.0F, 0.0F);
      this.Shape8 = new ModelRenderer(this, 9, 0);
      this.Shape8.func_78789_a(0.0F, 0.0F, 0.0F, 1, 3, 1);
      this.Shape8.func_78793_a(-1.0F, 11.0F, 1.0F);
      this.Shape8.func_78787_b(128, 128);
      this.Shape8.field_78809_i = true;
      this.setRotation(this.Shape8, -0.2617994F, 0.0F, 0.0F);
      this.Shape9 = new ModelRenderer(this, 0, 0);
      this.Shape9.func_78789_a(0.0F, 0.0F, 0.0F, 2, 4, 1);
      this.Shape9.func_78793_a(3.0F, -4.0F, -9.0F);
      this.Shape9.func_78787_b(128, 128);
      this.Shape9.field_78809_i = true;
      this.setRotation(this.Shape9, -0.9424778F, 0.0F, 0.0F);
      this.rightleg = new ModelRenderer(this, 0, 58);
      this.rightleg.func_78789_a(0.0F, 0.0F, 0.0F, 2, 10, 6);
      this.rightleg.func_78793_a(-1.0F, 2.0F, 12.0F);
      this.rightleg.func_78787_b(128, 128);
      this.rightleg.field_78809_i = true;
      this.setRotation(this.rightleg, -0.2792527F, 0.0F, 0.0F);
      this.Shape11 = new ModelRenderer(this, 39, 0);
      this.Shape11.func_78789_a(0.0F, 0.0F, 0.0F, 4, 3, 3);
      this.Shape11.func_78793_a(2.0F, -1.0F, -18.0F);
      this.Shape11.func_78787_b(128, 128);
      this.Shape11.field_78809_i = true;
      this.setRotation(this.Shape11, 0.0F, 0.0F, 0.0F);
      this.rightleg2 = new ModelRenderer(this, 0, 77);
      this.rightleg2.func_78789_a(0.0F, 7.0F, -5.0F, 2, 10, 3);
      this.rightleg2.func_78793_a(-1.0F, 2.0F, 12.0F);
      this.rightleg2.func_78787_b(128, 128);
      this.rightleg2.field_78809_i = true;
      this.setRotation(this.rightleg2, 0.3839724F, 0.0F, 0.0F);
      this.rightleg3 = new ModelRenderer(this, 35, 31);
      this.rightleg3.func_78789_a(0.0F, 10.0F, 12.0F, 2, 7, 2);
      this.rightleg3.func_78793_a(-1.0F, 2.0F, 12.0F);
      this.rightleg3.func_78787_b(128, 128);
      this.rightleg3.field_78809_i = true;
      this.setRotation(this.rightleg3, -0.6806784F, 0.0F, 0.0F);
      this.rightleg4 = new ModelRenderer(this, 68, 55);
      this.rightleg4.func_78789_a(0.0F, 20.0F, -5.0F, 2, 2, 6);
      this.rightleg4.func_78793_a(-1.0F, 2.0F, 12.0F);
      this.rightleg4.func_78787_b(128, 128);
      this.rightleg4.field_78809_i = true;
      this.setRotation(this.rightleg4, 0.0F, 0.0F, 0.0F);
      this.leftleg = new ModelRenderer(this, 22, 58);
      this.leftleg.func_78789_a(0.0F, 0.0F, 0.0F, 2, 10, 6);
      this.leftleg.func_78793_a(7.0F, 2.0F, 12.0F);
      this.leftleg.func_78787_b(128, 128);
      this.leftleg.field_78809_i = true;
      this.setRotation(this.leftleg, -0.2792527F, 0.0F, 0.0F);
      this.Shape16 = new ModelRenderer(this, 0, 8);
      this.Shape16.func_78789_a(0.0F, 0.0F, 0.0F, 1, 4, 2);
      this.Shape16.func_78793_a(8.0F, 8.0F, 0.0F);
      this.Shape16.func_78787_b(128, 128);
      this.Shape16.field_78809_i = true;
      this.setRotation(this.Shape16, 0.1919862F, 0.0F, 0.0F);
      this.Shape17 = new ModelRenderer(this, 9, 9);
      this.Shape17.func_78789_a(0.0F, 0.0F, 0.0F, 1, 3, 1);
      this.Shape17.func_78793_a(8.0F, 11.0F, 1.0F);
      this.Shape17.func_78787_b(128, 128);
      this.Shape17.field_78809_i = true;
      this.setRotation(this.Shape17, -0.2617994F, 0.0F, 0.0F);
      this.leftleg2 = new ModelRenderer(this, 16, 77);
      this.leftleg2.func_78789_a(0.0F, 7.0F, -5.0F, 2, 10, 3);
      this.leftleg2.func_78793_a(7.0F, 2.0F, 12.0F);
      this.leftleg2.func_78787_b(128, 128);
      this.leftleg2.field_78809_i = true;
      this.setRotation(this.leftleg2, 0.3839724F, 0.0F, 0.0F);
      this.leftleg3 = new ModelRenderer(this, 67, 31);
      this.leftleg3.func_78789_a(0.0F, 10.0F, 12.0F, 2, 7, 2);
      this.leftleg3.func_78793_a(7.0F, 2.0F, 12.0F);
      this.leftleg3.func_78787_b(128, 128);
      this.leftleg3.field_78809_i = true;
      this.setRotation(this.leftleg3, -0.6806784F, 0.0F, 0.0F);
      this.leftleg4 = new ModelRenderer(this, 47, 56);
      this.leftleg4.func_78789_a(0.0F, 20.0F, -5.0F, 2, 2, 6);
      this.leftleg4.func_78793_a(7.0F, 2.0F, 12.0F);
      this.leftleg4.func_78787_b(128, 128);
      this.leftleg4.field_78809_i = true;
      this.setRotation(this.leftleg4, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.25F * f1;
      } else {
         newangle = 0.0F;
      }

      this.rightleg.field_78795_f = -0.2792527F + newangle;
      this.rightleg2.field_78795_f = 0.384F + newangle;
      this.rightleg3.field_78795_f = -0.68F + newangle;
      this.rightleg4.field_78795_f = newangle;
      this.leftleg.field_78795_f = -0.2792527F - newangle;
      this.leftleg2.field_78795_f = 0.384F - newangle;
      this.leftleg3.field_78795_f = -0.68F - newangle;
      this.leftleg4.field_78795_f = -newangle;
      this.jaw.field_78795_f = -1.15F + MathHelper.func_76134_b(f2 * 0.28F) * (float)Math.PI * 0.1F;
      this.Shape1.func_78785_a(f5);
      this.Shape2.func_78785_a(f5);
      this.Shape3.func_78785_a(f5);
      this.jaw.func_78785_a(f5);
      this.Shape5.func_78785_a(f5);
      this.Shape6.func_78785_a(f5);
      this.Shape7.func_78785_a(f5);
      this.Shape8.func_78785_a(f5);
      this.Shape9.func_78785_a(f5);
      this.rightleg.func_78785_a(f5);
      this.Shape11.func_78785_a(f5);
      this.rightleg2.func_78785_a(f5);
      this.rightleg3.func_78785_a(f5);
      this.rightleg4.func_78785_a(f5);
      this.leftleg.func_78785_a(f5);
      this.Shape16.func_78785_a(f5);
      this.Shape17.func_78785_a(f5);
      this.leftleg2.func_78785_a(f5);
      this.leftleg3.func_78785_a(f5);
      this.leftleg4.func_78785_a(f5);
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
