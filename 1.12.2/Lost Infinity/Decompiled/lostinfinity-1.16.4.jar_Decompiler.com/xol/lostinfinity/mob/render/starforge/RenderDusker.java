package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityDusker;
import xol.lostinfinity.mob.model.starforge.ModelDusker;

public class RenderDusker extends RenderLiving<EntityDusker> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/dusker.png");

   public RenderDusker(RenderManager manager) {
      super(manager, new ModelDusker(), 0.5F);
   }

   protected ResourceLocation getEntityTexture(EntityDusker entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityDusker entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
