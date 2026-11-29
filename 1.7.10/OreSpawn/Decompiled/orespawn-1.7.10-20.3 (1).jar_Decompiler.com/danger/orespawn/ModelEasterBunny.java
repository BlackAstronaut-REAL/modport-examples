package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelEasterBunny extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer tail;
   ModelRenderer lfoot;
   ModelRenderer lleg;
   ModelRenderer upperbody;
   ModelRenderer head;
   ModelRenderer nose;
   ModelRenderer lear;
   ModelRenderer lpaw;
   ModelRenderer rleg;
   ModelRenderer rfoot;
   ModelRenderer rear;
   ModelRenderer rpaw;

   public ModelEasterBunny(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 128;
      this.body = new ModelRenderer(this, 0, 44);
      this.body.func_78789_a(-3.0F, 0.0F, -3.0F, 6, 6, 7);
      this.body.func_78793_a(0.0F, 17.0F, 0.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.tail = new ModelRenderer(this, 0, 58);
      this.tail.func_78789_a(-2.0F, 0.0F, -2.0F, 4, 4, 4);
      this.tail.func_78793_a(0.0F, 19.0F, 6.0F);
      this.tail.func_78787_b(64, 32);
      this.tail.field_78809_i = true;
      this.setRotation(this.tail, 0.0F, 0.0F, 0.0F);
      this.lfoot = new ModelRenderer(this, 0, 30);
      this.lfoot.func_78789_a(-1.0F, 2.0F, -5.0F, 3, 1, 7);
      this.lfoot.func_78793_a(3.0F, 21.0F, 1.0F);
      this.lfoot.func_78787_b(64, 32);
      this.lfoot.field_78809_i = true;
      this.setRotation(this.lfoot, 0.0F, 0.0F, 0.0F);
      this.lleg = new ModelRenderer(this, 0, 20);
      this.lleg.func_78789_a(0.0F, -2.0F, -2.0F, 1, 4, 5);
      this.lleg.func_78793_a(3.0F, 21.0F, 1.0F);
      this.lleg.func_78787_b(64, 32);
      this.lleg.field_78809_i = true;
      this.setRotation(this.lleg, 0.0F, 0.0F, 0.0F);
      this.upperbody = new ModelRenderer(this, 42, 27);
      this.upperbody.func_78789_a(-2.0F, 0.0F, -2.0F, 4, 1, 5);
      this.upperbody.func_78793_a(0.0F, 16.0F, -1.0F);
      this.upperbody.func_78787_b(64, 32);
      this.upperbody.field_78809_i = true;
      this.setRotation(this.upperbody, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 40, 17);
      this.head.func_78789_a(-2.5F, 0.0F, -2.0F, 5, 4, 5);
      this.head.func_78793_a(0.0F, 12.0F, -2.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.nose = new ModelRenderer(this, 44, 9);
      this.nose.func_78789_a(-1.0F, -1.0F, 0.0F, 2, 2, 1);
      this.nose.func_78793_a(0.0F, 15.0F, -5.0F);
      this.nose.func_78787_b(64, 32);
      this.nose.field_78809_i = true;
      this.setRotation(this.nose, 0.0F, 0.0F, 0.0F);
      this.lear = new ModelRenderer(this, 54, 0);
      this.lear.func_78789_a(0.0F, -10.0F, -1.0F, 1, 10, 3);
      this.lear.func_78793_a(2.0F, 13.0F, -1.0F);
      this.lear.func_78787_b(64, 32);
      this.lear.field_78809_i = true;
      this.setRotation(this.lear, -0.2268928F, 0.0F, 0.0F);
      this.lpaw = new ModelRenderer(this, 6, 7);
      this.lpaw.func_78789_a(0.0F, 0.0F, 0.0F, 1, 3, 1);
      this.lpaw.func_78793_a(0.5F, 19.0F, -4.0F);
      this.lpaw.func_78787_b(64, 32);
      this.lpaw.field_78809_i = true;
      this.setRotation(this.lpaw, 0.0F, 0.0F, 0.0F);
      this.rleg = new ModelRenderer(this, 21, 20);
      this.rleg.func_78789_a(0.0F, -2.0F, -2.0F, 1, 4, 5);
      this.rleg.func_78793_a(-4.0F, 21.0F, 1.0F);
      this.rleg.func_78787_b(64, 32);
      this.rleg.field_78809_i = true;
      this.setRotation(this.rleg, 0.0F, 0.0F, 0.0F);
      this.rfoot = new ModelRenderer(this, 21, 30);
      this.rfoot.func_78789_a(-1.0F, 2.0F, -5.0F, 3, 1, 7);
      this.rfoot.func_78793_a(-4.0F, 21.0F, 1.0F);
      this.rfoot.func_78787_b(64, 32);
      this.rfoot.field_78809_i = true;
      this.setRotation(this.rfoot, 0.0F, 0.0F, 0.0F);
      this.rear = new ModelRenderer(this, 32, 0);
      this.rear.func_78789_a(0.0F, -10.0F, -1.0F, 1, 10, 3);
      this.rear.func_78793_a(-3.0F, 13.0F, -1.0F);
      this.rear.func_78787_b(64, 32);
      this.rear.field_78809_i = true;
      this.setRotation(this.rear, -0.418879F, 0.0F, 0.0F);
      this.rpaw = new ModelRenderer(this, 0, 7);
      this.rpaw.func_78789_a(0.0F, 0.0F, 0.0F, 1, 3, 1);
      this.rpaw.func_78793_a(-1.5F, 19.0F, -4.0F);
      this.rpaw.func_78787_b(64, 32);
      this.rpaw.field_78809_i = true;
      this.setRotation(this.rpaw, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      EasterBunny e = (EasterBunny)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      float newangle2 = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 2.6F * this.wingspeed) * (float)Math.PI * 0.15F * f1;
         newangle2 = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.1F * f1;
      } else {
         newangle = 0.0F;
         newangle2 = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.01F;
      }

      this.lleg.field_78795_f = this.lfoot.field_78795_f = newangle;
      this.rleg.field_78795_f = this.rfoot.field_78795_f = -newangle;
      this.lear.field_78795_f = -0.226F + newangle2;
      this.rear.field_78795_f = -0.418F - newangle2;
      this.body.func_78785_a(f5);
      this.tail.func_78785_a(f5);
      this.lfoot.func_78785_a(f5);
      this.lleg.func_78785_a(f5);
      this.upperbody.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.nose.func_78785_a(f5);
      this.lear.func_78785_a(f5);
      this.lpaw.func_78785_a(f5);
      this.rleg.func_78785_a(f5);
      this.rfoot.func_78785_a(f5);
      this.rear.func_78785_a(f5);
      this.rpaw.func_78785_a(f5);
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
