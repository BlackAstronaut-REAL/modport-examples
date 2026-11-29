package xol.lostinfinity.mob.entity.galaxy;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockAstroBarrier;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.projectile.entity.EntityGalaxyBlast;
import xol.lostinfinity.util.coordinates.GalaxyCoordinates;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityGalaxySpire extends EntityMob implements IMaxAttack {
   private int crystalsGiven = 0;
   private int challengeState = 0;
   private int itemType = 0;
   private int gameStyle = 0;
   private boolean elite_mode = false;

   public EntityGalaxySpire(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 6.0F);
      this.func_184224_h(true);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)10000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void setItemDrop(int d) {
      this.itemType = d;
   }

   public void setElite() {
      this.elite_mode = true;
   }

   public boolean getElite() {
      return this.elite_mode;
   }

   public void setGameStyle(int style) {
      this.gameStyle = style;
   }

   public int getGameStyle() {
      return this.gameStyle;
   }

   public boolean func_70104_M() {
      return false;
   }

   private AxisAlignedBB getMyAABB() {
      switch (this.gameStyle) {
         case 1:
            return GalaxyCoordinates.getBlueAABB();
         case 2:
            return GalaxyCoordinates.getGreenAABB();
         case 3:
            return GalaxyCoordinates.getPinkAABB();
         case 4:
            return GalaxyCoordinates.getYellowAABB();
         case 5:
            return GalaxyCoordinates.getSwordAABB();
         case 6:
            return GalaxyCoordinates.getBombAABB();
         case 7:
            return GalaxyCoordinates.getKnifeAABB();
         default:
            return GalaxyCoordinates.getBlueAABB();
      }
   }

   private void messagePlayers(String str) {
      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getMyAABB())) {
         near_pl.func_145747_a(new TextComponentString(str));
      }

   }

   private void randomizeTarget() {
      AxisAlignedBB box = this.getMyAABB();
      double height = box.field_72338_b + (double)6.0F;
      int target_choose = this.field_70146_Z.nextInt(this.getElite() ? 8 : 4);

      for(int bl_count = 0; bl_count < 4; ++bl_count) {
         this.field_70170_p.func_175656_a(new BlockPos(box.field_72340_a + (double)1.0F, height + (double)Math.floorDiv(bl_count, 2), box.field_72339_c + (double)15.0F + (double)(bl_count % 2)), target_choose == 0 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
      }

      for(int var6 = 0; var6 < 4; ++var6) {
         this.field_70170_p.func_175656_a(new BlockPos(box.field_72336_d - (double)1.0F, height + (double)Math.floorDiv(var6, 2), box.field_72339_c + (double)15.0F + (double)(var6 % 2)), target_choose == 1 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
      }

      for(int var7 = 0; var7 < 4; ++var7) {
         this.field_70170_p.func_175656_a(new BlockPos(box.field_72340_a + (double)15.0F + (double)(var7 % 2), height + (double)Math.floorDiv(var7, 2), box.field_72339_c + (double)1.0F), target_choose == 2 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
      }

      for(int var8 = 0; var8 < 4; ++var8) {
         this.field_70170_p.func_175656_a(new BlockPos(box.field_72340_a + (double)15.0F + (double)(var8 % 2), height + (double)Math.floorDiv(var8, 2), box.field_72334_f - (double)1.0F), target_choose == 3 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
      }

      if (this.getElite()) {
         for(int var9 = 0; var9 < 4; ++var9) {
            this.field_70170_p.func_175656_a(new BlockPos(box.field_72340_a + (double)1.0F, height + (double)Math.floorDiv(var9, 2), box.field_72339_c + (double)47.0F + (double)(var9 % 2)), target_choose == 4 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
         }

         for(int var10 = 0; var10 < 4; ++var10) {
            this.field_70170_p.func_175656_a(new BlockPos(box.field_72336_d - (double)1.0F, height + (double)Math.floorDiv(var10, 2), box.field_72339_c + (double)47.0F + (double)(var10 % 2)), target_choose == 5 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
         }

         for(int var11 = 0; var11 < 4; ++var11) {
            this.field_70170_p.func_175656_a(new BlockPos(box.field_72340_a + (double)47.0F + (double)(var11 % 2), height + (double)Math.floorDiv(var11, 2), box.field_72339_c + (double)1.0F), target_choose == 6 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
         }

         for(int var12 = 0; var12 < 4; ++var12) {
            this.field_70170_p.func_175656_a(new BlockPos(box.field_72340_a + (double)47.0F + (double)(var12 % 2), height + (double)Math.floorDiv(var12, 2), box.field_72334_f - (double)1.0F), target_choose == 7 ? BlockInit.galDungeonTarget.func_176223_P() : BlockInit.astroSteel.func_176223_P());
         }
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.func_110143_aJ() > 0.0F) {
         this.func_70606_j(this.func_110138_aP());
      }

      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 15 == 0) {
            this.hurtFlying();
         }

         int targetInterval = 200;
         if (!this.getElite()) {
            targetInterval -= this.challengeState >= 1 ? 70 : 0;
         } else {
            targetInterval = 400;
         }

         if ((this.field_70173_aa + 195) % targetInterval == 0) {
            this.randomizeTarget();
            this.playSoundToPlayers(SoundInit.SPIRE_TARGET);
         }

         if (this.field_70173_aa % (40 - (this.challengeState == 3 ? 20 : 0)) == 0) {
            boolean fired = false;

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getMyAABB())) {
               if (!near_pl.func_184812_l_() && this.func_70032_d(near_pl) > 6.0F) {
                  Vec3d vec3d = this.func_70676_i(1.0F);
                  double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
                  double makeY = this.field_70163_u + (double)5.0F;
                  double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
                  double d2 = near_pl.field_70165_t - makeX;
                  double d3 = (double)0.5F + (near_pl.func_174813_aQ().field_72338_b + near_pl.func_174813_aQ().field_72337_e) / (double)2.0F - makeY;
                  double d4 = near_pl.field_70161_v - makeZ;
                  EntityGalaxyBlast shot = new EntityGalaxyBlast(this.field_70170_p, makeX, makeY, makeZ);
                  shot.setThrower(this);
                  shot.func_70186_c(d2, d3, d4, this.getElite() ? 2.0F : 1.0F, 0.0F);
                  this.field_70170_p.func_72838_d(shot);
                  fired = true;
               }
            }

            if (fired) {
               this.playSoundToPlayers(SoundInit.GALAXYFIRE);
            }
         }
      }

   }

   private void playSoundToPlayers(SoundEvent sound) {
      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getMyAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, near_pl.func_180425_c(), sound, SoundCategory.MASTER, 1.0F, 1.0F);
      }

   }

   public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
      ItemStack itemstack = player.func_184586_b(hand);
      if (!itemstack.func_77973_b().equals(ItemInit.chargedGalaxyCrystal)) {
         return false;
      } else {
         this.clearGroundCrystals();
         if (!player.func_184812_l_()) {
            for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
               if (player.field_71071_by.func_70301_a(i).func_77973_b() == ItemInit.chargedGalaxyCrystal) {
                  player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
               }
            }
         }

         if (!player.field_70170_p.field_72995_K) {
            this.playSoundToPlayers(SoundEvents.field_187626_cN);
            ++this.crystalsGiven;
            int rate = this.elite_mode ? 4 : 2;
            if (this.crystalsGiven % rate == 0) {
               this.playSoundToPlayers(SoundInit.SPIRE_DIFFICULTY);
               ++this.challengeState;
               this.handleDifficulty();
            }
         }

         return true;
      }
   }

   public void winChallenge() {
      if (!this.field_70170_p.field_72995_K) {
         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getMyAABB())) {
            BlockPos teleport_back = GalaxyCoordinates.galaxyDungeonEntry();
            near_pl.func_70634_a((double)teleport_back.func_177958_n(), (double)teleport_back.func_177956_o(), (double)teleport_back.func_177952_p());
            near_pl.field_70170_p.func_184133_a((EntityPlayer)null, new BlockPos(teleport_back), SoundEvents.field_187802_ec, SoundCategory.MASTER, 2.0F, 1.0F);
            if (!near_pl.func_191521_c(new ItemStack(this.getMyItem(), 1))) {
               EntityItem reward = new EntityItem(this.field_70170_p, near_pl.field_70165_t, near_pl.field_70163_u, near_pl.field_70161_v, new ItemStack(this.getMyItem()));
               reward.field_70159_w = (double)0.0F;
               reward.field_70181_x = (double)0.0F;
               reward.field_70179_y = (double)0.0F;
               this.field_70170_p.func_72838_d(reward);
            }
         }

         this.func_70106_y();
      }

   }

   private void handleDifficulty() {
      switch (this.challengeState) {
         case 1:
            if (!this.getElite()) {
               this.messagePlayers(TextFmt.Italic + "Targets now switch faster.");
            } else {
               this.summonLaserSpires();
               this.messagePlayers(TextFmt.Italic + "Laser Spires have been summoned.");
            }
            break;
         case 2:
            this.removeFloor();
            this.messagePlayers(TextFmt.Italic + "The floor has been removed.");
            break;
         case 3:
            if (!this.getElite()) {
               this.messagePlayers(TextFmt.Italic + "The Spire now fires faster.");
            } else {
               this.upgradeLaserSpires();
               this.messagePlayers(TextFmt.Italic + "EVERYTHING now fires faster.");
            }
            break;
         case 4:
            this.winChallenge();
      }

   }

   private void summonLaserSpires() {
      AxisAlignedBB aabb = this.getMyAABB();

      for(int i = 0; i < 4; ++i) {
         EntityLaserSpire spire = new EntityLaserSpire(this.field_70170_p);
         spire.func_70107_b(aabb.field_72340_a + (double)16.0F + (double)32.0F * Math.floor((double)(i / 2)), aabb.field_72338_b + (double)9.0F, aabb.field_72339_c + (double)16.0F + (double)(32 * (i % 2)));
         spire.setGameStyle(this.gameStyle);
         this.field_70170_p.func_72838_d(spire);
      }

   }

   private void upgradeLaserSpires() {
      for(EntityLaserSpire spire : this.field_70170_p.func_72872_a(EntityLaserSpire.class, this.getMyAABB())) {
         spire.setFastFire();
      }

   }

   private void removeFloor() {
      AxisAlignedBB box = this.getMyAABB();
      int size = 32;
      if (this.getElite()) {
         size = 64;
      }

      for(int blx = 0; blx < size; ++blx) {
         for(int blz = 0; blz < size; ++blz) {
            BlockPos pos = new BlockPos(box.field_72340_a + (double)blx, box.field_72338_b, box.field_72339_c + (double)blz);
            if (this.field_70170_p.func_180495_p(pos).func_177230_c() instanceof BlockAstroBarrier) {
               this.field_70170_p.func_175698_g(pos);
            }
         }
      }

   }

   private void hurtFlying() {
      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getMyAABB())) {
         if (!near_pl.func_184812_l_() && near_pl.field_71075_bZ.field_75100_b) {
            IMaxAttack.dealTrueDamage(this, near_pl, near_pl.func_110138_aP() - 1.0F);
            near_pl.func_145747_a(new TextComponentString(TextFmt.Dark_Red + "FLIGHT DETECTED. DEALING SEVERE DAMAGE"));
         }
      }

   }

   private void clearGroundCrystals() {
      for(EntityItem item : this.field_70170_p.func_72872_a(EntityItem.class, this.getMyAABB())) {
         if (item.func_92059_d().func_77973_b().equals(ItemInit.chargedGalaxyCrystal)) {
            item.func_70106_y();
         }
      }

   }

   private Item getMyItem() {
      switch (this.gameStyle) {
         case 1:
            switch (this.itemType) {
               case 0:
                  return ItemInit.moonglowBlade;
               case 1:
                  return ItemInit.moonglowWand;
               case 2:
                  return ItemInit.moonglowThrowingKnife;
               case 3:
                  return ItemInit.moonglowBomb;
               default:
                  return ItemInit.starfireBlade;
            }
         case 2:
            switch (this.itemType) {
               case 0:
                  return ItemInit.aurorusBlade;
               case 1:
                  return ItemInit.aurorusWand;
               case 2:
                  return ItemInit.aurorusThrowingKnife;
               case 3:
                  return ItemInit.aurorusBomb;
               default:
                  return ItemInit.starfireBlade;
            }
         case 3:
            switch (this.itemType) {
               case 0:
                  return ItemInit.novacronBlade;
               case 1:
                  return ItemInit.novacronWand;
               case 2:
                  return ItemInit.novacronThrowingKnife;
               case 3:
                  return ItemInit.novacronBomb;
               default:
                  return ItemInit.starfireBlade;
            }
         case 4:
            switch (this.itemType) {
               case 0:
                  return ItemInit.starfireBlade;
               case 1:
                  return ItemInit.starfireWand;
               case 2:
                  return ItemInit.starfireThrowingKnife;
               case 3:
                  return ItemInit.starfireBomb;
               default:
                  return ItemInit.starfireBlade;
            }
         case 5:
            return ItemInit.incarnationOfTheSword;
         case 6:
            return ItemInit.incarnationOfTheBomb;
         case 7:
            return ItemInit.incarnationOfTheKnife;
         default:
            return ItemInit.starfireBlade;
      }
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74768_a("Crystals", this.crystalsGiven);
      tag.func_74768_a("ChallengeState", this.challengeState);
      tag.func_74768_a("ItemStyle", this.itemType);
      tag.func_74768_a("GameStyle", this.gameStyle);
      tag.func_74757_a("EliteMode", this.elite_mode);
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.crystalsGiven = tag.func_74762_e("Crystals");
      this.challengeState = tag.func_74762_e("ChallengeState");
      this.itemType = tag.func_74762_e("ItemStyle");
      this.gameStyle = tag.func_74762_e("GameStyle");
      this.elite_mode = tag.func_74767_n("EliteMode");
   }

   protected boolean func_70692_ba() {
      return false;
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
}
