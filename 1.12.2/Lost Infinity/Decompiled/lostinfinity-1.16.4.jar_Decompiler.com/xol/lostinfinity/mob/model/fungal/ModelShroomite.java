package xol.lostinfinity.mob.model.fungal;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.fungal.EntityShroomite;

public class ModelShroomite extends ModelBase {
   private final ModelRenderer Body_1;
   private final ModelRenderer Leg_Left_1;
   private final ModelRenderer Leg_Right_1;
   private final ModelRenderer Cap_1;

   public ModelShroomite() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.Body_1 = new ModelRenderer(this);
      this.Body_1.func_78793_a(0.0F, 14.0F, 0.0F);
      this.Body_1.field_78804_l.add(new ModelBox(this.Body_1, 0, 18, -3.0F, -1.0F, -3.0F, 6, 6, 6, 0.0F, false));
      this.Leg_Left_1 = new ModelRenderer(this);
      this.Leg_Left_1.func_78793_a(-1.75F, 4.0F, 0.0F);
      this.Body_1.func_78792_a(this.Leg_Left_1);
      this.Leg_Left_1.field_78804_l.add(new ModelBox(this.Leg_Left_1, 26, 22, -1.25F, 1.0F, -1.5F, 3, 5, 3, 0.0F, false));
      this.Leg_Right_1 = new ModelRenderer(this);
      this.Leg_Right_1.func_78793_a(1.75F, 4.0F, 0.0F);
      this.Body_1.func_78792_a(this.Leg_Right_1);
      this.Leg_Right_1.field_78804_l.add(new ModelBox(this.Leg_Right_1, 26, 22, -1.75F, 1.0F, -1.5F, 3, 5, 3, 0.0F, true));
      this.Cap_1 = new ModelRenderer(this);
      this.Cap_1.func_78793_a(0.0F, -6.0F, 0.0F);
      this.Body_1.func_78792_a(this.Cap_1);
      this.Cap_1.field_78804_l.add(new ModelBox(this.Cap_1, 0, 0, -6.0F, 0.0F, -6.0F, 12, 5, 12, 0.0F, false));
      this.Cap_1.field_78804_l.add(new ModelBox(this.Cap_1, 36, 23, -3.5F, 5.0F, -3.5F, 7, 2, 7, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body_1.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
      this.Leg_Left_1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 0.8F * limbSwingAmount;
      this.Leg_Right_1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 0.8F * limbSwingAmount;
      this.Body_1.func_78793_a(0.0F, 14.0F, 0.0F);
      EntityShroomite shroomite = (EntityShroomite)entityIn;
      if (shroomite.isBurrowed()) {
         this.Body_1.func_78793_a(0.0F, 12.5F, 0.0F);
      }

   }
}
