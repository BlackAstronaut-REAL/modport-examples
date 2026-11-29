package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelSpyker extends ModelBase {
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer spike2;
   public ModelRenderer spike;
   public ModelRenderer spike3;
   public ModelRenderer spike4;
   public ModelRenderer spike5;
   public ModelRenderer spike6;
   public ModelRenderer spike7;
   public ModelRenderer spike8;
   public ModelRenderer spike9;
   public ModelRenderer spike10;
   public ModelRenderer head2;
   public ModelRenderer head3;
   public ModelRenderer head4;
   public ModelRenderer head5;

   public ModelSpyker() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.spike9 = new ModelRenderer(this, 0, 27);
      this.spike9.func_78793_a(0.0F, 11.0F, -3.0F);
      this.spike9.func_78790_a(-2.0F, -8.0F, -2.0F, 4, 16, 4, 0.0F);
      this.setRotateAngle(this.spike9, 0.0F, 0.0F, -0.87266463F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 14.0F, -6.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -6.0F, 8, 6, 4, 0.0F);
      this.spike2 = new ModelRenderer(this, 18, 27);
      this.spike2.func_78793_a(0.0F, 11.0F, 0.0F);
      this.spike2.func_78790_a(-1.0F, -12.0F, -1.0F, 2, 24, 2, 0.0F);
      this.spike8 = new ModelRenderer(this, 18, 27);
      this.spike8.func_78793_a(0.0F, 11.0F, 3.0F);
      this.spike8.func_78790_a(-1.0F, -12.0F, -1.0F, 2, 24, 2, 0.0F);
      this.setRotateAngle(this.spike8, 0.0F, 0.0F, 0.87266463F);
      this.legbl = new ModelRenderer(this, 0, 11);
      this.legbl.field_78809_i = true;
      this.legbl.func_78793_a(3.5F, 14.0F, 7.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 11);
      this.legfl.field_78809_i = true;
      this.legfl.func_78793_a(3.5F, 14.0F, -5.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
      this.legfr = new ModelRenderer(this, 0, 11);
      this.legfr.func_78793_a(-3.5F, 14.0F, -5.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
      this.head4 = new ModelRenderer(this, 28, 0);
      this.head4.func_78793_a(0.0F, 14.0F, -6.0F);
      this.head4.func_78790_a(-4.0F, -4.0F, -9.0F, 2, 2, 3, 0.0F);
      this.spike6 = new ModelRenderer(this, 0, 27);
      this.spike6.func_78793_a(0.0F, 11.0F, 1.5F);
      this.spike6.func_78790_a(-2.0F, -8.0F, -2.0F, 4, 16, 4, 0.0F);
      this.setRotateAngle(this.spike6, 0.0F, 0.0F, 0.43633232F);
      this.spike10 = new ModelRenderer(this, 18, 27);
      this.spike10.func_78793_a(0.0F, 11.0F, -3.0F);
      this.spike10.func_78790_a(-1.0F, -12.0F, -1.0F, 2, 24, 2, 0.0F);
      this.setRotateAngle(this.spike10, 0.0F, 0.0F, -0.87266463F);
      this.head3 = new ModelRenderer(this, 41, 0);
      this.head3.func_78793_a(0.0F, 14.0F, -6.0F);
      this.head3.func_78790_a(3.0F, -4.0F, -13.0F, 1, 1, 4, 0.0F);
      this.head2 = new ModelRenderer(this, 41, 0);
      this.head2.func_78793_a(0.0F, 14.0F, -6.0F);
      this.head2.func_78790_a(-4.0F, -4.0F, -13.0F, 1, 1, 4, 0.0F);
      this.spike = new ModelRenderer(this, 0, 27);
      this.spike.func_78793_a(0.0F, 11.0F, 0.0F);
      this.spike.func_78790_a(-2.0F, -8.0F, -2.0F, 4, 16, 4, 0.0F);
      this.spike5 = new ModelRenderer(this, 18, 27);
      this.spike5.func_78793_a(0.0F, 11.0F, 1.5F);
      this.spike5.func_78790_a(-1.0F, -12.0F, -1.0F, 2, 24, 2, 0.0F);
      this.setRotateAngle(this.spike5, 0.0F, 0.0F, 0.43633232F);
      this.head5 = new ModelRenderer(this, 28, 0);
      this.head5.func_78793_a(0.0F, 14.0F, -6.0F);
      this.head5.func_78790_a(2.0F, -4.0F, -9.0F, 2, 2, 3, 0.0F);
      this.spike3 = new ModelRenderer(this, 18, 27);
      this.spike3.func_78793_a(0.0F, 11.0F, -1.5F);
      this.spike3.func_78790_a(-1.0F, -12.0F, -1.0F, 2, 24, 2, 0.0F);
      this.setRotateAngle(this.spike3, 0.0F, 0.0F, -0.43633232F);
      this.spike4 = new ModelRenderer(this, 0, 27);
      this.spike4.func_78793_a(0.0F, 11.0F, -1.5F);
      this.spike4.func_78790_a(-2.0F, -8.0F, -2.0F, 4, 16, 4, 0.0F);
      this.setRotateAngle(this.spike4, 0.0F, 0.0F, -0.43633232F);
      this.legbr = new ModelRenderer(this, 0, 11);
      this.legbr.func_78793_a(-3.5F, 14.0F, 7.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
      this.body = new ModelRenderer(this, 28, 8);
      this.body.func_78793_a(0.0F, 9.5F, 1.0F);
      this.body.func_78790_a(-5.0F, -10.0F, -7.0F, 10, 16, 8, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.spike7 = new ModelRenderer(this, 0, 27);
      this.spike7.func_78793_a(0.0F, 11.0F, 3.0F);
      this.spike7.func_78790_a(-2.0F, -8.0F, -2.0F, 4, 16, 4, 0.0F);
      this.setRotateAngle(this.spike7, 0.0F, 0.0F, 0.87266463F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.9F);
      this.spike9.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.spike2.func_78785_a(f5);
      this.spike8.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.spike6.func_78785_a(f5);
      this.spike10.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.spike.func_78785_a(f5);
      this.spike5.func_78785_a(f5);
      this.head5.func_78785_a(f5);
      this.spike3.func_78785_a(f5);
      this.spike4.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.spike7.func_78785_a(f5);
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
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head3.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head4.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head4.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head5.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head5.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.legbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.spike.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + 2.0943951023931953));
      this.spike2.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + 2.0943951023931953));
      this.spike3.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + Math.PI));
      this.spike4.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + Math.PI));
      this.spike9.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + 4.1887902047863905));
      this.spike10.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + 4.1887902047863905));
      this.spike5.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + (Math.PI / 3D)));
      this.spike6.field_78808_h = MathHelper.func_76134_b((float)((double)(ageInTicks * 0.05F) + (Math.PI / 3D)));
      this.spike7.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.05F);
      this.spike8.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.05F);
   }
}
