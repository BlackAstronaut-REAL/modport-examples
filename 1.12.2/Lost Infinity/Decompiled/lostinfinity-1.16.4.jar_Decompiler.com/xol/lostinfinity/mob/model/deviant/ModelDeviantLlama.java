package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantLlama extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer nose;
   public ModelRenderer neck;
   public ModelRenderer ear1;
   public ModelRenderer ear2;
   public ModelRenderer neck2;
   public ModelRenderer flapr;
   public ModelRenderer flapl;
   public ModelRenderer ear2p2;
   public ModelRenderer ear1p2;
   public ModelRenderer mouth1;
   public ModelRenderer mouth2;

   public ModelDeviantLlama() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.neck2 = new ModelRenderer(this, 75, 2);
      this.neck2.func_78793_a(0.0F, 7.0F, -6.0F);
      this.neck2.func_78790_a(-1.0F, -16.0F, 0.0F, 1, 18, 13, 0.0F);
      this.mouth1 = new ModelRenderer(this, 0, 40);
      this.mouth1.func_78793_a(0.0F, -10.0F, -5.0F);
      this.mouth1.func_78790_a(-2.0F, 0.0F, -5.0F, 4, 2, 5, 0.0F);
      this.legfl = new ModelRenderer(this, 29, 29);
      this.legfl.field_78809_i = true;
      this.legfl.func_78793_a(3.5F, 10.0F, -5.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 14, 4, 0.0F);
      this.ear2p2 = new ModelRenderer(this, 17, 47);
      this.ear2p2.func_78793_a(0.0F, 7.0F, -6.0F);
      this.ear2p2.func_78790_a(1.0F, -21.0F, -4.0F, 3, 2, 6, 0.0F);
      this.ear1p2 = new ModelRenderer(this, 17, 47);
      this.ear1p2.field_78809_i = true;
      this.ear1p2.func_78793_a(0.0F, 7.0F, -6.0F);
      this.ear1p2.func_78790_a(-4.0F, -21.0F, -4.0F, 3, 2, 6, 0.0F);
      this.neck = new ModelRenderer(this, 0, 14);
      this.neck.func_78793_a(0.0F, 7.0F, -6.0F);
      this.neck.func_78790_a(-4.0F, -16.0F, -6.0F, 8, 18, 6, 0.0F);
      this.legfr = new ModelRenderer(this, 29, 29);
      this.legfr.func_78793_a(-3.5F, 10.0F, -5.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 14, 4, 0.0F);
      this.flapr = new ModelRenderer(this, 50, 32);
      this.flapr.func_78793_a(-6.0F, 6.5F, -7.0F);
      this.flapr.func_78790_a(-1.0F, -4.0F, 0.0F, 1, 8, 14, 0.0F);
      this.legbr = new ModelRenderer(this, 29, 29);
      this.legbr.func_78793_a(-3.5F, 10.0F, 6.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 14, 4, 0.0F);
      this.ear2 = new ModelRenderer(this, 0, 57);
      this.ear2.field_78809_i = true;
      this.ear2.func_78793_a(0.0F, 7.0F, -6.0F);
      this.ear2.func_78790_a(1.0F, -19.0F, -4.0F, 3, 3, 2, 0.0F);
      this.mouth2 = new ModelRenderer(this, 0, 49);
      this.mouth2.func_78793_a(0.0F, -10.0F, -5.0F);
      this.mouth2.func_78790_a(-1.5F, -2.0F, -4.8F, 3, 2, 4, 0.0F);
      this.body = new ModelRenderer(this, 29, 0);
      this.body.func_78793_a(0.0F, 5.0F, 2.0F);
      this.body.func_78790_a(-6.0F, -10.0F, -7.0F, 12, 18, 10, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.legbl = new ModelRenderer(this, 29, 29);
      this.legbl.field_78809_i = true;
      this.legbl.func_78793_a(3.5F, 10.0F, 6.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 14, 4, 0.0F);
      this.ear1 = new ModelRenderer(this, 0, 57);
      this.ear1.func_78793_a(0.0F, 7.0F, -6.0F);
      this.ear1.func_78790_a(-4.0F, -19.0F, -4.0F, 3, 3, 2, 0.0F);
      this.flapl = new ModelRenderer(this, 50, 32);
      this.flapl.field_78809_i = true;
      this.flapl.func_78793_a(6.0F, 6.5F, -7.0F);
      this.flapl.func_78790_a(0.0F, -4.0F, 0.0F, 1, 8, 14, 0.0F);
      this.nose = new ModelRenderer(this, 0, 0);
      this.nose.func_78793_a(0.0F, 7.0F, -6.0F);
      this.nose.func_78790_a(-2.0F, -14.0F, -10.0F, 4, 4, 9, 0.0F);
      this.nose.func_78792_a(this.mouth1);
      this.nose.func_78792_a(this.mouth2);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.neck2.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.ear2p2.func_78785_a(f5);
      this.ear1p2.func_78785_a(f5);
      this.neck.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.flapr.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.ear2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.ear1.func_78785_a(f5);
      this.flapl.func_78785_a(f5);
      this.nose.func_78785_a(f5);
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
      this.neck.field_78795_f = -((float)((-Math.PI / 10D) + (double)(MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F)));
      this.neck2.field_78795_f = this.neck.field_78795_f;
      this.nose.field_78795_f = this.neck.field_78795_f;
      this.ear1.field_78795_f = this.neck.field_78795_f;
      this.ear2.field_78795_f = this.neck.field_78795_f;
      this.ear1p2.field_78795_f = this.neck.field_78795_f;
      this.ear2p2.field_78795_f = this.neck.field_78795_f;
      this.mouth1.field_78795_f = -1.0F * ((-(float)Math.PI / 6F) + MathHelper.func_76134_b(ageInTicks * 0.5F) * 0.5F);
      this.mouth2.field_78795_f = this.mouth1.field_78795_f;
      this.flapl.field_78796_g = (float)((double)(0.5F * MathHelper.func_76134_b(ageInTicks * 0.1F)) + (Math.PI / 6D));
      this.flapr.field_78796_g = -this.flapl.field_78796_g;
   }
}
