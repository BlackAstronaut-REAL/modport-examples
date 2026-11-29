package xol.lostinfinity.item.armor.model;

import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class ModelArmorPlasmythic extends ModelLostArmor {
   private final ModelRenderer LSP2_r1;
   private final ModelRenderer LeftHorn_r1;
   private final ModelRenderer MiddleHorn_r1;
   private final ModelRenderer PlateStrap4_r1;
   private final ModelRenderer PlateStrap3_r1;
   private final ModelRenderer PlateStrap1_r1;
   private final ModelRenderer WingR;
   private final ModelRenderer WingR4_r1;
   private final ModelRenderer WingR2_r1;
   private final ModelRenderer WingR2;
   private final ModelRenderer WingR5_r1;
   private final ModelRenderer WingR3_r1;
   private final ModelRenderer WingL;
   private final ModelRenderer WingL4_r1;
   private final ModelRenderer WingL2_r1;
   private final ModelRenderer WingL2;
   private final ModelRenderer WingL5_r1;
   private final ModelRenderer WingL3_r1;
   private final ModelRenderer RightArmGem_r1;
   private final ModelRenderer LeftArmGem_r1;
   private final ModelRenderer LeftLegLayer_r1;

   public ModelArmorPlasmythic() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 64, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 99, 0, -3.5F, -10.0F, -4.5F, 7, 9, 6, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 112, 16, -3.0F, -9.5F, -5.2F, 6, 8, 1, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 106, 29, -5.0F, -7.7F, -3.9F, 1, 3, 9, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 95, 25, -5.5F, -7.3F, -3.4F, 1, 2, 8, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 95, 25, 4.5F, -7.3F, -3.4F, 1, 2, 8, 0.5F, false));
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 106, 29, 4.0F, -7.7F, -3.9F, 1, 3, 9, 0.5F, false));
      this.LSP2_r1 = new ModelRenderer(this);
      this.LSP2_r1.func_78793_a(0.0F, -6.0F, 0.0F);
      this.field_78116_c.func_78792_a(this.LSP2_r1);
      this.setRotationAngle(this.LSP2_r1, -0.4363F, 0.0F, 0.0F);
      this.LSP2_r1.field_78804_l.add(new ModelBox(this.LSP2_r1, 84, 29, 3.25F, 1.3F, 0.0F, 1, 3, 7, 0.5F, false));
      this.LSP2_r1.field_78804_l.add(new ModelBox(this.LSP2_r1, 72, 25, 3.8F, 1.8F, 0.5F, 1, 2, 6, 0.5F, false));
      this.LSP2_r1.field_78804_l.add(new ModelBox(this.LSP2_r1, 72, 25, -4.8F, 1.8F, 0.5F, 1, 2, 6, 0.5F, false));
      this.LSP2_r1.field_78804_l.add(new ModelBox(this.LSP2_r1, 84, 29, -4.25F, 1.3F, 0.0F, 1, 3, 7, 0.5F, false));
      this.LeftHorn_r1 = new ModelRenderer(this);
      this.LeftHorn_r1.func_78793_a(0.0F, -8.0F, 0.0F);
      this.field_78116_c.func_78792_a(this.LeftHorn_r1);
      this.setRotationAngle(this.LeftHorn_r1, 0.8727F, 0.0F, 0.0F);
      this.LeftHorn_r1.field_78804_l.add(new ModelBox(this.LeftHorn_r1, 95, 16, 3.5F, -2.0F, -2.0F, 1, 2, 6, 0.5F, false));
      this.LeftHorn_r1.field_78804_l.add(new ModelBox(this.LeftHorn_r1, 95, 16, -4.5F, -2.0F, -2.0F, 1, 2, 6, 0.5F, false));
      this.MiddleHorn_r1 = new ModelRenderer(this);
      this.MiddleHorn_r1.func_78793_a(0.0F, -0.8584F, -9.8396F);
      this.field_78116_c.func_78792_a(this.MiddleHorn_r1);
      this.setRotationAngle(this.MiddleHorn_r1, 3.1416F, 0.0F, 0.0F);
      this.MiddleHorn_r1.field_78804_l.add(new ModelBox(this.MiddleHorn_r1, 71, 17, -2.0F, -1.5F, -11.0F, 4, 1, 6, 0.5F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 16, 32, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.4F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 28, 49, -2.0F, 1.0F, -3.0F, 4, 10, 3, 0.4F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 43, 56, -1.5F, 1.5F, -3.5F, 3, 3, 3, 0.4F, false));
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 43, 56, -1.5F, 7.5F, -3.5F, 3, 3, 3, 0.4F, true));
      this.PlateStrap4_r1 = new ModelRenderer(this);
      this.PlateStrap4_r1.func_78793_a(0.0F, 11.0F, 0.0F);
      this.field_78115_e.func_78792_a(this.PlateStrap4_r1);
      this.setRotationAngle(this.PlateStrap4_r1, 0.0F, 0.0F, 1.0472F);
      this.PlateStrap4_r1.field_78804_l.add(new ModelBox(this.PlateStrap4_r1, 28, 49, -7.0F, -9.0F, -2.8F, 2, 4, 4, 0.4F, false));
      this.PlateStrap4_r1.field_78804_l.add(new ModelBox(this.PlateStrap4_r1, 28, 49, -5.0F, -1.0F, -2.8F, 2, 4, 4, 0.4F, false));
      this.PlateStrap3_r1 = new ModelRenderer(this);
      this.PlateStrap3_r1.func_78793_a(0.0F, 11.0F, 0.0F);
      this.field_78115_e.func_78792_a(this.PlateStrap3_r1);
      this.setRotationAngle(this.PlateStrap3_r1, 0.0F, 0.0F, 2.0944F);
      this.PlateStrap3_r1.field_78804_l.add(new ModelBox(this.PlateStrap3_r1, 28, 49, -5.0F, -3.0F, -2.8F, 2, 4, 4, 0.4F, false));
      this.PlateStrap1_r1 = new ModelRenderer(this);
      this.PlateStrap1_r1.func_78793_a(0.0F, 11.0F, 0.0F);
      this.field_78115_e.func_78792_a(this.PlateStrap1_r1);
      this.setRotationAngle(this.PlateStrap1_r1, 0.0F, 0.0F, -1.0472F);
      this.PlateStrap1_r1.field_78804_l.add(new ModelBox(this.PlateStrap1_r1, 28, 49, 5.0F, -9.0F, -2.8F, 2, 4, 4, 0.4F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-2.0F, 2.0F, 3.5F);
      this.field_78115_e.func_78792_a(this.WingR);
      this.setRotationAngle(this.WingR, 0.3491F, 0.0F, 0.0F);
      this.WingR4_r1 = new ModelRenderer(this);
      this.WingR4_r1.func_78793_a(0.0F, 7.0F, -3.0F);
      this.WingR.func_78792_a(this.WingR4_r1);
      this.setRotationAngle(this.WingR4_r1, 0.0F, 0.0F, 0.0F);
      this.WingR4_r1.field_78804_l.add(new ModelBox(this.WingR4_r1, 121, 44, -0.5F, -8.0F, 12.5F, 1, 6, 1, 0.2F, false));
      this.WingR4_r1.field_78804_l.add(new ModelBox(this.WingR4_r1, 121, 44, -0.5F, -8.0F, 6.5F, 1, 6, 1, 0.2F, false));
      this.WingR4_r1.field_78804_l.add(new ModelBox(this.WingR4_r1, 93, 45, -0.5F, -9.0F, -0.5F, 1, 1, 16, 0.4F, false));
      this.WingR2_r1 = new ModelRenderer(this);
      this.WingR2_r1.func_78793_a(0.4F, 0.5F, 1.8F);
      this.WingR.func_78792_a(this.WingR2_r1);
      this.setRotationAngle(this.WingR2_r1, -1.5708F, 0.0F, 0.0F);
      this.WingR2_r1.field_78804_l.add(new ModelBox(this.WingR2_r1, 57, 24, -0.5F, -10.5F, -2.5F, 1, 15, 9, -0.25F, false));
      this.WingR2 = new ModelRenderer(this);
      this.WingR2.func_78793_a(-2.0F, 9.0F, 3.5F);
      this.field_78115_e.func_78792_a(this.WingR2);
      this.setRotationAngle(this.WingR2, -0.3491F, 0.0F, 0.0F);
      this.WingR5_r1 = new ModelRenderer(this);
      this.WingR5_r1.func_78793_a(0.0F, 7.0F, -3.0F);
      this.WingR2.func_78792_a(this.WingR5_r1);
      this.setRotationAngle(this.WingR5_r1, 0.0F, 0.0F, 0.0F);
      this.WingR5_r1.field_78804_l.add(new ModelBox(this.WingR5_r1, 121, 44, -0.5F, -8.0F, 12.5F, 1, 6, 1, 0.2F, false));
      this.WingR5_r1.field_78804_l.add(new ModelBox(this.WingR5_r1, 121, 44, -0.5F, -8.0F, 6.5F, 1, 6, 1, 0.2F, false));
      this.WingR5_r1.field_78804_l.add(new ModelBox(this.WingR5_r1, 93, 45, -0.5F, -9.0F, -0.5F, 1, 1, 16, 0.4F, false));
      this.WingR3_r1 = new ModelRenderer(this);
      this.WingR3_r1.func_78793_a(0.4F, 0.5F, 1.8F);
      this.WingR2.func_78792_a(this.WingR3_r1);
      this.setRotationAngle(this.WingR3_r1, -1.5708F, 0.0F, 0.0F);
      this.WingR3_r1.field_78804_l.add(new ModelBox(this.WingR3_r1, 57, 24, -0.5F, -10.5F, -2.5F, 1, 15, 9, -0.25F, false));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(2.0F, 2.0F, 3.5F);
      this.field_78115_e.func_78792_a(this.WingL);
      this.setRotationAngle(this.WingL, 0.3491F, 0.0F, 0.0F);
      this.WingL4_r1 = new ModelRenderer(this);
      this.WingL4_r1.func_78793_a(0.0F, 7.0F, -3.0F);
      this.WingL.func_78792_a(this.WingL4_r1);
      this.setRotationAngle(this.WingL4_r1, 0.0F, 0.0F, 0.0F);
      this.WingL4_r1.field_78804_l.add(new ModelBox(this.WingL4_r1, 121, 44, -0.5F, -8.0F, 12.5F, 1, 6, 1, 0.2F, true));
      this.WingL4_r1.field_78804_l.add(new ModelBox(this.WingL4_r1, 121, 44, -0.5F, -8.0F, 6.5F, 1, 6, 1, 0.2F, true));
      this.WingL4_r1.field_78804_l.add(new ModelBox(this.WingL4_r1, 93, 45, -0.5F, -9.0F, -0.5F, 1, 1, 16, 0.4F, true));
      this.WingL2_r1 = new ModelRenderer(this);
      this.WingL2_r1.func_78793_a(-0.4F, 0.5F, 1.8F);
      this.WingL.func_78792_a(this.WingL2_r1);
      this.setRotationAngle(this.WingL2_r1, -1.5708F, 0.0F, 0.0F);
      this.WingL2_r1.field_78804_l.add(new ModelBox(this.WingL2_r1, 57, 24, -0.5F, -10.5F, -2.5F, 1, 15, 9, -0.25F, true));
      this.WingL2 = new ModelRenderer(this);
      this.WingL2.func_78793_a(2.0F, 9.0F, 3.5F);
      this.field_78115_e.func_78792_a(this.WingL2);
      this.setRotationAngle(this.WingL2, -0.3491F, 0.0F, 0.0F);
      this.WingL5_r1 = new ModelRenderer(this);
      this.WingL5_r1.func_78793_a(0.0F, 7.0F, -3.0F);
      this.WingL2.func_78792_a(this.WingL5_r1);
      this.setRotationAngle(this.WingL5_r1, 0.0F, 0.0F, 0.0F);
      this.WingL5_r1.field_78804_l.add(new ModelBox(this.WingL5_r1, 121, 44, -0.5F, -8.0F, 12.5F, 1, 6, 1, 0.2F, true));
      this.WingL5_r1.field_78804_l.add(new ModelBox(this.WingL5_r1, 121, 44, -0.5F, -8.0F, 6.5F, 1, 6, 1, 0.2F, true));
      this.WingL5_r1.field_78804_l.add(new ModelBox(this.WingL5_r1, 93, 45, -0.5F, -9.0F, -0.5F, 1, 1, 16, 0.4F, true));
      this.WingL3_r1 = new ModelRenderer(this);
      this.WingL3_r1.func_78793_a(-0.4F, 0.5F, 1.8F);
      this.WingL2.func_78792_a(this.WingL3_r1);
      this.setRotationAngle(this.WingL3_r1, -1.5708F, 0.0F, 0.0F);
      this.WingL3_r1.field_78804_l.add(new ModelBox(this.WingL3_r1, 57, 24, -0.5F, -10.5F, -2.5F, 1, 15, 9, -0.25F, true));
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 40, 32, -3.0F, -2.0F, -2.0F, 4, 7, 4, 0.25F, false));
      this.RightArmGem_r1 = new ModelRenderer(this);
      this.RightArmGem_r1.func_78793_a(5.0F, 22.0F, 0.0F);
      this.field_178723_h.func_78792_a(this.RightArmGem_r1);
      this.setRotationAngle(this.RightArmGem_r1, 0.0F, 0.0F, 0.0F);
      this.RightArmGem_r1.field_78804_l.add(new ModelBox(this.RightArmGem_r1, 72, 52, -7.5F, -24.0F, -3.1F, 3, 6, 1, 0.25F, false));
      this.RightArmGem_r1.field_78804_l.add(new ModelBox(this.RightArmGem_r1, 43, 45, -9.0F, -26.0F, -1.5F, 4, 6, 3, 0.25F, false));
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 40, 32, -1.0F, -2.0F, -2.0F, 4, 7, 4, 0.25F, false));
      this.LeftArmGem_r1 = new ModelRenderer(this);
      this.LeftArmGem_r1.func_78793_a(-5.0F, 22.0F, 0.0F);
      this.field_178724_i.func_78792_a(this.LeftArmGem_r1);
      this.setRotationAngle(this.LeftArmGem_r1, 0.0F, 0.0F, 0.0F);
      this.LeftArmGem_r1.field_78804_l.add(new ModelBox(this.LeftArmGem_r1, 72, 52, 4.5F, -24.0F, -3.1F, 3, 6, 1, 0.25F, false));
      this.LeftArmGem_r1.field_78804_l.add(new ModelBox(this.LeftArmGem_r1, 43, 45, 5.0F, -26.0F, -1.5F, 4, 6, 3, 0.25F, true));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 0, 32, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.25F, false));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 72, 52, -1.6F, 1.0F, -2.5F, 3, 6, 1, 0.25F, false));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 72, 43, -2.3F, 3.5F, -1.5F, 1, 3, 5, 0.25F, false));
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 72, 43, -2.3F, 7.5F, -0.5F, 1, 3, 5, 0.25F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 72, 52, -1.4F, 1.0F, -2.5F, 3, 6, 1, 0.25F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 72, 43, 1.3F, 3.5F, -1.5F, 1, 3, 5, 0.25F, false));
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 72, 43, 1.3F, 7.5F, -0.5F, 1, 3, 5, 0.25F, false));
      this.LeftLegLayer_r1 = new ModelRenderer(this);
      this.LeftLegLayer_r1.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.field_178722_k.func_78792_a(this.LeftLegLayer_r1);
      this.setRotationAngle(this.LeftLegLayer_r1, 0.0F, 0.0F, 0.0F);
      this.LeftLegLayer_r1.field_78804_l.add(new ModelBox(this.LeftLegLayer_r1, 0, 48, -0.1F, -12.0F, -2.0F, 4, 12, 4, 0.25F, false));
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
         this.WingR.field_78796_g = (float)((-Math.PI / 6D) - (double)0.5F * Math.cos((double)(ageInTicks * 0.6F)));
         this.WingR.field_78795_f = (float)((Math.PI / 6D) + (double)0.3F * Math.cos((double)(ageInTicks * 0.2F)));
         this.WingL.field_78796_g = -this.WingR.field_78796_g;
         this.WingL.field_78795_f = this.WingR.field_78795_f;
         this.WingR2.field_78795_f = (float)((-Math.PI / 6D) - (double)0.3F * Math.cos((double)(ageInTicks * 0.2F)));
         this.WingL2.field_78795_f = this.WingR2.field_78795_f;
         this.WingR2.field_78796_g = this.WingR.field_78796_g;
         this.WingL2.field_78796_g = this.WingL.field_78796_g;
      }

   }
}
