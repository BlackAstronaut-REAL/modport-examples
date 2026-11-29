package danger.orespawn;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class StinkBug extends EntityAnimal {
   private float moveSpeed = 0.15F;

   public StinkBug(World par1World) {
      super(par1World);
      this.func_70105_a(0.55F, 0.55F);
      this.field_70174_ab = 10;
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 2;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMate(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAIPanic(this, (double)1.5F));
      this.field_70714_bg.func_75776_a(5, new EntityAIAvoidEntity(this, EntityPlayer.class, 4.0F, (double)1.0F, (double)1.4F));
      this.field_70714_bg.func_75776_a(6, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
      this.field_70714_bg.func_75776_a(8, new MyEntityAIWanderALot(this, 10, (double)1.0F));
      this.field_70714_bg.func_75776_a(9, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(10, new EntityAIMoveIndoors(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   protected void func_70629_bd() {
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         super.func_70629_bd();
      }
   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (this.field_70128_L) {
         return false;
      } else {
         ret = super.func_70097_a(par1DamageSource, par2);
         if (this.func_110143_aJ() <= 0.0F || this.field_70128_L) {
            AxisAlignedBB bb = AxisAlignedBB.func_72330_a(this.field_70165_t - (double)8.0F, this.field_70163_u - (double)5.0F, this.field_70161_v - (double)8.0F, this.field_70165_t + (double)8.0F, this.field_70163_u + (double)10.0F, this.field_70161_v + (double)8.0F);
            List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, bb);
            Iterator var2 = var5.iterator();
            EntityLivingBase var3 = null;

            while(var2.hasNext()) {
               var3 = (EntityLivingBase)var2.next();
               if (var3 != null) {
                  var3.func_70690_d(new PotionEffect(Potion.field_76431_k.field_76415_H, 300, 0));
               }
            }
         }

         return ret;
      }
   }

   public boolean func_70648_aU() {
      return false;
   }

   public int mygetMaxHealth() {
      return 5;
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return null;
   }

   protected String func_70673_aS() {
      return "orespawn:fart";
   }

   protected float func_70599_aP() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return OreSpawnMain.MyDeadStinkBug;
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
                  if (s != null && s.equals("Stink Bug")) {
                     return true;
                  }
               }
            }
         }
      }

      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else {
         return true;
      }
   }

   protected boolean func_70692_ba() {
      if (this.func_70631_g_()) {
         this.func_110163_bv();
         return false;
      } else {
         return !this.func_104002_bU();
      }
   }

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return this.spawnBabyAnimal(entityageable);
   }

   public StinkBug spawnBabyAnimal(EntityAgeable par1EntityAgeable) {
      return new StinkBug(this.field_70170_p);
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151115_aP;
   }

   public boolean func_70877_b(ItemStack par1ItemStack) {
      return par1ItemStack.func_77973_b() == OreSpawnMain.MyCrystalApple;
   }
}
