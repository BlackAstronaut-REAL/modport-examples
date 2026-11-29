package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityEffigyEffect;

public class RenderEffigyEffect extends Render<EntityEffigyEffect> {
   public RenderEffigyEffect(RenderManager renderManager) {
      super(renderManager);
   }

   protected ResourceLocation getEntityTexture(EntityEffigyEffect entity) {
      return null;
   }
}
