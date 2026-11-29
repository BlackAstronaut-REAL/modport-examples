package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.math.LMath;

public class EntityCreepingVineArrow extends EntityBaseThrowable {
   private static final int POD_COUNT = 20;

   public EntityCreepingVineArrow(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         switch (result.field_72313_a) {
            case BLOCK:
               this.spawnPods();
               break;
            case ENTITY:
               if (result.field_72308_g == this.field_70192_c) {
                  return;
               }

               this.spawnPods();
         }

      }
   }

   private void spawnPods() {
      this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.SPLAT_EXPLODE, SoundCategory.PLAYERS, 1.5F, 1.0F);

      for(int i = 0; i < 20; ++i) {
         EntityCreepingVinePod pod = new EntityCreepingVinePod(this.field_70170_p);
         pod.setThrower(this.field_70192_c);
         pod.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         Vec3d randDir = LMath.fastNormalize(new Vec3d((double)this.field_70146_Z.nextFloat() - (double)0.5F, (double)this.field_70146_Z.nextFloat() - (double)0.5F, (double)this.field_70146_Z.nextFloat() - (double)0.5F));
         pod.setInitDirection(randDir);
         pod.func_70186_c(randDir.field_72450_a, randDir.field_72448_b, randDir.field_72449_c, 0.25F, 0.0F);
         this.field_70170_p.func_72838_d(pod);
      }

      this.func_70106_y();
   }
}
