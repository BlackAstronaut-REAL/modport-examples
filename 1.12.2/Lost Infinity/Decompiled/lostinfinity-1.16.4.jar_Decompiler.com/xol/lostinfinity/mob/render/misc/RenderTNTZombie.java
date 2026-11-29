package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityTNTZombie;
import xol.lostinfinity.mob.model.ModelTNTZombie;

public class RenderTNTZombie extends RenderLiving<EntityTNTZombie> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/tnt_zombie.png");

   public RenderTNTZombie(RenderManager manager) {
      super(manager, new ModelTNTZombie(), 0.5F);
   }

   protected void preRenderCallback(EntityTNTZombie entity, float partialTickTime) {
      int ticks = entity.field_70173_aa;
      if (entity.field_70173_aa < 20) {
         GlStateManager.func_179152_a((float)ticks * 0.05F, (float)ticks * 0.05F, (float)ticks * 0.05F);
      } else {
         GlStateManager.func_179152_a(1.0F, 1.0F, 1.0F);
      }

   }

   protected ResourceLocation getEntityTexture(EntityTNTZombie entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTNTZombie entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
