package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityGalacticTerror;

public class ModelGalacticTerror extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer MouthL;
   private final ModelRenderer cube_r1;
   private final ModelRenderer MouthR;
   private final ModelRenderer cube_r2;
   private final ModelRenderer Tail1;
   private final ModelRenderer Tail2;
   private final ModelRenderer Tail3;
   private final ModelRenderer Tail4;

   public ModelGalacticTerror() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 14.0F, 11.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 25, -6.0F, -1.5F, -8.0F, 12, 9, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 103, 24, -3.0F, -2.5F, -7.0F, 6, 1, 6, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 103, 32, -3.0F, -2.5F, 1.0F, 6, 1, 6, 0.0F, false));
      this.MouthL = new ModelRenderer(this);
      this.MouthL.func_78793_a(0.0F, 14.0F, 3.0F);
      this.setRotationAngle(this.MouthL, 0.0F, -0.5672F, 0.0F);
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 0, 0, 0.0F, -1.0F, -16.0F, 6, 8, 16, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 0, 0, -0.1F, 5.0F, -15.0F, 6, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 0, 0, -0.1F, 3.0F, -15.0F, 6, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 0, 0, -0.1F, 1.0F, -15.0F, 6, 1, 1, 0.0F, false));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(-2.1F, 1.5F, -14.5F);
      this.MouthL.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.0F, 0.6109F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 0, 4, -2.0F, -0.5F, 0.5F, 4, 1, 1, -0.1F, false));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 0, 4, -2.0F, 1.5F, 0.5F, 4, 1, 1, -0.1F, false));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 0, 4, -2.0F, 3.5F, 0.5F, 4, 1, 1, -0.1F, false));
      this.MouthR = new ModelRenderer(this);
      this.MouthR.func_78793_a(0.0F, 14.0F, 3.0F);
      this.setRotationAngle(this.MouthR, 0.0F, 0.6109F, 0.0F);
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 0, -6.0F, -1.0F, -16.0F, 6, 8, 16, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 0, -5.9F, 4.0F, -15.0F, 6, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 0, -5.9F, 2.0F, -15.0F, 6, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 0, -5.9F, 0.0F, -15.0F, 6, 1, 1, 0.0F, true));
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(2.1F, 0.5F, -14.5F);
      this.MouthR.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, 0.0F, -0.6109F, 0.0F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 0, 4, -2.0F, -0.5F, 0.5F, 4, 1, 1, -0.1F, true));
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 0, 4, -2.0F, 1.5F, 0.5F, 4, 1, 1, -0.1F, true));
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 0, 4, -2.0F, 3.5F, 0.5F, 4, 1, 1, -0.1F, true));
      this.Tail1 = new ModelRenderer(this);
      this.Tail1.func_78793_a(0.0F, 17.0F, 20.0F);
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 46, 0, -5.0F, -3.5F, -3.0F, 10, 7, 14, 0.0F, false));
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 109, 40, -2.0F, -4.5F, 0.0F, 4, 1, 4, 0.0F, false));
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 109, 46, -2.0F, -4.5F, 6.0F, 4, 1, 4, 0.0F, false));
      this.Tail2 = new ModelRenderer(this);
      this.Tail2.func_78793_a(0.0F, 0.0F, 12.0F);
      this.Tail1.func_78792_a(this.Tail2);
      this.Tail2.field_78804_l.add(new ModelBox(this.Tail2, 46, 21, -4.0F, -2.5F, -3.0F, 8, 5, 12, 0.0F, false));
      this.Tail2.field_78804_l.add(new ModelBox(this.Tail2, 113, 52, -1.0F, -3.5F, 0.0F, 2, 1, 2, 0.0F, false));
      this.Tail2.field_78804_l.add(new ModelBox(this.Tail2, 113, 56, -1.0F, -3.5F, 3.0F, 2, 1, 2, 0.0F, false));
      this.Tail2.field_78804_l.add(new ModelBox(this.Tail2, 113, 56, -1.0F, -3.5F, 6.0F, 2, 1, 2, 0.0F, false));
      this.Tail3 = new ModelRenderer(this);
      this.Tail3.func_78793_a(0.0F, 0.0F, 7.0F);
      this.Tail2.func_78792_a(this.Tail3);
      this.Tail3.field_78804_l.add(new ModelBox(this.Tail3, 57, 40, -3.0F, -1.5F, 0.0F, 6, 3, 10, 0.0F, false));
      this.Tail4 = new ModelRenderer(this);
      this.Tail4.func_78793_a(0.0F, 0.0F, 5.0F);
      this.Tail3.func_78792_a(this.Tail4);
      this.Tail4.field_78804_l.add(new ModelBox(this.Tail4, 97, 0, 1.0F, -6.5F, 2.0F, 1, 12, 10, 0.0F, false));
      this.Tail4.field_78804_l.add(new ModelBox(this.Tail4, 97, 0, -2.0F, -6.5F, 2.0F, 1, 12, 10, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      float alpha = 1.0F;
      if (entity instanceof EntityGalacticTerror) {
         EntityGalacticTerror terror = (EntityGalacticTerror)entity;
         alpha = terror.getRenderAlpha();
      }

      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
      this.Body.func_78785_a(f5);
      this.MouthL.func_78785_a(f5);
      this.MouthR.func_78785_a(f5);
      this.Tail1.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.MouthL.field_78796_g = -0.7F + 0.7F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.MouthR.field_78796_g = -this.MouthL.field_78796_g;
      this.Tail1.field_78796_g = 0.5F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail2.field_78796_g = 0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail3.field_78796_g = 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail4.field_78796_g = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.1F);
   }
}
