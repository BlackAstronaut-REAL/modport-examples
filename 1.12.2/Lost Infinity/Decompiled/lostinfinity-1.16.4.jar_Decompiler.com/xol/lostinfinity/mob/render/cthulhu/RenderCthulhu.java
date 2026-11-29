package xol.lostinfinity.mob.render.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhu;
import xol.lostinfinity.mob.model.cthulhu.ModelCthulhu;
import xol.lostinfinity.util.math.LMath;

public class RenderCthulhu extends RenderLiving<EntityCthulhu> {
   private static final ResourceLocation TEXTURE = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/cthulhu.png");
   private static final ResourceLocation PORTAL = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/cthulhu_portal.png");
   private static final ResourceLocation BARRIER_1 = new ResourceLocation("lostinfinity", "textures/particles/cthulhu/barrier_1.png");
   private static final ResourceLocation BARRIER_2 = new ResourceLocation("lostinfinity", "textures/particles/cthulhu/barrier_2.png");

   public RenderCthulhu(RenderManager rendermanagerIn) {
      super(rendermanagerIn, new ModelCthulhu(), 0.0F);
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityCthulhu entity) {
      return TEXTURE;
   }

   public void doRender(EntityCthulhu entity, double x, double y, double z, float entityYaw, float partialTicks) {
      super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
      GlStateManager.func_179129_p();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      this.enableMaxLighting();
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(x, y, z);
      GlStateManager.func_179094_E();
      GlStateManager.func_179114_b(((float)entity.field_70173_aa + partialTicks) * 3.0F, 0.0F, 1.0F, 0.0F);
      this.func_110776_a(PORTAL);
      float ratio = entity.isActivated() ? 1.0F : ((float)entity.field_70173_aa + partialTicks) / 280.0F;
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      float portalRadius = 30.0F;
      bufferbuilder.func_181662_b((double)(portalRadius * ratio), 0.1, (double)(-portalRadius * ratio)).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(-portalRadius * ratio), 0.1, (double)(-portalRadius * ratio)).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(-portalRadius * ratio), 0.1, (double)(portalRadius * ratio)).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(portalRadius * ratio), 0.1, (double)(portalRadius * ratio)).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179121_F();
      if (entity.isBarrierActive()) {
         GlStateManager.func_179112_b(770, 1);
         this.func_110776_a(entity.getPhase() == 2 ? BARRIER_1 : BARRIER_2);
         float seg = 24.0F;
         float offset = ((float)entity.field_70173_aa + partialTicks) * 0.25F * ((float)Math.PI / 180F);
         float delta = 360.0F / seg * ((float)Math.PI / 180F);
         float radius = 48.0F;
         double height = (double)-1.0F;

         for(int i = 0; (float)i < seg; ++i) {
            double x1 = (double)(MathHelper.func_76126_a(offset + (float)i * delta) * radius);
            double z1 = (double)(MathHelper.func_76134_b(offset + (float)i * delta) * radius);
            double x2 = (double)(MathHelper.func_76126_a(offset + (float)(i + 1) * delta) * radius);
            double z2 = (double)(MathHelper.func_76134_b(offset + (float)(i + 1) * delta) * radius);
            if (height < (double)0.0F) {
               height = LMath.fastLength(x2 - x1, (double)0.0F, z2 - z1);
            }

            for(float j = -16.0F; j < 256.0F; j = (float)((double)j + height)) {
               float r = MathHelper.func_76131_a((256.0F - j) / 256.0F, 0.0F, 1.0F);
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, r);
               bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
               bufferbuilder.func_181662_b(x2, (double)j, z2).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(x1, (double)j, z1).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(x1, (double)j + height, z1).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
               bufferbuilder.func_181662_b(x2, (double)j + height, z2).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
               tessellator.func_78381_a();
            }
         }
      }

      GlStateManager.func_179121_F();
      GlStateManager.func_179089_o();
      GlStateManager.func_179084_k();
      GlStateManager.func_179145_e();
   }

   protected void preRenderCallback(EntityCthulhu entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(4.0F, 4.0F, 4.0F);
   }

   private void enableMaxLighting() {
      GlStateManager.func_179140_f();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }
}
