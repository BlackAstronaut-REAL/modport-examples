package xol.lostinfinity.mob.render.arena;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.boss.EntityVycellia;
import xol.lostinfinity.mob.model.boss.ModelVycellia;

public class RenderVycellia extends RenderLiving<EntityVycellia> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/vycellia.png");

   public RenderVycellia(RenderManager manager) {
      super(manager, new ModelVycellia(), 0.5F);
   }

   protected void preRenderCallback(EntityVycellia vycellia, float partialTickTime) {
      if (vycellia.isEasy()) {
         GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
      } else {
         float scale = vycellia.getFormScale();
         GlStateManager.func_179152_a(scale, scale, scale);
      }

   }

   protected ResourceLocation getEntityTexture(EntityVycellia entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityVycellia entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
