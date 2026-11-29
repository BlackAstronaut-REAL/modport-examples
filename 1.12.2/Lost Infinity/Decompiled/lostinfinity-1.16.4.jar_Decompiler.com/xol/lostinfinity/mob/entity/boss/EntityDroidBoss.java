package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityDroidBoss extends EntityMob implements IMaxAttack, IBasicAI {
   private static final DataParameter<Byte> FORM;

   public EntityDroidBoss(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.5F, 3.2F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(FORM, (byte)0);
   }

   public byte getForm() {
      return (Byte)this.field_70180_af.func_187225_a(FORM);
   }

   public void setForm(byte f) {
      this.field_70180_af.func_187227_b(FORM, f);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("BossForm", this.getForm());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setForm(tag.func_74771_c("BossForm"));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 20);
         return true;
      } else {
         return false;
      }
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187599_cE;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187602_cF;
   }

   protected SoundEvent func_184639_G() {
      return null;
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

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   public void func_70645_a(DamageSource cause) {
      if (this.getForm() == 0) {
         if (!this.field_70170_p.field_72995_K) {
            for(int k = 0; k < 12; ++k) {
               EntityDroidBoss droid = new EntityDroidBoss(this.field_70170_p);
               switch (k) {
                  case 0:
                     droid.func_70107_b((double)10.0F, 61.2, (double)-79.0F);
                     break;
                  case 1:
                     droid.func_70107_b((double)10.0F, 61.2, (double)-87.0F);
                     break;
                  case 2:
                     droid.func_70107_b((double)10.0F, 61.2, (double)-94.0F);
                     break;
                  case 3:
                     droid.func_70107_b((double)10.0F, 61.2, (double)-102.0F);
                     break;
                  case 4:
                     droid.func_70107_b((double)41.0F, 61.2, (double)-79.0F);
                     break;
                  case 5:
                     droid.func_70107_b((double)41.0F, 61.2, (double)-87.0F);
                     break;
                  case 6:
                     droid.func_70107_b((double)41.0F, 61.2, (double)-94.0F);
                     break;
                  case 7:
                     droid.func_70107_b((double)41.0F, 61.2, (double)-102.0F);
                     break;
                  case 8:
                     droid.func_70107_b((double)34.0F, 61.2, (double)-79.0F);
                     break;
                  case 9:
                     droid.func_70107_b((double)34.0F, 61.2, (double)-102.0F);
                     break;
                  case 10:
                     droid.func_70107_b((double)17.0F, 61.2, (double)-79.0F);
                     break;
                  case 11:
                     droid.func_70107_b((double)17.0F, 61.2, (double)-102.0F);
               }

               droid.setForm((byte)1);
               this.field_70170_p.func_72838_d(droid);
               if (this.func_70638_az() != null) {
                  droid.func_70624_b(this.func_70638_az());
               }
            }

            AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
               near_pl.func_145747_a(new TextComponentString(TextFmt.Red + "Familiar Voice: You didn't really think this would be that easy?"));
            }
         }
      } else if (!this.field_70170_p.field_72995_K) {
         int droidsleft = this.field_70170_p.func_72907_a(EntityDroidBoss.class);
         if (droidsleft <= 1) {
            EntityUrogo urogo = new EntityUrogo(this.field_70170_p);
            urogo.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            urogo.setForm((byte)1);
            this.field_70170_p.func_72838_d(urogo);
            AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
               near_pl.func_145747_a(new TextComponentString(TextFmt.Gold + "Urogo: Enough of this! Just surrender."));
            }
         }
      }

      super.func_70645_a(cause);
   }

   static {
      FORM = EntityDataManager.func_187226_a(EntityUrogo.class, DataSerializers.field_187191_a);
   }
}
