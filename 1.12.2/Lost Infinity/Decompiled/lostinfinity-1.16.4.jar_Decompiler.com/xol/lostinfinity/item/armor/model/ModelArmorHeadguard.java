package xol.lostinfinity.item.armor.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelArmorHeadguard extends ModelLostArmor {
   public ModelRenderer helmet;
   public ModelRenderer helmetback;
   public ModelRenderer helmetfin;
   public ModelRenderer helmetfin2;
   public ModelRenderer helmetfin3;
   public ModelRenderer helmetfin4;
   public ModelRenderer helmetfin5;
   public ModelRenderer helmetfin6;
   public ModelRenderer helmetridge;

   public ModelArmorHeadguard() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.helmetfin5 = new ModelRenderer(this, 54, 34);
      this.helmetfin5.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetfin5.func_78790_a(8.0F, -4.5F, 3.5F, 1, 3, 2, 0.0F);
      this.helmetfin6 = new ModelRenderer(this, 49, 47);
      this.helmetfin6.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetfin6.func_78790_a(8.0F, 4.5F, -0.5F, 1, 2, 3, 0.0F);
      this.helmetfin3 = new ModelRenderer(this, 38, 34);
      this.helmetfin3.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetfin3.func_78790_a(-1.0F, -1.5F, 2.5F, 1, 8, 3, 0.0F);
      this.helmetback = new ModelRenderer(this, 0, 47);
      this.helmetback.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetback.func_78790_a(-0.5F, 4.0F, 4.5F, 9, 4, 4, 0.0F);
      this.helmetfin = new ModelRenderer(this, 49, 47);
      this.helmetfin.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetfin.func_78790_a(-1.0F, 4.5F, -0.5F, 1, 2, 3, 0.0F);
      this.helmetfin4 = new ModelRenderer(this, 38, 34);
      this.helmetfin4.field_78809_i = true;
      this.helmetfin4.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetfin4.func_78790_a(8.0F, -1.5F, 2.5F, 1, 8, 3, 0.0F);
      this.helmetridge = new ModelRenderer(this, 0, 32);
      this.helmetridge.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetridge.func_78790_a(2.5F, -0.2F, -0.7F, 3, 5, 9, 0.0F);
      this.setRotateAngle(this.helmetridge, 0.0F, 0.004886922F, 0.0F);
      this.helmetfin2 = new ModelRenderer(this, 54, 34);
      this.helmetfin2.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmetfin2.func_78790_a(-1.0F, -4.5F, 3.5F, 1, 3, 2, 0.0F);
      this.helmet = new ModelRenderer(this, 20, 50);
      this.helmet.func_78793_a(-4.0F, -8.5F, -4.0F);
      this.helmet.func_78790_a(-0.5F, 0.0F, -0.5F, 9, 4, 9, 0.0F);
      this.field_78116_c.func_78792_a(this.helmet);
      this.field_78116_c.func_78792_a(this.helmetback);
      this.field_78116_c.func_78792_a(this.helmetfin);
      this.field_78116_c.func_78792_a(this.helmetfin2);
      this.field_78116_c.func_78792_a(this.helmetfin3);
      this.field_78116_c.func_78792_a(this.helmetfin4);
      this.field_78116_c.func_78792_a(this.helmetfin5);
      this.field_78116_c.func_78792_a(this.helmetfin6);
      this.field_78116_c.func_78792_a(this.helmetridge);
   }

   public void func_78088_a(Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
      super.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }
}
