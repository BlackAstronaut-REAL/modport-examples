package xol.lostinfinity.block.tileentity.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Rotations;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.block.tileentity.TileEntityTeslaTower;
import xol.lostinfinity.util.math.LMath;

public class RenderTeslaTower extends TileEntitySpecialRenderer<TileEntityTeslaTower> {
   public static final ResourceLocation TEXTURE_LIGHTNING_BOLT_YELLOW = new ResourceLocation("lostinfinity:textures/particles/lightning_bolt.png");
   public static final ResourceLocation TEXTURE_LIGHTNING_BOLT_BRIGHT = new ResourceLocation("lostinfinity:textures/particles/lightning_bolt_bright.png");
   public static final ResourceLocation TEXTURE_LIGHTNING_BOLT_BLUE = new ResourceLocation("lostinfinity:textures/particles/lightning_bolt_blue.png");

   public void render(TileEntityTeslaTower te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      if (te.isActive()) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179112_b(770, 771);
         this.enableMaxLighting();
         if (te.getTickExisted() % (te.getRandom1() + 1) == 0) {
            if (te.getRandom1() <= 10) {
               GlStateManager.func_179084_k();
               return;
            }

            GlStateManager.func_179112_b(770, 1);
         }

         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         this.bindTextureForTE(te);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         GlStateManager.func_179094_E();
         GlStateManager.func_179137_b(x + (double)0.5F, y + (double)0.5F, z + (double)0.5F);

         for(BlockPos pos : te.getConnected()) {
            GlStateManager.func_179094_E();
            float offset = te.getTickExisted() % (te.getRandom1() + 1) == 0 ? te.getRandom3() - 0.5F : 0.0F;
            double targetX = (double)(pos.func_177958_n() - te.func_174877_v().func_177958_n());
            double targetY = (double)(pos.func_177956_o() - te.func_174877_v().func_177956_o());
            double targetZ = (double)(pos.func_177952_p() - te.func_174877_v().func_177952_p());
            Vec3d delta = new Vec3d(targetX, targetY, targetZ);
            Rotations rotations = LMath.toPitchYaw(delta);
            GlStateManager.func_179114_b(rotations.func_179416_c(), 0.0F, -1.0F, 0.0F);
            GlStateManager.func_179114_b(rotations.func_179415_b(), 1.0F, 0.0F, 0.0F);
            double length = LMath.fastLength(delta);

            for(int i = 0; (double)i < length - (double)1.0F; ++i) {
               bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
               bufferbuilder.func_181662_b(0.01, (double)-0.5F, (double)(offset + (float)i)).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(0.01, (double)-0.5F, (double)(offset + (float)i + 1.0F)).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(0.01, (double)0.5F, (double)(offset + (float)i + 1.0F)).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
               bufferbuilder.func_181662_b(0.01, (double)0.5F, (double)(offset + (float)i)).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
               tessellator.func_78381_a();
            }

            double fraction = length % (double)1.0F;
            double last = length - fraction;
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            bufferbuilder.func_181662_b(0.01, (double)-0.5F, (double)offset + last).func_187315_a(fraction, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b(0.01, (double)-0.5F, (double)offset + last + fraction).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b(0.01, (double)0.5F, (double)offset + last + fraction).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
            bufferbuilder.func_181662_b(0.01, (double)0.5F, (double)offset + last).func_187315_a(fraction, (double)1.0F).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
         }

         GlStateManager.func_179121_F();
         GlStateManager.func_179084_k();
      }
   }

   public boolean isGlobalRenderer(TileEntityTeslaTower te) {
      return true;
   }

   private void bindTextureForTE(TileEntityTeslaTower te) {
      int remainder = te.getTickExisted() % (te.getRandom2() + 1);
      switch (remainder) {
         case 0:
            this.func_147499_a(TEXTURE_LIGHTNING_BOLT_BRIGHT);
            break;
         case 1:
            this.func_147499_a(TEXTURE_LIGHTNING_BOLT_BLUE);
            break;
         default:
            this.func_147499_a(TEXTURE_LIGHTNING_BOLT_YELLOW);
      }

   }

   private void enableMaxLighting() {
      GlStateManager.func_179140_f();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }
}
