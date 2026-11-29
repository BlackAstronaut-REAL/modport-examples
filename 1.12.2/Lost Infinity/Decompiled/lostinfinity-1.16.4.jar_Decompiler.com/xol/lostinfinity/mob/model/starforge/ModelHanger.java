package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelHanger extends ModelBase {
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer legbr;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer body3;
   public ModelRenderer body2;
   public ModelRenderer body4;
   public ModelRenderer legbrt;
   public ModelRenderer legfrt;
   public ModelRenderer legblt;
   public ModelRenderer legflt;

   public ModelHanger() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.legbrt = new ModelRenderer(this, 0, 16);
      this.legbrt.func_78793_a(-3.0F, -2.0F, 2.0F);
      this.legbrt.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legbrt, 0.0F, 0.0F, 2.7925267F);
      this.body3 = new ModelRenderer(this, 40, 16);
      this.body3.func_78793_a(0.0F, -2.5F, 3.5F);
      this.body3.func_78790_a(-1.5F, 0.0F, -1.5F, 3, 15, 3, 0.0F);
      this.legfr = new ModelRenderer(this, 0, 16);
      this.legfr.func_78793_a(-3.0F, 12.0F, -2.0F);
      this.legfr.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legfr, 0.0F, 0.0F, 0.34906584F);
      this.legblt = new ModelRenderer(this, 0, 16);
      this.legblt.func_78793_a(3.0F, -2.0F, 2.0F);
      this.legblt.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legblt, 0.0F, 0.0F, -2.7925267F);
      this.body4 = new ModelRenderer(this, 34, 43);
      this.body4.func_78793_a(0.0F, -1.5F, 3.5F);
      this.body4.func_78790_a(-5.5F, 0.0F, -1.4F, 11, 13, 3, 0.0F);
      this.legflt = new ModelRenderer(this, 0, 16);
      this.legflt.func_78793_a(3.0F, -2.0F, -2.0F);
      this.legflt.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legflt, 0.0F, 0.0F, -2.7925267F);
      this.legfrt = new ModelRenderer(this, 0, 16);
      this.legfrt.func_78793_a(-3.0F, -2.0F, -2.0F);
      this.legfrt.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legfrt, 0.0F, 0.0F, 2.7925267F);
      this.body2 = new ModelRenderer(this, 9, 16);
      this.body2.func_78793_a(0.0F, -3.0F, 0.0F);
      this.body2.func_78790_a(-4.0F, 0.0F, -3.5F, 8, 3, 7, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 5.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 16);
      this.legfl.func_78793_a(3.0F, 12.0F, -2.0F);
      this.legfl.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legfl, 0.0F, 0.0F, -0.34906584F);
      this.body = new ModelRenderer(this, 9, 30);
      this.body.func_78793_a(0.0F, 10.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -3.5F, 8, 3, 7, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 16);
      this.legbr.func_78793_a(-3.0F, 12.0F, 2.0F);
      this.legbr.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legbr, 0.0F, 0.0F, 0.34906584F);
      this.legbl = new ModelRenderer(this, 0, 16);
      this.legbl.func_78793_a(3.0F, 12.0F, 2.0F);
      this.legbl.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legbl, 0.0F, 0.0F, -0.34906584F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.legbrt.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.legblt.func_78785_a(f5);
      this.body4.func_78785_a(f5);
      this.legflt.func_78785_a(f5);
      this.legfrt.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.legbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legbrt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legblt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfrt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legflt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
   }
}
