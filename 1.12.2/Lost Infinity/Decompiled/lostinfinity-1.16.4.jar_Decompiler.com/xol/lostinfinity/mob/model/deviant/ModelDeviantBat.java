package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantBat extends ModelBase {
   private final ModelRenderer head;
   private final ModelRenderer rightEar;
   private final ModelRenderer leftEar;
   private final ModelRenderer body;
   private final ModelRenderer rightWing;
   private final ModelRenderer rightWingTip;
   private final ModelRenderer leftWing;
   private final ModelRenderer leftWingTip;
   private final ModelRenderer leftWing2;
   private final ModelRenderer leftWingTip2;
   private final ModelRenderer leftWing3;
   private final ModelRenderer leftWingTip3;
   private final ModelRenderer rightWing3;
   private final ModelRenderer rightWingTip3;
   private final ModelRenderer rightWing2;
   private final ModelRenderer rightWingTip2;

   public ModelDeviantBat() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -3.0F, -3.0F, -3.0F, 6, 6, 6, 0.0F, false));
      this.rightEar = new ModelRenderer(this);
      this.rightEar.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.rightEar);
      this.rightEar.field_78804_l.add(new ModelBox(this.rightEar, 24, 0, -4.0F, -6.0F, -2.0F, 3, 4, 1, 0.0F, false));
      this.leftEar = new ModelRenderer(this);
      this.leftEar.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.leftEar);
      this.leftEar.field_78804_l.add(new ModelBox(this.leftEar, 24, 0, 1.0F, -6.0F, -2.0F, 3, 4, 1, 0.0F, true));
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.setRotationAngle(this.body, 0.5236F, 0.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 16, -3.0F, 4.0F, -3.0F, 6, 12, 6, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 46, 22, 1.0F, 14.0F, 3.0F, 2, 2, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 46, 22, -3.0F, 14.0F, 3.0F, 2, 2, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 46, 22, -3.0F, 6.0F, 3.0F, 2, 2, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 46, 22, 1.0F, 6.0F, 3.0F, 2, 2, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 30, 33, -7.0F, -3.0F, 5.1F, 14, 28, 3, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 34, -5.0F, 16.0F, 0.0F, 10, 16, 1, 0.0F, false));
      this.rightWing = new ModelRenderer(this);
      this.rightWing.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78792_a(this.rightWing);
      this.rightWing.field_78804_l.add(new ModelBox(this.rightWing, 42, 0, -12.0F, 1.0F, 1.5F, 10, 16, 1, 0.0F, false));
      this.rightWingTip = new ModelRenderer(this);
      this.rightWingTip.func_78793_a(-12.0F, 1.0F, 1.5F);
      this.rightWing.func_78792_a(this.rightWingTip);
      this.rightWingTip.field_78804_l.add(new ModelBox(this.rightWingTip, 24, 16, -8.0F, 1.0F, 0.0F, 8, 12, 1, 0.0F, false));
      this.rightWingTip.field_78804_l.add(new ModelBox(this.rightWingTip, 32, 6, -12.0F, 9.0F, 0.0F, 4, 2, 1, 0.0F, false));
      this.rightWingTip.field_78804_l.add(new ModelBox(this.rightWingTip, 28, 9, -14.0F, 5.0F, 0.0F, 6, 2, 1, 0.0F, false));
      this.rightWingTip.field_78804_l.add(new ModelBox(this.rightWingTip, 24, 12, -16.0F, 1.0F, 0.0F, 8, 2, 1, 0.0F, false));
      this.leftWing = new ModelRenderer(this);
      this.leftWing.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78792_a(this.leftWing);
      this.leftWing.field_78804_l.add(new ModelBox(this.leftWing, 42, 0, 2.0F, 1.0F, 1.5F, 10, 16, 1, 0.0F, true));
      this.leftWingTip = new ModelRenderer(this);
      this.leftWingTip.func_78793_a(12.0F, 1.0F, 1.5F);
      this.leftWing.func_78792_a(this.leftWingTip);
      this.leftWingTip.field_78804_l.add(new ModelBox(this.leftWingTip, 24, 16, 0.0F, 1.0F, 0.0F, 8, 12, 1, 0.0F, true));
      this.leftWingTip.field_78804_l.add(new ModelBox(this.leftWingTip, 24, 12, 8.0F, 1.0F, 0.0F, 8, 2, 1, 0.0F, true));
      this.leftWingTip.field_78804_l.add(new ModelBox(this.leftWingTip, 28, 9, 8.0F, 5.0F, 0.0F, 6, 2, 1, 0.0F, true));
      this.leftWingTip.field_78804_l.add(new ModelBox(this.leftWingTip, 32, 6, 8.0F, 9.0F, 0.0F, 4, 2, 1, 0.0F, true));
      this.leftWing2 = new ModelRenderer(this);
      this.leftWing2.func_78793_a(0.0F, -4.0F, 8.0F);
      this.body.func_78792_a(this.leftWing2);
      this.setRotationAngle(this.leftWing2, 0.0F, 0.0F, -0.3491F);
      this.leftWing2.field_78804_l.add(new ModelBox(this.leftWing2, 42, 0, 2.0F, 1.0F, -0.5F, 10, 16, 1, 0.0F, true));
      this.leftWingTip2 = new ModelRenderer(this);
      this.leftWingTip2.func_78793_a(12.0F, 1.0F, -0.5F);
      this.leftWing2.func_78792_a(this.leftWingTip2);
      this.leftWingTip2.field_78804_l.add(new ModelBox(this.leftWingTip2, 24, 16, 0.0F, 1.0F, 0.0F, 8, 12, 1, 0.0F, true));
      this.leftWingTip2.field_78804_l.add(new ModelBox(this.leftWingTip2, 24, 12, 8.0F, 1.0F, 0.0F, 8, 2, 1, 0.0F, true));
      this.leftWingTip2.field_78804_l.add(new ModelBox(this.leftWingTip2, 28, 9, 8.0F, 5.0F, 0.0F, 6, 2, 1, 0.0F, true));
      this.leftWingTip2.field_78804_l.add(new ModelBox(this.leftWingTip2, 32, 6, 8.0F, 9.0F, 0.0F, 4, 2, 1, 0.0F, true));
      this.leftWing3 = new ModelRenderer(this);
      this.leftWing3.func_78793_a(9.0F, 9.0F, 8.0F);
      this.body.func_78792_a(this.leftWing3);
      this.setRotationAngle(this.leftWing3, 0.0F, 0.0F, 0.6109F);
      this.leftWing3.field_78804_l.add(new ModelBox(this.leftWing3, 42, 0, 2.0F, 1.0F, -0.5F, 10, 16, 1, 0.0F, true));
      this.leftWingTip3 = new ModelRenderer(this);
      this.leftWingTip3.func_78793_a(12.0F, 1.0F, -0.5F);
      this.leftWing3.func_78792_a(this.leftWingTip3);
      this.leftWingTip3.field_78804_l.add(new ModelBox(this.leftWingTip3, 24, 16, 0.0F, 1.0F, 0.0F, 8, 12, 1, 0.0F, true));
      this.leftWingTip3.field_78804_l.add(new ModelBox(this.leftWingTip3, 24, 12, 8.0F, 1.0F, 0.0F, 8, 2, 1, 0.0F, true));
      this.leftWingTip3.field_78804_l.add(new ModelBox(this.leftWingTip3, 28, 9, 8.0F, 5.0F, 0.0F, 6, 2, 1, 0.0F, true));
      this.leftWingTip3.field_78804_l.add(new ModelBox(this.leftWingTip3, 32, 6, 8.0F, 9.0F, 0.0F, 4, 2, 1, 0.0F, true));
      this.rightWing3 = new ModelRenderer(this);
      this.rightWing3.func_78793_a(-9.0F, 9.0F, 8.0F);
      this.body.func_78792_a(this.rightWing3);
      this.setRotationAngle(this.rightWing3, 0.0F, 0.0F, -0.6109F);
      this.rightWing3.field_78804_l.add(new ModelBox(this.rightWing3, 42, 0, -12.0F, 1.0F, -0.5F, 10, 16, 1, 0.0F, false));
      this.rightWingTip3 = new ModelRenderer(this);
      this.rightWingTip3.func_78793_a(-12.0F, 1.0F, -0.5F);
      this.rightWing3.func_78792_a(this.rightWingTip3);
      this.rightWingTip3.field_78804_l.add(new ModelBox(this.rightWingTip3, 24, 16, -8.0F, 1.0F, 0.0F, 8, 12, 1, 0.0F, false));
      this.rightWingTip3.field_78804_l.add(new ModelBox(this.rightWingTip3, 24, 12, -16.0F, 1.0F, 0.0F, 8, 2, 1, 0.0F, false));
      this.rightWingTip3.field_78804_l.add(new ModelBox(this.rightWingTip3, 28, 9, -14.0F, 5.0F, 0.0F, 6, 2, 1, 0.0F, false));
      this.rightWingTip3.field_78804_l.add(new ModelBox(this.rightWingTip3, 32, 6, -12.0F, 9.0F, 0.0F, 4, 2, 1, 0.0F, false));
      this.rightWing2 = new ModelRenderer(this);
      this.rightWing2.func_78793_a(0.0F, -4.0F, 8.0F);
      this.body.func_78792_a(this.rightWing2);
      this.setRotationAngle(this.rightWing2, 0.0F, 0.0F, 0.3491F);
      this.rightWing2.field_78804_l.add(new ModelBox(this.rightWing2, 42, 0, -12.0F, 1.0F, -0.5F, 10, 16, 1, 0.0F, false));
      this.rightWingTip2 = new ModelRenderer(this);
      this.rightWingTip2.func_78793_a(-12.0F, 1.0F, -0.5F);
      this.rightWing2.func_78792_a(this.rightWingTip2);
      this.rightWingTip2.field_78804_l.add(new ModelBox(this.rightWingTip2, 24, 16, -8.0F, 1.0F, 0.0F, 8, 12, 1, 0.0F, false));
      this.rightWingTip2.field_78804_l.add(new ModelBox(this.rightWingTip2, 24, 12, -16.0F, 1.0F, 0.0F, 8, 2, 1, 0.0F, false));
      this.rightWingTip2.field_78804_l.add(new ModelBox(this.rightWingTip2, 28, 9, -14.0F, 5.0F, 0.0F, 6, 2, 1, 0.0F, false));
      this.rightWingTip2.field_78804_l.add(new ModelBox(this.rightWingTip2, 32, 6, -12.0F, 9.0F, 0.0F, 4, 2, 1, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.rightWing.field_78796_g = -0.4F + 0.4F * MathHelper.func_76126_a(ageInTicks * 0.4F);
      this.rightWing2.field_78796_g = -0.4F + 0.4F * MathHelper.func_76134_b(ageInTicks * 0.4F);
      this.rightWing3.field_78796_g = -0.4F + 0.4F * MathHelper.func_76134_b(ageInTicks * 0.4F);
      this.leftWing.field_78796_g = -this.rightWing.field_78796_g;
      this.leftWing2.field_78796_g = -this.rightWing2.field_78796_g;
      this.leftWing3.field_78796_g = -this.rightWing3.field_78796_g;
   }
}
