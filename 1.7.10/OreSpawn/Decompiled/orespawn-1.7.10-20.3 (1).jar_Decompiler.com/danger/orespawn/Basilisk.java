package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class Basilisk extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private int hurt_timer = 0;
   private float moveSpeed = 0.4F;

   public Basilisk(World par1World) {
      super(par1World);
      this.func_70105_a(1.6F, 3.5F);
      this.field_70728_aV = 150;
      this.field_70174_ab = 2000;
      this.field_70178_ae = true;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIWanderALot(this, 20, (double)1.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Basilisk_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Basilisk_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Basilisk_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   protected void func_70664_aZ() {
      this.field_70181_x += (double)0.25F;
      super.func_70664_aZ();
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70128_L) {
         if (this.field_70146_Z.nextInt(200) == 0) {
            this.func_70691_i(1.0F);
         }

      }
   }

   public int getBasiliskHealth() {
      return (int)this.func_110143_aJ();
   }

   protected String func_70639_aQ() {
      return this.field_70146_Z.nextInt(2) == 0 ? "orespawn:basilisk_living" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:alo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:emperorscorpion_death";
   }

   protected float func_70599_aP() {
      return 1.0F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return Items.field_151082_bd;
   }

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   protected void func_70628_a(boolean par1, int par2) {
      ItemStack is = null;
      this.dropItemRand(OreSpawnMain.MyBasiliskScale, 1);
      this.dropItemRand(Items.field_151160_bD, 1);
      int i = 12 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var4 = 0; var4 < i; ++var4) {
         this.dropItemRand(Items.field_151166_bC, 1);
      }

      i = 8 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int var7 = 0; var7 < i; ++var7) {
         this.dropItemRand(Items.field_151076_bf, 1);
      }

      i = 3 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int var8 = 0; var8 < i; ++var8) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(15);
         switch (var3) {
            case 1:
               is = this.dropItemRand(Items.field_151166_bC, 1);
               break;
            case 2:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150475_bE), 1);
               break;
            case 3:
               is = this.dropItemRand(OreSpawnMain.MyEmeraldSword, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 4:
               is = this.dropItemRand(OreSpawnMain.MyEmeraldShovel, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 5:
               is = this.dropItemRand(OreSpawnMain.MyEmeraldPickaxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 6:
               is = this.dropItemRand(OreSpawnMain.MyEmeraldAxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 7:
               is = this.dropItemRand(OreSpawnMain.MyEmeraldHoe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 8:
               is = this.dropItemRand(OreSpawnMain.EmeraldHelmet, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(2));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 9:
               is = this.dropItemRand(OreSpawnMain.EmeraldBody, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 10:
               is = this.dropItemRand(OreSpawnMain.EmeraldLegs, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 11:
               is = this.dropItemRand(OreSpawnMain.EmeraldBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
         }
      }

   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      if (!super.func_70652_k(par1Entity)) {
         return false;
      } else {
         if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            int var2 = 8;
            if (this.field_70170_p.field_73013_u == EnumDifficulty.EASY) {
               var2 = 10;
            }

            if (this.field_70170_p.field_73013_u == EnumDifficulty.NORMAL) {
               var2 = 12;
            } else if (this.field_70170_p.field_73013_u == EnumDifficulty.HARD) {
               var2 = 14;
            }

            if (this.field_70170_p.field_73012_v.nextInt(3) == 0) {
               ((EntityLivingBase)par1Entity).func_70690_d(new PotionEffect(Potion.field_76436_u.field_76415_H, var2 * 20, 0));
            }

            double ks = (double)1.5F;
            double inair = 0.15;
            float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
            if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
               inair *= (double)2.0F;
            }

            par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
         }

         return true;
      }
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      if (this.hurt_timer > 0) {
         return false;
      } else {
         this.hurt_timer = 30;
         return super.func_70097_a(par1DamageSource, par2);
      }
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.hurt_timer > 0) {
            --this.hurt_timer;
         }

         if (this.field_70170_p.field_73012_v.nextInt(5) == 0) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)((6.0F + e.field_70130_N / 2.0F) * (6.0F + e.field_70130_N / 2.0F))) {
                  this.setAttacking(1);
                  if (this.field_70170_p.field_73012_v.nextInt(3) == 0 || this.field_70170_p.field_73012_v.nextInt(4) == 1) {
                     this.func_70652_k(e);
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, (double)1.25F);
               }

               if (e instanceof EntityLivingBase) {
                  e.func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 100, 5));
               }
            } else {
               this.setAttacking(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(75) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_70691_i(1.0F);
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
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
         } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
            return false;
         } else if (par1EntityLiving instanceof Basilisk) {
            return false;
         } else if (par1EntityLiving instanceof LeafMonster) {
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
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)24.0F, (double)7.0F, (double)24.0F));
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

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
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
                  if (s != null && s.equals("Basilisk")) {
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
         for(int var10 = -1; var10 < 2; ++var10) {
            for(int j = -1; j < 2; ++j) {
               for(int i = 1; i < 5; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + var10);
                  if (bid != Blocks.field_150350_a) {
                     return false;
                  }
               }
            }
         }

         Basilisk target = null;
         target = (Basilisk)this.field_70170_p.func_72857_a(Basilisk.class, this.field_70121_D.func_72314_b((double)20.0F, (double)6.0F, (double)20.0F), this);
         if (target != null) {
            return false;
         } else {
            return true;
         }
      }
   }
}
