package xol.lostinfinity.projectile.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class RenderCthulhuBeam extends Render<EntityCthulhuBeam> {
   private static final ResourceLocation TEXTURE_BEAM = new ResourceLocation("lostinfinity", "textures/projectiles/cthulhu/beam.png");
   private static final ResourceLocation TEXTURE_PORTAL = new ResourceLocation("lostinfinity", "textures/projectiles/cthulhu/portal.png");

   public RenderCthulhuBeam(RenderManager renderManager) {
      super(renderManager);
   }

   public void doRender(EntityCthulhuBeam entity, double x, double y, double z, float yaw, float partialTicks) {
      GlStateManager.func_179129_p();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      this.enableMaxLighting();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(x, y, z);
      GlStateManager.func_179114_b(entity.yaw, 0.0F, -1.0F, 0.0F);
      GlStateManager.func_179114_b(entity.pitch, 1.0F, 0.0F, 0.0F);
      if (entity.field_70173_aa >= 15 && entity.field_70173_aa < 30) {
         float size = 1.0F - ((float)entity.field_70173_aa + partialTicks - 15.0F) / 15.0F;
         this.func_110776_a(TEXTURE_BEAM);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F * (double)size, (double)128.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)0.5F * (double)size, (double)128.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)0.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)-0.5F * (double)size, (double)0.0F, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)-0.5F * (double)size, (double)0.0F, (double)128.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.5F * (double)size, (double)0.0F, (double)128.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.5F * (double)size, (double)0.0F, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
      }

      GlStateManager.func_179114_b(((float)entity.field_70173_aa + partialTicks) * 3.0F, 0.0F, 0.0F, 1.0F);
      this.func_110776_a(TEXTURE_PORTAL);
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      float size;
      if (entity.field_70173_aa < 15) {
         size = ((float)entity.field_70173_aa + partialTicks) / 15.0F;
      } else if (entity.field_70173_aa >= 30) {
         size = 1.0F - ((float)entity.field_70173_aa + partialTicks - 30.0F) / 15.0F;
      } else {
         size = 1.0F;
      }

      bufferbuilder.func_181662_b((double)1.5F * (double)size, (double)-1.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)-1.5F * (double)size, (double)-1.5F * (double)size, (double)0.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)-1.5F * (double)size, (double)1.5F * (double)size, (double)0.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)1.5F * (double)size, (double)1.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179121_F();
      GlStateManager.func_179089_o();
      GlStateManager.func_179084_k();
      GlStateManager.func_179145_e();
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityCthulhuBeam entity) {
      return TEXTURE_BEAM;
   }

   private void enableMaxLighting() {
      GlStateManager.func_179140_f();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }
}
