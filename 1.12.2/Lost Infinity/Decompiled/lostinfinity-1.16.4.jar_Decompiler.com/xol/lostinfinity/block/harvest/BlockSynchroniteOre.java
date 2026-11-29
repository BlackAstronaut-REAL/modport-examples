package xol.lostinfinity.block.harvest;

import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.block.misc.BlockSynchroniteSignal;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.coordinates.GalaxyCoordinates;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class BlockSynchroniteOre extends BlockBasic implements ISpecialHarvest {
   public static final PropertyInteger AMOUNT = PropertyInteger.func_177719_a("amount", 0, 4);

   public BlockSynchroniteOre(String name) {
      super(name);
      this.func_149675_a(true);
      this.func_149711_c(2.0F);
   }

   public IBlockState func_180642_a(World worldIn, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
      return this.func_176223_P().func_177226_a(AMOUNT, 0);
   }

   public IBlockState func_176203_a(int meta) {
      return this.func_176223_P().func_177226_a(AMOUNT, meta);
   }

   public int func_176201_c(IBlockState state) {
      return (Integer)state.func_177229_b(AMOUNT);
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{AMOUNT});
   }

   public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
      if (!world.field_72995_K) {
         int range = 3;

         for(BlockPos nearpos : BlockPos.func_177980_a(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
            if (world.func_180495_p(nearpos).func_177230_c() instanceof BlockSynchroniteOre) {
               int newMeta = 1 + rand.nextInt(4);
               world.func_175656_a(nearpos, this.func_176203_a(newMeta));
            }
         }
      }

   }

   public Item getHarvestResult(World world, BlockPos pos) {
      switch (this.func_176201_c(world.func_180495_p(pos))) {
         case 1:
            return ItemInit.synchroniteTypeA;
         case 2:
            return ItemInit.synchroniteTypeB;
         case 3:
            return ItemInit.synchroniteTypeC;
         case 4:
            return ItemInit.synchroniteTypeD;
         default:
            return ItemInit.synchroniteTypeA;
      }
   }

   public Item getToolNeeded() {
      return ItemInit.crystalPickaxe;
   }

   public void worldHarvestEffect(World world, BlockPos pos, EntityPlayer harvester) {
      if (!world.field_72995_K) {
         world.func_175656_a(pos, this.func_176203_a(0));
      }

   }

   public boolean isHarvestable(World world, BlockPos pos, EntityPlayer harvester) {
      int meta = this.func_176201_c(world.func_180495_p(pos));
      IBlockState state = world.func_180495_p(GalaxyCoordinates.SynchroniteSignal());
      BlockSynchroniteSignal signal = (BlockSynchroniteSignal)state.func_177230_c();
      int requiredMeta = 1 + signal.func_176201_c(state);
      return meta != 0 && meta == requiredMeta;
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
      if (!world.field_72995_K) {
         IBlockState state = world.func_180495_p(pos);
         if (this.func_176201_c(state) != 0) {
            world.func_72876_a((Entity)null, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 3.0F, false);

            for(EntityPlayer target : world.func_72872_a(EntityPlayer.class, (new AxisAlignedBB(pos)).func_186662_g((double)5.0F))) {
               harvester.func_70606_j(harvester.func_110143_aJ() - harvester.func_110138_aP() * 2.0F);
               target.func_145747_a(new TextComponentString(TextFmt.Red + "A massive reaction occured from mining an asynchronous ore!"));
            }

            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.ION_BLAST).setSpread((double)6.0F, (double)4.0F, (double)6.0F).setCount(5).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(world, config1, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
            CustomParticleConfig config2 = new CustomParticleConfig();
            config2.createInstance().setParticle(ParticleInit.NUCLEAR_BLAST).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(5).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(world, config2, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         }
      }

   }
}
