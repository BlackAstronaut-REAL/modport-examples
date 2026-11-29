package xol.lostinfinity.mob.entity.nebula;

import com.google.common.base.Optional;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntityMoveHelper.Action;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockNebulousBeacon;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.projectile.entity.EntityNebulaSpell;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityNebulaWizard extends EntityFloatingBase implements IMaxAttack {
   private float modelAlpha = 0.0F;
   private static final DataParameter<Optional<BlockPos>> HOME_POS;
   private static final double SPELL_RANGE = (double)28.0F;

   public EntityNebulaWizard(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 2.3F);
      this.field_70765_h = new AIMoveControl(this);
      this.field_70145_X = true;
   }

   public EntityNebulaWizard(World worldIn, BlockPos parentBlock) {
      super(worldIn);
      this.func_70105_a(2.0F, 2.3F);
      this.func_184212_Q().func_187227_b(HOME_POS, Optional.of(parentBlock));
      this.field_70765_h = new AIMoveControl(this);
      this.field_70145_X = true;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.2);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)800.0F);
      this.field_70765_h = new AIMoveControl(this);
   }

   protected int numberOfLives() {
      return 7;
   }

   public float getModelAlpha() {
      return this.modelAlpha;
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2);
         return true;
      } else {
         return false;
      }
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.func_184212_Q().func_187214_a(HOME_POS, Optional.absent());
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.getHomePos().isPresent()) {
            IBlockState blockState = this.field_70170_p.func_180495_p(((BlockPos)this.getHomePos().get()).func_177982_a(0, -1, 0));
            if (!(blockState.func_177230_c() instanceof BlockNebulousBeacon)) {
               this.setHomePos(Optional.absent());
            }
         }

         if (((Optional)this.func_184212_Q().func_187225_a(HOME_POS)).isPresent()) {
            BlockPos homePos = (BlockPos)((Optional)this.func_184212_Q().func_187225_a(HOME_POS)).get();
            if (homePos.func_177951_i(this.func_180425_c()) > (double)9.0F) {
               this.func_70605_aq().func_75642_a((double)homePos.func_177958_n(), (double)homePos.func_177956_o(), (double)homePos.func_177952_p(), 0.3);
            }
         }

         if (this.field_70173_aa % 60 == 0) {
            for(EntityPlayer player : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)28.0F))) {
               if (!player.field_70128_L && !player.func_175149_v() && !player.func_184812_l_()) {
                  this.attackEntityWithRangedAttack(player);
               }
            }
         }
      } else if (this.modelAlpha < 1.0F) {
         this.modelAlpha += 0.04F;
      }

   }

   protected void func_82167_n(Entity entityIn) {
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.NEBULA_WIZARD_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.NEBULA_WIZARD_AMBIENT;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.NEBULA_WIZARD_DEATH;
   }

   private void attackEntityWithRangedAttack(EntityPlayer target) {
      EntityNebulaSpell darkSpell = new EntityNebulaSpell(this.field_70170_p, this);
      double d0 = target.field_70165_t - this.field_70165_t;
      double d1 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 3.0F) - darkSpell.field_70163_u;
      double d2 = target.field_70161_v - this.field_70161_v;
      darkSpell.func_70186_c(d0, d1, d2, 1.25F, 0.0F);
      this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.NEBULA_WIZARD_SPELL, SoundCategory.HOSTILE, 1.5F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
      this.field_70170_p.func_72838_d(darkSpell);
   }

   public Optional<BlockPos> getHomePos() {
      return (Optional)this.func_184212_Q().func_187225_a(HOME_POS);
   }

   public void setHomePos(Optional<BlockPos> value) {
      this.func_184212_Q().func_187227_b(HOME_POS, value);
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      Optional<BlockPos> home = this.getHomePos();
      if (home.isPresent()) {
         compound.func_74780_a("x", (double)((BlockPos)home.get()).func_177958_n());
         compound.func_74780_a("y", (double)((BlockPos)home.get()).func_177956_o());
         compound.func_74780_a("z", (double)((BlockPos)home.get()).func_177952_p());
      }

   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      double x = compound.func_74769_h("x");
      double y = compound.func_74769_h("y");
      double z = compound.func_74769_h("z");
      BlockPos pos = new BlockPos(x, y, z);
      Optional<BlockPos> optPos = Optional.of(pos);
      this.setHomePos(optPos);
   }

   public void trueDeathAction() {
      this.func_70106_y();
   }

   static {
      HOME_POS = EntityDataManager.func_187226_a(EntityNebulaWizard.class, DataSerializers.field_187201_k);
   }

   class AIMoveControl extends EntityMoveHelper {
      private final EntityLiving entityLiving;

      public AIMoveControl(EntityLiving vex) {
         super(vex);
         this.entityLiving = vex;
      }

      public void func_75641_c() {
         if (this.field_188491_h == Action.MOVE_TO) {
            double d0 = this.field_75646_b - this.entityLiving.field_70165_t;
            double d1 = this.field_75647_c - this.entityLiving.field_70163_u;
            double d2 = this.field_75644_d - this.entityLiving.field_70161_v;
            double d3 = d0 * d0 + d1 * d1 + d2 * d2;
            d3 = (double)MathHelper.func_76133_a(d3);
            if (d3 < this.entityLiving.func_174813_aQ().func_72320_b()) {
               this.field_188491_h = Action.WAIT;
               EntityLiving var10000 = this.entityLiving;
               var10000.field_70159_w *= (double)0.5F;
               var10000 = this.entityLiving;
               var10000.field_70181_x *= (double)0.5F;
               var10000 = this.entityLiving;
               var10000.field_70179_y *= (double)0.5F;
            } else {
               EntityLiving var16 = this.entityLiving;
               var16.field_70159_w += d0 / d3 * 0.05 * this.field_75645_e;
               var16 = this.entityLiving;
               var16.field_70181_x += d1 / d3 * 0.05 * this.field_75645_e;
               var16 = this.entityLiving;
               var16.field_70179_y += d2 / d3 * 0.05 * this.field_75645_e;
               if (this.entityLiving.func_70638_az() == null) {
                  this.entityLiving.field_70177_z = -((float)MathHelper.func_181159_b(this.entityLiving.field_70159_w, this.entityLiving.field_70179_y)) * (180F / (float)Math.PI);
                  this.entityLiving.field_70761_aq = this.entityLiving.field_70177_z;
               } else {
                  double d4 = this.entityLiving.func_70638_az().field_70165_t - this.entityLiving.field_70165_t;
                  double d5 = this.entityLiving.func_70638_az().field_70161_v - this.entityLiving.field_70161_v;
                  this.entityLiving.field_70177_z = -((float)MathHelper.func_181159_b(d4, d5)) * (180F / (float)Math.PI);
                  this.entityLiving.field_70761_aq = this.entityLiving.field_70177_z;
               }
            }
         }

      }
   }
}
