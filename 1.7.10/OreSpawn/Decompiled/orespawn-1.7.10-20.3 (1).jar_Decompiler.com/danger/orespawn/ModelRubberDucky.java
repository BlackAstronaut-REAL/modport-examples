package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelRubberDucky extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer bottom;
   ModelRenderer body;
   ModelRenderer back;
   ModelRenderer neck;
   ModelRenderer head;
   ModelRenderer beak;
   ModelRenderer Lwing;
   ModelRenderer Rwing;

   public ModelRubberDucky(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.bottom = new ModelRenderer(this, 0, 56);
      this.bottom.func_78789_a(-2.0F, 0.0F, -2.0F, 4, 1, 4);
      this.bottom.func_78793_a(0.0F, 23.0F, 0.0F);
      this.bottom.func_78787_b(64, 64);
      this.bottom.field_78809_i = true;
      this.setRotation(this.bottom, 0.0F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 0, 45);
      this.body.func_78789_a(-3.0F, 0.0F, -3.0F, 6, 2, 8);
      this.body.func_78793_a(0.0F, 21.0F, 0.0F);
      this.body.func_78787_b(64, 64);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.back = new ModelRenderer(this, 0, 33);
      this.back.func_78789_a(-3.0F, 0.0F, -3.0F, 6, 1, 10);
      this.back.func_78793_a(0.0F, 20.0F, 0.0F);
      this.back.func_78787_b(64, 64);
      this.back.field_78809_i = true;
      this.setRotation(this.back, 0.0F, 0.0F, 0.0F);
      this.neck = new ModelRenderer(this, 17, 27);
      this.neck.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 1, 2);
      this.neck.func_78793_a(0.0F, 19.0F, -1.0F);
      this.neck.func_78787_b(64, 64);
      this.neck.field_78809_i = true;
      this.setRotation(this.neck, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 13, 18);
      this.head.func_78789_a(-2.0F, -4.0F, -2.0F, 4, 4, 4);
      this.head.func_78793_a(0.0F, 19.0F, -1.0F);
      this.head.func_78787_b(64, 64);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.beak = new ModelRenderer(this, 0, 21);
      this.beak.func_78789_a(-1.5F, -1.0F, -5.0F, 3, 1, 3);
      this.beak.func_78793_a(0.0F, 19.0F, -1.0F);
      this.beak.func_78787_b(64, 64);
      this.beak.field_78809_i = true;
      this.setRotation(this.beak, 0.0F, 0.0F, 0.0F);
      this.Lwing = new ModelRenderer(this, 0, 0);
      this.Lwing.func_78789_a(0.0F, -0.5F, 0.0F, 2, 1, 5);
      this.Lwing.func_78793_a(3.0F, 21.0F, -2.0F);
      this.Lwing.func_78787_b(64, 64);
      this.Lwing.field_78809_i = true;
      this.setRotation(this.Lwing, 0.0F, 0.0F, 0.0F);
      this.Rwing = new ModelRenderer(this, 17, 0);
      this.Rwing.func_78789_a(-2.0F, -0.5F, 0.0F, 2, 1, 5);
      this.Rwing.func_78793_a(-3.0F, 21.0F, -2.0F);
      this.Rwing.func_78787_b(64, 64);
      this.Rwing.field_78809_i = true;
      this.setRotation(this.Rwing, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      RubberDucky c = (RubberDucky)entity;
      RenderInfo r = null;
      float hf = 0.0F;
      float newangle = 0.0F;
      float nextangle = 0.0F;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 2.3F * this.wingspeed) * (float)Math.PI * 0.25F * f1;
      } else {
         newangle = 0.0F;
      }

      this.head.field_78796_g = (float)Math.toRadians((double)f3) * 0.45F;
      this.beak.field_78796_g = this.head.field_78796_g;
      this.head.field_78795_f = (float)Math.toRadians((double)f4) * 0.65F;
      this.beak.field_78795_f = this.head.field_78795_f;
      r = c.getRenderInfo();
      newangle = MathHelper.func_76134_b(f2 * 1.0F * this.wingspeed) * (float)Math.PI * 0.15F;
      nextangle = MathHelper.func_76134_b((f2 + 0.3F) * 1.0F * this.wingspeed) * (float)Math.PI * 0.15F;
      if (nextangle > 0.0F && newangle < 0.0F) {
         r.ri1 = 0;
         if (c.field_70170_p.field_73012_v.nextInt(3) == 1) {
            r.ri1 = 1;
         }

         if (c.getKillCount() >= 5) {
            if (c.field_70170_p.field_73012_v.nextInt(2) == 1) {
               r.ri1 = 1;
            }

            newangle *= 4.0F;
         }
      }

      if (r.ri1 == 0) {
         newangle = 0.0F;
      }

      if (c.func_70906_o()) {
         newangle = 0.0F;
      }

      newangle = Math.abs(newangle);
      this.Lwing.field_78808_h = -newangle;
      this.Lwing.field_78796_g = newangle / 2.0F;
      this.Rwing.field_78808_h = newangle;
      this.Rwing.field_78796_g = -newangle / 2.0F;
      c.setRenderInfo(r);
      this.bottom.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.back.func_78785_a(f5);
      this.neck.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.beak.func_78785_a(f5);
      this.Lwing.func_78785_a(f5);
      this.Rwing.func_78785_a(f5);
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
