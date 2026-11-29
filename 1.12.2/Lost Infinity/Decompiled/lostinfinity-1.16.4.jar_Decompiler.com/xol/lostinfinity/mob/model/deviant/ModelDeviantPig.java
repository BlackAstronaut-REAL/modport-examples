package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantPig extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer body_r1;
   private final ModelRenderer head;
   private final ModelRenderer head_r1;
   private final ModelRenderer head_r2;
   private final ModelRenderer head_r3;
   private final ModelRenderer head_r4;
   private final ModelRenderer leg0;
   private final ModelRenderer leg1;
   private final ModelRenderer leg2;
   private final ModelRenderer leg22_r1;
   private final ModelRenderer leg3;
   private final ModelRenderer leg23_r1;

   public ModelDeviantPig() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 10.3F, 2.0F);
      this.setRotationAngle(this.body, -0.1745F, 0.0F, 0.0F);
      this.body_r1 = new ModelRenderer(this);
      this.body_r1.func_78793_a(0.0F, 13.0F, -2.0F);
      this.body.func_78792_a(this.body_r1);
      this.setRotationAngle(this.body_r1, 1.5708F, 0.0F, 0.0F);
      this.body_r1.field_78804_l.add(new ModelBox(this.body_r1, 28, 8, -5.0F, -7.0F, 6.0F, 10, 16, 8, 0.0F, true));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 1.0F, -8.0F);
      this.body.func_78792_a(this.head);
      this.setRotationAngle(this.head, 0.1745F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -4.0F, -8.0F, 8, 8, 8, 0.0F, true));
      this.head.field_78804_l.add(new ModelBox(this.head, 16, 16, -2.0F, 0.0F, -9.0F, 4, 3, 1, 0.0F, true));
      this.head_r1 = new ModelRenderer(this);
      this.head_r1.func_78793_a(0.0F, 12.0F, 6.0F);
      this.head.func_78792_a(this.head_r1);
      this.setRotationAngle(this.head_r1, 0.3927F, 0.3927F, 0.0F);
      this.head_r1.field_78804_l.add(new ModelBox(this.head_r1, 10, 23, 1.0F, -15.0F, -14.0F, 2, 2, 7, 0.0F, false));
      this.head_r2 = new ModelRenderer(this);
      this.head_r2.func_78793_a(0.0F, 12.0F, 6.0F);
      this.head.func_78792_a(this.head_r2);
      this.setRotationAngle(this.head_r2, -0.3927F, 0.3927F, 0.0F);
      this.head_r2.field_78804_l.add(new ModelBox(this.head_r2, 13, 25, 1.5F, -1.0F, -24.0F, 1, 1, 5, 0.0F, false));
      this.head_r3 = new ModelRenderer(this);
      this.head_r3.func_78793_a(0.0F, 12.0F, 6.0F);
      this.head.func_78792_a(this.head_r3);
      this.setRotationAngle(this.head_r3, -0.3927F, -0.3927F, 0.0F);
      this.head_r3.field_78804_l.add(new ModelBox(this.head_r3, 13, 25, -2.5F, -1.0F, -24.0F, 1, 1, 5, 0.0F, true));
      this.head_r4 = new ModelRenderer(this);
      this.head_r4.func_78793_a(0.0F, 12.0F, 6.0F);
      this.head.func_78792_a(this.head_r4);
      this.setRotationAngle(this.head_r4, 0.3927F, -0.3927F, 0.0F);
      this.head_r4.field_78804_l.add(new ModelBox(this.head_r4, 10, 23, -3.0F, -15.0F, -14.0F, 2, 2, 7, 0.0F, true));
      this.leg0 = new ModelRenderer(this);
      this.leg0.func_78793_a(3.0F, 7.0F, 5.0F);
      this.body.func_78792_a(this.leg0);
      this.setRotationAngle(this.leg0, 0.1745F, 0.0F, 0.0F);
      this.leg0.field_78804_l.add(new ModelBox(this.leg0, 0, 16, -2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F, true));
      this.leg1 = new ModelRenderer(this);
      this.leg1.func_78793_a(-3.0F, 7.0F, 5.0F);
      this.body.func_78792_a(this.leg1);
      this.setRotationAngle(this.leg1, 0.1745F, 0.0F, 0.0F);
      this.leg1.field_78804_l.add(new ModelBox(this.leg1, 0, 16, -2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F, true));
      this.leg2 = new ModelRenderer(this);
      this.leg2.func_78793_a(3.0F, 7.0F, -7.0F);
      this.body.func_78792_a(this.leg2);
      this.setRotationAngle(this.leg2, 0.2182F, 0.0F, 0.0F);
      this.leg2.field_78804_l.add(new ModelBox(this.leg2, 0, 16, -2.0F, 2.0417F, -1.0882F, 4, 6, 4, 0.0F, true));
      this.leg22_r1 = new ModelRenderer(this);
      this.leg22_r1.func_78793_a(-3.0F, 6.0F, 5.0F);
      this.leg2.func_78792_a(this.leg22_r1);
      this.setRotationAngle(this.leg22_r1, 1.5724F, 0.0902F, -0.0423F);
      this.leg22_r1.field_78804_l.add(new ModelBox(this.leg22_r1, 10, 23, 2.75F, -4.75F, 3.0F, 2, 2, 7, 0.0F, true));
      this.leg3 = new ModelRenderer(this);
      this.leg3.func_78793_a(-3.0F, 7.0F, -7.0F);
      this.body.func_78792_a(this.leg3);
      this.setRotationAngle(this.leg3, 0.2182F, 0.0F, 0.0F);
      this.leg3.field_78804_l.add(new ModelBox(this.leg3, 0, 16, -2.0F, 2.0417F, -1.0882F, 4, 6, 4, 0.0F, true));
      this.leg23_r1 = new ModelRenderer(this);
      this.leg23_r1.func_78793_a(3.0F, 6.0F, 5.0F);
      this.leg3.func_78792_a(this.leg23_r1);
      this.setRotationAngle(this.leg23_r1, 1.5724F, -0.0902F, 0.0423F);
      this.leg23_r1.field_78804_l.add(new ModelBox(this.leg23_r1, 10, 23, -4.75F, -4.75F, 3.0F, 2, 2, 7, 0.0F, false));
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
