package xol.lostinfinity.mob.model.murk;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.murk.EntityTorpedon;

public class ModelTorpedon extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer MouthR;
   private final ModelRenderer MouthR2;
   private final ModelRenderer Tail1;
   private final ModelRenderer T1P2;
   private final ModelRenderer T1P3;

   public ModelTorpedon() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 17.5F, 12.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 33, 0, -6.0F, -6.0F, -15.0F, 12, 1, 10, -0.05F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 33, 12, -6.0F, 5.0F, -15.0F, 12, 1, 10, -0.05F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 42, -6.0F, -6.0F, -5.0F, 12, 12, 10, 0.0F, false));
      this.MouthR = new ModelRenderer(this);
      this.MouthR.func_78793_a(0.0F, 0.0F, -5.0F);
      this.Body.func_78792_a(this.MouthR);
      this.setRotationAngle(this.MouthR, 0.0F, -0.8727F, 0.0F);
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 0, 0.0F, -5.5F, -10.0F, 6, 11, 10, 0.0F, false));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 22, 0.0F, -4.5F, -12.0F, 5, 9, 2, 0.0F, false));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 15, 26, 0.0F, -3.5F, -14.0F, 4, 7, 2, 0.0F, false));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 28, 28, 0.0F, -2.5F, -16.0F, 3, 5, 2, 0.0F, false));
      this.MouthR2 = new ModelRenderer(this);
      this.MouthR2.func_78793_a(0.0F, 0.0F, -5.0F);
      this.Body.func_78792_a(this.MouthR2);
      this.setRotationAngle(this.MouthR2, 0.0F, 0.8727F, 0.0F);
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 0, 0, -6.0F, -5.5F, -10.0F, 6, 11, 10, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 0, 22, -5.0F, -4.5F, -12.0F, 5, 9, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 15, 26, -4.0F, -3.5F, -14.0F, 4, 7, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 28, 28, -3.0F, -2.5F, -16.0F, 3, 5, 2, 0.0F, true));
      this.Tail1 = new ModelRenderer(this);
      this.Tail1.func_78793_a(0.0F, 17.0F, 20.0F);
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 44, 40, -5.0F, -4.5F, -3.0F, 10, 10, 14, 0.0F, false));
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 83, 2, 0.0F, -14.5F, -3.0F, 1, 10, 14, 0.0F, false));
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 65, 13, 0.0F, 5.5F, -3.0F, 1, 10, 14, 0.0F, false));
      this.T1P2 = new ModelRenderer(this);
      this.T1P2.func_78793_a(0.0F, 0.0F, 12.0F);
      this.Tail1.func_78792_a(this.T1P2);
      this.T1P2.field_78804_l.add(new ModelBox(this.T1P2, 88, 27, -4.0F, -3.5F, -3.0F, 8, 8, 12, 0.0F, false));
      this.T1P2.field_78804_l.add(new ModelBox(this.T1P2, 31, 26, -12.0F, 0.5F, -3.0F, 8, 1, 12, 0.0F, false));
      this.T1P2.field_78804_l.add(new ModelBox(this.T1P2, 31, 26, 4.0F, 0.5F, -3.0F, 8, 1, 12, 0.0F, true));
      this.T1P3 = new ModelRenderer(this);
      this.T1P3.func_78793_a(0.0F, 0.0F, 7.0F);
      this.T1P2.func_78792_a(this.T1P3);
      this.T1P3.field_78804_l.add(new ModelBox(this.T1P3, 96, 48, -3.0F, -2.5F, 0.0F, 6, 6, 10, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.Tail1.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Tail1.field_78808_h = ageInTicks * 0.05F;
      this.Tail1.field_78796_g = 0.5F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T1P2.field_78796_g = 0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T1P2.field_78796_g = 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T1P3.field_78796_g = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      float mouthSpeed = 0.075F;
      EntityTorpedon torp = (EntityTorpedon)entityIn;
      if (torp.getAngry()) {
         mouthSpeed = 0.75F;
      }

      this.Body.field_78808_h = ageInTicks * -mouthSpeed;
      this.MouthR.field_78796_g = -0.3F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.MouthR2.field_78796_g = -this.MouthR.field_78796_g;
   }
}
