package xol.lostinfinity.mob.entity.sea;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityOctobrella extends EntitySeaCreature {
   public EntityOctobrella(World worldIn) {
      super(worldIn);
      this.rawFlySpeed = 0.8F;
      this.func_70105_a(2.5F, 2.5F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealTrueDamage(this, this.func_70638_az(), this.func_70638_az().func_110138_aP() * 0.25F, Arrays.asList("Aquatic"));
         return true;
      } else {
         return false;
      }
   }

   protected boolean func_184645_a(EntityPlayer player, EnumHand hand) {
      ItemStack stack = player.func_184586_b(hand);
      if (stack.func_77973_b() == ItemInit.deviantEgg) {
         if (!this.field_70170_p.field_72995_K) {
            boolean found = false;

            for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
               ItemStack playerStack = player.field_71071_by.func_70301_a(i);
               if (playerStack.func_77973_b() == ItemInit.pearlTwilight) {
                  found = true;
                  break;
               }
            }

            if (found) {
               player.func_145747_a(new TextComponentString(TextFmt.Red + "A strange magical property in the pearl prevents you from collecting another."));
            } else {
               player.func_191521_c(new ItemStack(ItemInit.pearlTwilight));
            }
         }

         stack.func_190918_g(1);
      }

      return true;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.OCTOBRELLA_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.OCTOBRELLA_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.OCTOBRELLA_AMBIENT;
   }
}
