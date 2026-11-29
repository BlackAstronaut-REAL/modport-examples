package xol.lostinfinity.mob.model.fungal;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.fungal.EntityMushmerraClone;

public class ModelMushmerraClone extends ModelBase {
   private final ModelRenderer Body_1;
   private final ModelRenderer body2_r1;
   private final ModelRenderer Neck_1;
   private final ModelRenderer neck2_r1;
   private final ModelRenderer Head_1;
   private final ModelRenderer head2_r1;
   private final ModelRenderer Body_2;
   private final ModelRenderer Leg_Left_1;
   private final ModelRenderer Leg_Right_1;
   private final ModelRenderer Arm_Left_1;
   private final ModelRenderer Arm_Right_1;
   private final ModelRenderer armright3_r1;

   public ModelMushmerraClone() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body_1 = new ModelRenderer(this);
      this.Body_1.func_78793_a(0.0F, 6.0F, -2.0F);
      this.setRotationAngle(this.Body_1, 0.3927F, 0.0F, 0.0F);
      this.Body_1.field_78804_l.add(new ModelBox(this.Body_1, 0, 0, -6.0F, -7.0F, -6.0F, 12, 12, 12, 0.0F, false));
      this.body2_r1 = new ModelRenderer(this);
      this.body2_r1.func_78793_a(0.0F, 12.0F, 0.0F);
      this.Body_1.func_78792_a(this.body2_r1);
      this.setRotationAngle(this.body2_r1, -0.3927F, 0.0F, 0.0F);
      this.body2_r1.field_78804_l.add(new ModelBox(this.body2_r1, 50, 0, 0.0F, -27.0F, -13.0F, 0, 12, 12, 0.0F, false));
      this.Neck_1 = new ModelRenderer(this);
      this.Neck_1.func_78793_a(0.0F, -3.0F, -6.0F);
      this.Body_1.func_78792_a(this.Neck_1);
      this.Neck_1.field_78804_l.add(new ModelBox(this.Neck_1, 11, 25, -2.0F, -2.0F, -9.0F, 4, 4, 9, 0.0F, false));
      this.neck2_r1 = new ModelRenderer(this);
      this.neck2_r1.func_78793_a(0.0F, 15.0F, 6.0F);
      this.Neck_1.func_78792_a(this.neck2_r1);
      this.setRotationAngle(this.neck2_r1, -1.5708F, 0.0F, 0.0F);
      this.neck2_r1.field_78804_l.add(new ModelBox(this.neck2_r1, 30, 31, -2.0F, 11.0F, -26.0F, 4, 4, 9, 0.0F, false));
      this.Head_1 = new ModelRenderer(this);
      this.Head_1.func_78793_a(0.0F, -11.0F, -7.0F);
      this.Neck_1.func_78792_a(this.Head_1);
      this.head2_r1 = new ModelRenderer(this);
      this.head2_r1.func_78793_a(0.0F, 26.0F, 13.0F);
      this.Head_1.func_78792_a(this.head2_r1);
      this.setRotationAngle(this.head2_r1, -1.5708F, 0.0F, 0.0F);
      this.head2_r1.field_78804_l.add(new ModelBox(this.head2_r1, 0, 48, -4.0F, 6.0F, -34.0F, 8, 12, 4, 0.0F, false));
      this.head2_r1.field_78804_l.add(new ModelBox(this.head2_r1, 12, 39, -2.0F, 11.0F, -30.0F, 4, 4, 4, 0.0F, false));
      this.Body_2 = new ModelRenderer(this);
      this.Body_2.func_78793_a(0.0F, -1.0F, 3.0F);
      this.Body_1.func_78792_a(this.Body_2);
      this.setRotationAngle(this.Body_2, -0.7854F, 0.0F, 0.0F);
      this.Body_2.field_78804_l.add(new ModelBox(this.Body_2, 64, 14, -3.0F, -4.0F, 0.0F, 6, 8, 12, 0.0F, false));
      this.Body_2.field_78804_l.add(new ModelBox(this.Body_2, 37, -11, 0.0F, -12.0F, 0.0F, 0, 8, 12, 0.0F, false));
      this.Leg_Left_1 = new ModelRenderer(this);
      this.Leg_Left_1.func_78793_a(3.0F, 1.0F, 9.0F);
      this.Body_2.func_78792_a(this.Leg_Left_1);
      this.setRotationAngle(this.Leg_Left_1, 0.3927F, 0.0F, 0.0F);
      this.Leg_Left_1.field_78804_l.add(new ModelBox(this.Leg_Left_1, 114, 34, 0.0F, -3.0F, -2.0F, 3, 19, 4, 0.0F, false));
      this.Leg_Right_1 = new ModelRenderer(this);
      this.Leg_Right_1.func_78793_a(-3.0F, 1.0F, 9.0F);
      this.Body_2.func_78792_a(this.Leg_Right_1);
      this.setRotationAngle(this.Leg_Right_1, 0.3927F, 0.0F, 0.0F);
      this.Leg_Right_1.field_78804_l.add(new ModelBox(this.Leg_Right_1, 114, 34, -3.0F, -3.0F, -2.0F, 3, 19, 4, 0.0F, true));
      this.Arm_Left_1 = new ModelRenderer(this);
      this.Arm_Left_1.func_78793_a(6.0F, -5.0F, -1.0F);
      this.Body_1.func_78792_a(this.Arm_Left_1);
      this.setRotationAngle(this.Arm_Left_1, -0.3927F, 0.0F, 0.0F);
      this.Arm_Left_1.field_78804_l.add(new ModelBox(this.Arm_Left_1, 110, 0, 0.0F, -5.0F, -3.0F, 4, 27, 5, 0.0F, false));
      this.Arm_Right_1 = new ModelRenderer(this);
      this.Arm_Right_1.func_78793_a(-6.0F, -5.0F, -1.0F);
      this.Body_1.func_78792_a(this.Arm_Right_1);
      this.setRotationAngle(this.Arm_Right_1, -0.3927F, 0.0F, 0.0F);
      this.Arm_Right_1.field_78804_l.add(new ModelBox(this.Arm_Right_1, 110, 0, -4.0F, -5.0F, -3.0F, 4, 27, 5, 0.0F, true));
      this.Arm_Right_1.field_78804_l.add(new ModelBox(this.Arm_Right_1, 0, 0, -2.0F, -10.0F, -2.0F, 0, 5, 4, 0.0F, true));
      this.armright3_r1 = new ModelRenderer(this);
      this.armright3_r1.func_78793_a(6.0F, 17.0F, 1.0F);
      this.Arm_Right_1.func_78792_a(this.armright3_r1);
      this.setRotationAngle(this.armright3_r1, 0.0F, -1.5708F, 0.0F);
      this.armright3_r1.field_78804_l.add(new ModelBox(this.armright3_r1, 0, 0, -1.0F, -27.0F, 6.0F, 0, 5, 4, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      EntityMushmerraClone entityMushmerraClone = (EntityMushmerraClone)entity;
      float alpha = entityMushmerraClone.getAlpha();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
      this.Body_1.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float armInitial = (-(float)Math.PI / 8F);
      float legInitial = ((float)Math.PI / 8F);
      this.Body_1.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.Neck_1.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.Arm_Right_1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.05F * limbSwingAmount + armInitial;
      this.Arm_Left_1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.05F * limbSwingAmount + armInitial;
      this.Leg_Right_1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.05F * limbSwingAmount + legInitial;
      this.Leg_Left_1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.05F * limbSwingAmount + legInitial;
   }
}
