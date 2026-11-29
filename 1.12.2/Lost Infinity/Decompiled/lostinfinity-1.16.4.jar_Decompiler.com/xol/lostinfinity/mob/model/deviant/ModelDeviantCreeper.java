package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantCreeper;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTitanCreeper;

public class ModelDeviantCreeper extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer legbr;
   public ModelRenderer legblt;
   public ModelRenderer legflt;
   public ModelRenderer legfrt;
   public ModelRenderer legbrt;
   public ModelRenderer body2;
   public ModelRenderer legblm;
   public ModelRenderer legflm;
   public ModelRenderer legfrm;
   public ModelRenderer legbrm;
   public ModelRenderer head2;

   public ModelDeviantCreeper() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 4.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.legblm = new ModelRenderer(this, 45, 16);
      this.legblm.func_78793_a(8.0F, 13.0F, 6.0F);
      this.legblm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 2, 2, 0.0F);
      this.legblt = new ModelRenderer(this, 40, 0);
      this.legblt.field_78809_i = true;
      this.legblt.func_78793_a(8.0F, 13.0F, 6.0F);
      this.legblt.func_78790_a(-6.0F, -2.0F, -2.0F, 8, 2, 4, 0.0F);
      this.setRotateAngle(this.legblt, 0.0F, (-(float)Math.PI / 4F), 0.0F);
      this.legflt = new ModelRenderer(this, 40, 0);
      this.legflt.field_78809_i = true;
      this.legflt.func_78793_a(8.0F, 13.0F, -6.0F);
      this.legflt.func_78790_a(-6.0F, -2.0F, -2.0F, 8, 2, 4, 0.0F);
      this.setRotateAngle(this.legflt, 0.0F, ((float)Math.PI / 4F), 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 4.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F);
      this.legbrt = new ModelRenderer(this, 40, 0);
      this.legbrt.func_78793_a(-8.0F, 13.0F, 6.0F);
      this.legbrt.func_78790_a(-2.0F, -2.0F, -2.0F, 8, 2, 4, 0.0F);
      this.setRotateAngle(this.legbrt, 0.0F, ((float)Math.PI / 4F), 0.0F);
      this.body2 = new ModelRenderer(this, 2, 35);
      this.body2.func_78793_a(0.0F, 4.0F, 0.0F);
      this.body2.func_78790_a(-6.0F, 0.0F, -4.0F, 12, 18, 8, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 16);
      this.legfl.func_78793_a(8.0F, 13.0F, -6.0F);
      this.legfl.func_78790_a(-2.0F, 2.0F, -2.0F, 4, 9, 4, 0.0F);
      this.legflm = new ModelRenderer(this, 45, 16);
      this.legflm.func_78793_a(8.0F, 13.0F, -6.0F);
      this.legflm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 2, 2, 0.0F);
      this.legfrm = new ModelRenderer(this, 45, 16);
      this.legfrm.func_78793_a(-8.0F, 13.0F, -6.0F);
      this.legfrm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 2, 2, 0.0F);
      this.legbl = new ModelRenderer(this, 0, 16);
      this.legbl.func_78793_a(8.0F, 13.0F, 6.0F);
      this.legbl.func_78790_a(-2.0F, 2.0F, -2.0F, 4, 9, 4, 0.0F);
      this.legfrt = new ModelRenderer(this, 40, 0);
      this.legfrt.func_78793_a(-8.0F, 13.0F, -6.0F);
      this.legfrt.func_78790_a(-2.0F, -2.0F, -2.0F, 8, 2, 4, 0.0F);
      this.setRotateAngle(this.legfrt, 0.0F, (-(float)Math.PI / 4F), 0.0F);
      this.legfr = new ModelRenderer(this, 0, 16);
      this.legfr.func_78793_a(-8.0F, 13.0F, -6.0F);
      this.legfr.func_78790_a(-2.0F, 2.0F, -2.0F, 4, 9, 4, 0.0F);
      this.head2 = new ModelRenderer(this, 45, 23);
      this.head2.func_78793_a(0.0F, 4.0F, 0.0F);
      this.head2.func_78790_a(-4.5F, -8.5F, -4.5F, 9, 9, 9, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 16);
      this.legbr.func_78793_a(-8.0F, 13.0F, 6.0F);
      this.legbr.func_78790_a(-2.0F, 2.0F, -2.0F, 4, 9, 4, 0.0F);
      this.legbrm = new ModelRenderer(this, 45, 16);
      this.legbrm.func_78793_a(-8.0F, 13.0F, 6.0F);
      this.legbrm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 2, 2, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      boolean cageVis = false;
      if (entity instanceof EntityDeviantCreeper) {
         cageVis = ((EntityDeviantCreeper)entity).getCageVisible();
      } else if (entity instanceof EntityTitanCreeper) {
         cageVis = ((EntityTitanCreeper)entity).getCageVisible();
      }

      this.head.func_78785_a(f5);
      this.legblm.func_78785_a(f5);
      this.legblt.func_78785_a(f5);
      this.legflt.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legbrt.func_78785_a(f5);
      if (cageVis) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179112_b(770, 771);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.75F);
         this.body2.func_78785_a(f5);
         GlStateManager.func_179084_k();
      }

      this.legfl.func_78785_a(f5);
      this.legflm.func_78785_a(f5);
      this.legfrm.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.legfrt.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      if (cageVis) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179112_b(770, 771);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.75F);
         this.head2.func_78785_a(f5);
         GlStateManager.func_179084_k();
      }

      this.legbr.func_78785_a(f5);
      this.legbrm.func_78785_a(f5);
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
      float f8 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 0.4F) * limbSwingAmount;
      this.legfl.field_78808_h = -0.58119464F + f8;
      this.legflt.field_78808_h = -0.58119464F + f8;
      this.legflm.field_78808_h = -0.58119464F + f8;
      this.legbl.field_78808_h = -0.58119464F + f8;
      this.legblt.field_78808_h = -0.58119464F + f8;
      this.legblm.field_78808_h = -0.58119464F + f8;
      this.legbr.field_78808_h = -this.legbl.field_78808_h;
      this.legbrt.field_78808_h = -this.legbl.field_78808_h;
      this.legbrm.field_78808_h = -this.legbl.field_78808_h;
      this.legfr.field_78808_h = -this.legbl.field_78808_h;
      this.legfrt.field_78808_h = -this.legbl.field_78808_h;
      this.legfrm.field_78808_h = -this.legbl.field_78808_h;
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legflt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legflm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legfrt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legfrm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legbr.field_78795_f = -this.legfl.field_78795_f;
      this.legbrt.field_78795_f = -this.legfl.field_78795_f;
      this.legbrm.field_78795_f = -this.legfl.field_78795_f;
      this.legbl.field_78795_f = -this.legfl.field_78795_f;
      this.legblt.field_78795_f = -this.legfl.field_78795_f;
      this.legblm.field_78795_f = -this.legfl.field_78795_f;
   }
}
