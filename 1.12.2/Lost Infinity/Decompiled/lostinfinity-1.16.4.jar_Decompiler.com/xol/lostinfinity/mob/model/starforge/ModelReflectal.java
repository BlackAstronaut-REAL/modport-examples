package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityReflectal;

public class ModelReflectal extends ModelBase {
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer horn1;
   public ModelRenderer horn2;
   public ModelRenderer headbar1;
   public ModelRenderer headbar2;
   public ModelRenderer headbar3;
   public ModelRenderer headbar4;
   public ModelRenderer body;
   public ModelRenderer flap2;
   public ModelRenderer flap1;

   public ModelReflectal() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.headbar1 = new ModelRenderer(this, 26, 0);
      this.headbar1.func_78793_a(0.0F, 12.0F, -6.0F);
      this.headbar1.func_78790_a(-3.5F, 5.0F, -2.5F, 1, 1, 4, 0.0F);
      this.setRotateAngle(this.headbar1, -0.34906584F, 0.0F, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 36);
      this.legfl.field_78809_i = true;
      this.legfl.func_78793_a(3.5F, 18.0F, -5.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.headbar2 = new ModelRenderer(this, 26, 0);
      this.headbar2.func_78793_a(0.0F, 12.0F, -6.0F);
      this.headbar2.func_78790_a(2.5F, 5.0F, -2.5F, 1, 1, 4, 0.0F);
      this.setRotateAngle(this.headbar2, -0.34906584F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 28, 8);
      this.body.func_78793_a(0.0F, 9.5F, 1.0F);
      this.body.func_78790_a(-5.0F, -10.0F, -7.0F, 10, 16, 8, 0.0F);
      this.setRotateAngle(this.body, 1.8325957F, 0.0F, 0.0F);
      this.flap1 = new ModelRenderer(this, 28, 35);
      this.flap1.func_78793_a(-2.5F, 8.9F, -2.0F);
      this.flap1.func_78790_a(-2.0F, 0.0F, 0.0F, 4, 1, 12, 0.0F);
      this.setRotateAngle(this.flap1, 0.2617994F, 0.0F, 0.0F);
      this.flap2 = new ModelRenderer(this, 28, 35);
      this.flap2.func_78793_a(2.5F, 8.9F, -2.0F);
      this.flap2.func_78790_a(-2.0F, 0.0F, 0.0F, 4, 1, 12, 0.0F);
      this.setRotateAngle(this.flap2, 0.2617994F, 0.0F, 0.0F);
      this.horn2 = new ModelRenderer(this, 0, 50);
      this.horn2.field_78809_i = true;
      this.horn2.func_78793_a(0.0F, 12.0F, -6.0F);
      this.horn2.func_78790_a(0.5F, -3.5F, -9.0F, 3, 3, 3, 0.0F);
      this.setRotateAngle(this.horn2, -0.34906584F, 0.0F, 0.0F);
      this.headbar3 = new ModelRenderer(this, 26, 0);
      this.headbar3.func_78793_a(0.0F, 12.0F, -6.0F);
      this.headbar3.func_78790_a(2.5F, -3.0F, -2.0F, 1, 1, 4, 0.0F);
      this.setRotateAngle(this.headbar3, -0.34906584F, 0.0F, 0.0F);
      this.legfr = new ModelRenderer(this, 0, 36);
      this.legfr.func_78793_a(-3.5F, 18.0F, -5.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 12.0F, -6.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -6.0F, 8, 12, 4, 0.0F);
      this.setRotateAngle(this.head, -0.34906584F, 0.0F, 0.0F);
      this.horn1 = new ModelRenderer(this, 0, 50);
      this.horn1.func_78793_a(0.0F, 12.0F, -6.0F);
      this.horn1.func_78790_a(-3.5F, -3.5F, -9.0F, 3, 3, 3, 0.0F);
      this.setRotateAngle(this.horn1, -0.34906584F, 0.0F, 0.0F);
      this.legbl = new ModelRenderer(this, 0, 19);
      this.legbl.field_78809_i = true;
      this.legbl.func_78793_a(3.5F, 14.0F, 7.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 19);
      this.legbr.func_78793_a(-3.5F, 14.0F, 7.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
      this.headbar4 = new ModelRenderer(this, 26, 0);
      this.headbar4.func_78793_a(0.0F, 12.0F, -6.0F);
      this.headbar4.func_78790_a(-3.5F, -3.0F, -2.0F, 1, 1, 4, 0.0F);
      this.setRotateAngle(this.headbar4, -0.34906584F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.9F);
      this.headbar1.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.headbar2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.flap1.func_78785_a(f5);
      this.flap2.func_78785_a(f5);
      this.horn2.func_78785_a(f5);
      this.headbar3.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.horn1.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.headbar4.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      EntityReflectal entity = (EntityReflectal)entityIn;
      float additive = entity.getDefending() ? 0.5F + MathHelper.func_76126_a(ageInTicks * 2.0F) * 0.25F : 0.0F;
      this.flap1.field_78795_f = 0.2617994F + additive;
      this.flap2.field_78795_f = 0.2617994F + additive;
   }
}
