package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantBlaze extends ModelBase {
   public ModelRenderer rod1;
   public ModelRenderer head;
   public ModelRenderer rod1p2;
   public ModelRenderer rod2;
   public ModelRenderer rod3;
   public ModelRenderer rod4;
   public ModelRenderer rod2p2;
   public ModelRenderer rod3p2;
   public ModelRenderer rod4p2;
   public ModelRenderer vrod1;
   public ModelRenderer vrod2;
   public ModelRenderer vrod1p2;
   public ModelRenderer vrod2p2;
   public ModelRenderer head2;
   public ModelRenderer head3;

   public ModelDeviantBlaze() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.rod4 = new ModelRenderer(this, 0, 16);
      this.rod4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod4.func_78790_a(-6.0F, 5.0F, 4.0F, 2, 8, 2, 0.0F);
      this.rod1p2 = new ModelRenderer(this, 4, 22);
      this.rod1p2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod1p2.func_78790_a(-8.0F, 9.0F, -8.0F, 6, 3, 6, 0.0F);
      this.rod4p2 = new ModelRenderer(this, 4, 22);
      this.rod4p2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod4p2.func_78790_a(-8.0F, 9.0F, 2.0F, 6, 3, 6, 0.0F);
      this.head3 = new ModelRenderer(this, 26, 0);
      this.head3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head3.func_78790_a(1.0F, -7.0F, -4.0F, 3, 3, 3, 0.0F);
      this.rod1 = new ModelRenderer(this, 0, 16);
      this.rod1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod1.func_78790_a(-6.0F, 5.0F, -6.0F, 2, 8, 2, 0.0F);
      this.vrod2 = new ModelRenderer(this, 32, 16);
      this.vrod2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.vrod2.func_78790_a(-10.0F, -5.0F, -1.0F, 2, 10, 2, 0.0F);
      this.vrod2p2 = new ModelRenderer(this, 44, 16);
      this.vrod2p2.field_78809_i = true;
      this.vrod2p2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.vrod2p2.func_78790_a(-16.0F, -5.0F, 0.0F, 6, 10, 1, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F);
      this.rod2 = new ModelRenderer(this, 0, 16);
      this.rod2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod2.func_78790_a(4.0F, 5.0F, -6.0F, 2, 8, 2, 0.0F);
      this.vrod1p2 = new ModelRenderer(this, 44, 16);
      this.vrod1p2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.vrod1p2.func_78790_a(10.0F, -5.0F, 0.0F, 6, 10, 1, 0.0F);
      this.rod3p2 = new ModelRenderer(this, 4, 22);
      this.rod3p2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod3p2.func_78790_a(2.0F, 9.0F, 2.0F, 6, 3, 6, 0.0F);
      this.head2 = new ModelRenderer(this, 26, 0);
      this.head2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head2.func_78790_a(-4.0F, -7.0F, -4.0F, 3, 3, 3, 0.0F);
      this.rod3 = new ModelRenderer(this, 0, 16);
      this.rod3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod3.func_78790_a(4.0F, 5.0F, 4.0F, 2, 8, 2, 0.0F);
      this.rod2p2 = new ModelRenderer(this, 4, 22);
      this.rod2p2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rod2p2.func_78790_a(2.0F, 9.0F, -8.0F, 6, 3, 6, 0.0F);
      this.vrod1 = new ModelRenderer(this, 32, 16);
      this.vrod1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.vrod1.func_78790_a(8.0F, -5.0F, -1.0F, 2, 10, 2, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head2.func_78785_a(f5);
      this.vrod1.func_78785_a(f5);
      this.rod3p2.func_78785_a(f5);
      this.vrod1p2.func_78785_a(f5);
      this.rod4.func_78785_a(f5);
      this.vrod2p2.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.rod1p2.func_78785_a(f5);
      this.rod2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.rod3.func_78785_a(f5);
      this.rod1.func_78785_a(f5);
      this.vrod2.func_78785_a(f5);
      this.rod2p2.func_78785_a(f5);
      this.rod4p2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.vrod1.field_78808_h = ageInTicks * 0.13333334F;
      this.vrod1p2.field_78808_h = ageInTicks * 0.13333334F;
      this.vrod2.field_78808_h = ageInTicks * 0.13333334F;
      this.vrod2p2.field_78808_h = ageInTicks * 0.13333334F;
      this.rod1.field_78796_g = ageInTicks * -0.2F;
      this.rod1p2.field_78796_g = ageInTicks * -0.2F;
      this.rod1.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod1p2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod2.field_78796_g = ageInTicks * 0.2F;
      this.rod2p2.field_78796_g = ageInTicks * 0.2F;
      this.rod2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod2p2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod3.field_78796_g = ageInTicks * -0.2F;
      this.rod3p2.field_78796_g = ageInTicks * -0.2F;
      this.rod3.field_78808_h = MathHelper.func_76126_a(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod3p2.field_78808_h = MathHelper.func_76126_a(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod4.field_78796_g = ageInTicks * 0.2F;
      this.rod4p2.field_78796_g = ageInTicks * 0.2F;
      this.rod4.field_78808_h = MathHelper.func_76126_a(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
      this.rod4p2.field_78808_h = MathHelper.func_76126_a(ageInTicks * 0.1F) * (float)Math.PI * 0.17F;
   }
}
