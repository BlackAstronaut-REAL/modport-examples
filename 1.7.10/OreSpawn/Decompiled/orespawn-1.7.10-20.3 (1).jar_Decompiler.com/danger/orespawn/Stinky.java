package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class Stinky extends EntityTameable {
   private ChunkCoordinates currentFlightTarget;
   private GenericTargetSorter TargetSorter = null;
   public int activity = 1;
   private int owner_flying = 0;
   private float moveSpeed = 0.3F;
   private int skin_color = -1;
   private int syncit = 0;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public Stinky(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
      this.moveSpeed = 0.3F;
      this.field_70174_ab = 1000;
      this.field_70178_ae = true;
      this.func_70661_as().func_75491_a(true);
      this.func_70904_g(false);
      this.field_70714_bg.func_75776_a(1, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(2, new EntityAIAvoidEntity(this, EntityMob.class, 8.0F, (double)0.3F, (double)0.4F));
      this.field_70714_bg.func_75776_a(3, new MyEntityAIFollowOwner(this, 1.15F, 12.0F, 2.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAITempt(this, (double)1.25F, Items.field_151082_bd, false));
      this.field_70714_bg.func_75776_a(5, new EntityAIPanic(this, (double)1.5F));
      this.field_70714_bg.func_75776_a(6, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
      this.field_70714_bg.func_75776_a(7, new MyEntityAIWander(this, 0.75F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(9, new EntityAIMoveIndoors(this));
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70728_aV = 35;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)10.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.activity = 1;
      this.field_70180_af.func_75682_a(22, 0);
      this.field_70180_af.func_75682_a(21, this.activity);
      this.field_70180_af.func_75682_a(20, 1);
      this.func_70904_g(false);
      this.func_70903_f(false);
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      par1NBTTagCompound.func_74768_a("SpyroActivity", this.field_70180_af.func_75679_c(21));
      par1NBTTagCompound.func_74768_a("SpyroFire", this.field_70180_af.func_75679_c(20));
      par1NBTTagCompound.func_74768_a("StinkySkin", this.field_70180_af.func_75679_c(22));
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.activity = par1NBTTagCompound.func_74762_e("SpyroActivity");
      this.field_70180_af.func_75692_b(21, this.activity);
      this.field_70180_af.func_75692_b(20, par1NBTTagCompound.func_74762_e("SpyroFire"));
      this.skin_color = par1NBTTagCompound.func_74762_e("StinkySkin");
      this.field_70180_af.func_75692_b(22, this.skin_color);
   }

   public int getActivity() {
      int i = this.field_70180_af.func_75679_c(21);
      this.activity = i;
      return i;
   }

   public void setActivity(int par1) {
      this.activity = par1;
      this.field_70180_af.func_75692_b(21, par1);
   }

   public int getSpyroFire() {
      return this.field_70180_af.func_75679_c(20);
   }

   public void setSpyroFire(int par1) {
      this.field_70180_af.func_75692_b(20, par1);
   }

   public int getSkin() {
      int i = this.field_70180_af.func_75679_c(22);
      this.skin_color = i;
      return i;
   }

   public void setSkin(int par1) {
      this.skin_color = par1;
      this.field_70180_af.func_75692_b(22, 0);
      this.field_70180_af.func_75692_b(22, par1);
   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70648_aU() {
      return true;
   }

   public int mygetMaxHealth() {
      return 100;
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (var2 != null && var2.func_77973_b() == Items.field_151082_bd && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
         if (!this.func_70909_n()) {
            if (!this.field_70170_p.field_72995_K) {
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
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
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150330_I) && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70903_f(false);
            this.func_70606_j((float)this.mygetMaxHealth());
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
      } else if (this.func_70909_n() && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         if (!this.func_70906_o()) {
            this.func_70904_g(true);
            this.setActivity(1);
         } else {
            this.func_70904_g(false);
         }

         return true;
      } else {
         return super.func_70085_c(par1EntityPlayer);
      }
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151082_bd;
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else {
         return !this.func_70909_n();
      }
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:duck_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:cryo_death";
   }

   protected float func_70599_aP() {
      return 0.6F;
   }

   public int func_70658_aO() {
      return 6;
   }

   protected Item func_146068_u() {
      return Items.field_151082_bd;
   }

   protected void func_70628_a(boolean par1, int par2) {
      int var3 = 0;
      if (this.func_70909_n()) {
         var3 = this.field_70170_p.field_73012_v.nextInt(4);
         ++var3;

         for(int var4 = 0; var4 < var3; ++var4) {
            this.func_145779_a(Items.field_151082_bd, 1);
         }
      }

   }

   protected float func_70647_i() {
      return this.func_70631_g_() ? (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.1F + 1.5F : (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.1F + 1.0F;
   }

   protected boolean func_70041_e_() {
      return true;
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   public boolean func_145773_az() {
      return false;
   }

   public boolean func_70601_bi() {
      if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         return this.findBuddies() <= 2;
      }
   }

   public EntityAgeable func_90011_a(EntityAgeable var1) {
      return null;
   }

   public float getAttackStrength(Entity par1Entity) {
      return 10.0F;
   }

   public boolean func_70652_k(Entity par1Entity) {
      float var2 = this.getAttackStrength(par1Entity);
      boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), var2);
      return var4;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (!par1DamageSource.func_76355_l().equals("cactus")) {
         ret = super.func_70097_a(par1DamageSource, par2);
         this.func_70904_g(false);
         this.setActivity(2);
      }

      return ret;
   }

   public boolean canSeeTarget(double pX, double pY, double pZ) {
      return this.field_70170_p.func_72901_a(Vec3.func_72443_a(this.field_70165_t, this.field_70163_u + (double)0.75F, this.field_70161_v), Vec3.func_72443_a(pX, pY, pZ), false) == null;
   }

   private void dropItemFront(Item index, int par1) {
      float f = 0.75F + Math.abs(this.field_70170_p.field_73012_v.nextFloat() * 0.75F);
      EntityItem var3 = new EntityItem(this.field_70170_p, this.field_70165_t - (double)f * Math.sin(Math.toRadians((double)this.field_70759_as)), this.field_70163_u + 0.9, this.field_70161_v + (double)f * Math.cos(Math.toRadians((double)this.field_70759_as)), new ItemStack(index, par1, 0));
      this.field_70170_p.func_72838_d(var3);
   }

   private void dropItemRear(Item index, int par1) {
      float f = 0.55F + Math.abs(this.field_70170_p.field_73012_v.nextFloat() * 0.55F);
      EntityItem var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)f * Math.sin(Math.toRadians((double)this.field_70759_as)), this.field_70163_u + (double)0.25F, this.field_70161_v - (double)f * Math.cos(Math.toRadians((double)this.field_70759_as)), new ItemStack(index, par1, 0));
      this.field_70170_p.func_72838_d(var3);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K && this.field_70170_p.field_73012_v.nextInt(1750) == 1) {
         this.func_85030_a("random.burp", 1.0F, 1.0F);
         this.dropItemFront(Items.field_151044_h, 1);
      }

      if (!this.field_70170_p.field_72995_K && this.field_70170_p.field_73012_v.nextInt(2000) == 2) {
         this.func_85030_a("orespawn:fart", 1.0F, 1.5F);
         if (this.skin_color == 0) {
            this.dropItemRear(Items.field_151065_br, 1);
         }

         if (this.skin_color == 1) {
            this.dropItemRear(Items.field_151078_bh, 1);
         }

         if (this.skin_color == 2) {
            this.dropItemRear(Items.field_151081_bc, 1);
         }

         if (this.skin_color == 3) {
            this.dropItemRear(OreSpawnMain.UraniumNugget, 1);
         }

         if (this.skin_color == 4) {
            this.dropItemRear(Items.field_151015_O, 1);
         }

         if (this.skin_color == 5) {
            this.dropItemRear(Items.field_151118_aC, 1);
         }

         if (this.skin_color == 6) {
            this.dropItemRear(Item.func_150898_a(Blocks.field_150478_aa), 1);
         }

         if (this.skin_color == 7) {
            this.dropItemRear(Items.field_151166_bC, 1);
         }

         if (this.skin_color == 8) {
            this.dropItemRear(Items.field_151043_k, 1);
         }

         if (this.skin_color == 9) {
            this.dropItemRear(Item.func_150898_a(Blocks.field_150362_t), 1);
         }

         if (this.skin_color == 10) {
            this.dropItemRear(OreSpawnMain.TitaniumNugget, 1);
         }

         if (this.skin_color == 11) {
            this.dropItemRear(OreSpawnMain.MyAppleSeed, 1);
         }

         if (this.skin_color == 12) {
            this.dropItemRear(Items.field_151045_i, 1);
         }

         if (this.skin_color == 13) {
            this.dropItemRear(Item.func_150898_a(Blocks.field_150354_m), 1);
         }

         if (this.skin_color == 14) {
            this.dropItemRear(Item.func_150898_a(Blocks.field_150347_e), 1);
         }

         if (this.skin_color == 15) {
            this.dropItemRear(Items.field_151103_aS, 1);
         }

         if (this.skin_color == 16) {
            this.dropItemRear(Items.field_151007_F, 1);
         }

         if (this.skin_color == 17) {
            this.dropItemRear(OreSpawnMain.MyCherrySeed, 1);
         }

         if (this.skin_color == 18) {
            this.dropItemRear(OreSpawnMain.MyPeachSeed, 1);
         }
      }

   }

   public void func_70636_d() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70636_d();
      if (this.func_70090_H()) {
         this.field_70181_x += 0.07;
      }

      if (!this.field_70170_p.field_72995_K && this.field_70170_p.field_73012_v.nextInt(2000) == 1) {
         int i = this.field_70170_p.field_73012_v.nextInt(19);
         this.setSkin(i);
      }

      if (this.currentFlightTarget == null) {
         this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
      }

      if (this.skin_color < 0) {
         this.skin_color = this.field_70170_p.field_73012_v.nextInt(19);
      }

      ++this.syncit;
      if (this.syncit > 20) {
         this.syncit = 0;
         if (this.field_70170_p.field_72995_K) {
            this.getActivity();
            this.getSkin();
         } else {
            int j = this.activity;
            this.setActivity(j);
            j = this.skin_color;
            this.setSkin(j);
         }
      }

      if (this.activity == 2) {
         this.field_70181_x *= 0.6;
      }

   }

   private boolean scan_it(int x, int y, int z, int dx, int dy, int dz) {
      int found = 0;

      for(int i = -dy; i <= dy; ++i) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + dx, y + i, z + j);
            if (bid == Blocks.field_150365_q) {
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
            if (bid == Blocks.field_150365_q) {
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
            if (bid == Blocks.field_150365_q) {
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
            if (bid == Blocks.field_150365_q) {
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
            if (bid == Blocks.field_150365_q) {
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
            if (bid == Blocks.field_150365_q) {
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
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.activity != 2) {
            super.func_70619_bc();
         }

         if (this.field_70170_p.field_73012_v.nextInt(100) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_70691_i(1.0F);
         }

         if (!this.func_70906_o()) {
            if (this.activity == 0) {
               this.setActivity(1);
            }

            if (this.field_70170_p.field_73012_v.nextInt(100) == 1) {
               if (this.field_70170_p.field_73012_v.nextInt(20) == 1) {
                  this.setActivity(2);
               } else {
                  this.setActivity(1);
               }
            }

            this.owner_flying = 0;
            if (this.func_70909_n() && this.func_70902_q() != null) {
               EntityPlayer e = (EntityPlayer)this.func_70902_q();
               if (e.field_71075_bZ.field_75100_b) {
                  this.owner_flying = 1;
                  this.setActivity(2);
               }
            }

            if (this.activity == 1 && this.func_70909_n() && this.func_70902_q() != null) {
               EntityLivingBase e = this.func_70902_q();
               if (this.func_70068_e(e) > (double)256.0F) {
                  this.setActivity(2);
               }
            }

            this.do_movement();
         }

      }
   }

   private void do_movement() {
      int xdir = 1;
      int zdir = 1;
      int keep_trying = 50;
      int do_new = 0;
      double ox = (double)0.0F;
      double oy = (double)0.0F;
      double oz = (double)0.0F;
      int has_owner = 0;
      EntityLivingBase e = null;
      if (this.currentFlightTarget == null) {
         do_new = 1;
         this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
      }

      if (this.activity == 2 && this.field_70170_p.field_73012_v.nextInt(300) == 0) {
         do_new = 1;
      }

      if (this.func_70909_n() && this.func_70902_q() != null) {
         e = this.func_70902_q();
         has_owner = 1;
         ox = e.field_70165_t;
         oy = e.field_70163_u;
         oz = e.field_70161_v;
         if (this.func_70068_e(e) > (double)100.0F) {
            do_new = 1;
         }

         if (this.owner_flying != 0 && this.func_70068_e(e) > (double)36.0F) {
            do_new = 1;
         }
      }

      if (this.field_70170_p.field_73012_v.nextInt(7) == 1 && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
         e = this.findSomethingToAttack();
         if (e != null) {
            if (this.func_70909_n() && this.func_110143_aJ() / (float)this.mygetMaxHealth() < 0.25F) {
               this.setActivity(2);
               do_new = 0;
               this.currentFlightTarget.func_71571_b((int)(this.field_70165_t + (this.field_70165_t - e.field_70165_t)), (int)(this.field_70163_u + (double)1.0F), (int)(this.field_70161_v + (this.field_70161_v - e.field_70161_v)));
            } else {
               this.setActivity(2);
               this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)(e.field_70163_u + (double)1.0F), (int)e.field_70161_v);
               do_new = 0;
               if (this.func_70068_e(e) < (double)((3.0F + e.field_70130_N / 2.0F) * (3.0F + e.field_70130_N / 2.0F))) {
                  this.func_70652_k(e);
               }
            }
         }
      }

      if (this.activity == 1) {
         if (this.field_70170_p.field_73012_v.nextInt(50) == 0 && OreSpawnMain.PlayNicely == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 9; ++i) {
               int j = i;
               if (i > 2) {
                  j = 2;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u + 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 4) {
                  ++i;
               }
            }

            if (this.closest < 99999) {
               this.func_70661_as().func_75492_a((double)this.tx, (double)this.ty, (double)this.tz, (double)1.25F);
               if (this.closest < 12) {
                  this.field_70170_p.func_147465_d(this.tx, this.ty, this.tz, Blocks.field_150350_a, 0, 2);
                  this.func_70691_i(1.0F);
                  this.func_85030_a("random.burp", 0.5F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 1.5F);
               }
            }
         }

      } else {
         if (this.currentFlightTarget.func_71569_e((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 2.1F) {
            do_new = 1;
         }

         if (do_new != 0) {
            for(Block bid = Blocks.field_150348_b; bid != Blocks.field_150350_a && keep_trying != 0; --keep_trying) {
               int gox = (int)this.field_70165_t;
               int goy = (int)this.field_70163_u;
               int goz = (int)this.field_70161_v;
               if (has_owner == 1) {
                  gox = (int)ox;
                  goy = (int)oy;
                  goz = (int)oz;
                  if (this.owner_flying == 0) {
                     zdir = this.field_70170_p.field_73012_v.nextInt(4) + 6;
                     xdir = this.field_70170_p.field_73012_v.nextInt(4) + 6;
                  } else {
                     zdir = this.field_70170_p.field_73012_v.nextInt(8);
                     xdir = this.field_70170_p.field_73012_v.nextInt(8);
                  }
               } else {
                  zdir = this.field_70170_p.field_73012_v.nextInt(5) + 6;
                  xdir = this.field_70170_p.field_73012_v.nextInt(5) + 6;
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 0) {
                  zdir = -zdir;
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 0) {
                  xdir = -xdir;
               }

               this.currentFlightTarget.func_71571_b(gox + xdir, goy + this.field_70170_p.field_73012_v.nextInt(6 + this.owner_flying * 2) - 2, goz + zdir);
               bid = this.field_70170_p.func_147439_a(this.currentFlightTarget.field_71574_a, this.currentFlightTarget.field_71572_b, this.currentFlightTarget.field_71573_c);
               if (bid == Blocks.field_150350_a && !this.canSeeTarget((double)this.currentFlightTarget.field_71574_a, (double)this.currentFlightTarget.field_71572_b, (double)this.currentFlightTarget.field_71573_c)) {
                  bid = Blocks.field_150348_b;
               }
            }
         }

         double speed_factor = (double)1.0F;
         double var1 = (double)this.currentFlightTarget.field_71574_a + (double)0.5F - this.field_70165_t;
         double var3 = (double)this.currentFlightTarget.field_71572_b + 0.1 - this.field_70163_u;
         double var5 = (double)this.currentFlightTarget.field_71573_c + (double)0.5F - this.field_70161_v;
         if (this.owner_flying != 0) {
            speed_factor = (double)1.75F;
            if (this.func_70909_n() && this.func_70902_q() != null) {
               e = this.func_70902_q();
               if (this.func_70068_e(e) > (double)49.0F) {
                  speed_factor = (double)3.5F;
               }
            }
         }

         this.field_70159_w += (Math.signum(var1) * (double)0.5F - this.field_70159_w) * 0.15 * speed_factor;
         this.field_70181_x += (Math.signum(var3) * 0.7 - this.field_70181_x) * 0.21 * speed_factor;
         this.field_70179_y += (Math.signum(var5) * (double)0.5F - this.field_70179_y) * 0.15 * speed_factor;
         float var7 = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * (double)180.0F / Math.PI) - 90.0F;
         float var8 = MathHelper.func_76142_g(var7 - this.field_70177_z);
         this.field_70701_bs = (float)((double)0.75F * speed_factor);
         this.field_70177_z += var8 / 3.0F;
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
      } else if (par1EntityLiving instanceof Mothra) {
         return true;
      } else {
         return par1EntityLiving instanceof EntityMob;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)12.0F, (double)6.0F, (double)12.0F));
         Collections.sort(var5, this.TargetSorter);
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;

         while(var2.hasNext()) {
            var3 = (Entity)var2.next();
            var4 = (EntityLivingBase)var3;
            if (this.isSuitableTarget(var4, false) && this.canSeeTarget(var4.field_70165_t, var4.field_70163_u, var4.field_70161_v)) {
               return var4;
            }
         }

         return null;
      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Stinky.class, this.field_70121_D.func_72314_b((double)20.0F, (double)10.0F, (double)20.0F));
      return var5.size();
   }
}
