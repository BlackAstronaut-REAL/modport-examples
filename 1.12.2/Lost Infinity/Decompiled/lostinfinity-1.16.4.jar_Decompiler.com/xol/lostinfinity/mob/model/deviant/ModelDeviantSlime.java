package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

public class ModelDeviantSlime extends ModelBase {
   public ModelRenderer outer;
   public ModelRenderer middle;
   public ModelRenderer inner;
   public ModelRenderer eye1;
   public ModelRenderer eye2;
   public ModelRenderer eye3;
   public ModelRenderer mouth;

   public ModelDeviantSlime() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.inner = new ModelRenderer(this, 0, 46);
      this.inner.func_78793_a(0.0F, 24.0F, 0.0F);
      this.inner.func_78790_a(-4.0F, -10.0F, -4.0F, 8, 8, 8, 0.0F);
      this.eye2 = new ModelRenderer(this, 42, 49);
      this.eye2.func_78793_a(0.0F, 24.0F, 0.0F);
      this.eye2.func_78790_a(1.5F, -8.5F, -4.5F, 2, 2, 2, 0.0F);
      this.outer = new ModelRenderer(this, 0, 0);
      this.outer.func_78793_a(0.0F, 24.0F, 0.0F);
      this.outer.func_78790_a(-6.0F, -12.0F, -6.0F, 12, 12, 12, 0.0F);
      this.mouth = new ModelRenderer(this, 42, 56);
      this.mouth.func_78793_a(0.0F, 24.0F, 0.0F);
      this.mouth.func_78790_a(0.5F, -5.0F, -4.5F, 1, 1, 1, 0.0F);
      this.middle = new ModelRenderer(this, 0, 25);
      this.middle.func_78793_a(0.0F, 24.0F, 0.0F);
      this.middle.func_78790_a(-5.0F, -11.0F, -5.0F, 10, 10, 10, 0.0F);
      this.eye1 = new ModelRenderer(this, 42, 49);
      this.eye1.func_78793_a(0.0F, 24.0F, 0.0F);
      this.eye1.func_78790_a(-3.5F, -8.5F, -4.5F, 2, 2, 2, 0.0F);
      this.eye3 = new ModelRenderer(this, 42, 49);
      this.eye3.func_78793_a(0.0F, 24.0F, 0.0F);
      this.eye3.func_78790_a(-1.0F, -9.5F, -4.5F, 2, 2, 2, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.eye1.func_78785_a(f5);
      this.eye2.func_78785_a(f5);
      this.eye3.func_78785_a(f5);
      this.mouth.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.8F);
      this.inner.func_78785_a(f5);
      GlStateManager.func_179084_k();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.65F);
      this.middle.func_78785_a(f5);
      GlStateManager.func_179084_k();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.45F);
      this.outer.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }
}
