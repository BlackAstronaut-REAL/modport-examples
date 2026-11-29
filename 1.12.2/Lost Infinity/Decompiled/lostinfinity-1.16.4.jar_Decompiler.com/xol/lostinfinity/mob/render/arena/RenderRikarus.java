package xol.lostinfinity.mob.render.arena;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.boss.EntityRikarus;
import xol.lostinfinity.mob.model.boss.ModelRikarus;

public class RenderRikarus extends RenderLiving<EntityRikarus> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/rikarus.png");

   public RenderRikarus(RenderManager manager) {
      super(manager, new ModelRikarus(), 0.5F);
   }

   protected void preRenderCallback(EntityRikarus entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected ResourceLocation getEntityTexture(EntityRikarus entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityRikarus entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
