package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.dimension.util.DimensionActivator;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.util.coordinates.ContestCoordinates;

public class EntitySkybooster extends EntityLiving {
   private float scale = 1.0F;
   private EntityPlayer owner = null;
   private int timer = 120;

   public float getMyScale() {
      return this.scale;
   }

   public EntitySkybooster(World worldIn) {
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
      if (this.scale < 3.0F) {
         this.scale += 0.05F;
      }

      if (!this.field_70170_p.field_72995_K) {
         if (this.owner != null && !this.owner.field_70128_L) {
            if (this.timer % 10 == 0) {
               this.func_184185_a(SoundEvents.field_191244_bn, 2.0F, 0.5F + this.field_70146_Z.nextFloat());
            }

            this.owner.field_70181_x = (double)2.0F;
            this.owner.field_70133_I = true;
            this.func_70634_a(this.owner.field_70165_t, this.owner.field_70163_u + (double)1.5F, this.owner.field_70161_v);
            --this.timer;
            if (this.timer == 0) {
               if (this.field_70170_p.field_73011_w.func_186058_p() != DimensionInit.grandmasterOutpost) {
                  BlockPos teleto = ContestCoordinates.grandEntryPos();
                  DimensionActivator.transferEntityWithCoords(this.owner, DimensionInit.grandmasterOutpost, (double)teleto.func_177958_n(), (double)teleto.func_177956_o(), (double)teleto.func_177952_p());
                  this.owner.func_145747_a(new TextComponentString(TextFmt.Aqua + "The Grandmaster: " + TextFmt.Gold + "Mmm, get a look at you. You'll fit right in here at the Contest of Champions."));
                  this.owner.func_145747_a(new TextComponentString(TextFmt.Aqua + "The Grandmaster: " + TextFmt.Light_Purple + "Here you can join the fun and compete to the death for our entertainment. All proceeds go to me so I can create more games."));
               }

               this.func_70106_y();
            }
         } else {
            this.func_70106_y();
         }
      } else {
         for(int i = 0; i < 2; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.LAVA, this.field_70165_t, this.field_70163_u - (double)1.5F, this.field_70161_v, (this.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)5.0F, (double)-1.0F, (this.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)5.0F, new int[0]);
         }
      }

   }
}
