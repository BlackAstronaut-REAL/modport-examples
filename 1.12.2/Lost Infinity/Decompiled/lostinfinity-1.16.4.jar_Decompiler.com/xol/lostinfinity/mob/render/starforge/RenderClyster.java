package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityClyster;
import xol.lostinfinity.mob.model.starforge.ModelClyster;

public class RenderClyster extends RenderLiving<EntityClyster> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/clyster.png");
   public static final ResourceLocation TEXTURES_BLUE = new ResourceLocation("lostinfinity:textures/entity/starforge/clyster_blue.png");

   public RenderClyster(RenderManager manager) {
      super(manager, new ModelClyster(), 0.5F);
   }

   protected void preRenderCallback(EntityClyster entitylivingbaseIn, float partialTickTime) {
      if (entitylivingbaseIn.isEnlarged()) {
         GlStateManager.func_179152_a(2.5F * entitylivingbaseIn.getUltraScl(), 2.5F * entitylivingbaseIn.getUltraScl(), 2.5F * entitylivingbaseIn.getUltraScl());
      } else {
         GlStateManager.func_179152_a(2.5F, 2.5F, 2.5F);
      }

   }

   protected ResourceLocation getEntityTexture(EntityClyster entity) {
      return entity.isEnlarged() ? TEXTURES_BLUE : TEXTURES;
   }

   protected void applyRotations(EntityClyster entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
