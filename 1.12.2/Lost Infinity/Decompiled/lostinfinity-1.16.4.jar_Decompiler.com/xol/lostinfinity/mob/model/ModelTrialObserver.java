package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelTrialObserver extends ModelBase {
   public ModelRenderer eye;
   public ModelRenderer p2;
   public ModelRenderer p3;

   public ModelTrialObserver() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.p2 = new ModelRenderer(this, 0, 42);
      this.p2.func_78793_a(0.0F, 16.0F, 0.0F);
      this.p2.func_78790_a(-6.0F, -13.0F, -6.0F, 12, 2, 12, 0.0F);
      this.eye = new ModelRenderer(this, 0, 0);
      this.eye.func_78793_a(0.0F, 16.0F, 0.0F);
      this.eye.func_78790_a(-6.0F, -6.0F, -6.0F, 12, 6, 12, 0.0F);
      this.p3 = new ModelRenderer(this, 0, 21);
      this.p3.func_78793_a(0.0F, 16.0F, 0.0F);
      this.p3.func_78790_a(-7.0F, -11.0F, -7.0F, 14, 5, 14, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.p2.func_78785_a(f5);
      this.eye.func_78785_a(f5);
      this.p3.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.p2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.05F) * (float)Math.PI * 0.1F;
      this.p3.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.05F) * (float)Math.PI * 0.1F;
      this.eye.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.05F) * (float)Math.PI * 0.1F;
      this.p2.field_78796_g = MathHelper.func_76126_a(ageInTicks * 0.03F) * (float)Math.PI * 0.1F;
      this.p3.field_78796_g = MathHelper.func_76126_a(ageInTicks * 0.03F) * (float)Math.PI * 0.1F;
      this.eye.field_78796_g = MathHelper.func_76126_a(ageInTicks * 0.03F) * (float)Math.PI * 0.1F;
   }
}
