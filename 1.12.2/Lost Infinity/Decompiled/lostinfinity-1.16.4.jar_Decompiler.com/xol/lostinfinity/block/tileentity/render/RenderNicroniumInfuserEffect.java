package xol.lostinfinity.block.tileentity.render;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.block.crafting.BlockNicroniumInfuser;
import xol.lostinfinity.block.tileentity.TileEntityNicroniumInfuser;
import xol.lostinfinity.init.BlockInit;

public class RenderNicroniumInfuserEffect extends TileEntitySpecialRenderer<TileEntityNicroniumInfuser> {
   public static final ResourceLocation TEXTURE_NICRONIUM_RING = new ResourceLocation("lostinfinity:textures/particles/nicronium_ring.png");

   public void render(TileEntityNicroniumInfuser te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      IBlockState state = te.func_145831_w().func_180495_p(te.func_174877_v());
      Block block = state.func_177230_c();
      if (!block.equals(BlockInit.nicroniumInfuser) || state == ((BlockNicroniumInfuser)BlockInit.nicroniumInfuser).func_176203_a(1)) {
         double targetHeight = (double)1.0F;
         this.func_147499_a(TEXTURE_NICRONIUM_RING);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         GlStateManager.func_179129_p();
         GlStateManager.func_179141_d();
         float growth = 0.5F;
         GlStateManager.func_179147_l();
         GlStateManager.func_179092_a(516, 0.3F);
         float a = 1.0F;
         growth = 0.1F + (float)(te.func_145831_w().func_82737_E() % 40L) * 0.3F;
         a = 1.0F - (float)(te.func_145831_w().func_82737_E() % 40L) * 0.022224F;
         if (a <= 0.0F) {
            a = 0.0F;
         }

         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, a);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         double xPos = x + (double)0.5F;
         double yPos = y + (double)0.1F;
         double zPos = z + (double)0.5F;
         bufferbuilder.func_181662_b((double)(-0.5F * growth) + xPos, targetHeight + yPos, (double)(0.5F * growth) + zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(-0.5F * growth) + xPos, targetHeight + yPos, (double)(-0.5F * growth) + zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(0.5F * growth) + xPos, targetHeight + yPos, (double)(-0.5F * growth) + zPos).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(0.5F * growth) + xPos, targetHeight + yPos, (double)(0.5F * growth) + zPos).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
         GlStateManager.func_179089_o();
         GlStateManager.func_179084_k();
      }
   }
}
