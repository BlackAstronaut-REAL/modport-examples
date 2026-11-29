package xol.lostinfinity.mob.model.cthulhu;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

public class ModelCthulhuHealingOrb extends ModelBase {
   public ModelRenderer inside;
   public ModelRenderer spin;
   public ModelRenderer outside;

   public ModelCthulhuHealingOrb() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.spin = new ModelRenderer(this, 66, 0);
      this.spin.func_78793_a(0.0F, 14.0F, 0.0F);
      this.spin.func_78790_a(-5.0F, -5.0F, -5.0F, 10, 10, 10, 0.0F);
      this.inside = new ModelRenderer(this, 0, 32);
      this.inside.func_78793_a(0.0F, 14.0F, 0.0F);
      this.inside.func_78790_a(-3.0F, -3.0F, -3.0F, 6, 6, 6, 0.0F);
      this.outside = new ModelRenderer(this, 0, 0);
      this.outside.func_78793_a(0.0F, 14.0F, 0.0F);
      this.outside.func_78790_a(-8.0F, -8.0F, -8.0F, 16, 16, 16, 0.0F);
   }

   public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
      this.inside.func_78785_a(scale);
      this.spin.func_78785_a(scale);
      this.outside.func_78785_a(scale);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.spin.field_78796_g = ageInTicks * 0.05F;
      this.inside.field_78796_g = ageInTicks * -0.02F;
      this.outside.field_78796_g = ageInTicks * -0.02F;
   }

   private void render(float scale) {
      this.inside.func_78785_a(scale);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.2F);
      this.spin.func_78785_a(scale);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.outside.func_78785_a(scale);
      GlStateManager.func_179084_k();
   }
}
