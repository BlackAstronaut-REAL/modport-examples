package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantHusk extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Body_r1;
   private final ModelRenderer head;
   private final ModelRenderer LeftArm;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightArm;
   private final ModelRenderer mask;

   public ModelDeviantHusk() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(0.0F, 24.0F, 0.0F);
      this.Body.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.1745F, 0.0F, 0.0F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 49, 0.0F, -20.0F, 3.0F, 3, 3, 4, -0.5F, false));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 41, -4.0F, -23.0F, 3.0F, 3, 3, 4, -0.5F, false));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 33, -2.0F, -16.0F, 3.0F, 3, 3, 4, -0.5F, false));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 16, 16, -4.0F, -24.0F, 0.0F, 8, 12, 4, 0.1F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, -2.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, 2.0F, -1.0F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 40, 16, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 54, 46, 0.0F, -5.0F, 2.0F, 1, 12, 4, 0.0F, false));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 21, 42, 1.0F, 0.0F, -2.0F, 1, 12, 8, 0.0F, false));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 21, 42, -1.0F, 0.0F, -2.0F, 1, 12, 8, 0.0F, false));
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 40, 33, -1.0F, 10.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 12.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, 2.0F, -1.0F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 40, 16, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 54, 46, -1.0F, -5.0F, 2.0F, 1, 12, 4, 0.0F, true));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 21, 42, -2.0F, 0.0F, -2.0F, 1, 12, 8, 0.0F, true));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 21, 42, 0.0F, 0.0F, -2.0F, 1, 12, 8, 0.0F, true));
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 40, 33, -3.0F, 10.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.mask = new ModelRenderer(this);
      this.mask.func_78793_a(0.0F, 0.0F, -2.0F);
      this.mask.field_78804_l.add(new ModelBox(this.mask, 32, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.3F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.5F + 0.25F * MathHelper.func_76126_a(f2 * 0.3F));
      this.mask.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float limbRange = 1.4F;
      float limbSpeed = 0.6662F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.mask.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.mask.field_78795_f = headPitch * ((float)Math.PI / 180F);
   }
}
