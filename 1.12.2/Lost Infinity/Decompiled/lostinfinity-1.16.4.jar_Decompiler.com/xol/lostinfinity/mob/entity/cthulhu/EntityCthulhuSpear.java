package xol.lostinfinity.mob.entity.cthulhu;

import com.google.common.base.Optional;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.common.lostinfinity;
import xol.lostinfinity.common.packets.serverbound.PacketCthulhuBarrier;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.item.basics.ItemChanneling;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.math.LMath;

public class EntityCthulhuSpear extends EntityImmaterial {
   private static final DataParameter<Optional<UUID>> OWNER;
   private EntityPlayer owner;
   private double laserDistance;
   private int barrierTick;

   public EntityCthulhuSpear(World worldIn) {
      super(worldIn);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.getOwner() == null) {
         this.func_70106_y();
      } else {
         this.updatePosition();
         if (!this.field_70170_p.field_72995_K) {
            if (this.getOwner().func_184614_ca().func_77973_b() != ItemInit.cthulhuSpear || !ItemChanneling.isChanneling(this.getOwner(), this.getOwner().func_184614_ca())) {
               this.func_70106_y();
            }
         } else {
            Vec3d normVec = this.getOwner().func_70040_Z();
            Vec3d laserEnd = this.getOwner().func_174824_e(1.0F);
            double accumDist = (double)0.0F;
            double safeDistance = (double)256.0F;
            int closest = -1;

            for(int i = 0; i < 100; ++i) {
               for(EntityCthulhu cthulhu : EntityCthulhu.CTHULHUS.values()) {
                  if (cthulhu.isBarrierActive() && cthulhu.getPhase() == 2) {
                     double x = cthulhu.field_70165_t - laserEnd.field_72450_a;
                     double z = cthulhu.field_70161_v - laserEnd.field_72449_c;
                     double d = LMath.fastSqrt(x * x + z * z) - (double)48.0F;
                     if (d < safeDistance) {
                        closest = cthulhu.func_145782_y();
                        safeDistance = d;
                     }
                  }
               }

               accumDist += safeDistance;
               if (safeDistance < (double)0.25F || accumDist > (double)256.0F) {
                  break;
               }

               laserEnd = laserEnd.func_178787_e(normVec.func_186678_a(safeDistance));
               safeDistance = (double)256.0F;
            }

            if (accumDist < (double)256.0F) {
               this.laserDistance = accumDist;
               ++this.barrierTick;
               if (this.barrierTick == 40 && closest != -1) {
                  lostinfinity.instance.packetHandler.sendServerBasicPacket(new PacketCthulhuBarrier(5, 100, closest));
               }
            } else {
               this.laserDistance = (double)256.0F;
               this.barrierTick = 0;
            }
         }

      }
   }

   protected void func_82167_n(Entity entityIn) {
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(OWNER, Optional.absent());
   }

   public void setOwner(EntityPlayer player) {
      this.owner = player;
      this.field_70180_af.func_187227_b(OWNER, Optional.of(player.func_110124_au()));
   }

   public EntityPlayer getOwner() {
      if (this.owner == null) {
         Optional<UUID> uuidOptional = (Optional)this.field_70180_af.func_187225_a(OWNER);
         if (uuidOptional.isPresent()) {
            this.owner = this.field_70170_p.func_152378_a((UUID)uuidOptional.get());
         }
      }

      return this.owner;
   }

   public void updatePosition() {
      Vec3d dir = this.getOwner().func_70040_Z().func_186678_a((double)3.0F);
      this.func_70107_b(this.getOwner().field_70165_t + dir.field_72450_a, this.getOwner().field_70163_u + dir.field_72448_b, this.getOwner().field_70161_v + dir.field_72449_c);
   }

   public double getLaserDistance() {
      return this.laserDistance;
   }

   static {
      OWNER = EntityDataManager.func_187226_a(EntityCthulhuSpear.class, DataSerializers.field_187203_m);
   }
}
