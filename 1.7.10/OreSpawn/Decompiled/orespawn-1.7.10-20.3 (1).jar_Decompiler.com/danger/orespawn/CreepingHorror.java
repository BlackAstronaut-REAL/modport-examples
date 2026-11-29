package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class CreepingHorror extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.25F;

   public CreepingHorror(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.5F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 5;
      this.field_70174_ab = 10;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIPanic(this, (double)1.35F));
      this.field_70714_bg.func_75776_a(2, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(3, new MyEntityAIWanderALot(this, 10, (double)1.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(5, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
      this.TargetSorter = new GenericTargetSorter(this);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.CreepingHorror_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.CreepingHorror_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.CreepingHorror_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (!this.func_104002_bU()) {
         long t = this.field_70170_p.func_72820_D();
         t %= 24000L;
         if (t <= 11000L) {
            if (this.field_70170_p.field_73012_v.nextInt(500) == 1) {
               this.func_70106_y();
            }

         }
      }
   }

   protected String func_70639_aQ() {
      return "orespawn:creepinghorror_living";
   }

   protected String func_70621_aR() {
      return "orespawn:creepinghorror_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:creepinghorror_dead";
   }

   protected float func_70599_aP() {
      return 0.65F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      int i = this.field_70170_p.field_73012_v.nextInt(3);
      if (i == 0) {
         return Items.field_151078_bh;
      } else {
         return i == 1 ? Items.field_151103_aS : Items.field_151007_F;
      }
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73012_v.nextInt(5) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70661_as().func_75497_a(e, (double)1.25F);
               if (this.func_70068_e(e) < (double)5.0F && (this.field_70146_Z.nextInt(12) == 0 || this.field_70146_Z.nextInt(14) == 1)) {
                  this.func_70652_k(e);
               }
            }
         }

      }
   }

   private boolean isSuitableTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof CreepingHorror) {
         return false;
      } else if (par1EntityLiving instanceof RockBase) {
         return false;
      } else if (par1EntityLiving instanceof EnderReaper) {
         return false;
      } else if (par1EntityLiving instanceof LeafMonster) {
         return false;
      } else if (par1EntityLiving instanceof Dragon) {
         return false;
      } else if (par1EntityLiving instanceof TerribleTerror) {
         return false;
      } else if (par1EntityLiving instanceof LurkingTerror) {
         return false;
      } else if (par1EntityLiving instanceof PitchBlack) {
         return false;
      } else if (par1EntityLiving instanceof Firefly) {
         return false;
      } else if (par1EntityLiving instanceof Island) {
         return false;
      } else if (par1EntityLiving instanceof IslandToo) {
         return false;
      } else {
         if (par1EntityLiving instanceof EntityPlayer) {
            EntityPlayer p = (EntityPlayer)par1EntityLiving;
            if (p.field_71075_bZ.field_75098_d) {
               return false;
            }
         }

         return true;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)16.0F, (double)4.0F, (double)16.0F));
         Collections.sort(var5, this.TargetSorter);
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;

         while(var2.hasNext()) {
            var3 = (Entity)var2.next();
            var4 = (EntityLivingBase)var3;
            if (this.isSuitableTarget(var4, false)) {
               return var4;
            }
         }

         return null;
      }
   }

   public boolean func_70601_bi() {
      if (!this.func_70814_o()) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         return this.field_70170_p.field_73011_w.field_76574_g == OreSpawnMain.DimensionID6 || !(this.field_70163_u > (double)15.0F);
      }
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else {
         return this.field_70170_p.func_72935_r();
      }
   }
}
