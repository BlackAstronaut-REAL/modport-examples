package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class Kyuubi extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.25F;

   public Kyuubi(World par1World) {
      super(par1World);
      this.func_70105_a(0.5F, 1.25F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 30;
      this.field_70174_ab = 1000;
      this.field_70178_ae = true;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIPanic(this, (double)1.35F));
      this.field_70714_bg.func_75776_a(2, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(3, new EntityAIWander(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
      this.field_70714_bg.func_75776_a(5, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
      this.TargetSorter = new GenericTargetSorter(this);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Kyuubi_stats.attack);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Kyuubi_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Kyuubi_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70170_p.field_73012_v.nextInt(10) == 1) {
         this.field_70170_p.func_72869_a("reddust", this.field_70165_t, this.field_70163_u + (double)2.0F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F);
         this.field_70170_p.func_72869_a("lava", this.field_70165_t, this.field_70163_u + (double)2.0F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F);
         this.func_70015_d(5);
         if (this.func_70090_H()) {
            this.func_70652_k(this);
            this.field_70170_p.func_72869_a("smoke", this.field_70165_t, this.field_70163_u + (double)1.75F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F);
            this.field_70170_p.func_72869_a("largesmoke", this.field_70165_t, this.field_70163_u + (double)1.75F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F);
            this.field_70170_p.func_72869_a("smoke", this.field_70165_t, this.field_70163_u + (double)2.0F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F);
            this.field_70170_p.func_72869_a("largesmoke", this.field_70165_t, this.field_70163_u + (double)2.0F, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F);
         }
      }

   }

   public int getAttackStrength(Entity par1Entity) {
      return 3;
   }

   protected String func_70639_aQ() {
      return "orespawn:kyuubi_living";
   }

   protected String func_70621_aR() {
      return "orespawn:alo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:alo_death";
   }

   protected float func_70599_aP() {
      return 0.75F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      int i = this.field_70170_p.field_73012_v.nextInt(6);
      if (i == 0) {
         return Items.field_151074_bl;
      } else if (i == 1) {
         return OreSpawnMain.UraniumNugget;
      } else {
         return i == 2 ? OreSpawnMain.TitaniumNugget : null;
      }
   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         super.func_70619_bc();
         if (this.field_70170_p.field_73012_v.nextInt(10) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               this.func_70661_as().func_75497_a(e, (double)1.25F);
               if (this.func_70068_e(e) < (double)64.0F && (this.field_70146_Z.nextInt(6) == 0 || this.field_70146_Z.nextInt(8) == 1)) {
                  EntitySmallFireball var2 = new EntitySmallFireball(this.field_70170_p, this, e.field_70165_t - this.field_70165_t, e.field_70163_u + (double)0.75F - (this.field_70163_u + (double)1.25F), e.field_70161_v - this.field_70161_v);
                  var2.func_70012_b(this.field_70165_t, this.field_70163_u + (double)1.25F, this.field_70161_v, this.field_70177_z, this.field_70125_A);
                  this.field_70170_p.func_72956_a(this, "random.bow", 0.75F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
                  this.field_70170_p.func_72838_d(var2);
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
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
         } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
            return false;
         } else if (par1EntityLiving instanceof EntityMob) {
            return false;
         } else if (par1EntityLiving instanceof EntityPigZombie) {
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
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)12.0F, (double)4.0F, (double)12.0F));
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
      return true;
   }

   private void dropItemRand(Item index, int par1) {
      EntityItem var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), new ItemStack(index, par1, 0));
      this.field_70170_p.func_72838_d(var3);
   }

   protected void func_70628_a(boolean par1, int par2) {
      for(int var4 = 0; var4 < 10; ++var4) {
         this.dropItemRand(Items.field_151044_h, 1);
      }

      for(int var41 = 0; var41 < 3; ++var41) {
         this.dropItemRand(Item.func_150898_a(Blocks.field_150451_bX), 1);
      }

      for(int var5 = 0; var5 < 4; ++var5) {
         this.dropItemRand(Item.func_150898_a(Blocks.field_150371_ca), 1);
      }

   }
}
