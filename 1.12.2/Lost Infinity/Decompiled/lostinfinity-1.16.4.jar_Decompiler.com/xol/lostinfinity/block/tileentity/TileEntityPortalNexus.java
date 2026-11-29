package xol.lostinfinity.block.tileentity;

import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.BlockInit;

public class TileEntityPortalNexus extends TileEntity implements ITickable {
   private boolean active = false;
   private ArrayList<BlockPos> nodePositions = null;
   private double growth = 0.05;
   private static final double maxGrowth = (double)20.0F;
   private static final double growthSpeed = 0.1;
   private float rotation = 0.0F;
   private static final double rotationSpeed = (double)0.2F;

   public void func_73660_a() {
      if (this.field_145850_b.func_180495_p(this.func_174877_v()).equals(BlockInit.portalNexus.func_176203_a(1))) {
         this.active = true;
      } else {
         this.active = false;
         this.growth = 0.05;
         this.rotation = 0.0F;
      }

      this.rotation = (float)((double)this.rotation + (double)0.2F);
      if (this.growth <= (double)20.0F) {
         this.growth += 0.1;
      }

   }

   public boolean isActive() {
      return this.active;
   }

   public boolean shouldRenderInPass(int pass) {
      return true;
   }

   public AxisAlignedBB getRenderBoundingBox() {
      AxisAlignedBB bb = INFINITE_EXTENT_AABB;
      return bb;
   }

   @SideOnly(Side.CLIENT)
   public double func_145833_n() {
      return (double)65536.0F;
   }

   public void addNodePos(BlockPos pos) {
      if (this.nodePositions == null) {
         this.nodePositions = new ArrayList();
      }

      if (!this.nodePositions.contains(pos)) {
         this.nodePositions.add(pos);
      }

      if (this.nodePositions.size() >= 4) {
         this.field_145850_b.func_175656_a(this.func_174877_v(), BlockInit.portalNexus.func_176203_a(1));
      }

   }

   public double getGrowth() {
      return this.growth;
   }

   public float getRotation() {
      return this.rotation;
   }
}
