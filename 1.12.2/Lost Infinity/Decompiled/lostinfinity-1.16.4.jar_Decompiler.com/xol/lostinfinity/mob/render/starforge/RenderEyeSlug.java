package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityEyeSlug;
import xol.lostinfinity.mob.model.starforge.ModelEyeSlug;

public class RenderEyeSlug extends RenderLiving<EntityEyeSlug> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/eyeslug.png");

   public RenderEyeSlug(RenderManager manager) {
      super(manager, new ModelEyeSlug(), 0.5F);
   }

   protected ResourceLocation getEntityTexture(EntityEyeSlug entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityEyeSlug entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
