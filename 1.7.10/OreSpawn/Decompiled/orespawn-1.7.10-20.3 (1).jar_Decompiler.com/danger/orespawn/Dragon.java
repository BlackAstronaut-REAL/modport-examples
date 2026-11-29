package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class Dragon extends EntityTameable {
   private int boatPosRotationIncrements;
   private double boatX;
   private double boatY;
   private double boatZ;
   private double boatYaw;
   private double boatPitch;
   private double boatYawHead;
   private int updateit;
   private int color;
   private int playing;
   private GenericTargetSorter TargetSorter;
   private RenderInfo renderdata;
   private int hurt_timer;
   private int wing_sound;
   private ChunkCoordinates currentFlightTarget;
   private boolean target_in_sight;
   private int owner_flying;
   private int flyaway;
   private int stuck_count;
   private int lastX;
   private int lastZ;
   private int unstick_timer;
   private int fireballticker;
   private float moveSpeed;
   private float deltasmooth;
   private int dragontype;
   private int closest;
   private int tx;
   private int ty;
   private int tz;

   public Dragon(World par1World) {
      super(par1World);
      this.updateit = 1;
      this.color = 1;
      this.playing = 0;
      this.TargetSorter = null;
      this.renderdata = new RenderInfo();
      this.hurt_timer = 0;
      this.wing_sound = 0;
      this.currentFlightTarget = null;
      this.target_in_sight = false;
      this.owner_flying = 0;
      this.flyaway = 0;
      this.stuck_count = 0;
      this.lastX = 0;
      this.lastZ = 0;
      this.unstick_timer = 0;
      this.fireballticker = 0;
      this.moveSpeed = 0.32F;
      this.deltasmooth = 0.0F;
      this.dragontype = 0;
      this.closest = 99999;
      this.tx = 0;
      this.ty = 0;
      this.tz = 0;
      this.func_70105_a(1.5F, 1.25F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 100;
      this.field_70174_ab = 1000;
      this.field_70178_ae = true;
      this.func_70904_g(false);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIFollowOwner(this, 1.1F, 12.0F, 2.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAITempt(this, (double)1.25F, Items.field_151082_bd, false));
      this.field_70714_bg.func_75776_a(3, new MyEntityAIWander(this, 0.75F));
      this.field_70714_bg.func_75776_a(4, new EntityAIWatchClosest(this, EntityPlayer.class, 9.0F));
      this.field_70714_bg.func_75776_a(5, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(6, new EntityAIMoveIndoors(this));
      if (OreSpawnMain.PlayNicely == 0) {
         this.field_70715_bh.func_75776_a(1, new EntityAINearestAttackableTarget(this, EntityLiving.class, 0, true, false, IMob.field_82192_a));
      }

      this.field_70715_bh.func_75776_a(2, new EntityAIHurtByTarget(this, false));
      this.field_70153_n = null;
      this.TargetSorter = new GenericTargetSorter(this);
      this.renderdata = new RenderInfo();
   }

   public Dragon(World par1World, double par2, double par4, double par6) {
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
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)35.0F);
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
      this.field_70180_af.func_75682_a(22, 0);
      this.field_70180_af.func_75682_a(24, 1);
      this.setActivity(0);
      this.setAttacking(0);
      this.func_70903_f(false);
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
      return 200;
   }

   public int getDragonHealth() {
      return (int)this.func_110143_aJ();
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
      return 14;
   }

   protected void func_70664_aZ() {
      super.func_70664_aZ();
      this.field_70181_x += (double)0.25F;
   }

   public boolean func_70650_aV() {
      return true;
   }

   private boolean scan_it(int x, int y, int z, int dx, int dy, int dz) {
      int found = 0;

      for(int i = -dy; i <= dy; ++i) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + dx, y + i, z + j);
            if (bid == Blocks.field_150353_l || bid == Blocks.field_150356_k) {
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
            if (bid == Blocks.field_150353_l || bid == Blocks.field_150356_k) {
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
            if (bid == Blocks.field_150353_l || bid == Blocks.field_150356_k) {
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
            if (bid == Blocks.field_150353_l || bid == Blocks.field_150356_k) {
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
            if (bid == Blocks.field_150353_l || bid == Blocks.field_150356_k) {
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
            if (bid == Blocks.field_150353_l || bid == Blocks.field_150356_k) {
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

   public boolean func_70648_aU() {
      return true;
   }

   public String func_70639_aQ() {
      if (this.func_70906_o()) {
         return null;
      } else {
         return this.getAttacking() == 1 && this.field_70153_n == null ? "orespawn:roar" : null;
      }
   }

   protected String func_70621_aR() {
      return "orespawn:alo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:alo_death";
   }

   protected float func_70599_aP() {
      return 0.6F;
   }

   public float func_70647_i() {
      return 0.75F;
   }

   public boolean func_70104_M() {
      return false;
   }

   public double func_70042_X() {
      return 1.3;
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
      int i = 1 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var4 = 0; var4 < i; ++var4) {
         this.dropItemRand(Items.field_151082_bd, 1);
      }

   }

   public boolean func_70652_k(Entity par1Entity) {
      double ks = (double)1.75F;
      double inair = 0.1;
      float iskraken = 1.0F;
      if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
         if (par1Entity instanceof Kraken) {
            iskraken = 2.0F;
         }

         par1Entity.func_70097_a(DamageSource.func_76358_a(this), iskraken * 35.0F);
         float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
         if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
            inair *= (double)2.0F;
         }

         par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
      }

      return true;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      Entity e = null;
      if (this.hurt_timer > 0) {
         return false;
      } else if (par1DamageSource.func_76355_l().equals("cactus")) {
         return ret;
      } else if (par1DamageSource.func_76355_l().equals("inFire")) {
         return ret;
      } else if (par1DamageSource.func_76355_l().equals("onFire")) {
         return ret;
      } else if (par1DamageSource.func_76355_l().equals("lava")) {
         return ret;
      } else if (par1DamageSource.func_76355_l().equals("inWall")) {
         return ret;
      } else {
         this.func_70904_g(false);
         this.setActivity(1);
         e = par1DamageSource.func_76346_g();
         if (e != null && e instanceof BetterFireball && this.dragontype == 0) {
            e.func_70106_y();
            return ret;
         } else if (e != null && e instanceof IceBall && this.dragontype != 0) {
            e.func_70106_y();
            return ret;
         } else if (e != null && e instanceof WaterBall && this.dragontype != 0) {
            e.func_70106_y();
            return ret;
         } else if (e != null && e instanceof EntitySmallFireball && this.dragontype == 0) {
            e.func_70106_y();
            return ret;
         } else if (e != null && e instanceof Dragon) {
            return false;
         } else if (e != null && e instanceof Spyro) {
            return false;
         } else {
            ret = super.func_70097_a(par1DamageSource, par2);
            this.hurt_timer = 20;
            if (e != null && e instanceof EntityLivingBase) {
               if (this.func_70909_n() && e instanceof EntityPlayer) {
                  return false;
               }

               this.func_70624_b((EntityLivingBase)e);
               this.func_70784_b(e);
               this.func_70661_as().func_75497_a((EntityLivingBase)e, 1.2);
               ret = true;
            }

            return ret;
         }
      }
   }

   public void func_70619_bc() {
      EntityLivingBase e = null;
      super.func_70619_bc();
      if (!this.func_70906_o() && this.getActivity() == 0 && this.field_70153_n == null && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL && this.field_70170_p.field_73012_v.nextInt(10) == 1) {
         e = this.findSomethingToAttack();
         if (e != null) {
            this.setActivity(1);
         }
      }

   }

   public void always_do() {
      EntityPlayer p = null;
      if (this.field_70170_p.field_73012_v.nextInt(250) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
         this.func_70691_i(2.0F);
      }

      if (!this.func_70906_o()) {
         this.owner_flying = 0;
         if (this.func_70909_n() && this.func_70902_q() != null && this.field_70153_n == null && !this.func_70906_o()) {
            p = (EntityPlayer)this.func_70902_q();
            if (p.field_71075_bZ.field_75100_b) {
               this.owner_flying = 1;
               this.setActivity(1);
            }
         }

         if (this.func_70909_n() && this.func_70902_q() != null && !this.func_70906_o()) {
            p = (EntityPlayer)this.func_70902_q();
            if (this.func_70068_e(p) > (double)400.0F) {
               this.setActivity(1);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(50) == 1 && !this.func_70906_o() && !this.target_in_sight && this.field_70153_n == null) {
            if (this.field_70170_p.field_73012_v.nextInt(15) == 1) {
               this.setActivity(1);
            } else {
               this.setActivity(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(25) == 0 && !this.target_in_sight && this.field_70153_n == null) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 11; ++i) {
               int j = i;
               if (i > 4) {
                  j = 4;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 6) {
                  ++i;
               }
            }

            if (this.closest < 99999) {
               this.setActivity(0);
               this.func_70661_as().func_75492_a((double)this.tx, (double)(this.ty - 1), (double)this.tz, (double)1.0F);
               if (this.func_70058_J()) {
                  this.func_70691_i(1.0F);
                  this.func_85030_a("splash", 1.0F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);
               }
            }
         }

      }
   }

   public void fly_with_rider() {
      EntityLivingBase e = null;
      int freq = 7;
      if (!this.field_70128_L) {
         if (!this.func_70906_o()) {
            if (!this.field_70170_p.field_72995_K) {
               if (this.field_70170_p.field_73012_v.nextInt(freq) == 1 && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
                  if (this.field_70170_p.field_73012_v.nextInt(250) == 0) {
                     this.func_70624_b((EntityLivingBase)null);
                  }

                  e = this.func_70638_az();
                  if (e != null && !e.func_70089_S()) {
                     this.func_70624_b((EntityLivingBase)null);
                     e = null;
                  }

                  if (e == null) {
                     e = this.findSomethingToAttack();
                  }

                  if (e != null) {
                     this.setAttacking(1);
                     if (this.func_70068_e(e) < (double)((7.0F + e.field_70130_N / 2.0F) * (7.0F + e.field_70130_N / 2.0F))) {
                        this.func_70652_k(e);
                     }

                     return;
                  }

                  this.setAttacking(0);
               }

            }
         }
      }
   }

   protected void func_70629_bd() {
      if (this.field_70153_n == null) {
         super.func_70629_bd();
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
      } else if (par1EntityLiving instanceof LurkingTerror) {
         return false;
      } else if (par1EntityLiving instanceof EnderReaper) {
         return false;
      } else if (par1EntityLiving instanceof TerribleTerror) {
         return false;
      } else if (par1EntityLiving instanceof LeafMonster) {
         return false;
      } else if (par1EntityLiving instanceof CreepingHorror) {
         return false;
      } else if (par1EntityLiving instanceof Triffid) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else if (par1EntityLiving instanceof Mothra) {
         return true;
      } else if (par1EntityLiving instanceof Kraken) {
         return true;
      } else {
         return par1EntityLiving instanceof EntityPlayer ? false : false;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)20.0F, (double)20.0F, (double)20.0F));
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

   public boolean func_145773_az() {
      return false;
   }

   public boolean func_70601_bi() {
      Dragon target = null;
      if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         target = (Dragon)this.field_70170_p.func_72857_a(Dragon.class, this.field_70121_D.func_72314_b((double)16.0F, (double)6.0F, (double)16.0F), this);
         if (target != null) {
            return false;
         } else if (this.field_70170_p.field_73011_w.field_76574_g == OreSpawnMain.DimensionID4) {
            return true;
         } else {
            return !(this.field_70163_u < (double)50.0F);
         }
      }
   }

   public boolean canSeeTarget(double pX, double pY, double pZ) {
      return this.field_70170_p.func_72901_a(Vec3.func_72443_a(this.field_70165_t, this.field_70163_u + (double)0.75F, this.field_70161_v), Vec3.func_72443_a(pX, pY, pZ), false) == null;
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
      EntityLivingBase e = null;
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (this.hurt_timer > 0) {
         --this.hurt_timer;
      }

      if (this.getActivity() == 1) {
         ++this.wing_sound;
         if (this.wing_sound > 20) {
            if (!this.field_70170_p.field_72995_K) {
               this.field_70170_p.func_72956_a(this, "orespawn:MothraWings", 0.5F, 1.0F);
            }

            this.wing_sound = 0;
         }
      }

      if (this.func_70090_H()) {
         this.field_70181_x += 0.07;
      }

      if (!this.field_70170_p.field_72995_K) {
         if (this.getActivity() == 0 && this.func_70909_n() && this.func_70902_q() != null && !this.func_70906_o()) {
            e = this.func_70902_q();
            if (this.func_70068_e(e) > (double)144.0F) {
               this.setActivity(1);
            }
         }

      }
   }

   private void fly_without_rider() {
      int xdir = 1;
      int zdir = 1;
      int keep_trying = 50;
      int do_new = 0;
      double ox = (double)0.0F;
      double oy = (double)0.0F;
      double oz = (double)0.0F;
      int has_owner = 0;
      EntityLivingBase e = null;
      double speed_factor = (double)0.5F;
      double var1 = (double)0.0F;
      double var3 = (double)0.0F;
      double var5 = (double)0.0F;
      double yoff = (double)1.25F;
      double xzoff = (double)2.25F;
      double gh = (double)1.25F;
      double obstruction_factor = (double)0.0F;
      double velocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
      EntitySmallFireball sf = null;
      BetterFireball bf = null;
      IceBall ib = null;
      WaterBall wb = null;
      int toofar = 0;
      if (this.currentFlightTarget == null) {
         do_new = 1;
         this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
      }

      if (!this.func_70906_o()) {
         if (this.field_70153_n == null) {
            if (this.unstick_timer > 0) {
               --this.unstick_timer;
            }

            if (this.lastX == (int)this.field_70165_t && this.lastZ == (int)this.field_70161_v) {
               ++this.stuck_count;
               if (this.stuck_count > 50) {
                  this.stuck_count = 0;
                  this.unstick_timer = 100;
                  this.target_in_sight = false;
                  this.setAttacking(0);
                  do_new = 1;
               }
            } else {
               this.stuck_count = 0;
               this.lastX = (int)this.field_70165_t;
               this.lastZ = (int)this.field_70161_v;
            }

            if (this.field_70163_u < (double)this.currentFlightTarget.field_71572_b + (double)2.0F) {
               this.field_70181_x *= 0.7;
            } else if (this.field_70163_u > (double)this.currentFlightTarget.field_71572_b - (double)2.0F) {
               this.field_70181_x *= (double)0.5F;
            } else {
               this.field_70181_x *= 0.61;
            }

            if (this.field_70170_p.field_73012_v.nextInt(300) == 1) {
               do_new = 1;
            }

            if (this.func_70909_n() && this.func_70902_q() != null) {
               e = this.func_70902_q();
               has_owner = 1;
               ox = e.field_70165_t;
               oy = e.field_70163_u;
               oz = e.field_70161_v;
               if (this.func_70068_e(e) > (double)144.0F) {
                  toofar = 1;
                  this.target_in_sight = false;
                  this.setAttacking(0);
                  this.flyaway = 0;
                  do_new = 1;
               }
            }

            if (this.flyaway > 0) {
               --this.flyaway;
            }

            if (toofar == 0 && this.unstick_timer == 0 && this.flyaway == 0 && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL && this.field_70170_p.field_73012_v.nextInt(9) == 1) {
               e = this.findSomethingToAttack();
               if (e != null) {
                  if (this.func_70909_n() && this.func_110143_aJ() / (float)this.mygetMaxHealth() < 0.25F) {
                     this.setActivity(1);
                     this.setAttacking(0);
                     this.target_in_sight = false;
                     do_new = 0;
                     this.currentFlightTarget.func_71571_b((int)(this.field_70165_t + (this.field_70165_t - e.field_70165_t)), (int)(this.field_70163_u + (double)1.0F), (int)(this.field_70161_v + (this.field_70161_v - e.field_70161_v)));
                  } else {
                     this.setActivity(1);
                     this.setAttacking(1);
                     this.target_in_sight = true;
                     this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)(e.field_70163_u + (double)1.0F), (int)e.field_70161_v);
                     do_new = 0;
                     if (this.func_70068_e(e) < (double)((5.0F + e.field_70130_N / 2.0F) * (5.0F + e.field_70130_N / 2.0F))) {
                        this.func_70652_k(e);
                        this.flyaway = 5 + this.field_70170_p.field_73012_v.nextInt(10);
                        do_new = 1;
                     } else if (this.func_70068_e(e) < (double)256.0F && !this.func_70090_H() && this.getDragonFire() >= 1) {
                        double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
                        double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
                        if (this.dragontype == 0) {
                           if (this.getDragonFire() == 1) {
                              sf = new EntitySmallFireball(this.field_70170_p, this, e.field_70165_t - cx, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff), e.field_70161_v - cz);
                              sf.func_70012_b(cx, this.field_70163_u + yoff, cz, this.field_70177_z, 0.0F);
                              sf.func_70107_b(cx, this.field_70163_u + yoff, cz);
                              this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                              this.field_70170_p.func_72838_d(sf);
                           } else {
                              bf = new BetterFireball(this.field_70170_p, this, e.field_70165_t - cx, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff), e.field_70161_v - cz);
                              bf.func_70012_b(cx, this.field_70163_u + yoff, cz, this.field_70177_z, 0.0F);
                              bf.func_70107_b(cx, this.field_70163_u + yoff, cz);
                              this.field_70170_p.func_72956_a(this, "random.fuse", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                              this.field_70170_p.func_72838_d(bf);
                           }
                        } else if (this.getDragonFire() == 1) {
                           wb = new WaterBall(this.field_70170_p, e.field_70165_t - this.field_70165_t, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff), e.field_70161_v - this.field_70161_v);
                           wb.func_70012_b(this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + yoff, this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z)), this.field_70759_as, this.field_70125_A);
                           var3 = e.field_70165_t - wb.field_70165_t;
                           var5 = e.field_70163_u + (double)0.25F - wb.field_70163_u;
                           double var7 = e.field_70161_v - wb.field_70161_v;
                           float var9 = MathHelper.func_76133_a(var3 * var3 + var7 * var7) * 0.2F;
                           wb.func_70186_c(var3, var5 + (double)var9, var7, 1.4F, 5.0F);
                           this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                           this.field_70170_p.func_72838_d(wb);
                        } else {
                           ib = new IceBall(this.field_70170_p, e.field_70165_t - this.field_70165_t, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff), e.field_70161_v - this.field_70161_v);
                           ib.func_70012_b(this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + yoff, this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z)), this.field_70759_as, this.field_70125_A);
                           ib.setSpecial();
                           ib.setIceBall();
                           var3 = e.field_70165_t - ib.field_70165_t;
                           var5 = e.field_70163_u + (double)0.25F - ib.field_70163_u;
                           double var7 = e.field_70161_v - ib.field_70161_v;
                           float var9 = MathHelper.func_76133_a(var3 * var3 + var7 * var7) * 0.2F;
                           ib.func_70186_c(var3, var5 + (double)var9, var7, 1.4F, 5.0F);
                           this.field_70170_p.func_72956_a(this, "random.fuse", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                           this.field_70170_p.func_72838_d(ib);
                        }
                     }
                  }
               } else {
                  this.target_in_sight = false;
                  this.flyaway = 0;
                  this.setAttacking(0);
               }
            }

            if (this.currentFlightTarget.func_71569_e((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 2.1F) {
               do_new = 1;
            }

            if (do_new != 0 && !this.target_in_sight || do_new != 0 && this.flyaway != 0) {
               for(Block bid = Blocks.field_150348_b; bid != Blocks.field_150350_a && keep_trying != 0; --keep_trying) {
                  int gox = (int)this.field_70165_t;
                  int goy = (int)this.field_70163_u;
                  int goz = (int)this.field_70161_v;
                  if (has_owner == 1 && this.unstick_timer == 0) {
                     gox = (int)ox;
                     goy = (int)oy;
                     goz = (int)oz;
                     if (this.owner_flying == 0) {
                        zdir = this.field_70170_p.field_73012_v.nextInt(10) + 4;
                        xdir = this.field_70170_p.field_73012_v.nextInt(10) + 4;
                     } else {
                        zdir = this.field_70170_p.field_73012_v.nextInt(6);
                        xdir = this.field_70170_p.field_73012_v.nextInt(6);
                     }
                  } else {
                     zdir = this.field_70170_p.field_73012_v.nextInt(10) + 16;
                     xdir = this.field_70170_p.field_73012_v.nextInt(10) + 16;
                  }

                  if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                     zdir = -zdir;
                  }

                  if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                     xdir = -xdir;
                  }

                  this.currentFlightTarget.func_71571_b(gox + xdir, goy + this.field_70170_p.field_73012_v.nextInt(9 + this.owner_flying * 2) - 4, goz + zdir);
                  bid = this.field_70170_p.func_147439_a(this.currentFlightTarget.field_71574_a, this.currentFlightTarget.field_71572_b, this.currentFlightTarget.field_71573_c);
                  if (bid == Blocks.field_150350_a && !this.canSeeTarget((double)this.currentFlightTarget.field_71574_a, (double)this.currentFlightTarget.field_71572_b, (double)this.currentFlightTarget.field_71573_c)) {
                     bid = Blocks.field_150348_b;
                  }
               }
            }

            obstruction_factor = (double)0.0F;
            int dist = 2;
            dist += (int)(velocity * (double)4.0F);

            for(int k = 1; k < dist; ++k) {
               for(int i = 1; i < dist * 2; ++i) {
                  double dx = (double)i * Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                  double dz = (double)i * Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                  Block bid = this.field_70170_p.func_147439_a((int)(this.field_70165_t + dx), (int)this.field_70163_u - k, (int)(this.field_70161_v + dz));
                  if (bid != Blocks.field_150350_a) {
                     obstruction_factor += 0.05;
                  }
               }
            }

            this.field_70181_x += obstruction_factor * 0.05;
            this.field_70163_u += obstruction_factor * 0.05;
            speed_factor = (double)0.5F;
            var1 = (double)this.currentFlightTarget.field_71574_a + (double)0.5F - this.field_70165_t;
            var3 = (double)this.currentFlightTarget.field_71572_b + 0.1 - this.field_70163_u;
            var5 = (double)this.currentFlightTarget.field_71573_c + (double)0.5F - this.field_70161_v;
            if (this.owner_flying != 0) {
               speed_factor = (double)1.75F;
               if (this.func_70909_n() && this.func_70902_q() != null) {
                  e = this.func_70902_q();
                  if (this.func_70068_e(e) > (double)49.0F) {
                     speed_factor = (double)3.5F;
                  }
               }
            }

            this.field_70159_w += (Math.signum(var1) - this.field_70159_w) * 0.15 * speed_factor;
            this.field_70181_x += (Math.signum(var3) - this.field_70181_x) * 0.21 * speed_factor;
            this.field_70179_y += (Math.signum(var5) - this.field_70179_y) * 0.15 * speed_factor;
            float var7 = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * (double)180.0F / Math.PI) - 90.0F;
            float var8 = MathHelper.func_76142_g(var7 - this.field_70177_z);
            this.field_70701_bs = (float)((double)0.75F * speed_factor);
            this.field_70177_z += var8 / 4.0F;
            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
         }
      }
   }

   public void func_70636_d() {
      List list = null;
      Entity listEntity = null;
      double d6 = (double)(this.field_70146_Z.nextFloat() * 2.0F - 1.0F);
      double d7 = (double)(this.field_70146_Z.nextInt(2) * 2 - 1) * 0.7;
      double obstruction_factor = (double)0.0F;
      double relative_g = (double)0.0F;
      double max_speed = 0.95;
      double gh = (double)1.0F;
      double rt = (double)0.0F;
      double pi = 3.1415926545;
      double deltav = (double)0.0F;
      int dist = 2;
      BetterFireball bf = null;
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
               this.field_70759_as = this.field_70177_z;
               --this.boatPosRotationIncrements;
            }
         } else {
            if (this.getActivity() != 0) {
               if (this.fireballticker > 0) {
                  --this.fireballticker;
               }

               if (this.field_70153_n == null) {
                  this.fly_without_rider();
               } else {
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
                  gh = (double)1.25F;
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh), (int)this.field_70161_v);
                  if (bid != Blocks.field_150350_a) {
                     this.field_70181_x += 0.03;
                     this.field_70163_u += 0.1;
                  } else {
                     this.field_70181_x -= 0.018;
                  }

                  obstruction_factor = (double)0.0F;
                  dist = 3;
                  dist += (int)(velocity * (double)7.0F);

                  for(int k = 1; k < dist; ++k) {
                     for(int i = 1; i < dist * 2; ++i) {
                        double dx = (double)i * Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                        double dz = (double)i * Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                        bid = this.field_70170_p.func_147439_a((int)(this.field_70165_t + dx), (int)this.field_70163_u - k, (int)(this.field_70161_v + dz));
                        if (bid != Blocks.field_150350_a) {
                           obstruction_factor += 0.05;
                        }
                     }
                  }

                  this.field_70181_x += obstruction_factor * 0.07;
                  this.field_70163_u += obstruction_factor * 0.07;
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

                  if (velocity > 0.01) {
                     d4 = 1.85 - velocity;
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

                  this.field_70125_A = 2.0F * (float)velocity;
                  this.func_70101_b(this.field_70177_z, this.field_70125_A);
                  double newvelocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
                  double rr = Math.atan2(this.field_70153_n.field_70179_y, this.field_70153_n.field_70159_w);
                  double rhm = Math.atan2(this.field_70179_y, this.field_70159_w);
                  double rhdir = Math.toRadians((double)((this.field_70153_n.field_70177_z + 90.0F) % 360.0F));
                  rt = (double)0.0F;
                  pi = 3.1415926545;
                  deltav = (double)0.0F;
                  float im = pp.field_70701_bs;
                  if (OreSpawnMain.flyup_keystate != 0) {
                     this.field_70181_x += 0.03;
                     this.field_70181_x += velocity * 0.036;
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

                  if (Math.abs(im) > 0.001F) {
                     if (im > 0.0F) {
                        deltav = 0.025;
                        if (max_speed > (double)1.0F) {
                           deltav += 0.05;
                        }

                        if (this.deltasmooth < 0.0F) {
                           this.deltasmooth = 0.0F;
                        }

                        this.deltasmooth = (float)((double)this.deltasmooth + deltav / (double)10.0F);
                        if ((double)this.deltasmooth > deltav) {
                           this.deltasmooth = (float)deltav;
                        }
                     } else {
                        max_speed = 0.35;
                        deltav = -0.02;
                        if (this.deltasmooth > 0.0F) {
                           this.deltasmooth = 0.0F;
                        }

                        this.deltasmooth = (float)((double)this.deltasmooth + deltav / (double)10.0F);
                        if ((double)this.deltasmooth < deltav) {
                           this.deltasmooth = (float)deltav;
                        }
                     }

                     newvelocity += (double)this.deltasmooth;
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

                  if (this.fireballticker == 0) {
                     double xzoff = (double)4.0F;
                     double yoff = (double)-0.25F;
                     if (this.getDragonType() == 0) {
                        if (pp.field_70702_br > 0.001F) {
                           bf = new BetterFireball(this.field_70170_p, this, (double)0.0F, (double)0.0F, (double)0.0F);
                           bf.setNotMe();
                           bf.setSmall();
                           double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
                           double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
                           bf.func_70107_b(cx, this.field_70163_u + yoff, cz);
                           cx = Math.cos(Math.toRadians((double)(pp.field_70759_as + 90.0F)));
                           cz = Math.sin(Math.toRadians((double)(pp.field_70759_as + 90.0F)));
                           double cy = -Math.sin(Math.toRadians((double)pp.field_70125_A));
                           double d3 = (double)MathHelper.func_76133_a(cx * cx + cy * cy + cz * cz);
                           bf.field_70232_b = cx / d3 * 0.15;
                           bf.field_70233_c = cy / d3 * 0.15;
                           bf.field_70230_d = cz / d3 * 0.15;
                           bf.field_70159_w = this.field_70159_w;
                           bf.field_70181_x = this.field_70181_x;
                           bf.field_70179_y = this.field_70179_y;
                           bf.field_70165_t -= this.field_70159_w * (double)9.0F;
                           bf.field_70163_u -= this.field_70181_x * (double)9.0F;
                           bf.field_70161_v -= this.field_70179_y * (double)9.0F;
                           this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                           this.field_70170_p.func_72838_d(bf);
                           this.fireballticker = 10;
                        }

                        if (pp.field_70702_br < -0.001F) {
                           bf = new BetterFireball(this.field_70170_p, this, (double)0.0F, (double)0.0F, (double)0.0F);
                           bf.setNotMe();
                           double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
                           double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
                           bf.func_70107_b(cx, this.field_70163_u + yoff, cz);
                           cx = Math.cos(Math.toRadians((double)(pp.field_70759_as + 90.0F)));
                           cz = Math.sin(Math.toRadians((double)(pp.field_70759_as + 90.0F)));
                           double cy = -Math.sin(Math.toRadians((double)pp.field_70125_A));
                           double d3 = (double)MathHelper.func_76133_a(cx * cx + cy * cy + cz * cz);
                           bf.field_70232_b = cx / d3 * 0.1;
                           bf.field_70233_c = cy / d3 * 0.1;
                           bf.field_70230_d = cz / d3 * 0.1;
                           bf.field_70159_w = this.field_70159_w;
                           bf.field_70181_x = this.field_70181_x;
                           bf.field_70179_y = this.field_70179_y;
                           bf.field_70165_t -= this.field_70159_w * (double)9.0F;
                           bf.field_70163_u -= this.field_70181_x * (double)9.0F;
                           bf.field_70161_v -= this.field_70179_y * (double)9.0F;
                           this.field_70170_p.func_72956_a(this, "random.fuse", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                           this.field_70170_p.func_72838_d(bf);
                           this.fireballticker = 20;
                        }
                     } else {
                        if (pp.field_70702_br > 0.001F) {
                           double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
                           double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
                           WaterBall var2 = new WaterBall(this.field_70170_p, cx, this.field_70163_u + yoff, cz);
                           var2.func_70012_b(cx, this.field_70163_u + yoff, cz, pp.field_70177_z + 90.0F, pp.field_70125_A);
                           double var3 = Math.cos(Math.toRadians((double)(pp.field_70759_as + 90.0F)));
                           double var5 = -Math.sin(Math.toRadians((double)pp.field_70125_A));
                           double var77 = Math.sin(Math.toRadians((double)(pp.field_70759_as + 90.0F)));
                           float var9 = MathHelper.func_76133_a(var3 * var3 + var77 * var77) * 0.2F;
                           var2.func_70186_c(var3, var5 + (double)var9, var77, 1.4F, 5.0F);
                           var2.field_70165_t -= this.field_70159_w * (double)7.0F;
                           var2.field_70163_u -= this.field_70181_x * (double)7.0F;
                           var2.field_70161_v -= this.field_70179_y * (double)7.0F;
                           this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                           this.field_70170_p.func_72838_d(var2);
                           this.fireballticker = 5;
                        }

                        if (pp.field_70702_br < -0.001F) {
                           double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
                           double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
                           IceBall var2 = new IceBall(this.field_70170_p, cx, this.field_70163_u + yoff, cz);
                           var2.func_70012_b(cx, this.field_70163_u + yoff, cz, pp.field_70177_z + 90.0F, pp.field_70125_A);
                           var2.setSpecial();
                           var2.setIceBall();
                           double var3 = Math.cos(Math.toRadians((double)(pp.field_70177_z + 90.0F)));
                           double var5 = -Math.sin(Math.toRadians((double)pp.field_70125_A));
                           double var77 = Math.sin(Math.toRadians((double)(pp.field_70177_z + 90.0F)));
                           float var9 = MathHelper.func_76133_a(var3 * var3 + var77 * var77) * 0.2F;
                           var2.func_70186_c(var3, var5 + (double)var9, var77, 1.4F, 5.0F);
                           var2.field_70165_t -= this.field_70159_w * (double)7.0F;
                           var2.field_70163_u -= this.field_70181_x * (double)7.0F;
                           var2.field_70161_v -= this.field_70179_y * (double)7.0F;
                           var2.field_70159_w *= (double)2.0F;
                           var2.field_70181_x *= (double)2.0F;
                           var2.field_70179_y *= (double)2.0F;
                           this.field_70170_p.func_72956_a(this, "fireworks.launch", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                           this.field_70170_p.func_72838_d(var2);
                           this.fireballticker = 15;
                        }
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

                  this.fly_with_rider();
                  if (this.field_70153_n.field_70128_L) {
                     this.field_70153_n = null;
                  }
               }
            }

            this.always_do();
         }

      }
   }

   public void func_70043_V() {
      if (this.field_70153_n != null) {
         float f = 0.65F;
         this.field_70153_n.func_70107_b(this.field_70165_t - (double)f * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + this.func_70042_X() + this.field_70153_n.func_70033_W(), this.field_70161_v + (double)f * Math.cos(Math.toRadians((double)this.field_70177_z)));
      }

   }

   protected void func_70908_e(boolean par1) {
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

      if (!this.func_70909_n()) {
         if (var2 != null && var2.func_77973_b() == Items.field_151082_bd && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
            if (!this.field_70170_p.field_72995_K) {
               if (this.field_70170_p.field_73012_v.nextInt(5) == 1) {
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

            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }
      } else {
         if (!this.func_152114_e(par1EntityPlayer)) {
            return false;
         }

         if (var2 == null && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
            if (!this.field_70170_p.field_72995_K) {
               par1EntityPlayer.func_70078_a(this);
               this.setActivity(1);
               this.func_70904_g(false);
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Items.field_151082_bd && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
            if (this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)7);
            }

            if ((float)this.mygetMaxHealth() > this.func_110143_aJ()) {
               this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
            }

            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150330_I) && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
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
         }

         if (var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150432_aD) && par1EntityPlayer.func_70068_e(this) < (double)25.0F && this.func_152114_e(par1EntityPlayer)) {
            if (!this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)6);
               this.setDragonFire(0);
               par1EntityPlayer.func_146105_b(new ChatComponentText("Dragon fireballs extinguished."));
            }

            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Items.field_151033_d && par1EntityPlayer.func_70068_e(this) < (double)25.0F && this.func_152114_e(par1EntityPlayer)) {
            if (!this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)6);
               this.setDragonFire(1);
               par1EntityPlayer.func_146105_b(new ChatComponentText("Dragon fireballs lit!"));
            }

            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Items.field_151016_H && par1EntityPlayer.func_70068_e(this) < (double)25.0F && this.func_152114_e(par1EntityPlayer) && this.getDragonFire() > 0) {
            if (!this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)6);
               this.setDragonFire(2);
               par1EntityPlayer.func_146105_b(new ChatComponentText("Dragon fireballs supercharged!"));
            }

            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Items.field_151126_ay && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
            if (this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)7);
            }

            this.dragontype = 1;
            this.setDragonType(this.dragontype);
            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Items.field_151044_h && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
            if (this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)7);
            }

            this.dragontype = 0;
            this.setDragonType(this.dragontype);
            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && var2.func_77973_b() == Items.field_151045_i && par1EntityPlayer.func_70068_e(this) < (double)25.0F && this.func_152114_e(par1EntityPlayer) && !this.field_70170_p.field_72995_K) {
            Entity ent = null;
            Spyro d = null;
            ent = spawnCreature(this.field_70170_p, "Baby Dragon", this.field_70165_t, this.field_70163_u, this.field_70161_v);
            if (ent != null) {
               d = (Spyro)ent;
               if (this.func_70909_n()) {
                  d.func_70903_f(true);
                  d.func_152115_b(par1EntityPlayer.func_110124_au().toString());
               }

               this.func_70106_y();
            }

            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Items.field_151057_cb && par1EntityPlayer.func_70068_e(this) < (double)25.0F && this.func_152114_e(par1EntityPlayer)) {
            this.func_94058_c(var2.func_82833_r());
            if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
               --var2.field_77994_a;
               if (var2.field_77994_a <= 0) {
                  par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
               }
            }

            return true;
         }

         if (var2 != null && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
            if (!this.func_70906_o()) {
               this.func_70904_g(true);
               this.setActivity(0);
            } else {
               this.func_70904_g(false);
               this.setActivity(0);
            }

            return true;
         }
      }

      return false;
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151082_bd;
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

   public int getDragonFire() {
      return this.field_70180_af.func_75679_c(24);
   }

   public void setDragonFire(int par1) {
      if (!this.field_70170_p.field_72995_K) {
         this.field_70180_af.func_75692_b(24, par1);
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

   public void setDragonType(int par1) {
      this.field_70180_af.func_75692_b(22, par1);
   }

   public int getDragonType() {
      return this.field_70180_af.func_75679_c(22);
   }

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return null;
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else if (this.field_70153_n != null) {
         return false;
      } else {
         return !this.func_70909_n();
      }
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      par1NBTTagCompound.func_74768_a("DragonAttacking", this.getAttacking());
      par1NBTTagCompound.func_74768_a("DragonActivity", this.getActivity());
      par1NBTTagCompound.func_74768_a("DragonFire", this.getDragonFire());
      par1NBTTagCompound.func_74768_a("DragonType", this.getDragonType());
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.setAttacking(par1NBTTagCompound.func_74762_e("DragonAttacking"));
      this.setActivity(par1NBTTagCompound.func_74762_e("DragonActivity"));
      this.setDragonFire(par1NBTTagCompound.func_74762_e("DragonFire"));
      this.dragontype = par1NBTTagCompound.func_74762_e("DragonType");
      this.setDragonType(this.dragontype);
   }
}
