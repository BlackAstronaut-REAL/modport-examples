package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.misc.EntityBaseRift;

public class ModelRift extends ModelBase {
   private final ModelRenderer Planes;
   private final ModelRenderer cube_r1;

   public ModelRift() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Planes = new ModelRenderer(this);
      this.Planes.func_78793_a(0.0F, 22.5F, 0.5F);
      this.Planes.field_78804_l.add(new ModelBox(this.Planes, 0, 0, -11.0F, -31.5F, -0.5F, 22, 63, 1, 0.0F, false));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Planes.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.0F, -1.0472F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 0, 0, -11.0F, -31.5F, -0.5F, 22, 63, 1, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      EntityBaseRift rift = (EntityBaseRift)entity;
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, rift.getAlpha());
      this.Planes.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Planes.field_78795_f = ((float)Math.PI / 2F) + 0.25F * MathHelper.func_76126_a(ageInTicks * 0.01F);
      this.Planes.field_78808_h = 0.1F * MathHelper.func_76126_a(ageInTicks * 0.025F);
      this.Planes.field_78796_g = this.Planes.field_78808_h;
      this.cube_r1.field_78796_g = -1.0472F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.05F);
   }
}
