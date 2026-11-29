package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantSheep extends ModelBase {
   private final ModelRenderer body2;
   private final ModelRenderer body;
   private final ModelRenderer head2;
   private final ModelRenderer head;
   private final ModelRenderer leg4;
   private final ModelRenderer leg0;
   private final ModelRenderer leg5;
   private final ModelRenderer leg1;
   private final ModelRenderer leg6;
   private final ModelRenderer leg2;
   private final ModelRenderer leg7;
   private final ModelRenderer leg3;

   public ModelDeviantSheep() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body2 = new ModelRenderer(this);
      this.body2.func_78793_a(0.0F, 6.0F, 2.0F);
      this.setRotationAngle(this.body2, -1.5708F, 0.0F, 0.0F);
      this.body2.field_78804_l.add(new ModelBox(this.body2, 28, 8, -4.0F, -7.0F, 1.0F, 8, 16, 6, 1.75F, true));
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, -2.0F, 9.0F);
      this.body2.func_78792_a(this.body);
      this.setRotationAngle(this.body, 3.1416F, 0.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 28, 40, -4.0F, -10.0F, 2.0F, 8, 16, 6, 0.0F, true));
      this.head2 = new ModelRenderer(this);
      this.head2.func_78793_a(0.0F, 11.0F, 1.0F);
      this.body2.func_78792_a(this.head2);
      this.setRotationAngle(this.head2, 1.1781F, 0.0F, 0.0F);
      this.head2.field_78804_l.add(new ModelBox(this.head2, 0, 0, -3.0F, -4.0F, -4.0F, 6, 6, 6, 0.6F, true));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, -1.0F, -4.0F);
      this.head2.func_78792_a(this.head);
      this.setRotationAngle(this.head, 0.3927F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 32, -3.0F, -3.0F, -7.0F, 6, 6, 8, 0.0F, true));
      this.leg4 = new ModelRenderer(this);
      this.leg4.func_78793_a(3.0F, 7.0F, 6.0F);
      this.body2.func_78792_a(this.leg4);
      this.setRotationAngle(this.leg4, 1.5708F, 0.0F, 0.0F);
      this.leg4.field_78804_l.add(new ModelBox(this.leg4, 0, 16, -2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F, true));
      this.leg0 = new ModelRenderer(this);
      this.leg0.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg4.func_78792_a(this.leg0);
      this.leg0.field_78804_l.add(new ModelBox(this.leg0, 0, 48, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.leg5 = new ModelRenderer(this);
      this.leg5.func_78793_a(-3.0F, 7.0F, 6.0F);
      this.body2.func_78792_a(this.leg5);
      this.setRotationAngle(this.leg5, 1.5708F, 0.0F, 0.0F);
      this.leg5.field_78804_l.add(new ModelBox(this.leg5, 0, 16, -2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F, true));
      this.leg1 = new ModelRenderer(this);
      this.leg1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg5.func_78792_a(this.leg1);
      this.leg1.field_78804_l.add(new ModelBox(this.leg1, 0, 48, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.leg6 = new ModelRenderer(this);
      this.leg6.func_78793_a(3.0F, -5.0F, 6.0F);
      this.body2.func_78792_a(this.leg6);
      this.setRotationAngle(this.leg6, 1.5708F, 0.0F, 0.0F);
      this.leg6.field_78804_l.add(new ModelBox(this.leg6, 0, 16, -2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F, true));
      this.leg2 = new ModelRenderer(this);
      this.leg2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg6.func_78792_a(this.leg2);
      this.leg2.field_78804_l.add(new ModelBox(this.leg2, 0, 48, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.leg7 = new ModelRenderer(this);
      this.leg7.func_78793_a(-3.0F, -5.0F, 6.0F);
      this.body2.func_78792_a(this.leg7);
      this.setRotationAngle(this.leg7, 1.5708F, 0.0F, 0.0F);
      this.leg7.field_78804_l.add(new ModelBox(this.leg7, 0, 16, -2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F, true));
      this.leg3 = new ModelRenderer(this);
      this.leg3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg7.func_78792_a(this.leg3);
      this.leg3.field_78804_l.add(new ModelBox(this.leg3, 0, 48, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body2.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float limbRange = 1.4F;
      float limbSpeed = 0.6662F;
      this.leg0.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.leg1.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.leg2.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.leg3.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
   }
}
