package xol.lostinfinity.mob.model.murk;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.murk.EntityScreamer;

public class ModelScreamer extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer WingLeft;
   private final ModelRenderer WingRight;
   private final ModelRenderer Pincer1;
   private final ModelRenderer Body_r1;
   private final ModelRenderer Body_r2;
   private final ModelRenderer Pincer2;
   private final ModelRenderer Body_r3;
   private final ModelRenderer Body_r4;
   private final ModelRenderer Pincer3;
   private final ModelRenderer Body_r5;
   private final ModelRenderer Body_r6;
   private final ModelRenderer ArmLeft;
   private final ModelRenderer Body_r7;
   private final ModelRenderer Body_r8;
   private final ModelRenderer Body_r9;
   private final ModelRenderer ArmRight;
   private final ModelRenderer Body_r10;
   private final ModelRenderer Body_r11;
   private final ModelRenderer Body_r12;

   public ModelScreamer() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 14.0F, 5.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -6.0F, -6.0F, -10.0F, 12, 9, 20, 0.0F, false));
      this.WingLeft = new ModelRenderer(this);
      this.WingLeft.func_78793_a(6.0F, 1.0F, 0.0F);
      this.Body.func_78792_a(this.WingLeft);
      this.WingLeft.field_78804_l.add(new ModelBox(this.WingLeft, 22, 43, 0.0F, 0.0F, -10.0F, 33, 1, 20, 0.0F, false));
      this.WingRight = new ModelRenderer(this);
      this.WingRight.func_78793_a(-6.0F, 1.0F, 0.0F);
      this.Body.func_78792_a(this.WingRight);
      this.WingRight.field_78804_l.add(new ModelBox(this.WingRight, 22, 43, -33.0F, 0.0F, -10.0F, 33, 1, 20, 0.0F, true));
      this.Pincer1 = new ModelRenderer(this);
      this.Pincer1.func_78793_a(0.0F, -6.0F, 5.0F);
      this.Body.func_78792_a(this.Pincer1);
      this.Pincer1.field_78804_l.add(new ModelBox(this.Pincer1, 96, 0, -4.0F, -9.0F, -4.0F, 8, 9, 8, 0.0F, false));
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(0.0F, -13.5F, 0.0F);
      this.Pincer1.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.5236F, 0.0F, 0.0F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 46, 0, -4.0F, -4.5F, -7.0F, 8, 11, 8, -0.2F, false));
      this.Body_r2 = new ModelRenderer(this);
      this.Body_r2.func_78793_a(0.0F, -5.5F, 0.0F);
      this.Pincer1.func_78792_a(this.Body_r2);
      this.setRotationAngle(this.Body_r2, 0.7854F, 0.0F, 0.0F);
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 118, 18, -4.0F, -32.0F, 6.0F, 3, 12, 2, -0.5F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 118, 18, 1.0F, -32.0F, 6.0F, 3, 12, 2, -0.5F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 71, 12, -4.0F, -21.0F, 0.0F, 8, 12, 8, -0.5F, false));
      this.Pincer2 = new ModelRenderer(this);
      this.Pincer2.func_78793_a(-3.0F, -3.0F, 4.0F);
      this.Body.func_78792_a(this.Pincer2);
      this.setRotationAngle(this.Pincer2, 0.0F, 0.0F, -0.9599F);
      this.Pincer2.field_78804_l.add(new ModelBox(this.Pincer2, 96, 0, -4.0F, -9.0F, -4.0F, 8, 9, 8, 0.0F, false));
      this.Body_r3 = new ModelRenderer(this);
      this.Body_r3.func_78793_a(0.0F, -13.5F, 0.0F);
      this.Pincer2.func_78792_a(this.Body_r3);
      this.setRotationAngle(this.Body_r3, 0.5236F, 0.0F, 0.0F);
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 46, 0, -4.0F, -4.5F, -7.0F, 8, 11, 8, -0.2F, false));
      this.Body_r4 = new ModelRenderer(this);
      this.Body_r4.func_78793_a(0.0F, -5.5F, 0.0F);
      this.Pincer2.func_78792_a(this.Body_r4);
      this.setRotationAngle(this.Body_r4, 0.7854F, 0.0F, 0.0F);
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 118, 18, -4.0F, -32.0F, 6.0F, 3, 12, 2, -0.5F, false));
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 118, 18, 1.0F, -32.0F, 6.0F, 3, 12, 2, -0.5F, false));
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 71, 12, -4.0F, -21.0F, 0.0F, 8, 12, 8, -0.5F, false));
      this.Pincer3 = new ModelRenderer(this);
      this.Pincer3.func_78793_a(3.0F, -3.0F, 4.0F);
      this.Body.func_78792_a(this.Pincer3);
      this.setRotationAngle(this.Pincer3, 0.0F, 0.0F, 0.9599F);
      this.Pincer3.field_78804_l.add(new ModelBox(this.Pincer3, 96, 0, -4.0F, -9.0F, -4.0F, 8, 9, 8, 0.0F, true));
      this.Body_r5 = new ModelRenderer(this);
      this.Body_r5.func_78793_a(0.0F, -13.5F, 0.0F);
      this.Pincer3.func_78792_a(this.Body_r5);
      this.setRotationAngle(this.Body_r5, 0.5236F, 0.0F, 0.0F);
      this.Body_r5.field_78804_l.add(new ModelBox(this.Body_r5, 46, 0, -4.0F, -4.5F, -7.0F, 8, 11, 8, -0.2F, true));
      this.Body_r6 = new ModelRenderer(this);
      this.Body_r6.func_78793_a(0.0F, -5.5F, 0.0F);
      this.Pincer3.func_78792_a(this.Body_r6);
      this.setRotationAngle(this.Body_r6, 0.7854F, 0.0F, 0.0F);
      this.Body_r6.field_78804_l.add(new ModelBox(this.Body_r6, 118, 18, 1.0F, -32.0F, 6.0F, 3, 12, 2, -0.5F, true));
      this.Body_r6.field_78804_l.add(new ModelBox(this.Body_r6, 118, 18, -4.0F, -32.0F, 6.0F, 3, 12, 2, -0.5F, true));
      this.Body_r6.field_78804_l.add(new ModelBox(this.Body_r6, 71, 12, -4.0F, -21.0F, 0.0F, 8, 12, 8, -0.5F, true));
      this.ArmLeft = new ModelRenderer(this);
      this.ArmLeft.func_78793_a(5.5F, 2.5F, 0.0F);
      this.Body.func_78792_a(this.ArmLeft);
      this.setRotationAngle(this.ArmLeft, -1.7453F, 0.0F, 0.6109F);
      this.Body_r7 = new ModelRenderer(this);
      this.Body_r7.func_78793_a(2.0F, -1.0F, 0.0F);
      this.ArmLeft.func_78792_a(this.Body_r7);
      this.setRotationAngle(this.Body_r7, 0.0F, 0.0F, -0.2182F);
      this.Body_r7.field_78804_l.add(new ModelBox(this.Body_r7, 0, 34, 8.0F, 0.5F, -1.0F, 3, 28, 2, 0.0F, false));
      this.Body_r8 = new ModelRenderer(this);
      this.Body_r8.func_78793_a(2.0F, -1.0F, 0.0F);
      this.ArmLeft.func_78792_a(this.Body_r8);
      this.setRotationAngle(this.Body_r8, 0.0F, 0.0F, 0.1745F);
      this.Body_r8.field_78804_l.add(new ModelBox(this.Body_r8, 11, 35, 5.0F, -2.5F, -1.0F, 3, 27, 2, 0.0F, false));
      this.Body_r9 = new ModelRenderer(this);
      this.Body_r9.func_78793_a(2.0F, -1.0F, 0.0F);
      this.ArmLeft.func_78792_a(this.Body_r9);
      this.setRotationAngle(this.Body_r9, 0.0F, 0.0F, -0.2618F);
      this.Body_r9.field_78804_l.add(new ModelBox(this.Body_r9, 15, 30, -4.0F, -1.5F, -1.5F, 9, 2, 3, 0.0F, false));
      this.Body_r9.field_78804_l.add(new ModelBox(this.Body_r9, 40, 29, 4.0F, -2.5F, -2.5F, 7, 4, 5, 0.0F, false));
      this.ArmRight = new ModelRenderer(this);
      this.ArmRight.func_78793_a(-4.5F, 2.5F, 0.0F);
      this.Body.func_78792_a(this.ArmRight);
      this.setRotationAngle(this.ArmRight, -1.7453F, 0.0F, -0.6109F);
      this.Body_r10 = new ModelRenderer(this);
      this.Body_r10.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.ArmRight.func_78792_a(this.Body_r10);
      this.setRotationAngle(this.Body_r10, 0.0F, 0.0F, 0.2182F);
      this.Body_r10.field_78804_l.add(new ModelBox(this.Body_r10, 0, 34, -11.0F, 0.5F, -1.0F, 3, 28, 2, 0.0F, true));
      this.Body_r11 = new ModelRenderer(this);
      this.Body_r11.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.ArmRight.func_78792_a(this.Body_r11);
      this.setRotationAngle(this.Body_r11, 0.0F, 0.0F, -0.1745F);
      this.Body_r11.field_78804_l.add(new ModelBox(this.Body_r11, 11, 35, -8.0F, -2.5F, -1.0F, 3, 27, 2, 0.0F, true));
      this.Body_r12 = new ModelRenderer(this);
      this.Body_r12.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.ArmRight.func_78792_a(this.Body_r12);
      this.setRotationAngle(this.Body_r12, 0.0F, 0.0F, 0.2618F);
      this.Body_r12.field_78804_l.add(new ModelBox(this.Body_r12, 15, 30, -5.0F, -1.5F, -1.5F, 9, 2, 3, 0.0F, true));
      this.Body_r12.field_78804_l.add(new ModelBox(this.Body_r12, 40, 29, -11.0F, -2.5F, -2.5F, 7, 4, 5, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float wingSpeed = 2.5F;
      float wingRange = 0.12F;
      float armSpeed = 0.15F;
      float armRangeZ = 0.1F;
      float armRangeY = 0.15F;
      float armInitial = 0.61F;
      float pincerInitial = 0.61F - this.Body.field_78795_f;
      this.WingLeft.field_78808_h = MathHelper.func_76134_b(ageInTicks * wingSpeed) * wingRange;
      this.WingRight.field_78808_h = MathHelper.func_76134_b(ageInTicks * wingSpeed + (float)Math.PI) * wingRange;
      this.ArmLeft.field_78808_h = MathHelper.func_76134_b(ageInTicks * armSpeed) * armRangeZ + armInitial;
      this.ArmRight.field_78808_h = MathHelper.func_76134_b(ageInTicks * armSpeed + (float)Math.PI) * armRangeZ - armInitial;
      this.ArmLeft.field_78796_g = MathHelper.func_76134_b(ageInTicks * armSpeed) * armRangeY;
      this.ArmRight.field_78796_g = MathHelper.func_76134_b(ageInTicks * armSpeed + (float)Math.PI) * armRangeY;
      int ageInTicksInt = (int)ageInTicks;
      EntityScreamer screamer = (EntityScreamer)entityIn;
      if (screamer.isPincerMoving()) {
         this.flexPincer(screamer);
         if (this.Pincer3.field_78795_f <= 0.0F) {
            screamer.setPincerMoving(false);
            screamer.setPincerMovingUp(false);
         } else if (this.Pincer3.field_78795_f >= pincerInitial) {
            screamer.setPincerMovingUp(true);
         }
      } else if (ageInTicksInt % 100 == 0 && ThreadLocalRandom.current().nextBoolean()) {
         screamer.setPincerMoving(true);
         this.flexPincer(screamer);
      }

      if (entityIn.field_70181_x > (double)0.0F) {
         if (this.Body.field_78795_f > -0.4F) {
            ModelRenderer var10000 = this.Body;
            var10000.field_78795_f -= 0.05F;
         }
      } else if (entityIn.field_70181_x < (double)0.0F) {
         if (this.Body.field_78795_f < 0.4F) {
            ModelRenderer var17 = this.Body;
            var17.field_78795_f += 0.05F;
         }
      } else if (this.Body.field_78795_f > 0.0F) {
         ModelRenderer var18 = this.Body;
         var18.field_78795_f -= 0.05F;
      } else if (this.Body.field_78795_f < 0.0F) {
         ModelRenderer var19 = this.Body;
         var19.field_78795_f += 0.05F;
      }

   }

   private void flexPincer(EntityScreamer entityIn) {
      if (entityIn.isPincerMovingUp()) {
         ModelRenderer var10000 = this.Pincer2;
         var10000.field_78795_f -= 0.003F;
         var10000 = this.Pincer1;
         var10000.field_78795_f -= 0.003F;
         var10000 = this.Pincer3;
         var10000.field_78795_f -= 0.003F;
      } else {
         ModelRenderer var4 = this.Pincer2;
         var4.field_78795_f += 0.005F;
         var4 = this.Pincer1;
         var4.field_78795_f += 0.005F;
         var4 = this.Pincer3;
         var4.field_78795_f += 0.005F;
      }

   }
}
