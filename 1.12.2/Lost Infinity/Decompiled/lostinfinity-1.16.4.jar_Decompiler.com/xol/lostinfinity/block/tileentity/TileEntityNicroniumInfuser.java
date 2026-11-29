package xol.lostinfinity.block.tileentity;

import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.block.crafting.BlockNicroniumInfuser;
import xol.lostinfinity.gui.GuiHandler;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.recipes.NicroniumInfuserRecipes;

public class TileEntityNicroniumInfuser extends TileEntity implements IInventory, ITickable {
   private NonNullList<ItemStack> inventory;
   private int burnTime;
   private int currentBurnTime;
   private int cookTime;
   private int totalCookTime;
   private UUID placer;

   public TileEntityNicroniumInfuser() {
      this.inventory = NonNullList.func_191197_a(3, ItemStack.field_190927_a);
      this.placer = null;
   }

   public String func_70005_c_() {
      return "tile.nicronium_infuser";
   }

   public boolean func_145818_k_() {
      return false;
   }

   public void func_73660_a() {
      boolean burning = this.isBurning();
      boolean sync = false;
      if (this.isBurning()) {
         --this.burnTime;
         if (!this.field_145850_b.field_72995_K && this.burnTime % 40 == 0) {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), SoundInit.INFUSER, SoundCategory.BLOCKS, 1.5F, 0.5F + this.field_145850_b.field_73012_v.nextFloat());
         }
      }

      if (!this.field_145850_b.field_72995_K) {
         ItemStack input = (ItemStack)this.inventory.get(0);
         ItemStack fuel = (ItemStack)this.inventory.get(1);
         if (this.isBurning() || !fuel.func_190926_b() && !input.func_190926_b()) {
            if (!this.isBurning() && this.canSmelt()) {
               this.burnTime = getItemBurnTime(fuel);
               this.currentBurnTime = this.burnTime;
               if (this.isBurning()) {
                  sync = true;
                  if (!fuel.func_190926_b()) {
                     Item item = fuel.func_77973_b();
                     fuel.func_190918_g(1);
                     if (fuel.func_190926_b()) {
                        ItemStack itemContainer = item.getContainerItem(fuel);
                        this.inventory.set(1, itemContainer);
                     }
                  }
               }
            }

            if (this.isBurning() && this.canSmelt()) {
               ++this.cookTime;
               BlockPos pos = this.func_174877_v();
               if (this.placer != null) {
                  for(EntityPlayerMP playerMP : this.field_145850_b.func_73046_m().func_184103_al().func_181057_v()) {
                     if (playerMP.field_70170_p.equals(this.field_145850_b) && !playerMP.func_110124_au().equals(this.placer) && playerMP.func_70011_f((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) < (double)500.0F) {
                        playerMP.func_70690_d(new PotionEffect(PotionInit.INTANGIBLE, 200, 0));
                     }
                  }
               }

               if (this.cookTime >= this.totalCookTime) {
                  this.cookTime = 0;
                  this.totalCookTime = this.getCookTime((ItemStack)this.inventory.get(0));
                  this.smeltItem();
                  sync = true;
               }
            } else {
               this.cookTime = 0;
            }
         } else if (!this.isBurning() && this.cookTime > 0) {
            this.cookTime = MathHelper.func_76125_a(this.cookTime - 2, 0, this.totalCookTime);
         }

         if (burning != this.isBurning()) {
            sync = true;
            BlockNicroniumInfuser.setState(this.isBurning(), this.field_145850_b, this.field_174879_c);
         }
      }

      if (sync) {
         this.func_70296_d();
      }

   }

   public int func_70302_i_() {
      return this.inventory.size();
   }

   public boolean func_191420_l() {
      for(ItemStack stack : this.inventory) {
         if (!stack.func_190926_b()) {
            return false;
         }
      }

      return true;
   }

   public ItemStack func_70301_a(int index) {
      return (ItemStack)this.inventory.get(index);
   }

   public ItemStack func_70298_a(int index, int count) {
      return ItemStackHelper.func_188382_a(this.inventory, index, count);
   }

   public ItemStack func_70304_b(int index) {
      return ItemStackHelper.func_188383_a(this.inventory, index);
   }

   public void func_70299_a(int index, ItemStack stack) {
      ItemStack itemstack = (ItemStack)this.inventory.get(index);
      this.inventory.set(index, stack);
      int limit = this.func_70297_j_();
      if (stack.func_190916_E() > limit) {
         stack.func_190920_e(limit);
      }

      boolean same = stack.func_190926_b() || !stack.func_77969_a(itemstack) || !ItemStack.func_77970_a(stack, itemstack);
      if (index == 0 && same) {
         this.totalCookTime = this.getCookTime(stack);
         this.cookTime = 0;
         this.func_70296_d();
      }

   }

   private boolean canSmelt() {
      ItemStack input = (ItemStack)this.inventory.get(0);
      ItemStack fuel = (ItemStack)this.inventory.get(1);
      if (!input.func_190926_b() && !fuel.func_190926_b()) {
         ItemStack result = NicroniumInfuserRecipes.getResult(input);
         if (result != null && !result.func_190926_b()) {
            ItemStack output = (ItemStack)this.inventory.get(2);
            if (output.func_190926_b()) {
               return true;
            } else if (!output.func_77969_a(result)) {
               return false;
            } else {
               int count = output.func_190916_E() + result.func_190916_E();
               return count <= this.func_70297_j_() && count <= output.func_77976_d();
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void smeltItem() {
      if (this.canSmelt()) {
         ItemStack input = (ItemStack)this.inventory.get(0);
         ItemStack fuel = (ItemStack)this.inventory.get(1);
         ItemStack result = NicroniumInfuserRecipes.getResult(input);
         ItemStack output = (ItemStack)this.inventory.get(2);
         if (output.func_190926_b()) {
            this.inventory.set(2, result.func_77946_l());
         } else if (output.func_77973_b() == result.func_77973_b()) {
            output.func_190917_f(result.func_190916_E());
         }

         input.func_190918_g(1);
      }

   }

   private int getCookTime(ItemStack stack) {
      return 1500;
   }

   public NBTTagCompound func_189515_b(NBTTagCompound compound) {
      super.func_189515_b(compound);
      compound.func_74768_a("BurnTime", (short)this.burnTime);
      compound.func_74768_a("CookTime", (short)this.cookTime);
      compound.func_74768_a("TotalCookTime", (short)this.totalCookTime);
      if (this.placer != null) {
         compound.func_186854_a("Placer", this.placer);
      }

      ItemStackHelper.func_191282_a(compound, this.inventory);
      return compound;
   }

   public void func_145839_a(NBTTagCompound compound) {
      super.func_145839_a(compound);
      this.inventory = NonNullList.func_191197_a(this.func_70302_i_(), ItemStack.field_190927_a);
      ItemStackHelper.func_191283_b(compound, this.inventory);
      this.burnTime = compound.func_74762_e("BurnTime");
      this.cookTime = compound.func_74762_e("CookTime");
      this.totalCookTime = compound.func_74762_e("TotalCookTime");
      this.placer = compound.func_186857_a("Placer");
      this.currentBurnTime = getItemBurnTime((ItemStack)this.inventory.get(1));
   }

   public boolean isBurning() {
      return this.burnTime > 0;
   }

   @SideOnly(Side.CLIENT)
   public static boolean isBurning(IInventory inventory) {
      return inventory.func_174887_a_(0) > 0;
   }

   private static int getItemBurnTime(ItemStack fuel) {
      if (fuel.func_190926_b()) {
         return 0;
      } else {
         return fuel.func_77973_b() == ItemInit.powerfulPolarcronite ? 1000 : 0;
      }
   }

   public static boolean isItemFuel(ItemStack fuel) {
      return getItemBurnTime(fuel) > 0;
   }

   public int func_70297_j_() {
      return 64;
   }

   public boolean func_70300_a(EntityPlayer player) {
      if (this.field_145850_b.func_175625_s(this.field_174879_c) != this) {
         return false;
      } else {
         return player.func_70092_e((double)this.field_174879_c.func_177958_n() + (double)0.5F, (double)this.field_174879_c.func_177956_o() + (double)0.5F, (double)this.field_174879_c.func_177952_p() + (double)0.5F) <= (double)64.0F;
      }
   }

   public void func_174889_b(EntityPlayer player) {
   }

   public void func_174886_c(EntityPlayer player) {
   }

   public boolean func_94041_b(int index, ItemStack stack) {
      if (index >= 2) {
         return false;
      } else {
         return index == 2 ? isItemFuel(stack) : true;
      }
   }

   public int getGuiID() {
      return GuiHandler.RegisteredGuis.NICRONIUM_INFUSER.getId();
   }

   public int func_174887_a_(int id) {
      switch (id) {
         case 0:
            return this.burnTime;
         case 1:
            return this.currentBurnTime;
         case 2:
            return this.cookTime;
         case 3:
            return this.totalCookTime;
         default:
            return 0;
      }
   }

   public void func_174885_b(int id, int value) {
      switch (id) {
         case 0:
            this.burnTime = value;
            break;
         case 1:
            this.currentBurnTime = value;
            break;
         case 2:
            this.cookTime = value;
            break;
         case 3:
            this.totalCookTime = value;
      }

   }

   public int func_174890_g() {
      return 4;
   }

   public void func_174888_l() {
      this.inventory.clear();
   }

   public void setPlacer(EntityPlayer placer) {
      this.placer = placer.func_110124_au();
   }
}
