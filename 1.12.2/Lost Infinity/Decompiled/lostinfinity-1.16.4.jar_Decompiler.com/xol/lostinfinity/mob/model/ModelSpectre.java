package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelSpectre extends ModelBase {
   private final ModelRenderer Head;
   private final ModelRenderer Body;
   private final ModelRenderer BodyBlock_r1;
   private final ModelRenderer RightArm;
   private final ModelRenderer RArm3_r1;
   private final ModelRenderer RArm2_r1;
   private final ModelRenderer LeftArm;
   private final ModelRenderer LArm3_r1;
   private final ModelRenderer LArm2_r1;
   private final ModelRenderer WingR;
   private final ModelRenderer wingr3_r1;
   private final ModelRenderer wingr2_r1;
   private final ModelRenderer WingL;
   private final ModelRenderer wingl3_r1;
   private final ModelRenderer wingl2_r1;

   public ModelSpectre() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, 5.0F, 0.0F);
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.Head.field_78804_l.add(new ModelBox(this.Head, 32, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.4F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 16.0F, 0.0F);
      this.BodyBlock_r1 = new ModelRenderer(this);
      this.BodyBlock_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.func_78792_a(this.BodyBlock_r1);
      this.setRotationAngle(this.BodyBlock_r1, 0.2618F, 0.0F, 0.0F);
      this.BodyBlock_r1.field_78804_l.add(new ModelBox(this.BodyBlock_r1, 33, 18, -5.0F, -11.0F, 0.0F, 10, 18, 6, 0.4F, false));
      this.BodyBlock_r1.field_78804_l.add(new ModelBox(this.BodyBlock_r1, 69, 0, -2.5F, -7.5F, 7.0F, 4, 12, 2, 0.4F, false));
      this.BodyBlock_r1.field_78804_l.add(new ModelBox(this.BodyBlock_r1, 33, 18, -5.0F, -11.0F, 0.0F, 10, 18, 6, 0.4F, false));
      this.BodyBlock_r1.field_78804_l.add(new ModelBox(this.BodyBlock_r1, 0, 18, -5.0F, -11.0F, 0.0F, 10, 18, 6, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-7.0F, 7.0F, 1.5F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 0, 51, -2.0F, -2.0F, -6.5F, 4, 4, 7, 0.0F, false));
      this.RArm3_r1 = new ModelRenderer(this);
      this.RArm3_r1.func_78793_a(0.0F, 0.8873F, -11.9091F);
      this.RightArm.func_78792_a(this.RArm3_r1);
      this.setRotationAngle(this.RArm3_r1, 0.3491F, 0.0F, 0.0F);
      this.RArm3_r1.field_78804_l.add(new ModelBox(this.RArm3_r1, 42, 51, -2.0F, -1.3873F, -2.5F, 4, 4, 5, -0.2F, false));
      this.RArm2_r1 = new ModelRenderer(this);
      this.RArm2_r1.func_78793_a(0.0F, 0.0F, -9.0F);
      this.RightArm.func_78792_a(this.RArm2_r1);
      this.setRotationAngle(this.RArm2_r1, 0.1309F, 0.0F, 0.0F);
      this.RArm2_r1.field_78804_l.add(new ModelBox(this.RArm2_r1, 23, 51, -2.0F, -1.5F, -1.5F, 4, 4, 5, -0.1F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(7.0F, 7.0F, 1.5F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 0, 51, -2.0F, -2.0F, -6.5F, 4, 4, 7, 0.0F, false));
      this.LArm3_r1 = new ModelRenderer(this);
      this.LArm3_r1.func_78793_a(0.0F, 0.8873F, -11.9091F);
      this.LeftArm.func_78792_a(this.LArm3_r1);
      this.setRotationAngle(this.LArm3_r1, 0.3491F, 0.0F, 0.0F);
      this.LArm3_r1.field_78804_l.add(new ModelBox(this.LArm3_r1, 42, 51, -2.0F, -1.3873F, -2.5F, 4, 4, 5, -0.2F, false));
      this.LArm2_r1 = new ModelRenderer(this);
      this.LArm2_r1.func_78793_a(0.0F, 0.0F, -9.0F);
      this.LeftArm.func_78792_a(this.LArm2_r1);
      this.setRotationAngle(this.LArm2_r1, 0.1309F, 0.0F, 0.0F);
      this.LArm2_r1.field_78804_l.add(new ModelBox(this.LArm2_r1, 23, 51, -2.0F, -1.5F, -1.5F, 4, 4, 5, -0.1F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-1.5F, 6.5F, 7.0F);
      this.setRotationAngle(this.WingR, 0.2618F, 0.0F, 0.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 96, 49, -0.5F, -0.5F, -1.0F, 1, 1, 12, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 68, 39, 0.0F, 0.5F, -1.0F, 1, 11, 12, 0.0F, false));
      this.wingr3_r1 = new ModelRenderer(this);
      this.wingr3_r1.func_78793_a(-2.0F, 0.0F, 2.0F);
      this.WingR.func_78792_a(this.wingr3_r1);
      this.setRotationAngle(this.wingr3_r1, -0.5236F, 0.0F, 0.0F);
      this.wingr3_r1.field_78804_l.add(new ModelBox(this.wingr3_r1, 98, 51, 1.5F, 5.5F, -1.0F, 1, 1, 10, 0.0F, false));
      this.wingr2_r1 = new ModelRenderer(this);
      this.wingr2_r1.func_78793_a(-2.0F, 0.0F, 2.0F);
      this.WingR.func_78792_a(this.wingr2_r1);
      this.setRotationAngle(this.wingr2_r1, -0.2618F, 0.0F, 0.0F);
      this.wingr2_r1.field_78804_l.add(new ModelBox(this.wingr2_r1, 96, 49, 1.5F, 2.5F, -3.0F, 1, 1, 12, 0.0F, false));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(0.5F, 6.5F, 7.0F);
      this.setRotationAngle(this.WingL, 0.2618F, 0.0F, 0.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 96, 49, -0.5F, -0.5F, -1.0F, 1, 1, 12, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 68, 39, -1.0F, 0.5F, -1.0F, 1, 11, 12, 0.0F, true));
      this.wingl3_r1 = new ModelRenderer(this);
      this.wingl3_r1.func_78793_a(3.0F, 0.0F, 2.0F);
      this.WingL.func_78792_a(this.wingl3_r1);
      this.setRotationAngle(this.wingl3_r1, -0.5236F, 0.0F, 0.0F);
      this.wingl3_r1.field_78804_l.add(new ModelBox(this.wingl3_r1, 98, 51, -3.5F, 5.5F, -1.0F, 1, 1, 10, 0.0F, true));
      this.wingl2_r1 = new ModelRenderer(this);
      this.wingl2_r1.func_78793_a(3.0F, 0.0F, 2.0F);
      this.WingL.func_78792_a(this.wingl2_r1);
      this.setRotationAngle(this.wingl2_r1, -0.2618F, 0.0F, 0.0F);
      this.wingl2_r1.field_78804_l.add(new ModelBox(this.wingl2_r1, 96, 49, -3.5F, 2.5F, -3.0F, 1, 1, 12, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Head.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.WingR.func_78785_a(f5);
      this.WingL.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.RightArm.field_78795_f = -(MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F);
      this.LeftArm.field_78795_f = -(MathHelper.func_76134_b((ageInTicks + 100.0F) * 0.1F) * (float)Math.PI * 0.15F);
      this.Head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.Head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.WingR.field_78796_g = (float)((-Math.PI / 4D) - (double)0.7F * Math.cos((double)(ageInTicks * 0.6F)));
      this.WingL.field_78796_g = -this.WingR.field_78796_g;
   }
}
