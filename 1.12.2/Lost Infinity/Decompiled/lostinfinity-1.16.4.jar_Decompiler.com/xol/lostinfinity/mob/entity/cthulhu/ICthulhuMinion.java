package xol.lostinfinity.mob.entity.cthulhu;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;

public interface ICthulhuMinion {
   void setOwner(EntityCthulhu var1);

   EntityCthulhu getOwner();

   default void write(NBTTagCompound tag) {
      if (this.getOwner() != null) {
         tag.func_186854_a("owner", this.getOwner().func_110124_au());
      }

   }

   default void read(NBTTagCompound tag, Entity minion) {
      if (!minion.field_70170_p.field_72995_K) {
         UUID uuid = tag.func_186857_a("owner");
         if (uuid != null) {
            Entity entity = minion.field_70170_p.func_73046_m().func_175576_a(uuid);
            if (entity instanceof EntityCthulhu) {
               this.setOwner((EntityCthulhu)entity);
               this.getOwner().registerMinion(minion);
            }

         }
      }
   }
}
