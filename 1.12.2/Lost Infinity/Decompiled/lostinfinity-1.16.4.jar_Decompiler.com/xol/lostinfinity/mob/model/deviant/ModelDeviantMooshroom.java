package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantMooshroom extends ModelBase {
   public ModelRenderer lbl;
   public ModelRenderer lfl;
   public ModelRenderer lbr;
   public ModelRenderer lfr;
   public ModelRenderer head;
   public ModelRenderer h1;
   public ModelRenderer h2;
   public ModelRenderer lblt;
   public ModelRenderer lflt;
   public ModelRenderer lbrt;
   public ModelRenderer lfrt;
   public ModelRenderer lblf;
   public ModelRenderer lflf;
   public ModelRenderer lbrf;
   public ModelRenderer lfrf;
   public ModelRenderer spine1;
   public ModelRenderer spine2;
   public ModelRenderer body;
   public ModelRenderer spine3;
   public ModelRenderer spine4;

   public ModelDeviantMooshroom() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.lfrt = new ModelRenderer(this, 0, 39);
      this.lfrt.func_78793_a(-12.0F, 4.0F, -6.0F);
      this.lfrt.func_78790_a(2.0F, -2.0F, -3.0F, 6, 12, 6, 0.0F);
      this.setRotateAngle(this.lfrt, -0.0F, 0.0F, ((float)Math.PI / 6F));
      this.body = new ModelRenderer(this, 20, 4);
      this.body.func_78793_a(0.0F, 8.0F, 2.0F);
      this.body.func_78790_a(-9.0F, -10.0F, -8.0F, 18, 24, 14, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.h2 = new ModelRenderer(this, 22, 0);
      this.h2.func_78793_a(0.0F, 6.0F, -8.0F);
      this.h2.func_78790_a(4.0F, -5.0F, -4.0F, 1, 3, 1, 0.0F);
      this.lfrf = new ModelRenderer(this, 85, 39);
      this.lfrf.field_78809_i = true;
      this.lfrf.func_78793_a(-12.0F, 4.0F, -6.0F);
      this.lfrf.func_78790_a(-8.0F, -3.0F, 0.0F, 10, 12, 1, 0.0F);
      this.lblt = new ModelRenderer(this, 0, 39);
      this.lblt.field_78809_i = true;
      this.lblt.func_78793_a(12.0F, 4.0F, 11.0F);
      this.lblt.func_78790_a(-8.0F, -2.0F, -3.0F, 6, 12, 6, 0.0F);
      this.setRotateAngle(this.lblt, -0.0F, 0.0F, (-(float)Math.PI / 6F));
      this.spine4 = new ModelRenderer(this, 86, 4);
      this.spine4.func_78793_a(0.0F, 8.0F, 2.0F);
      this.spine4.func_78790_a(-5.0F, -12.0F, -7.0F, 1, 8, 8, 0.0F);
      this.lbrt = new ModelRenderer(this, 0, 39);
      this.lbrt.func_78793_a(-12.0F, 4.0F, 11.0F);
      this.lbrt.func_78790_a(2.0F, -2.0F, -3.0F, 6, 12, 6, 0.0F);
      this.setRotateAngle(this.lbrt, 0.0F, 0.0F, ((float)Math.PI / 6F));
      this.lbl = new ModelRenderer(this, 0, 16);
      this.lbl.func_78793_a(12.0F, 4.0F, 11.0F);
      this.lbl.func_78790_a(-2.0F, 8.0F, -2.0F, 4, 12, 4, 0.0F);
      this.lflt = new ModelRenderer(this, 0, 39);
      this.lflt.field_78809_i = true;
      this.lflt.func_78793_a(12.0F, 4.0F, -6.0F);
      this.lflt.func_78790_a(-8.0F, -2.0F, -3.0F, 6, 12, 6, 0.0F);
      this.setRotateAngle(this.lflt, 0.0F, 0.0F, (-(float)Math.PI / 6F));
      this.spine2 = new ModelRenderer(this, 86, 4);
      this.spine2.field_78809_i = true;
      this.spine2.func_78793_a(0.0F, 8.0F, 2.0F);
      this.spine2.func_78790_a(4.0F, -14.0F, 4.0F, 1, 8, 8, 0.0F);
      this.spine3 = new ModelRenderer(this, 86, 4);
      this.spine3.field_78809_i = true;
      this.spine3.func_78793_a(0.0F, 8.0F, 2.0F);
      this.spine3.func_78790_a(4.0F, -12.0F, -7.0F, 1, 8, 8, 0.0F);
      this.lbr = new ModelRenderer(this, 0, 16);
      this.lbr.field_78809_i = true;
      this.lbr.func_78793_a(-12.0F, 4.0F, 11.0F);
      this.lbr.func_78790_a(-2.0F, 8.0F, -2.0F, 4, 12, 4, 0.0F);
      this.spine1 = new ModelRenderer(this, 86, 4);
      this.spine1.func_78793_a(0.0F, 8.0F, 2.0F);
      this.spine1.func_78790_a(-5.0F, -14.0F, 4.0F, 1, 8, 8, 0.0F);
      this.lbrf = new ModelRenderer(this, 85, 39);
      this.lbrf.field_78809_i = true;
      this.lbrf.func_78793_a(-12.0F, 4.0F, 11.0F);
      this.lbrf.func_78790_a(-8.0F, -3.0F, 0.0F, 10, 12, 1, 0.0F);
      this.lflf = new ModelRenderer(this, 85, 39);
      this.lflf.func_78793_a(12.0F, 4.0F, -6.0F);
      this.lflf.func_78790_a(-2.0F, -3.0F, 0.0F, 10, 12, 1, 0.0F);
      this.lfl = new ModelRenderer(this, 0, 16);
      this.lfl.func_78793_a(12.0F, 4.0F, -6.0F);
      this.lfl.func_78790_a(-2.0F, 8.0F, -2.0F, 4, 12, 4, 0.0F);
      this.lfr = new ModelRenderer(this, 0, 16);
      this.lfr.field_78809_i = true;
      this.lfr.func_78793_a(-12.0F, 4.0F, -6.0F);
      this.lfr.func_78790_a(-2.0F, 8.0F, -2.0F, 4, 12, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 6.0F, -8.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -6.0F, 8, 8, 6, 0.0F);
      this.lblf = new ModelRenderer(this, 85, 39);
      this.lblf.func_78793_a(12.0F, 4.0F, 11.0F);
      this.lblf.func_78790_a(-2.0F, -3.0F, 0.0F, 10, 12, 1, 0.0F);
      this.h1 = new ModelRenderer(this, 22, 0);
      this.h1.func_78793_a(0.0F, 6.0F, -8.0F);
      this.h1.func_78790_a(-5.0F, -5.0F, -4.0F, 1, 3, 1, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.lfrt.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.h2.func_78785_a(f5);
      this.lfrf.func_78785_a(f5);
      this.lblt.func_78785_a(f5);
      this.spine4.func_78785_a(f5);
      this.lbrt.func_78785_a(f5);
      this.lbl.func_78785_a(f5);
      this.lflt.func_78785_a(f5);
      this.spine2.func_78785_a(f5);
      this.spine3.func_78785_a(f5);
      this.lbr.func_78785_a(f5);
      this.spine1.func_78785_a(f5);
      this.lbrf.func_78785_a(f5);
      this.lflf.func_78785_a(f5);
      this.lfl.func_78785_a(f5);
      this.lfr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.lblf.func_78785_a(f5);
      this.h1.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.h1.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.h1.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.h2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.h2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.lfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.lflt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.lflf.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.lfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.lfrt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.lfrf.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.lbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F + (float)Math.PI) * 0.9F * limbSwingAmount;
      this.lblt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F + (float)Math.PI) * 0.9F * limbSwingAmount;
      this.lblf.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F + (float)Math.PI) * 0.9F * limbSwingAmount;
      this.lbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F + (float)Math.PI) * 0.9F * limbSwingAmount;
      this.lbrt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F + (float)Math.PI) * 0.9F * limbSwingAmount;
      this.lbrf.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F + (float)Math.PI) * 0.9F * limbSwingAmount;
   }
}
