package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBeaver extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer head;
   ModelRenderer nose;
   ModelRenderer teeth;
   ModelRenderer body;
   ModelRenderer tail;
   ModelRenderer rff;
   ModelRenderer lff;
   ModelRenderer rrf;
   ModelRenderer lrf;

   public ModelBeaver(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.head = new ModelRenderer(this, 0, 3);
      this.head.func_78789_a(0.0F, 0.0F, 0.0F, 6, 5, 5);
      this.head.func_78793_a(0.0F, 15.0F, -8.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.nose = new ModelRenderer(this, 6, 0);
      this.nose.func_78789_a(0.0F, 0.0F, 0.0F, 2, 1, 1);
      this.nose.func_78793_a(2.0F, 18.0F, -8.5F);
      this.nose.func_78787_b(64, 32);
      this.nose.field_78809_i = true;
      this.setRotation(this.nose, 0.0F, 0.0F, 0.0F);
      this.teeth = new ModelRenderer(this, 0, 0);
      this.teeth.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 1);
      this.teeth.func_78793_a(2.0F, 19.0F, -8.2F);
      this.teeth.func_78787_b(64, 32);
      this.teeth.field_78809_i = true;
      this.setRotation(this.teeth, 0.0F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 0, 13);
      this.body.func_78789_a(0.0F, 0.0F, 0.0F, 8, 8, 10);
      this.body.func_78793_a(-1.0F, 14.0F, -3.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.tail = new ModelRenderer(this, 22, 0);
      this.tail.func_78789_a(0.0F, -1.0F, 0.0F, 5, 1, 8);
      this.tail.func_78793_a(0.5F, 21.0F, 7.0F);
      this.tail.func_78787_b(64, 32);
      this.tail.field_78809_i = true;
      this.setRotation(this.tail, 0.0F, 0.0F, 0.0F);
      this.rff = new ModelRenderer(this, 22, 9);
      this.rff.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 2);
      this.rff.func_78793_a(-0.5F, 22.0F, -2.5F);
      this.rff.func_78787_b(64, 32);
      this.rff.field_78809_i = true;
      this.setRotation(this.rff, 0.0F, 0.0F, 0.0F);
      this.lff = new ModelRenderer(this, 22, 9);
      this.lff.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 2);
      this.lff.func_78793_a(4.5F, 22.0F, -2.5F);
      this.lff.func_78787_b(64, 32);
      this.lff.field_78809_i = true;
      this.setRotation(this.lff, 0.0F, 0.0F, 0.0F);
      this.rrf = new ModelRenderer(this, 22, 9);
      this.rrf.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 2);
      this.rrf.func_78793_a(-0.5F, 22.0F, 4.5F);
      this.rrf.func_78787_b(64, 32);
      this.rrf.field_78809_i = true;
      this.setRotation(this.rrf, 0.0F, 0.0F, 0.0F);
      this.lrf = new ModelRenderer(this, 22, 9);
      this.lrf.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 2);
      this.lrf.func_78793_a(4.5F, 22.0F, 4.5F);
      this.lrf.func_78787_b(64, 32);
      this.lrf.field_78809_i = true;
      this.setRotation(this.lrf, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      float newangle = 0.0F;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      newangle = MathHelper.func_76134_b(f2 * 3.7F * this.wingspeed) * (float)Math.PI * 0.45F * f1;
      this.rff.field_78795_f = this.lrf.field_78795_f = newangle;
      this.lff.field_78795_f = this.rrf.field_78795_f = -newangle;
      newangle = MathHelper.func_76134_b(f2 * 2.7F * this.wingspeed) * (float)Math.PI * 0.25F;
      this.teeth.field_78795_f = newangle;
      newangle = MathHelper.func_76134_b(f2 * 0.5F * this.wingspeed) * (float)Math.PI * 0.05F;
      this.tail.field_78795_f = newangle;
      this.head.func_78785_a(f5);
      this.nose.func_78785_a(f5);
      this.teeth.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.tail.func_78785_a(f5);
      this.rff.func_78785_a(f5);
      this.lff.func_78785_a(f5);
      this.rrf.func_78785_a(f5);
      this.lrf.func_78785_a(f5);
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
