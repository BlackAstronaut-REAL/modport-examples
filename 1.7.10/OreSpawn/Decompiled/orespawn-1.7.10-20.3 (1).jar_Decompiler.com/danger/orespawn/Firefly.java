package danger.orespawn;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class Firefly extends EntityAmbientCreature {
   private static final ResourceLocation texture1 = new ResourceLocation("orespawn", "Fireflytexture.png");
   int my_blink = 0;
   int blinker = 0;
   int myspace = 0;
   private ChunkCoordinates currentFlightTarget = null;

   public Firefly(World par1World) {
      super(par1World);
      this.my_blink = 20 + this.field_70146_Z.nextInt(20);
      this.func_70105_a(0.4F, 0.8F);
      this.func_70661_as().func_75491_a(true);
      this.field_70155_l = (double)3.0F;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.1F);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.0F);
   }

   public ResourceLocation getTexture(Firefly a) {
      return texture1;
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   public float getBlink() {
      return this.blinker < this.my_blink / 2 ? 240.0F : 0.0F;
   }

   protected float func_70599_aP() {
      return 0.0F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return null;
   }

   protected String func_70673_aS() {
      return null;
   }

   public boolean func_70104_M() {
      return true;
   }

   protected void func_82167_n(Entity par1Entity) {
   }

   protected void func_85033_bc() {
   }

   public int mygetMaxHealth() {
      return 1;
   }

   protected Item func_146068_u() {
      return Item.func_150898_a(OreSpawnMain.ExtremeTorch);
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.field_70181_x *= 0.600000023841;
      ++this.blinker;
      if (this.blinker > this.my_blink) {
         this.blinker = 0;
      }

      if (!this.func_104002_bU()) {
         long t = this.field_70170_p.func_72820_D();
         t %= 24000L;
         if (t <= 11000L) {
            if (this.field_70170_p.field_73012_v.nextInt(500) == 1) {
               this.func_70106_y();
            }

         }
      }
   }

   protected void func_70619_bc() {
      int keep_trying = 25;
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.currentFlightTarget == null) {
            this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
         }

         if (this.field_70146_Z.nextInt(40) == 0 || this.currentFlightTarget.func_71569_e((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 2.0F) {
            for(Block bid = Blocks.field_150348_b; bid != Blocks.field_150350_a && keep_trying != 0; --keep_trying) {
               this.currentFlightTarget.func_71571_b((int)this.field_70165_t + this.field_70146_Z.nextInt(4) - this.field_70146_Z.nextInt(4), (int)this.field_70163_u + this.field_70146_Z.nextInt(4) - 2, (int)this.field_70161_v + this.field_70146_Z.nextInt(4) - this.field_70146_Z.nextInt(4));
               bid = this.field_70170_p.func_147439_a(this.currentFlightTarget.field_71574_a, this.currentFlightTarget.field_71572_b, this.currentFlightTarget.field_71573_c);
            }
         }

         double var1 = (double)this.currentFlightTarget.field_71574_a + (double)0.5F - this.field_70165_t;
         double var3 = (double)this.currentFlightTarget.field_71572_b + 0.1 - this.field_70163_u;
         double var5 = (double)this.currentFlightTarget.field_71573_c + (double)0.5F - this.field_70161_v;
         this.field_70159_w += (Math.signum(var1) * 0.2 - this.field_70159_w) * 0.1;
         this.field_70181_x += (Math.signum(var3) * (double)0.7F - this.field_70181_x) * 0.1;
         this.field_70179_y += (Math.signum(var5) * 0.2 - this.field_70179_y) * 0.1;
         float var7 = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * (double)180.0F / Math.PI) - 90.0F;
         float var8 = MathHelper.func_76142_g(var7 - this.field_70177_z);
         this.field_70701_bs = 0.2F;
         this.field_70177_z += var8 / 4.0F;
      }
   }

   protected boolean func_70041_e_() {
      return false;
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   public boolean func_145773_az() {
      return true;
   }

   public boolean func_70601_bi() {
      Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
      if (bid != Blocks.field_150350_a) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.findBuddies() > 10) {
         return false;
      } else if (this.field_70170_p.field_73011_w.field_76574_g == OreSpawnMain.DimensionID4) {
         return true;
      } else {
         return !(this.field_70163_u < (double)50.0F);
      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Firefly.class, this.field_70121_D.func_72314_b((double)20.0F, (double)8.0F, (double)20.0F));
      return var5.size();
   }

   public void initCreature() {
   }

   protected boolean func_70692_ba() {
      if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         return !this.func_104002_bU();
      }
   }
}
