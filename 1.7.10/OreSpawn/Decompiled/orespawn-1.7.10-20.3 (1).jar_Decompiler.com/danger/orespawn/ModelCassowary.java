package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelCassowary extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer tail;
   ModelRenderer body;
   ModelRenderer neck1;
   ModelRenderer neck;
   ModelRenderer head;
   ModelRenderer beak;
   ModelRenderer leg1;
   ModelRenderer leg2;
   ModelRenderer crest;
   ModelRenderer foot1;
   ModelRenderer foot2;
   ModelRenderer gobbler;

   public ModelCassowary(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.tail = new ModelRenderer(this, 38, 16);
      this.tail.func_78789_a(-3.0F, 0.0F, 0.0F, 6, 9, 7);
      this.tail.func_78793_a(0.0F, 8.0F, 1.0F);
      this.tail.func_78787_b(64, 32);
      this.tail.field_78809_i = true;
      this.setRotation(this.tail, 0.8922867F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 0, 13);
      this.body.func_78789_a(-4.0F, 0.0F, 0.0F, 8, 10, 9);
      this.body.func_78793_a(0.0F, 5.0F, -3.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.3346075F, 0.0F, 0.0F);
      this.neck1 = new ModelRenderer(this, 48, 0);
      this.neck1.func_78789_a(-2.0F, 0.0F, 0.0F, 4, 5, 4);
      this.neck1.func_78793_a(0.0F, 4.0F, -1.0F);
      this.neck1.func_78787_b(64, 32);
      this.neck1.field_78809_i = true;
      this.setRotation(this.neck1, -1.189716F, 0.0F, 0.0F);
      this.neck = new ModelRenderer(this, 38, 0);
      this.neck.func_78789_a(-1.0F, 0.0F, 0.0F, 2, 7, 2);
      this.neck.func_78793_a(0.0F, 8.0F, -3.0F);
      this.neck.func_78787_b(64, 32);
      this.neck.field_78809_i = true;
      this.setRotation(this.neck, -2.806985F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 24, 0);
      this.head.func_78789_a(-1.0F, -2.0F, -3.0F, 2, 2, 4);
      this.head.func_78793_a(0.0F, 2.0F, -6.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0371786F, 0.0F, 0.0F);
      this.beak = new ModelRenderer(this, 28, 7);
      this.beak.func_78789_a(-0.5F, 0.0F, 3.0F, 1, 1, 3);
      this.beak.func_78793_a(0.0F, 2.0F, -6.0F);
      this.beak.func_78787_b(64, 32);
      this.beak.field_78809_i = true;
      this.setRotation(this.beak, -3.104414F, 0.0F, 0.0F);
      this.leg1 = new ModelRenderer(this, 0, 0);
      this.leg1.func_78789_a(-0.5F, 0.0F, -1.0F, 1, 11, 2);
      this.leg1.func_78793_a(3.0F, 12.0F, 3.0F);
      this.leg1.func_78787_b(64, 32);
      this.leg1.field_78809_i = true;
      this.setRotation(this.leg1, 0.0F, 0.0F, 0.0F);
      this.leg2 = new ModelRenderer(this, 0, 0);
      this.leg2.func_78789_a(-0.5F, 0.0F, -1.0F, 1, 11, 2);
      this.leg2.func_78793_a(-3.0F, 12.0F, 3.0F);
      this.leg2.func_78787_b(64, 32);
      this.leg2.field_78809_i = true;
      this.setRotation(this.leg2, 0.0F, 0.0F, 0.0F);
      this.crest = new ModelRenderer(this, 10, 0);
      this.crest.func_78789_a(-0.5F, -4.0F, 1.0F, 1, 4, 5);
      this.crest.func_78793_a(0.0F, 2.0F, -6.0F);
      this.crest.func_78787_b(64, 32);
      this.crest.field_78809_i = true;
      this.setRotation(this.crest, 1.710216F, 0.0F, 0.0F);
      this.foot1 = new ModelRenderer(this, 47, 10);
      this.foot1.func_78789_a(-1.033333F, 11.0F, -2.0F, 2, 1, 3);
      this.foot1.func_78793_a(-3.0F, 12.0F, 3.0F);
      this.foot1.func_78787_b(64, 32);
      this.foot1.field_78809_i = true;
      this.setRotation(this.foot1, 0.0F, 0.0F, 0.0F);
      this.foot2 = new ModelRenderer(this, 47, 10);
      this.foot2.func_78789_a(-1.0F, 11.0F, -2.0F, 2, 1, 3);
      this.foot2.func_78793_a(3.0F, 12.0F, 3.0F);
      this.foot2.func_78787_b(64, 32);
      this.foot2.field_78809_i = true;
      this.setRotation(this.foot2, 0.0F, 0.0F, 0.0F);
      this.gobbler = new ModelRenderer(this, 38, 10);
      this.gobbler.func_78789_a(-0.5F, -1.0F, -2.5F, 1, 5, 1);
      this.gobbler.func_78793_a(0.0F, 8.0F, -3.0F);
      this.gobbler.func_78787_b(64, 32);
      this.gobbler.field_78809_i = true;
      this.setRotation(this.gobbler, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Cassowary e = (Cassowary)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      float newangle2 = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
         newangle2 = MathHelper.func_76134_b(f2 * 2.6F * this.wingspeed) * (float)Math.PI * 0.1F * f1;
      } else {
         newangle2 = 0.0F;
         newangle = 0.0F;
      }

      this.leg1.field_78795_f = this.foot2.field_78795_f = newangle;
      this.leg2.field_78795_f = this.foot1.field_78795_f = -newangle;
      this.neck.field_78795_f = -2.827F + newangle2;
      this.gobbler.field_78795_f = newangle2;
      this.head.field_78798_e = this.crest.field_78798_e = this.beak.field_78798_e = this.neck.field_78798_e + MathHelper.func_76126_a(this.neck.field_78795_f) * 7.0F;
      this.head.field_78797_d = this.crest.field_78797_d = this.beak.field_78797_d = this.neck.field_78797_d + MathHelper.func_76134_b(this.neck.field_78795_f) * 7.0F;
      this.tail.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.neck1.func_78785_a(f5);
      this.neck.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.beak.func_78785_a(f5);
      this.leg1.func_78785_a(f5);
      this.leg2.func_78785_a(f5);
      this.crest.func_78785_a(f5);
      this.foot1.func_78785_a(f5);
      this.foot2.func_78785_a(f5);
      this.gobbler.func_78785_a(f5);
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
