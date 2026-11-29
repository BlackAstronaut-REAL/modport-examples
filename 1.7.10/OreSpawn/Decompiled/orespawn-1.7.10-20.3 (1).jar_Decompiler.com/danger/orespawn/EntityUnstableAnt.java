package danger.orespawn;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class EntityUnstableAnt extends EntityAnt {
   public EntityUnstableAnt(World par1World) {
      super(par1World);
      this.func_70105_a(0.1F, 0.1F);
      this.field_70728_aV = 0;
      this.func_70661_as().func_75491_a(true);
      this.field_70714_bg.func_75776_a(0, new EntityAIPanic(this, (double)1.4F));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIWanderALot(this, 9, (double)1.0F));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.0F);
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      if (par1EntityPlayer == null) {
         return false;
      } else if (!(par1EntityPlayer instanceof EntityPlayerMP)) {
         return false;
      } else {
         ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
         if (var2 != null && var2.field_77994_a <= 0) {
            par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            var2 = null;
         }

         if (var2 != null) {
            return false;
         } else {
            if (par1EntityPlayer.field_71093_bK != OreSpawnMain.DimensionID4) {
               MinecraftServer.func_71276_C().func_71203_ab().transferPlayerToDimension((EntityPlayerMP)par1EntityPlayer, OreSpawnMain.DimensionID4, new OreSpawnTeleporter(MinecraftServer.func_71276_C().func_71218_a(OreSpawnMain.DimensionID4), OreSpawnMain.DimensionID4, this.field_70170_p));
            } else {
               MinecraftServer.func_71276_C().func_71203_ab().transferPlayerToDimension((EntityPlayerMP)par1EntityPlayer, 0, new OreSpawnTeleporter(MinecraftServer.func_71276_C().func_71218_a(0), 0, this.field_70170_p));
            }

            return true;
         }
      }
   }
}
