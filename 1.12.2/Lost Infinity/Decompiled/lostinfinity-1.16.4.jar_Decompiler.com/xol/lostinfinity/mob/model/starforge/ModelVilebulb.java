package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelVilebulb extends ModelBase {
   private final ModelRenderer Cube;
   private final ModelRenderer bone;
   private final ModelRenderer bone4;
   private final ModelRenderer bone5;
   private final ModelRenderer bone6;
   private final ModelRenderer bone2;
   private final ModelRenderer bone3;

   public ModelVilebulb() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.Cube = new ModelRenderer(this);
      this.Cube.func_78793_a(0.0F, 16.0F, 0.0F);
      this.Cube.field_78804_l.add(new ModelBox(this.Cube, 0, 0, -8.0F, -8.0F, -8.0F, 16, 16, 16, 0.0F, false));
      this.bone = new ModelRenderer(this);
      this.bone.func_78793_a(0.0F, -8.0F, 0.0F);
      this.Cube.func_78792_a(this.bone);
      this.bone.field_78804_l.add(new ModelBox(this.bone, 1, 1, 6.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone.field_78804_l.add(new ModelBox(this.bone, 1, 1, -7.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone.field_78804_l.add(new ModelBox(this.bone, 1, 1, -7.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone.field_78804_l.add(new ModelBox(this.bone, 1, 1, 6.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone4 = new ModelRenderer(this);
      this.bone4.func_78793_a(0.0F, 8.0F, 0.0F);
      this.Cube.func_78792_a(this.bone4);
      this.setRotationAngle(this.bone4, 0.0F, 0.0F, -3.1416F);
      this.bone4.field_78804_l.add(new ModelBox(this.bone4, 1, 1, 6.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone4.field_78804_l.add(new ModelBox(this.bone4, 1, 1, -7.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone4.field_78804_l.add(new ModelBox(this.bone4, 1, 1, -7.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone4.field_78804_l.add(new ModelBox(this.bone4, 1, 1, 6.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone5 = new ModelRenderer(this);
      this.bone5.func_78793_a(0.0F, 0.0F, 8.0F);
      this.Cube.func_78792_a(this.bone5);
      this.setRotationAngle(this.bone5, -1.5708F, 0.0F, -3.1416F);
      this.bone5.field_78804_l.add(new ModelBox(this.bone5, 1, 1, 6.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone5.field_78804_l.add(new ModelBox(this.bone5, 1, 1, -7.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone5.field_78804_l.add(new ModelBox(this.bone5, 1, 1, -7.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone5.field_78804_l.add(new ModelBox(this.bone5, 1, 1, 6.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone6 = new ModelRenderer(this);
      this.bone6.func_78793_a(0.0F, 0.0F, -8.0F);
      this.Cube.func_78792_a(this.bone6);
      this.setRotationAngle(this.bone6, 1.5708F, 0.0F, -3.1416F);
      this.bone6.field_78804_l.add(new ModelBox(this.bone6, 1, 1, 6.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone6.field_78804_l.add(new ModelBox(this.bone6, 1, 1, -7.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone6.field_78804_l.add(new ModelBox(this.bone6, 1, 1, -7.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone6.field_78804_l.add(new ModelBox(this.bone6, 1, 1, 6.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone2 = new ModelRenderer(this);
      this.bone2.func_78793_a(8.0F, 0.0F, 0.0F);
      this.Cube.func_78792_a(this.bone2);
      this.setRotationAngle(this.bone2, 0.0F, 0.0F, 1.5708F);
      this.bone2.field_78804_l.add(new ModelBox(this.bone2, 1, 1, 6.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone2.field_78804_l.add(new ModelBox(this.bone2, 1, 1, -7.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, false));
      this.bone2.field_78804_l.add(new ModelBox(this.bone2, 1, 1, -7.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone2.field_78804_l.add(new ModelBox(this.bone2, 1, 1, 6.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, false));
      this.bone3 = new ModelRenderer(this);
      this.bone3.func_78793_a(-8.0F, 0.0F, 0.0F);
      this.Cube.func_78792_a(this.bone3);
      this.setRotationAngle(this.bone3, 0.0F, 0.0F, -1.5708F);
      this.bone3.field_78804_l.add(new ModelBox(this.bone3, 1, 1, -7.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, true));
      this.bone3.field_78804_l.add(new ModelBox(this.bone3, 1, 1, 6.0F, -9.0F, -7.0F, 1, 9, 1, 0.0F, true));
      this.bone3.field_78804_l.add(new ModelBox(this.bone3, 1, 1, 6.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, true));
      this.bone3.field_78804_l.add(new ModelBox(this.bone3, 1, 1, -7.0F, -9.0F, 6.0F, 1, 9, 1, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F + 0.2F * MathHelper.func_76126_a(f2 * 0.1F));
      this.Cube.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
   }
}
