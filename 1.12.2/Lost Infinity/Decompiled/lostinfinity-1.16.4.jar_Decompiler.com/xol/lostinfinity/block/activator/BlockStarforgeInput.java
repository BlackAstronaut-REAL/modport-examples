package xol.lostinfinity.block.activator;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockStarforgeInput extends BlockBasic {
   public BlockStarforgeInput(String name) {
      super(name, Material.field_151576_e);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         int xpos = 13;
         int freeX = 0;
         boolean freespot = false;

         for(int var16 = 13; var16 <= 15; ++var16) {
            BlockPos checkPos = new BlockPos(pos.func_177982_a(var16, 9, -5));
            IBlockState checkState = worldIn.func_180495_p(checkPos);
            if (checkState.func_177230_c().equals(Blocks.field_150356_k) || checkState.func_177230_c().equals(Blocks.field_150353_l)) {
               freespot = true;
               freeX = var16;
            }
         }

         if (freespot) {
            Item resultFromHeld = this.returnItem(playerIn.func_184586_b(hand).func_77973_b());
            if (resultFromHeld != null) {
               worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187652_bv, SoundCategory.MASTER, 2.0F, worldIn.field_73012_v.nextFloat() + 0.5F);
               if (!worldIn.field_72995_K) {
                  BlockPos dropPos = new BlockPos(pos.func_177963_a((double)6.5F, (double)4.0F, (double)-6.0F));
                  EntityItem dropIngot = new EntityItem(worldIn, (double)dropPos.func_177958_n(), (double)dropPos.func_177956_o(), (double)dropPos.func_177952_p(), new ItemStack(resultFromHeld));
                  dropIngot.field_70159_w = (double)0.0F;
                  dropIngot.field_70181_x = (double)0.0F;
                  dropIngot.field_70179_y = (double)0.0F;
                  worldIn.func_72838_d(dropIngot);
                  if (worldIn.field_73012_v.nextInt(8) == 0) {
                     worldIn.func_175656_a(pos.func_177982_a(freeX, 9, -5), BlockInit.slagDeposit.func_176223_P());
                  }
               }

               playerIn.func_184586_b(hand).func_190918_g(1);
            }
         } else if (!worldIn.field_72995_K) {
            playerIn.func_145747_a(new TextComponentString(TextFmt.Red + "The forge is clogged. Clear it out with carbonic acid."));
         }
      }

      return true;
   }

   private Item returnItem(Item held) {
      if (held.equals(ItemInit.emberium)) {
         return ItemInit.emberiumIngot;
      } else if (held.equals(ItemInit.noxerium)) {
         return ItemInit.noxeriumIngot;
      } else if (held.equals(ItemInit.incadium)) {
         return ItemInit.incadiumIngot;
      } else if (held.equals(ItemInit.hextorium)) {
         return ItemInit.hextoriumIngot;
      } else if (held.equals(ItemInit.kylaxium)) {
         return ItemInit.kylaxiumIngot;
      } else if (held.equals(ItemInit.vellorium)) {
         return ItemInit.velloriumIngot;
      } else if (held.equals(ItemInit.xerovium)) {
         return ItemInit.xeroviumIngot;
      } else if (held.equals(ItemInit.phytrosium)) {
         return ItemInit.phytrosiumIngot;
      } else if (held.equals(ItemInit.detherium)) {
         return ItemInit.detheriumIngot;
      } else if (held.equals(ItemInit.olysium)) {
         return ItemInit.olysiumIngot;
      } else if (held.equals(ItemInit.astrallium)) {
         return ItemInit.astralliumIngot;
      } else {
         return held.equals(ItemInit.crystonium) ? ItemInit.crystoniumIngot : null;
      }
   }
}
