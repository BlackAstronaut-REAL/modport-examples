package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBasilisk extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body3;
   ModelRenderer body2;
   ModelRenderer body1;
   ModelRenderer body4;
   ModelRenderer body5;
   ModelRenderer body6;
   ModelRenderer tail1;
   ModelRenderer tail2;
   ModelRenderer tail3;
   ModelRenderer tail4;
   ModelRenderer neck2;
   ModelRenderer neck1;
   ModelRenderer head;
   ModelRenderer rog_1;
   ModelRenderer rog_2;
   ModelRenderer rog_3;
   ModelRenderer rog_4;
   ModelRenderer rog_5;
   ModelRenderer rog_6;
   ModelRenderer snout;
   ModelRenderer jaw;

   public ModelBasilisk(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 256;
      this.field_78089_u = 64;
      this.body3 = new ModelRenderer(this, 0, 32);
      this.body3.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.body3.func_78793_a(-8.0F, 8.0F, 0.0F);
      this.body3.func_78787_b(256, 64);
      this.body3.field_78809_i = true;
      this.setRotation(this.body3, 0.0F, 0.0F, 0.0F);
      this.body2 = new ModelRenderer(this, 0, 32);
      this.body2.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.body2.func_78793_a(-8.0F, 4.0F, -10.0F);
      this.body2.func_78787_b(256, 64);
      this.body2.field_78809_i = true;
      this.setRotation(this.body2, -0.2974289F, 0.0F, 0.0F);
      this.body1 = new ModelRenderer(this, 0, 32);
      this.body1.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.body1.func_78793_a(-8.0F, 2.0F, -25.0F);
      this.body1.func_78787_b(256, 64);
      this.body1.field_78809_i = true;
      this.setRotation(this.body1, -0.1487144F, 0.0F, 0.0F);
      this.body4 = new ModelRenderer(this, 0, 32);
      this.body4.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.body4.func_78793_a(-8.0F, 8.0F, 13.0F);
      this.body4.func_78787_b(256, 64);
      this.body4.field_78809_i = true;
      this.setRotation(this.body4, 0.1487144F, 0.0F, 0.0F);
      this.body5 = new ModelRenderer(this, 0, 32);
      this.body5.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.body5.func_78793_a(-8.0F, 5.8F, 28.8F);
      this.body5.func_78787_b(256, 64);
      this.body5.field_78809_i = true;
      this.setRotation(this.body5, 0.0F, 0.0F, 0.0F);
      this.body6 = new ModelRenderer(this, 148, 4);
      this.body6.func_78789_a(0.0F, 0.0F, 0.0F, 15, 15, 17);
      this.body6.func_78793_a(-7.5F, 6.166667F, 44.0F);
      this.body6.func_78787_b(256, 64);
      this.body6.field_78809_i = true;
      this.setRotation(this.body6, -0.1115358F, 0.0F, 0.0F);
      this.tail1 = new ModelRenderer(this, 140, 36);
      this.tail1.func_78789_a(0.0F, 0.0F, 0.0F, 13, 13, 15);
      this.tail1.func_78793_a(-6.5F, 9.0F, 58.0F);
      this.tail1.func_78787_b(256, 64);
      this.tail1.field_78809_i = true;
      this.setRotation(this.tail1, 0.1115358F, 0.0F, 0.0F);
      this.tail2 = new ModelRenderer(this, 64, 41);
      this.tail2.func_78789_a(0.0F, 0.0F, 0.0F, 10, 10, 13);
      this.tail2.func_78793_a(-5.0F, 10.0F, 70.0F);
      this.tail2.func_78787_b(256, 64);
      this.tail2.field_78809_i = true;
      this.setRotation(this.tail2, 0.4089647F, 0.0F, 0.0F);
      this.tail3 = new ModelRenderer(this, 64, 20);
      this.tail3.func_78789_a(0.0F, 0.0F, 0.0F, 8, 8, 13);
      this.tail3.func_78793_a(-4.0F, 6.0F, 82.0F);
      this.tail3.func_78787_b(256, 64);
      this.tail3.field_78809_i = true;
      this.setRotation(this.tail3, 0.2230717F, 0.0F, 0.0F);
      this.tail4 = new ModelRenderer(this, 64, 1);
      this.tail4.func_78789_a(0.0F, 0.0F, 0.0F, 6, 6, 13);
      this.tail4.func_78793_a(-3.0F, 4.0F, 95.0F);
      this.tail4.func_78787_b(256, 64);
      this.tail4.field_78809_i = true;
      this.setRotation(this.tail4, -0.0743572F, 0.0F, 0.0F);
      this.neck2 = new ModelRenderer(this, 0, 32);
      this.neck2.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.neck2.func_78793_a(-8.0F, -4.9F, -26.0F);
      this.neck2.func_78787_b(256, 64);
      this.neck2.field_78809_i = true;
      this.setRotation(this.neck2, -0.8464847F, 0.0F, 0.0F);
      this.neck1 = new ModelRenderer(this, 0, 32);
      this.neck1.func_78789_a(0.0F, 0.0F, 0.0F, 16, 16, 16);
      this.neck1.func_78793_a(-8.0F, -15.0F, -29.0F);
      this.neck1.func_78787_b(256, 64);
      this.neck1.field_78809_i = true;
      this.setRotation(this.neck1, -1.181092F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78789_a(0.0F, 0.0F, 0.0F, 16, 18, 10);
      this.head.func_78793_a(-8.0F, -21.0F, -30.0F);
      this.head.func_78787_b(256, 64);
      this.head.field_78809_i = true;
      this.setRotation(this.head, -1.404164F, 0.0F, 0.0F);
      this.rog_1 = new ModelRenderer(this, 110, 45);
      this.rog_1.func_78789_a(0.0F, 0.0F, 0.0F, 3, 3, 5);
      this.rog_1.func_78793_a(3.0F, -21.0F, -32.0F);
      this.rog_1.func_78787_b(256, 64);
      this.rog_1.field_78809_i = true;
      this.setRotation(this.rog_1, 0.6320364F, 0.2230717F, 0.0F);
      this.rog_2 = new ModelRenderer(this, 110, 45);
      this.rog_2.func_78789_a(0.0F, 0.0F, 0.0F, 3, 3, 5);
      this.rog_2.func_78793_a(-6.0F, -21.0F, -32.8F);
      this.rog_2.func_78787_b(256, 64);
      this.rog_2.field_78809_i = true;
      this.setRotation(this.rog_2, 0.6320364F, -0.2230705F, 0.0F);
      this.rog_3 = new ModelRenderer(this, 52, 0);
      this.rog_3.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 4);
      this.rog_3.func_78793_a(0.4666667F, -21.0F, -31.0F);
      this.rog_3.func_78787_b(256, 64);
      this.rog_3.field_78809_i = true;
      this.setRotation(this.rog_3, 0.6320364F, 0.2230717F, 0.0F);
      this.rog_4 = new ModelRenderer(this, 52, 0);
      this.rog_4.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 4);
      this.rog_4.func_78793_a(-2.466667F, -21.0F, -31.46667F);
      this.rog_4.func_78787_b(256, 64);
      this.rog_4.field_78809_i = true;
      this.setRotation(this.rog_4, 0.6320364F, -0.2230705F, 0.0F);
      this.rog_5 = new ModelRenderer(this, 52, 0);
      this.rog_5.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 4);
      this.rog_5.func_78793_a(-8.0F, -17.0F, -32.0F);
      this.rog_5.func_78787_b(256, 64);
      this.rog_5.field_78809_i = true;
      this.setRotation(this.rog_5, 0.6320364F, -0.6692139F, 0.0F);
      this.rog_6 = new ModelRenderer(this, 52, 0);
      this.rog_6.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 4);
      this.rog_6.func_78793_a(6.4F, -17.0F, -32.0F);
      this.rog_6.func_78787_b(256, 64);
      this.rog_6.field_78809_i = true;
      this.setRotation(this.rog_6, 0.6320364F, 0.6692116F, 0.0F);
      this.snout = new ModelRenderer(this, 102, 1);
      this.snout.func_78789_a(0.0F, 0.0F, 0.0F, 14, 16, 9);
      this.snout.func_78793_a(-7.0F, -17.0F, -43.0F);
      this.snout.func_78787_b(256, 64);
      this.snout.field_78809_i = true;
      this.setRotation(this.snout, -1.404164F, 0.0F, 0.0F);
      this.jaw = new ModelRenderer(this, 106, 26);
      this.jaw.func_78789_a(0.0F, 0.0F, 0.0F, 14, 16, 3);
      this.jaw.func_78793_a(-7.0F, -11.0F, -39.0F);
      this.jaw.func_78787_b(256, 64);
      this.jaw.field_78809_i = true;
      this.setRotation(this.jaw, -0.8836633F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Basilisk e = (Basilisk)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.1F * f1;
      } else {
         newangle = 0.0F;
      }

      float pi4 = 0.7853975F;
      this.body1.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.1F * f1;
      this.body2.field_78798_e = this.body1.field_78798_e + (float)Math.cos((double)this.body1.field_78796_g) * 12.0F;
      this.body2.field_78800_c = this.body1.field_78800_c + (float)Math.sin((double)this.body1.field_78796_g) * 12.0F;
      this.body2.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - pi4) * (float)Math.PI * 0.1F * f1;
      this.body3.field_78798_e = this.body2.field_78798_e + (float)Math.cos((double)this.body2.field_78796_g) * 11.0F;
      this.body3.field_78800_c = this.body2.field_78800_c + (float)Math.sin((double)this.body2.field_78796_g) * 11.0F;
      this.body3.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 2.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.body4.field_78798_e = this.body3.field_78798_e + (float)Math.cos((double)this.body3.field_78796_g) * 12.0F;
      this.body4.field_78800_c = this.body3.field_78800_c + (float)Math.sin((double)this.body3.field_78796_g) * 12.0F;
      this.body4.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 3.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.body5.field_78798_e = this.body4.field_78798_e + (float)Math.cos((double)this.body4.field_78796_g) * 12.0F;
      this.body5.field_78800_c = this.body4.field_78800_c + (float)Math.sin((double)this.body4.field_78796_g) * 12.0F;
      this.body5.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 4.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.body6.field_78798_e = this.body5.field_78798_e + (float)Math.cos((double)this.body5.field_78796_g) * 12.0F;
      this.body6.field_78800_c = this.body5.field_78800_c + 0.5F + (float)Math.sin((double)this.body5.field_78796_g) * 12.0F;
      this.body6.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 5.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.tail1.field_78798_e = this.body6.field_78798_e + (float)Math.cos((double)this.body6.field_78796_g) * 12.0F;
      this.tail1.field_78800_c = this.body6.field_78800_c + 1.0F + (float)Math.sin((double)this.body6.field_78796_g) * 12.0F;
      this.tail1.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 6.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.tail2.field_78798_e = this.tail1.field_78798_e + (float)Math.cos((double)this.tail1.field_78796_g) * 10.0F;
      this.tail2.field_78800_c = this.tail1.field_78800_c + 1.5F + (float)Math.sin((double)this.tail1.field_78796_g) * 10.0F;
      this.tail2.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 7.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.tail3.field_78798_e = this.tail2.field_78798_e + (float)Math.cos((double)this.tail2.field_78796_g) * 10.0F;
      this.tail3.field_78800_c = this.tail2.field_78800_c + 1.0F + (float)Math.sin((double)this.tail2.field_78796_g) * 10.0F;
      this.tail3.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 8.0F * pi4) * (float)Math.PI * 0.1F * f1;
      this.tail4.field_78798_e = this.tail3.field_78798_e + (float)Math.cos((double)this.tail3.field_78796_g) * 10.0F;
      this.tail4.field_78800_c = this.tail3.field_78800_c + 1.0F + (float)Math.sin((double)this.tail3.field_78796_g) * 10.0F;
      this.tail4.field_78796_g = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed - 9.0F * pi4) * (float)Math.PI * 0.1F * f1;
      if (e.getAttacking() != 0) {
         this.jaw.field_78795_f = -1.0F + MathHelper.func_76134_b(f2 * 0.45F) * (float)Math.PI * 0.18F;
      } else {
         this.jaw.field_78795_f = -1.1F;
      }

      this.body3.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      this.body1.func_78785_a(f5);
      this.body4.func_78785_a(f5);
      this.body5.func_78785_a(f5);
      this.body6.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.tail3.func_78785_a(f5);
      this.tail4.func_78785_a(f5);
      this.neck2.func_78785_a(f5);
      this.neck1.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.rog_1.func_78785_a(f5);
      this.rog_2.func_78785_a(f5);
      this.rog_3.func_78785_a(f5);
      this.rog_4.func_78785_a(f5);
      this.rog_5.func_78785_a(f5);
      this.rog_6.func_78785_a(f5);
      this.snout.func_78785_a(f5);
      this.jaw.func_78785_a(f5);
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
