package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelPhaser extends ModelBase {
   public ModelRenderer legr;
   public ModelRenderer bodyR;
   public ModelRenderer legl;
   public ModelRenderer bodyL;
   public ModelRenderer bodyR2;
   public ModelRenderer bodyL2;
   public ModelRenderer legr2;
   public ModelRenderer legl2;
   public ModelRenderer headR2;
   public ModelRenderer headL2;
   public ModelRenderer headL;
   public ModelRenderer headR;
   public ModelRenderer headL3;
   public ModelRenderer headR3;

   public ModelPhaser() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-1.9F, 12.0F, 0.1F);
      this.legr.func_78790_a(-2.0F, 0.0F, 0.0F, 4, 13, 2, 0.0F);
      this.setRotateAngle(this.legr, 0.0F, 0.0F, ((float)Math.PI / 6F));
      this.legl2 = new ModelRenderer(this, 24, 55);
      this.legl2.func_78793_a(1.9F, 12.0F, 0.1F);
      this.legl2.func_78790_a(-2.0F, 11.0F, -6.0F, 4, 2, 6, 0.0F);
      this.setRotateAngle(this.legl2, -0.0F, 0.0F, (-(float)Math.PI / 6F));
      this.headL2 = new ModelRenderer(this, 25, 0);
      this.headL2.func_78793_a(10.0F, 3.0F, 0.0F);
      this.headL2.func_78790_a(-1.5F, -3.0F, -3.5F, 3, 3, 2, 0.0F);
      this.bodyL2 = new ModelRenderer(this, 16, 45);
      this.bodyL2.func_78793_a(-1.0F, 2.5F, 0.0F);
      this.bodyL2.func_78790_a(2.0F, -1.5F, -2.0F, 10, 4, 4, 0.0F);
      this.headR2 = new ModelRenderer(this, 31, 16);
      this.headR2.func_78793_a(-10.0F, 3.0F, 0.0F);
      this.headR2.func_78790_a(-1.5F, -3.0F, -3.5F, 3, 3, 2, 0.0F);
      this.bodyL = new ModelRenderer(this, 37, 16);
      this.bodyL.func_78793_a(0.0F, 1.5F, 0.0F);
      this.bodyL.func_78790_a(0.0F, 0.0F, -3.0F, 4, 12, 6, 0.0F);
      this.bodyR = new ModelRenderer(this, 16, 16);
      this.bodyR.func_78793_a(0.0F, 1.5F, 0.0F);
      this.bodyR.func_78790_a(-4.0F, 0.0F, -3.0F, 4, 12, 6, 0.0F);
      this.legl = new ModelRenderer(this, 0, 35);
      this.legl.func_78793_a(1.9F, 12.0F, 0.1F);
      this.legl.func_78790_a(-2.0F, 0.0F, 0.0F, 4, 13, 2, 0.0F);
      this.setRotateAngle(this.legl, -0.0F, 0.0F, (-(float)Math.PI / 6F));
      this.headR = new ModelRenderer(this, 0, 0);
      this.headR.func_78793_a(-10.0F, 3.0F, 0.0F);
      this.headR.func_78790_a(-4.0F, 0.0F, -4.0F, 8, 8, 8, 0.0F);
      this.bodyR2 = new ModelRenderer(this, 16, 35);
      this.bodyR2.func_78793_a(-1.0F, 2.5F, 0.0F);
      this.bodyR2.func_78790_a(-10.0F, -1.5F, -2.0F, 10, 4, 4, 0.0F);
      this.legr2 = new ModelRenderer(this, 0, 55);
      this.legr2.func_78793_a(-1.9F, 12.0F, 0.1F);
      this.legr2.func_78790_a(-2.0F, 11.0F, -6.0F, 4, 2, 6, 0.0F);
      this.setRotateAngle(this.legr2, 0.0F, 0.0F, ((float)Math.PI / 6F));
      this.headL3 = new ModelRenderer(this, 45, 52);
      this.headL3.func_78793_a(0.0F, 4.0F, -3.5F);
      this.headL3.func_78790_a(-3.0F, -3.0F, 0.0F, 6, 6, 1, 0.0F);
      this.headR3 = new ModelRenderer(this, 45, 37);
      this.headR3.func_78793_a(0.0F, 4.0F, -3.5F);
      this.headR3.func_78790_a(-3.0F, -3.0F, 0.0F, 6, 6, 1, 0.0F);
      this.setRotateAngle(this.headR3, 0.0F, 0.15707964F, 0.0F);
      this.headL = new ModelRenderer(this, 32, 0);
      this.headL.func_78793_a(10.0F, 3.0F, 0.0F);
      this.headL.func_78790_a(-4.0F, 0.0F, -4.0F, 8, 8, 8, 0.0F);
      this.headL.func_78792_a(this.headL3);
      this.headR.func_78792_a(this.headR3);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.75F + (float)Math.sin((double)f2 * 0.05));
      this.legr.func_78785_a(f5);
      this.headR2.func_78785_a(f5);
      this.bodyR.func_78785_a(f5);
      this.headR.func_78785_a(f5);
      this.bodyR2.func_78785_a(f5);
      this.legr2.func_78785_a(f5);
      GlStateManager.func_179084_k();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.75F + (float)Math.sin((double)f2 * 0.05 + Math.PI));
      this.legl2.func_78785_a(f5);
      this.headL2.func_78785_a(f5);
      this.bodyL2.func_78785_a(f5);
      this.bodyL.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.headL.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.headR.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headR.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headR2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headR2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headL.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headL.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headL2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headL2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headR3.field_78808_h = ageInTicks * 0.5F;
      this.headL3.field_78808_h = ageInTicks * -0.5F;
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legr2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legl2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
   }
}
