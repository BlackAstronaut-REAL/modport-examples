package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelOrbiter extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Orbit;
   private final ModelRenderer Orbit2;
   private final ModelRenderer Body2;

   public ModelOrbiter() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 5.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 36, -7.0F, -6.0F, -7.0F, 14, 14, 14, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 10, 7.0F, -5.0F, -6.0F, 1, 12, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 10, -8.0F, -5.0F, -6.0F, 1, 12, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 1, 23, -6.0F, -7.0F, -6.0F, 12, 1, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 1, 23, -6.0F, 8.0F, -6.0F, 12, 1, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 10, -6.0F, -5.0F, -8.0F, 12, 12, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 10, -6.0F, -5.0F, 7.0F, 12, 12, 1, 0.0F, false));
      this.Orbit = new ModelRenderer(this);
      this.Orbit.func_78793_a(0.0F, 5.0F, 0.0F);
      this.Orbit.field_78804_l.add(new ModelBox(this.Orbit, 0, 0, -11.0F, -12.0F, -1.0F, 22, 2, 2, 0.0F, false));
      this.Orbit.field_78804_l.add(new ModelBox(this.Orbit, 56, 40, 11.0F, -10.0F, -1.0F, 2, 22, 2, 0.0F, false));
      this.Orbit.field_78804_l.add(new ModelBox(this.Orbit, 56, 40, -13.0F, -10.0F, -1.0F, 2, 22, 2, 0.0F, true));
      this.Orbit.field_78804_l.add(new ModelBox(this.Orbit, 0, 5, -11.0F, 12.0F, -1.0F, 22, 2, 2, 0.0F, false));
      this.Orbit2 = new ModelRenderer(this);
      this.Orbit2.func_78793_a(0.0F, 5.0F, 0.0F);
      this.Orbit2.field_78804_l.add(new ModelBox(this.Orbit2, 64, 0, -11.0F, -12.0F, -1.0F, 22, 2, 2, 0.25F, false));
      this.Orbit2.field_78804_l.add(new ModelBox(this.Orbit2, 120, 40, 11.0F, -10.0F, -1.0F, 2, 22, 2, 0.25F, false));
      this.Orbit2.field_78804_l.add(new ModelBox(this.Orbit2, 120, 40, -13.0F, -10.0F, -1.0F, 2, 22, 2, 0.25F, true));
      this.Orbit2.field_78804_l.add(new ModelBox(this.Orbit2, 64, 5, -11.0F, 12.0F, -1.0F, 22, 2, 2, 0.25F, false));
      this.Body2 = new ModelRenderer(this);
      this.Body2.func_78793_a(0.0F, 5.0F, 0.0F);
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 64, 36, -7.0F, -6.0F, -7.0F, 14, 14, 14, 0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 102, 10, 7.0F, -5.0F, -6.0F, 1, 12, 12, 0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 102, 10, -8.0F, -5.0F, -6.0F, 1, 12, 12, 0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 65, 23, -6.0F, -7.0F, -6.0F, 12, 1, 12, 0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 65, 23, -6.0F, 8.0F, -6.0F, 12, 1, 12, 0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 64, 10, -6.0F, -5.0F, -8.0F, 12, 12, 1, 0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 64, 10, -6.0F, -5.0F, 7.0F, 12, 12, 1, 0.2F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.Orbit.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.5F + 0.5F * MathHelper.func_76126_a(f2 * 0.1F));
      this.Orbit2.func_78785_a(f5);
      this.Body2.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Orbit.field_78796_g = ageInTicks * 0.2F;
      this.Orbit.field_78795_f = MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Orbit.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.15F);
      this.Orbit2.field_78796_g = this.Orbit.field_78796_g;
      this.Orbit2.field_78795_f = this.Orbit.field_78795_f;
      this.Orbit2.field_78808_h = this.Orbit.field_78808_h;
      this.Body.field_78796_g = MathHelper.func_76126_a(ageInTicks * 0.05F);
      this.Body.field_78808_h = 0.35F * MathHelper.func_76126_a(ageInTicks * 0.05F);
      this.Body2.field_78796_g = this.Body.field_78796_g;
      this.Body2.field_78808_h = this.Body.field_78808_h;
   }
}
