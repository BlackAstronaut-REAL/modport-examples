package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelBarul extends ModelBase {
   private final ModelRenderer Head;
   private final ModelRenderer Body;
   private final ModelRenderer LeftArm;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightLeg;
   private final ModelRenderer RightArm;
   private final ModelRenderer Tail;
   private final ModelRenderer Body_r1;
   private final ModelRenderer Body_r2;
   private final ModelRenderer Tail2;
   private final ModelRenderer Body_r3;
   private final ModelRenderer Body_r4;
   private final ModelRenderer Tail3;
   private final ModelRenderer Body_r5;
   private final ModelRenderer Body_r6;

   public ModelBarul() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, -7.0F, 0.0F);
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 0, -4.0F, -12.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.Head.field_78804_l.add(new ModelBox(this.Head, 32, 0, -4.0F, -12.0F, -4.0F, 8, 8, 8, 0.2F, false));
      this.Head.field_78804_l.add(new ModelBox(this.Head, 39, 17, -1.0F, -16.0F, -4.0F, 2, 4, 8, 0.1F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 2.5F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 16, -6.0F, -13.5F, -3.0F, 12, 10, 6, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 33, -5.0F, -4.5F, -3.0F, 10, 10, 6, -0.2F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 34, 33, -5.0F, -4.5F, -3.0F, 10, 10, 6, -0.1F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(8.0F, -10.0F, 0.0F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 67, 0, -2.0F, 0.0F, -2.5F, 5, 12, 5, 0.1F, true));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 89, 3, -1.5F, 11.0F, -2.0F, 4, 10, 4, 0.0F, true));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(2.9F, 6.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 68, 18, -2.0F, 0.0F, -2.5F, 5, 18, 5, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 93, 25, -1.0F, 14.0F, -3.5F, 3, 3, 1, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 93, 25, -1.0F, 9.0F, -3.5F, 3, 3, 1, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 93, 25, -1.0F, 4.0F, -3.5F, 3, 3, 1, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 95, 22, 0.0F, 5.0F, -4.5F, 1, 1, 1, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 95, 22, 0.0F, 10.0F, -4.5F, 1, 1, 1, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 95, 22, 0.0F, 15.0F, -4.5F, 1, 1, 1, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-2.9F, 6.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 68, 18, -3.0F, 0.0F, -2.5F, 5, 18, 5, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 93, 25, -2.0F, 14.0F, -3.5F, 3, 3, 1, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 93, 25, -2.0F, 9.0F, -3.5F, 3, 3, 1, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 93, 25, -2.0F, 4.0F, -3.5F, 3, 3, 1, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 95, 22, -1.0F, 5.0F, -4.5F, 1, 1, 1, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 95, 22, -1.0F, 10.0F, -4.5F, 1, 1, 1, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 95, 22, -1.0F, 15.0F, -4.5F, 1, 1, 1, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-8.0F, -10.0F, 0.0F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 67, 0, -3.0F, 0.0F, -2.5F, 5, 12, 5, 0.1F, false));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 89, 3, -2.5F, 11.0F, -2.0F, 4, 10, 4, 0.0F, false));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 93, 5, -1.5F, 18.0F, -16.0F, 2, 2, 14, 0.0F, false));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 95, 22, -4.5F, 15.0F, -24.0F, 8, 8, 8, 0.0F, false));
      this.Tail = new ModelRenderer(this);
      this.Tail.func_78793_a(0.0F, 7.0F, 2.0F);
      this.setRotationAngle(this.Tail, -0.5236F, 0.0F, 0.0F);
      this.Tail.field_78804_l.add(new ModelBox(this.Tail, 67, 42, -2.0F, -12.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(0.0F, -18.0F, 0.0F);
      this.Tail.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.4363F, 0.0F, 0.0F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 105, 42, -2.0F, -16.0F, -3.0F, 4, 12, 4, -0.3F, false));
      this.Body_r2 = new ModelRenderer(this);
      this.Body_r2.func_78793_a(0.0F, -18.0F, 0.0F);
      this.Tail.func_78792_a(this.Body_r2);
      this.setRotationAngle(this.Body_r2, 0.2618F, 0.0F, 0.0F);
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 86, 42, -2.0F, -5.0F, -4.0F, 4, 12, 4, -0.2F, false));
      this.Tail2 = new ModelRenderer(this);
      this.Tail2.func_78793_a(-3.0F, 7.0F, 2.0F);
      this.setRotationAngle(this.Tail2, -0.5236F, 0.0F, -0.5236F);
      this.Tail2.field_78804_l.add(new ModelBox(this.Tail2, 67, 42, -2.0F, -12.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.Body_r3 = new ModelRenderer(this);
      this.Body_r3.func_78793_a(0.0F, -18.0F, 0.0F);
      this.Tail2.func_78792_a(this.Body_r3);
      this.setRotationAngle(this.Body_r3, 0.4363F, 0.0F, 0.0F);
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 105, 42, -2.0F, -16.0F, -3.0F, 4, 12, 4, -0.3F, false));
      this.Body_r4 = new ModelRenderer(this);
      this.Body_r4.func_78793_a(0.0F, -18.0F, 0.0F);
      this.Tail2.func_78792_a(this.Body_r4);
      this.setRotationAngle(this.Body_r4, 0.2618F, 0.0F, 0.0F);
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 86, 42, -2.0F, -5.0F, -4.0F, 4, 12, 4, -0.2F, false));
      this.Tail3 = new ModelRenderer(this);
      this.Tail3.func_78793_a(3.0F, 7.0F, 2.0F);
      this.setRotationAngle(this.Tail3, -0.5236F, 0.0F, 0.5236F);
      this.Tail3.field_78804_l.add(new ModelBox(this.Tail3, 67, 42, -2.0F, -12.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.Body_r5 = new ModelRenderer(this);
      this.Body_r5.func_78793_a(0.0F, -18.0F, 0.0F);
      this.Tail3.func_78792_a(this.Body_r5);
      this.setRotationAngle(this.Body_r5, 0.4363F, 0.0F, 0.0F);
      this.Body_r5.field_78804_l.add(new ModelBox(this.Body_r5, 105, 42, -2.0F, -16.0F, -3.0F, 4, 12, 4, -0.3F, true));
      this.Body_r6 = new ModelRenderer(this);
      this.Body_r6.func_78793_a(0.0F, -18.0F, 0.0F);
      this.Tail3.func_78792_a(this.Body_r6);
      this.setRotationAngle(this.Body_r6, 0.2618F, 0.0F, 0.0F);
      this.Body_r6.field_78804_l.add(new ModelBox(this.Body_r6, 86, 42, -2.0F, -5.0F, -4.0F, 4, 12, 4, -0.2F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Head.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      this.Tail.func_78785_a(f5);
      this.Tail2.func_78785_a(f5);
      this.Tail3.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.Head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * limbSwingAmount * 0.5F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.Tail.field_78795_f = -0.55F + 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail2.field_78795_f = -0.55F - 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail3.field_78795_f = -0.55F + 0.1F * MathHelper.func_76134_b(ageInTicks * 0.1F);
   }
}
