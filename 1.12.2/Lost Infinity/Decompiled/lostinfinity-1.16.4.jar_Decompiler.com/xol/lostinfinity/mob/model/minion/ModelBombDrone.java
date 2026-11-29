package xol.lostinfinity.mob.model.minion;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelBombDrone extends ModelBase {
   private final ModelRenderer Drone;
   private final ModelRenderer Rotor1;
   private final ModelRenderer Rotor3;
   private final ModelRenderer Rotor2;
   private final ModelRenderer Rotor4;

   public ModelBombDrone() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Drone = new ModelRenderer(this);
      this.Drone.func_78793_a(0.0F, 15.0F, 0.0F);
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 0, -8.0F, 2.0F, -8.0F, 16, 3, 16, 0.0F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 36, 2.0F, 5.0F, -7.0F, 5, 3, 5, 0.5F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 36, -7.0F, 5.0F, -7.0F, 5, 3, 5, 0.5F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 36, -7.0F, 5.0F, 2.0F, 5, 3, 5, 0.5F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 36, 2.0F, 5.0F, 2.0F, 5, 3, 5, 0.5F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 38, 29, -0.5F, -4.9F, -6.0F, 1, 7, 12, 0.0F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 19, -5.0F, -4.0F, -5.0F, 10, 6, 10, 0.0F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 0, 45, -5.0F, 1.0F, -5.0F, 10, 1, 10, 0.2F, false));
      this.Drone.field_78804_l.add(new ModelBox(this.Drone, 31, 20, -6.0F, -5.0F, -0.5F, 12, 7, 1, 0.0F, false));
      this.Rotor1 = new ModelRenderer(this);
      this.Rotor1.func_78793_a(4.5F, 7.0F, -4.5F);
      this.Drone.func_78792_a(this.Rotor1);
      this.Rotor1.field_78804_l.add(new ModelBox(this.Rotor1, 0, 0, -0.5F, -2.0F, -0.5F, 1, 4, 1, 0.0F, false));
      this.Rotor1.field_78804_l.add(new ModelBox(this.Rotor1, 5, 0, 0.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor1.field_78804_l.add(new ModelBox(this.Rotor1, 5, 6, -0.5F, 0.5F, -2.5F, 1, 1, 2, 0.0F, false));
      this.Rotor1.field_78804_l.add(new ModelBox(this.Rotor1, 5, 10, -0.5F, 0.5F, 0.5F, 1, 1, 2, 0.0F, false));
      this.Rotor1.field_78804_l.add(new ModelBox(this.Rotor1, 5, 3, -2.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor3 = new ModelRenderer(this);
      this.Rotor3.func_78793_a(4.5F, 7.0F, 4.5F);
      this.Drone.func_78792_a(this.Rotor3);
      this.Rotor3.field_78804_l.add(new ModelBox(this.Rotor3, 0, 0, -0.5F, -2.0F, -0.5F, 1, 4, 1, 0.0F, false));
      this.Rotor3.field_78804_l.add(new ModelBox(this.Rotor3, 5, 0, 0.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor3.field_78804_l.add(new ModelBox(this.Rotor3, 5, 6, -0.5F, 0.5F, -2.5F, 1, 1, 2, 0.0F, false));
      this.Rotor3.field_78804_l.add(new ModelBox(this.Rotor3, 5, 10, -0.5F, 0.5F, 0.5F, 1, 1, 2, 0.0F, false));
      this.Rotor3.field_78804_l.add(new ModelBox(this.Rotor3, 5, 3, -2.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor2 = new ModelRenderer(this);
      this.Rotor2.func_78793_a(-4.5F, 7.0F, -4.5F);
      this.Drone.func_78792_a(this.Rotor2);
      this.Rotor2.field_78804_l.add(new ModelBox(this.Rotor2, 0, 0, -0.5F, -2.0F, -0.5F, 1, 4, 1, 0.0F, false));
      this.Rotor2.field_78804_l.add(new ModelBox(this.Rotor2, 5, 0, 0.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor2.field_78804_l.add(new ModelBox(this.Rotor2, 5, 6, -0.5F, 0.5F, -2.5F, 1, 1, 2, 0.0F, false));
      this.Rotor2.field_78804_l.add(new ModelBox(this.Rotor2, 5, 10, -0.5F, 0.5F, 0.5F, 1, 1, 2, 0.0F, false));
      this.Rotor2.field_78804_l.add(new ModelBox(this.Rotor2, 5, 3, -2.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor4 = new ModelRenderer(this);
      this.Rotor4.func_78793_a(-4.5F, 7.0F, 4.5F);
      this.Drone.func_78792_a(this.Rotor4);
      this.Rotor4.field_78804_l.add(new ModelBox(this.Rotor4, 0, 0, -0.5F, -2.0F, -0.5F, 1, 4, 1, 0.0F, false));
      this.Rotor4.field_78804_l.add(new ModelBox(this.Rotor4, 5, 0, 0.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
      this.Rotor4.field_78804_l.add(new ModelBox(this.Rotor4, 5, 6, -0.5F, 0.5F, -2.5F, 1, 1, 2, 0.0F, false));
      this.Rotor4.field_78804_l.add(new ModelBox(this.Rotor4, 5, 10, -0.5F, 0.5F, 0.5F, 1, 1, 2, 0.0F, false));
      this.Rotor4.field_78804_l.add(new ModelBox(this.Rotor4, 5, 3, -2.5F, 0.5F, -0.5F, 2, 1, 1, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Drone.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Rotor1.field_78796_g = ageInTicks * 0.6F;
      this.Rotor2.field_78796_g = ageInTicks * 0.6F;
      this.Rotor3.field_78796_g = ageInTicks * 0.6F;
      this.Rotor4.field_78796_g = ageInTicks * 0.6F;
   }
}
