package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.SoundInit;

public class EntityArenaEvent extends EntityMob {
   private int eventtimer = 250;
   private static final DataParameter<Byte> TYPE;

   public EntityArenaEvent(World worldIn) {
      super(worldIn);
      this.func_184224_h(true);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(TYPE, (byte)0);
   }

   public byte getEventType() {
      return (Byte)this.field_70180_af.func_187225_a(TYPE);
   }

   public void setEventType(byte f) {
      this.field_70180_af.func_187227_b(TYPE, f);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("EventType", this.getEventType());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setEventType(tag.func_74771_c("EventType"));
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return null;
   }

   protected SoundEvent func_184615_bR() {
      return null;
   }

   private void messagePlayers(String str) {
      AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
         near_pl.func_145747_a(new TextComponentString(str));
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      this.field_70163_u = (double)64.0F;
      if (!this.field_70170_p.field_72995_K && this.getEventType() == 0) {
         if (this.eventtimer == 245) {
            this.func_184185_a(SoundInit.ARENA_EVENT, 2.0F, 1.0F);
            this.messagePlayers(TextFmt.Aqua + "Detecting another presence entering the arena...");
         }

         if (this.eventtimer == 160) {
            this.func_184185_a(SoundInit.ARENA_EVENT, 2.0F, 1.0F);
            this.messagePlayers(TextFmt.Red + "Familiar Voice: Oh how I've missed this world.");
         }

         if (this.eventtimer == 100) {
            this.func_184185_a(SoundInit.ARENA_EVENT, 2.0F, 1.0F);
            this.messagePlayers(TextFmt.Red + "Familiar Voice: I had strings but now I'm free.");
         }

         if (this.eventtimer == 50) {
            this.messagePlayers(TextFmt.Red + "Familiar Voice: There are no strings on me.");
         }

         if (this.eventtimer == 0) {
            this.func_184185_a(SoundInit.DROID_SUMMON, 2.0F, 1.0F);
            EntityDroidBoss droid = new EntityDroidBoss(this.field_70170_p);
            droid.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            droid.setForm((byte)0);
            this.field_70170_p.func_72838_d(droid);
            this.func_70106_y();
         }
      }

      --this.eventtimer;
   }

   static {
      TYPE = EntityDataManager.func_187226_a(EntityArenaEvent.class, DataSerializers.field_187191_a);
   }
}
