package xol.lostinfinity.mob.render.murk;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.murk.EntityCaveTerror;
import xol.lostinfinity.mob.model.murk.ModelCaveTerror;

public class RenderCaveTerror extends RenderLiving<EntityCaveTerror> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/murk/caveterror.png");
   public static final ResourceLocation TEXTURES_GLOW = new ResourceLocation("lostinfinity:textures/entity/murk/caveterror_lit.png");

   public RenderCaveTerror(RenderManager manager) {
      super(manager, new ModelCaveTerror(), 0.5F);
   }

   protected void preRenderCallback(EntityCaveTerror entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityCaveTerror entity) {
      return entity.field_70173_aa % 12 < 6 ? TEXTURES_GLOW : TEXTURES;
   }

   protected void applyRotations(EntityCaveTerror entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
