package xol.lostinfinity.mob.render.contest;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.contest.controller.EntityControllerParkour;
import xol.lostinfinity.mob.model.contest.ModelGrandmaster;

public class RenderControllerParkour extends RenderLiving<EntityControllerParkour> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/grandmaster.png");

   public RenderControllerParkour(RenderManager manager) {
      super(manager, new ModelGrandmaster(), 1.0F);
   }

   protected void preRenderCallback(EntityControllerParkour entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(9.0F, 9.0F, 9.0F);
   }

   protected void applyRotations(EntityControllerParkour entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }

   protected ResourceLocation getEntityTexture(EntityControllerParkour entity) {
      return TEXTURES;
   }
}
