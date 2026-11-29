package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelKalikos extends ModelBase {
   private final ModelRenderer bipedHead;
   private final ModelRenderer HatLayer_r1;
   private final ModelRenderer HatLayer_r2;
   private final ModelRenderer bipedBody;
   private final ModelRenderer BodyLayer_r1;
   private final ModelRenderer MouthTentacle1;
   private final ModelRenderer MouthTentacle4;
   private final ModelRenderer MouthTentacle2;
   private final ModelRenderer MouthTentacle3;
   private final ModelRenderer bipedLeftArm;
   private final ModelRenderer lefttentacle1;
   private final ModelRenderer lefttentacle2;
   private final ModelRenderer bipedRightArm;
   private final ModelRenderer righttentacle1;
   private final ModelRenderer righttentacle2;
   private final ModelRenderer bipedLeftLeg;
   private final ModelRenderer bipedRightLeg;

   public ModelKalikos() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.bipedHead = new ModelRenderer(this);
      this.bipedHead.func_78793_a(0.0F, 0.0F, 0.0F);
      this.HatLayer_r1 = new ModelRenderer(this);
      this.HatLayer_r1.func_78793_a(-1.0F, -7.0F, 3.0F);
      this.bipedHead.func_78792_a(this.HatLayer_r1);
      this.setRotationAngle(this.HatLayer_r1, 0.0F, 0.2618F, 0.0F);
      this.HatLayer_r1.field_78804_l.add(new ModelBox(this.HatLayer_r1, 0, 0, -3.0F, -4.0F, -14.0F, 4, 8, 14, 0.0F, true));
      this.HatLayer_r1.field_78804_l.add(new ModelBox(this.HatLayer_r1, 15, 49, -11.0F, 2.0F, -14.0F, 8, 1, 14, 0.0F, true));
      this.HatLayer_r1.field_78804_l.add(new ModelBox(this.HatLayer_r1, 12, 33, -8.0F, -2.0F, -14.0F, 5, 1, 14, 0.0F, true));
      this.HatLayer_r2 = new ModelRenderer(this);
      this.HatLayer_r2.func_78793_a(1.0F, -7.0F, 3.0F);
      this.bipedHead.func_78792_a(this.HatLayer_r2);
      this.setRotationAngle(this.HatLayer_r2, 0.0F, -0.2618F, 0.0F);
      this.HatLayer_r2.field_78804_l.add(new ModelBox(this.HatLayer_r2, 12, 33, 3.0F, -2.0F, -14.0F, 5, 1, 14, 0.0F, false));
      this.HatLayer_r2.field_78804_l.add(new ModelBox(this.HatLayer_r2, 15, 49, 3.0F, 2.0F, -14.0F, 8, 1, 14, 0.0F, false));
      this.HatLayer_r2.field_78804_l.add(new ModelBox(this.HatLayer_r2, 0, 0, -1.0F, -4.0F, -14.0F, 4, 8, 14, 0.0F, false));
      this.bipedBody = new ModelRenderer(this);
      this.bipedBody.func_78793_a(0.0F, 0.0F, 0.0F);
      this.bipedBody.field_78804_l.add(new ModelBox(this.bipedBody, 40, 15, -4.0F, 1.0F, -1.0F, 8, 10, 4, 0.0F, false));
      this.bipedBody.field_78804_l.add(new ModelBox(this.bipedBody, 40, 0, -4.0F, -12.0F, 2.0F, 8, 10, 4, 0.0F, false));
      this.BodyLayer_r1 = new ModelRenderer(this);
      this.BodyLayer_r1.func_78793_a(2.0F, 0.0F, 3.0F);
      this.bipedBody.func_78792_a(this.BodyLayer_r1);
      this.setRotationAngle(this.BodyLayer_r1, -0.2182F, 0.0F, 0.0F);
      this.BodyLayer_r1.field_78804_l.add(new ModelBox(this.BodyLayer_r1, 30, 0, -5.0F, -3.0F, 0.0F, 2, 11, 2, 0.0F, false));
      this.BodyLayer_r1.field_78804_l.add(new ModelBox(this.BodyLayer_r1, 46, 40, -5.0F, -3.0F, 2.0F, 1, 14, 8, 0.0F, true));
      this.BodyLayer_r1.field_78804_l.add(new ModelBox(this.BodyLayer_r1, 46, 40, 0.0F, -3.0F, 2.0F, 1, 14, 8, 0.0F, false));
      this.BodyLayer_r1.field_78804_l.add(new ModelBox(this.BodyLayer_r1, 30, 0, -1.0F, -3.0F, 0.0F, 2, 11, 2, 0.0F, false));
      this.MouthTentacle1 = new ModelRenderer(this);
      this.MouthTentacle1.func_78793_a(1.0F, -7.0F, 0.0F);
      this.bipedBody.func_78792_a(this.MouthTentacle1);
      this.MouthTentacle1.field_78804_l.add(new ModelBox(this.MouthTentacle1, 22, 16, -1.0F, 0.0F, -11.0F, 2, 2, 14, -0.5F, false));
      this.MouthTentacle4 = new ModelRenderer(this);
      this.MouthTentacle4.func_78793_a(1.0F, -11.0F, 0.0F);
      this.bipedBody.func_78792_a(this.MouthTentacle4);
      this.MouthTentacle4.field_78804_l.add(new ModelBox(this.MouthTentacle4, 22, 16, -1.0F, 0.0F, -11.0F, 2, 2, 14, -0.5F, false));
      this.MouthTentacle2 = new ModelRenderer(this);
      this.MouthTentacle2.func_78793_a(-1.0F, -5.0F, 0.0F);
      this.bipedBody.func_78792_a(this.MouthTentacle2);
      this.MouthTentacle2.field_78804_l.add(new ModelBox(this.MouthTentacle2, 22, 16, -1.0F, 0.0F, -11.0F, 2, 2, 14, -0.5F, false));
      this.MouthTentacle3 = new ModelRenderer(this);
      this.MouthTentacle3.func_78793_a(-1.0F, -9.0F, 0.0F);
      this.bipedBody.func_78792_a(this.MouthTentacle3);
      this.MouthTentacle3.field_78804_l.add(new ModelBox(this.MouthTentacle3, 22, 16, -1.0F, 0.0F, -11.0F, 2, 2, 14, -0.5F, false));
      this.bipedLeftArm = new ModelRenderer(this);
      this.bipedLeftArm.func_78793_a(4.0F, 3.0F, 0.0F);
      this.bipedLeftArm.field_78804_l.add(new ModelBox(this.bipedLeftArm, 1, 32, 0.0F, -4.0F, -3.0F, 6, 8, 6, 0.0F, true));
      this.lefttentacle1 = new ModelRenderer(this);
      this.lefttentacle1.func_78793_a(4.0F, 3.0F, -1.0F);
      this.bipedLeftArm.func_78792_a(this.lefttentacle1);
      this.lefttentacle1.field_78804_l.add(new ModelBox(this.lefttentacle1, 9, 49, -1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F, true));
      this.lefttentacle2 = new ModelRenderer(this);
      this.lefttentacle2.func_78793_a(2.0F, 3.0F, 1.0F);
      this.bipedLeftArm.func_78792_a(this.lefttentacle2);
      this.lefttentacle2.field_78804_l.add(new ModelBox(this.lefttentacle2, 9, 49, -1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F, true));
      this.bipedRightArm = new ModelRenderer(this);
      this.bipedRightArm.func_78793_a(-4.0F, 3.0F, 0.0F);
      this.bipedRightArm.field_78804_l.add(new ModelBox(this.bipedRightArm, 1, 32, -6.0F, -4.0F, -3.0F, 6, 8, 6, 0.0F, false));
      this.righttentacle1 = new ModelRenderer(this);
      this.righttentacle1.func_78793_a(-4.0F, 3.0F, -1.0F);
      this.bipedRightArm.func_78792_a(this.righttentacle1);
      this.righttentacle1.field_78804_l.add(new ModelBox(this.righttentacle1, 9, 49, -1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F, false));
      this.righttentacle2 = new ModelRenderer(this);
      this.righttentacle2.func_78793_a(-2.0F, 3.0F, 1.0F);
      this.bipedRightArm.func_78792_a(this.righttentacle2);
      this.righttentacle2.field_78804_l.add(new ModelBox(this.righttentacle2, 9, 49, -1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F, false));
      this.bipedLeftLeg = new ModelRenderer(this);
      this.bipedLeftLeg.func_78793_a(1.9F, 11.0F, 1.0F);
      this.bipedLeftLeg.field_78804_l.add(new ModelBox(this.bipedLeftLeg, 37, 34, -2.0F, 3.0F, -2.0F, 4, 8, 4, 0.0F, true));
      this.bipedLeftLeg.field_78804_l.add(new ModelBox(this.bipedLeftLeg, 0, 49, -1.0F, 0.0F, -1.0F, 2, 13, 2, 0.0F, true));
      this.bipedRightLeg = new ModelRenderer(this);
      this.bipedRightLeg.func_78793_a(-1.9F, 11.0F, 1.0F);
      this.bipedRightLeg.field_78804_l.add(new ModelBox(this.bipedRightLeg, 37, 34, -2.0F, 3.0F, -2.0F, 4, 8, 4, 0.0F, false));
      this.bipedRightLeg.field_78804_l.add(new ModelBox(this.bipedRightLeg, 0, 49, -1.0F, 0.0F, -1.0F, 2, 13, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.bipedHead.func_78785_a(f5);
      this.bipedBody.func_78785_a(f5);
      this.bipedLeftArm.func_78785_a(f5);
      this.bipedRightArm.func_78785_a(f5);
      this.bipedLeftLeg.func_78785_a(f5);
      this.bipedRightLeg.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.bipedRightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.bipedLeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.bipedRightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.bipedLeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.MouthTentacle1.field_78795_f = 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.MouthTentacle2.field_78795_f = -0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.MouthTentacle3.field_78795_f = 0.1F * MathHelper.func_76134_b(ageInTicks * 0.1F);
      this.MouthTentacle4.field_78795_f = -0.1F * MathHelper.func_76134_b(ageInTicks * 0.1F);
      this.MouthTentacle4.field_78796_g = 0.05F * MathHelper.func_76126_a(ageInTicks * 0.075F);
      this.MouthTentacle3.field_78796_g = -0.05F * MathHelper.func_76126_a(ageInTicks * 0.075F);
      this.MouthTentacle2.field_78796_g = 0.05F * MathHelper.func_76134_b(ageInTicks * 0.075F);
      this.MouthTentacle1.field_78796_g = -0.05F * MathHelper.func_76134_b(ageInTicks * 0.075F);
      this.lefttentacle1.field_78796_g = 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.lefttentacle1.field_78808_h = 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.lefttentacle2.field_78796_g = -0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.lefttentacle2.field_78808_h = -0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.righttentacle1.field_78796_g = this.lefttentacle1.field_78796_g;
      this.righttentacle1.field_78808_h = this.lefttentacle1.field_78808_h;
      this.righttentacle2.field_78796_g = this.lefttentacle2.field_78796_g;
      this.righttentacle2.field_78808_h = this.lefttentacle2.field_78808_h;
   }
}
