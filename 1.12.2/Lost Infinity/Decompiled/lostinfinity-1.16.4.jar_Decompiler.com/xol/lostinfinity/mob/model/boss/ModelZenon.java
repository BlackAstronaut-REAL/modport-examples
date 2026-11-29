package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelZenon extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer head;
   private final ModelRenderer head_r1;
   private final ModelRenderer head_r2;
   private final ModelRenderer head_r3;
   private final ModelRenderer head_r4;
   private final ModelRenderer head_r5;
   private final ModelRenderer RightArm;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer LeftArm;

   public ModelZenon() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 16, 16, -4.0F, 2.0F, -2.0F, 8, 6, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 49, 55, -3.0F, -5.0F, -5.0F, 6, 6, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 32, 36, -2.0F, -4.0F, -5.5F, 4, 4, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 41, 59, 3.0F, 0.0F, -6.0F, 1, 1, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 25, 54, 3.0F, -5.0F, -6.0F, 1, 1, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 25, 54, -4.0F, -5.0F, -6.0F, 1, 1, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 41, 59, -4.0F, 0.0F, -6.0F, 1, 1, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 17, 27, 1.0F, 2.0F, -3.0F, 2, 6, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 17, 27, -3.0F, 2.0F, -3.0F, 2, 6, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 1, 37, -6.0F, -6.0F, -3.0F, 12, 8, 6, 0.0F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, -6.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -9.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 52, -4.0F, -4.0F, -4.0F, 8, 4, 8, 0.2F, false));
      this.head_r1 = new ModelRenderer(this);
      this.head_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.head_r1);
      this.setRotationAngle(this.head_r1, -0.2182F, -0.7854F, 0.0F);
      this.head_r1.field_78804_l.add(new ModelBox(this.head_r1, 37, 51, -1.0F, -9.0F, 4.5F, 2, 8, 1, 0.0F, true));
      this.head_r2 = new ModelRenderer(this);
      this.head_r2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.head_r2);
      this.setRotationAngle(this.head_r2, -0.2182F, 0.7854F, 0.0F);
      this.head_r2.field_78804_l.add(new ModelBox(this.head_r2, 37, 51, -1.0F, -9.0F, 4.5F, 2, 8, 1, 0.0F, false));
      this.head_r3 = new ModelRenderer(this);
      this.head_r3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.head_r3);
      this.setRotationAngle(this.head_r3, -0.2182F, 1.5708F, 0.0F);
      this.head_r3.field_78804_l.add(new ModelBox(this.head_r3, 37, 51, -1.0F, -9.0F, 3.5F, 2, 8, 1, 0.0F, true));
      this.head_r4 = new ModelRenderer(this);
      this.head_r4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.head_r4);
      this.setRotationAngle(this.head_r4, -0.2182F, -1.5708F, 0.0F);
      this.head_r4.field_78804_l.add(new ModelBox(this.head_r4, 37, 51, -1.0F, -9.0F, 3.5F, 2, 8, 1, 0.0F, false));
      this.head_r5 = new ModelRenderer(this);
      this.head_r5.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.head_r5);
      this.setRotationAngle(this.head_r5, -0.2182F, 0.0F, 0.0F);
      this.head_r5.field_78804_l.add(new ModelBox(this.head_r5, 37, 51, -1.0F, -9.0F, 3.5F, 2, 8, 1, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-6.0F, -3.0F, 0.0F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 37, 0, -6.0F, -2.0F, -3.0F, 6, 12, 6, 0.0F, true));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 44, 37, -5.5F, 10.0F, -2.5F, 5, 8, 5, 0.0F, false));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 32, 20, -7.0F, 18.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 8.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 16, 4, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 8.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 16, 4, 0.0F, true));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(6.0F, -3.0F, 0.0F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 37, 0, 0.0F, -2.0F, -3.0F, 6, 12, 6, 0.0F, false));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 44, 37, 0.5F, 10.0F, -2.5F, 5, 8, 5, 0.0F, true));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 32, 20, -1.0F, 18.0F, -4.0F, 8, 8, 8, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float limbRange = 1.2F;
      float limbSpeed = 0.5662F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
   }
}
