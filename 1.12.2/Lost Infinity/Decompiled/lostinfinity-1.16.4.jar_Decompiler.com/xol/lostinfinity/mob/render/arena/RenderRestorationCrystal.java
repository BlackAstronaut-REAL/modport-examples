package xol.lostinfinity.mob.render.arena;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.boss.EntityRestorationCrystal;
import xol.lostinfinity.mob.model.boss.ModelRestorationCrystal;

public class RenderRestorationCrystal extends RenderLiving<EntityRestorationCrystal> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/crystal_restoration.png");

   public RenderRestorationCrystal(RenderManager manager) {
      super(manager, new ModelRestorationCrystal(), 0.5F);
   }

   protected void preRenderCallback(EntityRestorationCrystal entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected ResourceLocation getEntityTexture(EntityRestorationCrystal entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityRestorationCrystal entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
