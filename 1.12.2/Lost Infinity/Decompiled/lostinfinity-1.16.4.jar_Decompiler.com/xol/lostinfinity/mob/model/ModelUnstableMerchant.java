package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelUnstableMerchant extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer head;
   private final ModelRenderer brim;
   private final ModelRenderer nose;
   private final ModelRenderer arms;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;

   public ModelUnstableMerchant() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 24.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 16, 20, -4.0F, -24.0F, -3.0F, 8, 12, 6, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 38, -4.0F, -24.0F, -3.0F, 8, 18, 6, 0.5F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, -24.0F, 0.0F);
      this.body.func_78792_a(this.head);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -10.0F, -4.0F, 8, 10, 8, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 34, 8, -1.0F, -16.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 24, 1, -1.5F, -19.0F, -1.5F, 3, 3, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 36, 2, -1.5F, -15.0F, -1.5F, 3, 1, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 36, 2, -1.5F, -13.0F, -1.5F, 3, 1, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 33, 7, -5.0F, -6.0F, -5.0F, 1, 2, 10, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 46, 12, -4.0F, -5.0F, 4.0F, 8, 4, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 46, 7, -4.0F, -3.0F, -5.0F, 8, 3, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 2, 3, -4.0F, -6.0F, -5.0F, 1, 3, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 2, 3, 3.0F, -6.0F, -5.0F, 1, 3, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 49, 1, -3.0F, -3.0F, -6.0F, 6, 3, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 33, 7, 4.0F, -6.0F, -5.0F, 1, 2, 10, 0.0F, true));
      this.head.field_78804_l.add(new ModelBox(this.head, 33, 7, 4.0F, -2.0F, -5.0F, 1, 2, 10, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 33, 7, -5.0F, -2.0F, -5.0F, 1, 2, 10, 0.0F, true));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -10.0F, -4.0F, 8, 10, 8, 0.0F, false));
      this.brim = new ModelRenderer(this);
      this.brim.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78792_a(this.brim);
      this.setRotationAngle(this.brim, -1.5708F, 0.0F, 0.0F);
      this.nose = new ModelRenderer(this);
      this.nose.func_78793_a(0.0F, -2.0F, 0.0F);
      this.head.func_78792_a(this.nose);
      this.arms = new ModelRenderer(this);
      this.arms.func_78793_a(0.0F, -22.0F, 0.0F);
      this.body.func_78792_a(this.arms);
      this.setRotationAngle(this.arms, -0.7854F, 0.0F, 0.0F);
      this.arms.field_78804_l.add(new ModelBox(this.arms, 40, 38, -4.0F, 2.0F, -2.0F, 8, 4, 4, 0.0F, false));
      this.arms.field_78804_l.add(new ModelBox(this.arms, 44, 22, -8.0F, -2.0F, -2.0F, 4, 8, 4, 0.0F, false));
      this.arms.field_78804_l.add(new ModelBox(this.arms, 44, 22, 4.0F, -2.0F, -2.0F, 4, 8, 4, 0.0F, true));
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
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
   }
}
