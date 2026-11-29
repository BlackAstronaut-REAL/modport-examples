package xol.lostinfinity.mob.render.murk;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.murk.EntityDoomsday;
import xol.lostinfinity.mob.model.murk.ModelDoomsday;

public class RenderDoomsday extends RenderLiving<EntityDoomsday> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/murk/doomsday.png");

   public RenderDoomsday(RenderManager manager) {
      super(manager, new ModelDoomsday(), 0.5F);
   }

   protected void preRenderCallback(EntityDoomsday entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected ResourceLocation getEntityTexture(EntityDoomsday entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityDoomsday entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
