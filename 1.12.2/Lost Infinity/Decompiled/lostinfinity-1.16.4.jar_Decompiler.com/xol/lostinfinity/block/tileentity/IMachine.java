package xol.lostinfinity.block.tileentity;

import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;

public interface IMachine {
   default ArrayList<IMachine> getConnectedMachines(TileEntity te, ArrayList<IMachine> machines) {
      if (machines == null) {
         machines = new ArrayList();
      }

      if (machines.contains(this)) {
         return machines;
      } else {
         machines.add(this);

         for(BlockPos checkPos : BlockPos.func_177980_a(te.func_174877_v().func_177982_a(-1, -1, -1), te.func_174877_v().func_177982_a(1, 1, 1))) {
            if (!checkPos.equals(te.func_174877_v())) {
               TileEntity checkTe = te.func_145831_w().func_175625_s(checkPos);
               if (checkTe != null && checkTe instanceof IMachine) {
                  IMachine newMachine = (IMachine)checkTe;
                  if (!machines.contains(newMachine)) {
                     machines.addAll(newMachine.getConnectedMachines(checkTe, machines));
                  }
               }
            }
         }

         return machines;
      }
   }

   default boolean getPowered() {
      return false;
   }
}
