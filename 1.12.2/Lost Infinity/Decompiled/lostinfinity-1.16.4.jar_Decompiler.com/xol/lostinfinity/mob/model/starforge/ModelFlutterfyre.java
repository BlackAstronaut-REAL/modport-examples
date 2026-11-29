package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelFlutterfyre extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer wingL;
   public ModelRenderer wingR;
   public ModelRenderer head;
   public ModelRenderer head2;
   public ModelRenderer head3;
   public ModelRenderer head4;
   public ModelRenderer head5;
   public ModelRenderer tail1;
   public ModelRenderer tail2;
   public ModelRenderer tail3;
   public ModelRenderer tail4;
   public ModelRenderer tail5;
   public ModelRenderer tail6;
   public ModelRenderer body2;
   public ModelRenderer bodylight;

   public ModelFlutterfyre() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.tail4 = new ModelRenderer(this, 45, 0);
      this.tail4.func_78793_a(-2.5F, 16.0F, 5.0F);
      this.tail4.func_78790_a(-1.0F, -1.5F, 1.0F, 1, 3, 6, 0.0F);
      this.tail6 = new ModelRenderer(this, 45, 0);
      this.tail6.func_78793_a(0.0F, 17.5F, 5.0F);
      this.tail6.func_78790_a(-1.0F, -1.5F, 1.0F, 1, 3, 6, 0.0F);
      this.wingR = new ModelRenderer(this, 0, 13);
      this.wingR.field_78809_i = true;
      this.wingR.func_78793_a(-3.3F, 14.5F, 1.0F);
      this.wingR.func_78790_a(-9.0F, 0.0F, -3.5F, 9, 1, 7, 0.0F);
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78793_a(0.0F, 15.0F, -3.0F);
      this.body.func_78790_a(-4.0F, 0.0F, 0.0F, 8, 4, 8, 0.0F);
      this.tail1 = new ModelRenderer(this, 32, 0);
      this.tail1.func_78793_a(-2.5F, 16.0F, 5.0F);
      this.tail1.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 1, 5, 0.0F);
      this.head4 = new ModelRenderer(this, 14, 26);
      this.head4.func_78793_a(0.0F, 15.5F, -3.5F);
      this.head4.func_78790_a(-2.5F, -6.0F, -1.5F, 2, 2, 2, 0.0F);
      this.tail2 = new ModelRenderer(this, 32, 0);
      this.tail2.func_78793_a(2.5F, 16.0F, 5.0F);
      this.tail2.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 1, 5, 0.0F);
      this.tail3 = new ModelRenderer(this, 32, 0);
      this.tail3.func_78793_a(0.0F, 17.5F, 5.0F);
      this.tail3.func_78790_a(-0.5F, -0.5F, 0.0F, 1, 1, 5, 0.0F);
      this.bodylight = new ModelRenderer(this, 30, 23);
      this.bodylight.func_78793_a(0.0F, 15.0F, -3.0F);
      this.bodylight.func_78790_a(-3.5F, 3.5F, 0.5F, 7, 1, 7, 0.0F);
      this.head3 = new ModelRenderer(this, 14, 22);
      this.head3.func_78793_a(0.0F, 15.5F, -3.5F);
      this.head3.func_78790_a(1.0F, -4.0F, -1.0F, 1, 2, 1, 0.0F);
      this.head = new ModelRenderer(this, 0, 24);
      this.head.func_78793_a(0.0F, 15.5F, -3.5F);
      this.head.func_78790_a(-2.0F, -2.0F, -1.0F, 4, 4, 2, 0.0F);
      this.head5 = new ModelRenderer(this, 14, 26);
      this.head5.func_78793_a(0.0F, 15.5F, -3.5F);
      this.head5.func_78790_a(0.5F, -6.0F, -1.5F, 2, 2, 2, 0.0F);
      this.tail5 = new ModelRenderer(this, 45, 0);
      this.tail5.func_78793_a(2.5F, 16.0F, 5.0F);
      this.tail5.func_78790_a(-1.0F, -1.5F, 1.0F, 1, 3, 6, 0.0F);
      this.wingL = new ModelRenderer(this, 0, 13);
      this.wingL.func_78793_a(3.3F, 14.5F, 1.0F);
      this.wingL.func_78790_a(0.0F, 0.0F, -3.5F, 9, 1, 7, 0.0F);
      this.head2 = new ModelRenderer(this, 14, 22);
      this.head2.func_78793_a(0.0F, 15.5F, -3.5F);
      this.head2.func_78790_a(-2.0F, -4.0F, -1.0F, 1, 2, 1, 0.0F);
      this.body2 = new ModelRenderer(this, 30, 10);
      this.body2.func_78793_a(0.0F, 15.0F, -3.0F);
      this.body2.func_78790_a(-4.0F, 4.0F, 0.0F, 8, 1, 8, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.tail4.func_78785_a(f5);
      this.tail6.func_78785_a(f5);
      this.wingR.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.tail3.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.8F);
      this.bodylight.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.head3.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.head5.func_78785_a(f5);
      this.tail5.func_78785_a(f5);
      this.wingL.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.body2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.wingL.field_78808_h = MathHelper.func_76134_b(ageInTicks * 1.5F) * (float)Math.PI * 0.15F;
      this.wingR.field_78808_h = -this.wingL.field_78808_h;
      this.tail1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F;
      this.tail2.field_78795_f = this.tail1.field_78795_f;
      this.tail3.field_78795_f = this.tail1.field_78795_f;
      this.tail4.field_78795_f = this.tail1.field_78795_f;
      this.tail5.field_78795_f = this.tail1.field_78795_f;
      this.tail6.field_78795_f = this.tail1.field_78795_f;
   }
}
