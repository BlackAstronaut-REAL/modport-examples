package xol.lostinfinity.mob.entity.boss;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityRikarus extends EntityMob implements IMaxAttack, IBasicAI {
   private static final DataParameter<Byte> FORM;
   private static final DataParameter<Boolean> SPINNING;

   public EntityRikarus(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 5.5F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(FORM, (byte)0);
      this.field_70180_af.func_187214_a(SPINNING, false);
   }

   public byte getForm() {
      return (Byte)this.field_70180_af.func_187225_a(FORM);
   }

   public void setForm(byte f) {
      this.field_70180_af.func_187227_b(FORM, f);
   }

   public boolean isSpinning() {
      return (Boolean)this.field_70180_af.func_187225_a(SPINNING);
   }

   public void setSpinning(boolean f) {
      this.field_70180_af.func_187227_b(SPINNING, f);
   }

   public void gainFormBack() {
      if (this.getForm() > 0) {
         this.setForm((byte)(this.getForm() - 1));

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
            this.sendHealthMSG(near_pl, 100);
         }
      }

   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("BossForm", this.getForm());
      tag.func_74757_a("SpinningAttack", this.isSpinning());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setForm(tag.func_74771_c("BossForm"));
      this.setSpinning(tag.func_74767_n("SpinningAttack"));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 4);
         return true;
      } else {
         return false;
      }
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));
   }

   private void sendHealthMSG(EntityPlayer play, int topnum) {
      play.func_145747_a(new TextComponentString(TextFmt.Light_Purple + "Rikarus is at " + (topnum - 10 * this.getForm()) + "% health"));
   }

   public void func_70645_a(DamageSource cause) {
      if (this.field_70170_p.field_73011_w.func_186058_p() == DimensionInit.celestialVoid) {
         int stage = this.getForm();
         if (stage < 9) {
            if (!this.field_70170_p.field_72995_K) {
               for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
                  this.sendHealthMSG(near_pl, 90);
               }

               EntityRikarus newRikarus = new EntityRikarus(this.field_70170_p);
               boolean inAir = false;
               int x_pos = 0;
               int z_pos = 0;

               while(!inAir) {
                  x_pos = this.field_70146_Z.nextInt(30);
                  z_pos = this.field_70146_Z.nextInt(80);
                  if (this.field_70170_p.func_175623_d(new BlockPos(0 + x_pos, 63, -140 + z_pos))) {
                     inAir = true;
                  }
               }

               newRikarus.func_70107_b((double)(0 + x_pos), (double)63.0F, (double)(-140 + z_pos));
               newRikarus.setForm((byte)(this.getForm() + 1));
               this.field_70170_p.func_72838_d(newRikarus);
            }
         } else {
            super.func_70645_a(cause);
            if (!this.field_70170_p.field_72995_K) {
               EntityInfinityStone misdirStone = new EntityInfinityStone(this.field_70170_p);
               misdirStone.setStoneNum((byte)4);
               misdirStone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_72838_d(misdirStone);
               this.func_145779_a(ItemInit.arenaCard, 1);
            }
         }
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.field_70170_p.field_72995_K && (this.func_110143_aJ() <= 0.0F || this.field_70128_L)) {
         for(int i = 0; i < 24; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

      if (this.getForm() != 0 && !this.field_70170_p.field_72995_K && (this.field_70173_aa + 320) % 400 == 0) {
         this.func_184185_a(SoundInit.RIKARUS_CRYSTAL, 3.0F, 1.0F);

         for(int crystal = 0; crystal < (this.getForm() < 5 ? 1 : 3); ++crystal) {
            EntityRestorationCrystal crystalheal = new EntityRestorationCrystal(this.field_70170_p);
            boolean inAir = false;
            int x_pos = 0;
            int z_pos = 0;

            while(!inAir) {
               x_pos = this.field_70146_Z.nextInt(30);
               z_pos = this.field_70146_Z.nextInt(80);
               if (this.field_70170_p.func_175623_d(new BlockPos(0 + x_pos, 63, -140 + z_pos))) {
                  inAir = true;
               }
            }

            crystalheal.func_70107_b((double)(0 + x_pos), (double)63.0F, (double)(-140 + z_pos));
            this.field_70170_p.func_72838_d(crystalheal);
         }

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
            String crystalMessage = "";
            switch (this.field_70146_Z.nextInt(3)) {
               case 0:
                  crystalMessage = "Rise my crystals! Heal me.";
                  break;
               case 1:
                  crystalMessage = "With my crystals I am unkillable!";
                  break;
               case 2:
                  crystalMessage = "Crystals, give me life!";
            }

            near_pl.func_145747_a(new TextComponentString(TextFmt.Dark_Purple + "Rikarus: " + crystalMessage));
         }
      }

      this.func_70024_g((double)0.0F, this.field_70173_aa % 60 < 30 ? (double)0.1F : (double)0.0F, (double)0.0F);
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_70638_az() == null) {
            AxisAlignedBB aabb = this.getArenaAABB();
            Iterator var10 = this.field_70170_p.func_72872_a(EntityPlayer.class, aabb).iterator();
            if (var10.hasNext()) {
               EntityPlayer near_pl = (EntityPlayer)var10.next();
               if (this.field_70159_w > (double)-0.7F && this.field_70159_w < (double)0.7F && this.field_70179_y > (double)-0.7F && this.field_70179_y < (double)0.7F) {
                  this.func_70024_g((near_pl.field_70165_t - this.field_70165_t) * 0.03, (near_pl.field_70163_u - this.field_70163_u) * 0.02, (near_pl.field_70161_v - this.field_70161_v) * 0.03);
                  this.field_70133_I = true;
               }

               this.setSpinning(true);
            }
         } else {
            this.setSpinning(false);
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return this.getForm() == 9 ? SoundInit.RIKARUS_DEATH : SoundInit.RIKARUS_HURT;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.RIKARUS_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.RIKARUS_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public boolean func_70814_o() {
      return true;
   }

   public int func_70641_bl() {
      return 1;
   }

   static {
      FORM = EntityDataManager.func_187226_a(EntityRikarus.class, DataSerializers.field_187191_a);
      SPINNING = EntityDataManager.func_187226_a(EntityRikarus.class, DataSerializers.field_187198_h);
   }
}
