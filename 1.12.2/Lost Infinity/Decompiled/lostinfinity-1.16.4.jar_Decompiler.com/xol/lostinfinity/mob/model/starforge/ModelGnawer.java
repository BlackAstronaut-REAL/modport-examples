package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityGnawer;

public class ModelGnawer extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer tendril1;
   public ModelRenderer tendril2;
   public ModelRenderer tendril3;
   public ModelRenderer tendril4;
   public ModelRenderer mouthtl;
   public ModelRenderer mouthtr;
   public ModelRenderer mouthbl;
   public ModelRenderer mouthbr;
   public ModelRenderer body2;

   public ModelGnawer() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.legfr = new ModelRenderer(this, 0, 16);
      this.legfr.func_78793_a(-3.0F, 18.0F, -2.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.tendril4 = new ModelRenderer(this, 26, 0);
      this.tendril4.func_78793_a(1.5F, 12.0F, -7.5F);
      this.tendril4.func_78790_a(-0.5F, -0.5F, -5.0F, 1, 1, 5, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 16);
      this.legfl.func_78793_a(3.0F, 18.0F, -2.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.tendril3 = new ModelRenderer(this, 26, 0);
      this.tendril3.func_78793_a(-1.5F, 12.0F, -7.5F);
      this.tendril3.func_78790_a(-0.5F, -0.5F, -5.0F, 1, 1, 5, 0.0F);
      this.tendril2 = new ModelRenderer(this, 26, 0);
      this.tendril2.func_78793_a(-1.5F, 14.5F, -7.5F);
      this.tendril2.func_78790_a(-0.5F, -0.5F, -5.0F, 1, 1, 5, 0.0F);
      this.mouthbr = new ModelRenderer(this, 34, 18);
      this.mouthbr.func_78793_a(-2.0F, 15.0F, -8.0F);
      this.mouthbr.func_78790_a(-2.0F, -2.0F, -7.0F, 4, 4, 7, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 16);
      this.legbr.func_78793_a(-3.0F, 18.0F, 10.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.body = new ModelRenderer(this, 28, 38);
      this.body.func_78793_a(0.0F, 11.0F, 5.0F);
      this.body.func_78790_a(-5.0F, -10.0F, -7.0F, 10, 16, 8, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.body2 = new ModelRenderer(this, 0, 28);
      this.body2.func_78793_a(0.0F, 11.5F, 5.0F);
      this.body2.func_78790_a(-3.0F, -5.0F, -7.0F, 6, 4, 12, 0.0F);
      this.legbl = new ModelRenderer(this, 0, 16);
      this.legbl.func_78793_a(3.0F, 18.0F, 10.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.mouthbl = new ModelRenderer(this, 34, 18);
      this.mouthbl.field_78809_i = true;
      this.mouthbl.func_78793_a(2.0F, 15.0F, -8.0F);
      this.mouthbl.func_78790_a(-2.0F, -2.0F, -7.0F, 4, 4, 7, 0.0F);
      this.tendril1 = new ModelRenderer(this, 26, 0);
      this.tendril1.func_78793_a(1.5F, 14.5F, -7.5F);
      this.tendril1.func_78790_a(-0.5F, -0.5F, -5.0F, 1, 1, 5, 0.0F);
      this.mouthtl = new ModelRenderer(this, 34, 1);
      this.mouthtl.field_78809_i = true;
      this.mouthtl.func_78793_a(2.0F, 11.0F, -8.0F);
      this.mouthtl.func_78790_a(-2.0F, -2.0F, -7.0F, 4, 4, 7, 0.0F);
      this.mouthtr = new ModelRenderer(this, 34, 1);
      this.mouthtr.func_78793_a(-2.0F, 11.0F, -8.0F);
      this.mouthtr.func_78790_a(-2.0F, -2.0F, -7.0F, 4, 4, 7, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 13.0F, -4.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 8, 4, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.legfr.func_78785_a(f5);
      this.tendril4.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.tendril3.func_78785_a(f5);
      this.tendril2.func_78785_a(f5);
      this.mouthbr.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.mouthbl.func_78785_a(f5);
      this.tendril1.func_78785_a(f5);
      this.mouthtl.func_78785_a(f5);
      this.mouthtr.func_78785_a(f5);
      this.head.func_78785_a(f5);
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
      EntityGnawer entity = (EntityGnawer)entityIn;
      if (entity.getAngry()) {
         this.mouthbr.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.1F + 0.7F;
         this.mouthbr.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.1F + 0.7F;
         this.tendril1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.1F;
         this.tendril3.field_78795_f = MathHelper.func_76134_b((ageInTicks + 2.0F) * 0.1F) * 0.1F;
         this.tendril2.field_78795_f = MathHelper.func_76126_a(ageInTicks * 0.1F) * 0.1F;
         this.tendril4.field_78795_f = MathHelper.func_76126_a((ageInTicks + 2.0F) * 0.1F) * 0.1F;
      } else {
         this.mouthbr.field_78795_f = 0.0F;
         this.mouthbr.field_78808_h = 0.0F;
         this.tendril1.field_78795_f = 0.0F;
         this.tendril3.field_78795_f = 0.0F;
         this.tendril2.field_78795_f = 0.0F;
         this.tendril4.field_78795_f = 0.0F;
      }

      this.mouthtr.field_78795_f = -this.mouthbr.field_78795_f;
      this.mouthtr.field_78808_h = -this.mouthbr.field_78808_h;
      this.mouthtl.field_78795_f = -this.mouthbr.field_78795_f;
      this.mouthtl.field_78808_h = this.mouthbr.field_78808_h;
      this.mouthbl.field_78795_f = this.mouthbr.field_78795_f;
      this.mouthbl.field_78808_h = -this.mouthbr.field_78808_h;
   }
}
