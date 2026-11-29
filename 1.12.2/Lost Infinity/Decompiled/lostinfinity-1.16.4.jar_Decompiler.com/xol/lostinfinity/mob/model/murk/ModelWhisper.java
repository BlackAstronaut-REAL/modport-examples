package xol.lostinfinity.mob.model.murk;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.murk.EntityWhisper;

public class ModelWhisper extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Leg1;
   private final ModelRenderer Body_r1;
   private final ModelRenderer Body_r2;
   private final ModelRenderer Body_r3;
   private final ModelRenderer Leg2;
   private final ModelRenderer Body_r4;
   private final ModelRenderer Body_r5;
   private final ModelRenderer Body_r6;
   private final ModelRenderer Leg3;
   private final ModelRenderer Body_r7;
   private final ModelRenderer Body_r8;
   private final ModelRenderer Body_r9;
   private final ModelRenderer Leg4;
   private final ModelRenderer Body_r10;
   private final ModelRenderer Body_r11;
   private final ModelRenderer Body_r12;

   public ModelWhisper() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.25F, 11.25F, 5.75F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -6.25F, -12.25F, -10.75F, 12, 9, 20, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 22, 38, -6.25F, -6.25F, -10.75F, 12, 4, 9, -0.1F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 22, 51, -6.25F, -6.25F, 0.25F, 12, 4, 9, -0.1F, false));
      this.Leg1 = new ModelRenderer(this);
      this.Leg1.func_78793_a(4.5F, 0.5F, -2.0F);
      this.setRotationAngle(this.Leg1, 0.0F, 0.3491F, 0.0F);
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg1.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.0F, 0.0F, -0.2182F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 34, 8.0F, 0.5F, -1.0F, 3, 28, 2, 0.0F, false));
      this.Body_r2 = new ModelRenderer(this);
      this.Body_r2.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg1.func_78792_a(this.Body_r2);
      this.setRotationAngle(this.Body_r2, 0.0F, 0.0F, 0.1745F);
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 11, 35, 5.0F, -2.5F, -1.0F, 3, 27, 2, 0.0F, false));
      this.Body_r3 = new ModelRenderer(this);
      this.Body_r3.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg1.func_78792_a(this.Body_r3);
      this.setRotationAngle(this.Body_r3, 0.0F, 0.0F, -0.2618F);
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 15, 30, -4.0F, -1.5F, -1.5F, 9, 2, 3, 0.0F, false));
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 40, 29, 4.0F, -2.5F, -2.5F, 7, 4, 5, 0.0F, false));
      this.Leg2 = new ModelRenderer(this);
      this.Leg2.func_78793_a(-4.5F, 0.5F, -2.0F);
      this.setRotationAngle(this.Leg2, 0.0F, -0.3491F, 0.0F);
      this.Body_r4 = new ModelRenderer(this);
      this.Body_r4.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg2.func_78792_a(this.Body_r4);
      this.setRotationAngle(this.Body_r4, 0.0F, 0.0F, 0.2182F);
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 0, 34, -11.0F, 0.5F, -1.0F, 3, 28, 2, 0.0F, true));
      this.Body_r5 = new ModelRenderer(this);
      this.Body_r5.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg2.func_78792_a(this.Body_r5);
      this.setRotationAngle(this.Body_r5, 0.0F, 0.0F, -0.1745F);
      this.Body_r5.field_78804_l.add(new ModelBox(this.Body_r5, 11, 35, -8.0F, -2.5F, -1.0F, 3, 27, 2, 0.0F, true));
      this.Body_r6 = new ModelRenderer(this);
      this.Body_r6.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg2.func_78792_a(this.Body_r6);
      this.setRotationAngle(this.Body_r6, 0.0F, 0.0F, 0.2618F);
      this.Body_r6.field_78804_l.add(new ModelBox(this.Body_r6, 15, 30, -5.0F, -1.5F, -1.5F, 9, 2, 3, 0.0F, true));
      this.Body_r6.field_78804_l.add(new ModelBox(this.Body_r6, 40, 29, -11.0F, -2.5F, -2.5F, 7, 4, 5, 0.0F, true));
      this.Leg3 = new ModelRenderer(this);
      this.Leg3.func_78793_a(4.5F, 0.5F, 12.0F);
      this.setRotationAngle(this.Leg3, 0.0F, -0.3491F, 0.0F);
      this.Body_r7 = new ModelRenderer(this);
      this.Body_r7.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg3.func_78792_a(this.Body_r7);
      this.setRotationAngle(this.Body_r7, 0.0F, 0.0F, -0.2182F);
      this.Body_r7.field_78804_l.add(new ModelBox(this.Body_r7, 0, 34, 8.0F, 0.5F, -1.0F, 3, 28, 2, 0.0F, false));
      this.Body_r8 = new ModelRenderer(this);
      this.Body_r8.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg3.func_78792_a(this.Body_r8);
      this.setRotationAngle(this.Body_r8, 0.0F, 0.0F, 0.1745F);
      this.Body_r8.field_78804_l.add(new ModelBox(this.Body_r8, 11, 35, 5.0F, -2.5F, -1.0F, 3, 27, 2, 0.0F, false));
      this.Body_r9 = new ModelRenderer(this);
      this.Body_r9.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg3.func_78792_a(this.Body_r9);
      this.setRotationAngle(this.Body_r9, 0.0F, 0.0F, -0.2618F);
      this.Body_r9.field_78804_l.add(new ModelBox(this.Body_r9, 15, 30, -4.0F, -1.5F, -1.5F, 9, 2, 3, 0.0F, false));
      this.Body_r9.field_78804_l.add(new ModelBox(this.Body_r9, 40, 29, 4.0F, -2.5F, -2.5F, 7, 4, 5, 0.0F, false));
      this.Leg4 = new ModelRenderer(this);
      this.Leg4.func_78793_a(-4.5F, 0.5F, 12.0F);
      this.setRotationAngle(this.Leg4, 0.0F, 0.3491F, 0.0F);
      this.Body_r10 = new ModelRenderer(this);
      this.Body_r10.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg4.func_78792_a(this.Body_r10);
      this.setRotationAngle(this.Body_r10, 0.0F, 0.0F, 0.2182F);
      this.Body_r10.field_78804_l.add(new ModelBox(this.Body_r10, 0, 34, -11.0F, 0.5F, -1.0F, 3, 28, 2, 0.0F, true));
      this.Body_r11 = new ModelRenderer(this);
      this.Body_r11.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg4.func_78792_a(this.Body_r11);
      this.setRotationAngle(this.Body_r11, 0.0F, 0.0F, -0.1745F);
      this.Body_r11.field_78804_l.add(new ModelBox(this.Body_r11, 11, 35, -8.0F, -2.5F, -1.0F, 3, 27, 2, 0.0F, true));
      this.Body_r12 = new ModelRenderer(this);
      this.Body_r12.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg4.func_78792_a(this.Body_r12);
      this.setRotationAngle(this.Body_r12, 0.0F, 0.0F, 0.2618F);
      this.Body_r12.field_78804_l.add(new ModelBox(this.Body_r12, 15, 30, -5.0F, -1.5F, -1.5F, 9, 2, 3, 0.0F, true));
      this.Body_r12.field_78804_l.add(new ModelBox(this.Body_r12, 40, 29, -11.0F, -2.5F, -2.5F, 7, 4, 5, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.Leg1.func_78785_a(f5);
      this.Leg2.func_78785_a(f5);
      this.Leg3.func_78785_a(f5);
      this.Leg4.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      EntityWhisper whisper = (EntityWhisper)entityIn;
      if (whisper.isSacrificed()) {
         float shakeSpeed = 2.5F;
         float shakeRange = 0.15F;
         this.Leg1.field_78795_f = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg1.field_78796_g = MathHelper.func_76126_a(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg1.field_78808_h = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg2.field_78795_f = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg2.field_78796_g = MathHelper.func_76126_a(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg2.field_78808_h = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg3.field_78795_f = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg3.field_78796_g = MathHelper.func_76126_a(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg3.field_78808_h = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg4.field_78795_f = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg4.field_78796_g = MathHelper.func_76126_a(ageInTicks * shakeSpeed) * shakeRange;
         this.Leg4.field_78808_h = MathHelper.func_76134_b(ageInTicks * shakeSpeed) * shakeRange;
      } else {
         this.Body.field_78795_f = -MathHelper.func_76126_a(limbSwing * 0.1662F + (float)Math.PI) * limbSwingAmount * 0.3F;
         this.Leg3.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.3662F + (float)Math.PI) * limbSwingAmount * 0.5F;
         this.Leg3.field_78808_h = 0.8F * MathHelper.func_76134_b(limbSwing * 0.2662F + (float)Math.PI) * limbSwingAmount * 0.5F;
         this.Leg1.field_78795_f = MathHelper.func_76126_a(limbSwing * 0.3662F + (float)Math.PI) * limbSwingAmount * 0.5F;
         this.Leg1.field_78808_h = 0.8F * MathHelper.func_76126_a(limbSwing * 0.2662F + (float)Math.PI) * limbSwingAmount * 0.5F;
         this.Leg4.field_78795_f = this.Leg3.field_78795_f;
         this.Leg4.field_78808_h = -this.Leg3.field_78808_h;
         this.Leg2.field_78795_f = this.Leg1.field_78795_f;
         this.Leg2.field_78808_h = -this.Leg1.field_78808_h;
      }
   }
}
