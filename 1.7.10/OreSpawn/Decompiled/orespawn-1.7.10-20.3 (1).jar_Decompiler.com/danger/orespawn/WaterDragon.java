package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class WaterDragon extends EntityTameable {
   private GenericTargetSorter TargetSorter = null;
   private RenderInfo renderdata = new RenderInfo();
   private int stream_count = 0;
   private int hurt_timer = 0;
   private float moveSpeed = 0.25F;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public WaterDragon(World par1World) {
      super(par1World);
      this.moveSpeed = 0.25F;
      this.func_70105_a(1.25F, 1.9F);
      this.func_70661_as().func_75491_a(false);
      this.field_70728_aV = 100;
      this.field_70174_ab = 3;
      this.field_70178_ae = true;
      this.TargetSorter = new GenericTargetSorter(this);
      this.renderdata = new RenderInfo();
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMate(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIFollowOwner(this, 2.0F, 10.0F, 2.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAITempt(this, (double)1.2F, Items.field_151115_aP, false));
      this.field_70714_bg.func_75776_a(4, new MyEntityAIWanderALot(this, 16, (double)1.0F));
      this.field_70714_bg.func_75776_a(5, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(6, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.WaterDragon_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
      if (this.renderdata == null) {
         this.renderdata = new RenderInfo();
      }

      this.renderdata.rf1 = 0.0F;
      this.renderdata.rf2 = 0.0F;
      this.renderdata.rf3 = 0.0F;
      this.renderdata.rf4 = 0.0F;
      this.renderdata.ri1 = 0;
      this.renderdata.ri2 = 0;
      this.renderdata.ri3 = 0;
      this.renderdata.ri4 = 0;
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (super.func_70085_c(par1EntityPlayer)) {
         return true;
      } else if (var2 != null && var2.func_77973_b() == Items.field_151115_aP && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
         if (!this.func_70909_n()) {
            if (!this.field_70170_p.field_72995_K) {
               if (this.field_70146_Z.nextInt(3) == 0) {
                  this.func_70903_f(true);
                  this.func_152115_b(par1EntityPlayer.func_110124_au().toString());
                  this.func_70908_e(true);
                  this.field_70170_p.func_72960_a(this, (byte)7);
                  this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
               } else {
                  this.func_70908_e(false);
                  this.field_70170_p.func_72960_a(this, (byte)6);
               }
            }
         } else if (this.func_152114_e(par1EntityPlayer)) {
            if (this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)7);
            }

            if ((float)this.mygetMaxHealth() > this.func_110143_aJ()) {
               this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
            }
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150330_I) && par1EntityPlayer.func_70068_e(this) < (double)25.0F && this.func_152114_e(par1EntityPlayer)) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70903_f(false);
            this.func_152115_b("");
            this.func_70908_e(false);
            this.field_70170_p.func_72960_a(this, (byte)6);
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Items.field_151057_cb && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         this.func_94058_c(var2.func_82833_r());
         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && this.func_152114_e(par1EntityPlayer) && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
         if (!this.func_70906_o()) {
            this.func_70904_g(true);
         } else {
            this.func_70904_g(false);
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean func_70692_ba() {
      if (this.func_70631_g_()) {
         this.func_110163_bv();
         return false;
      } else if (this.func_104002_bU()) {
         return false;
      } else {
         return !this.func_70909_n();
      }
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.WaterDragon_stats.health;
   }

   public RenderInfo getRenderInfo() {
      return this.renderdata;
   }

   public void setRenderInfo(RenderInfo r) {
      this.renderdata.rf1 = r.rf1;
      this.renderdata.rf2 = r.rf2;
      this.renderdata.rf3 = r.rf3;
      this.renderdata.rf4 = r.rf4;
      this.renderdata.ri1 = r.ri1;
      this.renderdata.ri2 = r.ri2;
      this.renderdata.ri3 = r.ri3;
      this.renderdata.ri4 = r.ri4;
   }

   public int func_70658_aO() {
      return OreSpawnMain.WaterDragon_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.func_70090_H()) {
         this.moveSpeed = 0.55F;
      } else {
         this.moveSpeed = 0.25F;
      }

   }

   public int getWaterDragonHealth() {
      return (int)this.func_110143_aJ();
   }

   public int getAttackStrength(Entity par1Entity) {
      int var2 = 4;
      if (this.field_70170_p.field_73013_u == EnumDifficulty.EASY) {
         var2 = 6;
         if (this.field_70170_p.field_73013_u == EnumDifficulty.NORMAL) {
            var2 = 8;
         } else if (this.field_70170_p.field_73013_u == EnumDifficulty.HARD) {
            var2 = 10;
         }
      }

      return var2;
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:waterdragon_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:waterdragon_death";
   }

   protected float func_70599_aP() {
      return 1.0F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return Items.field_151115_aP;
   }

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(2) - (double)OreSpawnMain.OreSpawnRand.nextInt(2), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(2) - (double)OreSpawnMain.OreSpawnRand.nextInt(2), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   protected void func_70628_a(boolean par1, int par2) {
      ItemStack is = null;
      this.dropItemRand(OreSpawnMain.MyWaterDragonScale, 1);
      this.dropItemRand(Items.field_151160_bD, 1);
      int var5 = 9 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var4 = 0; var4 < var5; ++var4) {
         this.dropItemRand(Items.field_151115_aP, 1);
      }

      int var7 = this.field_70170_p.field_73012_v.nextInt(20);
      switch (var7) {
         case 0:
            is = this.dropItemRand(OreSpawnMain.MyUltimateAxe, 1);
            break;
         case 1:
            is = this.dropItemRand(Items.field_151042_j, 1);
            break;
         case 2:
            is = this.dropItemRand(OreSpawnMain.MyUltimatePickaxe, 1);
            break;
         case 3:
            is = this.dropItemRand(Items.field_151040_l, 1);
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
            is = this.dropItemRand(Items.field_151037_a, 1);
            if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
               is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
            }

            if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
               is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
            }
            break;
         case 5:
            is = this.dropItemRand(Items.field_151035_b, 1);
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
            is = this.dropItemRand(Items.field_151036_c, 1);
            if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
               is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
            }

            if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
               is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
            }
            break;
         case 7:
            is = this.dropItemRand(Items.field_151019_K, 1);
            if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
               is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
            }

            if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
               is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
            }
            break;
         case 8:
            is = this.dropItemRand(Items.field_151028_Y, 1);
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
            is = this.dropItemRand(Items.field_151030_Z, 1);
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
            is = this.dropItemRand(Items.field_151165_aa, 1);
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
            is = this.dropItemRand(Items.field_151167_ab, 1);
            if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
               is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
            }

            if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
               is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
            }
            break;
         case 12:
            is = this.dropItemRand(OreSpawnMain.MyUltimateShovel, 1);
            break;
         case 13:
            this.dropItemRand(Item.func_150898_a(Blocks.field_150339_S), 1);
         case 14:
      }

   }

   public boolean func_70652_k(Entity par1Entity) {
      boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), (float)OreSpawnMain.WaterDragon_stats.attack);
      if (!var4) {
         return false;
      } else {
         if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            double ks = 1.1;
            double inair = 0.14;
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
      boolean ret = false;
      if (par1DamageSource.func_76355_l().equals("cactus")) {
         return false;
      } else {
         Entity e = par1DamageSource.func_76346_g();
         if (e != null && e instanceof WaterDragon) {
            return false;
         } else if (e != null && e instanceof AttackSquid) {
            return false;
         } else if (e != null && e instanceof WaterBall) {
            return false;
         } else {
            if (this.hurt_timer <= 0) {
               ret = super.func_70097_a(par1DamageSource, par2);
               this.hurt_timer = 10;
            }

            if (e != null && e instanceof EntityLiving) {
               if (e instanceof AttackSquid) {
                  return false;
               }

               if (e instanceof WaterDragon) {
                  return false;
               }

               this.func_70624_b((EntityLiving)e);
               this.func_70784_b(e);
               this.func_70661_as().func_75497_a((EntityLiving)e, 1.2);
            }

            return ret;
         }
      }
   }

   private boolean scan_it(int x, int y, int z, int dx, int dy, int dz) {
      int found = 0;

      for(int i = -dy; i <= dy; ++i) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + dx, y + i, z + j);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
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
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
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
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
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
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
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
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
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
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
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
         if (this.hurt_timer > 0) {
            --this.hurt_timer;
         }

         if (!this.func_70090_H() && this.field_70170_p.field_73012_v.nextInt(25) == 0 && !this.func_70906_o()) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 12; ++i) {
               int j = i;
               if (i > 10) {
                  j = 10;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 5) {
                  ++i;
               }
            }

            if (this.closest < 99999) {
               this.func_70661_as().func_75492_a((double)this.tx, (double)(this.ty - 1), (double)this.tz, 1.33);
            } else {
               if (this.field_70170_p.field_73012_v.nextInt(50) == 1) {
                  this.func_70691_i(-1.0F);
               }

               if (this.func_110143_aJ() <= 0.0F) {
                  this.func_70106_y();
                  return;
               }
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(200) == 0) {
            this.func_70624_b((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL && this.field_70170_p.field_73012_v.nextInt(5) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)((4.0F + e.field_70130_N / 2.0F) * (4.0F + e.field_70130_N / 2.0F))) {
                  this.setAttacking(1);
                  if (this.field_70170_p.field_73012_v.nextInt(4) == 0 || this.field_70170_p.field_73012_v.nextInt(5) == 1) {
                     this.func_70652_k(e);
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, (double)1.0F);
                  this.watercanon(e);
               }
            } else {
               this.setAttacking(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(100) == 1 && this.func_70090_H() && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_85030_a("splash", 1.5F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);
            this.func_70691_i(1.0F);
         }

      }
   }

   private void watercanon(EntityLivingBase e) {
      double yoff = (double)1.75F;
      double xzoff = (double)1.5F;
      if (this.stream_count > 0) {
         this.setAttacking(2);
         if (this.field_70146_Z.nextInt(15) == 1) {
            EntitySmallFireball var2 = new EntitySmallFireball(this.field_70170_p, this, e.field_70165_t - this.field_70165_t, e.field_70163_u + (double)0.75F - (this.field_70163_u + yoff), e.field_70161_v - this.field_70161_v);
            var2.func_70012_b(this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70759_as)), this.field_70163_u + yoff, this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70759_as)), this.field_70177_z, this.field_70125_A);
            this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
            this.field_70170_p.func_72838_d(var2);
         }

         WaterBall var2 = new WaterBall(this.field_70170_p, e.field_70165_t - this.field_70165_t, e.field_70163_u + (double)0.75F - (this.field_70163_u + yoff), e.field_70161_v - this.field_70161_v);
         var2.func_70012_b(this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70759_as)), this.field_70163_u + yoff, this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z)), this.field_70759_as, this.field_70125_A);
         double var3 = e.field_70165_t - var2.field_70165_t;
         double var5 = e.field_70163_u + (double)0.25F - var2.field_70163_u;
         double var7 = e.field_70161_v - var2.field_70161_v;
         float var9 = MathHelper.func_76133_a(var3 * var3 + var7 * var7) * 0.2F;
         var2.func_70186_c(var3, var5 + (double)var9, var7, 1.4F, 5.0F);
         this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
         this.field_70170_p.func_72838_d(var2);
         --this.stream_count;
      } else {
         this.setAttacking(0);
      }

      if (this.stream_count <= 0 && this.field_70146_Z.nextInt(4) == 1) {
         this.stream_count = 8;
      }

   }

   private boolean isSuitableTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (this.field_70170_p.field_73013_u == EnumDifficulty.PEACEFUL) {
         return false;
      } else if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof WaterDragon) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else if (this.func_70909_n()) {
         return false;
      } else if (par1EntityLiving instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par1EntityLiving;
         return !p.field_71075_bZ.field_75098_d;
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         return MyUtils.isAttackableNonMob(par1EntityLiving);
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else if (this.func_70631_g_()) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)14.0F, (double)4.0F, (double)14.0F));
         Collections.sort(var5, this.TargetSorter);
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;
         EntityLivingBase e = this.func_70638_az();
         if (e != null && e.func_70089_S()) {
            return e;
         } else {
            this.func_70624_b((EntityLivingBase)null);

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
   }

   public int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public void setAttacking(int par1) {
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
                  if (s != null && s.equals("Water Dragon")) {
                     return true;
                  }
               }
            }
         }
      }

      WaterDragon target = null;
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         target = (WaterDragon)this.field_70170_p.func_72857_a(WaterDragon.class, this.field_70121_D.func_72314_b((double)16.0F, (double)5.0F, (double)16.0F), this);
         if (target != null) {
            return false;
         } else {
            return true;
         }
      }
   }

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return this.spawnBabyAnimal(entityageable);
   }

   public WaterDragon spawnBabyAnimal(EntityAgeable par1EntityAgeable) {
      WaterDragon w = new WaterDragon(this.field_70170_p);
      if (this.func_70909_n()) {
         this.func_152115_b(this.func_152113_b());
         w.func_70903_f(true);
      }

      return w;
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151115_aP;
   }

   public boolean func_70877_b(ItemStack par1ItemStack) {
      return par1ItemStack.func_77973_b() == OreSpawnMain.MyCrystalApple;
   }

   public boolean func_70648_aU() {
      return true;
   }
}
