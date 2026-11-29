package xol.lostinfinity.gui.containers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import xol.lostinfinity.init.ItemInit;

public class ContainerDeconstructor extends Container {
   private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
   private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
   private final InventoryPlayer invPlayer;
   private final Slot inputSlot;
   private final Slot outputSlot0;
   private final Slot outputSlot1;
   private final Slot outputSlot2;
   private final Slot outputSlot3;
   private InventoryBasic inventory = new InventoryBasic("Deconstructor", false, 5);
   private HashMap<Item, DeconstructorResult> deconstructorResults = new HashMap();

   public ContainerDeconstructor(InventoryPlayer invPlayer) {
      this.invPlayer = invPlayer;
      this.inputSlot = new Slot(this.inventory, 0, 80, 35);
      this.outputSlot0 = new Slot(this.inventory, 1, 152, 7);
      this.outputSlot1 = new Slot(this.inventory, 2, 152, 26);
      this.outputSlot2 = new Slot(this.inventory, 3, 152, 45);
      this.outputSlot3 = new Slot(this.inventory, 4, 152, 64);
      this.func_75146_a(this.inputSlot);
      this.func_75146_a(this.outputSlot0);
      this.func_75146_a(this.outputSlot1);
      this.func_75146_a(this.outputSlot2);
      this.func_75146_a(this.outputSlot3);
      this.initRecipes();

      for(int playerSlotIndexY = 0; playerSlotIndexY < 3; ++playerSlotIndexY) {
         for(int playerSlotIndexX = 0; playerSlotIndexX < 9; ++playerSlotIndexX) {
            this.func_75146_a(new Slot(this.invPlayer, playerSlotIndexX + playerSlotIndexY * 9 + 9, 8 + playerSlotIndexX * 18, 84 + playerSlotIndexY * 18));
         }
      }

      for(int hotbarSlotIndex = 0; hotbarSlotIndex < 9; ++hotbarSlotIndex) {
         this.func_75146_a(new Slot(this.invPlayer, hotbarSlotIndex, 8 + hotbarSlotIndex * 18, 142));
      }

   }

   public ItemStack func_184996_a(int slotId, int dragType, ClickType clickTypeIn, EntityPlayer player) {
      ItemStack heldStack = player.field_71071_by.func_70445_o();
      ItemStack inputStack = this.inputSlot.func_75211_c();
      ItemStack outputStack0 = this.outputSlot0.func_75211_c();
      ItemStack outputStack1 = this.outputSlot1.func_75211_c();
      ItemStack outputStack2 = this.outputSlot2.func_75211_c();
      ItemStack outputStack3 = this.outputSlot3.func_75211_c();
      if (slotId == 0) {
         if (heldStack.func_190926_b()) {
            this.outputSlot0.func_75215_d(ItemStack.field_190927_a);
            this.outputSlot1.func_75215_d(ItemStack.field_190927_a);
            this.outputSlot2.func_75215_d(ItemStack.field_190927_a);
            this.outputSlot3.func_75215_d(ItemStack.field_190927_a);
            return super.func_184996_a(slotId, dragType, clickTypeIn, player);
         } else if (!heldStack.func_190926_b() && inputStack.func_190926_b() && outputStack0.func_190926_b() && outputStack1.func_190926_b() && outputStack2.func_190926_b() && outputStack3.func_190926_b()) {
            if (!this.deconstructorResults.containsKey(heldStack.func_77973_b())) {
               return ItemStack.field_190927_a;
            } else {
               DeconstructorResult result = (DeconstructorResult)this.deconstructorResults.get(heldStack.func_77973_b());

               for(int i = 0; i < result.getResults().size(); ++i) {
                  if (i == 0) {
                     this.outputSlot0.func_75215_d(new ItemStack((Item)result.getResults().get(i)));
                  } else if (i == 1) {
                     this.outputSlot1.func_75215_d(new ItemStack((Item)result.getResults().get(i)));
                  } else if (i == 2) {
                     this.outputSlot2.func_75215_d(new ItemStack((Item)result.getResults().get(i)));
                  } else if (i == 3) {
                     this.outputSlot3.func_75215_d(new ItemStack((Item)result.getResults().get(i)));
                  }
               }

               return super.func_184996_a(slotId, dragType, clickTypeIn, player);
            }
         } else {
            return ItemStack.field_190927_a;
         }
      } else if (slotId > 0 && slotId <= 4) {
         if (heldStack.func_190926_b()) {
            this.inputSlot.func_75215_d(ItemStack.field_190927_a);
            return super.func_184996_a(slotId, dragType, clickTypeIn, player);
         } else {
            return ItemStack.field_190927_a;
         }
      } else {
         return super.func_184996_a(slotId, dragType, clickTypeIn, player);
      }
   }

