package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityGorger;
import xol.lostinfinity.mob.model.starforge.ModelGorger;

public class RenderGorger extends RenderLiving<EntityGorger> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/gorger.png");

   public RenderGorger(RenderManager manager) {
      super(manager, new ModelGorger(), 0.5F);
   }

   protected void preRenderCallback(EntityGorger entity, float partialTickTime) {
      GlStateManager.func_179152_a(entity.getMyScale(), entity.getMyScale(), entity.getMyScale());
   }

   protected ResourceLocation getEntityTexture(EntityGorger entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityGorger entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
