package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.coordinates.GalaxyCoordinates;
import xol.lostinfinity.util.damagesource.DeathMessage;

public class BlockMetaMaterializer extends BlockBasic {
   public BlockMetaMaterializer(String name) {
      super(name);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af() && !worldIn.field_72995_K) {
         MetaRecipe rec = this.getRecipe(playerIn.func_184586_b(hand));
         if (rec == null) {
            return true;
         }

         ArrayList<Item> ingots = rec.getIngots();
         ArrayList<Item> organics = rec.getOrganics();
         Item result = rec.getResult();
         if (ingots != null && organics != null && result != null) {
            AxisAlignedBB ingotBox = GalaxyCoordinates.materializerOreAABB();
            AxisAlignedBB organicsBox = GalaxyCoordinates.materializerOrganicsAABB();
            AxisAlignedBB sacrificeBox = GalaxyCoordinates.materializerSacrificeAABB();
            ArrayList<EntityItem> IngotEntities = new ArrayList();
            ArrayList<Item> ingotsFound = new ArrayList();

            for(EntityItem itemEntity : worldIn.func_72872_a(EntityItem.class, ingotBox)) {
               Item testItem = itemEntity.func_92059_d().func_77973_b();

               for(Item ingot : ingots) {
                  if (testItem.equals(ingot)) {
                     ingotsFound.add(testItem);
                     IngotEntities.add(itemEntity);
                  }
               }
            }

            for(Item toRemove : ingotsFound) {
               ingots.remove(toRemove);
            }

            ArrayList<EntityItem> OrganicEntities = new ArrayList();
            ArrayList<Item> organicsFound = new ArrayList();

            for(EntityItem itemEntity : worldIn.func_72872_a(EntityItem.class, organicsBox)) {
               Item testItem = itemEntity.func_92059_d().func_77973_b();

               for(Item organic : organics) {
                  if (testItem.equals(organic)) {
                     organicsFound.add(testItem);
                     OrganicEntities.add(itemEntity);
                  }
               }
            }

            for(Item toRemove : organicsFound) {
               organics.remove(toRemove);
            }

            int count = 0;
            ArrayList<EntityLivingBase> sacrifices = new ArrayList();

            for(EntityLivingBase sacrifice : worldIn.func_72872_a(EntityLivingBase.class, sacrificeBox)) {
               ++count;
               sacrifices.add(sacrifice);
               if (sacrifice instanceof EntityPlayer) {
                  count = 3;
               }
            }

            int minNum = 99;

            for(EntityItem entity : IngotEntities) {
               ItemStack stack = entity.func_92059_d();
               if (stack.func_190916_E() < minNum) {
                  minNum = stack.func_190916_E();
               }
            }

            for(EntityItem entity : OrganicEntities) {
               ItemStack stack = entity.func_92059_d();
               if (stack.func_190916_E() < minNum) {
                  minNum = stack.func_190916_E();
               }
            }

            if (ingots.isEmpty() && organics.isEmpty() && count >= 3) {
               for(EntityItem entity : IngotEntities) {
                  entity.func_92059_d().func_190918_g(minNum);
               }

               for(EntityItem entity : OrganicEntities) {
                  entity.func_92059_d().func_190918_g(minNum);
               }

               for(EntityLivingBase entity : sacrifices) {
                  entity.func_70606_j(0.0F);
                  if (entity instanceof EntityPlayer) {
                     DeathMessage.broadcastDeathMessage(entity.func_184102_h(), TextFmt.Red + entity.func_70005_c_() + " was sacrificed to the Meta Materializer.");
                  }
               }

               for(int i = 0; i < 3; ++i) {
                  EntityItem resultItem = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), new ItemStack(result, minNum));
                  resultItem.field_70159_w = (double)0.0F;
                  resultItem.field_70181_x = (double)0.0F;
                  resultItem.field_70179_y = (double)0.0F;
                  worldIn.func_72838_d(resultItem);
                  worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.MACHINE_CRAFT, SoundCategory.MASTER, 1.0F, 1.0F);
               }
            }
         }
      }

      return true;
   }

   private MetaRecipe getRecipe(ItemStack heldItem) {
      if (heldItem.func_77973_b().equals(ItemInit.clovinitePowerBank)) {
         return new MetaRecipe(ItemInit.velloriumIngot, ItemInit.kylaxiumIngot, ItemInit.xeroviumIngot, ItemInit.organicPlate, ItemInit.corruptedRoot, ItemInit.giantTentacle, ItemInit.kyvoriumIngot);
      } else if (heldItem.func_77973_b().equals(ItemInit.adhesiveFibre)) {
         return new MetaRecipe(ItemInit.olysiumIngot, ItemInit.detheriumIngot, ItemInit.phytrosiumIngot, ItemInit.gloomBulb, ItemInit.pickle, ItemInit.anthocite, ItemInit.biosynthiumIngot);
      } else if (heldItem.func_77973_b().equals(ItemInit.externalCloviniteBattery)) {
         return new MetaRecipe(ItemInit.noxeriumIngot, ItemInit.incadiumIngot, ItemInit.emberiumIngot, ItemInit.ghostlyHusk, ItemInit.flexibleHusk, ItemInit.corruptedRoot, ItemInit.maliciumIngot);
      } else if (heldItem.func_77973_b().equals(ItemInit.ionCell)) {
         return new MetaRecipe(ItemInit.olysiumIngot, ItemInit.xeroviumIngot, ItemInit.detheriumIngot, ItemInit.ghostlyHusk, ItemInit.photochromicHusk, ItemInit.luminescentStingers, ItemInit.etheriumIngot);
      } else {
         return heldItem.func_77973_b().equals(ItemInit.potentPolarcronite) ? new MetaRecipe(ItemInit.phytrosiumIngot, ItemInit.xeroviumIngot, ItemInit.hextoriumIngot, ItemInit.volatileBlood, ItemInit.glowingGlobes, ItemInit.glowingOrgan, ItemInit.polariumIngot) : null;
      }
   }

   public class MetaRecipe {
      private ArrayList<Item> ingots;
      private ArrayList<Item> organics;
      private Item result;

      private MetaRecipe(Item ingot1, Item ingot2, Item ingot3, Item organic1, Item organic2, Item organic3, Item result) {
         this.ingots = null;
         this.organics = null;
         this.result = null;
         this.ingots = new ArrayList();
         this.ingots.add(ingot1);
         this.ingots.add(ingot2);
         this.ingots.add(ingot3);
         this.organics = new ArrayList();
         this.organics.add(organic1);
         this.organics.add(organic2);
         this.organics.add(organic3);
         this.result = result;
      }

      private ArrayList<Item> getIngots() {
         return this.ingots;
      }

      private ArrayList<Item> getOrganics() {
         return this.organics;
      }

      private Item getResult() {
         return this.result;
      }
   }
}
