package xol.lostinfinity.projectile.render;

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
import xol.lostinfinity.mob.entity.misc.EntityNuclearExplosion;

public class RenderNuclearExplosion extends Render<EntityNuclearExplosion> {
   private static final ResourceLocation TEXTURE_RING = new ResourceLocation("lostinfinity:textures/particles/nuclear_ring.png");
   private static final ResourceLocation TEXTURE_CORE = new ResourceLocation("lostinfinity:textures/particles/bomber_explosion.png");

   public RenderNuclearExplosion(RenderManager renderManager) {
      super(renderManager);
   }

   public boolean shouldRender(EntityNuclearExplosion livingEntity, ICamera camera, double camX, double camY, double camZ) {
      return true;
   }

   public void doRender(EntityNuclearExplosion entity, double x, double y, double z, float entityYaw, float partialTicks) {
      int animationTick = entity.getAnimationTick();
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      GlStateManager.func_179129_p();
      GlStateManager.func_179141_d();
      GlStateManager.func_179140_f();
      GlStateManager.func_179147_l();
      GlStateManager.func_179092_a(516, 0.15F);
      GlStateManager.func_179112_b(770, 1);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(x, y, z);
      this.func_110776_a(TEXTURE_CORE);
      float coreSize = 0.0F;
      if (animationTick < 150) {
         coreSize = ((float)animationTick + 6.0F * partialTicks) / 30.0F;
      } else if (animationTick < 155) {
         coreSize = (float)MathHelper.func_151238_b((double)0.0F, 5.2, (double)(((float)(155 - animationTick) - partialTicks) / 5.0F));
      } else if (animationTick < 200) {
         coreSize = (float)MathHelper.func_151238_b((double)0.0F, (double)360.0F, (double)(((float)animationTick + partialTicks - 160.0F) / 40.0F));
         if (animationTick > 180) {
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, (float)(200 - animationTick) / 20.0F);
         }
      }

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

      this.func_110776_a(TEXTURE_RING);
      if (animationTick < 150) {
         int ringWidth = 10;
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
      GlStateManager.func_179118_c();
      GlStateManager.func_179145_e();
      GlStateManager.func_179089_o();
      GlStateManager.func_179084_k();
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityNuclearExplosion entity) {
      return null;
   }
}
