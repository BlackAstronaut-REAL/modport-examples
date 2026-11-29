package xol.lostinfinity.mob.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.misc.EntityRisingPhantom;

public class ModelRisingPhantom extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer BodyBlock_r1;
   private final ModelRenderer Head;
   private final ModelRenderer LeftArm;
   private final ModelRenderer LArm3_r1;
   private final ModelRenderer LArm2_r1;
   private final ModelRenderer RightArm;
   private final ModelRenderer LArm4_r1;
   private final ModelRenderer LArm3_r2;
   private final ModelRenderer Tentacle1;
   private final ModelRenderer BodyBlock_r2;
   private final ModelRenderer Tentacle2;
   private final ModelRenderer BodyBlock_r3;
   private final ModelRenderer Tentacle3;
   private final ModelRenderer BodyBlock_r4;

   public ModelRisingPhantom() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 10.0F, 0.0F);
      this.BodyBlock_r1 = new ModelRenderer(this);
      this.BodyBlock_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.func_78792_a(this.BodyBlock_r1);
      this.setRotationAngle(this.BodyBlock_r1, 0.2618F, 0.0F, 0.0F);
      this.BodyBlock_r1.field_78804_l.add(new ModelBox(this.BodyBlock_r1, 33, 18, -5.0F, -11.0F, 0.0F, 10, 12, 6, 0.4F, false));
      this.BodyBlock_r1.field_78804_l.add(new ModelBox(this.BodyBlock_r1, 0, 18, -5.0F, -11.0F, 0.0F, 10, 16, 6, 0.0F, false));
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, -11.0F, 0.0F);
      this.Body.func_78792_a(this.Head);
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.Head.field_78804_l.add(new ModelBox(this.Head, 32, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.4F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(6.0F, -10.0F, 2.5F);
      this.Body.func_78792_a(this.LeftArm);
      this.LArm3_r1 = new ModelRenderer(this);
      this.LArm3_r1.func_78793_a(0.0F, 0.0F, -9.0F);
      this.LeftArm.func_78792_a(this.LArm3_r1);
      this.setRotationAngle(this.LArm3_r1, 0.6981F, -0.0873F, 0.0F);
      this.LArm3_r1.field_78804_l.add(new ModelBox(this.LArm3_r1, 43, 51, 3.0F, -2.5F, -9.5F, 4, 4, 5, 0.0F, false));
      this.LArm3_r1.field_78804_l.add(new ModelBox(this.LArm3_r1, 23, 51, 3.0F, -2.5F, -4.5F, 4, 4, 5, 0.0F, false));
      this.LArm2_r1 = new ModelRenderer(this);
      this.LArm2_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.LeftArm.func_78792_a(this.LArm2_r1);
      this.setRotationAngle(this.LArm2_r1, 0.6981F, -0.5236F, 0.0F);
      this.LArm2_r1.field_78804_l.add(new ModelBox(this.LArm2_r1, 62, 52, -2.0F, -6.0F, -10.5F, 4, 8, 4, 0.0F, false));
      this.LArm2_r1.field_78804_l.add(new ModelBox(this.LArm2_r1, 0, 51, -2.0F, -2.0F, -6.5F, 4, 4, 7, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-6.0F, -10.0F, 2.5F);
      this.Body.func_78792_a(this.RightArm);
      this.LArm4_r1 = new ModelRenderer(this);
      this.LArm4_r1.func_78793_a(0.0F, 0.0F, -9.0F);
      this.RightArm.func_78792_a(this.LArm4_r1);
      this.setRotationAngle(this.LArm4_r1, 0.6981F, 0.0873F, 0.0F);
      this.LArm4_r1.field_78804_l.add(new ModelBox(this.LArm4_r1, 43, 51, -7.0F, -2.5F, -9.5F, 4, 4, 5, 0.0F, true));
      this.LArm4_r1.field_78804_l.add(new ModelBox(this.LArm4_r1, 23, 51, -7.0F, -2.5F, -4.5F, 4, 4, 5, 0.0F, true));
      this.LArm3_r2 = new ModelRenderer(this);
      this.LArm3_r2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.RightArm.func_78792_a(this.LArm3_r2);
      this.setRotationAngle(this.LArm3_r2, 0.6981F, 0.5236F, 0.0F);
      this.LArm3_r2.field_78804_l.add(new ModelBox(this.LArm3_r2, 62, 52, -2.0F, -6.0F, -10.5F, 4, 8, 4, 0.0F, true));
      this.LArm3_r2.field_78804_l.add(new ModelBox(this.LArm3_r2, 0, 51, -2.0F, -2.0F, -6.5F, 4, 4, 7, 0.0F, true));
      this.Tentacle1 = new ModelRenderer(this);
      this.Tentacle1.func_78793_a(3.5F, 3.0F, 5.0F);
      this.Body.func_78792_a(this.Tentacle1);
      this.BodyBlock_r2 = new ModelRenderer(this);
      this.BodyBlock_r2.func_78793_a(-3.5F, -4.0F, -5.0F);
      this.Tentacle1.func_78792_a(this.BodyBlock_r2);
      this.setRotationAngle(this.BodyBlock_r2, 0.2618F, 0.0F, 0.0F);
      this.BodyBlock_r2.field_78804_l.add(new ModelBox(this.BodyBlock_r2, 67, 19, 1.0F, 3.0F, 1.0F, 5, 12, 5, -1.5F, false));
      this.Tentacle2 = new ModelRenderer(this);
      this.Tentacle2.func_78793_a(-3.5F, 3.0F, 5.0F);
      this.Body.func_78792_a(this.Tentacle2);
      this.BodyBlock_r3 = new ModelRenderer(this);
      this.BodyBlock_r3.func_78793_a(-3.5F, -4.0F, -5.0F);
      this.Tentacle2.func_78792_a(this.BodyBlock_r3);
      this.setRotationAngle(this.BodyBlock_r3, 0.2618F, 0.0F, 0.0F);
      this.BodyBlock_r3.field_78804_l.add(new ModelBox(this.BodyBlock_r3, 67, 19, 1.0F, 3.0F, 1.0F, 5, 12, 5, -1.5F, false));
      this.Tentacle3 = new ModelRenderer(this);
      this.Tentacle3.func_78793_a(-0.5F, 4.0F, 3.0F);
      this.Body.func_78792_a(this.Tentacle3);
      this.BodyBlock_r4 = new ModelRenderer(this);
      this.BodyBlock_r4.func_78793_a(-3.5F, -4.0F, -5.0F);
      this.Tentacle3.func_78792_a(this.BodyBlock_r4);
      this.setRotationAngle(this.BodyBlock_r4, 0.2618F, 0.0F, 0.0F);
      this.BodyBlock_r4.field_78804_l.add(new ModelBox(this.BodyBlock_r4, 67, 19, 1.5F, 3.0F, 1.0F, 5, 12, 5, -1.5F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179092_a(516, 0.0F);
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, this.getAlpha(entity, Minecraft.func_71410_x().func_184121_ak()));
      this.Body.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      EntityRisingPhantom phantom = (EntityRisingPhantom)entityIn;
      this.Head.field_78795_f = (float)((Math.PI / 2D) - (double)phantom.getFaceRotation());
      float bodySin = MathHelper.func_76126_a(ageInTicks / 10.0F);
      float bodyCos = MathHelper.func_76134_b(ageInTicks / 10.0F);
      this.Body.field_78800_c = -bodyCos * 8.0F;
      this.Body.field_78808_h = bodySin * 0.34906584F;
      float armCos = MathHelper.func_76134_b((ageInTicks - 5.0F) / 10.0F);
      this.RightArm.field_78795_f = this.Head.field_78795_f;
      this.LeftArm.field_78795_f = this.Head.field_78795_f;
      this.RightArm.field_78808_h = armCos * 0.34906584F;
      this.LeftArm.field_78808_h = this.RightArm.field_78808_h;
      this.Tentacle1.field_78795_f = 0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tentacle2.field_78795_f = -0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tentacle3.field_78795_f = 0.4F * MathHelper.func_76134_b(ageInTicks * 0.1F);
   }

   private float getAlpha(Entity phantom, float partialTickTime) {
      float alpha = (float)(MathHelper.func_151238_b((double)(phantom.field_70173_aa - 1), (double)phantom.field_70173_aa, (double)partialTickTime) / (double)20.0F);
      if (phantom.field_70173_aa < 20) {
         return Math.min(1.0F, alpha) * 0.9F;
      } else {
         return phantom.field_70173_aa > 60 ? Math.min(1.0F, 4.0F - alpha) * 0.9F : 0.9F;
      }
   }
}
