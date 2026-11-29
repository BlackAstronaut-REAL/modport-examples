package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityRockworm;
import xol.lostinfinity.mob.model.starforge.ModelRockworm;

public class RenderRockworm extends RenderLiving<EntityRockworm> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/rockworm.png");

   public RenderRockworm(RenderManager manager) {
      super(manager, new ModelRockworm(), 0.5F);
   }

   protected void preRenderCallback(EntityRockworm entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityRockworm entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityRockworm entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
