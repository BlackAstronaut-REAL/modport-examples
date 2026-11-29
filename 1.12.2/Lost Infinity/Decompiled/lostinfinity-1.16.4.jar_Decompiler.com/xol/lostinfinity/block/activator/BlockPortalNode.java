package xol.lostinfinity.block.activator;

import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicBoolState;
import xol.lostinfinity.block.tileentity.TileEntityPortalNexus;
import xol.lostinfinity.block.tileentity.TileEntityPortalNode;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockPortalNode extends BlockBasicBoolState implements ITileEntityProvider {
   public BlockPortalNode(String name) {
      super(name);
   }

   private boolean validInput(Item item) {
      return item.equals(ItemInit.blightedCapacitor);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput(playerIn.func_184586_b(hand).func_77973_b())) {
            if (!worldIn.field_72995_K) {
               if (state.equals(BlockInit.portalNode.func_176203_a(0))) {
                  int radius = 15;
                  TileEntityPortalNode node = (TileEntityPortalNode)worldIn.func_175625_s(pos);
                  if (node != null) {
                     TileEntityPortalNexus nexus = null;
                     BlockPos nexusPos = null;

                     label55:
                     for(int i = -radius; i <= radius; ++i) {
                        for(int k = -radius; k <= radius; ++k) {
                           nexusPos = pos.func_177982_a(i, 0, k);
                           if (worldIn.func_180495_p(nexusPos).func_177230_c().equals(BlockInit.portalNexus)) {
                              nexus = (TileEntityPortalNexus)worldIn.func_175625_s(nexusPos);
                              break label55;
                           }
                        }
                     }

                     if (nexus != null && nexusPos != null) {
                        nexus.addNodePos(pos);
                     }
                  }

                  worldIn.func_175656_a(pos, BlockInit.portalNode.func_176203_a(1));
               }
            } else {
               int radius = 15;
               TileEntityPortalNode node = (TileEntityPortalNode)worldIn.func_175625_s(pos);
               if (node != null) {
                  TileEntityPortalNexus nexus = null;
                  BlockPos nexusPos = null;

                  label73:
                  for(int i = -radius; i <= radius; ++i) {
                     for(int k = -radius; k <= radius; ++k) {
                        nexusPos = pos.func_177982_a(i, 0, k);
                        if (worldIn.func_180495_p(nexusPos).func_177230_c().equals(BlockInit.portalNexus)) {
                           nexus = (TileEntityPortalNexus)worldIn.func_175625_s(nexusPos);
                           break label73;
                        }
                     }
                  }

                  if (nexus != null && nexusPos != null) {
                     node.setNexusPos(nexusPos);
                  }
               }
            }
         }

         playerIn.func_184586_b(hand).func_190918_g(1);
      }

      return true;
   }

   public TileEntity createTileEntity(World world, IBlockState state) {
      return new TileEntityPortalNode();
   }

   public boolean hasTileEntity(IBlockState state) {
      return true;
   }

   public TileEntity func_149915_a(World worldIn, int meta) {
      return null;
   }
}
