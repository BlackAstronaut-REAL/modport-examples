package xol.lostinfinity.mob.model.sea;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelRayfish extends ModelBase {
   private final ModelRenderer BodyFront;
   private final ModelRenderer BodyMiddle;
   private final ModelRenderer TopFin;
   private final ModelRenderer TopFin2;
   private final ModelRenderer TopFin3;
   private final ModelRenderer BottomFin;
   private final ModelRenderer BottomFin2;
   private final ModelRenderer BottomFin3;
   private final ModelRenderer TailFin1;
   private final ModelRenderer TailFin2;

   public ModelRayfish() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.BodyFront = new ModelRenderer(this);
      this.BodyFront.func_78793_a(0.0F, 7.0F, -4.0F);
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 0, 29, -2.0F, -5.0F, -4.0F, 4, 10, 8, 0.0F, false));
      this.BodyMiddle = new ModelRenderer(this);
      this.BodyMiddle.func_78793_a(0.0F, -1.0F, 4.0F);
      this.BodyFront.func_78792_a(this.BodyMiddle);
      this.BodyMiddle.field_78804_l.add(new ModelBox(this.BodyMiddle, 29, 15, -2.0F, -5.0F, 0.0F, 4, 12, 21, 0.0F, false));
      this.TopFin = new ModelRenderer(this);
      this.TopFin.func_78793_a(0.0F, -3.0F, 3.0F);
      this.BodyMiddle.func_78792_a(this.TopFin);
      this.setRotationAngle(this.TopFin, 0.6981F, 0.0F, 0.0F);
      this.TopFin.field_78804_l.add(new ModelBox(this.TopFin, 68, 0, -2.0F, -3.0F, -1.0F, 4, 6, 14, -0.5F, false));
      this.TopFin2 = new ModelRenderer(this);
      this.TopFin2.func_78793_a(0.0F, 0.0F, 12.0F);
      this.TopFin.func_78792_a(this.TopFin2);
      this.setRotationAngle(this.TopFin2, -0.3491F, 0.0F, 0.0F);
      this.TopFin2.field_78804_l.add(new ModelBox(this.TopFin2, 92, 7, -2.0F, -3.0F, -1.0F, 4, 6, 14, -0.6F, false));
      this.TopFin3 = new ModelRenderer(this);
      this.TopFin3.func_78793_a(0.0F, 0.0F, 11.0F);
      this.TopFin2.func_78792_a(this.TopFin3);
      this.setRotationAngle(this.TopFin3, -0.3491F, 0.0F, 0.0F);
      this.TopFin3.field_78804_l.add(new ModelBox(this.TopFin3, 85, 28, -2.0F, -3.0F, -1.0F, 4, 6, 14, -0.7F, false));
      this.TopFin3.field_78804_l.add(new ModelBox(this.TopFin3, 0, 23, -1.0F, -7.0F, -1.0F, 1, 15, 26, 0.0F, false));
      this.BottomFin = new ModelRenderer(this);
      this.BottomFin.func_78793_a(0.0F, 5.0F, 3.0F);
      this.BodyMiddle.func_78792_a(this.BottomFin);
      this.setRotationAngle(this.BottomFin, -0.6981F, 0.0F, 0.0F);
      this.BottomFin.field_78804_l.add(new ModelBox(this.BottomFin, 68, 0, -2.0F, -3.0F, -1.0F, 4, 6, 14, -0.5F, false));
      this.BottomFin2 = new ModelRenderer(this);
      this.BottomFin2.func_78793_a(0.0F, 0.0F, 12.0F);
      this.BottomFin.func_78792_a(this.BottomFin2);
      this.setRotationAngle(this.BottomFin2, 0.3491F, 0.0F, 0.0F);
      this.BottomFin2.field_78804_l.add(new ModelBox(this.BottomFin2, 92, 7, -2.0F, -3.0F, -1.0F, 4, 6, 14, -0.6F, false));
      this.BottomFin3 = new ModelRenderer(this);
      this.BottomFin3.func_78793_a(0.0F, 0.0F, 11.0F);
      this.BottomFin2.func_78792_a(this.BottomFin3);
      this.setRotationAngle(this.BottomFin3, 0.3491F, 0.0F, 0.0F);
      this.BottomFin3.field_78804_l.add(new ModelBox(this.BottomFin3, 85, 28, -2.0F, -3.0F, -1.0F, 4, 6, 14, -0.7F, false));
      this.BottomFin3.field_78804_l.add(new ModelBox(this.BottomFin3, 55, 23, -1.0F, -7.0F, -1.0F, 1, 15, 26, 0.0F, false));
      this.TailFin1 = new ModelRenderer(this);
      this.TailFin1.func_78793_a(-0.5F, -2.0F, 21.0F);
      this.BodyMiddle.func_78792_a(this.TailFin1);
      this.TailFin1.field_78804_l.add(new ModelBox(this.TailFin1, 0, 2, -0.5F, -2.5F, 0.0F, 1, 5, 15, 0.0F, false));
      this.TailFin2 = new ModelRenderer(this);
      this.TailFin2.func_78793_a(-0.5F, 4.0F, 21.0F);
      this.BodyMiddle.func_78792_a(this.TailFin2);
      this.TailFin2.field_78804_l.add(new ModelBox(this.TailFin2, 0, 2, -0.5F, -2.5F, 0.0F, 1, 5, 15, 0.0F, false));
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
      float bodySpeed = 0.1F;
      float bodyRange = 0.15F;
      float smallFinSpeed = 0.3F;
      float smallFinRange = 0.3F;
      float bigFinSpeed = 0.05F;
      float bigFinRange = 0.45F;
      float swingScalar = 1.0E-4F;
      int ageOffsetSmallFin = 4;
      int ageOffsetBigFin = 12;
      if (limbSwing > 0.0F) {
         smallFinSpeed += limbSwing * swingScalar;
         bigFinSpeed += limbSwing * swingScalar;
      }

      this.BodyMiddle.field_78796_g = MathHelper.func_76126_a(ageInTicks * bodySpeed) * bodyRange;
      this.TailFin1.field_78796_g = MathHelper.func_76126_a((ageInTicks + (float)ageOffsetSmallFin) * smallFinSpeed) * smallFinRange;
      this.TailFin2.field_78796_g = -MathHelper.func_76126_a(ageInTicks * smallFinSpeed) * smallFinRange;
      this.TopFin.field_78796_g = MathHelper.func_76126_a((ageInTicks + (float)ageOffsetBigFin) * bigFinSpeed) * bigFinRange;
      this.TopFin2.field_78796_g = MathHelper.func_76126_a((ageInTicks + (float)ageOffsetBigFin) * bigFinSpeed) * bigFinRange;
      this.TopFin3.field_78796_g = MathHelper.func_76126_a((ageInTicks + (float)ageOffsetBigFin) * bigFinSpeed) * bigFinRange;
      this.BottomFin.field_78796_g = -MathHelper.func_76126_a(ageInTicks * bigFinSpeed) * bigFinRange;
      this.BottomFin2.field_78796_g = -MathHelper.func_76126_a(ageInTicks * bigFinSpeed) * bigFinRange;
      this.BottomFin3.field_78796_g = -MathHelper.func_76126_a(ageInTicks * bigFinSpeed) * bigFinRange;
   }
}
