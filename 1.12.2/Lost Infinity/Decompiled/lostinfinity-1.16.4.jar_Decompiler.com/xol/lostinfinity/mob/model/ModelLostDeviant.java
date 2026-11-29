package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelLostDeviant extends ModelBase {
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer bodycage;
   public ModelRenderer wingr;
   public ModelRenderer wingl;

   public ModelLostDeviant() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this, 32, 0);
      this.body.func_78793_a(0.0F, 3.0F, 0.0F);
      this.body.func_78790_a(-5.0F, 0.0F, -3.0F, 10, 12, 6, 0.0F);
      this.wingl = new ModelRenderer(this, 37, 37);
      this.wingl.field_78809_i = true;
      this.wingl.func_78793_a(2.0F, 3.0F, 6.0F);
      this.wingl.func_78790_a(-0.5F, -1.0F, 0.0F, 1, 14, 12, 0.0F);
      this.bodycage = new ModelRenderer(this, 0, 18);
      this.bodycage.func_78793_a(0.0F, 3.0F, 0.0F);
      this.bodycage.func_78790_a(-6.0F, -1.0F, -6.0F, 12, 14, 12, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.wingr = new ModelRenderer(this, 37, 37);
      this.wingr.func_78793_a(-2.0F, 3.0F, 6.0F);
      this.wingr.func_78790_a(-0.5F, -1.0F, 0.0F, 1, 14, 12, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.3F + 0.5F * MathHelper.func_76126_a(f2 * 0.3F));
      this.body.func_78785_a(f5);
      this.wingl.func_78785_a(f5);
      this.bodycage.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.wingr.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.wingl.field_78796_g = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.17F + 0.3F;
      this.wingr.field_78796_g = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * -0.17F - 0.3F;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.bodycage.field_78796_g = ageInTicks * -0.15F;
   }
}
