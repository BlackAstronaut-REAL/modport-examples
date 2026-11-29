package xol.lostinfinity.projectile.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import org.lwjgl.opengl.GL11;
import xol.lostinfinity.projectile.entity.EntityWandAttack;

public class RenderWandAttack<T extends Entity> extends Render<T> {
   public static final ResourceLocation TEXTURE_BEACON_BEAM = new ResourceLocation("textures/entity/beacon_beam.png");

   public RenderWandAttack(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76986_a(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      EntityWandAttack attackEntity = (EntityWandAttack)entity;
      BlockPos aimBlockReal = attackEntity.getAimBlock();
      BlockPos playerPos = attackEntity.getPlayerPos();
      Vec2f pitchYaw = attackEntity.func_189653_aC();
      new BlockPos(aimBlockReal.func_177958_n() - playerPos.func_177958_n(), aimBlockReal.func_177956_o() - playerPos.func_177956_o(), aimBlockReal.func_177952_p() - playerPos.func_177952_p());
      double dist = aimBlockReal.func_185332_f(playerPos.func_177958_n(), playerPos.func_177956_o(), playerPos.func_177952_p());
      GL11.glRotatef(pitchYaw.field_189982_i, 0.0F, -1.0F, 0.0F);
      GL11.glRotatef(pitchYaw.field_189983_j, 1.0F, 0.0F, 0.0F);
      float[] colours = new float[]{1.0F, 0.9F, 0.2F};
      this.func_110776_a(TEXTURE_BEACON_BEAM);
      entity.func_70080_a((double)playerPos.func_177958_n(), (double)playerPos.func_177956_o(), (double)playerPos.func_177952_p(), 0.0F, 0.0F);
      renderBeamSegment(x, y + (double)1.0F, z, (double)partialTicks, (double)1.0F, (double)10000.0F, 0, (double)((int)dist), colours, 0.1, 0.2);
   }

   public static void renderBeamSegment(double x, double y, double z, double partialTicks, double textureScale, double totalWorldTime, int yOffset, double height, float[] colors, double beamRadius, double glowRadius) {
      int i = (int)((double)yOffset + height);
      GlStateManager.func_187421_b(3553, 10242, 10497);
      GlStateManager.func_187421_b(3553, 10243, 10497);
      GlStateManager.func_179140_f();
      GlStateManager.func_179129_p();
      GlStateManager.func_179084_k();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ONE, DestFactor.ZERO);
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      double d0 = totalWorldTime + partialTicks;
      double d1 = height < (double)0.0F ? d0 : -d0;
      double d2 = MathHelper.func_181162_h(d1 * 0.2 - (double)MathHelper.func_76128_c(d1 * 0.1));
      float f = colors[0];
      float f1 = colors[1];
      float f2 = colors[2];
      double d3 = d0 * 0.025 * (double)-1.5F;
      double d4 = (double)0.5F + Math.cos(d3 + 2.356194490192345) * beamRadius;
      double d5 = (double)0.5F + Math.sin(d3 + 2.356194490192345) * beamRadius;
      double d6 = (double)0.5F + Math.cos(d3 + (Math.PI / 4D)) * beamRadius;
      double d7 = (double)0.5F + Math.sin(d3 + (Math.PI / 4D)) * beamRadius;
      double d8 = (double)0.5F + Math.cos(d3 + 3.9269908169872414) * beamRadius;
      double d9 = (double)0.5F + Math.sin(d3 + 3.9269908169872414) * beamRadius;
      double d10 = (double)0.5F + Math.cos(d3 + 5.497787143782138) * beamRadius;
      double d11 = (double)0.5F + Math.sin(d3 + 5.497787143782138) * beamRadius;
      double d12 = (double)0.0F;
      double d13 = (double)1.0F;
      double d14 = (double)-1.0F + d2;
      double d15 = height * textureScale * ((double)0.5F / beamRadius) + d14;
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
      bufferbuilder.func_181662_b(x + d4, y + (double)i, z + d5).func_187315_a((double)1.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d4, y + (double)yOffset, z + d5).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d6, y + (double)yOffset, z + d7).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d6, y + (double)i, z + d7).func_187315_a((double)0.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d10, y + (double)i, z + d11).func_187315_a((double)1.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d10, y + (double)yOffset, z + d11).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d8, y + (double)yOffset, z + d9).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d8, y + (double)i, z + d9).func_187315_a((double)0.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d6, y + (double)i, z + d7).func_187315_a((double)1.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d6, y + (double)yOffset, z + d7).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d10, y + (double)yOffset, z + d11).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d10, y + (double)i, z + d11).func_187315_a((double)0.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d8, y + (double)i, z + d9).func_187315_a((double)1.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d8, y + (double)yOffset, z + d9).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d4, y + (double)yOffset, z + d5).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      bufferbuilder.func_181662_b(x + d4, y + (double)i, z + d5).func_187315_a((double)0.0F, d15).func_181666_a(f, f1, f2, 1.0F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179147_l();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179132_a(false);
      d3 = (double)0.5F - glowRadius;
      d4 = (double)0.5F - glowRadius;
      d5 = (double)0.5F + glowRadius;
      d6 = (double)0.5F - glowRadius;
      d7 = (double)0.5F - glowRadius;
      d8 = (double)0.5F + glowRadius;
      d9 = (double)0.5F + glowRadius;
      d10 = (double)0.5F + glowRadius;
      d11 = (double)0.0F;
      d12 = (double)1.0F;
      d13 = (double)-1.0F + d2;
      d14 = height * textureScale + d13;
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
      bufferbuilder.func_181662_b(x + d3, y + (double)i, z + d4).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d3, y + (double)yOffset, z + d4).func_187315_a((double)1.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d5, y + (double)yOffset, z + d6).func_187315_a((double)0.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d5, y + (double)i, z + d6).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d9, y + (double)i, z + d10).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d9, y + (double)yOffset, z + d10).func_187315_a((double)1.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d7, y + (double)yOffset, z + d8).func_187315_a((double)0.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d7, y + (double)i, z + d8).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d5, y + (double)i, z + d6).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d5, y + (double)yOffset, z + d6).func_187315_a((double)1.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d9, y + (double)yOffset, z + d10).func_187315_a((double)0.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d9, y + (double)i, z + d10).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d7, y + (double)i, z + d8).func_187315_a((double)1.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d7, y + (double)yOffset, z + d8).func_187315_a((double)1.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d3, y + (double)yOffset, z + d4).func_187315_a((double)0.0F, d13).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      bufferbuilder.func_181662_b(x + d3, y + (double)i, z + d4).func_187315_a((double)0.0F, d14).func_181666_a(f, f1, f2, 0.125F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179145_e();
      GlStateManager.func_179098_w();
      GlStateManager.func_179132_a(true);
   }

   protected ResourceLocation func_110775_a(T entity) {
      return null;
   }
}
