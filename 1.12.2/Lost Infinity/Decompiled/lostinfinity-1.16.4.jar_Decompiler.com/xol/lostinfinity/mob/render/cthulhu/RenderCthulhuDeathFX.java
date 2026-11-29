package xol.lostinfinity.mob.render.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhuDeathFX;

public class RenderCthulhuDeathFX extends Render<EntityCthulhuDeathFX> {
   private static final ResourceLocation TEXTURE_CORE = new ResourceLocation("lostinfinity", "textures/particles/cthulhu/death_explosion.png");

   public RenderCthulhuDeathFX(RenderManager renderManager) {
      super(renderManager);
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityCthulhuDeathFX entity) {
      return null;
   }

   public void doRender(EntityCthulhuDeathFX entity, double x, double y, double z, float entityYaw, float partialTicks) {
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      GlStateManager.func_179129_p();
      GlStateManager.func_179141_d();
      GlStateManager.func_179140_f();
      GlStateManager.func_179147_l();
      GlStateManager.func_179092_a(516, 0.15F);
      GlStateManager.func_179112_b(770, 1);
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(x, y, z);
      this.func_110776_a(TEXTURE_CORE);
      float coreSize = Math.min(((float)entity.field_70173_aa + partialTicks) / 40.0F, 1.0F) * 360.0F;
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, entity.field_70173_aa < 320 ? 1.0F : 1.0F - ((float)entity.field_70173_aa + partialTicks - 320.0F) / 20.0F);
      if (coreSize > 0.0F) {
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         bufferbuilder.func_181662_b((double)(-coreSize), (double)0.0F, (double)coreSize).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(-coreSize), (double)0.0F, (double)(-coreSize)).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)coreSize, (double)0.0F, (double)(-coreSize)).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)coreSize, (double)0.0F, (double)coreSize).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(-coreSize), (double)coreSize, (double)0.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(-coreSize), (double)(-coreSize), (double)0.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)coreSize, (double)(-coreSize), (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)coreSize, (double)coreSize, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)(-coreSize), (double)coreSize).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)(-coreSize), (double)(-coreSize)).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)coreSize, (double)(-coreSize)).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)coreSize, (double)coreSize).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
      }

      GlStateManager.func_179121_F();
      GlStateManager.func_179118_c();
      GlStateManager.func_179145_e();
      GlStateManager.func_179089_o();
      GlStateManager.func_179084_k();
   }
}