   public ItemStack func_82846_b(EntityPlayer playerIn, int index) {
      return ItemStack.field_190927_a;
   }

   private void initRecipes() {
      this.deconstructorResults.put(ItemInit.drinkOfDuality, new DeconstructorResult(new Item[]{ItemInit.dualityStone}));
      this.deconstructorResults.put(ItemInit.bladesOfDuality, new DeconstructorResult(new Item[]{ItemInit.dualityStone}));
      this.deconstructorResults.put(ItemInit.theSkyverge, new DeconstructorResult(new Item[]{ItemInit.aspirationStone}));
      this.deconstructorResults.put(ItemInit.mirrorShield, new DeconstructorResult(new Item[]{ItemInit.misdirectionStone}));
      this.deconstructorResults.put(ItemInit.lifeVessel, new DeconstructorResult(new Item[]{ItemInit.misdirectionStone}));
      this.deconstructorResults.put(ItemInit.axiomCelestarium, new DeconstructorResult(new Item[]{ItemInit.vengeanceStone}));
      this.deconstructorResults.put(ItemInit.bladeOfTheDead, new DeconstructorResult(new Item[]{ItemInit.dreadStone}));
      this.deconstructorResults.put(ItemInit.portableBeacon, new DeconstructorResult(new Item[]{ItemInit.impositionStone}));
      this.deconstructorResults.put(ItemInit.ironheartElixir, new DeconstructorResult(new Item[]{ItemInit.impositionStone}));
      this.deconstructorResults.put(ItemInit.headCollector, new DeconstructorResult(new Item[]{ItemInit.retrospectionStone}));
      this.deconstructorResults.put(ItemInit.plasmaMaterializer, new DeconstructorResult(new Item[]{ItemInit.anxietyStone}));
      this.deconstructorResults.put(ItemInit.cometShower, new DeconstructorResult(new Item[]{ItemInit.anxietyStone}));
      this.deconstructorResults.put(ItemInit.relicOfTheMirage, new DeconstructorResult(new Item[]{ItemInit.perceptionStone}));
      this.deconstructorResults.put(ItemInit.rayOfSelection, new DeconstructorResult(new Item[]{ItemInit.perceptionStone}));
      this.deconstructorResults.put(ItemInit.primeElementiumBow, new DeconstructorResult(new Item[]{ItemInit.perceptionStone}));
      this.deconstructorResults.put(ItemInit.superShocker, new DeconstructorResult(new Item[]{ItemInit.gemAnticipation, ItemInit.anxietyStone}));
      this.deconstructorResults.put(ItemInit.theStarSoldier, new DeconstructorResult(new Item[]{ItemInit.gemAnticipation, ItemInit.anxietyStone}));
      this.deconstructorResults.put(ItemInit.mirrorOfConsumption, new DeconstructorResult(new Item[]{ItemInit.gemResolve}));
      this.deconstructorResults.put(ItemInit.flaskOfTheCorrupted, new DeconstructorResult(new Item[]{ItemInit.gemResolve}));
      this.deconstructorResults.put(ItemInit.arcOfTheForbidden, new DeconstructorResult(new Item[]{ItemInit.gemResolve, ItemInit.vengeanceStone, ItemInit.dualityStone, ItemInit.misdirectionStone}));
      this.deconstructorResults.put(ItemInit.riftMaker, new DeconstructorResult(new Item[]{ItemInit.gemCruelty}));
      this.deconstructorResults.put(ItemInit.rampageInjection, new DeconstructorResult(new Item[]{ItemInit.ambitionStone}));
      this.deconstructorResults.put(ItemInit.gigacron, new DeconstructorResult(new Item[]{ItemInit.ambitionStone}));
      this.deconstructorResults.put(ItemInit.furyOfTheFeared, new DeconstructorResult(new Item[]{ItemInit.ambitionStone}));
      this.deconstructorResults.put(ItemInit.lifeReconfigurator, new DeconstructorResult(new Item[]{ItemInit.ingenuityStone}));
      this.deconstructorResults.put(ItemInit.hexbreaker, new DeconstructorResult(new Item[]{ItemInit.ingenuityStone}));
      this.deconstructorResults.put(ItemInit.fluxLantern, new DeconstructorResult(new Item[]{ItemInit.ingenuityStone}));
      this.deconstructorResults.put(ItemInit.droidConstructor, new DeconstructorResult(new Item[]{ItemInit.corruptionStone}));
      this.deconstructorResults.put(ItemInit.auraOfAllegiance, new DeconstructorResult(new Item[]{ItemInit.ambitionStone, ItemInit.gemResolve, ItemInit.dreadStone, ItemInit.ingenuityStone}));
      this.deconstructorResults.put(ItemInit.duskOfEternity, new DeconstructorResult(new Item[]{ItemInit.ingenuityCube}));
      this.deconstructorResults.put(ItemInit.dualityStone, new DeconstructorResult(new Item[]{ItemInit.dualityCube}));
      this.deconstructorResults.put(ItemInit.aspirationStone, new DeconstructorResult(new Item[]{ItemInit.aspirationCube}));
      this.deconstructorResults.put(ItemInit.misdirectionStone, new DeconstructorResult(new Item[]{ItemInit.misdirectionCube}));
      this.deconstructorResults.put(ItemInit.vengeanceStone, new DeconstructorResult(new Item[]{ItemInit.vengeanceCube}));
      this.deconstructorResults.put(ItemInit.dreadStone, new DeconstructorResult(new Item[]{ItemInit.dreadCube}));
      this.deconstructorResults.put(ItemInit.impositionStone, new DeconstructorResult(new Item[]{ItemInit.impositionCube}));
      this.deconstructorResults.put(ItemInit.retrospectionStone, new DeconstructorResult(new Item[]{ItemInit.retrospectionCube}));
      this.deconstructorResults.put(ItemInit.anxietyStone, new DeconstructorResult(new Item[]{ItemInit.anxietyCube}));
      this.deconstructorResults.put(ItemInit.perceptionStone, new DeconstructorResult(new Item[]{ItemInit.perceptionCube}));
      this.deconstructorResults.put(ItemInit.gemAnticipation, new DeconstructorResult(new Item[]{ItemInit.anticipationCube}));
      this.deconstructorResults.put(ItemInit.gemResolve, new DeconstructorResult(new Item[]{ItemInit.resolveCube}));
      this.deconstructorResults.put(ItemInit.gemCruelty, new DeconstructorResult(new Item[]{ItemInit.crueltyCube}));
      this.deconstructorResults.put(ItemInit.ambitionStone, new DeconstructorResult(new Item[]{ItemInit.ambitionCube}));
      this.deconstructorResults.put(ItemInit.ingenuityStone, new DeconstructorResult(new Item[]{ItemInit.ingenuityCube}));
      this.deconstructorResults.put(ItemInit.corruptionStone, new DeconstructorResult(new Item[]{ItemInit.corruptionCube}));
   }

   public boolean func_75145_c(EntityPlayer playerIn) {
      return true;
   }

   public void func_75134_a(EntityPlayer playerIn) {
      if (this.inputSlot.func_75216_d()) {
         this.outputSlot0.func_75215_d(ItemStack.field_190927_a);
         this.outputSlot1.func_75215_d(ItemStack.field_190927_a);
         this.outputSlot2.func_75215_d(ItemStack.field_190927_a);
         this.outputSlot3.func_75215_d(ItemStack.field_190927_a);
      }

      this.func_193327_a(playerIn, playerIn.field_70170_p, this.inventory);
   }

   private class DeconstructorResult {
      private final List<Item> results = new ArrayList();

      public DeconstructorResult(Item... results) {
         for(Item result : results) {
            this.results.add(result);
         }

      }

      public List<Item> getResults() {
         return this.results;
      }
   }
}
