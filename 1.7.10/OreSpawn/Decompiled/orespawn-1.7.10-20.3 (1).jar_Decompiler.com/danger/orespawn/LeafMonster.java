package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class LeafMonster extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.25F;

   public LeafMonster(World par1World) {
      super(par1World);
      this.func_70105_a(1.0F, 2.5F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 5;
      this.field_70174_ab = 0;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIPanic(this, (double)1.35F));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
      this.TargetSorter = new GenericTargetSorter(this);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.LeafMonster_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
   }

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.LeafMonster_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.LeafMonster_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   protected void func_70069_a(float par1) {
      float i = (float)MathHelper.func_76123_f(par1 - 3.0F);
      if (i > 0.0F) {
         if (i > 2.0F) {
            this.func_85030_a("damage.fallbig", 1.0F, 1.0F);
            i = 2.0F;
         } else {
            this.func_85030_a("damage.fallsmall", 1.0F, 1.0F);
         }

         this.func_70097_a(DamageSource.field_76379_h, i);
      }

   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (this.getAttacking() == 0) {
         int px = (int)this.field_70165_t;
         int py = (int)this.field_70163_u;
         int pz = (int)this.field_70161_v;
         this.field_70165_t = (double)px;
         this.field_70163_u = (double)py;
         this.field_70161_v = (double)pz;
         if (this.field_70165_t > (double)0.0F) {
            this.field_70165_t += (double)0.5F;
         }

         if (this.field_70161_v > (double)0.0F) {
            this.field_70161_v += (double)0.5F;
         }

         if (this.field_70165_t < (double)0.0F) {
            this.field_70165_t -= (double)0.5F;
         }

         if (this.field_70161_v < (double)0.0F) {
            this.field_70161_v -= (double)0.5F;
         }

         this.field_70125_A = 0.0F;
         px = (int)this.field_70759_as;
         px /= 90;
         this.field_70177_z = this.field_70759_as = (float)(px * 90);
      }

   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:leaves_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:leaves_death";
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
         return Item.func_150898_a(Blocks.field_150364_r);
      } else {
         return i == 1 ? Item.func_150898_a(Blocks.field_150362_t) : Items.field_151078_bh;
      }
   }

   protected void func_70619_bc() {
      super.func_70619_bc();
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(100) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73012_v.nextInt(4) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               this.setAttacking(1);
               this.func_70661_as().func_75497_a(e, (double)1.25F);
               if (this.func_70068_e(e) < (double)5.0F && (this.field_70146_Z.nextInt(8) == 0 || this.field_70146_Z.nextInt(10) == 1)) {
                  this.func_70652_k(e);
               }
            } else {
               this.setAttacking(0);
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
      } else if (par1EntityLiving instanceof EntityAnt) {
         return true;
      } else if (par1EntityLiving instanceof EntityButterfly) {
         return true;
      } else if (par1EntityLiving instanceof EntityLunaMoth) {
         return true;
      } else {
         if (par1EntityLiving instanceof EntityPlayer) {
            EntityPlayer p = (EntityPlayer)par1EntityLiving;
            if (!p.field_71075_bZ.field_75098_d) {
               return true;
            }
         }

         return false;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)4.0F, (double)6.0F, (double)4.0F));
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
      for(int k = -3; k < 3; ++k) {
         for(int j = -3; j < 3; ++j) {
            for(int i = 0; i < 5; ++i) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
               if (bid == Blocks.field_150474_ac) {
                  TileEntityMobSpawner tileentitymobspawner = null;
                  tileentitymobspawner = (TileEntityMobSpawner)this.field_70170_p.func_147438_o((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
                  String s = tileentitymobspawner.func_145881_a().func_98276_e();
                  if (s != null && s.equals("Leaf Monster")) {
                     return true;
                  }
               }
            }
         }
      }

      if (!this.func_70814_o()) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         if (this.field_70170_p.field_73011_w.field_76574_g == OreSpawnMain.DimensionID4) {
            if (this.field_70163_u > (double)20.0F) {
               return false;
            }
         } else if (this.field_70163_u < (double)50.0F) {
            return false;
         }

         if (this.findBuddies() > 4) {
            return false;
         } else {
            return true;
         }
      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(LeafMonster.class, this.field_70121_D.func_72314_b((double)20.0F, (double)10.0F, (double)20.0F));
      return var5.size();
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }
}
