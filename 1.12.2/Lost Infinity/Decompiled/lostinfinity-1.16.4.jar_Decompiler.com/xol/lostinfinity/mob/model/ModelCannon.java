package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import xol.lostinfinity.mob.entity.misc.EntityBaseCannon;

public class ModelCannon extends ModelBase {
   private final ModelRenderer Cannon;
   private final ModelRenderer Pivot;
   private final ModelRenderer Stand;
   private final ModelRenderer bone_r1;

   public ModelCannon() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Cannon = new ModelRenderer(this);
      this.Cannon.func_78793_a(0.0F, 5.0F, -1.0F);
      this.setRotationAngle(this.Cannon, -0.6109F, 0.0F, 0.0F);
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 0, 0, -3.0F, -3.0F, -10.0F, 6, 6, 22, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 40, 9, -4.0F, -4.0F, 12.0F, 8, 8, 4, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 42, 0, 3.0F, -2.0F, 4.0F, 1, 1, 8, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 42, 0, 3.0F, 1.0F, 4.0F, 1, 1, 8, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 48, 43, -3.5F, -3.5F, -5.0F, 7, 7, 1, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 31, 43, -3.5F, -3.5F, -3.0F, 7, 7, 1, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 48, 52, -3.5F, -3.5F, -7.0F, 7, 7, 1, 0.0F, false));
      this.Cannon.field_78804_l.add(new ModelBox(this.Cannon, 0, 12, -3.0F, -3.0F, -13.0F, 6, 6, 3, 0.0F, false));
      this.Pivot = new ModelRenderer(this);
      this.Pivot.func_78793_a(0.0F, 16.0F, 0.0F);
      this.Pivot.field_78804_l.add(new ModelBox(this.Pivot, 0, 45, -1.5F, -8.0F, -1.5F, 3, 6, 3, 0.0F, false));
      this.Pivot.field_78804_l.add(new ModelBox(this.Pivot, 18, 49, -0.5F, -10.0F, -4.5F, 1, 6, 1, 0.0F, false));
      this.Pivot.field_78804_l.add(new ModelBox(this.Pivot, 23, 52, 0.5F, -5.0F, -4.5F, 1, 1, 3, 0.0F, false));
      this.Pivot.field_78804_l.add(new ModelBox(this.Pivot, 23, 52, -1.5F, -5.0F, -4.5F, 1, 1, 3, 0.0F, false));
      this.Stand = new ModelRenderer(this);
      this.Stand.func_78793_a(0.0F, 19.0F, 1.0F);
      this.Stand.field_78804_l.add(new ModelBox(this.Stand, 0, 30, -2.0F, -5.0F, -3.0F, 4, 10, 4, 0.0F, false));
      this.Stand.field_78804_l.add(new ModelBox(this.Stand, 17, 34, -8.0F, 3.0F, 5.0F, 16, 2, 2, 0.0F, false));
      this.Stand.field_78804_l.add(new ModelBox(this.Stand, 22, 39, -6.0F, 3.5F, -2.0F, 12, 1, 2, 0.0F, false));
      this.Stand.field_78804_l.add(new ModelBox(this.Stand, 14, 29, -8.0F, 3.0F, -9.0F, 16, 2, 2, 0.0F, false));
      this.Stand.field_78804_l.add(new ModelBox(this.Stand, 1, 45, 6.0F, 3.0F, -7.0F, 2, 2, 12, 0.0F, false));
      this.Stand.field_78804_l.add(new ModelBox(this.Stand, 1, 45, -8.0F, 3.0F, -7.0F, 2, 2, 12, 0.0F, true));
      this.bone_r1 = new ModelRenderer(this);
      this.bone_r1.func_78793_a(0.0F, 4.5F, -1.0F);
      this.Stand.func_78792_a(this.bone_r1);
      this.setRotationAngle(this.bone_r1, 0.0F, -1.5708F, 0.0F);
      this.bone_r1.field_78804_l.add(new ModelBox(this.bone_r1, 22, 39, -6.0F, -1.0F, -1.0F, 12, 1, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Cannon.func_78785_a(f5);
      this.Pivot.func_78785_a(f5);
      this.Stand.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      EntityBaseCannon cannon = (EntityBaseCannon)entityIn;
      float rot = cannon.getRotation();
      this.Cannon.field_78796_g = rot;
      this.Pivot.field_78796_g = rot;
   }
}
