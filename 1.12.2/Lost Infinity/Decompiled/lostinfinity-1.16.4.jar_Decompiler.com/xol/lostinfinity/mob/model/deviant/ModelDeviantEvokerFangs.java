package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelDeviantEvokerFangs extends ModelBase {
   private final ModelRenderer base = new ModelRenderer(this, 0, 0);
   private final ModelRenderer upperJaw;
   private final ModelRenderer lowerJaw;

   public ModelDeviantEvokerFangs() {
      this.base.func_78793_a(-5.0F, 22.0F, -5.0F);
      this.base.func_78789_a(0.0F, 0.0F, 0.0F, 10, 12, 10);
      this.upperJaw = new ModelRenderer(this, 40, 0);
      this.upperJaw.func_78793_a(1.5F, 22.0F, -4.0F);
      this.upperJaw.func_78789_a(0.0F, 0.0F, 0.0F, 4, 14, 8);
      this.lowerJaw = new ModelRenderer(this, 40, 0);
      this.lowerJaw.func_78793_a(-1.5F, 22.0F, 4.0F);
      this.lowerJaw.func_78789_a(0.0F, 0.0F, 0.0F, 4, 14, 8);
   }

   public void func_78088_a(Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
      float f = limbSwing * 2.0F;
      if (f > 1.0F) {
         f = 1.0F;
      }

      f = 1.0F - f * f * f;
      this.upperJaw.field_78808_h = (float)Math.PI - f * 0.35F * (float)Math.PI;
      this.lowerJaw.field_78808_h = (float)Math.PI + f * 0.35F * (float)Math.PI;
      this.lowerJaw.field_78796_g = (float)Math.PI;
      float f1 = (limbSwing + MathHelper.func_76126_a(limbSwing * 2.7F)) * 0.6F * 12.0F;
      this.upperJaw.field_78797_d = 24.0F - f1;
      this.lowerJaw.field_78797_d = this.upperJaw.field_78797_d;
      this.base.field_78797_d = this.upperJaw.field_78797_d;
      this.base.func_78785_a(scale);
      this.upperJaw.func_78785_a(scale);
      this.lowerJaw.func_78785_a(scale);
   }
}
