package xol.lostinfinity.mob.model.galaxy;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelStarfiend extends ModelBase {
   public ModelRenderer armr;
   public ModelRenderer legr;
   public ModelRenderer body;
   public ModelRenderer arml;
   public ModelRenderer legl;
   public ModelRenderer head1;
   public ModelRenderer head2;
   public ModelRenderer head3;
   public ModelRenderer head4;
   public ModelRenderer head5;
   public ModelRenderer body2;
   public ModelRenderer body3;
   public ModelRenderer armr2;
   public ModelRenderer arml2;
   public ModelRenderer legl2;
   public ModelRenderer legr2;
   public ModelRenderer star;
   public ModelRenderer star2;
   public ModelRenderer star3;

   public ModelStarfiend() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head2 = new ModelRenderer(this, 0, 0);
      this.head2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head2.func_78790_a(-3.5F, -7.0F, -3.5F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.head2, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.head5 = new ModelRenderer(this, 3, 0);
      this.head5.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head5.func_78790_a(-4.0F, -3.0F, -4.0F, 8, 3, 8, 0.0F);
      this.setRotateAngle(this.head5, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.head1 = new ModelRenderer(this, 0, 0);
      this.head1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head1.func_78790_a(1.5F, -7.0F, 1.5F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.head1, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.body2 = new ModelRenderer(this, 16, 16);
      this.body2.field_78809_i = true;
      this.body2.func_78793_a(0.0F, -1.0F, 1.0F);
      this.body2.func_78790_a(2.5F, 4.0F, -2.0F, 2, 12, 4, 0.0F);
      this.setRotateAngle(this.body2, 0.2617994F, 0.0F, 0.0F);
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-3.0F, 12.0F, 4.0F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.arml = new ModelRenderer(this, 40, 0);
      this.arml.func_78793_a(7.0F, 2.0F, 1.5F);
      this.arml.func_78790_a(-1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.star = new ModelRenderer(this, 16, 48);
      this.star.func_78793_a(0.0F, 8.0F, 2.5F);
      this.star.func_78790_a(-2.5F, -2.5F, -0.5F, 5, 5, 1, 0.0F);
      this.setRotateAngle(this.star, 0.34906584F, 0.0F, 0.0F);
      this.legr2 = new ModelRenderer(this, 0, 35);
      this.legr2.func_78793_a(-3.0F, 12.0F, 4.0F);
      this.legr2.func_78790_a(-2.0F, 9.0F, -8.0F, 4, 3, 6, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(3.0F, 12.0F, 4.0F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.head3 = new ModelRenderer(this, 0, 0);
      this.head3.field_78809_i = true;
      this.head3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head3.func_78790_a(1.5F, -7.0F, -3.5F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.head3, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.body3 = new ModelRenderer(this, 22, 35);
      this.body3.func_78793_a(0.0F, -1.0F, 1.0F);
      this.body3.func_78790_a(-6.0F, 0.0F, -2.5F, 12, 6, 5, 0.0F);
      this.setRotateAngle(this.body3, 0.2617994F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, -1.0F, 1.0F);
      this.body.func_78790_a(-4.5F, 4.0F, -2.0F, 2, 12, 4, 0.0F);
      this.setRotateAngle(this.body, 0.2617994F, 0.0F, 0.0F);
      this.star3 = new ModelRenderer(this, 16, 48);
      this.star3.func_78793_a(0.0F, 8.0F, 2.5F);
      this.star3.func_78790_a(-2.5F, -2.5F, -0.5F, 5, 5, 1, 0.0F);
      this.setRotateAngle(this.star3, 0.34906584F, 0.0F, 4.1887903F);
      this.arml2 = new ModelRenderer(this, 40, 16);
      this.arml2.field_78809_i = true;
      this.arml2.func_78793_a(7.0F, 2.0F, 1.5F);
      this.arml2.func_78790_a(-1.0F, 10.0F, -2.0F, 4, 12, 4, 0.0F);
      this.star2 = new ModelRenderer(this, 16, 48);
      this.star2.func_78793_a(0.0F, 8.0F, 2.5F);
      this.star2.func_78790_a(-2.5F, -2.5F, -0.5F, 5, 5, 1, 0.0F);
      this.setRotateAngle(this.star2, 0.34906584F, 0.0F, 2.0943952F);
      this.armr2 = new ModelRenderer(this, 40, 16);
      this.armr2.func_78793_a(-7.0F, 2.0F, 1.5F);
      this.armr2.func_78790_a(-3.0F, 10.0F, -2.0F, 4, 12, 4, 0.0F);
      this.legl2 = new ModelRenderer(this, 0, 35);
      this.legl2.field_78809_i = true;
      this.legl2.func_78793_a(3.0F, 12.0F, 4.0F);
      this.legl2.func_78790_a(-2.0F, 9.0F, -8.0F, 4, 3, 6, 0.0F);
      this.head4 = new ModelRenderer(this, 0, 0);
      this.head4.field_78809_i = true;
      this.head4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head4.func_78790_a(-3.5F, -7.0F, 1.5F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.head4, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.armr = new ModelRenderer(this, 40, 0);
      this.armr.func_78793_a(-7.0F, 2.0F, 1.5F);
      this.armr.func_78790_a(-3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.armr.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.head1.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.legl2.func_78785_a(f5);
      this.legr2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.head5.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.arml2.func_78785_a(f5);
      this.armr2.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.3F + 0.6F * MathHelper.func_76126_a(f2 * 0.1F));
      this.star.func_78785_a(f5);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.3F + 0.6F * MathHelper.func_76126_a((f2 + 20.0F) * 0.1F));
      this.star2.func_78785_a(f5);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.3F + 0.6F * MathHelper.func_76126_a((f2 + 40.0F) * 0.1F));
      this.star3.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head1.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head1.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.head3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head3.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.head4.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head4.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.head5.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head5.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.star.field_78808_h = ageInTicks * 0.02F;
      this.star2.field_78808_h = ageInTicks * 0.02F + 2.09F;
      this.star3.field_78808_h = ageInTicks * 0.02F + 4.11879F;
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.legr2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.armr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.arml.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.armr2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.arml2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
   }
}
