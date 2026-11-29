package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelAtlasSpire extends ModelBase {
   public ModelRenderer orb;
   public ModelRenderer base2;
   public ModelRenderer base1;
   public ModelRenderer base3;
   public ModelRenderer flap2;
   public ModelRenderer flap1;
   public ModelRenderer flap3;
   public ModelRenderer flap4;
   public ModelRenderer flap5;
   public ModelRenderer flap6;
   public ModelRenderer flap7;
   public ModelRenderer flap8;
   public ModelRenderer orbring;

   public ModelAtlasSpire() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.flap6 = new ModelRenderer(this, 51, 2);
      this.flap6.func_78793_a(-7.0F, 12.5F, 0.0F);
      this.flap6.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap6, (-(float)Math.PI / 6F), (-(float)Math.PI / 2F), 0.0F);
      this.orb = new ModelRenderer(this, 21, 27);
      this.orb.func_78793_a(0.0F, -4.0F, 0.0F);
      this.orb.func_78790_a(-5.0F, -5.0F, -5.0F, 10, 10, 10, 0.0F);
      this.base1 = new ModelRenderer(this, 55, 8);
      this.base1.func_78793_a(0.0F, 12.0F, 0.0F);
      this.base1.func_78790_a(-9.0F, 0.0F, -9.0F, 18, 10, 18, 0.0F);
      this.base2 = new ModelRenderer(this, 0, 0);
      this.base2.func_78793_a(0.0F, 4.0F, 0.0F);
      this.base2.func_78790_a(-8.0F, 0.0F, -8.0F, 16, 8, 16, 0.0F);
      this.orbring = new ModelRenderer(this, 0, 32);
      this.orbring.func_78793_a(0.0F, 0.0F, 0.0F);
      this.orbring.func_78790_a(-1.0F, -8.0F, -8.0F, 2, 16, 16, 0.0F);
      this.flap1 = new ModelRenderer(this, 51, 2);
      this.flap1.func_78793_a(0.0F, 12.5F, -9.0F);
      this.flap1.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap1, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.flap3 = new ModelRenderer(this, 51, 2);
      this.flap3.func_78793_a(0.0F, 22.0F, -9.5F);
      this.flap3.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap3, 0.2617994F, 0.0F, 0.0F);
      this.flap5 = new ModelRenderer(this, 51, 2);
      this.flap5.func_78793_a(8.0F, 12.5F, 0.0F);
      this.flap5.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap5, ((float)Math.PI / 6F), (-(float)Math.PI / 2F), 0.0F);
      this.base3 = new ModelRenderer(this, 40, 39);
      this.base3.func_78793_a(0.0F, 22.0F, 0.0F);
      this.base3.func_78790_a(-11.0F, 0.0F, -11.0F, 22, 2, 22, 0.0F);
      this.flap8 = new ModelRenderer(this, 51, 2);
      this.flap8.func_78793_a(-8.0F, 22.0F, 0.0F);
      this.flap8.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap8, -0.2617994F, (-(float)Math.PI / 2F), 0.0F);
      this.flap4 = new ModelRenderer(this, 51, 2);
      this.flap4.func_78793_a(0.0F, 22.0F, 8.5F);
      this.flap4.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap4, -0.2617994F, 0.0F, 0.0F);
      this.flap7 = new ModelRenderer(this, 51, 2);
      this.flap7.func_78793_a(9.0F, 22.0F, 0.0F);
      this.flap7.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap7, 0.2617994F, (-(float)Math.PI / 2F), 0.0F);
      this.flap2 = new ModelRenderer(this, 51, 2);
      this.flap2.func_78793_a(0.0F, 12.5F, 8.0F);
      this.flap2.func_78790_a(-4.0F, -10.0F, 0.0F, 8, 10, 1, 0.0F);
      this.setRotateAngle(this.flap2, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.orb.func_78792_a(this.orbring);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.flap6.func_78785_a(f5);
      this.orb.func_78785_a(f5);
      this.base1.func_78785_a(f5);
      this.base2.func_78785_a(f5);
      this.flap1.func_78785_a(f5);
      this.flap3.func_78785_a(f5);
      this.flap5.func_78785_a(f5);
      this.base3.func_78785_a(f5);
      this.flap8.func_78785_a(f5);
      this.flap4.func_78785_a(f5);
      this.flap7.func_78785_a(f5);
      this.flap2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.orb.field_78796_g = ageInTicks * 0.1F;
      this.orbring.field_78795_f = ageInTicks * 0.2F;
      this.flap1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.3F;
      this.flap2.field_78795_f = -1.0F * (MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.3F);
      this.flap3.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F + 0.5F;
      this.flap4.field_78795_f = -1.0F * (MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F + 0.5F);
      this.flap5.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.3F;
      this.flap7.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F + 0.5F;
      this.flap6.field_78808_h = -1.0F * (MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.3F);
      this.flap8.field_78808_h = -1.0F * (MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.1F + 0.5F);
   }
}
