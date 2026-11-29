package xol.lostinfinity.mob.render.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhuBlackHole;

public class RenderCthulhuBlackHole extends Render<EntityCthulhuBlackHole> {
   public static final ResourceLocation TEXTURE = new ResourceLocation("lostinfinity:textures/particles/blackhole_portal.png");
   private static final ResourceLocation TEXTURE_RING = new ResourceLocation("lostinfinity:textures/particles/blackhole_ring.png");

   public RenderCthulhuBlackHole(RenderManager renderManager) {
      super(renderManager);
   }

   public boolean shouldRender(EntityCthulhuBlackHole livingEntity, ICamera camera, double camX, double camY, double camZ) {
      return true;
   }

   public void doRender(EntityCthulhuBlackHole entity, double x, double y, double z, float entityYaw, float partialTicks) {
      int animationTick = entity.getAnimationTick();
      this.func_110776_a(TEXTURE);
      GlStateManager.func_179129_p();
      GlStateManager.func_179140_f();
      float growth = (float)MathHelper.func_151238_b((double)entity.getLastGrowth(), (double)entity.getGrowth(), (double)partialTicks);
      float rotation = (float)MathHelper.func_151238_b((double)entity.getLastRotation(), (double)entity.getRotation(), (double)partialTicks);
      float alpha = 1.0F;
      if (entity.field_70173_aa >= 175) {
         alpha -= (float)(entity.field_70173_aa - 175) * 0.04F;
      }

      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      GlStateManager.func_179147_l();
      GlStateManager.func_179092_a(516, 0.2F);
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(x, y, z);
      GlStateManager.func_179094_E();
      GlStateManager.func_179114_b(rotation * 57.29578F, 0.0F, -1.0F, 0.0F);
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      bufferbuilder.func_181662_b((double)(-0.5F * growth), (double)0.0F, (double)(0.5F * growth)).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(-0.5F * growth), (double)0.0F, (double)(-0.5F * growth)).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(0.5F * growth), (double)0.0F, (double)(-0.5F * growth)).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(0.5F * growth), (double)0.0F, (double)(0.5F * growth)).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179121_F();
      this.func_110776_a(TEXTURE_RING);
      if (animationTick < 150) {
         int ringWidth = 4;
         int ringCount = 6;
         int frequency = 5;
         float ratio = ((float)animationTick + partialTicks) % (float)frequency / (float)frequency;
         float ringSize = (float)MathHelper.func_151238_b((double)ringWidth, (double)0.0F, (double)ratio);
         int rings = Math.min(ringCount - (animationTick - 120) / frequency, ringCount);
         int startRing = Math.max(ringCount - 1 - animationTick / frequency, 0);

         for(int i = startRing; i < rings; ++i) {
            GlStateManager.func_179094_E();
            GlStateManager.func_187444_a(entity.getRotation(i));
            if (i >= ringCount - 2) {
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, (ratio + (float)ringCount - (float)i - 1.0F) * 0.5F);
            }

            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            bufferbuilder.func_181662_b((double)(-(ringSize + (float)(i * ringWidth))), (double)0.5F, (double)(ringSize + (float)(i * ringWidth))).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(-(ringSize + (float)(i * ringWidth))), (double)0.5F, (double)(-(ringSize + (float)(i * ringWidth)))).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(ringSize + (float)(i * ringWidth)), (double)0.5F, (double)(-(ringSize + (float)(i * ringWidth)))).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(ringSize + (float)(i * ringWidth)), (double)0.5F, (double)(ringSize + (float)(i * ringWidth))).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
         }
      }

      GlStateManager.func_179121_F();
      GlStateManager.func_179145_e();
      GlStateManager.func_179089_o();
      GlStateManager.func_179084_k();
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityCthulhuBlackHole entity) {
      return null;
   }
}
