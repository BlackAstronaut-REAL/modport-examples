package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantVex extends ModelBase {
   public ModelRenderer wingl;
   public ModelRenderer armr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer arml;
   public ModelRenderer wingr;
   public ModelRenderer head2;
   public ModelRenderer wingl2;
   public ModelRenderer wingr2;
   public ModelRenderer armr2;
   public ModelRenderer armr3;
   public ModelRenderer body2;

   public ModelDeviantVex() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.arml = new ModelRenderer(this, 44, 16);
      this.arml.field_78809_i = true;
      this.arml.func_78793_a(5.0F, 2.0F, 0.0F);
      this.arml.func_78790_a(-1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.setRotateAngle(this.arml, 0.0F, 0.0F, -0.10000736F);
      this.body2 = new ModelRenderer(this, 0, 38);
      this.body2.func_78793_a(0.0F, -0.5F, -1.0F);
      this.body2.func_78790_a(-3.5F, 19.5F, -1.5F, 7, 4, 3, 0.0F);
      this.setRotateAngle(this.body2, 0.34906584F, 0.0F, 0.0F);
      this.wingr = new ModelRenderer(this, 0, 18);
      this.wingr.func_78793_a(0.0F, 1.0F, 0.0F);
      this.wingr.func_78790_a(-20.0F, 0.0F, 0.0F, 20, 10, 1, 0.0F);
      this.setRotateAngle(this.wingr, 0.43633232F, ((float)Math.PI / 5F), 0.0F);
      this.head2 = new ModelRenderer(this, 34, 2);
      this.head2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head2.func_78790_a(-4.0F, -8.0F, -4.5F, 8, 8, 1, -0.2F);
      this.wingl2 = new ModelRenderer(this, 0, 30);
      this.wingl2.field_78809_i = true;
      this.wingl2.func_78793_a(0.0F, 11.0F, 3.0F);
      this.wingl2.func_78790_a(0.0F, 0.0F, 0.0F, 20, 6, 1, 0.0F);
      this.setRotateAngle(this.wingl2, 0.43633232F, (-(float)Math.PI / 5F), 0.0F);
      this.wingr2 = new ModelRenderer(this, 0, 30);
      this.wingr2.func_78793_a(0.0F, 11.0F, 3.0F);
      this.wingr2.func_78790_a(-20.0F, 0.0F, 0.0F, 20, 6, 1, 0.0F);
      this.setRotateAngle(this.wingr2, 0.43633232F, ((float)Math.PI / 5F), 0.0F);
      this.armr2 = new ModelRenderer(this, 0, 45);
      this.armr2.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.armr2.func_78790_a(-2.0F, 7.0F, -18.0F, 2, 2, 16, 0.0F);
      this.setRotateAngle(this.armr2, 0.0F, 0.0F, 0.10000736F);
      this.body = new ModelRenderer(this, 39, 36);
      this.body.func_78793_a(0.0F, -0.5F, -1.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 23, 4, 0.0F);
      this.setRotateAngle(this.body, 0.34906584F, 0.0F, 0.0F);
      this.armr3 = new ModelRenderer(this, 20, 39);
      this.armr3.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.armr3.func_78790_a(-2.0F, 1.0F, -18.0F, 1, 6, 8, 0.0F);
      this.setRotateAngle(this.armr3, 0.0F, 0.0F, 0.10000736F);
      this.wingl = new ModelRenderer(this, 0, 18);
      this.wingl.field_78809_i = true;
      this.wingl.func_78793_a(0.0F, 1.0F, 0.0F);
      this.wingl.func_78790_a(0.0F, 0.0F, 0.0F, 20, 10, 1, 0.0F);
      this.setRotateAngle(this.wingl, 0.43633232F, (-(float)Math.PI / 5F), 0.0F);
      this.armr = new ModelRenderer(this, 44, 16);
      this.armr.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.armr.func_78790_a(-3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.setRotateAngle(this.armr, 0.0F, 0.0F, 0.10000736F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.7F);
      this.body2.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.wingr.func_78785_a(f5);
      if (f2 % 6.0F >= 3.0F) {
         this.head2.func_78785_a(f5);
      }

      this.wingl2.func_78785_a(f5);
      this.wingr2.func_78785_a(f5);
      this.armr2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.armr3.func_78785_a(f5);
      this.wingl.func_78785_a(f5);
      this.armr.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.armr.field_78795_f = -(MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F);
      this.armr2.field_78795_f = this.armr.field_78795_f;
      this.armr3.field_78795_f = this.armr.field_78795_f;
      this.arml.field_78795_f = -this.armr.field_78795_f;
      this.wingl.field_78796_g = -((float)((Math.PI / 4D) + (double)(MathHelper.func_76134_b(ageInTicks * 0.4F) * (float)Math.PI * 0.15F)));
      this.wingl2.field_78796_g = this.wingl.field_78796_g;
      this.wingr.field_78796_g = -this.wingl.field_78796_g;
      this.wingr2.field_78796_g = -this.wingl.field_78796_g;
   }
}
