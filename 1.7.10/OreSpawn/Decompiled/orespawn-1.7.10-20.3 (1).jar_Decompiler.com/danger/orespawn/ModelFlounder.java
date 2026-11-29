package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelFlounder extends ModelBase {
   ModelRenderer body;
   ModelRenderer head;
   ModelRenderer tail1;
   ModelRenderer tail2;
   ModelRenderer rfin;
   ModelRenderer lfin;

   public ModelFlounder() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.body = new ModelRenderer(this, 0, 16);
      this.body.func_78789_a(-4.0F, 0.0F, -5.0F, 8, 1, 12);
      this.body.func_78793_a(0.0F, 22.0F, 0.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 5);
      this.head.func_78789_a(-2.0F, 0.0F, 0.0F, 4, 1, 2);
      this.head.func_78793_a(0.0F, 22.0F, -7.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.tail1 = new ModelRenderer(this, 30, 0);
      this.tail1.func_78789_a(-2.0F, 0.0F, 0.0F, 4, 1, 2);
      this.tail1.func_78793_a(0.0F, 22.0F, 7.0F);
      this.tail1.func_78787_b(64, 32);
      this.tail1.field_78809_i = true;
      this.setRotation(this.tail1, 0.0F, 0.0F, 0.0F);
      this.tail2 = new ModelRenderer(this, 30, 4);
      this.tail2.func_78789_a(-3.0F, 0.0F, 2.0F, 6, 1, 3);
      this.tail2.func_78793_a(0.0F, 22.0F, 7.0F);
      this.tail2.func_78787_b(64, 32);
      this.tail2.field_78809_i = true;
      this.setRotation(this.tail2, 0.0F, 0.0F, 0.0F);
      this.rfin = new ModelRenderer(this, 12, 0);
      this.rfin.func_78789_a(-3.0F, 0.0F, 0.0F, 3, 1, 2);
      this.rfin.func_78793_a(-4.0F, 22.0F, -2.0F);
      this.rfin.func_78787_b(64, 32);
      this.rfin.field_78809_i = true;
      this.setRotation(this.rfin, 0.0F, 0.0F, 0.0F);
      this.lfin = new ModelRenderer(this, 0, 0);
      this.lfin.func_78789_a(0.0F, 0.0F, 0.0F, 3, 1, 2);
      this.lfin.func_78793_a(4.0F, 22.0F, -2.0F);
      this.lfin.func_78787_b(64, 32);
      this.lfin.field_78809_i = true;
      this.setRotation(this.lfin, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle;
      float newangle2;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.3F) * (float)Math.PI * 0.25F * f1;
         newangle2 = MathHelper.func_76134_b(f2 * 1.7F) * (float)Math.PI * 0.25F * f1;
      } else {
         newangle = 0.0F;
         newangle2 = 0.0F;
      }

      this.lfin.field_78808_h = newangle;
      this.rfin.field_78808_h = newangle2;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.2F) * (float)Math.PI * 0.25F * f1;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 0.7F) * (float)Math.PI * 0.05F;
      }

      this.tail1.field_78795_f = this.tail2.field_78795_f = newangle;
      this.body.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.rfin.func_78785_a(f5);
      this.lfin.func_78785_a(f5);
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
