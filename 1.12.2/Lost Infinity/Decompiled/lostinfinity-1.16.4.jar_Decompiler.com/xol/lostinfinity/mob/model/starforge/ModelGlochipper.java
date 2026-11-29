package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGlochipper extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer mainbody_r1;
   private final ModelRenderer mainbody_r2;
   private final ModelRenderer wing_right;
   private final ModelRenderer cube_r1;
   private final ModelRenderer wing_left;
   private final ModelRenderer cube_r2;
   private final ModelRenderer leg_right;
   private final ModelRenderer cube_r3;
   private final ModelRenderer leg_left;
   private final ModelRenderer cube_r4;
   private final ModelRenderer arm_right;
   private final ModelRenderer cube_r5;
   private final ModelRenderer arm_right2;
   private final ModelRenderer cube_r6;
   private final ModelRenderer arm_left;
   private final ModelRenderer cube_r7;
   private final ModelRenderer arm_left2;
   private final ModelRenderer cube_r8;
   private final ModelRenderer head;

   public ModelGlochipper() {
      this.field_78090_t = 32;
      this.field_78089_u = 16;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 18.0F, 1.5F);
      this.mainbody_r1 = new ModelRenderer(this);
      this.mainbody_r1.func_78793_a(-1.0F, -2.0F, 2.0F);
      this.body.func_78792_a(this.mainbody_r1);
      this.setRotationAngle(this.mainbody_r1, 0.4363F, 0.0F, 0.0F);
      this.mainbody_r1.field_78804_l.add(new ModelBox(this.mainbody_r1, 20, 0, -1.0F, -2.0F, -1.5F, 4, 6, 2, 0.0F, false));
      this.mainbody_r2 = new ModelRenderer(this);
      this.mainbody_r2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78792_a(this.mainbody_r2);
      this.setRotationAngle(this.mainbody_r2, 0.4363F, 0.0F, 0.0F);
      this.mainbody_r2.field_78804_l.add(new ModelBox(this.mainbody_r2, 5, 5, -3.0F, -4.0F, -1.5F, 6, 8, 3, 0.0F, false));
      this.wing_right = new ModelRenderer(this);
      this.wing_right.func_78793_a(-1.0F, -2.0F, 2.0F);
      this.body.func_78792_a(this.wing_right);
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.wing_right.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.4363F, 0.0F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 24, 9, -4.0F, -1.0F, 0.5F, 3, 3, 1, 0.9F, false));
      this.wing_left = new ModelRenderer(this);
      this.wing_left.func_78793_a(1.0F, -2.0F, 2.0F);
      this.body.func_78792_a(this.wing_left);
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.wing_left.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, 0.4363F, 0.0F, 0.0F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 24, 9, 1.0F, -1.0F, 0.5F, 3, 3, 1, 0.9F, true));
      this.leg_right = new ModelRenderer(this);
      this.leg_right.func_78793_a(-2.5F, 21.0F, 2.5F);
      this.leg_right.field_78804_l.add(new ModelBox(this.leg_right, 0, 5, -2.5F, -1.0F, -0.5F, 1, 4, 1, -0.25F, false));
      this.cube_r3 = new ModelRenderer(this);
      this.cube_r3.func_78793_a(-2.0F, 0.0F, 0.0F);
      this.leg_right.func_78792_a(this.cube_r3);
      this.setRotationAngle(this.cube_r3, 0.0F, 0.0F, -1.0908F);
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 0, 5, 0.0F, -1.0F, -0.5F, 1, 3, 1, -0.1F, false));
      this.leg_left = new ModelRenderer(this);
      this.leg_left.func_78793_a(2.5F, 21.0F, 2.5F);
      this.leg_left.field_78804_l.add(new ModelBox(this.leg_left, 0, 5, 1.5F, -1.0F, -0.5F, 1, 4, 1, -0.25F, true));
      this.cube_r4 = new ModelRenderer(this);
      this.cube_r4.func_78793_a(2.0F, 0.0F, 0.0F);
      this.leg_left.func_78792_a(this.cube_r4);
      this.setRotationAngle(this.cube_r4, 0.0F, 0.0F, 1.0908F);
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 0, 5, -1.0F, -1.0F, -0.5F, 1, 3, 1, -0.1F, true));
      this.arm_right = new ModelRenderer(this);
      this.arm_right.func_78793_a(-2.5F, 16.0F, 0.5F);
      this.setRotationAngle(this.arm_right, -0.7854F, 0.0F, 0.0F);
      this.arm_right.field_78804_l.add(new ModelBox(this.arm_right, 0, 11, -2.5F, -1.0F, -0.5F, 1, 4, 1, -0.25F, false));
      this.cube_r5 = new ModelRenderer(this);
      this.cube_r5.func_78793_a(-2.0F, 0.0F, 0.0F);
      this.arm_right.func_78792_a(this.cube_r5);
      this.setRotationAngle(this.cube_r5, 0.0F, 0.0F, -1.0908F);
      this.cube_r5.field_78804_l.add(new ModelBox(this.cube_r5, 0, 11, 0.0F, -1.0F, -0.5F, 1, 3, 1, -0.1F, false));
      this.arm_right2 = new ModelRenderer(this);
      this.arm_right2.func_78793_a(-2.5F, 18.0F, 1.5F);
      this.setRotationAngle(this.arm_right2, -0.7854F, 0.0F, 0.0F);
      this.arm_right2.field_78804_l.add(new ModelBox(this.arm_right2, 0, 11, -2.5F, -1.0F, -0.5F, 1, 4, 1, -0.25F, false));
      this.cube_r6 = new ModelRenderer(this);
      this.cube_r6.func_78793_a(-2.0F, 0.0F, 0.0F);
      this.arm_right2.func_78792_a(this.cube_r6);
      this.setRotationAngle(this.cube_r6, 0.0F, 0.0F, -1.0908F);
      this.cube_r6.field_78804_l.add(new ModelBox(this.cube_r6, 0, 11, 0.0F, -1.0F, -0.5F, 1, 3, 1, -0.1F, false));
      this.arm_left = new ModelRenderer(this);
      this.arm_left.func_78793_a(2.5F, 16.0F, 0.5F);
      this.setRotationAngle(this.arm_left, -0.7854F, 0.0F, 0.0F);
      this.arm_left.field_78804_l.add(new ModelBox(this.arm_left, 0, 11, 1.5F, -1.0F, -0.5F, 1, 4, 1, -0.25F, true));
      this.cube_r7 = new ModelRenderer(this);
      this.cube_r7.func_78793_a(2.0F, 0.0F, 0.0F);
      this.arm_left.func_78792_a(this.cube_r7);
      this.setRotationAngle(this.cube_r7, 0.0F, 0.0F, 1.0908F);
      this.cube_r7.field_78804_l.add(new ModelBox(this.cube_r7, 0, 11, -1.0F, -1.0F, -0.5F, 1, 3, 1, -0.1F, true));
      this.arm_left2 = new ModelRenderer(this);
      this.arm_left2.func_78793_a(2.5F, 18.0F, 1.5F);
      this.setRotationAngle(this.arm_left2, -0.7854F, 0.0F, 0.0F);
      this.arm_left2.field_78804_l.add(new ModelBox(this.arm_left2, 0, 11, 1.5F, -1.0F, -0.5F, 1, 4, 1, -0.25F, true));
      this.cube_r8 = new ModelRenderer(this);
      this.cube_r8.func_78793_a(2.0F, 0.0F, 0.0F);
      this.arm_left2.func_78792_a(this.cube_r8);
      this.setRotationAngle(this.cube_r8, 0.0F, 0.0F, 1.0908F);
      this.cube_r8.field_78804_l.add(new ModelBox(this.cube_r8, 0, 11, -1.0F, -1.0F, -0.5F, 1, 3, 1, -0.1F, true));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 15.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -2.0F, -2.0F, -2.5F, 4, 2, 3, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 14, 0, 0.0F, -1.0F, -2.5F, 1, 2, 1, -0.35F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 14, 0, -1.0F, -1.0F, -2.5F, 1, 2, 1, -0.35F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 14, 0, -1.0F, -1.0F, -2.5F, 1, 2, 1, -0.35F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body.func_78785_a(f5);
      this.leg_right.func_78785_a(f5);
      this.leg_left.func_78785_a(f5);
      this.arm_right.func_78785_a(f5);
      this.arm_right2.func_78785_a(f5);
      this.arm_left.func_78785_a(f5);
      this.arm_left2.func_78785_a(f5);
      this.head.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.wing_left.field_78796_g = MathHelper.func_76134_b(ageInTicks * 2.0F) * (float)Math.PI * 0.15F;
      this.wing_right.field_78796_g = -this.wing_left.field_78796_g;
      this.wing_left.field_78795_f = -0.436F;
      this.wing_right.field_78795_f = -0.436F;
      this.arm_right.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.3F) * 0.15F - 0.55F;
      this.arm_right2.field_78795_f = this.arm_right.field_78795_f;
      this.arm_left.field_78795_f = this.arm_right.field_78795_f;
      this.arm_left2.field_78795_f = this.arm_right.field_78795_f;
   }
}
