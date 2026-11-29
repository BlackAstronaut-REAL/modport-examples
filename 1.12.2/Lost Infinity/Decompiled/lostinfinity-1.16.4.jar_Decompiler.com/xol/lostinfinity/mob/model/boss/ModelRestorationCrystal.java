package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelRestorationCrystal extends ModelBase {
   public ModelRenderer shape1;
   public ModelRenderer crys1;
   public ModelRenderer crys2;
   public ModelRenderer crys3;
   public ModelRenderer crys4;
   public ModelRenderer shape2;
   public ModelRenderer shape3;

   public ModelRestorationCrystal() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.shape3 = new ModelRenderer(this, 0, 34);
      this.shape3.func_78793_a(0.0F, 8.0F, 0.0F);
      this.shape3.func_78790_a(-3.0F, 0.0F, -3.0F, 6, 4, 6, 0.0F);
      this.crys4 = new ModelRenderer(this, 0, 0);
      this.crys4.func_78793_a(0.0F, 16.0F, 0.0F);
      this.crys4.func_78790_a(4.0F, -13.0F, -8.0F, 4, 8, 4, 0.0F);
      this.crys2 = new ModelRenderer(this, 0, 0);
      this.crys2.func_78793_a(0.0F, 16.0F, 0.0F);
      this.crys2.func_78790_a(-8.0F, -13.0F, 4.0F, 4, 8, 4, 0.0F);
      this.shape2 = new ModelRenderer(this, 0, 20);
      this.shape2.func_78793_a(0.0F, 12.0F, 0.0F);
      this.shape2.func_78790_a(-4.0F, 0.0F, -4.0F, 8, 4, 8, 0.0F);
      this.crys1 = new ModelRenderer(this, 0, 0);
      this.crys1.func_78793_a(0.0F, 16.0F, 0.0F);
      this.crys1.func_78790_a(-8.0F, -13.0F, -8.0F, 4, 8, 4, 0.0F);
      this.crys3 = new ModelRenderer(this, 0, 0);
      this.crys3.func_78793_a(0.0F, 16.0F, 0.0F);
      this.crys3.func_78790_a(4.0F, -13.0F, 4.0F, 4, 8, 4, 0.0F);
      this.shape1 = new ModelRenderer(this, 0, 0);
      this.shape1.func_78793_a(0.0F, 16.0F, 0.0F);
      this.shape1.func_78790_a(-8.0F, 0.0F, -8.0F, 16, 2, 16, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F + 0.2F * MathHelper.func_76126_a(f2 * 0.1F));
      this.crys4.func_78785_a(f5);
      this.crys2.func_78785_a(f5);
      this.crys1.func_78785_a(f5);
      this.crys3.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.shape2.func_78785_a(f5);
      this.shape1.func_78785_a(f5);
      this.shape3.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.crys1.field_78796_g = ageInTicks * 0.03F;
      this.crys2.field_78796_g = ageInTicks * 0.03F;
      this.crys3.field_78796_g = ageInTicks * 0.03F;
      this.crys4.field_78796_g = ageInTicks * 0.03F;
      this.shape1.field_78796_g = ageInTicks * -0.01F;
      this.shape2.field_78796_g = ageInTicks * 0.02F;
      this.shape3.field_78796_g = ageInTicks * -0.03F;
   }
}
