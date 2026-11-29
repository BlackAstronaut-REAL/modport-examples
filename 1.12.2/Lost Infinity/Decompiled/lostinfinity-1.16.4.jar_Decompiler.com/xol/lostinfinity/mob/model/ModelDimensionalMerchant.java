package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelDimensionalMerchant extends ModelBase {
   public ModelRenderer head;
   public ModelRenderer rightarm;
   public ModelRenderer leftarm;
   public ModelRenderer armsconnect;
   public ModelRenderer leftleg;
   public ModelRenderer body;
   public ModelRenderer jacket;
   public ModelRenderer rightleg;
   public ModelRenderer nose;
   public ModelRenderer goggleTR;
   public ModelRenderer goggleBR;
   public ModelRenderer goggleTL;
   public ModelRenderer goggleBL;
   public ModelRenderer goggleBandbot;
   public ModelRenderer goggleBandtop;
   public ModelRenderer goggleBandBR;
   public ModelRenderer goggleBandTR;
   public ModelRenderer goggleBandBL;
   public ModelRenderer goggleBandTL;

   public ModelDimensionalMerchant() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this, 16, 20);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -3.0F, 8, 12, 6, 0.0F);
      this.goggleBR = new ModelRenderer(this, 36, 3);
      this.goggleBR.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBR.func_78790_a(-4.0F, -5.0F, -5.0F, 3, 3, 1, 0.0F);
      this.nose = new ModelRenderer(this, 24, 0);
      this.nose.func_78793_a(0.0F, -2.0F, 0.0F);
      this.nose.func_78790_a(-1.0F, -1.0F, -6.0F, 2, 4, 2, 0.0F);
      this.goggleBandbot = new ModelRenderer(this, 46, 3);
      this.goggleBandbot.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBandbot.func_78790_a(-1.0F, -4.5F, -5.0F, 2, 1, 1, 0.0F);
      this.rightleg = new ModelRenderer(this, 0, 22);
      this.rightleg.func_78793_a(-2.0F, 12.0F, 0.0F);
      this.rightleg.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.leftarm = new ModelRenderer(this, 44, 22);
      this.leftarm.func_78793_a(0.0F, 3.0F, -1.0F);
      this.leftarm.func_78790_a(4.0F, -2.0F, -2.0F, 4, 8, 4, 0.0F);
      this.setRotateAngle(this.leftarm, -0.749968F, 0.0F, 0.0F);
      this.goggleBL = new ModelRenderer(this, 36, 3);
      this.goggleBL.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBL.func_78790_a(1.0F, -5.0F, -5.0F, 3, 3, 1, 0.0F);
      this.rightarm = new ModelRenderer(this, 44, 22);
      this.rightarm.func_78793_a(0.0F, 3.0F, -1.0F);
      this.rightarm.func_78790_a(-8.0F, -2.0F, -2.0F, 4, 8, 4, 0.0F);
      this.setRotateAngle(this.rightarm, -0.749968F, 0.0F, 0.0F);
      this.goggleTR = new ModelRenderer(this, 36, 3);
      this.goggleTR.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleTR.func_78790_a(-4.0F, -8.5F, -5.0F, 3, 3, 1, 0.0F);
      this.goggleBandtop = new ModelRenderer(this, 46, 3);
      this.goggleBandtop.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBandtop.func_78790_a(-1.0F, -8.0F, -5.0F, 2, 1, 1, 0.0F);
      this.armsconnect = new ModelRenderer(this, 40, 38);
      this.armsconnect.func_78793_a(0.0F, 3.0F, -1.0F);
      this.armsconnect.func_78790_a(-4.0F, 2.0F, -2.0F, 8, 4, 4, 0.0F);
      this.setRotateAngle(this.armsconnect, -0.749968F, 0.0F, 0.0F);
      this.goggleBandTR = new ModelRenderer(this, 36, 11);
      this.goggleBandTR.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBandTR.func_78790_a(-5.0F, -8.0F, -5.0F, 1, 1, 5, 0.0F);
      this.jacket = new ModelRenderer(this, 0, 38);
      this.jacket.func_78793_a(0.0F, 0.0F, 0.0F);
      this.jacket.func_78790_a(-4.0F, 0.0F, -3.0F, 8, 18, 6, 0.5F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -10.0F, -4.0F, 8, 10, 8, 0.0F);
      this.goggleBandBL = new ModelRenderer(this, 36, 11);
      this.goggleBandBL.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBandBL.func_78790_a(4.0F, -4.5F, -5.0F, 1, 1, 5, 0.0F);
      this.goggleBandTL = new ModelRenderer(this, 36, 11);
      this.goggleBandTL.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBandTL.func_78790_a(4.0F, -8.0F, -5.0F, 1, 1, 5, 0.0F);
      this.leftleg = new ModelRenderer(this, 0, 22);
      this.leftleg.field_78809_i = true;
      this.leftleg.func_78793_a(2.0F, 12.0F, 0.0F);
      this.leftleg.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F);
      this.goggleTL = new ModelRenderer(this, 36, 3);
      this.goggleTL.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleTL.func_78790_a(1.0F, -8.5F, -5.0F, 3, 3, 1, 0.0F);
      this.goggleBandBR = new ModelRenderer(this, 36, 11);
      this.goggleBandBR.func_78793_a(0.0F, 0.0F, 0.0F);
      this.goggleBandBR.func_78790_a(-5.0F, -4.5F, -5.0F, 1, 1, 5, 0.0F);
      this.head.func_78792_a(this.goggleBR);
      this.head.func_78792_a(this.nose);
      this.head.func_78792_a(this.goggleBandbot);
      this.head.func_78792_a(this.goggleBL);
      this.head.func_78792_a(this.goggleTR);
      this.head.func_78792_a(this.goggleBandtop);
      this.head.func_78792_a(this.goggleBandTR);
      this.head.func_78792_a(this.goggleBandBL);
      this.head.func_78792_a(this.goggleBandTL);
      this.head.func_78792_a(this.goggleTL);
      this.head.func_78792_a(this.goggleBandBR);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body.func_78785_a(f5);
      this.rightleg.func_78785_a(f5);
      this.leftarm.func_78785_a(f5);
      this.rightarm.func_78785_a(f5);
      this.armsconnect.func_78785_a(f5);
      this.jacket.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.leftleg.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
   }
}
