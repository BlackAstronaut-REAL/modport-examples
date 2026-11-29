package xol.lostinfinity.mob.render.minion.andromeda;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.minion.andromeda.EntityAndromedaController;

public class RenderAndromedaController extends Render<EntityAndromedaController> {
   public RenderAndromedaController(RenderManager rendermanagerIn) {
      super(rendermanagerIn);
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityAndromedaController entity) {
      return null;
   }
}
