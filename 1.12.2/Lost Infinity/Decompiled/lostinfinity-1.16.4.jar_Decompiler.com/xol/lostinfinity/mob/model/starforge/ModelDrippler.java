package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDrippler extends ModelBase {
   private final ModelRenderer Sac;
   private final ModelRenderer Body;
   private final ModelRenderer eyeL;
   private final ModelRenderer eyeR;
   private final ModelRenderer WingR;
   private final ModelRenderer cube_r1;
   private final ModelRenderer WingL;
   private final ModelRenderer cube_r2;

   public ModelDrippler() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Sac = new ModelRenderer(this);
      this.Sac.func_78793_a(0.0F, 17.0F, 5.0F);
      this.Sac.field_78804_l.add(new ModelBox(this.Sac, 0, 49, -4.0F, -6.0F, -2.0F, 8, 3, 9, 0.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 14, -6.0F, 7.0F, -3.0F, 12, 6, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 37, -8.0F, 3.0F, -2.0F, 16, 6, 5, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 33, 0, -12.5F, 5.5F, -4.0F, 7, 7, 5, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 39, -8.5F, 8.5F, 1.0F, 3, 3, 10, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 39, 5.5F, 8.5F, 1.0F, 3, 3, 10, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 33, 0, 5.5F, 5.5F, -4.0F, 7, 7, 5, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -5.0F, 2.0F, -8.0F, 10, 8, 6, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 41, 15, 4.0F, 2.0F, -2.0F, 1, 8, 6, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 41, 15, -5.0F, 2.0F, -2.0F, 1, 8, 6, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 37, 54, -3.0F, 5.0F, 4.0F, 6, 2, 7, 0.0F, false));
      this.eyeL = new ModelRenderer(this);
      this.eyeL.func_78793_a(9.0F, 16.0F, -4.0F);
      this.eyeL.field_78804_l.add(new ModelBox(this.eyeL, 0, 15, -3.0F, -3.0F, -1.0F, 6, 6, 2, 0.0F, false));
      this.eyeR = new ModelRenderer(this);
      this.eyeR.func_78793_a(-9.0F, 16.0F, -4.0F);
      this.eyeR.field_78804_l.add(new ModelBox(this.eyeR, 0, 15, -3.0F, -3.0F, -1.0F, 6, 6, 2, 0.0F, true));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-5.5F, 15.0F, 7.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 53, 6, -18.5F, 0.0F, -5.0F, 19, 1, 10, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 58, 6, -18.5F, 1.0F, -5.0F, 1, 7, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 58, 6, -18.5F, 1.0F, 4.0F, 1, 7, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 58, 6, -18.5F, 1.0F, 2.0F, 1, 7, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 58, 6, -18.5F, 1.0F, -3.0F, 1, 7, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 64, 2, -17.5F, -0.5F, -4.0F, 18, 1, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 64, 2, -17.5F, -0.5F, 1.0F, 18, 1, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 64, 2, -17.5F, -0.5F, -2.0F, 18, 1, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 64, 2, -17.5F, -0.5F, 3.0F, 18, 1, 1, 0.0F, true));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(-18.0F, 1.5F, 0.0F);
      this.WingR.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.0F, 0.0F, -1.1345F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 66, 19, 1.5F, 15.5F, -1.0F, 5, 1, 2, 0.0F, true));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 59, 19, 0.5F, 0.5F, -1.0F, 1, 16, 2, 0.0F, true));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(5.5F, 15.0F, 7.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 53, 6, -0.5F, 0.0F, -5.0F, 19, 1, 10, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 58, 6, 17.5F, 1.0F, -5.0F, 1, 7, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 58, 6, 17.5F, 1.0F, 4.0F, 1, 7, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 58, 6, 17.5F, 1.0F, 2.0F, 1, 7, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 58, 6, 17.5F, 1.0F, -3.0F, 1, 7, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 64, 2, -0.5F, -0.5F, -4.0F, 18, 1, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 64, 2, -0.5F, -0.5F, 1.0F, 18, 1, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 64, 2, -0.5F, -0.5F, -2.0F, 18, 1, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 64, 2, -0.5F, -0.5F, 3.0F, 18, 1, 1, 0.0F, false));
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(18.0F, 1.5F, 0.0F);
      this.WingL.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, 0.0F, 0.0F, 1.1345F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 66, 19, -6.5F, 15.5F, -1.0F, 5, 1, 2, 0.0F, false));
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 59, 19, -1.5F, 0.5F, -1.0F, 1, 16, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Sac.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.eyeL.func_78785_a(f5);
      this.eyeR.func_78785_a(f5);
      this.WingR.func_78785_a(f5);
      this.WingL.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.WingL.field_78808_h = -0.3F + 0.6F * MathHelper.func_76126_a(ageInTicks * 0.3F);
      this.WingR.field_78808_h = -this.WingL.field_78808_h;
      this.eyeL.field_78796_g = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.eyeL.field_78795_f = 0.2F * MathHelper.func_76134_b(ageInTicks * 0.075F);
      this.eyeR.field_78796_g = this.eyeL.field_78796_g;
      this.eyeR.field_78795_f = this.eyeL.field_78795_f;
   }
}
