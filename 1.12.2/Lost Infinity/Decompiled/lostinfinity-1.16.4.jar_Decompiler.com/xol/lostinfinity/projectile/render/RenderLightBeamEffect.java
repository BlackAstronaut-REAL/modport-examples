package xol.lostinfinity.projectile.render;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import xol.lostinfinity.block.tileentity.TileEntityLightEmitter;
import xol.lostinfinity.init.BlockInit;

public class RenderLightBeamEffect extends TileEntitySpecialRenderer<TileEntityLightEmitter> {
   public static final ResourceLocation TEXTURE_LIGHT_BEAM = new ResourceLocation("lostinfinity:textures/particles/light_beam.png");

   public void render(TileEntityLightEmitter te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      float a = 1.0F;
      Minecraft.func_71410_x().func_110434_K().func_110577_a(TEXTURE_LIGHT_BEAM);
      Vec3d playerPos = null;
      if (Minecraft.func_71410_x().field_71439_g != null) {
         playerPos = Minecraft.func_71410_x().field_71439_g.func_174791_d();
      }

      Vec3d offset = new Vec3d((double)0.5F, 0.3, (double)0.5F);
      Vec3d target = te.getStartPos();
      Vec3d target2 = te.getStopPos();
      ArrayList<Vec3d> reflectors = te.getReflectors();
      if (target != null && target2 != null && playerPos != null && reflectors.size() < 2) {
         Vec3d targetVec = (new Vec3d(target.field_72450_a, target.field_72448_b, target.field_72449_c)).func_178787_e(offset);
         Vec3d target2Vec = (new Vec3d(target2.field_72450_a, target2.field_72448_b, target2.field_72449_c)).func_178787_e(offset);
         Vec3d dir = target2Vec.func_178788_d(targetVec);
         dir = dir.func_72432_b();
         double dist = Math.sqrt(Math.pow(targetVec.field_72450_a - target2Vec.field_72450_a, (double)2.0F) + Math.pow(targetVec.field_72448_b - target2Vec.field_72448_b, (double)2.0F) + Math.pow(targetVec.field_72449_c - target2Vec.field_72449_c, (double)2.0F));
         this.func_147499_a(TEXTURE_LIGHT_BEAM);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         double segmentLength = 0.4;
         double segmentHeight = 0.4;
         GlStateManager.func_179140_f();
         int bright = 240;
         int brightX = bright % 65536;
         int brightY = bright / 65536;
         OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)brightX, (float)brightY);
         GL11.glEnable(3008);
         GlStateManager.func_179141_d();
         GlStateManager.func_179129_p();
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);

         for(int i = 0; i < (int)Math.floor(dist / segmentLength); ++i) {
            double xPos = targetVec.field_72450_a - playerPos.field_72450_a + dir.field_72450_a * (double)i * segmentLength;
            double yPos = targetVec.field_72448_b - playerPos.field_72448_b + dir.field_72448_b * (double)i * segmentLength;
            double zPos = targetVec.field_72449_c - playerPos.field_72449_c + dir.field_72449_c * (double)i * segmentLength;
            bufferbuilder.func_181662_b(xPos, yPos + segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
            bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
            bufferbuilder.func_181662_b(xPos + segmentLength * dir.field_72450_a, yPos + segmentLength * dir.field_72448_b, zPos + segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
            bufferbuilder.func_181662_b(xPos + segmentLength * dir.field_72450_a, yPos + segmentHeight + segmentLength * dir.field_72448_b, zPos + segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
         }

         tessellator.func_78381_a();
         GlStateManager.func_179145_e();
         GlStateManager.func_179118_c();
         GlStateManager.func_179089_o();
      } else {
         for(int k = 0; k < reflectors.size() - 1; ++k) {
            offset = new Vec3d((double)0.5F, 0.3, (double)0.5F);
            target = (Vec3d)reflectors.get(k);
            target2 = (Vec3d)reflectors.get(k + 1);
            if (target != null && target2 != null && playerPos != null) {
               Vec3d targetVec = (new Vec3d(target.field_72450_a, target.field_72448_b, target.field_72449_c)).func_178787_e(offset);
               Vec3d target2Vec = (new Vec3d(target2.field_72450_a, target2.field_72448_b, target2.field_72449_c)).func_178787_e(offset);
               Vec3d dir = target2Vec.func_178788_d(targetVec);
               dir = dir.func_72432_b();
               if (Math.abs(dir.field_72450_a) > (double)0.0F && Math.abs(dir.field_72449_c) > (double)0.0F) {
                  return;
               }

               double dist = Math.sqrt(Math.pow(targetVec.field_72450_a - target2Vec.field_72450_a, (double)2.0F) + Math.pow(targetVec.field_72448_b - target2Vec.field_72448_b, (double)2.0F) + Math.pow(targetVec.field_72449_c - target2Vec.field_72449_c, (double)2.0F));
               this.func_147499_a(TEXTURE_LIGHT_BEAM);
               Tessellator tessellator = Tessellator.func_178181_a();
               BufferBuilder bufferbuilder = tessellator.func_178180_c();
               double segmentLength = 0.4;
               double segmentHeight = 0.4;
               GlStateManager.func_179140_f();
               int bright = 240;
               int brightX = bright % 65536;
               int brightY = bright / 65536;
               OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)brightX, (float)brightY);
               GL11.glEnable(3008);
               GlStateManager.func_179141_d();
               GlStateManager.func_179129_p();
               bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);

               for(int i = 0; i < (int)Math.floor(dist / segmentLength); ++i) {
                  double xPos = targetVec.field_72450_a - playerPos.field_72450_a + dir.field_72450_a * (double)i * segmentLength;
                  double yPos = targetVec.field_72448_b - playerPos.field_72448_b + dir.field_72448_b * (double)i * segmentLength;
                  double zPos = targetVec.field_72449_c - playerPos.field_72449_c + dir.field_72449_c * (double)i * segmentLength;
                  bufferbuilder.func_181662_b(xPos, yPos + segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + segmentLength * dir.field_72450_a, yPos + segmentLength * dir.field_72448_b, zPos + segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + segmentLength * dir.field_72450_a, yPos + segmentHeight + segmentLength * dir.field_72448_b, zPos + segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
               }

               tessellator.func_78381_a();
               GlStateManager.func_179145_e();
               GlStateManager.func_179118_c();
               GlStateManager.func_179089_o();
            }
         }

         if (te.isComplete()) {
            int radius = 20;
            offset = new Vec3d((double)0.5F, 0.3, (double)0.5F);
            target = (Vec3d)reflectors.get(reflectors.size() - 1);
            target2 = null;

            for(int i = -radius; i < radius; ++i) {
               for(int j = -radius; j < radius; ++j) {
                  for(int k = -radius; k < radius; ++k) {
                     BlockPos checkPos = new BlockPos((int)target.field_72450_a + i, (int)target.field_72448_b + j, (int)target.field_72449_c + k);
                     Block checkBlock = te.func_145831_w().func_180495_p(checkPos).func_177230_c();
                     if (checkBlock.equals(BlockInit.lightReceiver)) {
                        target2 = new Vec3d((double)checkPos.func_177958_n(), (double)checkPos.func_177956_o(), (double)checkPos.func_177952_p());
                        break;
                     }
                  }
               }
            }

            if (target != null && target2 != null && playerPos != null) {
               Vec3d targetVec = (new Vec3d(target.field_72450_a, target.field_72448_b, target.field_72449_c)).func_178787_e(offset);
               Vec3d target2Vec = (new Vec3d(target2.field_72450_a, target2.field_72448_b, target2.field_72449_c)).func_178787_e(offset);
               Vec3d dir = target2Vec.func_178788_d(targetVec);
               dir = dir.func_72432_b();
               double dist = Math.sqrt(Math.pow(targetVec.field_72450_a - target2Vec.field_72450_a, (double)2.0F) + Math.pow(targetVec.field_72448_b - target2Vec.field_72448_b, (double)2.0F) + Math.pow(targetVec.field_72449_c - target2Vec.field_72449_c, (double)2.0F));
               this.func_147499_a(TEXTURE_LIGHT_BEAM);
               Tessellator tessellator = Tessellator.func_178181_a();
               BufferBuilder bufferbuilder = tessellator.func_178180_c();
               double segmentLength = 0.4;
               double segmentHeight = 0.4;
               GlStateManager.func_179140_f();
               int bright = 240;
               int brightX = bright % 65536;
               int brightY = bright / 65536;
               OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)brightX, (float)brightY);
               GL11.glEnable(3008);
               GlStateManager.func_179141_d();
               GlStateManager.func_179129_p();
               bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);

               for(int i = 0; i < (int)Math.floor(dist / segmentLength); ++i) {
                  double xPos = targetVec.field_72450_a - playerPos.field_72450_a + dir.field_72450_a * (double)i * segmentLength;
                  double yPos = targetVec.field_72448_b - playerPos.field_72448_b + dir.field_72448_b * (double)i * segmentLength;
                  double zPos = targetVec.field_72449_c - playerPos.field_72449_c + dir.field_72449_c * (double)i * segmentLength;
                  bufferbuilder.func_181662_b(xPos, yPos + segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + segmentLength * dir.field_72450_a, yPos + segmentLength * dir.field_72448_b, zPos + segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + segmentLength * dir.field_72450_a, yPos + segmentHeight + segmentLength * dir.field_72448_b, zPos + segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
               }

               tessellator.func_78381_a();
               GlStateManager.func_179145_e();
               GlStateManager.func_179118_c();
               GlStateManager.func_179089_o();
            }
         }
      }

   }

   public boolean isGlobalRenderer(TileEntityLightEmitter emitter) {
      return true;
   }
}
