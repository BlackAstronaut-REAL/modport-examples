package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDusker extends ModelBase {
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer legl;
   public ModelRenderer legr2;
   public ModelRenderer legl2;
   public ModelRenderer body2;
   public ModelRenderer body3;

   public ModelDusker() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-3.0F, 17.5F, -2.5F);
      this.legr.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legr, 0.0F, 0.0F, 0.9599311F);
      this.legr2 = new ModelRenderer(this, 0, 16);
      this.legr2.func_78793_a(-3.0F, 17.5F, 2.5F);
      this.legr2.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legr2, 0.0F, 0.0F, 0.9599311F);
      this.legl2 = new ModelRenderer(this, 0, 16);
      this.legl2.field_78809_i = true;
      this.legl2.func_78793_a(3.0F, 17.5F, 2.5F);
      this.legl2.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legl2, -0.0F, 0.0F, -0.9599311F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 16.0F, -2.0F);
      this.head.func_78790_a(-3.0F, -5.0F, -2.0F, 6, 5, 4, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(3.0F, 17.5F, -2.5F);
      this.legl.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.legl, -0.0F, 0.0F, -0.9599311F);
      this.body = new ModelRenderer(this, 9, 16);
      this.body.func_78793_a(0.0F, 16.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -5.0F, 8, 4, 10, 0.0F);
      this.body3 = new ModelRenderer(this, 36, 19);
      this.body3.func_78793_a(0.0F, 16.0F, -1.0F);
      this.body3.func_78790_a(-3.5F, -4.0F, 3.5F, 7, 4, 2, 0.0F);
      this.body2 = new ModelRenderer(this, 33, 0);
      this.body2.func_78793_a(0.0F, 16.0F, -1.0F);
      this.body2.func_78790_a(-3.5F, -5.5F, -1.5F, 7, 6, 5, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.legr.func_78785_a(f5);
      this.legr2.func_78785_a(f5);
      this.legl2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.body2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legr2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legl2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
   }
}
