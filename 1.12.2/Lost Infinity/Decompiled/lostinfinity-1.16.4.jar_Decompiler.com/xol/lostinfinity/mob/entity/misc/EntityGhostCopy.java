package xol.lostinfinity.mob.entity.misc;

import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;

public class EntityGhostCopy extends EntityImmaterial {
   protected static final DataParameter<Optional<UUID>> COPIED_ID;
   private float ghostScale = 1.0F;
   private float ghostAlpha = 0.9F;
   private float ghostColor;
   private List<Float> ghostAngles = new ArrayList();
   private List<Integer> movementAdjustments = new ArrayList();

   public EntityGhostCopy(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.1F, 0.1F);
      this.func_184224_h(true);
      this.ghostScale = 0.5F + this.field_70146_Z.nextFloat();

      for(int i = 0; i < 9; ++i) {
         this.ghostAngles.add(this.field_70146_Z.nextFloat() - 0.5F);
         this.movementAdjustments.add(-2 + this.field_70146_Z.nextInt(5));
      }

      this.ghostColor = 0.25F + 0.5F * this.field_70146_Z.nextFloat();
   }

   public float getGhostScale() {
      return this.ghostScale;
   }

   public float getGhostAngle(int index) {
      return (Float)this.ghostAngles.get(index);
   }

   public int getMoveAdjustment(int index) {
      return (Integer)this.movementAdjustments.get(index);
   }

   public float getGhostAlpha() {
      return this.ghostAlpha;
   }

   public float getGhostColor() {
      return this.ghostColor;
   }

   @SideOnly(Side.CLIENT)
   public ResourceLocation getSkinForMyCopy() {
      EntityPlayer player = this.getCopiedPlayer();
      if (player != null) {
         AbstractClientPlayer abPlayer = (AbstractClientPlayer)player;
         return abPlayer.func_110306_p();
      } else {
         return null;
      }
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(COPIED_ID, Optional.absent());
   }

   public void setCopiedPlay(EntityPlayer player) {
      this.field_70180_af.func_187227_b(COPIED_ID, Optional.fromNullable(player.func_110124_au()));
   }

   private EntityPlayer getCopiedPlayer() {
      return ((Optional)this.field_70180_af.func_187225_a(COPIED_ID)).orNull() != null ? this.field_70170_p.func_152378_a((UUID)((Optional)this.field_70180_af.func_187225_a(COPIED_ID)).get()) : null;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa >= 12) {
            this.func_70106_y();
         }
      } else if (this.field_70173_aa % 3 == 2) {
         if (this.ghostAlpha != 0.0F) {
            this.ghostAlpha = 0.0F;
         } else {
            this.ghostAlpha = 0.2F + this.field_70146_Z.nextFloat() * (0.6F - (float)MathHelper.func_76141_d((float)(this.field_70173_aa / 2)) * 0.1F);
         }
      }

   }

   protected void func_82167_n(Entity entityIn) {
   }

   static {
      COPIED_ID = EntityDataManager.func_187226_a(EntityGhostCopy.class, DataSerializers.field_187203_m);
   }
}
