package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityGiantFlapper;
import xol.lostinfinity.mob.model.starforge.ModelFlapper;

public class RenderGiantFlapper extends RenderLiving<EntityGiantFlapper> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/giantflapper.png");

   public RenderGiantFlapper(RenderManager manager) {
      super(manager, new ModelFlapper(), 0.5F);
   }

   protected void preRenderCallback(EntityGiantFlapper entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(5.0F, 5.0F, 5.0F);
   }

   protected ResourceLocation getEntityTexture(EntityGiantFlapper entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityGiantFlapper entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
