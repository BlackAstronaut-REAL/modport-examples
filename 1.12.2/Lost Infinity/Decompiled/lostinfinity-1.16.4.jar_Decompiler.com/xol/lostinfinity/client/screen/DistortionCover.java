package xol.lostinfinity.client.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xol.lostinfinity.init.PotionInit;

public class DistortionCover {
   Minecraft mc = Minecraft.func_71410_x();
   private float distortionAlpha = 0.0F;

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post event) {
      if (event.getType() == ElementType.HELMET) {
         this.onTickRender();
      }

   }

   private void onTickRender() {
      if (this.mc.field_71462_r == null) {
         if (this.mc.field_71439_g.func_70644_a(PotionInit.DISTORTION)) {
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            int level = this.mc.field_71439_g.func_70660_b(PotionInit.DISTORTION).func_76458_c();
            this.mc.func_110434_K().func_110577_a(this.getResourceFromLevel(level));
            ScaledResolution res = new ScaledResolution(this.mc);
            Tessellator tess = Tessellator.func_178181_a();
            BufferBuilder buff = tess.func_178180_c();
            int ticksExisted = this.mc.field_71439_g.field_70173_aa;
            int remainingDuration = this.mc.field_71439_g.func_70660_b(PotionInit.DISTORTION).func_76459_b();
            if ((float)remainingDuration * 0.05F <= this.distortionAlpha) {
               this.distortionAlpha -= 0.05F;
            } else if (this.distortionAlpha < 0.95F) {
               this.distortionAlpha += 0.05F;
            }

            GlStateManager.func_179123_a();
            GlStateManager.func_179131_c(1.0F, 0.75F + 0.25F * MathHelper.func_76126_a((float)ticksExisted * 0.1F), 1.0F, this.distortionAlpha);
            buff.func_181668_a(7, DefaultVertexFormats.field_181710_j);
            buff.func_181662_b((double)0.0F, res.func_78324_d(), (double)-90.0F).func_187315_a((double)0.0F, (double)1.0F).func_181663_c(0.0F, 1.0F, 0.0F).func_181675_d();
            buff.func_181662_b(res.func_78327_c(), res.func_78324_d(), (double)-90.0F).func_187315_a((double)1.0F, (double)1.0F).func_181663_c(0.0F, 1.0F, 0.0F).func_181675_d();
            buff.func_181662_b(res.func_78327_c(), (double)0.0F, (double)-90.0F).func_187315_a((double)1.0F, (double)0.0F).func_181663_c(0.0F, 1.0F, 0.0F).func_181675_d();
            buff.func_181662_b((double)0.0F, (double)0.0F, (double)-90.0F).func_187315_a((double)0.0F, (double)0.0F).func_181663_c(0.0F, 1.0F, 0.0F).func_181675_d();
            tess.func_78381_a();
            GlStateManager.func_179084_k();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179099_b();
         } else {
            this.distortionAlpha = 0.0F;
         }
      }

   }

   private ResourceLocation getResourceFromLevel(int i) {
      return i == 0 ? new ResourceLocation("lostinfinity", "textures/gui/distortion/distortion_0.png") : new ResourceLocation("lostinfinity", "textures/gui/distortion/distortion_1.png");
   }
}
