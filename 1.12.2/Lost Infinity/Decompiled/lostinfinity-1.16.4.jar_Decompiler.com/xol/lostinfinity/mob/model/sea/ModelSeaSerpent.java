package xol.lostinfinity.mob.model.sea;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.sea.seaserpent.EntitySeaSerpentController;
import xol.lostinfinity.mob.entity.sea.seaserpent.EntitySeaSerpentHead;
import xol.lostinfinity.mob.entity.sea.seaserpent.EntitySeaSerpentSegment;
import xol.lostinfinity.mob.entity.sea.seaserpent.EntitySeaSerpentTail;
import xol.lostinfinity.util.math.LMath;

public class ModelSeaSerpent extends ModelBase {
   private final ModelRenderer Head;
   private final ModelRenderer JawTop;
   private final ModelRenderer GlowPin1;
   private final ModelRenderer GlowPin4;
   private final ModelRenderer GlowPin2;
   private final ModelRenderer GlowPin5;
   private final ModelRenderer GlowPin3;
   private final ModelRenderer GlowPin6;
   private final ModelRenderer JawBottom;
   private final ModelRenderer BodyNoFin;
   private final ModelRenderer BodyFin;
   private final ModelRenderer FinLeft;
   private final ModelRenderer FinRight;
   private final ModelRenderer BodyTail;

