package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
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
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class CaterKiller extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.35F;
   int foundmob = 0;
   int ticker = 0;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public CaterKiller(World par1World) {
      super(par1World);
      if (OreSpawnMain.PlayNicely == 0) {
         this.func_70105_a(2.9F, 4.6F);
      } else {
         this.func_70105_a(1.45F, 2.3F);
      }

      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 200;
      this.field_70174_ab = 100;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIWanderALot(this, 16, (double)1.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.CaterKiller_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
      this.field_70180_af.func_75682_a(21, OreSpawnMain.PlayNicely);
   }

   public int getPlayNicely() {
      return this.field_70180_af.func_75679_c(21);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      Entity e = null;
      Boolean ret = super.func_70097_a(par1DamageSource, par2);
      e = par1DamageSource.func_76346_g();
      if (e != null && e instanceof EntityLiving) {
         this.func_70624_b((EntityLiving)e);
      }

      return ret;
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.CaterKiller_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.CaterKiller_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   protected String func_70639_aQ() {
      return this.field_70146_Z.nextInt(3) == 0 ? "orespawn:caterkiller_living" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:caterkiller_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:caterkiller_death";
   }

   protected float func_70599_aP() {
      return 1.5F;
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
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   protected void func_70628_a(boolean par1, int par2) {
      ItemStack is = null;
      this.dropItemRand(OreSpawnMain.CaterKillerJaw, 1);
      this.dropItemRand(Items.field_151160_bD, 1);

      for(int var4 = 0; var4 < 10; ++var4) {
         this.dropItemRand(Items.field_151116_aA, 1);
      }

      for(int var7 = 0; var7 < 6; ++var7) {
         this.dropItemRand(Items.field_151082_bd, 1);
      }

      int i = 1 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int var8 = 0; var8 < i; ++var8) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(20);
         switch (var3) {
            case 0:
               is = this.dropItemRand(OreSpawnMain.MyUltimateSword, 1);
               break;
            case 1:
               is = this.dropItemRand(OreSpawnMain.MyRuby, 1);
               break;
            case 2:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150484_ah), 1);
               break;
            case 3:
               is = this.dropItemRand(OreSpawnMain.MyRubySword, 1);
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
               is = this.dropItemRand(OreSpawnMain.MyRubyShovel, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 5:
               is = this.dropItemRand(OreSpawnMain.MyRubyPickaxe, 1);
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
               is = this.dropItemRand(OreSpawnMain.MyRubyAxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 7:
               is = this.dropItemRand(OreSpawnMain.MyRubyHoe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 8:
               is = this.dropItemRand(OreSpawnMain.RubyHelmet, 1);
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
               is = this.dropItemRand(OreSpawnMain.RubyBody, 1);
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
               is = this.dropItemRand(OreSpawnMain.RubyLegs, 1);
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
               is = this.dropItemRand(OreSpawnMain.RubyBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 12:
               is = this.dropItemRand(OreSpawnMain.MyUltimateBow, 1);
         }
      }

      for(int var9 = 0; var9 < 25; ++var9) {
         spawnCreature(this.field_70170_p, "Butterfly", this.field_70165_t, this.field_70163_u + (double)1.0F, this.field_70161_v);
      }

   }

   public static Entity spawnCreature(World par0World, String par1, double par2, double par4, double par6) {
      Entity var8 = null;
      if (par0World == null) {
         return null;
      } else {
         var8 = EntityList.func_75620_a(par1, par0World);
         if (var8 != null) {
            var8.func_70012_b(par2, par4, par6, par0World.field_73012_v.nextFloat() * 360.0F, 0.0F);
            par0World.func_72838_d(var8);
            ((EntityLiving)var8).func_70642_aH();
         }

         return var8;
      }
   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      if (!super.func_70652_k(par1Entity)) {
         return false;
      } else {
         if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            double ks = 1.2;
            double inair = 0.1;
            float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
            if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
               inair *= (double)2.0F;
            }

            par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
         }

         return true;
      }
   }

   private boolean scan_it(int x, int y, int z, int dx, int dy, int dz) {
      int found = 0;

      for(int i = -dy; i <= dy; ++i) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + dx, y + i, z + j);
            if (bid == Blocks.field_150362_t || bid == Blocks.field_150395_bd || bid == Blocks.field_150364_r || bid == OreSpawnMain.MyDT || bid == Blocks.field_150363_s || bid == Blocks.field_150361_u || bid == OreSpawnMain.MyAppleLeaves || bid == OreSpawnMain.MyExperienceLeaves || bid == OreSpawnMain.MyScaryLeaves || bid == OreSpawnMain.MyPeachLeaves || bid == OreSpawnMain.MyCherryLeaves) {
               int d = dx * dx + j * j + i * i;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + dx;
                  this.ty = y + i;
                  this.tz = z + j;
                  ++found;
               }
            }

            bid = this.field_70170_p.func_147439_a(x - dx, y + i, z + j);
            if (bid == Blocks.field_150362_t || bid == Blocks.field_150395_bd || bid == Blocks.field_150364_r || bid == OreSpawnMain.MyDT || bid == Blocks.field_150363_s || bid == Blocks.field_150361_u || bid == OreSpawnMain.MyAppleLeaves || bid == OreSpawnMain.MyExperienceLeaves || bid == OreSpawnMain.MyScaryLeaves || bid == OreSpawnMain.MyPeachLeaves || bid == OreSpawnMain.MyCherryLeaves) {
               int d = dx * dx + j * j + i * i;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x - dx;
                  this.ty = y + i;
                  this.tz = z + j;
                  ++found;
               }
            }
         }
      }

      for(int var12 = -dx; var12 <= dx; ++var12) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + var12, y + dy, z + j);
            if (bid == Blocks.field_150362_t || bid == Blocks.field_150395_bd || bid == Blocks.field_150364_r || bid == OreSpawnMain.MyDT || bid == Blocks.field_150363_s || bid == Blocks.field_150361_u || bid == OreSpawnMain.MyAppleLeaves || bid == OreSpawnMain.MyExperienceLeaves || bid == OreSpawnMain.MyScaryLeaves || bid == OreSpawnMain.MyPeachLeaves || bid == OreSpawnMain.MyCherryLeaves) {
               int d = dy * dy + j * j + var12 * var12;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var12;
                  this.ty = y + dy;
                  this.tz = z + j;
                  ++found;
               }
            }

            bid = this.field_70170_p.func_147439_a(x + var12, y - dy, z + j);
            if (bid == Blocks.field_150362_t || bid == Blocks.field_150395_bd || bid == Blocks.field_150364_r || bid == OreSpawnMain.MyDT || bid == Blocks.field_150363_s || bid == Blocks.field_150361_u || bid == OreSpawnMain.MyAppleLeaves || bid == OreSpawnMain.MyExperienceLeaves || bid == OreSpawnMain.MyScaryLeaves || bid == OreSpawnMain.MyPeachLeaves || bid == OreSpawnMain.MyCherryLeaves) {
               int d = dy * dy + j * j + var12 * var12;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var12;
                  this.ty = y - dy;
                  this.tz = z + j;
                  ++found;
               }
            }
         }
      }

      for(int var13 = -dx; var13 <= dx; ++var13) {
         for(int j = -dy; j <= dy; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + var13, y + j, z + dz);
            if (bid == Blocks.field_150362_t || bid == Blocks.field_150395_bd || bid == Blocks.field_150364_r || bid == OreSpawnMain.MyDT || bid == Blocks.field_150363_s || bid == Blocks.field_150361_u || bid == OreSpawnMain.MyAppleLeaves || bid == OreSpawnMain.MyExperienceLeaves || bid == OreSpawnMain.MyScaryLeaves || bid == OreSpawnMain.MyPeachLeaves || bid == OreSpawnMain.MyCherryLeaves) {
               int d = dz * dz + j * j + var13 * var13;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var13;
                  this.ty = y + j;
                  this.tz = z + dz;
                  ++found;
               }
            }

            bid = this.field_70170_p.func_147439_a(x + var13, y + j, z - dz);
            if (bid == Blocks.field_150362_t || bid == Blocks.field_150395_bd || bid == Blocks.field_150364_r || bid == OreSpawnMain.MyDT || bid == Blocks.field_150363_s || bid == Blocks.field_150361_u || bid == OreSpawnMain.MyAppleLeaves || bid == OreSpawnMain.MyExperienceLeaves || bid == OreSpawnMain.MyScaryLeaves || bid == OreSpawnMain.MyPeachLeaves || bid == OreSpawnMain.MyCherryLeaves) {
               int d = dz * dz + j * j + var13 * var13;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var13;
                  this.ty = y + j;
                  this.tz = z - dz;
                  ++found;
               }
            }
         }
      }

      if (found != 0) {
         return true;
      } else {
         return false;
      }
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         this.field_70180_af.func_75692_b(21, OreSpawnMain.PlayNicely);
         if (this.func_110143_aJ() + 1.0F < this.func_110138_aP()) {
            ++this.ticker;
            if (this.ticker > 2400) {
               spawnCreature(this.field_70170_p, "Brutalfly", this.field_70165_t, this.field_70163_u + (double)4.0F, this.field_70161_v);
               this.func_85030_a("random.explode", 1.0F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);

               for(int i = 0; i < 10; ++i) {
                  spawnCreature(this.field_70170_p, "Butterfly", this.field_70165_t, this.field_70163_u + (double)1.0F + (double)this.field_70170_p.field_73012_v.nextInt(4), this.field_70161_v);
               }

               this.func_70106_y();
               return;
            }
         }

         if (this.field_70134_J) {
            for(int i = -2; i <= 2; ++i) {
               for(int j = -1; j < 5; ++j) {
                  for(int k = -2; k <= 2; ++k) {
                     if (this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k) == Blocks.field_150321_G) {
                        this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k, Blocks.field_150350_a);
                        this.field_70170_p.func_72921_c((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k, 0, 3);
                     }
                  }
               }
            }

            this.field_70134_J = false;
         }

         if (this.field_70170_p.field_73012_v.nextInt(4) == 0) {
            EntityLivingBase e = this.func_70638_az();
            if (e != null && !e.func_70089_S()) {
               this.func_70624_b((EntityLivingBase)null);
               e = null;
            }

            if (this.field_70170_p.field_73012_v.nextInt(200) == 0) {
               this.func_70624_b((EntityLivingBase)null);
            }

            if (e == null) {
               e = this.findSomethingToAttack();
            }

            if (e != null) {
               this.foundmob = 1;
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)((5.0F + e.field_70130_N / 2.0F) * (5.0F + e.field_70130_N / 2.0F))) {
                  this.setAttacking(1);
                  if (this.field_70170_p.field_73012_v.nextInt(3) == 0 || this.field_70170_p.field_73012_v.nextInt(4) == 1) {
                     this.func_70652_k(e);
                  }
               } else {
                  this.setAttacking(0);
                  this.func_70661_as().func_75497_a(e, (double)1.25F);
                  if (this.field_70170_p.field_73012_v.nextInt(4) == 0) {
                     double dx = e.field_70165_t;
                     double dz = e.field_70161_v;
                     dx += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)2.0F;
                     dz += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)2.0F;

                     for(int i = 2; i > -2; --i) {
                        if (this.field_70170_p.func_147439_a((int)dx, (int)e.field_70163_u + i + 1, (int)dz) == Blocks.field_150350_a && this.field_70170_p.func_147439_a((int)dx, (int)e.field_70163_u + i, (int)dz) != Blocks.field_150350_a) {
                           this.field_70170_p.func_147449_b((int)dx, (int)e.field_70163_u + i + 1, (int)dz, Blocks.field_150321_G);
                           break;
                        }
                     }
                  }
               }
            } else {
               this.setAttacking(0);
               this.foundmob = 0;
            }
         }

         if ((this.field_70170_p.field_73012_v.nextInt(8) == 0 && this.func_110143_aJ() < (float)this.mygetMaxHealth() || this.field_70170_p.field_73012_v.nextInt(30) == 0) && OreSpawnMain.PlayNicely == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 13; ++i) {
               int j = i;
               if (i > 9) {
                  j = 9;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u + 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 9) {
                  ++i;
               }
            }

            if (this.closest < 99999) {
               if (this.foundmob == 0) {
                  this.func_70661_as().func_75492_a((double)this.tx, (double)this.ty, (double)this.tz, (double)1.0F);
               }

               if (this.closest < 81) {
                  if (this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                     this.field_70170_p.func_147465_d(this.tx, this.ty, this.tz, Blocks.field_150350_a, 0, 2);
                  }

                  this.func_70691_i(2.0F);
                  if (this.field_70170_p.field_73012_v.nextInt(20) == 1) {
                     this.func_85030_a("random.burp", 1.0F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);
                  }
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
      } else if (!this.MyCanSee(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par1EntityLiving;
         return !p.field_71075_bZ.field_75098_d;
      } else if (par1EntityLiving instanceof CaterKiller) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         return MyUtils.isAttackableNonMob(par1EntityLiving);
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)20.0F, (double)8.0F, (double)20.0F));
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
                  if (s != null && s.equals("CaterKiller")) {
                     return true;
                  }
               }
            }
         }
      }

      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (this.field_70170_p.field_73012_v.nextInt(10) != 0) {
         return false;
      } else if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         for(int var10 = -1; var10 < 2; ++var10) {
            for(int j = -1; j < 2; ++j) {
               for(int i = 1; i < 5; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + var10);
                  if (bid != Blocks.field_150350_a && bid != Blocks.field_150362_t && bid != Blocks.field_150361_u && bid != Blocks.field_150364_r && bid != Blocks.field_150363_s) {
                     return false;
                  }
               }
            }
         }

         CaterKiller target = null;
         target = (CaterKiller)this.field_70170_p.func_72857_a(CaterKiller.class, this.field_70121_D.func_72314_b((double)48.0F, (double)16.0F, (double)48.0F), this);
         if (target != null) {
            return false;
         } else {
            return true;
         }
      }
   }

   public boolean MyCanSee(EntityLivingBase e) {
      double xzoff = (double)2.5F;
      int nblks = 10;
      double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
      double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
      float startx = (float)cx;
      float starty = (float)(this.field_70163_u + (double)3.0F);
      float startz = (float)cz;
      float dx = (float)((e.field_70165_t - (double)startx) / (double)10.0F);
      float dy = (float)((e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (double)starty) / (double)10.0F);
      float dz = (float)((e.field_70161_v - (double)startz) / (double)10.0F);
      if ((double)Math.abs(dx) > (double)1.0F) {
         dy /= Math.abs(dx);
         dz /= Math.abs(dx);
         nblks = (int)((float)nblks * Math.abs(dx));
         if (dx > 1.0F) {
            dx = 1.0F;
         }

         if (dx < -1.0F) {
            dx = -1.0F;
         }
      }

      if ((double)Math.abs(dy) > (double)1.0F) {
         dx /= Math.abs(dy);
         dz /= Math.abs(dy);
         nblks = (int)((float)nblks * Math.abs(dy));
         if (dy > 1.0F) {
            dy = 1.0F;
         }

         if (dy < -1.0F) {
            dy = -1.0F;
         }
      }

      if ((double)Math.abs(dz) > (double)1.0F) {
         dy /= Math.abs(dz);
         dx /= Math.abs(dz);
         nblks = (int)((float)nblks * Math.abs(dz));
         if (dz > 1.0F) {
            dz = 1.0F;
         }

         if (dz < -1.0F) {
            dz = -1.0F;
         }
      }

      for(int i = 0; i < nblks; ++i) {
         startx += dx;
         starty += dy;
         startz += dz;
         Block bid = this.field_70170_p.func_147439_a((int)startx, (int)starty, (int)startz);
         if (bid != Blocks.field_150350_a && bid != Blocks.field_150321_G && bid != Blocks.field_150329_H && bid != Blocks.field_150362_t) {
            return false;
         }
      }

      return true;
   }
}
