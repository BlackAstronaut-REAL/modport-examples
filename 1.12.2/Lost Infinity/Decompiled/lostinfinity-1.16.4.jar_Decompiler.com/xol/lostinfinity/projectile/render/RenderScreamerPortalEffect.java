package xol.lostinfinity.projectile.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.projectile.entity.EntityScreamerPortalEffect;

public class RenderScreamerPortalEffect<T extends Entity> extends Render<T> {
   public static final ResourceLocation TEXTURE_PORTAL_EFFECT = new ResourceLocation("lostinfinity:textures/particles/screamer_portal.png");

   public RenderScreamerPortalEffect(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76986_a(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      EntityScreamerPortalEffect attackEntity = (EntityScreamerPortalEffect)entity;
      EntityPlayerSP clientPlayer = Minecraft.func_71410_x().field_71439_g;
      Vec3d playerPos = null;
      if (clientPlayer != null) {
         playerPos = clientPlayer.func_174791_d();
      }

      Vec3d target = attackEntity.func_174791_d();
      double targetHeight = (double)0.0F;
      if (target != null && playerPos != null && entity.field_70173_aa > 2) {
         this.func_110776_a(TEXTURE_PORTAL_EFFECT);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         GlStateManager.func_179129_p();
         GlStateManager.func_179141_d();
         GlStateManager.func_179140_f();
         float growth = attackEntity.getGrowth();
         float rotation = attackEntity.getRotation();
         float alpha = 1.0F;
         if (attackEntity.field_70173_aa >= 175) {
            alpha -= (float)(attackEntity.field_70173_aa - 175) * 0.04F;
         }

         GlStateManager.func_179147_l();
         GlStateManager.func_179092_a(516, 0.2F);
         GlStateManager.func_179112_b(770, 771);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         double xPos = target.field_72450_a - playerPos.field_72450_a;
         double yPos = target.field_72448_b - playerPos.field_72448_b;
         double zPos = target.field_72449_c - playerPos.field_72449_c;
         Vec3d dirRight = new Vec3d((double)1.0F, (double)0.0F, (double)0.0F);
         dirRight = dirRight.func_178785_b(rotation);
         Vec3d dirForward = new Vec3d((double)0.0F, (double)0.0F, (double)1.0F);
         dirForward = dirForward.func_178785_b(rotation);
         bufferbuilder.func_181662_b((double)(-0.5F * growth) * dirRight.field_72450_a + (double)(0.5F * growth) * dirForward.field_72450_a + xPos, targetHeight + yPos, (double)(-0.5F * growth) * dirRight.field_72449_c + (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(-0.5F * growth) * dirRight.field_72450_a - (double)(0.5F * growth) * dirForward.field_72450_a + xPos, targetHeight + yPos, (double)(-0.5F * growth) * dirRight.field_72449_c - (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(0.5F * growth) * dirRight.field_72450_a - (double)(0.5F * growth) * dirForward.field_72450_a + xPos, targetHeight + yPos, (double)(0.5F * growth) * dirRight.field_72449_c - (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(0.5F * growth) * dirRight.field_72450_a + (double)(0.5F * growth) * dirForward.field_72450_a + xPos, targetHeight + yPos, (double)(0.5F * growth) * dirRight.field_72449_c + (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
         GlStateManager.func_179145_e();
         GlStateManager.func_179089_o();
         GlStateManager.func_179084_k();
      }

   }

   protected ResourceLocation func_110775_a(T entity) {
      return null;
   }
}