   public ModelSeaSerpent() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, 16.0F, 0.0F);
      this.JawTop = new ModelRenderer(this);
      this.JawTop.func_78793_a(0.0F, 3.5F, 7.0F);
      this.Head.func_78792_a(this.JawTop);
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 78, 3, -6.0F, -7.0F, -13.0F, 12, 7, 13, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 63, 28, -2.0F, -8.0F, -14.0F, 4, 7, 1, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 41, 29, -2.0F, -8.0F, -13.0F, 4, 1, 12, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 81, 3, -1.0F, -11.0F, -11.0F, 1, 3, 3, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 81, 3, -1.0F, -11.0F, -5.0F, 1, 3, 3, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 39, 36, 4.0F, 0.0F, -12.25F, 1, 3, 1, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 39, 36, 2.0F, 0.0F, -12.25F, 1, 3, 1, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 39, 36, -5.0F, 0.0F, -12.25F, 1, 3, 1, 0.0F, false));
      this.JawTop.field_78804_l.add(new ModelBox(this.JawTop, 39, 36, -3.0F, 0.0F, -12.25F, 1, 3, 1, 0.0F, false));
      this.GlowPin1 = new ModelRenderer(this);
      this.GlowPin1.func_78793_a(4.5F, -7.0F, -1.5F);
      this.JawTop.func_78792_a(this.GlowPin1);
      this.setRotationAngle(this.GlowPin1, -0.4363F, 0.4363F, 0.0F);
      this.GlowPin4 = new ModelRenderer(this);
      this.GlowPin4.func_78793_a(-4.5F, -7.0F, -1.5F);
      this.JawTop.func_78792_a(this.GlowPin4);
      this.setRotationAngle(this.GlowPin4, -0.4363F, -0.4363F, 0.0F);
      this.GlowPin2 = new ModelRenderer(this);
      this.GlowPin2.func_78793_a(3.5F, -7.0F, -6.5F);
      this.JawTop.func_78792_a(this.GlowPin2);
      this.setRotationAngle(this.GlowPin2, -0.4363F, 0.8727F, 0.0F);
      this.GlowPin5 = new ModelRenderer(this);
      this.GlowPin5.func_78793_a(-3.5F, -7.0F, -6.5F);
      this.JawTop.func_78792_a(this.GlowPin5);
      this.setRotationAngle(this.GlowPin5, -0.4363F, -0.8727F, 0.0F);
      this.GlowPin3 = new ModelRenderer(this);
      this.GlowPin3.func_78793_a(2.5F, -7.0F, -11.5F);
      this.JawTop.func_78792_a(this.GlowPin3);
      this.setRotationAngle(this.GlowPin3, -0.6109F, 1.2217F, 0.0F);
      this.GlowPin6 = new ModelRenderer(this);
      this.GlowPin6.func_78793_a(-2.5F, -7.0F, -11.5F);
      this.JawTop.func_78792_a(this.GlowPin6);
      this.setRotationAngle(this.GlowPin6, -0.6109F, -1.2217F, 0.0F);
      this.JawBottom = new ModelRenderer(this);
      this.JawBottom.func_78793_a(0.0F, 3.5F, 7.0F);
      this.Head.func_78792_a(this.JawBottom);
      this.setRotationAngle(this.JawBottom, 0.0F, 0.0F, 0.0F);
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 9, 51, -5.0F, 2.0F, -11.0F, 10, 2, 11, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 62, 26, -6.0F, 0.0F, -12.0F, 12, 2, 12, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, 4.5F, -2.0F, -11.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, 4.5F, -2.0F, -9.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, 4.5F, -2.0F, -7.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, 4.5F, -2.0F, -5.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, -5.5F, -2.0F, -9.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, -5.5F, -2.0F, -7.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, -5.5F, -2.0F, -5.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, -5.5F, -2.0F, -11.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, -3.5F, -2.0F, -11.5F, 1, 2, 1, 0.0F, false));
      this.JawBottom.field_78804_l.add(new ModelBox(this.JawBottom, 46, 37, 2.5F, -2.0F, -11.5F, 1, 2, 1, 0.0F, false));
      this.BodyNoFin = new ModelRenderer(this);
      this.BodyNoFin.func_78793_a(0.0F, 16.0F, 0.0F);
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 0, 0, -8.0F, -4.5F, -8.0F, 16, 10, 16, 0.0F, false));
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 0, 0, 8.0F, -1.5F, -3.0F, 1, 4, 6, 0.0F, false));
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 0, 0, -9.0F, -1.5F, -3.0F, 1, 4, 6, 0.0F, true));
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 0, 49, 7.5F, -2.0F, -3.5F, 1, 5, 7, 0.0F, false));
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 0, 49, -8.5F, -2.0F, -3.5F, 1, 5, 7, 0.0F, true));
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 19, 27, -1.0F, -7.5F, -8.0F, 1, 3, 16, 0.0F, false));
      this.BodyNoFin.field_78804_l.add(new ModelBox(this.BodyNoFin, 0, 46, -7.0F, 5.5F, -8.0F, 14, 2, 16, 0.0F, false));
      this.BodyFin = new ModelRenderer(this);
      this.BodyFin.func_78793_a(0.0F, 16.0F, 0.0F);
      this.BodyFin.field_78804_l.add(new ModelBox(this.BodyFin, 0, 0, -8.0F, -4.5F, -8.0F, 16, 10, 16, 0.0F, false));
      this.BodyFin.field_78804_l.add(new ModelBox(this.BodyFin, 19, 27, -1.0F, -7.5F, -8.0F, 1, 3, 16, 0.0F, false));
      this.BodyFin.field_78804_l.add(new ModelBox(this.BodyFin, 0, 46, -7.0F, 5.5F, -8.0F, 14, 2, 16, 0.0F, false));
      this.FinLeft = new ModelRenderer(this);
      this.FinLeft.func_78793_a(8.0F, 0.5F, 0.0F);
      this.BodyFin.func_78792_a(this.FinLeft);
      this.FinLeft.field_78804_l.add(new ModelBox(this.FinLeft, 41, 26, -0.5F, -2.5F, -2.5F, 1, 5, 5, 0.0F, false));
      this.FinLeft.field_78804_l.add(new ModelBox(this.FinLeft, 75, 40, 0.0F, -1.5F, -1.5F, 6, 3, 3, 0.0F, false));
      this.FinLeft.field_78804_l.add(new ModelBox(this.FinLeft, 3, 44, 6.0F, -1.0F, -1.0F, 3, 2, 2, 0.0F, false));
      this.FinLeft.field_78804_l.add(new ModelBox(this.FinLeft, 0, 27, 6.0F, -7.0F, 0.0F, 16, 14, 1, 0.0F, false));
      this.FinRight = new ModelRenderer(this);
      this.FinRight.func_78793_a(-8.0F, 0.5F, 0.0F);
      this.BodyFin.func_78792_a(this.FinRight);
      this.FinRight.field_78804_l.add(new ModelBox(this.FinRight, 41, 26, -0.5F, -2.5F, -2.5F, 1, 5, 5, 0.0F, true));
      this.FinRight.field_78804_l.add(new ModelBox(this.FinRight, 75, 40, -6.0F, -1.5F, -1.5F, 6, 3, 3, 0.0F, true));
      this.FinRight.field_78804_l.add(new ModelBox(this.FinRight, 3, 44, -9.0F, -1.0F, -1.0F, 3, 2, 2, 0.0F, true));
      this.FinRight.field_78804_l.add(new ModelBox(this.FinRight, 0, 27, -22.0F, -7.0F, 0.0F, 16, 14, 1, 0.0F, true));
      this.BodyTail = new ModelRenderer(this);
      this.BodyTail.func_78793_a(0.0F, 16.0F, 0.0F);
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 45, 46, -8.0F, -4.5F, -15.0F, 16, 10, 6, 0.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 81, 3, -1.0F, -7.5F, -14.0F, 1, 3, 3, 0.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 81, 3, -1.0F, -6.5F, -8.0F, 1, 3, 3, 0.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 45, 46, -8.0F, -4.5F, -10.0F, 16, 10, 6, -0.5F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 45, 46, -8.0F, -4.5F, -6.0F, 16, 10, 6, -1.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 50, 0, -4.0F, -2.5F, -3.0F, 8, 5, 10, 0.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 64, 16, 1.0F, -1.5F, 7.0F, 2, 2, 8, 0.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 64, 16, -3.0F, -1.5F, 7.0F, 2, 2, 8, 0.0F, true));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 84, 56, -7.0F, 5.5F, -15.0F, 14, 2, 6, 0.0F, false));
      this.BodyTail.field_78804_l.add(new ModelBox(this.BodyTail, 84, 56, -7.0F, 4.5F, -10.0F, 14, 2, 6, -0.5F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      ModelRenderer modelRenderer = this.getModelRenderer(entity);
      modelRenderer.func_78785_a(f5);
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      ModelRenderer modelRenderer = this.getModelRenderer(entityIn);
      modelRenderer.field_78795_f = headPitch * ((float)Math.PI / 180F);
      EntitySeaSerpentSegment segment = (EntitySeaSerpentSegment)entityIn;
      if (modelRenderer == this.BodyFin) {
         this.FinLeft.field_78796_g = (float)MathHelper.func_151238_b((double)(-(float)Math.PI / 6F), (double)-1.3962634F, LMath.trig01((double)MathHelper.func_76126_a(ageInTicks / 10.0F)));
         this.FinRight.field_78796_g = -this.FinLeft.field_78796_g;
      } else if (modelRenderer == this.Head) {
         if (((EntitySeaSerpentController)segment.getRelay()).getAnimation() == 1) {
            this.JawTop.field_78795_f = (-(float)Math.PI / 4F);
            this.JawBottom.field_78795_f = ((float)Math.PI / 4F);
         } else {
            this.JawTop.field_78795_f = 0.0F;
            this.JawBottom.field_78795_f = 0.0F;
         }
      }

   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   protected ModelRenderer getModelRenderer(Entity entity) {
      if (entity instanceof EntitySeaSerpentHead) {
         return this.Head;
      } else if (entity instanceof EntitySeaSerpentTail) {
         return this.BodyTail;
      } else if (entity instanceof EntitySeaSerpentSegment) {
         return ((EntitySeaSerpentSegment)entity).getId() == 1 ? this.BodyFin : this.BodyNoFin;
      } else {
         return this.BodyNoFin;
      }
   }
}
