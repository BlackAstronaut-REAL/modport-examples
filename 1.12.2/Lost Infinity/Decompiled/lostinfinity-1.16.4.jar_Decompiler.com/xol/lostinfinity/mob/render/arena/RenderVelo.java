package xol.lostinfinity.mob.render.arena;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.boss.EntityVelo;
import xol.lostinfinity.mob.model.boss.ModelVelo;

public class RenderVelo extends RenderLiving<EntityVelo> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/velo.png");

   public RenderVelo(RenderManager manager) {
      super(manager, new ModelVelo(), 0.5F);
   }

   protected void preRenderCallback(EntityVelo entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(1.5F, 1.5F, 1.5F);
   }

   protected ResourceLocation getEntityTexture(EntityVelo entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityVelo entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
