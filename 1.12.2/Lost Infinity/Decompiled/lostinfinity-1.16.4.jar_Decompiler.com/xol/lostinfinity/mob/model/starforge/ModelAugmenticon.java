package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelAugmenticon extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer head;
   private final ModelRenderer RightArm;
   private final ModelRenderer RightArm_r1;
   private final ModelRenderer LeftArm;
   private final ModelRenderer LeftArm_r1;
   private final ModelRenderer RightLeg;
   private final ModelRenderer RightLeg_r1;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer LeftLeg_r1;
   private final ModelRenderer bb_main;

   public ModelAugmenticon() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 16, 16, -4.0F, -2.0F, -2.0F, 8, 12, 4, -0.9F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, -0.85F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.RightArm_r1 = new ModelRenderer(this);
      this.RightArm_r1.func_78793_a(2.0F, -2.0F, 0.0F);
      this.RightArm.func_78792_a(this.RightArm_r1);
      this.setRotationAngle(this.RightArm_r1, 0.0F, 0.0F, 0.5236F);
      this.RightArm_r1.field_78804_l.add(new ModelBox(this.RightArm_r1, 40, 16, -3.0F, -2.0F, -2.0F, 4, 12, 4, -0.85F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, 2.0F, 0.0F);
      this.LeftArm_r1 = new ModelRenderer(this);
      this.LeftArm_r1.func_78793_a(-2.0F, -2.0F, 0.0F);
      this.LeftArm.func_78792_a(this.LeftArm_r1);
      this.setRotationAngle(this.LeftArm_r1, 0.0F, 0.0F, -0.5236F);
      this.LeftArm_r1.field_78804_l.add(new ModelBox(this.LeftArm_r1, 40, 16, -1.0F, -2.0F, -2.0F, 4, 12, 4, -0.85F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.RightLeg_r1 = new ModelRenderer(this);
      this.RightLeg_r1.func_78793_a(0.0F, -3.0F, 0.0F);
      this.RightLeg.func_78792_a(this.RightLeg_r1);
      this.setRotationAngle(this.RightLeg_r1, 0.0F, 0.0F, 0.0873F);
      this.RightLeg_r1.field_78804_l.add(new ModelBox(this.RightLeg_r1, 0, 16, -2.0F, -1.0F, -2.0F, 4, 12, 4, -0.85F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 12.0F, 0.0F);
      this.LeftLeg_r1 = new ModelRenderer(this);
      this.LeftLeg_r1.func_78793_a(0.0F, -3.0F, 0.0F);
      this.LeftLeg.func_78792_a(this.LeftLeg_r1);
      this.setRotationAngle(this.LeftLeg_r1, 0.0F, 0.0F, -0.0873F);
      this.LeftLeg_r1.field_78804_l.add(new ModelBox(this.LeftLeg_r1, 0, 16, -2.0F, -1.0F, -2.0F, 4, 12, 4, -0.85F, true));
      this.bb_main = new ModelRenderer(this);
      this.bb_main.func_78793_a(0.0F, 24.0F, 0.0F);
      this.bb_main.field_78804_l.add(new ModelBox(this.bb_main, 32, 16, -12.0F, -28.0F, -12.0F, 24, 24, 24, 4.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.75F);
      this.bb_main.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.RightArm.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.1F + 0.15799388F;
      this.LeftArm.field_78808_h = -this.RightArm.field_78808_h;
      this.RightLeg.field_78808_h = MathHelper.func_76126_a(ageInTicks * 0.1F) * 0.2F + 0.25799388F;
      this.LeftLeg.field_78808_h = -this.RightLeg.field_78808_h;
   }
}
