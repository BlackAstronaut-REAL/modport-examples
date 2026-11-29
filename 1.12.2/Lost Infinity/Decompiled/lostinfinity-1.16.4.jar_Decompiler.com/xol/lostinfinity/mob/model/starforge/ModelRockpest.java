package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelRockpest extends ModelBase {
   public ModelRenderer armr;
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer arml;
   public ModelRenderer legl;
   public ModelRenderer arml2;
   public ModelRenderer armr2;
   public ModelRenderer head3;
   public ModelRenderer head2;
   public ModelRenderer head5;
   public ModelRenderer head4;

   public ModelRockpest() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.arml = new ModelRenderer(this, 36, 10);
      this.arml.func_78793_a(5.5F, 15.5F, -1.5F);
      this.arml.func_78790_a(-1.0F, -0.5F, -2.0F, 8, 1, 4, 0.0F);
      this.head3 = new ModelRenderer(this, 20, 0);
      this.head3.func_78793_a(0.0F, 14.0F, -2.5F);
      this.head3.func_78790_a(0.5F, 0.0F, -5.0F, 1, 3, 1, 0.0F);
      this.head4 = new ModelRenderer(this, 25, 0);
      this.head4.func_78793_a(0.0F, 14.0F, -2.5F);
      this.head4.func_78790_a(-2.5F, -4.5F, -5.0F, 2, 2, 6, 0.0F);
      this.head2 = new ModelRenderer(this, 20, 0);
      this.head2.func_78793_a(0.0F, 14.0F, -2.5F);
      this.head2.func_78790_a(-1.5F, 0.0F, -5.0F, 1, 3, 1, 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 14.0F, -2.0F);
      this.body.func_78790_a(-4.5F, 0.0F, -2.0F, 9, 6, 4, 0.0F);
      this.setRotateAngle(this.body, 0.34906584F, 0.0F, 0.0F);
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-1.9F, 19.0F, 0.1F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 5, 4, 0.0F);
      this.armr = new ModelRenderer(this, 36, 10);
      this.armr.field_78809_i = true;
      this.armr.func_78793_a(-4.5F, 15.5F, -1.5F);
      this.armr.func_78790_a(-8.0F, -0.5F, -2.0F, 8, 1, 4, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(1.9F, 19.0F, 0.1F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 5, 4, 0.0F);
      this.arml2 = new ModelRenderer(this, 36, 10);
      this.arml2.func_78793_a(5.5F, 17.5F, -0.5F);
      this.arml2.func_78790_a(-1.0F, -0.5F, -2.0F, 8, 1, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 14.0F, -2.5F);
      this.head.func_78790_a(-3.0F, -4.0F, -4.5F, 6, 6, 6, 0.0F);
      this.armr2 = new ModelRenderer(this, 36, 10);
      this.armr2.field_78809_i = true;
      this.armr2.func_78793_a(-4.5F, 17.5F, -0.5F);
      this.armr2.func_78790_a(-8.0F, -0.5F, -2.0F, 8, 1, 4, 0.0F);
      this.head5 = new ModelRenderer(this, 25, 0);
      this.head5.func_78793_a(0.0F, 14.0F, -2.5F);
      this.head5.func_78790_a(0.5F, -4.5F, -5.0F, 2, 2, 6, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.arml.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.arml2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.armr2.func_78785_a(f5);
      this.head5.func_78785_a(f5);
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
      this.arml.field_78808_h = MathHelper.func_76134_b(ageInTicks * (entityIn.field_70160_al ? 0.4F : 0.1F)) * (float)Math.PI * 0.15F;
      this.armr.field_78808_h = -this.arml.field_78808_h;
      this.arml2.field_78808_h = MathHelper.func_76134_b(ageInTicks * (entityIn.field_70160_al ? 0.4F : 0.1F)) * (float)Math.PI * 0.15F;
      this.armr2.field_78808_h = -this.arml2.field_78808_h;
   }
}
