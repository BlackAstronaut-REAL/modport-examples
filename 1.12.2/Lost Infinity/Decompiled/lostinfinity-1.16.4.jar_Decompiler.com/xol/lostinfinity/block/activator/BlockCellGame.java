package xol.lostinfinity.block.activator;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.misc.EntityCellGameMerchant;

public class BlockCellGame extends BlockBasic {
   public BlockCellGame(String name) {
      super(name);
      this.func_149715_a(1.0F);
   }

   private boolean validInput1(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.clovinitePowerBank) && stack.func_190916_E() >= 4;
   }

   private boolean validInput2(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.reinforcedBlade);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput1(playerIn.func_184586_b(hand))) {
            if (!worldIn.field_72995_K) {
               Random rand = worldIn.field_73012_v;
               int radius = 10;
               AxisAlignedBB checkBox = new AxisAlignedBB(pos.func_177982_a(-radius, -radius, -radius), pos.func_177982_a(radius, radius, radius));

               for(EntityCellGameMerchant merch : worldIn.func_72872_a(EntityCellGameMerchant.class, checkBox)) {
                  ((WorldServer)worldIn).func_175739_a(EnumParticleTypes.PORTAL, merch.field_70165_t, merch.field_70163_u, merch.field_70161_v, 5, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
                  merch.func_70106_y();
               }

               worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187620_cL, SoundCategory.MASTER, 1.0F, 1.0F);
               EntityCellGameMerchant newMerchant = new EntityCellGameMerchant(worldIn);
               newMerchant.func_70107_b((double)pos.func_177958_n(), (double)pos.func_177956_o() + (double)1.5F, (double)pos.func_177952_p());
               newMerchant.func_70606_j(420.0F);
               ((WorldServer)worldIn).func_175739_a(EnumParticleTypes.PORTAL, newMerchant.field_70165_t, newMerchant.field_70163_u, newMerchant.field_70161_v, 8, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
               newMerchant.setCellPositions(pos, radius, worldIn, playerIn);
               worldIn.func_72838_d(newMerchant);
            }

            playerIn.func_184586_b(hand).func_190918_g(4);
         }

         if (this.validInput2(playerIn.func_184586_b(hand))) {
            if (!worldIn.field_72995_K) {
               Random rand = worldIn.field_73012_v;
               int radius = 10;
               AxisAlignedBB checkBox = new AxisAlignedBB(pos.func_177982_a(-radius, -radius, -radius), pos.func_177982_a(radius, radius, radius));

               for(EntityCellGameMerchant merch : worldIn.func_72872_a(EntityCellGameMerchant.class, checkBox)) {
                  ((WorldServer)worldIn).func_175739_a(EnumParticleTypes.PORTAL, merch.field_70165_t, merch.field_70163_u, merch.field_70161_v, 5, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
                  merch.func_70106_y();
               }

               worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187620_cL, SoundCategory.MASTER, 1.0F, 1.0F);
               EntityCellGameMerchant newMerchant = new EntityCellGameMerchant(worldIn);
               newMerchant.func_70107_b((double)pos.func_177958_n(), (double)pos.func_177956_o() + (double)1.5F, (double)pos.func_177952_p());
               newMerchant.func_70606_j(69.0F);
               ((WorldServer)worldIn).func_175739_a(EnumParticleTypes.PORTAL, newMerchant.field_70165_t, newMerchant.field_70163_u, newMerchant.field_70161_v, 8, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + rand.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
               newMerchant.setCellPositions(pos, radius, worldIn, playerIn);
               worldIn.func_72838_d(newMerchant);
            }

            playerIn.func_184586_b(hand).func_190918_g(1);
         }
      }

      return true;
   }
}
