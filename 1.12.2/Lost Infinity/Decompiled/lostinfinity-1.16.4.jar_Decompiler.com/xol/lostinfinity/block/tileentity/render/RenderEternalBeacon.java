package xol.lostinfinity.block.tileentity.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.block.tileentity.TileEntityEternalBeacon;
import xol.lostinfinity.util.math.LMath;

public class RenderEternalBeacon extends TileEntitySpecialRenderer<TileEntityEternalBeacon> {
   private static final ResourceLocation TEXTURE = new ResourceLocation("lostinfinity:textures/particles/eternal_beacon_beam.png");

   public void render(TileEntityEternalBeacon te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      if (te.getTickRemaining() > 0) {
         GlStateManager.func_179129_p();
         GlStateManager.func_179147_l();
         GlStateManager.func_179112_b(770, 1);
         this.enableMaxLighting();
         this.func_147499_a(TEXTURE);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         GlStateManager.func_179094_E();
         GlStateManager.func_179137_b(x + (double)0.5F, y, z + (double)0.5F);
         float seg = 24.0F;
         float offset = ((float)(te.getActiveTick() - 1) + partialTicks) * 0.25F * ((float)Math.PI / 180F);
         float delta = 360.0F / seg * ((float)Math.PI / 180F);
         float radius = (float)te.getRadius();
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

         GlStateManager.func_179121_F();
         GlStateManager.func_179089_o();
         GlStateManager.func_179084_k();
      }
   }

   public boolean isGlobalRenderer(TileEntityEternalBeacon te) {
      return true;
   }

   private void enableMaxLighting() {
      GlStateManager.func_179140_f();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }
}
