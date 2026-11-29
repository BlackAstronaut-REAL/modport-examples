package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelSkate extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer tail1;
   ModelRenderer Shape1;

   public ModelSkate(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.body = new ModelRenderer(this, 0, 13);
      this.body.func_78789_a(-3.0F, 0.0F, -3.0F, 6, 1, 6);
      this.body.func_78793_a(0.0F, 22.0F, 0.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, ((float)Math.PI / 4F), 0.0F);
      this.tail1 = new ModelRenderer(this, 0, 0);
      this.tail1.func_78789_a(-0.5F, 0.0F, 0.0F, 1, 1, 11);
      this.tail1.func_78793_a(0.0F, 22.0F, 3.0F);
      this.tail1.func_78787_b(64, 32);
      this.tail1.field_78809_i = true;
      this.setRotation(this.tail1, 0.0F, 0.0F, 0.0F);
      this.Shape1 = new ModelRenderer(this, 0, 21);
      this.Shape1.func_78789_a(-0.5F, 0.0F, 0.0F, 1, 1, 4);
      this.Shape1.func_78793_a(0.0F, 22.0F, 5.0F);
      this.Shape1.func_78787_b(64, 32);
      this.Shape1.field_78809_i = true;
      this.setRotation(this.Shape1, ((float)Math.PI / 4F), 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Skate e = (Skate)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 1.2F) * (float)Math.PI * 0.15F * f1;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 0.4F) * (float)Math.PI * 0.05F;
      }

      this.Shape1.field_78795_f = 0.785F + newangle;
      this.body.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.Shape1.func_78785_a(f5);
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
