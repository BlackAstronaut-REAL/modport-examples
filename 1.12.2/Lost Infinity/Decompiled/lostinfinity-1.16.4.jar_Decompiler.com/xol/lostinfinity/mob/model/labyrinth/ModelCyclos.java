package xol.lostinfinity.mob.model.labyrinth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelCyclos extends ModelBase {
   public ModelRenderer armr;
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer arml;
   public ModelRenderer legl;
   public ModelRenderer eye;
   public ModelRenderer heada1p1;
   public ModelRenderer heada2p1;
   public ModelRenderer heada1p2;
   public ModelRenderer heada2p2;

   public ModelCyclos() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.heada1p1 = new ModelRenderer(this, 32, 0);
      this.heada1p1.func_78793_a(0.0F, -1.5F, 3.0F);
      this.heada1p1.func_78790_a(-1.0F, -4.0F, -1.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.heada1p1, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.arml = new ModelRenderer(this, 47, 16);
      this.arml.field_78809_i = true;
      this.arml.func_78793_a(4.0F, 6.0F, 0.0F);
      this.arml.func_78790_a(-1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.setRotateAngle(this.arml, 0.0F, 0.0F, -0.2617994F);
      this.heada1p2 = new ModelRenderer(this, 50, 0);
      this.heada1p2.func_78793_a(0.0F, -3.0F, 0.0F);
      this.heada1p2.func_78790_a(-0.5F, -4.0F, -0.5F, 1, 4, 1, 0.0F);
      this.setRotateAngle(this.heada1p2, 0.08726646F, 0.015583298F, 0.0F);
      this.armr = new ModelRenderer(this, 47, 16);
      this.armr.func_78793_a(-4.0F, 6.0F, 0.0F);
      this.armr.func_78790_a(-3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.setRotateAngle(this.armr, 0.0F, 0.0F, 0.2617994F);
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-1.9F, 16.0F, 0.1F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 8, 4, 0.0F);
      this.eye = new ModelRenderer(this, 44, 8);
      this.eye.func_78793_a(0.0F, 0.0F, 0.0F);
      this.eye.func_78790_a(-2.0F, -2.5F, -2.0F, 4, 1, 4, 0.0F);
      this.heada2p1 = new ModelRenderer(this, 32, 0);
      this.heada2p1.func_78793_a(0.0F, -1.5F, -3.0F);
      this.heada2p1.func_78790_a(-1.0F, -4.0F, -1.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.heada2p1, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 4.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -2.0F, -4.0F, 8, 2, 8, 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 4.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -3.0F, 8, 12, 6, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(1.9F, 16.0F, 0.1F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 8, 4, 0.0F);
      this.heada2p2 = new ModelRenderer(this, 50, 0);
      this.heada2p2.func_78793_a(0.0F, -3.0F, 0.0F);
      this.heada2p2.func_78790_a(-0.5F, -4.0F, -0.5F, 1, 4, 1, 0.0F);
      this.setRotateAngle(this.heada2p2, -0.08726646F, 0.0155334305F, 0.0F);
      this.head.func_78792_a(this.heada1p1);
      this.heada1p1.func_78792_a(this.heada1p2);
      this.head.func_78792_a(this.eye);
      this.head.func_78792_a(this.heada2p1);
      this.heada2p1.func_78792_a(this.heada2p2);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.arml.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legl.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.armr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.arml.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      float rot = 0.1F;
      if (ageInTicks % 120.0F < 50.0F) {
         rot = 0.75F;
      }

      this.head.field_78796_g = ageInTicks * rot;
   }
}
