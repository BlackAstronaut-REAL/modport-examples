package xol.lostinfinity.projectile.render;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.projectile.entity.EntityBaseThrowable;

public class RenderAlternatingArrow<T extends EntityBaseThrowable> extends Render<T> {
   private final ResourceLocation texture;
   private final ResourceLocation texture2;
   private int switch_timer = 5;

   public RenderAlternatingArrow(RenderManager renderManager, ResourceLocation location, ResourceLocation loc2) {
      super(renderManager);
      this.texture = location;
      this.texture2 = loc2;
   }

   public RenderAlternatingArrow(RenderManager renderManager, ResourceLocation location, ResourceLocation loc2, int timer) {
      super(renderManager);
      this.texture = location;
      this.texture2 = loc2;
      this.switch_timer = timer;
   }

   public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      this.func_180548_c(entity);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179094_E();
      GlStateManager.func_179140_f();
      GlStateManager.func_179109_b((float)x, (float)y, (float)z);
      GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks - 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 0.0F, 0.0F, 1.0F);
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      int i = 0;
      float f = 0.0F;
      float f1 = 0.5F;
      float f2 = 0.0F;
      float f3 = 0.15625F;
      float f4 = 0.0F;
      float f5 = 0.15625F;
      float f6 = 0.15625F;
      float f7 = 0.3125F;
      float f8 = 0.05625F;
      GlStateManager.func_179091_B();
      float f9 = 0.0F;
      if (f9 > 0.0F) {
         float f10 = -MathHelper.func_76126_a(f9 * 3.0F) * f9;
         GlStateManager.func_179114_b(f10, 0.0F, 0.0F, 1.0F);
      }

      GlStateManager.func_179114_b(45.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179152_a(0.05625F, 0.05625F, 0.05625F);
      GlStateManager.func_179109_b(-4.0F, 0.0F, 0.0F);
      if (this.field_188301_f) {
         GlStateManager.func_179142_g();
         GlStateManager.func_187431_e(this.func_188298_c(entity));
      }

      GlStateManager.func_187432_a(0.05625F, 0.0F, 0.0F);
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      bufferbuilder.func_181662_b((double)-7.0F, (double)-2.0F, (double)-2.0F).func_187315_a((double)0.0F, (double)0.15625F).func_181675_d();
      bufferbuilder.func_181662_b((double)-7.0F, (double)-2.0F, (double)2.0F).func_187315_a((double)0.15625F, (double)0.15625F).func_181675_d();
      bufferbuilder.func_181662_b((double)-7.0F, (double)2.0F, (double)2.0F).func_187315_a((double)0.15625F, (double)0.3125F).func_181675_d();
      bufferbuilder.func_181662_b((double)-7.0F, (double)2.0F, (double)-2.0F).func_187315_a((double)0.0F, (double)0.3125F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_187432_a(-0.05625F, 0.0F, 0.0F);
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      bufferbuilder.func_181662_b((double)-7.0F, (double)2.0F, (double)-2.0F).func_187315_a((double)0.0F, (double)0.15625F).func_181675_d();
      bufferbuilder.func_181662_b((double)-7.0F, (double)2.0F, (double)2.0F).func_187315_a((double)0.15625F, (double)0.15625F).func_181675_d();
      bufferbuilder.func_181662_b((double)-7.0F, (double)-2.0F, (double)2.0F).func_187315_a((double)0.15625F, (double)0.3125F).func_181675_d();
      bufferbuilder.func_181662_b((double)-7.0F, (double)-2.0F, (double)-2.0F).func_187315_a((double)0.0F, (double)0.3125F).func_181675_d();
      tessellator.func_78381_a();

      for(int j = 0; j < 4; ++j) {
         GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.func_187432_a(0.0F, 0.0F, 0.05625F);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         bufferbuilder.func_181662_b((double)-8.0F, (double)-2.0F, (double)0.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)8.0F, (double)-2.0F, (double)0.0F).func_187315_a((double)0.5F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)8.0F, (double)2.0F, (double)0.0F).func_187315_a((double)0.5F, (double)0.15625F).func_181675_d();
         bufferbuilder.func_181662_b((double)-8.0F, (double)2.0F, (double)0.0F).func_187315_a((double)0.0F, (double)0.15625F).func_181675_d();
         tessellator.func_78381_a();
      }

      if (this.field_188301_f) {
         GlStateManager.func_187417_n();
         GlStateManager.func_179119_h();
      }

      GlStateManager.func_179101_C();
      GlStateManager.func_179145_e();
      GlStateManager.func_179121_F();
      super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
   }

   @Nullable
   protected ResourceLocation getEntityTexture(T entity) {
      return entity.field_70173_aa % this.switch_timer * 2 < this.switch_timer ? this.texture : this.texture2;
   }
}
