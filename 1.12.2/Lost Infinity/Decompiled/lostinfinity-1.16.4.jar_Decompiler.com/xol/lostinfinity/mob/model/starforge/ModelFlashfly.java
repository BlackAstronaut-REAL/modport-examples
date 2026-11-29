package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelFlashfly extends ModelBase {
   private final ModelRenderer Wing1;
   private final ModelRenderer Body;
   private final ModelRenderer Wing2;
   private final ModelRenderer Wing3;
   private final ModelRenderer Wing4;

   public ModelFlashfly() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Wing1 = new ModelRenderer(this);
      this.Wing1.func_78793_a(8.0F, 17.0F, -10.5F);
      this.Wing1.field_78804_l.add(new ModelBox(this.Wing1, 1, 33, 0.0F, -6.0F, -0.5F, 20, 12, 1, 0.0F, true));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 2, 49, -6.0F, 5.0F, -14.0F, 12, 10, 2, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -8.0F, 3.0F, -12.0F, 16, 14, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 32, 35, 7.0F, 3.0F, 4.0F, 1, 14, 15, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 32, 35, -8.0F, 3.0F, 4.0F, 1, 14, 15, 0.0F, true));
      this.Wing2 = new ModelRenderer(this);
      this.Wing2.func_78793_a(0.0F, 10.0F, -10.5F);
      this.setRotationAngle(this.Wing2, 0.0F, 0.0F, -1.5708F);
      this.Wing2.field_78804_l.add(new ModelBox(this.Wing2, 1, 33, 0.0F, -6.0F, -0.5F, 20, 12, 1, 0.0F, true));
      this.Wing3 = new ModelRenderer(this);
      this.Wing3.func_78793_a(-8.0F, 17.0F, -10.5F);
      this.setRotationAngle(this.Wing3, 0.0F, 0.0F, -3.1416F);
      this.Wing3.field_78804_l.add(new ModelBox(this.Wing3, 1, 33, 0.0F, -6.0F, -0.5F, 20, 12, 1, 0.0F, true));
      this.Wing4 = new ModelRenderer(this);
      this.Wing4.func_78793_a(0.0F, 24.0F, -10.5F);
      this.setRotationAngle(this.Wing4, 0.0F, 0.0F, 1.5708F);
      this.Wing4.field_78804_l.add(new ModelBox(this.Wing4, 1, 33, 0.0F, -6.0F, -0.5F, 20, 12, 1, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Wing1.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.Wing2.func_78785_a(f5);
      this.Wing3.func_78785_a(f5);
      this.Wing4.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Wing1.field_78796_g = -0.75F + 0.75F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.Wing2.field_78796_g = this.Wing1.field_78796_g;
      this.Wing3.field_78796_g = this.Wing1.field_78796_g;
      this.Wing4.field_78796_g = this.Wing1.field_78796_g;
   }
}
