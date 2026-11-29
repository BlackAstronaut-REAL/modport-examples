package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityMinimite;
import xol.lostinfinity.mob.model.starforge.ModelMinimite;

public class RenderMinimite extends RenderLiving<EntityMinimite> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/minimite.png");
   public static final ResourceLocation TEXTURES_ALTERNATE = new ResourceLocation("lostinfinity:textures/entity/starforge/minimite_charging.png");

   public RenderMinimite(RenderManager manager) {
      super(manager, new ModelMinimite(), 0.5F);
   }

   protected void preRenderCallback(EntityMinimite entitylivingbaseIn, float partialTickTime) {
      float scale = entitylivingbaseIn.myScale();
      GlStateManager.func_179152_a(scale, scale, scale);
   }

   protected ResourceLocation getEntityTexture(EntityMinimite entity) {
      if (entity.isGrowing()) {
         return entity.field_70173_aa % 6 <= 3 ? TEXTURES : TEXTURES_ALTERNATE;
      } else {
         return TEXTURES;
      }
   }

   protected void applyRotations(EntityMinimite entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
