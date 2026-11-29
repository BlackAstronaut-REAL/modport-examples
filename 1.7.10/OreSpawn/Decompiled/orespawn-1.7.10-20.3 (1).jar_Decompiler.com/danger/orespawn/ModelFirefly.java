package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelFirefly extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer wing_left;
   ModelRenderer wing_right;
   ModelRenderer head;
   ModelRenderer mouth;
   ModelRenderer eye_left;
   ModelRenderer eye_right;
   ModelRenderer front_leg_left_;
   ModelRenderer front_leg_right;
   ModelRenderer back_leg_left;
   ModelRenderer back_leg_right;
   ModelRenderer TailLight;

   public ModelFirefly(float f1) {
      this.field_78090_t = 64;
      this.field_78089_u = 128;
      this.wingspeed = f1;
      this.body = new ModelRenderer(this, 38, 12);
      this.body.func_78789_a(-3.0F, -3.0F, -3.0F, 5, 5, 5);
      this.body.func_78793_a(-1.0F, 9.0F, -1.0F);
      this.body.func_78787_b(64, 128);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.wing_left = new ModelRenderer(this, 46, 0);
      this.wing_left.func_78789_a(0.0F, -6.0F, 0.0F, 0, 6, 2);
      this.wing_left.func_78793_a(1.0F, 6.0F, -2.0F);
      this.wing_left.func_78787_b(64, 128);
      this.wing_left.field_78809_i = true;
      this.setRotation(this.wing_left, 0.0F, 0.0174533F, 0.6981317F);
      this.wing_right = new ModelRenderer(this, 53, 0);
      this.wing_right.func_78789_a(0.0F, -6.0F, 0.0F, 0, 6, 2);
      this.wing_right.func_78793_a(-4.0F, 6.0F, -2.0F);
      this.wing_right.func_78787_b(64, 128);
      this.wing_right.field_78809_i = true;
      this.setRotation(this.wing_right, 0.0F, 0.0F, -0.6981317F);
      this.head = new ModelRenderer(this, 3, 14);
      this.head.func_78789_a(0.0F, 0.0F, 0.0F, 3, 3, 3);
      this.head.func_78793_a(-3.0F, 7.0F, -7.0F);
      this.head.func_78787_b(64, 128);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.2230717F, 0.0F, 0.0F);
      this.mouth = new ModelRenderer(this, 26, 15);
      this.mouth.func_78789_a(0.0F, 0.0F, 0.0F, 1, 1, 3);
      this.mouth.func_78793_a(-2.0F, 9.0F, -8.0F);
      this.mouth.func_78787_b(64, 128);
      this.mouth.field_78809_i = true;
      this.setRotation(this.mouth, 0.2117115F, 0.0F, 0.0F);
      this.eye_left = new ModelRenderer(this, 18, 12);
      this.eye_left.func_78789_a(0.0F, 0.0F, 0.0F, 1, 2, 2);
      this.eye_left.func_78793_a(-1.0F, 6.5F, -6.0F);
      this.eye_left.func_78787_b(64, 128);
      this.eye_left.field_78809_i = true;
      this.setRotation(this.eye_left, 0.0174533F, 0.2602503F, -0.2230717F);
      this.eye_right = new ModelRenderer(this, 18, 18);
      this.eye_right.func_78789_a(1.0F, -0.6F, -0.6F, 1, 2, 2);
      this.eye_right.func_78793_a(-4.0F, 6.5F, -6.0F);
      this.eye_right.func_78787_b(64, 128);
      this.eye_right.field_78809_i = true;
      this.setRotation(this.eye_right, 0.0F, -0.2602503F, 0.2230717F);
      this.front_leg_left_ = new ModelRenderer(this, 32, 0);
      this.front_leg_left_.func_78789_a(0.0F, 0.0F, 0.0F, 1, 5, 1);
      this.front_leg_left_.func_78793_a(-1.0F, 10.0F, -3.0F);
      this.front_leg_left_.func_78787_b(64, 128);
      this.front_leg_left_.field_78809_i = true;
      this.setRotation(this.front_leg_left_, -0.2792527F, 0.0F, -0.2792527F);
      this.front_leg_right = new ModelRenderer(this, 22, 0);
      this.front_leg_right.func_78789_a(0.0F, 0.0F, 0.0F, 1, 5, 1);
      this.front_leg_right.func_78793_a(-3.0F, 10.0F, -3.0F);
      this.front_leg_right.func_78787_b(64, 128);
      this.front_leg_right.field_78809_i = true;
      this.setRotation(this.front_leg_right, -0.2792527F, 0.0F, 0.2792527F);
      this.back_leg_left = new ModelRenderer(this, 11, 0);
      this.back_leg_left.func_78789_a(0.0F, 0.0F, 0.0F, 1, 5, 1);
      this.back_leg_left.func_78793_a(-1.0F, 10.0F, -1.0F);
      this.back_leg_left.func_78787_b(64, 128);
      this.back_leg_left.field_78809_i = true;
      this.setRotation(this.back_leg_left, 0.2792527F, 0.0F, -0.2792527F);
      this.back_leg_right = new ModelRenderer(this, 2, 0);
      this.back_leg_right.func_78789_a(0.0F, 0.0F, 0.0F, 1, 5, 1);
      this.back_leg_right.func_78793_a(-3.0F, 10.0F, -1.0F);
      this.back_leg_right.func_78787_b(64, 128);
      this.back_leg_right.field_78809_i = true;
      this.setRotation(this.back_leg_right, 0.2792527F, 0.0F, 0.2792527F);
      this.TailLight = new ModelRenderer(this, 10, 27);
      this.TailLight.func_78789_a(0.0F, 0.0F, 0.0F, 3, 3, 4);
      this.TailLight.func_78793_a(-3.0F, 6.0F, 1.0F);
      this.TailLight.func_78787_b(64, 128);
      this.TailLight.field_78809_i = true;
      this.setRotation(this.TailLight, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Firefly fly = (Firefly)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float onoff = 0.0F;
      this.wing_left.field_78808_h = 1.11F + MathHelper.func_76134_b(f2 * this.wingspeed) * (float)Math.PI * 0.35F;
      this.wing_right.field_78808_h = -1.11F - MathHelper.func_76134_b(f2 * this.wingspeed) * (float)Math.PI * 0.35F;
      this.body.func_78785_a(f5);
      this.wing_left.func_78785_a(f5);
      this.wing_right.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.mouth.func_78785_a(f5);
      this.eye_left.func_78785_a(f5);
      this.eye_right.func_78785_a(f5);
      this.front_leg_left_.func_78785_a(f5);
      this.front_leg_right.func_78785_a(f5);
      this.back_leg_left.func_78785_a(f5);
      this.back_leg_right.func_78785_a(f5);
      onoff = fly.getBlink();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, onoff, 240.0F);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.TailLight.func_78785_a(f5);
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
