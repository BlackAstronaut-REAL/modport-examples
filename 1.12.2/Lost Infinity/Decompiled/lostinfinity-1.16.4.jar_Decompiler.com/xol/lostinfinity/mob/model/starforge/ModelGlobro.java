package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGlobro extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer head;
   private final ModelRenderer RightArm;
   private final ModelRenderer LeftArm;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer headouter;

   public ModelGlobro() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 40, 0, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 21, -2.0F, -4.1F, -1.0F, 4, 4, 4, 0.0F, false));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 52, 17, -2.0F, -2.0F, -1.5F, 3, 12, 3, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, 2.0F, 0.0F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 52, 17, -1.0F, -2.0F, -1.5F, 3, 12, 3, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 39, 17, -2.0F, 0.0F, -1.5F, 3, 12, 3, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 12.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 39, 17, -1.0F, 0.0F, -1.5F, 3, 12, 3, 0.0F, true));
      this.headouter = new ModelRenderer(this);
      this.headouter.func_78793_a(0.0F, 0.0F, 0.0F);
      this.headouter.field_78804_l.add(new ModelBox(this.headouter, 0, 0, -5.0F, -10.1F, -5.0F, 10, 10, 10, 0.0F, false));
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
      this.headouter.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headouter.field_78796_g = this.head.field_78796_g;
      this.headouter.field_78795_f = this.head.field_78795_f;
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.RightArm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
   }
}
