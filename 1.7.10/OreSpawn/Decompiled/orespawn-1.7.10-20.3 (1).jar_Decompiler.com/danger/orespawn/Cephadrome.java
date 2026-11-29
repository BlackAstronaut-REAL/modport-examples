package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class Cephadrome extends EntityCreature {
   private int boatPosRotationIncrements;
   private double boatX;
   private double boatY;
   private double boatZ;
   private double boatYaw;
   private double boatPitch;
   private double boatYawHead;
   private int damage_counter;
   private int updateit;
   private int color;
   private int playing;
   private GenericTargetSorter TargetSorter;
   private RenderInfo renderdata;
   private int hurt_timer;
   private int wasfed;
   private int shouldattack;
   private int wing_sound;
   private int hit_by_player;
   private int badmood;
   private float moveSpeed;

   public Cephadrome(World par1World) {
      super(par1World);
      this.damage_counter = 100;
      this.updateit = 1;
      this.color = 1;
      this.playing = 0;
      this.TargetSorter = null;
      this.renderdata = new RenderInfo();
      this.hurt_timer = 0;
      this.shouldattack = 0;
      this.wing_sound = 0;
      this.hit_by_player = 0;
      this.badmood = 0;
      this.moveSpeed = 0.25F;
      this.func_70105_a(2.5F, 2.25F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 200;
      this.field_70174_ab = 100;
      this.field_70178_ae = false;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIWanderALot(this, 16, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAIWatchClosest(this, EntityPlayer.class, 9.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
      this.field_70153_n = null;
      this.TargetSorter = new GenericTargetSorter(this);
      this.renderdata = new RenderInfo();
   }

   public Cephadrome(World par1World, double par2, double par4, double par6) {
      this(par1World);
      this.func_70107_b(par2, par4 + (double)this.field_70129_M, par6);
      this.field_70159_w = (double)0.0F;
      this.field_70181_x = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      this.field_70169_q = par2;
      this.field_70167_r = par4;
      this.field_70166_s = par6;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)70.0F);
   }

   public boolean shouldRiderSit() {
      return true;
   }

   public int getTrackingRange() {
      return 128;
   }

   public int getUpdateFrequency() {
      return 10;
   }

   public boolean sendsVelocityUpdates() {
      return true;
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   protected boolean func_70041_e_() {
      return true;
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
      this.field_70180_af.func_75682_a(21, (byte)0);
      this.setActivity(0);
      this.setAttacking(0);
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

   public int mygetMaxHealth() {
      return 300;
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
      return 16;
   }

   protected void func_70664_aZ() {
      super.func_70664_aZ();
      this.field_70181_x += 0.1;
   }

   public boolean func_70650_aV() {
      return true;
   }

   public String func_70639_aQ() {
      return this.getActivity() != 1 && this.field_70146_Z.nextInt(6) == 1 ? "orespawn:MothraWings" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:alo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:alo_death";
   }

   protected float func_70599_aP() {
      return 1.5F;
   }

   public float func_70647_i() {
      return 1.0F;
   }

   public boolean func_70104_M() {
      return false;
   }

   public double func_70042_X() {
      return (double)2.5F;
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
      int i = 4 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var4 = 0; var4 < i; ++var4) {
         this.dropItemRand(OreSpawnMain.UraniumNugget, 1);
      }

      i = 4 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var7 = 0; var7 < i; ++var7) {
         this.dropItemRand(OreSpawnMain.TitaniumNugget, 1);
      }

      i = 1 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int var8 = 0; var8 < i; ++var8) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(20);
         switch (var3) {
            case 0:
               ItemStack is = this.dropItemRand(OreSpawnMain.MyRubySword, 1);
               break;
            case 1:
               ItemStack var21 = this.dropItemRand(Items.field_151045_i, 1);
               break;
            case 2:
               ItemStack var20 = this.dropItemRand(OreSpawnMain.MyThunderStaff, 1);
               break;
            case 3:
               ItemStack var19 = this.dropItemRand(OreSpawnMain.MyRubySword, 1);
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
               ItemStack var18 = this.dropItemRand(OreSpawnMain.MyRubyShovel, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var18.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var18.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 5:
               ItemStack var17 = this.dropItemRand(OreSpawnMain.MyRubyPickaxe, 1);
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
               ItemStack var16 = this.dropItemRand(OreSpawnMain.MyRubyAxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var16.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var16.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 7:
               ItemStack var15 = this.dropItemRand(OreSpawnMain.MyRubyHoe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var15.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var15.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 8:
               ItemStack var14 = this.dropItemRand(OreSpawnMain.RubyHelmet, 1);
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
               ItemStack var13 = this.dropItemRand(OreSpawnMain.RubyBody, 1);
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
               ItemStack var12 = this.dropItemRand(OreSpawnMain.RubyLegs, 1);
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
               ItemStack var11 = this.dropItemRand(OreSpawnMain.RubyBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  var11.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  var11.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
               ItemStack is = this.dropItemRand(OreSpawnMain.MyRuby, 1);
         }
      }

   }

   public int getCephadromeHealth() {
      return (int)this.func_110143_aJ();
   }

   public boolean func_70652_k(Entity par1Entity) {
      double ks = (double)2.5F;
      double inair = 0.35;
      float iskraken = 1.0F;
      boolean ret = false;
      if (par1Entity != null && par1Entity instanceof EntityDragon) {
         EntityDragon dr = (EntityDragon)par1Entity;
         DamageSource var21 = null;
         var21 = DamageSource.func_94539_a((Explosion)null);
         var21.func_94540_d();
         if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
            dr.func_70965_a(dr.field_70986_h, var21, 70.0F);
         } else {
            dr.func_70965_a(dr.field_70987_i, var21, 70.0F);
         }

         ret = true;
      } else if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
         if (par1Entity instanceof Kraken) {
            iskraken = 1.5F;
         }

         ret = par1Entity.func_70097_a(DamageSource.func_76358_a(this), iskraken * 70.0F);
         float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
         if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
            inair *= (double)2.0F;
         }

         par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
      }

      return ret;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (this.hurt_timer > 0) {
         return false;
      } else {
         if (!par1DamageSource.func_76355_l().equals("cactus")) {
            ret = super.func_70097_a(par1DamageSource, par2);
            this.hurt_timer = 25;
            Entity e = par1DamageSource.func_76346_g();
            if (e != null && e instanceof EntityLivingBase) {
               this.func_70624_b((EntityLivingBase)e);
               this.func_70784_b(e);
               this.func_70661_as().func_75497_a((EntityLivingBase)e, 1.2);
               ret = true;
            }

            if (e != null && e instanceof EntityPlayer && this.func_110143_aJ() < this.func_110138_aP() * 9.0F / 10.0F) {
               this.hit_by_player = 1;
            }
         }

         return ret;
      }
   }

   public double getHorizontalDistanceSqToEntity(Entity par1Entity) {
      double d0 = this.field_70165_t - par1Entity.field_70165_t;
      double d2 = this.field_70161_v - par1Entity.field_70161_v;
      return d0 * d0 + d2 * d2;
   }

   public void func_70619_bc() {
      EntityLivingBase e = null;
      double maxdist = (double)10.0F;
      if (!this.field_70128_L) {
         if (this.updateit > 0) {
            --this.updateit;
         }

         if (this.hurt_timer > 0) {
            --this.hurt_timer;
         }

         if (this.updateit <= 0 && !this.field_70170_p.field_72995_K) {
            this.updateit = 30;
            if (this.field_70153_n != null) {
               this.setActivity(1);
            } else {
               this.setActivity(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(100) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_70691_i(2.0F);
         }

         if (this.getActivity() == 0) {
            super.func_70619_bc();
         }

         if (this.field_70170_p.field_73012_v.nextInt(7) == 1 && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
            e = this.func_70638_az();
            if (e != null && !e.func_70089_S()) {
               this.func_70624_b((EntityLivingBase)null);
               e = null;
            }

            if (e == null) {
               e = this.findSomethingToAttack();
            }

            if (e != null) {
               if (this.getActivity() == 0) {
                  this.func_70661_as().func_75497_a(e, 1.7);
                  maxdist = (double)6.0F;
               }

               this.func_70625_a(e, 10.0F, 10.0F);
               this.setAttacking(1);
               if (this.func_70068_e(e) < (maxdist + (double)(e.field_70130_N / 2.0F)) * (maxdist + (double)(e.field_70130_N / 2.0F))) {
                  this.func_70652_k(e);
               } else if (e instanceof Kraken && this.getHorizontalDistanceSqToEntity(e) < (maxdist + (double)(e.field_70130_N / 2.0F)) * (maxdist + (double)(e.field_70130_N / 2.0F))) {
                  this.func_70652_k(e);
               }
            } else if (this.getAttacking() != 0) {
               this.setAttacking(0);
            }
         }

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
      } else if (par1EntityLiving instanceof Cephadrome) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else if (par1EntityLiving instanceof Mothra) {
         return true;
      } else if (par1EntityLiving instanceof Leon) {
         EntityTameable et = (EntityTameable)par1EntityLiving;
         return !et.func_70909_n();
      } else if (par1EntityLiving instanceof GammaMetroid) {
         EntityTameable et = (EntityTameable)par1EntityLiving;
         return !et.func_70909_n();
      } else if (par1EntityLiving instanceof WaterDragon) {
         EntityTameable et = (EntityTameable)par1EntityLiving;
         return !et.func_70909_n();
      } else if (par1EntityLiving instanceof EntityDragon) {
         return true;
      } else if (par1EntityLiving instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par1EntityLiving;
         if (p.field_71075_bZ.field_75098_d) {
            return false;
         } else if (this.hit_by_player != 0) {
            return true;
         } else if (this.badmood != 0) {
            return true;
         } else if (this.shouldattack > 0) {
            this.shouldattack = 0;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)16.0F, (double)20.0F, (double)16.0F));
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
                  if (s != null && s.equals("Cephadrome")) {
                     this.badmood = 1;
                     return true;
                  }
               }
            }
         }
      }

      if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70163_u < (double)50.0F) {
         return false;
      } else {
         for(int var10 = -2; var10 < 2; ++var10) {
            for(int j = -2; j < 2; ++j) {
               for(int i = 1; i < 5; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + var10);
                  if (bid != Blocks.field_150350_a) {
                     return false;
                  }
               }
            }
         }

         Cephadrome target = null;
         target = (Cephadrome)this.field_70170_p.func_72857_a(Cephadrome.class, this.field_70121_D.func_72314_b((double)16.0F, (double)6.0F, (double)16.0F), this);
         if (target != null) {
            return false;
         } else {
            return true;
         }
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_70056_a(double par1, double par3, double par5, float par7, float par8, int par9) {
      super.func_70056_a(par1, par3, par5, par7, par8, par9);
      this.boatPosRotationIncrements = par9;
      this.boatX = par1;
      this.boatY = par3;
      this.boatZ = par5;
      this.boatYaw = (double)par7;
      this.boatPitch = (double)par8;
      this.boatYawHead = (double)par7;
   }

   @SideOnly(Side.CLIENT)
   public void func_70016_h(double par1, double par3, double par5) {
      super.func_70016_h(par1, par3, par5);
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (this.getActivity() == 1) {
         ++this.wing_sound;
         if (this.wing_sound > 22) {
            if (!this.field_70170_p.field_72995_K) {
               this.field_70170_p.func_72956_a(this, "orespawn:MothraWings", 0.5F, 1.0F);
            }

            this.wing_sound = 0;
         }
      }

      if (OreSpawnMain.PlayNicely == 0) {
         this.wasfed = 1;
      }

   }

   public void func_70636_d() {
      List list = null;
      Entity listEntity = null;
      double d6 = (double)(this.field_70146_Z.nextFloat() * 2.0F - 1.0F);
      double d7 = (double)(this.field_70146_Z.nextInt(2) * 2 - 1) * 0.7;
      double obstruction_factor = (double)0.0F;
      double relative_g = (double)0.0F;
      double max_speed = 1.15;
      double gh = (double)1.0F;
      double rt = (double)0.0F;
      double pi = 3.1415926545;
      double deltav = (double)0.0F;
      int dist = 2;
      if (this.getActivity() == 0) {
         super.func_70636_d();
      } else if (this.field_70128_L) {
         super.func_70636_d();
         return;
      }

      if (!this.field_70128_L) {
         if (this.field_70170_p.field_72995_K) {
            if (this.boatPosRotationIncrements > 0 && this.getActivity() != 0) {
               double d4 = this.field_70165_t + (this.boatX - this.field_70165_t) / (double)this.boatPosRotationIncrements;
               double d5 = this.field_70163_u + (this.boatY - this.field_70163_u) / (double)this.boatPosRotationIncrements;
               double d11 = this.field_70161_v + (this.boatZ - this.field_70161_v) / (double)this.boatPosRotationIncrements;
               this.func_70107_b(d4, d5, d11);
               this.field_70125_A = (float)((double)this.field_70125_A + (this.boatPitch - (double)this.field_70125_A) / (double)this.boatPosRotationIncrements);
               double d10 = MathHelper.func_76138_g(this.boatYaw - (double)this.field_70177_z);
               if (this.field_70153_n != null) {
                  d10 = MathHelper.func_76138_g((double)this.field_70153_n.field_70177_z - (double)this.field_70177_z);
               }

               this.field_70177_z = (float)((double)this.field_70177_z + d10 / (double)this.boatPosRotationIncrements);
               this.func_70101_b(this.field_70177_z, this.field_70125_A);
               --this.boatPosRotationIncrements;
            }
         } else if (this.getActivity() != 0) {
            if (this.field_70153_n != null) {
               EntityPlayer pp = (EntityPlayer)this.field_70153_n;
               if (this.field_70159_w < (double)-2.0F) {
                  this.field_70159_w = (double)-2.0F;
               }

               if (this.field_70159_w > (double)2.0F) {
                  this.field_70159_w = (double)2.0F;
               }

               if (this.field_70179_y < (double)-2.0F) {
                  this.field_70179_y = (double)-2.0F;
               }

               if (this.field_70179_y > (double)2.0F) {
                  this.field_70179_y = (double)2.0F;
               }

               double velocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
               gh = 1.55;
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh), (int)this.field_70161_v);
               if (bid != Blocks.field_150350_a) {
                  this.field_70181_x += 0.07;
                  this.field_70163_u += 0.1;
               } else {
                  this.field_70181_x -= 0.018;
               }

               obstruction_factor = (double)0.0F;
               dist = 2;
               dist += (int)(velocity * (double)6.0F);

               for(int k = 1; k < dist; ++k) {
                  for(int i = 1; i < dist * 2; ++i) {
                     double dx = (double)i * Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                     double dz = (double)i * Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                     bid = this.field_70170_p.func_147439_a((int)(this.field_70165_t + dx), (int)this.field_70163_u - k, (int)(this.field_70161_v + dz));
                     if (bid != Blocks.field_150350_a) {
                        obstruction_factor += 0.04;
                     }
                  }
               }

               this.field_70181_x += obstruction_factor * 0.09;
               this.field_70163_u += obstruction_factor * 0.09;
               if (this.field_70181_x > (double)2.0F) {
                  this.field_70181_x = (double)2.0F;
               }

               double d4 = (double)this.field_70153_n.field_70177_z;

               for(d4 %= (double)360.0F; d4 < (double)0.0F; d4 += (double)360.0F) {
               }

               double d5 = (double)this.field_70177_z;

               for(d5 %= (double)360.0F; d5 < (double)0.0F; d5 += (double)360.0F) {
               }

               for(relative_g = (d4 - d5) % (double)180.0F; relative_g < (double)0.0F; relative_g += (double)180.0F) {
               }

               if (relative_g > (double)90.0F) {
                  relative_g -= (double)180.0F;
               }

               if (velocity > 0.1) {
                  d4 = (double)1.5F - velocity;
                  d4 = Math.abs(d4);
                  if (d4 < 0.01) {
                     d4 = 0.01;
                  }

                  if (d4 > 0.9) {
                     d4 = 0.9;
                  }

                  this.field_70177_z = this.field_70153_n.field_70177_z + (float)(relative_g * d4);
               } else {
                  this.field_70177_z = this.field_70153_n.field_70177_z;
               }

               relative_g = Math.abs(relative_g) * velocity;
               if (relative_g > (double)50.0F) {
                  relative_g = (double)0.0F;
               }

               if (this.field_70181_x > (double)0.0F) {
                  this.field_70125_A = 360.0F - 2.0F * (float)velocity;
               } else {
                  this.field_70125_A = 2.0F * (float)velocity;
               }

               this.func_70101_b(this.field_70177_z, this.field_70125_A);
               double newvelocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
               double rr = Math.atan2(this.field_70153_n.field_70179_y, this.field_70153_n.field_70159_w);
               double rhm = Math.atan2(this.field_70179_y, this.field_70159_w);
               double rhdir = Math.toRadians((double)((this.field_70153_n.field_70177_z + 90.0F) % 360.0F));
               rt = (double)0.0F;
               pi = 3.1415926545;
               deltav = (double)0.0F;
               double im = (double)pp.field_70701_bs;
               if (OreSpawnMain.flyup_keystate != 0) {
                  this.field_70181_x += 0.04;
                  this.field_70181_x += velocity * 0.05;
               }

               double rdv = Math.abs(rhm - rhdir) % (pi * (double)2.0F);
               if (rdv > pi) {
                  rdv -= pi * (double)2.0F;
               }

               rdv = Math.abs(rdv);
               if (Math.abs(newvelocity) < 0.01) {
                  rdv = (double)0.0F;
               }

               if (rdv > (double)1.5F) {
                  newvelocity = -newvelocity;
               }

               if (Math.abs(im) > (double)0.001F) {
                  if (im > (double)0.0F) {
                     deltav = 0.03;
                     if (max_speed > 0.85) {
                        deltav += 0.05;
                     }
                  } else {
                     max_speed = 0.35;
                     deltav = -0.03;
                  }

                  newvelocity += deltav;
                  if (newvelocity >= (double)0.0F) {
                     if (newvelocity > max_speed) {
                        newvelocity = max_speed;
                     }

                     this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
                     this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
                  } else {
                     if (newvelocity < -max_speed) {
                        newvelocity = -max_speed;
                     }

                     newvelocity = -newvelocity;
                     this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity;
                     this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity;
                  }
               } else if (newvelocity >= (double)0.0F) {
                  this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
                  this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
               } else {
                  this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity * (double)-1.0F;
                  this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity * (double)-1.0F;
               }
            }

            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.985;
            this.field_70181_x *= 0.94;
            this.field_70179_y *= 0.985;
            if (!this.field_70170_p.field_72995_K) {
               list = this.field_70170_p.func_72839_b(this, this.field_70121_D.func_72314_b((double)2.25F, (double)2.0F, (double)2.25F));
               if (list != null && !list.isEmpty()) {
                  for(int l = 0; l < list.size(); ++l) {
                     listEntity = (Entity)list.get(l);
                     if (listEntity != this.field_70153_n && !listEntity.field_70128_L && listEntity.func_70104_M()) {
                        listEntity.func_70108_f(this);
                     }
                  }
               }
            }

            if (this.field_70153_n != null && this.field_70153_n.field_70128_L) {
               this.field_70153_n = null;
            }
         }

         if (this.getActivity() == 1) {
            this.func_70619_bc();
         }

      }
   }

   public void func_70043_V() {
      if (this.field_70153_n != null) {
         float f = 0.75F;
         this.field_70153_n.func_70107_b(this.field_70165_t - (double)f * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + this.func_70042_X() + this.field_70153_n.func_70033_W(), this.field_70161_v + (double)f * Math.cos(Math.toRadians((double)this.field_70177_z)));
      }

   }

   protected void playTameEffect(boolean par1) {
      String s = "heart";
      if (!par1) {
         s = "smoke";
      }

      for(int i = 0; i < 20; ++i) {
         double d0 = this.field_70146_Z.nextGaussian() * 0.08;
         double d1 = this.field_70146_Z.nextGaussian() * 0.08;
         double d2 = this.field_70146_Z.nextGaussian() * 0.08;
         this.field_70170_p.func_72869_a(s, this.field_70165_t + (double)((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 2.5F), this.field_70163_u + (double)0.5F + (double)this.field_70146_Z.nextFloat() * (double)1.5F, this.field_70161_v + (double)((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 2.5F), d0, d1, d2);
      }

   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (var2 != null && (var2.func_77973_b() == Items.field_151082_bd || var2.func_77973_b() == Items.field_151076_bf || var2.func_77973_b() == Items.field_151147_al) && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
         }

         this.wasfed = 1;
         this.shouldattack = 0;
         this.playTameEffect(true);
         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               ItemStack var3 = null;
            }
         }

         return false;
      } else if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlayer && this.field_70153_n != par1EntityPlayer) {
         return true;
      } else {
         if (var2 == null && par1EntityPlayer.func_70068_e(this) < (double)25.0F && !this.field_70170_p.field_72995_K) {
            if (this.wasfed == 0) {
               this.func_70661_as().func_75497_a(par1EntityPlayer, 1.2);
               this.shouldattack = 1;
               return false;
            }

            par1EntityPlayer.func_70078_a(this);
            this.wasfed = 0;
         }

         return true;
      }
   }

   public int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public void setAttacking(int par1) {
      if (this.field_70170_p == null || !this.field_70170_p.field_72995_K) {
         this.field_70180_af.func_75692_b(20, (byte)par1);
      }
   }

   public int getActivity() {
      return this.field_70180_af.func_75683_a(21);
   }

   public void setActivity(int par1) {
      if (this.field_70170_p == null || !this.field_70170_p.field_72995_K) {
         this.field_70180_af.func_75692_b(21, (byte)par1);
      }
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else {
         return this.field_70153_n == null;
      }
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      par1NBTTagCompound.func_74768_a("CephaWasFed", this.wasfed);
      par1NBTTagCompound.func_74768_a("CephaAttacking", this.getAttacking());
      par1NBTTagCompound.func_74768_a("CephaActivity", this.getActivity());
      par1NBTTagCompound.func_74768_a("CephaHitByPlayer", this.hit_by_player);
      par1NBTTagCompound.func_74768_a("CephaBadMood", this.badmood);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.wasfed = par1NBTTagCompound.func_74762_e("CephaWasFed");
      this.hit_by_player = par1NBTTagCompound.func_74762_e("CephaHitByPlayer");
      this.badmood = par1NBTTagCompound.func_74762_e("CephaBadMood");
      this.setAttacking(par1NBTTagCompound.func_74762_e("CephaAttacking"));
      this.setActivity(par1NBTTagCompound.func_74762_e("CephaActivity"));
   }
}
