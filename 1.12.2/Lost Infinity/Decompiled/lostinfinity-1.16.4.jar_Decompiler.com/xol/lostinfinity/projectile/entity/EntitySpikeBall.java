package xol.lostinfinity.projectile.entity;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntitySpikeBall extends EntityBaseThrowable {
   public EntitySpikeBall(World par1World) {
      super(par1World);
   }

   public EntitySpikeBall(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntitySpikeBall(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72313_a == Type.BLOCK) {
            Block hitBlock = this.field_70170_p.func_180495_p(result.func_178782_a()).func_177230_c();
            if (hitBlock.equals(BlockInit.blueTentacleEye)) {
               this.hitEye(result.func_178782_a(), ItemInit.watchfulEyeBlue, BlockInit.blueTentacleEyeEmpty);
            } else if (hitBlock.equals(BlockInit.pinkTentacleEye)) {
               this.hitEye(result.func_178782_a(), ItemInit.watchfulEyePink, BlockInit.pinkTentacleEyeEmpty);
            } else if (hitBlock.equals(BlockInit.purpleTentacleEye)) {
               this.hitEye(result.func_178782_a(), ItemInit.watchfulEyePurple, BlockInit.purpleTentacleEyeEmpty);
            } else if (hitBlock.equals(BlockInit.galaxySporeBlue)) {
               this.spawnItem(ItemInit.toxicSporeSample, result.func_178782_a(), 1 + this.field_70146_Z.nextInt(3));
               this.poisonCloud(result.func_178782_a());
            } else if (hitBlock.equals(BlockInit.galaxySporePink)) {
               this.spawnItem(ItemInit.toxicSporeSample, result.func_178782_a(), 1 + this.field_70146_Z.nextInt(3));
               this.poisonCloud(result.func_178782_a());
            } else if (hitBlock.equals(BlockInit.galaxySporeYellow)) {
               this.spawnItem(ItemInit.toxicSporeSample, result.func_178782_a(), 1 + this.field_70146_Z.nextInt(3));
               this.poisonCloud(result.func_178782_a());
            } else if (hitBlock.equals(BlockInit.galaxySporeGreen)) {
               this.spawnItem(ItemInit.toxicSporeSample, result.func_178782_a(), 1 + this.field_70146_Z.nextInt(3));
               this.poisonCloud(result.func_178782_a());
            }
         }

         this.func_70106_y();
      }

   }

   private void hitEye(BlockPos pos, Item drop, Block replace) {
      Block old_block = this.field_70170_p.func_180495_p(pos).func_177230_c();
      this.field_70170_p.func_175656_a(pos, replace.func_176203_a(old_block.func_176201_c(this.field_70170_p.func_180495_p(pos))));
      this.spawnItem(drop, pos, 1);
   }

   private void spawnItem(Item drop, BlockPos place, int numDrop) {
      EntityItem eyedrop = new EntityItem(this.field_70170_p, (double)place.func_177958_n(), (double)place.func_177956_o(), (double)place.func_177952_p(), new ItemStack(drop, numDrop));
      eyedrop.field_70159_w = (double)0.0F;
      eyedrop.field_70181_x = (double)0.0F;
      eyedrop.field_70179_y = (double)0.0F;
      this.field_70170_p.func_72838_d(eyedrop);
   }

   private void poisonCloud(BlockPos place) {
      for(EntityPlayer target : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)5.0F, (double)5.0F, (double)5.0F))) {
         IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 0.9F);
      }

      CustomParticleConfig config1 = new CustomParticleConfig();
      config1.createInstance().setParticle(ParticleInit.POISON_BUBBLE).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(10).setIgnoreRange(true);
      IParticleSpawner.spawnParticle(this.field_70170_p, config1, (double)place.func_177958_n(), (double)place.func_177956_o(), (double)place.func_177952_p());
   }

   protected float func_70185_h() {
      return 0.05F;
   }
}
