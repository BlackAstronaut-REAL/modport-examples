package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntitySnapper;
import xol.lostinfinity.mob.model.starforge.ModelSnapper;

public class RenderSnapper extends RenderLiving<EntitySnapper> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/snapper.png");

   public RenderSnapper(RenderManager manager) {
      super(manager, new ModelSnapper(), 0.5F);
   }

   protected ResourceLocation getEntityTexture(EntitySnapper entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntitySnapper entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
