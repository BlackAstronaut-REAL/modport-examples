package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantAmalgam;

public class ModelDeviantAmalgam extends ModelBase {
   public ModelRenderer rightarm;
   public ModelRenderer head;
   public ModelRenderer leftarm;
   public ModelRenderer body;
   public ModelRenderer staff1;
   public ModelRenderer staff2;
   public ModelRenderer headoutside;
   public ModelRenderer backfins;
   public ModelRenderer legflt;
   public ModelRenderer legflm;
   public ModelRenderer legfl;
   public ModelRenderer legfrt;
   public ModelRenderer legfrm;
   public ModelRenderer legfr;

   public ModelDeviantAmalgam() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.legflt = new ModelRenderer(this, 80, 0);
      this.legflt.field_78809_i = true;
      this.legflt.func_78793_a(8.0F, 13.0F, -2.0F);
      this.legflt.func_78790_a(-6.0F, -2.0F, -2.0F, 8, 2, 4, 0.0F);
      this.setRotateAngle(this.legflt, 0.0F, ((float)Math.PI / 4F), 0.0F);
      this.rightarm = new ModelRenderer(this, 40, 0);
      this.rightarm.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.rightarm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 17, 2, 0.0F);
      this.setRotateAngle(this.rightarm, 0.0F, 0.0F, 0.43633232F);
      this.staff2 = new ModelRenderer(this, 38, 50);
      this.staff2.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.staff2.func_78790_a(-3.0F, -9.0F, -12.0F, 6, 6, 6, 0.0F);
      this.setRotateAngle(this.staff2, 0.61086524F, 0.0F, 0.43633232F);
      this.legfrt = new ModelRenderer(this, 80, 0);
      this.legfrt.func_78793_a(-8.0F, 13.0F, -2.0F);
      this.legfrt.func_78790_a(-2.0F, -2.0F, -2.0F, 8, 2, 4, 0.0F);
      this.setRotateAngle(this.legfrt, 0.0F, (-(float)Math.PI / 4F), 0.0F);
      this.legfrm = new ModelRenderer(this, 90, 16);
      this.legfrm.func_78793_a(-8.0F, 13.0F, -2.0F);
      this.legfrm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 2, 2, 0.0F);
      this.legflm = new ModelRenderer(this, 90, 16);
      this.legflm.func_78793_a(8.0F, 13.0F, -2.0F);
      this.legflm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 2, 2, 0.0F);
      this.backfins = new ModelRenderer(this, 50, 0);
      this.backfins.func_78793_a(0.0F, 2.0F, -0.0F);
      this.backfins.func_78790_a(-3.0F, 0.0F, 0.0F, 6, 18, 12, 0.0F);
      this.legfr = new ModelRenderer(this, 100, 16);
      this.legfr.func_78793_a(-8.0F, 13.0F, -2.0F);
      this.legfr.func_78790_a(-2.0F, 2.0F, -2.0F, 4, 9, 4, 0.0F);
      this.headoutside = new ModelRenderer(this, 0, 18);
      this.headoutside.func_78793_a(0.0F, 0.0F, 0.0F);
      this.headoutside.func_78790_a(-4.5F, -8.5F, -4.5F, 9, 9, 9, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.body = new ModelRenderer(this, 10, 38);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78790_a(-5.0F, 0.0F, -2.0F, 10, 14, 4, 0.0F);
      this.legfl = new ModelRenderer(this, 100, 16);
      this.legfl.func_78793_a(8.0F, 13.0F, -2.0F);
      this.legfl.func_78790_a(-2.0F, 2.0F, -2.0F, 4, 9, 4, 0.0F);
      this.staff1 = new ModelRenderer(this, 58, 35);
      this.staff1.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.staff1.func_78790_a(-0.5F, -3.0F, -9.0F, 1, 18, 1, 0.0F);
      this.setRotateAngle(this.staff1, 0.61086524F, 0.0F, 0.43633232F);
      this.leftarm = new ModelRenderer(this, 40, 0);
      this.leftarm.field_78809_i = true;
      this.leftarm.func_78793_a(5.0F, 2.0F, 0.0F);
      this.leftarm.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 16, 2, 0.0F);
      this.setRotateAngle(this.leftarm, 0.0F, 0.0F, -0.43633232F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.leftarm.func_78785_a(f5);
      this.backfins.func_78785_a(f5);
      this.legflt.func_78785_a(f5);
      this.legfrt.func_78785_a(f5);
      boolean cageVis = ((EntityDeviantAmalgam)entity).getCageVisible();
      if (cageVis) {
         this.headoutside.func_78785_a(f5);
      }

      this.legflm.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legfl.func_78785_a(f5);
      this.rightarm.func_78785_a(f5);
      this.legfr.func_78785_a(f5);
      this.staff2.func_78785_a(f5);
      this.legfrm.func_78785_a(f5);
      this.staff1.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.backfins.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.3F;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headoutside.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headoutside.field_78795_f = headPitch * ((float)Math.PI / 180F);
      float f8 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662F + (float)Math.PI) * 0.4F) * limbSwingAmount;
      this.legfl.field_78808_h = -0.58119464F + f8;
      this.legflt.field_78808_h = -0.58119464F + f8;
      this.legflm.field_78808_h = -0.58119464F + f8;
      this.legfr.field_78808_h = -1.0F * (-0.58119464F + f8);
      this.legfrt.field_78808_h = -1.0F * (-0.58119464F + f8);
      this.legfrm.field_78808_h = -1.0F * (-0.58119464F + f8);
      this.legfl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legflt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legflm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legfr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legfrt.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
      this.legfrm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.1162F) * 0.9F * limbSwingAmount;
   }
}
