package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantChicken extends ModelBase {
   public ModelRenderer head2;
   public ModelRenderer wingr;
   public ModelRenderer head3;
   public ModelRenderer legl;
   public ModelRenderer wingl;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer legr;
   public ModelRenderer wingr2;
   public ModelRenderer wingl2;
   public ModelRenderer wingr3;
   public ModelRenderer wingl3;
   public ModelRenderer fin1;
   public ModelRenderer fin2;
   public ModelRenderer fin3;
   public ModelRenderer fin4;
   public ModelRenderer fin5;

   public ModelDeviantChicken() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.wingr3 = new ModelRenderer(this, 33, 5);
      this.wingr3.field_78809_i = true;
      this.wingr3.func_78793_a(-4.0F, 7.0F, 0.0F);
      this.wingr3.func_78790_a(0.0F, 4.0F, 1.0F, 1, 8, 2, 0.0F);
      this.wingr = new ModelRenderer(this, 24, 13);
      this.wingr.func_78793_a(-4.0F, 7.0F, 0.0F);
      this.wingr.func_78790_a(0.0F, 0.0F, -3.0F, 1, 4, 6, 0.0F);
      this.head3 = new ModelRenderer(this, 14, 0);
      this.head3.func_78793_a(0.0F, 11.0F, -4.0F);
      this.head3.func_78790_a(-2.0F, -4.0F, -4.0F, 4, 2, 2, 0.0F);
      this.body = new ModelRenderer(this, 0, 9);
      this.body.func_78793_a(0.0F, 10.0F, 0.0F);
      this.body.func_78790_a(-3.0F, -4.0F, -3.0F, 6, 8, 6, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.fin3 = new ModelRenderer(this, 45, 15);
      this.fin3.func_78793_a(0.0F, 10.0F, 0.0F);
      this.fin3.func_78790_a(-1.5F, -1.8F, -2.7F, 1, 6, 6, 0.0F);
      this.setRotateAngle(this.fin3, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.wingl2 = new ModelRenderer(this, 33, 5);
      this.wingl2.func_78793_a(4.0F, 7.0F, 0.0F);
      this.wingl2.func_78790_a(-1.0F, 4.0F, -3.0F, 1, 8, 2, 0.0F);
      this.wingr2 = new ModelRenderer(this, 33, 5);
      this.wingr2.field_78809_i = true;
      this.wingr2.func_78793_a(-4.0F, 7.0F, 0.0F);
      this.wingr2.func_78790_a(0.0F, 4.0F, -3.0F, 1, 8, 2, 0.0F);
      this.fin1 = new ModelRenderer(this, 45, 15);
      this.fin1.func_78793_a(0.0F, 10.0F, 0.0F);
      this.fin1.func_78790_a(-2.5F, -3.8F, -1.8F, 1, 6, 6, 0.0F);
      this.setRotateAngle(this.fin1, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.wingl3 = new ModelRenderer(this, 33, 5);
      this.wingl3.func_78793_a(4.0F, 7.0F, 0.0F);
      this.wingl3.func_78790_a(-1.0F, 4.0F, 1.0F, 1, 8, 2, 0.0F);
      this.legr = new ModelRenderer(this, 45, 0);
      this.legr.func_78793_a(-2.0F, 13.0F, 1.0F);
      this.legr.func_78790_a(-1.0F, 0.0F, -3.0F, 3, 11, 3, 0.0F);
      this.fin4 = new ModelRenderer(this, 45, 15);
      this.fin4.func_78793_a(0.0F, 10.0F, 0.0F);
      this.fin4.func_78790_a(-0.5F, -3.8F, -2.7F, 1, 6, 6, 0.0F);
      this.setRotateAngle(this.fin4, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.head2 = new ModelRenderer(this, 14, 4);
      this.head2.func_78793_a(0.0F, 11.0F, -4.0F);
      this.head2.func_78790_a(-1.0F, -2.0F, -3.0F, 2, 2, 2, 0.0F);
      this.legl = new ModelRenderer(this, 45, 0);
      this.legl.func_78793_a(1.0F, 13.0F, 1.0F);
      this.legl.func_78790_a(-1.0F, 0.0F, -3.0F, 3, 11, 3, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 11.0F, -4.0F);
      this.head.func_78790_a(-2.0F, -6.0F, -2.0F, 4, 6, 3, 0.0F);
      this.wingl = new ModelRenderer(this, 24, 13);
      this.wingl.func_78793_a(4.0F, 7.0F, 0.0F);
      this.wingl.func_78790_a(-1.0F, 0.0F, -3.0F, 1, 4, 6, 0.0F);
      this.fin2 = new ModelRenderer(this, 45, 15);
      this.fin2.func_78793_a(0.0F, 10.0F, 0.0F);
      this.fin2.func_78790_a(0.5F, -1.8F, -2.7F, 1, 6, 6, 0.0F);
      this.setRotateAngle(this.fin2, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.fin5 = new ModelRenderer(this, 45, 15);
      this.fin5.func_78793_a(0.0F, 10.0F, 0.0F);
      this.fin5.func_78790_a(1.5F, -3.8F, -1.8F, 1, 6, 6, 0.0F);
      this.setRotateAngle(this.fin5, ((float)Math.PI / 4F), 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.wingr3.func_78785_a(f5);
      this.wingr.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.fin3.func_78785_a(f5);
      this.wingl2.func_78785_a(f5);
      this.wingr2.func_78785_a(f5);
      this.fin1.func_78785_a(f5);
      this.wingl3.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.fin4.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.wingl.func_78785_a(f5);
      this.fin2.func_78785_a(f5);
      this.fin5.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = this.head.field_78795_f;
      this.head2.field_78796_g = this.head.field_78796_g;
      this.head3.field_78795_f = this.head.field_78795_f;
      this.head3.field_78796_g = this.head.field_78796_g;
      this.body.field_78795_f = ((float)Math.PI / 2F);
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.wingl.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F - 0.5F;
      this.wingr.field_78808_h = -this.wingl.field_78808_h;
      this.wingl2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F - 0.5F;
      this.wingr2.field_78808_h = -this.wingl.field_78808_h;
      this.wingl2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F - 0.5F;
      this.wingr2.field_78808_h = -this.wingl.field_78808_h;
      this.wingl3.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F - 0.5F;
      this.wingr3.field_78808_h = -this.wingl.field_78808_h;
   }
}
