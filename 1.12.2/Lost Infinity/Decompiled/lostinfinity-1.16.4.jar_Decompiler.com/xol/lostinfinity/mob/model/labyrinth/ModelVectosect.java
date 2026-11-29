package xol.lostinfinity.mob.model.labyrinth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelVectosect extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer leg1;
   private final ModelRenderer cube_r1;
   private final ModelRenderer leg2;
   private final ModelRenderer cube_r2;
   private final ModelRenderer leg3;
   private final ModelRenderer cube_r3;
   private final ModelRenderer leg4;
   private final ModelRenderer cube_r4;
   private final ModelRenderer bubble;

   public ModelVectosect() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -8.0F, 5.0F, -8.0F, 16, 2, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 19, -8.0F, 3.0F, -8.0F, 16, 3, 16, -0.2F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 19, -8.0F, 1.0F, -8.0F, 16, 3, 16, -0.6F, false));
      this.leg1 = new ModelRenderer(this);
      this.leg1.func_78793_a(0.0F, 7.0F, -6.0F);
      this.Body.func_78792_a(this.leg1);
      this.leg1.field_78804_l.add(new ModelBox(this.leg1, 0, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg1.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.3491F, 0.0F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 7, 7, -1.0F, 4.0F, -2.5F, 2, 6, 2, -0.25F, false));
      this.leg2 = new ModelRenderer(this);
      this.leg2.func_78793_a(0.0F, 7.0F, 6.0F);
      this.Body.func_78792_a(this.leg2);
      this.leg2.field_78804_l.add(new ModelBox(this.leg2, 0, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg2.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, -0.3491F, 0.0F, 0.0F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 7, 7, -1.0F, 4.0F, 0.5F, 2, 6, 2, -0.25F, false));
      this.leg3 = new ModelRenderer(this);
      this.leg3.func_78793_a(6.0F, 7.0F, 0.0F);
      this.Body.func_78792_a(this.leg3);
      this.leg3.field_78804_l.add(new ModelBox(this.leg3, 0, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.cube_r3 = new ModelRenderer(this);
      this.cube_r3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg3.func_78792_a(this.cube_r3);
      this.setRotationAngle(this.cube_r3, 0.0F, 0.0F, 0.3491F);
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 7, 7, 0.5F, 4.0F, -1.0F, 2, 6, 2, -0.25F, false));
      this.leg4 = new ModelRenderer(this);
      this.leg4.func_78793_a(-6.0F, 7.0F, 0.0F);
      this.Body.func_78792_a(this.leg4);
      this.leg4.field_78804_l.add(new ModelBox(this.leg4, 0, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.cube_r4 = new ModelRenderer(this);
      this.cube_r4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.leg4.func_78792_a(this.cube_r4);
      this.setRotationAngle(this.cube_r4, 0.0F, 0.0F, -0.3491F);
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 7, 7, -2.5F, 4.0F, -1.0F, 2, 6, 2, -0.25F, false));
      this.bubble = new ModelRenderer(this);
      this.bubble.func_78793_a(0.0F, -2.0F, 0.0F);
      this.bubble.field_78804_l.add(new ModelBox(this.bubble, 0, 39, -5.0F, 7.0F, -5.0F, 10, 4, 10, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.75F);
      this.bubble.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Body.field_78796_g = ageInTicks * 0.2F;
      this.leg1.field_78795_f = 0.5F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.leg2.field_78795_f = -this.leg1.field_78795_f;
      this.leg3.field_78808_h = 0.5F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.leg4.field_78808_h = -this.leg3.field_78808_h;
   }
}
