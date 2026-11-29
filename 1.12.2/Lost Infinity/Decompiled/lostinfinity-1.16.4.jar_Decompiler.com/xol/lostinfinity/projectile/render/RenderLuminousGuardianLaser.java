package xol.lostinfinity.projectile.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.projectile.entity.EntityLuminousGuardianLaser;

public class RenderLuminousGuardianLaser<T extends Entity> extends Render<T> {
   public static final ResourceLocation TEXTURE_LASER_BEAM = new ResourceLocation("lostinfinity:textures/particles/luminous_beam.png");
   public static final ResourceLocation TEXTURE_LASER_END = new ResourceLocation("lostinfinity:textures/particles/luminous_beam_end.png");

   public RenderLuminousGuardianLaser(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76986_a(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      EntityLuminousGuardianLaser attackEntity = (EntityLuminousGuardianLaser)entity;
      Vec3d stopPos = attackEntity.getTargetPos();
      if (stopPos != null) {
         int chargePoint = 7;
         float growth = 0.004F;
         float acceleration = 0.0F;
         float maxSegHeight = 1.6F;
         float segmentHeight = (growth + acceleration * (float)attackEntity.counter / 2.0F) * (float)attackEntity.counter;
         if (attackEntity.counter > chargePoint) {
            acceleration = 0.003F;
            segmentHeight = (growth + acceleration * ((float)attackEntity.counter / 2.0F)) * (float)(attackEntity.counter - chargePoint) + 0.08F;
         }

         if (segmentHeight > maxSegHeight) {
            segmentHeight = maxSegHeight;
         }

         float segmentLength = 1.0F;
         if (attackEntity.counter > 2) {
            if (attackEntity.counter > 7 && attackEntity.counter < 21) {
               this.func_110776_a(TEXTURE_LASER_END);
            } else {
               this.func_110776_a(TEXTURE_LASER_BEAM);
            }

            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder bufferbuilder = tessellator.func_178180_c();
            GlStateManager.func_179129_p();
            GlStateManager.func_179141_d();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179092_a(516, 0.15F);
            GlStateManager.func_179112_b(770, 771);
            float alpha = 1.0F;
            if (attackEntity.counter > 10) {
               alpha = 1.0F - 0.125F * (float)(attackEntity.counter - 10);
            }

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            int id = attackEntity.getOwnerID();
            Entity owner = attackEntity.field_70170_p.func_73045_a(id);
            Vec3d attackPos = attackEntity.func_174791_d();
            Vec3d diff = new Vec3d((double)0.0F, (double)0.0F, (double)0.0F);
            if (owner != null) {
               attackPos = owner.func_174791_d();
               diff = attackPos.func_178788_d(attackEntity.func_174791_d());
            }

            float dist = (float)attackEntity.getDist();
            Vec3d dir = stopPos.func_178788_d(attackPos);
            dir = dir.func_72432_b();

            for(int i = 0; i < (int)Math.floor((double)(dist / segmentLength)); ++i) {
               double xPos = x + diff.field_72450_a + dir.field_72450_a * (double)i * (double)segmentLength;
               double yPos = y + diff.field_72448_b + dir.field_72448_b * (double)i * (double)segmentLength - (double)(segmentHeight / 2.0F);
               double zPos = z + diff.field_72449_c + dir.field_72449_c * (double)i * (double)segmentLength;
               bufferbuilder.func_181662_b(xPos, yPos + (double)segmentHeight, zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
               bufferbuilder.func_181662_b(xPos, yPos, zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
               bufferbuilder.func_181662_b(xPos + (double)segmentLength * dir.field_72450_a, yPos + (double)segmentHeight + (double)segmentLength * dir.field_72448_b, zPos + (double)segmentLength * dir.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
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

   public boolean func_177071_a(T livingEntity, ICamera camera, double camX, double camY, double camZ) {
      return true;
   }
}
