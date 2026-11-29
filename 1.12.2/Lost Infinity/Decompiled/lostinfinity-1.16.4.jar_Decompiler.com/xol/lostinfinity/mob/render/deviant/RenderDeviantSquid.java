package xol.lostinfinity.mob.render.deviant;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSquid;
import xol.lostinfinity.mob.model.deviant.ModelDeviantSquid;

public class RenderDeviantSquid extends RenderLiving<EntityDeviantSquid> {
   public static final ResourceLocation TEXTURES_NORMAL = new ResourceLocation("lostinfinity:textures/entity/deviant/deviantsquid.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_1 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantsquid_1.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_2 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantsquid_2.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_3 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantsquid_3.png");

   public RenderDeviantSquid(RenderManager manager) {
      super(manager, new ModelDeviantSquid(), 0.5F);
   }

   protected void preRenderCallback(EntityDeviantSquid entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityDeviantSquid entity) {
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

   protected void applyRotations(EntityDeviantSquid entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
