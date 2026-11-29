package xol.lostinfinity.projectile.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.projectile.entity.EntityCryoBeamEffect;

public class RenderCryoBeamEffect<T extends Entity> extends Render<T> {
   public static final ResourceLocation TEXTURE_CRYO_BEAM = new ResourceLocation("lostinfinity:textures/particles/cryo_beam.png");
   public static final ResourceLocation TEXTURE_ICE_BLAST = new ResourceLocation("lostinfinity:textures/particles/ice_blast.png");

   public RenderCryoBeamEffect(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76986_a(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      EntityCryoBeamEffect attackEntity = (EntityCryoBeamEffect)entity;
      if (attackEntity.isIceBlast()) {
         Vec3d target = attackEntity.func_174791_d();
         double targetHeight = (double)1.0F;
         if (target != null && entity.field_70173_aa > 2) {
            this.func_110776_a(TEXTURE_ICE_BLAST);
            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder bufferbuilder = tessellator.func_178180_c();
            GlStateManager.func_179140_f();
            GlStateManager.func_179129_p();
            GlStateManager.func_179141_d();
            float growth = attackEntity.getGrowth();
            GlStateManager.func_179147_l();
            GlStateManager.func_179092_a(516, 0.4F);
            float alpha = attackEntity.getAlpha();
            if (alpha <= 0.0F) {
               alpha = 0.0F;
            }

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            double xPos = x + (double)0.5F;
            double yPos = y + (double)0.1F;
            double zPos = z + (double)0.5F;
            bufferbuilder.func_181662_b((double)(-0.5F * growth) + xPos, targetHeight + yPos, (double)(0.5F * growth) + zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(-0.5F * growth) + xPos, targetHeight + yPos, (double)(-0.5F * growth) + zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(0.5F * growth) + xPos, targetHeight + yPos, (double)(-0.5F * growth) + zPos).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(0.5F * growth) + xPos, targetHeight + yPos, (double)(0.5F * growth) + zPos).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179118_c();
            GlStateManager.func_179145_e();
            GlStateManager.func_179089_o();
            GlStateManager.func_179084_k();
         }
      } else {
         Vec3d targetPos = attackEntity.getPlayerPos();
         Vec3d stopPos = attackEntity.getStopPos();
         float segmentHeight = 2.0F;
         float segmentLength = 1.0F;
         if (targetPos != null && entity.field_70173_aa > 2) {
            this.func_110776_a(TEXTURE_CRYO_BEAM);
            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder bufferbuilder = tessellator.func_178180_c();
            GlStateManager.func_179129_p();
            GlStateManager.func_179141_d();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179092_a(516, 0.4F);
            float alpha = 1.0F;
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            if (stopPos != null) {
               float dist = (float)attackEntity.func_174791_d().func_72438_d(stopPos);
               Vec3d dir = stopPos.func_178788_d(attackEntity.func_174791_d());
               dir = dir.func_72432_b();

               for(int i = 0; i < (int)Math.floor((double)(dist / segmentLength)); ++i) {
                  double xPos = x + dir.field_72450_a * (double)i * (double)segmentLength;
                  double yPos = y + dir.field_72448_b * (double)i * (double)segmentLength;
                  double zPos = z + dir.field_72449_c * (double)i * (double)segmentLength;
                  bufferbuilder.func_181662_b(xPos, yPos + (double)segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentHeight + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
               }
            } else {
               float dist = (float)attackEntity.func_174791_d().func_72438_d(targetPos);
               Vec3d dir = targetPos.func_178788_d(attackEntity.func_174791_d());
               dir = dir.func_72432_b();

               for(int i = 0; i < (int)Math.floor((double)(dist / segmentLength)); ++i) {
                  double xPos = x + dir.field_72450_a * (double)i * (double)segmentLength;
                  double yPos = y + dir.field_72448_b * (double)i * (double)segmentLength;
                  double zPos = z + dir.field_72449_c * (double)i * (double)segmentLength;
                  bufferbuilder.func_181662_b(xPos, yPos + (double)segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
                  bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentHeight + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
               }
            }

            tessellator.func_78381_a();
            GlStateManager.func_179118_c();
            GlStateManager.func_179145_e();
            GlStateManager.func_179089_o();
            GlStateManager.func_179084_k();
         }
      }

   }

   protected ResourceLocation func_110775_a(T entity) {
      return null;
   }
}
