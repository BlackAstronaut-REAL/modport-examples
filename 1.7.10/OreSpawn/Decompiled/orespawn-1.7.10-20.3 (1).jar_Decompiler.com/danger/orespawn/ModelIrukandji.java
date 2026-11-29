package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelIrukandji extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer t11;
   ModelRenderer t12;
   ModelRenderer t21;
   ModelRenderer t22;
   ModelRenderer t31;
   ModelRenderer t32;
   ModelRenderer t41;
   ModelRenderer t42;

   public ModelIrukandji(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.body = new ModelRenderer(this, 0, 9);
      this.body.func_78789_a(-2.0F, 0.0F, -2.0F, 4, 4, 4);
      this.body.func_78793_a(0.0F, 6.0F, 0.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.t11 = new ModelRenderer(this, 25, 0);
      this.t11.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t11.func_78793_a(1.0F, 10.0F, -2.0F);
      this.t11.func_78787_b(64, 32);
      this.t11.field_78809_i = true;
      this.setRotation(this.t11, 0.0F, 0.0F, 0.0F);
      this.t12 = new ModelRenderer(this, 5, 0);
      this.t12.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t12.func_78793_a(1.0F, 17.0F, -2.0F);
      this.t12.func_78787_b(64, 32);
      this.t12.field_78809_i = true;
      this.setRotation(this.t12, 0.0F, 0.0F, 0.0F);
      this.t21 = new ModelRenderer(this, 0, 0);
      this.t21.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t21.func_78793_a(-2.0F, 10.0F, -2.0F);
      this.t21.func_78787_b(64, 32);
      this.t21.field_78809_i = true;
      this.setRotation(this.t21, 0.0F, 0.0F, 0.0F);
      this.t22 = new ModelRenderer(this, 20, 0);
      this.t22.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t22.func_78793_a(-2.0F, 17.0F, -2.0F);
      this.t22.func_78787_b(64, 32);
      this.t22.field_78809_i = true;
      this.setRotation(this.t22, 0.0F, 0.0F, 0.0F);
      this.t31 = new ModelRenderer(this, 30, 0);
      this.t31.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t31.func_78793_a(1.0F, 10.0F, 1.0F);
      this.t31.func_78787_b(64, 32);
      this.t31.field_78809_i = true;
      this.setRotation(this.t31, 0.0F, 0.0F, 0.0F);
      this.t32 = new ModelRenderer(this, 10, 0);
      this.t32.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t32.func_78793_a(1.0F, 17.0F, 1.0F);
      this.t32.func_78787_b(64, 32);
      this.t32.field_78809_i = true;
      this.setRotation(this.t32, 0.0F, 0.0F, 0.0F);
      this.t41 = new ModelRenderer(this, 35, 0);
      this.t41.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t41.func_78793_a(-2.0F, 10.0F, 1.0F);
      this.t41.func_78787_b(64, 32);
      this.t41.field_78809_i = true;
      this.setRotation(this.t41, 0.0F, 0.0F, 0.0F);
      this.t42 = new ModelRenderer(this, 15, 0);
      this.t42.func_78789_a(0.0F, 0.0F, 0.0F, 1, 7, 1);
      this.t42.func_78793_a(-2.0F, 17.0F, 1.0F);
      this.t42.func_78787_b(64, 32);
      this.t42.field_78809_i = true;
      this.setRotation(this.t42, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Irukandji e = (Irukandji)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      newangle = MathHelper.func_76134_b(f2 * 0.55F) * (float)Math.PI * 0.15F;
      this.t11.field_78795_f = newangle;
      float d1 = (float)(Math.sin((double)newangle) * (double)7.0F);
      float d2 = (float)(Math.cos((double)newangle) * (double)7.0F);
      this.t12.field_78798_e = this.t11.field_78798_e + d1;
      newangle = MathHelper.func_76134_b(f2 * 0.35F) * (float)Math.PI * 0.1F;
      this.t11.field_78808_h = newangle;
      float d3 = (float)(Math.cos((double)newangle) * (double)d2);
      float d4 = (float)(Math.sin((double)newangle) * (double)d2);
      this.t12.field_78800_c = this.t11.field_78800_c - d4;
      this.t12.field_78797_d = this.t11.field_78797_d + d3;
      newangle = MathHelper.func_76134_b(f2 * 0.45F) * (float)Math.PI * 0.15F;
      this.t12.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.25F) * (float)Math.PI * 0.1F;
      this.t12.field_78808_h = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.65F) * (float)Math.PI * 0.15F;
      this.t21.field_78795_f = newangle;
      d1 = (float)(Math.sin((double)newangle) * (double)7.0F);
      d2 = (float)(Math.cos((double)newangle) * (double)7.0F);
      this.t22.field_78798_e = this.t21.field_78798_e + d1;
      newangle = MathHelper.func_76134_b(f2 * 0.45F) * (float)Math.PI * 0.1F;
      this.t21.field_78808_h = newangle;
      d3 = (float)(Math.cos((double)newangle) * (double)d2);
      d4 = (float)(Math.sin((double)newangle) * (double)d2);
      this.t22.field_78800_c = this.t21.field_78800_c - d4;
      this.t22.field_78797_d = this.t21.field_78797_d + d3;
      newangle = MathHelper.func_76134_b(f2 * 0.55F) * (float)Math.PI * 0.15F;
      this.t22.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.35F) * (float)Math.PI * 0.1F;
      this.t22.field_78808_h = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.5F) * (float)Math.PI * 0.15F;
      this.t31.field_78795_f = newangle;
      d1 = (float)(Math.sin((double)newangle) * (double)7.0F);
      d2 = (float)(Math.cos((double)newangle) * (double)7.0F);
      this.t32.field_78798_e = this.t31.field_78798_e + d1;
      newangle = MathHelper.func_76134_b(f2 * 0.3F) * (float)Math.PI * 0.1F;
      this.t31.field_78808_h = newangle;
      d3 = (float)(Math.cos((double)newangle) * (double)d2);
      d4 = (float)(Math.sin((double)newangle) * (double)d2);
      this.t32.field_78800_c = this.t31.field_78800_c - d4;
      this.t32.field_78797_d = this.t31.field_78797_d + d3;
      newangle = MathHelper.func_76134_b(f2 * 0.4F) * (float)Math.PI * 0.15F;
      this.t32.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.2F) * (float)Math.PI * 0.1F;
      this.t32.field_78808_h = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.57F) * (float)Math.PI * 0.15F;
      this.t41.field_78795_f = newangle;
      d1 = (float)(Math.sin((double)newangle) * (double)7.0F);
      d2 = (float)(Math.cos((double)newangle) * (double)7.0F);
      this.t42.field_78798_e = this.t41.field_78798_e + d1;
      newangle = MathHelper.func_76134_b(f2 * 0.37F) * (float)Math.PI * 0.1F;
      this.t41.field_78808_h = newangle;
      d3 = (float)(Math.cos((double)newangle) * (double)d2);
      d4 = (float)(Math.sin((double)newangle) * (double)d2);
      this.t42.field_78800_c = this.t41.field_78800_c - d4;
      this.t42.field_78797_d = this.t41.field_78797_d + d3;
      newangle = MathHelper.func_76134_b(f2 * 0.48F) * (float)Math.PI * 0.15F;
      this.t42.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.29F) * (float)Math.PI * 0.1F;
      this.t42.field_78808_h = newangle;
      this.body.func_78785_a(f5);
      this.t11.func_78785_a(f5);
      this.t12.func_78785_a(f5);
      this.t21.func_78785_a(f5);
      this.t22.func_78785_a(f5);
      this.t31.func_78785_a(f5);
      this.t32.func_78785_a(f5);
      this.t41.func_78785_a(f5);
      this.t42.func_78785_a(f5);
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
