package xol.lostinfinity.mob.model.sea;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGlowfish extends ModelBase {
   private final ModelRenderer BodyFront;
   private final ModelRenderer BodyMiddle;
   private final ModelRenderer FinLeft;
   private final ModelRenderer FinRight;
   private final ModelRenderer BodyEnd;
   private final ModelRenderer TailfinLeft;
   private final ModelRenderer TailfinRight;
   private final ModelRenderer BodyEnd2;
   private final ModelRenderer TailfinLeft2;
   private final ModelRenderer TailfinRight2;

   public ModelGlowfish() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.BodyFront = new ModelRenderer(this);
      this.BodyFront.func_78793_a(0.0F, 17.0F, 0.0F);
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 0, 0, -2.0F, -5.0F, 2.0F, 4, 10, 2, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 33, 1, -1.0F, -10.0F, 2.0F, 2, 5, 2, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 42, 1, -1.0F, -12.0F, -1.0F, 2, 2, 5, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 59, 1, -1.0F, 10.0F, -1.0F, 2, 2, 5, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 33, 14, -1.0F, 5.0F, 2.0F, 2, 5, 2, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 0, 13, -2.0F, -5.0F, -10.0F, 4, 10, 2, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 14, 0, -2.0F, -7.0F, -8.0F, 4, 2, 10, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 14, 13, -2.0F, 5.0F, -8.0F, 4, 2, 10, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 0, 26, -0.5F, -4.5F, -7.5F, 1, 9, 9, 0.0F, false));
      this.BodyMiddle = new ModelRenderer(this);
      this.BodyMiddle.func_78793_a(0.0F, -1.0F, 4.0F);
      this.BodyFront.func_78792_a(this.BodyMiddle);
      this.BodyMiddle.field_78804_l.add(new ModelBox(this.BodyMiddle, 74, 29, -2.0F, -5.0F, 0.0F, 4, 12, 23, 0.0F, false));
      this.BodyMiddle.field_78804_l.add(new ModelBox(this.BodyMiddle, 28, 13, -1.0F, -10.0F, 1.0F, 1, 5, 21, 0.0F, false));
      this.FinLeft = new ModelRenderer(this);
      this.FinLeft.func_78793_a(2.0F, 0.5F, 8.0F);
      this.BodyMiddle.func_78792_a(this.FinLeft);
      this.FinLeft.field_78804_l.add(new ModelBox(this.FinLeft, 15, 41, 0.0F, -0.5F, -6.0F, 14, 1, 12, 0.0F, false));
      this.FinRight = new ModelRenderer(this);
      this.FinRight.func_78793_a(-2.0F, 0.5F, 8.0F);
      this.BodyMiddle.func_78792_a(this.FinRight);
      this.FinRight.field_78804_l.add(new ModelBox(this.FinRight, 15, 41, -14.0F, -0.5F, -6.0F, 14, 1, 12, 0.0F, true));
      this.BodyEnd = new ModelRenderer(this);
      this.BodyEnd.func_78793_a(0.0F, -2.0F, 23.0F);
      this.BodyMiddle.func_78792_a(this.BodyEnd);
      this.BodyEnd.field_78804_l.add(new ModelBox(this.BodyEnd, 57, 25, -1.5F, -2.0F, 0.0F, 3, 4, 16, 0.0F, false));
      this.TailfinLeft = new ModelRenderer(this);
      this.TailfinLeft.func_78793_a(1.0F, -0.5F, 8.0F);
      this.BodyEnd.func_78792_a(this.TailfinLeft);
      this.TailfinLeft.field_78804_l.add(new ModelBox(this.TailfinLeft, 36, 55, 0.0F, -0.5F, -4.0F, 10, 1, 8, 0.0F, false));
      this.TailfinRight = new ModelRenderer(this);
      this.TailfinRight.func_78793_a(-1.0F, -0.5F, 8.0F);
      this.BodyEnd.func_78792_a(this.TailfinRight);
      this.TailfinRight.field_78804_l.add(new ModelBox(this.TailfinRight, 36, 55, -10.0F, -0.5F, -4.0F, 10, 1, 8, 0.0F, true));
      this.BodyEnd2 = new ModelRenderer(this);
      this.BodyEnd2.func_78793_a(0.0F, 4.0F, 23.0F);
      this.BodyMiddle.func_78792_a(this.BodyEnd2);
      this.BodyEnd2.field_78804_l.add(new ModelBox(this.BodyEnd2, 87, 4, -1.5F, -2.0F, 0.0F, 3, 4, 16, 0.0F, false));
      this.TailfinLeft2 = new ModelRenderer(this);
      this.TailfinLeft2.func_78793_a(1.0F, -0.5F, 8.0F);
      this.BodyEnd2.func_78792_a(this.TailfinLeft2);
      this.TailfinLeft2.field_78804_l.add(new ModelBox(this.TailfinLeft2, 36, 55, 0.0F, -0.5F, -4.0F, 10, 1, 8, 0.0F, false));
      this.TailfinRight2 = new ModelRenderer(this);
      this.TailfinRight2.func_78793_a(-1.0F, -0.5F, 8.0F);
      this.BodyEnd2.func_78792_a(this.TailfinRight2);
      this.TailfinRight2.field_78804_l.add(new ModelBox(this.TailfinRight2, 36, 55, -10.0F, -0.5F, -4.0F, 10, 1, 8, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.BodyFront.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float tailSpeed = 0.15F;
      float tailRange = 0.5F;
      float frontFinSpeed = 0.15F;
      float frontFinRange = 0.4F;
      float rearFinSpeed = 0.65F;
      float rearFinRange = 0.3F;
      int ageOffset = 4;
      this.BodyEnd.field_78796_g = MathHelper.func_76134_b(ageInTicks * tailSpeed) * tailRange;
      this.BodyEnd2.field_78796_g = MathHelper.func_76134_b(ageInTicks * tailSpeed) * tailRange;
      this.BodyMiddle.field_78796_g = -MathHelper.func_76126_a(ageInTicks * tailSpeed) * tailRange;
      this.FinLeft.field_78808_h = MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * frontFinSpeed) * frontFinRange;
      this.FinRight.field_78808_h = -MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * frontFinSpeed) * frontFinRange;
      this.TailfinLeft.field_78808_h = MathHelper.func_76126_a(ageInTicks * rearFinSpeed) * rearFinRange;
      this.TailfinRight.field_78808_h = -MathHelper.func_76126_a(ageInTicks * rearFinSpeed) * rearFinRange;
      this.TailfinLeft2.field_78808_h = MathHelper.func_76134_b(ageInTicks * rearFinSpeed) * rearFinRange;
      this.TailfinRight2.field_78808_h = -MathHelper.func_76134_b(ageInTicks * rearFinSpeed) * rearFinRange;
   }
}
