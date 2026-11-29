package xol.lostinfinity.mob.render.labyrinth;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.labyrinth.EntityGloop;
import xol.lostinfinity.mob.model.labyrinth.ModelGloop;

public class RenderGloop extends RenderLiving<EntityGloop> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/labyrinth/gloop.png");

   public RenderGloop(RenderManager manager) {
      super(manager, new ModelGloop(), 0.5F);
   }

   protected ResourceLocation getEntityTexture(EntityGloop entity) {
      return TEXTURES;
   }

   protected void preRenderCallback(EntityGloop entitylivingbaseIn, float partialTickTime) {
      float scl = 1.0F + 0.3F * MathHelper.func_76126_a((float)entitylivingbaseIn.field_70173_aa * 0.2F);
      GlStateManager.func_179152_a(scl, scl, scl);
   }

   protected void applyRotations(EntityGloop entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
