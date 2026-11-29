package xol.lostinfinity.mob.entity.sea;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class EntityFish extends EntitySeaCreature {
   BlockPos targetPos = null;
   private int timer = 0;
   private boolean fed = false;
   private int recentFood = 0;

   public EntityFish(World worldIn) {
      super(worldIn);
   }

   public void setTargetPos(BlockPos pos) {
      this.targetPos = pos;
      this.recentFood = 120;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         --this.recentFood;
         if (this.fed) {
            ++this.timer;
            if (this.timer >= 400) {
               this.func_145779_a(ItemInit.organicShadowMatter, 1);
               this.fed = false;
               this.targetPos = null;
               this.timer = 0;
            }
         } else {
            if (this.targetPos != null && this.recentFood > 0) {
               this.func_70605_aq().func_75642_a((double)this.targetPos.func_177958_n(), (double)this.targetPos.func_177956_o(), (double)this.targetPos.func_177952_p(), (double)2.0F);
            }

            if (this.field_70173_aa % 20 == 19 && this.recentFood > 0) {
               int radius = 3;

               for(BlockPos check : BlockPos.func_177980_a(this.func_180425_c().func_177982_a(-radius, -radius, -radius), this.func_180425_c().func_177982_a(radius, radius, radius))) {
                  if (this.field_70170_p.func_180495_p(check).func_177230_c().equals(BlockInit.fishChow)) {
                     this.field_70170_p.func_175698_g(check);
                     this.targetPos = null;
                     this.fed = true;
                     this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.FISH_EAT, SoundCategory.HOSTILE, 1.5F, 1.0F);
                     break;
                  }
               }
            }
         }
      }

   }
}
