package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.ICustomHoldPose;
import xol.lostinfinity.item.classify.IHotbarTick;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.mob.entity.misc.EntityStormBomb;

public class ItemStormBauble extends Item implements IHotbarTick, ICustomHoldPose {
   public ItemStormBauble(String regName) {
      this.func_77637_a(TabsInit.TAB_AUXWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
   }

   public void hotbarTick(EntityPlayer player, int slot, ItemStack stack) {
      World world = player.field_70170_p;
      double pushRadius = (double)5.0F;
      double bombRadius = (double)8.0F;
      if (!world.field_72995_K && player.field_70173_aa - player.func_142013_aG() < 120 && player.func_142013_aG() != 0) {
         AxisAlignedBB checkBox = new AxisAlignedBB(player.func_180425_c().func_177963_a(-pushRadius, -pushRadius, -pushRadius), player.func_180425_c().func_177963_a(pushRadius, pushRadius, pushRadius));

         for(EntityLivingBase entity : world.func_72872_a(EntityLivingBase.class, checkBox)) {
            if (!entity.func_110124_au().equals(player.func_110124_au()) && (!(entity instanceof IEntityOwnable) || !((IEntityOwnable)entity).func_184753_b().equals(player.func_110124_au())) && !(entity instanceof EntityImmaterial)) {
               Vec3d dir = entity.func_174791_d().func_178788_d(player.func_174791_d());
               dir.func_72432_b();
               entity.func_70024_g(dir.field_72450_a / (double)10.0F, dir.field_72448_b / (double)10.0F + 0.1, dir.field_72449_c / (double)10.0F);
               entity.field_70133_I = true;
            }
         }

         if (player.field_70173_aa % 5 == 0) {
            double angle = world.field_73012_v.nextDouble() * Math.PI * (double)2.0F;
            double x = Math.cos(angle) * bombRadius + player.field_70165_t;
            double z = Math.sin(angle) * bombRadius + player.field_70161_v;
            double y = player.field_70163_u + (double)(player.field_70131_O / 2.0F) + (double)1.0F;
            EntityStormBomb bomb = new EntityStormBomb(world);
            bomb.setCreator(player.func_110124_au());
            bomb.func_70107_b(x, y, z);
            world.func_72838_d(bomb);
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Light_Purple + "While in the hotbar, if you've taken damage recently:");
      tooltip.add(TextFmt.Gold + "Create storm bombs that deal 50% health true damage around you.");
      tooltip.add(TextFmt.Gold + "Push living entities away.");
   }
}
