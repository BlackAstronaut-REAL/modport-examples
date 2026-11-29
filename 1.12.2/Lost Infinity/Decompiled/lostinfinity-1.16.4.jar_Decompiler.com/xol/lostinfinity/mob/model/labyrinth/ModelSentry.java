package xol.lostinfinity.mob.model.labyrinth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelSentry extends ModelBase {
   private final ModelRenderer Leg4;
   private final ModelRenderer Body_r1;
   private final ModelRenderer Leg2;
   private final ModelRenderer Body_r2;
   private final ModelRenderer Leg3;
   private final ModelRenderer Body_r3;
   private final ModelRenderer Leg1;
   private final ModelRenderer Body_r4;
   private final ModelRenderer Body;
   private final ModelRenderer Tower;

   public ModelSentry() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Leg4 = new ModelRenderer(this);
      this.Leg4.func_78793_a(-5.5F, 18.5F, -1.0F);
      this.setRotationAngle(this.Leg4, 0.0F, -0.4363F, 0.0F);
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg4.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.0F, 0.0F, 0.2618F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 10, 5, -8.5F, 0.5F, -1.0F, 2, 10, 2, 0.3F, true));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 7, -8.5F, 6.5F, -1.0F, 2, 4, 2, 0.0F, true));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 0, -8.5F, 1.5F, -1.0F, 2, 4, 2, 0.0F, true));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 24, -9.0F, -1.5F, -1.5F, 13, 2, 3, 0.0F, true));
      this.Leg2 = new ModelRenderer(this);
      this.Leg2.func_78793_a(5.5F, 18.5F, -1.0F);
      this.setRotationAngle(this.Leg2, 0.0F, 0.4363F, 0.0F);
      this.Body_r2 = new ModelRenderer(this);
      this.Body_r2.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg2.func_78792_a(this.Body_r2);
      this.setRotationAngle(this.Body_r2, 0.0F, 0.0F, -0.2618F);
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 10, 5, 6.5F, 0.5F, -1.0F, 2, 10, 2, 0.3F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 0, 7, 6.5F, 6.5F, -1.0F, 2, 4, 2, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 0, 0, 6.5F, 1.5F, -1.0F, 2, 4, 2, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 0, 24, -4.0F, -1.5F, -1.5F, 13, 2, 3, 0.0F, false));
      this.Leg3 = new ModelRenderer(this);
      this.Leg3.func_78793_a(-5.5F, 18.5F, 10.0F);
      this.setRotationAngle(this.Leg3, 0.0F, 0.3491F, 0.0F);
      this.Body_r3 = new ModelRenderer(this);
      this.Body_r3.func_78793_a(-3.0F, -1.0F, 0.0F);
      this.Leg3.func_78792_a(this.Body_r3);
      this.setRotationAngle(this.Body_r3, 0.0F, 0.0F, 0.2618F);
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 10, 5, -8.5F, 0.5F, -1.0F, 2, 10, 2, 0.3F, true));
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 0, 7, -8.5F, 6.5F, -1.0F, 2, 4, 2, 0.0F, true));
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 0, 0, -8.5F, 1.5F, -1.0F, 2, 4, 2, 0.0F, true));
      this.Body_r3.field_78804_l.add(new ModelBox(this.Body_r3, 0, 24, -9.0F, -1.5F, -1.5F, 13, 2, 3, 0.0F, true));
      this.Leg1 = new ModelRenderer(this);
      this.Leg1.func_78793_a(5.5F, 18.5F, 10.0F);
      this.setRotationAngle(this.Leg1, 0.0F, -0.3491F, 0.0F);
      this.Body_r4 = new ModelRenderer(this);
      this.Body_r4.func_78793_a(3.0F, -1.0F, 0.0F);
      this.Leg1.func_78792_a(this.Body_r4);
      this.setRotationAngle(this.Body_r4, 0.0F, 0.0F, -0.2618F);
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 10, 5, 6.5F, 0.5F, -1.0F, 2, 10, 2, 0.3F, false));
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 0, 7, 6.5F, 6.5F, -1.0F, 2, 4, 2, 0.0F, false));
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 0, 0, 6.5F, 1.5F, -1.0F, 2, 4, 2, 0.0F, false));
      this.Body_r4.field_78804_l.add(new ModelBox(this.Body_r4, 0, 24, -4.0F, -1.5F, -1.5F, 13, 2, 3, 0.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 17.0F, 4.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 2, 0, -6.0F, -2.0F, -9.0F, 12, 5, 18, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 29, -5.0F, -4.0F, -5.0F, 10, 2, 10, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 2, 0, -6.0F, -2.0F, -9.0F, 12, 5, 18, 0.0F, false));
      this.Tower = new ModelRenderer(this);
      this.Tower.func_78793_a(0.0F, 12.0F, 4.0F);
      this.Tower.field_78804_l.add(new ModelBox(this.Tower, 0, 56, -6.0F, -1.0F, -3.0F, 12, 2, 6, 0.0F, false));
      this.Tower.field_78804_l.add(new ModelBox(this.Tower, 38, 26, -6.0F, -12.0F, 0.0F, 12, 11, 1, 0.0F, false));
      this.Tower.field_78804_l.add(new ModelBox(this.Tower, 0, 47, -6.0F, -14.0F, -3.0F, 12, 2, 6, 0.0F, false));
      this.Tower.field_78804_l.add(new ModelBox(this.Tower, 38, 43, 6.0F, -14.0F, -3.0F, 2, 15, 6, 0.0F, false));
      this.Tower.field_78804_l.add(new ModelBox(this.Tower, 38, 43, -8.0F, -14.0F, -3.0F, 2, 15, 6, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Leg4.func_78785_a(f5);
      this.Leg2.func_78785_a(f5);
      this.Leg3.func_78785_a(f5);
      this.Leg1.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.Tower.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Leg1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.Leg1.field_78808_h = 0.5F * MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.Leg2.field_78795_f = MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.Leg2.field_78808_h = 0.5F * MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.Leg3.field_78795_f = this.Leg1.field_78795_f;
      this.Leg3.field_78808_h = -this.Leg1.field_78808_h;
      this.Leg4.field_78795_f = this.Leg2.field_78795_f;
      this.Leg4.field_78808_h = -this.Leg2.field_78808_h;
      this.Tower.field_78796_g = ageInTicks * 0.1F;
   }
}
