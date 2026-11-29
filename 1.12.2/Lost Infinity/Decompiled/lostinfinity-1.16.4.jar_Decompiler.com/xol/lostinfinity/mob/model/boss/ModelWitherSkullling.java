package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelWitherSkullling extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer BackConnector_r1;
   private final ModelRenderer bb_main;

   public ModelWitherSkullling() {
      this.field_78090_t = 32;
      this.field_78089_u = 32;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 5.0F, 0.0F);
      this.BackConnector_r1 = new ModelRenderer(this);
      this.BackConnector_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body.func_78792_a(this.BackConnector_r1);
      this.setRotationAngle(this.BackConnector_r1, 0.6109F, 0.0F, 0.0F);
      this.BackConnector_r1.field_78804_l.add(new ModelBox(this.BackConnector_r1, 0, 16, 1.5F, -1.0F, -0.5F, 6, 12, 1, 0.0F, true));
      this.BackConnector_r1.field_78804_l.add(new ModelBox(this.BackConnector_r1, 0, 16, -7.5F, -1.0F, -0.5F, 6, 12, 1, 0.0F, false));
      this.BackConnector_r1.field_78804_l.add(new ModelBox(this.BackConnector_r1, 17, 16, -1.5F, -1.0F, -1.5F, 3, 12, 3, 0.0F, false));
      this.bb_main = new ModelRenderer(this);
      this.bb_main.func_78793_a(0.0F, 24.0F, 0.0F);
      this.bb_main.field_78804_l.add(new ModelBox(this.bb_main, 0, 0, -4.0F, -27.0F, -4.0F, 8, 8, 8, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.bb_main.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Body.field_78795_f = (float)((double)0.1F + (double)0.2F * Math.sin((double)(ageInTicks * 0.2F)));
   }
}
