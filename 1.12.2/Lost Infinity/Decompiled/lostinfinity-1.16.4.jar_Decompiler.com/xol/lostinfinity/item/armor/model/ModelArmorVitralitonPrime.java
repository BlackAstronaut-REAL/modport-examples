package xol.lostinfinity.item.armor.model;

import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class ModelArmorVitralitonPrime extends ModelLostArmor {
   private final ModelRenderer WingR;
   private final ModelRenderer WingR2_r1;
   private final ModelRenderer WingL;
   private final ModelRenderer WingL2_r1;

   public ModelArmorVitralitonPrime() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 67, 20, -2.0F, -9.5F, -5.0F, 4, 1, 8, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 93, 27, -3.0F, -7.5F, -5.0F, 6, 1, 1, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 86, 19, 3.0F, -6.5F, -5.0F, 1, 6, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 123, 5, 2.0F, -9.5F, 4.0F, 1, 9, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 123, 5, 4.0F, -10.5F, 1.0F, 1, 10, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 123, 5, 4.0F, -10.5F, -2.0F, 1, 10, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 123, 5, -5.0F, -10.5F, 1.0F, 1, 10, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 123, 5, -5.0F, -10.5F, -2.0F, 1, 10, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 111, 3, -4.0F, -9.5F, -2.0F, 1, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 111, 3, -4.0F, -9.5F, 1.0F, 1, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 95, 2, -2.0F, -8.5F, 4.0F, 4, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 95, 2, -2.0F, -4.5F, 4.0F, 4, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 95, 2, -2.0F, -2.5F, 4.0F, 4, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 111, 3, 3.0F, -9.5F, 1.0F, 1, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 111, 3, 3.0F, -9.5F, -2.0F, 1, 1, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 123, 5, -3.0F, -9.5F, 4.0F, 1, 9, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 105, 31, 2.0F, -10.5F, -4.0F, 1, 1, 9, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 105, 31, -3.0F, -10.5F, -4.0F, 1, 1, 9, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 86, 19, -4.0F, -6.5F, -5.0F, 1, 6, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 117, 10, 2.0F, -10.5F, -5.0F, 1, 3, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 117, 10, -3.0F, -10.5F, -5.0F, 1, 3, 1, 0.0F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 89, 8, -4.5F, -0.5F, -4.5F, 9, 1, 9, 0.3F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 16, 32, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.3F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 17, 50, -3.0F, 2.0F, -3.0F, 6, 8, 1, 0.3F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 29, 60, -4.0F, 9.0F, -4.0F, 8, 1, 2, 0.0F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 29, 60, -4.0F, 7.0F, -4.0F, 8, 1, 2, 0.0F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 29, 60, -4.0F, 5.0F, -4.0F, 8, 1, 2, 0.0F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 29, 60, -4.0F, 3.0F, -4.0F, 8, 1, 2, 0.0F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-3.0F, 3.0F, 3.0F);
      this.field_78115_e.func_78792_a(this.WingR);
      this.setRotationAngle(this.WingR, 0.0F, -0.3054F, 0.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 80, 53, -1.0F, -1.0F, -1.0F, 2, 2, 9, 0.3F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 67, 40, -0.5F, 3.0F, 2.5F, 1, 1, 6, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 67, 40, -0.5F, 7.0F, 2.5F, 1, 1, 6, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 67, 40, -0.5F, 11.0F, 2.5F, 1, 1, 6, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 94, 34, -1.0F, -8.0F, 8.0F, 2, 24, 2, 0.4F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 104, 42, -1.0F, 1.0F, 1.0F, 1, 15, 7, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 81, 51, -2.0F, -10.0F, 9.0F, 1, 3, 1, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 81, 51, 1.0F, -10.0F, 9.0F, 1, 3, 1, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 79, 57, -1.5F, -1.5F, 6.0F, 3, 3, 1, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 79, 57, -1.5F, -1.5F, 4.0F, 3, 3, 1, 0.0F, false));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 79, 57, -1.5F, -1.5F, 2.0F, 3, 3, 1, 0.0F, false));
      this.WingR2_r1 = new ModelRenderer(this);
      this.WingR2_r1.func_78793_a(0.0F, -1.5F, 6.5F);
      this.WingR.func_78792_a(this.WingR2_r1);
      this.setRotationAngle(this.WingR2_r1, 0.8727F, 0.0F, 0.0F);
      this.WingR2_r1.field_78804_l.add(new ModelBox(this.WingR2_r1, 73, 39, -0.5F, -2.5F, -3.5F, 1, 1, 9, 0.3F, false));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(3.0F, 3.0F, 3.0F);
      this.field_78115_e.func_78792_a(this.WingL);
      this.setRotationAngle(this.WingL, 0.0F, 0.3054F, 0.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 80, 53, -1.0F, -1.0F, -1.0F, 2, 2, 9, 0.3F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 67, 40, -0.5F, 3.0F, 2.5F, 1, 1, 6, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 67, 40, -0.5F, 7.0F, 2.5F, 1, 1, 6, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 67, 40, -0.5F, 11.0F, 2.5F, 1, 1, 6, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 94, 34, -1.0F, -8.0F, 8.0F, 2, 24, 2, 0.4F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 104, 42, 0.0F, 1.0F, 1.0F, 1, 15, 7, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 81, 51, 1.0F, -10.0F, 9.0F, 1, 3, 1, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 81, 51, -2.0F, -10.0F, 9.0F, 1, 3, 1, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 79, 57, -1.5F, -1.5F, 6.0F, 3, 3, 1, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 79, 57, -1.5F, -1.5F, 4.0F, 3, 3, 1, 0.0F, true));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 79, 57, -1.5F, -1.5F, 2.0F, 3, 3, 1, 0.0F, true));
      this.WingL2_r1 = new ModelRenderer(this);
      this.WingL2_r1.func_78793_a(0.0F, -1.5F, 6.5F);
      this.WingL.func_78792_a(this.WingL2_r1);
      this.setRotationAngle(this.WingL2_r1, 0.8727F, 0.0F, 0.0F);
      this.WingL2_r1.field_78804_l.add(new ModelBox(this.WingL2_r1, 73, 39, -0.5F, -2.5F, -3.5F, 1, 1, 9, 0.3F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 40, 32, -3.0F, -2.0F, -2.0F, 4, 8, 4, 0.25F, false));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 61, 52, -3.0F, -5.0F, 3.5F, 1, 5, 1, 0.0F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 50, 52, -3.0F, -1.0F, -3.5F, 1, 1, 7, 0.0F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 50, 52, -3.0F, -5.0F, -3.5F, 1, 1, 7, 0.0F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 61, 52, -3.0F, -5.0F, -4.5F, 1, 5, 1, 0.0F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 40, 45, -4.0F, -3.0F, -2.5F, 3, 8, 5, 0.25F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 53, 41, -4.5F, -2.0F, -2.0F, 1, 4, 4, 0.25F, true));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 40, 32, -1.0F, -2.0F, -2.0F, 4, 8, 4, 0.25F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 40, 45, 1.0F, -3.0F, -2.5F, 3, 8, 5, 0.25F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 50, 52, 2.0F, -5.0F, -3.5F, 1, 1, 7, 0.0F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 50, 52, 2.0F, -1.0F, -3.5F, 1, 1, 7, 0.0F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 61, 52, 2.0F, -5.0F, -4.5F, 1, 5, 1, 0.0F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 61, 52, 2.0F, -5.0F, 3.5F, 1, 5, 1, 0.0F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 53, 41, 3.5F, -2.0F, -2.0F, 1, 4, 4, 0.25F, false));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 69, 50, -2.1F, 9.0F, -3.0F, 4, 1, 1, 0.0F, true));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 69, 53, -1.6F, 1.0F, -2.5F, 3, 9, 1, 0.25F, true));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 69, 50, -2.1F, 5.0F, -3.0F, 4, 1, 1, 0.0F, true));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 69, 50, -2.1F, 1.0F, -3.0F, 4, 1, 1, 0.0F, true));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 0, 32, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.25F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 0, 48, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.25F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 69, 53, -1.4F, 1.0F, -2.5F, 3, 9, 1, 0.25F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 69, 50, -1.9F, 9.0F, -3.0F, 4, 1, 1, 0.0F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 69, 50, -1.9F, 5.0F, -3.0F, 4, 1, 1, 0.0F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 69, 50, -1.9F, 1.0F, -3.0F, 4, 1, 1, 0.0F, false));
   }

   public void func_78088_a(Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
      super.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
      if (entityIn instanceof EntityPlayer) {
         this.WingR.field_78796_g = (float)((double)-0.6F - (double)0.6F * Math.sin((double)(ageInTicks * 0.1F)));
         this.WingL.field_78796_g = -this.WingR.field_78796_g;
      }

   }
}
