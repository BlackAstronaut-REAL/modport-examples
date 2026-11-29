package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGlangler extends ModelBase {
   private final ModelRenderer head;
   private final ModelRenderer angler5_r1;
   private final ModelRenderer angler2_r1;
   private final ModelRenderer angler1_r1;
   private final ModelRenderer mouth;
   private final ModelRenderer tooth1_r1;
   private final ModelRenderer body;
   private final ModelRenderer backcrystal_r1;
   private final ModelRenderer leg_back_right;
   private final ModelRenderer leg_back_left;
   private final ModelRenderer leg_front_right;
   private final ModelRenderer leg_front_left;

   public ModelGlangler() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 6.0F, -7.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 60, 7, -5.0F, -4.0F, -11.0F, 10, 5, 12, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 92, 15, -3.0F, -6.0F, -11.0F, 6, 2, 12, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 95, 53, -1.0F, -10.5F, -13.0F, 2, 2, 3, -0.2F, false));
      this.angler5_r1 = new ModelRenderer(this);
      this.angler5_r1.func_78793_a(0.0F, -8.0F, -5.0F);
      this.head.func_78792_a(this.angler5_r1);
      this.setRotationAngle(this.angler5_r1, 0.3491F, 0.0F, 0.0F);
      this.angler5_r1.field_78804_l.add(new ModelBox(this.angler5_r1, 107, 55, -2.0F, -6.0F, -12.0F, 4, 4, 4, -0.4F, false));
      this.angler5_r1.field_78804_l.add(new ModelBox(this.angler5_r1, 89, 47, -1.0F, -5.0F, -9.0F, 2, 2, 3, -0.3F, false));
      this.angler2_r1 = new ModelRenderer(this);
      this.angler2_r1.func_78793_a(0.0F, -8.0F, -5.0F);
      this.head.func_78792_a(this.angler2_r1);
      this.setRotationAngle(this.angler2_r1, -0.3491F, 0.0F, 0.0F);
      this.angler2_r1.field_78804_l.add(new ModelBox(this.angler2_r1, 82, 53, -1.0F, -0.5F, -6.0F, 2, 2, 3, -0.1F, false));
      this.angler1_r1 = new ModelRenderer(this);
      this.angler1_r1.func_78793_a(0.0F, -8.0F, -5.0F);
      this.head.func_78792_a(this.angler1_r1);
      this.setRotationAngle(this.angler1_r1, -0.5236F, 0.0F, 0.0F);
      this.angler1_r1.field_78804_l.add(new ModelBox(this.angler1_r1, 69, 52, -1.0F, 0.0F, -3.0F, 2, 2, 8, 0.0F, false));
      this.mouth = new ModelRenderer(this);
      this.mouth.func_78793_a(0.0F, 0.5F, -1.0F);
      this.head.func_78792_a(this.mouth);
      this.tooth1_r1 = new ModelRenderer(this);
      this.tooth1_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.mouth.func_78792_a(this.tooth1_r1);
      this.setRotationAngle(this.tooth1_r1, 0.2182F, 0.0F, 0.0F);
      this.tooth1_r1.field_78804_l.add(new ModelBox(this.tooth1_r1, 94, 11, 2.8F, -2.5F, -10.1F, 1, 5, 1, 0.0F, false));
      this.tooth1_r1.field_78804_l.add(new ModelBox(this.tooth1_r1, 74, 31, -4.0F, 0.5F, -10.0F, 8, 3, 12, 0.0F, false));
      this.tooth1_r1.field_78804_l.add(new ModelBox(this.tooth1_r1, 94, 11, -3.8F, -2.5F, -10.1F, 1, 5, 1, 0.0F, false));
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 5.0F, -3.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 1, 1, -8.0F, -6.0F, -4.0F, 16, 14, 26, 0.02F, false));
      this.backcrystal_r1 = new ModelRenderer(this);
      this.backcrystal_r1.func_78793_a(0.0F, -9.0F, 3.0F);
      this.body.func_78792_a(this.backcrystal_r1);
      this.setRotationAngle(this.backcrystal_r1, 0.0F, 0.0F, 0.7854F);
      this.backcrystal_r1.field_78804_l.add(new ModelBox(this.backcrystal_r1, 1, 1, -1.0F, -1.0F, 12.0F, 6, 6, 6, 0.0F, false));
      this.backcrystal_r1.field_78804_l.add(new ModelBox(this.backcrystal_r1, 1, 1, -1.0F, -1.0F, 4.0F, 6, 6, 6, 0.0F, false));
      this.backcrystal_r1.field_78804_l.add(new ModelBox(this.backcrystal_r1, 1, 1, -1.0F, -1.0F, -4.0F, 6, 6, 6, 0.0F, false));
      this.leg_back_right = new ModelRenderer(this);
      this.leg_back_right.func_78793_a(6.0F, 16.0F, 17.0F);
      this.leg_back_right.field_78804_l.add(new ModelBox(this.leg_back_right, 21, 45, -14.0F, -3.0F, -4.0F, 5, 11, 5, 0.0F, false));
      this.leg_back_left = new ModelRenderer(this);
      this.leg_back_left.func_78793_a(-6.0F, 16.0F, 17.0F);
      this.leg_back_left.field_78804_l.add(new ModelBox(this.leg_back_left, 21, 45, 9.0F, -3.0F, -4.0F, 5, 11, 5, 0.0F, false));
      this.leg_front_right = new ModelRenderer(this);
      this.leg_front_right.func_78793_a(-6.0F, 12.0F, -3.0F);
      this.leg_front_right.field_78804_l.add(new ModelBox(this.leg_front_right, 41, 42, -2.0F, -2.0F, -3.0F, 6, 14, 6, 0.0F, false));
      this.leg_front_left = new ModelRenderer(this);
      this.leg_front_left.func_78793_a(6.0F, 12.0F, -3.0F);
      this.leg_front_left.field_78804_l.add(new ModelBox(this.leg_front_left, 41, 42, -4.0F, -2.0F, -3.0F, 6, 14, 6, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.8F + (float)Math.sin((double)f2 * 0.05));
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.leg_back_right.func_78785_a(f5);
      this.leg_back_left.func_78785_a(f5);
      this.leg_front_right.func_78785_a(f5);
      this.leg_front_left.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.mouth.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.05F) * 0.35F + 0.2F;
      this.leg_back_right.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.leg_back_left.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.leg_front_right.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.leg_front_left.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
   }
}
