package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityRavager;

public class ModelRavager extends ModelBase {
   private final ModelRenderer Form1;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftArm;
   private final ModelRenderer RightArm;
   private final ModelRenderer Head;
   private final ModelRenderer SpikedTendril4;
   private final ModelRenderer SpikedTendril3;
   private final ModelRenderer SpikedTendril2;
   private final ModelRenderer SpikedTendril1;
   private final ModelRenderer HeadBR;
   private final ModelRenderer HeadTR;
   private final ModelRenderer HeadTL;
   private final ModelRenderer HeadBL;
   private final ModelRenderer Body;
   private final ModelRenderer Body_r1;

   public ModelRavager() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Form1 = new ModelRenderer(this);
      this.Form1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 12.0F, 4.0F);
      this.Form1.func_78792_a(this.LeftLeg);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 12.0F, 4.0F);
      this.Form1.func_78792_a(this.RightLeg);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, 3.0F, 2.0F);
      this.Form1.func_78792_a(this.LeftArm);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 40, 16, -1.0F, 0.0F, -3.0F, 4, 16, 4, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, 4.0F, 1.0F);
      this.Form1.func_78792_a(this.RightArm);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 40, 16, -3.0F, -1.0F, -2.0F, 4, 16, 4, 0.0F, true));
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, -1.0F, 0.0F);
      this.Form1.func_78792_a(this.Head);
      this.SpikedTendril4 = new ModelRenderer(this);
      this.SpikedTendril4.func_78793_a(-2.5F, -5.5F, 3.0F);
      this.Head.func_78792_a(this.SpikedTendril4);
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 38, 37, -0.5F, -0.5F, -10.0F, 1, 1, 11, 0.0F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 43, -0.5F, -1.5F, -7.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 43, -0.5F, -1.5F, -9.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 43, -0.5F, -1.5F, -5.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 43, -0.5F, -0.5F, -6.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 43, -0.5F, -0.5F, -8.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 40, -1.5F, -0.5F, -9.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 40, -1.5F, -0.5F, -7.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 40, -1.5F, -0.5F, -5.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 40, -0.5F, -0.5F, -6.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 40, -0.5F, -0.5F, -8.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril4.field_78804_l.add(new ModelBox(this.SpikedTendril4, 42, 43, -0.5F, -0.5F, -10.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril3 = new ModelRenderer(this);
      this.SpikedTendril3.func_78793_a(2.5F, -5.5F, 3.0F);
      this.Head.func_78792_a(this.SpikedTendril3);
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 38, 37, -0.5F, -0.5F, -10.0F, 1, 1, 11, 0.0F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 43, -0.5F, -1.5F, -7.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 43, -0.5F, -1.5F, -9.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 43, -0.5F, -1.5F, -5.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 43, -0.5F, -0.5F, -6.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 43, -0.5F, -0.5F, -8.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 40, -1.5F, -0.5F, -9.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 40, -1.5F, -0.5F, -7.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 40, -1.5F, -0.5F, -5.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 40, -0.5F, -0.5F, -6.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 40, -0.5F, -0.5F, -8.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril3.field_78804_l.add(new ModelBox(this.SpikedTendril3, 42, 43, -0.5F, -0.5F, -10.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril2 = new ModelRenderer(this);
      this.SpikedTendril2.func_78793_a(2.5F, -2.5F, 3.0F);
      this.Head.func_78792_a(this.SpikedTendril2);
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 38, 37, -0.5F, -0.5F, -10.0F, 1, 1, 11, 0.0F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 43, -0.5F, -1.5F, -7.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 43, -0.5F, -1.5F, -9.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 43, -0.5F, -1.5F, -5.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 43, -0.5F, -0.5F, -6.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 43, -0.5F, -0.5F, -8.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 40, -1.5F, -0.5F, -9.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 40, -1.5F, -0.5F, -7.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 40, -1.5F, -0.5F, -5.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 40, -0.5F, -0.5F, -6.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 40, -0.5F, -0.5F, -8.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril2.field_78804_l.add(new ModelBox(this.SpikedTendril2, 42, 43, -0.5F, -0.5F, -10.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril1 = new ModelRenderer(this);
      this.SpikedTendril1.func_78793_a(-2.5F, -2.5F, 3.0F);
      this.Head.func_78792_a(this.SpikedTendril1);
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 38, 37, -0.5F, -0.5F, -10.0F, 1, 1, 11, 0.0F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 43, -0.5F, -1.5F, -7.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 43, -0.5F, -1.5F, -9.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 43, -0.5F, -1.5F, -5.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 43, -0.5F, -0.5F, -6.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 43, -0.5F, -0.5F, -8.0F, 1, 2, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 40, -1.5F, -0.5F, -9.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 40, -1.5F, -0.5F, -7.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 40, -1.5F, -0.5F, -5.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 40, -0.5F, -0.5F, -6.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 40, -0.5F, -0.5F, -8.5F, 2, 1, 1, -0.25F, false));
      this.SpikedTendril1.field_78804_l.add(new ModelBox(this.SpikedTendril1, 42, 43, -0.5F, -0.5F, -10.0F, 1, 2, 1, -0.25F, false));
      this.HeadBR = new ModelRenderer(this);
      this.HeadBR.func_78793_a(0.0F, -4.0F, 4.0F);
      this.Head.func_78792_a(this.HeadBR);
      this.HeadBR.field_78804_l.add(new ModelBox(this.HeadBR, 0, 0, -4.0F, 0.0F, -12.0F, 4, 4, 12, 0.0F, false));
      this.HeadTR = new ModelRenderer(this);
      this.HeadTR.func_78793_a(0.0F, -4.0F, 4.0F);
      this.Head.func_78792_a(this.HeadTR);
      this.HeadTR.field_78804_l.add(new ModelBox(this.HeadTR, 33, 0, -4.0F, -4.0F, -12.0F, 4, 4, 12, 0.0F, false));
      this.HeadTL = new ModelRenderer(this);
      this.HeadTL.func_78793_a(0.0F, -4.0F, 4.0F);
      this.Head.func_78792_a(this.HeadTL);
      this.HeadTL.field_78804_l.add(new ModelBox(this.HeadTL, 33, 0, 0.0F, -4.0F, -12.0F, 4, 4, 12, 0.0F, true));
      this.HeadBL = new ModelRenderer(this);
      this.HeadBL.func_78793_a(0.0F, -4.0F, 4.0F);
      this.Head.func_78792_a(this.HeadBL);
      this.HeadBL.field_78804_l.add(new ModelBox(this.HeadBL, 0, 0, 0.0F, 0.0F, -12.0F, 4, 4, 12, 0.0F, true));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Form1.func_78792_a(this.Body);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 17, 33, -4.0F, -9.0F, 4.0F, 8, 10, 3, 0.2F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 16, 47, -4.0F, 0.0F, 2.0F, 8, 4, 4, 0.0F, false));
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.3491F, 0.0F, 0.0F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 16, 16, -4.0F, -5.0F, 0.0F, 8, 12, 4, 0.2F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Form1.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      EntityRavager entity = (EntityRavager)entityIn;
      if (entity.getAngry()) {
         this.HeadBR.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.25F + 0.5F;
         this.HeadBR.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.25F + 0.5F;
         this.SpikedTendril1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.1F;
         this.SpikedTendril2.field_78795_f = MathHelper.func_76134_b((ageInTicks + 2.0F) * 0.1F) * 0.1F;
         this.SpikedTendril3.field_78795_f = MathHelper.func_76126_a(ageInTicks * 0.1F) * 0.1F;
         this.SpikedTendril4.field_78795_f = MathHelper.func_76126_a((ageInTicks + 2.0F) * 0.1F) * 0.1F;
      } else {
         this.HeadBR.field_78795_f = 0.0F;
         this.HeadBR.field_78808_h = 0.0F;
         this.SpikedTendril1.field_78795_f = 0.0F;
         this.SpikedTendril2.field_78795_f = 0.0F;
         this.SpikedTendril3.field_78795_f = 0.0F;
         this.SpikedTendril4.field_78795_f = 0.0F;
      }

      this.HeadTR.field_78795_f = -this.HeadBR.field_78795_f;
      this.HeadTR.field_78808_h = -this.HeadBR.field_78808_h;
      this.HeadTL.field_78795_f = -this.HeadBR.field_78795_f;
      this.HeadTL.field_78808_h = this.HeadBR.field_78808_h;
      this.HeadBL.field_78795_f = this.HeadBR.field_78795_f;
      this.HeadBL.field_78808_h = -this.HeadBR.field_78808_h;
   }
}
