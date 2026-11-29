package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelSightwalker extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer head;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer LeftLeg_r1;
   private final ModelRenderer LeftLeg_r2;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg_r3;
   private final ModelRenderer LeftLeg_r4;

   public ModelSightwalker() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 16, -6.0F, -17.5F, -4.5F, 3, 7, 9, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 16, 3.0F, -17.5F, -4.5F, 3, 7, 9, 0.0F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -19.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(4.9F, -16.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 38, 15, 2.6F, 27.0F, -1.5F, 3, 14, 3, -0.3F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 48, 6, 2.1F, 39.0F, -2.0F, 4, 1, 4, -0.3F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 48, 6, 2.1F, 33.0F, -2.0F, 4, 1, 4, -0.3F, true));
      this.LeftLeg_r1 = new ModelRenderer(this);
      this.LeftLeg_r1.func_78793_a(1.6F, 17.0F, 0.0F);
      this.LeftLeg.func_78792_a(this.LeftLeg_r1);
      this.setRotationAngle(this.LeftLeg_r1, 0.0F, 0.0F, -0.0873F);
      this.LeftLeg_r1.field_78804_l.add(new ModelBox(this.LeftLeg_r1, 48, 0, -0.5F, 2.0F, -2.0F, 4, 1, 4, -0.15F, true));
      this.LeftLeg_r1.field_78804_l.add(new ModelBox(this.LeftLeg_r1, 48, 0, -0.5F, -4.0F, -2.0F, 4, 1, 4, -0.15F, true));
      this.LeftLeg_r1.field_78804_l.add(new ModelBox(this.LeftLeg_r1, 48, 0, -0.5F, 7.0F, -2.0F, 4, 1, 4, -0.15F, true));
      this.LeftLeg_r1.field_78804_l.add(new ModelBox(this.LeftLeg_r1, 52, 11, 0.0F, -7.0F, -1.5F, 3, 18, 3, -0.15F, true));
      this.LeftLeg_r2 = new ModelRenderer(this);
      this.LeftLeg_r2.func_78793_a(2.5F, 6.0F, 0.0F);
      this.LeftLeg.func_78792_a(this.LeftLeg_r2);
      this.setRotationAngle(this.LeftLeg_r2, 0.0F, 0.0F, -0.2618F);
      this.LeftLeg_r2.field_78804_l.add(new ModelBox(this.LeftLeg_r2, 35, 3, -3.0F, 1.0F, -2.0F, 4, 1, 4, 0.0F, true));
      this.LeftLeg_r2.field_78804_l.add(new ModelBox(this.LeftLeg_r2, 25, 17, -2.5F, -7.0F, -1.5F, 3, 12, 3, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-4.9F, -16.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 38, 15, -5.6F, 27.0F, -1.5F, 3, 14, 3, -0.3F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 48, 6, -6.1F, 39.0F, -2.0F, 4, 1, 4, -0.3F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 48, 6, -6.1F, 33.0F, -2.0F, 4, 1, 4, -0.3F, false));
      this.LeftLeg_r3 = new ModelRenderer(this);
      this.LeftLeg_r3.func_78793_a(-1.6F, 17.0F, 0.0F);
      this.RightLeg.func_78792_a(this.LeftLeg_r3);
      this.setRotationAngle(this.LeftLeg_r3, 0.0F, 0.0F, 0.0873F);
      this.LeftLeg_r3.field_78804_l.add(new ModelBox(this.LeftLeg_r3, 48, 0, -3.5F, 2.0F, -2.0F, 4, 1, 4, -0.15F, false));
      this.LeftLeg_r3.field_78804_l.add(new ModelBox(this.LeftLeg_r3, 48, 0, -3.5F, -4.0F, -2.0F, 4, 1, 4, -0.15F, false));
      this.LeftLeg_r3.field_78804_l.add(new ModelBox(this.LeftLeg_r3, 48, 0, -3.5F, 7.0F, -2.0F, 4, 1, 4, -0.15F, false));
      this.LeftLeg_r3.field_78804_l.add(new ModelBox(this.LeftLeg_r3, 52, 11, -3.0F, -7.0F, -1.5F, 3, 18, 3, -0.15F, false));
      this.LeftLeg_r4 = new ModelRenderer(this);
      this.LeftLeg_r4.func_78793_a(-2.5F, 6.0F, 0.0F);
      this.RightLeg.func_78792_a(this.LeftLeg_r4);
      this.setRotationAngle(this.LeftLeg_r4, 0.0F, 0.0F, 0.2618F);
      this.LeftLeg_r4.field_78804_l.add(new ModelBox(this.LeftLeg_r4, 35, 3, -1.0F, 1.0F, -2.0F, 4, 1, 4, 0.0F, false));
      this.LeftLeg_r4.field_78804_l.add(new ModelBox(this.LeftLeg_r4, 25, 17, -0.5F, -7.0F, -1.5F, 3, 12, 3, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.9662F + (float)Math.PI) * 0.5F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78808_h = 0.5F * MathHelper.func_76134_b(limbSwing * 0.9662F + (float)Math.PI) * 1.1F * limbSwingAmount * 0.5F;
      this.RightLeg.field_78795_f = MathHelper.func_76126_a(limbSwing * 0.9662F + (float)Math.PI) * 0.5F * limbSwingAmount * 0.5F;
      this.RightLeg.field_78808_h = 0.5F * MathHelper.func_76126_a(limbSwing * 0.9662F + (float)Math.PI) * 1.1F * limbSwingAmount * 0.5F;
   }
}
