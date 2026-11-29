package xol.lostinfinity.mob.render.arena;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.boss.EntityCryonus;
import xol.lostinfinity.mob.model.boss.ModelCryonus;

public class RenderCryonus extends RenderLiving<EntityCryonus> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/cryonus.png");

   public RenderCryonus(RenderManager manager) {
      super(manager, new ModelCryonus(), 0.5F);
   }

   protected void preRenderCallback(EntityCryonus entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected ResourceLocation getEntityTexture(EntityCryonus entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityCryonus entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
