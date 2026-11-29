package xol.lostinfinity.block.activator;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.DimensionType;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.dimension.util.DimensionActivator;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.item.basics.ItemArenaToken;
import xol.lostinfinity.mob.entity.boss.EntityAlestria;
import xol.lostinfinity.mob.entity.boss.EntityArash;
import xol.lostinfinity.mob.entity.boss.EntityAtlasSpire;
import xol.lostinfinity.mob.entity.boss.EntityBarul;
import xol.lostinfinity.mob.entity.boss.EntityCryonus;
import xol.lostinfinity.mob.entity.boss.EntityDarrio;
import xol.lostinfinity.mob.entity.boss.EntityNuxuro;
import xol.lostinfinity.mob.entity.boss.EntityOzor;
import xol.lostinfinity.mob.entity.boss.EntityRikarus;
import xol.lostinfinity.mob.entity.boss.EntityThundyron;
import xol.lostinfinity.mob.entity.boss.EntityUrogo;
import xol.lostinfinity.mob.entity.boss.EntityVelo;
import xol.lostinfinity.mob.entity.boss.EntityVycellia;

public class BlockArenaBoss extends BlockBasic {
   public BlockArenaBoss(String name) {
      super(name, Material.field_151576_e);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (pos.func_177958_n() < 350) {
            if (pos.func_177952_p() > 0) {
               DimensionActivator.transferEntityWithCoords(playerIn, DimensionType.OVERWORLD, (double)0.0F, (double)0.0F, (double)0.0F);
            } else {
               ItemStack heldstack = playerIn.func_184586_b(hand);
               if (heldstack.func_77973_b() instanceof ItemArenaToken) {
                  AxisAlignedBB aabb = this.getArenaAABB();
                  boolean found_pl = false;

                  for(EntityPlayer playerCheck : worldIn.func_72872_a(EntityPlayer.class, aabb)) {
                     found_pl = true;
                  }

                  if (!found_pl) {
                     if (!worldIn.field_72995_K) {
                        playerIn.func_70634_a((double)25.5F, 61.2, (double)-73.0F);
                     }

                     worldIn.func_184148_a(playerIn, (double)25.5F, 61.2, (double)-73.0F, SoundInit.ARENA_CHALLENGE, SoundCategory.MASTER, 2.0F, 1.0F);
                     this.spawnMyBoss(heldstack.func_77973_b(), worldIn, playerIn);
                     heldstack.func_190918_g(1);
                  } else if (!worldIn.field_72995_K) {
                     playerIn.func_145747_a(new TextComponentString(TextFmt.Red + "The arena is currently in use."));
                  }
               } else if (heldstack.func_77973_b() == ItemInit.arenaCard) {
                  playerIn.func_184185_a(SoundInit.ARENA_TELEPORT, 3.0F, 1.0F);
                  heldstack.func_190918_g(1);
                  if (!worldIn.field_72995_K) {
                     playerIn.func_70634_a((double)25.5F, 61.2, (double)-33.0F);
                  }
               }
            }
         } else {
            DimensionActivator.transferEntityWithCoords(playerIn, DimensionType.OVERWORLD, (double)0.0F, (double)0.0F, (double)0.0F);
         }
      }

      return true;
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));
   }

   private void spawnMyBoss(Item held, World world, EntityPlayer play) {
      AxisAlignedBB aabb = this.getArenaAABB();

      for(EntityMob mob_die : world.func_72872_a(EntityMob.class, aabb)) {
         mob_die.func_70106_y();
      }

      if (held == ItemInit.tokenUrogo) {
         if (!world.field_72995_K) {
            EntityUrogo urogo = new EntityUrogo(world);
            urogo.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(urogo);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Urogo!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Urogo: Let's make this quick."));
         }
      } else if (held == ItemInit.tokenVelo) {
         if (!world.field_72995_K) {
            EntityVelo velo = new EntityVelo(world);
            velo.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(velo);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Velo!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Velo: I'll battle you here, I'll battle you anywhere..."));
         }
      } else if (held == ItemInit.tokenNuxuro) {
         if (!world.field_72995_K) {
            EntityNuxuro velo = new EntityNuxuro(world);
            velo.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(velo);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Velo!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Nuxuro: Run little being, while you still have the chance."));
         }
      } else if (held == ItemInit.tokenRikarus) {
         if (!world.field_72995_K) {
            EntityRikarus rikarus = new EntityRikarus(world);
            rikarus.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(rikarus);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Rikarus!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Rikarus: Your life now belongs to me."));
         }
      } else if (held == ItemInit.tokenArash) {
         if (!world.field_72995_K) {
            EntityArash arash = new EntityArash(world);
            arash.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(arash);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Arash!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Arash: You? A challenge? We'll see about that."));
         }
      } else if (held == ItemInit.tokenAlestria) {
         if (!world.field_72995_K) {
            EntityAlestria alestria = new EntityAlestria(world);
            alestria.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(alestria);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Alestria!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Alestria: Your life will soon be as empty as the void around us."));
         }
      } else if (held == ItemInit.tokenDario) {
         if (!world.field_72995_K) {
            EntityDarrio darrio = new EntityDarrio(world);
            darrio.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(darrio);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Darrio!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Darrio: I'm already dead, what can you possibly do to me?"));
         }
      } else if (held == ItemInit.tokenAtlasspire) {
         if (!world.field_72995_K) {
            EntityAtlasSpire spire = new EntityAtlasSpire(world);
            spire.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(spire);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges The Atlas Spire!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Looming Voice: Interesting choice."));
         }
      } else if (held == ItemInit.tokenVycellia) {
         if (!world.field_72995_K) {
            EntityVycellia vycel = new EntityVycellia(world);
            vycel.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(vycel);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Spider Queen Vycellia!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Vycellia: My army is eternal, and YOU. ARE. NOT."));
         }
      } else if (held == ItemInit.tokenOzor) {
         if (!world.field_72995_K) {
            EntityOzor ozor = new EntityOzor(world);
            ozor.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(ozor);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Ozor!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Ozor: Your life is but an illusion... a mirage waiting to disappear."));
         }
      } else if (held == ItemInit.tokenThundyron) {
         if (!world.field_72995_K) {
            EntityThundyron thund = new EntityThundyron(world);
            thund.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(thund);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Thundyron!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Thundyron: YOU... HAVE... NO... POWER..."));
         }
      } else if (held == ItemInit.tokenBarul) {
         if (!world.field_72995_K) {
            EntityBarul barul = new EntityBarul(world);
            barul.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(barul);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Barul!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Barul: You like tiny and weak.... and like you're about to be dead."));
         }
      } else if (held == ItemInit.tokenCryonus) {
         if (!world.field_72995_K) {
            EntityCryonus cryro = new EntityCryonus(world);
            cryro.func_70107_b((double)25.5F, 62.2, (double)-90.0F);
            world.func_72838_d(cryro);
         } else {
            play.func_145747_a(new TextComponentString(TextFmt.Aqua + play.func_70005_c_() + " challenges Cryonus!"));
            play.func_145747_a(new TextComponentString(TextFmt.Red + "Cryonus: What is it you fear " + play.func_70005_c_() + "?"));
         }
      }

   }
}
