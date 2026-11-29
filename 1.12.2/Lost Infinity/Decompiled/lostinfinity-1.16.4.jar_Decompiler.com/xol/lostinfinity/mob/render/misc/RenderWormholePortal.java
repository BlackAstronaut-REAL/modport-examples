package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.mob.entity.misc.EntityWormholePortal;

public class RenderWormholePortal<T extends Entity> extends Render<T> {
   public static final ResourceLocation TEXTURE_WORMHOLE_PORTAL = new ResourceLocation("lostinfinity:textures/particles/wormhole_portal.png");

   public RenderWormholePortal(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76986_a(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      EntityWormholePortal attackEntity = (EntityWormholePortal)entity;
      Vec3d target = attackEntity.func_174791_d();
      if (target != null && !attackEntity.field_70128_L) {
         EntityPlayer caster = attackEntity.getCaster();
         if (caster != null) {
            this.func_110776_a(TEXTURE_WORMHOLE_PORTAL);
            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder bufferbuilder = tessellator.func_178180_c();
            GlStateManager.func_179129_p();
            GlStateManager.func_179141_d();
            GlStateManager.func_179140_f();
            float alpha = 0.7F;
            GlStateManager.func_179147_l();
            GlStateManager.func_179092_a(516, 0.2F);
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            Vec3d targetLook = caster.func_70040_Z().func_72432_b();
            targetLook = targetLook.func_178786_a((double)0.0F, targetLook.field_72448_b, (double)0.0F);
            Vec3d dir = rotVec(targetLook, (Math.PI / 2D));
            Vec3d upDir = new Vec3d((double)0.0F, (double)1.0F, (double)0.0F);
            double radians = (double)attackEntity.field_70173_aa / (double)10.0F;
            dir = dir.func_186678_a(Math.cos(radians)).func_178787_e(this.crossProduct(targetLook, dir).func_186678_a(Math.sin(radians))).func_178787_e(targetLook.func_186678_a(this.dotProduct(targetLook, dir) * ((double)1.0F - Math.cos(radians))));
            upDir = upDir.func_186678_a(Math.cos(radians)).func_178787_e(this.crossProduct(targetLook, upDir).func_186678_a(Math.sin(radians))).func_178787_e(targetLook.func_186678_a(this.dotProduct(targetLook, upDir) * ((double)1.0F - Math.cos(radians))));
            float length = 0.5F;
            bufferbuilder.func_181662_b((double)(-0.5F * length) * dir.field_72450_a + (double)0.5F * (double)length * upDir.field_72450_a + x, (double)0.5F * (double)length * upDir.field_72448_b + y - (double)(0.5F * length) * dir.field_72448_b, (double)(-0.5F * length) * dir.field_72449_c + (double)0.5F * (double)length * upDir.field_72449_c + z).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(-0.5F * length) * dir.field_72450_a - (double)0.5F * (double)length * upDir.field_72450_a + x, (double)-0.5F * (double)length * upDir.field_72448_b + y - (double)(0.5F * length) * dir.field_72448_b, (double)(-0.5F * length) * dir.field_72449_c - (double)0.5F * (double)length * upDir.field_72449_c + z).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(0.5F * length) * dir.field_72450_a - (double)0.5F * (double)length * upDir.field_72450_a + x, (double)-0.5F * (double)length * upDir.field_72448_b + y + (double)(0.5F * length) * dir.field_72448_b, (double)(0.5F * length) * dir.field_72449_c - (double)0.5F * (double)length * upDir.field_72449_c + z).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
            bufferbuilder.func_181662_b((double)(0.5F * length) * dir.field_72450_a + (double)0.5F * (double)length * upDir.field_72450_a + x, (double)0.5F * (double)length * upDir.field_72448_b + y + (double)(0.5F * length) * dir.field_72448_b, (double)(0.5F * length) * dir.field_72449_c + (double)0.5F * (double)length * upDir.field_72449_c + z).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179145_e();
            GlStateManager.func_179089_o();
            GlStateManager.func_179084_k();
         }
      }

   }

   private double dotProduct(Vec3d vec1, Vec3d vec2) {
      return vec1.field_72450_a * vec2.field_72450_a + vec1.field_72448_b * vec2.field_72448_b + vec1.field_72449_c * vec2.field_72449_c;
   }

   private Vec3d crossProduct(Vec3d vec1, Vec3d vec2) {
      double x = vec1.field_72448_b * vec2.field_72449_c - vec1.field_72449_c * vec2.field_72448_b;
      double y = vec1.field_72449_c * vec2.field_72450_a - vec1.field_72450_a * vec2.field_72449_c;
      double z = vec1.field_72450_a * vec2.field_72448_b - vec1.field_72448_b * vec2.field_72450_a;
      return new Vec3d(x, y, z);
   }

   private static Vec3d rotVec(Vec3d vec, double radians) {
      double x = vec.field_72450_a * Math.cos(radians) + vec.field_72449_c * Math.sin(radians);
      double y = vec.field_72448_b;
      double z = -vec.field_72450_a * Math.sin(radians) + vec.field_72449_c * Math.cos(radians);
      return new Vec3d(x, y, z);
   }

   protected ResourceLocation func_110775_a(T entity) {
      return null;
   }
}
