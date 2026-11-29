package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelExplosect extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer wingL;
   public ModelRenderer wingR;
   public ModelRenderer head;
   public ModelRenderer wingL2;
   public ModelRenderer wingR2;
   public ModelRenderer body2;
   public ModelRenderer body3;

   public ModelExplosect() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78793_a(0.0F, 14.5F, -3.0F);
      this.body.func_78790_a(-4.0F, 0.0F, 0.0F, 8, 4, 16, 0.0F);
      this.wingL = new ModelRenderer(this, 27, 23);
      this.wingL.func_78793_a(3.5F, 15.0F, 1.0F);
      this.wingL.func_78790_a(0.0F, 0.0F, -3.5F, 10, 1, 7, 0.0F);
      this.wingL2 = new ModelRenderer(this, 27, 23);
      this.wingL2.func_78793_a(3.5F, 15.5F, 9.0F);
      this.wingL2.func_78790_a(0.0F, 0.0F, -3.5F, 10, 1, 7, 0.0F);
      this.body3 = new ModelRenderer(this, 33, 0);
      this.body3.func_78793_a(0.0F, 14.0F, -1.5F);
      this.body3.func_78790_a(1.5F, -0.5F, 0.0F, 2, 1, 12, 0.0F);
      this.wingR = new ModelRenderer(this, 27, 23);
      this.wingR.field_78809_i = true;
      this.wingR.func_78793_a(-3.3F, 15.0F, 1.0F);
      this.wingR.func_78790_a(-10.0F, 0.0F, -3.5F, 10, 1, 7, 0.0F);
      this.head = new ModelRenderer(this, 0, 20);
      this.head.func_78793_a(0.0F, 17.0F, -3.5F);
      this.head.func_78790_a(-3.0F, -3.0F, -5.0F, 6, 6, 6, 0.0F);
      this.body2 = new ModelRenderer(this, 33, 0);
      this.body2.func_78793_a(0.0F, 14.0F, -1.5F);
      this.body2.func_78790_a(-3.5F, -0.5F, 0.0F, 2, 1, 12, 0.0F);
      this.wingR2 = new ModelRenderer(this, 27, 23);
      this.wingR2.field_78809_i = true;
      this.wingR2.func_78793_a(-3.3F, 15.5F, 9.0F);
      this.wingR2.func_78790_a(-10.0F, 0.0F, -3.5F, 10, 1, 7, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.wingL.func_78785_a(f5);
      GlStateManager.func_179084_k();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.wingL2.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.body3.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.wingR.func_78785_a(f5);
      GlStateManager.func_179084_k();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.8F);
      this.head.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.body2.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.wingR2.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.wingL.field_78808_h = MathHelper.func_76134_b(ageInTicks * 2.5F) * (float)Math.PI * 0.15F;
      this.wingR.field_78808_h = -this.wingL.field_78808_h;
      this.wingL2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 2.5F) * (float)Math.PI * 0.15F;
      this.wingR2.field_78808_h = -this.wingL.field_78808_h;
   }
}
