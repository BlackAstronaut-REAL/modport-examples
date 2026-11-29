package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.base.EntityParticleTrojan;
import xol.lostinfinity.mob.model.ModelMirrorZombie;

public class RenderParticleTrojan extends RenderLiving<EntityParticleTrojan> {
   public RenderParticleTrojan(RenderManager manager) {
      super(manager, new ModelMirrorZombie(), 0.1F);
   }

   protected ResourceLocation getEntityTexture(EntityParticleTrojan entity) {
      return null;
   }

   protected void applyRotations(EntityParticleTrojan entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
