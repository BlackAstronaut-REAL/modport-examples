package danger.orespawn;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class Chipmunk extends EntityCannonFodder {
   private float moveSpeed = 0.38F;

   public Chipmunk(World par1World) {
      super(par1World);
      this.func_70105_a(0.35F, 0.35F);
      this.moveSpeed = 0.38F;
      this.field_70174_ab = 100;
      this.func_70661_as().func_75491_a(true);
      this.func_70904_g(false);
      this.field_70728_aV = 5;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMate(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIFollowOwner(this, 2.0F, 10.0F, 2.0F));
      this.field_70714_bg.func_75776_a(3, new MyEntityAIAvoidEntity(this, EntityMob.class, 8.0F, (double)1.0F, (double)1.6F));
      this.field_70714_bg.func_75776_a(4, new EntityAITempt(this, (double)1.2F, Items.field_151034_e, false));
      this.field_70714_bg.func_75776_a(5, new EntityAIPanic(this, (double)1.5F));
      this.field_70714_bg.func_75776_a(6, new EntityAIAvoidEntity(this, EntityPlayer.class, 8.0F, (double)1.0F, (double)1.4F));
      this.field_70714_bg.func_75776_a(7, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAIWatchClosest(this, EntityLiving.class, 5.0F));
      this.field_70714_bg.func_75776_a(9, new MyEntityAIWanderALot(this, 10, (double)1.0F));
      this.field_70714_bg.func_75776_a(10, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(11, new EntityAIMoveIndoors(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.func_70904_g(false);
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   protected void func_70069_a(float par1) {
      float i = (float)MathHelper.func_76123_f(par1 - 3.0F);
      if (i > 0.0F) {
         if (i > 3.0F) {
            this.func_85030_a("damage.fallbig", 1.0F, 1.0F);
         } else {
            this.func_85030_a("damage.fallsmall", 1.0F, 1.0F);
         }

         if (i > 2.0F) {
            i = 2.0F;
         }

         this.func_70097_a(DamageSource.field_76379_h, i);
      }

   }

   protected void func_70629_bd() {
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73012_v.nextInt(250) == 0) {
            this.func_70691_i(1.0F);
         }

         if (!this.field_70170_p.field_72995_K && this.field_70170_p.field_73012_v.nextInt(600) == 1) {
            Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v);
            if ((bid == Blocks.field_150346_d || bid == Blocks.field_150458_ak) && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
               this.field_70170_p.func_147465_d((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v, Blocks.field_150350_a, 0, 2);
            }
         }

         super.func_70629_bd();
      }
   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70648_aU() {
      return false;
   }

   public int mygetMaxHealth() {
      return 5;
   }

   public int getChipmunkHealth() {
      return (int)this.func_110143_aJ();
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (super.func_70085_c(par1EntityPlayer)) {
         return true;
      } else if (var2 != null && var2.func_77973_b() == Items.field_151034_e && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
         if (!this.func_70909_n()) {
            if (!this.field_70170_p.field_72995_K) {
               if (this.field_70146_Z.nextInt(2) == 0) {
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
      } else if (this.func_70909_n() && this.func_152114_e(par1EntityPlayer) && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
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

   protected String func_70639_aQ() {
      return this.func_70906_o() ? null : null;
   }

   protected String func_70621_aR() {
      return "orespawn:scorpion_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:cryo_death";
   }

   protected float func_70599_aP() {
      return 0.4F;
   }

   protected Item func_146068_u() {
      return Items.field_151015_O;
   }

   protected void func_70628_a(boolean par1, int par2) {
      int var3 = 0;
      if (this.func_70909_n()) {
         var3 = this.field_70146_Z.nextInt(5);
         var3 += 2;

         for(int var4 = 0; var4 < var3; ++var4) {
            this.func_145779_a(Item.func_150898_a(Blocks.field_150328_O), 1);
         }
      } else {
         super.func_70628_a(par1, par2);
      }

   }

   protected float func_70647_i() {
      return this.func_70631_g_() ? (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.1F + 1.5F : (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.1F + 1.0F;
   }

   public boolean func_70601_bi() {
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else {
         return this.findBuddies() <= 2;
      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Chipmunk.class, this.field_70121_D.func_72314_b((double)20.0F, (double)10.0F, (double)20.0F));
      return var5.size();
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

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return this.spawnBabyAnimal(entityageable);
   }

   public Chipmunk spawnBabyAnimal(EntityAgeable par1EntityAgeable) {
      return new Chipmunk(this.field_70170_p);
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151034_e;
   }

   public boolean func_70877_b(ItemStack par1ItemStack) {
      return par1ItemStack.func_77973_b() == OreSpawnMain.MyCrystalApple;
   }
}
