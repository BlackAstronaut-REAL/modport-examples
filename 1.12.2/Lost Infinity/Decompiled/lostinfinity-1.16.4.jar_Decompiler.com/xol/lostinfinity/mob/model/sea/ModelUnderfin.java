package xol.lostinfinity.mob.model.sea;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelUnderfin extends ModelBase {
   private final ModelRenderer BodyFront;
   private final ModelRenderer BodyMiddle;
   private final ModelRenderer FinLeft;
   private final ModelRenderer FinLeft2;
   private final ModelRenderer FinRight1;
   private final ModelRenderer FinRight2;
   private final ModelRenderer Underfin1;
   private final ModelRenderer Underfin3;
   private final ModelRenderer Underfin2;
   private final ModelRenderer BodyEndTop;
   private final ModelRenderer BodyEndBottom;

   public ModelUnderfin() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.BodyFront = new ModelRenderer(this);
      this.BodyFront.func_78793_a(0.0F, 12.0F, -4.0F);
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 0, 0, -2.0F, -5.0F, -4.0F, 4, 10, 8, 0.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 25, 2, 0.5F, -5.0F, -4.0F, 3, 8, 8, -1.0F, false));
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 25, 2, -3.5F, -5.0F, -4.0F, 3, 8, 8, -1.0F, true));
      this.BodyMiddle = new ModelRenderer(this);
      this.BodyMiddle.func_78793_a(0.0F, -1.0F, 4.0F);
      this.BodyFront.func_78792_a(this.BodyMiddle);
      this.BodyMiddle.field_78804_l.add(new ModelBox(this.BodyMiddle, 0, 29, -2.0F, -5.0F, 0.0F, 4, 12, 23, 0.0F, false));
      this.FinLeft = new ModelRenderer(this);
      this.FinLeft.func_78793_a(2.0F, 0.0F, 3.0F);
      this.BodyMiddle.func_78792_a(this.FinLeft);
      this.FinLeft.field_78804_l.add(new ModelBox(this.FinLeft, 0, 19, 0.0F, -4.0F, 0.0F, 18, 8, 1, 0.0F, false));
      this.FinLeft2 = new ModelRenderer(this);
      this.FinLeft2.func_78793_a(2.0F, 2.0F, 17.0F);
      this.BodyMiddle.func_78792_a(this.FinLeft2);
      this.FinLeft2.field_78804_l.add(new ModelBox(this.FinLeft2, 0, 19, 0.0F, -4.0F, 0.0F, 18, 8, 1, 0.0F, false));
      this.FinRight1 = new ModelRenderer(this);
      this.FinRight1.func_78793_a(-2.0F, 0.0F, 3.0F);
      this.BodyMiddle.func_78792_a(this.FinRight1);
      this.FinRight1.field_78804_l.add(new ModelBox(this.FinRight1, 0, 19, -18.0F, -4.0F, 0.0F, 18, 8, 1, 0.0F, true));
      this.FinRight2 = new ModelRenderer(this);
      this.FinRight2.func_78793_a(-2.0F, 2.0F, 17.0F);
      this.BodyMiddle.func_78792_a(this.FinRight2);
      this.FinRight2.field_78804_l.add(new ModelBox(this.FinRight2, 0, 19, -18.0F, -4.0F, 0.0F, 18, 8, 1, 0.0F, true));
      this.Underfin1 = new ModelRenderer(this);
      this.Underfin1.func_78793_a(-0.5F, 6.0F, 4.5F);
      this.BodyMiddle.func_78792_a(this.Underfin1);
      this.setRotationAngle(this.Underfin1, 0.2618F, 0.0F, 0.0F);
      this.Underfin1.field_78804_l.add(new ModelBox(this.Underfin1, 52, 25, -0.5F, 0.0F, -3.5F, 1, 12, 7, 0.0F, false));
      this.Underfin3 = new ModelRenderer(this);
      this.Underfin3.func_78793_a(-0.5F, 5.0F, 15.5F);
      this.BodyMiddle.func_78792_a(this.Underfin3);
      this.setRotationAngle(this.Underfin3, 0.2618F, 0.0F, 0.0F);
      this.Underfin3.field_78804_l.add(new ModelBox(this.Underfin3, 69, 24, -0.5F, 0.0F, -3.5F, 1, 12, 7, 0.0F, false));
      this.Underfin2 = new ModelRenderer(this);
      this.Underfin2.func_78793_a(-0.5F, 6.0F, 13.5F);
      this.BodyMiddle.func_78792_a(this.Underfin2);
      this.setRotationAngle(this.Underfin2, 0.2618F, 0.0F, 0.0F);
      this.BodyEndTop = new ModelRenderer(this);
      this.BodyEndTop.func_78793_a(0.0F, -1.5F, 22.0F);
      this.BodyMiddle.func_78792_a(this.BodyEndTop);
      this.BodyEndTop.field_78804_l.add(new ModelBox(this.BodyEndTop, 32, 34, -1.5F, -3.0F, 0.0F, 3, 5, 12, 0.0F, false));
      this.BodyEndTop.field_78804_l.add(new ModelBox(this.BodyEndTop, 69, 27, -1.0F, -8.0F, 2.0F, 1, 9, 18, 0.0F, false));
      this.BodyEndBottom = new ModelRenderer(this);
      this.BodyEndBottom.func_78793_a(0.0F, 4.5F, 22.0F);
      this.BodyMiddle.func_78792_a(this.BodyEndBottom);
      this.BodyEndBottom.field_78804_l.add(new ModelBox(this.BodyEndBottom, 49, 6, -1.5F, -3.0F, 0.0F, 3, 5, 12, 0.0F, false));
      this.BodyEndBottom.field_78804_l.add(new ModelBox(this.BodyEndBottom, 90, 37, -1.0F, -2.0F, 2.0F, 1, 9, 18, 0.0F, false));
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
      float frontFinSpeed = 0.45F;
      float frontFinRange = 0.3F;
      float rearFinSpeed = 0.25F;
      float rearFinRange = 0.45F;
      float swingScalar = 3.0E-4F;
      int ageOffset = 4;
      if (limbSwing > 0.0F) {
         frontFinSpeed += limbSwing * swingScalar;
         rearFinSpeed += limbSwing * swingScalar;
         if (this.Underfin1.field_78795_f < 0.75F) {
            ModelRenderer var10000 = this.Underfin1;
            var10000.field_78795_f += 0.01F;
         }

         if (this.Underfin3.field_78795_f < 0.75F) {
            ModelRenderer var14 = this.Underfin3;
            var14.field_78795_f += 0.01F;
         }
      } else {
         if (this.Underfin1.field_78795_f > 0.26F) {
            ModelRenderer var15 = this.Underfin1;
            var15.field_78795_f -= 0.01F;
         }

         if (this.Underfin3.field_78795_f > 0.26F) {
            ModelRenderer var16 = this.Underfin3;
            var16.field_78795_f -= 0.01F;
         }
      }

      this.FinLeft.field_78796_g = MathHelper.func_76126_a(ageInTicks * frontFinSpeed) * frontFinRange;
      this.FinLeft2.field_78796_g = MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * frontFinSpeed) * frontFinRange;
      this.FinRight1.field_78796_g = -MathHelper.func_76126_a(ageInTicks * frontFinSpeed) * frontFinRange;
      this.FinRight2.field_78796_g = -MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * frontFinSpeed) * frontFinRange;
      this.BodyEndTop.field_78796_g = MathHelper.func_76126_a(ageInTicks * rearFinSpeed) * rearFinRange;
      this.BodyEndBottom.field_78796_g = -MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * rearFinSpeed) * rearFinRange;
   }
}
