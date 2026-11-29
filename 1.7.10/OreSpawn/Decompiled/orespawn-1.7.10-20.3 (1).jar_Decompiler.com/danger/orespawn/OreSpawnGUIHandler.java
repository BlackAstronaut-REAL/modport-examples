package danger.orespawn;

import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class OreSpawnGUIHandler implements IGuiHandler {
   public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
      TileEntity tileEntity = world.func_147438_o(x, y, z);
      switch (ID) {
         case 0:
            if (tileEntity instanceof TileEntityCrystalFurnace) {
               return new ContainerCrystalFurnace(player.field_71071_by, (TileEntityCrystalFurnace)tileEntity);
            }
         default:
            return null;
         case 1:
            return new ContainerCrystalWorkbench(player.field_71071_by, world, x, y, z);
      }
   }

   public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
      TileEntity tileEntity = world.func_147438_o(x, y, z);
      switch (ID) {
         case 0:
            if (tileEntity instanceof TileEntityCrystalFurnace) {
               return new CrystalFurnaceGUI(player.field_71071_by, (TileEntityCrystalFurnace)tileEntity);
            }
         default:
            return null;
         case 1:
            return new CrystalWorkbenchGUI(player.field_71071_by, world, x, y, z);
      }
   }
}
