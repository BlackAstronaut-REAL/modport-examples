package xol.lostinfinity.block.tileentity;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.block.misc.BlockCthulhuSpawner;
import xol.lostinfinity.init.ItemInit;

public class TileEntityCthulhuSpawner extends TileEntity implements ITickable, IInventory {
   public boolean spawned = false;
   private NonNullList<ItemStack> inventory;
   private EnumFacing facing;
   private int burnTime;
   private int currentBurnTime;

   public TileEntityCthulhuSpawner() {
      this.inventory = NonNullList.func_191197_a(1, ItemStack.field_190927_a);
   }

   public void func_73660_a() {
      boolean burning = this.isBurning();
      boolean sync = false;
      if (this.isBurning()) {
         --this.burnTime;
      }

      if (!this.field_145850_b.field_72995_K) {
         if (this.canSpawn() && this.facing == EnumFacing.NORTH) {
            this.spawned = BlockCthulhuSpawner.spawnCthulhu(this.field_145850_b, this.field_174879_c);
         }

         ItemStack fuel = (ItemStack)this.inventory.get(0);
         if ((this.isBurning() || !fuel.func_190926_b()) && !this.isBurning() && this.spawned) {
            this.burnTime = getItemBurnTime(fuel);
            this.currentBurnTime = this.burnTime;
            if (this.isBurning()) {
               sync = true;
               if (!fuel.func_190926_b()) {
                  Item item = fuel.func_77973_b();
                  fuel.func_190918_g(1);
                  if (fuel.func_190926_b()) {
                     ItemStack itemContainer = item.getContainerItem(fuel);
                     this.inventory.set(0, itemContainer);
                  }
               }
            }
         }

         if (burning != this.isBurning()) {
            sync = true;
            if (this.spawned && !this.isBurning()) {
               this.spawned = false;
            }
         }
      }

      if (sync) {
         this.func_70296_d();
         this.doBlockUpdate();
      }

   }

   public boolean isBurning() {
      return this.burnTime > 0;
   }

   public boolean canSpawn() {
      return !this.spawned && this.func_70301_a(0).func_190916_E() >= 2;
   }

   private static int getItemBurnTime(ItemStack fuel) {
      if (fuel.func_190926_b()) {
         return 0;
      } else {
         return fuel.func_77973_b() == ItemInit.eternoCell ? 300 : 0;
      }
   }

   public static boolean isItemFuel(ItemStack fuel) {
      return getItemBurnTime(fuel) > 0;
   }

   public int func_70302_i_() {
      return this.inventory.size();
   }

   public boolean func_191420_l() {
      return false;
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
         this.func_70296_d();
      }

   }

   public int func_70297_j_() {
      return 64;
   }

   public boolean func_70300_a(EntityPlayer player) {
      return this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e((double)this.field_174879_c.func_177958_n() + (double)0.5F, (double)this.field_174879_c.func_177956_o() + (double)0.5F, (double)this.field_174879_c.func_177952_p() + (double)0.5F) <= (double)64.0F;
   }

   public void func_174889_b(EntityPlayer player) {
   }

   public void func_174886_c(EntityPlayer player) {
   }

   public boolean func_94041_b(int index, ItemStack stack) {
      return index == 0 ? isItemFuel(stack) : false;
   }

   public int func_174887_a_(int id) {
      switch (id) {
         case 0:
            return this.burnTime;
         case 1:
            return this.currentBurnTime;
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
      }

   }

   public int func_174890_g() {
      return 2;
   }

   public void func_174888_l() {
      this.inventory.clear();
   }

   public String func_70005_c_() {
      return "tile.cthulhu_spawner";
   }

   public boolean func_145818_k_() {
      return false;
   }

   public EnumFacing getFacing() {
      return BlockCthulhuSpawner.getFacing(this.field_145850_b, this.field_174879_c);
   }

   @SideOnly(Side.CLIENT)
   public AxisAlignedBB getRenderBoundingBox() {
      return INFINITE_EXTENT_AABB;
   }

   public void onLoad() {
      this.facing = this.getFacing();
   }

   public NBTTagCompound func_189515_b(NBTTagCompound compound) {
      super.func_189515_b(compound);
      compound.func_74768_a("BurnTime", (short)this.burnTime);
      compound.func_74757_a("Spawned", this.spawned);
      ItemStackHelper.func_191282_a(compound, this.inventory);
      return compound;
   }

   public void func_145839_a(NBTTagCompound compound) {
      super.func_145839_a(compound);
      this.inventory = NonNullList.func_191197_a(this.func_70302_i_(), ItemStack.field_190927_a);
      ItemStackHelper.func_191283_b(compound, this.inventory);
      this.burnTime = compound.func_74762_e("BurnTime");
      this.currentBurnTime = getItemBurnTime((ItemStack)this.inventory.get(0));
      this.spawned = compound.func_74767_n("Spawned");
   }

   public NBTTagCompound func_189517_E_() {
      return this.func_189515_b(new NBTTagCompound());
   }

   @Nullable
   public SPacketUpdateTileEntity func_189518_D_() {
      return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
   }

   public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
      this.func_145839_a(pkt.func_148857_g());
   }

   public void doBlockUpdate() {
      IBlockState blockState = this.field_145850_b.func_180495_p(this.func_174877_v());
      this.field_145850_b.func_184138_a(this.func_174877_v(), blockState, blockState, 3);
   }
}
