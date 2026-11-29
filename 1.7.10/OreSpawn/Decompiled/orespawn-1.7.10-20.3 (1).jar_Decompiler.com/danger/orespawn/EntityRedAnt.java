package danger.orespawn;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityRedAnt extends EntityAnt {
   int attack_delay = 20;

   public EntityRedAnt(World par1World) {
      super(par1World);
      this.func_70105_a(0.2F, 0.2F);
      this.moveSpeed = (double)0.2F;
      this.field_70728_aV = 1;
      this.func_70661_as().func_75491_a(true);
      this.field_70714_bg.func_75776_a(0, new EntityAIPanic(this, (double)1.4F));
      this.field_70714_bg.func_75776_a(1, new EntityAIAttackOnCollide(this, EntityPlayer.class, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIWanderALot(this, 10, (double)1.0F));
      if (OreSpawnMain.PlayNicely == 0) {
         this.field_70715_bh.func_75776_a(1, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 4, true));
      }

   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
   }

   public int mygetMaxHealth() {
      return 2;
   }

   public boolean func_70652_k(Entity par1Entity) {
      if (OreSpawnMain.OreSpawnRand.nextInt(15) != 0) {
         return false;
      } else if (this.field_70170_p.field_73013_u == EnumDifficulty.PEACEFUL) {
         return false;
      } else {
         boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), 1.0F);
         return var4;
      }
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
            if (par1EntityPlayer.field_71093_bK != OreSpawnMain.DimensionID2) {
               MinecraftServer.func_71276_C().func_71203_ab().transferPlayerToDimension((EntityPlayerMP)par1EntityPlayer, OreSpawnMain.DimensionID2, new OreSpawnTeleporter(MinecraftServer.func_71276_C().func_71218_a(OreSpawnMain.DimensionID2), OreSpawnMain.DimensionID2, this.field_70170_p));
            } else {
               MinecraftServer.func_71276_C().func_71203_ab().transferPlayerToDimension((EntityPlayerMP)par1EntityPlayer, 0, new OreSpawnTeleporter(MinecraftServer.func_71276_C().func_71218_a(0), 0, this.field_70170_p));
            }

            return true;
         }
      }
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70128_L) {
         if (this.attack_delay > 0) {
            --this.attack_delay;
         }

         if (this.attack_delay <= 0) {
            this.attack_delay = 20;
            if (this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
               if (OreSpawnMain.PlayNicely == 0) {
                  EntityLivingBase e = this.field_70170_p.func_72856_b(this, (double)1.5F);
                  if (e != null) {
                     this.func_70652_k(e);
                  }

               }
            }
         }
      }
   }
}
