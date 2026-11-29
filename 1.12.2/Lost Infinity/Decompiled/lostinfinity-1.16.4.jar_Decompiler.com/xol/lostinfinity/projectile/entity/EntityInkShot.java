package xol.lostinfinity.projectile.entity;

import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockInkable;
import xol.lostinfinity.mob.entity.contest.controller.EntityControllerInkBattle;
import xol.lostinfinity.util.coordinates.ContestCoordinates;

public class EntityInkShot extends EntityBaseThrowable {
   public EntityInkShot(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityInkShot(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityInkShot(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72313_a == Type.BLOCK) {
            if (this.field_70192_c != null) {
               BlockPos pos = result.func_178782_a();
               if (this.field_70170_p.func_180495_p(pos).func_177230_c() instanceof BlockInkable) {
                  Iterator var3 = this.field_70170_p.func_72872_a(EntityControllerInkBattle.class, ContestCoordinates.inkBattleControllerAABB()).iterator();
                  if (var3.hasNext()) {
                     EntityControllerInkBattle controller = (EntityControllerInkBattle)var3.next();
                     controller.inkBlock(this.field_70192_c.func_110124_au(), pos);
                  }
               }
            }
         } else if (result.field_72308_g != null && result.field_72308_g instanceof EntityPlayer) {
            Iterator var5 = this.field_70170_p.func_72872_a(EntityControllerInkBattle.class, ContestCoordinates.inkBattleControllerAABB()).iterator();
            if (var5.hasNext()) {
               EntityControllerInkBattle controller = (EntityControllerInkBattle)var5.next();
               controller.inkPlayer((EntityPlayer)result.field_72308_g);
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.08F;
   }
}
