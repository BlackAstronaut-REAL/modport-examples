package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantBear extends ModelBase {
   public ModelRenderer back;
   public ModelRenderer front;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer nose;
   public ModelRenderer earr;
   public ModelRenderer earl;
   public ModelRenderer finbr;
   public ModelRenderer finb;
   public ModelRenderer finbl;

   public ModelDeviantBear() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.back = new ModelRenderer(this, 0, 19);
      this.back.func_78793_a(-2.0F, 9.0F, 12.0F);
      this.back.func_78790_a(-5.0F, -13.0F, -7.0F, 14, 14, 11, 0.0F);
      this.setRotateAngle(this.back, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.legfr = new ModelRenderer(this, 50, 40);
      this.legfr.func_78793_a(-3.5F, 14.0F, -8.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 6, 0.0F);
      this.finb = new ModelRenderer(this, 70, 23);
      this.finb.func_78793_a(-1.0F, 0.0F, -10.0F);
      this.finb.func_78790_a(0.0F, 0.0F, 0.0F, 2, 14, 27, 0.0F);
      this.earl = new ModelRenderer(this, 26, 0);
      this.earl.field_78809_i = true;
      this.earl.func_78793_a(0.0F, 10.0F, -16.0F);
      this.earl.func_78790_a(2.5F, -4.0F, -1.0F, 2, 2, 1, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 10.0F, -16.0F);
      this.head.func_78790_a(-3.5F, -3.0F, -3.0F, 7, 7, 7, 0.0F);
      this.earr = new ModelRenderer(this, 26, 0);
      this.earr.func_78793_a(0.0F, 10.0F, -16.0F);
      this.earr.func_78790_a(-4.5F, -4.0F, -1.0F, 2, 2, 1, 0.0F);
      this.legbl = new ModelRenderer(this, 50, 22);
      this.legbl.func_78793_a(4.5F, 14.0F, 6.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 8, 0.0F);
      this.finbl = new ModelRenderer(this, 76, 1);
      this.finbl.func_78793_a(6.0F, 1.0F, -10.0F);
      this.finbl.func_78790_a(0.0F, 0.0F, 0.0F, 1, 6, 22, 0.0F);
      this.setRotateAngle(this.finbl, 0.0F, 0.0F, 0.2617994F);
      this.nose = new ModelRenderer(this, 0, 44);
      this.nose.func_78793_a(0.0F, 10.0F, -16.0F);
      this.nose.func_78790_a(-2.5F, 1.0F, -6.0F, 5, 3, 3, 0.0F);
      this.finbr = new ModelRenderer(this, 76, 1);
      this.finbr.func_78793_a(-6.0F, 1.0F, -10.0F);
      this.finbr.func_78790_a(0.0F, 0.0F, 0.0F, 1, 6, 22, 0.0F);
      this.setRotateAngle(this.finbr, 0.0F, 0.0F, -0.2617994F);
      this.legfl = new ModelRenderer(this, 50, 40);
      this.legfl.func_78793_a(3.5F, 14.0F, -8.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 6, 0.0F);
      this.legbr = new ModelRenderer(this, 50, 22);
      this.legbr.func_78793_a(-4.5F, 14.0F, 6.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 8, 0.0F);
      this.front = new ModelRenderer(this, 39, 0);
      this.front.func_78793_a(-2.0F, 9.0F, 12.0F);
      this.front.func_78790_a(-4.0F, -25.0F, -7.0F, 12, 12, 10, 0.0F);
      this.setRotateAngle(this.front, ((float)Math.PI / 2F), 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.back.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.finb.func_78785_a(f5);
      this.earl.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.earr.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.finbl.func_78785_a(f5);
      this.nose.func_78785_a(f5);
      this.finbr.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.front.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.2662F) * 1.4F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.2662F) * 1.4F * limbSwingAmount;
      this.legbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.2662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.2662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.earl.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.earl.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.earr.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.earr.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.nose.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.nose.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
   }
}
