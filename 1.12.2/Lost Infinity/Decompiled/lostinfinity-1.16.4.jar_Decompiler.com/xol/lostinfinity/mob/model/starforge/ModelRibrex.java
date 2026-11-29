package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelRibrex extends ModelBase {
   public ModelRenderer legr;
   public ModelRenderer body;
   public ModelRenderer legl;
   public ModelRenderer bodyrib3;
   public ModelRenderer bodyrib1;
   public ModelRenderer bodyrib2;
   public ModelRenderer rib2;
   public ModelRenderer rib3;
   public ModelRenderer rib1;
   public ModelRenderer rib1_1;
   public ModelRenderer rib2_1;
   public ModelRenderer rib3_1;
   public ModelRenderer ribarmR1;
   public ModelRenderer ribarmR2;
   public ModelRenderer ribarmR3;
   public ModelRenderer ribarmL1;
   public ModelRenderer ribarmL2;
   public ModelRenderer ribarmL3;

   public ModelRibrex() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.rib1 = new ModelRenderer(this, 35, 0);
      this.rib1.func_78793_a(-5.0F, 4.0F, 0.0F);
      this.rib1.func_78790_a(-3.0F, -2.0F, -2.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.rib1, -1.2217305F, 0.0F, 0.0F);
      this.legl = new ModelRenderer(this, 0, 0);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(2.5F, 12.0F, 4.0F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.legr = new ModelRenderer(this, 0, 0);
      this.legr.func_78793_a(-2.5F, 12.0F, 4.0F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.rib3_1 = new ModelRenderer(this, 35, 0);
      this.rib3_1.func_78793_a(9.0F, 11.5F, 3.0F);
      this.rib3_1.func_78790_a(-3.0F, -2.0F, -2.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.rib3_1, -1.2217305F, 0.0F, 0.0F);
      this.ribarmR3 = new ModelRenderer(this, 35, 10);
      this.ribarmR3.func_78793_a(-7.0F, 11.5F, -1.0F);
      this.ribarmR3.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.ribarmR3, -1.2217305F, 0.0F, 0.0F);
      this.ribarmR1 = new ModelRenderer(this, 35, 10);
      this.ribarmR1.func_78793_a(-7.0F, 4.0F, -4.5F);
      this.ribarmR1.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.ribarmR1, -1.2217305F, 0.0F, 0.0F);
      this.ribarmL1 = new ModelRenderer(this, 35, 10);
      this.ribarmL1.func_78793_a(7.0F, 4.0F, -4.5F);
      this.ribarmL1.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.ribarmL1, -1.2217305F, 0.0F, 0.0F);
      this.bodyrib2 = new ModelRenderer(this, 0, 18);
      this.bodyrib2.func_78793_a(0.0F, 6.5F, 2.0F);
      this.bodyrib2.func_78790_a(-6.0F, -1.5F, -1.5F, 12, 3, 3, 0.0F);
      this.setRotateAngle(this.bodyrib2, 0.34906584F, 0.0F, 0.0F);
      this.rib3 = new ModelRenderer(this, 35, 0);
      this.rib3.func_78793_a(-5.0F, 11.5F, 3.0F);
      this.rib3.func_78790_a(-3.0F, -2.0F, -2.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.rib3, -1.2217305F, 0.0F, 0.0F);
      this.bodyrib3 = new ModelRenderer(this, 0, 18);
      this.bodyrib3.func_78793_a(0.0F, 10.0F, 3.5F);
      this.bodyrib3.func_78790_a(-6.0F, -1.5F, -1.5F, 12, 3, 3, 0.0F);
      this.setRotateAngle(this.bodyrib3, 0.34906584F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 16, 0);
      this.body.func_78793_a(0.0F, 1.0F, 0.0F);
      this.body.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.setRotateAngle(this.body, 0.34906584F, 0.0F, 0.0F);
      this.rib2 = new ModelRenderer(this, 35, 0);
      this.rib2.func_78793_a(-5.0F, 7.5F, 1.5F);
      this.rib2.func_78790_a(-3.0F, -2.0F, -2.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.rib2, -1.2217305F, 0.0F, 0.0F);
      this.ribarmL2 = new ModelRenderer(this, 35, 10);
      this.ribarmL2.func_78793_a(7.0F, 7.5F, -3.0F);
      this.ribarmL2.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.ribarmL2, -1.2217305F, 0.0F, 0.0F);
      this.bodyrib1 = new ModelRenderer(this, 0, 18);
      this.bodyrib1.func_78793_a(0.0F, 2.8F, 0.5F);
      this.bodyrib1.func_78790_a(-6.0F, -1.5F, -1.5F, 12, 3, 3, 0.0F);
      this.setRotateAngle(this.bodyrib1, 0.34906584F, 0.0F, 0.0F);
      this.rib1_1 = new ModelRenderer(this, 35, 0);
      this.rib1_1.func_78793_a(9.0F, 4.0F, 0.0F);
      this.rib1_1.func_78790_a(-3.0F, -2.0F, -2.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.rib1_1, -1.2217305F, 0.0F, 0.0F);
      this.rib2_1 = new ModelRenderer(this, 35, 0);
      this.rib2_1.func_78793_a(9.0F, 7.5F, 1.5F);
      this.rib2_1.func_78790_a(-3.0F, -2.0F, -2.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.rib2_1, -1.2217305F, 0.0F, 0.0F);
      this.ribarmL3 = new ModelRenderer(this, 35, 10);
      this.ribarmL3.func_78793_a(7.0F, 11.5F, -1.0F);
      this.ribarmL3.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.ribarmL3, -1.2217305F, 0.0F, 0.0F);
      this.ribarmR2 = new ModelRenderer(this, 35, 10);
      this.ribarmR2.func_78793_a(-7.0F, 7.5F, -3.0F);
      this.ribarmR2.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.ribarmR2, -1.2217305F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.rib1.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.rib3_1.func_78785_a(f5);
      this.ribarmR3.func_78785_a(f5);
      this.ribarmR1.func_78785_a(f5);
      this.ribarmL1.func_78785_a(f5);
      this.bodyrib2.func_78785_a(f5);
      this.rib3.func_78785_a(f5);
      this.bodyrib3.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.rib2.func_78785_a(f5);
      this.ribarmL2.func_78785_a(f5);
      this.bodyrib1.func_78785_a(f5);
      this.rib1_1.func_78785_a(f5);
      this.rib2_1.func_78785_a(f5);
      this.ribarmL3.func_78785_a(f5);
      this.ribarmR2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.ribarmR3.field_78796_g = MathHelper.func_76134_b(ageInTicks * 0.2F) * 0.5F - 0.4F;
      this.ribarmR2.field_78796_g = MathHelper.func_76134_b((ageInTicks + 5.0F) * 0.2F) * 0.5F - 0.4F;
      this.ribarmR1.field_78796_g = MathHelper.func_76134_b((ageInTicks + 2.5F) * 0.2F) * 0.5F - 0.4F;
      this.ribarmL1.field_78796_g = -this.ribarmR3.field_78796_g;
      this.ribarmL2.field_78796_g = -this.ribarmR2.field_78796_g;
      this.ribarmL3.field_78796_g = -this.ribarmR1.field_78796_g;
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
   }
}
