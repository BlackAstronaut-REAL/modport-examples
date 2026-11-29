package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;

public class EntityTotemSplitter extends EntityLiving {
   private EntityPlayer owner = null;

   public EntityTotemSplitter(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
      this.func_184224_h(true);
   }

   public void setOwner(EntityPlayer play) {
      this.owner = play;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.owner != null) {
            if (this.field_70173_aa % 4 == 0) {
               for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)20.0F))) {
                  if (!near_pl.func_184812_l_() && !near_pl.equals(this.owner)) {
                     near_pl.func_70690_d(new PotionEffect(PotionInit.ULTRAHEAVY, 10, 2));
                     near_pl.func_70690_d(new PotionEffect(PotionInit.INTANGIBLE, 10));
                     near_pl.func_70690_d(new PotionEffect(PotionInit.PHASED, 10));
                  }
               }
            }

            if (this.field_70173_aa % 40 == 0) {
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.INFUSER, SoundCategory.BLOCKS, 1.5F, 0.5F + this.field_70170_p.field_73012_v.nextFloat());
            }

            if (this.field_70173_aa > 400) {
               this.func_70106_y();
            }
         } else {
            this.func_70106_y();
         }
      }

   }
}
