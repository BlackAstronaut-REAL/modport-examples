package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelFeralMerchant extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer head;
   private final ModelRenderer lower_mouth;
   private final ModelRenderer upper_mouth;
   private final ModelRenderer RightArm;
   private final ModelRenderer arms_r1;
   private final ModelRenderer LeftArm;
   private final ModelRenderer arms_r2;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;

   public ModelFeralMerchant() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 24.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 16, 20, -4.0F, -24.0F, -3.0F, 8, 12, 6, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 38, -4.0F, -24.0F, -3.0F, 8, 18, 6, 0.5F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, -24.0F, 0.0F);
      this.body.func_78792_a(this.head);
      this.head.field_78804_l.add(new ModelBox(this.head, 30, 8, -1.0F, -16.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 24, 1, -1.5F, -19.0F, -1.5F, 3, 3, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 37, 1, -1.5F, -15.0F, -1.5F, 3, 1, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 37, 1, -1.5F, -13.0F, -1.5F, 3, 1, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 39, 6, -4.0F, -10.0F, 0.0F, 8, 10, 4, 0.0F, false));
      this.lower_mouth = new ModelRenderer(this);
      this.lower_mouth.func_78793_a(0.0F, -3.0F, -1.0F);
      this.head.func_78792_a(this.lower_mouth);
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, -4.0F, -1.0F, -3.0F, 8, 4, 4, -0.1F, false));
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, 2.0F, -2.0F, -2.7F, 1, 2, 1, -0.1F, false));
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, 1.0F, -2.0F, -2.7F, 1, 2, 1, -0.1F, false));
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, -3.0F, -2.0F, -2.7F, 1, 2, 1, -0.1F, false));
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, -2.0F, -2.0F, -2.7F, 1, 2, 1, -0.1F, false));
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, -1.0F, -2.0F, -2.7F, 1, 2, 1, -0.1F, false));
      this.lower_mouth.field_78804_l.add(new ModelBox(this.lower_mouth, 0, 11, 0.0F, -2.0F, -2.7F, 1, 2, 1, -0.1F, false));
      this.upper_mouth = new ModelRenderer(this);
      this.upper_mouth.func_78793_a(0.0F, -5.0F, 0.0F);
      this.head.func_78792_a(this.upper_mouth);
      this.upper_mouth.field_78804_l.add(new ModelBox(this.upper_mouth, 0, 0, -4.0F, -5.0F, -4.0F, 8, 6, 4, -0.05F, false));
      this.upper_mouth.field_78804_l.add(new ModelBox(this.upper_mouth, 0, 0, 2.5F, 0.0F, -3.7F, 1, 2, 1, -0.05F, false));
      this.upper_mouth.field_78804_l.add(new ModelBox(this.upper_mouth, 0, 0, -3.5F, 0.0F, -3.7F, 1, 2, 1, -0.05F, false));
      this.upper_mouth.field_78804_l.add(new ModelBox(this.upper_mouth, 0, 0, -1.5F, 0.0F, -3.7F, 1, 2, 1, -0.05F, false));
      this.upper_mouth.field_78804_l.add(new ModelBox(this.upper_mouth, 0, 0, 0.5F, 0.0F, -3.7F, 1, 2, 1, -0.05F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-4.0F, -23.0F, 0.0F);
      this.body.func_78792_a(this.RightArm);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 44, 22, -4.0F, -1.0F, -2.0F, 4, 8, 4, 0.0F, false));
      this.arms_r1 = new ModelRenderer(this);
      this.arms_r1.func_78793_a(-1.0F, 1.0F, 0.0F);
      this.RightArm.func_78792_a(this.arms_r1);
      this.setRotationAngle(this.arms_r1, 0.1745F, 0.0F, 0.0F);
      this.arms_r1.field_78804_l.add(new ModelBox(this.arms_r1, 45, 47, -2.5F, 13.0F, -2.5F, 3, 6, 3, 0.0F, false));
      this.arms_r1.field_78804_l.add(new ModelBox(this.arms_r1, 45, 35, -2.5F, 5.0F, -2.5F, 3, 8, 3, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(4.0F, -23.0F, 0.0F);
      this.body.func_78792_a(this.LeftArm);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 44, 22, 0.0F, -1.0F, -2.0F, 4, 8, 4, 0.0F, true));
      this.arms_r2 = new ModelRenderer(this);
      this.arms_r2.func_78793_a(1.0F, 1.0F, 0.0F);
      this.LeftArm.func_78792_a(this.arms_r2);
      this.setRotationAngle(this.arms_r2, 0.1745F, 0.0F, 0.0F);
      this.arms_r2.field_78804_l.add(new ModelBox(this.arms_r2, 45, 47, -0.5F, 13.0F, -2.5F, 3, 6, 3, 0.0F, true));
      this.arms_r2.field_78804_l.add(new ModelBox(this.arms_r2, 45, 35, -0.5F, 5.0F, -2.5F, 3, 8, 3, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-2.0F, -12.0F, 0.0F);
      this.body.func_78792_a(this.RightLeg);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 0, 22, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(2.0F, -12.0F, 0.0F);
      this.body.func_78792_a(this.LeftLeg);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 0, 22, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.lower_mouth.field_78795_f = 0.35F - 0.35F * MathHelper.func_76126_a(ageInTicks * 0.3F);
      this.upper_mouth.field_78795_f = -this.lower_mouth.field_78795_f * 0.5F;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
   }
}
