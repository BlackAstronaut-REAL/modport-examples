package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityDoomDog;
import xol.lostinfinity.mob.model.starforge.ModelDoomDog;

public class RenderDoomDog extends RenderLiving<EntityDoomDog> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/doomdog.png");

   public RenderDoomDog(RenderManager manager) {
      super(manager, new ModelDoomDog(), 0.5F);
   }

   protected void preRenderCallback(EntityDoomDog entity, float partialTickTime) {
      GlStateManager.func_179152_a(1.5F, 1.5F, 1.5F);
   }

   protected ResourceLocation getEntityTexture(EntityDoomDog entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityDoomDog entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
