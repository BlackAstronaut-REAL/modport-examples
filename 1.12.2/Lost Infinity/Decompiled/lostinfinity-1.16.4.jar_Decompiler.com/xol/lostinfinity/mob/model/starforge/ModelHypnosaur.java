package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityHypnosaur;

public class ModelHypnosaur extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer headbar;
   public ModelRenderer headcage1;
   public ModelRenderer headcage2;
   public ModelRenderer headeye1;
   public ModelRenderer headeye2;
   public ModelRenderer bodycage;

   public ModelHypnosaur() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.legfr = new ModelRenderer(this, 0, 32);
      this.legfr.func_78793_a(-3.0F, 18.0F, -5.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.headeye1 = new ModelRenderer(this, 0, 21);
      this.headeye1.func_78793_a(0.0F, 12.5F, -6.5F);
      this.headeye1.func_78790_a(-11.3F, -2.0F, -4.0F, 4, 4, 4, 0.0F);
      this.legbl = new ModelRenderer(this, 0, 32);
      this.legbl.func_78793_a(3.0F, 18.0F, 7.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 32);
      this.legfl.func_78793_a(3.0F, 18.0F, -5.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.headeye2 = new ModelRenderer(this, 0, 21);
      this.headeye2.func_78793_a(0.0F, 12.5F, -6.5F);
      this.headeye2.func_78790_a(7.3F, -2.0F, -4.0F, 4, 4, 4, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 32);
      this.legbr.func_78793_a(-3.0F, 18.0F, 7.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.headcage1 = new ModelRenderer(this, 0, 9);
      this.headcage1.func_78793_a(0.0F, 12.5F, -6.5F);
      this.headcage1.func_78790_a(-11.8F, -2.5F, -4.5F, 5, 5, 5, 0.0F);
      this.body = new ModelRenderer(this, 28, 8);
      this.body.func_78793_a(0.0F, 11.0F, 2.0F);
      this.body.func_78790_a(-5.0F, -10.0F, -7.0F, 10, 16, 8, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.headbar = new ModelRenderer(this, 0, 0);
      this.headbar.func_78793_a(0.0F, 12.5F, -6.5F);
      this.headbar.func_78790_a(-7.0F, -2.0F, -4.0F, 14, 4, 4, 0.0F);
      this.bodycage = new ModelRenderer(this, 14, 34);
      this.bodycage.func_78793_a(0.0F, 11.0F, 2.0F);
      this.bodycage.func_78790_a(-5.5F, -1.5F, -7.0F, 11, 5, 12, 0.0F);
      this.headcage2 = new ModelRenderer(this, 0, 9);
      this.headcage2.func_78793_a(0.0F, 12.5F, -6.5F);
      this.headcage2.func_78790_a(6.8F, -2.5F, -4.5F, 5, 5, 5, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.legfr.func_78785_a(f5);
      this.headeye1.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.headeye2.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.headcage1.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.headbar.func_78785_a(f5);
      this.bodycage.func_78785_a(f5);
      this.headcage2.func_78785_a(f5);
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
      EntityHypnosaur entity = (EntityHypnosaur)entityIn;
      if (entity.getAngry()) {
         this.headbar.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
         this.headcage1.field_78808_h = this.headbar.field_78808_h;
         this.headcage2.field_78808_h = this.headbar.field_78808_h;
         this.headeye1.field_78808_h = this.headbar.field_78808_h;
         this.headeye2.field_78808_h = this.headbar.field_78808_h;
      }

   }
}
