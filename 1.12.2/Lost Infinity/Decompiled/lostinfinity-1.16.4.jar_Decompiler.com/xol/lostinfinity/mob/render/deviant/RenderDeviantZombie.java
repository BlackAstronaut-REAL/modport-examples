package xol.lostinfinity.mob.render.deviant;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantZombie;
import xol.lostinfinity.mob.model.deviant.ModelDeviantZombie;

public class RenderDeviantZombie extends RenderLiving<EntityDeviantZombie> {
   public static final ResourceLocation TEXTURES_NORMAL = new ResourceLocation("lostinfinity:textures/entity/deviant/deviantzombie.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_1 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantzombie_1.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_2 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantzombie_2.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_3 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantzombie_3.png");

   public RenderDeviantZombie(RenderManager manager) {
      super(manager, new ModelDeviantZombie(), 0.5F);
   }

   protected void preRenderCallback(EntityDeviantZombie entitylivingbaseIn, float partialTickTime) {
      float scale = 1.5F;
      if (entitylivingbaseIn.field_70173_aa < 30 || !entitylivingbaseIn.isSummoner()) {
         scale = 1.5F * (float)entitylivingbaseIn.field_70173_aa / 30.0F;
      }

      GlStateManager.func_179152_a(scale, scale, scale);
   }

   protected ResourceLocation getEntityTexture(EntityDeviantZombie entity) {
      switch (entity.getMutation()) {
         case 1:
            return TEXTURES_SUPER_MUTATION_1;
         case 2:
            return TEXTURES_SUPER_MUTATION_2;
         case 3:
            return TEXTURES_SUPER_MUTATION_3;
         default:
            return TEXTURES_NORMAL;
      }
   }

   protected void applyRotations(EntityDeviantZombie entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
