package xol.lostinfinity.block.tileentity.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.block.tileentity.TileEntityKillerVine;

public class RenderKillerVine extends TileEntitySpecialRenderer<TileEntityKillerVine> {
   public static final ResourceLocation TEXTURE_VINE = new ResourceLocation("lostinfinity:textures/particles/killer_vine.png");

   public void render(TileEntityKillerVine te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      if (te.isKiller()) {
         GlStateManager.func_179084_k();
         GlStateManager.func_179141_d();
         GlStateManager.func_179129_p();
         this.enableMaxLighting();
         this.func_147499_a(TEXTURE_VINE);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         Vec3d playerPos = null;

         for(TileEntityKillerVine.VineNode node : te.getNodes()) {
            EntityLivingBase entity = node.getEntity();
            Vec3d pos = (new Vec3d(MathHelper.func_151238_b(entity.field_70169_q, entity.field_70165_t, (double)partialTicks), MathHelper.func_151238_b(entity.field_70167_r, entity.field_70163_u, (double)partialTicks), MathHelper.func_151238_b(entity.field_70166_s, entity.field_70161_v, (double)partialTicks))).func_72441_c((double)-0.5F, (double)(entity.field_70131_O / 2.0F) - (double)0.5F, (double)-0.5F);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            Vec3d tePos = new Vec3d((double)te.func_174877_v().func_177958_n(), (double)te.func_174877_v().func_177956_o(), (double)te.func_174877_v().func_177952_p());
            double dist = pos.func_72438_d(tePos);
            Vec3d dir = pos.func_178788_d(tePos);
            dir = dir.func_72432_b();
            float segmentHeight = 0.5F;
            float segmentLength = 1.0F;

            for(int i = 0; i < (int)Math.floor(dist * Math.min((double)node.getGrowth() / (double)20.0F, (double)1.0F) / (double)segmentLength); ++i) {
               double xPos = x + (double)0.5F + dir.field_72450_a * (double)i * (double)segmentLength;
               double yPos = y + dir.field_72448_b * (double)i * (double)segmentLength + (double)0.5F;
               double zPos = z + (double)0.5F + dir.field_72449_c * (double)i * (double)segmentLength;
               bufferbuilder.func_181662_b(xPos, yPos + (double)segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
               bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentHeight + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
            }

            tessellator.func_78381_a();
         }

         GlStateManager.func_179147_l();
         GlStateManager.func_179118_c();
         GlStateManager.func_179089_o();
      }
   }

   public boolean isGlobalRenderer(TileEntityKillerVine te) {
      return true;
   }

   private void enableMaxLighting() {
      GlStateManager.func_179140_f();
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }
}
