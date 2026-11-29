package xol.lostinfinity.block.tileentity.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.block.tileentity.TileEntityCthulhuSpawner;

public class RenderCthulhuSpawner extends TileEntitySpecialRenderer<TileEntityCthulhuSpawner> {
   private static final ResourceLocation TEXTURE = new ResourceLocation("lostinfinity:textures/particles/cthulhu/spawner_beam.png");

   public void render(TileEntityCthulhuSpawner te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      if (te.isBurning()) {
         GlStateManager.func_179094_E();
         GlStateManager.func_179129_p();
         GlStateManager.func_179147_l();
         GlStateManager.func_179112_b(770, 771);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.func_179137_b(x + (double)0.5F, y + (double)0.5F, z + (double)0.5F);
         this.enableMaxLighting();
         this.func_147499_a(TEXTURE);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();

         for(int i = 1; i <= 30; ++i) {
            switch (te.getFacing()) {
               case NORTH:
                  bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                  bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F, (double)(-(i - 1))).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F, (double)(-i)).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)0.0F, (double)0.5F, (double)(-i)).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)0.0F, (double)0.5F, (double)(-(i - 1))).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
                  tessellator.func_78381_a();
                  break;
               case EAST:
                  bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                  bufferbuilder.func_181662_b((double)(i - 1), (double)-0.5F, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)i, (double)-0.5F, (double)0.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)i, (double)0.5F, (double)0.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)(i - 1), (double)0.5F, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
                  tessellator.func_78381_a();
                  break;
               case SOUTH:
                  bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                  bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F, (double)(i - 1)).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F, (double)i).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)0.0F, (double)0.5F, (double)i).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)0.0F, (double)0.5F, (double)(i - 1)).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
                  tessellator.func_78381_a();
                  break;
               case WEST:
                  bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                  bufferbuilder.func_181662_b((double)(-(i - 1)), (double)-0.5F, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)(-i), (double)-0.5F, (double)0.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)(-i), (double)0.5F, (double)0.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b((double)(-(i - 1)), (double)0.5F, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
                  tessellator.func_78381_a();
            }
         }

         GlStateManager.func_179121_F();
         GlStateManager.func_179145_e();
         GlStateManager.func_179084_k();
         GlStateManager.func_179089_o();
      }
   }

   public boolean isGlobalRenderer(TileEntityCthulhuSpawner te) {
      return true;
   }

   private void enableMaxLighting() {
      GlStateManager.func_179140_f();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }
}
