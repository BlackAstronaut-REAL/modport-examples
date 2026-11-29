package xol.lostinfinity.projectile.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import xol.lostinfinity.mob.model.item.ModelIonicChakram;
import xol.lostinfinity.projectile.entity.EntityIonicChakram;

@SideOnly(Side.CLIENT)
public class RenderIonicChakram<T extends EntityIonicChakram> extends Render<T> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/3d/ionic_chakram.png");
   private ModelBase model = new ModelIonicChakram();

   public RenderIonicChakram(RenderManager renderManagerIn) {
      super(renderManagerIn);
   }

   protected ResourceLocation getEntityTexture(T entity) {
      return this.getCustomTexture(entity);
   }

   private ResourceLocation getCustomTexture(EntityIonicChakram entity) {
      return TEXTURES;
   }

   public void doRender(T entity, double x, double y, double z, float yaw, float partialTick) {
      GL11.glPushMatrix();
      this.func_110776_a(TEXTURES);
      GL11.glTranslated(x, y - (double)0.75F, z);
      GL11.glRotated(MathHelper.func_151238_b((double)(entity.field_70173_aa - 1), (double)entity.field_70173_aa, (double)partialTick) * (double)8.0F, (double)0.0F, (double)1.0F, (double)0.0F);
      this.model.func_78088_a(entity, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
      GL11.glPopMatrix();
   }
}
