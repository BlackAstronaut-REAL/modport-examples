package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelShimmer extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer head;
   public ModelRenderer body2;
   public ModelRenderer body3;
   public ModelRenderer body4;
   public ModelRenderer legr1;
   public ModelRenderer legr2;
   public ModelRenderer legr3;
   public ModelRenderer legl1;
   public ModelRenderer legl3;
   public ModelRenderer legl2;
   public ModelRenderer body5;
   public ModelRenderer spine1;
   public ModelRenderer spine2;
   public ModelRenderer spine3;

   public ModelShimmer() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.legl2 = new ModelRenderer(this, 32, 18);
      this.legl2.func_78793_a(5.0F, 18.0F, 2.0F);
      this.legl2.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 4, 1, 0.0F);
      this.spine3 = new ModelRenderer(this, 35, 0);
      this.spine3.func_78793_a(0.0F, 17.0F, 5.5F);
      this.spine3.func_78790_a(-1.0F, -6.0F, -1.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.spine3, -0.61086524F, 0.0F, 0.0F);
      this.legr1 = new ModelRenderer(this, 32, 18);
      this.legr1.func_78793_a(-5.0F, 18.0F, 5.0F);
      this.legr1.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 4, 1, 0.0F);
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78793_a(0.0F, 15.0F, -3.0F);
      this.body.func_78790_a(-4.0F, 0.0F, 0.0F, 8, 4, 10, 0.0F);
      this.spine2 = new ModelRenderer(this, 35, 0);
      this.spine2.func_78793_a(0.0F, 16.0F, 2.0F);
      this.spine2.func_78790_a(-1.0F, -6.0F, -1.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.spine2, -0.61086524F, 0.0F, 0.0F);
      this.legl3 = new ModelRenderer(this, 32, 18);
      this.legl3.func_78793_a(5.0F, 18.0F, -1.0F);
      this.legl3.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 4, 1, 0.0F);
      this.spine1 = new ModelRenderer(this, 35, 0);
      this.spine1.func_78793_a(0.0F, 15.0F, -1.5F);
      this.spine1.func_78790_a(-1.0F, -6.0F, -1.0F, 2, 6, 2, 0.0F);
      this.setRotateAngle(this.spine1, -0.61086524F, 0.0F, 0.0F);
      this.legl1 = new ModelRenderer(this, 32, 18);
      this.legl1.func_78793_a(5.0F, 18.0F, 5.0F);
      this.legl1.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 4, 1, 0.0F);
      this.head = new ModelRenderer(this, 0, 24);
      this.head.func_78793_a(0.0F, 15.5F, -4.0F);
      this.head.func_78790_a(-2.0F, -2.0F, -1.0F, 4, 4, 2, 0.0F);
      this.body2 = new ModelRenderer(this, 0, 16);
      this.body2.func_78793_a(0.0F, 16.5F, -2.0F);
      this.body2.func_78790_a(-6.0F, 0.0F, 0.0F, 12, 2, 2, 0.0F);
      this.legr2 = new ModelRenderer(this, 32, 18);
      this.legr2.func_78793_a(-5.0F, 18.0F, 2.0F);
      this.legr2.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 4, 1, 0.0F);
      this.body5 = new ModelRenderer(this, 35, 5);
      this.body5.func_78793_a(0.0F, 15.0F, -3.0F);
      this.body5.func_78790_a(-2.0F, -1.0F, 0.0F, 4, 1, 10, 0.0F);
      this.body3 = new ModelRenderer(this, 0, 16);
      this.body3.func_78793_a(0.0F, 16.5F, 1.0F);
      this.body3.func_78790_a(-6.0F, 0.0F, 0.0F, 12, 2, 2, 0.0F);
      this.body4 = new ModelRenderer(this, 0, 16);
      this.body4.func_78793_a(0.0F, 16.5F, 4.0F);
      this.body4.func_78790_a(-6.0F, 0.0F, 0.0F, 12, 2, 2, 0.0F);
      this.legr3 = new ModelRenderer(this, 32, 18);
      this.legr3.func_78793_a(-5.0F, 18.0F, -1.0F);
      this.legr3.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 4, 1, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, (float)Math.sin((double)f2 * 0.05));
      this.legl2.func_78785_a(f5);
      this.spine3.func_78785_a(f5);
      this.legr1.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.spine2.func_78785_a(f5);
      this.legl3.func_78785_a(f5);
      this.spine1.func_78785_a(f5);
      this.legl1.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      this.legr2.func_78785_a(f5);
      this.body5.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.body4.func_78785_a(f5);
      this.legr3.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legl1.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.3F) * (float)Math.PI * 0.15F;
      this.legr1.field_78808_h = -this.legl1.field_78808_h;
      this.legl2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.3F) * (float)Math.PI * 0.15F;
      this.legr2.field_78808_h = -this.legl2.field_78808_h;
      this.legl3.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.3F) * (float)Math.PI * 0.15F;
      this.legr3.field_78808_h = -this.legl3.field_78808_h;
      this.spine1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F - 0.61086524F;
      this.spine2.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F - 0.61086524F;
      this.spine3.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F - 0.61086524F;
   }
}
