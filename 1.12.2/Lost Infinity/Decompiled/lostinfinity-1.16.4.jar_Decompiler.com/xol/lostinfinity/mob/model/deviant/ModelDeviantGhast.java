package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantGhast extends ModelBase {
   public ModelRenderer leg1;
   public ModelRenderer leg2;
   public ModelRenderer leg3;
   public ModelRenderer leg4;
   public ModelRenderer leg5;
   public ModelRenderer leg7;
   public ModelRenderer leg8;
   public ModelRenderer leg9;
   public ModelRenderer leg10;
   public ModelRenderer finl;
   public ModelRenderer finr;
   public ModelRenderer body;
   public ModelRenderer t1;
   public ModelRenderer t2;
   public ModelRenderer t3;
   public ModelRenderer t4;
   public ModelRenderer t5;
   public ModelRenderer t6;
   public ModelRenderer t7;
   public ModelRenderer t8;

   public ModelDeviantGhast() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.t2 = new ModelRenderer(this, 45, 35);
      this.t2.field_78809_i = true;
      this.t2.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t2.func_78790_a(-7.0F, -13.0F, -3.0F, 2, 5, 2, 0.0F);
      this.t3 = new ModelRenderer(this, 54, 35);
      this.t3.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t3.func_78790_a(-7.0F, -12.0F, 1.0F, 2, 4, 2, 0.0F);
      this.leg4 = new ModelRenderer(this, 0, 0);
      this.leg4.func_78793_a(6.25F, 15.0F, -5.0F);
      this.leg4.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 9, 2, 0.0F);
      this.setRotateAngle(this.leg4, 0.5818928F, 0.0F, 0.0F);
      this.t7 = new ModelRenderer(this, 54, 35);
      this.t7.field_78809_i = true;
      this.t7.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t7.func_78790_a(5.0F, -12.0F, 1.0F, 2, 4, 2, 0.0F);
      this.leg1 = new ModelRenderer(this, 0, 0);
      this.leg1.func_78793_a(1.25F, 15.0F, -5.0F);
      this.leg1.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 13, 2, 0.0F);
      this.setRotateAngle(this.leg1, 0.5682792F, 0.0F, 0.0F);
      this.leg5 = new ModelRenderer(this, 0, 0);
      this.leg5.func_78793_a(3.75F, 15.0F, 0.0F);
      this.leg5.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 10, 2, 0.0F);
      this.setRotateAngle(this.leg5, 0.20821778F, 0.0F, 0.0F);
      this.leg2 = new ModelRenderer(this, 0, 0);
      this.leg2.func_78793_a(-3.75F, 15.0F, -5.0F);
      this.leg2.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F);
      this.setRotateAngle(this.leg2, 0.40002945F, 0.0F, 0.0F);
      this.finl = new ModelRenderer(this, 0, 34);
      this.finl.field_78809_i = true;
      this.finl.func_78793_a(7.0F, 8.0F, 0.0F);
      this.finl.func_78790_a(0.0F, 0.0F, -7.0F, 14, 1, 16, 0.0F);
      this.t8 = new ModelRenderer(this, 54, 35);
      this.t8.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t8.func_78790_a(5.0F, -11.0F, 5.0F, 2, 3, 2, 0.0F);
      this.leg8 = new ModelRenderer(this, 0, 0);
      this.leg8.func_78793_a(1.25F, 15.0F, 5.0F);
      this.leg8.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 9, 2, 0.0F);
      this.setRotateAngle(this.leg8, 0.5314528F, 0.0F, 0.0F);
      this.leg7 = new ModelRenderer(this, 0, 0);
      this.leg7.func_78793_a(-1.25F, 15.0F, 0.0F);
      this.leg7.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 11, 2, 0.0F);
      this.setRotateAngle(this.leg7, 0.24870943F, 0.0F, 0.0F);
      this.finr = new ModelRenderer(this, 0, 34);
      this.finr.func_78793_a(-7.0F, 8.0F, 0.0F);
      this.finr.func_78790_a(-14.0F, 0.0F, -7.0F, 14, 1, 16, 0.0F);
      this.t1 = new ModelRenderer(this, 45, 35);
      this.t1.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t1.func_78790_a(-7.0F, -14.0F, -7.0F, 2, 6, 2, 0.0F);
      this.leg9 = new ModelRenderer(this, 0, 0);
      this.leg9.func_78793_a(-3.75F, 15.0F, 5.0F);
      this.leg9.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.leg9, 0.34417892F, 0.0F, 0.0F);
      this.leg10 = new ModelRenderer(this, 0, 0);
      this.leg10.func_78793_a(6.25F, 15.0F, 5.0F);
      this.leg10.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.leg10, 0.5979498F, 0.0F, 0.0F);
      this.t4 = new ModelRenderer(this, 54, 35);
      this.t4.field_78809_i = true;
      this.t4.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t4.func_78790_a(-7.0F, -11.0F, 5.0F, 2, 3, 2, 0.0F);
      this.t6 = new ModelRenderer(this, 45, 35);
      this.t6.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t6.func_78790_a(5.0F, -13.0F, -3.0F, 2, 5, 2, 0.0F);
      this.leg3 = new ModelRenderer(this, 0, 0);
      this.leg3.func_78793_a(-6.25F, 15.0F, 0.0F);
      this.leg3.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 11, 2, 0.0F);
      this.setRotateAngle(this.leg3, 0.4283038F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78793_a(0.0F, 8.0F, 0.0F);
      this.body.func_78790_a(-8.0F, -8.0F, -8.0F, 16, 16, 16, 0.0F);
      this.t5 = new ModelRenderer(this, 45, 35);
      this.t5.field_78809_i = true;
      this.t5.func_78793_a(0.0F, 8.0F, 0.0F);
      this.t5.func_78790_a(5.0F, -14.0F, -7.0F, 2, 6, 2, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.leg2.func_78785_a(f5);
      this.leg3.func_78785_a(f5);
      this.finl.func_78785_a(f5);
      this.finr.func_78785_a(f5);
      this.leg8.func_78785_a(f5);
      this.leg7.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.t2.func_78785_a(f5);
      this.leg5.func_78785_a(f5);
      this.leg10.func_78785_a(f5);
      this.t4.func_78785_a(f5);
      this.t8.func_78785_a(f5);
      this.leg9.func_78785_a(f5);
      this.leg4.func_78785_a(f5);
      this.t5.func_78785_a(f5);
      this.t6.func_78785_a(f5);
      this.t7.func_78785_a(f5);
      this.t3.func_78785_a(f5);
      this.leg1.func_78785_a(f5);
      this.t1.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 1.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 2.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 3.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 4.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 5.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 6.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 7.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 8.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 9.0F) + 0.4F;
      this.leg1.field_78795_f = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F + 10.0F) + 0.4F;
      this.finl.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
      this.finr.field_78808_h = -this.finl.field_78808_h;
   }
}
