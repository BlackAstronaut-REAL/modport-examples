package xol.lostinfinity.mob.entity.misc;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.dimension.data.LightSwitchGameGenerator;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class EntityLightGame extends EntityLiving {
   private boolean lit = false;
   private List<BlockPos> lights = new ArrayList();
   private List<BlockPos> switches = new ArrayList();
   private List<Boolean> switchStates = new ArrayList();
   private LightSwitchGameGenerator game;

   public EntityLightGame(World worldIn) {
      super(worldIn);
   }

   public EntityLightGame(World worldIn, List<BlockPos> lights, List<BlockPos> switches) {
      super(worldIn);
      this.lights = lights;
      this.switches = switches;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.game == null) {
            int numSwitches = this.switches.size();
            int numLights = this.lights.size();
            if (numSwitches == 0 || numLights == 0) {
               this.func_70106_y();
               return;
            }

            this.game = new LightSwitchGameGenerator(numSwitches, numLights);

            for(int j = 0; j < numSwitches; ++j) {
               boolean switched = this.game.getSwitch(j).isSwitched();
               if (switched) {
                  this.field_70170_p.func_175656_a((BlockPos)this.switches.get(j), BlockInit.lightSwitchOn.func_176223_P());
                  this.switchStates.add(true);
               } else {
                  this.field_70170_p.func_175656_a((BlockPos)this.switches.get(j), BlockInit.lightSwitchOff.func_176223_P());
                  this.switchStates.add(false);
               }
            }

            for(int j = 0; j < numLights; ++j) {
               boolean lightLit = this.game.getLight(j).isLit();
               if (lightLit) {
                  this.field_70170_p.func_175656_a((BlockPos)this.lights.get(j), BlockInit.switchableLightOn.func_176223_P());
               } else {
                  this.field_70170_p.func_175656_a((BlockPos)this.lights.get(j), BlockInit.switchableLightOff.func_176223_P());
               }
            }
         } else {
            int numSwitches = this.switches.size();
            int numLights = this.lights.size();
            if (numSwitches == 0 || numLights == 0) {
               this.func_70106_y();
               return;
            }

            for(int j = 0; j < numSwitches; ++j) {
               boolean switched = (Boolean)this.switchStates.get(j);
               boolean toggled = false;
               if (switched) {
                  if (this.field_70170_p.func_180495_p((BlockPos)this.switches.get(j)) == BlockInit.lightSwitchOff.func_176223_P()) {
                     this.switchStates.set(j, false);
                     toggled = true;
                  }
               } else if (this.field_70170_p.func_180495_p((BlockPos)this.switches.get(j)) == BlockInit.lightSwitchOn.func_176223_P()) {
                  this.switchStates.set(j, true);
                  toggled = true;
               }

               if (toggled) {
                  boolean[] lightsToToggle = this.game.getSwitch(j).getLights();
                  this.toggle(lightsToToggle);
               }
            }
         }
      }

   }

   public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
      ItemStack held = player.func_184586_b(hand);
      if (held.func_77973_b() == ItemInit.digitalPanel) {
         if (this.win()) {
            if (!this.field_70170_p.field_72995_K) {
               player.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + "Light Watcher: I have left you a reward!"));
               this.func_145779_a(ItemInit.holoscreen, 1);
               this.func_70106_y();
            }

            held.func_190918_g(1);
         } else if (!this.field_70170_p.field_72995_K) {
            player.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Red) + "Light Watcher: The lights are not yet lit. Try again."));
         }
      }

      return true;
   }

   private boolean win() {
      boolean won = true;

      for(int i = 0; i < this.lights.size(); ++i) {
         IBlockState lightState = this.field_70170_p.func_180495_p((BlockPos)this.lights.get(i));
         if (lightState != BlockInit.switchableLightOn.func_176223_P()) {
            won = false;
         }
      }

      return won;
   }

   private void toggle(boolean[] lightsToToggle) {
      for(int i = 0; i < lightsToToggle.length; ++i) {
         BlockPos lightPos = (BlockPos)this.lights.get(i);
         IBlockState lightState = this.field_70170_p.func_180495_p(lightPos);
         if (lightsToToggle[i]) {
            if (lightState == BlockInit.switchableLightOff.func_176223_P()) {
               this.field_70170_p.func_175656_a(lightPos, BlockInit.switchableLightOn.func_176223_P());
            } else {
               this.field_70170_p.func_175656_a(lightPos, BlockInit.switchableLightOff.func_176223_P());
            }
         }
      }

   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187910_gj;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187912_gl;
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187911_gk;
   }
}
