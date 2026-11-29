package xol.lostinfinity.projectile.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.mob.model.deviant.ModelDeviantEvokerFangs;
import xol.lostinfinity.projectile.entity.EntityDeviantEvokerFangs;

@SideOnly(Side.CLIENT)
public class RenderDeviantEvokerFangs extends Render<EntityDeviantEvokerFangs> {
   private static final ResourceLocation EVOKER_ILLAGER_FANGS = new ResourceLocation("lostinfinity:textures/projectiles/deviantevokerfangs.png");
   private final ModelDeviantEvokerFangs model = new ModelDeviantEvokerFangs();

   public RenderDeviantEvokerFangs(RenderManager p_i47208_1_) {
      super(p_i47208_1_);
   }

   public void doRender(EntityDeviantEvokerFangs entity, double x, double y, double z, float entityYaw, float partialTicks) {
      float f = entity.getAnimationProgress(partialTicks);
      if (f != 0.0F) {
         float f1 = 2.0F;
         if (f > 0.9F) {
            f1 = (float)((double)f1 * (((double)1.0F - (double)f) / (double)0.1F));
         }

         GlStateManager.func_179094_E();
         GlStateManager.func_179129_p();
         GlStateManager.func_179141_d();
         this.func_180548_c(entity);
         GlStateManager.func_179109_b((float)x, (float)y, (float)z);
         GlStateManager.func_179114_b(90.0F - entity.field_70177_z, 0.0F, 1.0F, 0.0F);
         GlStateManager.func_179152_a(-f1, -f1, f1);
         float f2 = 0.03125F;
         GlStateManager.func_179109_b(0.0F, -0.626F, 0.0F);
         this.model.func_78088_a(entity, f, 0.0F, 0.0F, entity.field_70177_z, entity.field_70125_A, 0.03125F);
         GlStateManager.func_179121_F();
         GlStateManager.func_179089_o();
         super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
      }

   }

   protected ResourceLocation getEntityTexture(EntityDeviantEvokerFangs entity) {
      return EVOKER_ILLAGER_FANGS;
   }
}
