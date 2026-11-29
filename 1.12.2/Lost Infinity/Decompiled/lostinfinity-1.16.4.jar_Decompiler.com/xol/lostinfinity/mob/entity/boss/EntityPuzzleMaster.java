package xol.lostinfinity.mob.entity.boss;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityPuzzleMasterArrow;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityPuzzleMaster extends EntityMultipleLives {
   private boolean shockwave = false;
   private ArrayList<BlockPos> waveBlocks = new ArrayList();
   private BlockPos wavePos = null;
   private Vec3d waveDir = new Vec3d((double)1.0F, (double)0.0F, (double)1.0F);
   private static int waveLength = 17;
   private int curWaveDist = 0;
   private int floorHeight = 30;
   private int phase = 0;
   private int phaseTimer = 0;
   private int phaseLength = 400;
   private ArrayList<ArrayList<BlockPos>> quadrants = new ArrayList();
   private int curQuadrant = 0;
   private static final IBlockState quadrantSafeState;
   private static final IBlockState quadrantBadState;
   private static final IBlockState shockwaveState;
   private static final IBlockState platformState;
   private static final IBlockState turretActive;
   private static final IBlockState turretInactive;
   private ArrayList<BlockPos> wallTurrets = new ArrayList();
   private ArrayList<Integer> inActiveTurrets = new ArrayList();
   private ArrayList<BlockPos> platforms = new ArrayList();
   private ArrayList<BlockPos> lavaPositions = new ArrayList();

   public EntityPuzzleMaster(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 6.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         for(EntityPlayer nearPlayer : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
            if (nearPlayer.field_71075_bZ.field_75100_b) {
               IMaxAttack.dealTrueDamage(this, nearPlayer, nearPlayer.func_110138_aP() / 10.0F);
            }
         }

         if (this.phaseTimer < this.phaseLength) {
            ++this.phaseTimer;
         } else {
            this.phaseUp();
         }

         if (this.phase != 2) {
            if (this.quadrants.isEmpty()) {
               this.initQuadrants();
               this.updateQuadrants();
            } else {
               if (this.field_70173_aa % 99 == 0) {
                  this.curQuadrant = this.field_70146_Z.nextInt(4);
                  this.updateQuadrants();
               }

               if (this.field_70173_aa % 10 == 0) {
                  for(EntityPlayer nearPlayer : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
                     if (this.field_70170_p.func_180495_p(nearPlayer.func_180425_c().func_177977_b()) == quadrantBadState) {
                        IMaxAttack.dealTrueDamage(this, nearPlayer, nearPlayer.func_110138_aP() / 6.0F);
                     }
                  }
               }
            }
         }

         if (this.phase == 1) {
            if (this.wallTurrets.isEmpty()) {
               this.initTurrets();
            } else if (this.field_70173_aa % 50 == 0) {
               this.fireTurrets();
               this.updateTurrets();
            }
         } else if (this.phase == 0) {
            if (!this.shockwave && this.field_70173_aa % 60 == 0) {
               this.startShockwave();
            } else if (this.shockwave) {
               this.progressWave();
               if (this.field_70173_aa % 100 == 99) {
                  this.endShockwave();
               }
            }
         } else if (this.phase == 2) {
            if (this.platforms.isEmpty()) {
               this.initPlatforms();
            } else if (this.phaseTimer > 100 && this.lavaPositions.isEmpty()) {
               this.initLava();
            }
         }
      }

   }

   private void initPlatforms() {
      this.messagePlayers("YOU BETTER HIDE SOMEWHERE HIGHER UP!");
      this.soundPlayers(SoundInit.CINEMATIC_WARNING, 1.25F);
      AxisAlignedBB arena = this.getArenaAABB();
      int xMin = (int)arena.field_72340_a + 1;
      int zMin = (int)arena.field_72339_c + 1;
      int y = this.floorHeight + 1;
      int xMax = (int)arena.field_72336_d - 1;
      int zMax = (int)arena.field_72334_f - 1;
      int xQuart = Math.abs(xMax - xMin) / 4;
      int zQuart = Math.abs(zMax - zMin) / 4;

      for(int i = -1; i <= 1; ++i) {
         for(int j = -1; j <= 1; ++j) {
            BlockPos platformPos1 = new BlockPos(xMin + xQuart + i, y, zMin + zQuart + j);
            BlockPos platformPos2 = new BlockPos(xMin + xQuart + i, y, zMax - zQuart + j);
            BlockPos platformPos3 = new BlockPos(xMax - xQuart + i, y, zMin + zQuart + j);
            BlockPos platformPos4 = new BlockPos(xMax - xQuart + i, y, zMax - zQuart + j);
            this.platforms.add(platformPos4);
            this.platforms.add(platformPos3);
            this.platforms.add(platformPos2);
            this.platforms.add(platformPos1);
         }
      }

      for(BlockPos platformPos : this.platforms) {
         this.field_70170_p.func_175656_a(platformPos, platformState);
      }

   }

   private void initLava() {
      this.soundPlayers(SoundInit.WATER_REVEAL, 1.25F);
      AxisAlignedBB arena = this.getArenaAABB();
      int xMin = (int)arena.field_72340_a + 2;
      int zMin = (int)arena.field_72339_c + 2;
      int y = this.floorHeight + 1;
      int xMax = (int)arena.field_72336_d - 2;
      int zMax = (int)arena.field_72334_f - 2;

      for(int i = xMin; i <= xMax; ++i) {
         for(int j = zMin; j <= zMax; ++j) {
            BlockPos lavaPos = new BlockPos(i, y, j);
            if (!this.platforms.contains(lavaPos)) {
               this.lavaPositions.add(lavaPos);
               this.field_70170_p.func_175656_a(lavaPos, BlockInit.puzzleLava.func_176223_P());
            }
         }
      }

   }

   private void endLava() {
      for(BlockPos platformPos : this.platforms) {
         this.field_70170_p.func_175698_g(platformPos);
      }

      for(BlockPos lavaPos : this.lavaPositions) {
         this.field_70170_p.func_175698_g(lavaPos);
      }

      this.lavaPositions.clear();
      this.platforms.clear();
   }

   private void updateTurrets() {
      for(BlockPos turretPos : this.wallTurrets) {
         int index = this.wallTurrets.indexOf(turretPos);
         if (this.inActiveTurrets.contains(index)) {
            this.field_70170_p.func_175656_a(turretPos, turretActive);
         }
      }

      for(int i = 0; i < this.inActiveTurrets.size(); ++i) {
         int curIndex = (Integer)this.inActiveTurrets.get(i);
         if (curIndex < this.wallTurrets.size() - 1) {
            this.inActiveTurrets.set(i, curIndex + 1);
         } else {
            this.inActiveTurrets.set(i, 0);
         }
      }

      for(BlockPos turretPos : this.wallTurrets) {
         int index = this.wallTurrets.indexOf(turretPos);
         if (this.inActiveTurrets.contains(index)) {
            this.field_70170_p.func_175656_a(turretPos, turretInactive);
         }
      }

   }

   private void fireTurrets() {
      this.soundPlayers(SoundInit.GENERIC_WEAPON_14, 1.25F);
      AxisAlignedBB arena = this.getArenaAABB();
      int xMin = (int)arena.field_72340_a + 1;
      int zMin = (int)arena.field_72339_c + 1;
      int zMax = (int)arena.field_72334_f - 1;

      for(BlockPos turretPos : this.wallTurrets) {
         int index = this.wallTurrets.indexOf(turretPos);
         if (!this.inActiveTurrets.contains(index)) {
            Vec3d dir = new Vec3d((double)-1.0F, (double)0.0F, (double)0.0F);
            EntityPuzzleMasterArrow arrow = new EntityPuzzleMasterArrow(this.field_70170_p, this);
            arrow.func_70634_a((double)turretPos.func_177958_n() + dir.field_72450_a + (double)0.5F, (double)turretPos.func_177956_o() + dir.field_72448_b + (double)0.5F, (double)turretPos.func_177952_p() + dir.field_72449_c + (double)0.5F);
            arrow.func_70186_c(dir.field_72450_a, dir.field_72448_b, dir.field_72449_c, 0.3F, 0.0F);
            this.field_70170_p.func_72838_d(arrow);
         }
      }

   }

   private void initTurrets() {
      this.messagePlayers("DODGE THIS!");
      AxisAlignedBB arena = this.getArenaAABB();
      int xMin = (int)arena.field_72340_a + 1;
      int zMin = (int)arena.field_72339_c + 1;
      int y = this.floorHeight + 1;
      int xMax = (int)arena.field_72336_d - 1;
      int zMax = (int)arena.field_72334_f - 1;

      for(int i = zMin; i <= zMax; ++i) {
         BlockPos botPos = new BlockPos(xMax, y, i);
         this.wallTurrets.add(botPos);
         if (this.field_70146_Z.nextInt(2) == 0) {
            this.inActiveTurrets.add(i);
         } else {
            this.field_70170_p.func_175656_a(botPos, turretActive);
         }
      }

   }

   private void initQuadrants() {
      AxisAlignedBB arena = this.getArenaAABB();
      int xMin = (int)arena.field_72340_a + 1;
      int zMin = (int)arena.field_72339_c + 1;
      int y = this.floorHeight;
      int xMax = (int)arena.field_72336_d - 1;
      int zMax = (int)arena.field_72334_f - 1;
      int xMid = (xMax + xMin) / 2;
      int zMid = (zMax + zMin) / 2;
      ArrayList<BlockPos> quadrant1 = new ArrayList();

      for(int i = xMin; i < xMid; ++i) {
         for(int k = zMin; k < zMid; ++k) {
            BlockPos floorPos = new BlockPos(i, y, k);
            quadrant1.add(floorPos);
         }
      }

      this.quadrants.add(quadrant1);
      ArrayList<BlockPos> quadrant2 = new ArrayList();

      for(int i = xMin; i < xMid; ++i) {
         for(int k = zMid; k <= zMax; ++k) {
            BlockPos floorPos = new BlockPos(i, y, k);
            quadrant2.add(floorPos);
         }
      }

      this.quadrants.add(quadrant2);
      ArrayList<BlockPos> quadrant3 = new ArrayList();

      for(int i = xMid; i <= xMax; ++i) {
         for(int k = zMid; k <= zMax; ++k) {
            BlockPos floorPos = new BlockPos(i, y, k);
            quadrant3.add(floorPos);
         }
      }

      this.quadrants.add(quadrant3);
      ArrayList<BlockPos> quadrant4 = new ArrayList();

      for(int i = xMid; i < xMax; ++i) {
         for(int k = zMin; k <= zMid; ++k) {
            BlockPos floorPos = new BlockPos(i, y, k);
            quadrant4.add(floorPos);
         }
      }

      this.quadrants.add(quadrant4);
      this.curQuadrant = this.field_70146_Z.nextInt(4);
   }

   private void startShockwave() {
      this.messagePlayers("SHOCKWAVE!");
      this.soundPlayers(SoundInit.ENERGY_PULSE, 1.25F);
      EntityPlayer player = null;
      Iterator var2 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
      if (var2.hasNext()) {
         EntityPlayer nearPlayer = (EntityPlayer)var2.next();
         player = nearPlayer;
      }

      if (player != null) {
         Vec3d dir = player.func_174791_d().func_178788_d(this.func_174791_d());
         this.waveDir = (new Vec3d(dir.field_72450_a, (double)0.0F, dir.field_72449_c)).func_72432_b();
         this.shockwave = true;
      }

   }

   private void endShockwave() {
      if (!this.waveBlocks.isEmpty()) {
         for(BlockPos wavePos : this.waveBlocks) {
            this.field_70170_p.func_175698_g(wavePos);
         }

         this.waveBlocks.clear();
      }

      this.curWaveDist = 0;
      this.shockwave = false;
      this.wavePos = null;
   }

   private void progressWave() {
      if (this.wavePos == null) {
         BlockPos tempPos;
         for(tempPos = this.func_180425_c(); this.field_70170_p.func_175623_d(tempPos); tempPos = tempPos.func_177977_b()) {
         }

         this.wavePos = tempPos.func_177963_a(-this.waveDir.field_72450_a * (double)waveLength / (double)2.0F, (double)0.0F, -this.waveDir.field_72449_c * (double)waveLength / (double)2.0F);
      }

      if (this.waveDir != null && this.field_70173_aa % 1 == 0) {
         if (!this.waveBlocks.isEmpty()) {
            for(BlockPos wavePos : this.waveBlocks) {
               this.field_70170_p.func_175698_g(wavePos);
            }

            this.waveBlocks.clear();
         }

         AxisAlignedBB arena = this.getArenaAABB();
         int xMin = (int)arena.field_72340_a + 1;
         int zMin = (int)arena.field_72339_c + 1;
         int xMax = (int)arena.field_72336_d - 1;
         int zMax = (int)arena.field_72334_f - 1;

         for(int i = 0; i < waveLength; ++i) {
            double height = (double)2.0F * Math.cos(Math.PI * (double)i / (double)16.0F + Math.PI) + (double)3.0F;

            for(int j = 1; (double)j <= height; ++j) {
               BlockPos raisePos = this.wavePos.func_177963_a(this.waveDir.field_72450_a * (double)(i + this.curWaveDist), (double)j, this.waveDir.field_72449_c * (double)(i + this.curWaveDist));
               if (raisePos.func_177958_n() >= xMax || raisePos.func_177952_p() >= zMax || raisePos.func_177958_n() <= xMin || raisePos.func_177952_p() <= zMin) {
                  break;
               }

               for(EntityPlayer nearPlayer : this.field_70170_p.func_72872_a(EntityPlayer.class, new AxisAlignedBB(raisePos))) {
                  IMaxAttack.dealTrueDamage(this, nearPlayer, nearPlayer.func_110138_aP() * 0.75F);
                  nearPlayer.func_70024_g((double)0.0F, (double)1.0F, (double)0.0F);
                  nearPlayer.field_70133_I = true;
               }

               this.waveBlocks.add(raisePos);
               this.field_70170_p.func_175656_a(raisePos, shockwaveState);
            }
         }

         ++this.curWaveDist;
      }

   }

   private void updateQuadrants() {
      this.soundPlayers(SoundInit.LIGHT_MAGIC, 1.25F);

      for(int i = 0; i < this.quadrants.size(); ++i) {
         ArrayList<BlockPos> quadrant = (ArrayList)this.quadrants.get(i);
         if (i == this.curQuadrant) {
            for(BlockPos quadPos : quadrant) {
               this.field_70170_p.func_175656_a(quadPos, quadrantSafeState);
            }
         } else {
            for(BlockPos quadPos : quadrant) {
               this.field_70170_p.func_175656_a(quadPos, quadrantBadState);
            }
         }
      }

   }

   private void phaseUp() {
      this.phaseTimer = 0;
      if (this.phase == 0) {
         this.endShockwave();
      } else if (this.phase == 1) {
         this.endTurrets();
      } else if (this.phase == 2) {
         this.endLava();
      }

      if (this.phase < 3) {
         ++this.phase;
      } else {
         this.phase = 0;
      }

   }

   private void endTurrets() {
      this.inActiveTurrets.clear();
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3, 2.0F);
         return true;
      } else {
         return false;
      }
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected int numberOfLives() {
      return 300;
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-9.0F, (double)29.0F, (double)-9.0F), new BlockPos((double)24.0F, (double)40.0F, (double)24.0F));
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "The Puzzle Master is at " + lifePercent + "% health.");
   }

   protected void messagePlayers(String message) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         contender.func_145747_a(new TextComponentString(message));
      }

   }

   protected void soundPlayers(SoundEvent sound, float vol) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, vol, 0.9F + this.field_70146_Z.nextFloat() * 0.2F);
      }

   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         this.messagePlayers(TextFmt.Dark_Aqua + "I never truly die. I am everywhere...");
         this.func_145779_a(ItemInit.interspaceTransmitter, 1);
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)15000.0F);
   }

   static {
      quadrantSafeState = BlockInit.puzzleArenaFloor.func_176203_a(1);
      quadrantBadState = BlockInit.puzzleArenaFloor.func_176203_a(2);
      shockwaveState = BlockInit.puzzleArenaFloor.func_176203_a(0);
      platformState = BlockInit.labyrinthMetalBlack.func_176223_P();
      turretActive = BlockInit.puzzleMasterTurret.func_176203_a(1);
      turretInactive = BlockInit.puzzleMasterTurret.func_176203_a(0);
   }
}
