package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantPiglin extends ModelBase {
   public ModelRenderer armr;
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer arml;
   public ModelRenderer legl;
   public ModelRenderer back2;
   public ModelRenderer back1;
   public ModelRenderer back3;
   public ModelRenderer armr2;
   public ModelRenderer legr2;
   public ModelRenderer earr;
   public ModelRenderer earl;
   public ModelRenderer nose;
   public ModelRenderer horn1;
   public ModelRenderer horn2;
   public ModelRenderer arml2;
   public ModelRenderer legl2;

   public ModelDeviantPiglin() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.nose = new ModelRenderer(this, 31, 1);
      this.nose.field_78809_i = true;
      this.nose.func_78793_a(-2.0F, -5.0F, -5.0F);
      this.nose.func_78790_a(0.0F, 0.0F, 0.0F, 4, 4, 1, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(1.9F, 12.0F, 0.1F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.back3 = new ModelRenderer(this, 0, 33);
      this.back3.func_78793_a(-2.5F, 6.5F, 0.0F);
      this.back3.func_78790_a(-1.0F, 0.0F, -3.0F, 2, 12, 6, 0.0F);
      this.setRotateAngle(this.back3, 0.87266463F, 0.0F, 0.0F);
      this.horn2 = new ModelRenderer(this, 2, 0);
      this.horn2.field_78809_i = true;
      this.horn2.func_78793_a(3.0F, -5.0F, -5.0F);
      this.horn2.func_78790_a(-1.0F, 2.0F, 0.0F, 1, 2, 1, 0.0F);
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-1.9F, 12.0F, 0.1F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.arml2 = new ModelRenderer(this, 50, 34);
      this.arml2.field_78809_i = true;
      this.arml2.func_78793_a(3.0F, -2.0F, -2.0F);
      this.arml2.func_78790_a(0.0F, 0.0F, 0.0F, 1, 12, 4, 0.0F);
      this.armr2 = new ModelRenderer(this, 50, 34);
      this.armr2.func_78793_a(-4.0F, -2.0F, -2.0F);
      this.armr2.func_78790_a(0.0F, 0.0F, 0.0F, 1, 12, 4, 0.0F);
      this.earr = new ModelRenderer(this, 39, 6);
      this.earr.func_78793_a(-5.0F, -7.0F, -2.0F);
      this.earr.func_78790_a(-1.0F, 0.0F, 0.0F, 1, 5, 4, 0.0F);
      this.arml = new ModelRenderer(this, 40, 16);
      this.arml.field_78809_i = true;
      this.arml.func_78793_a(5.0F, 2.0F, 0.0F);
      this.arml.func_78790_a(-1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.legr2 = new ModelRenderer(this, 24, 35);
      this.legr2.func_78793_a(-3.0F, 0.0F, -2.0F);
      this.legr2.func_78790_a(0.0F, 0.0F, 0.0F, 1, 12, 4, 0.0F);
      this.horn1 = new ModelRenderer(this, 2, 0);
      this.horn1.field_78809_i = true;
      this.horn1.func_78793_a(-2.0F, -5.0F, -5.0F);
      this.horn1.func_78790_a(-1.0F, 2.0F, 0.0F, 1, 2, 1, 0.0F);
      this.earl = new ModelRenderer(this, 39, 6);
      this.earl.field_78809_i = true;
      this.earl.func_78793_a(5.0F, -7.0F, -2.0F);
      this.earl.func_78790_a(0.0F, 0.0F, 0.0F, 1, 5, 4, 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F);
      this.back1 = new ModelRenderer(this, 0, 33);
      this.back1.func_78793_a(0.0F, 4.5F, 0.0F);
      this.back1.func_78790_a(-1.0F, 0.0F, -3.0F, 2, 12, 6, 0.0F);
      this.setRotateAngle(this.back1, 2.268928F, 0.0F, 0.0F);
      this.back2 = new ModelRenderer(this, 0, 33);
      this.back2.func_78793_a(2.5F, 6.5F, 0.0F);
      this.back2.func_78790_a(-1.0F, 0.0F, -3.0F, 2, 12, 6, 0.0F);
      this.setRotateAngle(this.back2, 0.87266463F, 0.0F, 0.0F);
      this.legl2 = new ModelRenderer(this, 24, 35);
      this.legl2.field_78809_i = true;
      this.legl2.func_78793_a(2.0F, 0.0F, -2.0F);
      this.legl2.func_78790_a(0.0F, 0.0F, 0.0F, 1, 12, 4, 0.0F);
      this.armr = new ModelRenderer(this, 40, 16);
      this.armr.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.armr.func_78790_a(-3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-5.0F, -8.0F, -4.0F, 10, 8, 8, 0.0F);
      this.head.func_78792_a(this.nose);
      this.head.func_78792_a(this.horn2);
      this.arml.func_78792_a(this.arml2);
      this.armr.func_78792_a(this.armr2);
      this.head.func_78792_a(this.earr);
      this.legr.func_78792_a(this.legr2);
      this.head.func_78792_a(this.horn1);
      this.head.func_78792_a(this.earl);
      this.legl.func_78792_a(this.legl2);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.legl.func_78785_a(f5);
      this.back3.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.back1.func_78785_a(f5);
      this.back2.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.head.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.armr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.arml.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.earl.field_78808_h = 0.2F * (float)((double)MathHelper.func_76134_b(ageInTicks * 0.1F) - (Math.PI / 3D));
      this.arml2.field_78808_h = 0.2F * (float)((double)MathHelper.func_76134_b((ageInTicks + 30.0F) * 0.1F) - (Math.PI / 3D));
      this.legl2.field_78808_h = 0.2F * (float)((double)MathHelper.func_76134_b((ageInTicks + 60.0F) * 0.1F) - (Math.PI / 3D));
      this.earr.field_78808_h = -this.earl.field_78808_h;
      this.armr2.field_78808_h = -this.arml2.field_78808_h;
      this.legr2.field_78808_h = -this.legl2.field_78808_h;
      this.back1.field_78795_f = (float)((double)(0.5F * MathHelper.func_76134_b(ageInTicks * 0.1F)) + (Math.PI / 2D));
      this.back2.field_78795_f = (float)((double)(0.5F * -MathHelper.func_76134_b(ageInTicks * 0.1F)) + (Math.PI / 2D));
      this.back3.field_78795_f = (float)((double)(0.5F * -MathHelper.func_76134_b(ageInTicks * 0.1F)) + (Math.PI / 2D));
   }
}
