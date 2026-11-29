package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantWitherSkeleton extends ModelBase {
   private final ModelRenderer waist;
   private final ModelRenderer Body;
   private final ModelRenderer head;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightArm;
   private final ModelRenderer LeftArm;
   private final ModelRenderer LeftArm2;
   private final ModelRenderer RightArm2;

   public ModelDeviantWitherSkeleton() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.waist = new ModelRenderer(this);
      this.waist.func_78793_a(0.0F, 12.0F, 0.0F);
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, -12.0F, 0.0F);
      this.waist.func_78792_a(this.Body);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 8, 16, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 32, 0, -6.0F, 0.0F, 2.0F, 12, 8, 4, 0.0F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 33, 12, 3.0F, -16.0F, -3.0F, 1, 8, 6, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 33, 12, -4.0F, -16.0F, -3.0F, 1, 8, 6, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-2.0F, 12.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 0, 16, -1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(2.0F, 12.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 0, 16, -1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F, true));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.RightArm, 0.0F, 0.0F, 0.4363F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 56, 12, -1.0F, -2.0F, -1.0F, 2, 12, 2, 0.0F, false));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 33, 12, -1.5F, 4.0F, -15.0F, 1, 6, 14, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.LeftArm, 0.0F, 0.0F, -0.4363F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 56, 12, -1.0F, -2.0F, -1.0F, 2, 12, 2, 0.0F, true));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 33, 12, 0.5F, 4.0F, -15.0F, 1, 6, 14, 0.0F, true));
      this.LeftArm2 = new ModelRenderer(this);
      this.LeftArm2.func_78793_a(7.0F, 2.0F, 4.0F);
      this.setRotationAngle(this.LeftArm2, 0.0F, 0.0F, -1.1345F);
      this.LeftArm2.field_78804_l.add(new ModelBox(this.LeftArm2, 56, 12, -1.0F, -2.0F, -1.0F, 2, 12, 2, 0.0F, true));
      this.LeftArm2.field_78804_l.add(new ModelBox(this.LeftArm2, 33, 12, 0.5F, 4.0F, -15.0F, 1, 6, 14, 0.0F, true));
      this.RightArm2 = new ModelRenderer(this);
      this.RightArm2.func_78793_a(-7.0F, 2.0F, 4.0F);
      this.setRotationAngle(this.RightArm2, 0.0F, 0.0F, 1.1345F);
      this.RightArm2.field_78804_l.add(new ModelBox(this.RightArm2, 56, 12, -1.0F, -2.0F, -1.0F, 2, 12, 2, 0.0F, false));
      this.RightArm2.field_78804_l.add(new ModelBox(this.RightArm2, 33, 12, -1.5F, 4.0F, -15.0F, 1, 6, 14, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.waist.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.LeftArm2.func_78785_a(f5);
      this.RightArm2.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.RightArm2.field_78795_f = MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.LeftArm2.field_78795_f = MathHelper.func_76126_a(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
   }
}
