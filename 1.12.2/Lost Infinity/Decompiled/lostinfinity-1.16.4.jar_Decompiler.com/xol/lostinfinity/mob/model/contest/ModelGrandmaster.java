package xol.lostinfinity.mob.model.contest;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGrandmaster extends ModelBase {
   public ModelRenderer head;
   public ModelRenderer armr;
   public ModelRenderer arml;
   public ModelRenderer legl;
   public ModelRenderer bodytop;
   public ModelRenderer coat;
   public ModelRenderer legr;
   public ModelRenderer head2;
   public ModelRenderer head3;
   public ModelRenderer head4;
   public ModelRenderer head5;

   public ModelGrandmaster() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head5 = new ModelRenderer(this, 40, 10);
      this.head5.field_78809_i = true;
      this.head5.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head5.func_78790_a(2.5F, -9.0F, -2.5F, 2, 3, 6, 0.0F);
      this.armr = new ModelRenderer(this, 44, 22);
      this.armr.func_78793_a(0.0F, 3.0F, 0.0F);
      this.armr.func_78790_a(-8.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.head2 = new ModelRenderer(this, 34, 0);
      this.head2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head2.func_78790_a(-2.0F, -10.0F, -4.5F, 4, 3, 6, 0.0F);
      this.head3 = new ModelRenderer(this, 24, 0);
      this.head3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head3.func_78790_a(-1.5F, -11.0F, -4.0F, 3, 1, 3, 0.0F);
      this.head4 = new ModelRenderer(this, 40, 10);
      this.head4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head4.func_78790_a(-4.5F, -9.0F, -2.5F, 2, 3, 6, 0.0F);
      this.coat = new ModelRenderer(this, 0, 38);
      this.coat.func_78793_a(0.0F, 0.0F, 0.0F);
      this.coat.func_78790_a(-4.0F, 0.0F, -3.0F, 8, 18, 6, 0.5F);
      this.arml = new ModelRenderer(this, 44, 22);
      this.arml.func_78793_a(0.0F, 3.0F, 0.0F);
      this.arml.func_78790_a(4.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.legl = new ModelRenderer(this, 0, 22);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(2.0F, 12.0F, 0.0F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.bodytop = new ModelRenderer(this, 16, 20);
      this.bodytop.func_78793_a(0.0F, 0.0F, 0.0F);
      this.bodytop.func_78790_a(-4.0F, 0.0F, -3.0F, 8, 12, 6, 0.0F);
      this.legr = new ModelRenderer(this, 0, 22);
      this.legr.func_78793_a(-2.0F, 12.0F, 0.0F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, (float)((double)(0.6F + 0.1F * MathHelper.func_76126_a(f2 * 0.5F)) + entity.field_70170_p.field_73012_v.nextDouble() * (double)0.1F));
      this.head5.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.coat.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.bodytop.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head3.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head4.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head4.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head5.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head5.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.armr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.arml.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
   }
}
