package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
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
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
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

public class EmperorScorpion extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private RenderInfo renderdata = new RenderInfo();
   private int hurt_timer = 0;
   private float moveSpeed = 0.35F;

   public EmperorScorpion(World par1World) {
      super(par1World);
      this.func_70105_a(3.5F, 3.0F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 200;
      this.field_70174_ab = 100;
      this.field_70178_ae = true;
      this.TargetSorter = new GenericTargetSorter(this);
      this.renderdata = new RenderInfo();
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMoveThroughVillage(this, (double)0.9F, false));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIWanderALot(this, 14, (double)1.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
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

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.EmperorScorpion_stats.attack);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.EmperorScorpion_stats.health;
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
      return OreSpawnMain.EmperorScorpion_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   protected void func_70664_aZ() {
      super.func_70664_aZ();
      this.field_70181_x += (double)0.25F;
      this.field_70163_u += (double)0.5F;
   }

   public int getEmperorScorpionHealth() {
      return (int)this.func_110143_aJ();
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:alo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:emperorscorpion_death";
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
      this.dropItemRand(OreSpawnMain.MyEmperorScorpionScale, 1);
      this.dropItemRand(Items.field_151160_bD, 1);
      int i = 4 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int var4 = 0; var4 < i; ++var4) {
         this.dropItemRand(Item.func_150898_a(Blocks.field_150343_Z), 1);
      }

      i = 4 + this.field_70170_p.field_73012_v.nextInt(8);

      for(int var7 = 0; var7 < i; ++var7) {
         this.dropItemRand(Items.field_151082_bd, 1);
      }

      i = 1 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int var8 = 0; var8 < i; ++var8) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(20);
         switch (var3) {
            case 0:
               ItemStack is = this.dropItemRand(OreSpawnMain.MyUltimateSword, 1);
               break;
            case 1:
               ItemStack var21 = this.dropItemRand(Items.field_151045_i, 1);
               break;
            case 2:
               ItemStack var20 = this.dropItemRand(Item.func_150898_a(Blocks.field_150484_ah), 1);
               break;
            case 3:
               ItemStack var19 = this.dropItemRand(Items.field_151048_u, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var19.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var19.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var19.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var19.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var19.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var19.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var19.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 4:
               ItemStack var18 = this.dropItemRand(Items.field_151047_v, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var18.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var18.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 5:
               ItemStack var17 = this.dropItemRand(Items.field_151046_w, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var17.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var17.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var17.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 6:
               ItemStack var16 = this.dropItemRand(Items.field_151056_x, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var16.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var16.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 7:
               ItemStack var15 = this.dropItemRand(Items.field_151012_L, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var15.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var15.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 8:
               ItemStack var14 = this.dropItemRand(Items.field_151161_ac, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var14.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var14.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var14.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var14.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var14.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var14.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(2));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var14.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 9:
               ItemStack var13 = this.dropItemRand(Items.field_151163_ad, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var13.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var13.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var13.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var13.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var13.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 10:
               ItemStack var12 = this.dropItemRand(Items.field_151173_ae, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var12.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var12.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var12.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var12.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var12.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 11:
               ItemStack var11 = this.dropItemRand(Items.field_151175_af, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var11.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var11.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 12:
               ItemStack is = this.dropItemRand(OreSpawnMain.MyUltimateBow, 1);
         }
      }

   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      double ks = (double)3.0F;
      double inair = 0.2;
      int var2 = 6;
      if (!super.func_70652_k(par1Entity)) {
         return false;
      } else {
         if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            if (this.field_70170_p.field_73013_u == EnumDifficulty.EASY) {
               var2 = 8;
               if (this.field_70170_p.field_73013_u == EnumDifficulty.NORMAL) {
                  var2 = 10;
               } else if (this.field_70170_p.field_73013_u == EnumDifficulty.HARD) {
                  var2 = 12;
               }
            }

            if (this.field_70170_p.field_73012_v.nextInt(3) == 1) {
               ((EntityLivingBase)par1Entity).func_70690_d(new PotionEffect(Potion.field_76436_u.field_76415_H, var2 * 15, 0));
            }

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
      if (this.hurt_timer > 0) {
         return false;
      } else {
         if (!par1DamageSource.func_76355_l().equals("cactus")) {
            ret = super.func_70097_a(par1DamageSource, par2);
            this.hurt_timer = 30;
            Entity e = par1DamageSource.func_76346_g();
            if (e != null && e instanceof EntityLiving) {
               this.func_70624_b((EntityLiving)e);
               this.func_70784_b(e);
               this.func_70661_as().func_75497_a((EntityLiving)e, 1.2);
            }
         }

         return ret;
      }
   }

   protected void func_70619_bc() {
      EntityLivingBase e = null;
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.hurt_timer > 0) {
            --this.hurt_timer;
         }

         if (this.field_70170_p.field_73012_v.nextInt(4) == 0) {
            e = this.func_70638_az();
            if (e != null && !e.func_70089_S()) {
               this.func_70624_b((EntityLivingBase)null);
               e = null;
            }

            if (this.field_70170_p.field_73012_v.nextInt(100) == 0) {
               this.func_70624_b((EntityLivingBase)null);
            }

            if (e == null) {
               e = this.findSomethingToAttack();
            }

            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)((6.0F + e.field_70130_N / 2.0F) * (6.0F + e.field_70130_N / 2.0F))) {
                  this.setAttacking(1);
                  if (this.field_70170_p.field_73012_v.nextInt(4) == 0 || this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                     this.func_70652_k(e);
                     if (!this.field_70170_p.field_72995_K) {
                        if (this.field_70170_p.field_73012_v.nextInt(3) == 1) {
                           this.field_70170_p.func_72956_a(e, "orespawn:scorpion_attack", 1.4F, 1.0F);
                        } else {
                           this.field_70170_p.func_72956_a(e, "orespawn:scorpion_living", 1.0F, 1.0F);
                        }
                     }
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, 1.2);
               }

               if (this.field_70170_p.field_73012_v.nextInt(20) == 1) {
                  EntityCreature newent = (EntityCreature)spawnCreature(this.field_70170_p, "Scorpion", (this.field_70165_t + e.field_70165_t) / (double)2.0F + (double)this.field_70170_p.field_73012_v.nextInt(5) - (double)this.field_70170_p.field_73012_v.nextInt(5), (this.field_70163_u + e.field_70163_u) / (double)2.0F + 1.01, (this.field_70161_v + e.field_70161_v) / (double)2.0F + (double)this.field_70170_p.field_73012_v.nextInt(5) - (double)this.field_70170_p.field_73012_v.nextInt(5));
               }
            } else {
               this.setAttacking(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(100) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_70691_i(2.0F);
         }

      }
   }

   public static Entity spawnCreature(World par0World, String par1, double par2, double par4, double par6) {
      Entity var8 = null;
      var8 = EntityList.func_75620_a(par1, par0World);
      if (var8 != null) {
         var8.func_70012_b(par2, par4, par6, par0World.field_73012_v.nextFloat() * 360.0F, 0.0F);
         par0World.func_72838_d(var8);
         ((EntityLiving)var8).func_70642_aH();
      }

      return var8;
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
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
         } else if (par1EntityLiving instanceof EntityEnderman) {
            return false;
         } else if (par1EntityLiving instanceof EnderKnight) {
            return false;
         } else if (par1EntityLiving instanceof EnderReaper) {
            return false;
         } else if (par1EntityLiving instanceof EntityCreeper) {
            return false;
         } else if (par1EntityLiving instanceof Scorpion) {
            return false;
         } else if (par1EntityLiving instanceof EmperorScorpion) {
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
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)24.0F, (double)6.0F, (double)24.0F));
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
      for(int k = -2; k < 2; ++k) {
         for(int j = -2; j < 2; ++j) {
            for(int i = 2; i < 5; ++i) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
               if (bid == Blocks.field_150474_ac) {
                  TileEntityMobSpawner tileentitymobspawner = null;
                  tileentitymobspawner = (TileEntityMobSpawner)this.field_70170_p.func_147438_o((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
                  String s = tileentitymobspawner.func_145881_a().func_98276_e();
                  if (s != null && s.equals("Emperor Scorpion")) {
                     return true;
                  }
               }

               if (bid != Blocks.field_150350_a) {
                  return false;
               }
            }
         }
      }

      if (!this.func_70814_o()) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70163_u < (double)50.0F) {
         return false;
      } else {
         EmperorScorpion target = null;
         target = (EmperorScorpion)this.field_70170_p.func_72857_a(EmperorScorpion.class, this.field_70121_D.func_72314_b((double)20.0F, (double)6.0F, (double)20.0F), this);
         if (target != null) {
            return false;
         } else {
            return true;
         }
      }
   }
}
