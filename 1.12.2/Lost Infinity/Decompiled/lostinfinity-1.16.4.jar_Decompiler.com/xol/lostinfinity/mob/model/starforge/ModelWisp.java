package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelWisp extends ModelBase {
   private final ModelRenderer Cube;
   private final ModelRenderer Body;

   public ModelWisp() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Cube = new ModelRenderer(this);
      this.Cube.func_78793_a(0.0F, 16.0F, 0.0F);
      this.Cube.field_78804_l.add(new ModelBox(this.Cube, 0, 32, -8.0F, -8.0F, -8.0F, 16, 16, 16, 0.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 15.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -3.0F, -3.0F, -3.0F, 6, 6, 6, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 25, 0, -2.0F, -5.0F, -2.0F, 4, 10, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 13, -5.0F, 0.5F, -1.0F, 10, 2, 2, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 18, -7.0F, -2.5F, -1.0F, 14, 2, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.5F);
      this.Cube.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Cube.field_78796_g = ageInTicks * 0.1F;
      this.Body.field_78795_f = ageInTicks * 0.05F;
      this.Body.field_78808_h = 3.0F * MathHelper.func_76126_a(ageInTicks * 0.02F);
   }
}
