package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.block.harvest.BlockCatatoniteOre;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityOrbiter extends EntityFloatingBase implements IMaxAttack {
   private int recentDash = 0;
   boolean hitBlock = false;
   private Vec3d dir = null;
   private BlockPos recentlyKnocked = null;

   public EntityOrbiter(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.85F, 1.85F);
      this.rawFlySpeed = 0.6F;
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         if (this.recentDash > 0) {
            IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 1);
         } else {
            IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2);
         }

         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.recentDash > 0) {
            --this.recentDash;
         }

         if (this.func_70638_az() != null) {
            if (!this.hitBlock && this.recentDash > 0) {
               if (this.field_70170_p.func_180495_p(this.func_180425_c()).func_177230_c() == BlockInit.bumblefruit && (this.recentlyKnocked == null || !this.recentlyKnocked.equals(this.func_180425_c()))) {
                  this.recentlyKnocked = this.func_180425_c();
                  EntityItem blossom = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, new ItemStack(ItemInit.bumbleBlossom, 1));
                  blossom.field_70159_w = this.field_70159_w / (double)2.0F;
                  blossom.field_70181_x = this.field_70181_x / (double)2.0F;
                  blossom.field_70179_y = this.field_70179_y / (double)2.0F;
                  this.field_70170_p.func_72838_d(blossom);
               }

               Vec3d forward = this.dir;
               BlockPos forwardBlock = new BlockPos(this.field_70165_t + forward.field_72450_a * 1.85, this.field_70163_u + forward.field_72448_b * 1.85 + (double)0.5F, this.field_70161_v + forward.field_72449_c * 1.85);
               IBlockState state = this.field_70170_p.func_180495_p(forwardBlock);
               Block block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock, ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177977_b());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177977_b(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177984_a());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177984_a(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177974_f());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177974_f(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177976_e());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177976_e(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177976_e().func_177984_a());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177976_e().func_177984_a(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177976_e().func_177977_b());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177976_e().func_177977_b(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177974_f().func_177984_a());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177974_f().func_177984_a(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }

               state = this.field_70170_p.func_180495_p(forwardBlock.func_177974_f().func_177977_b());
               block = state.func_177230_c();
               if (block instanceof BlockCatatoniteOre) {
                  int meta = ((BlockCatatoniteOre)block).func_176201_c(state);
                  if (meta < 3) {
                     this.field_70170_p.func_175656_a(forwardBlock.func_177974_f().func_177977_b(), ((BlockCatatoniteOre)block).func_176203_a(meta + 1));
                     this.field_70170_p.func_184133_a((EntityPlayer)null, forwardBlock, SoundInit.ROCK_TUMBLE, SoundCategory.BLOCKS, 1.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
                  }

                  this.hitBlock = true;
               }
            }

            int tickRem = this.field_70173_aa % 120;
            if (tickRem <= 50) {
               if (this.dir != null) {
                  this.func_70024_g(this.dir.field_72450_a / (double)6.0F, this.dir.field_72448_b / (double)6.0F, this.dir.field_72449_c / (double)6.0F);
                  this.field_70133_I = true;
               }

               if (tickRem == 0) {
                  this.dir = this.func_70638_az().func_174791_d().func_178788_d(this.func_174791_d()).func_72432_b();
                  this.recentDash = 50;
                  this.hitBlock = false;
                  this.func_184185_a(SoundInit.ORBITER_ATTACK, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
               }
            }
         }
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public int getRecentDash() {
      return this.recentDash;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.ORBITER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.ORBITER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.ORBITER_AMBIENT;
   }

   protected int numberOfLives() {
      return 4;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_ORBITER;
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }
}
