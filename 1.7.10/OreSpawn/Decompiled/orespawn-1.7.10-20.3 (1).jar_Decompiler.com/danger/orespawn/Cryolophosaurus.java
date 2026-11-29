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

public class Cryolophosaurus extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.25F;

   public Cryolophosaurus(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 10;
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
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Cryolophosaurus_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Cryolophosaurus_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Cryolophosaurus_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   protected String func_70639_aQ() {
      return this.field_70146_Z.nextInt(6) == 0 ? "orespawn:cryo_living" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:cryo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:cryo_death";
   }

   protected float func_70599_aP() {
      return 0.75F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      int i = this.field_70170_p.field_73012_v.nextInt(10);
      if (i == 0) {
         return Items.field_151076_bf;
      } else if (i == 1) {
         return OreSpawnMain.UraniumNugget;
      } else {
         return i == 2 ? OreSpawnMain.TitaniumNugget : null;
      }
   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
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
      } else if (par1EntityLiving instanceof Alosaurus) {
         return false;
      } else if (par1EntityLiving instanceof TRex) {
         return false;
      } else if (par1EntityLiving instanceof Cryolophosaurus) {
         return false;
      } else if (par1EntityLiving instanceof Ghost) {
         return false;
      } else if (par1EntityLiving instanceof GhostSkelly) {
         return false;
      } else if (par1EntityLiving instanceof CaveFisher) {
         return false;
      } else if (par1EntityLiving instanceof GammaMetroid) {
         return false;
      } else if (par1EntityLiving instanceof EntityButterfly) {
         return false;
      } else if (par1EntityLiving instanceof Firefly) {
         return false;
      } else if (par1EntityLiving instanceof EntityMosquito) {
         return false;
      } else if (par1EntityLiving instanceof RockBase) {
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
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)9.0F, (double)2.0F, (double)9.0F));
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
      } else {
         return !this.field_70170_p.func_72935_r() || !(this.field_70163_u > (double)50.0F);
      }
   }
}
