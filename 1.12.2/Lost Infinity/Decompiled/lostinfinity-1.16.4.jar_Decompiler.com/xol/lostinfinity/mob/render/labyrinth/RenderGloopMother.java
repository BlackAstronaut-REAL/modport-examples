package xol.lostinfinity.mob.render.labyrinth;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.labyrinth.EntityGloopMother;
import xol.lostinfinity.mob.model.labyrinth.ModelGloopMother;

public class RenderGloopMother extends RenderLiving<EntityGloopMother> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/labyrinth/gloopmother.png");

   public RenderGloopMother(RenderManager manager) {
      super(manager, new ModelGloopMother(), 0.5F);
   }

   protected void preRenderCallback(EntityGloopMother entitylivingbaseIn, float partialTickTime) {
      float scl = 1.0F + 0.7F * MathHelper.func_76126_a((float)entitylivingbaseIn.field_70173_aa * 0.1F);
      GlStateManager.func_179152_a(1.0F, scl, 1.0F);
   }

   protected ResourceLocation getEntityTexture(EntityGloopMother entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityGloopMother entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
