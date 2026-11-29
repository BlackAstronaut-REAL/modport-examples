package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantSnowman extends ModelBase {
   public ModelRenderer bodytop;
   public ModelRenderer arml;
   public ModelRenderer head;
   public ModelRenderer armr;
   public ModelRenderer bodybot;
   public ModelRenderer arml2;
   public ModelRenderer arml3;
   public ModelRenderer armr2;
   public ModelRenderer armr3;
   public ModelRenderer bodytop2;
   public ModelRenderer bodytop3;
   public ModelRenderer bodybot2;
   public ModelRenderer bodybot3;
   public ModelRenderer bodytopinside;

   public ModelDeviantSnowman() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 4.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, -0.5F);
      this.arml = new ModelRenderer(this, 32, 0);
      this.arml.field_78809_i = true;
      this.arml.func_78793_a(5.0F, 9.0F, 0.0F);
      this.arml.func_78790_a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.arml2 = new ModelRenderer(this, 32, 0);
      this.arml2.field_78809_i = true;
      this.arml2.func_78793_a(5.0F, 6.0F, -1.5F);
      this.arml2.func_78790_a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.bodybot3 = new ModelRenderer(this, 47, 5);
      this.bodybot3.func_78793_a(0.0F, 16.0F, 0.0F);
      this.bodybot3.func_78790_a(8.0F, -2.0F, -2.0F, 4, 4, 4, -0.5F);
      this.armr = new ModelRenderer(this, 32, 0);
      this.armr.field_78809_i = true;
      this.armr.func_78793_a(-5.0F, 9.0F, 0.0F);
      this.armr.func_78790_a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.setRotateAngle(this.armr, 0.0F, (float)Math.PI, 0.0F);
      this.arml3 = new ModelRenderer(this, 32, 0);
      this.arml3.field_78809_i = true;
      this.arml3.func_78793_a(5.0F, 4.0F, 1.5F);
      this.arml3.func_78790_a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.bodytopinside = new ModelRenderer(this, 36, 36);
      this.bodytopinside.func_78793_a(0.0F, 13.0F, 0.0F);
      this.bodytopinside.func_78790_a(-3.5F, 6.5F, -3.5F, 7, 7, 7, -0.5F);
      this.armr2 = new ModelRenderer(this, 32, 0);
      this.armr2.field_78809_i = true;
      this.armr2.func_78793_a(-5.0F, 6.0F, -1.5F);
      this.armr2.func_78790_a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.setRotateAngle(this.armr2, 0.0F, (float)Math.PI, 0.0F);
      this.bodytop = new ModelRenderer(this, 0, 16);
      this.bodytop.func_78793_a(0.0F, 13.0F, 0.0F);
      this.bodytop.func_78790_a(-5.0F, -10.0F, -5.0F, 10, 10, 10, -0.5F);
      this.armr3 = new ModelRenderer(this, 32, 0);
      this.armr3.field_78809_i = true;
      this.armr3.func_78793_a(-5.0F, 4.0F, 1.5F);
      this.armr3.func_78790_a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.setRotateAngle(this.armr3, 0.0F, (float)Math.PI, 0.0F);
      this.bodybot2 = new ModelRenderer(this, 47, 5);
      this.bodybot2.func_78793_a(0.0F, 16.0F, 0.0F);
      this.bodybot2.func_78790_a(-12.0F, -2.0F, -2.0F, 4, 4, 4, -0.5F);
      this.bodybot = new ModelRenderer(this, 0, 39);
      this.bodybot.func_78793_a(0.0F, 24.0F, 0.0F);
      this.bodybot.func_78790_a(-6.0F, -12.0F, -6.0F, 12, 12, 12, -0.5F);
      this.bodytop2 = new ModelRenderer(this, 33, 5);
      this.bodytop2.func_78793_a(0.0F, 13.0F, 0.0F);
      this.bodytop2.func_78790_a(-4.0F, -10.0F, 4.0F, 2, 10, 10, -0.5F);
      this.bodytop3 = new ModelRenderer(this, 33, 5);
      this.bodytop3.field_78809_i = true;
      this.bodytop3.func_78793_a(0.0F, 13.0F, 0.0F);
      this.bodytop3.func_78790_a(3.0F, -10.0F, 4.0F, 2, 10, 10, -0.5F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.bodytop2.func_78785_a(f5);
      this.bodytop3.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.bodytop.func_78785_a(f5);
      this.bodybot.func_78785_a(f5);
      this.arml3.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      this.armr3.func_78785_a(f5);
      this.bodytopinside.func_78785_a(f5);
      this.bodybot3.func_78785_a(f5);
      this.bodybot2.func_78785_a(f5);
      this.armr2.func_78785_a(f5);
      this.arml2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.armr.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.5F) * (float)Math.PI * 0.15F;
      this.arml.field_78808_h = -this.armr.field_78808_h;
      this.armr2.field_78808_h = MathHelper.func_76134_b((ageInTicks + 10.0F) * 0.5F) * (float)Math.PI * 0.15F;
      this.arml2.field_78808_h = -this.armr2.field_78808_h;
      this.armr3.field_78808_h = MathHelper.func_76134_b((ageInTicks + 20.0F) * 0.5F) * (float)Math.PI * 0.15F;
      this.arml3.field_78808_h = -this.armr3.field_78808_h;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.bodybot3.field_78796_g = ageInTicks * -0.2F;
      this.bodybot2.field_78796_g = ageInTicks * -0.2F;
      this.bodytopinside.field_78796_g = ageInTicks * 0.2F;
      this.bodybot3.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
      this.bodybot2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
   }
}
