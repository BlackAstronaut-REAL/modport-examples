package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelPickleMan extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Body_r1;
   private final ModelRenderer LeftArm;
   private final ModelRenderer LeftArm_r1;
   private final ModelRenderer LeftArm_r2;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightLeg;
   private final ModelRenderer RightArm;
   private final ModelRenderer LeftArm_r3;
   private final ModelRenderer LeftArm_r4;

   public ModelPickleMan() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, -1.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -4.0F, -13.0F, -3.0F, 8, 12, 8, -0.1F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 36, 0, -3.5F, -14.0F, -2.5F, 7, 2, 7, -0.1F, false));
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(0.0F, 3.0F, 0.0F);
      this.Body.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, -0.1745F, 0.0F, 0.0F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 36, 9, -3.5F, 9.0F, -3.5F, 7, 1, 7, 0.0F, false));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 45, -4.0F, -4.0F, -3.9F, 8, 10, 7, 1.0F, false));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 21, -4.0F, -5.0F, -4.0F, 8, 14, 8, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, -3.0F, 0.0F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 46, 25, -2.0F, -2.0F, -2.5F, 4, 3, 5, 0.0F, true));
      this.LeftArm_r1 = new ModelRenderer(this);
      this.LeftArm_r1.func_78793_a(0.5F, 4.0F, 0.0F);
      this.LeftArm.func_78792_a(this.LeftArm_r1);
      this.setRotationAngle(this.LeftArm_r1, -0.4363F, 0.0F, -0.7854F);
      this.LeftArm_r1.field_78804_l.add(new ModelBox(this.LeftArm_r1, 32, 52, 0.0F, 6.0F, 1.5F, 3, 9, 3, -0.3F, true));
      this.LeftArm_r2 = new ModelRenderer(this);
      this.LeftArm_r2.func_78793_a(0.5F, 4.0F, 0.0F);
      this.LeftArm.func_78792_a(this.LeftArm_r2);
      this.setRotationAngle(this.LeftArm_r2, 0.0F, 0.0F, -0.7854F);
      this.LeftArm_r2.field_78804_l.add(new ModelBox(this.LeftArm_r2, 52, 33, 0.0F, -4.0F, -1.5F, 3, 12, 3, 0.0F, true));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(2.9F, 9.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 24, 0, -1.0F, -1.0F, -1.5F, 3, 5, 3, 0.2F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 32, 17, -1.0F, 4.0F, -1.5F, 3, 11, 3, -0.2F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 44, 17, -1.0F, 14.0F, -6.5F, 3, 1, 7, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-2.9F, 9.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 42, 46, -2.0F, -1.0F, -1.5F, 3, 5, 3, 0.2F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 52, 33, -2.0F, 4.0F, -1.5F, 3, 11, 3, -0.2F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 44, 17, -2.0F, 14.0F, -6.5F, 3, 1, 7, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, -3.0F, 0.0F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 46, 56, -2.0F, -2.0F, -2.5F, 4, 3, 5, 0.0F, false));
      this.LeftArm_r3 = new ModelRenderer(this);
      this.LeftArm_r3.func_78793_a(-0.5F, 4.0F, 0.0F);
      this.RightArm.func_78792_a(this.LeftArm_r3);
      this.setRotationAngle(this.LeftArm_r3, -0.4363F, 0.0F, 0.7854F);
      this.LeftArm_r3.field_78804_l.add(new ModelBox(this.LeftArm_r3, 32, 52, -3.0F, 6.0F, 1.5F, 3, 9, 3, -0.3F, false));
      this.LeftArm_r4 = new ModelRenderer(this);
      this.LeftArm_r4.func_78793_a(-0.5F, 4.0F, 0.0F);
      this.RightArm.func_78792_a(this.LeftArm_r4);
      this.setRotationAngle(this.LeftArm_r4, 0.0F, 0.0F, 0.7854F);
      this.LeftArm_r4.field_78804_l.add(new ModelBox(this.LeftArm_r4, 32, 31, -3.0F, -4.0F, -1.5F, 3, 12, 3, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
   }
}
