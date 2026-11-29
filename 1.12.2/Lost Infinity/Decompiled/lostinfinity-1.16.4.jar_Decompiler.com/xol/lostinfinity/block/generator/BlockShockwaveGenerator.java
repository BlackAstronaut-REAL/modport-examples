package xol.lostinfinity.block.generator;

import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class BlockShockwaveGenerator extends BlockGenerator implements IMaxAttack {
   public BlockShockwaveGenerator(String name) {
      super(name, 3.0F, Material.field_151576_e, TabsInit.TAB_BLOCKS);
   }

   public void activateGenerator(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, int power_upgrade, int efficiency_upgrade, int range_upgrade, int depth_upgrade, UUID placer_uuid) {
      for(EntityLivingBase detected_player : worldIn.func_72872_a(EntityLivingBase.class, (new AxisAlignedBB(pos)).func_72314_b((double)20.0F + (double)(range_upgrade * 8), (double)10.0F + (double)(depth_upgrade * 4), (double)20.0F + (double)(range_upgrade * 8)))) {
         if (!detected_player.func_110124_au().equals(placer_uuid) && this.is_detectable(detected_player)) {
            IMaxAttack.dealMaxHealth(playerIn, detected_player, 12 - power_upgrade * 2, 3.0F);
            if (detected_player.field_70159_w <= (double)7.0F && detected_player.field_70159_w >= (double)-7.0F && detected_player.field_70179_y <= (double)7.0F && detected_player.field_70179_y >= (double)-7.0F) {
               double xboost = Math.signum(playerIn.field_70165_t - detected_player.field_70165_t) * (double)-5.0F;

               double zboost;
               for(zboost = Math.signum(playerIn.field_70161_v - detected_player.field_70161_v) * (double)-5.0F; xboost > (double)7.0F || zboost > (double)7.0F || xboost < (double)-7.0F || zboost < (double)-7.0F; zboost *= 0.98) {
                  xboost *= 0.98;
               }

               detected_player.func_70024_g(xboost, (double)1.0F, zboost);
               detected_player.field_70133_I = true;
            }
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_190948_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Italic + "Unleashes an extremely powerful shockwave when given a Celestial Redstone.");
      tooltip.add(TextFmt.Italic + "Per Module Upgrades:");
      tooltip.add(TextFmt.Red + "NW: Power Modules | 22% Damage");
      tooltip.add(TextFmt.Aqua + "NE: Efficiency Modules | 16% Reduced Consumption");
      tooltip.add(TextFmt.Light_Purple + "SE: Depth Modules | 4 Blocks Up/Down");
      tooltip.add(TextFmt.Yellow + "SW: Range Modules | 8 Block Radius");
   }
}
