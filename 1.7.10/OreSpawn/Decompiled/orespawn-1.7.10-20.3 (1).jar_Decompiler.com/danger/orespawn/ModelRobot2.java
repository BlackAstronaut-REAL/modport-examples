package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelRobot2 extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer rleg1;
   ModelRenderer rleg2;
   ModelRenderer Shape3;
   ModelRenderer lleg2;
   ModelRenderer lleg1;
   ModelRenderer Shape6;
   ModelRenderer Shape7;
   ModelRenderer Shape8;
   ModelRenderer rarm3;
   ModelRenderer rarm2;
   ModelRenderer rarm1;
   ModelRenderer larm3;
   ModelRenderer larm2;
   ModelRenderer larm1;
   ModelRenderer head;

   public ModelRobot2(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 256;
      this.field_78089_u = 512;
      this.rleg1 = new ModelRenderer(this, 10, 250);
      this.rleg1.func_78789_a(-14.0F, 24.0F, -7.0F, 16, 24, 16);
      this.rleg1.func_78793_a(-10.0F, -24.0F, 0.0F);
      this.rleg1.func_78787_b(256, 512);
      this.rleg1.field_78809_i = true;
      this.setRotation(this.rleg1, 0.0F, 0.0F, 0.0F);
      this.rleg2 = new ModelRenderer(this, 10, 150);
      this.rleg2.func_78789_a(-12.0F, 0.0F, -6.0F, 12, 24, 12);
      this.rleg2.func_78793_a(-10.0F, -24.0F, 1.0F);
      this.rleg2.func_78787_b(256, 512);
      this.rleg2.field_78809_i = true;
      this.setRotation(this.rleg2, 0.0F, 0.0F, 0.0F);
      this.Shape3 = new ModelRenderer(this, 10, 50);
      this.Shape3.func_78789_a(-4.0F, 0.0F, -2.0F, 26, 8, 12);
      this.Shape3.func_78793_a(-9.0F, -32.0F, -3.0F);
      this.Shape3.func_78787_b(256, 512);
      this.Shape3.field_78809_i = true;
      this.setRotation(this.Shape3, 0.0F, 0.0F, 0.0F);
      this.lleg2 = new ModelRenderer(this, 10, 200);
      this.lleg2.func_78789_a(0.0F, 0.0F, -6.0F, 12, 24, 12);
      this.lleg2.func_78793_a(10.0F, -24.0F, 1.0F);
      this.lleg2.func_78787_b(256, 512);
      this.lleg2.field_78809_i = true;
      this.setRotation(this.lleg2, 0.0F, 0.0F, 0.0F);
      this.lleg1 = new ModelRenderer(this, 10, 300);
      this.lleg1.func_78789_a(-2.0F, 24.0F, -7.0F, 16, 24, 16);
      this.lleg1.func_78793_a(10.0F, -24.0F, 0.0F);
      this.lleg1.func_78787_b(256, 512);
      this.lleg1.field_78809_i = true;
      this.setRotation(this.lleg1, 0.0F, 0.0F, 0.0F);
      this.Shape6 = new ModelRenderer(this, 10, 100);
      this.Shape6.func_78789_a(-4.0F, -8.0F, -3.0F, 8, 8, 8);
      this.Shape6.func_78793_a(0.0F, -32.0F, 0.0F);
      this.Shape6.func_78787_b(256, 512);
      this.Shape6.field_78809_i = true;
      this.setRotation(this.Shape6, 0.0F, 0.0F, 0.0F);
      this.Shape7 = new ModelRenderer(this, 10, 350);
      this.Shape7.func_78789_a(0.0F, 0.0F, 0.0F, 26, 8, 12);
      this.Shape7.func_78793_a(-13.0F, -48.0F, -5.0F);
      this.Shape7.func_78787_b(256, 512);
      this.Shape7.field_78809_i = true;
      this.setRotation(this.Shape7, 0.0F, 0.0F, 0.0F);
      this.Shape8 = new ModelRenderer(this, 16, 400);
      this.Shape8.func_78789_a(0.0F, 0.0F, 0.0F, 44, 18, 14);
      this.Shape8.func_78793_a(-22.0F, -66.0F, -6.0F);
      this.Shape8.func_78787_b(256, 512);
      this.Shape8.field_78809_i = true;
      this.setRotation(this.Shape8, 0.0F, 0.0F, 0.0F);
      this.rarm3 = new ModelRenderer(this, 100, 100);
      this.rarm3.func_78789_a(-16.0F, -16.0F, -7.0F, 16, 24, 17);
      this.rarm3.func_78793_a(-22.0F, -58.0F, 0.0F);
      this.rarm3.func_78787_b(256, 512);
      this.rarm3.field_78809_i = true;
      this.setRotation(this.rarm3, 0.0F, 0.0F, 0.0F);
      this.rarm2 = new ModelRenderer(this, 100, 200);
      this.rarm2.func_78789_a(-14.0F, 8.0F, -5.0F, 12, 24, 12);
      this.rarm2.func_78793_a(-22.0F, -58.0F, 0.0F);
      this.rarm2.func_78787_b(256, 512);
      this.rarm2.field_78809_i = true;
      this.setRotation(this.rarm2, 0.0F, 0.0F, 0.0F);
      this.rarm1 = new ModelRenderer(this, 100, 300);
      this.rarm1.func_78789_a(-14.0F, 32.0F, -5.0F, 12, 24, 12);
      this.rarm1.func_78793_a(-22.0F, -58.0F, 0.0F);
      this.rarm1.func_78787_b(256, 512);
      this.rarm1.field_78809_i = true;
      this.setRotation(this.rarm1, 0.0F, 0.0F, 0.0F);
      this.larm3 = new ModelRenderer(this, 100, 50);
      this.larm3.func_78789_a(0.0F, -16.0F, -7.0F, 16, 24, 17);
      this.larm3.func_78793_a(22.0F, -58.0F, 0.0F);
      this.larm3.func_78787_b(256, 512);
      this.larm3.field_78809_i = true;
      this.setRotation(this.larm3, 0.0F, 0.0F, 0.0F);
      this.larm2 = new ModelRenderer(this, 100, 150);
      this.larm2.func_78789_a(2.0F, 8.0F, -5.0F, 12, 24, 12);
      this.larm2.func_78793_a(21.0F, -58.0F, 0.0F);
      this.larm2.func_78787_b(256, 512);
      this.larm2.field_78809_i = true;
      this.setRotation(this.larm2, 0.0F, 0.0F, 0.0F);
      this.larm1 = new ModelRenderer(this, 100, 250);
      this.larm1.func_78789_a(2.0F, 32.0F, -5.0F, 12, 24, 12);
      this.larm1.func_78793_a(21.0F, -58.0F, 0.0F);
      this.larm1.func_78787_b(256, 512);
      this.larm1.field_78809_i = true;
      this.setRotation(this.larm1, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 50, 10);
      this.head.func_78789_a(-7.0F, -12.0F, -5.0F, 15, 12, 10);
      this.head.func_78793_a(0.0F, -66.0F, 1.0F);
      this.head.func_78787_b(256, 512);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Robot2 e = (Robot2)entity;
      RenderInfo r = null;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 0.3F * this.wingspeed) * (float)Math.PI * 0.12F * f1;
      } else {
         newangle = 0.0F;
      }

      this.lleg1.field_78795_f = newangle;
      this.lleg2.field_78795_f = newangle;
      this.rleg1.field_78795_f = -newangle;
      this.rleg2.field_78795_f = -newangle;
      this.head.field_78796_g = (float)Math.toRadians((double)f3);
      newangle = MathHelper.func_76126_a((float)Math.toRadians((double)(f2 * 20.0F * this.wingspeed)));
      float nextangle = MathHelper.func_76126_a((float)Math.toRadians((double)(f2 * 20.0F * this.wingspeed + 1.5F)));
      r = e.getRenderInfo();
      if (nextangle > 0.0F && newangle < 0.0F) {
         r.ri1 = 0;
         if (e.getAttacking() == 0) {
            r.ri1 = 0;
         } else {
            while(r.ri1 == 0) {
               r.ri1 = e.field_70170_p.field_73012_v.nextInt(4);
            }
         }
      }

      newangle = (float)Math.toRadians((double)(f2 * 20.0F * this.wingspeed));
      if (r.ri1 != 1 && r.ri1 != 3) {
         this.rarm1.field_78795_f = 0.0F;
         this.rarm2.field_78795_f = 0.0F;
         this.rarm3.field_78795_f = 0.0F;
      } else {
         this.rarm1.field_78795_f = newangle;
         this.rarm2.field_78795_f = newangle;
         this.rarm3.field_78795_f = newangle;
      }

      if (r.ri1 != 2 && r.ri1 != 3) {
         this.larm1.field_78795_f = 0.0F;
         this.larm2.field_78795_f = 0.0F;
         this.larm3.field_78795_f = 0.0F;
      } else {
         this.larm1.field_78795_f = newangle;
         this.larm2.field_78795_f = newangle;
         this.larm3.field_78795_f = newangle;
      }

      e.setRenderInfo(r);
      this.rleg1.func_78785_a(f5);
      this.rleg2.func_78785_a(f5);
      this.Shape3.func_78785_a(f5);
      this.lleg2.func_78785_a(f5);
      this.lleg1.func_78785_a(f5);
      this.Shape6.func_78785_a(f5);
      this.Shape7.func_78785_a(f5);
      this.Shape8.func_78785_a(f5);
      this.rarm3.func_78785_a(f5);
      this.rarm2.func_78785_a(f5);
      this.rarm1.func_78785_a(f5);
      this.larm3.func_78785_a(f5);
      this.larm2.func_78785_a(f5);
      this.larm1.func_78785_a(f5);
      this.head.func_78785_a(f5);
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
