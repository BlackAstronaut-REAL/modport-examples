package xol.lostinfinity.item.armor.model;

import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelTestArmor extends ModelLostArmor {
   private final ModelRenderer HatLayer_r1;
   private final ModelRenderer LeftArmLayer_r1;

   public ModelTestArmor() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.field_78116_c = new ModelRenderer(this);
      this.field_78116_c.func_78793_a(0.0F, 0.0F, 0.0F);
      this.field_78116_c.field_78804_l.add(new ModelBox(this.field_78116_c, 64, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.5F, false));
      this.HatLayer_r1 = new ModelRenderer(this);
      this.HatLayer_r1.func_78793_a(0.0F, 24.0F, 0.0F);
      this.field_78116_c.func_78792_a(this.HatLayer_r1);
      this.setRotateAngle(this.HatLayer_r1, -0.3927F, 0.0F, 0.0F);
      this.HatLayer_r1.field_78804_l.add(new ModelBox(this.HatLayer_r1, 64, 0, 5.0F, -34.0F, -15.0F, 1, 8, 8, 0.5F, false));
      this.field_78115_e = new ModelRenderer(this);
      this.field_78115_e.func_78793_a(0.0F, 0.0F, 0.0F);
      this.field_78115_e.field_78804_l.add(new ModelBox(this.field_78115_e, 16, 32, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.25F, false));
      this.field_178723_h = new ModelRenderer(this);
      this.field_178723_h.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.field_178723_h.field_78804_l.add(new ModelBox(this.field_178723_h, 40, 32, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.25F, false));
      this.field_178724_i = new ModelRenderer(this);
      this.field_178724_i.func_78793_a(5.0F, 2.0F, 0.0F);
      this.field_178724_i.field_78804_l.add(new ModelBox(this.field_178724_i, 40, 48, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.25F, false));
      this.LeftArmLayer_r1 = new ModelRenderer(this);
      this.LeftArmLayer_r1.func_78793_a(-5.0F, 22.0F, 0.0F);
      this.field_178724_i.func_78792_a(this.LeftArmLayer_r1);
      this.setRotateAngle(this.LeftArmLayer_r1, -0.4363F, 0.0F, 0.0F);
      this.LeftArmLayer_r1.field_78804_l.add(new ModelBox(this.LeftArmLayer_r1, 40, 48, 8.0F, -24.0F, -10.0F, 1, 12, 4, 0.25F, false));
      this.field_178721_j = new ModelRenderer(this);
      this.field_178721_j.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.field_178721_j.field_78804_l.add(new ModelBox(this.field_178721_j, 0, 32, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.25F, false));
      this.field_178722_k = new ModelRenderer(this);
      this.field_178722_k.func_78793_a(1.9F, 12.0F, 0.0F);
      this.field_178722_k.field_78804_l.add(new ModelBox(this.field_178722_k, 0, 48, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.25F, false));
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
