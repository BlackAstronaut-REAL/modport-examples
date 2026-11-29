package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelFairy extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer head;
   ModelRenderer chest;
   ModelRenderer waist;
   ModelRenderer hips;
   ModelRenderer lleg1;
   ModelRenderer lleg2;
   ModelRenderer rleg;
   ModelRenderer b1;
   ModelRenderer b2;
   ModelRenderer larm;
   ModelRenderer rarm;
   ModelRenderer lwing2;
   ModelRenderer lwing1;
   ModelRenderer rwing2;
   ModelRenderer rwing1;

   public ModelFairy(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78789_a(-2.5F, -5.0F, -2.5F, 5, 5, 5);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78787_b(64, 64);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.chest = new ModelRenderer(this, 31, 5);
      this.chest.func_78789_a(-3.5F, 0.0F, -1.0F, 7, 4, 3);
      this.chest.func_78793_a(0.0F, 0.0F, 0.0F);
      this.chest.func_78787_b(64, 64);
      this.chest.field_78809_i = true;
      this.setRotation(this.chest, 0.0F, 0.0F, 0.0F);
      this.waist = new ModelRenderer(this, 33, 13);
      this.waist.func_78789_a(-2.5F, 4.0F, -1.0F, 5, 3, 3);
      this.waist.func_78793_a(0.0F, 0.0F, 0.0F);
      this.waist.func_78787_b(64, 64);
      this.waist.field_78809_i = true;
      this.setRotation(this.waist, 0.0F, 0.0F, 0.0F);
      this.hips = new ModelRenderer(this, 31, 20);
      this.hips.func_78789_a(-3.0F, 7.0F, -1.0F, 6, 4, 4);
      this.hips.func_78793_a(0.0F, 0.0F, 0.0F);
      this.hips.func_78787_b(64, 64);
      this.hips.field_78809_i = true;
      this.setRotation(this.hips, 0.0F, 0.0F, 0.0F);
      this.lleg1 = new ModelRenderer(this, 53, 8);
      this.lleg1.func_78789_a(0.0F, 0.0F, 0.0F, 2, 7, 2);
      this.lleg1.func_78793_a(1.0F, 10.0F, 0.0F);
      this.lleg1.func_78787_b(64, 64);
      this.lleg1.field_78809_i = true;
      this.setRotation(this.lleg1, (-(float)Math.PI / 4F), 0.0F, 0.0F);
      this.lleg2 = new ModelRenderer(this, 53, 18);
      this.lleg2.func_78789_a(0.0F, 0.0F, 0.0F, 2, 8, 2);
      this.lleg2.func_78793_a(1.0F, 15.0F, -5.0F);
      this.lleg2.func_78787_b(64, 64);
      this.lleg2.field_78809_i = true;
      this.setRotation(this.lleg2, 0.7679449F, 0.0F, 0.0F);
      this.rleg = new ModelRenderer(this, 51, 30);
      this.rleg.func_78789_a(-3.0F, 0.0F, 0.0F, 2, 13, 2);
      this.rleg.func_78793_a(0.0F, 11.0F, 0.0F);
      this.rleg.func_78787_b(64, 64);
      this.rleg.field_78809_i = true;
      this.setRotation(this.rleg, 0.0F, 0.0F, 0.0F);
      this.b1 = new ModelRenderer(this, 42, 1);
      this.b1.func_78789_a(1.0F, 1.0F, -2.0F, 2, 2, 1);
      this.b1.func_78793_a(0.0F, 1.0F, 0.0F);
      this.b1.func_78787_b(64, 64);
      this.b1.field_78809_i = true;
      this.setRotation(this.b1, 0.0F, 0.0F, 0.0F);
      this.b2 = new ModelRenderer(this, 32, 1);
      this.b2.func_78789_a(-3.0F, 2.0F, -2.0F, 2, 2, 1);
      this.b2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.b2.func_78787_b(64, 64);
      this.b2.field_78809_i = true;
      this.setRotation(this.b2, 0.0F, 0.0F, 0.0F);
      this.larm = new ModelRenderer(this, 7, 14);
      this.larm.func_78789_a(0.0F, 0.0F, 0.0F, 1, 10, 1);
      this.larm.func_78793_a(3.0F, 0.0F, 0.0F);
      this.larm.func_78787_b(64, 64);
      this.larm.field_78809_i = true;
      this.setRotation(this.larm, -0.0174533F, 0.0F, -0.122173F);
      this.rarm = new ModelRenderer(this, 2, 14);
      this.rarm.func_78789_a(-1.0F, 0.0F, 0.0F, 1, 10, 1);
      this.rarm.func_78793_a(-3.0F, 0.0F, 0.0F);
      this.rarm.func_78787_b(64, 64);
      this.rarm.field_78809_i = true;
      this.setRotation(this.rarm, -0.0174533F, 0.0F, 0.122173F);
      this.lwing2 = new ModelRenderer(this, 0, 47);
      this.lwing2.func_78789_a(0.0F, -9.0F, 0.0F, 26, 16, 0);
      this.lwing2.func_78793_a(2.0F, 0.0F, 2.0F);
      this.lwing2.func_78787_b(64, 64);
      this.lwing2.field_78809_i = true;
      this.setRotation(this.lwing2, 0.0F, -0.5934119F, 0.0F);
      this.lwing1 = new ModelRenderer(this, 0, 30);
      this.lwing1.func_78789_a(0.0F, -7.0F, 0.0F, 24, 16, 0);
      this.lwing1.func_78793_a(2.0F, 3.0F, 2.0F);
      this.lwing1.func_78787_b(64, 64);
      this.lwing1.field_78809_i = true;
      this.setRotation(this.lwing1, 0.0F, -0.8203047F, 0.0F);
      this.rwing2 = new ModelRenderer(this, 0, 30);
      this.rwing2.func_78789_a(0.0F, -7.0F, 0.0F, 24, 16, 0);
      this.rwing2.func_78793_a(-2.0F, 3.0F, 2.0F);
      this.rwing2.func_78787_b(64, 64);
      this.rwing2.field_78809_i = true;
      this.setRotation(this.rwing2, 0.0F, -2.356194F, 0.0F);
      this.rwing1 = new ModelRenderer(this, 0, 47);
      this.rwing1.func_78789_a(0.0F, -9.0F, 0.0F, 26, 16, 0);
      this.rwing1.func_78793_a(-2.0F, 0.0F, 2.0F);
      this.rwing1.func_78787_b(64, 64);
      this.rwing1.field_78809_i = true;
      this.setRotation(this.rwing1, 0.0F, -2.548181F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Fairy fly = (Fairy)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float onoff = 0.0F;
      this.lwing1.field_78796_g = -0.6F + MathHelper.func_76134_b(f2 * this.wingspeed) * (float)Math.PI * 0.35F;
      this.rwing1.field_78796_g = -2.55F - MathHelper.func_76134_b(f2 * this.wingspeed) * (float)Math.PI * 0.35F;
      this.lwing2.field_78796_g = -0.6F + MathHelper.func_76134_b(f2 * this.wingspeed * 0.85F) * (float)Math.PI * 0.25F;
      this.rwing2.field_78796_g = -2.55F - MathHelper.func_76134_b(f2 * this.wingspeed * 0.85F) * (float)Math.PI * 0.25F;
      this.head.field_78796_g = (float)Math.toRadians((double)f3) * 0.45F;
      if (this.head.field_78796_g > 0.45F) {
         this.head.field_78796_g = 0.45F;
      }

      if (this.head.field_78796_g < -0.45F) {
         this.head.field_78796_g = -0.45F;
      }

      this.head.field_78795_f = (float)Math.toRadians((double)f4);
      this.larm.field_78795_f = -0.2F + MathHelper.func_76134_b(f2 * this.wingspeed * 0.15F) * (float)Math.PI * 0.05F;
      this.rarm.field_78795_f = -0.2F + MathHelper.func_76134_b(f2 * this.wingspeed * 0.12F) * (float)Math.PI * 0.05F;
      this.larm.field_78808_h = -0.15F + MathHelper.func_76134_b(f2 * this.wingspeed * 0.1F) * (float)Math.PI * 0.03F;
      this.rarm.field_78808_h = 0.15F + MathHelper.func_76134_b(f2 * this.wingspeed * 0.11F) * (float)Math.PI * 0.03F;
      this.lwing2.func_78785_a(f5);
      this.lwing1.func_78785_a(f5);
      this.rwing2.func_78785_a(f5);
      this.rwing1.func_78785_a(f5);
      onoff = fly.getBlink();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, onoff, 240.0F);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.head.func_78785_a(f5);
      this.chest.func_78785_a(f5);
      this.waist.func_78785_a(f5);
      this.hips.func_78785_a(f5);
      this.lleg1.func_78785_a(f5);
      this.lleg2.func_78785_a(f5);
      this.rleg.func_78785_a(f5);
      this.b1.func_78785_a(f5);
      this.b2.func_78785_a(f5);
      this.larm.func_78785_a(f5);
      this.rarm.func_78785_a(f5);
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
