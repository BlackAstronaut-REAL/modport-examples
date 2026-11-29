package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityFlapper;
import xol.lostinfinity.mob.model.starforge.ModelFlapper;

public class RenderFlapper extends RenderLiving<EntityFlapper> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/flapper.png");

   public RenderFlapper(RenderManager manager) {
      super(manager, new ModelFlapper(), 0.5F);
   }

   protected void preRenderCallback(EntityFlapper entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityFlapper entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityFlapper entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
