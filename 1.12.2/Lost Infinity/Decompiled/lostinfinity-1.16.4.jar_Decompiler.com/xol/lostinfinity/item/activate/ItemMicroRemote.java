package xol.lostinfinity.item.activate;

import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockRemoteControl;
import xol.lostinfinity.block.tileentity.TileEntityRemoteControl;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemRemoteControl;
import xol.lostinfinity.projectile.entity.EntityMicroRocket;

public class ItemMicroRemote extends ItemRemoteControl {
   private static final int GROUP_RADIUS = 20;
   private static final int TARGETING_RADIUS = 30;

   public ItemMicroRemote(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_AUXMATS);
   }

   @Nullable
   public BlockRemoteControl getControlBlock() {
      return (BlockRemoteControl)BlockInit.microRocket;
   }

   public void tickEffect(TileEntityRemoteControl te, World world, BlockPos pos, EntityPlayer owner) {
      if (!world.field_72995_K && te.getExisted() % 60 == 0) {
         boolean toShoot = false;

         for(EntityLivingBase target : (ArrayList)world.func_72872_a(EntityLivingBase.class, new AxisAlignedBB((double)(pos.func_177958_n() - 30), (double)pos.func_177956_o(), (double)(pos.func_177952_p() - 30), (double)(pos.func_177958_n() + 30), (double)(pos.func_177956_o() + 30), (double)(pos.func_177952_p() + 30)))) {
            if (!target.func_110124_au().equals(owner.func_110124_au())) {
               toShoot = true;
               break;
            }
         }

         if (toShoot) {
            for(BlockPos blockPos : BlockPos.func_177980_a(pos.func_177982_a(-20, -10, -20), pos.func_177982_a(20, 20, 20))) {
               if (world.func_180495_p(blockPos).func_177230_c() == BlockInit.microRocket) {
                  EntityMicroRocket shot2 = new EntityMicroRocket(world, (double)blockPos.func_177958_n() + (double)0.5F, (double)blockPos.func_177956_o() + (double)1.5F, (double)blockPos.func_177952_p() + (double)0.5F);
                  shot2.setThrower(owner);
                  shot2.setTargetingHeight(pos.func_177956_o());
                  world.func_72838_d(shot2);
                  world.func_184133_a((EntityPlayer)null, blockPos, SoundInit.MISSILE_LAUNCH, SoundCategory.BLOCKS, 1.0F, 0.7F + world.field_73012_v.nextFloat() * 0.6F);
               }
            }
         }
      }

   }

   public void toggleEffect(TileEntityRemoteControl te, World worldIn, BlockPos checkpos, EntityPlayer owner, boolean active) {
   }
}
