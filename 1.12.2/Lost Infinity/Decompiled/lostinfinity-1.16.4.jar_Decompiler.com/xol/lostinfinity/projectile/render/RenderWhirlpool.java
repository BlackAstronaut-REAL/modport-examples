package xol.lostinfinity.projectile.render;

import javax.annotation.Nullable;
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
import xol.lostinfinity.projectile.entity.EntityWhirlpool;

public class RenderWhirlpool<T extends Entity> extends Render<T> {
   public static final ResourceLocation TEXTURE_WHIRLPOOL = new ResourceLocation("lostinfinity:textures/particles/whirlpool.png");

   public RenderWhirlpool(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76986_a(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
      EntityWhirlpool entityWhirlpool = (EntityWhirlpool)entity;
      EntityPlayerSP clientPlayer = Minecraft.func_71410_x().field_71439_g;
      Vec3d playerVec = null;
      if (clientPlayer != null) {
         playerVec = clientPlayer.func_174791_d();
      }

      Vec3d poolVec = entityWhirlpool.func_174791_d();
      double poolHeight = (double)0.0F;
      if (playerVec != null && entity.field_70173_aa > 2) {
         this.func_110776_a(TEXTURE_WHIRLPOOL);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         GlStateManager.func_179129_p();
         GlStateManager.func_179141_d();
         GlStateManager.func_179140_f();
         float growth = entityWhirlpool.getGrowth();
         float rotation = entityWhirlpool.getRotation();
         float alpha = 1.0F;
         if (entityWhirlpool.field_70173_aa >= 175) {
            alpha -= (float)(entityWhirlpool.field_70173_aa - 175) * 0.04F;
         }

         GlStateManager.func_179147_l();
         GlStateManager.func_179092_a(516, 0.2F);
         GlStateManager.func_179112_b(770, 771);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, alpha);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         double xPos = poolVec.field_72450_a - playerVec.field_72450_a;
         double yPos = poolVec.field_72448_b - playerVec.field_72448_b;
         double zPos = poolVec.field_72449_c - playerVec.field_72449_c;
         Vec3d dirRight = new Vec3d((double)1.0F, (double)0.0F, (double)0.0F);
         dirRight = dirRight.func_178785_b(rotation);
         Vec3d dirForward = new Vec3d((double)0.0F, (double)0.0F, (double)1.0F);
         dirForward = dirForward.func_178785_b(rotation);
         bufferbuilder.func_181662_b((double)(-0.5F * growth) * dirRight.field_72450_a + (double)(0.5F * growth) * dirForward.field_72450_a + xPos, poolHeight + yPos, (double)(-0.5F * growth) * dirRight.field_72449_c + (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(-0.5F * growth) * dirRight.field_72450_a - (double)(0.5F * growth) * dirForward.field_72450_a + xPos, poolHeight + yPos, (double)(-0.5F * growth) * dirRight.field_72449_c - (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(0.5F * growth) * dirRight.field_72450_a - (double)(0.5F * growth) * dirForward.field_72450_a + xPos, poolHeight + yPos, (double)(0.5F * growth) * dirRight.field_72449_c - (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)(0.5F * growth) * dirRight.field_72450_a + (double)(0.5F * growth) * dirForward.field_72450_a + xPos, poolHeight + yPos, (double)(0.5F * growth) * dirRight.field_72449_c + (double)(0.5F * growth) * dirForward.field_72449_c + zPos).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
         GlStateManager.func_179145_e();
         GlStateManager.func_179089_o();
         GlStateManager.func_179084_k();
      }

   }

   @Nullable
   protected ResourceLocation func_110775_a(T entity) {
      return null;
   }
}
