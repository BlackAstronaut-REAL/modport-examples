package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityAcidback;

public class ModelAcidback extends ModelBase {
   public ModelRenderer back;
   public ModelRenderer legbl;
   public ModelRenderer legfl;
   public ModelRenderer legbr;
   public ModelRenderer legfr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer legml;
   public ModelRenderer legmr;
   public ModelRenderer antenna;
   public ModelRenderer antenna2;
   public ModelRenderer antenna3;
   public ModelRenderer antenna4;
   public ModelRenderer backinside;
   public ModelRenderer headbelow;

   public ModelAcidback() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.antenna2 = new ModelRenderer(this, 32, 0);
      this.antenna2.func_78793_a(0.0F, 13.5F, -6.0F);
      this.antenna2.func_78790_a(-3.5F, -9.5F, -2.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.antenna2, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.legfr = new ModelRenderer(this, 0, 16);
      this.legfr.func_78793_a(-5.0F, 14.0F, -4.5F);
      this.legfr.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.antenna = new ModelRenderer(this, 32, 0);
      this.antenna.func_78793_a(0.0F, 13.5F, -6.0F);
      this.antenna.func_78790_a(2.5F, -9.5F, -2.0F, 1, 6, 1, 0.0F);
      this.setRotateAngle(this.antenna, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.legbl = new ModelRenderer(this, 0, 16);
      this.legbl.func_78793_a(5.0F, 14.0F, 10.5F);
      this.legbl.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.legbr = new ModelRenderer(this, 0, 16);
      this.legbr.func_78793_a(-5.0F, 14.0F, 10.5F);
      this.legbr.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.antenna4 = new ModelRenderer(this, 40, 0);
      this.antenna4.func_78793_a(0.0F, 13.5F, -6.0F);
      this.antenna4.func_78790_a(2.0F, -11.0F, -2.5F, 2, 2, 2, 0.0F);
      this.setRotateAngle(this.antenna4, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 13.5F, -6.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 8, 4, 0.0F);
      this.backinside = new ModelRenderer(this, 48, 40);
      this.backinside.func_78793_a(0.0F, 16.0F, 2.0F);
      this.backinside.func_78790_a(-3.5F, -7.0F, -5.5F, 7, 4, 15, 0.0F);
      this.legml = new ModelRenderer(this, 0, 16);
      this.legml.func_78793_a(5.0F, 14.0F, 3.0F);
      this.legml.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.legmr = new ModelRenderer(this, 0, 16);
      this.legmr.func_78793_a(-5.0F, 14.0F, 3.0F);
      this.legmr.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.antenna3 = new ModelRenderer(this, 40, 0);
      this.antenna3.func_78793_a(0.0F, 13.5F, -6.0F);
      this.antenna3.func_78790_a(-4.0F, -11.0F, -2.5F, 2, 2, 2, 0.0F);
      this.setRotateAngle(this.antenna3, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.back = new ModelRenderer(this, 42, 17);
      this.back.func_78793_a(0.0F, 16.0F, 2.0F);
      this.back.func_78790_a(-4.0F, -7.5F, -6.0F, 8, 4, 16, 0.0F);
      this.legfl = new ModelRenderer(this, 0, 16);
      this.legfl.func_78793_a(5.0F, 14.0F, -4.5F);
      this.legfl.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.headbelow = new ModelRenderer(this, 50, 0);
      this.headbelow.func_78793_a(0.0F, 13.5F, -6.0F);
      this.headbelow.func_78790_a(-4.0F, 4.0F, -4.0F, 8, 3, 4, 0.0F);
      this.body = new ModelRenderer(this, 0, 19);
      this.body.func_78793_a(0.0F, 16.0F, 2.0F);
      this.body.func_78790_a(-5.0F, -4.0F, -8.0F, 10, 6, 20, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.antenna2.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.antenna.func_78785_a(f5);
      this.legbl.func_78785_a(f5);
      this.legbr.func_78785_a(f5);
      this.antenna4.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.backinside.func_78785_a(f5);
      this.legml.func_78785_a(f5);
      this.legmr.func_78785_a(f5);
      this.antenna3.func_78785_a(f5);
      EntityAcidback acidback = (EntityAcidback)entity;
      float back_transparency = 0.85F;
      if (acidback.isVolatile() && acidback.field_70173_aa % 6 < 3) {
         back_transparency = 0.2F;
      }

      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, back_transparency);
      this.back.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.legfl.func_78785_a(f5);
      this.headbelow.func_78785_a(f5);
      this.body.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headbelow.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headbelow.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.antenna.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.antenna.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.antenna2.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.antenna2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.antenna3.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.antenna3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.antenna4.field_78795_f = headPitch * ((float)Math.PI / 180F) + ((float)Math.PI / 6F);
      this.antenna4.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.legbr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legbl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
      this.legmr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + ((float)Math.PI / 2F)) * 1.4F * limbSwingAmount;
      this.legml.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + ((float)Math.PI / 2F)) * 1.4F * limbSwingAmount;
   }
}
