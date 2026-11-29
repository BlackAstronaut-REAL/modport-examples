package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityGrubber;

public class ModelGrubber extends ModelBase {
   private final ModelRenderer head;
   private final ModelRenderer HeadCageRight;
   private final ModelRenderer HeadCageLeft;
   private final ModelRenderer body0;
   private final ModelRenderer body1;
   private final ModelRenderer leg0;
   private final ModelRenderer leg1;
   private final ModelRenderer leg2;
   private final ModelRenderer leg3;
   private final ModelRenderer leg4;
   private final ModelRenderer leg5;
   private final ModelRenderer leg6;
   private final ModelRenderer leg7;

   public ModelGrubber() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 15.0F, -3.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 40, 5, -4.0F, -4.0F, -4.0F, 8, 8, 4, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 32, 30, -5.0F, -3.0F, -2.0F, 1, 1, 15, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 32, 30, 4.0F, -3.0F, -2.0F, 1, 1, 15, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 32, 30, 4.0F, 0.0F, -2.0F, 1, 1, 15, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 32, 30, -5.0F, 0.0F, -2.0F, 1, 1, 15, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 1, 12, -3.0F, -3.0F, -5.0F, 6, 6, 1, 0.0F, false));
      this.HeadCageRight = new ModelRenderer(this);
      this.HeadCageRight.func_78793_a(-4.0F, 0.0F, -4.0F);
      this.head.func_78792_a(this.HeadCageRight);
      this.HeadCageRight.field_78804_l.add(new ModelBox(this.HeadCageRight, 1, 0, 0.0F, -4.0F, -3.0F, 4, 8, 3, 0.0F, true));
      this.HeadCageLeft = new ModelRenderer(this);
      this.HeadCageLeft.func_78793_a(4.0F, 0.0F, -4.0F);
      this.head.func_78792_a(this.HeadCageLeft);
      this.HeadCageLeft.field_78804_l.add(new ModelBox(this.HeadCageLeft, 1, 0, -4.0F, -4.0F, -3.0F, 4, 8, 3, 0.0F, false));
      this.body0 = new ModelRenderer(this);
      this.body0.func_78793_a(0.0F, 20.0F, 0.0F);
      this.body0.field_78804_l.add(new ModelBox(this.body0, 0, 4, -5.0F, -3.0F, -3.0F, 10, 6, 20, 0.0F, false));
      this.body0.field_78804_l.add(new ModelBox(this.body0, 0, 32, -4.0F, -19.0F, -1.0F, 8, 16, 16, 0.0F, false));
      this.body1 = new ModelRenderer(this);
      this.body1.func_78793_a(0.0F, 15.0F, 9.0F);
      this.leg0 = new ModelRenderer(this);
      this.leg0.func_78793_a(-4.0F, 19.0F, 11.0F);
      this.setRotationAngle(this.leg0, 0.0F, 0.7854F, -0.4363F);
      this.leg0.field_78804_l.add(new ModelBox(this.leg0, 18, 0, -15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, true));
      this.leg1 = new ModelRenderer(this);
      this.leg1.func_78793_a(4.0F, 19.0F, 11.0F);
      this.setRotationAngle(this.leg1, 0.0F, -0.7854F, 0.4363F);
      this.leg1.field_78804_l.add(new ModelBox(this.leg1, 18, 0, -1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, false));
      this.leg2 = new ModelRenderer(this);
      this.leg2.func_78793_a(-4.0F, 19.0F, 6.0F);
      this.setRotationAngle(this.leg2, 0.0F, 0.2618F, -0.4363F);
      this.leg2.field_78804_l.add(new ModelBox(this.leg2, 18, 0, -15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, true));
      this.leg3 = new ModelRenderer(this);
      this.leg3.func_78793_a(4.0F, 19.0F, 6.0F);
      this.setRotationAngle(this.leg3, 0.0F, -0.2618F, 0.4363F);
      this.leg3.field_78804_l.add(new ModelBox(this.leg3, 18, 0, -1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, false));
      this.leg4 = new ModelRenderer(this);
      this.leg4.func_78793_a(-4.0F, 19.0F, 2.0F);
      this.setRotationAngle(this.leg4, 0.0F, -0.2618F, -0.4363F);
      this.leg4.field_78804_l.add(new ModelBox(this.leg4, 18, 0, -15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, true));
      this.leg5 = new ModelRenderer(this);
      this.leg5.func_78793_a(4.0F, 19.0F, 2.0F);
      this.setRotationAngle(this.leg5, 0.0F, 0.2618F, 0.4363F);
      this.leg5.field_78804_l.add(new ModelBox(this.leg5, 18, 0, -1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, false));
      this.leg6 = new ModelRenderer(this);
      this.leg6.func_78793_a(-4.0F, 19.0F, -1.0F);
      this.setRotationAngle(this.leg6, 0.0F, -0.7854F, -0.4363F);
      this.leg6.field_78804_l.add(new ModelBox(this.leg6, 18, 0, -15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, true));
      this.leg7 = new ModelRenderer(this);
      this.leg7.func_78793_a(4.0F, 19.0F, -1.0F);
      this.setRotationAngle(this.leg7, 0.0F, 0.7854F, 0.4363F);
      this.leg7.field_78804_l.add(new ModelBox(this.leg7, 18, 0, -1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head.func_78785_a(f5);
      this.body0.func_78785_a(f5);
      this.body1.func_78785_a(f5);
      this.leg0.func_78785_a(f5);
      this.leg1.func_78785_a(f5);
      this.leg2.func_78785_a(f5);
      this.leg3.func_78785_a(f5);
      this.leg4.func_78785_a(f5);
      this.leg5.func_78785_a(f5);
      this.leg6.func_78785_a(f5);
      this.leg7.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      EntityGrubber grubber = (EntityGrubber)entityIn;
      if (grubber.isAwake()) {
         this.leg7.field_78808_h = ((float)Math.PI / 4F);
         this.leg6.field_78808_h = (-(float)Math.PI / 4F);
         this.leg5.field_78808_h = 0.58119464F;
         this.leg4.field_78808_h = -0.58119464F;
         this.leg3.field_78808_h = 0.58119464F;
         this.leg2.field_78808_h = -0.58119464F;
         this.leg1.field_78808_h = ((float)Math.PI / 4F);
         this.leg0.field_78808_h = (-(float)Math.PI / 4F);
         this.leg7.field_78796_g = ((float)Math.PI / 4F);
         this.leg6.field_78796_g = (-(float)Math.PI / 4F);
         this.leg5.field_78796_g = ((float)Math.PI / 8F);
         this.leg4.field_78796_g = (-(float)Math.PI / 8F);
         this.leg3.field_78796_g = (-(float)Math.PI / 8F);
         this.leg2.field_78796_g = ((float)Math.PI / 8F);
         this.leg1.field_78796_g = (-(float)Math.PI / 4F);
         this.leg0.field_78796_g = ((float)Math.PI / 4F);
         float f3 = -(MathHelper.func_76134_b(limbSwing * 0.6662F * 2.0F + 0.0F) * 0.4F) * limbSwingAmount;
         float f4 = -(MathHelper.func_76134_b(limbSwing * 0.6662F * 2.0F + (float)Math.PI) * 0.4F) * limbSwingAmount;
         float f5 = -(MathHelper.func_76134_b(limbSwing * 0.6662F * 2.0F + ((float)Math.PI / 2F)) * 0.4F) * limbSwingAmount;
         float f6 = -(MathHelper.func_76134_b(limbSwing * 0.6662F * 2.0F + ((float)Math.PI * 1.5F)) * 0.4F) * limbSwingAmount;
         float f7 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662F + 0.0F) * 0.4F) * limbSwingAmount;
         float f8 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 0.4F) * limbSwingAmount;
         float f9 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662F + ((float)Math.PI / 2F)) * 0.4F) * limbSwingAmount;
         float f10 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662F + ((float)Math.PI * 1.5F)) * 0.4F) * limbSwingAmount;
         ModelRenderer var10000 = this.leg7;
         var10000.field_78796_g += f3;
         var10000 = this.leg6;
         var10000.field_78796_g += -f3;
         var10000 = this.leg5;
         var10000.field_78796_g += f4;
         var10000 = this.leg4;
         var10000.field_78796_g += -f4;
         var10000 = this.leg3;
         var10000.field_78796_g += f5;
         var10000 = this.leg2;
         var10000.field_78796_g += -f5;
         var10000 = this.leg1;
         var10000.field_78796_g += f6;
         var10000 = this.leg0;
         var10000.field_78796_g += -f6;
         var10000 = this.leg7;
         var10000.field_78808_h += f7;
         var10000 = this.leg6;
         var10000.field_78808_h += -f7;
         var10000 = this.leg5;
         var10000.field_78808_h += f8;
         var10000 = this.leg4;
         var10000.field_78808_h += -f8;
         var10000 = this.leg3;
         var10000.field_78808_h += f9;
         var10000 = this.leg2;
         var10000.field_78808_h += -f9;
         var10000 = this.leg1;
         var10000.field_78808_h += f10;
         var10000 = this.leg0;
         var10000.field_78808_h += -f10;
      } else {
         this.leg1.field_78796_g = 0.7F;
         this.leg3.field_78796_g = this.leg1.field_78796_g;
         this.leg5.field_78796_g = this.leg1.field_78796_g;
         this.leg7.field_78796_g = this.leg1.field_78796_g;
         this.leg0.field_78796_g = -this.leg1.field_78796_g;
         this.leg2.field_78796_g = -this.leg1.field_78796_g;
         this.leg4.field_78796_g = -this.leg1.field_78796_g;
         this.leg6.field_78796_g = -this.leg1.field_78796_g;
      }

      this.HeadCageRight.field_78796_g = grubber.getEyeCoverRot();
      this.HeadCageLeft.field_78796_g = -this.HeadCageRight.field_78796_g;
   }
}
