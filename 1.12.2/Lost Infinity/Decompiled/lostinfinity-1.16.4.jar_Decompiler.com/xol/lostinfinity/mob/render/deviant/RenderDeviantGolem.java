package xol.lostinfinity.mob.render.deviant;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantGolem;
import xol.lostinfinity.mob.model.deviant.ModelDeviantGolem;

public class RenderDeviantGolem extends RenderLiving<EntityDeviantGolem> {
   public static final ResourceLocation TEXTURES_NORMAL = new ResourceLocation("lostinfinity:textures/entity/deviant/deviantgolem.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_1 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantgolem_1.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_2 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantgolem_2.png");
   public static final ResourceLocation TEXTURES_SUPER_MUTATION_3 = new ResourceLocation("lostinfinity:textures/entity/deviant/super_deviantgolem_3.png");
   private float scale = 2.0F;

   public RenderDeviantGolem(RenderManager manager) {
      super(manager, new ModelDeviantGolem(), 0.5F);
   }

   protected void preRenderCallback(EntityDeviantGolem entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityDeviantGolem entity) {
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

   protected void applyRotations(EntityDeviantGolem entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
      if ((double)entityLiving.field_70721_aZ >= 0.01) {
         float f = 13.0F;
         float f1 = entityLiving.field_184619_aG - entityLiving.field_70721_aZ * (1.0F - partialTicks) + 6.0F;
         float f2 = (Math.abs(f1 % 13.0F - 6.5F) - 3.25F) / 3.25F;
         GlStateManager.func_179114_b(6.5F * f2, 0.0F, 0.0F, 1.0F);
      }

   }
}
