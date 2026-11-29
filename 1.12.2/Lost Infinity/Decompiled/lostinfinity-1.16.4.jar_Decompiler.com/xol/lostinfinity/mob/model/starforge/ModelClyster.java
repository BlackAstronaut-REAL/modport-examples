package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityClyster;

public class ModelClyster extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer head1;
   public ModelRenderer head2;
   public ModelRenderer rot1;
   public ModelRenderer rot2;
   public ModelRenderer rot3;
   public ModelRenderer rot4;
   public ModelRenderer fin1;
   public ModelRenderer fin2;

   public ModelClyster() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head2 = new ModelRenderer(this, 0, 0);
      this.head2.field_78809_i = true;
      this.head2.func_78793_a(0.0F, 11.0F, -8.0F);
      this.head2.func_78790_a(2.0F, -4.0F, -3.0F, 2, 8, 6, 0.0F);
      this.rot4 = new ModelRenderer(this, 39, 27);
      this.rot4.field_78809_i = true;
      this.rot4.func_78793_a(0.0F, 11.0F, -8.0F);
      this.rot4.func_78790_a(-2.0F, -1.0F, -8.0F, 4, 2, 8, 0.0F);
      this.head1 = new ModelRenderer(this, 0, 0);
      this.head1.func_78793_a(0.0F, 11.0F, -8.0F);
      this.head1.func_78790_a(-4.0F, -4.0F, -3.0F, 2, 8, 6, 0.0F);
      this.legfr = new ModelRenderer(this, 0, 44);
      this.legfr.func_78793_a(-3.0F, 18.0F, -5.0F);
      this.legfr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.fin2 = new ModelRenderer(this, 28, 39);
      this.fin2.func_78793_a(5.0F, 13.0F, -5.0F);
      this.fin2.func_78790_a(-0.5F, 0.0F, -4.0F, 1, 16, 8, 0.0F);
      this.setRotateAngle(this.fin2, 2.1816616F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 28, 0);
      this.body.func_78793_a(0.0F, 11.0F, 2.0F);
      this.body.func_78790_a(-5.0F, -10.0F, -7.0F, 10, 16, 8, 0.0F);
      this.setRotateAngle(this.body, ((float)Math.PI / 2F), 0.0F, 0.0F);
      this.legbl = new ModelRenderer(this, 0, 44);
      this.legbl.func_78793_a(3.0F, 18.0F, 7.0F);
      this.legbl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.rot1 = new ModelRenderer(this, 1, 17);
      this.rot1.field_78809_i = true;
      this.rot1.func_78793_a(0.0F, 11.0F, -8.0F);
      this.rot1.func_78790_a(-2.0F, -8.0F, -1.0F, 4, 8, 2, 0.0F);
      this.rot2 = new ModelRenderer(this, 1, 28);
      this.rot2.field_78809_i = true;
      this.rot2.func_78793_a(0.0F, 11.0F, -8.0F);
      this.rot2.func_78790_a(-2.0F, 0.0F, -1.0F, 4, 8, 2, 0.0F);
      this.fin1 = new ModelRenderer(this, 28, 39);
      this.fin1.func_78793_a(-5.0F, 13.0F, -5.0F);
      this.fin1.func_78790_a(-0.5F, 0.0F, -4.0F, 1, 16, 8, 0.0F);
      this.setRotateAngle(this.fin1, 2.1816616F, 0.0F, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 44);
      this.legfl.func_78793_a(3.0F, 18.0F, -5.0F);
      this.legfl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 44);
      this.legbr.func_78793_a(-3.0F, 18.0F, 7.0F);
      this.legbr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.rot3 = new ModelRenderer(this, 14, 27);
      this.rot3.field_78809_i = true;
      this.rot3.func_78793_a(0.0F, 11.0F, -8.0F);
      this.rot3.func_78790_a(-2.0F, -1.0F, 0.0F, 4, 2, 8, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.9F);
      this.head2.func_78785_a(f5);
      this.rot4.func_78785_a(f5);
      this.head1.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.fin2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.rot1.func_78785_a(f5);
      this.rot2.func_78785_a(f5);
      this.fin1.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.rot3.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      EntityClyster clyster = (EntityClyster)entityIn;
      this.rot1.field_78795_f = ageInTicks * (clyster.getAngry() ? 0.6F : 0.1F);
      this.rot2.field_78795_f = this.rot1.field_78795_f;
      this.rot3.field_78795_f = this.rot1.field_78795_f;
      this.rot4.field_78795_f = this.rot1.field_78795_f;
      this.fin1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.15F + 2.1816616F;
      this.fin2.field_78795_f = this.fin1.field_78795_f;
   }
}
