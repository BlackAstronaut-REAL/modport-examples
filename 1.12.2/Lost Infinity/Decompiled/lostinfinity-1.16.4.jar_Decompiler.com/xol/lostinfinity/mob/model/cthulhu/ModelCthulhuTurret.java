package xol.lostinfinity.mob.model.cthulhu;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelCthulhuTurret extends ModelBase {
   private final ModelRenderer bone;

   public ModelCthulhuTurret() {
      this.field_78090_t = 256;
      this.field_78089_u = 256;
      this.bone = new ModelRenderer(this);
      this.bone.func_78793_a(0.0F, 24.0F, 0.0F);
      this.bone.field_78804_l.add(new ModelBox(this.bone, 0, 0, -20.0F, -20.0F, -20.0F, 40, 20, 40, 0.0F, false));
      this.bone.field_78804_l.add(new ModelBox(this.bone, 0, 60, -16.0F, -25.0F, -15.0F, 32, 5, 30, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.bone.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }
}
