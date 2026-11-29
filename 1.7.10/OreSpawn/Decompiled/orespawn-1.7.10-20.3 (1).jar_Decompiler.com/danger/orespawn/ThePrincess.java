package danger.orespawn;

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
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class ThePrincess extends EntityTameable {
   private ChunkCoordinates currentFlightTarget;
   private GenericTargetSorter TargetSorter = null;
   public int activity = 1;
   private int owner_flying = 0;
   private float moveSpeed = 0.3F;
   private int syncit = 0;
   private int head1ext = 0;
   private int head2ext = 0;
   private int head3ext = 0;
   private int head1dir = 1;
   private int head2dir = 1;
   private int head3dir = 1;
   private int ok_to_grow = 0;
   private int kill_count = 0;
   private int fed_count = 0;
   private int day_count = 0;
   private int is_day = 0;
   private int attack_level = 1;
   private int ticker = 0;

   public ThePrincess(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 1.25F);
      this.moveSpeed = 0.32F;
      this.field_70174_ab = 1000;
      this.field_70178_ae = true;
      this.func_70661_as().func_75491_a(true);
      this.func_70904_g(false);
      this.field_70714_bg.func_75776_a(1, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIFollowOwner(this, 1.15F, 12.0F, 2.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAITempt(this, (double)1.25F, Items.field_151082_bd, false));
      this.field_70714_bg.func_75776_a(4, new EntityAIWatchClosest(this, EntityLiving.class, 6.0F));
      this.field_70714_bg.func_75776_a(5, new MyEntityAIWander(this, 0.75F));
      this.field_70714_bg.func_75776_a(6, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(7, new EntityAIMoveIndoors(this));
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70728_aV = 50;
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
      this.field_70180_af.func_75682_a(23, this.attack_level);
      this.func_70904_g(false);
      this.func_70903_f(false);
      this.field_70145_X = false;
   }

   public int getPower() {
      return this.field_70180_af.func_75679_c(23);
   }

   public void setPower(int par1) {
      this.field_70180_af.func_75692_b(23, par1);
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      par1NBTTagCompound.func_74768_a("SpyroActivity", this.field_70180_af.func_75679_c(21));
      par1NBTTagCompound.func_74768_a("SpyroFire", this.field_70180_af.func_75679_c(20));
      par1NBTTagCompound.func_74768_a("SpyroGrow", this.ok_to_grow);
      par1NBTTagCompound.func_74768_a("SpyroKill", this.kill_count);
      par1NBTTagCompound.func_74768_a("SpyroFed", this.fed_count);
      par1NBTTagCompound.func_74768_a("SpyroDay", this.day_count);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.activity = par1NBTTagCompound.func_74762_e("SpyroActivity");
      this.field_70180_af.func_75692_b(21, this.activity);
      this.field_70180_af.func_75692_b(20, par1NBTTagCompound.func_74762_e("SpyroFire"));
      this.ok_to_grow = par1NBTTagCompound.func_74762_e("SpyroGrow");
      this.kill_count = par1NBTTagCompound.func_74762_e("SpyroKill");
      this.fed_count = par1NBTTagCompound.func_74762_e("SpyroFed");
      this.day_count = par1NBTTagCompound.func_74762_e("SpyroDay");
   }

   public int getActivity() {
      int i = this.field_70180_af.func_75679_c(21);
      this.activity = i;
      return i;
   }

   public void setActivity(int par1) {
      this.activity = par1;
      this.field_70180_af.func_75692_b(21, 0);
      this.field_70180_af.func_75692_b(21, par1);
   }

   public int getSpyroFire() {
      return this.field_70180_af.func_75679_c(20);
   }

   public void setSpyroFire(int par1) {
      this.field_70180_af.func_75692_b(20, par1);
   }

   public int getAttacking() {
      return this.field_70180_af.func_75679_c(22);
   }

   public void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(22, par1);
   }

   public int getHead1Ext() {
      return this.head1ext;
   }

   public int getHead2Ext() {
      return this.head2ext;
   }

   public int getHead3Ext() {
      return this.head3ext;
   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70648_aU() {
      return true;
   }

   public int mygetMaxHealth() {
      return 400;
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150484_ah) && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70903_f(true);
            this.func_152115_b(par1EntityPlayer.func_110124_au().toString());
            this.func_70908_e(true);
            this.field_70170_p.func_72960_a(this, (byte)7);
            this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
            this.ok_to_grow = 1;
            this.kill_count = 1000;
            this.fed_count = 1000;
            this.day_count = 1000;
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && this.func_152114_e(par1EntityPlayer) && par1EntityPlayer.func_70068_e(this) < (double)16.0F && var2.func_77973_b() instanceof ItemFood) {
         if (!this.field_70170_p.field_72995_K) {
            ItemFood var3 = (ItemFood)var2.func_77973_b();
            if ((float)this.mygetMaxHealth() > this.func_110143_aJ()) {
               this.func_70691_i((float)(var3.func_150905_g(var2) * 10));
            }

            this.func_70908_e(true);
            this.field_70170_p.func_72960_a(this, (byte)7);
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150432_aD) && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70908_e(true);
            this.field_70170_p.func_72960_a(this, (byte)6);
            this.setSpyroFire(0);
            String healthMessage = new String();
            healthMessage = String.format("Princess fireballs extinguished.");
            par1EntityPlayer.func_146105_b(new ChatComponentText(healthMessage));
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Items.field_151033_d && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70908_e(true);
            this.field_70170_p.func_72960_a(this, (byte)6);
            this.setSpyroFire(1);
            String healthMessage = new String();
            healthMessage = String.format("Princess fireballs lit!");
            par1EntityPlayer.func_146105_b(new ChatComponentText(healthMessage));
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

   public void set_ok_to_grow() {
      this.ok_to_grow = 1;
      this.kill_count = 0;
      this.fed_count = 0;
      this.day_count = 0;
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151082_bd;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected String func_70639_aQ() {
      if (this.func_70906_o()) {
         return null;
      } else {
         return this.getAttacking() == 0 ? null : "orespawn:roar";
      }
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
      return 14;
   }

   protected Item func_146068_u() {
      return Items.field_151082_bd;
   }

   protected void func_70628_a(boolean par1, int par2) {
      int var3 = 0;
      var3 = this.field_70170_p.field_73012_v.nextInt(4);
      ++var3;

      for(int var4 = 0; var4 < var3; ++var4) {
         this.func_145779_a(Items.field_151082_bd, 1);
      }

   }

   protected float func_70647_i() {
      return (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2F + 1.5F;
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
      return true;
   }

   public EntityAgeable func_90011_a(EntityAgeable var1) {
      return null;
   }

   public float getAttackStrength(Entity par1Entity) {
      return 9.0F;
   }

   public boolean func_70652_k(Entity par1Entity) {
      float var2 = this.getAttackStrength(par1Entity);
      boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), var2);
      if (par1Entity instanceof EntityLivingBase) {
         EntityLivingBase el = (EntityLivingBase)par1Entity;
         if (el.func_110143_aJ() <= 0.0F) {
            ++this.kill_count;
         }
      }

      return var4;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (par1DamageSource.func_76355_l().equals("inWall")) {
         return false;
      } else {
         if (!par1DamageSource.func_76355_l().equals("cactus")) {
            ret = super.func_70097_a(par1DamageSource, par2);
            this.func_70904_g(false);
            this.setActivity(2);
         }

         return ret;
      }
   }

   public boolean canSeeTarget(double pX, double pY, double pZ) {
      return this.field_70170_p.func_72901_a(Vec3.func_72443_a(this.field_70165_t, this.field_70163_u + (double)0.75F, this.field_70161_v), Vec3.func_72443_a(pX, pY, pZ), false) == null;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.getActivity() == 2) {
         this.field_70145_X = true;
      } else {
         this.field_70145_X = false;
      }

      if (this.field_70170_p.field_73012_v.nextInt(10) == 1) {
         int i = this.field_70170_p.field_73012_v.nextInt(3);
         if (i == 0) {
            this.head1dir = 2;
         }

         if (i == 1) {
            this.head1dir = -2;
         }

         if (i == 2) {
            this.head1dir = 0;
         }
      }

      if (this.field_70170_p.field_73012_v.nextInt(10) == 1) {
         int i = this.field_70170_p.field_73012_v.nextInt(3);
         if (i == 0) {
            this.head2dir = 2;
         }

         if (i == 1) {
            this.head2dir = -2;
         }

         if (i == 2) {
            this.head2dir = 0;
         }
      }

      if (this.field_70170_p.field_73012_v.nextInt(10) == 1) {
         int i = this.field_70170_p.field_73012_v.nextInt(3);
         if (i == 0) {
            this.head3dir = 2;
         }

         if (i == 1) {
            this.head3dir = -2;
         }

         if (i == 2) {
            this.head3dir = 0;
         }
      }

      this.head1ext += this.head1dir;
      if (this.head1ext < 0) {
         this.head1ext = 0;
      }

      if (this.head1ext > 60) {
         this.head1ext = 60;
      }

      this.head2ext += this.head2dir;
      if (this.head2ext < 0) {
         this.head2ext = 0;
      }

      if (this.head2ext > 60) {
         this.head2ext = 60;
      }

      this.head3ext += this.head3dir;
      if (this.head3ext < 0) {
         this.head3ext = 0;
      }

      if (this.head3ext > 60) {
         this.head3ext = 60;
      }

      if (this.field_70170_p.field_72995_K && this.getPower() > 400) {
         float f = 0.25F;
         if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
            for(int i = 0; i < 2; ++i) {
               this.field_70170_p.func_72869_a("fireworksSpark", this.field_70165_t - (double)f * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + 0.4, this.field_70161_v + (double)f * Math.cos(Math.toRadians((double)this.field_70177_z)), (this.field_70170_p.field_73012_v.nextGaussian() - this.field_70170_p.field_73012_v.nextGaussian()) / (double)7.0F + this.field_70159_w * (double)3.0F, (this.field_70170_p.field_73012_v.nextGaussian() - this.field_70170_p.field_73012_v.nextGaussian()) / (double)7.0F, (this.field_70170_p.field_73012_v.nextGaussian() - this.field_70170_p.field_73012_v.nextGaussian()) / (double)7.0F + this.field_70179_y * (double)3.0F);
            }
         }
      }

   }

   public void func_70636_d() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70636_d();
      if (this.func_70090_H()) {
         this.field_70181_x += 0.07;
      }

      if (this.currentFlightTarget == null) {
         this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
      }

      ++this.syncit;
      if (this.syncit > 20) {
         this.syncit = 0;
         if (this.field_70170_p.field_72995_K) {
            this.getActivity();
         } else {
            int j = this.activity;
            this.setActivity(j);
         }
      }

      if (this.activity == 2) {
         this.field_70181_x *= 0.6;
      }

   }

   protected void func_70619_bc() {
      double xzoff = (double)1.5F;
      double yoff = (double)1.0F;
      EntityLiving newent = null;
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.activity != 2) {
            super.func_70619_bc();
         }

         ++this.ticker;
         if (this.ticker % 10 == 0) {
            this.setPower(this.attack_level);
         }

         if (this.field_70170_p.field_73012_v.nextInt(200) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_70691_i(1.0F);
         }

         if (!this.func_70909_n()) {
            EntityPlayer p = this.field_70170_p.func_72890_a(this, (double)10.0F);
            if (p != null) {
               this.func_70903_f(true);
               this.func_152115_b(p.func_110124_au().toString());
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)7);
               this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
            }
         }

         ++this.attack_level;
         if (this.getAttacking() != 0) {
            this.attack_level += 4;
         }

         if (this.getSpyroFire() == 0) {
            this.attack_level = 0;
         }

         if (this.attack_level > 500) {
            if (this.getAttacking() != 0) {
               int j = 3;

               for(int i = 0; i < j; ++i) {
                  Entity ppwr = spawnCreature(this.field_70170_p, "PurplePower", this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + yoff, this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z)));
                  if (ppwr != null) {
                     PurplePower p = (PurplePower)ppwr;
                     p.field_70159_w = this.field_70159_w * (double)3.0F;
                     p.field_70179_y = this.field_70179_y * (double)3.0F;
                     p.setPurpleType(1 + this.field_70170_p.field_73012_v.nextInt(3));
                  }
               }
            } else {
               if (this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                  for(int m = 0; m < 5; ++m) {
                     int i = this.field_70170_p.field_73012_v.nextInt(5) - this.field_70170_p.field_73012_v.nextInt(5);
                     int k = this.field_70170_p.field_73012_v.nextInt(5) - this.field_70170_p.field_73012_v.nextInt(5);

                     for(int j = -5; j < 5; ++j) {
                        Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k);
                        if (bid == Blocks.field_150349_c) {
                           if (this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k) == Blocks.field_150350_a) {
                              int which = this.field_70170_p.field_73012_v.nextInt(8);
                              if (which == 0) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, Blocks.field_150328_O);
                              }

                              if (which == 1) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, Blocks.field_150327_N);
                              }

                              if (which == 2) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, OreSpawnMain.MyFlowerBlueBlock);
                              }

                              if (which == 3) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, OreSpawnMain.MyFlowerPinkBlock);
                              }

                              if (which == 4) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, OreSpawnMain.CrystalFlowerRedBlock);
                              }

                              if (which == 5) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, OreSpawnMain.CrystalFlowerGreenBlock);
                              }

                              if (which == 6) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, OreSpawnMain.CrystalFlowerBlueBlock);
                              }

                              if (which == 7) {
                                 this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, OreSpawnMain.CrystalFlowerYellowBlock);
                              }
                           }
                           break;
                        }

                        if (bid == Blocks.field_150346_d && this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k) == Blocks.field_150350_a) {
                           this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k, Blocks.field_150349_c);
                           break;
                        }

                        if (bid == Blocks.field_150348_b && this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k) == Blocks.field_150350_a) {
                           this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, Blocks.field_150346_d);
                           break;
                        }

                        if (bid == Blocks.field_150354_m && this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k) == Blocks.field_150350_a) {
                           if (this.field_70170_p.field_73012_v.nextInt(2) == 0) {
                              this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k, Blocks.field_150434_aF);
                           } else {
                              this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k, Blocks.field_150346_d);
                           }
                           break;
                        }

                        if (bid == Blocks.field_150353_l && this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k) == Blocks.field_150350_a) {
                           this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k, Blocks.field_150355_j);
                           break;
                        }

                        if (bid == Blocks.field_150356_k && this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j + 1, (int)this.field_70161_v + k) == Blocks.field_150350_a) {
                           this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k, Blocks.field_150358_i);
                           break;
                        }

                        if (bid == Blocks.field_150350_a && j > 0) {
                           break;
                        }
                     }
                  }
               }

               for(int m = 0; m < 2; ++m) {
                  int i = this.field_70170_p.field_73012_v.nextInt(4) - this.field_70170_p.field_73012_v.nextInt(4);
                  int k = this.field_70170_p.field_73012_v.nextInt(4) - this.field_70170_p.field_73012_v.nextInt(4);
                  int j = 1 + this.field_70170_p.field_73012_v.nextInt(4);
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + j, (int)this.field_70161_v + k);
                  if (bid == Blocks.field_150350_a) {
                     if (this.field_70170_p.field_73012_v.nextInt(2) == 0) {
                        newent = (EntityLiving)spawnCreature(this.field_70170_p, "Butterfly", this.field_70165_t + (double)i, this.field_70163_u + (double)j, this.field_70161_v + (double)k);
                     } else {
                        newent = (EntityLiving)spawnCreature(this.field_70170_p, "Bird", this.field_70165_t + (double)i, this.field_70163_u + (double)j, this.field_70161_v + (double)k);
                     }
                  }
               }
            }

            this.attack_level = 1;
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
         } else if (this.func_70909_n() && this.func_70902_q() != null) {
            EntityLivingBase e = this.func_70902_q();
            if (this.func_70068_e(e) > (double)256.0F) {
               this.func_70904_g(false);
               this.setActivity(2);
            }
         }

         if (this.is_day == 0) {
            this.is_day = 1;
            if (!this.field_70170_p.func_72935_r()) {
               this.is_day = -1;
            }
         } else {
            if (this.is_day == -1 && this.field_70170_p.func_72935_r()) {
               ++this.day_count;
            }

            this.is_day = 1;
            if (!this.field_70170_p.func_72935_r()) {
               this.is_day = -1;
            }
         }

      }
   }

   private void do_movement() {
      int xdir = 1;
      int zdir = 1;
      int keep_trying = 10;
      int do_new = 0;
      double ox = (double)0.0F;
      double oy = (double)0.0F;
      double oz = (double)0.0F;
      int has_owner = 0;
      double rr = (double)0.0F;
      double rhdir = (double)0.0F;
      double rdd = (double)0.0F;
      double pi = 3.1415926545;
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
         oy = e.field_70163_u + (double)1.0F;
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
               this.setAttacking(0);
               do_new = 0;
               this.currentFlightTarget.func_71571_b((int)(this.field_70165_t + (this.field_70165_t - e.field_70165_t)), (int)(this.field_70163_u + (double)1.0F), (int)(this.field_70161_v + (this.field_70161_v - e.field_70161_v)));
            } else {
               this.setActivity(2);
               this.setAttacking(1);
               this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)(e.field_70163_u + (double)1.0F), (int)e.field_70161_v);
               do_new = 0;
               if (this.func_70068_e(e) < (double)((3.0F + e.field_70130_N / 2.0F) * (3.0F + e.field_70130_N / 2.0F))) {
                  this.func_70652_k(e);
               } else if (this.func_70068_e(e) > (double)25.0F && this.func_70068_e(e) < (double)144.0F && !this.func_70090_H() && this.getSpyroFire() != 0 && (this.field_70170_p.field_73012_v.nextInt(3) == 0 || this.field_70170_p.field_73012_v.nextInt(4) == 1)) {
                  int which = this.field_70170_p.field_73012_v.nextInt(3);
                  if (which == 0) {
                     rr = Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t);
                     rhdir = Math.toRadians((double)((this.field_70177_z + 90.0F) % 360.0F));
                     rdd = Math.abs(rr - rhdir) % (pi * (double)2.0F);
                     if (rdd > pi) {
                        rdd -= pi * (double)2.0F;
                     }

                     rdd = Math.abs(rdd);
                     if (rdd < (double)0.5F) {
                        this.firecanon(e);
                     }
                  } else if (which == 1) {
                     rr = Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t);
                     rhdir = Math.toRadians((double)((this.field_70177_z + 90.0F) % 360.0F));
                     rdd = Math.abs(rr - rhdir) % (pi * (double)2.0F);
                     if (rdd > pi) {
                        rdd -= pi * (double)2.0F;
                     }

                     rdd = Math.abs(rdd);
                     if (rdd < (double)0.5F) {
                        this.firecanonl(e);
                     }
                  } else {
                     rr = Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t);
                     rhdir = Math.toRadians((double)((this.field_70177_z + 90.0F) % 360.0F));
                     rdd = Math.abs(rr - rhdir) % (pi * (double)2.0F);
                     if (rdd > pi) {
                        rdd -= pi * (double)2.0F;
                     }

                     rdd = Math.abs(rdd);
                     if (rdd < (double)0.5F) {
                        this.firecanoni(e);
                     }
                  }
               }
            }
         } else {
            this.setAttacking(0);
         }
      }

      if (this.activity != 1) {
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

               this.currentFlightTarget.func_71571_b(gox + xdir, goy + (this.field_70170_p.field_73012_v.nextInt(6 + this.owner_flying * 2) - 2), goz + zdir);
               bid = this.field_70170_p.func_147439_a(this.currentFlightTarget.field_71574_a, this.currentFlightTarget.field_71572_b, this.currentFlightTarget.field_71573_c);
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
      } else if (MyUtils.isRoyalty(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else if (par1EntityLiving instanceof Mothra) {
         return true;
      } else if (par1EntityLiving instanceof Dragonfly) {
         return true;
      } else {
         return par1EntityLiving instanceof EntityMosquito;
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

   private void firecanon(EntityLivingBase e) {
      double yoff = (double)1.0F;
      double xzoff = (double)3.0F;
      BetterFireball bf = null;
      double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
      double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
      float r1 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      float r2 = 3.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      float r3 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      bf = new BetterFireball(this.field_70170_p, this, e.field_70165_t - cx + (double)r1, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff) + (double)r2, e.field_70161_v - cz + (double)r3);
      bf.func_70012_b(cx, this.field_70163_u + yoff, cz, this.field_70177_z, 0.0F);
      bf.func_70107_b(cx, this.field_70163_u + yoff, cz);
      bf.setBig();
      if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
         bf.setSmall();
      }

      this.field_70170_p.func_72956_a(this, "random.bow", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
      this.field_70170_p.func_72838_d(bf);
   }

   private void firecanonl(EntityLivingBase e) {
      double yoff = (double)1.0F;
      double xzoff = (double)3.0F;
      double var3 = (double)0.0F;
      double var5 = (double)0.0F;
      double var7 = (double)0.0F;
      float var9 = 0.0F;
      double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
      double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
      this.field_70170_p.func_72956_a(this, "random.bow", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
      float var10000 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      var10000 = 3.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      var10000 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      ThunderBolt lb = new ThunderBolt(this.field_70170_p, cx, this.field_70163_u + yoff, cz);
      lb.func_70012_b(cx, this.field_70163_u + yoff, cz, 0.0F, 0.0F);
      var3 = e.field_70165_t - lb.field_70165_t;
      var5 = e.field_70163_u + (double)0.25F - lb.field_70163_u;
      var7 = e.field_70161_v - lb.field_70161_v;
      var9 = MathHelper.func_76133_a(var3 * var3 + var7 * var7) * 0.2F;
      lb.func_70186_c(var3, var5 + (double)var9, var7, 1.4F, 4.0F);
      lb.field_70159_w *= (double)3.0F;
      lb.field_70181_x *= (double)3.0F;
      lb.field_70179_y *= (double)3.0F;
      this.field_70170_p.func_72838_d(lb);
   }

   private void firecanoni(EntityLivingBase e) {
      double yoff = (double)1.0F;
      double xzoff = (double)3.0F;
      double var3 = (double)0.0F;
      double var5 = (double)0.0F;
      double var7 = (double)0.0F;
      float var9 = 0.0F;
      double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
      double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
      this.field_70170_p.func_72956_a(this, "random.bow", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
      float var10000 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      var10000 = 3.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      var10000 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
      IceBall lb = new IceBall(this.field_70170_p, cx, this.field_70163_u + yoff, cz);
      lb.setIceMaker(1);
      lb.func_70012_b(cx, this.field_70163_u + yoff, cz, 0.0F, 0.0F);
      var3 = e.field_70165_t - lb.field_70165_t;
      var5 = e.field_70163_u + (double)0.25F - lb.field_70163_u;
      var7 = e.field_70161_v - lb.field_70161_v;
      var9 = MathHelper.func_76133_a(var3 * var3 + var7 * var7) * 0.2F;
      lb.func_70186_c(var3, var5 + (double)var9, var7, 1.4F, 4.0F);
      lb.field_70159_w *= (double)3.0F;
      lb.field_70181_x *= (double)3.0F;
      lb.field_70179_y *= (double)3.0F;
      this.field_70170_p.func_72838_d(lb);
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
}
