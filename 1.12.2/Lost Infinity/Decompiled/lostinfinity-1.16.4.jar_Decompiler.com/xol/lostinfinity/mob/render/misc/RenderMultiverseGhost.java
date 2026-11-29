package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityMultiverseGhost;
import xol.lostinfinity.mob.layer.LayerHeldItemOffset;
import xol.lostinfinity.mob.model.ModelMultiverseGhost;

public class RenderMultiverseGhost extends RenderLiving<EntityMultiverseGhost> {
   public RenderMultiverseGhost(RenderManager manager) {
      super(manager, new ModelMultiverseGhost(), 0.5F);
      this.func_177094_a(new LayerHeldItemOffset(this) {
         protected void offsetItem(EntityLivingBase entityLivingBase, ItemStack itemStack, ItemCameraTransforms.TransformType transformType, EnumHandSide handSide) {
            EntityMultiverseGhost ghost = (EntityMultiverseGhost)entityLivingBase;
            ghost.getPose().offsetItem();
         }
      });
   }

   protected ResourceLocation getEntityTexture(EntityMultiverseGhost entity) {
      return entity.getSkinForMyCopy();
   }
}
