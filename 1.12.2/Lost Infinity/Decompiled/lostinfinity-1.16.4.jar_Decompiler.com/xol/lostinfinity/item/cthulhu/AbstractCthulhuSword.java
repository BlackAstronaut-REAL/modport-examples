package xol.lostinfinity.item.cthulhu;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.common.lostinfinity;
import xol.lostinfinity.common.packets.serverbound.PacketCthulhuBarrier;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhu;

public abstract class AbstractCthulhuSword extends ItemSword {
   public AbstractCthulhuSword(String regName) {
      super(ToolMaterial.DIAMOND);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      this.func_77625_d(1);
      ItemInit.ITEMS.add(this);
   }

   @SideOnly(Side.CLIENT)
   protected static void sendCthulhuPacket(int flag, int value, int entityId) {
      lostinfinity.instance.packetHandler.sendServerBasicPacket(new PacketCthulhuBarrier(flag, value, entityId));
   }

   @SideOnly(Side.CLIENT)
   protected static boolean isHittingBarrier(EntityPlayer player) {
      EntityCthulhu cthulhu = (EntityCthulhu)player.field_70170_p.field_72996_f.stream().filter((entity) -> entity instanceof EntityCthulhu).map((entity) -> (EntityCthulhu)entity).findFirst().orElse((Object)null);
      if (cthulhu == null) {
         return false;
      } else if (!cthulhu.isBarrierActive()) {
         return false;
      } else if (cthulhu.getPhase() != 3) {
         return false;
      } else {
         double distance = cthulhu.func_70011_f((double)player.func_180425_c().func_177958_n(), (double)cthulhu.func_180425_c().func_177956_o(), (double)player.func_180425_c().func_177952_p());
         return !(distance < (double)48.0F) && !(distance > (double)52.0F);
      }
   }
}
