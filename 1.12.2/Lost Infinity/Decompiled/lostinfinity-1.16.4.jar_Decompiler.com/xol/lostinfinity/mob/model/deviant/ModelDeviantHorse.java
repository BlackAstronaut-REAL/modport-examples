package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantHorse extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer TailA;
   private final ModelRenderer Leg1A;
   private final ModelRenderer Leg2A;
   private final ModelRenderer Leg4A;
   private final ModelRenderer Leg4A2;
   private final ModelRenderer Leg3A;
   private final ModelRenderer Leg3A2;
   private final ModelRenderer Neck;
   private final ModelRenderer Head;
   private final ModelRenderer UMouth;
   private final ModelRenderer Ear1;
   private final ModelRenderer Ear2;
   private final ModelRenderer Mane;

   public ModelDeviantHorse() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 11.0F, 9.0F);
      this.setRotationAngle(this.Body, -0.3927F, 0.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 32, -5.0F, -8.0F, -20.0F, 10, 10, 22, 0.0F, true));
      this.TailA = new ModelRenderer(this);
      this.TailA.func_78793_a(0.0F, -7.0F, 2.0F);
      this.Body.func_78792_a(this.TailA);
      this.setRotationAngle(this.TailA, 0.5236F, 0.0F, 0.0F);
      this.TailA.field_78804_l.add(new ModelBox(this.TailA, 42, 36, -1.5F, 0.0F, -2.0F, 3, 14, 4, 0.0F, true));
      this.Leg1A = new ModelRenderer(this);
      this.Leg1A.func_78793_a(-3.0F, 2.0F, 0.0F);
      this.Body.func_78792_a(this.Leg1A);
      this.setRotationAngle(this.Leg1A, 0.5236F, 0.0F, 0.0F);
      this.Leg1A.field_78804_l.add(new ModelBox(this.Leg1A, 48, 21, -2.0F, 0.0F, -2.0F, 4, 11, 4, 0.0F, false));
      this.Leg2A = new ModelRenderer(this);
      this.Leg2A.func_78793_a(3.0F, 2.0F, 0.0F);
      this.Body.func_78792_a(this.Leg2A);
      this.setRotationAngle(this.Leg2A, 0.3491F, 0.0F, 0.0F);
      this.Leg2A.field_78804_l.add(new ModelBox(this.Leg2A, 48, 21, -2.0F, 0.0F, -2.0F, 4, 11, 4, 0.0F, true));
      this.Leg4A = new ModelRenderer(this);
      this.Leg4A.func_78793_a(3.0F, 2.0F, -18.0F);
      this.Body.func_78792_a(this.Leg4A);
      this.setRotationAngle(this.Leg4A, -1.1421F, -0.4011F, -0.1766F);
      this.Leg4A.field_78804_l.add(new ModelBox(this.Leg4A, 48, 21, -2.0F, 0.0F, -2.0F, 4, 11, 4, 0.0F, true));
      this.Leg4A2 = new ModelRenderer(this);
      this.Leg4A2.func_78793_a(0.0F, 9.0F, 0.0F);
      this.Leg4A.func_78792_a(this.Leg4A2);
      this.setRotationAngle(this.Leg4A2, 1.3838F, -0.0143F, 0.0116F);
      this.Leg4A2.field_78804_l.add(new ModelBox(this.Leg4A2, 54, 0, -1.0F, 1.0F, -1.0F, 2, 18, 3, 0.0F, true));
      this.Leg3A = new ModelRenderer(this);
      this.Leg3A.func_78793_a(-3.0F, 2.0F, -18.0F);
      this.Body.func_78792_a(this.Leg3A);
      this.setRotationAngle(this.Leg3A, -1.1421F, 0.4011F, 0.1766F);
      this.Leg3A.field_78804_l.add(new ModelBox(this.Leg3A, 48, 21, -2.0F, 0.0F, -2.0F, 4, 11, 4, 0.0F, false));
      this.Leg3A2 = new ModelRenderer(this);
      this.Leg3A2.func_78793_a(0.0F, 9.0F, 0.0F);
      this.Leg3A.func_78792_a(this.Leg3A2);
      this.setRotationAngle(this.Leg3A2, 1.3838F, 0.0143F, -0.0116F);
      this.Leg3A2.field_78804_l.add(new ModelBox(this.Leg3A2, 54, 0, -1.0F, 1.0F, -1.0F, 2, 18, 3, 0.0F, false));
      this.Neck = new ModelRenderer(this);
      this.Neck.func_78793_a(0.0F, -4.0F, -17.0F);
      this.Body.func_78792_a(this.Neck);
      this.setRotationAngle(this.Neck, 1.1781F, 0.0F, 0.0F);
      this.Neck.field_78804_l.add(new ModelBox(this.Neck, 0, 35, -2.0F, -11.0F, -3.0F, 4, 12, 7, 0.0F, true));
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, -11.0F, 3.0F);
      this.Neck.func_78792_a(this.Head);
      this.setRotationAngle(this.Head, 0.0436F, 0.0F, 0.0F);
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 13, -3.0F, -4.9019F, -5.8301F, 6, 5, 7, 0.0F, true));
      this.UMouth = new ModelRenderer(this);
      this.UMouth.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Head.func_78792_a(this.UMouth);
      this.UMouth.field_78804_l.add(new ModelBox(this.UMouth, 0, 25, -2.0F, -4.9019F, -10.8301F, 4, 5, 5, 0.0F, true));
      this.Ear1 = new ModelRenderer(this);
      this.Ear1.func_78793_a(1.0F, 11.0F, 3.0F);
      this.Head.func_78792_a(this.Ear1);
      this.setRotationAngle(this.Ear1, 0.1309F, 0.0F, 0.0873F);
      this.Ear1.field_78804_l.add(new ModelBox(this.Ear1, 19, 16, -1.5234F, -18.8473F, -1.4011F, 2, 3, 1, 0.0F, false));
      this.Ear2 = new ModelRenderer(this);
      this.Ear2.func_78793_a(-1.0F, 11.0F, 3.0F);
      this.Head.func_78792_a(this.Ear2);
      this.setRotationAngle(this.Ear2, 0.1309F, 0.0F, -0.0873F);
      this.Ear2.field_78804_l.add(new ModelBox(this.Ear2, 19, 16, -0.4766F, -18.8473F, -1.4011F, 2, 3, 1, 0.0F, true));
      this.Mane = new ModelRenderer(this);
      this.Mane.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Neck.func_78792_a(this.Mane);
      this.Mane.field_78804_l.add(new ModelBox(this.Mane, 56, 36, -1.0F, -16.0F, 4.0F, 2, 16, 2, 0.0F, true));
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
      float limbRange = 1.4F;
      float limbSpeed = 0.6662F;
      this.Leg1A.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.Leg2A.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.Neck.field_78795_f = 1.1781F + 0.3F * MathHelper.func_76126_a(0.05F * ageInTicks);
      this.Leg4A.field_78795_f = -1.3838F + MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.Leg4A.field_78808_h = 0.5F * MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.Leg3A.field_78795_f = this.Leg4A.field_78795_f;
      this.Leg3A.field_78808_h = -this.Leg4A.field_78808_h;
   }
}
